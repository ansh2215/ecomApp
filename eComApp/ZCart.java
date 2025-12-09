package eComApp;
import java.util.*;
public class ZCart {
	Map<String, Product> products=new HashMap<>();
	
	public void addProduct(String id,Product p) {
		products.put(id, p);
	}
	public void accessAllProducts() {
		products.forEach((k,v)->System.out.println("{productId: "+k+"} Product Details: "+v));
	}

}
