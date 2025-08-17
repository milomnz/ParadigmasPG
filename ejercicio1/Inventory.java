/*
 * Code builted by milomnz.
 * 
 * 
 * 
 * 
 * :)
 * */


import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class Inventory {
	List<Product> emptyProducts = new ArrayList<>();
	Electronics electronicSection = new Electronics(emptyProducts, 0); 
	Home homeSection = new Home(emptyProducts, 0);
	
	
	
	/*Methods that prints products..*/
	
	
	private void printHomeProducts() {
		for(Product product: homeSection.products) {
			int counter = 0;
			System.out.println(counter + "Name: " + product.getName() + "\n Price: " + product.getPrice() + "\n Units available: " + product.getStock() + "\n Units sold: "
			+ product.getUnitsSold() );
		}
	}
	private void printElectronicsProducts() {
		
		for(Product product: electronicSection.products) {
			
			int counter = 0;
			System.out.println(counter + "Name: " + product.getName() + "\n Price: " + product.getPrice() + "\n Units available: " + product.getStock() + "\n Units sold: "
			+ product.getUnitsSold() );
		}
	}
	private void printBothCategorys() {
		printHomeProducts();
		printElectronicsProducts();
	}
	
	
	
	/*
	 * 
	 * Menu method
	 * 
	 * 
	 * */
	
	public void showMenu() {
		Scanner sc = new Scanner(System.in);
		try {
			System.out.println("Welcome to Digital Store Inventory" + "\t \t" + 
					"=========================================="  +
					"Press 1 for consulting about home Products"  +
					"Press 2 for consulting about electronics Products" +
					"Press 3 for consulting about both categorys");
			int opcion = 0; 
			switch(opcion) {
			
				case 1:
					printHomeProducts();
				break;
				case 2:
					printElectronicsProducts();
				break;
				case 3:
					printBothCategorys();
			
			
			
			}
 
			
			
			
			
			
			
			
			
		}catch (InputMismatchException e){
            System.out.println("Entrada no valida. Intente nuevamente");

        }catch (Exception e ){
            System.out.println("Error: "+e.getMessage());
        }
		
		
	}
	
	
	
	
}
