package aula08;
import java.util.Date;
	public class Consulta {
		 private Date data;
		 private String nomePcnte;
		 private String nomeDents;

		 public Consulta() {
		     this.data = new Date(); 
		     this.nomePcnte = "Paciente desconhecido";
		     this.nomeDents = "Dentista não informado";
		 }
		
		 public Consulta(String nomePcnte, String nomeDents) {
		     this.data = new Date(); 
		     this.nomePcnte = nomePcnte;
		     this.nomeDents = nomeDents;
		 }

		 public Consulta(Date data, String nomePcnte, String nomeDents) {
		     this.data = data;
		     this.nomePcnte = nomePcnte;
		     this.nomeDents = nomeDents;
		 }
		 
		 
		 public Date getData() {
			return data;
		}

		 public String getNomePcnte() {
			 return nomePcnte;
		 }


		 public String getNomeDents() {
			 return nomeDents;
		 }

		 @Override
		    public String toString() {
		        return "Consulta:\n" +
		               "Data: " + data + "\n" +
		               "Nome do Paciente: " + nomePcnte + "\n" +
		               "Nome do Dentista: " + nomeDents + "\n";
		    }
		}