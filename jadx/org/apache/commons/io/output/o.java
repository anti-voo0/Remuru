package org.apache.commons.io.output;

import java.io.IOException;
import java.io.OutputStream;
import java.io.Serializable;
import java.util.UUID;
import org.apache.commons.io.TaggedIOException;

/* JADX INFO: compiled from: TaggedOutputStream.java */
/* JADX INFO: loaded from: classes7.dex */
public class o extends l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Serializable f116315a;

    public o(OutputStream outputStream) {
        super(outputStream);
        this.f116315a = UUID.randomUUID();
    }

    @Override // org.apache.commons.io.output.l
    protected void c(IOException iOException) throws IOException {
        throw new TaggedIOException(iOException, this.f116315a);
    }

    public boolean d(Exception exc) {
        return TaggedIOException.c(exc, this.f116315a);
    }

    public void e(Exception exc) throws IOException {
        TaggedIOException.d(exc, this.f116315a);
    }
}