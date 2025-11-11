/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package br.edu.etec.AtvEnum.teste;
import br.edu.etec.AtvEnum.model.StatusPedido;

/**
 *
 * @author Administrador
 */
// Classe principal que utiliza o Enum StatusPedido
public class PedidoApp {
    public static void main(String[] args) {
    //Pedido começa como novo
    StatusPedido status = StatusPedido.NOVO;
    System.out.println("Status atual: " + status);

    //Atualiza o status para PROCESSANDO
    status = StatusPedido.PROCESSANDO;
    System.out.println("Agora o pedido esta: " + status);

    //Mostra uma mensagem enquanto o pedido está sendo processado
    if (status == StatusPedido.PROCESSANDO) {
        System.out.println("O pedido esta sendo preparado para envio");
    }

    //Finaliza o pedido
    status = StatusPedido.ENTREGUE;
    System.out.println("Pedido finalizado com status: " + status);

    //Mostra todos os status disponíveis no enum
    System.out.println("\n" + "Lista  de status possiveis:");
    for (StatusPedido s : StatusPedido.values()) {
        System.out.println("- " + s);
    }
    }}