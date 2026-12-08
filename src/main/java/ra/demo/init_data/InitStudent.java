package ra.demo.init_data;

import lombok.AllArgsConstructor;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import ra.demo.model.entity.Student;
import ra.demo.repository.StudentRepository;

import java.time.LocalDate;
import java.util.List;

@Component
@AllArgsConstructor
public class InitStudent implements CommandLineRunner {
	private final StudentRepository studentRepository;

    @Override
    public void run(String... args) throws Exception {
        List<Student> students = List.of(
                new Student(null,"Nguyễn Văn Cường",true, LocalDate.of(2000,1,2),"Ninh Bình","Cntt1"),
                new Student(null,"Nguyễn Văn Cường",true, LocalDate.of(2000,1,2),"Ninh Bình","Cntt1"),
                new Student(null,"Nguyễn Văn Cường",true, LocalDate.of(2000,1,2),"Ninh Bình","Cntt1"),
                new Student(null,"Nguyễn Văn Cường",true, LocalDate.of(2000,1,2),"Ninh Bình","Cntt1"),
                new Student(null,"Nguyễn Văn Cường",true, LocalDate.of(2000,1,2),"Ninh Bình","Cntt1")
        );
        studentRepository.saveAll(students);

    }
}
