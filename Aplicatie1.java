import java.awt.*;
import java.awt.event.*;
import java.io.FileWriter;
import java.io.IOException;
import javax.swing.*;
import javax.swing.event.AncestorEvent;
import javax.swing.event.AncestorListener;
public class Aplicatie1 extends JFrame{
    public Aplicatie1() {
        super("Aplicatia mea");
        this.setSize(600, 600);
        this.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        MyCanvas myCanvas = new MyCanvas();
        this.add(myCanvas, gbc);
        gbc.gridx = 10;
        gbc.gridy = 0;
        gbc.gridwidth = 6;
//Componenta de tip choice/list
        String[] culori = {"ROSU", "VERDE", "ALBASTRU"};
        JComboBox<String> comboBox = new JComboBox<>
                (culori);
//Eveniment la culori(selectarea la culori si desenare la click)-subpunctul 2
        comboBox.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
//Aleg element din comboBox
                String comboBoxElement = (String)
                        comboBox.getSelectedItem();
                Color color = Color.WHITE;
                if (comboBoxElement.equals("ROSU")) {
                    color = Color.RED;
                } else if (comboBoxElement.equals("VERDE")) {
                    color = Color.GREEN;
                } else if (comboBoxElement.equals("ALBASTRU")) {
                    color = Color.BLUE;
                }
                myCanvas.setColor(color);
                myCanvas.draw();
            }
        });
        this.add(comboBox, gbc);
//Subpunctul 3:La fiecare actiune din afisare se completeaza in campul text "Istoric"
//noua culoare si pozitia la care a fost afisat x si y
        gbc.gridwidth = 30;
        gbc.gridx = 10;
        gbc.gridy = 5;
        JTextArea textArea = new JTextArea(1, 10);
        textArea.addAncestorListener(new AncestorListener() {
            @Override
            public void ancestorAdded(AncestorEvent event) {
                myCanvas.setTextArea(textArea);
            }
            @Override
            public void ancestorRemoved(AncestorEvent event) {
            }
            @Override
            public void ancestorMoved(AncestorEvent event) {
            }
        });
        this.add(textArea, gbc);
//Butonul SALVEAZA (in fisier)
        gbc.gridx = 0;
        gbc.gridy = 6;
        JButton salveaza = new JButton("SALVEAZA");
        salveaza.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
//asa scriu in fisier
                try {
                    FileWriter writer = new
                            FileWriter("iesire_culori.txt");
                    writer.write(textArea.getText());
                    writer.close();
                } catch (IOException exception) {
                    exception.printStackTrace();
                }
            }
        });
        this.add(salveaza, gbc);
        this.addWindowListener(new MyWindowAdapter());
        this.setVisible(true);
    }
}
//Clasa Canvas
class MyCanvas extends Canvas{
    JTextArea textArea = new JTextArea();
    int x= 0;
    int y = 0;
    Graphics g;
    Color color = Color.BLACK;
    public MyCanvas() {
        this.setSize(300, 300);
        this.setBackground(Color.WHITE);
//la click:desenare patrat si completare istoric
        this.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                x = e.getX();
                y = e.getY();
//pt a aparea in istoric
                textArea.append(color.toString() + "," + "(" + x + "," +
                        y + ")\n");
                repaint();
            }
        });
    }
    //setam culoarea cin ComboBox
    public Color setColor(Color c){
        this.color = c;
        return color;
    }
    //legam zona "Istoric"
    public JTextArea setTextArea(JTextArea j){
        this.textArea = j;
        return textArea;
    }
    @Override
    public void paint(Graphics g){
        g.setColor(color);
        g.fillRect(x,y,100,100); //desenare patrat
        draw();
    }
    public void draw(){
        g.setColor(color);
        g.drawRect(x,y,100,100); //contur
    }
}
class Test{
    public static void main(String[] args) {
        new Aplicatie1();
    }
}
class MyWindowAdapter extends WindowAdapter {
    @Override
    public void windowClosing(WindowEvent e){
        System.exit(1);
    }
}