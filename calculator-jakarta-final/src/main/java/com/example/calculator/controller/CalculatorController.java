package com.example.calculator.controller;

import com.example.calculator.dto.CalcRequestDto;
import com.example.calculator.dto.CalcResponseDto;
import com.example.calculator.persistence.CalculationEntity;
import com.example.calculator.service.CalculatorService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/calc")
public class CalculatorController {
    private static final Logger logger = LoggerFactory.getLogger(CalculatorController.class);

    private final CalculatorService service;

    public CalculatorController(CalculatorService service) {
        this.service = service;
        logger.info("CalculatorController initialized");
    }

    @PostMapping("/add")
    public ResponseEntity<CalcResponseDto> add(@Valid @RequestBody CalcRequestDto req) {
        logger.info("Received add request: {} + {}", req.getIntA(), req.getIntB());
        CalculationEntity saved = service.performOperation("Add", req.getIntA(), req.getIntB());
        logger.debug("Add operation result: {}", saved.getResult());
        return ResponseEntity.ok(toDto(saved));
    }

    @PostMapping("/multiply")
    public ResponseEntity<CalcResponseDto> multiply(@Valid @RequestBody CalcRequestDto req) {
        logger.info("Received multiply request: {} * {}", req.getIntA(), req.getIntB());
        CalculationEntity saved = service.performOperation("Multiply", req.getIntA(), req.getIntB());
        logger.debug("Multiply operation result: {}", saved.getResult());
        return ResponseEntity.ok(toDto(saved));
    }

    @PostMapping("/divide")
    public ResponseEntity<CalcResponseDto> divide(@Valid @RequestBody CalcRequestDto req) {
        logger.info("Received divide request: {} / {}", req.getIntA(), req.getIntB());
        CalculationEntity saved = service.performOperation("Divide", req.getIntA(), req.getIntB());
        logger.debug("Divide operation result: {}", saved.getResult());
        return ResponseEntity.ok(toDto(saved));
    }

    private CalcResponseDto toDto(CalculationEntity e) {
        return new CalcResponseDto(e.getId(), e.getOperation(), e.getOperandA(), e.getOperandB(), e.getResult());
    }
}
