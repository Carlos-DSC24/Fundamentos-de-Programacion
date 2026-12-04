Proceso Problema025
    Definir h, m, s Como Entero;
    Escribir "Hora: ";
    Leer h;
    Escribir "Minuto: ";
    Leer m;
    Escribir "Segundo: ";
    Leer s;
    s <- s + 1;
    Si s = 60 Entonces
        s <- 0;
        m <- m + 1;
        Si m = 60 Entonces
            m <- 0;
            h <- h + 1;
            Si h = 24 Entonces
                h <- 0;
            FinSi
        FinSi
    FinSi
    Escribir "Hora: ", h;
    Escribir "Minuto: ", m;
    Escribir "Segundo: ", s;
FinProceso
