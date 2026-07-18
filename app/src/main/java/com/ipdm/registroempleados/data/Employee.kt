package com.ipdm.registroempleados.data

data class Employee(
    val id: Long = System.nanoTime(),
    val nombreCompleto: String,
    val cargo: String,
    val departamento: String,
    val salario: String,
    val fechaContratacion: String
)
