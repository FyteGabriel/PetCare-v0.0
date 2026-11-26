package com.petcare.modelos;

import java.math.BigDecimal;

public record Servicio(Long id, String nombre, BigDecimal precio, boolean activo, Categoria categoria) {}
