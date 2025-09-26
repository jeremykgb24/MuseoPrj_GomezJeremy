/**
 * Representa a la persona que quiere adquirir boletos para el museo
 * 
 * @author Jeremy Gomez
 * @version 1.0
 * @see BoletoMuseo
 */

public class Persona{

  /**
   * Nombre de la persona
   */
  private String nombre;
  
  /**
   * Identificacion de la persona
   */
  private String identificacion;
  
  /**
   * Boleto asociado a la persona
   * @see BoletoMuseo
   */
  private BoletoMuseo miBoleto;
  
  /**
   * Constructor para crear a la persona
   * 
   * @param nombre Contiene el nombre de la persona
   * @param ident Contiene la identificacion de la persona
   */
  
  public Persona(String nombre, String ident){
    this.nombre = nombre;
    String indetificacion = ident;
  }
  
  /**
   * asigna una identificacion a la persona
   * 
   * @param pIdentificacion Contiene la nueva identificacion de la persona
   */
  
  public void setIdentificacion(String pIdentificacion){
    identificacion = pIdentificacion;
  }
  
  /**
   * asigna un boleto a la persona
   * 
   * @param pMiBoleto Contiene el boleto generado mediante la asociacion de la clase <code>BoletoMuseo<code>
   * @see BoletoMuseo
   */
  
  public void asignarBoleto(BoletoMuseo pMiBoleto){
    miBoleto = pMiBoleto;
  }
  
  /**
   * muestra el numero de boleto que posee la persona
   * 
   * @see BoletoMuseo#getNumeroBoleto()
   * @return Devuelve el numero del boleto
   */
  
  public int consultarMiNumeroDeBoleto(){
    return miBoleto.getNumeroBoleto();
  }
  
  /**
   * Devuelve una representacion en cadena con los datos de la persona y el boleto (si es que posee un boleto)
   * 
   * @return String que representa los datos
   */
  
  public String toString(){
    String msg = "Persona\n";
    msg += "Nombre: " + nombre + "\n";
    msg += "Identificacion: " + identificacion + "\n";
    if(miBoleto != null){
      msg += "Boleto asignado: #" + miBoleto.getNumeroBoleto() + "\n";
    }else{
      msg += "Boleto asignado: (ninguno)\n";
    }
    return msg;
  }
}