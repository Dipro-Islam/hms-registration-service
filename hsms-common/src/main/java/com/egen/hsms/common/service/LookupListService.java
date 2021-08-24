package com.egen.hsms.common.service;

import com.egen.hsms.common.dto.LookupListDto;
import com.egen.hsms.common.entity.LookupList;
import com.egen.hsms.common.repository.LookupListRepository;
import com.egen.hsms.common.repository.LookupRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

@Service
public class LookupListService {

    private final LookupRepository lookupRepository;
    private final LookupListRepository lookupListRepository;

    @Autowired
    public LookupListService(LookupRepository lookupRepository,
                             LookupListRepository lookupListRepository) {
        this.lookupRepository = lookupRepository;
        this.lookupListRepository = lookupListRepository;
    }

    public void saveLookupList(LookupListDto lookupListDto) {
        LookupList lookupList = new ModelMapper().map(lookupListDto, LookupList.class);
        lookupList.setId(null);
        lookupRepository.findById(lookupList.getLookupId())
                .orElseThrow(()-> new IllegalArgumentException(String
                        .format("Lookup not found with id [%s]", lookupList.getLookupId())));

        lookupList.setLookupListUid(UUID.randomUUID().toString());
        lookupListRepository.save(lookupList);
    }


    public LookupList getLookupListById(Long id) {
        return lookupListRepository.findById(id)
                .orElse(new LookupList());
    }

    public void updateLookupList(Long id, LookupListDto lookupListDto) {
        lookupListRepository.findById(id).ifPresent(lookupUpdate -> {
            lookupUpdate.setLookupListName(Objects.nonNull(lookupListDto.getLookupListName()) ?
                    lookupListDto.getLookupListName() : null);
            lookupUpdate.setLookupListDesc(Objects.nonNull(lookupListDto.getLookupListDesc()) ?
                    lookupListDto.getLookupListDesc() : null);
            lookupUpdate.setLookupId(Objects.nonNull(lookupListDto.getLookupId()) ?
                    lookupListDto.getLookupId() : null);
            lookupUpdate.setLookupListParentId(Objects.nonNull(lookupListDto.getLookupListParentId()) ?
                    lookupListDto.getLookupListParentId() : null);
            lookupUpdate.setSerialNo(Objects.nonNull(lookupListDto.getSerialNo()) ?
                    lookupListDto.getSerialNo() : null);
            lookupUpdate.setDefaultInd(Objects.nonNull(lookupListDto.getDefaultInd()) ?
                    lookupListDto.getDefaultInd() : null);
            lookupListRepository.save(lookupUpdate);
        });
    }


    public void deleteLookupList(Long id) {
        Optional<LookupList> lookupOptional = lookupListRepository.findById(id);
        if(!lookupOptional.isPresent()) {
            throw new IllegalArgumentException(String
                    .format("Lookup List not found with id %s", id));
        }
        lookupListRepository.deleteById(id);
    }

    public List<LookupList> getLookupList() {
        return lookupListRepository.findAll();
    }
}
