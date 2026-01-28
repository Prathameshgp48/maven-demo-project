package service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import model.Product;
import model.SearchCriteria;
import model.SortType;
import store.ProductStore;

public class SearchService {
	public List<Product> searchProducts(SearchCriteria criteria, SortType type, Collection<Product> products) {
		

		Comparator<Product> comparator;

		if (type == SortType.PRICE_AND_RATING) {
			comparator = Comparator.comparingDouble(Product::getPrice)
					.thenComparing(Comparator.comparingDouble(Product::getRating).reversed());
		} else if (type == SortType.PRICE) {
			comparator = Comparator.comparingDouble(Product::getPrice);
		} else {
			comparator = Comparator.comparingDouble(Product::getRating).reversed();
		}

		List<Product> productList = products.stream().filter(product -> product.isAvailable())
				.filter(product -> product.getColor().equals(criteria.getColor()))
				.filter(product -> product.getSize().equals(criteria.getSize()))
				.filter(product -> product.getGender().equals(criteria.getGender()))
//				.sorted(comparator)
				.collect(Collectors.toList());

		return productList;
	}
}
