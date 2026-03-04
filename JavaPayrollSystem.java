import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class JavaPayrollSystem extends JFrame implements ActionListener {

    JTextField txtName, txtDays, txtHours, txtOvertime, txtRate;
    JTextArea txtResult;
    JButton btnCompute, btnClear;

    JRadioButton rbDaily, rbHourly;
    ButtonGroup rateGroup;

    public JavaPayrollSystem() {

        setTitle("Java Payroll System");
        setSize(520, 580);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        add(new JLabel("Employee Name:"));
        txtName = new JTextField(25);
        add(txtName);

        add(new JLabel("Days Worked:"));
        txtDays = new JTextField(25);
        add(txtDays);

        add(new JLabel("Regular Hours per Day:"));
        txtHours = new JTextField(25);
        add(txtHours);

        add(new JLabel("Overtime Hours:"));
        txtOvertime = new JTextField(25);
        add(txtOvertime);

        add(new JLabel("Rate Amount:"));
        txtRate = new JTextField(25);
        add(txtRate);

        rbDaily = new JRadioButton("Daily Rate");
        rbHourly = new JRadioButton("Hourly Rate");

        rateGroup = new ButtonGroup();
        rateGroup.add(rbDaily);
        rateGroup.add(rbHourly);

        add(rbDaily);
        add(rbHourly);

        btnCompute = new JButton("Compute Payroll");
        btnClear = new JButton("Clear");
        add(btnCompute);
        add(btnClear);

        txtResult = new JTextArea(16, 40);
        txtResult.setEditable(false);
        add(txtResult);

        btnCompute.addActionListener(this);
        btnClear.addActionListener(this);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == btnCompute) {

            String name = txtName.getText();
            int daysWorked = Integer.parseInt(txtDays.getText());
            double hoursPerDay = Double.parseDouble(txtHours.getText());
            double overtimeHours = Double.parseDouble(txtOvertime.getText());
            double rate = Double.parseDouble(txtRate.getText());

            double regularPay = 0;
            double overtimePay = 0;

            // Button for daily or hourly
            if (rbDaily.isSelected()) {

                regularPay = daysWorked * rate;
                double hourlyEquivalent = rate / hoursPerDay;
                overtimePay = overtimeHours * (hourlyEquivalent * 1.25);

            } else if (rbHourly.isSelected()) {

                double totalRegularHours = daysWorked * hoursPerDay;
                regularPay = totalRegularHours * rate;
                overtimePay = overtimeHours * (rate * 1.25);

            } else {
                JOptionPane.showMessageDialog(this, "Please select Daily or Hourly Rate.");
                return;
            }

            double grossPay = regularPay + overtimePay;

            // Ph salary deductions
            double sss = grossPay * 0.045;
            double philHealth = grossPay * 0.025;
            double pagIbig = grossPay * 0.02;

            double mandatoryDeductions = sss + philHealth + pagIbig;

            // Tax deduction 
            double tax = grossPay * 0.10;

            double totalDeductions = mandatoryDeductions + tax;
            double netPay = grossPay - totalDeductions;

            txtResult.setText(
                "Employee Name: " + name + "\n\n" +
                "Regular Pay: ₱" + String.format("%.2f", regularPay) + "\n" +
                "Overtime Pay: ₱" + String.format("%.2f", overtimePay) + "\n" +
                "Gross Pay: ₱" + String.format("%.2f", grossPay) + "\n\n" +
                "Deductions:\n" +
                "SSS: ₱" + String.format("%.2f", sss) + "\n" +
                "PhilHealth: ₱" + String.format("%.2f", philHealth) + "\n" +
                "Pag-IBIG: ₱" + String.format("%.2f", pagIbig) + "\n" +
                "Withholding Tax (10%): ₱" + String.format("%.2f", tax) + "\n\n" +
                "Total Deductions: ₱" + String.format("%.2f", totalDeductions) + "\n" +
                "Net Pay: ₱" + String.format("%.2f", netPay)
            );
        }

        if (e.getSource() == btnClear) {
            txtName.setText("");
            txtDays.setText("");
            txtHours.setText("");
            txtOvertime.setText("");
            txtRate.setText("");
            txtResult.setText("");
            rateGroup.clearSelection();
        }
    }

    public static void main(String[] args) {
        new JavaPayrollSystem();
    }
}
