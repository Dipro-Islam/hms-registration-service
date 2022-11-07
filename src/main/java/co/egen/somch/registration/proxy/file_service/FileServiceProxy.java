package co.egen.somch.registration.proxy.file_service;

import co.egen.somch.common.dto.file_service.FileInfoDto;
import co.egen.somch.common.feign.RegistrationMicroServiceUsingFeignApi;
import co.egen.somch.common.model.ApiResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.multipart.MultipartFile;

@FeignClient(name="file-service",
	fallbackFactory  = FileServiceFallbackFactory.class,
	configuration = FileServiceProxyConfiguration.class)
public interface FileServiceProxy {

	@PostMapping(value = RegistrationMicroServiceUsingFeignApi.FileServiceProxyFileUpload, consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	ResponseEntity<ApiResponse<FileInfoDto>>  fileUpload(
		@RequestPart(value = "file") MultipartFile file,
		@RequestPart(value = "fileInfoRequestDtoStr") String fileInfoRequestDtoStr);

	/*@PostMapping(value = "/v1/resource-bucket/get-file")
	byte[]  employeeProfileImageGet(@RequestBody FileInfoDto fileInfoDto);*/

	@PostMapping(value = RegistrationMicroServiceUsingFeignApi.FileServiceProxyFileDownload)
	byte[]  fileDownload(@RequestParam String fileId);
}
