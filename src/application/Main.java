package application;

import program.Fabricante;
import program.Pneu;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Fabricante fabricante = new Fabricante("50.567.288/0001-59","Michelin"," SOCIEDADE MICHELIN DE PARTICIPACOES INDUST E COMERCIO LTDA");
        Pneu pneu = new Pneu(1,"Michelin Energy XM2",110,fabricante);

        System.out.println(pneu);
        System.out.println();
        mostrar(pneu);
        mostrar(pneu);
        mostrar(pneu);

    }
    public static void mostrar(Pneu pneu){
        int horaInical, horaFinal;
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite a hora inicial do uso: ");
        horaInical = sc.nextInt();
        System.out.println("Digite a hora final do uso: ");
        horaFinal = sc.nextInt();
        System.out.println();

        if (pneu.desgastar(horaInical,horaFinal)) {
            System.out.println("Indice de vida: "+pneu.getIndiceDeVida()+
                    "\nHoras de uso: "+ pneu.getHorasDeUso()+
                    "\nEstado do pneu: "+pneu.getEstado()
            );
            System.out.println();
        }else {
            System.out.println("Pneu fora de uso!");
        }

    }
}
