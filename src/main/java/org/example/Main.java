package org.example;

import org.example.dao.AluguelDAO;
import org.example.dao.ClienteDAO;
import org.example.dao.FilmeDAO;
import org.example.models.Aluguel;
import org.example.models.AluguelDevolucao;
import org.example.models.Cliente;
import org.example.models.Filme;
import org.w3c.dom.ls.LSOutput;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class Main {

    static Scanner SC = new Scanner(System.in);

    public static void main(String[] args) {
        inicio();
    }


    public static void inicio() {

        boolean sair = false;

        System.out.println("=====MENU=====");
        System.out.println("1 - Cadastrar Cliente");
        System.out.println("2 - Cadastrar Filme ");
        System.out.println("3 - Realizar Aluguel");
        System.out.println("4 - Devolver Filme");
        System.out.println("5 - Clientes cadastrados");
        System.out.println("6 - Lista de Filmes ");
        System.out.println("7 - Alugados");
        System.out.println("8 - Aluguéis pendentes");

        System.out.println("0 - Sair");
        int opcao = SC.nextInt();
        SC.nextLine();

        switch (opcao) {
            case 1: {
                cadastrarCliente();

                break;
            }

            case 2: {
                cadastrarFilme();
                break;
            }

            case 3: {
                alugarFilme();
                break;
            }

            case 4: {
                devolverFilme();
                break;

            }

            case 5: {
                listarCliente();
                break;
            }
            case 0: {
                sair = true;
                break;
            }
        }

        if (!sair) {
            inicio();
        }
    }

    public static void cadastrarCliente() {

        System.out.println("Digite o nome do cliente");
        String nome = SC.nextLine();

        System.out.println("Digite o email do cliente");
        String email = SC.nextLine();

        Cliente cliente = new Cliente(nome, email);

        ClienteDAO dao = new ClienteDAO();

        dao.cadastrarCliente(cliente);
    }

    public static void cadastrarFilme() {

        System.out.println("Digite o titulo do filme");
        String titulo = SC.nextLine();

        System.out.println("Digite o genero do filme");
        String genero = SC.nextLine();

        System.out.println("Digite o ano de lançamento");
        int anoLancamento = SC.nextInt();

        Filme filme = new Filme(titulo, genero, anoLancamento);
        FilmeDAO dao = new FilmeDAO();

        dao.cadastrarFilme(filme);
    }

    public static void alugarFilme() {
        ClienteDAO dao = new ClienteDAO();

        List<Cliente> clientes = dao.listarCliente();

        for (Cliente cliente : clientes) {
            System.out.println(" ID:" + cliente.getId() + " NOME: " + cliente.getNome() + " EMAIL:" + cliente.getEmail());

        }
        System.out.println("Digite o ID do cliente que ira fazer a locação");
        int Clienteid = SC.nextInt();
        SC.nextLine();

        FilmeDAO filmeDAO = new FilmeDAO();

        List<Filme> filmes = filmeDAO.listarFilmes();

        for(Filme filme : filmes ) {

            System.out.println(" id:" + filme.getId() + " Titulo:" + filme.getTitulo() + " Genero:" + filme.getGenero());
        }

        System.out.println("Digite o id do filme que sera alugado ");
        int idFilme = SC.nextInt();
        SC.nextLine();

        LocalDate data = LocalDate.now();

        Aluguel aluguel = new Aluguel(idFilme,Clienteid,data,null);

        AluguelDAO aluguelDAO = new AluguelDAO();

        aluguelDAO.cadastrarAluguel(aluguel);
    }
    public static void devolverFilme() {

        AluguelDAO AluguelDAO = new AluguelDAO();

        List<AluguelDevolucao> devolucoes = AluguelDAO.listarAlugueisDevolucoes();

        for (AluguelDevolucao devolucao : devolucoes){
        System.out.println("id Aluguel: " + devolucao.getId() +
                " |Titulo Filme: " + devolucao.getTituloFilme() +
                " |Cliente:" + devolucao.getClienteNome() +
                " |Data de Locação:" + devolucao.getAluguel());
        }

        System.out.println("Digite o id do Aluguel que deseja devolver: ");
        int idAluguel = SC.nextInt();
        SC.nextLine();

        AluguelDAO.registroDevolucao(idAluguel);



    }

    public static void listarCliente() {
        ClienteDAO dao = new ClienteDAO();

        List<Cliente> clientes = dao.listarTodos();

        for (Cliente cliente : clientes) {
            System.out.println(" ID:" + cliente.getId() + " NOME: " + cliente.getNome() + " EMAIL:" + cliente.getEmail());
        }
    }
}
