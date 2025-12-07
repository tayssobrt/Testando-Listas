import com.sun.security.jgss.GSSUtil;

import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Scanner;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Locale.setDefault(Locale.US);

        List<Funcionario> list = new ArrayList<>();

        System.out.print("Quantos funcionarios vão ser registrados? ");
        int n = sc.nextInt();



        for (int i = 0; i < n; i++) {
            System.out.println("Funcionario  " + (i + 1) + ":");
            System.out.print("Id: ");
            int id = sc.nextInt();
            while (list.contains(id)) {
                System.out.print("Id ja existente. Tente novamente.");
                id = sc.nextInt();
            }
            sc.nextLine();
            System.out.print("Nome: ");
            String nome = sc.nextLine();
            System.out.print("Salario: ");
            Double salario = sc.nextDouble();
            System.out.println("-------------------");
            list.add(new Funcionario (id, nome, salario));
        }

        System.out.print("Digite o id do funcionario que recebera o aumento: ");
        int id = sc.nextInt();
        Funcionario temId = list.stream().filter(x -> x.getId() == id).findFirst().orElse(null);
        if (temId == null) {
            System.out.println("Esse ID não pertence a um funcionario!");
        } else {
            System.out.print("Digite a porcentagem do aumento: ");
            double porcentagem = sc.nextDouble();
            temId.aumentarSalario(porcentagem);
        }


        System.out.println("lista de funcionarios: ");
        for (Funcionario f : list) {
            System.out.println(f);
        }

    }
}