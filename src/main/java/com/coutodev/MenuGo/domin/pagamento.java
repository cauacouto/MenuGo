package com.coutodev.MenuGo.domin;

import jakarta.persistence.*;

@Entity
@Table(name = "pagamentos")
public class pagamento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private TipoPagemento tipoPagemento;
    private StatusPagamento statusPagamento;
}
