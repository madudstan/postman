package com.lachimia.controllers;

import com.lachimia.models.Pedido;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("pedido")
public class PedidoController {

    @PostMapping
    public Pedido receberPedido(@RequestBody Pedido pedido) {
        pedido.setId(1L);

        if (pedido.getProdutos() != null) {
            for (int i = 0; i < pedido.getProdutos().size(); i++) {
                pedido.getProdutos().get(i).setId((long) (i + 1));
            }
        }

        return pedido;
    }
}
