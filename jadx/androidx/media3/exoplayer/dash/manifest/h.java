package androidx.media3.exoplayer.dash.manifest;

import androidx.annotation.q0;
import androidx.media3.common.util.h1;
import java.util.Objects;

/* JADX INFO: compiled from: ProgramInformation.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @q0
    public final String f51534a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @q0
    public final String f51535b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @q0
    public final String f51536c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @q0
    public final String f51537d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @q0
    public final String f51538e;

    public h(@q0 String str, @q0 String str2, @q0 String str3, @q0 String str4, @q0 String str5) {
        this.f51534a = str;
        this.f51535b = str2;
        this.f51536c = str3;
        this.f51537d = str4;
        this.f51538e = str5;
    }

    public boolean equals(@q0 Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Objects.equals(this.f51534a, hVar.f51534a) && Objects.equals(this.f51535b, hVar.f51535b) && Objects.equals(this.f51536c, hVar.f51536c) && Objects.equals(this.f51537d, hVar.f51537d) && Objects.equals(this.f51538e, hVar.f51538e);
    }

    public int hashCode() {
        String str = this.f51534a;
        int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f51535b;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f51536c;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f51537d;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.f51538e;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }
}