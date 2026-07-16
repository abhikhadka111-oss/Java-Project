//importing java packages 
import java.util.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class GymGUI implements ActionListener
{
    // ArrayList from original file 1
    ArrayList<GymMember> obj = new ArrayList<GymMember>();

    // Components from original file 1 GUI
    private JFrame frame;
    private JPanel panel;
    private Font font1,font2,font3;
    private Color color;

    private JLabel label,detail,homedetail,service,preid,regid,idreg1,idpre1;
    private JLabel regname,reglocation,regphone,regemail,reggender,regdob,regrs,regmsd,prename,prelocation,prephone,preemail,pregender,predob,premsd,pretn;

    // Regular Member TextFields 
    private JTextField regidtextfield;
    private JTextField regtextname;
    private JTextField regtextlocation;
    private JTextField regtextphone;
    private JTextField regtextemail;
    private JTextField regtextrs;

    // Premium Member TextFields 
    private JTextField preidtextfield;
    private JTextField pretextname;
    private JTextField pretextlocation;
    private JTextField pretextphone;
    private JTextField pretextemail;
    private JTextField pretexttn;

    // TextFields for operations 
    private JTextField regidfield;
    private JTextField preidfield;

    private JRadioButton premale;
    private JRadioButton prefemale;
    private JRadioButton regmale;
    private JRadioButton regfemale;

    private ButtonGroup regbg;
    private ButtonGroup prebg;

    private JComboBox<String> predobdate;
    private JComboBox<String> predobmonth;
    private JComboBox<String> predobyear;
    private JComboBox<String> premsddate;
    private JComboBox<String> premsdmonth;
    private JComboBox<String> premsdyear;

    private JComboBox<String> regdobdate;
    private JComboBox<String> regdobmonth;
    private JComboBox<String> regdobyear;
    private JComboBox<String> regmsddate;
    private JComboBox<String> regmsdmonth;
    private JComboBox<String> regmsdyear;

    private JComboBox<String> plan2;
    private JComboBox<String> plan3;


    private JButton addp;
    private JButton revertp;
    private JButton removep;
    private JButton activep;
    private JButton deactivep;
    private JButton clearp;
    private JButton attendacep;
    private JButton uppr;
    private JButton displaypre;
    private JButton readpre;
    private JButton savepre;
    private JButton changetop;
    private JButton home;

    private JButton addreg;
    private JButton revertreg;
    private JButton removereg;
    private JButton activereg;
    private JButton deactivereg;
    private JButton clearreg;
    private JButton upreg;
    private JButton displayreg;
    private JButton calculated;
    private JButton attendacereg;
    private JButton readreg;
    private JButton savereg;
    private JButton paydeu;
    private JButton changetoreg;

    private JButton regmember;
    private JButton premember;

    private JTextField remReasonField;
    private JTextField preAmountToPayField;

    // Constants for saving/reading form data
    private static final String REGULAR_FORM_FILE_NAME = "regular_member_form.txt";
    private static final String PREMIUM_FORM_FILE_NAME = "premium_member_form.txt";


    private GymMember findMemberById(int id) {
        for (GymMember member : obj) {
            if (member.getId() == id) {
                return member;
            }
        }
        return null;
    }

    private boolean isIdUnique(int id) {
        for (GymMember member : obj) {
            if (member.getId() == id) {
                return false;
            }
        }
        return true;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object me = e.getSource();

        // --- Clear Buttons ---
        if (me == clearreg) {
            regidtextfield.setText("");
            regtextname.setText("");
            regtextlocation.setText("");
            regtextphone.setText("");
            regtextemail.setText("");
            regtextrs.setText("");
            if (regbg != null) regbg.clearSelection();
            if (regdobdate != null) regdobdate.setSelectedIndex(0);
            if (regdobmonth != null) regdobmonth.setSelectedIndex(0);
            if (regdobyear != null) regdobyear.setSelectedIndex(0);
            if (regmsddate != null) regmsddate.setSelectedIndex(0);
            if (regmsdmonth != null) regmsdmonth.setSelectedIndex(0);
            if (regmsdyear != null) regmsdyear.setSelectedIndex(0);
            if (regidfield != null) regidfield.setText("");
            if (remReasonField != null) remReasonField.setText("");
            if (plan2 != null) plan2.setSelectedIndex(0);
            JOptionPane.showMessageDialog(frame, "Regular member form fields cleared.", "Info", JOptionPane.INFORMATION_MESSAGE);
        }

        if (me == clearp) {
            preidtextfield.setText("");
            pretextname.setText("");
            pretextlocation.setText("");
            pretextphone.setText("");
            pretextemail.setText("");
            pretexttn.setText("");
            if (prebg != null) prebg.clearSelection();
            if (predobdate != null) predobdate.setSelectedIndex(0);
            if (predobmonth != null) predobmonth.setSelectedIndex(0);
            if (predobyear != null) predobyear.setSelectedIndex(0);
            if (premsddate != null) premsddate.setSelectedIndex(0);
            if (premsdmonth != null) premsdmonth.setSelectedIndex(0);
            if (premsdyear != null) premsdyear.setSelectedIndex(0);
            if (preidfield != null) preidfield.setText("");
            if (preAmountToPayField != null) preAmountToPayField.setText("");
            if (plan3 != null) plan3.setSelectedIndex(0);
            JOptionPane.showMessageDialog(frame, "Premium member form fields cleared.", "Info", JOptionPane.INFORMATION_MESSAGE);
        }

        // --- Navigation Buttons ---
        if (me == premember || me == changetop) {
            if (frame != null) frame.dispose();
            s2();
        }
        if (me == regmember || me == changetoreg) {
            if (frame != null) frame.dispose();
            s1();
        }
        if (me == home) {
            if (frame != null) frame.dispose();
            abhi();
        }

        // --- Add Member Buttons ---
        if (me == addreg) {
            try {
                if (regidtextfield.getText().trim().isEmpty() || regtextname.getText().trim().isEmpty() ||
                    regtextlocation.getText().trim().isEmpty() || regtextphone.getText().trim().isEmpty() ||
                    regtextemail.getText().trim().isEmpty() || regtextrs.getText().trim().isEmpty() ||
                    (!regmale.isSelected() && !regfemale.isSelected()) ||
                    regdobdate.getSelectedIndex() == 0 || regdobmonth.getSelectedIndex() == 0 || regdobyear.getSelectedIndex() == 0 ||
                    regmsddate.getSelectedIndex() == 0 || regmsdmonth.getSelectedIndex() == 0 || regmsdyear.getSelectedIndex() == 0) {
                    JOptionPane.showMessageDialog(frame, "All fields for adding a new regular member must be filled and selections made.", "Input Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                int id = Integer.parseInt(regidtextfield.getText().trim());
                if (!isIdUnique(id)) {
                    JOptionPane.showMessageDialog(frame, "Member ID " + id + " already exists. Please use a unique ID.", "Input Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                String name = regtextname.getText().trim();
                String loc = regtextlocation.getText().trim();
                String ph = regtextphone.getText().trim();
                String em = regtextemail.getText().trim();
                String gen = regmale.isSelected() ? "Male" : "Female";
                String dobStr = regdobdate.getSelectedItem() + "-" + regdobmonth.getSelectedItem() + "-" + regdobyear.getSelectedItem();
                String msdStr = regmsddate.getSelectedItem() + "-" + regmsdmonth.getSelectedItem() + "-" + regmsdyear.getSelectedItem();
                String rs = regtextrs.getText().trim();

                RegularMember newMember = new RegularMember(id, name, loc, ph, em, gen, dobStr, msdStr, rs);
                obj.add(newMember);
                JOptionPane.showMessageDialog(frame, "Regular member " + id + " added successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "ID must be a valid number.", "Input Error", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, "An unexpected error occurred: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }

        if (me == addp) {
            try {
                if (preidtextfield.getText().trim().isEmpty() || pretextname.getText().trim().isEmpty() ||
                    pretextlocation.getText().trim().isEmpty() || pretextphone.getText().trim().isEmpty() ||
                    pretextemail.getText().trim().isEmpty() || pretexttn.getText().trim().isEmpty() ||
                    (!premale.isSelected() && !prefemale.isSelected()) ||
                    predobdate.getSelectedIndex() == 0 || predobmonth.getSelectedIndex() == 0 || predobyear.getSelectedIndex() == 0 ||
                    premsddate.getSelectedIndex() == 0 || premsdmonth.getSelectedIndex() == 0 || premsdyear.getSelectedIndex() == 0) {
                    JOptionPane.showMessageDialog(frame, "All fields for adding a new premium member must be filled and selections made.", "Input Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                int id = Integer.parseInt(preidtextfield.getText().trim());
                 if (!isIdUnique(id)) {
                    JOptionPane.showMessageDialog(frame, "Member ID " + id + " already exists. Please use a unique ID.", "Input Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                String name = pretextname.getText().trim();
                String loc = pretextlocation.getText().trim();
                String ph = pretextphone.getText().trim();
                String em = pretextemail.getText().trim();
                String gen = premale.isSelected() ? "Male" : "Female";
                String dobStr = predobdate.getSelectedItem() + "-" + predobmonth.getSelectedItem() + "-" + predobyear.getSelectedItem();
                String msdStr = premsddate.getSelectedItem() + "-" + premsdmonth.getSelectedItem() + "-" + premsdyear.getSelectedItem();
                String tn = pretexttn.getText().trim();

                PremiumMember newMember = new PremiumMember(id, name, loc, ph, em, gen, dobStr, msdStr, tn);
                obj.add(newMember);
                JOptionPane.showMessageDialog(frame, "Premium member " + id + " added successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "ID must be a valid number.", "Input Error", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, "An unexpected error occurred: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }

        // --- Revert Member Buttons ---
        if (me == revertreg) {
            try {
                if (regidfield.getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Please enter Regular Member ID for revert operation.", "Input Error", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                int id = Integer.parseInt(regidfield.getText().trim());
                String reason = remReasonField.getText().trim();
                if (reason.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Please enter a removal reason for reverting.", "Input Error", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                GymMember member = findMemberById(id);
                if (member != null && member instanceof RegularMember) {
                    ((RegularMember) member).revertRegularMember(reason);
                    JOptionPane.showMessageDialog(frame, "Regular member " + id + " reverted successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(frame, "Regular member with ID " + id + " not found or not a Regular Member.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Invalid ID format for revert operation.", "Input Error", JOptionPane.ERROR_MESSAGE);
            }
        }

        if (me == revertp) {
            try {
                if (preidfield.getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Please enter Premium Member ID for revert operation.", "Input Error", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                int id = Integer.parseInt(preidfield.getText().trim());
                GymMember member = findMemberById(id);
                if (member != null && member instanceof PremiumMember) {
                    ((PremiumMember) member).revertPremiumMember();
                    JOptionPane.showMessageDialog(frame, "Premium member " + id + " reverted successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(frame, "Premium member with ID " + id + " not found or not a Premium Member.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Invalid ID format for revert operation.", "Input Error", JOptionPane.ERROR_MESSAGE);
            }
        }

        // --- Activate/Deactivate Membership ---
        if (me == activereg) {
            try {
                if (regidfield.getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Please enter Regular Member ID to activate.", "Input Error", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                int id = Integer.parseInt(regidfield.getText().trim());
                GymMember member = findMemberById(id);
                if (member != null) {
                    member.activeMembership();
                    if (member.getActiveStatus()) {
                         JOptionPane.showMessageDialog(frame, "Member " + id + " activation successful (as per console).", "Info", JOptionPane.INFORMATION_MESSAGE);
                    } else {
                         JOptionPane.showMessageDialog(frame, "Member " + id + " was already active (as per console).", "Info", JOptionPane.INFORMATION_MESSAGE);
                    }

                } else {
                    JOptionPane.showMessageDialog(frame, "Member with ID " + id + " not found.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Invalid ID format for activation.", "Input Error", JOptionPane.ERROR_MESSAGE);
            }
        }
        if (me == activep) {
             try {
                if (preidfield.getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Please enter Premium Member ID to activate.", "Input Error", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                int id = Integer.parseInt(preidfield.getText().trim());
                GymMember member = findMemberById(id);
                if (member != null) {
                    member.activeMembership();
                     if (member.getActiveStatus()) {
                         JOptionPane.showMessageDialog(frame, "Member " + id + " activation successful (as per console).", "Info", JOptionPane.INFORMATION_MESSAGE);
                    } else {
                         JOptionPane.showMessageDialog(frame, "Member " + id + " was already active (as per console).", "Info", JOptionPane.INFORMATION_MESSAGE);
                    }
                } else {
                    JOptionPane.showMessageDialog(frame, "Member with ID " + id + " not found.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Invalid ID format for activation.", "Input Error", JOptionPane.ERROR_MESSAGE);
            }
        }
        if (me == deactivereg) {
             try {
                if (regidfield.getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Please enter Regular Member ID to deactivate.", "Input Error", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                int id = Integer.parseInt(regidfield.getText().trim());
                GymMember member = findMemberById(id);
                if (member != null) {
                    boolean wasActive = member.getActiveStatus();
                    member.deactivateMembership();
                    if (wasActive && !member.getActiveStatus()) {
                        JOptionPane.showMessageDialog(frame, "Member " + id + " deactivation successful (as per console).", "Info", JOptionPane.INFORMATION_MESSAGE);
                    } else {
                        JOptionPane.showMessageDialog(frame, "Member " + id + " was already deactive (as per console).", "Info", JOptionPane.INFORMATION_MESSAGE);
                    }
                } else {
                    JOptionPane.showMessageDialog(frame, "Member with ID " + id + " not found.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Invalid ID format for deactivation.", "Input Error", JOptionPane.ERROR_MESSAGE);
            }
        }
         if (me == deactivep) {
             try {
                if (preidfield.getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Please enter Premium Member ID to deactivate.", "Input Error", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                int id = Integer.parseInt(preidfield.getText().trim());
                GymMember member = findMemberById(id);
                if (member != null) {
                    boolean wasActive = member.getActiveStatus();
                    member.deactivateMembership();
                     if (wasActive && !member.getActiveStatus()) {
                        JOptionPane.showMessageDialog(frame, "Member " + id + " deactivation successful (as per console).", "Info", JOptionPane.INFORMATION_MESSAGE);
                    } else {
                        JOptionPane.showMessageDialog(frame, "Member " + id + " was already deactive (as per console).", "Info", JOptionPane.INFORMATION_MESSAGE);
                    }
                } else {
                    JOptionPane.showMessageDialog(frame, "Member with ID " + id + " not found.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Invalid ID format for deactivation.", "Input Error", JOptionPane.ERROR_MESSAGE);
            }
        }

        // --- Mark Attendance ---
        if (me == attendacereg) {
            try {
                if (regidfield.getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Please enter Regular Member ID to mark attendance.", "Input Error", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                int id = Integer.parseInt(regidfield.getText().trim());
                GymMember member = findMemberById(id);
                if (member != null && member instanceof RegularMember) {
                    ((RegularMember) member).markAttendance();
                    JOptionPane.showMessageDialog(frame, "Attendance marked for regular member " + id + " (Check console for status).", "Info", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(frame, "Regular member with ID " + id + " not found or not a Regular Member.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Invalid ID format for marking attendance.", "Input Error", JOptionPane.ERROR_MESSAGE);
            }
        }
        if (me == attendacep) {
            try {
                if (preidfield.getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Please enter Premium Member ID to mark attendance.", "Input Error", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                int id = Integer.parseInt(preidfield.getText().trim());
                GymMember member = findMemberById(id);
                if (member != null && member instanceof PremiumMember) {
                    ((PremiumMember) member).markAttendance();
                    JOptionPane.showMessageDialog(frame, "Attendance marked for premium member " + id + " (Check console for status).", "Info", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(frame, "Premium member with ID " + id + " not found or not a Premium Member.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Invalid ID format for marking attendance.", "Input Error", JOptionPane.ERROR_MESSAGE);
            }
        }

        // --- Display Member ---
        if (me == displayreg) {
            try {
                if (regidfield.getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Please enter Regular Member ID to display.", "Input Error", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                int id = Integer.parseInt(regidfield.getText().trim());
                GymMember member = findMemberById(id);
                if (member != null && member instanceof RegularMember) {
                    ByteArrayOutputStream baos = new ByteArrayOutputStream();
                    PrintStream ps = new PrintStream(baos);
                    PrintStream old = System.out;
                    System.setOut(ps);
                    member.display();
                    System.out.flush();
                    System.setOut(old);
                    String details = baos.toString();
                    JTextArea textArea = new JTextArea(details);
                    textArea.setEditable(false);
                    JScrollPane scrollPane = new JScrollPane(textArea);
                    scrollPane.setPreferredSize(new Dimension(450, 300));
                    JOptionPane.showMessageDialog(frame, scrollPane, "Regular Member " + id + " Details", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(frame, "Regular member with ID " + id + " not found or not a Regular Member.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Invalid ID format for display.", "Input Error", JOptionPane.ERROR_MESSAGE);
            }
        }
        if (me == displaypre) {
             try {
                if (preidfield.getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Please enter Premium Member ID to display.", "Input Error", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                int id = Integer.parseInt(preidfield.getText().trim());
                GymMember member = findMemberById(id);
                if (member != null && member instanceof PremiumMember) {
                    ByteArrayOutputStream baos = new ByteArrayOutputStream();
                    PrintStream ps = new PrintStream(baos);
                    PrintStream old = System.out;
                    System.setOut(ps);
                    member.display();
                    System.out.flush();
                    System.setOut(old);
                    String details = baos.toString();
                    JTextArea textArea = new JTextArea(details);
                    textArea.setEditable(false);
                    JScrollPane scrollPane = new JScrollPane(textArea);
                    scrollPane.setPreferredSize(new Dimension(450, 300));
                    JOptionPane.showMessageDialog(frame, scrollPane, "Premium Member " + id + " Details", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(frame, "Premium member with ID " + id + " not found or not a Premium Member.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Invalid ID format for display.", "Input Error", JOptionPane.ERROR_MESSAGE);
            }
        }

        // --- Upgrade Plan (Regular Member) ---
        if (me == upreg) {
            try {
                if (regidfield.getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Please enter Regular Member ID to upgrade plan.", "Input Error", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                int id = Integer.parseInt(regidfield.getText().trim());
                String newPlan = (String) plan2.getSelectedItem();
                if (newPlan == null || newPlan.equalsIgnoreCase("Select") || newPlan.trim().isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Please select a valid plan to upgrade to.", "Input Error", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                GymMember member = findMemberById(id);
                if (member != null && member instanceof RegularMember) {
                    String result = ((RegularMember) member).upgradePlan(newPlan);
                    JOptionPane.showMessageDialog(frame, "Plan upgrade for member " + id + ": " + result, "Info", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(frame, "Regular member with ID " + id + " not found or not a Regular Member.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Invalid ID format for plan upgrade.", "Input Error", JOptionPane.ERROR_MESSAGE);
            }
        }

        // --- Premium Member Specific Operations ---
        if (me == calculated) {
            try {
                if (preidfield.getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Please enter Premium Member ID to calculate discount.", "Input Error", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                int id = Integer.parseInt(preidfield.getText().trim());
                GymMember member = findMemberById(id);
                if (member != null && member instanceof PremiumMember) {
                    ((PremiumMember) member).calculateDiscount();
                    JOptionPane.showMessageDialog(frame, "Discount calculated for premium member " + id + " (Check console for status).", "Info", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(frame, "Premium member with ID " + id + " not found or not a Premium Member.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Invalid ID format for discount calculation.", "Input Error", JOptionPane.ERROR_MESSAGE);
            }
        }

        if (me == paydeu) {
            try {
                if (preidfield.getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Please enter Premium Member ID to pay due.", "Input Error", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                if (preAmountToPayField == null || preAmountToPayField.getText().trim().isEmpty()) {
                     JOptionPane.showMessageDialog(frame, "Please enter the amount to pay.", "Input Error", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                int id = Integer.parseInt(preidfield.getText().trim());
                double amountToPay = Double.parseDouble(preAmountToPayField.getText().trim());

                if (amountToPay <= 0) {
                    JOptionPane.showMessageDialog(frame, "Payment amount must be positive.", "Input Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                GymMember member = findMemberById(id);
                if (member != null && member instanceof PremiumMember) {
                    String result = ((PremiumMember) member).payDueAmount(amountToPay);
                    JOptionPane.showMessageDialog(frame, "Payment status for member " + id + ": " + result, "Info", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(frame, "Premium member with ID " + id + " not found or not a Premium Member.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Invalid ID or Amount format for paying due.", "Input Error", JOptionPane.ERROR_MESSAGE);
            }
        }

        // --- Remove Member Buttons ---
        if (me == removereg) {
            handleRemoveMember(regidfield, RegularMember.class, "Regular");
        }
        if (me == removep) {
            handleRemoveMember(preidfield, PremiumMember.class, "Premium");
        }


        // --- File I/O Buttons ---
        if (me == savereg) {
            saveFormData(REGULAR_FORM_FILE_NAME, true);
        }
        if (me == readreg) {
            readFormData(REGULAR_FORM_FILE_NAME, true);
        }
        if (me == savepre) {
            saveFormData(PREMIUM_FORM_FILE_NAME, false);
        }
        if (me == readpre) {
            readFormData(PREMIUM_FORM_FILE_NAME, false);
        }


        if (me == uppr) {
            JOptionPane.showMessageDialog(frame, "Upgrade Plan for Premium Member is not applicable based on class structure.", "Info", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void handleRemoveMember(JTextField idField, Class<?> memberType, String typeName) {
        try {
            if (idField.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Please enter " + typeName + " Member ID to remove.", "Input Error", JOptionPane.WARNING_MESSAGE);
                return;
            }
            int idToRemove = Integer.parseInt(idField.getText().trim());
            GymMember memberToRemove = null;
            int indexToRemove = -1;
            for (int i = 0; i < obj.size(); i++) {
                GymMember currentMember = obj.get(i);
                if (currentMember.getId() == idToRemove && memberType.isInstance(currentMember)) {
                    memberToRemove = currentMember;
                    indexToRemove = i;
                    break;
                }
            }

            if (memberToRemove != null) {
                int confirm = JOptionPane.showConfirmDialog(frame,
                        "Are you sure you want to remove " + typeName + " member " + idToRemove + "?",
                        "Confirm Removal", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    obj.remove(indexToRemove);
                    JOptionPane.showMessageDialog(frame, typeName + " member " + idToRemove + " removed successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
                    idField.setText("");
                }
            } else {
                JOptionPane.showMessageDialog(frame, typeName + " member with ID " + idToRemove + " not found.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(frame, "Invalid ID format for removal.", "Input Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void saveFormData(String fileName, boolean isRegular) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(fileName))) {
            if (isRegular) {
                writer.println("ID:" + regidtextfield.getText());
                writer.println("Name:" + regtextname.getText());
                writer.println("Location:" + regtextlocation.getText());
                writer.println("Phone:" + regtextphone.getText());
                writer.println("Email:" + regtextemail.getText());
                writer.println("Gender:" + (regmale.isSelected() ? "Male" : (regfemale.isSelected() ? "Female" : "")));
                writer.println("DOB_Date:" + (regdobdate.getSelectedIndex() == 0 ? "" : regdobdate.getSelectedItem()));
                writer.println("DOB_Month:" + (regdobmonth.getSelectedIndex() == 0 ? "" : regdobmonth.getSelectedItem()));
                writer.println("DOB_Year:" + (regdobyear.getSelectedIndex() == 0 ? "" : regdobyear.getSelectedItem()));
                writer.println("MSD_Date:" + (regmsddate.getSelectedIndex() == 0 ? "" : regmsddate.getSelectedItem()));
                writer.println("MSD_Month:" + (regmsdmonth.getSelectedIndex() == 0 ? "" : regmsdmonth.getSelectedItem()));
                writer.println("MSD_Year:" + (regmsdyear.getSelectedIndex() == 0 ? "" : regmsdyear.getSelectedItem()));
                writer.println("ReferralSource:" + regtextrs.getText());
            } else { // Premium
                writer.println("ID:" + preidtextfield.getText());
                writer.println("Name:" + pretextname.getText());
                writer.println("Location:" + pretextlocation.getText());
                writer.println("Phone:" + pretextphone.getText());
                writer.println("Email:" + pretextemail.getText());
                writer.println("Gender:" + (premale.isSelected() ? "Male" : (prefemale.isSelected() ? "Female" : "")));
                writer.println("DOB_Date:" + (predobdate.getSelectedIndex() == 0 ? "" : predobdate.getSelectedItem()));
                writer.println("DOB_Month:" + (predobmonth.getSelectedIndex() == 0 ? "" : predobmonth.getSelectedItem()));
                writer.println("DOB_Year:" + (predobyear.getSelectedIndex() == 0 ? "" : predobyear.getSelectedItem()));
                writer.println("MSD_Date:" + (premsddate.getSelectedIndex() == 0 ? "" : premsddate.getSelectedItem()));
                writer.println("MSD_Month:" + (premsdmonth.getSelectedIndex() == 0 ? "" : premsdmonth.getSelectedItem()));
                writer.println("MSD_Year:" + (premsdyear.getSelectedIndex() == 0 ? "" : premsdyear.getSelectedItem()));
                writer.println("TrainerName:" + pretexttn.getText());
            }
            JOptionPane.showMessageDialog(frame, "Form data saved to " + fileName, "Save Successful", JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(frame, "Error saving form data to " + fileName + ": " + ex.getMessage(), "File Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void readFormData(String fileName, boolean isRegular) {
        File formFile = new File(fileName);
        if (!formFile.exists()) {
            JOptionPane.showMessageDialog(frame, fileName + " not found. Cannot load form data.", "File Error", JOptionPane.WARNING_MESSAGE);
            return;
        }
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            Map<String, String> data = new HashMap<>();
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(":", 2);
                if (parts.length == 2) {
                    data.put(parts[0], parts[1]);
                } else if (parts.length == 1 && line.endsWith(":")) {
                    data.put(parts[0], "");
                }
            }

            if (isRegular) {
                regidtextfield.setText(data.getOrDefault("ID", ""));
                regtextname.setText(data.getOrDefault("Name", ""));
                regtextlocation.setText(data.getOrDefault("Location", ""));
                regtextphone.setText(data.getOrDefault("Phone", ""));
                regtextemail.setText(data.getOrDefault("Email", ""));
                String gender = data.getOrDefault("Gender", "");
                if (gender.equals("Male")) regmale.setSelected(true);
                else if (gender.equals("Female")) regfemale.setSelected(true);
                else if (regbg != null) regbg.clearSelection();
                regdobdate.setSelectedItem(data.getOrDefault("DOB_Date", "Date"));
                regdobmonth.setSelectedItem(data.getOrDefault("DOB_Month", "Month"));
                regdobyear.setSelectedItem(data.getOrDefault("DOB_Year", "Year"));
                regmsddate.setSelectedItem(data.getOrDefault("MSD_Date", "Date"));
                regmsdmonth.setSelectedItem(data.getOrDefault("MSD_Month", "Month"));
                regmsdyear.setSelectedItem(data.getOrDefault("MSD_Year", "Year"));
                regtextrs.setText(data.getOrDefault("ReferralSource", ""));
            } else { // Premium
                preidtextfield.setText(data.getOrDefault("ID", ""));
                pretextname.setText(data.getOrDefault("Name", ""));
                pretextlocation.setText(data.getOrDefault("Location", ""));
                pretextphone.setText(data.getOrDefault("Phone", ""));
                pretextemail.setText(data.getOrDefault("Email", ""));
                String gender = data.getOrDefault("Gender", "");
                if (gender.equals("Male")) premale.setSelected(true);
                else if (gender.equals("Female")) prefemale.setSelected(true);
                else if (prebg != null) prebg.clearSelection();
                predobdate.setSelectedItem(data.getOrDefault("DOB_Date", "Date"));
                predobmonth.setSelectedItem(data.getOrDefault("DOB_Month", "Month"));
                predobyear.setSelectedItem(data.getOrDefault("DOB_Year", "Year"));
                premsddate.setSelectedItem(data.getOrDefault("MSD_Date", "Date"));
                premsdmonth.setSelectedItem(data.getOrDefault("MSD_Month", "Month"));
                premsdyear.setSelectedItem(data.getOrDefault("MSD_Year", "Year"));
                pretexttn.setText(data.getOrDefault("TrainerName", ""));
            }
            JOptionPane.showMessageDialog(frame, "Form data loaded from " + fileName, "Load Successful", JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(frame, "Error reading form data from " + fileName + ": " + ex.getMessage(), "File Error", JOptionPane.ERROR_MESSAGE);
        }
    }


    public void s1()
    {
        frame = new JFrame();
        frame.setTitle("Abhi - Regular Members");
        frame.setSize(1125, 750);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);


        font1 = new Font("Arial", Font.BOLD, 35);
        font2 = new Font("Arial", Font.BOLD, 25);
        font3 = new Font("Arial", Font.PLAIN, 20);
        color = new Color(194, 133, 214);

        panel = new JPanel();
        panel.setBackground(color);
        panel.setLayout(null);
        frame.add(panel);

        label = new JLabel( "GYM");
        label.setBounds(500, 10, 250, 50);
        label.setFont(font1);
        panel.add(label);

        detail = new JLabel("Regular Membership");
        detail.setBounds(10, 50, 400, 50);
        detail.setFont(font2);
        panel.add(detail);

        int y_offset_add = 110;
        regid = new JLabel("ID:"); regid.setFont(font3);
        regid.setBounds(10, y_offset_add, 200, 30); panel.add(regid);
        regidtextfield = new JTextField(); regidtextfield.setFont(font3);
        regidtextfield.setBounds(250, y_offset_add, 200, 30); panel.add(regidtextfield);

        regname = new JLabel("Name:"); regname.setFont(font3);
        regname.setBounds(600, y_offset_add, 200, 30); panel.add(regname);
        regtextname = new JTextField(); regtextname.setFont(font3);
        regtextname.setBounds(750, y_offset_add, 200, 30); panel.add(regtextname);
        y_offset_add += 40;

        reglocation = new JLabel("Location:"); reglocation.setFont(font3);
        reglocation.setBounds(10, y_offset_add, 200, 30); panel.add(reglocation);
        regtextlocation = new JTextField(); regtextlocation.setFont(font3);
        regtextlocation.setBounds(250, y_offset_add, 200, 30); panel.add(regtextlocation);

        regphone = new JLabel("Phone:"); regphone.setFont(font3);
        regphone.setBounds(600, y_offset_add, 200, 30); panel.add(regphone);
        regtextphone = new JTextField(); regtextphone.setFont(font3);
        regtextphone.setBounds(750, y_offset_add, 200, 30); panel.add(regtextphone);
        y_offset_add += 40;

        regemail = new JLabel("Email:"); regemail.setFont(font3);
        regemail.setBounds(10, y_offset_add, 200, 30); panel.add(regemail);
        regtextemail = new JTextField(); regtextemail.setFont(font3);
        regtextemail.setBounds(250, y_offset_add, 200, 30); panel.add(regtextemail);

        reggender = new JLabel("Gender:"); reggender.setFont(font3);
        reggender.setBounds(600, y_offset_add, 200, 30); panel.add(reggender);
        regmale = new JRadioButton("Male"); regmale.setFont(font3); regmale.setBackground(color);
        regmale.setBounds(750, y_offset_add, 80, 30); panel.add(regmale);
        regfemale = new JRadioButton("Female"); regfemale.setFont(font3); regfemale.setBackground(color);
        regfemale.setBounds(850, y_offset_add, 100, 30); panel.add(regfemale);
        regbg = new ButtonGroup(); regbg.add(regmale); regbg.add(regfemale);
        y_offset_add += 40;

        regdob = new JLabel("DOB:"); regdob.setFont(font3);
        regdob.setBounds(10, y_offset_add, 200, 30); panel.add(regdob);
        String[] dates = {"Date", "1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", "31"};
        regdobdate = new JComboBox<>(dates); regdobdate.setFont(font3);
        regdobdate.setBounds(250, y_offset_add, 65, 35); panel.add(regdobdate);
        String[] months = {"Month", "Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"};
        regdobmonth = new JComboBox<>(months); regdobmonth.setFont(font3);
        regdobmonth.setBounds(313, y_offset_add, 80, 35); panel.add(regdobmonth);
        String[] yearsDOB = new String[30]; yearsDOB[0] = "Year"; for(int i=0; i<29; i++) yearsDOB[i+1] = Integer.toString(2006-i);
        regdobyear = new JComboBox<>(yearsDOB); regdobyear.setFont(font3);
        regdobyear.setBounds(390, y_offset_add, 70, 35); panel.add(regdobyear);

        regrs = new JLabel("Referral Source:"); regrs.setFont(font3);
        regrs.setBounds(600, y_offset_add, 200, 30); panel.add(regrs);
        regtextrs = new JTextField(); regtextrs.setFont(font3);
        regtextrs.setBounds(750, y_offset_add, 200, 30); panel.add(regtextrs);
        y_offset_add += 40;

        regmsd = new JLabel("Membership Start Date:"); regmsd.setFont(font3);
        regmsd.setBounds(10, y_offset_add, 240, 30); panel.add(regmsd);
        regmsddate = new JComboBox<>(dates); regmsddate.setFont(font3);
        regmsddate.setBounds(250, y_offset_add, 65, 35); panel.add(regmsddate);
        regmsdmonth = new JComboBox<>(months); regmsdmonth.setFont(font3);
        regmsdmonth.setBounds(313, y_offset_add, 80, 35); panel.add(regmsdmonth);
        String[] yearsMSD = new String[10]; yearsMSD[0] = "Year"; for(int i=0; i<9; i++) yearsMSD[i+1] = Integer.toString(2024-i);
        regmsdyear = new JComboBox<>(yearsMSD); regmsdyear.setFont(font3);
        regmsdyear.setBounds(390, y_offset_add, 70, 35); panel.add(regmsdyear);
        y_offset_add += 50;

        addreg= new JButton("Add Regular Member"); addreg.setFont(font3);
        addreg.setBounds(350, y_offset_add, 250, 40);
        addreg.addActionListener(this);
        panel.add(addreg);
        y_offset_add += 60;

        JSeparator separator = new JSeparator();
        separator.setBounds(10, y_offset_add, 1090, 10); panel.add(separator);
        y_offset_add += 20;

        JLabel opsTitle = new JLabel("Operations on Existing Member"); opsTitle.setFont(font2);
        opsTitle.setBounds(10, y_offset_add, 450, 30); panel.add(opsTitle);
        y_offset_add += 40;

        idreg1 = new JLabel("ID (for Ops):"); idreg1.setFont(font3);
        idreg1.setBounds(10, y_offset_add, 200, 30); panel.add(idreg1);
        regidfield = new JTextField(); regidfield.setFont(font3);
        regidfield.setBounds(200, y_offset_add, 200, 30); panel.add(regidfield);
        y_offset_add += 50;


        int btn_ops_x = 30;
        int btn_ops_width = 200;
        int btn_ops_height = 40;
        int btn_ops_gap = 20;

        activereg= new JButton("Activate"); activereg.setFont(font3);
        activereg.setBounds(btn_ops_x, y_offset_add, btn_ops_width, btn_ops_height);
        activereg.addActionListener(this); panel.add(activereg);
        btn_ops_x += btn_ops_width + btn_ops_gap;

        deactivereg= new JButton("Deactivate"); deactivereg.setFont(font3);
        deactivereg.setBounds(btn_ops_x, y_offset_add, btn_ops_width, btn_ops_height);
        deactivereg.addActionListener(this); panel.add(deactivereg);
        btn_ops_x += btn_ops_width + btn_ops_gap;

        attendacereg= new JButton("Mark Attendance"); attendacereg.setFont(font3);
        attendacereg.setBounds(btn_ops_x, y_offset_add, btn_ops_width + 30, btn_ops_height);
        attendacereg.addActionListener(this); panel.add(attendacereg);
        btn_ops_x += btn_ops_width + 30 + btn_ops_gap;

        displayreg= new JButton("Display"); displayreg.setFont(font3);
        displayreg.setBounds(btn_ops_x, y_offset_add, btn_ops_width - 50, btn_ops_height);
        displayreg.addActionListener(this); panel.add(displayreg);

        y_offset_add += btn_ops_height + 20;
        btn_ops_x = 30;

        JLabel remReasonLabel = new JLabel("Revert Reason:"); remReasonLabel.setFont(font3);
        remReasonLabel.setBounds(btn_ops_x, y_offset_add, 160, 30); panel.add(remReasonLabel);
        remReasonField = new JTextField(); remReasonField.setFont(font3);
        remReasonField.setBounds(btn_ops_x + 170, y_offset_add, 200, 30); panel.add(remReasonField);

        revertreg= new JButton("Revert Member"); revertreg.setFont(font3);
        revertreg.setBounds(btn_ops_x + 390, y_offset_add, btn_ops_width, btn_ops_height);
        revertreg.addActionListener(this); panel.add(revertreg);

        btn_ops_x = 30;
        y_offset_add += btn_ops_height + 20;

        JLabel planLabel = new JLabel("Upgrade Plan:"); planLabel.setFont(font3);
        planLabel.setBounds(btn_ops_x, y_offset_add, 160, 30); panel.add(planLabel);
        plan2 = new JComboBox<>(new String[] {"Select", "Basic", "Standard", "Deluxe"}); plan2.setFont(font3);
        plan2.setBounds(btn_ops_x + 170, y_offset_add, 150, 30); panel.add(plan2);

        upreg= new JButton("Upgrade Plan"); upreg.setFont(font3);
        upreg.setBounds(btn_ops_x + 340, y_offset_add, btn_ops_width, btn_ops_height);
        upreg.addActionListener(this); panel.add(upreg);


        y_offset_add += btn_ops_height + 30;
        btn_ops_x = 30;

        clearreg= new JButton("Clear ALL Fields"); clearreg.setFont(font3);
        clearreg.setBounds(btn_ops_x, y_offset_add, btn_ops_width + 30, btn_ops_height);
        clearreg.addActionListener(this); panel.add(clearreg);
        btn_ops_x += btn_ops_width + 30 + btn_ops_gap;

        savereg= new JButton("Save Form Data"); savereg.setFont(font3); // Changed label
        savereg.setBounds(btn_ops_x, y_offset_add, btn_ops_width + 30, btn_ops_height);
        savereg.addActionListener(this); panel.add(savereg);
        btn_ops_x += btn_ops_width + 30 + btn_ops_gap;

        readreg= new JButton("Read Form Data"); readreg.setFont(font3); // Changed label
        readreg.setBounds(btn_ops_x, y_offset_add, btn_ops_width + 50, btn_ops_height);
        readreg.addActionListener(this); panel.add(readreg);
        btn_ops_x += btn_ops_width + 50 + btn_ops_gap;

        removereg= new JButton("Remove Member"); removereg.setFont(font3);
        removereg.setBounds(btn_ops_x, y_offset_add, btn_ops_width + 20, btn_ops_height);
        removereg.addActionListener(this); panel.add(removereg);


        home= new JButton("Home"); home.setFont(font2);
        home.setBounds(950, 20, 120, 40);
        home.addActionListener(this); panel.add(home);

        changetop= new JButton("To Premium >>"); changetop.setFont(font2);
        changetop.setBounds(800, 60, 270, 40);
        changetop.addActionListener(this); panel.add(changetop);

        frame.setVisible(true);
    }

    public void s2()
    {
        frame = new JFrame();
        frame.setTitle("Abhi - Premium Members");
        frame.setSize(1125, 750);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        font1 = new Font("Arial", Font.BOLD, 35);
        font2 = new Font("Arial", Font.BOLD, 25);
        font3 = new Font("Arial", Font.PLAIN, 20);
        color = new Color(120, 100, 214);

        panel = new JPanel();
        panel.setBackground(color);
        panel.setLayout(null);
        frame.add(panel);

        label = new JLabel("GYM");
        label.setBounds(500, 10, 250, 50);
        label.setFont(font1);
        panel.add(label);

        detail = new JLabel("Premium Membership");
        detail.setBounds(10, 50, 400, 50);
        detail.setFont(font2);
        panel.add(detail);

        int y_offset_add = 110;
        preid = new JLabel("ID:"); preid.setFont(font3);
        preid.setBounds(10, y_offset_add, 200, 30); panel.add(preid);
        preidtextfield = new JTextField(); preidtextfield.setFont(font3);
        preidtextfield.setBounds(250, y_offset_add, 200, 30); panel.add(preidtextfield);

        prename = new JLabel("Name:"); prename.setFont(font3);
        prename.setBounds(600, y_offset_add, 200, 30); panel.add(prename);
        pretextname = new JTextField(); pretextname.setFont(font3);
        pretextname.setBounds(750, y_offset_add, 200, 30); panel.add(pretextname);
        y_offset_add += 40;

        prelocation = new JLabel("Location:"); prelocation.setFont(font3);
        prelocation.setBounds(10, y_offset_add, 200, 30); panel.add(prelocation);
        pretextlocation = new JTextField(); pretextlocation.setFont(font3);
        pretextlocation.setBounds(250, y_offset_add, 200, 30); panel.add(pretextlocation);

        prephone = new JLabel("Phone:"); prephone.setFont(font3);
        prephone.setBounds(600, y_offset_add, 200, 30); panel.add(prephone);
        pretextphone = new JTextField(); pretextphone.setFont(font3);
        pretextphone.setBounds(750, y_offset_add, 200, 30); panel.add(pretextphone);
        y_offset_add += 40;

        preemail = new JLabel("Email:"); preemail.setFont(font3);
        preemail.setBounds(10, y_offset_add, 200, 30); panel.add(preemail);
        pretextemail = new JTextField(); pretextemail.setFont(font3);
        pretextemail.setBounds(250, y_offset_add, 200, 30); panel.add(pretextemail);

        pregender = new JLabel("Gender:"); pregender.setFont(font3);
        pregender.setBounds(600, y_offset_add, 200, 30); panel.add(pregender);
        premale = new JRadioButton("Male"); premale.setFont(font3); premale.setBackground(color);
        premale.setBounds(750, y_offset_add, 80, 30); panel.add(premale);
        prefemale = new JRadioButton("Female"); prefemale.setFont(font3); prefemale.setBackground(color);
        prefemale.setBounds(850, y_offset_add, 100, 30); panel.add(prefemale);
        prebg = new ButtonGroup(); prebg.add(premale); prebg.add(prefemale);
        y_offset_add += 40;

        predob = new JLabel("DOB:"); predob.setFont(font3);
        predob.setBounds(10, y_offset_add, 200, 30); panel.add(predob);
        String[] dates = {"Date", "1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", "31"};
        predobdate = new JComboBox<>(dates); predobdate.setFont(font3);
        predobdate.setBounds(250, y_offset_add, 65, 35); panel.add(predobdate);
        String[] months = {"Month", "Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"};
        predobmonth = new JComboBox<>(months); predobmonth.setFont(font3);
        predobmonth.setBounds(313, y_offset_add, 80, 35); panel.add(predobmonth);
        String[] yearsDOB = new String[30]; yearsDOB[0] = "Year"; for(int i=0; i<29; i++) yearsDOB[i+1] = Integer.toString(2006-i);
        predobyear = new JComboBox<>(yearsDOB); predobyear.setFont(font3);
        predobyear.setBounds(390, y_offset_add, 70, 35); panel.add(predobyear);

        pretn = new JLabel("Trainer Name:"); pretn.setFont(font3);
        pretn.setBounds(600, y_offset_add, 200, 30); panel.add(pretn);
        pretexttn = new JTextField(); pretexttn.setFont(font3);
        pretexttn.setBounds(750, y_offset_add, 200, 30); panel.add(pretexttn);
        y_offset_add += 40;

        premsd = new JLabel("Membership Start Date:"); premsd.setFont(font3);
        premsd.setBounds(10, y_offset_add, 240, 30); panel.add(premsd);
        premsddate = new JComboBox<>(dates); premsddate.setFont(font3);
        premsddate.setBounds(250, y_offset_add, 65, 35); panel.add(premsddate);
        premsdmonth = new JComboBox<>(months); premsdmonth.setFont(font3);
        premsdmonth.setBounds(313, y_offset_add, 80, 35); panel.add(premsdmonth);
        String[] yearsMSD = new String[10]; yearsMSD[0] = "Year"; for(int i=0; i<9; i++) yearsMSD[i+1] = Integer.toString(2024-i);
        premsdyear = new JComboBox<>(yearsMSD); premsdyear.setFont(font3);
        premsdyear.setBounds(390, y_offset_add, 70, 35); panel.add(premsdyear);
        y_offset_add += 50;

        addp= new JButton("Add Premium Member"); addp.setFont(font3);
        addp.setBounds(350, y_offset_add, 280, 40);
        addp.addActionListener(this); panel.add(addp);
        y_offset_add += 60;

        JSeparator separator = new JSeparator();
        separator.setBounds(10, y_offset_add, 1090, 10); panel.add(separator);
        y_offset_add += 20;

        JLabel opsTitle = new JLabel("Operations on Existing Member"); opsTitle.setFont(font2);
        opsTitle.setBounds(10, y_offset_add, 450, 30); panel.add(opsTitle);
        y_offset_add += 40;

        idpre1 = new JLabel("ID (for Ops):"); idpre1.setFont(font3);
        idpre1.setBounds(10, y_offset_add, 200, 30); panel.add(idpre1);
        preidfield = new JTextField(); preidfield.setFont(font3);
        preidfield.setBounds(200, y_offset_add, 200, 30); panel.add(preidfield);
        y_offset_add += 50;

        int btn_ops_x = 30;
        int btn_ops_width = 200;
        int btn_ops_height = 40;
        int btn_ops_gap = 20;

        activep= new JButton("Activate"); activep.setFont(font3);
        activep.setBounds(btn_ops_x, y_offset_add, btn_ops_width, btn_ops_height);
        activep.addActionListener(this); panel.add(activep);
        btn_ops_x += btn_ops_width + btn_ops_gap;

        deactivep= new JButton("Deactivate"); deactivep.setFont(font3);
        deactivep.setBounds(btn_ops_x, y_offset_add, btn_ops_width, btn_ops_height);
        deactivep.addActionListener(this); panel.add(deactivep);
        btn_ops_x += btn_ops_width + btn_ops_gap;

        attendacep= new JButton("Mark Attendance"); attendacep.setFont(font3);
        attendacep.setBounds(btn_ops_x, y_offset_add, btn_ops_width + 30, btn_ops_height);
        attendacep.addActionListener(this); panel.add(attendacep);
        btn_ops_x += btn_ops_width + 30 + btn_ops_gap;

        displaypre= new JButton("Display"); displaypre.setFont(font3);
        displaypre.setBounds(btn_ops_x, y_offset_add, btn_ops_width -50, btn_ops_height);
        displaypre.addActionListener(this); panel.add(displaypre);

        y_offset_add += btn_ops_height + 20;
        btn_ops_x = 30;

        JLabel amountLabel = new JLabel("Amount to Pay:"); amountLabel.setFont(font3);
        amountLabel.setBounds(btn_ops_x, y_offset_add, 160, 30); panel.add(amountLabel);
        preAmountToPayField = new JTextField(); preAmountToPayField.setFont(font3);
        preAmountToPayField.setBounds(btn_ops_x + 170, y_offset_add, 150, 30); panel.add(preAmountToPayField);

        paydeu= new JButton("Pay Due Amount"); paydeu.setFont(font3);
        paydeu.setBounds(btn_ops_x + 340, y_offset_add, btn_ops_width + 20, btn_ops_height);
        paydeu.addActionListener(this); panel.add(paydeu);

        calculated= new JButton("Calculate Discount"); calculated.setFont(font3);
        calculated.setBounds(btn_ops_x + 580, y_offset_add, btn_ops_width + 40, btn_ops_height);
        calculated.addActionListener(this); panel.add(calculated);

        y_offset_add += btn_ops_height + 20;
        btn_ops_x = 30;

        revertp= new JButton("Revert Member"); revertp.setFont(font3);
        revertp.setBounds(btn_ops_x, y_offset_add, btn_ops_width + 10, btn_ops_height);
        revertp.addActionListener(this); panel.add(revertp);
        btn_ops_x += btn_ops_width + 10 + btn_ops_gap;

        JLabel planLabelPre = new JLabel("Plan (N/A for Premium):"); planLabelPre.setFont(font3);
        planLabelPre.setBounds(btn_ops_x, y_offset_add, 240, 30); panel.add(planLabelPre);
        plan3 = new JComboBox<>(new String[] {"Select", "Basic = 6500", "Standard = 12500", "deluxe = 18500"}); plan3.setFont(font3);
        plan3.setBounds(btn_ops_x + 250, y_offset_add, 180, 30);
        plan3.setEnabled(false);
        panel.add(plan3);

        uppr= new JButton("Upgrade Plan (N/A)"); uppr.setFont(font3);
        uppr.setBounds(btn_ops_x + 450, y_offset_add, btn_ops_width + 50, btn_ops_height);
        uppr.addActionListener(this);
        uppr.setEnabled(false);
        panel.add(uppr);

        y_offset_add += btn_ops_height + 30;
        btn_ops_x = 30;

        clearp= new JButton("Clear ALL Fields"); clearp.setFont(font3);
        clearp.setBounds(btn_ops_x, y_offset_add, btn_ops_width + 30, btn_ops_height);
        clearp.addActionListener(this); panel.add(clearp);
        btn_ops_x += btn_ops_width + 30 + btn_ops_gap;

        savepre= new JButton("Save Form Data"); savepre.setFont(font3); // Changed label
        savepre.setBounds(btn_ops_x, y_offset_add, btn_ops_width + 30, btn_ops_height);
        savepre.addActionListener(this); panel.add(savepre);
        btn_ops_x += btn_ops_width + 30 + btn_ops_gap;

        readpre= new JButton("Read Form Data"); readpre.setFont(font3); // Changed label
        readpre.setBounds(btn_ops_x, y_offset_add, btn_ops_width + 50, btn_ops_height);
        readpre.addActionListener(this); panel.add(readpre);
        btn_ops_x += btn_ops_width + 50 + btn_ops_gap;

        removep= new JButton("Remove Member"); removep.setFont(font3);
        removep.setBounds(btn_ops_x, y_offset_add, btn_ops_width + 20, btn_ops_height);
        removep.addActionListener(this); panel.add(removep);


        home= new JButton("Home"); home.setFont(font2);
        home.setBounds(950, 20, 120, 40);
        home.addActionListener(this); panel.add(home);

        changetoreg= new JButton("<< To Regular"); changetoreg.setFont(font2);
        changetoreg.setBounds(800, 60, 270, 40);
        changetoreg.addActionListener(this); panel.add(changetoreg);

        frame.setVisible(true);
    }

    public void abhi()
    {
        frame = new JFrame();
        frame.setTitle("GYM Paper - Home");
        frame.setSize(1125, 700);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);


        font1 = new Font("Arial", Font.BOLD, 40);
        font2 = new Font("Arial", Font.BOLD, 30);
        font3 = new Font("Arial", Font.PLAIN, 25);
        color = new Color(194, 194, 214);

        panel = new JPanel();
        panel.setBackground(color);
        panel.setLayout(null);
        frame.add(panel);

        label = new JLabel(" GYM");
        label.setBounds(500, 10, 250, 50);
        label.setFont(font1);
        panel.add(label);

        homedetail = new JLabel();
        homedetail.setText("Welcome to Abhi's Flex Zone!");
        homedetail.setBounds(0, 80, 1125, 50);
        homedetail.setHorizontalAlignment(SwingConstants.CENTER);
        homedetail.setFont(font2);
        panel.add(homedetail);

        service = new JLabel();
        service.setText("Please select an option below:");
        service.setBounds(0, 130, 1125, 50);
        service.setHorizontalAlignment(SwingConstants.CENTER);
        service.setFont(font3);
        panel.add(service);

        int buttonWidth = 300;
        int buttonHeight = 80;
        int centerX = (1125 - buttonWidth) / 2;

        regmember= new JButton("Regular Member"); regmember.setFont(font2);
        regmember.setBounds(centerX, 210, buttonWidth, buttonHeight);
        regmember.addActionListener(this);
        panel.add(regmember);

        premember= new JButton("Premium Member"); premember.setFont(font2);
        premember.setBounds(centerX, 310, buttonWidth, buttonHeight);
        premember.addActionListener(this);
        panel.add(premember);

        frame.setVisible(true);
    }

    public static void main(String[] args){
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        GymGUI gymGUI= new GymGUI();
        gymGUI.abhi();
    }
}