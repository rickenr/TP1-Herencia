package com.utn.banco;

import com.utn.banco.model.ClienteEmpresa;
import com.utn.banco.model.ClientePersonaFisica;
import com.utn.banco.model.ClientePremium;
import java.math.BigDecimal;
import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {
        ClientePersonaFisica persona = new ClientePersonaFisica(
                "1",
                "30111222",
                "Calle 123",
                "1111-1111",
                "ana@mail.com",
                LocalDate.of(2024, 1, 10),
                "Ana",
                "Perez",
                LocalDate.of(1990, 5, 15),
                "Contadora",
                new BigDecimal("350000.00"));

        ClienteEmpresa empresa = new ClienteEmpresa(
                "2",
                "30-12345678-9",
                "Avenida 456",
                "2222-2222",
                "empresa@mail.com",
                LocalDate.of(2024, 2, 20),
                "Tech",
                "Tech SA",
                "Tecnologia",
                "Carlos Lopez");

        ClientePremium premium = new ClientePremium(
                "3",
                "28999888",
                "Boulevard 789",
                "3333-3333",
                "sofia@mail.com",
                LocalDate.of(2024, 3, 5),
                "Sofia",
                "Martinez",
                LocalDate.of(1985, 8, 10),
                "Medica",
                new BigDecimal("900000.00"),
                new BigDecimal("5000000.00"),
                "Laura Diaz",
                java.util.List.of("Sala VIP", "Atencion preferencial"));

        System.out.println(persona);
        System.out.println(empresa);
        System.out.println(premium);
    }
}
