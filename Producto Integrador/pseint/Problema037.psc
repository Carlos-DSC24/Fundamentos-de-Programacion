Proceso Problema037
    Definir d1, d2, d3 Como Entero;
    Definir r Como Caracter;
    Escribir "Dado 1: ";
    Leer d1;
    Escribir "Dado 2: ";
    Leer d2;
    Escribir "Dado 3: ";
    Leer d3;
    Si d1 = 6 Y d2 = 6 Y d3 = 6 Entonces
        r <- "ORO";
    SiNo
        Si (d1 = 6 Y d2 = 6) O (d1 = 6 Y d3 = 6) O (d2 = 6 Y d3 = 6) Entonces
            r <- "PLATA";
        SiNo
            Si d1 = 6 O d2 = 6 O d3 = 6 Entonces
                r <- "BRONCE";
            SiNo
                r <- "PERDIO";
            FinSi
        FinSi
    FinSi
    Escribir "Resultado: ", r;
FinProceso
