package androidx.media3.extractor;

import androidx.media3.common.util.h1;
import java.io.IOException;

/* JADX INFO: compiled from: ExtractorInput.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public interface t extends androidx.media3.common.b0 {
    int c(int i10) throws IOException;

    boolean d(int i10, boolean z10) throws IOException;

    boolean e(byte[] bArr, int i10, int i11, boolean z10) throws IOException;

    <E extends Throwable> void g(long j10, E e10) throws Throwable;

    long getLength();

    long getPosition();

    int h(byte[] bArr, int i10, int i11) throws IOException;

    void j(byte[] bArr, int i10, int i11) throws IOException;

    boolean n(byte[] bArr, int i10, int i11, boolean z10) throws IOException;

    void o();

    long p();

    void q(int i10) throws IOException;

    void r(int i10) throws IOException;

    @Override // androidx.media3.common.b0
    int read(byte[] bArr, int i10, int i11) throws IOException;

    void readFully(byte[] bArr, int i10, int i11) throws IOException;

    boolean s(int i10, boolean z10) throws IOException;
}