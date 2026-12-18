package ec.edu.cafeteria.usuarios.servicio;

import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Almacén de sesiones en memoria, suficiente para el esqueleto.
 * Se pierde al reiniciar y no tiene vencimiento: reemplazar por JWT o Spring
 * Session si se necesita.
 * @version 1.0
 * @since 1.0.0
 */
@Service
public class SesionService {

    private final Map<String, ContextoAutenticado> sesiones = new ConcurrentHashMap<>();

    /**
     * Ejecuta abrir.
     *
     * @version 1.0
     * @since 1.0.0
     */
    public String abrir(ContextoAutenticado contexto) {
        String token = UUID.randomUUID().toString();
        sesiones.put(token, contexto);
        return token;
    }

    public Optional<ContextoAutenticado> obtener(String token) {
        return Optional.ofNullable(sesiones.get(token));
    }

    /**
     * Ejecuta cerrar.
     *
     * @version 1.0
     * @since 1.0.0
     */
    public void cerrar(String token) {
        sesiones.remove(token);
    }
}
