package androidx.lifecycle;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: Transformations.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u001aI\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u001c\u0010\u0005\u001a\u0018\u0012\t\u0012\u00078\u0000¢\u0006\u0002\b\u0004\u0012\t\u0012\u00078\u0001¢\u0006\u0002\b\u00040\u0003H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a?\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\bH\u0007¢\u0006\u0004\b\n\u0010\u000b\u001aQ\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022$\u0010\u0005\u001a \u0012\t\u0012\u00078\u0000¢\u0006\u0002\b\u0004\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0002¢\u0006\u0002\b\u00040\u0003H\u0007¢\u0006\u0004\b\f\u0010\u0007\u001aE\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0018\u0010\r\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00020\bH\u0007¢\u0006\u0004\b\u000e\u0010\u000b\u001a%\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0007¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"X", "Y", "Landroidx/lifecycle/v0;", "Lkotlin/Function1;", "Lkotlin/jvm/JvmSuppressWildcards;", "transform", "i", "(Landroidx/lifecycle/v0;Lkotlin/jvm/functions/Function1;)Landroidx/lifecycle/v0;", "Li/a;", "mapFunction", "h", "(Landroidx/lifecycle/v0;Li/a;)Landroidx/lifecycle/v0;", "m", "switchMapFunction", "l", "f", "(Landroidx/lifecycle/v0;)Landroidx/lifecycle/v0;", "lifecycle-livedata_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@JvmName(name = "Transformations")
public final class d2 {

    /* JADX INFO: compiled from: Transformations.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements c1, FunctionAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ Function1 f46725a;

        a(Function1 function) {
            Intrinsics.p(function, "function");
            this.f46725a = function;
        }

        public final boolean equals(@qd.m Object obj) {
            if ((obj instanceof c1) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.g(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        @qd.l
        public final Function<?> getFunctionDelegate() {
            return this.f46725a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.c1
        public final /* synthetic */ void onChanged(Object obj) {
            this.f46725a.invoke(obj);
        }
    }

    /* JADX INFO: compiled from: Transformations.kt */
    @Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0017\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0004\u0010\u0005R*\u0010\r\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"androidx/lifecycle/d2$b", "Landroidx/lifecycle/c1;", "value", "", "onChanged", "(Ljava/lang/Object;)V", "Landroidx/lifecycle/v0;", "a", "Landroidx/lifecycle/v0;", "b", "()Landroidx/lifecycle/v0;", "d", "(Landroidx/lifecycle/v0;)V", "liveData", "lifecycle-livedata_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b implements c1<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private v0<Object> f46726a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ i.a<Object, v0<Object>> f46727b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z0<Object> f46728c;

        b(i.a<Object, v0<Object>> aVar, z0<Object> z0Var) {
            this.f46727b = aVar;
            this.f46728c = z0Var;
        }

        public static Unit a(z0 z0Var, Object obj) {
            z0Var.r(obj);
            return Unit.f107790a;
        }

        private static final Unit c(z0 z0Var, Object obj) {
            z0Var.r(obj);
            return Unit.f107790a;
        }

        public final v0<Object> b() {
            return this.f46726a;
        }

        public final void d(v0<Object> v0Var) {
            this.f46726a = v0Var;
        }

        @Override // androidx.lifecycle.c1
        public void onChanged(Object obj) {
            v0<Object> v0VarApply = this.f46727b.apply(obj);
            v0<Object> v0Var = this.f46726a;
            if (v0Var == v0VarApply) {
                return;
            }
            if (v0Var != null) {
                this.f46728c.t(v0Var);
            }
            this.f46726a = v0VarApply;
            if (v0VarApply != null) {
                final z0<Object> z0Var = this.f46728c;
                z0Var.s(v0VarApply, new a(new Function1() { // from class: androidx.lifecycle.e2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        z0Var.r(obj2);
                        return Unit.f107790a;
                    }
                }));
            }
        }
    }

    public static Unit c(z0 z0Var, Object obj) {
        z0Var.r(obj);
        return Unit.f107790a;
    }

    @qd.l
    @androidx.annotation.l0
    @JvmName(name = "distinctUntilChanged")
    @androidx.annotation.j
    public static final <X> v0<X> f(@qd.l v0<X> v0Var) {
        final z0 z0Var;
        Intrinsics.p(v0Var, "<this>");
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.f108329a = true;
        if (v0Var.j()) {
            booleanRef.f108329a = false;
            z0Var = new z0(v0Var.f());
        } else {
            z0Var = new z0();
        }
        z0Var.s(v0Var, new a(new Function1() { // from class: androidx.lifecycle.a2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return d2.g(z0Var, booleanRef, obj);
            }
        }));
        return z0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(z0 z0Var, Ref.BooleanRef booleanRef, Object obj) {
        Object objF = z0Var.f();
        if (booleanRef.f108329a || ((objF == null && obj != null) || (objF != null && !objF.equals(obj)))) {
            booleanRef.f108329a = false;
            z0Var.r(obj);
        }
        return Unit.f107790a;
    }

    @androidx.annotation.l0
    @JvmName(name = "map")
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Use kotlin functions, instead of outdated arch core Functions")
    @androidx.annotation.j
    public static final /* synthetic */ v0 h(v0 v0Var, final i.a mapFunction) {
        Intrinsics.p(v0Var, "<this>");
        Intrinsics.p(mapFunction, "mapFunction");
        final z0 z0Var = new z0();
        z0Var.s(v0Var, new a(new Function1() { // from class: androidx.lifecycle.b2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return d2.k(z0Var, mapFunction, obj);
            }
        }));
        return z0Var;
    }

    @qd.l
    @androidx.annotation.l0
    @JvmName(name = "map")
    @androidx.annotation.j
    public static final <X, Y> v0<Y> i(@qd.l v0<X> v0Var, @qd.l final Function1<X, Y> transform) {
        Intrinsics.p(v0Var, "<this>");
        Intrinsics.p(transform, "transform");
        final z0 z0Var = v0Var.j() ? new z0(transform.invoke(v0Var.f())) : new z0();
        z0Var.s(v0Var, new a(new Function1() { // from class: androidx.lifecycle.z1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return d2.j(z0Var, transform, obj);
            }
        }));
        return z0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(z0 z0Var, Function1 function1, Object obj) {
        z0Var.r(function1.invoke(obj));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(z0 z0Var, i.a aVar, Object obj) {
        z0Var.r(aVar.apply(obj));
        return Unit.f107790a;
    }

    @androidx.annotation.l0
    @JvmName(name = "switchMap")
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Use kotlin functions, instead of outdated arch core Functions")
    @androidx.annotation.j
    public static final /* synthetic */ v0 l(v0 v0Var, i.a switchMapFunction) {
        Intrinsics.p(v0Var, "<this>");
        Intrinsics.p(switchMapFunction, "switchMapFunction");
        z0 z0Var = new z0();
        z0Var.s(v0Var, new b(switchMapFunction, z0Var));
        return z0Var;
    }

    @qd.l
    @androidx.annotation.l0
    @JvmName(name = "switchMap")
    @androidx.annotation.j
    public static final <X, Y> v0<Y> m(@qd.l v0<X> v0Var, @qd.l final Function1<X, v0<Y>> transform) {
        v0<Y> v0VarInvoke;
        Intrinsics.p(v0Var, "<this>");
        Intrinsics.p(transform, "transform");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final z0 z0Var = (v0Var.j() && (v0VarInvoke = transform.invoke(v0Var.f())) != null && v0VarInvoke.j()) ? new z0(v0VarInvoke.f()) : new z0();
        z0Var.s(v0Var, new a(new Function1() { // from class: androidx.lifecycle.y1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return d2.n(transform, objectRef, z0Var, obj);
            }
        }));
        return z0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [T, androidx.lifecycle.v0, java.lang.Object] */
    public static final Unit n(Function1 function1, Ref.ObjectRef objectRef, final z0 z0Var, Object obj) {
        ?? r02 = (v0) function1.invoke(obj);
        T t10 = objectRef.f108336a;
        if (t10 != r02) {
            if (t10 != 0) {
                Intrinsics.m(t10);
                z0Var.t((v0) t10);
            }
            objectRef.f108336a = r02;
            if (r02 != 0) {
                Intrinsics.m(r02);
                z0Var.s(r02, new a(new Function1() { // from class: androidx.lifecycle.c2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        z0Var.r(obj2);
                        return Unit.f107790a;
                    }
                }));
            }
        }
        return Unit.f107790a;
    }

    private static final Unit o(z0 z0Var, Object obj) {
        z0Var.r(obj);
        return Unit.f107790a;
    }
}