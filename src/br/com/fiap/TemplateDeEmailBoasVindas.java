package br.com.fiap;

public class TemplateDeEmailBoasVindas {
    public static void main(String[] args){
        String nomeUsuario = "Ronaldo Almeida";
        String nomeAplicacao = "Portal do Aluno - FIAP";

        //Inicializa o StringBuilder
        StringBuilder emailBuilder = new StringBuilder();

        //Constrói o corpo do e-mail
        emailBuilder
                .append("Olá ").append(nomeUsuario).append("! \n\n")
                .append("Bem vindo(a) à ").append(nomeAplicacao).append("! \n")
                .append("Estamos muito felizes por te ter conosco.\n\n")
                .append("Atenciosamente,\n")
                .append("Equipe ").append(nomeAplicacao)
        ;

        System.out.println(emailBuilder.toString());
    }
}
