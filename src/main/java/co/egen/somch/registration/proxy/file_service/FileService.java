package co.egen.somch.registration.proxy.file_service;


import co.egen.somch.registration.proxy.authorization_service.AuthorizationServiceProxy;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
@Slf4j
@RequiredArgsConstructor
public class FileService {
	
	private final AuthorizationServiceProxy authorizationServiceProxy;
	private final FileServiceProxy fileServiceProxy;
	
	public ResponseEntity<?> fileUpload(MultipartFile file, String fileTypeEnumKey) {
		return fileServiceProxy.employeeProfileImageSave(file, fileTypeEnumKey);
	}
	
	public byte[] getFile(String id, String fileTypeEnumKey) {
		return fileServiceProxy.employeeProfileImageGet(id, fileTypeEnumKey);
	}
}
