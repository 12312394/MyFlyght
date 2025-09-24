package poo;

public class Rota 
{
    private CiaAerea ciaAerea;
    private Aeroporto origem;
    private Aeroporto destino;
    private Aeronave aeronave;

    public Rota(CiaAerea ciaAerea, Aeroporto origem, Aeroporto destino, Aeronave aeronave) 
    {
        this.ciaAerea = ciaAerea;
        this.origem = origem;
        this.destino = destino;
        this.aeronave = aeronave;
    }

    public CiaAerea getCiaAerea() 
    { 
        return ciaAerea; 
    }
    public Aeroporto getOrigem() 
    { 
        return origem; 
    }
    public Aeroporto getDestino() 
    { 
        return destino; 
    }
    public Aeronave getAeronave() 
    { 
        return aeronave; 
    }

    @Override
    public String toString() 
    {
        return String.format("%s: %s -> %s (%s)", 
                ciaAerea, origem.getCodigo(), destino.getCodigo(), aeronave.getDescricao());
    }
}
