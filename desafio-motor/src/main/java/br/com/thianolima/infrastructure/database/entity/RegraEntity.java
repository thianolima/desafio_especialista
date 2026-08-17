package br.com.thianolima.infrastructure.database.entity;

import br.com.thianolima.core.model.Regra;
import br.com.thianolima.core.model.TipoTransacaoEnum;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
@Entity
@Table(name = "tb_regras")
@EntityListeners(AuditingEntityListener.class)
public class RegraEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "regra_id")
    private Long id;

    private String codigo;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_transacao")
    private TipoTransacaoEnum tipoTransacao;

    @Column(name = "ativo")
    private Boolean ativo;

    @Embedded
    private AcaoEntity acao;

    @Embedded
    private CondicaoEntity condicao;

    @Column(name = "excluido")
    private Boolean excluido;

    @CreatedDate
    @Column(name = "data_criacao", nullable = false, updatable = false)
    private LocalDateTime dataCriacao;

    @LastModifiedDate
    @Column(name = "data_alteracao")
    private LocalDateTime dataAlteracao;

    public RegraEntity(Regra regra) {
        this.id = regra.getId();
        this.codigo = regra.getCodigo();
        this.tipoTransacao = regra.getTipoTransacao();
        this.ativo = regra.getAtivo() != null ? regra.getAtivo() : true;
        this.excluido = false;

        if (regra.getAcao() != null) {
            this.acao = AcaoEntity.builder()
                    .tipo(regra.getAcao().getTipo())
                    .valor(regra.getAcao().getValor())
                    .build();
        }

        if (regra.getCondicao() != null) {
            this.condicao = CondicaoEntity.builder()
                    .valorMinimo(regra.getCondicao().getValorMinimo())
                    .valorMaximo(regra.getCondicao().getValorMaximo())
                    .emListaPermissiva(regra.getCondicao().getEmListaPermissiva())
                    .emListaRestritiva(regra.getCondicao().getEmListaRestritiva())
                    .build();
        }
    }

    public Regra toModel(){
        return new Regra(
                this.id,
                this.codigo,
                this.tipoTransacao,
                this.condicao.toModel(),
                this.acao.toModel(),
                this.ativo
        );
    }
}
