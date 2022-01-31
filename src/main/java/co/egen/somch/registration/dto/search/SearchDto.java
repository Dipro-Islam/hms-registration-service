package co.egen.somch.registration.dto.search;

import lombok.Data;

@Data
public class SearchDto {

    private String searchTerm;
    private int page = 0;
    private int size = 10;
}
