package androidx.camera.core.internal.compat.workaround;

import androidx.annotation.o0;
import androidx.camera.core.c2;
import androidx.camera.core.impl.t2;
import androidx.camera.core.internal.compat.quirk.IncorrectJpegMetadataQuirk;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: JpegMetadataCorrector.java */
/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final IncorrectJpegMetadataQuirk f5035a;

    public d(@o0 t2 t2Var) {
        this.f5035a = (IncorrectJpegMetadataQuirk) t2Var.c(IncorrectJpegMetadataQuirk.class);
    }

    @o0
    public byte[] a(@o0 c2 c2Var) {
        IncorrectJpegMetadataQuirk incorrectJpegMetadataQuirk = this.f5035a;
        if (incorrectJpegMetadataQuirk != null) {
            return incorrectJpegMetadataQuirk.h(c2Var);
        }
        ByteBuffer buffer = c2Var.w1()[0].getBuffer();
        byte[] bArr = new byte[buffer.capacity()];
        buffer.rewind();
        buffer.get(bArr);
        return bArr;
    }

    public boolean b() {
        return this.f5035a != null;
    }
}