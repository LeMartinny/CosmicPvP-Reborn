# Arquitectura del proyecto

## 1. Visión general

CosmicPvP-Reborn se desarrollará utilizando una arquitectura modular, separando los distintos sistemas de juego en componentes independientes.

El objetivo principal es crear mecánicas personalizadas para Minecraft, manteniendo la compatibilidad con los sistemas originales del juego siempre que sea posible.

## 2. Componentes principales

### Encantamientos personalizados

Responsable de administrar todos los encantamientos personalizados.

Cada encantamiento tendrá sus propias características:

- Identificador único.
- Nivel máximo.
- Rareza.
- Condiciones y probabilidad de activación.
- Efectos y duración.
- Reglas de compatibilidad con otros encantamientos.

Los encantamientos personalizados deberán funcionar independientemente de los encantamientos vanilla, permitiendo que ambos sistemas coexistan en un mismo objeto.

### Objetos personalizados

Responsable de registrar y administrar armas, armaduras, libros y otros objetos especiales.

Los objetos podrán contener información personalizada, como los identificadores y niveles de sus encantamientos.

### Sistema de combate

Responsable de gestionar las mecánicas de combate personalizadas y los efectos de los encantamientos.

Administrará las condiciones de activación, probabilidades, modificaciones de daño y otros efectos que ocurran durante el combate.

### Gestión de datos

Responsable de almacenar y recuperar información personalizada asociada a objetos y jugadores.

Esto incluye niveles de encantamientos, propiedades de objetos personalizados y otros datos que deban mantenerse entre sesiones.

## 3. Interacción entre sistemas

La idea general es mantener los sistemas separados, pero conectados mediante interacciones claramente definidas.

Por ejemplo:

1. Un jugador ataca a otro jugador.
2. El sistema de combate procesa el ataque.
3. El sistema de encantamientos revisa los encantamientos personalizados del atacante.
4. Se evalúan las condiciones y probabilidades de activación de los efectos correspondientes.
5. Los efectos resultantes se aplican al juego.

## 4. Principios de desarrollo

- **Modularidad:** Cada sistema debe tener una responsabilidad claramente definida.
- **Escalabilidad:** Debe ser sencillo agregar nuevos encantamientos y mecánicas.
- **Compatibilidad:** Los sistemas personalizados deben coexistir con las mecánicas originales de Minecraft.
- **Mantenibilidad:** El código debe estar organizado y ser comprensible para todos los integrantes.
- **Autoridad del servidor:** Las decisiones importantes del juego y los efectos deben ser gestionados por el servidor para evitar inconsistencias en el multijugador.

## 5. Desarrollo futuro

Esta arquitectura podrá expandirse a medida que avance el proyecto.

Algunos sistemas que podrían incorporarse más adelante son:

- Facciones y protección de territorios.
- Economía.
- Mobs y jefes personalizados.
- Sistemas de botín y progresión.
- Mecánicas de asedio y saqueo.