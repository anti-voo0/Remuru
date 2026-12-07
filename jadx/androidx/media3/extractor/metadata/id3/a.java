package androidx.media3.extractor.metadata.id3;

import androidx.annotation.q0;
import androidx.media3.common.f1;
import androidx.media3.common.util.h1;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: ApicFrame.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class a extends i {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f55627f = "APIC";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f55628b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @q0
    public final String f55629c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f55630d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f55631e;

    public a(String str, @q0 String str2, int i10, byte[] bArr) {
        super("APIC");
        this.f55628b = str;
        this.f55629c = str2;
        this.f55630d = i10;
        this.f55631e = bArr;
    }

    @Override // androidx.media3.common.g1.a
    public void c(f1.b bVar) {
        bVar.M(this.f55631e, this.f55630d);
    }

    public boolean equals(@q0 Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && a.class == obj.getClass()) {
            a aVar = (a) obj;
            if (this.f55630d == aVar.f55630d && Objects.equals(this.f55628b, aVar.f55628b) && Objects.equals(this.f55629c, aVar.f55629c) && Arrays.equals(this.f55631e, aVar.f55631e)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i10 = (527 + this.f55630d) * 31;
        String str = this.f55628b;
        int iHashCode = (i10 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f55629c;
        return Arrays.hashCode(this.f55631e) + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    @Override // androidx.media3.extractor.metadata.id3.i
    public String toString() {
        return this.f55675a + ": mimeType=" + this.f55628b + ", description=" + this.f55629c;
    }
}