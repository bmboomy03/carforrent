
public class RantalData {
	private String id;
	private String fname;
	private String lname;
	private String tel;
	private String ct_name;
	private String car_brand;
	private String car_license;
	private String car_price;

	public RantalData(String id, String fname, String lname, String tel, String ct_name, String car_brand,
			String car_license, String car_price) {
		super();
		this.id = id;
		this.fname = fname;
		this.lname = lname;
		this.tel = tel;
		this.ct_name = ct_name;
		this.car_brand = car_brand;
		this.car_license = car_license;
		this.car_price = car_price;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getFname() {
		return fname;
	}

	public void setFname(String fname) {
		this.fname = fname;
	}

	public String getLname() {
		return lname;
	}

	public void setLname(String lname) {
		this.lname = lname;
	}

	public String getTel() {
		return tel;
	}

	public void setTel(String tel) {
		this.tel = tel;
	}

	public String getCt_name() {
		return ct_name;
	}

	public void setCt_name(String ct_name) {
		this.ct_name = ct_name;
	}

	public String getCar_brand() {
		return car_brand;
	}

	public void setCar_brand(String car_brand) {
		this.car_brand = car_brand;
	}

	public String getCar_license() {
		return car_license;
	}

	public void setCar_license(String car_license) {
		this.car_license = car_license;
	}

	public String getCar_price() {
		return car_price;
	}

	public void setCar_price(String car_price) {
		this.car_price = car_price;
	}
}
