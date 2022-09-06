package co.egen.somch.registration.common;

import co.egen.somch.common.confiq.TransformationConfig;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.util.Arrays;
import java.util.List;

import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
class Student{
    private Integer id;
    private String name;
}


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
class StudentDto{
    private Integer id;
    private String name;
}

@SpringBootTest
@ActiveProfiles("local")
class TransformationConfigTest {

    @Autowired
    TransformationConfig transformationConfig;

    @Test
    void modelMapper() {
    }

    @Test
    void singleObj() {
        //transformationConfig.modelMapper().map();
        StudentDto studentDto = transformationConfig.modelMapper()
                .map(new Student(1,"name 1"), StudentDto.class);


        assertThat(studentDto.getId(), is(equalTo(1)));
    }

    @Test
    void listObj() {

        List<StudentDto> studentDtoList =
                Arrays.asList(
                        transformationConfig.modelMapper().map(
                                List.of(
                                        new Student(1,"name 1"),
                                        new Student(2,"name 2")
                                ), StudentDto[].class));

        assertThat(studentDtoList.get(0).getId(), is(equalTo(1)));

    }
}