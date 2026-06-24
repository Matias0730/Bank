package View;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import Controller.logic_view_login;

import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JPasswordField;
import javax.swing.JButton;

public class view_login extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	public JTextField txt_user;
	public JPasswordField txt_psw;
	public JButton btn_ok;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					view_login frame = new view_login();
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
	public view_login() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 486, 188);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("USUARIO:");
		lblNewLabel.setBounds(33, 50, 100, 13);
		contentPane.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("CONTRASEÑA:");
		lblNewLabel_1.setBounds(10, 70, 123, 12);
		contentPane.add(lblNewLabel_1);
		
		txt_user = new JTextField();
		txt_user.setBounds(114, 47, 106, 18);
		contentPane.add(txt_user);
		txt_user.setColumns(10);
		
		txt_psw = new JPasswordField();
		txt_psw.setBounds(114, 67, 107, 18);
		contentPane.add(txt_psw);
		
		btn_ok = new JButton("INICIAR");
		btn_ok.setBounds(103, 96, 84, 20);
		contentPane.add(btn_ok);
		
		new logic_view_login(this);

	}
}