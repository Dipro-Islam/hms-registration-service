package co.egen.somch.registration.proxy.file_service;

import co.egen.somch.common.dto.FileInfoDto;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

@Component
public class ResourceBucketServiceFallbackFactory implements FallbackFactory<ResourceBucketServiceProxy> {
	
	@Autowired
	private ApiResponseEntityFactory responseFactory;
	
	@Override
	public ResourceBucketServiceProxy create(Throwable cause) {
		return new ResourceBucketServiceProxy() {
			
			public ResponseEntity<Object> employeeProfileImageSave(MultipartFile file, String resourceBucketRequestDtoStr) {
				cause.printStackTrace();
				//throw new RuntimeException("error");
				return responseFactory.errorResponse("Resource-service fallback ERROR", new Exception(cause));
			}
			
			public byte[] employeeProfileImageGet(FileInfoDto fileInfoDto) {
				cause.printStackTrace();
				return null;
			}
		};
	}
	
}
