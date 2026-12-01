package br.com.toquerendo.dto.output;

import br.com.toquerendo.entity.IntencaoCompra;
import br.com.toquerendo.entity.Localizacao;
import br.com.toquerendo.entity.Usuario;
import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class BanhistaComIntencoesOutputDto {

    @Schema(description = "Identificador do usuário banhista", example = "1")
    private Long idUsuario;

    @Schema(description = "Nome do usuário banhista", example = "Maria Turista")
    private String nomeUsuario;

    private String urlFotoPerfil;

    private BigDecimal latitude;

    private BigDecimal longitude;

    @Schema(description = "Intenções de compra do banhista compatíveis com os produtos ativos do vendedor logado")
    private List<IntencaoCompraOutputDto> intencoesCompra;

    public static BanhistaComIntencoesOutputDto fromEntities(Usuario usuario, Localizacao loc, List<IntencaoCompra> intencoesCompra) {
        return BanhistaComIntencoesOutputDto.builder()
                .idUsuario(usuario.getId())
                .nomeUsuario(usuario.getNome())
                .urlFotoPerfil(usuario.getUrlFoto())
                .latitude(loc.getLatitude())
                .longitude(loc.getLongitude())
                .intencoesCompra(intencoesCompra.stream()
                        .map(IntencaoCompraOutputDto::fromEntity)
                        .toList())
                .build();
    }
}
