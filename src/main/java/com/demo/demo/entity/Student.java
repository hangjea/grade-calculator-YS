package com.demo.demo.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "Student")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @Size(max = 45)
    @Column(name = "S_id", nullable = false, length = 45)
    private String sId;

    @NotNull
    @Size(max = 45)
    @Column(name = "S_password", nullable = false, length = 45)
    private String sPassword;

    @NotNull
    @Size(max = 45)
    @Column(name = "S_name", nullable = false, length = 45)
    private String sName;

    @Size(max = 45)
    @NotNull
    @Column(name = "S_major2", nullable = false, length = 45)
    private String sMajor2;

    @Size(max = 45)
    @NotNull
    @Column(name = "S_major1", nullable = false, length = 45)
    private String sMajor1;

    @NotNull
    @Column(name = "S_majorStatus", nullable = false) //이름 추가
    private Integer sMajorStatus;

    @NotNull
    @Column(name = "S_EN", nullable = false)
    private Boolean sEn;

    @NotNull
    @Column(name = "S_IF", nullable = false)
    private Boolean sIf;

    @NotNull
    @Column(name = "S_upload", nullable = false)
    private Integer sUpload = 0; // Default value set to 0


    public void setPassword(String newPassword) {
         this.sPassword = newPassword;
    }

    public String getPassword() {
         return sPassword;
    }

}
