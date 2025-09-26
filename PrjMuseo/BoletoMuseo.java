import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Representa un boleto de museo con precio y numero unico
 * 
 * @author Jeremy Gomez
 * @version 1.0
 */
public class BoletoMuseo{
  private double precio;
  private int numeroBoleto;
  private String fechaEmision;
  private static int contador = 0;
  
  /**
   * Metodo constructor que genera un boleto del museo.
   * asigna un numero al boleto y establece la fecha de emision
   * 
   * @param precio Precio del boleto
   * @see #establecerFechaEmisionBoleto()  
   */
  public BoletoMuseo(double precio){
    this.precio = precio;
    contador++;
    this.numeroBoleto = contador;
    this.fechaEmision = establecerFechaEmisionBoleto();
  }
  
  /**
   * Toma la fecha actual y la formatea
   * 
   * @return La fecha actual con el formato aplicado "yyyy-MM-dd"
   */
  private String establecerFechaEmisionBoleto(){
    DateTimeFormatter f = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    return LocalDate.now().format(f);
  }
  
  /**
   * obtiene el contador estatico de boletos creados
   * 
   * @return El numero total de boletos creados
   */ 
  public static int getContador(){
    return contador;
  }
  
  /**
   * obtiene el numero del boleto
   * 
   * @return El numero asociado al boleto
   */  
  public int getNumeroBoleto(){
    return numeroBoleto;
  }
  
  /**
   * obtiene el precio del boleto
   * 
   * @return El precio asociado al boleto
   */ 
  public double getPrecio(){
    return precio;
  }
  
  /**
   * Devuelve una cadena con el numero, precio y fecha de emision del boleto
   * 
   * @return Una cadena con los datos asociados al boleto
   */ 
  public String toString(){
    String msg = "BoletoMuseo\n";
    msg += "Numero: " + numeroBoleto + "\n";
    msg += "Precio: " + precio + "\n";
    msg += "Fecha Emision: " + fechaEmision;
    return msg;
  }
}