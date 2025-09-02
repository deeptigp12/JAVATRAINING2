const seatsContainer = document.querySelector(".seats");
const seatList = document.getElementById("seatList");
const total = document.getElementById("total");
const payBtn = document.getElementById("payBtn");

const ticketPrice = 250; // per seat
let selectedSeats = [];

// Generate seat rows (like PVR: Rows A-H, 10 seats each)
const rows = "ABCDEFGH".split("");
const seatsPerRow = 10;

// Pre-booked seats (example)
const bookedSeats = ["A3", "A4", "C7", "D5", "F2", "H9"];

rows.forEach(row => {
  const rowDiv = document.createElement("div");
  rowDiv.classList.add("row");

  const label = document.createElement("div");
  label.classList.add("row-label");
  label.textContent = row;
  rowDiv.appendChild(label);

  for (let i = 1; i <= seatsPerRow; i++) {
    const seat = document.createElement("div");
    seat.classList.add("seat");
    seat.textContent = i;
    seat.dataset.seatId = row + i;

    if (bookedSeats.includes(row + i)) {
      seat.classList.add("booked");
    }

    rowDiv.appendChild(seat);
  }

  seatsContainer.appendChild(rowDiv);
});

// Seat click handler
seatsContainer.addEventListener("click", (e) => {
  if (e.target.classList.contains("seat") && !e.target.classList.contains("booked")) {
    e.target.classList.toggle("selected");
    updateSummary();
  }
});

function updateSummary() {
  selectedSeats = Array.from(document.querySelectorAll(".seat.selected"))
                       .map(seat => seat.dataset.seatId);

  seatList.textContent = selectedSeats.length > 0 ? selectedSeats.join(", ") : "None";
  total.textContent = selectedSeats.length * ticketPrice;
}

// Razorpay Checkout
payBtn.addEventListener("click", () => {
  const amount = selectedSeats.length * ticketPrice * 100; // in paise
  if (amount === 0) {
    alert("Please select at least one seat!");
    return;
  }

  var options = {
    key: "rzp_test_RAcrcsvl0NDGPs", // Replace with your Razorpay Test Key
    amount: amount,
    currency: "INR",
    name: "PVR Ticket Booking",
    description: `Seats: ${selectedSeats.join(", ")}`,
    handler: function (response) {
      alert(`✅ Payment Successful!\nSeats: ${selectedSeats.join(", ")}\nPayment ID: ${response.razorpay_payment_id}`);
    },
    theme: { color: "#facc15" }
  };

  var rzp = new Razorpay(options);
  rzp.open();
});
