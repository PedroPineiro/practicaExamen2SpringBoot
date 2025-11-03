package com.pedro.ej5_1;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FormInfo {
    
    @NotEmpty(message="El nombre no puede estar vacío")
    private String nombre;

    @NotNull(message="La edad no puede estar vacía")
    @Min(value = 1, message = "La edad tiene que ser mayor que 0")    
    private Integer edad;

    @AssertTrue(message="Tienes que aceptar las condiciones")
    private boolean aceptoCondiciones;

    @NotNull(message="Tienes que seleccionar una opción")
    private Integer opcion;
}
