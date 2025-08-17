import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String nome;
        int idade;
        double salario;
        char sexo;
        char estadoCivil;

        while (true) {
            System.out.print("Digite o nome (mais de 3 caracteres): ");
            nome = scanner.nextLine();
            if (nome.length() > 3) break;
            System.out.println("Nome inválido!");
        }

        while (true) {
            System.out.print("Digite a idade (0 a 150): ");
            idade = scanner.nextInt();
            if (idade >= 0 && idade <= 150) break;
            System.out.println("Idade inválida!");
        }

        while (true) {
            System.out.print("Digite o salário (maior que 0): ");
            salario = scanner.nextDouble();
            if (salario > 0) break;
            System.out.println("Salário inválido!");
        }

        scanner.nextLine();

        while (true) {
            System.out.print("Digite o sexo ('f' ou 'm'): ");
            sexo = scanner.nextLine().toLowerCase().charAt(0);
            if (sexo == 'f' || sexo == 'm') break;
            System.out.println("Sexo inválido!");
        }

        while (true) {
            System.out.print("Digite o estado civil ('s', 'c', 'v', 'd'): ");
            estadoCivil = scanner.nextLine().toLowerCase().charAt(0);
            if (estadoCivil == 's' || estadoCivil == 'c' || estadoCivil == 'v' || estadoCivil == 'd') break;
            System.out.println("Estado civil inválido!");
        }

        System.out.println("Cadastro realizado com sucesso!");
        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade);
        System.out.println("Salário: " + salario);
        System.out.println("Sexo: " + sexo);
        System.out.println("Estado Civil: " + estadoCivil);
    }
}
