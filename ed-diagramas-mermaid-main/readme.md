# Repositorio de diagramas Mermaid

Este repositorio reúne una serie de diagramas en formato Mermaid para documentar la arquitectura y el comportamiento de un sistema basado en autenticación, pedidos y gestión operativa. Los documentos están escritos en Markdown y cada uno representa una vista distinta del mismo dominio.

## Objetivo

El propósito del proyecto es facilitar la comprensión del sistema mediante:

- diagramas de flujo de procesos,
- modelos de clases,
- diagramas de estados,
- secuencias de interacción,
- casos de uso del sistema.

Estos artefactos ayudan a comunicar requisitos, validar decisiones de diseño y servir como base para desarrollo o revisión técnica.

## Estructura del repositorio

- [actividades.md](actividades.md): muestra el flujo de trabajo de integración continua, validación de tests y aprobación de cambios antes del despliegue.
- [casosdeuso.md](casosdeuso.md): describe los principales casos de uso del sistema, incluyendo clientes y administrador.
- [clases.md](clases.md): define la estructura principal del dominio con usuarios, clientes, pedidos, líneas de pedido y productos.
- [estados.md](estados.md): representa el ciclo de vida de un pedido desde el borrador hasta la entrega o cancelación.
- [secuencia.md](secuencia.md): ilustra la secuencia de autenticación de un usuario frente al backend y la base de datos.

## Cómo visualizar los diagramas

Estos ficheros pueden abrirse directamente en GitHub, VS Code o cualquier herramienta que soporte Mermaid. En muchos entornos, el renderizado del diagrama se muestra automáticamente al abrir el archivo Markdown.

## Resumen conceptual

El repositorio modela un sistema en el que:

- un usuario puede autenticarse,
- un cliente puede realizar pedidos,
- el sistema gestiona estados de pago y preparación,
- el flujo de trabajo técnico asegura calidad antes de merge y despliegue,
- la arquitectura se representa con distintas vistas UML para cubrir distintos niveles de detalle.

Esta documentación es útil tanto para análisis como para presentación de requisitos o diseño a otros miembros del equipo.
