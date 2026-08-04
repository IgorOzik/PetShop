package app;

import model.*;
import inventario.InventarioServicos;

import java.time.LocalDate;
import java.util.Scanner;

public class PetShopBot {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        InventarioServicos inventario = new InventarioServicos();
        boolean lojaAberta = true;

        System.out.println("🐾 Bem-vindo ao PetShopBot! Digite 'menu' a qualquer momento.");

        while (lojaAberta) {
            System.out.println("\nDigite: [1] Banho  [2] Hotelzinho  [3] Tosa  [4] Fechar loja");
            String opcao = scanner.nextLine().trim();

            switch (opcao) {
                case "1" -> inventario.registrar(criarBanho(scanner));
                case "2" -> inventario.registrar(criarHotelzinho(scanner));
                case "3" -> inventario.registrar(criarTosa(scanner));
                case "4" -> {
                    System.out.println("\n🔒 Fechando a loja...\n");
                    System.out.println(inventario.gerarRelatorio());
                    lojaAberta = false;
                }
                default -> System.out.println("Opção inválida, tente novamente.");
            }
        }

        scanner.close();
    }

    private static Banho criarBanho(Scanner scanner) {
        TamanhoAnimal tamanhoAnimal = lerTamanhoAnimal(scanner);
        TamanhoPelo tamanhoPelo = lerTamanhoPelo(scanner);
        return new Banho(LocalDate.now(), tamanhoAnimal, tamanhoPelo);
    }

    private static Hotelzinho criarHotelzinho(Scanner scanner) {
        TamanhoAnimal tamanhoAnimal = lerTamanhoAnimal(scanner);
        System.out.println("Quantas horas o animal vai ficar?");
        int horas = Integer.parseInt(scanner.nextLine().trim());
        return new Hotelzinho(LocalDate.now(), tamanhoAnimal, horas);
    }

    private static Tosa criarTosa(Scanner scanner) {
        TamanhoAnimal tamanhoAnimal = lerTamanhoAnimal(scanner);
        return new Tosa(LocalDate.now(), tamanhoAnimal);
    }

    private static TamanhoAnimal lerTamanhoAnimal(Scanner scanner) {
        System.out.println("Tamanho do animal? [1] Pequeno  [2] Médio  [3] Grande");
        return switch (scanner.nextLine().trim()) {
            case "1" -> TamanhoAnimal.PEQUENO;
            case "2" -> TamanhoAnimal.MEDIO;
            default -> TamanhoAnimal.GRANDE;
        };
    }

    private static TamanhoPelo lerTamanhoPelo(Scanner scanner) {
        System.out.println("Tamanho do pêlo? [1] Curto  [2] Médio  [3] Longo");
        return switch (scanner.nextLine().trim()) {
            case "1" -> TamanhoPelo.CURTO;
            case "2" -> TamanhoPelo.MEDIO;
            default -> TamanhoPelo.LONGO;
        };
    }
}