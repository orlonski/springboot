package com.example.demo;

import org.junit.jupiter.api.Test;
import org.springframework.modulith.core.ApplicationModules;
import org.springframework.modulith.docs.Documenter;

class ModularityTests {

    ApplicationModules modules = ApplicationModules.of(DemoApplication.class);

    @Test
    void verifyModularStructure() {
        // Verifica se a estrutura está correta
        modules.verify();
    }

    @Test
    void createModuleDocumentation() throws Exception {
        // Gera documentação em formato diagrama
        new Documenter(modules)
                .writeDocumentation()
                .writeIndividualModulesAsPlantUml();
    }
}