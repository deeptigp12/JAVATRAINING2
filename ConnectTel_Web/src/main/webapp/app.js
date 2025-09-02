// ===== Model Layer =====

class Plan {
  constructor(opts) {
    this.name = opts.name;
    this.basePrice = opts.basePrice;
    this.validity = opts.validity;
    this.dataQuota = opts.dataQuota;         // GB: number | 'unlimited'
    this.dataQuotaPerDay = opts.dataQuotaPerDay || false;
    this.voiceQuota = opts.voiceQuota;      // Mins: number | 'unlimited'
    this.voiceRate = opts.voiceRate;
    this.smsQuota = opts.smsQuota;          // number | 'unlimited'
    this.smsRate = opts.smsRate;
    this.ottList = opts.ottList || [];
  }
  // Normalize all quotas to 30 days.
  normalizedDataQuota() {
    if(this.dataQuota === "unlimited") return Infinity;
    if(this.dataQuotaPerDay)
      return this.dataQuota * 30;
    return this.dataQuota / this.validity * 30;
  }
  normalizedVoiceQuota() {
    if(this.voiceQuota === "unlimited") return Infinity;
    return this.voiceQuota / this.validity * 30;
  }
  normalizedSMSQuota() {
    if(this.smsQuota === "unlimited") return Infinity;
    return this.smsQuota / this.validity * 30;
  }
}

class Usage {
  constructor(minutes, sms, dataMB) {
    this.minutes = minutes; // number
    this.sms = sms;         // number
    this.dataGB = dataMB / 1024.0; // input data in MB converted to GB
  }
}

class OTTRequirement {
  constructor(netflix, prime, hotstar, spotify) {
    this.netflix = netflix;
    this.prime = prime;
    this.hotstar = hotstar;
    this.spotify = spotify;
  }
  isSatisfiedBy(ottList) {
    if (this.netflix && !ottList.includes('Netflix')) return false;
    if (this.prime && !ottList.includes('Prime')) return false;
    if (this.hotstar && !ottList.includes('Hotstar')) return false;
    if (this.spotify && !ottList.includes('Spotify')) return false;
    return true;
  }
}

class PlanQuote {
  constructor(plan, breakdown, total) {
    this.plan = plan;
    this.breakdown = breakdown;
    this.total = total;
  }
}

// ===== Service Layer =====

// Calculate cost for usage under the plan after normalizing quotas to 30 days
function computePlanQuote(plan, usage) {
  const RENTAL = plan.basePrice;

  const inclData = plan.normalizedDataQuota();
  const dataOverageGB = Math.max(0, usage.dataGB - inclData);
  // Overcharge ₹0.70 per 10MB = ₹0.70 * 102.4 per GB approximately
  let dataExtra = Math.round(dataOverageGB * 102.4) * 0.70;

  const inclVoice = plan.normalizedVoiceQuota();
  const voiceOverMins = Math.max(0, usage.minutes - inclVoice);
  let voiceExtra = (plan.voiceRate || 0) * voiceOverMins;

  const inclSMS = plan.normalizedSMSQuota();
  const smsOver = Math.max(0, usage.sms - inclSMS);
  let smsExtra = (plan.smsRate || 0) * smsOver;

  // Unlimited quotas imply zero overage
  if(inclData === Infinity) dataExtra = 0;
  if(inclVoice === Infinity) voiceExtra = 0;
  if(inclSMS === Infinity) smsExtra = 0;

  const total = RENTAL + dataExtra + voiceExtra + smsExtra;

  const breakdown = {
    rental: Math.round(RENTAL * 100) / 100,
    dataExtra: Math.round(dataExtra * 100) / 100,
    voiceExtra: Math.round(voiceExtra * 100) / 100,
    smsExtra: Math.round(smsExtra * 100) / 100
  };

  return new PlanQuote(plan, breakdown, Math.round(total * 100) / 100);
}

// Check if plan meets OTT requirement
function satisfiesOTT(plan, ottReq) {
  return ottReq.isSatisfiedBy(plan.ottList);
}

// Recommend best plan from array of PlanQuotes according to lowest total, then max OTTs
function recommendPlan(quotes) {
  let minTotal = Math.min(...quotes.map(q => q.total));
  let cheapest = quotes.filter(q => q.total === minTotal);
  if(cheapest.length === 1) return cheapest[0];

  // If tie, choose plan with most OTTs
  let maxOTTs = Math.max(...cheapest.map(q => q.plan.ottList.length));
  let withMaxOtts = cheapest.filter(q => q.plan.ottList.length === maxOTTs);
  return withMaxOtts[0]; // return first if still tied
}

// ===== Plans Data =====

const plans = [
  new Plan({
    name:"Basic Lite", basePrice:249, validity:28, dataQuota:1, dataQuotaPerDay:true,
    voiceQuota:100, voiceRate:0.75, smsQuota:0, smsRate:0.20, ottList:[]
  }),
  new Plan({
    name:"Saver 30", basePrice:499, validity:30, dataQuota:1.5, dataQuotaPerDay:true,
    voiceQuota:300, voiceRate:0.75, smsQuota:100, smsRate:0.20, ottList:["Hotstar"]
  }),
  new Plan({
    name:"Unlimited Talk 30", basePrice:650, validity:30, dataQuota:5, dataQuotaPerDay:false,
    voiceQuota:"unlimited", voiceRate:0, smsQuota:"unlimited", smsRate:0, ottList:["Spotify"]
  }),
  new Plan({
    name:"Data Max 20", basePrice:749, validity:20, dataQuota:"unlimited", dataQuotaPerDay:false,
    voiceQuota:100, voiceRate:0.75, smsQuota:"unlimited", smsRate:0, ottList:["Hotstar"]
  }),
  new Plan({
    name:"Student Stream 56", basePrice:435, validity:30, dataQuota:2, dataQuotaPerDay:true,
    voiceQuota:300, voiceRate:0.75, smsQuota:200, smsRate:0.20, ottList:["Spotify"]
  }),
  new Plan({
    name:"Family Share 30", basePrice:500, validity:28, dataQuota:50, dataQuotaPerDay:false,
    voiceQuota:1000, voiceRate:0.6, smsQuota:500, smsRate:0.20, ottList:["Prime"]
  }),
  new Plan({
    name:"Data Max Plus 30", basePrice:1499, validity:30, dataQuota:"unlimited", dataQuotaPerDay:false,
    voiceQuota:300, voiceRate:0.75, smsQuota:200, smsRate:0.20, ottList:["Prime","Hotstar"]
  }),
  new Plan({
    name:"Premium Ultra 30", basePrice:2999, validity:30, dataQuota:"unlimited", dataQuotaPerDay:false,
    voiceQuota:"unlimited", voiceRate:0, smsQuota:"unlimited", smsRate:0,
    ottList:["Netflix","Prime","Hotstar","Spotify"]
  }),
];

// ===== UI Layer =====

window.onload = function() {
  // Render all plans in cards grid
  const container = document.getElementById("planCardsContainer");
  container.innerHTML = plans.map(plan => `
    <div class="plan-card" title="${plan.name}">
      <div class="plan-name">${plan.name}</div>
      <div class="plan-price">₹${plan.basePrice}</div>
      <div class="plan-detail-line"><b>Validity:</b> ${plan.validity} days</div>
      <div class="plan-detail-line"><b>Data:</b> ${plan.dataQuotaPerDay ? plan.dataQuota + "GB/day" : plan.dataQuota === "unlimited" ? "Unlimited" : plan.dataQuota + "GB"}</div>
      <div class="plan-detail-line"><b>Voice:</b> ${plan.voiceQuota === "unlimited" ? "Unlimited" : plan.voiceQuota + " mins"}</div>
      <div class="plan-detail-line"><b>SMS:</b> ${plan.smsQuota === "unlimited" ? "Unlimited" : (plan.smsQuota > 0 ? plan.smsQuota + " free, then ₹" + plan.smsRate : "₹" + plan.smsRate + "/SMS")}</div>
      <div class="ott-list">${plan.ottList.length ? "OTT: " + plan.ottList.join(", ") : "No OTT"}</div>
    </div>
  `).join("");

  // Bind form submit event
  const form = document.getElementById("planForm");
  form.addEventListener("submit", function(e) {
    e.preventDefault();
    onSubmit();
  });
};

function onSubmit() {
  const mins = parseInt(document.getElementById("minutes").value) || 0;
  const sms = parseInt(document.getElementById("sms").value) || 0;
  const dataMB = parseInt(document.getElementById("dataMB").value) || 0;
  const ott = new OTTRequirement(
    document.getElementById("netflix").checked,
    document.getElementById("prime").checked,
    document.getElementById("hotstar").checked,
    document.getElementById("spotify").checked
  );
  const usage = new Usage(mins, sms, dataMB);

  let quotes = plans.filter(p => satisfiesOTT(p, ott)).map(p => computePlanQuote(p, usage));
  const resultDiv = document.getElementById("result");

  if(quotes.length === 0) {
    resultDiv.innerHTML = "<div class='recommend-msg'>No plan matches your OTT requirements.</div>";
    return;
  }

  const bestQuote = recommendPlan(quotes);

  resultDiv.innerHTML = quotes.map(q => `
    <div class="result-card ${q.plan.name === bestQuote.plan.name ? "recommended" : ""}">
      <div class="plan-name">${q.plan.name}</div>
      <div class="plan-price">Total 30d Cost: ₹${q.total}</div>
      <div class="plan-detail-line"><b>Rental (normalized):</b> ₹${q.breakdown.rental}</div>
      <div class="plan-detail-line"><b>Data overage:</b> ₹${q.breakdown.dataExtra}</div>
      <div class="plan-detail-line"><b>Voice overage:</b> ₹${q.breakdown.voiceExtra}</div>
      <div class="plan-detail-line"><b>SMS overage:</b> ₹${q.breakdown.smsExtra}</div>
      <div class="ott-list">${q.plan.ottList.length ? "OTT: " + q.plan.ottList.join(", ") : "No OTT"}</div>
    </div>
  `).join("");

  resultDiv.innerHTML += `<div class="recommend-msg">Recommended Plan: ${bestQuote.plan.name} (Cheapest &amp; meets OTT)</div>`;
}
