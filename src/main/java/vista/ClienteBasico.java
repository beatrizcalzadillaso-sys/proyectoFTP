package vista;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.SpringLayout;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JTextArea;
import javax.swing.JList;
import javax.swing.border.BevelBorder;
import javax.swing.border.LineBorder;
import java.awt.Color;

public class ClienteBasico extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private final JLabel lbl_User = new JLabel("Usuario:");
	private JTextField tf_User;
	private JTextField tf_Key;
	private JTextField tf_Serv;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ClienteBasico frame = new ClienteBasico();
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
	public ClienteBasico() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 535, 410);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		SpringLayout sl_contentPane = new SpringLayout();
		sl_contentPane.putConstraint(SpringLayout.NORTH, lbl_User, 10, SpringLayout.NORTH, contentPane);
		sl_contentPane.putConstraint(SpringLayout.WEST, lbl_User, 10, SpringLayout.WEST, contentPane);
		contentPane.setLayout(sl_contentPane);
		contentPane.add(lbl_User);
		
		JLabel lbl_Clave = new JLabel("Clave:");
		sl_contentPane.putConstraint(SpringLayout.NORTH, lbl_Clave, 41, SpringLayout.SOUTH, lbl_User);
		sl_contentPane.putConstraint(SpringLayout.EAST, lbl_Clave, 0, SpringLayout.EAST, lbl_User);
		contentPane.add(lbl_Clave);
		
		tf_User = new JTextField();
		sl_contentPane.putConstraint(SpringLayout.NORTH, tf_User, -3, SpringLayout.NORTH, lbl_User);
		sl_contentPane.putConstraint(SpringLayout.WEST, tf_User, 6, SpringLayout.EAST, lbl_User);
		contentPane.add(tf_User);
		tf_User.setColumns(10);
		
		tf_Key = new JTextField();
		sl_contentPane.putConstraint(SpringLayout.NORTH, tf_Key, -3, SpringLayout.NORTH, lbl_Clave);
		sl_contentPane.putConstraint(SpringLayout.WEST, tf_Key, 6, SpringLayout.EAST, lbl_Clave);
		contentPane.add(tf_Key);
		tf_Key.setColumns(10);
		
		JLabel lbl_Serv = new JLabel("Servidor FTP:");
		sl_contentPane.putConstraint(SpringLayout.NORTH, lbl_Serv, 0, SpringLayout.NORTH, lbl_User);
		contentPane.add(lbl_Serv);
		
		tf_Serv = new JTextField();
		sl_contentPane.putConstraint(SpringLayout.EAST, lbl_Serv, -10, SpringLayout.WEST, tf_Serv);
		sl_contentPane.putConstraint(SpringLayout.NORTH, tf_Serv, -3, SpringLayout.NORTH, lbl_User);
		sl_contentPane.putConstraint(SpringLayout.EAST, tf_Serv, -35, SpringLayout.EAST, contentPane);
		contentPane.add(tf_Serv);
		tf_Serv.setColumns(10);
		
		JButton btn_Connect = new JButton("Connectar");
		sl_contentPane.putConstraint(SpringLayout.NORTH, btn_Connect, -6, SpringLayout.NORTH, lbl_Clave);
		sl_contentPane.putConstraint(SpringLayout.WEST, btn_Connect, 180, SpringLayout.EAST, tf_Key);
		sl_contentPane.putConstraint(SpringLayout.EAST, btn_Connect, 0, SpringLayout.EAST, tf_Serv);
		contentPane.add(btn_Connect);
		
		JButton btn_Upload = new JButton("Subir");
		sl_contentPane.putConstraint(SpringLayout.NORTH, btn_Upload, 28, SpringLayout.SOUTH, btn_Connect);
		sl_contentPane.putConstraint(SpringLayout.SOUTH, btn_Upload, -221, SpringLayout.SOUTH, contentPane);
		sl_contentPane.putConstraint(SpringLayout.EAST, btn_Upload, -35, SpringLayout.EAST, contentPane);
		contentPane.add(btn_Upload);
		
		JButton btn_Descargar = new JButton("Descargar");
		sl_contentPane.putConstraint(SpringLayout.NORTH, btn_Descargar, 20, SpringLayout.SOUTH, btn_Upload);
		sl_contentPane.putConstraint(SpringLayout.SOUTH, btn_Descargar, -166, SpringLayout.SOUTH, contentPane);
		sl_contentPane.putConstraint(SpringLayout.WEST, btn_Upload, 0, SpringLayout.WEST, btn_Descargar);
		sl_contentPane.putConstraint(SpringLayout.WEST, btn_Descargar, 5, SpringLayout.WEST, tf_Serv);
		sl_contentPane.putConstraint(SpringLayout.EAST, btn_Descargar, 0, SpringLayout.EAST, tf_Serv);
		contentPane.add(btn_Descargar);
		
		JButton btn_Salir = new JButton("Salir");
		sl_contentPane.putConstraint(SpringLayout.NORTH, btn_Salir, 222, SpringLayout.NORTH, contentPane);
		sl_contentPane.putConstraint(SpringLayout.WEST, btn_Salir, 0, SpringLayout.WEST, btn_Descargar);
		sl_contentPane.putConstraint(SpringLayout.SOUTH, btn_Salir, 57, SpringLayout.SOUTH, btn_Descargar);
		sl_contentPane.putConstraint(SpringLayout.EAST, btn_Salir, 0, SpringLayout.EAST, tf_Serv);
		contentPane.add(btn_Salir);
		
		JLabel lbl_Error = new JLabel("");
		sl_contentPane.putConstraint(SpringLayout.WEST, lbl_Error, 20, SpringLayout.WEST, contentPane);
		sl_contentPane.putConstraint(SpringLayout.SOUTH, lbl_Error, -10, SpringLayout.SOUTH, contentPane);
		contentPane.add(lbl_Error);
		
		JList jl_Archivos = new JList();
		jl_Archivos.setBorder(new LineBorder(new Color(0, 0, 0)));
		sl_contentPane.putConstraint(SpringLayout.NORTH, jl_Archivos, 38, SpringLayout.SOUTH, tf_Key);
		sl_contentPane.putConstraint(SpringLayout.WEST, jl_Archivos, 329, SpringLayout.WEST, tf_User);
		sl_contentPane.putConstraint(SpringLayout.SOUTH, jl_Archivos, -52, SpringLayout.SOUTH, contentPane);
		sl_contentPane.putConstraint(SpringLayout.EAST, jl_Archivos, -331, SpringLayout.WEST, btn_Upload);
		contentPane.add(jl_Archivos);

	}
}
