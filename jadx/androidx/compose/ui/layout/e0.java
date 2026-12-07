package androidx.compose.ui.layout;

import androidx.compose.runtime.a9;
import androidx.compose.ui.layout.t2;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Layout.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007Jg\u0010\u0016\u001a\u00020\u00152\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\b0\u000b2\u0019\u0010\u0012\u001a\u0015\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000e¢\u0006\u0002\b\u00112\u0017\u0010\u0014\u001a\u0013\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00100\u000e¢\u0006\u0002\b\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0014\u0010\u001a\u001a\u00020\u0019*\u00020\u0018H\u0097\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0014\u0010\u001d\u001a\u00020\u0019*\u00020\u001cH\u0097\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0014\u0010\u001f\u001a\u00020\b*\u00020\u0018H\u0097\u0001¢\u0006\u0004\b\u001f\u0010 J\u0014\u0010!\u001a\u00020\b*\u00020\u001cH\u0097\u0001¢\u0006\u0004\b!\u0010\"J\u0014\u0010#\u001a\u00020\u0018*\u00020\bH\u0097\u0001¢\u0006\u0004\b#\u0010$J\u0014\u0010%\u001a\u00020\u0018*\u00020\u0019H\u0097\u0001¢\u0006\u0004\b%\u0010\u001bJ\u0014\u0010&\u001a\u00020\u0018*\u00020\u001cH\u0097\u0001¢\u0006\u0004\b&\u0010\u001eJ\u0014\u0010'\u001a\u00020\u001c*\u00020\bH\u0097\u0001¢\u0006\u0004\b'\u0010(J\u0014\u0010)\u001a\u00020\u001c*\u00020\u0019H\u0097\u0001¢\u0006\u0004\b)\u0010*J\u0014\u0010+\u001a\u00020\u001c*\u00020\u0018H\u0097\u0001¢\u0006\u0004\b+\u0010*J\u0014\u0010.\u001a\u00020-*\u00020,H\u0097\u0001¢\u0006\u0004\b.\u0010/J\u0014\u00102\u001a\u000201*\u000200H\u0097\u0001¢\u0006\u0004\b2\u00103J\u0014\u00104\u001a\u000200*\u000201H\u0097\u0001¢\u0006\u0004\b4\u00103R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u0014\u0010<\u001a\u0002098VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b:\u0010;R\u0014\u0010?\u001a\u00020\u00198\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\b=\u0010>R\u0014\u0010A\u001a\u00020\u00198\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\b@\u0010>¨\u0006B"}, d2 = {"Landroidx/compose/ui/layout/e0;", "Landroidx/compose/ui/layout/h1;", "Landroidx/compose/ui/layout/b0;", "intrinsicMeasureScope", "Landroidx/compose/ui/unit/x;", "layoutDirection", "<init>", "(Landroidx/compose/ui/layout/b0;Landroidx/compose/ui/unit/x;)V", "", "width", "height", "", "Landroidx/compose/ui/layout/a;", "alignmentLines", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/f3;", "", "Lkotlin/ExtensionFunctionType;", "rulers", "Landroidx/compose/ui/layout/t2$a;", "placementBlock", "Landroidx/compose/ui/layout/g1;", "Ma", "(IILjava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/layout/g1;", "Landroidx/compose/ui/unit/i;", "", "va", "(F)F", "Landroidx/compose/ui/unit/a0;", "s8", "(J)F", "f8", "(F)I", "Ha", "(J)I", "I4", "(I)F", "K4", "H", "F1", "(I)J", "I1", "(F)J", "i0", "Landroidx/compose/ui/unit/l;", "Lo0/j;", "U4", "(Landroidx/compose/ui/unit/l;)Lo0/j;", "Landroidx/compose/ui/unit/m;", "Lo0/n;", "E5", "(J)J", "O0", "b", "Landroidx/compose/ui/unit/x;", "getLayoutDirection", "()Landroidx/compose/ui/unit/x;", "", "M7", "()Z", "isLookingAhead", "a", "()F", "density", "s0", "fontScale", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Layout.kt\nandroidx/compose/ui/layout/IntrinsicsMeasureScope\n+ 2 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 3 LookaheadDelegate.kt\nandroidx/compose/ui/node/LookaheadDelegateKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n*L\n1#1,420:1\n105#2:421\n105#2:422\n394#3:423\n395#3,2:426\n398#3:429\n57#4,2:424\n60#4:428\n*S KotlinDebug\n*F\n+ 1 Layout.kt\nandroidx/compose/ui/layout/IntrinsicsMeasureScope\n*L\n364#1:421\n365#1:422\n366#1:423\n366#1:426,2\n366#1:429\n366#1:424,2\n366#1:428\n*E\n"})
public final class e0 implements h1, b0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f34094c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ b0 f34095a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.unit.x f34096b;

    /* JADX INFO: compiled from: Layout.kt */
    @Metadata(d1 = {"\u00005\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00050\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR'\u0010\u0015\u001a\u0015\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0010¢\u0006\u0002\b\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"androidx/compose/ui/layout/e0$a", "Landroidx/compose/ui/layout/g1;", "", "y", "()V", "", "getWidth", "()I", "width", "getHeight", "height", "", "Landroidx/compose/ui/layout/a;", "w", "()Ljava/util/Map;", "alignmentLines", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/f3;", "Lkotlin/ExtensionFunctionType;", "x", "()Lkotlin/jvm/functions/Function1;", "rulers", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements g1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f34097a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f34098b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Map<androidx.compose.ui.layout.a, Integer> f34099c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function1<f3, Unit> f34100d;

        /* JADX WARN: Multi-variable type inference failed */
        a(int i10, int i11, Map<androidx.compose.ui.layout.a, Integer> map, Function1<? super f3, Unit> function1) {
            this.f34097a = i10;
            this.f34098b = i11;
            this.f34099c = map;
            this.f34100d = function1;
        }

        @Override // androidx.compose.ui.layout.g1
        public int getHeight() {
            return this.f34098b;
        }

        @Override // androidx.compose.ui.layout.g1
        public int getWidth() {
            return this.f34097a;
        }

        @Override // androidx.compose.ui.layout.g1
        public Map<androidx.compose.ui.layout.a, Integer> w() {
            return this.f34099c;
        }

        @Override // androidx.compose.ui.layout.g1
        public Function1<f3, Unit> x() {
            return this.f34100d;
        }

        @Override // androidx.compose.ui.layout.g1
        public void y() {
        }
    }

    public e0(@qd.l b0 b0Var, @qd.l androidx.compose.ui.unit.x xVar) {
        this.f34095a = b0Var;
        this.f34096b = xVar;
    }

    @Override // androidx.compose.ui.unit.e
    @a9
    public long E5(long j10) {
        return this.f34095a.E5(j10);
    }

    @Override // androidx.compose.ui.unit.e
    @a9
    public long F1(int i10) {
        return this.f34095a.F1(i10);
    }

    @Override // androidx.compose.ui.unit.o
    @a9
    public float H(long j10) {
        return this.f34095a.H(j10);
    }

    @Override // androidx.compose.ui.unit.e
    @a9
    public int Ha(long j10) {
        return this.f34095a.Ha(j10);
    }

    @Override // androidx.compose.ui.unit.e
    @a9
    public long I1(float f10) {
        return this.f34095a.I1(f10);
    }

    @Override // androidx.compose.ui.unit.e
    @a9
    public float I4(int i10) {
        return this.f34095a.I4(i10);
    }

    @Override // androidx.compose.ui.unit.e
    @a9
    public float K4(float f10) {
        return this.f34095a.K4(f10);
    }

    @Override // androidx.compose.ui.layout.b0
    public boolean M7() {
        return this.f34095a.M7();
    }

    @Override // androidx.compose.ui.layout.h1
    @qd.l
    public g1 Ma(int i10, int i11, @qd.l Map<androidx.compose.ui.layout.a, Integer> map, @qd.m Function1<? super f3, Unit> function1, @qd.l Function1<? super t2.a, Unit> function12) {
        boolean z10 = false;
        if (i10 < 0) {
            i10 = 0;
        }
        if (i11 < 0) {
            i11 = 0;
        }
        if ((i10 & (-16777216)) == 0 && ((-16777216) & i11) == 0) {
            z10 = true;
        }
        if (!z10) {
            u0.a.i("Size(" + i10 + " x " + i11 + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        return new a(i10, i11, map, function1);
    }

    @Override // androidx.compose.ui.unit.e
    @a9
    public long O0(long j10) {
        return this.f34095a.O0(j10);
    }

    @Override // androidx.compose.ui.unit.e
    @a9
    @qd.l
    public o0.j U4(@qd.l androidx.compose.ui.unit.l lVar) {
        return this.f34095a.U4(lVar);
    }

    @Override // androidx.compose.ui.unit.e
    public float a() {
        return this.f34095a.a();
    }

    @Override // androidx.compose.ui.unit.e
    @a9
    public int f8(float f10) {
        return this.f34095a.f8(f10);
    }

    @Override // androidx.compose.ui.layout.b0
    @qd.l
    public androidx.compose.ui.unit.x getLayoutDirection() {
        return this.f34096b;
    }

    @Override // androidx.compose.ui.unit.o
    @a9
    public long i0(float f10) {
        return this.f34095a.i0(f10);
    }

    @Override // androidx.compose.ui.unit.o
    public float s0() {
        return this.f34095a.s0();
    }

    @Override // androidx.compose.ui.unit.e
    @a9
    public float s8(long j10) {
        return this.f34095a.s8(j10);
    }

    @Override // androidx.compose.ui.unit.e
    @a9
    public float va(float f10) {
        return this.f34095a.va(f10);
    }
}