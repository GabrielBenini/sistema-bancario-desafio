import java.util.*;
import java.util.concurrent.TimeUnit;

public class BancoDigitalHackaton {
    private static Set<Cliente> clientes = new HashSet<>();
    private static Map<Integer, Conta> contas = new HashMap<>();
    private static int numeroConta = 1001;

    public static void main(String[] args) throws InterruptedException {
        Scanner in = new Scanner(System.in);
        boolean rodando = true;

        while (rodando) {
            System.out.println("\n=== MENU BANCO DIGITAL ===");
            System.out.println("1 - Cadastrar Cliente");
            TimeUnit.MILLISECONDS.sleep(500);
            System.out.println("2 - Cadastrar Conta");
            TimeUnit.MILLISECONDS.sleep(300);
            System.out.println("3 - Depósito");
            TimeUnit.MILLISECONDS.sleep(300);
            System.out.println("4 - Saque");
            TimeUnit.MILLISECONDS.sleep(300);
            System.out.println("5 - Transferência");
            TimeUnit.MILLISECONDS.sleep(300);
            System.out.println("6 - Consultar Saldo");
            TimeUnit.MILLISECONDS.sleep(300);
            System.out.println("7 - Extrato");
            TimeUnit.MILLISECONDS.sleep(300);
            System.out.println("8 - Listar Clientes");
            TimeUnit.MILLISECONDS.sleep(300);
            System.out.println("9 - Sair");
            TimeUnit.MILLISECONDS.sleep(300);
            System.out.print("Escolha: ");

            int opcao = Integer.parseInt(in.nextLine());

            switch (opcao) {
                case 1: cadastrarCliente(in); break;
                case 2: cadastrarConta(in); break;
                case 3: deposito(in); break;
                case 4: saque(in); break;
                case 5: transferencia(in); break;
                case 6: consultarSaldo(in); break;
                case 7: extrato(in); break;
                case 8: listarClientes(); break;
                case 9: rodando = false; break;
                default: System.out.println("Opção inválida!");
            }
        }
        in.close();
    }

    private static void cadastrarCliente(Scanner sc) {
        System.out.print("Nome: ");
        String nome = sc.nextLine();

        System.out.print("CPF: ");
        String cpf = sc.nextLine();

        Cliente novoCliente = new Cliente(nome, cpf);
        if (clientes.contains(novoCliente)) {
            System.out.println("Cliente com este CPF já cadastrado!");
        } else {
            clientes.add(novoCliente);
            System.out.println("Cliente cadastrado com sucesso.");
        }
    }

    private static void cadastrarConta(Scanner sc) {
        System.out.print("CPF do cliente: ");
        String cpf = sc.nextLine();

        Cliente clienteEncontrado = null;
        for (Cliente c : clientes) {
            if (c.getCpf().equals(cpf)) {
                clienteEncontrado = c;
                break;
            }
        }

        if (clienteEncontrado == null) {
            System.out.println("Cliente não encontrado.");
            return;
        }

        Conta novaConta = new Conta(numeroConta, clienteEncontrado);
        contas.put(numeroConta, novaConta);
        System.out.println("Conta criada com sucesso. Número da conta: " + numeroConta);
        numeroConta++;
    }

    private static void deposito(Scanner sc) {
        System.out.print("Número da conta: ");
        int numero = Integer.parseInt(sc.nextLine());

        Conta conta = contas.get(numero);
        if (conta == null) {
            System.out.println("Conta não encontrada.");
            return;
        }

        System.out.print("Valor do depósito: ");
        double valor = Double.parseDouble(sc.nextLine());

        if (valor <= 0) {
            System.out.println("Valor inválido.");
            return;
        }

        conta.depositar(valor);
        System.out.println("Depósito realizado com sucesso.");
    }

    private static void saque(Scanner sc) {
        System.out.print("Número da conta: ");
        int numero = Integer.parseInt(sc.nextLine());

        Conta conta = contas.get(numero);
        if (conta == null) {
            System.out.println("Conta não encontrada.");
            return;
        }

        System.out.print("Valor do saque: ");
        double valor = Double.parseDouble(sc.nextLine());

        boolean sucesso = conta.sacar(valor);
        if (sucesso) {
            System.out.println("Saque realizado com sucesso.");
        } else {
            System.out.println("Saldo insuficiente.");
        }
    }

    private static void transferencia(Scanner sc) {
        System.out.print("Conta origem: ");
        int origem = Integer.parseInt(sc.nextLine());
        Conta contaOrigem = contas.get(origem);
        if (contaOrigem == null) {
            System.out.println("Conta de origem não encontrada.");
            return;
        }

        System.out.print("Conta destino: ");
        int destino = Integer.parseInt(sc.nextLine());
        Conta contaDestino = contas.get(destino);
        if (contaDestino == null) {
            System.out.println("Conta de destino não encontrada.");
            return;
        }

        System.out.print("Valor da transferência: ");
        double valor = Double.parseDouble(sc.nextLine());

        boolean sucesso = contaOrigem.transferir(valor, contaDestino);
        if (sucesso) {
            System.out.println("Transferência realizada com sucesso.");
        } else {
            System.out.println("Saldo insuficiente para transferência.");
        }
    }

    private static void consultarSaldo(Scanner sc) {
        System.out.print("Número da conta: ");
        int numero = Integer.parseInt(sc.nextLine());

        Conta conta = contas.get(numero);
        if (conta == null) {
            System.out.println("Conta não encontrada.");
            return;
        }

        System.out.printf("Saldo atual: R$ %.2f\n", conta.getSaldo());
    }

    private static void extrato(Scanner sc) {
        System.out.print("Número da conta: ");
        int numero = Integer.parseInt(sc.nextLine());

        Conta conta = contas.get(numero);
        if (conta == null) {
            System.out.println("Conta não encontrada.");
            return;
        }

        System.out.println("=== Extrato da Conta " + numero + " ===");
        conta.mostrarExtrato();
    }

    private static void listarClientes() {
        if (clientes.isEmpty()) {
            System.out.println("Nenhum cliente cadastrado.");
            return;
        }

        System.out.println("=== Clientes Cadastrados ===");
        for (Cliente c : clientes) {
            System.out.println(c);
        }
    }
}
