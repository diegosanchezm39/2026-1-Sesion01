/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.sesion01;

/**
 *
 * @author F20LAB207E20
 */

import java.util.Scanner;
import modelo.Operaciones;
public class Sesion01 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        Operaciones operacion = new Operaciones();
        System.out.println("Ingrese primer valor:"); //System es clase al comenzar con mayus
        int numero1 = teclado.nextInt();
        operacion.setOperador1(numero);
        System.out.println("Ingrese segundo valor:")
        numero = teclado.nextInt();
        operacion.setOperador2 (numero);
        System.out.println("La suma es " + operacion.sumar());
        System.out.println("La resta es " + operacion.restar());
        System.out.println("El producto es " + operacion.multiplicar());
    }
}
