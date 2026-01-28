package store;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import model.Product;

public class ProductStore {
	private static Map<Integer, Product> productStore = new ConcurrentHashMap<>();
	
	private ProductStore() {}
	
	public static Map<Integer, Product> getProductStore() {
		return productStore;
	}
}
