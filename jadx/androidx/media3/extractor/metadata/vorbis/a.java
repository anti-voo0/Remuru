package androidx.media3.extractor.metadata.vorbis;

import androidx.annotation.q0;
import androidx.compose.foundation.text.modifiers.k0;
import androidx.media3.common.f1;
import androidx.media3.common.g1;
import androidx.media3.common.util.h1;
import com.google.common.base.c;
import com.google.common.primitives.l;

/* JADX INFO: compiled from: VorbisComment.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class a implements g1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f55750a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f55751b;

    public a(String str, String str2) {
        this.f55750a = c.j(str);
        this.f55751b = str2;
    }

    @Override // androidx.media3.common.g1.a
    public void c(f1.b bVar) {
        String str = this.f55750a;
        str.getClass();
        switch (str) {
            case "TOTALTRACKS":
                Integer numH = l.H(this.f55751b, 10);
                if (numH != null) {
                    bVar.w0(numH);
                    break;
                }
                break;
            case "TOTALDISCS":
                Integer numH2 = l.H(this.f55751b, 10);
                if (numH2 != null) {
                    bVar.v0(numH2);
                    break;
                }
                break;
            case "TRACKNUMBER":
                Integer numH3 = l.H(this.f55751b, 10);
                if (numH3 != null) {
                    bVar.x0(numH3);
                    break;
                }
                break;
            case "ALBUM":
                bVar.R(this.f55751b);
                break;
            case "GENRE":
                bVar.g0(this.f55751b);
                break;
            case "TITLE":
                bVar.u0(this.f55751b);
                break;
            case "DESCRIPTION":
                bVar.a0(this.f55751b);
                break;
            case "DISCNUMBER":
                Integer numH4 = l.H(this.f55751b, 10);
                if (numH4 != null) {
                    bVar.b0(numH4);
                    break;
                }
                break;
            case "ALBUMARTIST":
                bVar.Q(this.f55751b);
                break;
            case "ARTIST":
                bVar.S(this.f55751b);
                break;
        }
    }

    public boolean equals(@q0 Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && a.class == obj.getClass()) {
            a aVar = (a) obj;
            if (this.f55750a.equals(aVar.f55750a) && this.f55751b.equals(aVar.f55751b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f55751b.hashCode() + k0.a(this.f55750a, 527, 31);
    }

    public String toString() {
        return "VC: " + this.f55750a + "=" + this.f55751b;
    }
}