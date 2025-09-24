package poo;

import java.util.ArrayList;
import java.util.List;

public class GerenciadorCias 
{
    private final List<CiaAerea> empresas = new ArrayList<>();

    public void adicionar(CiaAerea cia) 
    {
        if (cia != null) empresas.add(cia);
    }

    public List<CiaAerea> listarTodas() 
    { 
        return empresas; 
    
    }

    public CiaAerea buscarCodigo(String cod) {
        if (cod == null) return null;
        for (CiaAerea c : empresas) if (c.getCodigo().equalsIgnoreCase(cod)) return c;
        return null;
    }

    public CiaAerea buscarNome(String nome) 
    {
        if (nome == null) return null;
        for (CiaAerea c : empresas) if (c.getNome().equalsIgnoreCase(nome)) return c;
        return null;
    }
}



