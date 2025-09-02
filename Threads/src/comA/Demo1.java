package comA;

class Car extends Thread{

	public void run(){

		for(int i = 0; i <= 25; i++){
			try{
				if(Thread.currentThread().getName().equals("BMW")){
					System.out.println(Thread.currentThread().getName() + ":" + i);
				}

				if(Thread.currentThread().getName().equals("Benz")){
					System.out.println(Thread.currentThread().getName() + ":" + i);
				}
				Thread.sleep(1000);		
			}
			catch(Exception e){}
		}
	}

}



class Demo1{

	public static void main(String args[]){

		Car c = new Car();
		Thread t1 = new Thread(c); 
		Thread t2 = new Thread(c);
		t1.start(); t2.start();
		t1.setName("BMW");
		t2.setName("Benz");
		for(int j = 0; j <= 25; j++){
			try{
				System.out.println("	J:"+ j);
				Thread.sleep(1000);
				if(j == 10){ t1.wait();}
				if(j == 20){ t1.notify();}
				if(j == 22) {t1.stop();}
			}
			catch(Exception e){}
		}

	}
}

