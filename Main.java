import java.util.Scanner;

import java.util.List;
import java.util.ArrayList;
import entorno.*;
import objetos.Item;
import objetos.ItemTipo;
import player.Jugador;

public class Main {
    public static void main(String[] args) throws Exception {
        int jugar;
        Scanner scanner = new Scanner(System.in);
        limpiarPantalla();
        jugar = menuInicio(scanner);

        while (jugar == 1) {

            Zonas zonas = new Zonas();
            Jugador jugador = new Jugador(zonas);

            jugador.crearRobotExcabador();

            boolean jugando = true;
            while (jugando) {
                limpiarPantalla();

                if (jugador.victoria()) {
                    imprimirVictoria(scanner);
                    jugando = false;
                    break;
                }

                if (jugador.getTanqueOxigeno().getOxigenoRestante() <= 0) {
                    //gestionarMuerte(scanner, jugador);
                    //jugador.mensajes = "Te haz quedado sin Oxígeno. Haz perdido tu inventario.";
                }
                if (jugador.getAccionNaveEstrellada() > 1) {
                    //gestionarMuerte(scanner, jugador);
                    //jugador.mensajes = "Haz sucumbido a las altas temperaturas de la Nave Estrellada. Haz perdido tu inventario.";
                }
                jugador.verEstadoJugador();
                if (jugador.mensajes.length() != 0) {
                    System.out.println(jugador.mensajes);
                    System.out.println("");
                    jugador.mensajes = "";
                }
                gestorDecision(scanner, jugador);

            }

            jugar = menuInicio(scanner);
        }
        scanner.close(); 
    }

    /*
     * Gestiona el menú de inicio del juego, para iniciar una partida o para terminar el programa
     * @param Parametro: Scanner.
     * @return int
     */
    public static int menuInicio(Scanner scanner) {
        int jugar = 0;
        int vecesIntentadas = 0;

        do {
            System.out.println("Selecciona que deseas hacer [1] Jugar   [2] Salir");
            System.out.println("");
            if (vecesIntentadas > 0) {
                System.out.println("Selección inválida");
            }
            System.out.print("-> ");
            jugar = scanner.nextInt();
            vecesIntentadas++;
        } while (jugar != 1 && jugar != 2);
        
        return jugar;
    }

    /*
     * Se encarga de imprimir el HUD y gestionar las decisiones que tome el jugador dentro de la nave o nadando.
     * @param Parametros: Scanner, Jugador.
     * @return void
     */
    public static void gestorDecision(Scanner scanner, Jugador jugador) {
        int decision = 1;
        int vecesIntentadas = 0;

        if (jugador.enNaveExploradora()) {
            if (jugador.RobotExcavador()) {
                do {
                    if (decision != 1 && decision != 2 && decision != 3 && decision != 4 && decision != 5) {
                        limpiarPantalla();
                        jugador.verEstadoJugador();
                    }
                    System.out.println("[1] Cambiar de profundidad");
                    System.out.println("[2] Gestionar inventario");
                    System.out.println("[3] Crear objetos");
                    System.out.println("[4] Salir de la Nave");
                    System.out.println("[5] Manejar Robot Excavador");
                    if (vecesIntentadas > 0) {
                        System.out.println("Selección inválida");
                    }
                    System.out.print("\n-> ");
                    decision = scanner.nextInt();
                    vecesIntentadas++;
                } while (decision != 1 && decision != 2 && decision != 3 && decision != 4 && decision != 5);
            }
            else {
                do {
                    if (decision != 1 && decision != 2 && decision != 3 && decision != 4) {
                        limpiarPantalla();
                        jugador.verEstadoJugador();
                    }
                    System.out.println("[1] Cambiar de profundidad");
                    System.out.println("[2] Gestionar inventario");
                    System.out.println("[3] Crear objetos");
                    System.out.println("[4] Salir de la Nave");
                    if (vecesIntentadas > 0) {
                        System.out.println("Selección inválida");
                    }
                    System.out.print("\n-> ");
                    decision = scanner.nextInt();
                    vecesIntentadas++;
                } while (decision != 1 && decision != 2 && decision != 3 && decision != 4);
            }

            if (decision == 1) {
                gestionarCambioProfundidadNave(scanner, jugador);
            }
            if (decision == 2) {
                gestorInventario(scanner, jugador);
            }
            if (decision == 3) {
                gestionarCrearObjetos(scanner, jugador);
            }
            if (decision == 4) {
                jugador.salirNave();
                if (!(jugador.puedeAcceder(jugador.getProfundidadActual()))) {
                    gestionarMuerte(scanner, jugador);
                    jugador.mensajes = "No soportaste la presión y las altas temperaturas de la Zona Volcanica. Haz perdido tu inventario.";
                    return;
                }
                if (jugador.getZonaActual().nombre == "Nave Estrellada" && !jugador.trajeTermico()) {
                    jugador.mensajes = "Haz salido de la Nave. Las altas temperaturas solo te permiten realizar una acción.";
                    return;
                }
                if (jugador.getZonaActual().nombre == "Zona Volcanica" && Math.random() <= 0.2) {
                    gestionarMuerte(scanner, jugador);
                    jugador.mensajes = "Al intenar salir de la Nave en la Zona Volcánica haz perdido la conciencia. Haz perdido tu inventario.";
                    return;
                }
                jugador.mensajes = "Haz salido de la Nave";
            }
            if (decision == 5) {
                if (jugador.getRobotExcavador().funcionando()) {
                    manejarRobotExcavador(scanner, jugador);
                }
                else {
                    jugador.mensajes = "El Robot Excavador está averiado, debes repararlo para usarlo.";
                }
            }
        }

        else {
            do {
                if (decision != 1 && decision != 2 && decision != 3 && decision != 4) {
                    limpiarPantalla();
                    jugador.verEstadoJugador();
                }
                System.out.println("[1] Cambiar de profundidad (Nadando)");
                System.out.println("[2] Recolectar Recursos");
                System.out.println("[3] Explorar");
                System.out.println("[4] Volver a la Nave");
                if (vecesIntentadas > 0) {
                    System.out.println("Selección inválida");
                }
                System.out.print("\n-> ");
                decision = scanner.nextInt();
                vecesIntentadas++;
            } while (decision != 1 && decision != 2 && decision != 3 && decision != 4);

            if (decision == 1) {
                gestionarCambioProfundidadJugador(scanner, jugador);
            }
            if (decision == 2) {
                gestionarRecolectarRecursos(scanner, jugador);
                if (jugador.getZonaActual().nombre == "Nave Estrellada" && !jugador.trajeTermico()) {
                    jugador.realizarAccionNaveEstrellada();
                }
            }
            if (decision == 3) {
                if (jugador.getZonaActual().nombre == "Zona Volcanica" && Math.random() <= 0.2) {
                    jugador.mensajes = "Haz perdido la conciencia. Haz perdido el inventario";
                    gestionarMuerte(scanner, jugador);
                    return;
                }
                
                jugador.getZonaActual().explorar(jugador);
                if (jugador.getZonaActual().nombre == "Nave Estrellada" && !jugador.trajeTermico()) {
                    jugador.realizarAccionNaveEstrellada();
                }
            }
            if (decision == 4) {
                jugador.entrarNave();
                jugador.getTanqueOxigeno().recargarCompleto();
                jugador.setProfundidadActual(jugador.getNave().getProfundidadActual());
                jugador.getZonaActual().entrar(jugador);
                jugador.reiniciarAccionNaveEstrellada();
                jugador.mensajes = "Haz entrado a la Nave. Se ha recargado el Tanque de Oxígeno";
            }
        }
    }

    /*
     * Se encarga de modificar la profundidad de la nave, cambiarlo de zona si es necesario y verificar que efectivamente pueda ingresar a la profundidad indicada.
     * @param Parametros: Scanner, Jugador.
     * @return void
     */
    public static void gestionarCambioProfundidadNave(Scanner scanner, Jugador jugador) {
        int nuevaProfundidad = 0;

        do {
            if (!jugador.getNave().puedeAcceder(nuevaProfundidad)) {
                limpiarPantalla();
                jugador.verEstadoJugador();
                System.out.println("La Nave no puede ingresar a esa profundidad, te hace falta el MODULO DE PROFUNDIDAD.");
            }

            do {
                if (jugador.getNave().puedeAcceder(nuevaProfundidad)) {
                    limpiarPantalla();
                    jugador.verEstadoJugador();
                }
                if (!(nuevaProfundidad >= 0 && nuevaProfundidad <= 1500)) {
                    limpiarPantalla();
                    jugador.verEstadoJugador();
                    System.out.println("Selección fuera de rango!");
                }
                System.out.print("Indica la profundidad: ");
                nuevaProfundidad = scanner.nextInt();
            } while(!(nuevaProfundidad >= 0 && nuevaProfundidad <= 1500));

        } while (!jugador.getNave().puedeAcceder(nuevaProfundidad));

        jugador.setProfundidadActual(nuevaProfundidad);
        jugador.getNave().setProfundidadActual(nuevaProfundidad);
        jugador.getZonaActual().entrar(jugador);
        jugador.mensajes = "La Nave se a desplazado a la profundidad de " + nuevaProfundidad + "m y se ha anclado.";
    }

    /*
     * Se encarga de modificar la profundidad del jugador, cambiarlo de zona si es necesario y verificar que efectivamente pueda ingresar a la profundidad indicada.
     * @param Parametros: Scanner, Jugador.
     * @return void
     */
    public static void gestionarCambioProfundidadJugador(Scanner scanner, Jugador jugador) {
        int anteriorProfundidad = jugador.getProfundidadActual();
        int nuevaProfundidad = 0;
        int vecesNegadoAcceso = 0;
        Zona zonaInicio;
        Zona zonaDestino;

        do {
            if (vecesNegadoAcceso > 0) {
                limpiarPantalla();
                jugador.verEstadoJugador();
                System.out.println("No puedes ingresar a esta profundidad sin el TRAJE TÉRMICO y la MEJORA DE TANQUE.");
            }

            do {
                if (vecesNegadoAcceso == 0) {
                    limpiarPantalla();
                    jugador.verEstadoJugador();
                }
                if (!(nuevaProfundidad >= 0 && nuevaProfundidad <= 1500)) {
                    System.out.println("Selección fuera de rango!");
                }
                System.out.print("Indica la profundidad: ");
                nuevaProfundidad = scanner.nextInt();
            } while(!(nuevaProfundidad >= 0 && nuevaProfundidad <= 1500));

            vecesNegadoAcceso++;

        } while (!jugador.puedeAcceder(nuevaProfundidad));

        int desplazamiento = nuevaProfundidad - anteriorProfundidad;
        if (desplazamiento < 0) {
            desplazamiento *= -1;
        }
        int gastoOxigeno = jugador.getZonaActual().Cmover(jugador, desplazamiento);
        zonaInicio = jugador.getZonaActual();
        jugador.setProfundidadActual(nuevaProfundidad);
        jugador.getZonaActual().entrar(jugador);
        zonaDestino = jugador.getZonaActual();

        if (jugador.getZonaActual().nombre != "Nave Estrellada") {
            jugador.reiniciarAccionNaveEstrellada();
        }
        if (zonaInicio.nombre != "Zona Volcanica" && zonaDestino.nombre == "Zona Volcanica" && Math.random() <= 0.2) {
            gestionarMuerte(scanner, jugador);
            jugador.mensajes = "Al intenar entrar nadando a la Zona Volcanica haz perdido la conciencia. Haz perdido el inventario";
            return;
        }

        jugador.getTanqueOxigeno().consumirO2(gastoOxigeno);
        jugador.mensajes = "Haz nadado hasta la profundidad de " + nuevaProfundidad + "m. Haz consumido " + gastoOxigeno + " segundos de Oxígeno.";

        if (jugador.getZonaActual().nombre == "Nave Estrellada" && !jugador.trajeTermico()) {
            jugador.mensajes = "Haz nadado hasta la profundidad de " + nuevaProfundidad + "m. Haz consumido " + gastoOxigeno + " segundos de Oxígeno. Las altas temperaturas solo te permiten realizar una acción.";
        }
    }


    /*
     * Se encarga de imprimir los recursos disponibles en la zona actual del jugador, permite al jugador escoger uno, se agrega a su inventario y se realiza el descuento de oxigeno correspondiente.
     * @param Parametros: Scanner, Jugador.
     * @return void
     */
    public static void gestionarRecolectarRecursos(Scanner scanner, Jugador jugador) {
        limpiarPantalla();
        jugador.verEstadoJugador();

        System.out.println("Recursos disponibles:");
        int i = 1;
        for (ItemTipo recurso : jugador.getZonaActual().getRecursos()) {
            System.out.println("[" + i + "] " + recurso);
            i++;
        }
        System.out.println("");

        int index = -1;
        int vecesIntentadas = 0;

        do {
            if (vecesIntentadas > 0) {
                limpiarPantalla();
                jugador.verEstadoJugador();

                System.out.println("Recursos disponibles:");
                int j = 1;
                for (ItemTipo recurso : jugador.getZonaActual().getRecursos()) {
                    System.out.println("[" + j + "] " + recurso);
                    j++;
                }

                System.out.println("Indice de recurso no válido, intenta de nuevo");
            }
            System.out.print("¿Qué recurso deseas extraer?: ");
            index = scanner.nextInt();
            vecesIntentadas++;
        } while (!(index > 0 && index < i));

        int n = jugador.getZonaActual().unidadesObtenidas(jugador.getProfundidadActual());

        i = 0;
        for (ItemTipo recurso : jugador.getZonaActual().getRecursos()) {
            if (i == index - 1) {
                jugador.agregarItemInventario(recurso, n);
                if (jugador.getZonaActual().nombre != "Nave Estrellada") {
                    if (jugador.getZonaActual().nombre == "Zona Volcanica" && Math.random() <= 0.2) {
                        jugador.mensajes = "Haz perdido la conciencia. Haz perdido el inventario";
                        gestionarMuerte(scanner, jugador);
                        return;
                    }
                    int gastoOxigeno;
                    gastoOxigeno = jugador.getZonaActual().Crecolectar(jugador);
                    jugador.getTanqueOxigeno().consumirO2(gastoOxigeno);
                    jugador.mensajes = "Haz recolectado " + n + " unidades de " + recurso + ". Y haz consumido " + gastoOxigeno + " segundos de Oxígeno.";
                    break;
                }
                jugador.mensajes = "Haz recolectado " + n + " unidades de " + recurso + ".";
                break;
            }
            i++;
        }
    }

    /*
     * Se encarga de permitir que el jugador pueda vaciar su inventario en la bodega de la nave y viseversa y pueda elegir.
     * @param Parametros: Scanner, Jugador.
     * @return void
     */
    public static void gestorInventario(Scanner scanner, Jugador jugador) {
        limpiarPantalla();
        jugador.verEstadoJugador();

        int eleccion = 1;
        
        do {
            if (eleccion != 1 && eleccion != 2) {
                limpiarPantalla();
                jugador.verEstadoJugador();
            }
            System.out.println("[1] Vaciar inventario en bodega");
            System.out.println("[2] Vaciar bodega en inventario");
            System.out.println("");
            if (eleccion != 1 && eleccion != 2) {
                System.out.println("Selección inválida");
            }
            System.out.print("-> ");
            eleccion = scanner.nextInt();
        } while (eleccion != 1 && eleccion != 2);

        if (eleccion == 1) {
            jugador.transferirInventario();
        }
        if (eleccion == 2) {
            jugador.getNave().transferirObjetos(jugador);;
        }
    }

    /*
     * Se encarga de imprimir los objetos que se pueden craear, permitiendo que el jugador escoga la opción que desee, la función verifica que se cuenten con los recursos o si es un objeto único, que no se pueda crear de nuevo. Realiza los cambios si se crea algo y se descuentan los items del inventario.
     * @param Parametros: Scanner, Jugador.
     * @return void
     */
    public static void gestionarCrearObjetos(Scanner scanner, Jugador jugador) {
        int decision = 1;
        int vecesIntentadas = 0;
        List<Item> lista = new ArrayList<>();
        String objetoUnico = ""; 
        boolean flag = false;

        do {
            lista.clear();
            jugador.mensajes = "";
            do {
                limpiarPantalla();
                System.out.println("MEZA DE TRABAJO");
                System.out.println("");
                System.out.println("Objetos Disponibles:");
                System.out.println("[1] Mejora de tanque: 3 x PIEZA_TANQUE (Anula los efectos de la presión)");
                System.out.println("[2] Mejora de oxígeno: 10 x PLATA + 15 x CUARZO (Mejora la capacidad del tanque de oxígeno)");
                System.out.println("[3] Traje térmico: 10 x SILICIO + 3 x ORO + 5 x CUARZO (Mejora la resistencia a las altas termperaturas)");
                System.out.println("[4] Instalar módulo de profundidad: MODULO_PROFUNDIDAD (Permite el acceso de la Nave a zonas profundas)");
                System.out.println("[5] Robot Excavador: 15 x COBRE + 10 x MAGNETITA + 5 x DIAMANTE + 20 x ACERO");
                System.out.println("[6] Mejora capacidad de carga Robot: 10 x TITANIO + 20 x CUARZO (Capacidad Carga + 25%)");
                System.out.println("[7] Reparar Robot: 4 x CABLES + 3 x PIEZAS_METAL + 5 x MAGNETIA");
                System.out.println("[8] Reparar la Nave: PLANO_NAVE + 50 x TITANIO + 30 x ACERO + 15 x URANIO + 20 x SULFURO (Victoria)");
                System.out.println("[9] Salir de la Meza de Trabajo.");
                System.out.println("");

                System.out.print("Inventario: ");
                if (jugador.getInventario().size() == 0) {
                    System.out.print("vacío");
                }
                for (Item item: jugador.getInventario()) {
                    System.out.print(item.getTipo() + ": " + item.getCantidad() + " | ");
                }
                System.out.println("\n");

                if (!(decision > 0 && decision <= 9)) {
                    System.out.println("Opción inválida");
                }
                if (flag && vecesIntentadas > 0) {
                    System.out.println("No tienes todos los recursos necesarios");
                    flag = false;
                }
                if (objetoUnico.length() != 0) {
                    System.out.println(objetoUnico);
                    objetoUnico = "";
                }
                System.out.print("Qué deseas crear: ");
                decision = scanner.nextInt();

                vecesIntentadas++;

            } while(!(decision > 0 && decision <= 9));

            if (decision == 1) {
                if (jugador.mejoraTanque()) {
                    objetoUnico = "Ya cuentas con la Mejora de Tanque.";
                }
                lista.add(new Item(ItemTipo.PIEZA_TANQUE, 3));
                
            }
            if (decision == 2) {
                lista.add(new Item(ItemTipo.PLATA, 10));
                lista.add(new Item(ItemTipo.CUARZO, 15));
            }
            if (decision == 3) {
                if (jugador.trajeTermico()) {
                    objetoUnico = "Ya cuentas con el Traje Térmico.";
                }
                lista.add(new Item(ItemTipo.SILICIO, 10));
                lista.add(new Item(ItemTipo.ORO, 3));
                lista.add(new Item(ItemTipo.CUARZO, 5));
            }
            if (decision == 4) {
                if (jugador.getNave().moduloInstalado()) {
                    objetoUnico = "Ya instalaste el Modulo de Profundidad.";
                }
                lista.add(new Item(ItemTipo.MODULO_PROFUNDIDAD, 1));
            }
            if (decision == 5) {
                if (jugador.RobotExcavador()) {
                    objetoUnico = "Ya cuentas con el Robot Excavador.";
                    lista.add(new Item(ItemTipo.IMPOSIBLE, 1));
                }
                else {
                    lista.add(new Item(ItemTipo.COBRE, 15));
                    lista.add(new Item(ItemTipo.MAGNETITA, 10));
                    lista.add(new Item(ItemTipo.DIAMANTE, 5));
                    lista.add(new Item(ItemTipo.ACERO, 20));
                }
            }
            if (decision == 6) {
                lista.add(new Item(ItemTipo.TITANIO, 10));
                lista.add(new Item(ItemTipo.CUARZO, 20));
            }
            if (decision == 7) {
                lista.add(new Item(ItemTipo.CABLES, 4));
                lista.add(new Item(ItemTipo. PIEZAS_METAL, 3));
                lista.add(new Item(ItemTipo.MAGNETITA, 5));
            }
            if (decision == 8) {
                lista.add(new Item(ItemTipo.PLANO_NAVE, 1));
                lista.add(new Item(ItemTipo.TITANIO, 50));
                lista.add(new Item(ItemTipo.ACERO, 30));
                lista.add(new Item(ItemTipo.URANIO, 15));
                lista.add(new Item(ItemTipo.SULFURO, 20));
            }
            if (decision == 9) {
                return;
            }
            vecesIntentadas++;
            flag = !(jugador.comprobarStock(lista));
        } while(!(jugador.comprobarStock(lista)));

        if (decision == 1) {
            jugador.setMejoraTanque();
            jugador.mensajes = "Haz creado e instalado una Mejora de Tanque.";
        }
        if (decision == 2) {
            jugador.getTanqueOxigeno().mejorarCapacidad();
            jugador.mensajes = "Haz creado e instalado una Mejora de oxígeno. (+30 segundos de oxígeno)";
        }
        if (decision == 3) {
            jugador.setTrajeTermico();
            jugador.mensajes = "Haz creado e instalado un Traje térmico.";
        }
        if (decision == 4) {
            jugador.getNave().instalarModuloProfunidad();
            jugador.mensajes = "Haz instalado el Módulo de Profundidad.";
        }
        if (decision == 5) {
            jugador.crearRobotExcabador();
            jugador.mensajes = "Haz construido el Robot Excavador.";
        }
        if (decision == 6) {
            jugador.getRobotExcavador().aumentarCapacidadCarga();
            jugador.mensajes = "Haz mejorado la capacidad del Robot Excavador.";
        }
        if (decision == 7) {
            jugador.getRobotExcavador().reparar();
            jugador.mensajes = "Haz reparado al Robot.";
        }
        if (decision == 8) {
            jugador.setVictoria();
        }

        jugador.descontarInventario(lista);
    }

    /*
     * Es un bucle que mantiene al jugador dentro de Robot Excavador permitiendole moverse de profundidad, excavar recursos y transferir la bodega a la Nave. Y si el Robot supera su capacidad de carga, se encarga de romper el robot y vaciar la bodega.
     * @param Parametros: Scanner, Jugador.
     * @return void
     */
    public static void manejarRobotExcavador(Scanner scanner, Jugador jugador) {
        int decision = 1;
        do {
            limpiarPantalla();
            imprimirInterfazRobot(jugador);

            if (jugador.mensajes.length() != 0) {
                System.out.println(jugador.mensajes);
                System.out.println("");
                jugador.mensajes = "";
            }

            System.out.println("[1] Cambiar de Profundidad");
            System.out.println("[2] Excavar recursos");
            System.out.println("[3] Vaciar Bodega en la Nave");
            System.out.println("[4] Salir de la Nave");
            System.out.println("");
            if (decision != 1 && decision != 2 && decision != 3) {
                System.out.println("Opción inválida");
            }
            System.out.print("->");
            decision = scanner.nextInt();

            if (decision == 1) {
                int nuevaProfundidad = 0;
                do {
                    limpiarPantalla();
                    imprimirInterfazRobot(jugador);
                    if (!(nuevaProfundidad >= 0 && nuevaProfundidad <= 1500)) {
                        System.out.println("Selección fuera de rango!");
                    }
                    System.out.print("Indica la profundidad: ");
                    nuevaProfundidad = scanner.nextInt();
                } while(!(nuevaProfundidad >= 0 && nuevaProfundidad <= 1500));

                jugador.getRobotExcavador().setProfundidadActual(nuevaProfundidad);

                if (nuevaProfundidad == 0) {
                    jugador.getRobotExcavador().setZonaActual(jugador.getZonas().getNaveEstrellada());
                }
                if (nuevaProfundidad > 0 && nuevaProfundidad < 200) {
                    jugador.getRobotExcavador().setZonaActual(jugador.getZonas().getZonaArrecife());
                }
                if (nuevaProfundidad >= 200 && nuevaProfundidad < 1000) {
                    jugador.getRobotExcavador().setZonaActual(jugador.getZonas().getZonaProfunda());
                }
                if (nuevaProfundidad >= 1000 && nuevaProfundidad <= 1500) {
                    jugador.getRobotExcavador().setZonaActual(jugador.getZonas().getZonaVolcanica());
                }
            }
            if (decision == 2) {
                limpiarPantalla();
                imprimirInterfazRobot(jugador);
                System.out.println("Recursos disponibles:");
                int i = 1;
                for (ItemTipo recurso : jugador.getRobotExcavador().getZonaActual().getRecursos()) {
                    System.out.println("[" + i + "] " + recurso);
                    i++;
                }
                System.out.println("");

                int index = -1;
                int vecesIntentadas = 0;

                do {
                    if (vecesIntentadas > 0) {
                        limpiarPantalla();
                        imprimirInterfazRobot(jugador);

                        System.out.println("Recursos disponibles:");
                        int j = 1;
                        for (ItemTipo recurso : jugador.getRobotExcavador().getZonaActual().getRecursos()) {
                            System.out.println("[" + j + "] " + recurso);
                            j++;
                        }

                        System.out.println("Indice de recurso no válido, intenta de nuevo");
                    }
                    System.out.print("¿Qué recurso deseas extraer?: ");
                    index = scanner.nextInt();
                    vecesIntentadas++;
                } while (!(index > 0 && index < i));

                int n = jugador.getRobotExcavador().getZonaActual().unidadesObtenidas(jugador.getRobotExcavador().getProfundidadActual()) * 10;
                i = 0;
                for (ItemTipo recurso : jugador.getRobotExcavador().getZonaActual().getRecursos()) {
                    if (i == index - 1) {
                        Item item = new Item(recurso, n);
                        jugador.getRobotExcavador().agregarItemBodega(item);
                        jugador.getRobotExcavador().aumentarCarga(n);
                        jugador.mensajes = "Haz excavador " + n + " de " + recurso;
                        break;
                    }
                    i++;
                }
            }
            if (decision == 3) {
                if (jugador.getRobotExcavador().getProfundidadActual() == jugador.getProfundidadActual()) {
                    jugador.getRobotExcavador().transferirObjetos(jugador);
                    jugador.getRobotExcavador().vaciarBodega();
                }
                else {
                    jugador.mensajes = "El Robot Excavador debe estar a la misma profundidad que la Nave.";
                }
            }
        
            if (jugador.getRobotExcavador().getCargaActual() > jugador.getRobotExcavador().getCapacidadCarga()) {
                jugador.getRobotExcavador().romper();
                jugador.getRobotExcavador().getBodega().clear();
                jugador.mensajes = "El Robot Excavador se ha roto por superar la capacidad de carga. La bodega se ha perdido.";
                return;
            }

        } while(decision != 4);
    }


    /*
     * Se encarga de imprimir el HUD del Robot Excavador
     * @param Parametro: Jugador.
     * @return void
     */
    public static void imprimirInterfazRobot(Jugador jugador) {
        System.out.println("↓ Nave Estrellada                                                                                                                                Lecho Maríno");
        System.out.println("0m     Arrecife    200m                               Zona Profunda                               1000m                Zona Volcánica               1500m");
        System.out.println("|-------------------|-------------------------------------------------------------------------------|-------------------------------------------------|");
        
        for (int i = 0; i < jugador.getNave().getProfundidadActual() / 10; i++) {System.out.print(" ");}
        System.out.println("↑" + jugador.getNave().getProfundidadActual() + "m Nave/Jugador");

        for (int i = 0; i < jugador.getRobotExcavador().getProfundidadActual() / 10; i++) {System.out.print(" ");}
        System.out.println("↑" + jugador.getRobotExcavador().getProfundidadActual() + "m Robot");

        System.out.println("");
        
        System.out.println("Zona actual: " + jugador.getRobotExcavador().getZonaActual().nombre);

        System.out.print("Bodega Robot: ");
        if (jugador.getRobotExcavador().getBodega().size() == 0) {
            System.out.print("vacía");
        }
        for (Item item: jugador.getRobotExcavador().getBodega()) {
            System.out.print(item.getTipo() + ": " + item.getCantidad() + " | ");
        }
        System.out.println("");
        System.out.println("Capacidad Bodega: " + jugador.getRobotExcavador().getCargaActual() + "/" + jugador.getRobotExcavador().getCapacidadCarga());
        System.out.println("");
    }

    /*
     * Se encarga de limpiar el inventario del jugador al morir, devuelve los objetos especiales al mapa si se encontravan en el inventario del jugador, y reaparece al jugador en la nave.
     * @param Parametros: Scanner, Jugador.
     * @return void
     */
    public static void gestionarMuerte(Scanner scanner, Jugador jugador) {
        for (Item item : jugador.getInventario()) {
            if (item.getTipo() == ItemTipo.PIEZA_TANQUE) {
                jugador.getZonas().getZonaArrecife().reponerPiezasTanque(item.getCantidad());
            }
            if (item.getTipo() == ItemTipo.MODULO_PROFUNDIDAD) {
                jugador.getZonas().getNaveEstrellada().moduloPerdido();
            }
            if (item.getTipo() == ItemTipo.PLANO_NAVE) {
                jugador.perderPlanos();
                jugador.getZonas().getZonaVolcanica().perderPlanos();
            }
        }
        jugador.getInventario().clear();

        jugador.entrarNave();
        jugador.getTanqueOxigeno().recargarCompleto();
        jugador.setProfundidadActual(jugador.getNave().getProfundidadActual());
        jugador.getZonaActual().entrar(jugador);
        jugador.reiniciarAccionNaveEstrellada();
    }

    /*
     * Se encarga que al reparar la Nave Estrellada se imprima un mensaje de victoria.
     * @param Parametro: Scanner.
     * @return void
     */
    public static void imprimirVictoria(Scanner scanner) {
        System.out.println("¡Haz Ganado!");
        System.out.println("Presiona Enter para continuar");
        scanner.nextLine(); // Para el buffer
        scanner.nextLine();
        limpiarPantalla();
    }

    /*
     * Imprime un espacio vacío.
     * @param Parametro: vacío
     * @return void
     */
    public static void limpiarPantalla() {
        for (int i = 0; i < 10; i++) {
            System.out.println("");
        }
        
    }
}
