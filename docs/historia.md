# Historia: El último guardián

> Historia n.º 1 de la guía del proyecto (apartado 5.2). Género: fantasía / aventura.

## Punto de partida (dado por el profesor)

Lo que no podemos cambiar:

- Una persona joven de nuestro mundo despierta en un reino desconocido.
- La han **invocado** para detener a un **supuesto** Señor Demoníaco.
- Las civilizaciones están al borde de la desaparición y las **alianzas entre reinos son frágiles**.
- Tendrá que **reunir aliados**, descubrir el **verdadero origen de la amenaza** y decidir **qué está dispuesta a sacrificar** para salvar ese mundo.

Requisitos del juego que la historia debe cumplir:

- Una única escena de inicio.
- Un único final de **derrota** (game over) y **varios finales de victoria**.
- Decisiones con consecuencias: cambios de salud y reputación, objetos y rutas alternativas.
- Sin bucles sin salida y relativamente corta.

Todo lo demás (nombres, giro argumental y finales) lo hemos decidido nosotros.

---

## El mundo

**Eldoria** es un continente donde conviven tres reinos:

| Reino | Pueblo | Situación |
|-------|--------|-----------|
| **Valdoria** | Humanos | El reino más poderoso. Gobierna el **rey Aldric**. Guarda el **Cristal de Invocación**. |
| **Sylvaren** | Elfos del bosque | Desconfían de los humanos. Gobierna la **reina Ithil**. |
| **Khar-Dum** | Enanos de la montaña | Pragmáticos. Llevan años cerrando grietas en sus minas. |

Desde hace treinta años se abren **grietas** por todo el continente. De ellas salen criaturas de sombra que arrasan aldeas. Todos culpan a **Morvath**, el "Señor Demoníaco", que vive en la **Fortaleza de Ceniza**.

### El secreto (lo que el jugador descubre en el nudo)

- Morvath **no es un demonio**: es la persona que el rey invocó hace treinta años, también de nuestro mundo.
- Cada invocación con el Cristal **rasga el velo entre mundos**. Las grietas y las criaturas son la consecuencia.
- Morvath lo descubrió, se negó a seguir sirviendo al rey y huyó. Desde entonces intenta destruir el Cristal.
- El rey Aldric lo sabe, pero usa la "amenaza demoníaca" para que los otros reinos dependan de él. Para eso invoca un héroe nuevo.

**El sacrificio final:** el Cristal es también la única forma de volver a casa. Destruirlo salva Eldoria, pero el protagonista se queda atrapado para siempre.

---

## Estructura

### Inicio

1. **El círculo de invocación** *(escena inicial)*. El protagonista despierta en el centro de un círculo de runas, en la sala del trono de Valdoria. El rey Aldric le llama "guardián" y le pide que acabe con Morvath. En la confusión, un sirviente anciano le mira con miedo.
2. **El encargo del rey.** Si acepta, el rey le entrega la **Espada de Valdoria** y le explica que sin elfos y enanos no hay ejército capaz de asaltar la Fortaleza de Ceniza.
3. **Los barrios bajos.** Si huye, encuentra a **Bram**, el viejo escudero del guardián anterior, que le da el **Diario del guardián anterior** y le advierte: *"No eres el primero"*.

### Nudo

4. **El bosque de Sylvaren.** La reina Ithil solo se aliará si el protagonista demuestra que no es otro peón del rey. Puede salvar a un explorador herido (gana reputación, pierde salud y recibe el **Sello élfico**) o exigir la alianza con amenazas (pierde reputación).
5. **Las minas de Khar-Dum.** Los enanos cuentan que las grietas empezaron *justo después* de la primera invocación. Puede ayudar a sellar una grieta (pierde salud y gana la **Runa de sellado**) o robar la runa (pierde reputación, pero la consigue sin luchar).
6. **La grieta del paso.** Ataque de criaturas de sombra. Luchar con la espada, huir o usar el Sello o la Runa (sin daño). **Si la salud llega a 0, derrota.**
7. **El emisario.** Un mensajero de Morvath pide hablar en paz. Escucharle lleva a la verdad; atacarle hace perder reputación y lleva al asalto.
8. **La Fortaleza de Ceniza.** Asalto directo. Sin aliados o con poca salud, termina en **derrota**. Si sobrevive, Morvath, desarmado, pide que lo escuche antes de morir.
9. **La verdad de Morvath.** Morvath confiesa quién es. Con el **Diario**, el protagonista puede comprobar que dice la verdad. Decisión clave: **aliarse con Morvath** o **entregarlo al rey**.

### Desenlace

10. **Ante el Cristal.** El protagonista vuelve a Valdoria para enfrentarse al rey y llega hasta el Cristal. Aquí decide qué sacrifica:

| Opción | Requisito | Final |
|--------|-----------|-------|
| Destruir el Cristal | — | **El último guardián** |
| Usar el Cristal para volver a casa mientras Morvath lo destruye después | Diario y reputación BUENA | **Dos mundos** |
| Absorber el poder del Cristal | Reputación MALVADA | **El nuevo Señor Demoníaco** |
| Enfrentarse a la guardia real | Si la salud llega a 0 | **Derrota** |

---

## Finales

| # | Final | Tipo | Cómo se llega | Qué pasa |
|---|-------|------|---------------|----------|
| F1 | **El último guardián** | Victoria | Destruir el Cristal | Las grietas se cierran para siempre. El protagonista nunca volverá a casa, pero los tres reinos le nombran guardián de Eldoria. Es el final "principal" y da sentido al título. |
| F2 | **Dos mundos** | Victoria | Diario y reputación BUENA | El protagonista vuelve a su mundo. Morvath se queda y destruye el Cristal, sacrificándose él en su lugar. |
| F3 | **El nuevo Señor Demoníaco** | Victoria (oscura) | Reputación MALVADA | Absorbe el poder del Cristal, derroca al rey y gobierna Eldoria. Las grietas se cierran, pero el continente cambia un tirano por otro. |
| F4 | **El campeón del rey** | Victoria (amarga) | Entregar a Morvath al rey | Morvath es ejecutado y el protagonista recibe honores. En la última línea, el Cristal vuelve a brillar: el rey prepara una nueva invocación. |
| D | **Derrota** | Game over | Salud a 0 (grieta, fortaleza o guardia real) | El guardián cae. Única escena de derrota, a la que se llega desde varios puntos. |

---

## Diagrama de escenas

```mermaid
flowchart TD
    E1[1. El círculo de invocación] -->|Aceptar| E2[2. El encargo del rey]
    E1 -->|Huir| E3[3. Los barrios bajos]
    E3 -->|Volver al castillo| E2
    E2 -->|Ir al bosque| E4[4. Bosque de Sylvaren]
    E2 -->|Ir a las montañas| E5[5. Minas de Khar-Dum]
    E4 --> E6[6. La grieta del paso]
    E5 --> E6
    E6 --> E7[7. El emisario]
    E7 -->|Escuchar| E9[9. La verdad de Morvath]
    E7 -->|Atacar| E8[8. Fortaleza de Ceniza]
    E8 -->|Sobrevive| E9
    E9 -->|Aliarse| E10[10. Ante el Cristal]
    E9 -->|Entregarlo| F4([F4. El campeón del rey])
    E10 --> F1([F1. El último guardián])
    E10 -->|Diario + BUENA| F2([F2. Dos mundos])
    E10 -->|MALVADA| F3([F3. El nuevo Señor Demoníaco])
    E6 -->|Salud 0| D([Derrota])
    E8 -->|Salud 0| D
    E10 -->|Salud 0| D
```

Todas las rutas avanzan hacia un final: la única vuelta atrás (3 → 2) no crea un bucle, porque desde 2 no se puede volver a 3.

---

## Elementos de juego

### Condición del personaje

- **Salud:** empieza en 100. Baja en combates y pruebas. Si llega a 0 se va a la derrota.
- **Reputación:** empieza en NORMAL. Sube a BUENA con actos de ayuda (salvar al explorador, sellar la grieta, escuchar al emisario) y baja a MALVADA con amenazas, robos y traiciones.

### Objetos

| Objeto | Dónde se consigue | Para qué sirve |
|--------|-------------------|----------------|
| Espada de Valdoria | 2. El encargo del rey | Luchar en la grieta y en la fortaleza recibiendo menos daño |
| Diario del guardián anterior | 3. Los barrios bajos | Desbloquea el final F2 y confirma la verdad de Morvath |
| Sello élfico | 4. Bosque de Sylvaren | Superar la grieta sin daño. Cuenta como aliado élfico |
| Runa de sellado | 5. Minas de Khar-Dum | Superar la grieta sin daño. Cuenta como aliado enano |

### Ayudas (dificultad fácil)

Cada opción tendrá un texto de ayuda que avise de sus consecuencias, por ejemplo: *"Perderás salud, pero los elfos confiarán en ti"*. En dificultad difícil no se muestran.

---

## Pendiente de concretar

- Textos definitivos de cada escena y opción, en español e inglés.
- Valores exactos de daño y umbrales de reputación (se ajustarán al probar).
- Pasar todo esto a `datos.sql` cuando esté el esquema de la base de datos.
