package application.afericoes;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;


@RestController
@RequestMapping("/afericoes")
@Tag(
    name = "Aferições", 
    description = "Constrola os registros de aferições de sensores"
)
public class AfericaoController {
    @Autowired
    private AfericaoService afericaoService;

    @PostMapping
    @Operation(
        summary = "Insere uma nova aferição",
        description = "Cria um novo registro na base de dados de aferição com dados enviados."
    )
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Aferição criada com sucesso!", content = @Content(schema = @Schema(implementation = AfericaoDTO.class))),
        @ApiResponse(responseCode = "400", description = "Dados inválidos.")
    })
    public AfericaoDTO insert(@org.springframework.web.bind.annotation.RequestBody AfericaoInsertDTO novaAfericao) {
        return afericaoService.insert(novaAfericao);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Recupera uma aferição por id", description = "Retorna os dados da aferição identificada pelo ID fornecido.")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Aferição encontrada", content = @Content(schema = @Schema(implementation = AfericaoDTO.class))),
        @ApiResponse(responseCode = "404", description = "Aferição não encontrada")
    })
    public AfericaoDTO getOne(@PathVariable long id) {
        return afericaoService.getOne(id);
    }

    @GetMapping
    @Operation(summary = "Lista todas as aferições", description = "Retorna uma lista (iterável) com todas as aferições cadastradas.")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Lista de aferições retornada", content = @Content(schema = @Schema(implementation = AfericaoDTO.class)))
    })
    public Iterable<AfericaoDTO> getAll() {
        return afericaoService.getAll();
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualiza uma aferição", description = "Atualiza os dados da aferição identificada pelo ID com os novos valores informados.")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Aferição atualizada com sucesso", content = @Content(schema = @Schema(implementation = AfericaoDTO.class))),
        @ApiResponse(responseCode = "400", description = "Dados inválidos."),
        @ApiResponse(responseCode = "404", description = "Aferição não encontrada")
    })
    public AfericaoDTO update(@PathVariable long id, @RequestBody AfericaoInsertDTO novosDados) {
        return afericaoService.update(id, novosDados);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Remove uma aferição", description = "Remove permanentemente a aferição identificada pelo ID fornecido.")
    @ApiResponses({
        @ApiResponse(responseCode = "204", description = "Aferição removida com sucesso"),
        @ApiResponse(responseCode = "404", description = "Aferição não encontrada")
    })
    public void remove(@PathVariable long id) {
        afericaoService.delete(id);
    }
}
