public class CarData {
	private String id;
	private String brand;
	private String model;
	private String gen;
	private String seat;
	private String colour;
	private String price;
	private String car_type;
	private String license;

	public CarData(String id, String brand, String model, String gen, String seat, String colour, String price,
			String car_type, String license) {
		super();
		this.id = id;
		this.brand = brand;
		this.model = model;
		this.gen = gen;
		this.seat = seat;
		this.colour = colour;
		this.price = price;
		this.car_type = car_type;
		this.license = license;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getBrand() {
		return brand;
	}

	public void setBrand(String brand) {
		this.brand = brand;
	}

	public String getModel() {
		return model;
	}

	public void setModel(String model) {
		this.model = model;
	}

	public String getGen() {
		return gen;
	}

	public void setGen(String gen) {
		this.gen = gen;
	}

	public String getSeat() {
		return seat;
	}

	public void setSeat(String seat) {
		this.seat = seat;
	}

	public String getColour() {
		return colour;
	}

	public void setColour(String colour) {
		this.colour = colour;
	}

	public String getPrice() {
		return price;
	}

	public void setPrice(String price) {
		this.price = price;
	}

	public String getCar_type() {
		return car_type;
	}

	public void setCar_type(String car_type) {
		this.car_type = car_type;
	}

	public String getLicense() {
		return license;
	}

	public void setLicense(String license) {
		this.license = license;
	}

}
