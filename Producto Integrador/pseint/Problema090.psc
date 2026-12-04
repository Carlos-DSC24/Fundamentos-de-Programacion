Proceso Problema090
    Definir f, c Como Entero;
    Definir sim Como Logico;
    Dimension m[3, 3];
    Para f <- 0 Hasta 2 Hacer
        Para c <- 0 Hasta 2 Hacer
            Escribir "M[", f, ",", c, "]: ";
            Leer m[f, c];
        FinPara
    FinPara
    sim <- Verdadero;
    Para f <- 0 Hasta 2 Hacer
        Para c <- 0 Hasta 2 Hacer
            Si m[f, c] <> m[c, f] Entonces
                sim <- Falso;
            FinSi
        FinPara
    FinPara
    Si sim Entonces
        Escribir "ES SIMETRICA";
    SiNo
        Escribir "NO ES SIMETRICA";
    FinSi
FinProceso
