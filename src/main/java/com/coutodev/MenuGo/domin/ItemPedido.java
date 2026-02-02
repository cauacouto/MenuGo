package com.coutodev.MenuGo.domin;

import jakarta.persistence.*;

import java.math.BigDecimal;


    @Entity
    @Table(name = "itens_pedido")
    public class ItemPedido {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        private Integer quantidade;

        private BigDecimal precoUnitario;

        @ManyToOne
        @JoinColumn(name = "pedido_id")
        private Pedido pedido;

        @ManyToOne
        @JoinColumn(name = "produto_id")
        private Produto produto;
}

