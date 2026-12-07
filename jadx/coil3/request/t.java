package coil3.request;

import androidx.camera.core.impl.r3;
import androidx.compose.animation.y2;
import coil3.memory.e;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ImageResult.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010JW\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001cR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u001f\u0010!\u001a\u0004\b\u001d\u0010\"R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010\u000e\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b%\u0010$\u001a\u0004\b#\u0010&¨\u0006'"}, d2 = {"Lcoil3/request/t;", "Lcoil3/request/l;", "Lcoil3/n;", "image", "Lcoil3/request/f;", "request", "Lcoil3/decode/h;", "dataSource", "Lcoil3/memory/e$b;", "memoryCacheKey", "", "diskCacheKey", "", "isSampled", "isPlaceholderCached", "<init>", "(Lcoil3/n;Lcoil3/request/f;Lcoil3/decode/h;Lcoil3/memory/e$b;Ljava/lang/String;ZZ)V", "a", "(Lcoil3/n;Lcoil3/request/f;Lcoil3/decode/h;Lcoil3/memory/e$b;Ljava/lang/String;ZZ)Lcoil3/request/t;", "Lcoil3/n;", "i0", "()Lcoil3/n;", "b", "Lcoil3/request/f;", "getRequest", "()Lcoil3/request/f;", "c", "Lcoil3/decode/h;", "()Lcoil3/decode/h;", "d", "Lcoil3/memory/e$b;", "e", "()Lcoil3/memory/e$b;", "Ljava/lang/String;", "()Ljava/lang/String;", "f", "Z", "g", "()Z", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class t implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final coil3.n f69530a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final f f69531b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final coil3.decode.h f69532c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private final e.b f69533d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private final String f69534e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f69535f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f69536g;

    public t(@qd.l coil3.n nVar, @qd.l f fVar, @qd.l coil3.decode.h hVar, @qd.m e.b bVar, @qd.m String str, boolean z10, boolean z11) {
        this.f69530a = nVar;
        this.f69531b = fVar;
        this.f69532c = hVar;
        this.f69533d = bVar;
        this.f69534e = str;
        this.f69535f = z10;
        this.f69536g = z11;
    }

    public static t b(t tVar, coil3.n nVar, f fVar, coil3.decode.h hVar, e.b bVar, String str, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            nVar = tVar.f69530a;
        }
        if ((i10 & 2) != 0) {
            fVar = tVar.f69531b;
        }
        if ((i10 & 4) != 0) {
            hVar = tVar.f69532c;
        }
        if ((i10 & 8) != 0) {
            bVar = tVar.f69533d;
        }
        if ((i10 & 16) != 0) {
            str = tVar.f69534e;
        }
        if ((i10 & 32) != 0) {
            z10 = tVar.f69535f;
        }
        if ((i10 & 64) != 0) {
            z11 = tVar.f69536g;
        }
        boolean z12 = z11;
        tVar.getClass();
        boolean z13 = z10;
        String str2 = str;
        coil3.decode.h hVar2 = hVar;
        return new t(nVar, fVar, hVar2, bVar, str2, z13, z12);
    }

    @qd.l
    public final t a(@qd.l coil3.n nVar, @qd.l f fVar, @qd.l coil3.decode.h hVar, @qd.m e.b bVar, @qd.m String str, boolean z10, boolean z11) {
        return new t(nVar, fVar, hVar, bVar, str, z10, z11);
    }

    @qd.l
    public final coil3.decode.h c() {
        return this.f69532c;
    }

    @qd.m
    public final String d() {
        return this.f69534e;
    }

    @qd.m
    public final e.b e() {
        return this.f69533d;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return Intrinsics.g(this.f69530a, tVar.f69530a) && Intrinsics.g(this.f69531b, tVar.f69531b) && this.f69532c == tVar.f69532c && Intrinsics.g(this.f69533d, tVar.f69533d) && Intrinsics.g(this.f69534e, tVar.f69534e) && this.f69535f == tVar.f69535f && this.f69536g == tVar.f69536g;
    }

    public final boolean f() {
        return this.f69536g;
    }

    public final boolean g() {
        return this.f69535f;
    }

    @Override // coil3.request.l
    @qd.l
    public f getRequest() {
        return this.f69531b;
    }

    public int hashCode() {
        int iHashCode = (this.f69532c.hashCode() + ((this.f69531b.hashCode() + (this.f69530a.hashCode() * 31)) * 31)) * 31;
        e.b bVar = this.f69533d;
        int iHashCode2 = (iHashCode + (bVar == null ? 0 : bVar.hashCode())) * 31;
        String str = this.f69534e;
        return Boolean.hashCode(this.f69536g) + y2.a(this.f69535f, (iHashCode2 + (str != null ? str.hashCode() : 0)) * 31, 31);
    }

    @Override // coil3.request.l
    @qd.l
    public coil3.n i0() {
        return this.f69530a;
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("SuccessResult(image=");
        sb2.append(this.f69530a);
        sb2.append(", request=");
        sb2.append(this.f69531b);
        sb2.append(", dataSource=");
        sb2.append(this.f69532c);
        sb2.append(", memoryCacheKey=");
        sb2.append(this.f69533d);
        sb2.append(", diskCacheKey=");
        sb2.append(this.f69534e);
        sb2.append(", isSampled=");
        sb2.append(this.f69535f);
        sb2.append(", isPlaceholderCached=");
        return r3.a(sb2, this.f69536g, ')');
    }

    public /* synthetic */ t(coil3.n nVar, f fVar, coil3.decode.h hVar, e.b bVar, String str, boolean z10, boolean z11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(nVar, fVar, (i10 & 4) != 0 ? coil3.decode.h.MEMORY : hVar, (i10 & 8) != 0 ? null : bVar, (i10 & 16) != 0 ? null : str, (i10 & 32) != 0 ? false : z10, (i10 & 64) != 0 ? false : z11);
    }
}