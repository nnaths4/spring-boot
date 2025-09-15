package com.okbutskincare.tienda.service.impl;

import com.okbutskincare.tienda.model.LogAcciones;
import com.okbutskincare.tienda.model.Empleado;
// importo las entidades que tienen que ver en el service
import com.okbutskincare.tienda.repository.LogAccionesRepository;
import com.okbutskincare.tienda.service.LogAccionesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
// importo los tipos de datos que hay en la entidad

@Service
// indica que esta clase es un servicio
public class LogAccionesServiceImpl implements LogAccionesService {
    // indica que esta clase implementa la interfaz correspondiente

    @Autowired
    // para inyectar dependencias del Repository
    private LogAccionesRepository logAccionesRepository;

    // Métodos CRUD
    @Override
    public LogAcciones guardar(LogAcciones log) {
        return logAccionesRepository.save(log);
    }

    @Override
    public Optional<LogAcciones> buscarPorId(Long id) {
        return logAccionesRepository.findById(id);
    }

    @Override
    public List<LogAcciones> listarTodos() {
        return logAccionesRepository.findAll();
    }

    @Override
    public void eliminar(Long id) {
        logAccionesRepository.deleteById(id);
    }

    @Override
    public List<LogAcciones> buscarPorEmpleado(Empleado empleado) {
        return logAccionesRepository.findByEmpleado(empleado);
    }

    @Override
    public List<LogAcciones> buscarPorFechas(LocalDateTime inicio, LocalDateTime fin) {
        return logAccionesRepository.findByFechaBetween(inicio, fin);
    }

    @Override
    public List<LogAcciones> buscarPorEmpleadoYFechas(Long idEmpleado, LocalDateTime inicio, LocalDateTime fin) {
        return logAccionesRepository.buscarPorEmpleadoYFechas(idEmpleado, inicio, fin);
    }

    @Override
    public List<LogAcciones> buscarPorAccion(String keyword) {
        return logAccionesRepository.findByAccionContainingIgnoreCase(keyword);
    }
}
