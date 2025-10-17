import clases.*;

public class Main {
    public static void main(String[] args) {

//                      CADENAS DE TEXTO
//        String text= "Bebe Peach";
//
//        System.out.println("Iniciando programa");
//        System.out.println("Hola Mundo");
//        System.out.println("Finalizando programa");
//        System.out.print("Programa finalizado\nQue tal ha ido\nHasta pronto\n");
//        System.out.println("El fary es el mejor te amo mama".concat(area));
//
//
//        System.out.println(text.toUpperCase());
//        System.out.println(text.toLowerCase());
//        System.out.println(text.substring(1,5));
//        System.out.println(text.substring(2,5));
//        System.out.println(text.charAt(0));
//        System.out.println(text.length());
//
//        int tamano = text.length();
//        System.out.println(tamano);
//        String edad= "Tengo";
//        int anos= 24;
//        System.out.println(edad +" "+ anos+" años");
//
//        int anosconversion=String.valueOf(anos).length();
//        System.out.println(anosconversion);
//
//        System.out.println(text.concat(" Gilipollas de los cojones"));

//                    OPERACIONES MATEMÁTICAS
//        int num1=10;
//        int num2=3;
//        int num3=6;
//
//        int sum=num1+num2+num3;
//        System.out.println(sum);
//
//        int resta=num1-num2;
//        System.out.println(resta);
//
//        int multiplicacion=num1*num2;
//        System.out.println(multiplicacion);
//
//        int division=num1/num2;
//        System.out.println(division);
//
//        int modulo=num1%num2;
//        System.out.println(modulo);
//
//        double division2=(double) num1/num2;
//        System.out.println(division2);
//
//        float num4= 3.2f;
//        double num5= 4.56;
//        float division3= (float) (num4 / num5);
//        System.out.println(division3);
//
//              CONDICIONALES

//        boolean t=true;
//        boolean f=false;
//        System.out.println(t);
//        t=!t;
//        System.out.println(t);
//
//        if(t==false){
//            f=true;
//            if(f==true){
//                System.out.println("Tengo los pezones para rallar cristales");
//            } else{
//                System.out.println("No tienes pezones para rallar cristales");
//            }
//
//        }
//        String str1= "Hola";
//        if (str1== "Hola"){
//            System.out.println("Cipote");//MAL CACA NO LO HAGAS NUNCA TE ODIO
//        }
//        if(str1.equals("Hola")){
//            System.out.println("macarrones");
//
//        }
//        ELSE
//        if(str1.equalsIgnoreCase("Hola ")){
//            System.out.println("cerdita");//NO HACE NADA SI HAY ESPACIOS ENTRE LAS FRASES QUE COMPARA
//
//        }else {
//            System.out.println("gorrina");
//        }
//        ELSEIF
//        int i=8;
//
//        if (i==6){
//            System.out.println("mala");
//        } else if (i==8) {
//            System.out.println("TE QUIEROOOOOO");
//
//        } else  {
//            System.out.println("zorra");
//        }
//        PAR O IMPAR
//        int num3=2;
//        int num4=3;
//        if(num3 % 2 == 0){
//            System.out.println("PACHUCA");
//
//        }else  {
//            System.out.println("soy homosexual");
//        }
//        if(num4 % 2 == 0){
//            System.out.println("MI POLLA CON PELUCA");
//        }

//       EJERCICIO
//        int base=5;
//        int altura=756;
//        double area=(double)(base*altura)/2;
//        System.out.println("El area de tu triangulo es: "+area);

//        CONCATENAR
//        String texto = "Hola Mundo";
//        String texto2= "guapo";
//        System.out.println(texto.concat(texto2));

//        CONDICIONAL
//        int num= 1;
//        if (num!=1) {
//            System.out.println("El numero es "+num);
//        } else if (num==1) {
//            System.out.println("El numero es 1");
//        }
//        else  {
//            System.out.println("El numero es una mierda");
//        }
//        String texto= "mi mama me mima";
//        String texto2= "mi mama me mima ";
//        if (texto.equals("mi mima")) {
//            System.out.println("El texto es "+texto);
//        }else if (texto.equals("mi mama")) {
//            System.out.println("El texto es cuqui");
//        }else  {
//            System.out.println("El texto es no es "+texto);
//        }
//        if (!texto.trim().equals ("mi mama me mima")) {
//            System.out.println("El texto1 es "+texto2);
//        } else  {
//            System.out.println("El texto1 es no es "+texto2);
//        }
//        se concatena con una barra horizontal | (or) y el and es &&, si pones un parentesis en alguna condicion
//        funciona como en mates, se hace primero el parentesis

//    BUCLES

//        for (int i= 0; i<=1000000;i++) {
//            if (i%2==0) {
//                System.out.println("A sanchez le tiran "+i+" transexuales y le gustan la mitad");
//                for (int j = 0; j <= 1000000; j++) {
//                    System.out.println("adam se come a "+i+" transexuales que sanchez no quiere");
//                }
//            }
//
//        }
//     EJERCICIO CUADRADO

//        for (int i=0;i<=4;i++) {
//            if (i>=1) {
//                System.out.println(" * ");}
//            if (i<=3){
//                for (int j=1;j<=3;j++) {
//                    System.out.print(" * ");
//                }
//            }
//        }
//        int size=4;
//
//        for(int filas=0;filas<size;filas++){
//            for (int columnas=0;columnas<size;columnas++){
//                if (filas==0||filas==size-1||columnas==0||columnas==size-1){
//                    System.out.print("* ");
//                }else {
//                    System.out.print("  ");
//                }
//            }
//            System.out.println();
//        }

//        int i=0;
//        while(i<10){
//            System.out.println(i);
//            i++;
//        }
//        int size=5;
//        i=0;
//        do {
//            System.out.println(i);
//            i++;
//        } while(i<size);

//        int size= 4;
//        int i=0;
//        do {
//            int j=0;
//            do {
//                if(i==0||i==size-1 ||j==0||j==size-1) {
//                    System.out.print("* ");
//                }else  {
//                    System.out.print("  ");
//                }
//                j++;
//            }while (j<size);
//            System.out.println();
//            i++;
//        }while(i<size);
//
//        i=0;
//        while(i<size){
//            int j=0;
//            while(j<size){
//                if(i==0||i==size-1 ||j==0||j==size-1) {
//                    System.out.print("* ");
//                }else  {
//                    System.out.print("  ");
//                }
//                j++;
//            }
//            System.out.println();
//            i++;
//        }

//        SCANNER

//        Scanner sc=new Scanner(System.in);
//        System.out.println("Ingrese un numero: ");
//        int numero=sc.nextInt();
//        System.out.println("\nSu numero es: "+numero);
//        System.out.println("Escribe un texto: ");
//        sc.nextLine(); solo se pone cuando se le pide un numero al usuario y despues otro tipo de dato
//        String text=sc.nextLine();
//        System.out.println("\nSu texto es: "+text);
//
//        EXCEPCIONES
//        Scanner sc=new Scanner(System.in);
//        boolean flag= true;
//        while (flag){
//        try{
//        System.out.println("Ingrese un numero: ");
//        int numero=sc.nextInt();
//        System.out.println("\nSu numero es: "+numero);
//         flag=false;
//        }catch(InputMismatchException e){
//            System.out.println("Error en el numero");
//            sc.nextLine();
//        }
//        System.out.println("Escribe un texto: ");
//        sc.nextLine();
//        String text=sc.nextLine();
//        System.out.println("\nSu texto es: "+text);
//  EJERCICIO
//    Scanner sc = new Scanner(System.in);
//    boolean flag = true;
//    while (flag) {
//        try {
//            System.out.println("Ingrese un numero par: ");
//            int num = sc.nextInt();
//            if(num%2==0) {
//                System.out.println("bieen, tu numero par es: " + num);
//                flag=false;
//            }
//            else {
//                System.out.println("Eso es impar");
//            }
//            }catch (InputMismatchException e){
//            System.out.println("Eso no es un número ");
//            sc.nextLine();
//        }
//    }

        // Scanner sc = new Scanner(System.in);

        // int num1= comprobar();NumeroPar(num1);
//        int num1 = comprobar("Ingrese un numero: ");
//        int num2 = comprobar("Ingrese otro numero: ");
//        System.out.println("La suma es: " + suma(num1, num2));
//        System.out.println("La resta es: " + resta(num1, num2));
//        System.out.println("La multiplicacion es: " + multiplicacion(num1, num2));
//
//    }
//
//    public static int suma(int a, int b) {
//        return a + b;
//    }
//
//    public static int resta(int a, int b) {
//        return a - b;
//    }
//
//    public static int multiplicacion(int a, int b) {
//        return a * b;
//    }
        // }
        // public static int comprobar() {
        //     Scanner sc = new Scanner(System.in);

        //     boolean flag = true;
        //     int numero=-1;
        //     while (flag) {
        //         try {
        //             System.out.println("Ingrese un numero par: ");
        //             numero = sc.nextInt();
        //             flag = false;
        //         } catch (InputMismatchException e) {
        //             System.out.println("Eso no es un number!!!");
        //             sc.nextLine();
        //         }
        //     }
        //     return numero;

        // }
        // public  static void NumeroPar (int numero) {

        //         if (numero %2!=0){
        //             System.out.println("Eso no es un number par!!");
        //         }else{
        //             System.out.println("Eso  es un number par guapo!!!");
        //         int nuevonumero=comprobar();
        //         NumeroPar(nuevonumero);
        //     }

//      SWITCH
        // Scanner sc= new Scanner(System.in);
        // System.out.println("Meteme un numero");
        // int num1=sc.nextInt();

        // switch (num1){

        //     case 1:
        //      System.out.println("Has introducido el 1 nena");
        //         break;
        //     case 2:
        //      System.out.println("Has introducido el 2 nena");
        //         break;
        //     default:
        //     System.out.println("Te voy a arrestar");
        //     break;


        // }
        // EJERCICIO CALCULADORA

        //      PedirNumero();
        // }
        //     public static void PedirNumero () {
        //         boolean hola=true;
        //         do{
        //         System.out.println("1. Sumar  2. Restar 3. Multiplicar  0. Salir");
        //         int num1= comprobar();

        //                 switch (num1) {
        //                     case 1:
        //                     System.out.println("La suma es: "+suma());
        //                     break;
        //                     case 2:
        //                     System.out.println("La resta es: "+resta());
        //                         break;
        //                     case 3:
        //                     System.out.println("La multiplicación es: "+ multi());
        //                     break;
        //                     case 0:
        //                     System.out.println("Hasta la próxima!");
        //                     hola=false;
        //                     break;
        //                     default:
        //                     System.out.println("Esa no es una opción, prueba de nuevo");
        //                     break;
        //                 }

        //          } while(hola);
        //     }
        //     public static int comprobar() {
        //         Scanner sc = new Scanner(System.in);

        //         boolean flag = true;
        //         int numero=-1;
        //         while (flag) {
        //             try {
        //                 System.out.println();
        //                 numero = sc.nextInt();
        //                 flag = false;
        //             } catch (InputMismatchException e) {
        //                 System.out.println("Eso no es un number!!!");
        //                 sc.nextLine();
        //                 PedirNumero();
        //             }
        //         }
        //         return numero;
        //     }
        //     public static int suma (){
        //         Scanner sc= new Scanner(System.in);
        //         System.out.println("Introduce un número: ");
        //         int num2= sc.nextInt();
        //         System.out.println("Introduce otro número: ");
        //         int num3=sc.nextInt();
        //         return num2+num3;
        //     }
        //     public static int resta (){
        //         Scanner sc= new Scanner(System.in);
        //         System.out.println("Introduce un número: ");
        //         int num2= sc.nextInt();
        //         System.out.println("Introduce otro número: ");
        //         int num3=sc.nextInt();
        //         return num2-num3;
        //     }
        //     public static int multi (){
        //         Scanner sc= new Scanner(System.in);
        //         System.out.println("Introduce un número: ");
        //         int num2= sc.nextInt();
        //         System.out.println("Introduce otro número: ");
        //         int num3=sc.nextInt();
        //         return num2*num3;

//      COMO LLAMAR A UNA CLASE
//        Calculadora calculadora = new Calculadora();
//        calculadora.PedirNumero();
//        Persona persona = new Persona("Moncho","Chavea",23);
//        System.out.println("nombre: "+persona.getNombre());
//        persona.setNombre("Alberto");
//        persona.setApellido("Chicote");


//      EJERCICIO

//         Scanner sc = new Scanner(System.in);
//         Persona persona = new Persona();
//         InputMissmatch errores= new InputMissmatch();
//
//         System.out.println("Introduce tu nombre: ");
//         persona.setNombre(sc.nextLine());
//
//         System.out.println("Hola "+persona.getNombre()+". Introduce tu apellido: ");
//         persona.setApellido(sc.nextLine());
//
//
//         int getedad= errores.InputMissmatch("Hola otra vez " +persona.getNombre()+" "+persona.getApellido()+". Introduce tu edad: ");
//         persona.setEdad(getedad);
//         persona.setNombre("Pepe");
//         System.out.println("Perfecto, ahora que sé tu edad "+persona.getEdad()+" te vas a llamar "+persona.getNombre()+" y te callas\n");

//        LISTAS
//        ArrayList lista = new ArrayList();
//        lista.add(1);
//        lista.add(2);
//        lista.add(3);
//        for (int i=0; i<lista.size();i++) {
//            System.out.println(lista.get(i));
//
//        }
//        ArrayList <Persona> personas = new ArrayList<Persona>();
//        personas.add(persona);
//        for(int i=0;i<personas.size();i++){
//            System.out.println(personas.get(0).toString());
//        }
//        EJERCICIO MYSCANNER
//        Persona persona = new Persona();
//        MyScanner sc = new MyScanner();
//
//        persona.setNombre(sc.SoloTexto("Introduce tu nombre: "));
//        persona.setApellido(sc.SoloTexto("Hola "+persona.getNombre()+". Introduce tu apellido: "));
//
//        int edad= sc.SoloNumero("Hola otra vez " +persona.getNombre()+" "+persona.getApellido()+". Introduce tu edad: ");
//        persona.setEdad(edad);
//        persona.setNombre("Pepe");
//        System.out.println("Perfecto, ahora que sé tu edad "+persona.getEdad()+" te vas a llamar "+persona.getNombre()+" y te callas\n");
//
//        Direccion direccion = new Direccion();
//        direccion.setCalle(sc.SoloTexto("Introduce tu calle: "));
//        direccion.setPortal(sc.SoloNumero("Ingrese su portal "));
//        direccion.setPiso(sc.SoloNumero("Introduce tu piso: "));
//        direccion.setLetra(sc.sololetra("Que letrita? "));
//        System.out.println("Ah que payaso, ahora sé que vives en "+direccion.getCalle()+" "+direccion.getPortal()+" piso "+direccion.getPiso()+"º "+direccion.getLetra());


    }
}