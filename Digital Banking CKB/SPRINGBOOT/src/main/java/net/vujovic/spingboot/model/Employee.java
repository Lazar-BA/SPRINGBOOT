package net.vujovic.spingboot.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name="employees")
public class Employee {

    @Id //Anotacija za primarni kljuc (primary key) entiteta
    @GeneratedValue(strategy = GenerationType.IDENTITY) //primary key generation strategy
    private long id;

    @Column(name="first_name", nullable = false)
    private String firstName;

    @Column(name="last_name")
    private String lastName;

    @Column(name="email")
    private String email;
}