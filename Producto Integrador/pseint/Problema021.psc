Proceso Problema021
    Definir t Como Entero;
    Definir c Como Caracter;
    Escribir "Temperatura: ";
    Leer t;
    Si t < 10 Entonces
        c <- "FRIO";
    SiNo
        Si t <= 20 Entonces
            c <- "NUBLADO";
        SiNo
            Si t <= 30 Entonces
                c <- "CALOR";
            SiNo
                c <- "TROPICAL";
            FinSi
        FinSi
    FinSi
    Escribir "Clima: ", c;
FinProceso
