import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;

public class MyFrame1 extends JFrame {
    private long lastDisplayTime = System.currentTimeMillis();
    JLabel etichetaGoala = new JLabel("");

    public MyFrame1() {
        super("My app:)");
        this.setSize(600, 600);
        this.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        MyCanvas myCanvas = new MyCanvas();
        this.add(myCanvas);
        gbc.gridwidth = 4;
        gbc.gridx = 4;
        gbc.gridy = 0;
        String[] forme = {"patrat", "cerc", "text"};
        JComboBox<String> forma = new JComboBox<>(forme);
        forma.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (forma.getSelectedItem().equals("patrat")) {
                    myCanvas.setForma("patrat");
                } else if (forma.getSelectedItem().equals("cerc")) {
                    myCanvas.setForma("cerc");
                } else if (forma.getSelectedItem().equals("text")) {
                    myCanvas.setForma("text");
                }
            }
        });
        this.add(forma, gbc);
        gbc.gridx = 4;
        gbc.gridy = 1;
        JLabel labelX = new JLabel("X");
        this.add(labelX, gbc);
        gbc.gridx = 4;
        gbc.gridy = 2;
        JTextField textX = new JTextField(5);
        this.add(textX, gbc);
        gbc.gridx = 4;
        gbc.gridy = 3;
        JLabel labelY = new JLabel("Y");
        this.add(labelY, gbc);
        gbc.gridx = 4;
        gbc.gridy = 4;
        JTextField textY = new JTextField(5);
        this.add(textY, gbc);
        gbc.gridx = 4;
        gbc.gridy = 5;
        JLabel label = new JLabel("Istoric");
        this.add(label, gbc);
        gbc.gridx = 4;
        gbc.gridy = 6;
        JTextArea textArea = new JTextArea(5, 10);
        this.add(textArea, gbc);
        gbc.gridx = 0;
        gbc.gridy = 3;
        JButton afiseaza = new JButton("Afiseaza");
        afiseaza.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                myCanvas.setX(Integer.parseInt(textX.getText())); // pt a lua valoarea
                myCanvas.setY(Integer.parseInt(textY.getText()));
                if (myCanvas.getX() > 300 && myCanvas.getY() > 300
                ) {
                    etichetaGoala.setText("Depasire zona de desenare!");
                }
                long currentTime = System.currentTimeMillis(); //multithread
                long duration = (currentTime - lastDisplayTime) /
                        1000; // secunde
                lastDisplayTime = currentTime;
                myCanvas.repaint();
                textArea.append(myCanvas.getForma() + "-" + "(" +
                        myCanvas.getX() + ","
                        + myCanvas.getY() + ")" + duration +
                        "secunde\n");
            }
        });
        this.add(afiseaza, gbc);
        gbc.gridx = 3;
        gbc.gridy = 3;
        JButton salveaza = new JButton("Salveaza");
        salveaza.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    FileWriter writer = new FileWriter("fisier.txt");
                    writer.write(textArea.getText());
                    writer.close();
                } catch (IOException ex) {
                    throw new RuntimeException(ex);
                }
            }
        });
        this.add(salveaza, gbc);
        gbc.gridx = 0;
        gbc.gridy = 7;
        this.add(etichetaGoala, gbc);
        this.addWindowListener(new MyWindowAdapter());
        this.setVisible(true);
    }
}

class Test {
    public static void main(String[] args) {
        new MyFrame1();
    }
}

class MyCanvas extends Canvas {
    Graphics g;
    String forma;
    Random random = new Random();
    int x = 0;
    int y = 0;

    public MyCanvas() {
        this.setSize(300, 300);
        this.setBackground(Color.PINK);
    }

    @Override
    public void paint(Graphics g) {
        if (forma == null) return; //!! altfel am eroare
        g.setColor(Color.BLACK);
        if (forma.equals("patrat")) {
            g.drawRect(x, y, random.nextInt(80),
                    random.nextInt(80));
        } else if (forma.equals("cerc")) {
            g.drawOval(x, y, random.nextInt(80),
                    random.nextInt(80));
        } else if (forma.equals("text")) {
            g.drawString("Salut!", random.nextInt(80),
                    random.nextInt(80));
        }
    }

    @Override
    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    @Override
    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public String getForma() {
        return forma;
    }

    public void setForma(String forma) {
        this.forma = forma;
    }
}

class MyWindowAdapter extends WindowAdapter {
    @Override
    public void windowClosing(WindowEvent e) {
        System.exit(1);
    }
}

@Override
public int getY() {
    return y;
}

public void setY(int y) {
    this.y = y;
}

public String getForma() {
    return forma;
}

public void setForma(String forma) {
    this.forma = forma;
}
}

class MyWindowAdapter extends WindowAdapter {
    @Override
    public void windowClosing(WindowEvent e) {
        System.exit(1);
    }
}