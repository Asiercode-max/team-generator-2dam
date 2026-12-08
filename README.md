# Team Generator - 2º DAM (Equipo CAAI)
Aplicación en Java para gestionar equipos de desarrollo (Práctica 2 - 2º DAM).

## ¿Qué hemos aprendido?

### ¿Para qué sirve una rama?
Sirve para trabajar en una funcionalidad nueva o hacer cambios de forma independiente sin afectar al código principal que ya funciona en `main`.

### ¿Para qué sirve una Pull Request?
Sirve para proponer que los cambios de una rama se integren en `main`, permitiendo que otro compañero revise el código y lo apruebe antes de hacer el merge.

### ¿Qué diferencia existe entre Git y GitHub?
Git es el sistema de control de versiones que usamos en local para gestionar commits y ramas, mientras que GitHub es la plataforma online donde alojamos el repositorio para trabajar en equipo, crear Issues y hacer Pull Requests.

### ¿Qué es un conflicto?
Ocurre cuando dos ramas modifican las mismas líneas de un archivo de manera distinta y Git no puede unirlas automáticamente, por lo que hay que revisarlo y elegir manualmente qué versión se queda.

### ¿Por qué no deberíamos trabajar todos directamente sobre main?
Porque al subir cambios a la vez sin revisión podríamos pisarnos el trabajo, introducir errores y romper la aplicación. Mantener `main` separada asegura que siempre haya una versión estable del proyecto.
