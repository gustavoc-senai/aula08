package aula08;

public class Principal_Car_Ani_Cons {	
	public static void main(String[] args) {
		Carro carro1 = new Carro();
        Carro carro2 = new Carro("ABC-1234");
        Carro carro3 = new Carro("XYZ-9999", 123456);

        Animal animal1 = new Animal();
        Animal animal2 = new Animal("Marrom");
        Animal animal3 = new Animal(1.2f, "Preto");

        Consulta consulta1 = new Consulta();
        Consulta consulta2 = new Consulta("João", "Dra. Maria");
        Consulta consulta3 = new Consulta(new java.util.Date(), "Ana", "Dr. Pedro");

        System.out.println("- CARRO 1 -");
        System.out.println(carro1.getPlaca() +"\n" + carro1.getNumChassi());
        System.out.println("\n");
        System.out.println("- CARRO 2 -");
        System.out.println(carro2.getPlaca() +"\n" + carro2.getNumChassi());
        System.out.println("\n");
        System.out.println("- CARRO 3 -");
        System.out.println(carro3.getPlaca() +"\n" + carro3.getNumChassi());
        System.out.println("\n");
        System.out.println("- ANIMAL 1 -");
        System.out.println(animal1.getCor() + "\n" + animal1.getTamanho());
        System.out.println("\n");
        System.out.println("- ANIMAL -");
        System.out.println(animal2.getCor() + "\n" + animal2.getTamanho());
        System.out.println("\n");
        System.out.println("- ANIMAL -");
        System.out.println(animal3.getCor() + "\n" + animal3.getTamanho());
        System.out.println("\n");
        
        System.out.println("- CONSULTA 1 -");
        System.out.println(consulta1.getData() + "\n" + consulta1.getNomePcnte() + "\n" + consulta1.getNomeDents());
        System.out.println("\n");
        System.out.println("- CONSULTA 2-");
        System.out.println(consulta2.getData() + "\n" + consulta2.getNomePcnte() + "\n" + consulta2.getNomeDents());       
        System.out.println("\n");
        System.out.println("- CONSULTA 3 -");
        System.out.println(consulta3.getData() + "\n" + consulta3.getNomePcnte() + "\n" + consulta3.getNomeDents());
    }

}

