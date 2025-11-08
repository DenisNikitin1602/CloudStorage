package ru.netology.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Data
@Table(name = "Files")
@Entity
public class FileEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String filename;
    private String type;

    @Lob
    private byte[] data;

    @CreationTimestamp
    @Column(name = "upload_time")
    LocalDateTime uploadTime;


    public FileEntity(String filename, String type, byte[] data) {
        this.filename = filename;
        this.type = type;
        this.data = data;
    }


}
