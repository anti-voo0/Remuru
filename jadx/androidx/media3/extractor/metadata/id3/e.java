package androidx.media3.extractor.metadata.id3;

import androidx.annotation.q0;
import androidx.media3.common.util.h1;
import java.util.Objects;

/* JADX INFO: compiled from: CommentFrame.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class e extends i {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f55646e = "COMM";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f55647b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f55648c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f55649d;

    public e(String str, String str2, String str3) {
        super("COMM");
        this.f55647b = str;
        this.f55648c = str2;
        this.f55649d = str3;
    }

    public boolean equals(@q0 Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && e.class == obj.getClass()) {
            e eVar = (e) obj;
            if (Objects.equals(this.f55648c, eVar.f55648c) && Objects.equals(this.f55647b, eVar.f55647b) && Objects.equals(this.f55649d, eVar.f55649d)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.f55647b;
        int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f55648c;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f55649d;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // androidx.media3.extractor.metadata.id3.i
    public String toString() {
        return this.f55675a + ": language=" + this.f55647b + ", description=" + this.f55648c + ", text=" + this.f55649d;
    }
}