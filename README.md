# Gestor de Órdenes de Servicio Técnico (TechRepair)

Proyecto A de **Programación Orientada a Objetos**.
UNAH Campus Cortés · Departamento de Ingeniería en Sistemas Computacionales.

Aplicación de escritorio en Java que administra la recepción, el diagnóstico, el cálculo de presupuestos y la entrega de equipos electrónicos en un taller de reparación. Todas las órdenes se gestionan en memoria.

## Integrantes

| Integrante | Parte del proyecto |
|---|---|
| Manrique Maher Interiano Mendez | Paquetes `modelo` y `servicio` (lógica del sistema) |
| Dorian Andrés Bonilla Miranda | Paquete `vista` (interfaz gráfica `FrmTechRepair` y eventos) |

## Tecnologías

- Java
- Apache NetBeans
- Java Swing (interfaz gráfica)
- Git y GitHub

## Estructura del proyecto

```
TechRepair/src/main/java
├── modelo      Clase abstracta EquipoReparacion y sus subclases
├── servicio    Clase GestorTaller
└── vista       Formulario principal FrmTechRepair
```

### Paquete `modelo`

- **EquipoReparacion** (clase abstracta): atributos comunes de toda orden (código, cliente, falla, estado, urgencia, horas de mano de obra, respaldo de datos y limpieza interna), con validaciones en los métodos set.
- **Smartphone**: sistema operativo (Android / iOS) y cambio de pantalla.
- **Laptop**: indica si es gamer y si requiere repuesto importado.
- **ConsolaVideojuegos**: cantidad de controles revisados (de 0 a 4).

### Paquete `servicio`

- **GestorTaller**: administra el `ArrayList<EquipoReparacion>`, filtra órdenes por estado y totaliza la recaudación proyectada.

### Paquete `vista`

- **FrmTechRepair**: formulario principal (JFrame) con la tabla de órdenes, los controles de registro y los filtros.

## Los 4 pilares de la POO aplicados

- **Abstracción:** `EquipoReparacion` es una clase abstracta con los métodos abstractos `calcularPresupuesto()` y `getEspecificacionTecnica()`.
- **Encapsulamiento:** todos los atributos son privados y se validan en sus métodos set, que lanzan `IllegalArgumentException` ante datos inválidos. El código de la orden es inmutable.
- **Herencia:** `Smartphone`, `Laptop` y `ConsolaVideojuegos` extienden de `EquipoReparacion`.
- **Polimorfismo:** el gestor guarda todas las órdenes en una lista del tipo padre y cada una calcula su presupuesto con su propia fórmula.

## Reglas de negocio

- El código de orden se genera automáticamente (ORD-101, ORD-102, ...) y es inmutable.
- Una orden inicia siempre en estado `RECIBIDO` y avanza en secuencia: `RECIBIDO → EN_DIAGNOSTICO → LISTO_ENTREGA`.
- Las horas de mano de obra deben estar entre 1 y 40.
- **Presupuesto por tipo de equipo:**
  - Smartphone: L 250.00 por hora, más L 1,800.00 si incluye cambio de pantalla.
  - Laptop: L 350.00 por hora (L 500.00 si es gamer), más L 1,200.00 si requiere repuesto importado.
  - Consola: L 300.00 por hora, más L 150.00 por cada control revisado.
- **Servicios opcionales:** L 200.00 por respaldo de datos y L 150.00 por limpieza interna.
- **Urgencia:** `PRIORITARIO` aplica un recargo del 25 % sobre el subtotal acumulado. `GARANTIA` deja el presupuesto en L 0.00.

