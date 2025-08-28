package com.music.musicApi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import com.music.musicApi.persistence.IUsuarioRepository;
import com.music.musicApi.domain.entity.Usuario;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class MusicApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(MusicApiApplication.class, args);
	}

	@Bean
	public CommandLineRunner initDefaultUser(IUsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
		return args -> {
			if (usuarioRepository.findByUsername("admin").isEmpty()) {
				Usuario user = new Usuario();
				user.setUsername("admin");
				user.setPassword(passwordEncoder.encode("admin"));
				user.setRole("ADMIN");
				usuarioRepository.save(user);
			}
		};
	}

}