# Sistema de Gestión de Inventario y Ventas — Bodega “Erika”

Aplicación de consola desarrollada en **Java 21 (Maven / Apache NetBeans)** aplicando Programación Orientada a Objetos (POO) y almacenamiento en memoria mediante `ArrayList` (sin base de datos ni interfaz gráfica).

## Datos académicos
- **Universidad:** Universidad Nacional del Santa (UNS)
- **Escuela:** Ingeniería de Sistemas e Informática — Ciclo IV
- **Asignatura:** Programación I (2026-II)
- **Docente:** Carlos Eugenio Vega Moreno

## Integrantes
- Renato Gabriel Bonilla Valverde
- Rodrigo Alexander Campos Victorio
- Stephano Arun Hasser Loyola Obando
- Diogo Richard Alessandro Henríquez Ponce
- Brandon Alejandro Meléndez Arcila

## Estructura del proyecto
- **`com.bodega.sistemabodega`**
  - `EntidadComercial` *(clase abstracta)*, `Cliente`, `Proveedor`
  - `Imprimible` *(interfaz)*
  - `Categoria`, `Producto`
  - `Venta`, `DetalleVenta`, `Boleta`
  - `Abastecimiento`, `BajaProducto`
  - `SistemaBodega` *(clase principal con menú de consola)*
- **`com.bodega.sistemabodega.util`**
  - `Consola`, `Constante`, `Formato`, `Validador`
- **`docs/`**
  - Diagrama de clases UML (`SistemaBodega_UML.mdj` y versión exportada en `.png`)

## Conceptos de POO aplicados y dónde verlos
| Concepto | Implementación |
| :--- | :--- |
| **Encapsulamiento y validación** | Atributos `private`/`protected`, setters con excepciones y utilitario `Validador` (DNI 8 dígitos, RUC 11, teléfono 9+) |
| **Clase abstracta y herencia** | `EntidadComercial` (`generarResumen()` abstracto) extendida por `Cliente` y `Proveedor` con `@Override` |
| **Interfaz** | `Imprimible` (`imprimir()`) implementada en `Producto` (opción 2) y `Boleta` (opción 5) |
| **Polimorfismo y ligadura dinámica** | `ArrayList<EntidadComercial> entidades` recorrida en `listarDirectorioComercial()` (opción 10) |
| **Downcasting verificado** | Uso de `instanceof` antes de convertir en `buscarCliente()`, `existeCliente()` y `obtenerProveedores()` (opciones 5 y 7) |
| **Agregación** | `Categoria` – `Producto` (los productos conservan su categoría de respaldo al eliminarla) |
| **Composición** | `Venta` – `DetalleVenta` (el detalle congela precio y costo histórico y depende de la venta) |
| **Asociación** | `Abastecimiento` (`Proveedor` – `Producto`), `BajaProducto` (`Producto`), `Boleta` (`Venta`) y `Venta` (`Cliente`) |

## Menú principal
1. Registrar Producto
2. Consultar Lista de Productos
3. Registrar Cliente
4. Registrar Proveedor
5. Registrar Venta y Emitir Boleta
6. Gestionar Categorías (Crear / Listar / Eliminar)
7. Reabastecer Stock (Asociar Proveedor)
8. Dar de Baja Producto (con Motivo)
9. Consultar Historial de Ventas
10. Listar Directorio Comercial
11. Salir del Menú

## Cómo ejecutar
**Desde Apache NetBeans:**
1. Abrir el proyecto Maven (`Producto-Programacion-I-Bodega`).
2. Ejecutar **Run** (`F6`).

**Desde terminal (requiere JDK 21+ y Maven):**
```bash
mvn compile exec:java -Dexec.mainClass=com.bodega.sistemabodega.SistemaBodega