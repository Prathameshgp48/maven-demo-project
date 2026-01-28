package app;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Map;

import loader.CsvProductLoader;
import model.Gender;
import model.Product;
import model.SearchCriteria;
import model.SortType;
import service.SearchService;
import store.ProductStore;
import watcher.FileWatcherService;

public class App {

	public static void main(String[] args) {
		Path dir = Paths.get("data");
		CsvProductLoader loader = new CsvProductLoader();
		long scanInterval = 30_000;
		
		FileWatcherService watcher = new FileWatcherService(dir, scanInterval, loader);
		
		Thread watcherThread = new Thread(watcher);
		watcherThread.start();
		
		System.out.println("File watcher started...");
		
		try {
			Thread.sleep(20_000);
		} catch(InterruptedException e) {
			e.printStackTrace();
		}
		
		Map<Integer, Product> store = ProductStore.getProductStore();
		
	    SearchCriteria criteria = new SearchCriteria("Black", "M", Gender.M);
	    SearchService service = new SearchService();
	    List<Product> products = service.searchProducts(criteria, SortType.PRICE, store.values());
	    
	    products.stream().forEach(System.out::println);
	}

}
