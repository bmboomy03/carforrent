import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;

import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JTable;
import javax.swing.JScrollPane;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class RantalHistory extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtID;
	private JTextField txtFirstname;
	private JTextField txtLastname;
	private JTable tbCustomer;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					RantalHistory frame = new RantalHistory();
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
	public RantalHistory() {
		setTitle("rantal history ");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 776, 430);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);

		JLabel lblNewLabel = new JLabel("Rantal History ");
		lblNewLabel.setBounds(270, 25, 171, 25);
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 20));
		contentPane.add(lblNewLabel);

		JLabel lblNewLabel_1 = new JLabel("ID");
		lblNewLabel_1.setBounds(230, 80, 46, 14);
		contentPane.add(lblNewLabel_1);

		JLabel lblNewLabel_2 = new JLabel("Firstname");
		lblNewLabel_2.setBounds(230, 105, 79, 14);
		contentPane.add(lblNewLabel_2);

		JLabel lblNewLabel_3 = new JLabel("Lastname");
		lblNewLabel_3.setBounds(230, 139, 72, 14);
		contentPane.add(lblNewLabel_3);

		txtID = new JTextField();
		txtID.setBounds(312, 77, 86, 20);
		contentPane.add(txtID);
		txtID.setColumns(10);

		txtFirstname = new JTextField();
		txtFirstname.setBounds(312, 105, 86, 20);
		contentPane.add(txtFirstname);
		txtFirstname.setColumns(10);

		txtLastname = new JTextField();
		txtLastname.setBounds(312, 136, 86, 20);
		contentPane.add(txtLastname);
		txtLastname.setColumns(10);

		JButton btnDelete = new JButton("Delete");
		btnDelete.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				deleteCustomer();
			}
		});
		btnDelete.setBounds(252, 181, 89, 23);
		contentPane.add(btnDelete);

		JButton btnUpdate = new JButton("Update");
		btnUpdate.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				updateCustomer();
			}
		});
		btnUpdate.setBounds(369, 181, 89, 23);
		contentPane.add(btnUpdate);

		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(25, 246, 713, 137);
		contentPane.add(scrollPane);

		tbCustomer = new JTable();
		tbCustomer.setFont(new Font("TH SarabunPSK", Font.BOLD, 18));
		scrollPane.setViewportView(tbCustomer);

		tbCustomer.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				super.mouseClicked(e);
				JTable source = (JTable) e.getSource();
				int row = source.rowAtPoint(e.getPoint());
				// int column = source.columnAtPoint( e.getPoint() );
				String s = source.getModel().getValueAt(row, 0) + "";
				System.out.println(s);

				txtID.setText((String) retrieveData().get(row).getId());
				txtFirstname.setText((String) retrieveData().get(row).getFname());
				txtLastname.setText((String) retrieveData().get(row).getLname());

			}
		});

		DefaultTableModel model = (DefaultTableModel) tbCustomer.getModel();
		model.addColumn("ID");
		model.addColumn("Firstname");
		model.addColumn("Lastname");
		model.addColumn("Tel");
		model.addColumn("Customer_type");
		model.addColumn("Car_brand");
		model.addColumn("Car_license");
		model.addColumn("Car_price");
		model.addColumn("Total");

		fillTableCustomer();

	}

	public ArrayList<RantalData> retrieveData() {
		ArrayList<RantalData> allcustomer = new ArrayList<RantalData>();
		try {
			Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/carforrent", "root", "");
			Statement statement = connection.createStatement();
			ResultSet rs = statement.executeQuery(
					"SELECT * FROM customer INNER JOIN customer_type ON customer.ct_id = customer_type.ct_id INNER JOIN manage ON customer.cust_id = manage.cust_id INNER JOIN car ON manage.car_id = car.car_id order by customer.cust_id ASC");

			RantalData customer;
			while (rs.next()) {
				System.out.println(rs.getString(1));
				customer = new RantalData(rs.getString("cust_id").toString(), rs.getString("cust_fname").toString(),
						rs.getString("cust_lname").toString(), rs.getString("cust_tel").toString(),
						rs.getString("ct_name").toString(), rs.getString("car_brand").toString(),
						rs.getString("car_license").toString(), rs.getString("car_price").toString());
				allcustomer.add(customer);
			}
		} catch (Exception e) {
			System.out.println("Error...." + e);
		}
		return allcustomer;
	}

	public void fillTableCustomer() {
		ArrayList<RantalData> allcustomer = retrieveData();
		DefaultTableModel model = (DefaultTableModel) tbCustomer.getModel();
		for (int i = 0; i < allcustomer.size(); i++) {
			Object[] row = new Object[9];
			row[0] = allcustomer.get(i).getId();
			row[1] = allcustomer.get(i).getFname();
			row[2] = allcustomer.get(i).getLname();
			row[3] = allcustomer.get(i).getTel();
			row[4] = allcustomer.get(i).getCt_name();
			row[5] = allcustomer.get(i).getCar_brand();
			row[6] = allcustomer.get(i).getCar_license();
			row[7] = allcustomer.get(i).getCar_price();
			if (allcustomer.get(i).getCt_name().equals("Private")) {
				row[8] = Double.parseDouble(allcustomer.get(i).getCar_price()) * 1;
			} else if (allcustomer.get(i).getCt_name().equals("Business")) {
				row[8] = Double.parseDouble(allcustomer.get(i).getCar_price()) * 0.85;
			}
			model.addRow(row);
		}
	}

	private void deleteCustomer() {
		try {
			ConnectionDB con = new ConnectionDB();
			Connection conn = con.Connect();

			String sql = "DELETE FROM manage WHERE cust_id=? ";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setString(1, txtID.getText().toString());
			int result = ps.executeUpdate();
			if (result >= 1) {
				JOptionPane.showMessageDialog(null, "Deleted Successfully....");
				txtID.setText("");

				DefaultTableModel model = (DefaultTableModel) tbCustomer.getModel();
				model.setRowCount(0);

				fillTableCustomer();
			} else {
				JOptionPane.showMessageDialog(null, "Deleted fail.....");
			}
			conn.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void updateCustomer() {
		try {
			ConnectionDB con = new ConnectionDB();
			Connection conn = con.Connect();

			String sql = "UPDATE customer SET cust_fname=?,cust_lname=? WHERE cust_id=?";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setString(1, txtFirstname.getText().toString());
			ps.setString(2, txtLastname.getText().toString());
			ps.setString(3, txtID.getText().toString());

			int result = ps.executeUpdate();
			if (result >= 1) {

				JOptionPane.showMessageDialog(null, "Updated Successfully....");
				DefaultTableModel dm = (DefaultTableModel) tbCustomer.getModel();
				dm.getDataVector().removeAllElements();
				dm.fireTableDataChanged();
				fillTableCustomer();

			}
			conn.close();

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
