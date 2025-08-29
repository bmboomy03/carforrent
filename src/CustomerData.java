
public class CustomerData {
	private String id;
	private String fname;
	private String lname;
	private String tel;
	private String ct_name;

	public CustomerData(String id, String fname, String lname, String tel, String ct_name) {
		super();
		this.id = id;
		this.fname = fname;
		this.lname = lname;
		this.tel = tel;
		this.ct_name = ct_name;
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

}
