package co.egen.somch.registration.service;

import co.egen.somch.registration.dto.LookupEnumDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.*;
import org.springframework.stereotype.Service;
import javax.persistence.EntityManager;
import java.util.List;

@Service
@CacheConfig(cacheNames = "lookupCache")
public class LookupEnumService {

    private final EntityManager entityManager;

    @Autowired
    public LookupEnumService(EntityManager entityManager) {
        this.entityManager = entityManager;
    }
    
    public List<LookupEnumDto> getAllLookupEnum() {
        return null;
    }

}
