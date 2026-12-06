package org.junit.runner.notification;

import java.io.Serializable;
import org.junit.runner.Description;

/* loaded from: classes2.dex */
public class Failure implements Serializable {
    private final Description fDescription;
    private final Throwable fThrownException;

    public Failure(Description description, Throwable thrownException) {
        this.fThrownException = thrownException;
        this.fDescription = description;
    }

    public String getTestHeader() {
        return this.fDescription.getDisplayName();
    }

    public Description getDescription() {
        return this.fDescription;
    }

    public Throwable getException() {
        return this.fThrownException;
    }

    public String toString() {
        String testHeader = getTestHeader();
        String message = this.fThrownException.getMessage();
        StringBuilder sb = new StringBuilder(String.valueOf(testHeader).length() + 2 + String.valueOf(message).length());
        sb.append(testHeader);
        sb.append(": ");
        sb.append(message);
        return sb.toString();
    }
}
