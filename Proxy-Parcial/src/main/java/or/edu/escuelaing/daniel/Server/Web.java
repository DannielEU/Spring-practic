package or.edu.escuelaing.daniel.Server;

public class Web {
    public static String web(){
        return "<!DOCTYPE html>\n" +
                "<html>\n" +
                " <head>\n" +
                " <title>Proxy Consulta</title>\n" +
                " <meta charset=\"UTF-8\">\n" +
                " <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\n" +
                " <style>\n" +
                "  body { font-family: Arial, sans-serif; margin: 20px; }\n" +
                "  .container { max-width: 800px; margin: 0 auto; }\n" +
                "  form { border: 1px solid #ddd; padding: 15px; margin: 20px 0; border-radius: 5px; }\n" +
                "  input[type='text'] { width: 100%; padding: 8px; margin: 10px 0; box-sizing: border-box; }\n" +
                "  input[type='button'] { padding: 10px 20px; background-color: #4CAF50; color: white; border: none; border-radius: 4px; cursor: pointer; }\n" +
                "  input[type='button']:hover { background-color: #45a049; }\n" +
                "  .response { margin-top: 15px; padding: 10px; background-color: #f0f0f0; border-radius: 4px; min-height: 30px; }\n" +
                "  h2 { color: #333; }\n" +
                "  .error { color: red; }\n" +
                "  .success { color: green; }\n" +
                " </style>\n" +
                " </head>\n" +
                " <body>\n" +
                " <div class=\"container\">\n" +
                "  <h1>Consulta Proxy</h1>\n" +
                "  <h2>Executor de Reflexión</h2>\n" +
                "  <form>\n" +
                "   <label for=\"variable\">Comando:</label><br>\n" +
                "   <input type=\"text\" id=\"variable\" name=\"variable\" placeholder=\"Ej: binaryInvoke(java.lang.Math,max,double,4.5,double,-3.7)\" value=\"binaryInvoke(java.lang.Math,max,double,4.5,double,-3.7)\"><br>\n" +
                "   <input type=\"button\" value=\"Ejecutar\" onclick=\"loadGetMsg()\">\n" +
                "  </form>\n" +
                "  <div class=\"response\" id=\"getrespmsg\"></div>\n" +
                " </div>\n" +
                " <script>\n" +
                " function loadGetMsg() {\n" +
                "  let variableVar = document.getElementById('variable').value;\n" +
                "  variableVar = variableVar.replace(/\\s+/g, '');\n" +
                "  const xhttp = new XMLHttpRequest();\n" +
                "  xhttp.onload = function() {\n" +
                "   try {\n" +
                "    let response = JSON.parse(this.responseText);\n" +
                "    let html = '<strong class=\"success\">Éxito:</strong><br>';\n" +
                "    html += '<pre>' + JSON.stringify(response, null, 2) + '</pre>';\n" +
                "    document.getElementById('getrespmsg').innerHTML = html;\n" +
                "   } catch(e) {\n" +
                "    document.getElementById('getrespmsg').innerHTML = '<strong class=\"error\">Error:</strong><br>' + this.responseText;\n" +
                "   }\n" +
                "  }\n" +
                "  xhttp.onerror = function() {\n" +
                "   document.getElementById('getrespmsg').innerHTML = '<strong class=\"error\">Error de conexión</strong>';\n" +
                "  }\n" +
                "  xhttp.open('GET', '/consulta?variable=' + variableVar);\n" +
                "  xhttp.send();\n" +
                " }\n" +
                " </script>\n" +
                " </body>\n" +
                "</html>";
    }
}
