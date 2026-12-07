package androidx.media3.extractor.metadata.id3;

import androidx.annotation.q0;
import androidx.media3.common.util.h1;
import java.util.Objects;

/* JADX INFO: compiled from: InternalFrame.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class k extends i {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f55677e = "----";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f55678b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f55679c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f55680d;

    public k(String str, String str2, String str3) {
        super("----");
        this.f55678b = str;
        this.f55679c = str2;
        this.f55680d = str3;
    }

    public boolean equals(@q0 Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && k.class == obj.getClass()) {
            k kVar = (k) obj;
            if (Objects.equals(this.f55679c, kVar.f55679c) && Objects.equals(this.f55678b, kVar.f55678b) && Objects.equals(this.f55680d, kVar.f55680d)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.f55678b;
        int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f55679c;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f55680d;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // androidx.media3.extractor.metadata.id3.i
    public String toString() {
        return this.f55675a + ": domain=" + this.f55678b + ", description=" + this.f55679c;
    }
}