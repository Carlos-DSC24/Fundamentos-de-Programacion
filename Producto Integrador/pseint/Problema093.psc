Proceso Problema093
    Definir cad, inv Como Caracter;
    Definir i Como Entero;
    Escribir "Cadena: ";
    Leer cad;
    inv <- "";
    Para i <- Longitud(cad) - 1 Hasta 0 Con Paso -1 Hacer
        inv <- Concatenar(inv, Subcadena(cad, i, i));
    FinPara
    Escribir "Invertida: ", inv;
FinProceso
