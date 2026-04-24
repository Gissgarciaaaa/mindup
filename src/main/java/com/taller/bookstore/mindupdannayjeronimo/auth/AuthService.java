package com.taller.bookstore.mindupdannayjeronimo.auth;

import com.taller.bookstore.mindupdannayjeronimo.auth.dto.AuthResponse;
import com.taller.bookstore.mindupdannayjeronimo.auth.dto.LoginRequest;
import com.taller.bookstore.mindupdannayjeronimo.auth.dto.RegisterRequest;
import com.taller.bookstore.mindupdannayjeronimo.common.exception.BusinessException;
import com.taller.bookstore.mindupdannayjeronimo.common.exception.ResourceNotFoundException;
import com.taller.bookstore.mindupdannayjeronimo.domain.enums.RoleName;
import com.taller.bookstore.mindupdannayjeronimo.domain.model.AppUser;
import com.taller.bookstore.mindupdannayjeronimo.domain.model.Role;
import com.taller.bookstore.mindupdannayjeronimo.domain.model.StudentProfile;
import com.taller.bookstore.mindupdannayjeronimo.domain.repository.AppUserRepository;
import com.taller.bookstore.mindupdannayjeronimo.domain.repository.RoleRepository;
import com.taller.bookstore.mindupdannayjeronimo.domain.repository.StudentProfileRepository;
import com.taller.bookstore.mindupdannayjeronimo.security.JwtService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final UserDetailsService userDetailsService;
    private final JwtService jwtService;
    private final AppUserRepository appUserRepository;
    private final RoleRepository roleRepository;
    private final StudentProfileRepository studentProfileRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(
            AuthenticationManager authenticationManager,
            UserDetailsService userDetailsService,
            JwtService jwtService,
            AppUserRepository appUserRepository,
            RoleRepository roleRepository,
            StudentProfileRepository studentProfileRepository,
            PasswordEncoder passwordEncoder
    ) {
        this.authenticationManager = authenticationManager;
        this.userDetailsService = userDetailsService;
        this.jwtService = jwtService;
        this.appUserRepository = appUserRepository;
        this.roleRepository = roleRepository;
        this.studentProfileRepository = studentProfileRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public AuthResponse register(RegisterRequest request) {
        if (appUserRepository.existsByEmail(request.email())) {
            throw new BusinessException("Email already registered");
        }
        if (studentProfileRepository.existsByStudentCode(request.studentCode())) {
            throw new BusinessException("Student code already registered");
        }

        Role studentRole = roleRepository.findByName(RoleName.STUDENT)
                .orElseThrow(() -> new ResourceNotFoundException("Student role not configured"));

        AppUser user = new AppUser();
        user.setFullName(request.fullName());
        user.setEmail(request.email());
        user.setPassword(passwordEncoder.encode(request.password()));
        user.setRole(studentRole);
        AppUser savedUser = appUserRepository.save(user);

        StudentProfile profile = new StudentProfile();
        profile.setStudentCode(request.studentCode());
        profile.setProgramName(request.programName());
        profile.setSemester(request.semester());
        profile.setFaculty(request.faculty());
        profile.setUser(savedUser);
        studentProfileRepository.save(profile);

        UserDetails userDetails = userDetailsService.loadUserByUsername(savedUser.getEmail());
        return new AuthResponse(
                jwtService.generateToken(userDetails),
                savedUser.getId(),
                savedUser.getFullName(),
                savedUser.getEmail(),
                savedUser.getRole().getName()
        );
    }

    public AuthResponse login(LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.email(), request.password())
        );
        AppUser user = appUserRepository.findByEmail(request.email())
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        UserDetails userDetails = userDetailsService.loadUserByUsername(user.getEmail());

        return new AuthResponse(
                jwtService.generateToken(userDetails),
                user.getId(),
                user.getFullName(),
                user.getEmail(),
                user.getRole().getName()
        );
    }
}
