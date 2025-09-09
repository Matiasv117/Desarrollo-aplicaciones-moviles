import kotlinx.coroutines.delay

suspend fun controlarCalidad(pescado: Pescado): ResultadoControl {
    println("🛠Controlando calidad de ${pescado.nombre}...")
    delay(1000L)

    return if (pescado.precioPorKilo >= 1000 && pescado.stockKilos >= 10) {
        ResultadoControl.Exitoso("${pescado.nombre} Control de calidad superado correctamente.")
    } else {
        ResultadoControl.Error("${pescado.nombre} El control de calidad ha fallado (precio o stock bajo).")
    }
}
