package projects.producureConsumer;

class Resource{
	int i =0;
	boolean status = false;
	
	synchronized public void put(int i) throws InterruptedException {
		if(status) {
			wait();
		}
		
		this.i = i;
		System.out.println("PUT : "+i);
		status = true;
		notify();
	}
	
	synchronized public void get() throws InterruptedException {
		if(!status) {
			wait();
		}
		System.out.println("GET :"+i);
		status = false;
		notify();
	}
	
}
class Producure implements Runnable{
	Resource r;
	Thread t = null;
	public Producure(Resource r){
		this.r=r;
		t = new Thread(this,"Producure");
		t.start();
	}
	@Override
	public void run() {
		int i =0;
		
		while(true) {
			try {
				r.put(i++);
				Thread.sleep(500);
			}catch(Exception e) {
				System.out.println(e);
			}
		}
		
	}
	
}
class Consumer implements Runnable{
	Resource r;
	Thread t = null;
	
	public Consumer(Resource r) {
		this.r = r;
		t = new Thread(this,"Consumer");
		t.start();
	}

	@Override
	public void run() {
		while(true) {
			try {
				r.get();
				Thread.sleep(500);
			}catch(Exception e) {
				System.out.println(e);
			}
		}
		
	}
	
	
}

public class TestProducureConsumer {

	public static void main(String[] args) {
		Resource r = new Resource();
		Producure p = new Producure(r);
		Consumer c = new Consumer (r);

	}

}
