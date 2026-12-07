package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Grid.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\fJ\u0017\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\fJ\u0017\u0010\u0014\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0016\u0010\fJ\u0017\u0010\u0017\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0017\u0010\fJ\u0017\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0018\u0010\fJ\u0017\u0010\u0019\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0019\u0010\u0015J\u0017\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001b\u0010\fJ\u001f\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\n2\u0006\u0010 \u001a\u00020\bH\u0016¢\u0006\u0004\b!\u0010\fJ\u0017\u0010\"\u001a\u00020\n2\u0006\u0010 \u001a\u00020\bH\u0016¢\u0006\u0004\b\"\u0010\fJ\u0014\u0010#\u001a\u00020\u0010*\u00020\bH\u0097\u0001¢\u0006\u0004\b#\u0010$J\u0014\u0010&\u001a\u00020\u0010*\u00020%H\u0097\u0001¢\u0006\u0004\b&\u0010'J\u0014\u0010)\u001a\u00020(*\u00020\bH\u0097\u0001¢\u0006\u0004\b)\u0010*J\u0014\u0010+\u001a\u00020(*\u00020%H\u0097\u0001¢\u0006\u0004\b+\u0010,J\u0014\u0010-\u001a\u00020\b*\u00020(H\u0097\u0001¢\u0006\u0004\b-\u0010.J\u0014\u0010/\u001a\u00020\b*\u00020\u0010H\u0097\u0001¢\u0006\u0004\b/\u0010$J\u0014\u00100\u001a\u00020\b*\u00020%H\u0097\u0001¢\u0006\u0004\b0\u0010'J\u0014\u00101\u001a\u00020%*\u00020(H\u0097\u0001¢\u0006\u0004\b1\u00102J\u0014\u00103\u001a\u00020%*\u00020\u0010H\u0097\u0001¢\u0006\u0004\b3\u00104J\u0014\u00105\u001a\u00020%*\u00020\bH\u0097\u0001¢\u0006\u0004\b5\u00104J\u0014\u00108\u001a\u000207*\u000206H\u0097\u0001¢\u0006\u0004\b8\u00109J\u0014\u0010<\u001a\u00020;*\u00020:H\u0097\u0001¢\u0006\u0004\b<\u0010=J\u0014\u0010>\u001a\u00020:*\u00020;H\u0097\u0001¢\u0006\u0004\b>\u0010=R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR\u0017\u0010H\u001a\u00020C8\u0006¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR\u0017\u0010K\u001a\u00020C8\u0006¢\u0006\f\n\u0004\bI\u0010E\u001a\u0004\bJ\u0010GR\"\u0010Q\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010\fR\"\u0010U\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bR\u0010M\u001a\u0004\bS\u0010O\"\u0004\bT\u0010\fR\"\u0010]\u001a\u00020V8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R\u0014\u0010\u0003\u001a\u00020\u00108\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\b^\u0010OR\u0014\u0010`\u001a\u00020\u00108\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\b_\u0010O¨\u0006a"}, d2 = {"Landroidx/compose/foundation/layout/w5;", "Landroidx/compose/foundation/layout/v5;", "Landroidx/compose/ui/unit/e;", "density", "Landroidx/compose/ui/unit/c;", "constraints", "<init>", "(Landroidx/compose/ui/unit/e;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/unit/i;", "size", "", "s3", "(F)V", "Landroidx/compose/foundation/layout/u5;", "weight", "F9", "", "percentage", "z5", "Landroidx/compose/foundation/layout/g6;", "b9", "(J)V", "Z6", "a3", "J2", "Y6", "all", "g0", "row", "column", "v0", "(FF)V", "gap", "a0", "p0", "va", "(F)F", "Landroidx/compose/ui/unit/a0;", "s8", "(J)F", "", "f8", "(F)I", "Ha", "(J)I", "I4", "(I)F", "K4", "H", "F1", "(I)J", "I1", "(F)J", "i0", "Landroidx/compose/ui/unit/l;", "Lo0/j;", "U4", "(Landroidx/compose/ui/unit/l;)Lo0/j;", "Landroidx/compose/ui/unit/m;", "Lo0/n;", "E5", "(J)J", "O0", "b", "J", "j", "()J", "Landroidx/collection/f2;", "c", "Landroidx/collection/f2;", "o", "()Landroidx/collection/f2;", "columnSpecs", "d", "z", "rowSpecs", "e", "F", "i", "()F", "G", "columnGap", "f", "w", "L", "rowGap", "Landroidx/compose/foundation/layout/x5;", "g", "I", "fb", "()I", "i7", "(I)V", "flow", "a", "s0", "fontScale", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGrid.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Grid.kt\nandroidx/compose/foundation/layout/GridConfigurationScopeImpl\n+ 2 LongList.kt\nandroidx/collection/LongListKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Grid.kt\nandroidx/compose/foundation/layout/GridFlow$Companion\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2182:1\n908#2:2183\n908#2:2184\n118#3:2185\n118#3:2186\n428#4:2187\n1#5:2188\n*S KotlinDebug\n*F\n+ 1 Grid.kt\nandroidx/compose/foundation/layout/GridConfigurationScopeImpl\n*L\n791#1:2183\n792#1:2184\n793#1:2185\n794#1:2186\n796#1:2187\n*E\n"})
final class w5 implements v5, androidx.compose.ui.unit.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ androidx.compose.ui.unit.e f10603a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f10604b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.collection.f2 f10605c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final androidx.collection.f2 f10606d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f10607e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f10608f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f10609g;

    public /* synthetic */ w5(androidx.compose.ui.unit.e eVar, long j10, DefaultConstructorMarker defaultConstructorMarker) {
        this(eVar, j10);
    }

    @Override // androidx.compose.ui.unit.e
    @androidx.compose.runtime.a9
    public long E5(long j10) {
        return this.f10603a.E5(j10);
    }

    @Override // androidx.compose.ui.unit.e
    @androidx.compose.runtime.a9
    public long F1(int i10) {
        return this.f10603a.F1(i10);
    }

    @Override // androidx.compose.foundation.layout.v5
    public void F9(float f10) {
        b9(g6.f9979b.b(f10));
    }

    public final void G(float f10) {
        this.f10607e = f10;
    }

    @Override // androidx.compose.ui.unit.o
    @androidx.compose.runtime.a9
    public float H(long j10) {
        return this.f10603a.H(j10);
    }

    @Override // androidx.compose.ui.unit.e
    @androidx.compose.runtime.a9
    public int Ha(long j10) {
        return this.f10603a.Ha(j10);
    }

    @Override // androidx.compose.ui.unit.e
    @androidx.compose.runtime.a9
    public long I1(float f10) {
        return this.f10603a.I1(f10);
    }

    @Override // androidx.compose.ui.unit.e
    @androidx.compose.runtime.a9
    public float I4(int i10) {
        return this.f10603a.I4(i10);
    }

    @Override // androidx.compose.foundation.layout.v5
    public void J2(float f10) {
        Y6(g6.f9979b.d(f10));
    }

    @Override // androidx.compose.ui.unit.e
    @androidx.compose.runtime.a9
    public float K4(float f10) {
        return this.f10603a.K4(f10);
    }

    public final void L(float f10) {
        this.f10608f = f10;
    }

    @Override // androidx.compose.ui.unit.e
    @androidx.compose.runtime.a9
    public long O0(long j10) {
        return this.f10603a.O0(j10);
    }

    @Override // androidx.compose.ui.unit.e
    @androidx.compose.runtime.a9
    @qd.l
    public o0.j U4(@qd.l androidx.compose.ui.unit.l lVar) {
        return this.f10603a.U4(lVar);
    }

    @Override // androidx.compose.foundation.layout.v5
    public void Y6(long j10) {
        this.f10606d.b0(j10);
    }

    @Override // androidx.compose.foundation.layout.v5
    public void Z6(float f10) {
        Y6(g6.f9979b.a(f10));
    }

    @Override // androidx.compose.ui.unit.e
    public float a() {
        return this.f10603a.a();
    }

    @Override // androidx.compose.foundation.layout.v5
    public void a0(float f10) {
        if (f10 < 0.0f) {
            throw new IllegalArgumentException("Column gap must be non-negative");
        }
        this.f10607e = f10;
    }

    @Override // androidx.compose.foundation.layout.v5
    public void a3(float f10) {
        Y6(g6.f9979b.b(f10));
    }

    @Override // androidx.compose.foundation.layout.v5
    public void b9(long j10) {
        this.f10605c.b0(j10);
    }

    @Override // androidx.compose.ui.unit.e
    @androidx.compose.runtime.a9
    public int f8(float f10) {
        return this.f10603a.f8(f10);
    }

    @Override // androidx.compose.foundation.layout.v5
    public int fb() {
        return this.f10609g;
    }

    @Override // androidx.compose.foundation.layout.v5
    public void g0(float f10) {
        if (f10 < 0.0f) {
            throw new IllegalArgumentException("Gap must be non-negative");
        }
        this.f10607e = f10;
        this.f10608f = f10;
    }

    public final float i() {
        return this.f10607e;
    }

    @Override // androidx.compose.ui.unit.o
    @androidx.compose.runtime.a9
    public long i0(float f10) {
        return this.f10603a.i0(f10);
    }

    @Override // androidx.compose.foundation.layout.v5
    public void i7(int i10) {
        this.f10609g = i10;
    }

    @Override // androidx.compose.foundation.layout.v5
    public long j() {
        return this.f10604b;
    }

    @qd.l
    public final androidx.collection.f2 o() {
        return this.f10605c;
    }

    @Override // androidx.compose.foundation.layout.v5
    public void p0(float f10) {
        if (f10 < 0.0f) {
            throw new IllegalArgumentException("Row gap must be non-negative");
        }
        this.f10608f = f10;
    }

    @Override // androidx.compose.ui.unit.o
    public float s0() {
        return this.f10603a.s0();
    }

    @Override // androidx.compose.foundation.layout.v5
    public void s3(float f10) {
        b9(g6.f9979b.a(f10));
    }

    @Override // androidx.compose.ui.unit.e
    @androidx.compose.runtime.a9
    public float s8(long j10) {
        return this.f10603a.s8(j10);
    }

    @Override // androidx.compose.foundation.layout.v5
    public void v0(float f10, float f11) {
        if (f10 < 0.0f) {
            throw new IllegalArgumentException("Row gap must be non-negative");
        }
        if (f11 < 0.0f) {
            throw new IllegalArgumentException("Column gap must be non-negative");
        }
        this.f10608f = f10;
        this.f10607e = f11;
    }

    @Override // androidx.compose.ui.unit.e
    @androidx.compose.runtime.a9
    public float va(float f10) {
        return this.f10603a.va(f10);
    }

    public final float w() {
        return this.f10608f;
    }

    @qd.l
    public final androidx.collection.f2 z() {
        return this.f10606d;
    }

    @Override // androidx.compose.foundation.layout.v5
    public void z5(float f10) {
        b9(g6.f9979b.d(f10));
    }

    private w5(androidx.compose.ui.unit.e eVar, long j10) {
        this.f10603a = eVar;
        this.f10604b = j10;
        this.f10605c = new androidx.collection.f2(0, 1, null);
        this.f10606d = new androidx.collection.f2(0, 1, null);
        float f10 = 0;
        this.f10607e = f10;
        this.f10608f = f10;
        this.f10609g = 0;
    }
}