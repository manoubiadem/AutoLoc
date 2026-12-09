package tn.esprit.autoloc.web.mapper;
import org.mapstruct.*;
import java.util.List;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.web.dto.*;
@Mapper(componentModel = "spring")
public interface AgenceMapper {
    AgenceResponse toDto(Agence agence);
    List<AgenceResponse> toDto(List<Agence> agences);
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "nom", source = "nom")
    @Mapping(target = "ville", source = "ville")
    @Mapping(target = "adresse", source = "adresse")
    @Mapping(target = "telephone", source = "telephone")
    Agence toEntity(AgenceRequest request);
}
