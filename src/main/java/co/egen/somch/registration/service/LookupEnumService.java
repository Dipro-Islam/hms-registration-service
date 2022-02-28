package co.egen.somch.registration.service;

import co.egen.somch.registration.dto.LookupEnumDto;
import co.egen.somch.registration.enums.LookupEnum;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.*;
import org.springframework.stereotype.Service;
import javax.persistence.EntityManager;
import java.util.List;
import java.util.stream.Collectors;

@Service
@CacheConfig(cacheNames = "lookupCache")
public class LookupEnumService {

    private final EntityManager entityManager;

    @Autowired
    public LookupEnumService(EntityManager entityManager) {
        this.entityManager = entityManager;
    }
    
    public List<LookupEnumDto> getAllLookupEnum() {
        return LookupEnum.getEnumListWithKeyAndValue().stream()
            .map(le -> { return new LookupEnumDto()
                .setLookupKey(le.getValue0())
                .setLookupName(le.getValue1());
            })
            .collect(Collectors.toList());
        
    }

}
