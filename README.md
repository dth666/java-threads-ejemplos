# 🎓 Introducción a la Concurrencia y Paralelismo en Java

## 🧩 Objetivo
Guiar paso a paso en los fundamentos de los hilos en Java, evolucionando desde ejemplos básicos hasta conceptos de paralelismo moderno usando `Futures` y `CompletableFuture`.

---

## 🪜 Orden de la Sesión (según método `main`)

### 1. `simpleExec()`: Creación y ejecución básica de hilos

**Explica:**
- Cómo se crea un hilo extendiendo `Thread`.
- Cómo implementar `Runnable` como alternativa.
- Cuándo usar uno u otro.

**Ejercicio:**
- Descomentar la línea `t.simpleExec();`
- Ejecutar y observar qué hilo imprime primero (no hay garantía de orden).

---

### 2. `threadWithoutClass()`: Hilos sin clase explícita

**Explica:**
- Creación de hilos con clases anónimas (o lambdas).
- Uso típico para tareas simples o temporales.

---

### 3. `multipleExec()`: Ejecución paralela de múltiples hilos

**Explica:**
- Lanzamiento de varios hilos al tiempo.
- Observación de salidas concurrentes.

---

### 4. `multipleExecConJoin()`: Coordinación de múltiples hilos

**Explica:**
- Uso de `join()` para esperar a que los hilos terminen antes de continuar.
- Comportamiento secuencial tras ejecución paralela.

---

### 5. `execNice()`: Alternar ejecución

**Explica:**
- Introducción al "nice execution".
- Cómo se puede ceder CPU con `Thread.yield()`.

---

### 6. `counterRace()`: Condiciones de carrera

**Explica:**
- Uso de un contador compartido.
- Qué pasa si dos hilos escriben sobre la misma variable sin control.
- Resultado inesperado por falta de sincronización.

---

### 7. `threadPool(int n)`: Uso de pools de hilos

**Explica:**
- Crear un `ExecutorService` con `n` hilos.
- Ejecutar tareas con `submit()`.
- Por qué es mejor que crear hilos manualmente en producción.

---

### 8. `waitNotify()`: Comunicación entre hilos

**Explica:**
- Uso de `wait()` y `notify()` para que hilos se comuniquen.
- Ejemplo de productor-consumidor.
- Concepto de sincronización fina.

---

### 9. `futuresLv1()`: Introducción a `Future`

**Explica:**
- Lanzar tareas que retornan valores.
- Uso de `Future.get()` para obtener resultados.
- Bloqueo del hilo principal.

---

### 10. `futuresLv2()`: Introducción a `CompletableFuture`

**Explica:**
- Ventajas sobre `Future`.
- Código más limpio, menos bloqueo.
- Composición de tareas asíncronas.

---

### 11. `futuresLv2C1()`: Paralelismo real con `CompletableFuture`

**Explica:**
- Ejecución de múltiples tareas en paralelo.
- Sincronización final con `join()` o `allOf()`.
- Composición de tareas dependientes.

---

## ✅ Cierre del Curso

**Preguntas para discutir:**
- ¿Cuándo conviene usar un hilo manual?
- ¿Qué diferencias prácticas vieron entre los enfoques?
- ¿Cómo manejarían concurrencia en un servicio real?
