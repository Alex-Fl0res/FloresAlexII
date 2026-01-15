import java.util.*;
import BusinessLogic.Entities.*;
import DataAccess.DTOs.*;
import Infrastructure.AppException;

public class App {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String usuarioCorrecto = "patmic";
        String contraseniaCorrecta = "123";
        int intentos = 0;
        int maxIntentos = 3;
        boolean autenticado = false;

        System.out.println("=======================================");
        System.out.println("      BIENVENIDO A ANT CIBERDRON 2K26");
        System.out.println("=======================================");


        while (intentos < maxIntentos && !autenticado) {
            System.out.print("Usuario: ");
            String usuario = sc.nextLine();
            System.out.print("Contraseña: ");
            String contrasenia = sc.nextLine();

            if (usuario.equals(usuarioCorrecto) && contrasenia.equals(contraseniaCorrecta)) {
                autenticado = true;
                System.out.println("¡Acceso concedido!\n");
                System.out.println("-------------------------!\n");
                System.out.println("Nombre: Flores Torres Alex Sebastian\n");
                System.out.println("Cedula: 1750923474\n");
            } else {
                intentos++;
                System.out.println("Usuario o contraseña incorrectos. Intento " + intentos + " de " + maxIntentos);
                if (intentos == maxIntentos) {
                    System.out.println("Número máximo de intentos alcanzado. Cerrando el programa...");
                    System.exit(0);
                }
            }
        }

        try {
            Entomologo entomologo = new Entomologo();
            Random rand = new Random();

            
            List<HReina> hormigasSesion = new ArrayList<>();
            List<AlimentoExistenteDTO> alimentosSesion = new ArrayList<>();

            int hormigaCount = 0;
            int alimentoCount = 0;

            boolean salir = false;
            while (!salir) {
                System.out.println("\n--- MENÚ ---");
                System.out.println("1. Cosechar Hormiga");
                System.out.println("2. Cosechar Alimento");
                System.out.println("3. Inyectar Genoma");
                System.out.println("4. Alimentar Hormiga");
                System.out.println("5. Salir");
                System.out.print("Elige una opción: ");
                int opcion = Integer.parseInt(sc.nextLine());

                switch (opcion) {
                    case 1:
                        hormigaCount++;
                        HReina h = new HReina();
                        h.data.setNombre("Hormiga " + hormigaCount);
                        h.data.setDescripcion("Hormiga cosechada");
                        h.data.setIdHormigaTipo(rand.nextInt(5) + 1);
                        h.data.setIdSexo(rand.nextInt(4) + 1);
                        h.data.setIdEstado(1); 

                        System.out.print("Cosechando " + h.data.getNombre());
                        for (int i = 0; i < 3; i++) {
                            Thread.sleep(300);
                            System.out.print(".");
                        }
                        entomologo.guardarHormiga(h.data);
                        hormigasSesion.add(h);

                        System.out.printf("\n%-12s | %-10s | %-8s | %-5s\n",
                                "Hormiga", "Tipo", "Sexo", "Estado");
                        System.out.printf("%-12s | %-10s | %-8s | %-5s\n",
                                h.data.getNombre(),
                                entomologo.getNombreHormigaTipo(h.data.getIdHormigaTipo()),
                                entomologo.getNombreSexo(h.data.getIdSexo()),
                                entomologo.getNombreEstado(h.data.getIdEstado()));
                        break;

                    case 2:
                        alimentoCount++;
                        AlimentoExistenteDTO a = new AlimentoExistenteDTO();
                        a.setDescripcion("Alimento " + alimentoCount);
                        a.setIdAlimentoTipo(rand.nextInt(4) + 1);
                        a.setIdEstadoAlimento(rand.nextInt(2) + 1);
                        a.setGenoma(null);

                        System.out.print("Cosechando " + a.getDescripcion());
                        for (int i = 0; i < 3; i++) {
                            Thread.sleep(300);
                            System.out.print(".");
                        }
                        entomologo.guardarAlimento(a);
                        alimentosSesion.add(a);

                        String tipoA = (a.getIdAlimentoTipo() == 1) ? "Carnívoro"
                                : (a.getIdAlimentoTipo() == 2) ? "Herbívoro"
                                : (a.getIdAlimentoTipo() == 3) ? "Omnívoro"
                                : "Nectarívoro";

                        String estadoA = (a.getIdEstadoAlimento() == 1) ? "SALUDABLE" : "PODRIDO";

                        System.out.printf("\n%-15s | %-10s | %-8s\n", "Alimento", "Tipo", "Estado");
                        System.out.printf("%-15s | %-10s | %-8s\n", a.getDescripcion(), tipoA, estadoA);
                        break;

                    case 3:
                        System.out.print("Inyectando genomas a todos los alimentos");
                        for (int i = 0; i < 3; i++) {
                            Thread.sleep(300);
                            System.out.print(".");
                        }
                        String[] genomas = {"X", "XX", "XY"};
                        for (AlimentoExistenteDTO alimento : alimentosSesion) {
                            String genomaAleatorio = genomas[rand.nextInt(genomas.length)];
                            alimento.setGenoma(genomaAleatorio);
                            // Actualizamos solo descripción para mostrar
                            alimento.setDescripcion(alimento.getDescripcion() + " [" + genomaAleatorio + "]");
                            System.out.printf("%-20s -> Genoma: %s\n", alimento.getDescripcion(),
                                    alimento.getGenoma());
                        }
                        System.out.println("Genomas inyectados exitosamente a todos los alimentos.");
                        break;

                    case 4:
                        if (hormigasSesion.isEmpty() || alimentosSesion.isEmpty()) {
                            System.out.println("No hay hormigas o alimentos disponibles.");
                            break;
                        }
                        System.out.println("Hormigas disponibles:");
                        for (int i = 0; i < hormigasSesion.size(); i++) {
                            HReina hormiga = hormigasSesion.get(i);
                            System.out.printf("%d. %s | Sexo: %s | Estado: %s\n", i + 1,
                                    hormiga.data.getNombre(),
                                    entomologo.getNombreSexo(hormiga.data.getIdSexo()),
                                    entomologo.getNombreEstado(hormiga.data.getIdEstado()));
                        }
                        System.out.print("Selecciona el número de la hormiga: ");
                        int hIndex = Integer.parseInt(sc.nextLine()) - 1;
                        HReina hormigaSelec = hormigasSesion.get(hIndex);

                        System.out.println("Alimentos disponibles:");
                        for (int i = 0; i < alimentosSesion.size(); i++) {
                            AlimentoExistenteDTO alimento = alimentosSesion.get(i);
                            String genomaMuestra = (alimento.getGenoma() == null) ? "Sin genoma" : alimento.getGenoma();
                            System.out.printf("%d. %s | Tipo: %d | Genoma: %s\n", i + 1,
                                    alimento.getDescripcion(),
                                    alimento.getIdAlimentoTipo(),
                                    genomaMuestra);
                        }
                        System.out.print("Selecciona el número del alimento: ");
                        int aIndex = Integer.parseInt(sc.nextLine()) - 1;
                        AlimentoExistenteDTO alimentoSelec = alimentosSesion.get(aIndex);

                        
                        hormigaSelec.transformarse(alimentoSelec);
                        hormigaSelec.cambiarSexo(alimentoSelec);

                        System.out.printf("La hormiga %s ahora tiene sexo: %s\n",
                                hormigaSelec.data.getNombre(),
                                entomologo.getNombreSexo(hormigaSelec.data.getIdSexo()));
                        break;

                    case 5:
                        salir = true;
                        System.out.println("Saliendo del programa...");
                        break;

                    default:
                        System.out.println("Opción inválida.");
                }
            }

        } catch (AppException | InterruptedException e) {
            e.printStackTrace();
        }

        sc.close();
    }
}
