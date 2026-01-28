import java.util.Scanner;
/**
 *
 * Numero = int
 * agencia = String
 * Nome cliente = String
 * saldo = double
 *
 * */
public class Main{
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite seu Nome: ");
        String nomeCliente = sc.nextLine();

        System.out.print("Digite sua Agência: ");
        String agencia = sc.nextLine();

        System.out.print("Digite o Número da Conta: ");
        int numeroContaCliente = sc.nextInt();

        System.out.print("Digite o Saldo da sua Conta: ");
        double saldoDaConta = sc.nextDouble();

        System.out.println("-----------------------------");
        System.out.printf("Olá %s, obrigado por criar uma conta em nosso banco...sua agência é %s, conta %d e seu saldo é R$ %.2f já está disponível para saque", nomeCliente, agencia, numeroContaCliente, saldoDaConta);




        sc.close();

    }
}