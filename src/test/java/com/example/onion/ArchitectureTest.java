package com.example.onion;

import com.tngtech.archunit.core.domain.JavaClasses;
import com.tngtech.archunit.core.importer.ClassFileImporter;
import com.tngtech.archunit.core.importer.ImportOption;
import org.junit.jupiter.api.Test;

import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.noClasses;

class ArchitectureTest {

    private final JavaClasses productionClasses = new ClassFileImporter()
            .withImportOption(new ImportOption.DoNotIncludeTests())
            .importPackages("com.example.onion");

    @Test
    void domainDoesNotDependOnFrameworksOrOuterLayers() {
            noClasses()
                    .that().resideInAPackage("..domain..")
                    .should().dependOnClassesThat().resideInAnyPackage(
                            "org.springframework..",
                            "jakarta.persistence..",
                            "jakarta.validation..",
                            "..application..",
                            "..infrastructure..",
                            "..config.."
                    )
                    .check(productionClasses);
    }

    @Test
    void applicationDoesNotDependOnInfrastructure() {
            noClasses()
                    .that().resideInAPackage("..application..")
                    .should().dependOnClassesThat().resideInAnyPackage(
                            "..infrastructure..",
                            "..config.."
                    )
                    .check(productionClasses);
    }

    @Test
    void webAdaptersDoNotUsePersistenceDirectly() {
            noClasses()
                    .that().resideInAPackage("..infrastructure.web..")
                    .should().dependOnClassesThat().resideInAPackage("..infrastructure.persistence..")
                    .check(productionClasses);
    }
}
