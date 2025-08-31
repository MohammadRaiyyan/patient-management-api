package com.pm.patient_service.mapper;

import com.pm.patient_service.dto.PatientRequestDTO;
import com.pm.patient_service.dto.PatientResponseDTO;
import com.pm.patient_service.model.Patient;

import java.time.LocalDate;

public class PatientMapper {
  public static PatientResponseDTO toDto(Patient patient){
    return new PatientResponseDTO(
            patient.getId().toString(),
            patient.getName(),
            patient.getEmail(),
            patient.getAddress(),
            patient.getDateOfBirth().toString()
    );
  }
  public static Patient toModel(PatientRequestDTO patientRequestDTO){
    Patient newPatient = new Patient();
    newPatient.setName(patientRequestDTO.name());
    newPatient.setEmail(patientRequestDTO.email());
    newPatient.setAddress(patientRequestDTO.address());
    newPatient.setDateOfBirth(LocalDate.parse(patientRequestDTO.dateOfBirth()));
    newPatient.setRegisteredDate(LocalDate.parse(patientRequestDTO.registeredDate()));
    return newPatient;
  }
}
