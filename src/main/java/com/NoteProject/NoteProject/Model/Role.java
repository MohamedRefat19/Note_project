package com.NoteProject.NoteProject.Model;

import jakarta.persistence.*;
import lombok.Data;


@Data
@Entity
@Table
public class Role {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name ;
}