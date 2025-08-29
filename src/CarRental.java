import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import javax.swing.DefaultComboBoxModel;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class CarRental extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtCustID;
	private JComboBox<String> comboCarType;
	private JScrollPane scrollPane;
	private JTable tbCar;
	private Connection connection;
	private JTextField txtCarID;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					CarRental frame = new CarRental();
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
	public CarRental() {
		setTitle("car rental");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 601, 414);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		JLabel lblNewLabel = new JLabel("Customer ID");
		lblNewLabel.setBounds(218, 330, 73, 13);
		contentPane.add(lblNewLabel);

		txtCustID = new JTextField();
		txtCustID.setBounds(301, 327, 96, 19);
		contentPane.add(txtCustID);
		txtCustID.setColumns(10);

		JLabel lblNewLabel_1 = new JLabel("Car Type");
		lblNewLabel_1.setBounds(10, 34, 56, 13);
		contentPane.add(lblNewLabel_1);

		comboCarType = new JComboBox<>();
		comboCarType.setFont(new Font("TH SarabunPSK", Font.BOLD, 18));
		comboCarType.setModel(new DefaultComboBoxModel<String>(new String[] { "เลือกข้อมูล", "1. ขนาดเล็ก",
				"2. ขนาดกลาง", "3. ขนาดใหญ่", "4. SUV", "5. MPV", "6. Luxury" }));
		comboCarType.setBounds(75, 28, 96, 21);
		contentPane.add(comboCarType);

		scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 73, 567, 207);
		contentPane.add(scrollPane);

		tbCar = new JTable();
		tbCar.setFont(new Font("TH SarabunPSK", Font.BOLD, 18));
		scrollPane.setViewportView(tbCar);

		JButton btnNewButton = new JButton("Select");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				searchCar();
			}
		});
		btnNewButton.setBounds(218, 30, 85, 21);
		contentPane.add(btnNewButton);

		JLabel lblNewLabel_2 = new JLabel("Car ID");
		lblNewLabel_2.setBounds(30, 330, 45, 13);
		contentPane.add(lblNewLabel_2);

		txtCarID = new JTextField();
		txtCarID.setBounds(86, 327, 96, 19);
		contentPane.add(txtCarID);
		txtCarID.setColumns(10);

		JButton btnNewButton_1 = new JButton("Insert");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				insertdata();
			}
		});
		btnNewButton_1.setBounds(455, 323, 85, 21);
		contentPane.add(btnNewButton_1);

		tbCar.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				super.mouseClicked(e);
				JTable source = (JTable) e.getSource();
				int row = source.rowAtPoint(e.getPoint());
				txtCarID.setText((String) tbCar.getValueAt(row, 0));
				comboCarType.setSelectedItem((String) tbCar.getValueAt(row, 7));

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

	private void searchCar() {

		String carType = comboCarType.getSelectedItem().toString();

		ArrayList<CarData> searchResults = new ArrayList<>();

		try {
			Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/carforrent", "root", "");
			Statement statement = connection.createStatement();

			String query = "SELECT * FROM car INNER JOIN car_type ON car.car_type_id = car_type.car_type_id WHERE 1=1 ";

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

	public void insertdata() {
		ConnectionDB con = new ConnectionDB();
		Connection conn = con.Connect();
		PreparedStatement pst;

		String Carid, Custid;
		Carid = txtCarID.getText();
		Custid = txtCustID.getText();

		try {
			pst = conn.prepareStatement("INSERT INTO manage(car_id, cust_id) VALUES (?, ?)");
			pst.setString(1, Carid);
			pst.setString(2, Custid);

			pst.executeUpdate();
			JOptionPane.showMessageDialog(null, "Record Added!");
		} catch (SQLException e1) {
			e1.printStackTrace();
		}
	}
}
