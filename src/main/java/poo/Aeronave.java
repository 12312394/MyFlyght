package poo;
import java.util.Objects;

public class Aeronave 
{
    private String codigo;
    private String descricao;
    private int capacidade;

    public Aeronave(String codigo, String descricao, int capacidade) 
    {
        this.codigo = codigo;
        this.descricao = descricao;
        this.capacidade = capacidade;
    }

    public String getCodigo() 
    { 
        return codigo; 
    }
    public String getDescricao() 
    { 
        return descricao; 
    }
    public int getCapacidade() 
    { 
        return capacidade; 
    }

    @Override
    public String toString() 
    {
        return descricao + " (" + codigo + "), cap=" + capacidade;
    }

    @Override
    public boolean equals(Object o) 
    {
        if (this == o) return true;
        if (!(o instanceof Aeronave)) return false;
        Aeronave that = (Aeronave) o;
        return Objects.equals(codigo, that.codigo);
    }

    @Override
    public int hashCode() 
    {
        return Objects.hash(codigo);
    }
}
