import kotlin.math.roundToInt

// ==========================================
// 1. LAMBDAS DE NIVEL SUPERIOR
// Declaradas fuera de cualquier clase o función.
// Actúan como reglas de negocio globales.
// ==========================================

// Cemento: Asumimos 1.5 sacos por m2, a un costo de $25.000 por saco
val calcularCostoCemento: (Double) -> Double = { area ->
    area * 1.5 * 25000.0
}

// Ladrillos: Asumimos 40 ladrillos por m2, a un costo de $800 por ladrillo
val calcularCostoLadrillos: (Double) -> Double = { area ->
    area * 40.0 * 800.0
}

// Mano de Obra: Asumimos 2.5 horas de trabajo por m2, a $15.000 la hora
val calcularCostoManoObra: (Double) -> Double = { area ->
    area * 2.5 * 15000.0
}

// ==========================================
// 2. FUNCIÓN DE ORDEN SUPERIOR
// ==========================================

/**
 * Calcula el costo total iterando sobre un número variable de funciones lambda.
 * @param area El área total de construcción.
 * @param rubros Un vararg (arreglo variable) de lambdas que reciben un Double y retornan un Double.
 */
fun calcularPresupuestoTotal(area: Double, vararg rubros: (Double) -> Double): Double {
    var costoTotal = 0.0
    // Ejecuta cada lambda pasándole el área y suma el resultado
    for (rubro in rubros) {
        costoTotal += rubro(area)
    }
    return costoTotal
}

// ==========================================
// 3. EJECUCIÓN DEL PROGRAMA
// ==========================================

fun main() {
    // Definimos la variable base que alimentará las lambdas
    val areaProyecto = 120.0 // m2

    println("=== PRESUPUESTO DE CONSTRUCCIÓN ===")
    println("Área a construir: $areaProyecto m2\n")

    // Ejecución individual de las lambdas de nivel superior
    val totalCemento = calcularCostoCemento(areaProyecto)
    val totalLadrillos = calcularCostoLadrillos(areaProyecto)
    val totalManoObra = calcularCostoManoObra(areaProyecto)

    println("Desglose de costos:")
    println("- Cemento:       $${totalCemento.roundToInt()}")
    println("- Ladrillos:     $${totalLadrillos.roundToInt()}")
    println("- Mano de Obra:  $${totalManoObra.roundToInt()}")
    println("-----------------------------------")

    // Uso de la función de orden superior inyectando las lambdas
    val granTotal = calcularPresupuestoTotal(
        areaProyecto,
        calcularCostoCemento,
        calcularCostoLadrillos,
        calcularCostoManoObra
    )

    println("COSTO TOTAL:     $${granTotal.roundToInt()}")
}