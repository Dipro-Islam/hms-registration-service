package co.egen.somch.registration.repository;

import co.egen.somch.registration.entity.LookupDetail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LookupDetailRepository extends JpaRepository<LookupDetail, String> {
    

    /*@Query(value = "select ls.* from ssa_lookuplist ls " +
            "join ssa_lookup l on l.lookup_pk_óno=ls.lookup_pk_no\n" +
            "where l.lookup_uid=:uid", nativeQuery = true)
    List<LookupDetail> getListByUid(@Param("uid") String uid);

    List<LookupDetail> findAllByStatus(Integer status);

    List<LookupDetail> findAllByLookupListParentId(Long parentId);

    List<LookupDetail> findAllByLookupListParentIdAndStatus(Long parentId, Integer status);*/


}
