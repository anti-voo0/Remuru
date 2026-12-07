package com.google.crypto.tink;

import com.google.crypto.tink.proto.q5;
import com.google.crypto.tink.proto.v2;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: BinaryKeysetWriter.java */
/* JADX INFO: loaded from: classes5.dex */
public final class d implements i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final OutputStream f85577a;

    private d(OutputStream stream) {
        this.f85577a = stream;
    }

    @y5.l(imports = {"com.google.crypto.tink.BinaryKeysetWriter", "java.io.FileOutputStream"}, replacement = "BinaryKeysetWriter.withOutputStream(new FileOutputStream(file))")
    @Deprecated
    public static i1 c(File file) throws IOException {
        return new d(new FileOutputStream(file));
    }

    public static i1 d(OutputStream stream) {
        return new d(stream);
    }

    @Override // com.google.crypto.tink.i1
    public void a(q5 keyset) throws IOException {
        try {
            keyset.writeTo(this.f85577a);
        } finally {
            this.f85577a.close();
        }
    }

    @Override // com.google.crypto.tink.i1
    public void b(v2 keyset) throws IOException {
        try {
            v2.b bVarU1 = keyset.u1();
            bVarU1.r9();
            bVarU1.build().writeTo(this.f85577a);
        } finally {
            this.f85577a.close();
        }
    }
}