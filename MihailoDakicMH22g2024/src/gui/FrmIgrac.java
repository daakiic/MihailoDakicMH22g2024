package gui;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.BorderLayout;
import javax.swing.JLabel;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.GridBagLayout;
import java.awt.GridBagConstraints;
import java.awt.Insets;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JScrollBar;
import javax.swing.JScrollPane;
import javax.swing.JCheckBox;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import java.awt.Color;
import java.awt.Font;
import javax.swing.DefaultComboBoxModel;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class FrmIgrac extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textFieldInput;
	private final DefaultListModel<String> dlm = new DefaultListModel<String>();

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					FrmIgrac frame = new FrmIgrac();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public FrmIgrac() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 800, 500);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));

		JPanel panelNorth = new JPanel();
		panelNorth.setBackground(Color.GRAY);
		contentPane.add(panelNorth, BorderLayout.NORTH);

		JLabel lblNewLabel = new JLabel("Forma za dodavanje igraca");
		lblNewLabel.setFont(new Font("Dialog", Font.BOLD, 24));
		lblNewLabel.setBackground(Color.GRAY);
		panelNorth.add(lblNewLabel);

		JPanel panelSouth = new JPanel();
		panelSouth.setBackground(Color.GRAY);
		contentPane.add(panelSouth, BorderLayout.SOUTH);

		JButton btnAdd = new JButton("Dodavanje igraca");
		btnAdd.setFont(new Font("Dialog", Font.BOLD, 22));
		btnAdd.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				DlgIgrac dlg = new DlgIgrac();
				dlg.setVisible(true);
				if (dlg.isValid()) {
					String igrac = dlg.getTextFieldIme().getText() + " " + dlg.getTextFieldPrezime().getText();
					dlm.add(0, igrac);
				}
			}
		});
		panelSouth.add(btnAdd);

		JList<String> list = new JList<String>();
		JButton btnModify = new JButton("Izmena igraca");
		btnModify.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int selectedIndex = list.getSelectedIndex();
				if (selectedIndex == -1) {
//					Poziv ka statickoj metodi
					JOptionPane.showMessageDialog(null, "Nista nije selektovano iz liste");
				} else {
					String nazivIgraca = list.getSelectedValue().trim();
					String[] vrednosti = nazivIgraca.split(" ");
					System.out.println(vrednosti);
					try {
						String ime = vrednosti[0];
						String prezime = "";
						for (int i = 0; i < vrednosti.length; i++) {
							System.out.println(vrednosti[i]);
							if (i == 0)
								continue;
							prezime += vrednosti[i] + " ";
						}
						DlgIgrac dlg = new DlgIgrac();
						dlg.getTextFieldIme().setText(ime.trim());
						dlg.getTextFieldPrezime().setText(prezime.trim());
						dlg.setVisible(true);
						if (dlg.isValid()) {
							String modifikovano = dlg.getTextFieldIme().getText() + " "
									+ dlg.getTextFieldPrezime().getText();
							dlm.remove(selectedIndex);
							dlm.add(selectedIndex, modifikovano);
						}
					} catch (Exception e2) {
						JOptionPane.showMessageDialog(null, "Greska prilikom modfifikacije", "Greska",
								JOptionPane.WARNING_MESSAGE);
					}
				}
			}
		});
		btnModify.setFont(new Font("Dialog", Font.BOLD, 22));
		panelSouth.add(btnModify);

		JPanel panelCenter = new JPanel();
		panelCenter.setBackground(Color.LIGHT_GRAY);
		contentPane.add(panelCenter, BorderLayout.CENTER);
		GridBagLayout gbl_panelCenter = new GridBagLayout();
		gbl_panelCenter.columnWidths = new int[] { 40, 20, 0, 20, 0, 20, 40, 0 };
		gbl_panelCenter.rowHeights = new int[] { 40, 0, 20, 0, 20, 0, 20, 0, 20, 0, 40, 0 };
		gbl_panelCenter.columnWeights = new double[] { 0.0, 1.0, 0.0, 1.0, 0.0, 1.0, 0.0, Double.MIN_VALUE };
		gbl_panelCenter.rowWeights = new double[] { 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0,
				Double.MIN_VALUE };
		panelCenter.setLayout(gbl_panelCenter);

		JButton btnMbape = new JButton("Kilijan Mbape");
		btnMbape.setFont(new Font("Dialog", Font.BOLD, 22));
		btnMbape.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				dlm.add(0, btnMbape.getText());
			}
		});
		GridBagConstraints gbc_btnMbape = new GridBagConstraints();
		gbc_btnMbape.fill = GridBagConstraints.HORIZONTAL;
		gbc_btnMbape.insets = new Insets(0, 0, 5, 5);
		gbc_btnMbape.gridx = 1;
		gbc_btnMbape.gridy = 1;
		panelCenter.add(btnMbape, gbc_btnMbape);

		JLabel lblMbape = new JLabel("Kilijan Mbape");
		lblMbape.setFont(new Font("Dialog", Font.BOLD, 22));
		GridBagConstraints gbc_lblMbape = new GridBagConstraints();
		gbc_lblMbape.insets = new Insets(0, 0, 5, 5);
		gbc_lblMbape.gridx = 3;
		gbc_lblMbape.gridy = 1;
		panelCenter.add(lblMbape, gbc_lblMbape);

		JButton btnHaland = new JButton("Erling Haland");
		btnHaland.setFont(new Font("Dialog", Font.BOLD, 22));
		btnHaland.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dlm.add(0, btnHaland.getText());
			}
		});

		JScrollPane scrollPane = new JScrollPane();
		GridBagConstraints gbc_scrollPane = new GridBagConstraints();
		gbc_scrollPane.gridheight = 5;
		gbc_scrollPane.insets = new Insets(0, 0, 5, 5);
		gbc_scrollPane.fill = GridBagConstraints.BOTH;
		gbc_scrollPane.gridx = 5;
		gbc_scrollPane.gridy = 1;
		panelCenter.add(scrollPane, gbc_scrollPane);

		list.setModel(dlm);
		list.setFont(new Font("Tahoma", Font.PLAIN, 22));
		scrollPane.setViewportView(list);
		GridBagConstraints gbc_btnHaland = new GridBagConstraints();
		gbc_btnHaland.fill = GridBagConstraints.HORIZONTAL;
		gbc_btnHaland.insets = new Insets(0, 0, 5, 5);
		gbc_btnHaland.gridx = 1;
		gbc_btnHaland.gridy = 3;
		panelCenter.add(btnHaland, gbc_btnHaland);

		JLabel lblHaland = new JLabel("Erling Haland");
		lblHaland.setFont(new Font("Dialog", Font.BOLD, 22));
		GridBagConstraints gbc_lblHaland = new GridBagConstraints();
		gbc_lblHaland.insets = new Insets(0, 0, 5, 5);
		gbc_lblHaland.gridx = 3;
		gbc_lblHaland.gridy = 3;
		panelCenter.add(lblHaland, gbc_lblHaland);

		JButton btnKane = new JButton("Hari Kajn");
		btnKane.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dlm.add(0, btnKane.getText());
			}
		});
		btnKane.setFont(new Font("Dialog", Font.BOLD, 22));
		GridBagConstraints gbc_btnKane = new GridBagConstraints();
		gbc_btnKane.fill = GridBagConstraints.HORIZONTAL;
		gbc_btnKane.insets = new Insets(0, 0, 5, 5);
		gbc_btnKane.gridx = 1;
		gbc_btnKane.gridy = 5;
		panelCenter.add(btnKane, gbc_btnKane);

		JLabel lblKane = new JLabel("Hari Kejn");
		lblKane.setFont(new Font("Dialog", Font.BOLD, 22));
		GridBagConstraints gbc_lblKane = new GridBagConstraints();
		gbc_lblKane.insets = new Insets(0, 0, 5, 5);
		gbc_lblKane.gridx = 3;
		gbc_lblKane.gridy = 5;
		panelCenter.add(lblKane, gbc_lblKane);

		textFieldInput = new JTextField();
		textFieldInput.addKeyListener(new KeyAdapter() {
			@Override
			public void keyTyped(KeyEvent e) {
				char key = e.getKeyChar();
				if (!((key >= 'A' && key <= 'Z') || (key >= 'a' && key <= 'z') || key == KeyEvent.VK_SPACE
						|| key == KeyEvent.VK_ENTER)) {
					e.consume(); // ova komanda proguta karakter ako nije slovo
				} else if (key == KeyEvent.VK_ENTER) {
					dlm.add(0, textFieldInput.getText().strip());
					textFieldInput.setText("");
				}
			}
		});
		textFieldInput.setFont(new Font("Dialog", Font.PLAIN, 22));
		JCheckBox checkBox = new JCheckBox("Dozvoljen unos");
		checkBox.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (checkBox.isSelected()) {
					textFieldInput.setEnabled(true);
				} else {
					textFieldInput.setEnabled(false);
				}
			}
		});
		checkBox.setFont(new Font("Dialog", Font.BOLD, 22));
		GridBagConstraints gbc_checkBox = new GridBagConstraints();
		gbc_checkBox.insets = new Insets(0, 0, 5, 5);
		gbc_checkBox.gridx = 1;
		gbc_checkBox.gridy = 7;
		panelCenter.add(checkBox, gbc_checkBox);

		textFieldInput.setEnabled(false);
		GridBagConstraints gbc_textFieldInput = new GridBagConstraints();
		gbc_textFieldInput.insets = new Insets(0, 0, 5, 5);
		gbc_textFieldInput.fill = GridBagConstraints.HORIZONTAL;
		gbc_textFieldInput.gridx = 3;
		gbc_textFieldInput.gridy = 7;
		panelCenter.add(textFieldInput, gbc_textFieldInput);
		textFieldInput.setColumns(10);

		JButton btnClear = new JButton("Ocisti listu");
		btnClear.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dlm.clear();
			}
		});
		btnClear.setFont(new Font("Dialog", Font.BOLD, 22));
		GridBagConstraints gbc_btnClear = new GridBagConstraints();
		gbc_btnClear.fill = GridBagConstraints.VERTICAL;
		gbc_btnClear.anchor = GridBagConstraints.EAST;
		gbc_btnClear.insets = new Insets(0, 0, 5, 5);
		gbc_btnClear.gridx = 5;
		gbc_btnClear.gridy = 7;
		panelCenter.add(btnClear, gbc_btnClear);

		JComboBox<String> comboBox = new JComboBox<String>();
		comboBox.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dlm.add(0, comboBox.getSelectedItem().toString());
			}
		});
		comboBox.setModel(new DefaultComboBoxModel<>(
				new String[] { "Kevin De Brujne", "Mohamed Salah", "Dzamal Musiala", "Osman Dembele" }));
		GridBagConstraints gbc_comboBox = new GridBagConstraints();
		gbc_comboBox.insets = new Insets(0, 0, 5, 5);
		gbc_comboBox.fill = GridBagConstraints.HORIZONTAL;
		gbc_comboBox.gridx = 3;
		gbc_comboBox.gridy = 9;
		panelCenter.add(comboBox, gbc_comboBox);

	}

}
