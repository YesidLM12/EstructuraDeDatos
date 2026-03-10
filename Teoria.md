# Estructura de Datos

## ¿Qué es?

Es una forma de organizar, almacenar, gestionar los datos en un ordenador permitiendo realizar operaciones sobre los mismos.

### ¿Tipo de dato?
> Conjunto de valores y sus operaciones

- primitivos o atómicos
- Complejos -> Compuestos por una serie de tipos de datos primitivos<
- Abstracto (TAD -> Tipos Abstractos de Datos)
> Cuando cre una clase, estoy creando mi propio tipo de dato

### Clasificación:

**Simples:**
- variables
- Constantes

**Lineales:** Los datos se van a guardar en memoria de forma contigua (una detrás de otra)  
**No lineales:** Los datos se van a guardar en memoria de forma desordenada

**Complejas:**
- Estáticas:
    - vectores
    - matrices
- Dinámicas:
    - Listas
    - pilas
    - colas
    - arboles
    - grafos

### Operaciones:
- Inserción
- Eliminación
- Modificación
- Navegar (Recorrerla)
- Validar si está vacía
- prueba
- Búsquedas

## Estructuras de datos complejas
- Internas -> Se almacenan en la memoria principal (datos volatiles)
- Externas -> Se almacena de forma permanente en una unidad (BD, archivos)

## Estructura de datos internas

### Estructura Estáticas:
> Su tamaño siempre es fijo.   
> Deben iniciarse al principio de la app

### Tipos:

- Unidimensionales (vectores):
    - Se les conoce como `Arreglos` o `Array`.   
    - Es una secuencia homogénea de datos
    - Los datos o elementos siempre se almacenan en un índice
- Bidireccionales (matrices)

## Arreglos Unidimensionales:

### Elementos
> - Identificador
> - Indice
> - Dimensión


### Declarar un vector:
```java
// Forma 1
Tipo_Dato Nombre_vector[] = new Tipo_Dato[n];
String nombres[] = new String[4];

// Forma 2
Tipo_Dato[] Nombre_Vector = new Tipo_Dato[n];
String[] nombres = new String[3];
```

### Gráficamente:
      0 1 2 3  -> indice
edad [][][][]
            n -> Dimensión

### Navegar la estructura:

- Necesitamos un ciclo (For)

````java
for (int i = 0; i < n; i++) {
    // operaciones
};
````

### Asignación de Datos:

- Con datos quemados:
````java
int[] edad = {4, 31, 19, 28};
````
- Pedir datos:
````java
int [] edad = new int[5];

for (int i = 0; i < 5; i++) {
    sout("Ingrese la edad: ");
    edad[i] = teclado.nextInt();
};
````

# Métodos de ordenación

Son algoritmos diseñados para ordenar elementos de un arreglo(vector)

## Tipos: 

### Métodos Iterativos:
Son fáciles de implentar y comprender, se basan en ciclos

**Métodos más comunes:**
> - Burbuja
> - Inserción
> - Selección

### Métodos Recursivo:

> - Merge (mezclas)
> - Rápido (quick)


## Método burbuja:
Recorre el vector y compara cada elemento con los demás y va intercambiando.

````java
public static void burbuja(int[] vector) {
        int mayor = vector[0];

        for (int i = 1; i < vector.length; i++) {
            for (int j = 0; j < vector.length - 1; j++) {
                if (vector[j] > vector[j + 1]) {
                    mayor = vector[j];
                    vector[j] = vector[j + 1];
                    vector[j + 1] = mayor;
                }
            }
        }

        System.out.println("Elementos ordenados!\n");
    }
````

## Método inserción:
- Asume que el primer elemento está ordenado
- Compara el siguiente elemento, si es menor lo lleva hacia la izquierda

```java
public static void insercion(int[] vector) {
        for (int i = 0; i < vector.length; i++) {
            int auxiliar = vector[i];
            int indice = i - 1;

            while (indice >= 0 && vector[indice] > auxiliar) {
                vector[indice + 1] = vector[indice];
                indice--;
            }

            vector[indice + 1] = auxiliar;
        }

        System.out.println("Elementos ordenados!\n");
    }
`````

## Método selección:
- Busca el menor elemento y la lleva a la primera posición
- Recorre la nueva lista y repite el proceso

````java
public static void seleccion(int[] vector) {
        int min;
        int auxiliar;

        for (int i = 0; i < vector.length - 1; i++) {
            min = i;

            for (int j = i + 1; j < vector.length; j++) {
                if (vector[j] < vector[min]) {
                    min = j;
                }
            }

            auxiliar = vector[min];
            vector[min] = vector[i];
            vector[i] = auxiliar;
        }

        System.out.println("Elementos ordenados!\n");
    }
````

# Arreglos Bidimensionales
> - Se consideran vector de vectores
> - Tienen 2 dimensiones (indices):
>> - filas
>> - columnas

### Para declarar una matriz:
````java
int [][] numeros = new int[3][3];
````

### Inicializar una matriz:

- Con datos predeterminados:
````java
int[][] numeros = {
        {4,7},
        {8,6}
};
````
- pidiéndole datos al usuario:
````java
for (int i = 0; i < m; i++) {
    for (int j = 0; j < n; j++){
        System.out.println("Ingrese el número: ");
        numeros[i][j] = sc.nextInt();
    };
};
````

# Estructuras Dinámicas:
> Su tamaño es variable

- Se crean y/o modifican en ejecución

## Tipos:

### Lineales: 
- Lista enlazada
- pilas y colas

### No lineales: 
- Arboles
- Grafos

## Listas enlazadas:

Conjunto de elementos almacenados en un nodo}

> **Nodo:** Espacio en memoria donde se almacena el dato.
> 
> Se necesita un nodo vacía conocido como "cabeza" que nos sirve de guía. Y para el final de la lista enlazada, debe haber un null
> 
> **Está compuesto por 2 partes:**
> 1. info -> Donde se almacena el dato
> 2. apuntador -> Dirección de memoria


### Ejemplo gráfico: 

[] => [] => [] 

### Tipo de listas:

1. Simples
2. Dobles
3. Circulares

## Listas simples:

El almacenamiento se hace en una sola dirección o sentido.

### Estructura:
[info][sig] => apunta al siguiente nodo

## Métodos:
