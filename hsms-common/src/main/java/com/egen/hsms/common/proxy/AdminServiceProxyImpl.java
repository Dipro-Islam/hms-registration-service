package com.egen.hsms.common.proxy;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import com.egen.hsms.common.entity.User;
import com.egen.hsms.common.entity.UserRoom;
import com.egen.hsms.common.model.ApiResponseEntityFactory;
import com.egen.hsms.common.model.UserAttribute;
import com.egen.hsms.common.repository.GrantServiceUnitRepository;
import com.egen.hsms.common.repository.UserRoomRepository;
import lombok.extern.slf4j.Slf4j;

@Service
@Transactional
@Slf4j
public class AdminServiceProxyImpl {
	
	private final AdminServiceProxy adminServiceProxy;
	private final GrantServiceUnitRepository grantServiceUnitRepository;
	private final UserRoomRepository userRoomRepository;
	
	@Autowired
	public AdminServiceProxyImpl(AdminServiceProxy adminServiceProxy,
								 GrantServiceUnitRepository grantServiceUnitRepository,
								 UserRoomRepository userRoomRepository
								 ) {
		this.adminServiceProxy = adminServiceProxy;
		this.grantServiceUnitRepository = grantServiceUnitRepository;
		this.userRoomRepository = userRoomRepository;
	}
	
	
	@SuppressWarnings({"rawtypes", "unchecked"})
	public void updateUserRoomAttribute(User user) {

        List<UserRoom> rooms = userRoomRepository.findAllByUserAndStatus(user, 1);
        Set<String> roomstr = rooms.stream().map(o -> o.getRoom().getRoomUid())
                .collect(Collectors.toSet());

        UserAttribute attr = new UserAttribute();
        attr.setEmailAddress(user.getEmail());
        attr.setKeycloakUserId(user.getKeycloakUserId());
        attr.setRooms(roomstr);
        ResponseEntity<Object> response = adminServiceProxy.updateUserInof(attr);
        LinkedHashMap<String, Object> apires = (LinkedHashMap) response.getBody();
        log.info("User information update for id {}", apires.get(ApiResponseEntityFactory.MESSAGE));

    }
	
	@SuppressWarnings({ "unchecked", "rawtypes" })
	public void updateUserDepartmentAttribute(User user) {
    	
    	Set<String> units = grantServiceUnitRepository.findAllByUserIdAndStatus(user.getId(), 1)
    													.stream().distinct().map(mapper->mapper.getServiceUnitName().trim())
    													.collect(Collectors.toSet());;
    	UserAttribute attr = new UserAttribute();
    	attr.setEmailAddress(user.getEmail());
    	attr.setKeycloakUserId(user.getKeycloakUserId());
    	attr.setServiceUnit(units);
    	ResponseEntity<Object> response = adminServiceProxy.updateUserInof(attr);
    	LinkedHashMap<String, Object> apires = (LinkedHashMap) response.getBody();
    	log.info("User information update for id {}", apires.get(ApiResponseEntityFactory.MESSAGE));
    }

}
