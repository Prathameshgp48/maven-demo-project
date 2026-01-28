package model;

public class SearchCriteria {
	private final String color;
	private final String size;
	private final Gender gender;

	public SearchCriteria(String color, String size, Gender gender) {
		super();
		if (color == null || color.isEmpty()) {
			throw new IllegalArgumentException("Color cannot be null or empty");
		}

		if (size == null || size.isEmpty()) {
			throw new IllegalArgumentException("Size cannot be null or empty");
		}

		if (gender == null) {
			throw new IllegalArgumentException("Gender cannot be null or empty");
		}

		this.color = color.trim().toUpperCase();
		this.size = size.trim().toUpperCase();
		this.gender = gender;
	}

	public String getColor() {
		return color;
	}

	public String getSize() {
		return size;
	}

	public Gender getGender() {
		return gender;
	}

}
