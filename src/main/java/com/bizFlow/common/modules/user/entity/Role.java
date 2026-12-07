package com.bizFlow.common.modules.user.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity //මේක JPA Entity එකක් බව හඳුන්වනවා
@Table(name = "roles") //Database table එක සඳහන් කරනවා
@Getter //Getters සහ Setters generate කරනවා
@Setter
@NoArgsConstructor //Empty constructor එක generate කරනවා
public class Role {

    @Id //Primary Key එක
    @GeneratedValue(strategy = GenerationType.IDENTITY) //ID එක auto-generate කරනවා
    private Long id;

    @Column(nullable = false, unique = true, length = 50)//Database column එක configure කරනවා
    private String name;

    @Column(name = "created_at", nullable = false, insertable = false, updatable = false)
    private LocalDateTime createdAt;
}