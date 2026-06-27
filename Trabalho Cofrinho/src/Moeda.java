
import java.util.Objects;

public abstract class Moeda {
    
    protected double valor;

    public Moeda(double valor) {
        this.valor = valor;
    }

    public abstract void info();
    public abstract double converter();

    // Sobrescrita do equals para que o ArrayList saiba comparar moedas pelo valor e tipo
    // Sem isso, o método remover() não encontraria a moeda correta.
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Moeda moeda = (Moeda) o;
        return Double.compare(moeda.valor, valor) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(valor);
    }
    public double getValor() {
        return this.valor;
    }
}
