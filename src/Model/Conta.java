package Model;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Conta {
	
	private Cliente cliente;
	private String numero; 
	private double saldoDevedor; 
	private Locacao[] historicoLocacao;
	private int totalLocacoes = 0;
	
	public Conta(Cliente cliente, String numero) {
		this.cliente = cliente;
		this.numero = numero;
		this.saldoDevedor = 0.0;
		this.historicoLocacao = new Locacao[20];
		this.totalLocacoes = 0; 
	}



	public Cliente getCliente() {
		return cliente;
	}
	
	public String getNumero() {
		return numero;
	}
	
	public double getSaldoDevedor() {
		return saldoDevedor;
	
	}
	
	
	
	public void locarFilmes(Filme[] filmes) {
		Locacao novaLocacao = new Locacao(new Date());
	
		for (Filme filme : filmes) {
			if (filme != null) {
				novaLocacao.addFilme(filme);
			}
		}
		
		if (totalLocacoes < 20) {
			historicoLocacao[totalLocacoes] = novaLocacao;
			totalLocacoes ++;
		} else {
			System.out.println("Histórico de locações cheio!");
		}
		
		this.saldoDevedor += novaLocacao.getValorTotalAPagar();
		
	}
	
	
	public String extratoHistorico() {
		StringBuilder extrato = new StringBuilder();
		
		extrato.append("Histórico de Locações de").append(cliente.getNome()).append("::\n");
		
		for(int i = 0; i < totalLocacoes; i++){
			Locacao loc = historicoLocacao[i];
			if(loc != null) {
				extrato.append(loc.getData()).append(" ");
				extrato.append(loc.getListaFilmesToString()).append(" ");
				extrato.append(loc.getValorTotalAPagar()).append("\n");
			}
		}
		
		return extrato.toString();
		
	}
	
	public void pagarDebito(double valor) {
		this.saldoDevedor -= valor; 
	}
}
