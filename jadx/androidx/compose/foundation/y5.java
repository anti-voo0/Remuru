package androidx.compose.foundation;

import android.graphics.Rect;
import android.view.View;
import androidx.compose.ui.g0;
import kotlin.Metadata;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: RectListNode.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\b!\u0018\u00002\u00020\u00012\u00020\u0002B\u001d\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\t0\u0016H&¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001a\u001a\u00020\u000b2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\t0\u0016H&¢\u0006\u0004\b\u001a\u0010\u001bR0\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00038\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010\bR\u0018\u0010#\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010'\u001a\u00020$8DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u0006("}, d2 = {"Landroidx/compose/foundation/y5;", "Landroidx/compose/ui/g0$d;", "Landroidx/compose/ui/node/v;", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/j0;", "Lo0/j;", "rect", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "Landroid/graphics/Rect;", "newRect", "", "kc", "(Landroid/graphics/Rect;)V", "layoutCoordinates", "gc", "(Landroidx/compose/ui/layout/j0;Lo0/j;)Landroid/graphics/Rect;", "coordinates", "t0", "(Landroidx/compose/ui/layout/j0;)V", "Qb", "()V", "Landroidx/compose/runtime/collection/d;", "hc", "()Landroidx/compose/runtime/collection/d;", "rects", "mc", "(Landroidx/compose/runtime/collection/d;)V", "p", "Lkotlin/jvm/functions/Function1;", "ic", "()Lkotlin/jvm/functions/Function1;", "lc", "q", "Landroid/graphics/Rect;", "androidRect", "Landroid/view/View;", "jc", "()Landroid/view/View;", "view", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nRectListNode.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RectListNode.android.kt\nandroidx/compose/foundation/RectListNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,98:1\n1#2:99\n643#3,2:100\n65#4:102\n69#4:105\n65#4:108\n69#4:111\n60#5:103\n70#5:106\n60#5:109\n70#5:112\n23#6:104\n23#6:107\n23#6:110\n23#6:113\n*S KotlinDebug\n*F\n+ 1 RectListNode.android.kt\nandroidx/compose/foundation/RectListNode\n*L\n68#1:100,2\n85#1:102\n86#1:105\n87#1:108\n88#1:111\n85#1:103\n86#1:106\n87#1:109\n88#1:112\n85#1:104\n86#1:107\n87#1:110\n88#1:113\n*E\n"})
public abstract class y5 extends g0.d implements androidx.compose.ui.node.v {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f16203r = 8;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.m
    private Function1<? super androidx.compose.ui.layout.j0, o0.j> f16204p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.m
    private Rect f16205q;

    public y5(@qd.m Function1<? super androidx.compose.ui.layout.j0, o0.j> function1) {
        this.f16204p = function1;
    }

    private final Rect gc(androidx.compose.ui.layout.j0 j0Var, o0.j jVar) {
        androidx.compose.ui.layout.j0 j0VarF = androidx.compose.ui.layout.k0.f(j0Var);
        long jW0 = j0VarF.w0(j0Var, jVar.E());
        long jW02 = j0VarF.w0(j0Var, jVar.F());
        long jW03 = j0VarF.w0(j0Var, jVar.m());
        long jW04 = j0VarF.w0(j0Var, jVar.n());
        int i10 = (int) (jW0 >> 32);
        int i11 = (int) (jW02 >> 32);
        int i12 = (int) (jW03 >> 32);
        int i13 = (int) (jW04 >> 32);
        int i14 = (int) (jW0 & 4294967295L);
        int i15 = (int) (jW02 & 4294967295L);
        int i16 = (int) (jW03 & 4294967295L);
        int i17 = (int) (jW04 & 4294967295L);
        return new Rect(MathKt.L0(ComparisonsKt.l0(Float.intBitsToFloat(i10), Float.intBitsToFloat(i11), Float.intBitsToFloat(i12), Float.intBitsToFloat(i13))), MathKt.L0(ComparisonsKt.l0(Float.intBitsToFloat(i14), Float.intBitsToFloat(i15), Float.intBitsToFloat(i16), Float.intBitsToFloat(i17))), MathKt.L0(ComparisonsKt.Q(Float.intBitsToFloat(i10), Float.intBitsToFloat(i11), Float.intBitsToFloat(i12), Float.intBitsToFloat(i13))), MathKt.L0(ComparisonsKt.Q(Float.intBitsToFloat(i14), Float.intBitsToFloat(i15), Float.intBitsToFloat(i16), Float.intBitsToFloat(i17))));
    }

    private final void kc(Rect rect) {
        androidx.compose.runtime.collection.d<Rect> dVarHc = hc();
        Rect rect2 = this.f16205q;
        if (rect2 != null) {
            dVarHc.remove(rect2);
        }
        if (rect != null && !rect.isEmpty()) {
            dVarHc.add(rect);
        }
        mc(dVarHc);
        this.f16205q = rect;
    }

    @Override // androidx.compose.ui.g0.d
    public void Qb() {
        kc(null);
    }

    @qd.l
    public abstract androidx.compose.runtime.collection.d<Rect> hc();

    @qd.m
    public Function1<androidx.compose.ui.layout.j0, o0.j> ic() {
        return this.f16204p;
    }

    @qd.l
    protected final View jc() {
        return androidx.compose.ui.node.l.a(this);
    }

    public void lc(@qd.m Function1<? super androidx.compose.ui.layout.j0, o0.j> function1) {
        this.f16204p = function1;
    }

    public abstract void mc(@qd.l androidx.compose.runtime.collection.d<Rect> dVar);

    @Override // androidx.compose.ui.node.v
    public void t0(@qd.l androidx.compose.ui.layout.j0 j0Var) {
        Rect rectGc;
        if (ic() == null) {
            o0.j jVarB = androidx.compose.ui.layout.k0.b(j0Var);
            rectGc = new Rect(MathKt.L0(jVarB.t()), MathKt.L0(jVarB.B()), MathKt.L0(jVarB.x()), MathKt.L0(jVarB.j()));
        } else {
            Function1<androidx.compose.ui.layout.j0, o0.j> function1Ic = ic();
            Intrinsics.m(function1Ic);
            rectGc = gc(j0Var, function1Ic.invoke(j0Var));
        }
        kc(rectGc);
    }
}