package com.asp.entity;

import jakarta.persistence.*;

@Entity
public class RoleEntity {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Integer roleId;

    @Column
    private String name;
}
