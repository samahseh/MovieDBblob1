package com.example.moviedbblob1;

public class Movie {
    private String code;
    private String name;
    private String rate;
    private String year;
    private String DTime;
    //private String imageUri; // או imagePath
    private byte[] imageUri; //  כמובן שגם נשנה בפעולות- במקום String

    public Movie(String code, String name, String rate, String year, String DTime,byte[] imageUri) {
        this.code = code;
        this.name = name;
        this.rate = rate;
        this.year = year;
        this.DTime = DTime;
        this.imageUri = imageUri;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRate() {
        return rate;
    }

    public void setRate(String rate) {
        this.rate = rate;
    }

    public String getYear() {
        return year;
    }

    public void setYear(String year) {
        this.year = year;
    }

    public String getDTime() {
        return DTime;
    }

    public void setDTime(String DTime) {
        this.DTime = DTime;
    }
    public byte[] getImage() { return imageUri; }
    public void setImageUri(byte[] imageUri) { this.imageUri = imageUri; }

    @Override
    public String toString() {
        return "Movie{" +
                "code='" + code + '\n' +
                ", name='" + name + '\n' +
                ", rate='" + rate + '\n' +
                ", year='" + year + '\n' +
                ", DTime='" + DTime + '\n' +
                ", ImageUri='" + imageUri + '\n' +
                '}';
    }
}
