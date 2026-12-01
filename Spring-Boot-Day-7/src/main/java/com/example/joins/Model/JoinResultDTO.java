package com.example.joins.Model;

import lombok.Data;
import java.util.List;

@Data
public class JoinResultDTO {
    private String id;
    private String name;
    private String email;
    private String departmentId;
    private List<Department> department;
}
