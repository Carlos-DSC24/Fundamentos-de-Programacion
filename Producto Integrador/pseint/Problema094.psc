Proceso Problema094
    Definir cad, inv Como Caracter;
    Definir i Como Entero;
    Escribir "Palabra: ";
    Leer cad;
    cad <- Minusculas(cad);
    inv <- "";
    Para i <- Longitud(cad) - 1 Hasta 0 Con Paso -1 Hacer
        inv <- Concatenar(inv, Subcadena(cad, i, i));
    FinPara
    Si cad = inv Entonces
        Escribir "ES PALINDROMO";
    SiNo
        Escribir "NO ES PALINDROMO";
    FinSi
FinProceso
