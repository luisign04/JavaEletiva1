package Model;
import java.util.Date;

public class Locacao {
	
	private Date data; 
	private double valorTotalAPagar; 
	private Filme[] listaFilmes;
	private int totalFilmes; 
	
	public Locacao(Date data) {
		this.data = data;
		this.valorTotalAPagar = 0.0;
		this.listaFilmes = new Filme[10];
		this.totalFilmes = 0;
	}

	public Date getData() {
		return data;
	}


	public double getValorTotalAPagar() {
		return valorTotalAPagar;
	}
	
	public void addFilme(Filme filme){
		if(totalFilmes < 10) {
			listaFilmes[totalFilmes] = filme; 
			totalFilmes ++; 
			this.valorTotalAPagar += filme.getValorLocacao();
			
		}else {
			System.out.println("Limite de filmes por locação atingido!");
		}
	}


	public Filme[] getListaFilmes() {
		return listaFilmes;
	}

	public int getTotalFilmes(){
		return totalFilmes;
	}
	
	public String getListaFilmesToString() {
		StringBuilder filmesStr = new StringBuilder();
		for (int i = 0; i < totalFilmes; i++) {
			if (listaFilmes[i] != null) {
				filmesStr.append(listaFilmes[i].getTitulo());
				if (i < totalFilmes - 1) {
					filmesStr.append(", ");
				}
			}
		}
		
		return filmesStr.toString();
	}
}
