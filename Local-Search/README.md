# Local-Search-and-Adversarial-Games

Implementación de algoritmos de búsqueda local para optimización y modelado de juegos con adversario. Este módulo se centra en el problema de las **8-reinas** y la evaluación de estrategias óptimas en árboles de juego mediante los frameworks de la librería AIMA.

### Contribuciones y Evolución:

En esta práctica se implementa y corrige componentes clave para resolver problemas de optimización compleja y toma de decisiones competitivas:

- **Optimización mediante Búsqueda Local**: 
    - **Hill-Climbing**: Implementación de `nQueensHillClimbingSearch_Statistics` para realizar análisis estadísticos sobre 10,000 estados iniciales aleatorios. Se corrigió la implementación base para utilizar funciones de estado completo (`getCActionsFunction`) en lugar de incrementales.
    - **Random-Restart Hill-Climbing**: Implementación de una variante con reinicios para garantizar la obtención del éxito y validación del coste medio teórico frente al empírico.
    - **Simulated Annealing (SA)**: Análisis del impacto de los parámetros de enfriamiento (`k` y `δ`) comparando configuraciones de temperatura alta y baja para escapar de óptimos locales.
    - **Algoritmos Genéticos (GA)**: Ajuste fino de parámetros de población y probabilidad de mutación en la clase `GeneticAlgorithm` para optimizar la convergencia hacia el fitness objetivo (28.0).

- **Teoría de Juegos y Adversarios**:
    - **Estructura de Árbol**: Implementación de los algoritmos **Minimax** y **Poda Alfa-Beta** sobre la estructura personalizada `ArboldeJuego` definida por el departamento.
    - **Instrumentación de Poda**: Modificación de `AlfaBetaArbolJuego` para visualizar gráficamente las ramas podadas (`[X]`) y contabilizar con precisión el ahorro de nodos visitados en comparación con el Minimax estándar.

### Análisis de Eficiencia:

- **Búsqueda Local**: Se utiliza la métrica del **Coste Total Esperado ($E[C]$)** para comparar algoritmos con diferentes tasas de éxito, demostrando que configuraciones con ejecuciones individuales más largas (SA T-alta) pueden ser globalmente más eficientes.
- **Eficacia de la Poda**: La aplicación de la Poda Alfa-Beta en los casos de prueba demostró una reducción sistemática del espacio de búsqueda visitado (ej. de 12 a 8 nodos), manteniendo la integridad del valor minimax óptimo.

**Uso de tecnologías**: Java (JDK 8+), AIMA-Java Core, Búsqueda Local (Hill-Climbing, SA, GA), Algoritmos de Juego (Minimax, Alpha-Beta Pruning).
