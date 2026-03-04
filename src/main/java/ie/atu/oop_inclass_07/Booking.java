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

    public Booking(LongBookingId,String cameraNumber,String studentEmail,
                   LocalDate bookingDate,LocalTime startHour,Integer durationHours)
    {
        this.bookingId=bookingId;
        this.cameraNumber=cameraNumber;
        this.studentEmail=studentEmail;
        this.bookingDate=bookingDate;
        this.startHour=startHour;
        this.durationHours=durationHours;
    }
}


