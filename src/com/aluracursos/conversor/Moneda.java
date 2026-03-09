package com.aluracursos.conversor;

import com.google.gson.annotations.SerializedName;

public record Moneda(
        @SerializedName("conversion_result") double valorConvertido
) {
}
