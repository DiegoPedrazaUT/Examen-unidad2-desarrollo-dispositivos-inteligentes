package com.example.variables93

/**
 * Project: Variables93
 * From: com.example.variables93
 * Created by: diego
 * On: 6/23/2026
 * All rights reserved: 2026
 */

val participantes = mutableListOf<String>()
val puntosTorneo = mutableListOf<Double>()

val categoriasUno = arrayOf(
    "Leyenda",
    "Experto",
    "Competidor",
    "Novato"
)

fun main() {
    var opcion: Int
    while (true) {
        mostrarMenuUno()
        opcion = readln().toInt()
        if (opcion == 1) {
            print("Ingrese el nombre del participante:")
            val nombre = readln().lowercase()
            if (nombre.isEmpty()) {
                println("No se permiten nombres vacios")
                continue
            }
            if (existeParticipante(nombre)) {
                println("El participante $nombre ya esta registrado")
            } else {
                participantes.add(nombre)
                puntosTorneo.add(0.0)
                println("Participante $nombre ha sido registrado")
            }

        } else if (opcion == 2) {
            println(participantes)
            print("Ingrese el nombre del participante: ")
            val nombreParticipante = readln().lowercase()
            if (!existeParticipante(nombreParticipante)) {
                println("Participante no esta registrado")
                continue
            }
            while (true) {
                print("Ingrese la cantidad de puntos obtenidos: ")
                val puntos = readln().toDouble()
                if (puntos <= 0) {
                    println("Los puntos deben ser mayores que cero")
                    continue
                } else {
                    var indice = 0
                    for (i in participantes.indices) {
                        if (participantes[i] == nombreParticipante) {
                            indice = i
                            break
                        }
                    }
                    puntosTorneo[indice] += puntos
                    println("Puntos registrados")
                    break
                }
            }

        } else if (opcion == 3) {
            println(participantes)
            print("Ingrese el nombre del participante:")
            val consultarParticipante = readln().lowercase()
            if (existeParticipante(consultarParticipante)) {
                var indice = 0
                for (i in participantes.indices) {
                    if (participantes[i] == consultarParticipante) {
                        indice = i
                        break
                    }
                }
                val totalPuntos = puntosTorneo[indice]
                val categoria = obtenerCategoria(totalPuntos)
                println("""
                    Nombre: $consultarParticipante
                    Total de puntos acumulados: $totalPuntos
                    Categoria obtenida: $categoria
                """.trimIndent())
            } else {
                println("Participante no esta registrado")
            }

        } else if (opcion == 4) {
            if (participantes.isEmpty()) {
                println("No hay participantes registrados")
                continue
            }
            var totalPuntosTorneo = 0.0
            var maxPuntos = -1.0
            var minPuntos = Double.MAX_VALUE
            var participanteMax = ""
            var participanteMin = ""

            var conteoLeyenda = 0
            var conteoExperto = 0
            var conteoCompetidor = 0
            var conteoNovato = 0

            for (i in participantes.indices) {
                val puntosActuales = puntosTorneo[i]
                totalPuntosTorneo += puntosActuales

                if (puntosActuales > maxPuntos) {
                    maxPuntos = puntosActuales
                    participanteMax = participantes[i]
                }
                if (puntosActuales < minPuntos) {
                    minPuntos = puntosActuales
                    participanteMin = participantes[i]
                }

                when (obtenerCategoria(puntosActuales)) {
                    "Leyenda" -> conteoLeyenda++
                    "Experto" -> conteoExperto++
                    "Competidor" -> conteoCompetidor++
                    "Novato" -> conteoNovato++
                }
            }
            val promedio = calcularPromedioUno(totalPuntosTorneo, participantes.size)
            println("""
                Cantidad total de participantes: ${participantes.size}
                Total de puntos acumulados: $totalPuntosTorneo
                Promedio de puntos por participante: $promedio
                
                Participante con mayor cantidad de puntos es $participanteMax con $maxPuntos pts
                Participante con menor cantidad de puntos es $participanteMin con $minPuntos pts
                
                === Participantes por categoria ===
                Leyenda: $conteoLeyenda
                Experto: $conteoExperto
                Competidor: $conteoCompetidor
                Novato: $conteoNovato
            """.trimIndent())
        } else if (opcion == 5) {
            println("Fin del torneo")
            return

        } else if (opcion == 6) {
            if (participantes.isEmpty()) {
                println("No hay participantes registrados")
                continue
            }
            val total = puntosTorneo.sum()
            val promedioDestacado = calcularPromedioUno(total, participantes.size)
            println("Participantes por encima del promedio:")
            for (i in participantes.indices) {
                if (puntosTorneo[i] > promedioDestacado) {
                    println("- ${participantes[i]}: ${puntosTorneo[i]} puntos")
                }
            }
        } else {
            println("Opcion no valida")
        }
    }
}

fun mostrarMenuUno() {
    println("""
        ===== Torneo de videojuegos =====
        1. Registrar participante
        2. Registrar puntos
        3. Consultar participante
        4. Mostrar estadisticas del torneo
        5. Finalizar programa
        6. Mostrar destacados
        
        Seleccione una opcion:
    """.trimIndent())
}

fun existeParticipante(nombre: String): Boolean {
    return nombre in participantes
}

fun obtenerCategoria(puntos: Double): String {
    return when {
        puntos >= 1000 -> categoriasUno[0]
        puntos >= 500 -> categoriasUno[1]
        puntos >= 200 -> categoriasUno[2]
        else -> categoriasUno[3]
    }
}

fun calcularPromedioUno(total: Double, cantidad: Int): Double {
    return total / cantidad
}