package com.example.yt.Controller;

import com.example.yt.Dto.PatientRequestDto;
import com.example.yt.Dto.PatientResponseDto;
import com.example.yt.Service.PatientService;
import jakarta.validation.groups.Default;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/patients")
public class PatientController {

    @Autowired
    private PatientService patientService;

    @GetMapping()
    public ResponseEntity<List<PatientResponseDto>> getPatients(@RequestBody PatientResponseDto patientResponseDto){
        List<PatientResponseDto> patients = patientService.getPatients();
        return new ResponseEntity<>(patients, HttpStatus.OK);
    }

    @PostMapping("/create")
    public ResponseEntity<PatientResponseDto> createPatient(@RequestBody PatientRequestDto patientRequestDto){
        PatientResponseDto patient = patientService.createPatient(patientRequestDto);
        return new ResponseEntity<>(patient,HttpStatus.CREATED);

    }

    @PutMapping("/{id}")
    public ResponseEntity<PatientResponseDto> updatePatient(@PathVariable UUID id,
                                                            @Validated(Default.class) @RequestBody PatientRequestDto patientRequestDto){
        PatientResponseDto patientResponseDto = patientService.updatePatient(id, patientRequestDto);
        return new ResponseEntity<>(patientResponseDto,HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePatientById(@PathVariable UUID id){
        patientService.deletePatient(id);
        return ResponseEntity.noContent().build();
    }
}
