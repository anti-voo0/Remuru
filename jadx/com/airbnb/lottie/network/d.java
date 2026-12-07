package com.airbnb.lottie.network;

import androidx.annotation.o0;
import androidx.annotation.q0;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: LottieFetchResult.java */
/* JADX INFO: loaded from: classes3.dex */
public interface d extends Closeable {
    @q0
    String n();

    @o0
    InputStream n3() throws IOException;

    @q0
    String s();

    boolean z3();
}