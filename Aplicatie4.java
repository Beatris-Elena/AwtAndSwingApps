import javax.swing.*;
import javax.swing.event.AncestorEvent;
import javax.swing.event.AncestorListener;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.FileWriter;
import java.io.IOException;

public class Aplicatie4 extends JFrame {
    JTextArea textArea = new JTextArea(5, 10);
    JLabel eticheta = new JLabel("");

    public Aplicatie4() {
        super("MY APP :)");
        this.setSize(600, 600);
        this.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        MyCanvas4 canvas = new MyCanvas4();
        this.add(canvas);
        gbc.gridwidth = 4;
        gbc.gridx = 5;
        gbc.gridy = 0;
//Componenta Choice/List
        String[] itemi = {"Important", "Normal", "Trivial"};
//Subpunct2
        JComboBox<String> comboBox = new JComboBox<>
                (itemi);
        comboBox.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (comboBox.getSelectedItem().equals("Important")) {
                    canvas.setColor(Color.RED);
                } else if
                (comboBox.getSelectedItem().equals("Normal")) {
                    canvas.setColor(Color.GREEN);
                } else if
                (comboBox.getSelectedItem().equals("Trivial")) {
                    canvas.setColor(Color.BLUE);
                }
            }
        });
        this.add(comboBox, gbc);
//Camp text etichetat"Notita"
        gbc.gridx = 5;
        gbc.gridy = 1;
        JLabel notita = new JLabel("Notita");
        this.add(notita, gbc);
        gbc.gridx = 5;
        gbc.gridy = 2;
        JTextField textField = new JTextField(15);
        this.add(textField, gbc);
//Buton Adauga + exceptie
        gbc.gridx = 5;
        gbc.gridy = 3;
        JButton buton = new JButton("Adauga");
        buton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    String nota = textField.getText();
                    if (nota.isEmpty()) {
                        throw new RuntimeException("Notiță lipsă");
                    }
                    textArea.append("Prioritate - " +
                            comboBox.getSelectedItem() + ", Notiță: " + nota + "\n");
                    canvas.repaint();
                    eticheta.setText(""); // Golește eticheta dacă totul e OK
                } catch (RuntimeException ex) {
                    eticheta.setText(ex.getMessage());
                }
            }
        });
        this.add(buton, gbc);
//camp text multilinie gol cu eticheta"Notite"
        gbc.gridx = 10;
        gbc.gridy = 2;
        JLabel notite = new JLabel("Notite");
        this.add(notite, gbc);
        gbc.gridx = 10;
        gbc.gridy = 3;
        this.add(textArea, gbc);
//butonul SALVEAZA
        gbc.gridx = 5;
        gbc.gridy = 4;
        JButton buton2 = new JButton("Salveaza");
        buton2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    FileWriter writer = new FileWriter("notite.txt");
                    writer.write(textArea.getText());
                    writer.close();
                } catch (IOException ex) {
                    throw new RuntimeException(ex);
                }
            }
        });
        this.add(buton2, gbc);
//Eticheta goala
        gbc.gridx = 10;
        gbc.gridy = 5;
        this.add(eticheta, gbc);
        this.addWindowListener(new MyWindowAdapter4());
        this.setVisible(true);
    }
}

class Test4 {
    public static void main(String[] args) {
        new Aplicatie4();
    }
}

class MyCanvas4 extends Canvas {
    Graphics g;
    Color color = new Color(0, 0, 0);

    public MyCanvas4() {
        this.setSize(300, 300);
        this.setBackground(Color.PINK);
    }

    public Color getColor(){
        return color;
    }
    public void setColor(Color color){
        this.color = color;
    }

    @Override
    public void paint(Graphics g) {
        g.setColor(color);
        g.drawOval(120, 120, 100, 100);
    }
}

class MyWindowAdapter4 extends WindowAdapter {
    @Override
    public void windowClosing(WindowEvent e) {
        System.exit(1);
    }
}