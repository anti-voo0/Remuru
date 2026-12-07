package androidx.media3.extractor.metadata.emsg;

import androidx.media3.common.g1;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.s0;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: compiled from: EventMessageDecoder.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class b extends androidx.media3.extractor.metadata.d {
    @Override // androidx.media3.extractor.metadata.d
    protected g1 b(androidx.media3.extractor.metadata.b bVar, ByteBuffer byteBuffer) {
        return new g1(c(new s0(byteBuffer.array(), byteBuffer.limit())));
    }

    public a c(s0 s0Var) {
        String strY = s0Var.y((char) 0);
        strY.getClass();
        String strY2 = s0Var.y((char) 0);
        strY2.getClass();
        return new a(strY, strY2, s0Var.N(), s0Var.N(), Arrays.copyOfRange(s0Var.f(), s0Var.g(), s0Var.j()));
    }
}