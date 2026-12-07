package androidx.compose.ui.graphics.painter;

import androidx.compose.foundation.h4;
import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.graphics.c3;
import androidx.compose.ui.graphics.drawscope.f;
import androidx.compose.ui.graphics.i2;
import androidx.compose.ui.graphics.l3;
import androidx.compose.ui.unit.r;
import androidx.compose.ui.unit.v;
import androidx.compose.ui.unit.w;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: BitmapPainter.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\u000e\u001a\u00020\r*\u00020\fH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0017\u001a\u00020\u00122\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u00122\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0096\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010&R\"\u0010.\u001a\u00020(8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010\u001f\"\u0004\b,\u0010-R\u0014\u0010/\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010&R\u0016\u0010\u0011\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u00100R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u00101R\u0014\u00104\u001a\u0002028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b%\u00103¨\u00065"}, d2 = {"Landroidx/compose/ui/graphics/painter/a;", "Landroidx/compose/ui/graphics/painter/e;", "Landroidx/compose/ui/graphics/l3;", "image", "Landroidx/compose/ui/unit/r;", "srcOffset", "Landroidx/compose/ui/unit/v;", "srcSize", "<init>", "(Landroidx/compose/ui/graphics/l3;JJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "o", "(JJ)J", "Landroidx/compose/ui/graphics/drawscope/f;", "", "l", "(Landroidx/compose/ui/graphics/drawscope/f;)V", "", "alpha", "", "a", "(F)Z", "Landroidx/compose/ui/graphics/i2;", "colorFilter", "b", "(Landroidx/compose/ui/graphics/i2;)Z", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "h", "Landroidx/compose/ui/graphics/l3;", "i", "J", "j", "Landroidx/compose/ui/graphics/c3;", "k", "I", "m", "n", "(I)V", "filterQuality", "size", "F", "Landroidx/compose/ui/graphics/i2;", "Lo0/n;", "()J", "intrinsicSize", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nBitmapPainter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BitmapPainter.kt\nandroidx/compose/ui/graphics/painter/BitmapPainter\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 5 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n*L\n1#1,155:1\n30#2:156\n30#2:172\n80#3:157\n60#3:159\n70#3:166\n80#3:173\n85#3:175\n90#3:177\n85#3:179\n90#3:181\n57#4:158\n61#4:165\n23#5,5:160\n23#5,5:167\n54#6:174\n59#6:176\n54#6:178\n59#6:180\n*S KotlinDebug\n*F\n+ 1 BitmapPainter.kt\nandroidx/compose/ui/graphics/painter/BitmapPainter\n*L\n70#1:156\n94#1:172\n70#1:157\n95#1:159\n96#1:166\n94#1:173\n123#1:175\n124#1:177\n125#1:179\n126#1:181\n95#1:158\n96#1:165\n95#1:160,5\n96#1:167,5\n123#1:174\n124#1:176\n125#1:178\n126#1:180\n*E\n"})
public final class a extends e {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f32833o = 8;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @l
    private final l3 f32834h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final long f32835i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final long f32836j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f32837k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final long f32838l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f32839m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @m
    private i2 f32840n;

    public /* synthetic */ a(l3 l3Var, long j10, long j11, DefaultConstructorMarker defaultConstructorMarker) {
        this(l3Var, j10, j11);
    }

    private final long o(long j10, long j11) {
        int i10;
        int i11;
        if (((int) (j10 >> 32)) < 0 || ((int) (j10 & 4294967295L)) < 0 || (i10 = (int) (j11 >> 32)) < 0 || (i11 = (int) (j11 & 4294967295L)) < 0 || i10 > this.f32834h.getWidth() || i11 > this.f32834h.getHeight()) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        return j11;
    }

    @Override // androidx.compose.ui.graphics.painter.e
    protected boolean a(float f10) {
        this.f32839m = f10;
        return true;
    }

    @Override // androidx.compose.ui.graphics.painter.e
    protected boolean b(@m i2 i2Var) {
        this.f32840n = i2Var;
        return true;
    }

    public boolean equals(@m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.g(this.f32834h, aVar.f32834h) && r.k(this.f32835i, aVar.f32835i) && v.h(this.f32836j, aVar.f32836j) && this.f32837k == aVar.f32837k;
    }

    public int hashCode() {
        return Integer.hashCode(this.f32837k) + h4.a(this.f32836j, h4.a(this.f32835i, this.f32834h.hashCode() * 31, 31), 31);
    }

    @Override // androidx.compose.ui.graphics.painter.e
    public long i() {
        return w.h(this.f32838l);
    }

    @Override // androidx.compose.ui.graphics.painter.e
    protected void l(@l f fVar) {
        f.J0(fVar, this.f32834h, this.f32835i, this.f32836j, 0L, (((long) Math.round(Float.intBitsToFloat((int) (fVar.e() >> 32)))) << 32) | (((long) Math.round(Float.intBitsToFloat((int) (fVar.e() & 4294967295L)))) & 4294967295L), this.f32839m, null, this.f32840n, 0, this.f32837k, 328, null);
    }

    public final int m() {
        return this.f32837k;
    }

    public final void n(int i10) {
        this.f32837k = i10;
    }

    @l
    public String toString() {
        return "BitmapPainter(image=" + this.f32834h + ", srcOffset=" + ((Object) r.v(this.f32835i)) + ", srcSize=" + ((Object) v.p(this.f32836j)) + ", filterQuality=" + ((Object) c3.k(this.f32837k)) + ')';
    }

    private a(l3 l3Var, long j10, long j11) {
        this.f32834h = l3Var;
        this.f32835i = j10;
        this.f32836j = j11;
        c3.f32223b.getClass();
        this.f32837k = c3.f32225d;
        o(j10, j11);
        this.f32838l = j11;
        this.f32839m = 1.0f;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public a(l3 l3Var, long j10, long j11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i10 & 2) != 0) {
            r.f37255b.getClass();
            j10 = r.f37256c;
        }
        long j12 = j10;
        if ((i10 & 4) != 0) {
            j11 = (((long) l3Var.getWidth()) << 32) | (((long) l3Var.getHeight()) & 4294967295L);
        }
        this(l3Var, j12, j11);
    }
}