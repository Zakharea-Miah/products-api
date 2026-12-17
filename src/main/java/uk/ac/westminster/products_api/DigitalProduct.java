package uk.ac.westminster.products_api;

public class DigitalProduct extends Product{

    private String downloadUrl;
    private double fileSizeMB;

    public DigitalProduct() {

    }

    public DigitalProduct(Long id, String name, double price,
                          String downloadUrl, double fileSizeMB) {
        super(id, name, price);  //Must be the first statement
        this.downloadUrl = downloadUrl;
        this.fileSizeMB = fileSizeMB;
    }

    public String getDownloadUrl() {return downloadUrl; }
    public double getFileSizeMB() {return fileSizeMB;}

    public void setDownloadUrl (String downloadUrl){
        this.fileSizeMB = fileSizeMB;

    }
}
