package com.google.common.io;

import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: ByteSink.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.c
@com.google.common.annotations.d
@r
public abstract class e {

    /* JADX INFO: compiled from: ByteSink.java */
    private final class b extends j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Charset f84202a;

        @Override // com.google.common.io.j
        public Writer b() throws IOException {
            return new OutputStreamWriter(e.this.c(), this.f84202a);
        }

        public String toString() {
            return e.this.toString() + ".asCharSink(" + this.f84202a + ")";
        }

        private b(Charset charset) {
            charset.getClass();
            this.f84202a = charset;
        }
    }

    protected e() {
    }

    public j a(Charset charset) {
        return new b(charset);
    }

    public OutputStream b() throws IOException {
        OutputStream outputStreamC = c();
        return outputStreamC instanceof BufferedOutputStream ? (BufferedOutputStream) outputStreamC : new BufferedOutputStream(outputStreamC);
    }

    public abstract OutputStream c() throws IOException;

    public void d(byte[] bytes) throws IOException {
        bytes.getClass();
        o oVarB = o.b();
        try {
            OutputStream outputStreamC = c();
            oVarB.c(outputStreamC);
            outputStreamC.write(bytes);
            outputStreamC.flush();
        } finally {
        }
    }

    @y5.a
    public long e(InputStream input) throws IOException {
        input.getClass();
        o oVarB = o.b();
        try {
            OutputStream outputStreamC = c();
            oVarB.c(outputStreamC);
            long jB = h.b(input, outputStreamC);
            outputStreamC.flush();
            return jB;
        } finally {
        }
    }
}