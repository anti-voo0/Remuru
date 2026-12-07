package androidx.media3.extractor.metadata.id3;

import androidx.annotation.q0;
import androidx.compose.foundation.text.modifiers.k0;
import androidx.media3.common.util.h1;
import java.util.Objects;

/* JADX INFO: compiled from: UrlLinkFrame.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class o extends i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @q0
    public final String f55693b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f55694c;

    public o(String str, @q0 String str2, String str3) {
        super(str);
        this.f55693b = str2;
        this.f55694c = str3;
    }

    public boolean equals(@q0 Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && o.class == obj.getClass()) {
            o oVar = (o) obj;
            if (this.f55675a.equals(oVar.f55675a) && Objects.equals(this.f55693b, oVar.f55693b) && Objects.equals(this.f55694c, oVar.f55694c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iA = k0.a(this.f55675a, 527, 31);
        String str = this.f55693b;
        int iHashCode = (iA + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f55694c;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // androidx.media3.extractor.metadata.id3.i
    public String toString() {
        return this.f55675a + ": url=" + this.f55694c;
    }
}