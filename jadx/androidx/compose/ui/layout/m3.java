package androidx.compose.ui.layout;

import androidx.compose.runtime.p7;
import androidx.compose.ui.node.r2;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SubcomposeLayout.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0016\u0019B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\t\b\u0016¢\u0006\u0004\b\u0004\u0010\u0006B\u0011\b\u0017\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0004\u0010\tJ*\u0010\u0010\u001a\u00020\u000f2\b\u0010\n\u001a\u0004\u0018\u00010\u00012\u0011\u0010\u000e\u001a\r\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0002\b\r¢\u0006\u0004\b\u0010\u0010\u0011J*\u0010\u0013\u001a\u00020\u00122\b\u0010\n\u001a\u0004\u0018\u00010\u00012\u0011\u0010\u000e\u001a\r\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0002\b\r¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\fH\u0000¢\u0006\u0004\b\u0015\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR1\u0010#\u001a\u0019\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\f0\u001c¢\u0006\u0002\b\u001e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R1\u0010&\u001a\u0019\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\f0\u001c¢\u0006\u0002\b\u001e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u0010 \u001a\u0004\b%\u0010\"RH\u0010+\u001a0\u0012\u0004\u0012\u00020\u001d\u0012\u001b\u0012\u0019\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020)0\u001c¢\u0006\u0002\b\u001e\u0012\u0004\u0012\u00020\f0\u001c¢\u0006\u0002\b\u001e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0015\u0010 \u001a\u0004\b*\u0010\"R\u0014\u0010.\u001a\u00020\u00188BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b,\u0010-¨\u0006/"}, d2 = {"Landroidx/compose/ui/layout/m3;", "", "Landroidx/compose/ui/layout/o3;", "slotReusePolicy", "<init>", "(Landroidx/compose/ui/layout/o3;)V", "()V", "", "maxSlotsToRetainForReuse", "(I)V", "slotId", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/q;", "content", "Landroidx/compose/ui/layout/m3$b;", "j", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Landroidx/compose/ui/layout/m3$b;", "Landroidx/compose/ui/layout/m3$a;", "d", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Landroidx/compose/ui/layout/m3$a;", "e", "a", "Landroidx/compose/ui/layout/o3;", "Landroidx/compose/ui/layout/x0;", "b", "Landroidx/compose/ui/layout/x0;", "_state", "Lkotlin/Function2;", "Landroidx/compose/ui/node/l0;", "Lkotlin/ExtensionFunctionType;", "c", "Lkotlin/jvm/functions/Function2;", "h", "()Lkotlin/jvm/functions/Function2;", "setRoot", "Landroidx/compose/runtime/m0;", "f", "setCompositionContext", "Landroidx/compose/ui/layout/n3;", "Landroidx/compose/ui/unit/c;", "Landroidx/compose/ui/layout/g1;", "g", "setMeasurePolicy", "i", "()Landroidx/compose/ui/layout/x0;", "state", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nSubcomposeLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SubcomposeLayout.kt\nandroidx/compose/ui/layout/SubcomposeLayoutState\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1577:1\n1#2:1578\n*E\n"})
public final class m3 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f34227f = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final o3 f34228a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private x0 f34229b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final Function2<androidx.compose.ui.node.l0, m3, Unit> f34230c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final Function2<androidx.compose.ui.node.l0, androidx.compose.runtime.m0, Unit> f34231d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final Function2<androidx.compose.ui.node.l0, Function2<? super n3, ? super androidx.compose.ui.unit.c, ? extends g1>, Unit> f34232e;

    /* JADX INFO: compiled from: SubcomposeLayout.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e\u0082\u0001\u0001\u0010ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0011À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/layout/m3$a;", "", "Landroidx/compose/runtime/p7;", "shouldPause", "", "c", "(Landroidx/compose/runtime/p7;)Z", "Landroidx/compose/ui/layout/m3$b;", "apply", "()Landroidx/compose/ui/layout/m3$b;", "", "cancel", "()V", "b", "()Z", "isComplete", "Landroidx/compose/ui/layout/q2;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface a {
        @qd.l
        b apply();

        boolean b();

        boolean c(@qd.l p7 p7Var);

        void cancel();
    }

    /* JADX INFO: compiled from: SubcomposeLayout.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ-\u0010\u0010\u001a\u00020\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\u00012\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0018À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/layout/m3$b;", "", "", "dispose", "()V", "", "index", "Landroidx/compose/ui/unit/c;", "constraints", "d", "(IJ)V", "key", "Lkotlin/Function1;", "Landroidx/compose/ui/node/r2;", "Landroidx/compose/ui/node/r2$a$a;", "block", "c", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "Landroidx/compose/ui/unit/v;", "b", "(I)J", "a", "()I", "placeablesCount", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface b {
        default int a() {
            return 0;
        }

        default long b(int i10) {
            androidx.compose.ui.unit.v.f37266b.getClass();
            return androidx.compose.ui.unit.v.f37267c;
        }

        default void c(@qd.m Object obj, @qd.l Function1<? super androidx.compose.ui.node.r2, ? extends r2.a.EnumC0258a> function1) {
        }

        default void d(int i10, long j10) {
        }

        void dispose();
    }

    /* JADX INFO: compiled from: SubcomposeLayout.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/ui/node/l0;", "Landroidx/compose/runtime/m0;", "it", "", "d", "(Landroidx/compose/ui/node/l0;Landroidx/compose/runtime/m0;)V"}, k = 3, mv = {2, 1, 0})
    static final class c extends Lambda implements Function2<androidx.compose.ui.node.l0, androidx.compose.runtime.m0, Unit> {
        c() {
            super(2);
        }

        public final void d(androidx.compose.ui.node.l0 l0Var, androidx.compose.runtime.m0 m0Var) {
            m3.this.i().V(m0Var);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.node.l0 l0Var, androidx.compose.runtime.m0 m0Var) {
            d(l0Var, m0Var);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: SubcomposeLayout.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00020\u00002\u001d\u0010\u0006\u001a\u0019\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001¢\u0006\u0002\b\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Landroidx/compose/ui/node/l0;", "Lkotlin/Function2;", "Landroidx/compose/ui/layout/n3;", "Landroidx/compose/ui/unit/c;", "Landroidx/compose/ui/layout/g1;", "Lkotlin/ExtensionFunctionType;", "it", "", "d", "(Landroidx/compose/ui/node/l0;Lkotlin/jvm/functions/Function2;)V"}, k = 3, mv = {2, 1, 0})
    static final class d extends Lambda implements Function2<androidx.compose.ui.node.l0, Function2<? super n3, ? super androidx.compose.ui.unit.c, ? extends g1>, Unit> {
        d() {
            super(2);
        }

        public final void d(androidx.compose.ui.node.l0 l0Var, Function2<? super n3, ? super androidx.compose.ui.unit.c, ? extends g1> function2) {
            l0Var.k(m3.this.i().x(function2));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.node.l0 l0Var, Function2<? super n3, ? super androidx.compose.ui.unit.c, ? extends g1> function2) {
            d(l0Var, function2);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: SubcomposeLayout.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/ui/node/l0;", "Landroidx/compose/ui/layout/m3;", "it", "", "d", "(Landroidx/compose/ui/node/l0;Landroidx/compose/ui/layout/m3;)V"}, k = 3, mv = {2, 1, 0})
    static final class e extends Lambda implements Function2<androidx.compose.ui.node.l0, m3, Unit> {
        e() {
            super(2);
        }

        public final void d(androidx.compose.ui.node.l0 l0Var, m3 m3Var) {
            m3 m3Var2 = m3.this;
            x0 x0VarO0 = l0Var.O0();
            if (x0VarO0 == null) {
                x0VarO0 = new x0(l0Var, m3.this.f34228a);
                l0Var.v2(x0VarO0);
            }
            m3Var2.f34229b = x0VarO0;
            m3.this.i().M();
            m3.this.i().W(m3.this.f34228a);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.node.l0 l0Var, m3 m3Var) {
            d(l0Var, m3Var);
            return Unit.f107790a;
        }
    }

    public m3(@qd.l o3 o3Var) {
        this.f34228a = o3Var;
        this.f34230c = new e();
        this.f34231d = new c();
        this.f34232e = new d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final x0 i() {
        x0 x0Var = this.f34229b;
        if (x0Var != null) {
            return x0Var;
        }
        throw new IllegalArgumentException("SubcomposeLayoutState is not attached to SubcomposeLayout");
    }

    @qd.l
    public final a d(@qd.m Object obj, @qd.l Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2) {
        return i().S(obj, function2);
    }

    public final void e() {
        i().G();
    }

    @qd.l
    public final Function2<androidx.compose.ui.node.l0, androidx.compose.runtime.m0, Unit> f() {
        return this.f34231d;
    }

    @qd.l
    public final Function2<androidx.compose.ui.node.l0, Function2<? super n3, ? super androidx.compose.ui.unit.c, ? extends g1>, Unit> g() {
        return this.f34232e;
    }

    @qd.l
    public final Function2<androidx.compose.ui.node.l0, m3, Unit> h() {
        return this.f34230c;
    }

    @qd.l
    public final b j(@qd.m Object obj, @qd.l Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2) {
        return i().Q(obj, function2);
    }

    public m3() {
        this(p1.f34261a);
    }

    @Deprecated(message = "This constructor is deprecated", replaceWith = @ReplaceWith(expression = "SubcomposeLayoutState(SubcomposeSlotReusePolicy(maxSlotsToRetainForReuse))", imports = {"androidx.compose.ui.layout.SubcomposeSlotReusePolicy"}))
    public m3(int i10) {
        this(new q(i10));
    }
}