package com.example.yt.Mapper;

import com.example.yt.Dto.PatientRequestDto;
import com.example.yt.Dto.PatientResponseDto;
import com.example.yt.Entity.Patient;

import java.time.LocalDate;

public class PatientMapper {

    public static PatientResponseDto toDto(Patient patient){
        PatientResponseDto patientDto = new PatientResponseDto();
        patientDto.setId(patient.getId().toString());
        patientDto.setName(patient.getName());
        patientDto.setAddress(patient.getAddress());
        patientDto.setEmail(patient.getEmail());
        patientDto.setDateOfBirth(String.valueOf(patient.getDateOfBirth()));
        return patientDto;
    }

    public static Patient toModel(PatientRequestDto patientRequestDto){
    Patient patient = new Patient();
    patient.setName(patientRequestDto.getName());
    patient.setEmail(patientRequestDto.getEmail());
    patient.setAddress(patientRequestDto.getAddress());
    patient.setDateOfBirth(LocalDate.parse(patientRequestDto.getDateOfBirth()));
    patient.setRegisterDate(LocalDate.parse(patientRequestDto.getRegisterDate()));
    return patient;
    }

}
