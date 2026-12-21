package com.bodega.sistemabodega;

import com.bodega.sistemabodega.util.Consola;
import com.bodega.sistemabodega.util.Constante;
import com.bodega.sistemabodega.util.Formato;
import com.bodega.sistemabodega.util.Validador;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class SistemaBodega {

    public static void main(String[] args) {
        ArrayList<Categoria> categorias = new ArrayList<>();
        ArrayList<Producto> productos = new ArrayList<>();
        ArrayList<EntidadComercial> entidades = new ArrayList<>();
        ArrayList<Venta> ventas = new ArrayList<>();
        ArrayList<Abastecimiento> abastecimientos = new ArrayList<>();
        ArrayList<BajaProducto> bajas = new ArrayList<>();

        // Categorias iniciales de ejemplo
        Set<String> codigosCat = new HashSet<>();
        Categoria catComida = new Categoria("Comida", codigosCat);
        codigosCat.add(catComida.getCodigo());
        categorias.add(catComida);

        System.out.println("BIENVENIDO AL SISTEMA DE BODEGA");

        int op;
        do {
            mostrarMenu();
            op = Consola.leerEnteroEnRango("Selecciona una opcion: ", 1, 11);

            switch (op) {
                case 1 ->
                    registrarProducto(categorias, productos);
                case 2 ->
                    consultarProductos(productos);
                case 3 ->
                    registrarCliente(entidades);
                case 4 ->
                    registrarProveedor(entidades);
                case 5 ->
                    registrarVenta(productos, entidades, ventas);
                case 6 ->
                    gestionarCategorias(categorias, codigosCat);
                case 7 ->
                    reabastecerStock(productos, entidades, abastecimientos);
                case 8 ->
                    darDeBajaProducto(productos, bajas);
                case 9 ->
                    consultarHistorialVentas(ventas);
                case 10 ->
                    listarDirectorioComercial(entidades);
                case 11 ->
                    System.out.println("Se cerro el programa");
            }
        } while (op != 11);

        Consola.cerrar();
    }

    private static void mostrarMenu() {
        System.out.println("\nQUE DESEAS REALIZAR");
        System.out.println("1. Registrar Producto");
        System.out.println("2. Consultar Lista de Productos");
        System.out.println("3. Registrar Cliente");
        System.out.println("4. Registrar Proveedor");
        System.out.println("5. Registrar Venta y Emitir Boleta");
        System.out.println("6. Gestionar Categorias (Crear / Listar / Eliminar)");
        System.out.println("7. Reabastecer Stock (Asociar Proveedor)");
        System.out.println("8. Dar de Baja Producto (con Motivo)");
        System.out.println("9. Consultar Historial de Ventas");
        System.out.println("10. Listar Directorio Comercial");
        System.out.println("11. Salir del Menu");
    }

    private static Producto buscarProducto(ArrayList<Producto> productos, String codigo) {
        for (Producto p : productos) {
            if (p.getCodigo().equals(codigo)) {
                return p;
            }
        }
        return null;
    }

    private static Cliente buscarCliente(ArrayList<EntidadComercial> entidades, String dni) {
        for (EntidadComercial e : entidades) {
            if (e instanceof Cliente) {
                Cliente cliente = (Cliente) e;
                if (dni.equals(cliente.getDocumento())) {
                    return cliente;
                }
            }
        }
        return null;
    }

    private static boolean existeCliente(ArrayList<EntidadComercial> entidades) {
        for (EntidadComercial e : entidades) {
            if (e instanceof Cliente) {
                return true;
            }
        }
        return false;
    }

    private static boolean existeDocumento(ArrayList<EntidadComercial> entidades, String documento) {
        for (EntidadComercial e : entidades) {
            if (e.getDocumento().equals(documento)) {
                return true;
            }
        }
        return false;
    }

    private static ArrayList<Proveedor> obtenerProveedores(ArrayList<EntidadComercial> entidades) {
        ArrayList<Proveedor> proveedores = new ArrayList<>();
        for (EntidadComercial e : entidades) {
            if (e instanceof Proveedor) {
                proveedores.add((Proveedor) e);
            }
        }
        return proveedores;
    }

    private static void registrarProducto(ArrayList<Categoria> categorias, ArrayList<Producto> productos) {
        if (categorias.isEmpty()) {
            System.out.println("No hay categorias. Crea una primero en la opcion 6.");
            return;
        }
        System.out.println("\nSelecciona una categoria:");
        for (int i = 0; i < categorias.size(); i++) {
            System.out.println((i + 1) + ". " + categorias.get(i));
        }
        int idxCat = Consola.leerEnteroEnRango("Opcion de categoria: ", 1, categorias.size()) - 1;
        Categoria catSel = categorias.get(idxCat);

        String nombre = Consola.leerTexto("Ingresa el Nombre del Producto: ");
        String unidad = Consola.leerOpcion(
                "Selecciona Unidad (" + Constante.U_UNIDAD + ", " + Constante.U_KILO + ", " + Constante.U_LITRO + "): ",
                Constante.U_UNIDAD, Constante.U_KILO, Constante.U_LITRO
        );
        double preciocompra = Consola.leerDecimal("Ingresa el Precio de Compra: ", 0.01);
        // El precio de venta no puede ser menor al de compra
        double precioventa = Consola.leerDecimal("Ingresa el Precio de Venta: ", preciocompra);
        int stock = Consola.leerEntero("Ingresa el Stock inicial: ", 0);

        Producto p = new Producto(catSel, nombre, unidad, preciocompra, precioventa, stock);
        productos.add(p);
        catSel.agregarProducto(p);
        System.out.println("PRODUCTO REGISTRADO con codigo: " + p.getCodigo());
    }

    private static void consultarProductos(ArrayList<Producto> productos) {
        if (productos.isEmpty()) {
            System.out.println("\nNo hay productos registrados.\n");
            return;
        }
        for (Producto producto : productos) {
            producto.imprimir();
        }
    }

    private static void listarDirectorioComercial(ArrayList<EntidadComercial> entidades) {
        if (entidades.isEmpty()) {
            System.out.println("\nNo hay clientes ni proveedores registrados.");
            return;
        }

        System.out.println("\n===== DIRECTORIO COMERCIAL =====");
        for (EntidadComercial entidad : entidades) {
            System.out.println(entidad.generarResumen());
        }
    }

    private static void registrarCliente(ArrayList<EntidadComercial> entidades) {
        String dni = Consola.leerConValidacion(
                "\nIngresa el DNI del Cliente: ",
                Validador::esDni,
                "DNI invalido. Debe contener exactamente 8 digitos."
        );
        if (existeDocumento(entidades, dni)) {
            System.out.println("Ya existe un cliente registrado con ese DNI.");
            return;
        }
        String nombre = Consola.leerTexto("Ingresa el Nombre del Cliente: ");
        String telefono = Consola.leerConValidacion(
                "Ingresa el Telefono (opcional, Enter para omitir): ",
                t -> Validador.esVacio(t) || Validador.esTelefono(t),
                "Telefono invalido. Debe tener al menos 9 digitos."
        );

        Cliente c = Validador.esVacio(telefono)
                ? new Cliente(dni, nombre)
                : new Cliente(dni, nombre, telefono);
        entidades.add(c);
        System.out.println("CLIENTE REGISTRADO: " + c);
    }

    private static void registrarProveedor(ArrayList<EntidadComercial> entidades) {
        String ruc = Consola.leerConValidacion(
                "\nIngresa el RUC del Proveedor: ",
                Validador::esRuc,
                "RUC invalido. Debe contener exactamente 11 digitos."
        );
        if (existeDocumento(entidades, ruc)) {
            System.out.println("Ya existe un proveedor registrado con ese RUC.");
            return;
        }
        String razonSocial = Consola.leerTexto("Ingresa la Razon Social: ");
        String rubro = Consola.leerTexto("Ingresa el Rubro: ");
        String telefono = Consola.leerConValidacion(
                "Ingresa el Telefono (opcional, Enter para omitir): ",
                t -> Validador.esVacio(t) || Validador.esTelefono(t),
                "Telefono invalido. Debe tener al menos 9 digitos."
        );

        Proveedor prov = Validador.esVacio(telefono)
                ? new Proveedor(ruc, razonSocial, rubro)
                : new Proveedor(ruc, razonSocial, telefono, rubro);
        entidades.add(prov);
        System.out.println("PROVEEDOR REGISTRADO: " + prov);
    }

    private static void registrarVenta(ArrayList<Producto> productos, ArrayList<EntidadComercial> entidades, ArrayList<Venta> ventas) {
        if (productos.isEmpty() || !existeCliente(entidades)) {
            System.out.println("Debes tener al menos un cliente y un producto registrado para vender.");
            return;
        }
        String dniBuscar = Consola.leerConValidacion(
                "\nIngresa el DNI del Cliente: ",
                Validador::esDni,
                "DNI invalido (8 digitos)."
        );
        Cliente clienteVenta = buscarCliente(entidades, dniBuscar);
        if (clienteVenta == null) {
            System.out.println("Cliente no encontrado.");
            return;
        }

        Venta venta = new Venta(clienteVenta);
        String seguir;
        do {
            String codBuscar = Consola.leerTexto("Codigo de producto a vender: ").toUpperCase();
            Producto prodVenta = buscarProducto(productos, codBuscar);

            if (prodVenta == null) {
                System.out.println("Producto no encontrado.");
            } else if (prodVenta.getStock() == 0) {
                System.out.println("Producto sin stock disponible.");
            } else {
                int cant = Consola.leerEnteroEnRango(
                        "Cantidad en " + prodVenta.getUnidad() + " (stock: " + prodVenta.getStock() + "): ",
                        1, prodVenta.getStock()
                );
                if (venta.agregarDetalle(prodVenta, cant)) {
                    System.out.println("Producto agregado. Total parcial: " + Formato.moneda(venta.getTotal()));
                }
            }
            seguir = Consola.leerOpcion("Agregar otro producto? (S/N): ", "S", "N");
        } while (seguir.equals("S"));

        if (venta.getDetalles().isEmpty()) {
            System.out.println("Venta cancelada.");
            return;
        }

        String tipoPago = Consola.leerOpcion(
                "Tipo de pago: ",
                Constante.T_EFECTIVO, Constante.T_TARJETA, Constante.T_YAPE, Constante.T_PLIN
        );
        venta.setTipopago(tipoPago);

        double montoPagado = Consola.leerDecimal(
                "Total a pagar " + Formato.moneda(venta.getTotal()) + " - Ingresa monto recibido: ",
                venta.getTotal()
        );
        venta.registrarPago(montoPagado);
        ventas.add(venta);

        Boleta boleta = new Boleta(venta);
        boleta.imprimir();
    }

    private static void gestionarCategorias(ArrayList<Categoria> categorias, Set<String> codigosCat) {
        System.out.println("\n1. Crear categoria");
        System.out.println("2. Listar categorias");
        System.out.println("3. Eliminar categoria (independiente de productos)");
        int subOp = Consola.leerEnteroEnRango("Elige accion: ", 1, 3);

        if (subOp == 1) {
            String nomCat = Consola.leerTexto("Nombre de la nueva categoria: ");
            Categoria nueva = new Categoria(nomCat, codigosCat);
            codigosCat.add(nueva.getCodigo());
            categorias.add(nueva);
            System.out.println("Categoria creada: " + nueva);
        } else if (subOp == 2) {
            if (categorias.isEmpty()) {
                System.out.println("No hay categorias.");
            } else {
                for (int i = 0; i < categorias.size(); i++) {
                    System.out.println((i + 1) + ". " + categorias.get(i));
                }
            }
        } else {
            if (categorias.isEmpty()) {
                System.out.println("No hay categorias para eliminar.");
            } else {
                for (int i = 0; i < categorias.size(); i++) {
                    System.out.println((i + 1) + ". " + categorias.get(i));
                }
                int idxDel = Consola.leerEnteroEnRango("Numero de categoria a eliminar: ", 1, categorias.size()) - 1;
                Categoria eliminada = categorias.remove(idxDel);
                for (Producto p : eliminada.getProductos()) {
                    p.desvincularCategoria();
                }
                System.out.println("Categoria eliminada (" + eliminada.getNombre() + "). Los productos mantienen su nombre de categoria y codigo.");
            }
        }
    }

    private static void reabastecerStock(ArrayList<Producto> productos, ArrayList<EntidadComercial> entidades, ArrayList<Abastecimiento> abastecimientos) {
        if (productos.isEmpty()) {
            System.out.println("No hay productos registrados.");
            return;
        }
        String codProd = Consola.leerTexto("\nCodigo del producto a reabastecer: ").toUpperCase();
        Producto prodSel = buscarProducto(productos, codProd);
        if (prodSel == null) {
            System.out.println("Producto no encontrado.");
            return;
        }
        ArrayList<Proveedor> proveedores = obtenerProveedores(entidades);

        Proveedor provSel = null;
        if (!proveedores.isEmpty()) {
            System.out.println("Selecciona proveedor:");
            for (int i = 0; i < proveedores.size(); i++) {
                Proveedor p = proveedores.get(i);
                System.out.println((i + 1) + ". " + p.getNombre()
                        + " | RUC: " + p.getDocumento()
                        + " | Rubro: " + p.getRubro());
            }
            int idxProv = Consola.leerEnteroEnRango("Proveedor: ", 1, proveedores.size()) - 1;
            provSel = proveedores.get(idxProv);
        } else {
            System.out.println("No hay proveedores registrados aun; se sumara stock sin registro de proveedor.");
        }

        int cantSumar = Consola.leerEntero("Cantidad a agregar (" + prodSel.getUnidad() + "): ", 1);
        // Si el nuevo costo supera al precio de venta, se venderia a perdida
        double costoUnit = Consola.leerDecimal(
                "Nuevo costo unitario (actual " + Formato.moneda(prodSel.getPrecioCompra()) + "): ", 0.01
        );

        if (costoUnit > prodSel.getPrecioVenta()) {
            System.out.println("El nuevo costo supera el precio de venta actual (" + Formato.moneda(prodSel.getPrecioVenta()) + ").");
            double nuevoPrecio = Consola.leerDecimal("Ingresa el nuevo Precio de Venta: ", costoUnit);
            prodSel.setPrecioVenta(nuevoPrecio);
        }

        if (provSel != null) {
            Abastecimiento ab = new Abastecimiento(provSel, prodSel, cantSumar, costoUnit);
            abastecimientos.add(ab);
            System.out.println("Abastecimiento registrado: " + ab);
        } else {
            prodSel.aumentarStock(cantSumar);
            prodSel.setPrecioCompra(costoUnit);
            System.out.println("Stock actualizado. Nuevo stock: " + prodSel.getStock() + " " + prodSel.getUnidad());
        }
    }

    private static void darDeBajaProducto(ArrayList<Producto> productos, ArrayList<BajaProducto> bajas) {
        if (productos.isEmpty()) {
            System.out.println("No hay productos registrados.");
            return;
        }
        String codBaja = Consola.leerTexto("\nCodigo del producto a dar de baja: ").toUpperCase();
        Producto prodBaja = buscarProducto(productos, codBaja);
        if (prodBaja == null) {
            System.out.println("Producto no encontrado.");
            return;
        }
        if (prodBaja.getStock() <= 0) {
            System.out.println("El producto no tiene stock disponible para dar de baja.");
            return;
        }

        int cantBaja = Consola.leerEnteroEnRango(
                "Cantidad a retirar (" + prodBaja.getUnidad() + ", stock: " + prodBaja.getStock() + "): ",
                1, prodBaja.getStock()
        );
        String motivo = Consola.leerOpcion(
                "Motivo (" + Constante.M_VENCIMIENTO + ", " + Constante.M_MERMA + ", " + Constante.M_ERROR + "): ",
                Constante.M_VENCIMIENTO, Constante.M_MERMA, Constante.M_ERROR
        );

        BajaProducto bp = new BajaProducto(prodBaja, cantBaja, motivo);
        bajas.add(bp);
        System.out.println("Baja registrada: " + bp);
    }

    private static void consultarHistorialVentas(ArrayList<Venta> ventas) {
        if (ventas.isEmpty()) {
            System.out.println("\nNo hay ventas registradas.");
            return;
        }
        double totalGeneral = 0.0;
        double gananciaGeneral = 0.0;
        System.out.println("\n===== HISTORIAL DE VENTAS =====");
        for (Venta v : ventas) {
            Boleta b = new Boleta(v);
            System.out.println("Comprobante : " + b.getNumeroBoleta()
                    + " | Fecha: " + Formato.fechaHora(v.getFechaHora())
                    + " | Cliente: " + v.getCliente().getNombre()
                    + " | Pago: " + v.getTipopago()
                    + " | Total: " + Formato.moneda(v.getTotal())
                    + " | Ganancia: " + Formato.moneda(v.getGanancia()));
            totalGeneral = Formato.redondearDosD(totalGeneral + v.getTotal());
            gananciaGeneral = Formato.redondearDosD(gananciaGeneral + v.getGanancia());
        }
        System.out.println("--------------------------------");
        System.out.println("Total vendido : " + Formato.moneda(totalGeneral));
        System.out.println("Ganancia total : " + Formato.moneda(gananciaGeneral));
    }
}
