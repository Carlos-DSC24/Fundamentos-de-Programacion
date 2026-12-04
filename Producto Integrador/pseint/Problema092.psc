Proceso Problema092
    Definir cad, c Como Caracter;
    Definir i, v Como Entero;
    Escribir "Cadena: ";
    Leer cad;
    cad <- Minusculas(cad);
    v <- 0;
    Para i <- 0 Hasta Longitud(cad) - 1 Hacer
        c <- Subcadena(cad, i, i);
        Si c = "a" O c = "e" O c = "i" O c = "o" O c = "u" Entonces
            v <- v + 1;
        FinSi
    FinPara
    Escribir "Vocales: ", v;
FinProceso
