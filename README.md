# E006_Tienda_Ropa_Rest

Descargar los proyectos desde GitHub

A ver, dejo aqui apuntado como bajar el codigo desde GitHub paso a paso por si lo tiene que hacer alguien que no ha tocado Git o la consola en su vida.
Hay que hacerlo en este orden: primero el backend REST (E006_Tienda_Ropa_Rest) y luego el frontend (E006_Tienda_Ropa).

Palabras que salen mucho

GitHub: la pagina web donde estan subidos los proyectos.

Git: el programa que se instala en el PC o servidor para bajarlos y actualizarlos.

Clonar: bajar el proyecto entero por primera vez desde GitHub.

Rama main: la rama principal del proyecto, lo que esta estable.

Consola: la ventana negra o de comandos donde se escriben ordenes (en Windows: cmd, PowerShell o Git Bash).

Paso 1: Mirar si Git ya esta instalado

Abrir el menu de Windows, escribir cmd y darle a Enter.

Escribir: git --version

Si sale algo como git version 2.47..., ya esta instalado. Puedes pasar directo al Paso 3.

Si dice que no reconoce git, hay que instalarlo (Paso 2).

Paso 2: Instalar Git en Windows

Ir a https://git-scm.com/downloads/win y bajar el instalador (.exe).

Abrir el instalador y darle a Si si pide permiso.

Ir dandole a Next en casi todo:

Carpeta: dejar C:\Program Files\Git.

Componentes: dejar tal cual.

Editor: el que venga o el que quieras.

Rama inicial: dejar la que recomienda o main.

PATH: dejar la opcion recomendada (Git from the command line and also from 3rd-party software).

Lo demas (SSH, SSL, finales de linea, consola, credenciales): dejar como viene hasta que salga Install.

Darle a Install, esperar a que acabe y darle a Finish.

Cerrar cualquier consola abierta de antes, abrir una nueva y probar otra vez con: git --version

Paso 3: Hacer una carpeta para tenerlo ordenado

En la consola nueva:

Crear la carpeta (por ejemplo en C:\Proyectos):
mkdir C:\Proyectos
(Si ya existe, no pasa nada.)

Entrar dentro:
cd C:\Proyectos

Paso 4: Primero, bajar el backend REST (E006_Tienda_Ropa_Rest)

Estando en C:\Proyectos:

Bajar el repositorio:
git clone https://github.com/jura127/E006_Tienda_Ropa_Rest.git

Entrar en esa carpeta:
cd E006_Tienda_Ropa_Rest

Mirar que este todo limpio y en main:
git status
git branch
(En git branch deberia salir main con un asterisco.)

Si ya estaba bajado de antes en ese equipo:

Entrar en C:\Proyectos\E006_Tienda_Ropa_Rest

Hacer: git checkout main

Traer lo nuevo: git pull origin main

Paso 5: Despues, bajar el frontend (E006_Tienda_Ropa)

Cuando ya este bajado el backend REST:

Volver a C:\Proyectos:
cd C:\Proyectos

Bajar el frontend:
git clone https://github.com/jura127/E006_Tienda_Ropa.git

Entrar en la carpeta:
cd E006_Tienda_Ropa

Comprobar con:
git status
git branch

Si ya estaba bajado de antes:

Entrar en C:\Proyectos\E006_Tienda_Ropa

Hacer: git checkout main

Traer lo nuevo: git pull origin main

Paso 6: Si no se quiere usar la consola (bajar en ZIP)

En el mismo orden (primero E006_Tienda_Ropa_Rest y luego E006_Tienda_Ropa):

Entrar al repositorio en GitHub.

Darle al boton verde "Code" y luego a "Download ZIP".

Extraer el zip dentro de C:\Proyectos.
(Ojo: si se baja en ZIP no queda enlazado a Git; si hay cambios mas adelante hay que volver a bajar el ZIP.)
