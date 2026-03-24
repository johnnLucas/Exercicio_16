package com.mycompany.exercicio_16;
import javax.swing.JOptionPane;
public class Exercicio_16 {

    public static void main(String[] args) {
      int controle;
      double n1, n2, adicao, sub, mult, div, resultado;
      
      n1 = Double.parseDouble(JOptionPane.showInputDialog("Digite o primeiro número"));
      n2 = Double.parseDouble(JOptionPane.showInputDialog("Digite o segundo número"));
      
      controle = Integer.parseInt(JOptionPane.showInputDialog("Digite a operação desejada: " + " \n 1 - adição \n 2 - subtração \n 3 - Multiplicação \n 4 - Divisão"));
  
      switch (controle){
          case 1:
             resultado = n1 + n2; 
             JOptionPane.showMessageDialog(null, "O resultado é: " + resultado);
          break;
          
          case 2:
             resultado = n1 - n2; 
             JOptionPane.showMessageDialog(null, "O resultado é: " + resultado);
              
          break;
          
          case 3:
              resultado = n1 * n2;
              JOptionPane.showMessageDialog(null, "O resultado é: " + resultado);
              
          break;
          
          case 4:
              resultado = n1 / n2;
              JOptionPane.showMessageDialog(null, "O resultado é: " + resultado);
              
          break;
          
          default: 
          
          break;
          
          
          
      }
    
  
      
      
    
    }
}
