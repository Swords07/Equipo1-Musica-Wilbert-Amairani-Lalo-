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
    static final int MAX_CLIENTES = 10; // Máximo de clientes temporales
    
    static final int GUITARRA = 1, PIANO = 2, BATERIA = 3;
    static final int PRESENCIAL = 1, VIRTUAL = 2;
    static final int PRINCIPIANTE = 1, INTERMEDIO = 2;
    static final int INSCRIPCION = 1, RENOVACION = 2;

    static String nombreRegistrado = "";
    static int instrumentoRegistrado = 0;
    static int modalidadRegistrada = 0;
    static int nivelRegistrado = 0;
    static int tramiteRegistrado = 0;
    static int pagoRegistrado = 0;
    static boolean inscripcionRegistrada = false;

    // Variables para el reporte
    static int instrumento2Registrado = 0;
    static int modalidad2Registrada = 0;
    static int nivel2Registrado = 0;
    static int cursosRegistrados = 0;
    static double subtotalRegistrado = 0;
    static double descuentoRegistrado = 0;
    static double totalRegistrado = 0;
    
    static  int[] claves = new int[MAX_CLIENTES];
    static  String[] nombres = new String[MAX_CLIENTES];
    static  int[] ins1 = new int[MAX_CLIENTES];
    static  int[] mod1 = new int[MAX_CLIENTES];
    static  int[] nv1 = new int[MAX_CLIENTES];
    static  int[] ins2 = new int[MAX_CLIENTES];
    static  int[] mod2 = new int[MAX_CLIENTES];
    static  int[] nv2 = new int[MAX_CLIENTES];
    static  int[] trami = new int[MAX_CLIENTES];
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
        System.out.println("4. Leer registros del archivo");
        System.out.println("5. Salir");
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


    static int leerInstrumento(){
        System.out.println("Seleccione el curso:");
        System.out.println("1. Guitarra");
        System.out.println("2. Piano");
        System.out.println("3. Batería");
        int instrumento = 0;
        while (instrumento < 1 || instrumento > 3) {
            try {
                instrumento = sc.nextInt();
                if (instrumento < 1 || instrumento > 3) {
                    System.out.println("Opción inválida, intente de nuevo:");
                }
            } catch (InputMismatchException e) {
                System.out.println("Error: Ingrese un número entero.");
            }
            sc.nextLine();
        }
        return instrumento;
    } // Función para seleccionar el instrumento
            
    static int leerModalidad(){
        System.out.println("Seleccione la modalidad:");
        System.out.println("1. Presencial");
        System.out.println("2. Virtual");
        int modalidad = 0;
        while (modalidad < 1 || modalidad > 2) {
            try {
                modalidad = sc.nextInt();
                if (modalidad < 1 || modalidad > 2) {
                    System.out.println("Opción inválida, intente de nuevo:");
                }
            } catch (InputMismatchException e) {
                System.out.println("Error: Ingrese un número entero.");
            }
            sc.nextLine();
        }
        return modalidad;
    } // Función para seleccionar la modalidad

    static int leerNivel(){
        System.out.println("Seleccione el nivel del curso:");
        System.out.println("1. Principiante");
        System.out.println("2. Intermedio");
        int nivel = 0;
        while (nivel < 1 || nivel > 2) {
            try {
                nivel = sc.nextInt();
                if (nivel < 1 || nivel > 2) {
                    System.out.println("Opción inválida, intente de nuevo:");
                }
            } catch (InputMismatchException e) {
                System.out.println("Error: Ingrese un número entero.");
            }
            sc.nextLine();
        }
        return nivel;
    } // Función para seleccionar el nivel

    static int leerTramite(){
        System.out.println("Seleccione el trámite:");
        System.out.println("1. Inscripción");
        System.out.println("2. Renovación");
        int tramite = 0;
        while (tramite < 1 || tramite > 2) {
            try {
                tramite = sc.nextInt();
                if (tramite < 1 || tramite > 2) {
                    System.out.println("Opción inválida, intente de nuevo:");
                }
            } catch (InputMismatchException e) {
                System.out.println("Error: Ingrese un número entero.");
            }
            sc.nextLine();
        }
        return tramite;
    }// Función para seleccionar el trámite

    static int leerPago(){
        System.out.println("Tipo de pago:");
        System.out.println("1. Pago simple");
        System.out.println("2. 3 meses por adelantado");
        System.out.println("3. Pago anual");
        int opcionPago = 0;
        while (opcionPago < 1 || opcionPago > 3) {
            try {
                opcionPago = sc.nextInt();
                if (opcionPago < 1 || opcionPago > 3) {
                    System.out.println("Opción inválida, intente de nuevo:");
                }
            } catch (InputMismatchException e) {
                System.out.println("Error: Ingrese un número entero.");
            }
            sc.nextLine();
        }
        return opcionPago;
    }// Función para seleccionar el pago

    static int leerCursos() {
        int cursos = 0;
        while (cursos != 1 && cursos != 2) {
            try {
                cursos = sc.nextInt();
                if (cursos != 1 && cursos != 2) {
                    System.out.println("Opción inválida. Intente de nuevo (1 o 2):");
                }
            } catch (InputMismatchException e) {
                System.out.println("Error: Ingrese un número entero (1 o 2):");
            }
            sc.nextLine();
        }
        return cursos;
    }

    static String nombreInstrumento(int instrumento) {
        switch (instrumento) {
            case GUITARRA: return "Guitarra";
            case PIANO: return "Piano";
            case BATERIA: return "Batería";
            default: return "";
        }
    }

    static String nombreModalidad(int modalidad) {
        switch (modalidad) {
            case PRESENCIAL: return "Presencial";
            case VIRTUAL: return "Virtual";
            default: return "";
        }
    }

    static String nombreNivel(int nivel) {
        switch (nivel) {
            case PRINCIPIANTE: return "Principiante";
            case INTERMEDIO: return "Intermedio";
            default: return "";
        }
    }

    static String nombreTramite(int tramite) {
        switch (tramite) {
            case INSCRIPCION: return "Inscripción";
            case RENOVACION: return "Renovación";
            default: return "";
        }
    }

    static void registrarClientes(int clave, int inst1, int moda1, int nivel1, int inst2, int moda2, int nivel2, int tramm, int pago, double tot, double sub, double desc){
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

    static void limpiarInscripcionActual() {
        instrumentoRegistrado = 0;
        modalidadRegistrada = 0;
        nivelRegistrado = 0;
        tramiteRegistrado = 0;
        pagoRegistrado = 0;
        instrumento2Registrado = 0;
        modalidad2Registrada = 0;
        nivel2Registrado = 0;
        cursosRegistrados = 0;
        subtotalRegistrado = 0;
        descuentoRegistrado = 0;
        totalRegistrado = 0;
        inscripcionRegistrada = false;
    } // Función para limpiar los datos de la inscripción actual después de registrarla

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
    }

    static void mostrarClientesOrdenados(){
        if (contClientes == 0) {
            System.out.println("No hay clientes registrados.");
            return;
        }
        // Arreglo de índices
        int[] orden = new int[contClientes];
        for (int i = 0; i < contClientes; i++) {
            orden[i] = i;
        }

        // Ordenamiento por inserción
        for (int i = 1; i < contClientes; i++){
            int actual = orden[i];
            int j = i - 1;
            while (j >= 0 && nombres[orden[j]].compareToIgnoreCase(nombres[actual]) > 0) {
                orden[j + 1] = orden[j];
                j--;
            }
            orden[j + 1] = actual;
        }

        System.out.println("====== CLIENTES ORDENADOS POR NOMBRE (A-Z) ======");
        for (int i = 0; i < contClientes; i++) {
            int pos = orden[i];
        System.out.println("Clave: " + claves[pos] + "| Nombre: " + nombres[pos] + "| Trámite: " + nombreTramite(trami[pos]) + "| Total: $" + totalCliente[pos]);
        }
    } // Función para mostrar los clientes ordenados por nombre

    //modulo proceso principal
    static void procesarInscripcion(int instrumento, int modalidad,
    int nivel, int tramite, int opcionPago) {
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
    static double obtenerMensualidad(int instrumento, int modalidad, int nivel){
        boolean esVirtual = (modalidad == VIRTUAL);
        boolean esPrincipiante = (nivel == PRINCIPIANTE);

        switch (instrumento) {
            case GUITARRA:
                if (esVirtual) {
                    return esPrincipiante ? 500 : 650;
                }
                return 800;
            case BATERIA:
                if (esVirtual) {
                    return esPrincipiante ? 600 : 750;
                }
                return 1000;
            case PIANO:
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
    static double calcularDescuentoRenovacion(int tramite, double mensualidadTotal){
        if (tramite == RENOVACION) {
            return mensualidadTotal * DESC_RENOVACION;
        }
        return 0;
    }

    static double calcularTotal(double mensualidadTotal, int meses, int cursos, int tramite) {
        double subtotal = calcularSubtotal(mensualidadTotal, meses);
        double descuentoPago = calcularDescuentoPago(mensualidadTotal, meses, cursos);
        double descuentoRenov = calcularDescuentoRenovacion(tramite, mensualidadTotal);
        return subtotal - (descuentoPago + descuentoRenov);
    }

    // ===== CAPTURA: cantidad de cursos (para acordar con tu compañero) =====
    static void imprimirComprobante(int clave) {
        if (clave < 1 || clave > contClientes) {
            System.out.println("Clave inválida. No se puede imprimir el comprobante.");
            return;
        }
        int c = clave - 1;
        System.out.println("========== COMPROBANTE TEMPO CONT ==========");
        System.out.println("Cliente: " + nombres[c]);
        System.out.println("Trámite: " + nombreTramite(trami[c]));
        System.out.println("Curso 1: " + nombreInstrumento(ins1[c]) + " - " + nombreModalidad(mod1[c]) + " - " + nombreNivel(nv1[c]));
        if (cursosCliente[c] == 2) {
        System.out.println("Curso 2: " + nombreInstrumento(ins2[c]) + " - " + nombreModalidad(mod2[c]) + " - " + nombreNivel(nv2[c]));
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
        String instrumento = nombreInstrumento(Integer.parseInt(datos[1]));
        String modalidad = nombreModalidad(Integer.parseInt(datos[2]));
        String nivel = nombreNivel(Integer.parseInt(datos[3]));
        String tramite = nombreTramite(Integer.parseInt(datos[4]));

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
            System.out.println("Segundo instrumento: " + nombreInstrumento(Integer.parseInt(datos[7])));
            System.out.println("Segunda modalidad: " + nombreModalidad(Integer.parseInt(datos[8])));
            System.out.println("Segundo nivel: " + nombreNivel(Integer.parseInt(datos[9])));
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

    static void cargarRegistros() throws IOException {
    File archivo = new File("tempocont.txt");
    if (!archivo.exists()) {
        return;
    }

    BufferedReader br = new BufferedReader(
        new FileReader(archivo));
    String linea;
    contClientes = 0;
    while (contClientes < MAX_CLIENTES && (linea = br.readLine()) != null) {
        String[] datos = linea.split(",", -1);
        if (datos.length != 13) {
            continue;
        }
        int i = contClientes;
        try {
            nombres[i] = datos[0];
            ins1[i] = Integer.parseInt(datos[1]);
            mod1[i] = Integer.parseInt(datos[2]);
            nv1[i] = Integer.parseInt(datos[3]);
            trami[i] = Integer.parseInt(datos[4]);
            tipoPago[i] = Integer.parseInt(datos[5]);
            cursosCliente[i] = Integer.parseInt(datos[6]);
            ins2[i] = Integer.parseInt(datos[7]);
            mod2[i] = Integer.parseInt(datos[8]);
            nv2[i] = Integer.parseInt(datos[9]);
            subCliente[i] = Double.parseDouble(datos[10]);
            descCliente[i] = Double.parseDouble(datos[11]);
            totalCliente[i] = Double.parseDouble(datos[12]);
            claves[i] = i + 1;
            contClientes++;
        } catch (NumberFormatException e) {
            nombres[i] = null;
            System.out.println("Registro con formato incorrecto.");
        }
    }

    claveCliente = contClientes + 1;
    br.close();

}
	
    public static void main(String[] args) throws IOException {
        boolean banderaPrincipal = false;
        int cursos = 1;
        double mensualidadTotal = 0;
        double subtotal = 0;
        double descuentoTotal = 0;
        double total = 0;
        int opcion = 0;
        cargarRegistros(); 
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
                    System.out.println("3. Ver clientes ordenados por nombres");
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
                            limpiarInscripcionActual();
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
                                if (trami[pos] == 0){
                                    System.out.println("Cliente encontrado, pero no tiene ningún trámite registrado.");
                                    System.out.println("Nombre: " + nombres[pos]);
                                } else{
                                    System.out.println("Cliente encontrado:");
                                    System.out.println("Clave: " + claves[pos]);
                                    System.out.println("Nombre: " + nombres[pos]);
                                    System.out.println("Trámite: " + nombreTramite(trami[pos]));
                                    System.out.println("Total: $" + totalCliente[pos]);
                                }
                            } else {
                                System.out.println("Cliente no encontrado.");
                            }
                            break;
                        case 3:
                            mostrarClientesOrdenados();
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

                    System.out.println("¿Cuántos cursos va a tomar? (1 o 2)");
                    cursos = leerCursos();
                    int[] instCapturados = new int[2];
                    int[] modCapturados = new int[2];
                    int[] nivCapturados = new int[2];
                    mensualidadTotal = 0;

                    // For para capturar cada curso sin repetir instrumento, modalidad y nivel
                    for (int i = 1; i <= cursos; i++) {
                        if (cursos == 2) {
                            System.out.println("--- Datos del curso " + i + " ---");
                        }
                        instCapturados[i - 1] = leerInstrumento();
                        modCapturados[i - 1] = leerModalidad();
                        nivCapturados[i - 1] = leerNivel();
                        mensualidadTotal += obtenerMensualidad(instCapturados[i - 1], modCapturados[i - 1], nivCapturados[i - 1]);
                    }
                    int tramite = leerTramite(); // Variable para el comprobante
                    int opcionPago = leerPago(); // Variable para el comprobante

                    procesarInscripcion(instCapturados[0], modCapturados[0], nivCapturados[0], tramite, opcionPago);
                    instrumento2Registrado = instCapturados[1];
                    modalidad2Registrada = modCapturados[1];
                    nivel2Registrado = nivCapturados[1];
                    cursosRegistrados = cursos;
                    cursosCliente[contClientes] = cursosRegistrados;
                    
                    int meses = obtenerMeses(opcionPago);
                    subtotal = calcularSubtotal(mensualidadTotal, meses);
                    total = calcularTotal(mensualidadTotal, meses, cursos, tramite);
                    descuentoTotal = subtotal - total;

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

                    System.out.println("Desea guardar el registro en un archivo de texto? (s/n)");
                    String respuesta = sc.nextLine().trim().toLowerCase();
                    while (!respuesta.equals("s") && !respuesta.equals("n")) {
                        System.out.println("Respuesta inválida. Ingrese s ó n");
                        respuesta = sc.nextLine().trim().toLowerCase();
                    }
                    if (respuesta.equals("s")) {
                        guardarRegistros();
                    } else {
                        System.out.println("Registro no guardado en archivo");
                    }

                    /*System.out.println("");
                    System.out.println(instrumento);
                    System.out.println(modalidad);
                    System.out.println(nivel);                  //Confirmar que las variables para el comprobante sí se guardan (Debug)
                    System.out.println(tramite);
                    System.out.println(banderaPago); */
                    System.out.println("");
                    break;

                case 3: // SELECCIONAR OPCIÓN 3
                    if (contClientes == 0) {
                        System.out.println("No hay clientes registrados para imprimir comprobante");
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
                    sc.nextLine();
                    System.out.println("");
                    break;

                case 4:
                    leerRegistros();
                    System.out.println("");
                    break;

                case 5: // SELECCIONAR OPCIÓN 4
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