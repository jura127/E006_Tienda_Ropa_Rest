# 🛍️ E006_Tienda_Ropa_Rest

## 📥 Cómo descargar los proyectos desde GitHub

En este documento voy a explicar cómo descargar los dos proyectos desde GitHub, paso a paso. La idea es que cualquiera pueda hacerlo, aunque no haya utilizado nunca Git o la consola de comandos.

Lo primero que hay que tener en cuenta es que debemos descargar los proyectos en este orden:

1. **Backend REST:** `E006_Tienda_Ropa_Rest`
2. **Frontend:** `E006_Tienda_Ropa`

---

## 📚 1. Antes de empezar

Antes de ponernos con la descarga, vamos a ver algunos conceptos que nos pueden venir bien durante el proceso:

| Concepto | ¿Qué significa? |
|---|---|
| **GitHub** | Es la página donde tenemos guardados los proyectos. |
| **Git** | Es el programa que utilizaremos para descargar los proyectos y mantenerlos actualizados. |
| **Clonar** | Descargar un proyecto de GitHub por primera vez. |
| **Rama main** | Es la rama principal del proyecto. |
| **Consola** | Es la ventana donde escribimos los comandos. En Windows podemos utilizar CMD, PowerShell o Git Bash. |

---

## ⚙️ 2. Comprobar si tenemos Git instalado

Antes de instalar nada, vamos a comprobar si ya tenemos Git en nuestro ordenador.

1. Abrimos el menú de Windows.
2. Escribimos `cmd` y pulsamos **Enter**.
3. En la ventana que aparece, escribimos:

```bash
git --version
```

Si Git está instalado, veremos algo parecido a esto:

```bash
git version 2.47.0
```

Si aparece la versión, podemos pasar directamente al **apartado 4**.

En cambio, si Windows nos dice que no reconoce el comando, tendremos que instalar Git antes de continuar.

---

## 💻 3. Instalar Git en Windows

Si no tenemos Git instalado, no pasa nada. Lo podemos descargar gratuitamente desde su página oficial.

### 3.1. Descargar el instalador

Entramos en esta página:

🔗 [https://git-scm.com/downloads/win](https://git-scm.com/downloads/win)

Descargamos el instalador para Windows, que será un archivo `.exe`.

### 3.2. Instalar Git

Una vez descargado:

1. Abrimos el archivo que acabamos de descargar.
2. Si Windows pregunta si permitimos realizar cambios, pulsamos **Sí**.
3. Seguimos los pasos del instalador.

Durante la instalación irán apareciendo varias opciones. Podemos dejar prácticamente todas como vienen por defecto.

En el caso de que aparezcan estas configuraciones, utilizaremos las siguientes:

| Configuración | Opción |
|---|---|
| Carpeta de instalación | `C:\Program Files\Git` |
| Componentes | Dejar los predeterminados |
| Editor | El predeterminado o el que prefiramos |
| Rama inicial | La recomendada o `main` |
| PATH | Git from the command line and also from 3rd-party software |
| SSH y SSL | Opciones predeterminadas |
| Finales de línea | Opción predeterminada |
| Consola y credenciales | Opciones predeterminadas |

Cuando terminemos:

4. Pulsamos **Install**.
5. Esperamos a que finalice la instalación.
6. Pulsamos **Finish**.

### 3.3. Comprobar que funciona

Cerramos la consola si la teníamos abierta y volvemos a abrirla.

Escribimos otra vez:

```bash
git --version
```

Si ahora aparece la versión de Git, ya lo tenemos instalado y podemos continuar.

---

## 📁 4. Crear una carpeta para guardar los proyectos

Para no tener los proyectos repartidos por diferentes carpetas, vamos a guardar los dos en una misma ubicación.

En este caso utilizaremos:

`C:\Proyectos`

Abrimos CMD y escribimos:

```bash
mkdir C:\Proyectos
```

Con esto creamos la carpeta.

Si ya existe, no hace falta volver a crearla.

Ahora entramos dentro de ella:

```bash
cd C:\Proyectos
```

A partir de aquí descargaremos los dos repositorios en esta carpeta.

---

## 🔧 5. Descargar el Backend REST

Empezaremos por el backend, que es el primer proyecto que necesitamos tener descargado.

El repositorio es `E006_Tienda_Ropa_Rest`.

### 5.1. Descargar el proyecto

Comprobamos que estamos dentro de `C:\Proyectos` y ejecutamos:

```bash
git clone https://github.com/jura127/E006_Tienda_Ropa_Rest.git
```

Git empezará a descargar los archivos del repositorio. Cuando termine, tendremos una carpeta nueva con el código del backend.

### 5.2. Entrar en la carpeta

Para acceder al proyecto escribimos:

```bash
cd E006_Tienda_Ropa_Rest
```

### 5.3. Comprobar que se ha descargado correctamente

Vamos a comprobar que todo está bien.

Primero ejecutamos:

```bash
git status
```

Después:

```bash
git branch
```

Tenemos que comprobar que:

- Estamos trabajando en la rama `main`.
- No aparecen cambios pendientes.
- El repositorio se ha descargado correctamente.

Si todo está bien, veremos un asterisco delante de la rama principal:

```bash
* main
```

### 🔄 ¿Y si ya tenemos descargado el backend?

Si el proyecto ya está en nuestro ordenador, no necesitamos descargarlo otra vez.

Simplemente entramos en su carpeta:

```bash
cd C:\Proyectos\E006_Tienda_Ropa_Rest
```

Nos aseguramos de estar en la rama principal:

```bash
git checkout main
```

Y descargamos los últimos cambios que haya en GitHub:

```bash
git pull origin main
```

Así tendremos el proyecto actualizado sin necesidad de volver a clonarlo.

---

## 🖥️ 6. Descargar el Frontend

Ahora que ya tenemos el backend, vamos a por el segundo proyecto: `E006_Tienda_Ropa`.

### 6.1. Volver a la carpeta principal

Primero salimos de la carpeta del backend y volvemos a `C:\Proyectos`:

```bash
cd C:\Proyectos
```

### 6.2. Descargar el repositorio

Ejecutamos el siguiente comando:

```bash
git clone https://github.com/jura127/E006_Tienda_Ropa.git
```

Con esto comenzará la descarga del frontend.

### 6.3. Entrar en la carpeta

Cuando termine, entramos en el proyecto:

```bash
cd E006_Tienda_Ropa
```

### 6.4. Comprobar la descarga

Igual que hemos hecho con el backend, vamos a comprobar que todo está correcto.

Ejecutamos:

```bash
git status
```

Y después:

```bash
git branch
```

La rama activa debería ser `main` y no deberían aparecer errores relacionados con la descarga.

### 🔄 ¿Y si ya tenemos descargado el frontend?

Si ya tenemos el proyecto en el ordenador, hacemos lo mismo que con el backend.

Entramos en la carpeta:

```bash
cd C:\Proyectos\E006_Tienda_Ropa
```

Nos cambiamos a la rama principal:

```bash
git checkout main
```

Y actualizamos el proyecto:

```bash
git pull origin main
```

De esta forma tendremos los últimos cambios disponibles en GitHub.

---

## 📦 7. Otra opción: descargar los proyectos en ZIP

Si no queremos instalar Git o utilizar la consola, también podemos descargar los proyectos directamente desde GitHub.

Es una opción más sencilla si solamente queremos tener los archivos en nuestro ordenador.

Eso sí, tenemos que mantener el mismo orden:

1. `E006_Tienda_Ropa_Rest`
2. `E006_Tienda_Ropa`

### 7.1. Descargar el Backend REST

1. Entramos en el siguiente enlace:

   [E006_Tienda_Ropa_Rest](https://github.com/jura127/E006_Tienda_Ropa_Rest)

2. Pulsamos el botón verde **Code**.
3. Seleccionamos **Download ZIP**.
4. Cuando termine la descarga, extraemos el ZIP dentro de `C:\Proyectos`.

### 7.2. Descargar el Frontend

1. Entramos en este otro repositorio:

   [E006_Tienda_Ropa](https://github.com/jura127/E006_Tienda_Ropa)

2. Pulsamos el botón verde **Code**.
3. Seleccionamos **Download ZIP**.
4. Extraemos el archivo descargado dentro de `C:\Proyectos`.

> **⚠️ Una cosa importante:** Si descargamos los proyectos mediante ZIP, no tendremos una conexión con GitHub a través de Git. Esto significa que, cuando haya cambios nuevos en los repositorios, tendremos que volver a descargar los ZIP para tener la última versión.

---

## ✅ 8. Comprobar que tenemos los dos proyectos

Si hemos seguido todos los pasos, dentro de `C:\Proyectos` deberíamos tener las dos carpetas.

La estructura quedaría así:

```text
C:\Proyectos
│
├── E006_Tienda_Ropa_Rest
│   └── Backend REST
│
└── E006_Tienda_Ropa
    └── Frontend
```

Con esto ya tendremos descargados los dos proyectos y podremos trabajar con ellos desde nuestro ordenador.

### 📝 Comandos que nos pueden venir bien

Para no tener que buscar todos los pasos cada vez, dejo aquí los comandos principales.

**Descargar los dos proyectos por primera vez:**

```bash
cd C:\Proyectos

git clone https://github.com/jura127/E006_Tienda_Ropa_Rest.git

git clone https://github.com/jura127/E006_Tienda_Ropa.git
```

**Actualizar el Backend REST:**

```bash
cd C:\Proyectos\E006_Tienda_Ropa_Rest
git checkout main
git pull origin main
```

**Actualizar el Frontend:**

```bash
cd C:\Proyectos\E006_Tienda_Ropa
git checkout main
git pull origin main
```

---

**Fin de la guía.**

*Guía para descargar y mantener actualizados los proyectos E006_Tienda_Ropa_Rest y E006_Tienda_Ropa desde GitHub.*
