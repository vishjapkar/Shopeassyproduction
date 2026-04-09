package com.shopeasy.shopeasy.user;
import com.shopeasy.shopeasy.common.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

import javax.management.relation.Role;

@Entity
@Table(name = "Users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User extends BaseEntity{
    @Column(nullable = false)
    private String name;

    @Column(nullable = false,unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role= Role.CUSTOMER;

    public enum Role{
        CUSTOMER,ADMIN

    }



}
