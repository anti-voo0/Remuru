package androidx.media3.extractor.metadata.id3;

import androidx.annotation.q0;
import androidx.media3.common.util.h1;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: GeobFrame.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class f extends i {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f55650f = "GEOB";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f55651b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f55652c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f55653d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f55654e;

    public f(String str, String str2, String str3, byte[] bArr) {
        super("GEOB");
        this.f55651b = str;
        this.f55652c = str2;
        this.f55653d = str3;
        this.f55654e = bArr;
    }

    public boolean equals(@q0 Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && f.class == obj.getClass()) {
            f fVar = (f) obj;
            if (Objects.equals(this.f55651b, fVar.f55651b) && Objects.equals(this.f55652c, fVar.f55652c) && Objects.equals(this.f55653d, fVar.f55653d) && Arrays.equals(this.f55654e, fVar.f55654e)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.f55651b;
        int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f55652c;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f55653d;
        return Arrays.hashCode(this.f55654e) + ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31);
    }

    @Override // androidx.media3.extractor.metadata.id3.i
    public String toString() {
        return this.f55675a + ": mimeType=" + this.f55651b + ", filename=" + this.f55652c + ", description=" + this.f55653d;
    }
}