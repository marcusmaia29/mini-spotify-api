package insper.edu.aps.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.HashMap;
import java.util.Map;

// captura exceções lançadas nos services e retorna respostas HTTP adequadas
@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<Map<String, String>> handleRuntimeException(RuntimeException ex) {
        Map<String, String> erro = new HashMap<>();
        erro.put("erro", ex.getMessage());

        HttpStatus status = HttpStatus.BAD_REQUEST;

        // mapeia mensagens para status HTTP adequados
        String mensagem = ex.getMessage();
        if (mensagem != null && mensagem.contains("não encontrad")) {
            status = HttpStatus.NOT_FOUND;
        } else if (mensagem != null && mensagem.contains("Apenas o dono")) {
            status = HttpStatus.FORBIDDEN;
        } else if (mensagem != null && mensagem.contains("já está na playlist")) {
            status = HttpStatus.CONFLICT;
        }

        return new ResponseEntity<>(erro, status);
    }
}
