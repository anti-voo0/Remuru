package com.google.firebase.encoders;

import androidx.annotation.o0;
import androidx.annotation.q0;
import java.io.IOException;

/* JADX INFO: compiled from: ValueEncoderContext.java */
/* JADX INFO: loaded from: classes5.dex */
public interface g {
    @o0
    g add(int i10) throws IOException;

    @o0
    g add(long j10) throws IOException;

    @o0
    g b(@q0 String str) throws IOException;

    @o0
    g c(boolean z10) throws IOException;

    @o0
    g e(double d10) throws IOException;

    @o0
    g f(float f10) throws IOException;

    @o0
    g g(@o0 byte[] bArr) throws IOException;
}