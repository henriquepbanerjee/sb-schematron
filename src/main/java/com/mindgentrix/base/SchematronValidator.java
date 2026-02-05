package com.mindgentrix.base;

import com.helger.schematron.ISchematronResource;
import com.helger.schematron.pure.SchematronResourceSCH;
import com.helger.schematron.svrl.FailedAssert;
import com.helger.schematron.svrl.SchematronOutputType;
import com.helger.schematron.svrl.SVRLHelper;

import javax.xml.transform.stream.StreamSource;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Utility for validating an XML file against a Schematron (.sch) definition.
 */
public final class SchematronValidator {

    private SchematronValidator() {
    }

    public static ValidationResult validate(File xmlFile, File schematronFile) {
        Objects.requireNonNull(xmlFile, "xmlFile");
        Objects.requireNonNull(schematronFile, "schematronFile");

        ISchematronResource schematron = SchematronResourceSCH.fromFile(schematronFile);
        if (!schematron.isValidSchematron()) {
            throw new IllegalArgumentException("Invalid Schematron file: " + schematronFile.getAbsolutePath());
        }

        SchematronOutputType svrl = schematron.applySchematronValidationToSVRL(new StreamSource(xmlFile));
        if (svrl == null) {
            throw new IllegalStateException("Schematron validation produced no SVRL output.");
        }

        List<FailedAssert> failedAsserts = SVRLHelper.getAllFailedAssertions(svrl);
        List<String> messages = new ArrayList<>();
        for (FailedAssert failedAssert : failedAsserts) {
            String message = failedAssert.getText() != null ? failedAssert.getText().getContent() : null;
            if (message == null || message.isBlank()) {
                message = failedAssert.getTest();
            }
            messages.add(message);
        }

        return new ValidationResult(messages.isEmpty(), messages);
    }

    public static final class ValidationResult {
        private final boolean valid;
        private final List<String> failedAssertions;

        private ValidationResult(boolean valid, List<String> failedAssertions) {
            this.valid = valid;
            this.failedAssertions = Collections.unmodifiableList(new ArrayList<>(failedAssertions));
        }

        public boolean isValid() {
            return valid;
        }

        public List<String> getFailedAssertions() {
            return failedAssertions;
        }
    }
}
