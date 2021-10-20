package com.egen.hsms.common.proxy;

import com.egen.hsms.common.dto.FileInfoDto;
import com.egen.hsms.common.dto.PersonDto;
import com.egen.hsms.common.exception.NotFoundException;
import com.egen.hsms.common.model.ApiResponseEntityFactory;
import feign.hystrix.FallbackFactory;
import org.springframework.beans.factory.annotation.Autowired;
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
			
			public ResponseEntity<?> employeeProfileImageSave(MultipartFile file, String resourceBucketRequestDtoStr) {
				cause.printStackTrace();
				throw new RuntimeException("error");
			}
			
			public byte[] employeeProfileImageGet(FileInfoDto fileInfoDto) {
				return null;
			}
		};
	}
	
}
