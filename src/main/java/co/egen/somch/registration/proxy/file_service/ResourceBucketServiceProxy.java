package co.egen.somch.registration.proxy.file_service;

import co.egen.somch.common.dto.FileInfoDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.multipart.MultipartFile;

@FeignClient(name="resource-service",
	fallbackFactory  = ResourceBucketServiceFallbackFactory.class,
	configuration = ResourceBucketServiceProxyConfiguration.class)
public interface ResourceBucketServiceProxy {
	
	@PostMapping(value = "/v1/resource-bucket", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	ResponseEntity<?>  employeeProfileImageSave(@RequestPart(value = "file") MultipartFile file,
	                          @RequestPart(value = "resourceBucketRequestDto") String resourceBucketRequestDtoStr);

	@PostMapping(value = "/v1/resource-bucket/get-file")
	byte[]  employeeProfileImageGet(@RequestBody FileInfoDto fileInfoDto);
}
