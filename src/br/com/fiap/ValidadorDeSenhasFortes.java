package br.com.fiap;

import java.util.Scanner;

public class ValidadorDeSenhasFortes {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        System.out.print("Digite sua senha seguindo os padrões de senha forte: ");

        String senha = input.next();
        String regex = "^(?=.*[a-z])(?=.*[A-Z])(?=.*[!@#$%¨<>&*()])(?=.*\\d).{8,}$";

        if (senha.matches(regex)){
            System.out.println("Senha válida");
        }else{
            System.out.println("A senha informada não atende aos requisitos de segurança");
        }
    }
}
