import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JTable;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.awt.event.ActionEvent;
import javax.swing.JScrollBar;
import javax.swing.JScrollPane;

public class CarForm extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtID;
	private JTextField txtBrand;
	private JTextField txtModel;
	private JTextField txtGen;
	private JTextField txtSeat;
	private JTextField txtColour;
	private JTextField txtPrice;
	private JComboBox<String> comboCarType = new JComboBox<>();
	private JTextField txtLicense;
	private JTable tbCar;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					CarForm frame = new CarForm();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public CarForm() {
		setTitle("car form");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 670, 452);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);

		JLabel lblNewLabel_1 = new JLabel("ID");
		lblNewLabel_1.setBounds(31, 71, 45, 13);
		contentPane.add(lblNewLabel_1);

		JLabel lblNewLabel = new JLabel("Car Form");
		lblNewLabel.setBounds(222, 20, 96, 25);
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 20));
		contentPane.add(lblNewLabel);

		JLabel lblNewLabel_2 = new JLabel("Brand");
		lblNewLabel_2.setBounds(31, 97, 45, 13);
		contentPane.add(lblNewLabel_2);

		JLabel lblNewLabel_3 = new JLabel("Model");
		lblNewLabel_3.setBounds(31, 133, 45, 13);
		contentPane.add(lblNewLabel_3);

		JLabel lblNewLabel_4 = new JLabel("Gen");
		lblNewLabel_4.setBounds(31, 162, 45, 13);
		contentPane.add(lblNewLabel_4);

		JLabel lblNewLabel_5 = new JLabel("Seat");
		lblNewLabel_5.setBounds(31, 196, 45, 13);
		contentPane.add(lblNewLabel_5);

		JLabel lblNewLabel_6 = new JLabel("Colour");
		lblNewLabel_6.setBounds(240, 71, 45, 13);
		contentPane.add(lblNewLabel_6);

		JLabel lblNewLabel_7 = new JLabel("Price");
		lblNewLabel_7.setBounds(240, 97, 45, 13);
		contentPane.add(lblNewLabel_7);

		JLabel lblNewLabel_8 = new JLabel("Car_type_id");
		lblNewLabel_8.setBounds(222, 133, 83, 13);
		contentPane.add(lblNewLabel_8);

		JLabel lblNewLabel_9 = new JLabel("Lincense");
		lblNewLabel_9.setBounds(232, 162, 65, 13);
		contentPane.add(lblNewLabel_9);

		txtID = new JTextField();
		txtID.setBounds(96, 68, 96, 19);
		contentPane.add(txtID);
		txtID.setColumns(10);

		txtBrand = new JTextField();
		txtBrand.setBounds(96, 97, 96, 19);
		contentPane.add(txtBrand);
		txtBrand.setColumns(10);

		txtModel = new JTextField();
		txtModel.setBounds(96, 130, 96, 19);
		contentPane.add(txtModel);
		txtModel.setColumns(10);

		txtGen = new JTextField();
		txtGen.setBounds(96, 159, 96, 19);
		contentPane.add(txtGen);
		txtGen.setColumns(10);

		txtSeat = new JTextField();
		txtSeat.setBounds(96, 193, 96, 19);
		contentPane.add(txtSeat);
		txtSeat.setColumns(10);

		txtColour = new JTextField();
		txtColour.setBounds(316, 68, 96, 19);
		contentPane.add(txtColour);
		txtColour.setColumns(10);

		txtPrice = new JTextField();
		txtPrice.setBounds(316, 94, 96, 19);
		contentPane.add(txtPrice);
		txtPrice.setColumns(10);

		comboCarType = new JComboBox<String>();
		comboCarType.setFont(new Font("TH SarabunPSK", Font.BOLD, 18));

		DefaultComboBoxModel<String> model = new DefaultComboBoxModel<>();
		model.addElement("--No--");
		model.addElement("1. ขนาดเล็ก");
		model.addElement("2. ขนาดกลาง");
		model.addElement("3. ขนาดใหญ่");
		model.addElement("4. SUV");
		model.addElement("5. MPV");
		model.addElement("6. Luxury");

		comboCarType.setModel(model);
		comboCarType.setBounds(316, 127, 96, 21);
		contentPane.add(comboCarType);

		txtLicense = new JTextField();
		txtLicense.setFont(new Font("TH SarabunPSK", Font.BOLD, 20));
		txtLicense.setBounds(316, 157, 96, 19);
		contentPane.add(txtLicense);
		txtLicense.setColumns(10);

		JButton btnInsert = new JButton("Insert");
		btnInsert.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				insertdata();
			}
		});
		btnInsert.setBounds(539, 67, 85, 21);
		contentPane.add(btnInsert);

		JButton btnUpdate = new JButton("Update");
		btnUpdate.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				updateCar();
			}
		});
		btnUpdate.setBounds(539, 99, 85, 21);
		contentPane.add(btnUpdate);

		JButton btnDelete = new JButton("Delete");
		btnDelete.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				deleteCar();
			}
		});
		btnDelete.setBounds(539, 131, 85, 21);
		contentPane.add(btnDelete);
////////////////////////////////////////////
		JButton btnSelect = new JButton("Select");
		btnSelect.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				searchCar();
			}
		});
		btnSelect.setBounds(539, 165, 85, 21);
		contentPane.add(btnSelect);
///////////////////////////////////////////
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 257, 636, 148);
		contentPane.add(scrollPane);

		tbCar = new JTable(); 
		tbCar.setFont(new Font("TH SarabunPSK", Font.BOLD, 18));
		scrollPane.setViewportView(tbCar);

		JButton btnRefresh = new JButton("Refresh");
		btnRefresh.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				refreshTable();
			}
		});
		btnRefresh.setBounds(561, 227, 85, 21);
		contentPane.add(btnRefresh);

		tbCar.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				super.mouseClicked(e);
				JTable source = (JTable) e.getSource();
				int row = source.rowAtPoint(e.getPoint());

				txtID.setText((String) tbCar.getValueAt(row, 0));
				txtBrand.setText((String) tbCar.getValueAt(row, 1));
				txtModel.setText((String) tbCar.getValueAt(row, 2));
				txtGen.setText((String) tbCar.getValueAt(row, 3));
				txtSeat.setText((String) tbCar.getValueAt(row, 4));
				txtColour.setText((String) tbCar.getValueAt(row, 5));
				txtPrice.setText((String) tbCar.getValueAt(row, 6));
				comboCarType.setSelectedItem((String) tbCar.getValueAt(row, 7));
				txtLicense.setText((String) tbCar.getValueAt(row, 8));

			}
		});

		DefaultTableModel models = (DefaultTableModel) tbCar.getModel();
		models.addColumn("ID");
		models.addColumn("Brand");
		models.addColumn("Model");
		models.addColumn("Gen");
		models.addColumn("Seat");
		models.addColumn("Colour");
		models.addColumn("Price");
		models.addColumn("Car_type");
		models.addColumn("License");

		fillTableCar();

	}

	public ArrayList<CarData> retrieveData() {
		ArrayList<CarData> allcar = new ArrayList<CarData>();
		try {
			Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/carforrent", "root", "");
			Statement statement = connection.createStatement();
			ResultSet rs = statement.executeQuery(
					"SELECT * FROM car INNER JOIN car_type ON car.car_type_id = car_type.car_type_id ORDER BY car_id");

			CarData car;
			while (rs.next()) {
				System.out.println(rs.getString(1));
				car = new CarData(rs.getString("car_id").toString(), rs.getString("car_brand").toString(),
						rs.getString("car_model").toString(), rs.getString("car_gen").toString(),
						rs.getString("car_seat").toString(), rs.getString("car_colour").toString(),
						rs.getString("car_price").toString(), rs.getString("car_type_name").toString(),
						rs.getString("car_license").toString());
				allcar.add(car);
			}
		} catch (Exception e) {
			System.out.println("Error...." + e);
		}
		return allcar;
	}

	public void fillTableCar() {
		ArrayList<CarData> allcar = retrieveData();
		DefaultTableModel model = (DefaultTableModel) tbCar.getModel();
		Object[] row = new Object[9];
		for (int i = 0; i < allcar.size(); i++) {
			row[0] = allcar.get(i).getId();
			row[1] = allcar.get(i).getBrand();
			row[2] = allcar.get(i).getModel();
			row[3] = allcar.get(i).getGen();
			row[4] = allcar.get(i).getSeat();
			row[5] = allcar.get(i).getColour();
			row[6] = allcar.get(i).getPrice();
			row[7] = allcar.get(i).getCar_type();
			row[8] = allcar.get(i).getLicense();

			model.addRow(row);

		}

	}

	private void deleteCar() {
		try {
			ConnectionDB con = new ConnectionDB();
			Connection conn = con.Connect();

			String sql = "DELETE FROM car WHERE car_id=? ";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setString(1, txtID.getText().toString());
			int result = ps.executeUpdate();
			if (result >= 1) {
				JOptionPane.showMessageDialog(null, "Deleted Successfully....");
				txtID.setText("");
				DefaultTableModel dm = (DefaultTableModel) tbCar.getModel();
				dm.getDataVector().removeAllElements();
				dm.fireTableDataChanged();
				fillTableCar();
				// ClearData();
			} else
				JOptionPane.showMessageDialog(null, "Deleted fail.....");
			conn.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void updateCar() {
		try {
			ConnectionDB con = new ConnectionDB();
			Connection conn = con.Connect();

			String sql = "UPDATE car SET car_brand=?, car_model=?, car_gen=?, car_seat=?, car_colour=?, car_price=?, car_type_id=?, car_license=? WHERE car_id=?";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setString(1, txtBrand.getText());
			ps.setString(2, txtModel.getText());
			ps.setString(3, txtGen.getText());
			ps.setString(4, txtSeat.getText());
			ps.setString(5, txtColour.getText());
			ps.setString(6, txtPrice.getText());
			ps.setString(7, ((String) comboCarType.getSelectedItem()).split("\\.")[0]);
			ps.setString(8, txtLicense.getText());
			ps.setString(9, txtID.getText());

			int result = ps.executeUpdate();
			if (result >= 1) {
				JOptionPane.showMessageDialog(null, "Updated Successfully");
				DefaultTableModel dm = (DefaultTableModel) tbCar.getModel();
				dm.getDataVector().removeAllElements();
				dm.fireTableDataChanged();
				fillTableCar();
			}
			conn.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void insertdata() {
		ConnectionDB con = new ConnectionDB();
		Connection conn = con.Connect();
		PreparedStatement pst;

		String id, brand, model, gen, seat, colour, price, carType, license;
		id = txtID.getText();
		brand = txtBrand.getText();
		model = txtModel.getText();
		gen = txtGen.getText();
		seat = txtSeat.getText();
		colour = txtColour.getText();
		price = txtPrice.getText();
		carType = ((String) comboCarType.getSelectedItem()).split("\\.")[0];
		license = txtLicense.getText();

		try {
			pst = conn.prepareStatement(
					"INSERT INTO car(car_id, car_brand, car_model, car_gen, car_seat, car_colour , car_price,car_type_id ,car_license) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)");
			pst.setString(1, id);
			pst.setString(2, brand);
			pst.setString(3, model);
			pst.setString(4, gen);
			pst.setString(5, seat);
			pst.setString(6, colour);
			pst.setString(7, price);
			pst.setString(8, carType);
			pst.setString(9, license);

			pst.executeUpdate();
			JOptionPane.showMessageDialog(null, "Record Added!");
		} catch (SQLException e1) {
			e1.printStackTrace();
		}
	}

	private void searchCar() {
		String id = txtID.getText().trim();
		String brand = txtBrand.getText().trim();
		String model = txtModel.getText().trim();
		String gen = txtGen.getText().trim();
		String seat = txtSeat.getText().trim();
		String colour = txtColour.getText().trim();
		String price = txtPrice.getText().trim();
		String license = txtLicense.getText().trim();
		String carType = comboCarType.getSelectedItem().toString();

		ArrayList<CarData> searchResults = new ArrayList<>();

		try {
			Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/carforrent", "root", "");
			Statement statement = connection.createStatement();

			String query = "SELECT * FROM car INNER JOIN car_type ON car.car_type_id = car_type.car_type_id WHERE 1=1 ";

			if (!id.isEmpty()) {
				query += "AND car_id LIKE '" + id + "%' ";
			}
			if (!brand.isEmpty()) {
				query += "AND car_brand LIKE '%" + brand + "%' ";
			}
			if (!model.isEmpty()) {
				query += "AND car_model LIKE '%" + model + "%' ";
			}
			if (!gen.isEmpty()) {
				query += "AND car_gen LIKE '" + gen + "%' ";
			}
			if (!seat.isEmpty()) {
				query += "AND car_seat LIKE '%" + seat + "%' ";
			}
			if (!colour.isEmpty()) {
				query += "AND car_colour LIKE '%" + colour + "%' ";
			}
			if (!price.isEmpty()) {
				query += "AND car_price LIKE '%" + price + "%' ";
			}
			if (!license.isEmpty()) {
				query += "AND car_license LIKE '%" + license + "%' ";
			}
			if (!carType.equals("--No--")) {
				query += "AND car_type_name LIKE '%" + carType.substring(3) + "%' ";
			}

			ResultSet rs = statement.executeQuery(query);

			while (rs.next()) {
				CarData car = new CarData(rs.getString("car_id").toString(), rs.getString("car_brand").toString(),
						rs.getString("car_model").toString(), rs.getString("car_gen").toString(),
						rs.getString("car_seat").toString(), rs.getString("car_colour").toString(),
						rs.getString("car_price").toString(), rs.getString("car_type_name").toString(),
						rs.getString("car_license").toString());
				searchResults.add(car);
			}

			DefaultTableModel models = (DefaultTableModel) tbCar.getModel();
			models.setRowCount(0);

			for (CarData car : searchResults) {
				Object[] row = { car.getId(), car.getBrand(), car.getModel(), car.getGen(), car.getSeat(),
						car.getColour(), car.getPrice(), car.getCar_type(), car.getLicense() };
				models.addRow(row);
			}

			connection.close();
		} catch (SQLException ex) {
			ex.printStackTrace();
		}
	}

	private void clearFields() {
		txtID.setText("");
		txtBrand.setText("");
		txtModel.setText("");
		txtGen.setText("");
		txtSeat.setText("");
		txtColour.setText("");
		txtPrice.setText("");
		comboCarType.setSelectedIndex(0);
		txtLicense.setText("");
	}

	private void refreshTable() {
		DefaultTableModel model = (DefaultTableModel) tbCar.getModel();
		model.setRowCount(0);

		fillTableCar();
		clearFields();
	}
}
