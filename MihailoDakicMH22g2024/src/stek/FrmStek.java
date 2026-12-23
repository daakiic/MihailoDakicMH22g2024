package stek;

import java.awt.Dimension;
import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.BorderLayout;
import javax.swing.JButton;
import java.awt.Color;
import java.awt.GridBagLayout;
import java.awt.GridBagConstraints;
import java.awt.Insets;
import javax.swing.JTextField;
import java.awt.Font;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.SwingConstants;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class FrmStek extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					FrmStek frame = new FrmStek();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public FrmStek() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 800, 600);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));
		
		JPanel North = new JPanel();
		contentPane.add(North, BorderLayout.NORTH);
		GridBagLayout gbl_North = new GridBagLayout();
		gbl_North.columnWidths = new int[]{276, 237, 0, 0};
		gbl_North.rowHeights = new int[]{0, 37, 0, 0};
		gbl_North.columnWeights = new double[]{0.0, 0.0, 0.0, Double.MIN_VALUE};
		gbl_North.rowWeights = new double[]{0.0, 0.0, 0.0, Double.MIN_VALUE};
		North.setLayout(gbl_North);
		
		JLabel lblStudentGrupa = new JLabel("Student - grupa A");
		lblStudentGrupa.setFont(new Font("Dialog", Font.BOLD, 27));
		GridBagConstraints gbc_lblStudentGrupa = new GridBagConstraints();
		gbc_lblStudentGrupa.insets = new Insets(0, 0, 5, 5);
		gbc_lblStudentGrupa.anchor = GridBagConstraints.NORTHWEST;
		gbc_lblStudentGrupa.gridx = 1;
		gbc_lblStudentGrupa.gridy = 1;
		North.add(lblStudentGrupa, gbc_lblStudentGrupa);
		
		JPanel South = new JPanel();
		contentPane.add(South, BorderLayout.SOUTH);
		GridBagLayout gbl_South = new GridBagLayout();
		gbl_South.columnWidths = new int[]{0, 0};
		gbl_South.rowHeights = new int[]{0, 0};
		gbl_South.columnWeights = new double[]{1.0, Double.MIN_VALUE};
		gbl_South.rowWeights = new double[]{0.0, Double.MIN_VALUE};
		South.setLayout(gbl_South);
		
		JLabel lblNewLabel = new JLabel("Studenata u listi: 0                                                                                                                                                                                                                               ");
		lblNewLabel.setHorizontalAlignment(SwingConstants.LEFT);
		GridBagConstraints gbc_lblNewLabel = new GridBagConstraints();
		gbc_lblNewLabel.gridx = 0;
		gbc_lblNewLabel.gridy = 0;
		South.add(lblNewLabel, gbc_lblNewLabel);
		
		JPanel West = new JPanel();
		contentPane.add(West, BorderLayout.WEST);
		
		JButton btnAdd = new JButton("Dodaj");
		btnAdd.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
			}
		});
		West.add(btnAdd);
		
		JPanel East = new JPanel();
		contentPane.add(East, BorderLayout.EAST);
		
		JButton btnUkloni = new JButton("Ukloni");
		East.add(btnUkloni);
		
		JPanel Center = new JPanel();
		Center.setBackground(Color.ORANGE);
		contentPane.add(Center, BorderLayout.CENTER);
		GridBagLayout gbl_Center = new GridBagLayout();
		gbl_Center.columnWidths = new int[]{0, 0};
		gbl_Center.rowHeights = new int[]{0, 0};
		gbl_Center.columnWeights = new double[]{1.0, Double.MIN_VALUE};
		gbl_Center.rowWeights = new double[]{1.0, Double.MIN_VALUE};
		Center.setLayout(gbl_Center);
		
		JList list = new JList();
		list.setBackground(Color.LIGHT_GRAY);
		GridBagConstraints gbc_list = new GridBagConstraints();
		gbc_list.fill = GridBagConstraints.BOTH;
		gbc_list.gridx = 0;
		gbc_list.gridy = 0;
		Center.add(list, gbc_list);

	}

}
