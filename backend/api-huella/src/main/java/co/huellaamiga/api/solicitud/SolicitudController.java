package co.huellaamiga.api.solicitud;

import co.huellaamiga.api.auth.NoAutenticadoException;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/solicitudes")
public class SolicitudController {

    private final SolicitudServicio servicio;

    public SolicitudController(SolicitudServicio servicio) {
        this.servicio = servicio;
    }

    @GetMapping
    public List<SolicitudRegistrada> listar(@AuthenticationPrincipal Jwt token) {
        return servicio.listar(correoDelToken(token));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public SolicitudRegistrada registrar(@RequestBody SolicitudAdopcion solicitud, @AuthenticationPrincipal Jwt token) {
        return servicio.registrar(solicitud, correoDelToken(token));
    }

    @DeleteMapping("/{codigo}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void retirar(@PathVariable String codigo, @AuthenticationPrincipal Jwt token) {
        servicio.retirar(codigo, correoDelToken(token));
    }

    private static String correoDelToken(Jwt token) {
        if (token == null || token.getSubject() == null || token.getSubject().isBlank()) {
            throw new NoAutenticadoException("Tu sesión no es válida. Ingresa de nuevo.");
        }
        return token.getSubject();
    }
}
