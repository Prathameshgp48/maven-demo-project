package loader;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;

import model.Product;
import store.ProductStore;

public class CsvProductLoader {
	private static final AtomicInteger ID_GENERATOR = new AtomicInteger(1);

	public void load(Path string) {

		try(BufferedReader reader = Files.newBufferedReader(string);
				CSVParser parser = CSVFormat.DEFAULT.withFirstRecordAsHeader().withIgnoreHeaderCase().withTrim().parse(reader);) {

			Map<Integer, Product> store = ProductStore.getProductStore();

			parser.forEach(record -> {
				int productId = ID_GENERATOR.getAndIncrement();
				String productName = record.get("Product Name");
				String brand = record.get("brand");
				String color = record.get("color").trim().toUpperCase();
				String gender = record.get("gender").toUpperCase();			String size = record.get("size").trim().toUpperCase();
				double price = Double.parseDouble(record.get("price"));
				double rating = Double.parseDouble(record.get("rating"));
				boolean availability = Integer.parseInt(record.get("stockQty")) > 0? true: false;

				Product newProduct = new Product(productId, productName, brand, color, gender, size, price, rating,
						availability);

				store.putIfAbsent(productId, newProduct);
			});

		

		} catch (IOException e) {
			// TODO Auto-generated catch block
			System.out.println("Failed to load CSV:"+string);
			e.printStackTrace();
		} 

	}
}
