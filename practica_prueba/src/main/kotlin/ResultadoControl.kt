sealed class ResultadoControl {
    data class Exitoso(val mensaje: String) : ResultadoControl()
    data class Error(val razon: String) : ResultadoControl()
}
