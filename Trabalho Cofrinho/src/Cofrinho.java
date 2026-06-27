
import java.util.ArrayList;

public class Cofrinho {
    
    private ArrayList<Moeda> listaMoedas = new ArrayList<>();

    public void adicionar(Moeda m) {
        listaMoedas.add(m);
    }

    public void remover(Moeda moedaParaRemover) {
 
        if (moedaParaRemover == null) {
            System.out.println("Nenhuma moeda válida selecionada para remoção.");
            return;
        }

        Moeda moedaEncontrada = null;

        for (Moeda m : listaMoedas) {
           
            if (m.getClass().equals(moedaParaRemover.getClass())) {
                
                // 2. Verifica se o valor é IGUAL 
                if (m.getValor() == moedaParaRemover.getValor()) {
                    moedaEncontrada = m;
                    break; 
                }
                
                // 3. Verifica se o valor no cofre é MAIOR
                else if (m.getValor() > moedaParaRemover.getValor()) {
                   
                    m.valor = m.valor - moedaParaRemover.getValor(); 
                    System.out.println("Saque parcial realizado! Restou: " + m.getValor());
                    return; 
                }
            }
        }

        if (moedaEncontrada != null) {
            listaMoedas.remove(moedaEncontrada);
            System.out.println("Moeda removida");
        } else {
            System.out.println("Moeda não encontrada ou saldo.");
        }
    }

    public void listagemMoedas() {
        if (listaMoedas.isEmpty()) {
            System.out.println("O cofrinho está vazio.");
            return;
        }
        for (Moeda m : listaMoedas) {
            m.info();
        }
    }

    public double totalConvertido() {
        if (listaMoedas.isEmpty()) {
            return 0;
        }
        double total = 0;
        for (Moeda m : listaMoedas) {
            total += m.converter();
        }
        return total;
    }
}