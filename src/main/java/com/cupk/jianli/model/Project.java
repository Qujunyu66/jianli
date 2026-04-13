package com.cupk.jianli.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Project {
    private String title;
    private String period;
    private String role;
    private String description;
    private List<String> technologies;
    private List<String> responsibilities;
}