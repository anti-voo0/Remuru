package androidx.compose.foundation.text;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TextLayoutResultProxy.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0017\b\u0001\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\n\u001a\u00020\t*\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\t2\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u000f2\b\b\u0002\u0010\u0017\u001a\u00020\r¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\t¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\tH\u0000¢\u0006\u0004\b\u001d\u0010\u000bJ\u0017\u0010\u001e\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\tH\u0000¢\u0006\u0004\b\u001e\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u001f\u001a\u0004\b \u0010!R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R$\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010#\u001a\u0004\b\"\u0010%\"\u0004\b(\u0010'¨\u0006)"}, d2 = {"Landroidx/compose/foundation/text/r8;", "", "Landroidx/compose/ui/text/m4;", "value", "Landroidx/compose/ui/layout/j0;", "innerTextFieldCoordinates", "decorationBoxCoordinates", "<init>", "(Landroidx/compose/ui/text/m4;Landroidx/compose/ui/layout/j0;Landroidx/compose/ui/layout/j0;)V", "Lo0/g;", "a", "(J)J", "position", "", "coerceInVisibleBounds", "", "g", "(JZ)I", "", "vertical", "f", "(F)I", "lineIndex", "visibleEnd", "d", "(IZ)I", "offset", "j", "(J)Z", "m", "n", "Landroidx/compose/ui/text/m4;", "i", "()Landroidx/compose/ui/text/m4;", "b", "Landroidx/compose/ui/layout/j0;", "c", "()Landroidx/compose/ui/layout/j0;", "l", "(Landroidx/compose/ui/layout/j0;)V", "k", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nTextLayoutResultProxy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextLayoutResultProxy.kt\nandroidx/compose/foundation/text/TextLayoutResultProxy\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 5 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,133:1\n30#2:134\n53#3,3:135\n70#3:139\n70#3:142\n60#3:145\n60#3:148\n69#4:138\n69#4:141\n65#4:144\n65#4:147\n23#5:140\n23#5:143\n23#5:146\n23#5:149\n1#6:150\n*S KotlinDebug\n*F\n+ 1 TextLayoutResultProxy.kt\nandroidx/compose/foundation/text/TextLayoutResultProxy\n*L\n60#1:134\n60#1:135,3\n61#1:139\n75#1:142\n76#1:145\n77#1:148\n61#1:138\n75#1:141\n76#1:144\n77#1:147\n61#1:140\n75#1:143\n76#1:146\n77#1:149\n*E\n"})
public final class r8 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f15200d = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.text.m4 f15201a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.layout.j0 f15202b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.layout.j0 f15203c;

    public r8(@qd.l androidx.compose.ui.text.m4 m4Var, @qd.m androidx.compose.ui.layout.j0 j0Var, @qd.m androidx.compose.ui.layout.j0 j0Var2) {
        this.f15201a = m4Var;
        this.f15202b = j0Var;
        this.f15203c = j0Var2;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final long a(long j10) {
        o0.j jVarT;
        androidx.compose.ui.layout.j0 j0Var = this.f15202b;
        if (j0Var == null) {
            o0.j.f114495e.getClass();
            jVarT = o0.j.f114497g;
        } else {
            if (j0Var.z()) {
                androidx.compose.ui.layout.j0 j0Var2 = this.f15203c;
                jVarT = null;
                if (j0Var2 != null) {
                    jVarT = androidx.compose.ui.layout.j0.T(j0Var2, j0Var, false, 2, null);
                }
            } else {
                o0.j.f114495e.getClass();
                jVarT = o0.j.f114497g;
            }
            if (jVarT == null) {
            }
        }
        return s8.b(j10, jVarT);
    }

    public static int e(r8 r8Var, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        return r8Var.f15201a.p(i10, z10);
    }

    public static /* synthetic */ int h(r8 r8Var, long j10, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        return r8Var.g(j10, z10);
    }

    @qd.m
    public final androidx.compose.ui.layout.j0 b() {
        return this.f15203c;
    }

    @qd.m
    public final androidx.compose.ui.layout.j0 c() {
        return this.f15202b;
    }

    public final int d(int i10, boolean z10) {
        return this.f15201a.p(i10, z10);
    }

    public final int f(float f10) {
        return this.f15201a.s(Float.intBitsToFloat((int) (m(a((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(f10)) & 4294967295L))) & 4294967295L)));
    }

    public final int g(long j10, boolean z10) {
        if (z10) {
            j10 = a(j10);
        }
        return this.f15201a.y(m(j10));
    }

    @qd.l
    public final androidx.compose.ui.text.m4 i() {
        return this.f15201a;
    }

    public final boolean j(long j10) {
        long jM = m(a(j10));
        int iS = this.f15201a.s(Float.intBitsToFloat((int) (4294967295L & jM)));
        int i10 = (int) (jM >> 32);
        return Float.intBitsToFloat(i10) >= this.f15201a.t(iS) && Float.intBitsToFloat(i10) <= this.f15201a.u(iS);
    }

    public final void k(@qd.m androidx.compose.ui.layout.j0 j0Var) {
        this.f15203c = j0Var;
    }

    public final void l(@qd.m androidx.compose.ui.layout.j0 j0Var) {
        this.f15202b = j0Var;
    }

    public final long m(long j10) {
        androidx.compose.ui.layout.j0 j0Var;
        androidx.compose.ui.layout.j0 j0Var2 = this.f15202b;
        if (j0Var2 == null) {
            return j10;
        }
        if (!j0Var2.z()) {
            j0Var2 = null;
        }
        if (j0Var2 == null || (j0Var = this.f15203c) == null) {
            return j10;
        }
        androidx.compose.ui.layout.j0 j0Var3 = j0Var.z() ? j0Var : null;
        return j0Var3 == null ? j10 : j0Var2.w0(j0Var3, j10);
    }

    public final long n(long j10) {
        androidx.compose.ui.layout.j0 j0Var;
        androidx.compose.ui.layout.j0 j0Var2 = this.f15202b;
        if (j0Var2 == null) {
            return j10;
        }
        if (!j0Var2.z()) {
            j0Var2 = null;
        }
        if (j0Var2 == null || (j0Var = this.f15203c) == null) {
            return j10;
        }
        androidx.compose.ui.layout.j0 j0Var3 = j0Var.z() ? j0Var : null;
        return j0Var3 == null ? j10 : j0Var3.w0(j0Var2, j10);
    }

    public /* synthetic */ r8(androidx.compose.ui.text.m4 m4Var, androidx.compose.ui.layout.j0 j0Var, androidx.compose.ui.layout.j0 j0Var2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(m4Var, (i10 & 2) != 0 ? null : j0Var, (i10 & 4) != 0 ? null : j0Var2);
    }
}