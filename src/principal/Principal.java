package principal;

import Model.*;
import java.util.*;

public class Principal {	
	
	public static void main(String[] args) {
		
		
		System.out.println("=== SISTEMA DE LOCADORA - INICIALIZANDO ===\n");
		
		Filme[] filmes = new Filme[10];
		
		filmes[0] = new Filme("Cidade dos Sonhos", 2001, "Thriller/Mistério", 7.9);
		filmes[1] = new Filme("O Grande Truque", 2006, "Drama/Mistério", 8.5);
	    filmes[2] = new Filme("Interestelar", 2014, "Ficção Científica/Aventura", 9.0);
	    filmes[3] = new Filme("Clube da Luta", 1999, "Drama/Suspense", 8.8);
	    filmes[4] = new Filme("Matrix", 1999, "Ação/Ficção Científica", 8.7);
	    filmes[5] = new Filme("A Origem", 2010, "Ação/Sci-Fi", 8.8);
	    filmes[6] = new Filme("Gladiador", 2000, "Ação/Drama", 8.5);
	    filmes[7] = new Filme("O Senhor dos Anéis: A Sociedade do Anel", 2001, "Fantasia/Aventura", 8.8);
	    filmes[8] = new Filme("Pulp Fiction", 1994, "Crime/Drama", 8.9);
	    filmes[9] = new Filme("Forrest Gump", 1994, "Drama/Romance", 8.8);
	
	    System.out.println("✅ Catálogo com " + filmes.length + " filmes criado\n");
	
	    // ========== CRIAÇÃO DOS CLIENTES COM UUID ==========
	    System.out.println("=== CADASTRANDO CLIENTES ===\n");
	    
	    Cliente cliente1 = new Cliente("Luis Augusto", "491.465.590-00", "Casa Caiada, Olinda 192", "(81) 99865-8203");
	    String uuid1 = "ACC-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
	    Conta conta1 = new Conta(cliente1, uuid1);
	    System.out.println("✅ " + cliente1.getNome() + " - Conta: " + conta1.getNumero());
	    
	    Cliente cliente2 = new Cliente("Mariana Silva", "123.456.789-01", "Boa Viagem, Recife 450", "(81) 98765-4321");
	    String uuid2 = "ACC-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
	    Conta conta2 = new Conta(cliente2, uuid2);
	    System.out.println("✅ " + cliente2.getNome() + " - Conta: " + conta2.getNumero());
	    
	    Cliente cliente3 = new Cliente("Carlos Eduardo", "987.654.321-00", "Pina, Recife 305", "(81) 99988-7766");
	    String uuid3 = "ACC-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
	    Conta conta3 = new Conta(cliente3, uuid3);
	    System.out.println("✅ " + cliente3.getNome() + " - Conta: " + conta3.getNumero());
	    
	    Cliente cliente4 = new Cliente("Fernanda Costa", "111.222.333-44", "Olinda Centro 210", "(81) 99123-4567");
	    String uuid4 = "ACC-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
	    Conta conta4 = new Conta(cliente4, uuid4);
	    System.out.println("✅ " + cliente4.getNome() + " - Conta: " + conta4.getNumero());
	    
	    Cliente cliente5 = new Cliente("Ricardo Lima", "555.666.777-88", "Casa Forte, Recife 150", "(81) 98877-6655");
	    String uuid5 = "ACC-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
	    Conta conta5 = new Conta(cliente5, uuid5);
	    System.out.println("✅ " + cliente5.getNome() + " - Conta: " + conta5.getNumero());
	    
	    Cliente cliente6 = new Cliente("Patrícia Santos", "999.888.777-66", "Ipsep, Recife 310", "(81) 99766-5544");
	    String uuid6 = "ACC-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
	    Conta conta6 = new Conta(cliente6, uuid6);
	    System.out.println("✅ " + cliente6.getNome() + " - Conta: " + conta6.getNumero());
	    
	    System.out.println("\n=== REALIZANDO LOCAÇÕES ===\n");
	    
	
	    System.out.println("📀 " + cliente1.getNome() + " realizando 4 locações:");
	    conta1.locarFilmes(new Filme[]{filmes[0], filmes[1]});
	    conta1.locarFilmes(new Filme[]{filmes[2], filmes[3], filmes[4]});
	    conta1.locarFilmes(new Filme[]{filmes[5]});
	    conta1.locarFilmes(new Filme[]{filmes[6], filmes[7], filmes[8], filmes[9]});
	
	    System.out.println("📀 " + cliente2.getNome() + " realizando 5 locações:");
	    conta2.locarFilmes(new Filme[]{filmes[1], filmes[2]});
	    conta2.locarFilmes(new Filme[]{filmes[3]});
	    conta2.locarFilmes(new Filme[]{filmes[4], filmes[5], filmes[6]});
	    conta2.locarFilmes(new Filme[]{filmes[7], filmes[8]});
	    conta2.locarFilmes(new Filme[]{filmes[9]});
	    

	    System.out.println("📀 " + cliente3.getNome() + " realizando 6 locações:");
	    conta3.locarFilmes(new Filme[]{filmes[0]});
	    conta3.locarFilmes(new Filme[]{filmes[1], filmes[2]});
	    conta3.locarFilmes(new Filme[]{filmes[3]});
	    conta3.locarFilmes(new Filme[]{filmes[4], filmes[5], filmes[6]});
	    conta3.locarFilmes(new Filme[]{filmes[7], filmes[8]});
	    conta3.locarFilmes(new Filme[]{filmes[9]});
	    
	    System.out.println("📀 " + cliente4.getNome() + " realizando 4 locações:");
	    conta4.locarFilmes(new Filme[]{filmes[0], filmes[2]});
	    conta4.locarFilmes(new Filme[]{filmes[4], filmes[6]});
	    conta4.locarFilmes(new Filme[]{filmes[8]});
	    conta4.locarFilmes(new Filme[]{filmes[1], filmes[3], filmes[5]});
	    
	    System.out.println("📀 " + cliente5.getNome() + " realizando 5 locações:");
	    conta5.locarFilmes(new Filme[]{filmes[0]});
	    conta5.locarFilmes(new Filme[]{filmes[2], filmes[4]});
	    conta5.locarFilmes(new Filme[]{filmes[6], filmes[8]});
	    conta5.locarFilmes(new Filme[]{filmes[1], filmes[3], filmes[5], filmes[7]});
	    conta5.locarFilmes(new Filme[]{filmes[9]});
	    
	
	    System.out.println("📀 " + cliente6.getNome() + " realizando 6 locações:");
	    conta6.locarFilmes(new Filme[]{filmes[0], filmes[1]});
	    conta6.locarFilmes(new Filme[]{filmes[2]});
	    conta6.locarFilmes(new Filme[]{filmes[3], filmes[4]});
	    conta6.locarFilmes(new Filme[]{filmes[5], filmes[6], filmes[7]});
	    conta6.locarFilmes(new Filme[]{filmes[8]});
	    conta6.locarFilmes(new Filme[]{filmes[9]});
	    
	    // =
	    System.out.println("\n=== PROCESSANDO PAGAMENTOS ===\n");
	    
	    conta1.pagarDebito(conta1.getSaldoDevedor() / 2);
	    System.out.println("💳 " + cliente1.getNome() + " pagou metade do débito");
	    
	    conta2.pagarDebito(conta2.getSaldoDevedor());
	    System.out.println("💳 " + cliente2.getNome() + " pagou todo o débito");
	    
	    conta4.pagarDebito(15.0);
	    System.out.println("💳 " + cliente4.getNome() + " pagou R$ 15,00");
	    
	    // ========== EXTRATOS FINAIS ==========
	    System.out.println("\n" + "=".repeat(80));
	    System.out.println("=== EXTRATOS DE LOCAÇÕES ===");
	    System.out.println("=".repeat(80));
	    
	    System.out.println("\n" + conta1.extratoHistorico());
	    System.out.println("💵 Saldo devedor: R$ " + String.format("%.2f", conta1.getSaldoDevedor()));
	    
	    System.out.println("\n" + conta2.extratoHistorico());
	    System.out.println("💵 Saldo devedor: R$ " + String.format("%.2f", conta2.getSaldoDevedor()));
	    
	    System.out.println("\n" + conta3.extratoHistorico());
	    System.out.println("💵 Saldo devedor: R$ " + String.format("%.2f", conta3.getSaldoDevedor()));
	    
	    System.out.println("\n" + conta4.extratoHistorico());
	    System.out.println("💵 Saldo devedor: R$ " + String.format("%.2f", conta4.getSaldoDevedor()));
	    
	    System.out.println("\n" + conta5.extratoHistorico());
	    System.out.println("💵 Saldo devedor: R$ " + String.format("%.2f", conta5.getSaldoDevedor()));
	    
	    System.out.println("\n" + conta6.extratoHistorico());
	    System.out.println("💵 Saldo devedor: R$ " + String.format("%.2f", conta6.getSaldoDevedor()));
	    
	    // ========== RESUMO FINAL ==========
	    System.out.println("\n" + "=".repeat(80));
	    System.out.println("=== RESUMO DO SISTEMA ===");
	    System.out.println("=".repeat(80));
	    
	    int totalLocacoes = 4 + 5 + 6 + 4 + 5 + 6;
	    System.out.println("👥 Total de clientes: 6");
	    System.out.println("🎬 Total de filmes no catálogo: " + filmes.length);
	    System.out.println("📊 Total de locações realizadas: " + totalLocacoes);
	    System.out.println("\n🆔 Contas criadas com UUID:");
	    System.out.println("  • " + conta1.getNumero() + " - " + cliente1.getNome());
	    System.out.println("  • " + conta2.getNumero() + " - " + cliente2.getNome());
	    System.out.println("  • " + conta3.getNumero() + " - " + cliente3.getNome());
	    System.out.println("  • " + conta4.getNumero() + " - " + cliente4.getNome());
	    System.out.println("  • " + conta5.getNumero() + " - " + cliente5.getNome());
	    System.out.println("  • " + conta6.getNumero() + " - " + cliente6.getNome());
	    
	    System.out.println("\n🎉 SISTEMA DE LOCADORA FINALIZADO COM SUCESSO!");
	}
}