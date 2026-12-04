Proceso Problema034
    Definir p Como Entero;
    Definir c Como Caracter;
    Escribir "Puntaje: ";
    Leer p;
    Si p >= 0 Y p <= 39 Entonces
        c <- "Sin premio";
    SiNo
        Si p <= 69 Entonces
            c <- "Un polo";
        SiNo
            Si p <= 89 Entonces
                c <- "Una gorra";
            SiNo
                c <- "Una mochila";
            FinSi
        FinSi
    FinSi
    Escribir "Premio: ", c;
FinProceso
