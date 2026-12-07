package androidx.compose.runtime;

import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Composer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b#\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002Bl\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00018\u0000\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\b\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\n\u0012\u0019\u0010\u000f\u001a\u0015\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00028\u0000\u0018\u00010\f¢\u0006\u0002\b\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0000¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0019R\"\u0010\t\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\"\u0010\u000b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\n8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R-\u0010\u000f\u001a\u0015\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00028\u0000\u0018\u00010\f¢\u0006\u0002\b\u000e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\u001a\u0010$R\u001a\u0010\u0010\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u0019\u001a\u0004\b%\u0010&R\u0016\u0010(\u001a\u0004\u0018\u00018\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010'R$\u0010*\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068\u0007@BX\u0086\u000e¢\u0006\f\n\u0004\b)\u0010\u0019\u001a\u0004\b\u0015\u0010&R\u0017\u0010\u0005\u001a\u00028\u00008F¢\u0006\f\u0012\u0004\b,\u0010-\u001a\u0004\b)\u0010+R\u001a\u0010.\u001a\u00028\u00008@X\u0080\u0004¢\u0006\f\u0012\u0004\b\"\u0010-\u001a\u0004\b\u001e\u0010+R\u0014\u00100\u001a\u00020\u00068@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b/\u0010&¨\u00061"}, d2 = {"Landroidx/compose/runtime/h6;", "T", "", "Landroidx/compose/runtime/r0;", "compositionLocal", "value", "", "explicitNull", "Landroidx/compose/runtime/r8;", "mutationPolicy", "Landroidx/compose/runtime/e5;", "state", "Lkotlin/Function1;", "Landroidx/compose/runtime/s0;", "Lkotlin/ExtensionFunctionType;", "compute", "isDynamic", "<init>", "(Landroidx/compose/runtime/r0;Ljava/lang/Object;ZLandroidx/compose/runtime/r8;Landroidx/compose/runtime/e5;Lkotlin/jvm/functions/Function1;Z)V", "j", "()Landroidx/compose/runtime/h6;", "a", "Landroidx/compose/runtime/r0;", "b", "()Landroidx/compose/runtime/r0;", "Z", "c", "Landroidx/compose/runtime/r8;", "f", "()Landroidx/compose/runtime/r8;", "d", "Landroidx/compose/runtime/e5;", "g", "()Landroidx/compose/runtime/e5;", "e", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "k", "()Z", "Ljava/lang/Object;", "providedValue", "h", "canOverride", "()Ljava/lang/Object;", "i", "()V", "effectiveValue", "l", "isStatic", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nComposer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Composer.kt\nandroidx/compose/runtime/ProvidedValue\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1584:1\n1#2:1585\n*E\n"})
public final class h6<T> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f30453i = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final r0<T> f30454a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f30455b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private final r8<T> f30456c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private final e5<T> f30457d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private final Function1<s0, T> f30458e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f30459f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.m
    private final T f30460g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f30461h = true;

    /* JADX WARN: Multi-variable type inference failed */
    public h6(@qd.l r0<T> r0Var, @qd.m T t10, boolean z10, @qd.m r8<T> r8Var, @qd.m e5<T> e5Var, @qd.m Function1<? super s0, ? extends T> function1, boolean z11) {
        this.f30454a = r0Var;
        this.f30455b = z10;
        this.f30456c = r8Var;
        this.f30457d = e5Var;
        this.f30458e = function1;
        this.f30459f = z11;
        this.f30460g = t10;
    }

    public static /* synthetic */ void e() {
    }

    public static /* synthetic */ void i() {
    }

    @JvmName(name = "getCanOverride")
    public final boolean a() {
        return this.f30461h;
    }

    @qd.l
    public final r0<T> b() {
        return this.f30454a;
    }

    @qd.m
    public final Function1<s0, T> c() {
        return this.f30458e;
    }

    public final T d() {
        if (this.f30455b) {
            return null;
        }
        e5<T> e5Var = this.f30457d;
        if (e5Var != null) {
            return e5Var.getValue();
        }
        T t10 = this.f30460g;
        if (t10 != null) {
            return t10;
        }
        throw o0.a("Unexpected form of a provided value");
    }

    @qd.m
    public final r8<T> f() {
        return this.f30456c;
    }

    @qd.m
    public final e5<T> g() {
        return this.f30457d;
    }

    public final T h() {
        return this.f30460g;
    }

    @qd.l
    public final h6<T> j() {
        this.f30461h = false;
        return this;
    }

    public final boolean k() {
        return this.f30459f;
    }

    public final boolean l() {
        return (this.f30455b || this.f30460g != null) && !this.f30459f;
    }
}