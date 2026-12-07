package com.squareup.okhttp.internal.framed;

import java.io.Closeable;
import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: FrameWriter.java */
/* JADX INFO: loaded from: classes7.dex */
public interface c extends Closeable {
    void B(int i10, a aVar) throws IOException;

    void B2(n nVar) throws IOException;

    void F0(int i10, a aVar, byte[] bArr) throws IOException;

    int J3();

    void K4(boolean z10, boolean z11, int i10, int i11, List<f> list) throws IOException;

    void L0() throws IOException;

    void S2(boolean z10, int i10, okio.l lVar, int i11) throws IOException;

    void flush() throws IOException;

    void g2(n nVar) throws IOException;

    void j(int i10, int i11, List<f> list) throws IOException;

    void l(boolean z10, int i10, int i11) throws IOException;

    void q(int i10, long j10) throws IOException;

    void x0(int i10, List<f> list) throws IOException;

    void z2(boolean z10, int i10, List<f> list) throws IOException;
}