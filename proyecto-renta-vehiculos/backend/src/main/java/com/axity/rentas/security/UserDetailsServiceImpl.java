package com.axity.rentas.security;

import com.axity.rentas.modelo.Empleado;
import com.axity.rentas.repository.EmpleadoRepository;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    private final EmpleadoRepository empleadoRepository;

    public UserDetailsServiceImpl(EmpleadoRepository empleadoRepository) {
        this.empleadoRepository = empleadoRepository;
    }

    @Transactional(readOnly = true)
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Empleado empleado = empleadoRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Empleado no encontrado: " + username));
        if (!empleado.getActivo()) {
            throw new UsernameNotFoundException("Empleado inactivo: " + username);
        }
        return new User(empleado.getUsername(), empleado.getPassword(),
                Collections.singletonList(new SimpleGrantedAuthority("ROLE_" + empleado.getRol())));
    }
}
