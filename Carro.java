package aula08;

public class Carro {
	
	    private String placa;
	    private int numChassi;

	    public Carro() {
	        this.placa = "SEM PLACA";
	        this.numChassi = 0;
	    }

	    public Carro(String placa) {
	        this.placa = placa;
	        this.numChassi = 0;
	    }

	    public Carro(String placa, int numChassi) {
	        this.placa = placa;
	        this.numChassi = numChassi;
	    }
	    
	    
	    public String getPlaca() {
			return placa;
		}


		public int getNumChassi() {
			return numChassi;
		}


		@Override
	    public String toString() {
	        return "Carro:\n" +
	               "Placa: " + placa + "\n" +
	               "Número do Chassi: " + numChassi + "\n";
	    }
	}
