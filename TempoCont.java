import java.text.Normalizer;
import java.util.Scanner;
import java.util.regex.Pattern;
import java.util.regex.Matcher;
import java.util.InputMismatchException;
import java.io.PrintWriter;
import java.io.FileWriter;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.File;

class TempoCont {
    static Scanner sc = new Scanner(System.in);
    static final int MAX_CLIENTES = 3; // Máximo de clientes temporales
    static String nombreRegistrado = "";
    static String instrumentoRegistrado = "";
    static String modalidadRegistrada = "";
    static String nivelRegistrado = "";
    static String tramiteRegistrado = "";
    static int pagoRegistrado = 0;
    static boolean inscripcionRegistrada = false;
    //variables para el reporte
    static String instrumento2Registrado;
    static String modalidad2Registrada;
    static String nivel2Registrado;
    static int cursosRegistrados = 0;
    static double subtotalRegistrado = 0;
    static double descuentoRegistrado = 0;
    static double totalRegistrado = 0;
    static  int[] claves = new int[MAX_CLIENTES];
    static  String[] nombres = new String[MAX_CLIENTES];
    static  String[] ins1 = new String[MAX_CLIENTES];
    static  String[] mod1 = new String[MAX_CLIENTES];
    static  String[] nv1 = new String[MAX_CLIENTES];
    static  String[] ins2 = new String[MAX_CLIENTES];
    static  String[] mod2 = new String[MAX_CLIENTES];
    static  String[] nv2 = new String[MAX_CLIENTES];
    static  String[] trami = new String[MAX_CLIENTES];
    static  int[] tipoPago = new int[MAX_CLIENTES];
    static  double[] subCliente = new double[MAX_CLIENTES];
    static  double[] descCliente = new double[MAX_CLIENTES];
    static  double[] totalCliente = new double[MAX_CLIENTES];
    static int[] cursosCliente = new int[MAX_CLIENTES];
    static int contClientes = 0; // Contador de clientes temporales
    static int claveCliente = 1; // Clave inicial para clientes

    static void mostrarMenu(){
        System.out.println("========== TEMPO CONT ==========");
        System.out.println("Escriba el número de la opción que desee acceder. Vaya por orden, registre un cliente, solicite servicios e imprima comprobante.");
        System.out.println("1. Clientes");
        System.out.println("2. Ver servicios para tramitar");
        System.out.println("3. Imprimir comprobante");
        System.out.println("4. Guardar registro en archivo");
        System.out.println("5. Leer registros del archivo");
        System.out.println("6. Salir");
    } // Función que sólo muestra el menú

    static boolean soloLetras(String texto){
        Pattern patron = Pattern.compile("^[\\p{L}\\s]+$");
        Matcher matcher = patron.matcher(texto);
        return matcher.matches();
    } // Función que valida que el texto solo contenga letras

    static String registrarCliente(){
        String nombreCliente = sc.nextLine().trim();
        String nombreFormateado = nombreCliente.replaceAll("\\s+", " "); // Reemplaza múltiples espacios por uno solo
        //System.out.println("Nombre: " + nombreCliente); //Confirmar cómo llega el texto a la variable (Debug)
        int largoNombre = nombreFormateado.length();

        while(nombreFormateado.isEmpty() || largoNombre < 3 || !soloLetras(nombreFormateado)){
            if(nombreFormateado.isEmpty()){
                System.out.println("El campo NO puede estar vacío, intente de nuevo:");
            } else if(largoNombre < 3){
                System.out.println("El campo DEBE tener mínimo 3 letras, intente de nuevo:");
            } else if(!soloLetras(nombreFormateado)){
                System.out.println("El campo SOLO debe contener letras, acentos y espacios, intente de nuevo:");
            }
            nombreFormateado = sc.nextLine().trim();
            largoNombre = nombreFormateado.length();
        }
        return nombreFormateado;
    } // Función para registrar al cliente


    static String leerInstrumento(){
        System.out.println("Seleccione el curso:");
        System.out.println("1. Guitarra");
        System.out.println("2. Piano");
        System.out.println("3. Batería");
        String instrumento = "";
        while(instrumento == ""){
            int opcionInstrumento = sc.nextInt();
            switch (opcionInstrumento) {
            case 1:
                instrumento = "Guitarra";
                break;
            case 2:
                instrumento = "Piano";
                break;
            case 3:
                instrumento = "Batería";
                break;
            default:
                System.out.println("Opción inválida, intente de nuevo:");
            }
        }
        return instrumento;
    } // Función para seleccionar el instrumento

    static String leerModalidad(){
        System.out.println("Seleccione la modalidad:");
        System.out.println("1. Presencial");
        System.out.println("2. Virtual");
        String modalidad = "";
        while(modalidad == ""){
            int opcionModalidad = sc.nextInt();
            switch (opcionModalidad) {
                case 1:
                    modalidad = "Presencial";
                    break;
                case 2:
                    modalidad = "Virtual";
                    break;
                default:
                    System.out.println("Opción inválida, intente de nuevo:");
            }
        }
        return modalidad;
    } // Función para seleccionar la modalidad

    static String leerNivel(){
        System.out.println("Seleccione el nivel del curso:");
        System.out.println("1. Principiante");
        System.out.println("2. Intermedio");
        String nivel = ""; 
        while(nivel == ""){
            int opcionNivel = sc.nextInt();
            switch (opcionNivel) {
                case 1:
                    nivel = "Principiante";
                    break;
                case 2:
                    nivel = "Intermedio";
                    break;
                default:
                    System.out.println("Opción inválida, intente de nuevo:");
            }
        }
        return nivel;
    } // Función para seleccionar el nivel

    static String leerTramite(){
        System.out.println("Seleccione el trámite:");
        System.out.println("1. Inscripción");
        System.out.println("2. Renovación");
        String tramite = "";
        while(tramite == ""){
            int opcionTramite = sc.nextInt();
            switch (opcionTramite) {
                case 1:
                    tramite = "Inscripción";
                    break;
                case 2:
                    tramite = "Renovación";
                    break;
                default:
                    System.out.println("Opción inválida, intente de nuevo:");
            }
        }
        return tramite;
    } // Función para seleccionar el trámite

    static int leerPago(){
        System.out.println("Tipo de pago:");
        System.out.println("1. Pago simple");
        System.out.println("2. 3 meses por adelantado");
        System.out.println("3. Pago anual");
        int opcionPago = 0;
        while(opcionPago < 1 || opcionPago > 3){
            opcionPago = sc.nextInt();
            if(opcionPago < 1 || opcionPago > 3){
                System.out.println("Opción inválida, intente de nuevo:");
            }
        }
        return opcionPago;
    } // Función para seleccionar el pago

    static void registrarClientes(int clave, String inst1, String moda1, String nivel1, String inst2, String moda2, String nivel2, String tramm, int pago, double tot, double sub, double desc){
        claves[contClientes] = clave;
        ins1[contClientes] = inst1;
        mod1[contClientes] = moda1;
        nv1[contClientes] = nivel1;
        ins2[contClientes] = inst2;
        mod2[contClientes] = moda2;
        nv2[contClientes] = nivel2;
        trami[contClientes] = tramm;
        tipoPago[contClientes] = pago;
        totalCliente[contClientes] = tot;
        subCliente[contClientes] = sub;
        descCliente[contClientes] = desc;
        contClientes++;
    } // Función para registrar los datos del cliente en los arreglos paralelos

    static String quitarAcentos(String texto){
        String normalizado = Normalizer.normalize(texto, Normalizer.Form.NFD);
        return normalizado.replaceAll("\\p{M}", "");
    } // Función para quitar los acentos de cualquier texto que se le pase

    static int buscarPorNombre(String nombreABuscar) {
        String buscado = quitarAcentos(nombreABuscar.toLowerCase());
        for (int i = 0; i < nombres.length; i++) {
            if(nombres[i] == null){
                break;
            }
            String nombre = quitarAcentos(nombres[i].toLowerCase());
            //System.out.println("Comparando: " + nombre + " con " + buscado); // Verificar el texto ya convertido de ambas cadenas (Debug)
            if (nombre.contains(buscado)) {
                return i;
            }
        }
        return -1;
    } // Función para buscar un cliente por nombre

    //modulo proceso principal
    static void procesarInscripcion(String instrumento, String modalidad,
    String nivel, String tramite, int opcionPago) {
        instrumentoRegistrado = instrumento;
        modalidadRegistrada = modalidad;
        nivelRegistrado = nivel;
        tramiteRegistrado = tramite;
        pagoRegistrado = opcionPago;
        inscripcionRegistrada = true;
    }

     // ----- cálculo: constantes -----
    static final double CUOTA_SEMESTRAL = 800;
    static final double DESC_TRES_MESES = 0.15;
    static final double DESC_DOS_CURSOS = 0.20;
    static final double DESC_RENOVACION = 0.20;
    static final double DESC_ANUAL = 0.25;
        // ---- FUNCIONES DE CÁLCULO ----

    // ¿Cuánto cuesta un mes de este curso?
    static double obtenerMensualidad(String instrumento, String modalidad, String nivel){
        boolean esVirtual = modalidad.equals("Virtual");
        boolean esPrincipiante = nivel.equals("Principiante");

        switch (instrumento) {
            case "Guitarra":
                if (esVirtual) {
                    return esPrincipiante ? 500 : 650;
                }
                return 800;
            case "Batería":
                if (esVirtual) {
                    return esPrincipiante ? 600 : 750;
                }
                return 1000;
            case "Piano":
                if (esVirtual) {
                    return esPrincipiante ? 450 : 600;
                }
                return 700;
            default:
                return 0; // instrumento no válido
        }
    }

    // ¿Cuántos meses se pagan según la opción de pago (1, 2 o 3)?
    static int obtenerMeses(int opcionPago){
        switch (opcionPago) {
            case 1:  return 1;   // pago simple
            case 2:  return 3;   // 3 meses por adelantado
            case 3:  return 12;  // pago anual
            default: return 0;   // opción no válida
        }
    }

    // ¿Cuánto es todo sin descuentos? (mensualidades + cuota semestral)
    static double calcularSubtotal(double mensualidadTotal, int meses){
        return mensualidadTotal * meses + CUOTA_SEMESTRAL;
    }

    // ¿Cuánto dinero se descuenta por 3 meses adelantados y/o 2 cursos?
    static double calcularDescuentoPago(double mensualidadTotal, int meses, int cursos){
        double baseMensualidades = mensualidadTotal * meses;
        double porcentaje = 0;

        if (meses == 3) {
            porcentaje += DESC_TRES_MESES;
        }
        if (meses == 12) {
        porcentaje += DESC_ANUAL;
        }
        if (cursos == 2) {
            porcentaje += DESC_DOS_CURSOS;
        }
        return baseMensualidades * porcentaje;
    }

    // ¿Cuánto se descuenta si renueva? (20% de la mensualidad de ese mes)
    static double calcularDescuentoRenovacion(String tramite, double mensualidadTotal){
        if (tramite.equals("Renovación")) {
            return mensualidadTotal * DESC_RENOVACION;
        }
        return 0;
    }

    // ¿Cuánto se descuenta en total? (suma de ambos descuentos)
    static double calcularDescuentoTotal(double descuentoPago, double descuentoRenov){
        return descuentoPago + descuentoRenov;
    }

    // ¿Cuánto paga al final?
    static double calcularTotal(double subtotal, double descuentoTotal){
        return subtotal - descuentoTotal;
    }

    // ===== CAPTURA: cantidad de cursos (para acordar con tu compañero) =====
    static int leerCursos(){
        int cursos = 0;
        // Usamos un ciclo 'for' para dar un límite de intentos (hasta 5 oportunidades)
        for (int intento = 1; intento <= 5; intento++) {
            cursos = sc.nextInt();
            if(cursos == 1 || cursos == 2){
                return cursos; // Si es válido, lo retorna y sale de inmediato
            } else {
                System.out.println("Opción inválida. Intente de nuevo (1 o 2):");
            }
        }
        System.out.println("Demasiados intentos fallidos. Se asignará 1 curso por defecto.");
        return 1; 
    }
    static void imprimirComprobante(int clave) {
        if (clave < 1 || clave > contClientes) {
            System.out.println("Clave inválida. No se puede imprimir el comprobante.");
            return;
        }
        System.out.println("========== COMPROBANTE TEMPO CONT ==========");
        System.out.println("Cliente: " + nombres[clave - 1]);
        System.out.println("Trámite: " + trami[clave - 1]);
        System.out.println("Curso 1: " + ins1[clave - 1] + " - " + mod1[clave - 1] + " - " + nv1[clave - 1]);    
        if (cursosCliente[clave - 1] == 2) {
            System.out.println("Curso 2: " + ins2[clave - 1] + " - " + mod2[clave - 1] + " - " + nv2[clave - 1]);       
        }
        System.out.println("Cantidad: " + cursosCliente[clave - 1] + " curso(s)");
        System.out.print("Tipo de pago: ");
        if (tipoPago[clave - 1] == 1) {
            System.out.println("Pago simple");
        } else if (tipoPago[clave - 1] == 2) {
            System.out.println("3 meses por adelantado");
        } else if (tipoPago[clave - 1] == 3) {
            System.out.println("Pago anual");
        }
        System.out.println("--------------------------------------------");
        System.out.println("Subtotal: $" + subCliente[clave - 1]);
        System.out.println("Descuento: -$" + descCliente[clave - 1]);
        System.out.println("Total: $" + totalCliente[clave - 1]);
        System.out.println("============================================");
    }

    static void guardarRegistros() throws IOException {

    if (inscripcionRegistrada == false || nombreRegistrado.isEmpty()) {
        System.out.println("No hay registros para guardar.");
        return;
    }

    PrintWriter pw = new PrintWriter(
        new FileWriter("tempocont.txt", true));

    pw.println(nombreRegistrado + "," +
               instrumentoRegistrado + "," +
               modalidadRegistrada + "," +
               nivelRegistrado + "," +
               tramiteRegistrado + "," +
               pagoRegistrado + "," +
               cursosRegistrados + "," +
               instrumento2Registrado + "," +
               modalidad2Registrada + "," +
               nivel2Registrado + "," +
               subtotalRegistrado + "," +
               descuentoRegistrado + "," +
               totalRegistrado);

    pw.close();

    System.out.println("Registro guardado correctamente");
}

static void leerRegistros() throws IOException {

    File archivo = new File("tempocont.txt");

    if (!archivo.exists()) {
        System.out.println("No existen registros guardados");
        return;
    }

    BufferedReader br = new BufferedReader(
        new FileReader("tempocont.txt"));

    String linea;

    while ((linea = br.readLine()) != null) {

        String[] datos = linea.split(",");
        if (datos.length != 13) {
            System.out.println("Registro con formato incorrecto");
            continue;
        }
        //agrego temporalmente para corregir error
        //System.out.println("Linea leida: " + linea);
        //System.out.println("Cantidad de datos: " + datos.length);

        String nombre = datos[0];
        String instrumento = datos[1];
        String modalidad = datos[2];
        String nivel = datos[3];
        String tramite = datos[4];

        int pago = Integer.parseInt(datos[5]);
        int cursos = Integer.parseInt(datos[6]);

        double subtotal = Double.parseDouble(datos[10]);
        double descuento = Double.parseDouble(datos[11]);
        double total = Double.parseDouble(datos[12]);

        System.out.println("====== REGISTRO TEMPO CONT ======");
        System.out.println("Cliente: " + nombre);
        System.out.println("Instrumento: " + instrumento);
        System.out.println("Modalidad: " + modalidad);
        System.out.println("Nivel: " + nivel);
        System.out.println("Trámite: " + tramite);
        System.out.println("Cantidad de cursos: " + cursos);

        if (cursos == 2) {
            System.out.println("Segundo instrumento: " + datos[7]);
            System.out.println("Segunda modalidad: " + datos[8]);
            System.out.println("Segundo nivel: " + datos[9]);
        }

        if (pago == 1) {
            System.out.println("Pago: Simple");
        } else if (pago == 2) {
            System.out.println("Pago: 3 meses por adelantado");
        } else if (pago == 3) {
            System.out.println("Pago: Anual");
        }

        System.out.println("Subtotal: $" + subtotal);
        System.out.println("Descuento: $" + descuento);
        System.out.println("Total: $" + total);
        System.out.println("================================");
    }

    br.close();
}
	
    public static void main(String[] args) throws IOException {
        boolean banderaPrincipal = false;
                // cálculo
        int cursos = 1;
        double mensualidadTotal = 0;
        double subtotal = 0;
        double descuentoPago = 0;
        double descuentoRenov = 0;
        double descuentoTotal = 0;
        double total = 0;
        int opcion = 0;
        do{
            mostrarMenu();
            try{
                opcion = sc.nextInt();
            } catch (InputMismatchException e){
                System.out.println("Error: Ingrese un número entero.");
            }
            sc.nextLine();
            
            switch(opcion){
                case 1: // SELECCIONAR OPCIÓN 1
                    System.out.println("====== MENÚ CLIENTES ======");
                    System.out.println("1. Registrar cliente");
                    System.out.println("2. Buscar clientes");
                    int subOp = 0;
                    try{
                        subOp = sc.nextInt();
                    } catch (InputMismatchException e){
                        System.out.println("Error: Ingrese un número entero.");
                    }
                    sc.nextLine();
                    switch(subOp){
                        case 1:
                            if(contClientes >= MAX_CLIENTES){
                                System.out.println("Se ha alcanzado el límite de clientes registrados ("+MAX_CLIENTES+"). No se puede registrar más clientes.");
                                break;
                            }
                            System.out.println("====== REGISTRAR CLIENTE ======");
                            if(nombres[contClientes] != null){
                                System.out.println("ATENCIÓN: YA TIENE UN NOMBRE REGISTRADO SIN NINGÚN TRÁMITE REGISTRADO, SE REEMPLAZARÁ EL NOMBRE POR EL QUE INGRESE.");
                                System.out.println("NOMBRE REGISTRADO: " + nombreRegistrado);
                            }
                            System.out.println("Ingrese su nombre (Mínimo 3 letras):");
                            String nombreCliente = registrarCliente();
                            nombreRegistrado = nombreCliente;
                            nombres[contClientes] = nombreRegistrado; // Registrar de una vez el nombre del cliente en el arreglo paralelo
                            System.out.println("Éxito!");
                            //System.out.println(nombreCliente); Confirmar que se guarda el texto en la variable (Debug)
                            break;
                        case 2:
                            String nombreABuscar = "";
                            System.out.println("====== BUSCAR CLIENTE ======");
                            System.out.println("Ingrese el nombre del cliente a buscar (no se toma en cuenta las mayúsculas ni acentos):");
                            nombreABuscar = sc.nextLine().trim();
                            int pos = buscarPorNombre(nombreABuscar);
                            if(pos != -1){
                                if (trami[pos] == null){
                                    System.out.println("Cliente encontrado, pero no tiene ningún trámite registrado.");
                                    System.out.println("Nombre: " + nombres[pos]);
                                } else{
                                    System.out.println("Cliente encontrado:");
                                    System.out.println("Clave: " + claves[pos]);
                                    System.out.println("Nombre: " + nombres[pos]);
                                    System.out.println("Trámite: " + trami[pos]);
                                    System.out.println("Total: $" + totalCliente[pos]);
                                }
                            } else {
                                System.out.println("Cliente no encontrado.");
                            }
                            break;
                        default:
                            System.out.println("Opción no válida");
                            System.out.println("");
                    }
                    System.out.println("");
                    break;

                case 2: // SELECCIONAR OPCIÓN 2
                    if(contClientes >= MAX_CLIENTES){
                        System.out.println("Se ha alcanzado el límite de clientes registrados ("+MAX_CLIENTES+"). No se puede registrar más clientes.");
                        System.out.println("");
                        break;
                    }
                    if(nombres[contClientes] == null){
                        System.out.println("Registre primero un cliente antes de solicitar servicios.");
                        System.out.println("");
                        break;
                    }
                    System.out.println("====== SERVICIOS DISPONIBLES ======");
                    System.out.println("Cursos: Guitarra, Piano y Batería");
                    System.out.println("Niveles de los cursos: Principiante e Intermedio");
                    System.out.println("Modalidades: Presencial y Virtual");
                    System.out.println("Tipos de trámites: Inscripción y Renovación");
                    System.out.println("Tipos de pagos: Pago simple, 3 meses de adelantado o pago anual");
                    System.out.println("");
                    
                    String instrumento = leerInstrumento(); // Variable para el comprobante
                    
                    String modalidad = leerModalidad(); // Variable para el comprobante

                    String nivel = leerNivel(); // Variable para el comprobante

                    String tramite = leerTramite(); // Variable para el comprobante

                    //calculo//
                    System.out.println("¿Cuántos cursos va a tomar? (1 o 2)");
                    cursos = leerCursos();

                    mensualidadTotal = obtenerMensualidad(instrumento, modalidad, nivel);

                    instrumento2Registrado = null;
                    modalidad2Registrada = null;
                    nivel2Registrado = null;
                    if (cursos == 2) {
                        System.out.println("--- Datos del segundo curso ---");
                        System.out.println("");
                        String instrumento2 = leerInstrumento();

                        String modalidad2 = leerModalidad();

                        String nivel2 = leerNivel();

                        mensualidadTotal += obtenerMensualidad(instrumento2, modalidad2, nivel2);
                        instrumento2Registrado = instrumento2;
                        modalidad2Registrada = modalidad2;
                        nivel2Registrado = nivel2;
                    }
                    cursosRegistrados = cursos;
                    cursosCliente[contClientes] = cursosRegistrados; // Guardar la cantidad de cursos en el arreglo paralelo

                    int opcionPago = leerPago(); // Variable para el comprobante
                    
                    procesarInscripcion(instrumento, modalidad, nivel, tramite, opcionPago);
                    
                    int meses = obtenerMeses(opcionPago);
                    subtotal = calcularSubtotal(mensualidadTotal, meses);
                    descuentoPago = calcularDescuentoPago(mensualidadTotal, meses, cursos);
                    descuentoRenov = calcularDescuentoRenovacion(tramite, mensualidadTotal);
                    descuentoTotal = calcularDescuentoTotal(descuentoPago, descuentoRenov);
                    total = calcularTotal(subtotal, descuentoTotal);
                    subtotalRegistrado = subtotal;
                    descuentoRegistrado = descuentoTotal;
                    totalRegistrado = total;

                    // Aquí se llama la función para guardar los datos del cliente en los arreglos
                    // int clave, String inst1, String moda1, String nivel1, String inst2, String moda2, String nivel2, String tramm, int pago, double tot
                    registrarClientes(claveCliente, instrumentoRegistrado, modalidadRegistrada, nivelRegistrado, instrumento2Registrado, modalidad2Registrada, nivel2Registrado, tramiteRegistrado, pagoRegistrado, totalRegistrado, subtotalRegistrado, descuentoRegistrado);
                    claveCliente++;

                    //temporal//

                    //System.out.println("Mensualidad total: " + mensualidadTotal);
                    System.out.println("Subtotal: " + subtotal);
                    System.out.println("Descuento: " + descuentoTotal);             //prueba//
                    System.out.println("Total: " + total);//
 
                    /*System.out.println("");
                    System.out.println(instrumento);
                    System.out.println(modalidad);
                    System.out.println(nivel);                  //Confirmar que las variables para el comprobante sí se guardan (Debug)
                    System.out.println(tramite);
                    System.out.println(banderaPago); */
                    System.out.println("");
                    break;

                case 3: // SELECCIONAR OPCIÓN 3
                    if (nombreRegistrado.length() < 3) {
                        System.out.println("Falta registrar al cliente (opción 1).");
                        break;
                    }
                    if (!inscripcionRegistrada) {
                        System.out.println("Falta tramitar un servicio (opción 2).");
                        break;
                    }
                    System.out.println("====== COMPROBANTE ======");
                    System.out.println("Seleccione la clave del cliente para imprimir su comprobante:");
                    for(int i = 0; i < contClientes; i++){
                        System.out.println("Clave: " + claves[i] + ", Nombre: " + nombres[i]);
                    }
                    try{
                        int op = sc.nextInt();
                        imprimirComprobante(op);
                    } catch (InputMismatchException e){
                        System.out.println("Error: Ingrese un número entero.");
                    }
                    System.out.println("");
                    break;

                case 4:
                    guardarRegistros();
                    System.out.println("");
                    break;

                case 5:
                    leerRegistros();
                    System.out.println("");
                    break;

                case 6: // SELECCIONAR OPCIÓN 4
                    System.out.println("Hasta luego! Gracias por usar Tempo Cont.");
                    System.out.println("");
                    banderaPrincipal = true;
                    break;

                // case 5: // SOLO PARA CHECAR LOS ARREGLOS PARALELOS
                //     for(int i = 0; i < contClientes; i++){
                //         // Imprime todos los datos de cada cliente ya registrado, si sólo tomó un curso aparecen tres nulls
                //         System.out.println(claves[i]+"-"+nombres[i]+"-"+tipoPago[i]+"-"+trami[i]+"-"+ins1[i]+"-"+mod1[i]+"-"+nv1[i]+"-"+ins2[i]+"-"+mod2[i]+"-"+nv2[i]+"-"+totalCliente[i]+"-");
                //     }
                //     break;
                default:
                    System.out.println("Opción no válida");
                    System.out.println("");
            }
        } while(banderaPrincipal == false);


	}// Final del main

}// Final de la clase/programa
