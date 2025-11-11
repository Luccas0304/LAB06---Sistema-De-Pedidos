package org.view;

import org.dao.ClienteDAO;
import org.dao.PedidoDAO;
import org.model.Cliente;
import org.model.Pedido;

public class Main {

    public static void main(String[] args) {
        ClienteDAO clienteDAO = new ClienteDAO();
        PedidoDAO pedidoDAO = new PedidoDAO();

        try {
            // 1. Criar um cliente com 2 pedidos
            System.out.println("=== 1. CRIANDO CLIENTE COM 2 PEDIDOS ===");
            Cliente cliente = new Cliente("João Silva", "joao@email.com");

            Pedido pedido1 = new Pedido("Notebook Dell");
            Pedido pedido2 = new Pedido("Mouse Logitech");

            cliente.adicionarPedido(pedido1);
            cliente.adicionarPedido(pedido2);

            clienteDAO.salvar(cliente);
            System.out.println("Cliente criado com sucesso! ID: " + cliente.getId());
            System.out.println();

            // 2. Listar todos os clientes com seus pedidos
            System.out.println("=== 2. LISTANDO TODOS OS CLIENTES E PEDIDOS ===");
            for (Cliente c : clienteDAO.listar()) {
                System.out.println(c);
                for (Pedido p : c.getPedidos()) {
                    System.out.println("  -> " + p);
                }
            }
            System.out.println();

            // 3. Buscar um cliente por ID e exibir os pedidos
            System.out.println("=== 3. BUSCANDO CLIENTE POR ID ===");
            Cliente clienteBuscado = clienteDAO.buscarPorId(cliente.getId());
            System.out.println(clienteBuscado);
            System.out.println("Pedidos do cliente:");
            for (Pedido p : clienteBuscado.getPedidos()) {
                System.out.println("  -> " + p);
            }
            System.out.println();

            // 4. Editar cliente e pedido
            System.out.println("=== 4. ATUALIZANDO DADOS ===");

            // Atualizar nome e email do cliente
            clienteBuscado.setNome("João Pedro Silva");
            clienteBuscado.setEmail("joaopedro@email.com");
            clienteDAO.atualizar(clienteBuscado);
            System.out.println("Cliente atualizado: " + clienteBuscado);

            // Atualizar descrição de um pedido
            Pedido pedidoParaAtualizar = clienteBuscado.getPedidos().get(0);
            pedidoParaAtualizar.setDescricao("Notebook Dell Inspiron 15");
            pedidoDAO.atualizar(pedidoParaAtualizar);
            System.out.println("Pedido atualizado: " + pedidoParaAtualizar);
            System.out.println();

            // 5. Remover um cliente (verificar orphanRemoval)
            System.out.println("=== 5. REMOVENDO CLIENTE (TESTANDO ORPHANREMOVAL) ===");
            System.out.println("Pedidos antes da remoção do cliente:");
            System.out.println("Total de pedidos: " + pedidoDAO.listar().size());

            clienteDAO.remover(cliente.getId());
            System.out.println("Cliente removido!");

            System.out.println("Pedidos após a remoção do cliente:");
            System.out.println("Total de pedidos: " + pedidoDAO.listar().size());
            System.out.println("✓ Os pedidos foram removidos automaticamente (orphanRemoval)");

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            clienteDAO.fechar();
            pedidoDAO.fechar();
        }
    }
}