package androidx.media3.extractor.metadata.icy;

import androidx.annotation.q0;
import androidx.media3.common.f1;
import androidx.media3.common.g1;
import androidx.media3.common.util.h1;
import java.util.Arrays;

/* JADX INFO: compiled from: IcyInfo.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class c implements g1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f55624a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @q0
    public final String f55625b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @q0
    public final String f55626c;

    public c(byte[] bArr, @q0 String str, @q0 String str2) {
        this.f55624a = bArr;
        this.f55625b = str;
        this.f55626c = str2;
    }

    @Override // androidx.media3.common.g1.a
    public void c(f1.b bVar) {
        String str = this.f55625b;
        if (str != null) {
            bVar.u0(str);
        }
    }

    public boolean equals(@q0 Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f55624a, ((c) obj).f55624a);
    }

    public int hashCode() {
        return Arrays.hashCode(this.f55624a);
    }

    public String toString() {
        return String.format("ICY: title=\"%s\", url=\"%s\", rawMetadata.length=\"%s\"", this.f55625b, this.f55626c, Integer.valueOf(this.f55624a.length));
    }
}