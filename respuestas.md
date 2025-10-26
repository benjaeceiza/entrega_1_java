### Herencia y Polimorfismo

Creé la clase padre Persona y creé las clase hijas que serian Profesor, Estudiante, Personal, cada una de ellas hereda atributos de persona, usando el extends Persona.
Luego utilice un superm para poder hacer uso de esos atributos.
Luego con la clase universidad lo utilice como puente para poder meter los tipos en una sola lista.



### Enfoque Iterativo

Cómo funciona:

Usa bucles (for, while) para repetir instrucciones.

Cada iteración avanza paso a paso hasta cumplir la condición.

Ventajas:

- Eficiencia: suele ser más rápido porque no utiliza la pila de llamadas.

- Uso de memoria reducido: todo ocurre en la misma función, no se generan múltiples llamadas.

- Más fácil de depurar: el flujo es lineal y secuencial.

- Más natural para operaciones lineales (sumas, conteos, búsquedas en arrays o listas).

Desventajas:

- Para problemas naturalmente recursivos (árboles, gráficos, estructuras anidadas) puede ser menos intuitivo.

- Algunas veces requiere variables auxiliares y control de índices explícito.


### Enfoque Recursivo

Cómo funciona:

La función se llama a sí misma, dividiendo el problema en subproblemas más pequeños hasta alcanzar un caso base que detenga la recursión.

Ventajas:

- Código más elegante y compacto para problemas que se dividen naturalmente.

- Se ajusta muy bien a problemas de estructuras jerárquicas (árboles, grafos, divisiones de listas).

- Favorece pensamiento lógico y comprensión de algoritmos “matemáticos” como factorial, Fibonacci, búsqueda binaria.

Desventajas:

- Mayor uso de memoria: cada llamada queda en la pila hasta resolverse.

- Puede ser más lenta por la sobrecarga de múltiples llamadas de función.

- Riesgo de StackOverflow si la recursión es muy profunda.

- Menos intuitivo para operaciones lineales simples (sumar notas, contar elementos).
