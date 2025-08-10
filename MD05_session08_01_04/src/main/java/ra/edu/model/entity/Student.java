package ra.edu.model.entity;

import jakarta.validation.constraints.*;
import jdk.jfr.DataAmount;
import lombok.*;
import org.springframework.stereotype.Component;
import ra.edu.model.validate.EmailValid;

import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Student {

    @NotNull
    private int id;
    @NotBlank
    private String name;
    @NotBlank
    @EmailValid
    private String email;
    @NotNull
    @Past
    private LocalDate dateOfBirth;
//    @NotBlank
//    private String imgUrl;


//    public int getId() {
//        return id;
//    }
//
//    public void setId(int id) {
//        this.id = id;
//    }
//
//    public String getName() {
//        return name;
//    }
//
//    public void setName(String name) {
//        this.name = name;
//    }
//
//    public String getEmail() {
//        return email;
//    }
//
//    public void setEmail(String email) {
//        this.email = email;
//    }
//
//    public LocalDate getDateOfBirth() {
//        return dateOfBirth;
//    }
//
//    public void setDateOfBirth(LocalDate dateOfBirth) {
//        this.dateOfBirth = dateOfBirth;
//    }
//
//    public String getImgUrl() {
//        return imgUrl;
//    }
//
//    public void setImgUrl(String imgUrl) {
//        this.imgUrl = imgUrl;
//    }
//
//    public Student() {
//    }
//
//    public Student(int id, String name, String email, LocalDate dateOfBirth, String imgUrl) {
//        this.id = id;
//        this.name = name;
//        this.email = email;
//        this.dateOfBirth = dateOfBirth;
//        this.imgUrl = imgUrl;
//    }
}
