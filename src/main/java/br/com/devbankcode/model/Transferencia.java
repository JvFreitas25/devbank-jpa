package br.com.devbankcode.model;

import javax.persistence.*;

@Entity
@Table(name = "transferencias")
public class Transferencia extends Transacao{

    @ManyToOne
    @JoinColumn(
            name = "conta_destino_id",
            foreignKey = @ForeignKey(name = "fk_transferencia_conta_destino")
    )
    private Conta contaDestino;

    public Conta getContaDestino() {
        return contaDestino;
    }

    public void setContaDestino(Conta contaDestino) {
        this.contaDestino = contaDestino;
    }
}
