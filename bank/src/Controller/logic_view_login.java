
package Controller;
import View.view_bank;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;

import javax.swing.JOptionPane;

import Model.user;
import Model.userDAO;
import View.view_bank;
import View.view_login;

public class logic_view_login implements ActionListener{
	private view_login vl;

	public logic_view_login(view_login vl) {
		super();
		this.vl = vl;
		this.vl.btn_ok.addActionListener(this);
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		if(e.getSource()==vl.btn_ok) {
			validate(
					vl.txt_user.getText(),getEchoPSW()
					);
			
		}
	}
	/**
	 * Método para validar las credenciales de usuario
	 * @param c
	 * @return
	 */
	
	private boolean validate(String...c) {
		try {
			user u=new userDAO().getDataUser();
			if(u.getUser().equals(c[0])) {
				if(u.getPsw().equals(c[1])) {
					vl.setVisible(false);
				JOptionPane.showConfirmDialog(vl, "BIENVENIDO!!","LOGIN",JOptionPane.WARNING_MESSAGE);
				view_bank vb = new view_bank();
				new logic_new_bank(vb);
				vb.setVisible(true);
				return true;
			}
			
		}
		 JOptionPane.showMessageDialog(vl,"Credenciales Incorrectas","LOGIN",JOptionPane.WARNING_MESSAGE);
		} catch (IOException e) {
			JOptionPane.showMessageDialog(vl, "Fuente desconocida","LOGIN",JOptionPane.ERROR_MESSAGE);
			
		}
		return false;
		
	}
	private String getEchoPSW() {
		String psw="";
		for(char c:vl.txt_psw.getPassword()) {
			psw+=String.valueOf(c);	
		}
		return psw;
	}

}