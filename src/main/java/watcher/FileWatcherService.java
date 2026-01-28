package watcher;

import java.io.File;
import java.lang.InterruptedException;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.Set;

import loader.CsvProductLoader;
import model.Product;

public class FileWatcherService implements Runnable {
	private Path dir;
	private long scanInterval;
	private CsvProductLoader loader;
	private Set<Path> processedFiles;

	public FileWatcherService(Path dir, long scanInterval, CsvProductLoader loader) {
		super();
		this.dir = dir;
		this.scanInterval = scanInterval;
		this.loader = loader;
		this.processedFiles = new HashSet<>();
	}

	@Override
	public void run() {
		while (true) {
			try {
				File[] files = dir.toFile().listFiles();
				if (files == null) {
					System.out.println("Directory not found...");
					Thread.sleep(scanInterval);
					continue;
				}
				for (File csvFile : files) {
					if (csvFile.getName().endsWith(".csv")) {
						Path filePath = csvFile.toPath().toAbsolutePath().normalize();
						if (!processedFiles.contains(filePath)) {
							try {
								System.out.println(filePath);
								loader.load(filePath);
								processedFiles.add(filePath);
							} catch (Exception e) {
								System.out.println("Failed to process file: " + filePath.getFileName());
								e.printStackTrace();
							}
						}
					}
				}

				Thread.sleep(scanInterval);
			} catch (InterruptedException e) {
				e.printStackTrace();
			} catch (Exception e) {
				System.out.println("Watcher error:"+e.getMessage());
			}
		}
	}

}
