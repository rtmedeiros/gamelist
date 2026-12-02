
package br.com.gamelist.gamelist.controller;

import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.validation.Valid;

import br.com.gamelist.gamelist.model.Jogo;
import br.com.gamelist.gamelist.repository.JogoRepository;

@Controller
public class JogoController {

    private final JogoRepository jogoRepository;

    // Construtor: recebe o repositório de jogos.
    public JogoController(JogoRepository jogoRepository) {
        this.jogoRepository = jogoRepository;
    }

    // ==================================================
    // LISTAR JOGOS + BUSCA + FILTROS + ORDENAÇÃO
    // ==================================================

    @GetMapping("/jogos")
    public String listar(

            @RequestParam(required = false) String titulo,
            @RequestParam(required = false) String plataforma,
            @RequestParam(required = false) String status,
            @RequestParam(defaultValue = "desc") String ordemNota,

            Model model) {

        // Ignora os filtros que estiverem vazios.
        if (titulo != null && titulo.isBlank()) {
            titulo = null;
        }

        if (plataforma != null && plataforma.isBlank()) {
            plataforma = null;
        }

        if (status != null && status.isBlank()) {
            status = null;
        }

        // Define a ordenação das notas.
        Sort ordenacao;

        if ("asc".equalsIgnoreCase(ordemNota)) {
            ordenacao = Sort.by("nota").ascending();
            ordemNota = "asc";
        } else {
            ordenacao = Sort.by("nota").descending();
            ordemNota = "desc";
        }

        // Executa a busca com todos os filtros.
        List<Jogo> jogos = jogoRepository.buscarComFiltros(
                titulo,
                plataforma,
                status,
                ordenacao
        );

        // Envia os dados para o HTML.
        model.addAttribute("jogos", jogos);
        model.addAttribute("titulo", titulo);
        model.addAttribute("plataforma", plataforma);
        model.addAttribute("status", status);
        model.addAttribute("ordemNota", ordemNota);

        return "index";
    }

    // ==================================================
    // ABRIR FORMULÁRIO DE CADASTRO
    // ==================================================

    @GetMapping("/jogos/novo")
    public String novo(Model model) {

        // Cria um objeto vazio para preencher o formulário.
        model.addAttribute("jogo", new Jogo());

        model.addAttribute("tituloPagina", "Cadastrar jogo");

        return "formulario";
    }

    // ==================================================
    // SALVAR NOVO JOGO
    // ==================================================

    @PostMapping("/jogos/salvar")
    public String salvar(
            @Valid @ModelAttribute("jogo") Jogo jogo,
            BindingResult resultado,
            Model model) {

        // Verifica se existem erros de validação.
        if (resultado.hasErrors()) {

            model.addAttribute("tituloPagina",
                    jogo.getId() == null ? "Cadastrar jogo" : "Editar jogo");

            return "formulario";
        }

        // Salva o jogo no banco de dados.
        jogoRepository.save(jogo);

        return "redirect:/jogos";
    }

    // ==================================================
    // ABRIR FORMULÁRIO DE EDIÇÃO
    // ==================================================

    @GetMapping("/jogos/editar/{id}")
    public String editar(
            @PathVariable Long id,
            Model model) {

        // Procura o jogo pelo identificador.
        Jogo jogo = jogoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Jogo não encontrado: " + id));

        model.addAttribute("jogo", jogo);
        model.addAttribute("tituloPagina", "Editar jogo");

        return "formulario";
    }

    // ==================================================
    // EXCLUIR JOGO
    // ==================================================

    @GetMapping("/jogos/excluir/{id}")
    public String excluir(@PathVariable Long id) {

        // Remove o jogo pelo identificador.
        jogoRepository.deleteById(id);

        return "redirect:/jogos";
    }

}
