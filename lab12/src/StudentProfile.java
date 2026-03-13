/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author nnara
 */
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.io.*;

public class StudentProfile implements ActionListener, WindowListener {

    private JFrame fr;
    private JPanel p;
    private JLabel idLabel, nameLabel, moneyLabel;
    private JTextField idField, nameField, moneyField;
    private JButton depoBtn, withdBtn;

    private Student st;

    public StudentProfile() {

        st = new Student();

        fr = new JFrame("StudentView");
        p = new JPanel();

        idLabel = new JLabel("ID:");
        nameLabel = new JLabel("Name:");
        moneyLabel = new JLabel("Money:");

        idField = new JTextField(10);
        nameField = new JTextField(10);
        moneyField = new JTextField(10);

        moneyField.setText("0");

        depoBtn = new JButton("Deposit");
        withdBtn = new JButton("Withdraw");

        fr.add(p);
        p.setLayout(new GridLayout(4,2,5,5));

        p.add(idLabel);
        p.add(idField);

        p.add(nameLabel);
        p.add(nameField);

        p.add(moneyLabel);
        p.add(moneyField);

        p.add(depoBtn);
        p.add(withdBtn);

        depoBtn.addActionListener(this);
        withdBtn.addActionListener(this);

        fr.addWindowListener(this);

        loadStudent();

        fr.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        fr.pack();
        fr.setLocationRelativeTo(null);
        fr.setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        st.setID(Integer.parseInt(idField.getText()));
        st.setName(nameField.getText());
        st.setMoney(Integer.parseInt(moneyField.getText()));

        if(e.getSource() == depoBtn){

            st.setMoney(st.getMoney() + 100);

        } else if(e.getSource() == withdBtn){

            st.setMoney(st.getMoney() - 100);
        }

        moneyField.setText(String.valueOf(st.getMoney()));
    }

    private void loadStudent() {

        File f = new File("StudentM.dat");

        if(f.exists()){

            try(ObjectInputStream ois =
                new ObjectInputStream(new FileInputStream(f))){

                st = (Student) ois.readObject();

                idField.setText(String.valueOf(st.getID()));
                nameField.setText(st.getName());
                moneyField.setText(String.valueOf(st.getMoney()));

            } catch(Exception ex){
                ex.printStackTrace();
            }
        }
    }

    private void saveStudent() {

        st.setID(Integer.parseInt(idField.getText()));
        st.setName(nameField.getText());
        st.setMoney(Integer.parseInt(moneyField.getText()));

        try(ObjectOutputStream oos =
            new ObjectOutputStream(new FileOutputStream("StudentM.dat"))){

            oos.writeObject(st);

        } catch(IOException ex){
            ex.printStackTrace();
        }
    }

    public void windowClosing(WindowEvent e){
        saveStudent();
    }

    public void windowOpened(WindowEvent e){}
    public void windowClosed(WindowEvent e){}
    public void windowIconified(WindowEvent e){}
    public void windowDeiconified(WindowEvent e){}
    public void windowActivated(WindowEvent e){}
    public void windowDeactivated(WindowEvent e){}

    public static void main(String[] args) {
        new StudentProfile();
    }
}