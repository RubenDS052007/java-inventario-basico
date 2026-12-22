# Inventario básico · Fácil

Registra productos por código, repone y retira unidades, y marca como **stock bajo** cualquier producto con 3 unidades o menos. Impide códigos duplicados y retiros mayores que el stock.

**Ejecutar desde la raíz:** `java Inventario.java`

**Demo:** usa `1` para registrar `CU01`, nombre `Cuaderno` y cantidad `5`. Elige `3` para retirar `2` unidades de `CU01`. Usa `4` para listar: aparece `CU01 | Cuaderno | 3 | STOCK BAJO`. Usa `0` para salir.

El inventario se conserva solo durante la sesión.

Proyecto de aprendizaje con asistencia de IA y datos ficticios. Requiere JDK 21 o posterior y no usa dependencias externas.

## Pruebas

```text
javac -encoding UTF-8 -d out Inventario.java pruebas/Pruebas.java
java -cp out Pruebas
```
