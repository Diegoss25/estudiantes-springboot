package com.etitc.estudiantes;

import com.etitc.estudiantes.servicio.IEstudianteServicio;
import com.etitc.estudiantes.vista.EstudianteForm;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;

import javax.swing.*;

@SpringBootApplication
public class EstudiantesApplication {

    private static final Logger logger = LoggerFactory.getLogger(EstudiantesApplication.class);

    public static void main(String[] args) {
        logger.info("Iniciando la aplicacion...");
        new SpringApplicationBuilder(EstudiantesApplication.class)
                .headless(false)
                .run(args);
        logger.info("Aplicacion finalizada!");
    }

    @Bean
    public CommandLineRunner iniciarInterfazSwing(ApplicationContext context) {
        return args -> {
            IEstudianteServicio servicio = context.getBean(IEstudianteServicio.class);
            SwingUtilities.invokeLater(() -> {
                JFrame frame = new JFrame("Sistema de Estudiantes");
                EstudianteForm form = new EstudianteForm(servicio);
                frame.setContentPane(form.getPanelPrincipal());
                frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                frame.pack();
                frame.setLocationRelativeTo(null);
                frame.setVisible(true);
            });
        };
    }
}