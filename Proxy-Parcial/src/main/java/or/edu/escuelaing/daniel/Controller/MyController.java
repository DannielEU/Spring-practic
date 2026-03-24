package or.edu.escuelaing.daniel.Controller;

import or.edu.escuelaing.daniel.Server.Web;
import or.edu.escuelaing.daniel.annotations.Controller;
import or.edu.escuelaing.daniel.annotations.GetMapping;

@Controller
public class MyController {
    Proxy service;
    public MyController(){
        service = new Proxy();
    }
    @GetMapping("/consulta")
    public static String proxy(String variable) throws Exception{
        return Proxy.proxy(variable.trim());
    }
    @GetMapping("/cliente")
    public static String cliente() throws Exception{
        return Web.web();
    }
}
