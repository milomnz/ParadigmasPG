import java.util.List;
public class Electronics {

	//Atributes
	List<Product> products;
	int revenue;
	
	
	//Constructor
	public Electronics(List<Product> products, int revenue) {
		this.products = products;
		this.revenue = revenue;
	}
	//Getters
	
	public List<Product> getProducts(){
		return products;
	}
	public Double getRevenue() {
		Double total = 0.0;
		for(Product product : products) {
			Double price = product.getPrice();
			int unitsSold = product.getUnitsSold();
			total += price * unitsSold;
		}
		return total;
	}
	
	//Setters
	
	public void addProduct(Product product) {
		this.products.add(product);
	}	
	
	/*
	 * 
	 * 	Method that sorts auto the products by name
	 * 
	 * */
	
	

}
