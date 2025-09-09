import kotlinx.coroutines.runBlocking
import java.util.Scanner

fun main() = runBlocking {
    val scanner = Scanner(System.`in`)
    val inventario = mutableListOf<Pescado>()

    while (true) {
        println(
            """
        ********* MENÚ *********
        1. Registrar pescado
        2. Mostrar pescados registrados
        3. Mostrar pescados caros (> $5000)
        4. Calcular valor total del stock
        5. Simular control de calidad
        0. Salir
        *************************
        """.trimIndent()
        )

        print("Selecciona una opción: ")
        when (scanner.nextLine()) {
            "1" -> {
                try {
                    print("Nombre del pescado: ")
                    val nombre = scanner.nextLine()

                    print("Precio por kilo: ")
                    val precio = scanner.nextLine().toDouble()
                    if (precio <= 0) throw IllegalArgumentException("El precio debe ser mayor a 0.")

                    print("Stock en kilos: ")
                    val stock = scanner.nextLine().toDouble()
                    if (stock < 0) throw IllegalArgumentException("El stock no puede ser negativo.")

                    val pescado = when {
                        nombre.contains("salmón", ignoreCase = true) -> Salmon(nombre, precio, stock)
                        else -> PescadoBlanco(nombre, precio, stock)
                    }

                    inventario.add(pescado)
                    println("Pescado registrado: ${pescado.descripcion()}")
                } catch (e: Exception) {
                    println("Error al registrar: ${e.message}")
                }
            }

            "2" -> {
                println("Pescados registrados:")
                if (inventario.isEmpty()) {
                    println("No hay pescados registrados.")
                } else {
                    inventario.forEach {
                        println("🔹 ${it.nombre} - Precio: $${it.precioPorKilo} - Stock: ${it.stockKilos} kg")
                    }
                }
            }

            "3" -> {
                val caros = inventario.filter { it.precioPorKilo > 5000 }
                println("Pescados caros:")
                if (caros.isEmpty()) {
                    println("No hay pescados con precio mayor a $5000.")
                } else {
                    caros.forEach {
                        println("⭐ ${it.nombre} - $${it.precioPorKilo}")
                    }
                }
            }

            "4" -> {
                val total = inventario.sumOf { it.precioPorKilo * it.stockKilos }
                println("Valor total del stock: $${"%.2f".format(total)}")
            }

            "5" -> {
                if (inventario.isEmpty()) {
                    println("No hay pescados disponibles para control de calidad.")
                } else {
                    for (pescado in inventario) {
                        val resultado = controlarCalidad(pescado)
                        when (resultado) {
                            is ResultadoControl.Exitoso -> println(resultado.mensaje)
                            is ResultadoControl.Error -> println(resultado.razon)
                        }
                    }
                }
            }

            "0" -> {
                println("Saliendo del sistema..")
                break
            }

            else -> println("Opción inválida.")
        }
        println()
    }
}
