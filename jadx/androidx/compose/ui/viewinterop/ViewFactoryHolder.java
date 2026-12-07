package androidx.compose.ui.viewinterop;

import android.content.Context;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.View;
import androidx.compose.runtime.internal.y0;
import androidx.compose.runtime.m0;
import androidx.compose.runtime.saveable.w;
import androidx.compose.ui.node.z1;
import androidx.compose.ui.platform.o5;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AndroidView.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\b\u0001\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u00032\u00020\u0004BI\b\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00028\u0000\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013BK\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u0014\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u0019R\u0014\u0010\t\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0016\u0010\r\u001a\u0004\u0018\u00010\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010'\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010&R(\u0010.\u001a\u0004\u0018\u00010(2\b\u0010)\u001a\u0004\u0018\u00010(8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b*\u0010+\"\u0004\b,\u0010-RB\u00105\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00170\u00142\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00170\u00148\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104RB\u00109\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00170\u00142\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00170\u00148\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b6\u00100\u001a\u0004\b7\u00102\"\u0004\b8\u00104RB\u0010<\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00170\u00142\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00170\u00148\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u00100\u001a\u0004\b:\u00102\"\u0004\b;\u00104R\u0014\u0010?\u001a\u00020\u00018VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b=\u0010>¨\u0006@"}, d2 = {"Landroidx/compose/ui/viewinterop/ViewFactoryHolder;", "Landroid/view/View;", "T", "Landroidx/compose/ui/viewinterop/AndroidViewHolder;", "Landroidx/compose/ui/platform/o5;", "Landroid/content/Context;", "context", "Landroidx/compose/runtime/m0;", "parentContext", "typedView", "Landroidx/compose/ui/input/nestedscroll/b;", "dispatcher", "Landroidx/compose/runtime/saveable/w;", "saveStateRegistry", "", "compositeKeyHash", "Landroidx/compose/ui/node/z1;", "owner", "<init>", "(Landroid/content/Context;Landroidx/compose/runtime/m0;Landroid/view/View;Landroidx/compose/ui/input/nestedscroll/b;Landroidx/compose/runtime/saveable/w;ILandroidx/compose/ui/node/z1;)V", "Lkotlin/Function1;", "factory", "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/m0;Landroidx/compose/runtime/saveable/w;ILandroidx/compose/ui/node/z1;)V", "", "p0", "()V", "u0", "E", "Landroid/view/View;", "F", "Landroidx/compose/ui/input/nestedscroll/b;", "l0", "()Landroidx/compose/ui/input/nestedscroll/b;", "G", "Landroidx/compose/runtime/saveable/w;", "H", "I", "", "Ljava/lang/String;", "saveStateKey", "Landroidx/compose/runtime/saveable/w$a;", "value", "L", "Landroidx/compose/runtime/saveable/w$a;", "s0", "(Landroidx/compose/runtime/saveable/w$a;)V", "savableRegistryEntry", "M", "Lkotlin/jvm/functions/Function1;", "o0", "()Lkotlin/jvm/functions/Function1;", "t0", "(Lkotlin/jvm/functions/Function1;)V", "updateBlock", "Q", "n0", "r0", "resetBlock", "m0", "q0", "releaseBlock", "d", "()Landroid/view/View;", "viewRoot", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nAndroidView.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidView.android.kt\nandroidx/compose/ui/viewinterop/ViewFactoryHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,392:1\n1#2:393\n*E\n"})
public final class ViewFactoryHolder<T extends View> extends AndroidViewHolder implements o5 {

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    public static final int f37328p1 = 8;

    @qd.l
    private final T E;

    @qd.l
    private final androidx.compose.ui.input.nestedscroll.b F;

    @qd.m
    private final androidx.compose.runtime.saveable.w G;
    private final int H;

    @qd.l
    private final String I;

    @qd.m
    private w.a L;

    @qd.l
    private Function1<? super T, Unit> M;

    @qd.l
    private Function1<? super T, Unit> Q;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    @qd.l
    private Function1<? super T, Unit> f37329p0;

    /* JADX INFO: compiled from: AndroidView.android.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAndroidView.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidView.android.kt\nandroidx/compose/ui/viewinterop/ViewFactoryHolder$registerSaveStateProvider$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,392:1\n1#2:393\n*E\n"})
    static final class a extends Lambda implements Function0<Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ViewFactoryHolder<T> f37330b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(ViewFactoryHolder<T> viewFactoryHolder) {
            super(0);
            this.f37330b = viewFactoryHolder;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            SparseArray<Parcelable> sparseArray = new SparseArray<>();
            ((ViewFactoryHolder) this.f37330b).E.saveHierarchyState(sparseArray);
            return sparseArray;
        }
    }

    /* JADX INFO: compiled from: AndroidView.android.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()V"}, k = 3, mv = {2, 1, 0})
    static final class b extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ViewFactoryHolder<T> f37331b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(ViewFactoryHolder<T> viewFactoryHolder) {
            super(0);
            this.f37331b = viewFactoryHolder;
        }

        public final void d() {
            this.f37331b.m0().invoke(((ViewFactoryHolder) this.f37331b).E);
            ViewFactoryHolder.k0(this.f37331b);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            d();
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: AndroidView.android.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()V"}, k = 3, mv = {2, 1, 0})
    static final class c extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ViewFactoryHolder<T> f37332b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(ViewFactoryHolder<T> viewFactoryHolder) {
            super(0);
            this.f37332b = viewFactoryHolder;
        }

        public final void d() {
            this.f37332b.n0().invoke(((ViewFactoryHolder) this.f37332b).E);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            d();
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: AndroidView.android.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()V"}, k = 3, mv = {2, 1, 0})
    static final class d extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ViewFactoryHolder<T> f37333b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(ViewFactoryHolder<T> viewFactoryHolder) {
            super(0);
            this.f37333b = viewFactoryHolder;
        }

        public final void d() {
            this.f37333b.o0().invoke(((ViewFactoryHolder) this.f37333b).E);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            d();
            return Unit.f107790a;
        }
    }

    private ViewFactoryHolder(Context context, m0 m0Var, T t10, androidx.compose.ui.input.nestedscroll.b bVar, androidx.compose.runtime.saveable.w wVar, int i10, z1 z1Var) {
        super(context, m0Var, i10, bVar, t10, z1Var);
        this.E = t10;
        this.F = bVar;
        this.G = wVar;
        this.H = i10;
        setClipChildren(false);
        String strValueOf = String.valueOf(i10);
        this.I = strValueOf;
        Object objF = wVar != null ? wVar.f(strValueOf) : null;
        SparseArray<Parcelable> sparseArray = objF instanceof SparseArray ? (SparseArray) objF : null;
        if (sparseArray != null) {
            t10.restoreHierarchyState(sparseArray);
        }
        p0();
        this.M = o.e();
        this.Q = o.e();
        this.f37329p0 = o.e();
    }

    public static final void k0(ViewFactoryHolder viewFactoryHolder) {
        viewFactoryHolder.s0(null);
    }

    private final void p0() {
        androidx.compose.runtime.saveable.w wVar = this.G;
        if (wVar != null) {
            s0(wVar.b(this.I, new a(this)));
        }
    }

    private final void s0(w.a aVar) {
        w.a aVar2 = this.L;
        if (aVar2 != null) {
            aVar2.a();
        }
        this.L = aVar;
    }

    private final void u0() {
        s0(null);
    }

    @Override // androidx.compose.ui.platform.o5
    @qd.l
    public View d() {
        return this;
    }

    @qd.l
    public final androidx.compose.ui.input.nestedscroll.b l0() {
        return this.F;
    }

    @qd.l
    public final Function1<T, Unit> m0() {
        return this.f37329p0;
    }

    @qd.l
    public final Function1<T, Unit> n0() {
        return this.Q;
    }

    @qd.l
    public final Function1<T, Unit> o0() {
        return this.M;
    }

    public final void q0(@qd.l Function1<? super T, Unit> function1) {
        this.f37329p0 = function1;
        f0(new b(this));
    }

    public final void r0(@qd.l Function1<? super T, Unit> function1) {
        this.Q = function1;
        g0(new c(this));
    }

    public final void t0(@qd.l Function1<? super T, Unit> function1) {
        this.M = function1;
        i0(new d(this));
    }

    /* synthetic */ ViewFactoryHolder(Context context, m0 m0Var, View view, androidx.compose.ui.input.nestedscroll.b bVar, androidx.compose.runtime.saveable.w wVar, int i10, z1 z1Var, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : m0Var, view, (i11 & 8) != 0 ? new androidx.compose.ui.input.nestedscroll.b() : bVar, wVar, i10, z1Var);
    }

    public /* synthetic */ ViewFactoryHolder(Context context, Function1 function1, m0 m0Var, androidx.compose.runtime.saveable.w wVar, int i10, z1 z1Var, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, function1, (i11 & 4) != 0 ? null : m0Var, wVar, i10, z1Var);
    }

    public ViewFactoryHolder(@qd.l Context context, @qd.l Function1<? super Context, ? extends T> function1, @qd.m m0 m0Var, @qd.m androidx.compose.runtime.saveable.w wVar, int i10, @qd.l z1 z1Var) {
        this(context, m0Var, function1.invoke(context), null, wVar, i10, z1Var, 8, null);
    }
}