package cozo;

import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;

public class Frame extends JFrame implements ActionListener {
	
	private JButton submit;
	
	private JTextField username;
	private JPasswordField password ;
	
	public Frame() {
	
		setSize(400, 200);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setTitle("Facebook");
		setResizable(false);
		
		setLayout(new FlowLayout(FlowLayout.CENTER, 20, 20));
		
		username = new JTextField(20);
		username.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		password = new JPasswordField(20);
		
		add(new JLabel("Username: "));
		add(username);
		add(new JLabel("Password: "));
		add(password);
		
		submit = new JButton("Submit");
		
		add(submit);
		
		submit.addActionListener(this);
		
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		
		if(e.getSource() == submit) {
			if (username.getText().equals("123") && password.getText().equals("123")) {
				JOptionPane.showMessageDialog(null, "Logged in!", "Facebook", JOptionPane.INFORMATION_MESSAGE);
				dispose();
				new Home().setVisible(true);
			}
			else {
				JOptionPane.showMessageDialog(null, "Wrong credentials!", "Facebook", JOptionPane.ERROR_MESSAGE);
			}
		}
		
	}
	
}
