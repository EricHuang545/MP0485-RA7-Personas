/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import Modelo.Cliente;
import Modelo.Empleado;
import Modelo.Persona;
import Modelo.Vehiculo;
import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author 芒果
 */
public class ControladorPersonas {

    public static Scanner sc = new Scanner(System.in);
    public static ArrayList<Persona> personas = new ArrayList<Persona>();

    public static void altaPersona() {
        System.out.println("Introduce tu ID:");
        int idPersona = sc.nextInt();
        Persona persona = checkPersonaID(idPersona);
        if (persona == null) {
            System.out.println("Introduce tu nombre:");
            String nombre = sc.nextLine();
            System.out.println("Quieres dar de alta a un empleado o a un cliente?");
            String respuesta = sc.nextLine();

            if (respuesta.equalsIgnoreCase("empleado")) {
                System.out.println("Introduce tu sueldo: ");
                double sueldo = sc.nextDouble();
                sc.nextLine();
                personas.add(new Empleado(idPersona, nombre, idPersona, sueldo));
                System.out.println("Tienes vehiculo?");
                String awnser = sc.nextLine();
                if (awnser.equalsIgnoreCase("Si")) {
                    Empleado empleado = checkEmpleadoID(idPersona);
                    System.out.println("Introduce la matricula");
                    String matricula = sc.nextLine();
                    System.out.println("Introduce la marca");
                    String marca = sc.nextLine();
                    System.out.println("Introduce el modelo");
                    String modelo = sc.nextLine();
                    Vehiculo vehiculo = new Vehiculo(matricula, marca, modelo);
                    empleado.setVehiculo(vehiculo);
                    System.out.println("Empleado registrado correctamente");
                } else {
                    System.out.println("Empleado registrado correctamente");
                }
            } else if (respuesta.equalsIgnoreCase("cliente")) {
                System.out.println("Tienes vip?(true/false)");
                boolean vip = sc.nextBoolean();
                personas.add(new Cliente(idPersona, nombre, idPersona, vip));
                System.out.println("Tienes vehiculo?");
                String awnser = sc.nextLine();
                if (awnser.equalsIgnoreCase("Si")) {
                    Cliente cliente = checkClienteID(idPersona);
                    System.out.println("Introduce la matricula");
                    String matricula = sc.nextLine();
                    System.out.println("Introduce la marca");
                    String marca = sc.nextLine();
                    System.out.println("Introduce el modelo");
                    String modelo = sc.nextLine();
                    Vehiculo vehiculo = new Vehiculo(matricula, marca, modelo);
                    cliente.setVehiculo(vehiculo);
                    System.out.println("Cliente registrado correctamente");
                } else {
                    System.out.println("Cliente registrado correctamente");
                }
            } else {
                System.out.println("Responde 'empleado' o 'cliente'.");
            }
        } else {
            System.out.println("El ID ya existe");
        }
    }

    public static void bajaPersona() {
        System.out.println("Introduce tu id");
        int idPersona = sc.nextInt();
        Persona persona = checkPersonaID(idPersona);
        if (persona != null) {
            personas.remove(persona);
        } else {
            System.out.println("La persona no existe.");
        }
    }

    public static void modificarPersona() {
        System.out.println("Introduce tu id");
        int idPersona = sc.nextInt();
        Persona persona = checkPersonaID(idPersona);
        if (persona != null) {
            Cliente cliente = checkClienteID(idPersona);
            Empleado empleado = checkEmpleadoID(idPersona);
            if (cliente != null && empleado == null) {
                System.out.println("Que quieres modificar? (nombre, vip)");
                String respuesta = sc.nextLine().toLowerCase();
                if (respuesta.equalsIgnoreCase("nombre")) {
                    System.out.println("Introduce el nuevo nombre: ");
                    String nombre = sc.nextLine();
                    cliente.setNombre(nombre);
                    System.out.println("Cambio realizado correctamente");
                } else if (respuesta.equalsIgnoreCase("vip")) {
                    if (cliente.getVip()) {
                        cliente.setVip(false);
                        System.out.println("Ya no tienes el vip");
                    } else {
                        cliente.setVip(true);
                        System.out.println("Ya tienes el vip");
                    }
                } else {
                    System.out.println("Introduce nombre o vip");
                }
            } else if (cliente == null && empleado != null) {
                System.out.println("Que quieres modificar? (nombre, sueldo)");
                String respuesta = sc.nextLine().toLowerCase();
                if (respuesta.equalsIgnoreCase("nombre")) {
                    System.out.println("Introduce el nuevo nombre:");
                    String nombre = sc.nextLine();
                    empleado.setNombre(nombre);
                    System.out.println("Cambio realizado correctamente");
                } else if (respuesta.equalsIgnoreCase("sueldo")) {
                    System.out.println("Introduce el nuevo sueldo");
                    sc.nextLine();
                    double sueldo = sc.nextDouble();
                    empleado.setSueldo(sueldo);
                    System.out.println("Cambio realizado correctamente");
                }
            }

        } else {
            System.out.println("La persona no existe.");
        }
    }

    public static void mostrarPersona() {
        System.out.println("Introduce tu ID:");
        int idPersona = sc.nextInt();
        Cliente cliente = checkClienteID(idPersona);
        Empleado empleado = checkEmpleadoID(idPersona);

        if (cliente != null && empleado == null) {
            System.out.println(cliente.toString());
        } else if (cliente == null && empleado != null) {
            System.out.println(empleado.toString());
        } else {
            System.out.println("La persona no existe");
        }
    }

    public static void buscarPorNombre() {
        System.out.println("Introduce tu nombre:");
        sc.nextLine();
        String nombre = sc.nextLine();
        Cliente cliente = checkClienteNombre(nombre);
        Empleado empleado = checkEmpleadoNombre(nombre);

        if (cliente != null && empleado == null) {
            System.out.println(cliente.toString());
        } else if (cliente == null && empleado != null) {
            System.out.println(empleado.toString());
        } else {
            System.out.println("La persona no existe");
        }
    }

    public static Persona checkPersonaID(int idPersona) {
        for (Persona persona : personas) {
            if (persona.getIdPersona() == idPersona) {
                return persona;
            }
        }
        return null;
    }

    public static Cliente checkClienteID(int idCliente) {
        for (Persona persona : personas) {
            if (persona.getClass().getSimpleName().equalsIgnoreCase("Cliente")) {
                Cliente cliente = (Cliente) persona;
                if (cliente.getIdCliente() == idCliente) {
                    return cliente;
                }
            }
        }
        return null;
    }

    public static Empleado checkEmpleadoID(int idEmpleado) {
        for (Persona persona : personas) {
            if (persona.getClass().getSimpleName().equalsIgnoreCase("Empleado")) {
                Empleado empleado = (Empleado) persona;
                if (empleado.getIdEmpleado() == idEmpleado) {
                    return empleado;
                }
            }
        }
        return null;
    }

    public static Cliente checkClienteNombre(String nombre) {
        for (Persona persona : personas) {
            if (persona.getClass().getSimpleName().equalsIgnoreCase("Cliente")) {
                Cliente cliente = (Cliente) persona;
                if (cliente.getNombre().equalsIgnoreCase(nombre)) {
                    return cliente;
                }
            }
        }
        return null;
    }

    public static Empleado checkEmpleadoNombre(String nombre) {
        for (Persona persona : personas) {
            if (persona.getClass().getSimpleName().equalsIgnoreCase("Empleado")) {
                Empleado empleado = (Empleado) persona;
                if (empleado.getNombre().equalsIgnoreCase(nombre)) {
                    return empleado;
                }
            }
        }
        return null;
    }
}
