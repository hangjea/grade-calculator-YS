package com.demo.demo.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "Report")
public class Report {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "R_ID", nullable = false)
    private Integer rid;

    @Column(name = "S_iD")
    private Integer sId;

    @Size(max = 45)
    @Column(name = "R_semester", length = 45)
    private String rSemester;

    @Size(max = 45)
    @Column(name = "R_code", length = 45)
    private String rCode;

    @Size(max = 45)
    @Column(name = "R_score", length = 45)
    private String rScore;

    @Size(max = 45)
    @Column(name = "R_name", length = 45)
    private String rName;

    @Size(max = 45)
    @Column(name = "R_type", length = 45)
    private String rType;

    @Column(name = "R_credits")
    private Float rCredits;

}