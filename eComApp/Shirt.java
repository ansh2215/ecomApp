package eComApp;

public class Shirt extends Product{
	String subCategory;
	int size;
	String color;
	String type;//half or full
	
	Shirt(){
		
	}
	Shirt(String category, String brand, double price,String subCategory,int size,String color, String type ){
		super(category, brand, price);
		this.subCategory=subCategory;
		this.size=size;
		this.color=color;
		this.type=type;
	}
	public String toString() {
		return super.toString()+"\tSubCategory: "+subCategory+"\tSize: "+size+"\tColor: "+color+"\tType: "+type;
	}

}
