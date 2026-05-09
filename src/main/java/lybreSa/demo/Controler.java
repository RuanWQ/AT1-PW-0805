package lybreSa.demo;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/ruan")
public class Controler {

    @GetMapping("/ola")
    public String hello() {
        return "Olá Word";
    }

    @GetMapping("/ads")
    public String curso() {
        return "Eu façõ Analise e Desenvolvimento de Sistemas";
    }

    @GetMapping("/nome")
    public String nome(@RequestParam String nome) {
        return "Eu sou o: " + nome;
    }

    @GetMapping("/mensagem")
    public String mensagem() {
        return "Eu sou cria do General Sampaio. ¯\\_( ͡° ͜ʖ ͡°)_/¯";
    }

}