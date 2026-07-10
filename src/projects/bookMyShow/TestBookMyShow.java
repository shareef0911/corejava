package projects.bookMyShow;



class BookMyshow{
	int total_tickets = 10;
	
	synchronized public void ticketBooking(String name,int ticket) {
		if(total_tickets>=ticket) {
			System.out.println(ticket +" Succuessfully Booked Tickets to mr."+name);
			total_tickets = total_tickets - ticket;
			System.out.println(total_tickets+"Remaining Tickets !!");
		}else {
			System.err.println("Something Went Wrong !! mr."+name);
			System.err.println(total_tickets+"Remaining Tickets !!");
		}
		
	}
}
class Customer implements Runnable{
	BookMyshow bms;
	String name;
	int tickets;
	Thread t = null;
	
	public Customer(BookMyshow bms, String name, int tickets) {
		super();
		this.bms = bms;
		this.name = name;
		this.tickets = tickets;
		t = new Thread(this,"Customer");
		t.start();
		
	}
	
	@Override
	public void run() {
		try {
			bms.ticketBooking(name,tickets);
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		
	}
	
	
}

public class TestBookMyShow {

	public static void main(String[] args) {
		BookMyshow bms = new BookMyshow();
		Customer c1 = new Customer(bms,"Baji",5);
		Customer c2 = new Customer(bms,"Harsha",4);
		Customer c3 = new Customer(bms,"Ravi",3);
	}

}
