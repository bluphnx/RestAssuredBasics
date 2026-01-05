package juneauMarshallpojo;
import java.util.Arrays;

import org.apache.juneau.annotation.Beanc;

public class ProductPojoClass {
	
	private String name;
	private String color;
	private int price;
	private String[] sellerName;
	
	// beanc properties not recogonized in constructor
	// so we need to add @Beanc(properties) above constructor
	// to make it work
	// import org.apache.juneau.annotation.Beanc;
	// then add @Beanc(properties="name,color,price,sellerName")
	// above constructor
	// this will tell juneau to use these properties in this order
	
	@Beanc(properties="name,color,price,sellerName")
	public ProductPojoClass(String name, String color, int price, String[] sellerName) {
		super();
		this.name = name;
		this.color = color;
		this.price = price;
		this.sellerName = sellerName;
	}
	
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getColor() {
		return color;
	}
	public void setColor(String color) {
		this.color = color;
	}
	public int getPrice() {
		return price;
	}
	public void setPrice(int price) {
		this.price = price;
	}
	public String[] getSellerName() {
		return sellerName;
	}
	public void setSellerName(String[] sellerName) {
		this.sellerName = sellerName;
	}


	@Override
	public String toString() {
		return "ProductPojoClass [name=" + name + ", color=" + color + ", price=" + price + ", sellerName="
				+ Arrays.toString(sellerName) + "]";
	}
		
	

}
