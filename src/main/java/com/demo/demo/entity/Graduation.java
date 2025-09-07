package com.demo.demo.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "Graduation")
public class Graduation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "S_id", nullable = false, length = 45)
    private String sId;

    @Column(name = "G_LB", nullable = false)
    private int gLb;

    @Column(name = "G_LB_S", nullable = false)
    private int gLbS;

    @Column(name = "G_CL", nullable = false)
    private int gCl;

    @Column(name = "G_CL_S", nullable = false)
    private int gClS;

    @Column(name = "G_ME", nullable = false)
    private int gMe;

    @Column(name = "G_ME_S", nullable = false)
    private int gMeS;

    @Column(name = "G_1major", nullable = false)
    private int g1major;

    @Column(name = "G_1major_S", nullable = false)
    private int g1majorS;

    @Column(name = "G_2major", nullable = false)
    private int g2major;

    @Column(name = "G_2major_S", nullable = false)
    private int g2majorS;

    @Column(name = "G_total", nullable = false)
    private int gTotal;

    @Column(name = "G_total_S", nullable = false)
    private int gTotalS;

    @Column(name = "G_option1", nullable = false)
    private int gOption1;

    @Column(name = "G_option1_S", nullable = false)
    private int gOption1S;

    @Column(name = "G_option2", nullable = false)
    private int gOption2;

    @Column(name = "G_option2_S", nullable = false)
    private int gOption2S;

    @Column(name = "G_option3", nullable = false)
    private int gOption3;

    @Column(name = "G_option3_S", nullable = false)
    private int gOption3S;

    @Column(name = "G_option4", nullable = false)
    private int gOption4;

    @Column(name = "G_option4_S", nullable = false)
    private int gOption4S;

    @Column(name = "G_option5", nullable = false)
    private int gOption5;

    @Column(name = "G_option5_S", nullable = false)
    private int gOption5S;

    // 추가된 필드
    @Transient
    private String requirement;

    @Transient
    private String status;
}
