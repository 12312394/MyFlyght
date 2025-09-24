package poo;

import java.util.ArrayList;
import java.util.List;

public class GerenciadorRotas 
{
    private final List<Rota> rotas = new ArrayList<>();

    public void adicionar(Rota rota) 
    {
        if (rota != null) rotas.add(rota);
    }

    public List<Rota> listarTodas() 
    { 
        return rotas; 
    }

    public List<Rota> buscarPorOrigem(Aeroporto orig) 
    {
        List<Rota> result = new ArrayList<>();
        if (orig == null) return result;
        for (Rota r : rotas) 
        {
            if (r.getOrigem().equals(orig)) result.add(r);
        }
        return result;
    }
}
