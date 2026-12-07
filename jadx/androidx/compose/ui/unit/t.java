package androidx.compose.ui.unit;

import androidx.collection.j0;
import androidx.compose.animation.core.r1;
import androidx.compose.runtime.a9;
import androidx.compose.runtime.z2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: IntRect.kt */
/* JADX INFO: loaded from: classes2.dex */
@z2
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u001f\b\u0087\b\u0018\u0000 $2\u00020\u0001:\u0001*B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0014\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001b\u001a\u00020\u00182\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010!J\u0010\u0010#\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b#\u0010!J\u0010\u0010$\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b$\u0010!J8\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b'\u0010!J\u001a\u0010(\u001a\u00020\u00182\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b(\u0010)R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b*\u0010\u0012\u0012\u0004\b,\u0010-\u001a\u0004\b+\u0010!R \u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b \u0010\u0012\u0012\u0004\b/\u0010-\u001a\u0004\b.\u0010!R \u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\"\u0010\u0012\u0012\u0004\b1\u0010-\u001a\u0004\b0\u0010!R \u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b#\u0010\u0012\u0012\u0004\b3\u0010-\u001a\u0004\b2\u0010!R\u001a\u00106\u001a\u00020\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\b5\u0010-\u001a\u0004\b4\u0010!R\u001a\u00109\u001a\u00020\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\b8\u0010-\u001a\u0004\b7\u0010!R\u001a\u0010>\u001a\u00020:8FX\u0087\u0004¢\u0006\f\u0012\u0004\b=\u0010-\u001a\u0004\b;\u0010<R\u001a\u0010B\u001a\u00020\u00188FX\u0087\u0004¢\u0006\f\u0012\u0004\bA\u0010-\u001a\u0004\b?\u0010@R\u0011\u0010D\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bC\u0010!R\u0011\u0010F\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bE\u0010!R\u0011\u0010H\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\bG\u0010<R\u0011\u0010J\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\bI\u0010<R\u0011\u0010L\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\bK\u0010<R\u0011\u0010N\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\bM\u0010<R\u0011\u0010P\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\bO\u0010<R\u0011\u0010R\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\bQ\u0010<R\u0011\u0010T\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\bS\u0010<R\u0011\u0010V\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\bU\u0010<R\u0011\u0010X\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\bW\u0010<¨\u0006Y"}, d2 = {"Landroidx/compose/ui/unit/t;", "", "", "left", "top", "right", "bottom", "<init>", "(IIII)V", "Landroidx/compose/ui/unit/r;", "offset", "O", "(J)Landroidx/compose/ui/unit/t;", "translateX", "translateY", "N", "(II)Landroidx/compose/ui/unit/t;", "delta", "I", "(I)Landroidx/compose/ui/unit/t;", "i", "other", "J", "(Landroidx/compose/ui/unit/t;)Landroidx/compose/ui/unit/t;", "", "M", "(Landroidx/compose/ui/unit/t;)Z", "f", "(J)Z", "", "toString", "()Ljava/lang/String;", "b", "()I", "c", "d", "e", "g", "(IIII)Landroidx/compose/ui/unit/t;", "hashCode", "equals", "(Ljava/lang/Object;)Z", "a", "t", "u", "()V", "B", "C", "x", "y", "j", "k", "G", "H", "width", "r", "s", "height", "Landroidx/compose/ui/unit/v;", "z", "()J", "A", "size", "K", "()Z", "L", "isEmpty", "w", "minDimension", "v", "maxDimension", "E", "topLeft", "D", "topCenter", "F", "topRight", "p", "centerLeft", "o", "center", "q", "centerRight", "m", "bottomLeft", "l", "bottomCenter", "n", "bottomRight", "ui-unit"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nIntRect.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntRect.kt\nandroidx/compose/ui/unit/IntRect\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n*L\n1#1,276:1\n30#2:277\n80#3:278\n80#3:280\n80#3:282\n80#3:284\n80#3:286\n80#3:288\n80#3:290\n80#3:292\n80#3:294\n80#3:296\n32#4:279\n32#4:281\n32#4:283\n32#4:285\n32#4:287\n32#4:289\n32#4:291\n32#4:293\n32#4:295\n*S KotlinDebug\n*F\n+ 1 IntRect.kt\nandroidx/compose/ui/unit/IntRect\n*L\n71#1:277\n71#1:278\n139#1:280\n143#1:282\n147#1:284\n151#1:286\n160#1:288\n164#1:290\n168#1:292\n173#1:294\n179#1:296\n139#1:279\n143#1:281\n147#1:283\n151#1:285\n160#1:287\n164#1:289\n168#1:291\n173#1:293\n179#1:295\n*E\n"})
public final class t {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f37260f = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f37262a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f37263b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f37264c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f37265d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    public static final a f37259e = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private static final t f37261g = new t(0, 0, 0, 0);

    /* JADX INFO: compiled from: IntRect.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Landroidx/compose/ui/unit/t$a;", "", "<init>", "()V", "Landroidx/compose/ui/unit/t;", "Zero", "Landroidx/compose/ui/unit/t;", "a", "()Landroidx/compose/ui/unit/t;", "b", "ui-unit"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @a9
        public static /* synthetic */ void b() {
        }

        @qd.l
        public final t a() {
            return t.f37261g;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public t(int i10, int i11, int i12, int i13) {
        this.f37262a = i10;
        this.f37263b = i11;
        this.f37264c = i12;
        this.f37265d = i13;
    }

    @a9
    public static /* synthetic */ void A() {
    }

    @a9
    public static /* synthetic */ void C() {
    }

    @a9
    public static /* synthetic */ void H() {
    }

    @a9
    public static /* synthetic */ void L() {
    }

    public static t h(t tVar, int i10, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            i10 = tVar.f37262a;
        }
        if ((i14 & 2) != 0) {
            i11 = tVar.f37263b;
        }
        if ((i14 & 4) != 0) {
            i12 = tVar.f37264c;
        }
        if ((i14 & 8) != 0) {
            i13 = tVar.f37265d;
        }
        tVar.getClass();
        return new t(i10, i11, i12, i13);
    }

    @a9
    public static /* synthetic */ void k() {
    }

    @a9
    public static /* synthetic */ void s() {
    }

    @a9
    public static /* synthetic */ void u() {
    }

    @a9
    public static /* synthetic */ void y() {
    }

    public final int B() {
        return this.f37263b;
    }

    public final long D() {
        return (((long) ((G() / 2) + this.f37262a)) << 32) | (((long) this.f37263b) & 4294967295L);
    }

    public final long E() {
        return (((long) this.f37263b) & 4294967295L) | (((long) this.f37262a) << 32);
    }

    public final long F() {
        return (((long) this.f37263b) & 4294967295L) | (((long) this.f37264c) << 32);
    }

    public final int G() {
        return this.f37264c - this.f37262a;
    }

    @a9
    @qd.l
    public final t I(int i10) {
        return new t(this.f37262a - i10, this.f37263b - i10, this.f37264c + i10, this.f37265d + i10);
    }

    @a9
    @qd.l
    public final t J(@qd.l t tVar) {
        return new t(Math.max(this.f37262a, tVar.f37262a), Math.max(this.f37263b, tVar.f37263b), Math.min(this.f37264c, tVar.f37264c), Math.min(this.f37265d, tVar.f37265d));
    }

    public final boolean K() {
        return this.f37262a >= this.f37264c || this.f37263b >= this.f37265d;
    }

    public final boolean M(@qd.l t tVar) {
        return this.f37264c > tVar.f37262a && tVar.f37264c > this.f37262a && this.f37265d > tVar.f37263b && tVar.f37265d > this.f37263b;
    }

    @a9
    @qd.l
    public final t N(int i10, int i11) {
        return new t(this.f37262a + i10, this.f37263b + i11, this.f37264c + i10, this.f37265d + i11);
    }

    @a9
    @qd.l
    public final t O(long j10) {
        int i10 = (int) (j10 >> 32);
        int i11 = (int) (j10 & 4294967295L);
        return new t(this.f37262a + i10, this.f37263b + i11, this.f37264c + i10, this.f37265d + i11);
    }

    public final int b() {
        return this.f37262a;
    }

    public final int c() {
        return this.f37263b;
    }

    public final int d() {
        return this.f37264c;
    }

    public final int e() {
        return this.f37265d;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return this.f37262a == tVar.f37262a && this.f37263b == tVar.f37263b && this.f37264c == tVar.f37264c && this.f37265d == tVar.f37265d;
    }

    public final boolean f(long j10) {
        int i10;
        int i11 = (int) (j10 >> 32);
        return i11 >= this.f37262a && i11 < this.f37264c && (i10 = (int) (j10 & 4294967295L)) >= this.f37263b && i10 < this.f37265d;
    }

    @qd.l
    public final t g(int i10, int i11, int i12, int i13) {
        return new t(i10, i11, i12, i13);
    }

    public int hashCode() {
        return Integer.hashCode(this.f37265d) + r1.a(this.f37264c, r1.a(this.f37263b, Integer.hashCode(this.f37262a) * 31, 31), 31);
    }

    @a9
    @qd.l
    public final t i(int i10) {
        return I(-i10);
    }

    public final int j() {
        return this.f37265d;
    }

    public final long l() {
        return (((long) ((G() / 2) + this.f37262a)) << 32) | (((long) this.f37265d) & 4294967295L);
    }

    public final long m() {
        return (((long) this.f37265d) & 4294967295L) | (((long) this.f37262a) << 32);
    }

    public final long n() {
        return (((long) this.f37265d) & 4294967295L) | (((long) this.f37264c) << 32);
    }

    public final long o() {
        return (((long) ((G() / 2) + this.f37262a)) << 32) | (((long) ((r() / 2) + this.f37263b)) & 4294967295L);
    }

    public final long p() {
        return (((long) this.f37262a) << 32) | (((long) ((r() / 2) + this.f37263b)) & 4294967295L);
    }

    public final long q() {
        return (((long) this.f37264c) << 32) | (((long) ((r() / 2) + this.f37263b)) & 4294967295L);
    }

    public final int r() {
        return this.f37265d - this.f37263b;
    }

    public final int t() {
        return this.f37262a;
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("IntRect.fromLTRB(");
        sb2.append(this.f37262a);
        sb2.append(", ");
        sb2.append(this.f37263b);
        sb2.append(", ");
        sb2.append(this.f37264c);
        sb2.append(", ");
        return j0.a(sb2, this.f37265d, ')');
    }

    public final int v() {
        return Math.max(Math.abs(G()), Math.abs(r()));
    }

    public final int w() {
        return Math.min(Math.abs(G()), Math.abs(r()));
    }

    public final int x() {
        return this.f37264c;
    }

    public final long z() {
        return (((long) r()) & 4294967295L) | (((long) G()) << 32);
    }
}