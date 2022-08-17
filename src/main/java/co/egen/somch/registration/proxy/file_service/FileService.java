package co.egen.somch.registration.proxy.file_service;


import co.egen.somch.common.dto.file_service.FileInfoDto;
import co.egen.somch.common.dto.file_service.FileInfoRequestDto;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.registration.proxy.authorization_service.AuthorizationServiceProxy;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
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
	
	public ResponseEntity<ApiResponse<FileInfoDto>> fileUpload(MultipartFile file, String fileCategoryEnumKey) {
		ObjectMapper objectMapper = new ObjectMapper();
		try {
			String fileInfoRequestDtoStr = objectMapper.writeValueAsString(new FileInfoRequestDto(fileCategoryEnumKey));
			return fileServiceProxy.fileUpload(file, fileInfoRequestDtoStr);
		} catch (JsonProcessingException e) {
			throw new RuntimeException("unexpected error");
		}
	}
	
	public byte[] getFile(String id, String fileTypeEnumKey) {
		try {
			return fileServiceProxy.fileDownload(id, fileTypeEnumKey);
		} catch (Exception e) {
			log.error("Cannot connect to file server !!!");
			return new byte[0];
		}
	}
}
