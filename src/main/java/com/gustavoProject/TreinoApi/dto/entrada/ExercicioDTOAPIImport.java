package com.gustavoProject.TreinoApi.dto.entrada;

import java.util.List;

public record ExercicioDTOAPIImport(
        String bodyPart,
        String equipment,
        String gifUrl,
        String id,
        String name,
        String target,
        String[] secondaryMuscles,
        String[] instruction,
        String description,
        String difficulty,
        String category){}
/*  "bodyPart": "string",
  "equipment": "string",
  "gifUrl": "string",
  "id": "string",
  "name": "string",
  "target": "string",
  "secondaryMuscles": [
    "string"
  ],
  "instructions": [
    "string"
  ],
  "description": "string",
  "difficulty": "string",
  "category": "string"*/