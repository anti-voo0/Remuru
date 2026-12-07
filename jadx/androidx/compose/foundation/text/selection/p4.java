package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.r8;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TextPreparedSelection.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0010\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\u000e\u001a\u00020\f*\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ0\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00142\u0019\u0010\u0013\u001a\u0015\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0010¢\u0006\u0002\b\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0000¢\u0006\u0004\b\u0019\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0011\u0010#\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\"\u0010\u001d¨\u0006$"}, d2 = {"Landroidx/compose/foundation/text/selection/p4;", "Landroidx/compose/foundation/text/selection/m;", "Landroidx/compose/ui/text/input/y0;", "currentValue", "Landroidx/compose/ui/text/input/m0;", "offsetMapping", "Landroidx/compose/foundation/text/r8;", "layoutResultProxy", "Landroidx/compose/foundation/text/selection/u5;", "state", "<init>", "(Landroidx/compose/ui/text/input/y0;Landroidx/compose/ui/text/input/m0;Landroidx/compose/foundation/text/r8;Landroidx/compose/foundation/text/selection/u5;)V", "", "pagesAmount", "k0", "(Landroidx/compose/foundation/text/r8;I)I", "Lkotlin/Function1;", "Landroidx/compose/ui/text/input/j;", "Lkotlin/ExtensionFunctionType;", "or", "", "g0", "(Lkotlin/jvm/functions/Function1;)Ljava/util/List;", "m0", "()Landroidx/compose/foundation/text/selection/p4;", "l0", "k", "Landroidx/compose/ui/text/input/y0;", "h0", "()Landroidx/compose/ui/text/input/y0;", "l", "Landroidx/compose/foundation/text/r8;", "i0", "()Landroidx/compose/foundation/text/r8;", "j0", "value", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nTextPreparedSelection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextPreparedSelection.kt\nandroidx/compose/foundation/text/selection/TextFieldPreparedSelection\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 TextPreparedSelection.kt\nandroidx/compose/foundation/text/selection/BaseTextPreparedSelection\n+ 4 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 7 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n*L\n1#1,413:1\n1#2:414\n75#3,7:415\n75#3,7:422\n61#4:429\n70#5:430\n53#5,3:433\n23#6:431\n30#7:432\n*S KotlinDebug\n*F\n+ 1 TextPreparedSelection.kt\nandroidx/compose/foundation/text/selection/TextFieldPreparedSelection\n*L\n392#1:415,7\n395#1:422,7\n409#1:429\n409#1:430\n410#1:433,3\n409#1:431\n410#1:432\n*E\n"})
public final class p4 extends m<p4> {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f15587m = 8;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.text.input.y0 f15588k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.m
    private final r8 f15589l;

    public /* synthetic */ p4(androidx.compose.ui.text.input.y0 y0Var, androidx.compose.ui.text.input.m0 m0Var, r8 r8Var, u5 u5Var, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(y0Var, (i10 & 2) != 0 ? androidx.compose.ui.text.input.m0.f36717a.a() : m0Var, r8Var, (i10 & 8) != 0 ? new u5() : u5Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final int k0(r8 r8Var, int i10) {
        o0.j jVarT;
        androidx.compose.ui.layout.j0 j0VarC = r8Var.c();
        if (j0VarC != null) {
            androidx.compose.ui.layout.j0 j0VarB = r8Var.b();
            jVarT = j0VarB != null ? androidx.compose.ui.layout.j0.T(j0VarB, j0VarC, false, 2, null) : null;
            if (jVarT == null) {
                o0.j.f114495e.getClass();
                jVarT = o0.j.f114497g;
            }
        }
        o0.j jVarE = r8Var.i().e(s().b(androidx.compose.ui.text.t4.i(this.f15588k.l())));
        return s().a(r8Var.i().y((((long) Float.floatToRawIntBits(jVarE.t())) << 32) | (((long) Float.floatToRawIntBits((Float.intBitsToFloat((int) (jVarT.z() & 4294967295L)) * i10) + jVarE.B())) & 4294967295L)));
    }

    @qd.m
    public final List<androidx.compose.ui.text.input.j> g0(@qd.l Function1<? super p4, ? extends androidx.compose.ui.text.input.j> function1) {
        if (!androidx.compose.ui.text.t4.h(A())) {
            return CollectionsKt.Q(new androidx.compose.ui.text.input.b("", 0), new androidx.compose.ui.text.input.v0(androidx.compose.ui.text.t4.l(A()), androidx.compose.ui.text.t4.l(A())));
        }
        androidx.compose.ui.text.input.j jVarInvoke = function1.invoke(this);
        if (jVarInvoke != null) {
            return CollectionsKt.l(jVarInvoke);
        }
        return null;
    }

    @qd.l
    public final androidx.compose.ui.text.input.y0 h0() {
        return this.f15588k;
    }

    @qd.m
    public final r8 i0() {
        return this.f15589l;
    }

    @qd.l
    public final androidx.compose.ui.text.input.y0 j0() {
        return androidx.compose.ui.text.input.y0.h(this.f15588k, g(), A(), null, 4, null);
    }

    @qd.l
    public final p4 l0() {
        r8 r8Var;
        if (C().length() > 0 && (r8Var = this.f15589l) != null) {
            int iK0 = k0(r8Var, 1);
            b0(iK0, iK0);
        }
        return this;
    }

    @qd.l
    public final p4 m0() {
        r8 r8Var;
        if (C().length() > 0 && (r8Var = this.f15589l) != null) {
            int iK0 = k0(r8Var, -1);
            b0(iK0, iK0);
        }
        return this;
    }

    public p4(@qd.l androidx.compose.ui.text.input.y0 y0Var, @qd.l androidx.compose.ui.text.input.m0 m0Var, @qd.m r8 r8Var, @qd.l u5 u5Var) {
        super(y0Var.j(), y0Var.l(), r8Var != null ? r8Var.i() : null, m0Var, u5Var, null);
        this.f15588k = y0Var;
        this.f15589l = r8Var;
    }
}