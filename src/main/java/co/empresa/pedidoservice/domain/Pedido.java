package co.empresa.pedidoservice.domain;

import co.empresa.pedidoservice.dto.ProductoDTO;

public record Pedido(String id, ProductoDTO producto, int cantidad) {}
