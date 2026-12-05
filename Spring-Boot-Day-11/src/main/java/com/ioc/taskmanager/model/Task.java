package com.ioc.taskmanager.model;
import jakarta.persistence.*; import java.time.*;
@Entity @Table(name="tasks")
public class Task {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false,length=140) private String title;
 @Column(length=2000) private String description;
 @Enumerated(EnumType.STRING) @Column(nullable=false) private TaskStatus status;
 @Enumerated(EnumType.STRING) @Column(nullable=false) private TaskPriority priority;
 private LocalDate dueDate; private LocalDateTime createdAt; private LocalDateTime updatedAt;
 protected Task(){}
 public Task(String title,String description,TaskPriority priority,LocalDate dueDate){this.title=title;this.description=description;this.priority=priority;this.dueDate=dueDate;this.status=TaskStatus.TODO;this.createdAt=LocalDateTime.now();this.updatedAt=createdAt;}
 public void update(String title,String description,TaskStatus status,TaskPriority priority,LocalDate dueDate){this.title=title;this.description=description;this.status=status;this.priority=priority;this.dueDate=dueDate;this.updatedAt=LocalDateTime.now();}
 public Long getId(){return id;} public String getTitle(){return title;} public String getDescription(){return description;} public TaskStatus getStatus(){return status;} public TaskPriority getPriority(){return priority;} public LocalDate getDueDate(){return dueDate;} public LocalDateTime getCreatedAt(){return createdAt;} public LocalDateTime getUpdatedAt(){return updatedAt;}
}
