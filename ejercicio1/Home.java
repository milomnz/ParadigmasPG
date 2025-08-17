import java.util.List;
public class Home {
	
	//Atributes
	List<Product> products;
	Double revenue;
	//Constructor method
	
	public Home(List<Product> products, int revenue) {
		this.products = products;
	}
	
	//Getters
	
	public List<Product> getProducts() {
		return products;
	}
	
	/*
	 * 
	 * Method that returns the revenue for every prooduct.
	 * 
	 * */
	public Double getRevenue() {
		Double total = 0.0;
		for(Product product: products) {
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
	 * Method that increases price when the stock of the product is lower than five
	 * 
	 * 
	 * */
	
	public void automaticIncrease() {
		System.out.println("Updapting prices");
		for(Product product: products) {
			if(product.stock < 5) {
				Double discount = product.getPrice()*0.10;
				product.setPrice(product.getPrice() + discount);
			}
		}
		
	}

	
	
}
