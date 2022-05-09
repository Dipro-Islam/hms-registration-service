package co.egen.somch.registration.proxy.file_service;

import co.egen.somch.common.dto.file_service.FileInfoDto;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

@Component
public class FileServiceFallbackFactory implements FallbackFactory<FileServiceProxy> {
	
	@Autowired
	private ApiResponseEntityFactory responseFactory;
	
	@Override
	public FileServiceProxy create(Throwable cause) {
		return new FileServiceProxy() {
			
			public ResponseEntity<ApiResponse<FileInfoDto>> fileUpload(MultipartFile file, String resourceBucketRequestDtoStr) {
				cause.printStackTrace();
				return responseFactory.errorResponse("Employee profile image save error");
			}
			
			@Override
			public byte[] fileDownload(String id, String fileTypeEnumKey) {
				return new byte[0];
			}
			
			public byte[] employeeProfileImageGet(FileInfoDto fileInfoDto) {
				cause.printStackTrace();
				throw new RuntimeException("Employee profile image get error");
			}
		};
	}
	
}
