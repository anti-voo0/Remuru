package org.apache.commons.io;

import java.io.IOException;
import java.io.Serializable;

/* JADX INFO: loaded from: classes7.dex */
public class TaggedIOException extends IOExceptionWithCause {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f116010c = -6994123481142850163L;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Serializable f116011b;

    public TaggedIOException(IOException iOException, Serializable serializable) {
        super(iOException.getMessage(), iOException);
        this.f116011b = serializable;
    }

    public static boolean c(Throwable th, Object obj) {
        return obj != null && (th instanceof TaggedIOException) && obj.equals(((TaggedIOException) th).f116011b);
    }

    public static void d(Throwable th, Object obj) throws IOException {
        if (c(th, obj)) {
            throw ((TaggedIOException) th).getCause();
        }
    }

    @Override // java.lang.Throwable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public IOException getCause() {
        return (IOException) super.getCause();
    }

    public Serializable b() {
        return this.f116011b;
    }
}