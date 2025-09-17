package aula08;

public class Animal {
	private float tamanho;
    private String cor;
    
    public Animal() {
        this.tamanho = 0.0f;
        this.cor = "Desconhecida";
    }


    public Animal(String cor) {
        this.tamanho = 0.0f;
        this.cor = cor;
    }


    public Animal(float tamanho, String cor) {
        this.tamanho = tamanho;
        this.cor = cor;
    }
    
    
    public float getTamanho() {
		return tamanho;
	}


	public String getCor() {
		return cor;
	}

	@Override
    public String toString() {
        return "Animal:\n" +
               "Tamanho: " + tamanho + "\n" +
               "Cor: " + cor + "\n";
    }
}
