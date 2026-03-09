* Conversor de Monedas

    Este es un proyecto de consola desarrollado en Java que permite realizar conversiones de moneda en tiempo real utilizando la API de ExchangeRate-API. El programa ofrece un menú interactivo para convertir USD (Dolar estadounidense) y MXN (Peso mexicano) a ARS (Peso argentino), BRL (Real brasileño) y CLP (Peso chileno).

************************************************
* Tecnologías Utilizadas

    - Java JDK 17+

    - GSON (Google): Para la manipulación y parseo de archivos JSON.

    - HttpClient: Para las peticiones a la API externa.

    - ExchangeRate-API: Servicio de datos de tipos de cambio.

************************************************
* Configuración e Instalación

  1. Requisitos Previos: 
   
     - Tener instalado Java 17 o superior.

     - Obtener una clave gratuita en ExchangeRate-API.

  2. Variable de Entorno:
       
     - Para que el programa funcione, debes configurar tu API Key en tu sistema o IDE como una variable de entorno:

           Nombre: EXCHANGE_RATE_KEY

           Valor: Tu_Clave_Aqui

  3. Ejecución

     Clona el repositorio y ejecuta la clase Principal.java. El programa se mantendrá en ejecución hasta que selecciones la opción 0.

  4. Librerías Externas:
  
    - Este proyecto requiere la librería GSON de Google.

    - Descarga el archivo .jar desde el Repositorio de Maven.

    - Agrégalo a las librerías de tu proyecto en IntelliJ (File > Project Structure > Libraries).
************************************************
* Ejemplo de Uso
    ******************************************
        BIENVENIDO AL CONVERSOR DE MONEDAS
    
        Seleccione una de las siguientes opciones:
    
        1 . De USD a MXN

        .......
    
        0 . Salir
    ******************************************
    
        Selección: 1. 
        Escriba la cantidad de USD que desea convertir a MXN:
        100
        La conversión de 100.0 USD es: 1705.50 MXN