package semana16;

/**
 * Gestiona el cálculo de importes finales de facturación aplicando impuestos,
 * descuentos por membresía y tarifas de envío.
 *
@author Quinto Soto Antoni
@version 1.0
 */
public class calculadorafacturacion {

    private static final double TASA_IMPUESTO_IGV = 0.18;
    private static final double DESCUENTO_CLIENTE_VIP = 0.15;
    private static final double COSTO_ENVIO_ESTANDAR = 20.0;

    public static final int TIPO_ENTREGA_TIENDA = 1;
    public static final int TIPO_ENTREGA_DOMICILIO = 2;

    /**
     * Calcula el monto total a pagar por una compra según el tipo de entrega
     * y el estado VIP del cliente.
     *
     * @param montoBase   El subtotal de los productos antes de impuestos (debe ser mayor a 0).
     * @param tipoEntrega Código de entrega ({@link #TIPO_ENTREGA_TIENDA} o {@link #TIPO_ENTREGA_DOMICILIO}).
     * @param esClienteVip {@code true} si el cliente cuenta con membresía VIP; {@code false} en caso contrario.
     * @return El monto final calculado incluyendo impuestos y cargos aplicables.
     * @throws IllegalArgumentException Si el {@code montoBase} es menor o igual a cero.
     */
    public double calcularTotalFactura(double montoBase, int tipoEntrega, boolean esClienteVip) {
        validarMonto(montoBase);

        double descuento = calcularDescuento(montoBase, tipoEntrega, esClienteVip);
        double impuesto = montoBase * TASA_IMPUESTO_IGV;
        double costoEnvio = obtenerCostoEnvio(tipoEntrega);

        return montoBase - descuento + impuesto + costoEnvio;
    }

    private void validarMonto(double montoBase) {
        if (montoBase <= 0) {
            throw new IllegalArgumentException("El monto base debe ser mayor a cero.");
        }
    }

    private double calcularDescuento(double montoBase, int tipoEntrega, boolean esClienteVip) {
        if (tipoEntrega == TIPO_ENTREGA_TIENDA && esClienteVip) {
            return montoBase * DESCUENTO_CLIENTE_VIP;
        }
        return 0.0;
    }

    private double obtenerCostoEnvio(int tipoEntrega) {
        return (tipoEntrega == TIPO_ENTREGA_DOMICILIO) ? COSTO_ENVIO_ESTANDAR : 0.0;
    }
}
