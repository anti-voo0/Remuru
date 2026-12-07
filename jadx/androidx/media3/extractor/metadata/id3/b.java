package androidx.media3.extractor.metadata.id3;

import androidx.annotation.q0;
import androidx.compose.foundation.text.modifiers.k0;
import androidx.media3.common.util.h1;
import java.util.Arrays;

/* JADX INFO: compiled from: BinaryFrame.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class b extends i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f55632b;

    public b(String str, byte[] bArr) {
        super(str);
        this.f55632b = bArr;
    }

    public boolean equals(@q0 Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && b.class == obj.getClass()) {
            b bVar = (b) obj;
            if (this.f55675a.equals(bVar.f55675a) && Arrays.equals(this.f55632b, bVar.f55632b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(this.f55632b) + k0.a(this.f55675a, 527, 31);
    }
}