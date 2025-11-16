import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.Random;

public class Aplicatie3 extends JFrame {
    int count0 = 0;
    int countX = 0;
    JTextArea textArea = new JTextArea(5, 10);
    JLabel eticheta = new JLabel("");

    public Aplicatie3() {
        super("My app");
        this.setSize(600, 600);
        this.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        MyCanvas3 myCanvas = new MyCanvas3();
        this.add(myCanvas);
        gbc.gridwidth = 4;
        gbc.gridx = 4;
        gbc.gridy = 0;
        this.add(textArea, gbc);
//Configurare pozitie butonX
        gbc.gridx = 4;
        gbc.gridy = 1;
//Creare buton X
        JButton buttonX = new JButton("X");
//La apasarea pe X se deseneaza x pe canvas(eveniment) in pozitie aleatorie(sub. 2)
        buttonX.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                countX++; //Incremenatre buton X(sub. 3)
                myCanvas.setX(buttonX);//va fi desenat in Canvas
                textArea.setText("Nr aparitii x" + countX); //afisare in zona de text(sub. 3)
            }
        });
//Adaugare buton x in fereasta
        this.add(buttonX, gbc);
//Configurare buton 0
        gbc.gridx = 8;
        gbc.gridy = 1;
//Creare buton 0
        JButton button0 = new JButton("0");
//La apasarea pe 0 se deseneaza 0 pe canvas(eveniment) in pozitie aleatorie(sub. 2)
        button0.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                count0++; //Incremenatre buton 0(sub. 3)
                myCanvas.setZero(buttonX);//va fi desenat in Canvas
                textArea.append("Nr aparitii 0" + count0); //afisare in zona de text(sub. 3)
                myCanvas.repaint(); //redeseneaza zona in canvas
            }
        });
        this.add(button0, gbc);
//buton SALVEAZA
        gbc.gridx = 0;
        gbc.gridy = 2;
        JButton butonSalveaza = new JButton("SALVEAZA");
//Salvare in fisier(sub. 4)
        butonSalveaza.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    FileWriter writer = new FileWriter("rezultat.txt");
                    writer.write(textArea.getText());
                    writer.close();
                } catch (IOException ex) {
                    throw new RuntimeException(ex);
                }
            }
        });
        this.add(butonSalveaza, gbc);
//Eticheta
        gbc.gridx = 0;
        gbc.gridy = 3;
        this.add(eticheta, gbc);
        this.addWindowListener(new MyWindowAdapter3());
        this.setVisible(true);
    }
}

//Clasa Test
class Test3 {
    public static void main(String[] args) {
        new Aplicatie3();
    }
}

//Zona de desen
class MyCanvas3 extends Canvas {
    Graphics g;
    JButton xButton = new JButton();
    JButton zeroButton = new JButton();
    Random random = new Random();
    int x = 0;
    int y = 0;

    public MyCanvas3() {
        this.setSize(300, 300);
        this.setBackground(Color.PINK);
    }

    public JButton getXbutton() {
        return xButton;
    }

    public void setX(JButton x) {
        this.xButton = x;
    }

    public JButton getZero() {
        return zeroButton;
    }

    public void setZero(JButton zero) {
        this.zeroButton = zero;
    }

    //Redesenare automata la repaint
    @Override
    public void paint(Graphics g) {
        drawX(g);
        drawZero(g);
    }

    //Pozitie aleatorie si desenare x + sub. 5
    public void drawX(Graphics g) {
        g.setColor(Color.BLACK);
        x = random.nextInt(300);
        y = random.nextInt(300);
        g.drawString(xButton.getText(), x, y);
    }

    //Pozitie aleatorie sidesenare pt y
    public void drawZero(Graphics g) {
        g.setColor(Color.BLACK);
        x = random.nextInt(300);
        y = random.nextInt(300);
        g.drawString(zeroButton.getText(), x, y);
    }
}

class MyWindowAdapter3 extends WindowAdapter {
    @Override
    public void windowClosing(WindowEvent e) {
        System.exit(1);
    }
}