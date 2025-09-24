package poo;

import java.util.ArrayList;
import java.util.List;

public class GerenciadorAeronaves 
{
    private final List<Aeronave> aeronaves = new ArrayList<>();

    public void adicionar(Aeronave aviao) 
    {
        if (aviao != null) aeronaves.add(aviao);
    }

    public List<Aeronave> listarTodas() 
    { 
        return aeronaves; 
    }

    public Aeronave buscarPorCodigo(String cod) 
    {
        if (cod == null) return null;
        for (Aeronave a : aeronaves) if (a.getCodigo().equalsIgnoreCase(cod)) return a;
        return null;
    }
}

