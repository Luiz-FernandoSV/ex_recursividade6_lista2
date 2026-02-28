package view;

//import javax.swing.*;
import controller.*;

public class Main{
    public static void main(String args[]){
        Controller controller = new Controller();

        int[] vetor = {1,2,3,4,5,6,7,8,9,10,11};
        int[] vetorPar = {1,2,3,4,5,6,7,8,9,10};
        int[] vetorInvertido = controller.inverterVetor(vetor, (vetor.length - 1));
        int[] vetorParInvertido = controller.inverterVetor(vetorPar, (vetorPar.length - 1));
        System.out.println("Vetor com 11 posicoes: ");

        for(int valor : vetorInvertido){
            System.out.print(valor+",");
        }
        System.out.println("");
        System.out.println("Vetor com 10 posicoes: ");


        for(int valor : vetorParInvertido){
            System.out.print(valor+",");
        }
    }
}