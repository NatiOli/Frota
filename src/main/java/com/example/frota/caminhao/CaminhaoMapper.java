package com.example.frota.caminhao;

import com.example.frota.marca.Marca;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface CaminhaoMapper {

    @Mapping(target = "marcaId", source = "marca.id")
    AtualizacaoCaminhao toAtualizacaoDto(Caminhao caminhao);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "marca", source = "marcaId", qualifiedByName = "idToMarca")
    Caminhao toEntityFromAtualizacao(AtualizacaoCaminhao dto);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "marca", source = "marcaId", qualifiedByName = "idToMarca")
    void updateEntityFromDto(AtualizacaoCaminhao dto, @MappingTarget Caminhao caminhao);

    @Named("idToMarca")
    default Marca idToMarca(Long marcaId) {
        if (marcaId == null) return null;
        Marca marca = new Marca();
        marca.setId(marcaId);
        return marca;
    }
}
