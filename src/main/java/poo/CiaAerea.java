package poo;

import java.util.Objects;

public class CiaAerea 
{
    private String codigo;
    private String nome;

    public CiaAerea(String codigo, String nome) 
    {
        this.codigo = codigo;
        this.nome = nome;
    }

    public String getCodigo() 
    { 
        return codigo; 
    }
    public String getNome() 
    { 
        return nome;
     }

    @Override
    public String toString()
    {
        return nome + " [" + codigo + "]";
    }

    @Override
    public boolean equals(Object o) 
    {
        if (this == o) return true;
        if (!(o instanceof CiaAerea)) return false;
        CiaAerea that = (CiaAerea) o;
        return Objects.equals(codigo, that.codigo);
    }

    @Override
    public int hashCode() 
    {
        return Objects.hash(codigo);
    }
}
