package com.gustavoProject.TreinoApi.exception.modelErr;

import java.time.LocalDateTime;

public record ErroResponse(LocalDateTime timestamp, Integer status, String message, String metodoHttp, String caminhoEndpoint, String parametrosDaUrl) {
}
