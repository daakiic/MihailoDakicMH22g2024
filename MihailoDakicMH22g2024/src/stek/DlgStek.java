package stek;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.GridBagLayout;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.GridBagConstraints;
import java.awt.Insets;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JList;

public class DlgStek extends JDialog {

	private static final long serialVersionUID = 1L;
	private JTextField textField;
	private JTextField textField_1;
	private JTextField textField_2;

	public static void main(String[] args) {
		try {
			DlgStek dialog = new DlgStek();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public DlgStek() {
		setBounds(100, 100, 450, 300);
		getContentPane().setLayout(new BorderLayout());
		{
			JPanel South = new JPanel();
			getContentPane().add(South, BorderLayout.SOUTH);
			GridBagLayout gbl_South = new GridBagLayout();
			gbl_South.columnWidths = new int[]{0, 0, 0, 0, 0};
			gbl_South.rowHeights = new int[]{0, 0};
			gbl_South.columnWeights = new double[]{1.0, 0.0, 0.0, 1.0, Double.MIN_VALUE};
			gbl_South.rowWeights = new double[]{0.0, Double.MIN_VALUE};
			South.setLayout(gbl_South);
			{
				JButton btnConfirm = new JButton("Potvrdi");
				GridBagConstraints gbc_btnConfirm = new GridBagConstraints();
				gbc_btnConfirm.insets = new Insets(0, 0, 0, 5);
				gbc_btnConfirm.gridx = 1;
				gbc_btnConfirm.gridy = 0;
				South.add(btnConfirm, gbc_btnConfirm);
			}
			{
				JButton btnCancel = new JButton("Poništi");
				GridBagConstraints gbc_btnCancel = new GridBagConstraints();
				gbc_btnCancel.insets = new Insets(0, 0, 0, 5);
				gbc_btnCancel.gridx = 2;
				gbc_btnCancel.gridy = 0;
				South.add(btnCancel, gbc_btnCancel);
			}
		}
		{
			JPanel North = new JPanel();
			getContentPane().add(North, BorderLayout.NORTH);
			GridBagLayout gbl_North = new GridBagLayout();
			gbl_North.columnWidths = new int[]{0, 43, 0, 0, 0, 0};
			gbl_North.rowHeights = new int[]{0, 0, 0, 0};
			gbl_North.columnWeights = new double[]{0.0, 0.0, 0.0, 0.0, 0.0, Double.MIN_VALUE};
			gbl_North.rowWeights = new double[]{0.0, 0.0, 1.0, Double.MIN_VALUE};
			North.setLayout(gbl_North);
			{
				JLabel lblNewLabel = new JLabel("Ime:");
				GridBagConstraints gbc_lblNewLabel = new GridBagConstraints();
				gbc_lblNewLabel.anchor = GridBagConstraints.WEST;
				gbc_lblNewLabel.insets = new Insets(0, 0, 5, 5);
				gbc_lblNewLabel.gridx = 0;
				gbc_lblNewLabel.gridy = 0;
				North.add(lblNewLabel, gbc_lblNewLabel);
			}
			{
				textField = new JTextField();
				GridBagConstraints gbc_textField = new GridBagConstraints();
				gbc_textField.insets = new Insets(0, 0, 5, 5);
				gbc_textField.fill = GridBagConstraints.HORIZONTAL;
				gbc_textField.gridx = 2;
				gbc_textField.gridy = 0;
				North.add(textField, gbc_textField);
				textField.setColumns(10);
			}
			{
				JLabel lblNewLabel_1 = new JLabel("Prezime:");
				GridBagConstraints gbc_lblNewLabel_1 = new GridBagConstraints();
				gbc_lblNewLabel_1.anchor = GridBagConstraints.WEST;
				gbc_lblNewLabel_1.insets = new Insets(0, 0, 5, 5);
				gbc_lblNewLabel_1.gridx = 0;
				gbc_lblNewLabel_1.gridy = 1;
				North.add(lblNewLabel_1, gbc_lblNewLabel_1);
			}
			{
				textField_1 = new JTextField();
				GridBagConstraints gbc_textField_1 = new GridBagConstraints();
				gbc_textField_1.insets = new Insets(0, 0, 5, 5);
				gbc_textField_1.fill = GridBagConstraints.HORIZONTAL;
				gbc_textField_1.gridx = 2;
				gbc_textField_1.gridy = 1;
				North.add(textField_1, gbc_textField_1);
				textField_1.setColumns(10);
			}
			{
				JLabel lblNewLabel_2 = new JLabel("Broj indeksa:");
				GridBagConstraints gbc_lblNewLabel_2 = new GridBagConstraints();
				gbc_lblNewLabel_2.insets = new Insets(0, 0, 0, 5);
				gbc_lblNewLabel_2.anchor = GridBagConstraints.WEST;
				gbc_lblNewLabel_2.gridx = 0;
				gbc_lblNewLabel_2.gridy = 2;
				North.add(lblNewLabel_2, gbc_lblNewLabel_2);
			}
			{
				textField_2 = new JTextField();
				GridBagConstraints gbc_textField_2 = new GridBagConstraints();
				gbc_textField_2.insets = new Insets(0, 0, 0, 5);
				gbc_textField_2.fill = GridBagConstraints.HORIZONTAL;
				gbc_textField_2.gridx = 2;
				gbc_textField_2.gridy = 2;
				North.add(textField_2, gbc_textField_2);
				textField_2.setColumns(10);
			}
			{
				JLabel label = new JLabel("/");
				GridBagConstraints gbc_label = new GridBagConstraints();
				gbc_label.insets = new Insets(0, 0, 0, 5);
				gbc_label.gridx = 3;
				gbc_label.gridy = 2;
				North.add(label, gbc_label);
			}
		}
	}

}
