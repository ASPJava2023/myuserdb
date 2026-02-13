package com.asp.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.Set;

@Entity
@Data
public class UserEntity {

 @Id
 @GeneratedValue(strategy = GenerationType.IDENTITY)
private Integer userId;
private String name;
private String email;
private String pwd;
private Long phno;
private String pwdUpdated;

private LocalDateTime createdDate;
private LocalDateTime updatedDate;

@ManyToMany(fetch = FetchType.EAGER, cascade = CascadeType.ALL)
@JoinTable(name = "USER_ROLES",
        joinColumns = @JoinColumn(name = "USER_ID", referencedColumnName = "userId"),
        inverseJoinColumns = @JoinColumn(name = "ROLE_ID", referencedColumnName ="roleId"))
private Set<RoleEntity> roles;



}
