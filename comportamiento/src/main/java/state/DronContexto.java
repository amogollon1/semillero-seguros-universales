package state;

public class DronContexto {

    private EstadoDron estadoActual;
    private final EstadoDron estadoEnTierra;
    private final EstadoDron estadoVolando;
    private final EstadoBateriaBaja estadoBateriaBaja;

    public DronContexto(EstadoDron estadoEnTierra, EstadoDron estadoVolando, EstadoBateriaBaja estadoBateriaBaja) {
        this.estadoEnTierra = estadoEnTierra;
        this.estadoVolando = estadoVolando;
        this.estadoBateriaBaja = estadoBateriaBaja;
        this.estadoActual = estadoEnTierra; // estado inicial
    }

    public EstadoDron getEstadoActual() {
		return estadoActual;
	}

	public void setEstadoActual(EstadoDron estadoActual) {
		this.estadoActual = estadoActual;
	}

	public EstadoDron getEstadoEnTierra() {
		return estadoEnTierra;
	}

	public EstadoDron getEstadoVolando() {
		return estadoVolando;
	}

	public EstadoBateriaBaja getEstadoBateriaBaja() {
		return estadoBateriaBaja;
	}

	public void volar() {
        estadoActual.volar(this);
    }

    public void grabar() {
        estadoActual.grabar(this);
    }

    public void aterrizar() {
        estadoActual.aterrizar(this);
    }

    public void notificarBateriaBaja() {
        this.estadoActual = estadoBateriaBaja;
        estadoBateriaBaja.activarAterrizajeAutomatico(this);
    }
}