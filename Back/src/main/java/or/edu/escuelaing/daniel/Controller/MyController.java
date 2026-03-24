package or.edu.escuelaing.daniel.Controller;

import or.edu.escuelaing.daniel.Service.ChatGPT;
import or.edu.escuelaing.daniel.annotations.Controller;
import or.edu.escuelaing.daniel.annotations.GetMapping;

@Controller
public class MyController {
    ChatGPT service;
    public MyController(){
        service = new ChatGPT();
    }
    @GetMapping("/compreflex")
    public static String chatgpt(String question) throws Exception{
        return ChatGPT.question(question.trim());
    }
}
