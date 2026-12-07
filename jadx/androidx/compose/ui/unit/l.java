package androidx.compose.ui.unit;

import androidx.compose.animation.v0;
import androidx.compose.foundation.j1;
import androidx.compose.runtime.a9;
import androidx.compose.runtime.z2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Dp.kt */
/* JADX INFO: loaded from: classes2.dex */
@z2
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u0000 \u00132\u00020\u0001:\u0001\u000eB'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bB\u0019\b\u0016\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0007\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000fJ\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000fJ8\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000e\u0010\u001f\u0012\u0004\b!\u0010\"\u001a\u0004\b \u0010\u000fR \u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0010\u0010\u001f\u0012\u0004\b$\u0010\"\u001a\u0004\b#\u0010\u000fR \u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0011\u0010\u001f\u0012\u0004\b&\u0010\"\u001a\u0004\b%\u0010\u000fR \u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0012\u0010\u001f\u0012\u0004\b(\u0010\"\u001a\u0004\b'\u0010\u000f¨\u0006)"}, d2 = {"Landroidx/compose/ui/unit/l;", "", "Landroidx/compose/ui/unit/i;", "left", "top", "right", "bottom", "<init>", "(FFFFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/unit/k;", "origin", "Landroidx/compose/ui/unit/m;", "size", "(JJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "a", "()F", "b", "c", "d", "e", "(FFFF)Landroidx/compose/ui/unit/l;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "F", "i", "j", "()V", "m", "n", "k", "l", "g", "h", "ui-unit"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDp.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Dp.kt\nandroidx/compose/ui/unit/DpRect\n+ 2 Dp.kt\nandroidx/compose/ui/unit/Dp\n*L\n1#1,440:1\n49#2:441\n*S KotlinDebug\n*F\n+ 1 Dp.kt\nandroidx/compose/ui/unit/DpRect\n*L\n421#1:441\n*E\n"})
public final class l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    public static final a f37244e = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f37245f = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f37246a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f37247b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f37248c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f37249d;

    /* JADX INFO: compiled from: Dp.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/unit/l$a;", "", "<init>", "()V", "ui-unit"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public /* synthetic */ l(float f10, float f11, float f12, float f13, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, f11, f12, f13);
    }

    public static l f(l lVar, float f10, float f11, float f12, float f13, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = lVar.f37246a;
        }
        if ((i10 & 2) != 0) {
            f11 = lVar.f37247b;
        }
        if ((i10 & 4) != 0) {
            f12 = lVar.f37248c;
        }
        if ((i10 & 8) != 0) {
            f13 = lVar.f37249d;
        }
        lVar.getClass();
        return new l(f10, f11, f12, f13);
    }

    @a9
    public static /* synthetic */ void h() {
    }

    @a9
    public static /* synthetic */ void j() {
    }

    @a9
    public static /* synthetic */ void l() {
    }

    @a9
    public static /* synthetic */ void n() {
    }

    public final float a() {
        return this.f37246a;
    }

    public final float b() {
        return this.f37247b;
    }

    public final float c() {
        return this.f37248c;
    }

    public final float d() {
        return this.f37249d;
    }

    @qd.l
    public final l e(float f10, float f11, float f12, float f13) {
        return new l(f10, f11, f12, f13);
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return i.l(this.f37246a, lVar.f37246a) && i.l(this.f37247b, lVar.f37247b) && i.l(this.f37248c, lVar.f37248c) && i.l(this.f37249d, lVar.f37249d);
    }

    public final float g() {
        return this.f37249d;
    }

    public int hashCode() {
        return Float.hashCode(this.f37249d) + v0.a(this.f37248c, v0.a(this.f37247b, Float.hashCode(this.f37246a) * 31, 31), 31);
    }

    public final float i() {
        return this.f37246a;
    }

    public final float k() {
        return this.f37248c;
    }

    public final float m() {
        return this.f37247b;
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("DpRect(left=");
        j1.a(this.f37246a, sb2, ", top=");
        j1.a(this.f37247b, sb2, ", right=");
        j1.a(this.f37248c, sb2, ", bottom=");
        sb2.append((Object) i.s(this.f37249d));
        sb2.append(')');
        return sb2.toString();
    }

    public /* synthetic */ l(long j10, long j11, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11);
    }

    private l(float f10, float f11, float f12, float f13) {
        this.f37246a = f10;
        this.f37247b = f11;
        this.f37248c = f12;
        this.f37249d = f13;
    }

    private l(long j10, long j11) {
        this(k.j(j10), k.l(j10), m.p(j11) + k.j(j10), m.m(j11) + k.l(j10));
    }
}