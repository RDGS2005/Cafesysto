package ec.edu.cafeteria.config;

import ec.edu.cafeteria.usuarios.controlador.ContextoAutenticadoResolver;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.method.support.HandlerMethodArgumentResolver;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.util.List;

/**
 * Configuración MVC compartida por los controladores REST de Cafesysto.
 *
 * <p>Registra los resolutores de argumentos HTTP utilizados por la aplicación.
 * En particular, permite obtener el contexto autenticado a partir de la solicitud
 * sin declarar manualmente los encabezados o parámetros en cada controlador.</p>
 *
 * @version 1.0
 * @since 1.0.0
 */
@Configuration
public class WebConfig implements WebMvcConfigurer {

    private final ContextoAutenticadoResolver contextoResolver;

    /**
     * Crea la configuración MVC con el resolutor del contexto autenticado.
     *
     * @param contextoResolver componente encargado de interpretar la autenticación
     *                         de cada solicitud HTTP
     * @version 1.0
     * @since 1.0.0
     */
    public WebConfig(ContextoAutenticadoResolver contextoResolver) {
        this.contextoResolver = contextoResolver;
    }

    /**
     * Añade el resolutor de contexto autenticado a la cadena de resolución
     * de argumentos de Spring MVC.
     *
     * @param resolvers lista compartida de resolutores que se configura para los controladores
     * @version 1.0
     * @since 1.0.0
     */
    @Override
    public void addArgumentResolvers(List<HandlerMethodArgumentResolver> resolvers) {
        resolvers.add(contextoResolver);
    }
}
