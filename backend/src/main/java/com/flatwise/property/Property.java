package com.flatwise.property;
import jakarta.persistence.*;
@Entity @Table(name="properties")
public class Property {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false) private String title;
 @Column(nullable=false) private String city;
 @Column(nullable=false) private String area;
 @Column(nullable=false,length=1200) private String description;
 @Column(nullable=false) private int pricePerNight;
 @Column(nullable=false) private int maxGuests;
 private String imageUrl;
 @Column(nullable=false) private String hostName;
 @Column(nullable=false) private String hostPhone;
 @Column(nullable=false) private boolean active=true;
 protected Property(){}
 public Property(String title,String city,String area,String description,int pricePerNight,int maxGuests,String imageUrl,String hostName,String hostPhone){this.title=title;this.city=city;this.area=area;this.description=description;this.pricePerNight=pricePerNight;this.maxGuests=maxGuests;this.imageUrl=imageUrl;this.hostName=hostName;this.hostPhone=hostPhone;}
 public Long getId(){return id;} public String getTitle(){return title;} public String getCity(){return city;} public String getArea(){return area;} public String getDescription(){return description;} public int getPricePerNight(){return pricePerNight;} public int getMaxGuests(){return maxGuests;} public String getImageUrl(){return imageUrl;} public String getHostName(){return hostName;} public String getHostPhone(){return hostPhone;} public boolean isActive(){return active;}
}
