package br.com.fiap;

public class TemplateReciboDeCompra {
    public static void main(String[] args){
        String nomeCliente = "Ronaldo Almeida";
        String[] listaProdutos = {"Teclado Sem Fio", "Mouse Sem Fio", "Tapete de Mouse", "Monitor LCD 15", "HeadSet Sem Fio"};
        double[] listaPrecos = {45.90,25.50,10.00,250.45,35.90};

        StringBuilder reciboBuilder = new StringBuilder();
        double valorTotal = 0;

        //Cabeçalho
        reciboBuilder
                .append("===RECIBO DE COMPRA===\n")
                .append("Cliente: ").append(nomeCliente).append("\n")
                .append("---------------------------\n");
        // Itens do Pedido
        for (int i = 0 ; i < listaProdutos.length; i++){
            reciboBuilder
                    .append("- ").append(listaProdutos[i])
                    .append(" (").append(String.format("R$%.2f", listaPrecos[i])).append(")").append("\n");
        }
        //Rodapé
        reciboBuilder
                .append("--------------------------------------\n")
                .append("Total a pagar: ").append(String.format("R$%.2f", valorTotal)).append("\n")
                .append("Obrigado pela sua preferência!");

        System.out.println(reciboBuilder.toString());
    }
}
