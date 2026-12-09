package org.parkinglot.parkinglot.common;

public class CarPictureDTO
{
    Long id;
    String fileName;
    String fileType;
    byte[] fileContent;

    public CarPictureDTO
            (Long id,
             String fileName,
             String fileType,
             byte[] fileContent)
    {
        this.fileName = fileName;
        this.fileType = fileType;
        this.fileContent = fileContent;
        this.id = id;
    }

    public Long getId() { return id; }
    public String getFileName() { return fileName; }
    public String getFileType() { return fileType; }
    public byte[] getFileContent() { return fileContent; }
}
