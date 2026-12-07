package androidx.media3.exoplayer.dash.manifest;

import androidx.annotation.q0;
import androidx.media3.common.util.h1;
import java.util.Objects;

/* JADX INFO: compiled from: Descriptor.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f51521a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @q0
    public final String f51522b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @q0
    public final String f51523c;

    public e(String str, @q0 String str2, @q0 String str3) {
        this.f51521a = str;
        this.f51522b = str2;
        this.f51523c = str3;
    }

    public boolean equals(@q0 Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && e.class == obj.getClass()) {
            e eVar = (e) obj;
            if (Objects.equals(this.f51521a, eVar.f51521a) && Objects.equals(this.f51522b, eVar.f51522b) && Objects.equals(this.f51523c, eVar.f51523c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = this.f51521a.hashCode() * 31;
        String str = this.f51522b;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f51523c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }
}