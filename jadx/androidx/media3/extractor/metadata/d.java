package androidx.media3.extractor.metadata;

import androidx.annotation.q0;
import androidx.media3.common.g1;
import androidx.media3.common.util.h1;
import com.google.common.base.j0;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: SimpleMetadataDecoder.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public abstract class d implements a {
    @Override // androidx.media3.extractor.metadata.a
    @q0
    public final g1 a(b bVar) {
        ByteBuffer byteBuffer = bVar.f50212d;
        byteBuffer.getClass();
        j0.d(byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0);
        return b(bVar, byteBuffer);
    }

    @q0
    protected abstract g1 b(b bVar, ByteBuffer byteBuffer);
}