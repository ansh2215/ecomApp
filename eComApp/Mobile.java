package eComApp;

public class Mobile extends Product{
	int ram;
	int hd;
	String size;
	Mobile(){
		
	}
	Mobile(String category, String brand, double price, int ram, int hd,String size){
		super(category,brand, price);
		this.ram=ram;
		this.hd=hd;
		this.size=size;
	}
	public String toString() {
		return super.toString()+"\tRAM: "+ram+"\tHD: "+hd+"\tSize: "+size;
	}

}
