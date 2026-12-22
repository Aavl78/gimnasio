/*
 * Universidad Central
 * Curso: Programación de Lenguajes de Cuarta Generación
 * Proyecto: Sistema de Reserva de Clases de Gimnasio
 * Integrantes: Andrés Vargas León (113120163), Jose Gabriel Castro Berrocal (119300589),
 *              Roberth Cordero Alvarez (206500842)
 * Archivo: Rol.java
 * Descripción: Define los roles disponibles para controlar los permisos de los usuarios.
 * Fecha: 12/12/2026
 */
package com.gimnasio.model;

/**
 * Roles del sistema. ENTRENADOR funciona como administrador (rutas /admin) y CLIENTE
 * se matricula en las clases (rutas /cliente). Spring Security los usa para decidir
 * quién entra a cada página.
 */

public enum Rol {
   ENTRENADOR,
   CLIENTE
}
