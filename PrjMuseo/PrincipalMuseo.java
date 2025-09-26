public class PrincipalMuseo{
  public static void main(String[] args){
    Persona a, b, c;
    
    a = new Persona("Nicolas Maduro", "666-6");
    b = new Persona("Donald Trump", "333-3");
    c = new Persona("Claudia Sheinbaum", "777-7");
    
    BoletoMuseo b1, b2, b3;
    b1 = new BoletoMuseo(4500.0);
    b2 = new BoletoMuseo(6000.0);
    b3 = new BoletoMuseo(5800.0);
    
    VentaDelDia vd;
    vd = new VentaDelDia();
    
    a.asignarBoleto(b1);
    System.out.println("Detalle del primer objeto Persona: " + a.toString());
    
    vd.registrarVentaBoletos(b1);
    
    b.asignarBoleto(b2);
    System.out.println("Detalle del primer objeto Persona: " + b.toString());
    
    vd.registrarVentaBoletos(b2);
    
    c.asignarBoleto(b3);
    System.out.println("Detalle del primer objeto Persona: " + c.toString());
    
    vd.registrarVentaBoletos(b3);
    
    System.out.println("Contador global de boletos creados: " + BoletoMuseo.getContador());
    System.out.println("Detalle de la Venta Del Día: " + vd.toString());
  }
}