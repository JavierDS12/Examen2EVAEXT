package org.biblioteca;

import org.biblioteca.interfaz.MenuPrincipal;

import java.util.Scanner;

public class Aplicacion implements AplicacionInterface {
    private static final Scanner lector = new Scanner(System.in);
    private static final MenuPrincipal menu = new MenuPrincipal(lector);

}

