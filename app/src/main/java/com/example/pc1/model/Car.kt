package com.example.pc1.model

data class Car(
    val marca: String,
    val modelo: String,
    val precio: Double,
    val imagenUrl: String
)

fun getMockCars(): List<Car> = listOf(
    Car(
        marca = "Lamborghini",
        modelo = "Revuelto",
        precio = 500000.00,
        imagenUrl = "https://picsum.photos/seed/lambo/400/300"
    ),
    Car(
        marca = "Ferrari",
        modelo = "SF90 Stradale",
        precio = 420000.00,
        imagenUrl = "https://picsum.photos/seed/ferrari/400/300"
    ),
    Car(
        marca = "Porsche",
        modelo = "911 Turbo S",
        precio = 250000.00,
        imagenUrl = "https://picsum.photos/seed/porsche/400/300"
    ),
    Car(
        marca = "Chevrolet",
        modelo = "Corvette Z06",
        precio = 180000.00,
        imagenUrl = "https://picsum.photos/seed/corvette/400/300"
    ),
    Car(
        marca = "Ford",
        modelo = "Mustang Shelby GT500",
        precio = 150000.00,
        imagenUrl = "https://picsum.photos/seed/mustang/400/300"
    ),
    Car(
        marca = "McLaren",
        modelo = "Artura",
        precio = 280000.00,
        imagenUrl = "https://picsum.photos/seed/mclaren/400/300"
    )
)
