package com.flatwise.booking;
import com.flatwise.property.Property; import jakarta.persistence.*; import java.time.*; import java.util.UUID;
@Entity @Table(name="bookings") public class Booking {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false,unique=true,length=20) private String reference;
 @ManyToOne(optional=false) private Property property;
 @Column(nullable=false) private String guestName,guestEmail,guestPhone;
 @Column(nullable=false) private LocalDate checkIn,checkOut;
 @Column(nullable=false) private int guests,totalAmount;
 @Column(nullable=false) private String bookingStatus,paymentStatus;
 @Column(nullable=false) private Instant createdAt;
 protected Booking(){}
 public Booking(Property p,String name,String email,String phone,LocalDate in,LocalDate out,int guests,int total){reference="FW"+UUID.randomUUID().toString().replace("-","").substring(0,12).toUpperCase();property=p;guestName=name;guestEmail=email;guestPhone=phone;checkIn=in;checkOut=out;this.guests=guests;totalAmount=total;bookingStatus="PENDING_PAYMENT";paymentStatus="PENDING";createdAt=Instant.now();}
 public void demoPaid(){paymentStatus="SUCCESS";bookingStatus="CONFIRMED";} public void demoFailed(){paymentStatus="FAILED";bookingStatus="PAYMENT_FAILED";}
 public String getReference(){return reference;} public Property getProperty(){return property;} public String getGuestName(){return guestName;} public String getGuestEmail(){return guestEmail;} public String getGuestPhone(){return guestPhone;} public LocalDate getCheckIn(){return checkIn;} public LocalDate getCheckOut(){return checkOut;} public int getGuests(){return guests;} public int getTotalAmount(){return totalAmount;} public String getBookingStatus(){return bookingStatus;} public String getPaymentStatus(){return paymentStatus;}
}
