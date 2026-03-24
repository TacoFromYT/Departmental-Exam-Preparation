package cozo;

import java.awt.*;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.table.DefaultTableModel;

public class Home extends JFrame {
	
	DefaultTableModel model;
	private final String file = "report.txt";
	private JTable table;
	
	public Home() {
		setSize(1000, 750);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setTitle("Facebook");
		setResizable(false);
		
		setLayout(new BorderLayout());
		
		Border emptyBorder = BorderFactory.createEmptyBorder(20, 20, 20, 20);
		
		JPanel west = new JPanel(new GridLayout(1, 5, 5, 5));
		west.setBorder(emptyBorder);
		JButton btnAdd = new JButton("Add");
		JButton btnLoad = new JButton("Load");
		JButton btnUpdate = new JButton("Update");
		JButton btnDelete = new JButton("Delete");
		JButton btnExit = new JButton("Exit");
		west.add(btnAdd);
		west.add(btnLoad);
		west.add(btnUpdate);
		west.add(btnDelete);
		west.add(btnExit);
		add(west, BorderLayout.SOUTH);
		
		String[] columnName = {"First Name", "Last Name", "Contact Number", "Birthday"};
		
		model = new DefaultTableModel(columnName, 0) {
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};
		
		table = new JTable(model);
		table.getTableHeader().setReorderingAllowed(false);
		add(new JScrollPane(table), BorderLayout.CENTER);
		
		btnAdd.addActionListener(e ->{
			JFrame addFrame = new JFrame("Add Record");
			addFrame.setSize(400, 400);
			addFrame.setLayout(new GridLayout(5, 2, 5, 5));
			addFrame.setLocationRelativeTo(null);
			
			JTextField firstName = new JTextField();
			JTextField lastName = new JTextField();
			JTextField contactNumber = new JTextField();
			JTextField birthday = new JTextField();
			
			addFrame.add(new JLabel("First Name:"));
			addFrame.add(firstName);
			addFrame.add(new JLabel("Last Name:"));
			addFrame.add(lastName);
			addFrame.add(new JLabel("Contact Number:"));
			addFrame.add(contactNumber);
			addFrame.add(new JLabel("Birthday:"));
			addFrame.add(birthday);
			
			JButton submit = new JButton("Submit");
			JButton cancel = new JButton("Cancel");
			
			addFrame.add(submit);
			addFrame.add(cancel);
			
			addFrame.setVisible(true);
			
			submit.addActionListener(a ->{
				
				if(firstName.getText().isEmpty() || 
						lastName.getText().isEmpty() || 
						contactNumber.getText().isEmpty() || 
						birthday.getText().isEmpty()) {
					JOptionPane.showMessageDialog(null, "Fill up all fields");
				}
				
				String[] data = {firstName.getText(),
						lastName.getText(), 
						contactNumber.getText(), 
						birthday.getText()
					};
				
				model.addRow(data);
				saveToFile(data[0], data[1], data[2], data[3]);
			});
		});
		
		btnLoad.addActionListener(e ->{
			loadRecord();
		});
		
		btnUpdate.addActionListener(e ->{
			
			JFrame updateFrame = new JFrame("Update Record");
			updateFrame.setSize(400, 400);
			updateFrame.setLayout(new GridLayout(5, 2, 5, 5));
			updateFrame.setLocationRelativeTo(null);
			
			int selectedRow = table.getSelectedRow();
			
			if(selectedRow == -1) {
				JOptionPane.showMessageDialog(this, "Please select a row");
				return;
			}
			
			JTextField[] fields = new JTextField[4];
			for(int i = 0; i < fields.length; i++) {
				fields[i] = new JTextField(model.getValueAt(selectedRow, i).toString());
			}
			
			updateFrame.add(new JLabel("First Name:"));
			updateFrame.add(fields[0]);
			updateFrame.add(new JLabel("Last Name:"));
			updateFrame.add(fields[1]);
			updateFrame.add(new JLabel("Contact Number:"));
			updateFrame.add(fields[2]);
			updateFrame.add(new JLabel("Birthday:"));
			updateFrame.add(fields[3]);
			
			
			JButton submit = new JButton("Submit");
			JButton cancel = new JButton("Cancel");
			
			updateFrame.add(submit);
			updateFrame.add(cancel);
			
			submit.addActionListener(o ->{
				
				if(fields[0].getText().isEmpty() || 
						fields[1].getText().isEmpty() || 
						fields[2].getText().isEmpty() || 
						fields[3].getText().isEmpty()) {
					JOptionPane.showMessageDialog(null, "Fill up all fields");
				}
				
				for(int i = 0; i < 4; i++) {
					model.setValueAt(fields[i].getText(), selectedRow, i);
					
				}

				saveTableToFile(model);
				
			});
			
			updateFrame.setVisible(true);
		});
		
		btnDelete.addActionListener(e -> {
			deleteRecord();
		});
	}
	public void saveToFile(String fName, String lName, String cNumber, String bDay) {
		try(BufferedWriter writer = new BufferedWriter(new FileWriter(file, true))){
			writer.write(String.format("%s,%s,%s,%s%n", fName, lName, cNumber, bDay));
		}catch(IOException ex) {
			ex.printStackTrace();
		}
	}
	
	public void saveTableToFile(DefaultTableModel model) {
		try(BufferedWriter writer = new BufferedWriter(new FileWriter(file))){
			for(int row = 0; row < model.getRowCount(); row++) {
				for(int column = 0; column < model.getColumnCount(); column++) {
					writer.write(model.getValueAt(row, column).toString());
					if(column < model.getColumnCount() - 1) {
						writer.write(",");
					}
				}
				writer.newLine();
			}
		}catch(IOException ex) {
			
		}
	}
	
	public void loadRecord() {
		String line;
		try (BufferedReader reader = new BufferedReader(new FileReader(file))){
			while((line = reader.readLine()) != null) {
				String[] data = line.split(",");
				model.addRow(data);
		}
		}catch(IOException ex) {
			ex.printStackTrace();
		}
	}

	public void deleteRecord() {
		
		int selectedRow = table.getSelectedRow();
		
		if(selectedRow == -1) {
			JOptionPane.showMessageDialog(this, "Please select a row");
			return;
		}
		
		int confirm = JOptionPane.showConfirmDialog(null, "Are you sure you want to delete this record?", "Message", JOptionPane.YES_NO_OPTION);
		
		if(confirm == JOptionPane.YES_OPTION) {
			model.removeRow(selectedRow);
			saveTableToFile(model);
			JOptionPane.showMessageDialog(null, "Successfully deleted!");
		}
	}
}