package org.apache.commons.io.input;

import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.util.UUID;
import org.apache.commons.io.TaggedIOException;

/* JADX INFO: compiled from: TaggedInputStream.java */
/* JADX INFO: loaded from: classes7.dex */
public class s extends n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Serializable f116207a;

    public s(InputStream inputStream) {
        super(inputStream);
        this.f116207a = UUID.randomUUID();
    }

    @Override // org.apache.commons.io.input.n
    protected void c(IOException iOException) throws IOException {
        throw new TaggedIOException(iOException, this.f116207a);
    }

    public boolean d(Throwable th) {
        return TaggedIOException.c(th, this.f116207a);
    }

    public void e(Throwable th) throws IOException {
        TaggedIOException.d(th, this.f116207a);
    }
}