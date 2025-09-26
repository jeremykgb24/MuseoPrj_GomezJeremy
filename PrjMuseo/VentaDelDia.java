import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase que guarda la informacion sobre
 * las ventas de boletos que se generaron en el dia
 * 
 * @author Jeremy Gomez
 * @version 1.0
 * @see BoletoMuseo
 */
public class VentaDelDia{
  
  /**
   * Fecha en la que se realizo la venta de boletos
   */
  private String fechaDeLaVenta;
  
  /**
   * Lista de boletos vendidos ese dia
   * en la lista se encuentran los boletos generados por la clase BoletoMuseo
   * @see BoletoMuseo
   */
  private List<BoletoMuseo> boletosVendidos;
  
  /**
   * Metodo constructor que establece la fecha de la venta
   * y inicia la lista de los boletos vendidos ese dia
   * 
   * @see #establecerFechaDeLaVenta()
   */
  public VentaDelDia(){
    fechaDeLaVenta = establecerFechaDeLaVenta();
    boletosVendidos = new ArrayList<>();
  }
  
  /**
   * Registra el nuevo boleto vendido
   * 
   * @param boleto Nuevo boleto vendido generado por la clase BoletoMuseo
   * @see BoletoMuseo
   */
  public void registrarVentaBoletos(BoletoMuseo boleto){
    boletosVendidos.add(boleto);
  }
  
  /**
   * Calcula el total de los boletos vendidos ese dia.
   * Toma el precio de los boletos generados por la clase BoletoMuseo
   * y los va sumando uno por uno.
   * 
   * @return Precio total de los boletos vendidos ese dia
   * @see BoletoMuseo
   */
  public double calcularTotalVentaDelDia(){
    double total = 0.0;
    for(BoletoMuseo b : boletosVendidos){
      total += b.getPrecio();
    }
    return total;
  }
  
  /**
   * Toma la fecha actual y le aplica un formato
   * 
   * @return Fecha actual con formato aplicado "yyyy-MM-dd"
   */
  private String establecerFechaDeLaVenta(){
    DateTimeFormatter f = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    return LocalDate.now().format(f);
  }
  
  /**
   * Genera una cadena String con los detalles de la venta de boletos de ese dia.
   * Contiene la fecha de la venta, cantidad de boletos vendidos y detalles de cada boleto.
   * Para cada boleto generado con la clase BoletoMuseo se toma el numero del boleto y el precio.
   * 
   * @return String con los detalles de la venta del dia.
   * @see BoletoMuseo
   */
  public String toString(){
    String msg = "VentaDelDia\n";
    msg += "Fecha: " + fechaDeLaVenta + "\n";
    msg += "Cantidad de boletos: " + boletosVendidos.size() + "\n";
    msg += "Detalle:\n";
    for(BoletoMuseo b : boletosVendidos){
      msg += " -Boleto #" + b.getNumeroBoleto() + " | " + b.getPrecio() + "\n";
    }
    msg += "Total: " + calcularTotalVentaDelDia();
    return msg;
  }
}