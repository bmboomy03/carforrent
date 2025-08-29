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
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JTable;
import javax.swing.JScrollPane;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;

public class CustomerForm extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtID;
	private JTextField txtFirstname;
	private JTextField txtLastname;
	private JTable tbCustomer;
	private JComboBox<String> comboCustType = new JComboBox<>();
	private JTextField txtTel;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					CustomerForm frame = new CustomerForm();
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
	public CustomerForm() {
		setTitle("customer form");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 503, 446);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);

		JLabel lblNewLabel = new JLabel("Customer Form");
		lblNewLabel.setBounds(186, 0, 162, 25);
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 20));
		contentPane.add(lblNewLabel);

		JLabel lblNewLabel_1 = new JLabel("ID");
		lblNewLabel_1.setBounds(35, 47, 46, 14);
		contentPane.add(lblNewLabel_1);

		JLabel lblNewLabel_2 = new JLabel("Firstname");
		lblNewLabel_2.setBounds(35, 77, 79, 14);
		contentPane.add(lblNewLabel_2);

		JLabel lblNewLabel_3 = new JLabel("Lastname");
		lblNewLabel_3.setBounds(35, 111, 72, 14);
		contentPane.add(lblNewLabel_3);

		txtID = new JTextField();
		txtID.setBounds(137, 45, 122, 20);
		contentPane.add(txtID);
		txtID.setColumns(10);

		txtFirstname = new JTextField();
		txtFirstname.setBounds(137, 75, 122, 20);
		contentPane.add(txtFirstname);
		txtFirstname.setColumns(10);

		txtLastname = new JTextField();
		txtLastname.setBounds(137, 109, 122, 20);
		contentPane.add(txtLastname);
		txtLastname.setColumns(10);

		JButton btnDelete = new JButton("Delete");
		btnDelete.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				deleteCustomer();
			}
		});
		btnDelete.setBounds(362, 137, 89, 23);
		contentPane.add(btnDelete);

		JButton btnUpdate = new JButton("Update");
		btnUpdate.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				updateCustomer();
			}
		});
		btnUpdate.setBounds(362, 101, 89, 23);
		contentPane.add(btnUpdate);

		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(24, 251, 452, 137);
		contentPane.add(scrollPane);

		tbCustomer = new JTable();
		scrollPane.setViewportView(tbCustomer);

		JButton btnInsert = new JButton("Insert");
		btnInsert.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				insertdata();
			}
		});
		btnInsert.setBounds(362, 66, 89, 25);
		contentPane.add(btnInsert);

		JLabel lblNewLabel_4 = new JLabel("Customer_type");
		lblNewLabel_4.setBounds(36, 172, 91, 13);
		contentPane.add(lblNewLabel_4);

		comboCustType.setModel(new DefaultComboBoxModel(new String[] { "--No--", "1. Private", "2. Bussiness" }));////////////////////
		comboCustType.setBounds(137, 168, 122, 21);
		contentPane.add(comboCustType);

		JLabel lblNewLabel_5 = new JLabel("Tel");
		lblNewLabel_5.setBounds(35, 142, 45, 13);
		contentPane.add(lblNewLabel_5);

		txtTel = new JTextField();
		txtTel.setBounds(137, 139, 122, 19);
		contentPane.add(txtTel);
		txtTel.setColumns(10);

		JButton btnRefresh = new JButton("Refresh");
		btnRefresh.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				refreshTable();
			}
		});
		btnRefresh.setBounds(385, 220, 91, 21);
		contentPane.add(btnRefresh);

		JButton btnSelect = new JButton("Select");
		btnSelect.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				searchCustomer();
			}
		});
		btnSelect.setBounds(362, 170, 89, 21);
		contentPane.add(btnSelect);

		tbCustomer.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				super.mouseClicked(e);
				JTable source = (JTable) e.getSource();
				int row = source.rowAtPoint(e.getPoint());

				txtID.setText((String) tbCustomer.getValueAt(row, 0));
				txtFirstname.setText((String) tbCustomer.getValueAt(row, 1));
				txtLastname.setText((String) tbCustomer.getValueAt(row, 2));
				txtTel.setText((String) tbCustomer.getValueAt(row, 3));
				comboCustType.setSelectedItem((String) tbCustomer.getValueAt(row, 4));
			}
		});

		DefaultTableModel model = (DefaultTableModel) tbCustomer.getModel();
		model.addColumn("ID");
		model.addColumn("Firstname");
		model.addColumn("Lastname");
		model.addColumn("Tel");
		model.addColumn("Customer_type");

		fillTableCustomer();

	}

	public ArrayList<CustomerData> retrieveData() {
		ArrayList<CustomerData> allcustomer = new ArrayList<CustomerData>();
		try {
			Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/carforrent", "root", "");
			Statement statement = connection.createStatement();
			ResultSet rs = statement.executeQuery(
					"SELECT * FROM customer INNER JOIN customer_type ON customer.ct_id = customer_type.ct_id ORDER BY cust_id");

			CustomerData customer;
			while (rs.next()) {
				System.out.println(rs.getString(1));
				customer = new CustomerData(rs.getString("cust_id").toString(), rs.getString("cust_fname").toString(),
						rs.getString("cust_lname").toString(), rs.getString("cust_tel").toString(),
						rs.getString("ct_name").toString());
				allcustomer.add(customer);
			}
		} catch (Exception e) {
			System.out.println("Error...." + e);
		}
		return allcustomer;
	}

	public void fillTableCustomer() {
		ArrayList<CustomerData> allcustomer = retrieveData();
		DefaultTableModel model = (DefaultTableModel) tbCustomer.getModel();
		Object[] row = new Object[7];
		for (int i = 0; i < allcustomer.size(); i++) {
			row[0] = allcustomer.get(i).getId();
			row[1] = allcustomer.get(i).getFname();
			row[2] = allcustomer.get(i).getLname();
			row[3] = allcustomer.get(i).getTel();
			row[4] = allcustomer.get(i).getCt_name();

			model.addRow(row);

		}

	}

	private void deleteCustomer() {
		try {
			ConnectionDB con = new ConnectionDB();
			Connection conn = con.Connect();

			String sql = "DELETE FROM customer WHERE cust_id=? ";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setString(1, txtID.getText().toString());
			int result = ps.executeUpdate();
			if (result >= 1) {
				JOptionPane.showMessageDialog(null, "Deleted Successfully....");
				txtID.setText("");
				DefaultTableModel dm = (DefaultTableModel) tbCustomer.getModel();
				dm.getDataVector().removeAllElements();
				dm.fireTableDataChanged();
				fillTableCustomer();
				// ClearData();
			} else
				JOptionPane.showMessageDialog(null, "Deleted fail.....");
			conn.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void updateCustomer() {
		try {
			ConnectionDB con = new ConnectionDB();
			Connection conn = con.Connect();

			String sql = "UPDATE customer SET cust_fname=?, cust_lname=?, cust_tel=?, ct_id=? WHERE cust_id=?";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setString(1, txtFirstname.getText().toString());
			ps.setString(2, txtLastname.getText().toString());
			ps.setString(3, txtTel.getText().toString());
			ps.setString(4, ((String) comboCustType.getSelectedItem()).substring(0, 1));
			ps.setString(5, txtID.getText().toString());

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

	public void insertdata() {
		ConnectionDB con = new ConnectionDB();
		Connection conn = con.Connect();
		PreparedStatement pst;

		String id, fname, lname, Tel, CtID;
		id = txtID.getText();
		fname = txtFirstname.getText();
		lname = txtLastname.getText();
		Tel = txtTel.getText();
		CtID = ((String) comboCustType.getSelectedItem()).substring(0, 1);

		try {
			pst = conn.prepareStatement(
					"INSERT INTO customer(cust_id, cust_fname, cust_lname, cust_tel, ct_id) VALUES (?, ?, ?, ?, ?)");
			pst.setString(1, id);
			pst.setString(2, fname);
			pst.setString(3, lname);
			pst.setString(4, Tel);
			pst.setString(5, CtID);

			pst.executeUpdate();
			JOptionPane.showMessageDialog(null, "Record Added!");
		} catch (SQLException e1) {
			e1.printStackTrace();
		}
	}

	private void searchCustomer() {
		String id = txtID.getText().trim();
		String firstname = txtFirstname.getText().trim();
		String lastname = txtLastname.getText().trim();
		String tel = txtTel.getText().trim();
		String selectedCustomerType = (String) comboCustType.getSelectedItem();

		ArrayList<CustomerData> searchResults = new ArrayList<>();

		try {
			Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/carforrent", "root", "");
			Statement statement = connection.createStatement();

			String query = "SELECT * FROM customer INNER JOIN customer_type ON customer.ct_id = customer_type.ct_id WHERE ";

			if (!id.isEmpty()) {
				query += "cust_id LIKE '" + id + "%' AND ";
			}
			if (!firstname.isEmpty()) {
				query += "cust_fname LIKE '%" + firstname + "%' AND ";
			}
			if (!lastname.isEmpty()) {
				query += "cust_lname LIKE '%" + lastname + "%' AND ";
			}
			if (!tel.isEmpty()) {
				query += "cust_tel LIKE '%" + tel + "%' AND ";
			}
			if (!selectedCustomerType.equals("--No--")) {
				String typeIndex = selectedCustomerType.substring(0, 1);
				query += "customer_type.ct_id = " + typeIndex + " AND ";
			}

			if (query.endsWith("AND ")) {
				query = query.substring(0, query.length() - 4);
			}

			ResultSet rs = statement.executeQuery(query);

			while (rs.next()) {
				CustomerData customer = new CustomerData(rs.getString("cust_id").toString(),
						rs.getString("cust_fname").toString(), rs.getString("cust_lname").toString(),
						rs.getString("cust_tel").toString(), rs.getString("ct_name").toString());
				searchResults.add(customer);
			}

			DefaultTableModel model = (DefaultTableModel) tbCustomer.getModel();
			model.setRowCount(0);

			for (CustomerData customer : searchResults) {
				Object[] row = { customer.getId(), customer.getFname(), customer.getLname(), customer.getTel(),
						customer.getCt_name() };
				model.addRow(row);
			}

			connection.close();
		} catch (SQLException ex) {
			ex.printStackTrace();
		}
	}

	private void clearFields() {
		txtID.setText("");
		txtFirstname.setText("");
		txtLastname.setText("");
		txtTel.setText("");
		comboCustType.setSelectedIndex(0);
	}

	private void refreshTable() {
		DefaultTableModel model = (DefaultTableModel) tbCustomer.getModel();
		model.setRowCount(0);

		fillTableCustomer();
		clearFields();
	}

}
