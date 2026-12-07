package androidx.compose.ui.node;

import androidx.compose.ui.graphics.j3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LayoutModifierNode.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÁ\u0002\u0018\u00002\u00020\u0001:\u0006\u0015\u0011\u0017\u0010\u0016\u000fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\f\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\f\u0010\rJ/\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\nH\u0000¢\u0006\u0004\b\u000f\u0010\rJ/\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\u0010\u0010\rJ/\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\nH\u0000¢\u0006\u0004\b\u0011\u0010\rJ/\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\u000b\u0010\u0014J/\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\nH\u0000¢\u0006\u0004\b\u0015\u0010\u0014J/\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\u0016\u0010\u0014J/\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\nH\u0000¢\u0006\u0004\b\u0017\u0010\u0014¨\u0006\u0018"}, d2 = {"Landroidx/compose/ui/node/q1;", "", "<init>", "()V", "Landroidx/compose/ui/node/q1$a;", "measureBlock", "Landroidx/compose/ui/layout/c;", "intrinsicMeasureScope", "Landroidx/compose/ui/layout/a0;", "intrinsicMeasurable", "", "h", "g", "(Landroidx/compose/ui/node/q1$a;Landroidx/compose/ui/layout/c;Landroidx/compose/ui/layout/a0;I)I", "w", "e", "c", "a", "Landroidx/compose/ui/node/q1$f;", "Landroidx/compose/ui/layout/b0;", "(Landroidx/compose/ui/node/q1$f;Landroidx/compose/ui/layout/b0;Landroidx/compose/ui/layout/a0;I)I", "f", "d", "b", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class q1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final q1 f34778a = new q1();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f34779b = 0;

    /* JADX INFO: compiled from: LayoutModifierNode.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bà\u0080\u0001\u0018\u00002\u00020\u0001J#\u0010\b\u001a\u00020\u0007*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\b\u0010\tø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0001"}, d2 = {"Landroidx/compose/ui/node/q1$a;", "", "Landroidx/compose/ui/layout/h;", "Landroidx/compose/ui/layout/e1;", "measurable", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "a", "(Landroidx/compose/ui/layout/h;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface a {
        @qd.l
        androidx.compose.ui.layout.g1 a(@qd.l androidx.compose.ui.layout.h hVar, @qd.l androidx.compose.ui.layout.e1 e1Var, long j10);
    }

    /* JADX INFO: compiled from: LayoutModifierNode.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0015\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0016\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001fR\u0016\u0010#\u001a\u0004\u0018\u00010 8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Landroidx/compose/ui/node/q1$b;", "Landroidx/compose/ui/layout/e1;", "Landroidx/compose/ui/layout/a0;", "measurable", "Landroidx/compose/ui/node/q1$d;", "minMax", "Landroidx/compose/ui/node/q1$e;", "widthHeight", "<init>", "(Landroidx/compose/ui/layout/a0;Landroidx/compose/ui/node/q1$d;Landroidx/compose/ui/node/q1$e;)V", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/t2;", "Z0", "(J)Landroidx/compose/ui/layout/t2;", "", "height", "U0", "(I)I", "Y0", "width", "K0", "r0", "a", "Landroidx/compose/ui/layout/a0;", "()Landroidx/compose/ui/layout/a0;", "b", "Landroidx/compose/ui/node/q1$d;", "()Landroidx/compose/ui/node/q1$d;", "c", "Landroidx/compose/ui/node/q1$e;", "()Landroidx/compose/ui/node/q1$e;", "", "i", "()Ljava/lang/Object;", "parentData", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class b implements androidx.compose.ui.layout.e1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final androidx.compose.ui.layout.a0 f34780a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private final d f34781b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        private final e f34782c;

        public b(@qd.l androidx.compose.ui.layout.a0 a0Var, @qd.l d dVar, @qd.l e eVar) {
            this.f34780a = a0Var;
            this.f34781b = dVar;
            this.f34782c = eVar;
        }

        @Override // androidx.compose.ui.layout.a0
        public int K0(int i10) {
            return this.f34780a.K0(i10);
        }

        @Override // androidx.compose.ui.layout.a0
        public int U0(int i10) {
            return this.f34780a.U0(i10);
        }

        @Override // androidx.compose.ui.layout.a0
        public int Y0(int i10) {
            return this.f34780a.Y0(i10);
        }

        @Override // androidx.compose.ui.layout.e1
        @qd.l
        public androidx.compose.ui.layout.t2 Z0(long j10) {
            if (this.f34782c == e.Width) {
                return new c(this.f34781b == d.Max ? this.f34780a.Y0(androidx.compose.ui.unit.c.o(j10)) : this.f34780a.U0(androidx.compose.ui.unit.c.o(j10)), androidx.compose.ui.unit.c.i(j10) ? androidx.compose.ui.unit.c.o(j10) : 32767);
            }
            return new c(androidx.compose.ui.unit.c.j(j10) ? androidx.compose.ui.unit.c.p(j10) : 32767, this.f34781b == d.Max ? this.f34780a.r0(androidx.compose.ui.unit.c.p(j10)) : this.f34780a.K0(androidx.compose.ui.unit.c.p(j10)));
        }

        @qd.l
        public final androidx.compose.ui.layout.a0 a() {
            return this.f34780a;
        }

        @qd.l
        public final d b() {
            return this.f34781b;
        }

        @qd.l
        public final e c() {
            return this.f34782c;
        }

        @Override // androidx.compose.ui.layout.a0
        @qd.m
        public Object i() {
            return this.f34780a.i();
        }

        @Override // androidx.compose.ui.layout.a0
        public int r0(int i10) {
            return this.f34780a.r0(i10);
        }
    }

    /* JADX INFO: compiled from: LayoutModifierNode.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ:\u0010\u0014\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0019\u0010\u0013\u001a\u0015\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000f¢\u0006\u0002\b\u0012H\u0014¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Landroidx/compose/ui/node/q1$c;", "Landroidx/compose/ui/layout/t2;", "", "width", "height", "<init>", "(II)V", "Landroidx/compose/ui/layout/a;", "alignmentLine", "L", "(Landroidx/compose/ui/layout/a;)I", "Landroidx/compose/ui/unit/r;", "position", "", "zIndex", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/j3;", "", "Lkotlin/ExtensionFunctionType;", "layerBlock", "C1", "(JFLkotlin/jvm/functions/Function1;)V", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLayoutModifierNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LayoutModifierNode.kt\nandroidx/compose/ui/node/NodeMeasuringIntrinsics$EmptyPlaceable\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,418:1\n30#2:419\n80#3:420\n*S KotlinDebug\n*F\n+ 1 LayoutModifierNode.kt\nandroidx/compose/ui/node/NodeMeasuringIntrinsics$EmptyPlaceable\n*L\n376#1:419\n376#1:420\n*E\n"})
    private static final class c extends androidx.compose.ui.layout.t2 {
        public c(int i10, int i11) {
            H1((((long) i11) & 4294967295L) | (((long) i10) << 32));
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.compose.ui.layout.t2
        public void C1(long j10, float f10, @qd.m Function1<? super j3, Unit> function1) {
        }

        @Override // androidx.compose.ui.layout.j1
        public int L(@qd.l androidx.compose.ui.layout.a aVar) {
            return Integer.MIN_VALUE;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: LayoutModifierNode.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Landroidx/compose/ui/node/q1$d;", "", "<init>", "(Ljava/lang/String;I)V", "Min", "Max", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class d {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ d[] $VALUES;
        public static final d Min = new d("Min", 0);
        public static final d Max = new d("Max", 1);

        static {
            d[] dVarArrA = a();
            $VALUES = dVarArrA;
            $ENTRIES = EnumEntriesKt.c(dVarArrA);
        }

        private d(String str, int i10) {
        }

        private static final /* synthetic */ d[] a() {
            return new d[]{Min, Max};
        }

        @qd.l
        public static EnumEntries<d> b() {
            return $ENTRIES;
        }

        public static d valueOf(String str) {
            return (d) Enum.valueOf(d.class, str);
        }

        public static d[] values() {
            return (d[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: LayoutModifierNode.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Landroidx/compose/ui/node/q1$e;", "", "<init>", "(Ljava/lang/String;I)V", "Width", "Height", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class e {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ e[] $VALUES;
        public static final e Width = new e("Width", 0);
        public static final e Height = new e("Height", 1);

        static {
            e[] eVarArrA = a();
            $VALUES = eVarArrA;
            $ENTRIES = EnumEntriesKt.c(eVarArrA);
        }

        private e(String str, int i10) {
        }

        private static final /* synthetic */ e[] a() {
            return new e[]{Width, Height};
        }

        @qd.l
        public static EnumEntries<e> b() {
            return $ENTRIES;
        }

        public static e valueOf(String str) {
            return (e) Enum.valueOf(e.class, str);
        }

        public static e[] values() {
            return (e[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: LayoutModifierNode.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bà\u0080\u0001\u0018\u00002\u00020\u0001J#\u0010\b\u001a\u00020\u0007*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\b\u0010\tø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0001"}, d2 = {"Landroidx/compose/ui/node/q1$f;", "", "Landroidx/compose/ui/layout/h1;", "Landroidx/compose/ui/layout/e1;", "measurable", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "i", "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface f {
        @qd.l
        androidx.compose.ui.layout.g1 i(@qd.l androidx.compose.ui.layout.h1 h1Var, @qd.l androidx.compose.ui.layout.e1 e1Var, long j10);
    }

    private q1() {
    }

    public final int a(@qd.l a aVar, @qd.l androidx.compose.ui.layout.c cVar, @qd.l androidx.compose.ui.layout.a0 a0Var, int i10) {
        return aVar.a(new androidx.compose.ui.layout.d(cVar, cVar.getLayoutDirection()), new b(a0Var, d.Max, e.Height), androidx.compose.ui.unit.d.b(0, i10, 0, 0, 13, null)).getHeight();
    }

    public final int b(@qd.l f fVar, @qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l androidx.compose.ui.layout.a0 a0Var, int i10) {
        return fVar.i(new androidx.compose.ui.layout.e0(b0Var, b0Var.getLayoutDirection()), new b(a0Var, d.Max, e.Height), androidx.compose.ui.unit.d.b(0, i10, 0, 0, 13, null)).getHeight();
    }

    public final int c(@qd.l a aVar, @qd.l androidx.compose.ui.layout.c cVar, @qd.l androidx.compose.ui.layout.a0 a0Var, int i10) {
        return aVar.a(new androidx.compose.ui.layout.d(cVar, cVar.getLayoutDirection()), new b(a0Var, d.Max, e.Width), androidx.compose.ui.unit.d.b(0, 0, 0, i10, 7, null)).getWidth();
    }

    public final int d(@qd.l f fVar, @qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l androidx.compose.ui.layout.a0 a0Var, int i10) {
        return fVar.i(new androidx.compose.ui.layout.e0(b0Var, b0Var.getLayoutDirection()), new b(a0Var, d.Max, e.Width), androidx.compose.ui.unit.d.b(0, 0, 0, i10, 7, null)).getWidth();
    }

    public final int e(@qd.l a aVar, @qd.l androidx.compose.ui.layout.c cVar, @qd.l androidx.compose.ui.layout.a0 a0Var, int i10) {
        return aVar.a(new androidx.compose.ui.layout.d(cVar, cVar.getLayoutDirection()), new b(a0Var, d.Min, e.Height), androidx.compose.ui.unit.d.b(0, i10, 0, 0, 13, null)).getHeight();
    }

    public final int f(@qd.l f fVar, @qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l androidx.compose.ui.layout.a0 a0Var, int i10) {
        return fVar.i(new androidx.compose.ui.layout.e0(b0Var, b0Var.getLayoutDirection()), new b(a0Var, d.Min, e.Height), androidx.compose.ui.unit.d.b(0, i10, 0, 0, 13, null)).getHeight();
    }

    public final int g(@qd.l a aVar, @qd.l androidx.compose.ui.layout.c cVar, @qd.l androidx.compose.ui.layout.a0 a0Var, int i10) {
        return aVar.a(new androidx.compose.ui.layout.d(cVar, cVar.getLayoutDirection()), new b(a0Var, d.Min, e.Width), androidx.compose.ui.unit.d.b(0, 0, 0, i10, 7, null)).getWidth();
    }

    public final int h(@qd.l f fVar, @qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l androidx.compose.ui.layout.a0 a0Var, int i10) {
        return fVar.i(new androidx.compose.ui.layout.e0(b0Var, b0Var.getLayoutDirection()), new b(a0Var, d.Min, e.Width), androidx.compose.ui.unit.d.b(0, 0, 0, i10, 7, null)).getWidth();
    }
}