package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: RowColumnImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\b\u0081@\u0018\u00002\u00020\u0001B)\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bB\u0019\b\u0016\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eB\u0011\b\u0002\u0012\u0006\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u0010J\r\u0010\u0011\u001a\u00020\u0000¢\u0006\u0004\b\u0011\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0012\u0010\u000eJ\u0015\u0010\u0013\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0015\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0015\u0010\u0014J5\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u000f\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0012\u0010\u0003\u001a\u00020\u00028Æ\u0002¢\u0006\u0006\u001a\u0004\b#\u0010$R\u0012\u0010\u0004\u001a\u00020\u00028Æ\u0002¢\u0006\u0006\u001a\u0004\b%\u0010$R\u0012\u0010\u0005\u001a\u00020\u00028Æ\u0002¢\u0006\u0006\u001a\u0004\b&\u0010$R\u0012\u0010\u0006\u001a\u00020\u00028Æ\u0002¢\u0006\u0006\u001a\u0004\b'\u0010$\u0088\u0001\u000f\u0092\u0001\u00020\t¨\u0006("}, d2 = {"Landroidx/compose/foundation/layout/w7;", "", "", "mainAxisMin", "mainAxisMax", "crossAxisMin", "crossAxisMax", "b", "(IIII)J", "Landroidx/compose/ui/unit/c;", "c", "Landroidx/compose/foundation/layout/e7;", "orientation", "d", "(JLandroidx/compose/foundation/layout/e7;)J", "value", "(J)J", "p", "q", "o", "(JLandroidx/compose/foundation/layout/e7;)I", "n", "e", "(JIIII)J", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "l", "(J)I", "k", "j", "i", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
@JvmInline
@SourceDebugExtension({"SMAP\nRowColumnImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RowColumnImpl.kt\nandroidx/compose/foundation/layout/OrientationIndependentConstraints\n*L\n1#1,659:1\n166#1:660\n169#1:661\n175#1:662\n172#1:663\n175#1:664\n166#1,10:665\n172#1,4:675\n166#1,4:679\n169#1:683\n175#1:684\n175#1:685\n169#1:686\n166#1:687\n169#1:688\n172#1:689\n175#1:690\n*S KotlinDebug\n*F\n+ 1 RowColumnImpl.kt\nandroidx/compose/foundation/layout/OrientationIndependentConstraints\n*L\n204#1:660\n205#1:661\n206#1:662\n206#1:663\n207#1:664\n213#1:665,10\n215#1:675,4\n215#1:679,4\n221#1:683\n223#1:684\n229#1:685\n231#1:686\n235#1:687\n236#1:688\n237#1:689\n238#1:690\n*E\n"})
public final class w7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f10612a;

    private /* synthetic */ w7(long j10) {
        this.f10612a = j10;
    }

    public static final /* synthetic */ w7 a(long j10) {
        return new w7(j10);
    }

    public static long b(int i10, int i11, int i12, int i13) {
        return androidx.compose.ui.unit.d.a(i10, i11, i12, i13);
    }

    private static long c(long j10) {
        return j10;
    }

    public static long d(long j10, @qd.l e7 e7Var) {
        e7 e7Var2 = e7.Horizontal;
        return androidx.compose.ui.unit.d.a(e7Var == e7Var2 ? androidx.compose.ui.unit.c.r(j10) : androidx.compose.ui.unit.c.q(j10), e7Var == e7Var2 ? androidx.compose.ui.unit.c.p(j10) : androidx.compose.ui.unit.c.o(j10), e7Var == e7Var2 ? androidx.compose.ui.unit.c.q(j10) : androidx.compose.ui.unit.c.r(j10), e7Var == e7Var2 ? androidx.compose.ui.unit.c.o(j10) : androidx.compose.ui.unit.c.p(j10));
    }

    public static final long e(long j10, int i10, int i11, int i12, int i13) {
        return androidx.compose.ui.unit.d.a(i10, i11, i12, i13);
    }

    public static long f(long j10, int i10, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            i10 = androidx.compose.ui.unit.c.r(j10);
        }
        if ((i14 & 2) != 0) {
            i11 = androidx.compose.ui.unit.c.p(j10);
        }
        if ((i14 & 4) != 0) {
            i12 = androidx.compose.ui.unit.c.q(j10);
        }
        if ((i14 & 8) != 0) {
            i13 = androidx.compose.ui.unit.c.o(j10);
        }
        return androidx.compose.ui.unit.d.a(i10, i11, i12, i13);
    }

    public static boolean g(long j10, Object obj) {
        return (obj instanceof w7) && androidx.compose.ui.unit.c.g(j10, ((w7) obj).f10612a);
    }

    public static final boolean h(long j10, long j11) {
        return androidx.compose.ui.unit.c.g(j10, j11);
    }

    public static final int i(long j10) {
        return androidx.compose.ui.unit.c.o(j10);
    }

    public static final int j(long j10) {
        return androidx.compose.ui.unit.c.q(j10);
    }

    public static final int k(long j10) {
        return androidx.compose.ui.unit.c.p(j10);
    }

    public static final int l(long j10) {
        return androidx.compose.ui.unit.c.r(j10);
    }

    public static int m(long j10) {
        return Long.hashCode(j10);
    }

    public static final int n(long j10, @qd.l e7 e7Var) {
        return e7Var == e7.Horizontal ? androidx.compose.ui.unit.c.o(j10) : androidx.compose.ui.unit.c.p(j10);
    }

    public static final int o(long j10, @qd.l e7 e7Var) {
        return e7Var == e7.Horizontal ? androidx.compose.ui.unit.c.p(j10) : androidx.compose.ui.unit.c.o(j10);
    }

    public static final long p(long j10) {
        return androidx.compose.ui.unit.d.a(androidx.compose.ui.unit.c.r(j10), androidx.compose.ui.unit.c.p(j10), androidx.compose.ui.unit.c.o(j10) != Integer.MAX_VALUE ? androidx.compose.ui.unit.c.o(j10) : androidx.compose.ui.unit.c.q(j10), androidx.compose.ui.unit.c.o(j10));
    }

    public static final long q(long j10, @qd.l e7 e7Var) {
        return e7Var == e7.Horizontal ? androidx.compose.ui.unit.d.a(androidx.compose.ui.unit.c.r(j10), androidx.compose.ui.unit.c.p(j10), androidx.compose.ui.unit.c.q(j10), androidx.compose.ui.unit.c.o(j10)) : androidx.compose.ui.unit.d.a(androidx.compose.ui.unit.c.q(j10), androidx.compose.ui.unit.c.o(j10), androidx.compose.ui.unit.c.r(j10), androidx.compose.ui.unit.c.p(j10));
    }

    public static String r(long j10) {
        return "OrientationIndependentConstraints(value=" + ((Object) androidx.compose.ui.unit.c.w(j10)) + ')';
    }

    public boolean equals(Object obj) {
        return g(this.f10612a, obj);
    }

    public int hashCode() {
        return Long.hashCode(this.f10612a);
    }

    public final /* synthetic */ long s() {
        return this.f10612a;
    }

    public String toString() {
        return r(this.f10612a);
    }
}