import java.util.Scanner;

public class BankingApp {

    static void main() {

        String name = "Gustavo";
        String account = "corrente";
        double balance = 643.56;
        double add;
        double transfer;
        int choice;

        boolean running = true;

        Scanner reading = new Scanner(System.in);


        System.out.println("******************************");
        System.out.println("nome: "+ name);
        System.out.println("tipo de conta: "+ account);
        System.out.println("saldo: R$"+ balance);
        System.out.println("******************************");


        while (running) {

            System.out.println("\nOperações");
            System.out.println("1) Consultar saldo");
            System.out.println("2) Receber valor");
            System.out.println("3) Transferir valor");
            System.out.println("4) Sair");

            System.out.println("Digite a opção desejada:");

            if (reading.hasNextInt()){
                choice = reading.nextInt();
            }else{
                System.out.println("Entrada invalida. Digite um número de 1 a 4.");
                reading.next();
                continue;
            }

            switch (choice) {

                case 1:
                    System.out.println("Saldo atual: R$ " + balance);
                    break;

                case 2:
                    System.out.println("Digite o valor que deseja depositar: ");
                    add = reading.nextDouble();

                    if (add <= 0){
                        System.out.println("Não é possivel realizar deposito");
                    }else {
                        balance = balance + add;
                        System.out.println("Saldo atual: R$ " + balance);
                    }
                    break;

                case 3:
                    System.out.println("Digite o valor que deseja tranferir: ");
                    transfer = reading.nextDouble();
                    if (transfer <= 0 ) {
                        System.out.println("Valor invalido");

                    } else if (transfer > balance) {
                        System.out.println("Saldo insuficiente");
                    } else {
                        balance = balance - transfer;
                        System.out.println("Saldo atual: R$ " + balance);
                    }

                    break;

                case 4:

                    running = false;
                    System.out.println("programa encerrado");
                    break;

                default:

                    System.out.println("Opção invalida");

                    break;
            }

        }
        reading.close();

        }
    }

