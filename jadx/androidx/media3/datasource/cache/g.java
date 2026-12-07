package androidx.media3.datasource.cache;

import androidx.annotation.q0;
import androidx.media3.common.util.h1;
import java.io.File;

/* JADX INFO: compiled from: CacheSpan.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public class g implements Comparable<g> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f49960a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f49961b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f49962c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f49963d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @q0
    public final File f49964e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f49965f;

    public g(String str, long j10, long j11) {
        this(str, j10, j11, -9223372036854775807L, null);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(g gVar) {
        if (!this.f49960a.equals(gVar.f49960a)) {
            return this.f49960a.compareTo(gVar.f49960a);
        }
        long j10 = this.f49961b - gVar.f49961b;
        if (j10 == 0) {
            return 0;
        }
        return j10 < 0 ? -1 : 1;
    }

    public boolean b() {
        return !this.f49963d;
    }

    public boolean c() {
        return this.f49962c == -1;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("[");
        sb2.append(this.f49961b);
        sb2.append(", ");
        return android.support.v4.media.session.b.a(sb2, this.f49962c, "]");
    }

    public g(String str, long j10, long j11, long j12, @q0 File file) {
        this.f49960a = str;
        this.f49961b = j10;
        this.f49962c = j11;
        this.f49963d = file != null;
        this.f49964e = file;
        this.f49965f = j12;
    }
}