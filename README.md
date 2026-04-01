# Parcial 2 — Sistema de Inventario y Facturación con OOP y TDD

**Materia:** Programación Orientada a Objetos — UNAHUR  
**Lenguaje:** Java  
**Metodología:** Test-Driven Development (TDD) con JUnit 5  

---

## Descripción

Sistema de gestión de inventario y facturación desarrollado bajo metodología TDD. Modela el ciclo de vida de un producto: desde su registro en el inventario hasta su facturación con cálculo de impuestos diferenciado según el tipo de producto.

Incluye manejo de excepciones personalizadas, herencia con override de comportamiento fiscal, e interfaces para generación de reportes.

---

## Estructura del proyecto

```
src/
└── parcialPackage/
    ├── Producto.java                        # Producto base con IVA 21%
    ├── ProductoLujo.java                    # Hereda Producto — IVA 36%
    ├── Inventario.java                      # Gestión de stock con HashMap
    ├── DetalleFactura.java                  # Línea de factura (producto + cantidad + total)
    ├── Factura.java                         # Agrupa detalles, calcula total, implementa Reportador
    ├── Reportador.java                      # Interface para generación de reportes
    └── ProductoNoEncontradoException.java   # Excepción personalizada checked

test/
└── parcialPackage/
    └── testParcial.java                     # Suite de tests JUnit 5
```

---

## Diagrama de clases

```
Reportador (interface)
└── Factura (implementa Reportador)
        └── usa → DetalleFactura
                      └── usa → Producto
                                    └── ProductoLujo (extiende Producto)

Inventario
    └── gestiona → Producto (via HashMap<Producto, Integer>)
    └── lanza   → ProductoNoEncontradoException
```

---

## Lógica de negocio

### Cálculo de impuestos
| Tipo de producto | IVA |
|-----------------|-----|
| `Producto`      | 21% |
| `ProductoLujo`  | 36% |

El precio final que se usa en la factura es `valor + impuesto` (método `valorConIVA()`).

### Inventario
- Se almacena como `HashMap<Producto, Integer>` (producto → cantidad)
- `equals()` y `hashCode()` se implementan por `id` para identificar correctamente cada producto
- `agregarProducto()` suma cantidad si ya existe, inserta si no
- `descontarProducto()` lanza `ProductoNoEncontradoException` si el producto no existe o la cantidad es insuficiente
- `eliminarProducto()` lanza `ProductoNoEncontradoException` si el producto no existe

### Facturación
- `DetalleFactura` representa una línea (producto × cantidad), calcula subtotal con IVA
- `Factura` agrupa múltiples `DetalleFactura` y calcula el total acumulado
- `Factura` implementa `Reportador` para generar su representación como string

---

## Tests incluidos

| Test | Qué valida |
|------|-----------|
| `elInventarioSeCreaCon0Productos` | Inventario vacío al inicializar |
| `sePuedeAgregarUnProducto` | Stock sube a 1 tras agregar un producto |
| `sePuedeDescontarUnProducto` | Stock baja correctamente al descontar |
| `queSePuedeEliminarUnProducto` | Producto eliminado del inventario |
| `queSePuedePedirImpuestoSobreProducto` | IVA 21% sobre $10 → $2.10 |
| `queSePuedePedirImpuestoSobreProductoDeLujo` | IVA 36% sobre $10 → $3.60 |
| `queSePuedaActualizarLaCantidadDeUnProductoEnElInventario` | Suma de cantidades al re-agregar el mismo producto |
| `queSeLanceUnaExcepcionCuandoSeIntenteAccederAUnProductoInexistente` | `ProductoNoEncontradoException` al descontar producto no registrado |
| `queSeCalcularElTotalPorDetalle` | Subtotal de 1 producto × $10 con IVA → $12.10 |
| `queSePuedeCalcularElTotalPorFactura` | Total de 2 detalles → $24.20 |

---

## Cómo ejecutar

**Requisitos:** Java 8+, JUnit 5, Eclipse IDE (o cualquier IDE compatible)

1. Clonar el repositorio
2. Importar como proyecto Java existente en Eclipse
3. Asegurarse de tener JUnit 5 en el classpath
4. Ejecutar `testParcial.java` como JUnit Test

---

## Conceptos aplicados

- **Herencia** — `ProductoLujo` extiende `Producto` sobreescribiendo `elValorDeImpuesto()`
- **Polimorfismo** — el cálculo de impuesto varía según el tipo real del objeto
- **Interfaces** — `Reportador` define el contrato de generación de reportes
- **Excepciones checked personalizadas** — `ProductoNoEncontradoException`
- **Colecciones** — `HashMap` para inventario con clave por identidad de producto
- **equals/hashCode** — implementados por `id` para correcto comportamiento en colecciones
- **TDD** — clases y comportamientos definidos a partir de los tests
