package com.squareup.okhttp.internal.framed;

import java.io.Closeable;
import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: FrameReader.java */
/* JADX INFO: loaded from: classes7.dex */
public interface b extends Closeable {

    /* JADX INFO: compiled from: FrameReader.java */
    public interface a {
        void B(int i10, com.squareup.okhttp.internal.framed.a aVar);

        void C(int i10, String str, okio.o oVar, String str2, int i11, long j10);

        void D();

        void E(boolean z10, int i10, okio.n nVar, int i11) throws IOException;

        void F(int i10, int i11, int i12, boolean z10);

        void G(boolean z10, boolean z11, int i10, int i11, List<f> list, g gVar);

        void I(boolean z10, n nVar);

        void J(int i10, com.squareup.okhttp.internal.framed.a aVar, okio.o oVar);

        void j(int i10, int i11, List<f> list) throws IOException;

        void l(boolean z10, int i10, int i11);

        void q(int i10, long j10);
    }

    boolean X0(a aVar) throws IOException;

    void e1() throws IOException;
}