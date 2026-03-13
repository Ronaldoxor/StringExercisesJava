package br.com.fiap;

import java.util.Scanner;

public class ExtratorDeDominiosCorporativos {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Informe o e-mail: ");

        String emailCorporativo = input.next();

        String dominioCorporativo = null;
        int indiceArroba = emailCorporativo.indexOf("@");

        if(indiceArroba != -1){
            dominioCorporativo = emailCorporativo.substring(indiceArroba + 1);
            System.out.println("Domínio extraído: " + dominioCorporativo);
        }else{
            System.out.println("E-mail inválido");
        }
    }
}
