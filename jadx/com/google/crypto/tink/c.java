package com.google.crypto.tink;

import com.google.crypto.tink.proto.q5;
import com.google.crypto.tink.proto.v2;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: BinaryKeysetReader.java */
/* JADX INFO: loaded from: classes5.dex */
public final class c implements h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InputStream f85573a;

    private c(InputStream stream) {
        this.f85573a = stream;
    }

    public static h1 b(final byte[] bytes) {
        return new c(new ByteArrayInputStream(bytes));
    }

    @y5.l(imports = {"com.google.crypto.tink.BinaryKeysetReader", "java.io.FileInputStream"}, replacement = "BinaryKeysetReader.withInputStream(new FileInputStream(file))")
    @Deprecated
    public static h1 c(File file) throws IOException {
        return new c(new FileInputStream(file));
    }

    public static h1 d(InputStream stream) {
        return new c(stream);
    }

    @Override // com.google.crypto.tink.h1
    public v2 a() throws IOException {
        try {
            return v2.ia(this.f85573a, com.google.crypto.tink.shaded.protobuf.u0.d());
        } finally {
            this.f85573a.close();
        }
    }

    @Override // com.google.crypto.tink.h1
    public q5 read() throws IOException {
        try {
            return q5.qa(this.f85573a, com.google.crypto.tink.shaded.protobuf.u0.d());
        } finally {
            this.f85573a.close();
        }
    }
}