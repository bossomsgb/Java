
void main() {
  IO.println(String.format("Hello and welcome!"));

//  for (int i = 1; i <= 5; i++) {
//    IO.println("i = " + i);
//  }
  IO.println(String.format("Hi"));

//  1. Creando las primeras variables en Java. En este caso serán cinco: nombre, apellido,edad,peso y
//  altura. Asignaremos un valor acorde a su tipo y se visualizará por consola.

  String nombre="Rocio";
  String apellido="Matilda";
  int edad= 24;
  double peso= 65.5;
  double altura= 1.64;
  double imc=0;

  //atajo sout
//    System.out.println("Nombre: "+nombre);
//    System.out.println("Apellido: "+apellido);
//    System.out.println("Edad: "+edad);
//    System.out.println("Peso: "+peso);
//    System.out.println("Altura: "+altura);

//  2. Imprimir por consola el nombre completo de la persona.

//      nombre= nombre+" "+apellido;
//      System.out.println(nombre);

//  3. En este caso necesitamos calcular el IMC de la persona(peso/altura^2), almacenar el resultado
//  con decimales y que se visualice en consola como un entero.

//  imc=peso/(altura*2);
  //tenemos que castearlo
//  int imc1=(int)imc;
//  System.out.println("El IMC es:"+imc);

//  4. Utiliza una estructura if para comprobar si la edad es par y múltiplo de 3.

  if (edad%2==0 && edad%3==0) {
    System.out.println("La edad es par y multiplo de 3");
  } else if (edad%2!=0 && edad%3==0) {
    System.out.println("Solo es multiplo de 3");
  } else if (edad%2==0 && edad%3!=0) {
    System.out.println("La edad es par solamente");
  } else {
    System.out.println("No es par y tampoco es multiplo de 3");
  }

}
