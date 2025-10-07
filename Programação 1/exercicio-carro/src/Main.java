public class Main {
    public static void main(String[] args) {
        // Criação de objetos
        Motor motor1 = new Motor(150, "Gasolina"); // Exercício 4
        Motor motor2 = new Motor(200, "Flex");

        Carro carro1 = new Carro("Sedan", 2020, motor1);
        Carro carro2 = new Carro("SUV", 2022, motor2);
        
        Endereco endereco1 = new Endereco("Rua das Flores", 123, "São Paulo"); // Exercício 3

        Proprietario proprietario1 = new Proprietario("João", carro1, endereco1); // Exercício 1 e 3
        
        System.out.println("--- Exercício 1, 3 e 5 ---");
        proprietario1.exibirProprietarioCarro();
        System.out.println("--- Fim do Ex. 1, 3 e 5 ---");

        System.out.println("\n--- Exercício 2 ---");
        Carro carroMaisVelho = carro1.compararAno(carro2);
        System.out.println("O carro mais velho é o " + carroMaisVelho.getNome());
        System.out.println("--- Fim do Ex. 2 ---");

        System.out.println("\n--- Exercício 6 ---");
        proprietario1.trocarCarro(carro2);
        System.out.println("--- Fim do Ex. 6 ---");

        System.out.println("\n--- Exercício 7 ---");
        Motor motorDoCarro2 = carro2.getMotor();
        System.out.println("Motor do carro " + carro2.getNome() + ":");
        motorDoCarro2.exibirMotor();
        System.out.println("--- Fim do Ex. 7 ---");

        System.out.println("\n--- Exercício 8 ---");
        System.out.println("Mudando o endereço do proprietário...");
        proprietario1.mudarEndereco("Avenida Principal", 456, "Rio de Janeiro");
        proprietario1.exibirProprietarioCarro();
        
        System.out.println("\nSubstituindo o motor do carro...");
        carro2.substituirMotor(new Motor(300, "Elétrico"));
        carro2.exibirDetalhes();
        System.out.println("--- Fim do Ex. 8 ---");
    }
}