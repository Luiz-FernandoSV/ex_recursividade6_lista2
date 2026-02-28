package controller;

public class Controller{
    public Controller(){
        super();
    }

    /* 
    6. Faça uma função recursiva que, dado um vetor,
    inverta seus valores (O valor que está na posição zero
    troca de lugar com o valor que está na última posição,
    o valor que está na posição um troca de lugar com
    valor que está na penúltima posição e assim por diante).
    Testar com um vetor de 10 e um de 11 posições.
    */

    public int[] inverterVetor(int[] vetor, int contador){
        if(contador == ((vetor.length - 1) / 2)){
            System.out.println("Meio do vetor: "+contador+ " | valor: "+vetor[contador]);
            return vetor;
            // Condição de parada: caso a recursão chegue no meio do vetor, retorne o vetor invertido
        }

        System.out.println("Posicao: ["+contador+"] e valor: "+vetor[contador]);
        System.out.println("Troca entre ["+(vetor.length - 1)+" - "+contador+"] e ["+contador+"]");
        System.out.println("");

        // Inversão dos valores
        int aux = vetor[(vetor.length - 1) - contador];
        vetor[(vetor.length - 1) - contador] = vetor[contador];
        vetor[contador] = aux;

        // Chamada recursiva
        return inverterVetor(vetor,contador-1);
    }

    /* Ex: {1,2,3,4,5,6,7} tamanho = 7 | contador = 7 | indices = {0,1,2,3,4,5,6}
        1[6 - 6] = 7[6]
        2[6 - 5] = 6[5]
        3[6 - 4] = 5[4]
        4[6 - 3] = 4[3] | contador(3) == 6 / 2 retorna o vetor

        retorna o seguinte vetor: {7,6,5,4,3,2,1}
     */
}
    