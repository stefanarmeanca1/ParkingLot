package org.example.parkingLot.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "car_picture")
public class CarPicture
{
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Column(name = "id", nullable = false)
    private Long id;

    @NotBlank
    @Size(max = 255)
    @Column(name = "file_name", nullable = false, length = 255)
    private String fileName;

    @NotBlank
    @Size(max = 100)
    @Column(name = "file_type", nullable = false, length = 100)
    private String fileType;

    @NotEmpty
    @Lob
    @Column(name = "file_content", nullable = false)
    private byte[] fileContent;

    @NotNull
    @OneToOne
    @JoinColumn(name = "car_id", nullable = false, unique = true)
    private Car car;

    public Car getCar() { return car; }
    public void setCar(Car car) { this.car = car; }

    public byte[] getFileContent() { return fileContent; }
    public void setFileContent(byte[] fileContent) { this.fileContent = fileContent; }

    public String getFileType() { return fileType; }
    public void setFileType(String fileType) { this.fileType = fileType; }

    public String getFileName() { return fileName; }
    public void setFileName(String fileName) { this.fileName = fileName; }

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

}