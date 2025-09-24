package poo;

import java.util.List;

public class AppTeste {
    private final GerenciadorCias gerCias = new GerenciadorCias();
    private final GerenciadorAeronaves gerAeronaves = new GerenciadorAeronaves();
    private final GerenciadorAeroportos gerAeroportos = new GerenciadorAeroportos();
    private final GerenciadorRotas gerRotas = new GerenciadorRotas();
    private final GerenciadorVoos gerVoos = new GerenciadorVoos();

    public void cadastrarCia(CiaAerea cia) { gerCias.adicionar(cia); }
    public void cadastrarAeronave(Aeronave aviao) { gerAeronaves.adicionar(aviao); }
    public void cadastrarAeroporto(Aeroporto aero) { gerAeroportos.adicionar(aero); }
    public void cadastrarRota(Rota rota) { gerRotas.adicionar(rota); }
    public void cadastrarVoo(Voo voo) { gerVoos.adicionar(voo); }

    public List<Voo> listarVoos() { return gerVoos.listarTodos(); }
    public List<Rota> listarRotas() { return gerRotas.listarTodas(); }
    public List<Aeroporto> listarAeroportos() { return gerAeroportos.listarTodos(); }
    public List<CiaAerea> listarCias() { return gerCias.listarTodas(); }
    public List<Aeronave> listarAeronaves() { return gerAeronaves.listarTodas(); }

    // alguns métodos utilitários
    public CiaAerea buscarCiaPorCodigo(String cod) { return gerCias.buscarCodigo(cod); }
    public Aeroporto buscarAeroportoPorCodigo(String cod) { return gerAeroportos.buscarPorCodigo(cod); }
    public Aeronave buscarAeronavePorCodigo(String cod) { return gerAeronaves.buscarPorCodigo(cod); }
}

