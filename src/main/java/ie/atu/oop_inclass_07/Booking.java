package ie.atu.oop_inclass_07;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.time.LocalTime;

public class Booking {
    private Long bookingId;

    @NotBlank(message = "Camera number is required")
    private String cameraNumber;

    @NotBlank(message = "Student number is required")
    private String studentEmail;

    @NotNull(message="Boooking date is required")
    @Future(message ="Booking date must be in the future")
    private LocalDate bookingDate;

    @NotNull(message = "Start hour is required")
    private LocalTime startHour;

    @NotNull(message = "Duration is required")
    private Integer durationHours;

    public Booking(){}

    public Booking(Long BookingId,String cameraNumber,String studentEmail,
                   LocalDate bookingDate,LocalTime startHour,Integer durationHours)
    {
        this.bookingId=bookingId;
        this.cameraNumber=cameraNumber;
        this.studentEmail=studentEmail;
        this.bookingDate=bookingDate;
        this.startHour=startHour;
        this.durationHours=durationHours;
    }
    public Long getBookingId() {return bookingId;}
    public void setBookingId(Long bookingId) {this.bookingId = bookingId;}

    public String getCameraNumber() {return cameraNumber;}
    public void setCameraNumber(String cameraNumber) {this.cameraNumber = cameraNumber;}

    public String getStudentEmail() {return studentEmail;}
    public void setStudentEmail(String studentEmail) {this.studentEmail = studentEmail;}

    public LocalDate getBookingDate() {return bookingDate;}
    public void setBookingDate(LocalDate bookingDate) {this.bookingDate = bookingDate;}

    public LocalTime getStartHour() {return startHour;}
    public void setStartHour(LocalTime startHour) {this.startHour = startHour;}

    public Integer getDurationHours() {return durationHours;}
    public void setDurationHours(Integer durationHours) {this.durationHours = durationHours;}
}


