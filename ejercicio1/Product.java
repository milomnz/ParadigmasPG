
public class Product {
	public String name;
	public String category;
	public Double price;
	public int stock;
	public int unitsSold;
	    
	
	
	public Product(String name, String category, Double price, int stock, int unitsSold) {
    	this.name = name;
    	this.category = category;
    	this.price = price;
    	this.stock = stock;
    	this.unitsSold = unitsSold;
    	
    }
    // Getters
    
    public String getName() {
    	return name;
    }
    public String getCategory() {
    	return category;
    }
    public Double getPrice() {
    	return price;
    }
    public int getStock() {
    	return stock;
    }
    public int getUnitsSold() {
    	return unitsSold;
    }
    
    //Setters
    
    public void setName(String n) {
    	this.name = n;
    }
    public void setCategory(String c) {
    	this.category = c;
    }
    public void setStock(int s) {
    	this.stock = s;
    }
    public void setPrice(Double p) {
    	this.price = p;
    }
    public void setUnitsSold(int u) {
    	this.unitsSold = u;
    }
}
