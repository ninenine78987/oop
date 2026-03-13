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
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ChatDemo implements ActionListener, WindowListener {

    private JFrame fr;
    private JPanel bottomPanel;
    private JPanel buttonPanel;
    private JTextArea txtA;
    private JTextField txt;
    private JButton sub;
    private JButton reset;

    public ChatDemo() {

        fr = new JFrame();

        txtA = new JTextArea(20,45);
        txtA.setEditable(false);

        txt = new JTextField(45);

        sub = new JButton("Submit");
        reset = new JButton("Reset");

        bottomPanel = new JPanel();
        buttonPanel = new JPanel();

        fr.setLayout(new BorderLayout());

        JScrollPane scroll = new JScrollPane(txtA);
        fr.add(scroll, BorderLayout.CENTER);

        fr.add(bottomPanel, BorderLayout.SOUTH);

        bottomPanel.setLayout(new GridLayout(2,1));
        bottomPanel.add(txt);

        bottomPanel.add(buttonPanel);

        buttonPanel.add(sub);
        buttonPanel.add(reset);

        sub.addActionListener(this);
        reset.addActionListener(this);

        fr.addWindowListener(this);

        loadFile();

        fr.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        fr.pack();
        fr.setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        if(e.getSource() == sub){

            String message = txt.getText();

            LocalDateTime now = LocalDateTime.now();
            DateTimeFormatter format =
                    DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

            txtA.append("[" + now.format(format) + "] " + message + "\n");

            txt.setText("");
        }

        if(e.getSource() == reset){
            txtA.setText("");
        }
    }

    private void loadFile() {

        File f = new File("ChatDemo.dat");

        if(f.exists()){

            try(BufferedReader br = new BufferedReader(new FileReader(f))){

                String line;

                while((line = br.readLine()) != null){
                    txtA.append(line + "\n");
                }

            }catch(IOException ex){
                ex.printStackTrace();
            }
        }
    }

    private void saveFile() {

        try(BufferedWriter bw =
            new BufferedWriter(new FileWriter("ChatDemo.dat"))){

            bw.write(txtA.getText());

        }catch(IOException ex){
            ex.printStackTrace();
        }
    }

    public void windowClosing(WindowEvent e){
        saveFile();
    }

    public void windowOpened(WindowEvent e){}
    public void windowClosed(WindowEvent e){}
    public void windowIconified(WindowEvent e){}
    public void windowDeiconified(WindowEvent e){}
    public void windowActivated(WindowEvent e){}
    public void windowDeactivated(WindowEvent e){}

    public static void main(String[] args) {
        new ChatDemo();
    }
}