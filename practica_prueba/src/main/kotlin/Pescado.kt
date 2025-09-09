open class Pescado(
    val nombre: String,
    val precioPorKilo: Double,
    var stockKilos: Double
) {
    open fun descripcion(): String {
        return "Pescado común: $nombre"
    }
}
class Salmon(nombre: String, precioPorKilo: Double, stockKilos: Double) :
    Pescado(nombre, precioPorKilo, stockKilos) {
    override fun descripcion(): String {
        return "Salmón de alta calidad: $nombre"
    }
}

class PescadoBlanco(nombre: String, precioPorKilo: Double, stockKilos: Double) :
    Pescado(nombre, precioPorKilo, stockKilos) {
    override fun descripcion(): String {
        return "Pescado blanco: $nombre"
    }
}
