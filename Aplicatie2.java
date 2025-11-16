import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
public class Aplicatie2 extends JFrame{
    JTextArea textArea = new JTextArea(5, 10);//zona de text pt planificare
    JLabel eticheta = new JLabel();
    //Subpunct 1:Interfata grafica
    public Aplicatie2(){
        super("My app");
        this.setSize(600, 600);
        this.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        MyCanvas2 myCanvas = new MyCanvas2();
        this.add(myCanvas);
        gbc.gridwidth = 4;
        gbc.gridx = 4;
        gbc.gridy = 0;
//Subpunct2:Choice/List(Eveniment)
        String[] activitati = {"Munca", "Relaxare", "Sport"};
        JComboBox<String>comboBox = new JComboBox<>
                (activitati);
        comboBox.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String comboBoxGetItem = (String)
                        comboBox.getSelectedItem();
                if ((comboBoxGetItem.equals("Munca"))) {
                    myCanvas.setActivitate("Munca");
                } else if (comboBoxGetItem.equals("Relaxare")) {
                    myCanvas.setActivitate("Relaxare");
                } else if (comboBoxGetItem.equals("Sport")) {
                    myCanvas.setActivitate("Sport");
                }
            }
        });
        this.add(comboBox,gbc);
//"Durata"
        gbc.gridx = 4;
        gbc.gridy = 1;
        JTextField textField = new JTextField("Durata");
        this.add(textField,gbc);
//Butonul "Adauga" si functionalitati legate
        gbc.gridx = 8;
        gbc.gridy = 1;
        JButton butonAdauga = new JButton("Adauga");
        butonAdauga.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
// subpunctul 2
                myCanvas.setActivitate((String)
                        comboBox.getSelectedItem());
                myCanvas.setDurata(textField.getText());
// subpunctul 3
                textArea.append(myCanvas.getActivitate()+ " - " +
                        myCanvas.getDurata() + "\n");
// Subpunctul 5
                try{
                    if(myCanvas.getDurata().equals("Durata")){
                        eticheta.setText("Durata nu este specificata");
                    }else{
                        eticheta.setText("");
                    }
                }catch(RuntimeException exception){
                    exception.printStackTrace();
                }
                myCanvas.repaint();
            }
        });
        this.add(butonAdauga,gbc);
//Label Planificare + zona JTextArea
        gbc.gridx = 4;
        gbc.gridy = 2;
        JLabel label = new JLabel("Planificare");
        this.add(label,gbc);
        gbc.gridx = 4;
        gbc.gridy = 3;
//Butonul "salveaza"
        gbc.gridx = 0;
        gbc.gridy = 4;
        JButton butonSalveaza = new JButton("Salveaza");
// subpunctul 4(citire in fisier)
        butonSalveaza.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try{
                    FileWriter writer = new FileWriter("planificare.txt");
                    writer.write(textArea.getText());
                    writer.close();
                } catch (IOException ex) {
                    ex.printStackTrace();
                }
            }
        });
        this.add(butonSalveaza,gbc);
//Adaugarea etichetei goale
        gbc.gridx = 4;
        gbc.gridy = 4;
        this.add(eticheta,gbc);
        this.setVisible(true);
        this.addWindowListener(new MyWindowAdapter2());
    }
}
class Test2{
    public static void main(String[] args) {
        new Aplicatie2();
    }
}
class MyCanvas2 extends Canvas {
    private String activitate = "";
    private String durata = "";
    private JTextArea textArea = new JTextArea();
    Graphics g;
    public MyCanvas2() {
        this.setSize(300, 300);
        this.setBackground(Color.PINK);
    }
    @Override
    public void paint(Graphics g) {
        drawText(g);
    }
    public JTextArea getTextArea() {
        return textArea;
    }
    public void setTextArea(JTextArea textArea) {
        this.textArea = textArea;
    }
    public void drawText(Graphics g) {
        g.setColor(Color.BLACK);
        g.drawString(activitate + " - " + durata, 10, 20);
    }
    public void setActivitate(String activitate) {
        this.activitate = activitate;
    }
    public String getActivitate() {
        return activitate;
    }
    public String getDurata() {
        return durata;
    }
    public void setDurata(String durata) {
        this.durata = durata;
    }
}
class MyWindowAdapter2 extends WindowAdapter{
    @Override
    public void windowClosing(WindowEvent e){
        System.exit(1);
    }
}