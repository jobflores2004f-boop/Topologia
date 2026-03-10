/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author mf634
 */

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class TopologiaAnillo extends JFrame {

    ArrayList<Nodo> nodos = new ArrayList<>();
    String mensaje = "";
    int nodoActual = -1;

    public TopologiaAnillo() {
        setTitle("Simulación Topología de Anillo");
        setSize(600,600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        for(int i=0;i<6;i++){
            nodos.add(new Nodo("PC"+(i+1)));
        }

        JPanel panel = new PanelRed();
        JButton enviar = new JButton("Enviar Mensaje");

        enviar.addActionListener(e -> {
            mensaje = JOptionPane.showInputDialog("Escribe el mensaje:");
            nodoActual = 0;
            repaint();
        });

        add(panel,BorderLayout.CENTER);
        add(enviar,BorderLayout.SOUTH);
    }

    class Nodo{
        String nombre;
        int x,y;

        public Nodo(String nombre){
            this.nombre = nombre;
        }
    }

    class PanelRed extends JPanel{

        public void paintComponent(Graphics g){
            super.paintComponent(g);

            int centroX = getWidth()/2;
            int centroY = getHeight()/2;
            int radio = 200;

            for(int i=0;i<nodos.size();i++){
                double angulo = 2*Math.PI*i/nodos.size();

                int x = centroX + (int)(radio*Math.cos(angulo));
                int y = centroY + (int)(radio*Math.sin(angulo));

                nodos.get(i).x = x;
                nodos.get(i).y = y;
            }

            g.setColor(Color.BLACK);

            for(int i=0;i<nodos.size();i++){
                Nodo n1 = nodos.get(i);
                Nodo n2 = nodos.get((i+1)%nodos.size());

                g.drawLine(n1.x,n1.y,n2.x,n2.y);
            }

            for(int i=0;i<nodos.size();i++){
                Nodo n = nodos.get(i);

                if(i==nodoActual)
                    g.setColor(Color.GREEN);
                else
                    g.setColor(Color.CYAN);

                g.fillOval(n.x-20,n.y-20,40,40);

                g.setColor(Color.BLACK);
                g.drawString(n.nombre,n.x-15,n.y-25);
            }

            if(nodoActual>=0){
                g.drawString("Mensaje: "+mensaje,20,20);

                Timer t = new Timer(1000,new ActionListener(){
                    public void actionPerformed(ActionEvent e){
                        nodoActual++;
                        if(nodoActual>=nodos.size())
                            nodoActual=0;
                        repaint();
                    }
                });

                t.setRepeats(false);
                t.start();
            }
        }
    }

    public static void main(String[] args) {
        new TopologiaAnillo().setVisible(true);
    }
}
