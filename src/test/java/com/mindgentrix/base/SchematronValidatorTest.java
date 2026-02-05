package com.mindgentrix.base;

import org.junit.jupiter.api.Test;

import java.io.File;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertTrue;

class SchematronValidatorTest {

    @Test
    void validatesSampleXmlAgainstSchematron() throws Exception {
        File xmlFile = resourceFile("sample.xml");
        File schematronFile = resourceFile("sample.sch");

        SchematronValidator.ValidationResult result = SchematronValidator.validate(xmlFile, schematronFile);

        assertTrue(result.isValid(), "Expected sample XML to be valid.");
    }

    private static File resourceFile(String name) throws URISyntaxException {
        URL resource = SchematronValidatorTest.class.getClassLoader().getResource(name);
        if (resource == null) {
            throw new IllegalStateException("Missing test resource: " + name);
        }
        Path path = Path.of(resource.toURI());
        return path.toFile();
    }
}
