# Sistema de Gestión de Inventario y Ventas — Bodega "Erika"

Aplicación de consola en **Java 21 (Maven / Apache NetBeans)** que aplica Programación Orientada a Objetos. Los datos se guardan solo en memoria con `ArrayList`, sin base de datos ni interfaz gráfica.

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

## Cumplimiento de requisitos

### 1. Clases del dominio con encapsulamiento y validaciones (10 clases)
Los atributos son `private`, salvo `documento` en `EntidadComercial`, que es `protected` para que `Cliente` y `Proveedor` lo validen y asignen en su propio `setDocumento()`. Cada clase valida sus datos en setters o en el constructor y lanza `IllegalArgumentException` si son inválidos.

| Clase | Validación principal |
| :--- | :--- |
| `EntidadComercial` | Documento y nombre no vacíos; teléfono de 9+ dígitos (`setTelefono`) |
| `Cliente` | DNI de 8 dígitos (`setDocumento`) |
| `Proveedor` | RUC de 11 dígitos (`setDocumento`); rubro no vacío (`setRubro`) |
| `Categoria` | Nombre no vacío (`setNombre`); producto no nulo (`agregarProducto`) |
| `Producto` | Precios > 0, stock ≥ 0, unidad UND/KG/LT (`setPrecioCompra`, `setStock`, `setUnidad`) |
| `Venta` | Cliente obligatorio; tipo de pago permitido (`setTipopago`); pago ≥ total (`registrarPago`) |
| `DetalleVenta` | Producto no nulo; cantidad > 0 |
| `Boleta` | Venta obligatoria |
| `Abastecimiento` | Proveedor y producto obligatorios; cantidad y costo > 0 |
| `BajaProducto` | Motivo válido (`Validador.esMotivoBajaValido`); stock suficiente |

Las reglas reutilizables están centralizadas en `util/Validador` (`esDni`, `esRuc`, `esTelefono`, `esPositivo`…).

### 2. Relaciones (con multiplicidad)
| Tipo | Relación | Multiplicidad | Justificación |
| :--- | :--- | :--- | :--- |
| **Composición** | `Venta` ◆— `DetalleVenta` | 1 — 1..* | El detalle solo se crea dentro de `Venta.agregarDetalle()` y no existe sin su venta. Congela el precio y costo del momento. |
| **Agregación** | `Categoria` ◇— `Producto` | 0..1 — 0..* | La categoría agrupa productos, pero al eliminarla (`gestionarCategorias`, opción 6) los productos sobreviven con `desvincularCategoria()`. |
| **Asociación** | `Venta` — `Cliente` | 0..* — 1 | Cada venta pertenece a un cliente; un cliente puede tener muchas ventas. |
| **Asociación** | `Abastecimiento` — `Proveedor` / `Producto` | 0..* — 1 | Cada reposición registra un proveedor y un producto. |
| **Asociación** | `BajaProducto` — `Producto` | 0..* — 1 | Cada baja afecta a un producto. |
| **Asociación** | `DetalleVenta` — `Producto` | 0..* — 1 | Cada línea de venta referencia un producto. |
| **Asociación** | `Boleta` — `Venta` | 1 — 1 | La boleta es el comprobante de una venta. |

### 3. Herencia
`EntidadComercial` es la superclase de `Cliente` y `Proveedor`. Ambas sobrescriben con `@Override` el método `generarResumen()` y también `setDocumento()`, porque cada una valida un documento distinto (DNI o RUC) y lo asignan directamente gracias a que el atributo es `protected`.

### 4. Polimorfismo
- **Colección polimórfica:** `ArrayList<EntidadComercial> entidades` en `SistemaBodega.main` guarda clientes y proveedores juntos.
- **Upcasting:** en `registrarCliente()` y `registrarProveedor()` (opciones 3 y 4) se agrega un `Cliente` o `Proveedor` a la lista del tipo padre.
- **Ligadura dinámica:** `listarDirectorioComercial()` (opción 10) llama a `entidad.generarResumen()`, y Java ejecuta en tiempo de ejecución la versión de `Cliente` o de `Proveedor`.
- **Downcasting con `instanceof`:** `buscarCliente()` (opción 5) y `obtenerProveedores()` (opción 7) verifican el tipo antes de convertir.

### 5. Abstracción
- **Clase abstracta:** `EntidadComercial`, con el método abstracto `generarResumen()`.
- **Interfaz:** `Imprimible` (`imprimir()`), implementada por `Producto` (usada en la opción 2) y `Boleta` (usada en la opción 5).

### 6. Tecnología y alcance
- Consola en Java 21 con NetBeans (Maven). Datos solo en memoria con `ArrayList`, sin base de datos ni GUI.
- **10 funcionalidades demostrables** (ver menú).
- **Diagrama de clases en StarUML:** `docs/SistemaBodega_UML.mdj` y `docs/SistemaBodega_UML.png`. `EntidadComercial` y `generarResumen()` en cursiva, `Imprimible` con `«interface»` y realización en línea punteada.

## Estructura del proyecto
```
src/main/java/com/bodega/sistemabodega/
├── EntidadComercial (abstracta), Cliente, Proveedor
├── Imprimible (interfaz)
├── Categoria, Producto
├── Venta, DetalleVenta, Boleta
├── Abastecimiento, BajaProducto
├── SistemaBodega     (clase principal con menú)
└── util/  Consola, Constante, Formato, Validador
docs/  Diagrama de clases UML (.mdj y .png)
```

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
**Desde Apache NetBeans:** abrir el proyecto Maven `Producto-Programacion-I-Bodega` y ejecutar **Run** (`F6`).

**Desde terminal (JDK 21+ y Maven):**
```bash
mvn compile exec:java -Dexec.mainClass=com.bodega.sistemabodega.SistemaBodega
```
