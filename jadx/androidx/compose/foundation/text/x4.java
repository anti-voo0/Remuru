package androidx.compose.foundation.text;

import androidx.compose.ui.layout.t2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TextFieldScroll.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0082\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0013\u001a\u00020\u0012*\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0018\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\bHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ@\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\bHÆ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\"\u0010\u0018J\u001a\u0010&\u001a\u00020%2\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b&\u0010'R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010+\u001a\u0004\b,\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010-\u001a\u0004\b.\u0010\u001aR\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b8\u0006¢\u0006\f\n\u0004\b\u0019\u0010/\u001a\u0004\b0\u0010\u001c¨\u00061"}, d2 = {"Landroidx/compose/foundation/text/x4;", "Landroidx/compose/ui/layout/t0;", "Landroidx/compose/foundation/text/h8;", "scrollerPosition", "", "cursorOffset", "Landroidx/compose/ui/text/input/h1;", "transformedText", "Lkotlin/Function0;", "Landroidx/compose/foundation/text/r8;", "textLayoutResultProvider", "<init>", "(Landroidx/compose/foundation/text/h8;ILandroidx/compose/ui/text/input/h1;Lkotlin/jvm/functions/Function0;)V", "Landroidx/compose/ui/layout/h1;", "Landroidx/compose/ui/layout/e1;", "measurable", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "i", "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;", "b", "()Landroidx/compose/foundation/text/h8;", "c", "()I", "d", "()Landroidx/compose/ui/text/input/h1;", "e", "()Lkotlin/jvm/functions/Function0;", "f", "(Landroidx/compose/foundation/text/h8;ILandroidx/compose/ui/text/input/h1;Lkotlin/jvm/functions/Function0;)Landroidx/compose/foundation/text/x4;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Landroidx/compose/foundation/text/h8;", "j", "I", "h", "Landroidx/compose/ui/text/input/h1;", "l", "Lkotlin/jvm/functions/Function0;", "k", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextFieldScroll.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldScroll.kt\nandroidx/compose/foundation/text/HorizontalScrollLayoutModifier\n+ 2 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,399:1\n27#2:400\n*S KotlinDebug\n*F\n+ 1 TextFieldScroll.kt\nandroidx/compose/foundation/text/HorizontalScrollLayoutModifier\n*L\n235#1:400\n*E\n"})
final class x4 implements androidx.compose.ui.layout.t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final h8 f16002a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f16003b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.text.input.h1 f16004c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final Function0<r8> f16005d;

    public x4(@qd.l h8 h8Var, int i10, @qd.l androidx.compose.ui.text.input.h1 h1Var, @qd.l Function0<r8> function0) {
        this.f16002a = h8Var;
        this.f16003b = i10;
        this.f16004c = h1Var;
        this.f16005d = function0;
    }

    public static x4 g(x4 x4Var, h8 h8Var, int i10, androidx.compose.ui.text.input.h1 h1Var, Function0 function0, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            h8Var = x4Var.f16002a;
        }
        if ((i11 & 2) != 0) {
            i10 = x4Var.f16003b;
        }
        if ((i11 & 4) != 0) {
            h1Var = x4Var.f16004c;
        }
        if ((i11 & 8) != 0) {
            function0 = x4Var.f16005d;
        }
        x4Var.getClass();
        return new x4(h8Var, i10, h1Var, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(x4 x4Var, androidx.compose.ui.layout.h1 h1Var, androidx.compose.ui.layout.t2 t2Var, int i10, t2.a aVar) {
        int i11 = x4Var.f16003b;
        androidx.compose.ui.text.input.h1 h1Var2 = x4Var.f16004c;
        r8 r8VarInvoke = x4Var.f16005d.invoke();
        x4Var.f16002a.r(androidx.compose.foundation.gestures.u3.Horizontal, b8.c(aVar, i11, h1Var2, r8VarInvoke != null ? r8VarInvoke.i() : null, h1Var.getLayoutDirection() == androidx.compose.ui.unit.x.Rtl, t2Var.w1()), i10, t2Var.w1());
        t2.a.e0(aVar, t2Var, Math.round(-x4Var.f16002a.h()), 0, 0.0f, 4, null);
        return Unit.f107790a;
    }

    @qd.l
    public final h8 b() {
        return this.f16002a;
    }

    public final int c() {
        return this.f16003b;
    }

    @qd.l
    public final androidx.compose.ui.text.input.h1 d() {
        return this.f16004c;
    }

    @qd.l
    public final Function0<r8> e() {
        return this.f16005d;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x4)) {
            return false;
        }
        x4 x4Var = (x4) obj;
        return Intrinsics.g(this.f16002a, x4Var.f16002a) && this.f16003b == x4Var.f16003b && Intrinsics.g(this.f16004c, x4Var.f16004c) && Intrinsics.g(this.f16005d, x4Var.f16005d);
    }

    @qd.l
    public final x4 f(@qd.l h8 h8Var, int i10, @qd.l androidx.compose.ui.text.input.h1 h1Var, @qd.l Function0<r8> function0) {
        return new x4(h8Var, i10, h1Var, function0);
    }

    public final int h() {
        return this.f16003b;
    }

    public int hashCode() {
        return this.f16005d.hashCode() + ((this.f16004c.hashCode() + androidx.compose.animation.core.r1.a(this.f16003b, this.f16002a.hashCode() * 31, 31)) * 31);
    }

    @Override // androidx.compose.ui.layout.t0
    @qd.l
    public androidx.compose.ui.layout.g1 i(@qd.l final androidx.compose.ui.layout.h1 h1Var, @qd.l androidx.compose.ui.layout.e1 e1Var, long j10) {
        long j11;
        if (e1Var.Y0(androidx.compose.ui.unit.c.o(j10)) < androidx.compose.ui.unit.c.p(j10)) {
            j11 = j10;
        } else {
            j11 = j10;
            j10 = androidx.compose.ui.unit.c.d(j11, 0, Integer.MAX_VALUE, 0, 0, 13, null);
        }
        final androidx.compose.ui.layout.t2 t2VarZ0 = e1Var.Z0(j10);
        final int iMin = Math.min(t2VarZ0.w1(), androidx.compose.ui.unit.c.p(j11));
        return androidx.compose.ui.layout.h1.h8(h1Var, iMin, t2VarZ0.t1(), null, new Function1() { // from class: androidx.compose.foundation.text.w4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return x4.m(this.f15963a, h1Var, t2VarZ0, iMin, (t2.a) obj);
            }
        }, 4, null);
    }

    @qd.l
    public final h8 j() {
        return this.f16002a;
    }

    @qd.l
    public final Function0<r8> k() {
        return this.f16005d;
    }

    @qd.l
    public final androidx.compose.ui.text.input.h1 l() {
        return this.f16004c;
    }

    @qd.l
    public String toString() {
        return "HorizontalScrollLayoutModifier(scrollerPosition=" + this.f16002a + ", cursorOffset=" + this.f16003b + ", transformedText=" + this.f16004c + ", textLayoutResultProvider=" + this.f16005d + ')';
    }
}