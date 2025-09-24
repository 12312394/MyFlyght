package poo;

import java.util.ArrayList;
import java.util.List;

public class GerenciadorAeroportos 
{
    private final List<Aeroporto> aeroportos = new ArrayList<>();

    public void adicionar(Aeroporto aero) 
    {
        if (aero != null) aeroportos.add(aero);
    }

    public List<Aeroporto> listarTodos() 
    { 
        return aeroportos; 
    }

    public Aeroporto buscarPorCodigo(String cod) 
    {
        if (cod == null) return null;
        for (Aeroporto a : aeroportos) if (a.getCodigo().equalsIgnoreCase(cod)) return a;
        return null;
    }
}
