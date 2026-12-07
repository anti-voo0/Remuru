package coil3.request;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Options.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b!\u0018\u00002\u00020\u0001Bo\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016Jw\u0010\u0017\u001a\u00020\u00002\f\b\u0002\u0010\u0004\u001a\u00060\u0002j\u0002`\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u000f2\b\b\u0002\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0017\u0010\u0018R\u001b\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001a\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b#\u0010)R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b,\u0010.\u001a\u0004\b/\u00100R\u0017\u0010\u0011\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b/\u0010.\u001a\u0004\b'\u00100R\u0017\u0010\u0012\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b1\u0010.\u001a\u0004\b1\u00100R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b%\u00102\u001a\u0004\b*\u00103¨\u00064"}, d2 = {"Lcoil3/request/p;", "", "Landroid/content/Context;", "Lcoil3/PlatformContext;", "context", "Lcoil3/size/i;", "size", "Lcoil3/size/f;", "scale", "Lcoil3/size/c;", "precision", "", "diskCacheKey", "Lokio/v;", "fileSystem", "Lcoil3/request/c;", "memoryCachePolicy", "diskCachePolicy", "networkCachePolicy", "Lcoil3/l;", "extras", "<init>", "(Landroid/content/Context;Lcoil3/size/i;Lcoil3/size/f;Lcoil3/size/c;Ljava/lang/String;Lokio/v;Lcoil3/request/c;Lcoil3/request/c;Lcoil3/request/c;Lcoil3/l;)V", "a", "(Landroid/content/Context;Lcoil3/size/i;Lcoil3/size/f;Lcoil3/size/c;Ljava/lang/String;Lokio/v;Lcoil3/request/c;Lcoil3/request/c;Lcoil3/request/c;Lcoil3/l;)Lcoil3/request/p;", "Landroid/content/Context;", "c", "()Landroid/content/Context;", "b", "Lcoil3/size/i;", "l", "()Lcoil3/size/i;", "Lcoil3/size/f;", "k", "()Lcoil3/size/f;", "d", "Lcoil3/size/c;", "j", "()Lcoil3/size/c;", "e", "Ljava/lang/String;", "()Ljava/lang/String;", "f", "Lokio/v;", "g", "()Lokio/v;", "Lcoil3/request/c;", "h", "()Lcoil3/request/c;", "i", "Lcoil3/l;", "()Lcoil3/l;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Context f69520a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final coil3.size.i f69521b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final coil3.size.f f69522c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final coil3.size.c f69523d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private final String f69524e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final okio.v f69525f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final c f69526g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final c f69527h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final c f69528i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private final coil3.l f69529j;

    public p(@qd.l Context context, @qd.l coil3.size.i iVar, @qd.l coil3.size.f fVar, @qd.l coil3.size.c cVar, @qd.m String str, @qd.l okio.v vVar, @qd.l c cVar2, @qd.l c cVar3, @qd.l c cVar4, @qd.l coil3.l lVar) {
        this.f69520a = context;
        this.f69521b = iVar;
        this.f69522c = fVar;
        this.f69523d = cVar;
        this.f69524e = str;
        this.f69525f = vVar;
        this.f69526g = cVar2;
        this.f69527h = cVar3;
        this.f69528i = cVar4;
        this.f69529j = lVar;
    }

    public static p b(p pVar, Context context, coil3.size.i iVar, coil3.size.f fVar, coil3.size.c cVar, String str, okio.v vVar, c cVar2, c cVar3, c cVar4, coil3.l lVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            context = pVar.f69520a;
        }
        if ((i10 & 2) != 0) {
            iVar = pVar.f69521b;
        }
        if ((i10 & 4) != 0) {
            fVar = pVar.f69522c;
        }
        if ((i10 & 8) != 0) {
            cVar = pVar.f69523d;
        }
        if ((i10 & 16) != 0) {
            str = pVar.f69524e;
        }
        if ((i10 & 32) != 0) {
            vVar = pVar.f69525f;
        }
        if ((i10 & 64) != 0) {
            cVar2 = pVar.f69526g;
        }
        if ((i10 & 128) != 0) {
            cVar3 = pVar.f69527h;
        }
        if ((i10 & 256) != 0) {
            cVar4 = pVar.f69528i;
        }
        if ((i10 & 512) != 0) {
            lVar = pVar.f69529j;
        }
        coil3.l lVar2 = lVar;
        pVar.getClass();
        c cVar5 = cVar3;
        okio.v vVar2 = vVar;
        c cVar6 = cVar4;
        c cVar7 = cVar2;
        String str2 = str;
        coil3.size.f fVar2 = fVar;
        return new p(context, iVar, fVar2, cVar, str2, vVar2, cVar7, cVar5, cVar6, lVar2);
    }

    @qd.l
    public final p a(@qd.l Context context, @qd.l coil3.size.i iVar, @qd.l coil3.size.f fVar, @qd.l coil3.size.c cVar, @qd.m String str, @qd.l okio.v vVar, @qd.l c cVar2, @qd.l c cVar3, @qd.l c cVar4, @qd.l coil3.l lVar) {
        return new p(context, iVar, fVar, cVar, str, vVar, cVar2, cVar3, cVar4, lVar);
    }

    @qd.l
    public final Context c() {
        return this.f69520a;
    }

    @qd.m
    public final String d() {
        return this.f69524e;
    }

    @qd.l
    public final c e() {
        return this.f69527h;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return Intrinsics.g(this.f69520a, pVar.f69520a) && Intrinsics.g(this.f69521b, pVar.f69521b) && this.f69522c == pVar.f69522c && this.f69523d == pVar.f69523d && Intrinsics.g(this.f69524e, pVar.f69524e) && Intrinsics.g(this.f69525f, pVar.f69525f) && this.f69526g == pVar.f69526g && this.f69527h == pVar.f69527h && this.f69528i == pVar.f69528i && Intrinsics.g(this.f69529j, pVar.f69529j);
    }

    @qd.l
    public final coil3.l f() {
        return this.f69529j;
    }

    @qd.l
    public final okio.v g() {
        return this.f69525f;
    }

    @qd.l
    public final c h() {
        return this.f69526g;
    }

    public int hashCode() {
        int iHashCode = (this.f69523d.hashCode() + ((this.f69522c.hashCode() + ((this.f69521b.hashCode() + (this.f69520a.hashCode() * 31)) * 31)) * 31)) * 31;
        String str = this.f69524e;
        return this.f69529j.hashCode() + ((this.f69528i.hashCode() + ((this.f69527h.hashCode() + ((this.f69526g.hashCode() + ((this.f69525f.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    @qd.l
    public final c i() {
        return this.f69528i;
    }

    @qd.l
    public final coil3.size.c j() {
        return this.f69523d;
    }

    @qd.l
    public final coil3.size.f k() {
        return this.f69522c;
    }

    @qd.l
    public final coil3.size.i l() {
        return this.f69521b;
    }

    @qd.l
    public String toString() {
        return "Options(context=" + this.f69520a + ", size=" + this.f69521b + ", scale=" + this.f69522c + ", precision=" + this.f69523d + ", diskCacheKey=" + this.f69524e + ", fileSystem=" + this.f69525f + ", memoryCachePolicy=" + this.f69526g + ", diskCachePolicy=" + this.f69527h + ", networkCachePolicy=" + this.f69528i + ", extras=" + this.f69529j + ')';
    }

    public p(Context context, coil3.size.i iVar, coil3.size.f fVar, coil3.size.c cVar, String str, okio.v vVar, c cVar2, c cVar3, c cVar4, coil3.l lVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i10 & 2) != 0 ? coil3.size.i.f69563d : iVar, (i10 & 4) != 0 ? coil3.size.f.FIT : fVar, (i10 & 8) != 0 ? coil3.size.c.EXACT : cVar, (i10 & 16) != 0 ? null : str, (i10 & 32) != 0 ? okio.v.f115970b : vVar, (i10 & 64) != 0 ? c.ENABLED : cVar2, (i10 & 128) != 0 ? c.ENABLED : cVar3, (i10 & 256) != 0 ? c.ENABLED : cVar4, (i10 & 512) != 0 ? coil3.l.f69236c : lVar);
    }
}