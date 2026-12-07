package t0;

import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.input.pointer.f0;
import androidx.compose.ui.input.pointer.t;
import androidx.compose.ui.unit.d0;
import androidx.compose.ui.unit.e0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import qd.l;
import t0.g;

/* JADX INFO: compiled from: PlatformVelocityTracker.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u001f\u0010\u000f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\nJ\u000f\u0010\u0016\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0016\u0010\u0003R\u0014\u0010\u0019\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001bR\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001bR\"\u0010#\u001a\u00020\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010&\u001a\u00020\f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u001e\u001a\u0004\b$\u0010 \"\u0004\b%\u0010\"¨\u0006'"}, d2 = {"Lt0/b;", "Lt0/d;", "<init>", "()V", "Landroidx/compose/ui/input/pointer/f0;", "event", "Lo0/g;", "offset", "", "e", "(Landroidx/compose/ui/input/pointer/f0;J)V", "f", "", "timeMillis", "position", "b", "(JJ)V", "Landroidx/compose/ui/unit/d0;", "maximumVelocity", "a", "(J)J", "c", "d", "Lt0/g$a;", "Lt0/g$a;", "strategy", "Lt0/g;", "Lt0/g;", "xVelocityTracker", "yVelocityTracker", "J", "g", "()J", "i", "(J)V", "currentPointerPositionAccumulator", "h", "j", "lastMoveEventTimeStamp", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nPlatformVelocityTracker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlatformVelocityTracker.kt\nandroidx/compose/ui/input/pointer/util/DefaultVelocityTracker\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 6 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,170:1\n65#2:171\n69#2:174\n60#3:172\n70#3:175\n23#4:173\n23#4:176\n57#5,4:177\n35#6,5:181\n35#6,5:186\n*S KotlinDebug\n*F\n+ 1 PlatformVelocityTracker.kt\nandroidx/compose/ui/input/pointer/util/DefaultVelocityTracker\n*L\n75#1:171\n76#1:174\n75#1:172\n76#1:175\n75#1:173\n76#1:176\n80#1:177,4\n116#1:181,5\n154#1:186,5\n*E\n"})
public final class b implements d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f118581f = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final g.a f118582a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private final g f118583b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    private final g f118584c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f118585d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f118586e;

    public b() {
        g.a aVar = g.a.Lsq2;
        this.f118582a = aVar;
        boolean z10 = false;
        int i10 = 1;
        DefaultConstructorMarker defaultConstructorMarker = null;
        this.f118583b = new g(z10, aVar, i10, defaultConstructorMarker);
        this.f118584c = new g(z10, aVar, i10, defaultConstructorMarker);
        o0.g.f114490b.getClass();
        this.f118585d = o0.g.c();
    }

    private final void e(f0 f0Var, long j10) {
        if (t.c(f0Var)) {
            this.f118585d = f0Var.x();
            d();
        }
        long jB = f0Var.B();
        List<androidx.compose.ui.input.pointer.e> listT = f0Var.t();
        int size = listT.size();
        int i10 = 0;
        while (i10 < size) {
            androidx.compose.ui.input.pointer.e eVar = listT.get(i10);
            long jV = o0.g.v(eVar.c(), jB);
            long jC = eVar.c();
            this.f118585d = o0.g.w(this.f118585d, jV);
            b(eVar.e(), o0.g.w(this.f118585d, j10));
            i10++;
            jB = jC;
        }
        this.f118585d = o0.g.w(this.f118585d, o0.g.v(f0Var.x(), jB));
        b(f0Var.H(), o0.g.w(this.f118585d, j10));
    }

    private final void f(f0 f0Var, long j10) {
        if (t.c(f0Var)) {
            d();
        }
        if (!t.e(f0Var)) {
            List<androidx.compose.ui.input.pointer.e> listT = f0Var.t();
            int size = listT.size();
            for (int i10 = 0; i10 < size; i10++) {
                androidx.compose.ui.input.pointer.e eVar = listT.get(i10);
                b(eVar.e(), o0.g.w(eVar.a(), j10));
            }
            b(f0Var.H(), o0.g.w(f0Var.v(), j10));
        }
        if (t.e(f0Var) && f0Var.H() - this.f118586e > 40) {
            d();
        }
        this.f118586e = f0Var.H();
    }

    @Override // t0.d
    public long a(long j10) {
        if (!(d0.l(j10) > 0.0f && d0.n(j10) > 0.0f)) {
            u0.a.i("maximumVelocity should be a positive value. You specified=" + ((Object) d0.t(j10)));
        }
        return e0.a(this.f118583b.d(d0.l(j10)), this.f118584c.d(d0.n(j10)));
    }

    @Override // t0.d
    public void b(long j10, long j11) {
        this.f118583b.a(j10, Float.intBitsToFloat((int) (j11 >> 32)));
        this.f118584c.a(j10, Float.intBitsToFloat((int) (j11 & 4294967295L)));
    }

    @Override // t0.d
    public void c(@l f0 f0Var, long j10) {
        if (i.i()) {
            f(f0Var, j10);
        } else {
            e(f0Var, j10);
        }
    }

    @Override // t0.d
    public void d() {
        this.f118583b.f();
        this.f118584c.f();
        this.f118586e = 0L;
    }

    public final long g() {
        return this.f118585d;
    }

    public final long h() {
        return this.f118586e;
    }

    public final void i(long j10) {
        this.f118585d = j10;
    }

    public final void j(long j10) {
        this.f118586e = j10;
    }
}