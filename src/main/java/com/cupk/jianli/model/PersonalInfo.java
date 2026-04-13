package com.cupk.jianli.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PersonalInfo {
    private String name;
    private String title;
    private String email;
    private String phone;
    private String location;
    private String github;
    private String linkedin;
    private String summary;
    private List<String> skills;
}