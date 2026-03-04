package ie.atu.oop_inclass_07;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;


public class Booking {
    private Long bookingId;

    @NotBlank(message = "Camera number is required")
    private String cameraNumber;

    @NotBlank(message = "Student number is required")
    private String studentEmail;

    @
}


