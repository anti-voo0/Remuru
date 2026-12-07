package androidx.compose.ui.layout;

import androidx.compose.runtime.a9;
import androidx.compose.ui.layout.t2;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: MeasureScope.kt */
/* JADX INFO: loaded from: classes2.dex */
@i1
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001JN\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00020\u00052\u0017\u0010\f\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJk\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00020\u00052\u001b\b\u0002\u0010\u0011\u001a\u0015\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\n\u0018\u00010\b¢\u0006\u0002\b\u000b2\u0017\u0010\f\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0014À\u0006\u0003"}, d2 = {"Landroidx/compose/ui/layout/h1;", "Landroidx/compose/ui/layout/b0;", "", "width", "height", "", "Landroidx/compose/ui/layout/a;", "alignmentLines", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/t2$a;", "", "Lkotlin/ExtensionFunctionType;", "placementBlock", "Landroidx/compose/ui/layout/g1;", "k9", "(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/layout/g1;", "Landroidx/compose/ui/layout/f3;", "rulers", "Ma", "(IILjava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/layout/g1;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMeasureScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MeasureScope.kt\nandroidx/compose/ui/layout/MeasureScope\n+ 2 LookaheadDelegate.kt\nandroidx/compose/ui/node/LookaheadDelegateKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n*L\n1#1,131:1\n394#2:132\n395#2,2:135\n398#2:138\n57#3,2:133\n60#3:137\n*S KotlinDebug\n*F\n+ 1 MeasureScope.kt\nandroidx/compose/ui/layout/MeasureScope\n*L\n76#1:132\n76#1:135,2\n76#1:138\n76#1:133,2\n76#1:137\n*E\n"})
public interface h1 extends b0 {

    /* JADX INFO: compiled from: MeasureScope.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        @Deprecated
        public static boolean a(@qd.l h1 h1Var) {
            h1Var.getClass();
            return false;
        }

        @qd.l
        @Deprecated
        public static g1 b(@qd.l h1 h1Var, int i10, int i11, @qd.l Map<androidx.compose.ui.layout.a, Integer> map, @qd.l Function1<? super t2.a, Unit> function1) {
            return h1Var.Ma(i10, i11, map, null, function1);
        }

        @qd.l
        @Deprecated
        public static g1 c(@qd.l h1 h1Var, int i10, int i11, @qd.l Map<androidx.compose.ui.layout.a, Integer> map, @qd.m Function1<? super f3, Unit> function1, @qd.l Function1<? super t2.a, Unit> function12) {
            return h1.super.Ma(i10, i11, map, function1, function12);
        }

        @a9
        @Deprecated
        public static int f(@qd.l h1 h1Var, long j10) {
            return h1.super.Ha(j10);
        }

        @a9
        @Deprecated
        public static int g(@qd.l h1 h1Var, float f10) {
            return h1.super.f8(f10);
        }

        @a9
        @Deprecated
        public static float h(@qd.l h1 h1Var, long j10) {
            return h1.super.H(j10);
        }

        @a9
        @Deprecated
        public static float i(@qd.l h1 h1Var, float f10) {
            return f10 / h1Var.a();
        }

        @a9
        @Deprecated
        public static float j(@qd.l h1 h1Var, int i10) {
            return h1.super.I4(i10);
        }

        @a9
        @Deprecated
        public static long k(@qd.l h1 h1Var, long j10) {
            return h1.super.O0(j10);
        }

        @a9
        @Deprecated
        public static float l(@qd.l h1 h1Var, long j10) {
            return h1.super.s8(j10);
        }

        @a9
        @Deprecated
        public static float m(@qd.l h1 h1Var, float f10) {
            return h1Var.a() * f10;
        }

        @a9
        @qd.l
        @Deprecated
        public static o0.j n(@qd.l h1 h1Var, @qd.l androidx.compose.ui.unit.l lVar) {
            return h1.super.U4(lVar);
        }

        @a9
        @Deprecated
        public static long o(@qd.l h1 h1Var, long j10) {
            return h1.super.E5(j10);
        }

        @a9
        @Deprecated
        public static long p(@qd.l h1 h1Var, float f10) {
            return h1.super.i0(f10);
        }

        @a9
        @Deprecated
        public static long q(@qd.l h1 h1Var, float f10) {
            return h1.super.I1(f10);
        }

        @a9
        @Deprecated
        public static long r(@qd.l h1 h1Var, int i10) {
            return h1.super.F1(i10);
        }
    }

    /* JADX INFO: compiled from: MeasureScope.kt */
    @Metadata(d1 = {"\u00005\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u001a\u0010\n\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001a\u0010\r\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\tR&\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00050\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R-\u0010\u001c\u001a\u0015\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0015¢\u0006\u0002\b\u00178\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"androidx/compose/ui/layout/h1$b", "Landroidx/compose/ui/layout/g1;", "", "y", "()V", "", "a", "I", "getWidth", "()I", "width", "b", "getHeight", "height", "", "Landroidx/compose/ui/layout/a;", "c", "Ljava/util/Map;", "w", "()Ljava/util/Map;", "alignmentLines", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/f3;", "Lkotlin/ExtensionFunctionType;", "d", "Lkotlin/jvm/functions/Function1;", "x", "()Lkotlin/jvm/functions/Function1;", "rulers", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements g1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f34135a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f34136b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Map<androidx.compose.ui.layout.a, Integer> f34137c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Function1<f3, Unit> f34138d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f34139e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ h1 f34140f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Function1<t2.a, Unit> f34141g;

        /* JADX WARN: Multi-variable type inference failed */
        b(int i10, int i11, Map<androidx.compose.ui.layout.a, Integer> map, Function1<? super f3, Unit> function1, h1 h1Var, Function1<? super t2.a, Unit> function12) {
            this.f34139e = i10;
            this.f34140f = h1Var;
            this.f34141g = function12;
            this.f34135a = i10;
            this.f34136b = i11;
            this.f34137c = map;
            this.f34138d = function1;
        }

        @Override // androidx.compose.ui.layout.g1
        public int getHeight() {
            return this.f34136b;
        }

        @Override // androidx.compose.ui.layout.g1
        public int getWidth() {
            return this.f34135a;
        }

        @Override // androidx.compose.ui.layout.g1
        public Map<androidx.compose.ui.layout.a, Integer> w() {
            return this.f34137c;
        }

        @Override // androidx.compose.ui.layout.g1
        public Function1<f3, Unit> x() {
            return this.f34138d;
        }

        @Override // androidx.compose.ui.layout.g1
        public void y() {
            h1 h1Var = this.f34140f;
            if (h1Var instanceof androidx.compose.ui.node.u0) {
                this.f34141g.invoke(((androidx.compose.ui.node.u0) h1Var).F2());
            } else {
                this.f34141g.invoke(new j3(this.f34139e, h1Var.getLayoutDirection(), this.f34140f.a(), this.f34140f.s0()));
            }
        }
    }

    static /* synthetic */ boolean Sa(h1 h1Var) {
        h1Var.getClass();
        return false;
    }

    static float Z2(h1 h1Var, float f10) {
        return f10 / h1Var.a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ g1 h8(h1 h1Var, int i10, int i11, Map map, Function1 function1, int i12, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: layout");
        }
        if ((i12 & 4) != 0) {
            map = MapsKt.z();
        }
        return h1Var.k9(i10, i11, map, function1);
    }

    static g1 h9(h1 h1Var, int i10, int i11, Map map, Function1 function1) {
        return h1Var.Ma(i10, i11, map, null, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ g1 m6(h1 h1Var, int i10, int i11, Map map, Function1 function1, Function1 function12, int i12, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: layout");
        }
        if ((i12 & 4) != 0) {
            map = MapsKt.z();
        }
        Map map2 = map;
        if ((i12 & 8) != 0) {
            function1 = null;
        }
        return h1Var.Ma(i10, i11, map2, function1, function12);
    }

    static float w2(h1 h1Var, float f10) {
        return h1Var.a() * f10;
    }

    @qd.l
    default g1 Ma(int i10, int i11, @qd.l Map<androidx.compose.ui.layout.a, Integer> map, @qd.m Function1<? super f3, Unit> function1, @qd.l Function1<? super t2.a, Unit> function12) {
        if (!((i10 & (-16777216)) == 0 && ((-16777216) & i11) == 0)) {
            u0.a.i("Size(" + i10 + " x " + i11 + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        return new b(i10, i11, map, function1, this, function12);
    }

    @qd.l
    default g1 k9(int i10, int i11, @qd.l Map<androidx.compose.ui.layout.a, Integer> map, @qd.l Function1<? super t2.a, Unit> function1) {
        return Ma(i10, i11, map, null, function1);
    }
}