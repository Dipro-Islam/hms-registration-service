package co.egen.somch.registration.dto.projection;

public interface PatientQueueRoomStatusProjection {

    String getRoomName();

    Integer getInQueue();

    Integer getPrescribed();
}
