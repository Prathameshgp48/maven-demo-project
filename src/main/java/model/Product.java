package model;

import java.util.Objects;

public class Product {
	private int productId;
	private String productName;
	private String brand;
	private String color;
	private Gender gender;
	private String size;
	private double price;
	private double rating;
	private boolean availability;

	public Product(int productId, String productName, String brand, String color, String gender, String size, double price,
			double rating, boolean availability) {
		super();
		this.productId = productId;
		this.productName = productName;
		this.brand = brand;
		this.color = color;
		this.size = size;
		this.price = price;
		this.rating = rating;
		this.availability = availability;
		
		if(gender.equals("M")) {
			this.gender = Gender.M;
		} else {
			this.gender = Gender.F;
		}
	}

	public int getProductId() {
		return productId;
	}

	public String getProductName() {
		return productName;
	}

	public String getBrand() {
		return brand;
	}
	
	public Gender getGender() {
		return gender;
	}

	public String getColor() {
		return color;
	}

	public String getSize() {
		return size;
	}

	public double getPrice() {
		return price;
	}

	public double getRating() {
		return rating;
	}

	public boolean isAvailable() {
		return availability;
	}
	
	

	@Override
	public int hashCode() {
		return Objects.hash(productId);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Product other = (Product) obj;
		return productId == other.productId;
	}

	@Override
	public String toString() {
		return "Product [productName=" + productName + ", brand=" + brand + ", color=" + color + ", size=" + size
				+ ", price=" + price + ", rating=" + rating + "]";
	}

}
