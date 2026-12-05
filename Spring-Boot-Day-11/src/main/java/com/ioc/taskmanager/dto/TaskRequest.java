package com.ioc.taskmanager.dto;
import com.ioc.taskmanager.model.*; import jakarta.validation.constraints.*; import java.time.LocalDate;
public record TaskRequest(@NotBlank String title,String description,@NotNull TaskStatus status,@NotNull TaskPriority priority,LocalDate dueDate){}
