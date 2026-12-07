package androidx.lifecycle.viewmodel.compose;

import android.os.Bundle;
import androidx.compose.material3.ob;
import androidx.compose.runtime.e5;
import androidx.compose.runtime.r8;
import androidx.compose.runtime.saveable.d0;
import androidx.compose.runtime.saveable.g0;
import androidx.compose.runtime.saveable.h0;
import androidx.compose.runtime.snapshots.f0;
import androidx.compose.runtime.t8;
import androidx.lifecycle.m1;
import androidx.savedstate.j;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.PropertyDelegateProvider;
import kotlin.properties.ReadOnlyProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: SavedStateHandleSaver.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aK\u0010\t\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\b\u0001\u0012\u00020\u00000\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0007¢\u0006\u0004\b\t\u0010\n\u001aQ\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f\"\u0004\b\u0000\u0010\u0001*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\b\u0001\u0012\u00020\u00000\u00052\u0012\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\f0\u0007H\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a_\u0010\u0011\u001a\u001e\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0012\u0012\u0012\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0012\u0004\u0012\u00028\u00000\u00100\u000f\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\b\u0001\u0012\u00020\u00000\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001ak\u0010\u0015\u001a\u001e\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0012\u0012\u0012\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0012\u0004\u0012\u00028\u00000\u00140\u000f\"\u0004\b\u0000\u0010\u0001\"\u000e\b\u0001\u0010\u0013*\b\u0012\u0004\u0012\u00028\u00000\f*\u00020\u00022\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\b\u0001\u0012\u00020\u00000\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0007H\u0007¢\u0006\u0004\b\u0015\u0010\u0012\u001aE\u0010\u0017\u001a\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\f\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000\f0\u0005\"\u0004\b\u0000\u0010\u00012\u0014\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\b\u0001\u0012\u00020\u00000\u0005H\u0002¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"", "T", "Landroidx/lifecycle/m1;", "", "key", "Landroidx/compose/runtime/saveable/d0;", "saver", "Lkotlin/Function0;", "init", "i", "(Landroidx/lifecycle/m1;Ljava/lang/String;Landroidx/compose/runtime/saveable/d0;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "stateSaver", "Landroidx/compose/runtime/e5;", "h", "(Landroidx/lifecycle/m1;Ljava/lang/String;Landroidx/compose/runtime/saveable/d0;Lkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/e5;", "Lkotlin/properties/PropertyDelegateProvider;", "Lkotlin/properties/ReadOnlyProperty;", "j", "(Landroidx/lifecycle/m1;Landroidx/compose/runtime/saveable/d0;Lkotlin/jvm/functions/Function0;)Lkotlin/properties/PropertyDelegateProvider;", "M", "Lkotlin/properties/ReadWriteProperty;", "q", "inner", "f", "(Landroidx/compose/runtime/saveable/d0;)Landroidx/compose/runtime/saveable/d0;", "lifecycle-viewmodel-compose_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@JvmName(name = "SavedStateHandleSaverKt")
@SourceDebugExtension({"SMAP\nSavedStateHandleSaver.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SavedStateHandleSaver.android.kt\nandroidx/lifecycle/viewmodel/compose/SavedStateHandleSaverKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,183:1\n1#2:184\n*E\n"})
public final class k {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: SavedStateHandleSaver.android.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a<T> implements Function1<e5<Object>, e5<T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ d0<T, Object> f47004a;

        a(d0<T, Object> d0Var) {
            this.f47004a = d0Var;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final e5<T> invoke(e5<Object> e5Var) {
            Object objB;
            if (!(e5Var instanceof f0)) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            f0 f0Var = (f0) e5Var;
            if (f0Var.getValue() != null) {
                d0<T, Object> d0Var = this.f47004a;
                Object value = f0Var.getValue();
                Intrinsics.m(value);
                objB = d0Var.b(value);
            } else {
                objB = null;
            }
            r8 r8VarG = f0Var.g();
            Intrinsics.n(r8VarG, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutationPolicy<T of androidx.lifecycle.viewmodel.compose.SavedStateHandleSaverKt.mutableStateSaver?>");
            return t8.k(objB, r8VarG);
        }
    }

    /* JADX INFO: compiled from: SavedStateHandleSaver.android.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    /* synthetic */ class b implements h0, FunctionAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ m1.a f47005a;

        b(m1.a aVar) {
            this.f47005a = aVar;
        }

        @Override // androidx.compose.runtime.saveable.h0
        public final boolean a(Object obj) {
            this.f47005a.getClass();
            return j2.d.a(obj);
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof h0) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.g(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return new FunctionReferenceImpl(1, this.f47005a, m1.a.class, "validateValue", "validateValue(Ljava/lang/Object;)Z", 0);
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: SavedStateHandleSaver.android.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00028\u00000\u0001J&\u0010\u0006\u001a\u00028\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007J.\u0010\n\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\b\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"androidx/lifecycle/viewmodel/compose/k$c", "Lkotlin/properties/ReadWriteProperty;", "", "thisRef", "Lkotlin/reflect/KProperty;", "property", "a", "(Ljava/lang/Object;Lkotlin/reflect/KProperty;)Ljava/lang/Object;", "value", "", "b", "(Ljava/lang/Object;Lkotlin/reflect/KProperty;Ljava/lang/Object;)V", "lifecycle-viewmodel-compose_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSavedStateHandleSaver.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SavedStateHandleSaver.android.kt\nandroidx/lifecycle/viewmodel/compose/SavedStateHandleSaverKt$saveable$3$1\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,183:1\n85#2:184\n117#2,2:185\n*S KotlinDebug\n*F\n+ 1 SavedStateHandleSaver.android.kt\nandroidx/lifecycle/viewmodel/compose/SavedStateHandleSaverKt$saveable$3$1\n*L\n153#1:184\n156#1:185,2\n*E\n"})
    public static final class c<T> implements ReadWriteProperty<Object, T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ e5<T> f47006a;

        c(e5<T> e5Var) {
            this.f47006a = e5Var;
        }

        @Override // kotlin.properties.ReadWriteProperty, kotlin.properties.ReadOnlyProperty
        public T a(Object obj, KProperty<?> kProperty) {
            return (T) this.f47006a.getValue();
        }

        @Override // kotlin.properties.ReadWriteProperty
        public void b(Object obj, KProperty<?> kProperty, T t10) {
            this.f47006a.setValue(t10);
        }
    }

    public static Object e(Object obj, Object obj2, KProperty kProperty) {
        return obj;
    }

    private static final <T> d0<e5<T>, e5<Object>> f(final d0<T, ? extends Object> d0Var) {
        Intrinsics.n(d0Var, "null cannot be cast to non-null type androidx.compose.runtime.saveable.Saver<T of androidx.lifecycle.viewmodel.compose.SavedStateHandleSaverKt.mutableStateSaver, kotlin.Any>");
        return g0.e(new Function2() { // from class: androidx.lifecycle.viewmodel.compose.f
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return k.g(d0Var, (h0) obj, (e5) obj2);
            }
        }, new a(d0Var));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e5 g(d0 d0Var, h0 h0Var, e5 e5Var) {
        if (!(e5Var instanceof f0)) {
            throw new IllegalArgumentException("If you use a custom MutableState implementation you have to write a custom Saver and pass it as a saver param to rememberSaveable()");
        }
        f0 f0Var = (f0) e5Var;
        Object objA = d0Var.a(h0Var, f0Var.getValue());
        r8 r8VarG = f0Var.g();
        Intrinsics.n(r8VarG, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutationPolicy<kotlin.Any?>");
        return t8.k(objA, r8VarG);
    }

    @qd.l
    @e
    public static final <T> e5<T> h(@qd.l m1 m1Var, @qd.l String str, @qd.l d0<T, ? extends Object> d0Var, @qd.l Function0<? extends e5<T>> function0) {
        return (e5) i(m1Var, str, f(d0Var), function0);
    }

    @qd.l
    @e
    public static final <T> T i(@qd.l m1 m1Var, @qd.l String str, @qd.l final d0<T, ? extends Object> d0Var, @qd.l Function0<? extends T> function0) {
        T tInvoke;
        Object obj;
        Intrinsics.n(d0Var, "null cannot be cast to non-null type androidx.compose.runtime.saveable.Saver<T of androidx.lifecycle.viewmodel.compose.SavedStateHandleSaverKt.saveable, kotlin.Any>");
        Bundle bundle = (Bundle) m1Var.e(str);
        if (bundle == null || (obj = bundle.get("value")) == null || (tInvoke = (T) d0Var.b(obj)) == null) {
            tInvoke = function0.invoke();
        }
        final T t10 = tInvoke;
        m1Var.o(str, new j.b() { // from class: androidx.lifecycle.viewmodel.compose.h
            @Override // androidx.savedstate.j.b
            public final Bundle saveState() {
                return k.m(d0Var, t10);
            }
        });
        return tInvoke;
    }

    @qd.l
    @e
    public static final <T> PropertyDelegateProvider<Object, ReadOnlyProperty<Object, T>> j(@qd.l m1 m1Var, @qd.l d0<T, ? extends Object> d0Var, @qd.l Function0<? extends T> function0) {
        return new g(m1Var, d0Var, function0);
    }

    public static /* synthetic */ Object k(m1 m1Var, String str, d0 d0Var, Function0 function0, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            d0Var = g0.f();
        }
        return i(m1Var, str, d0Var, function0);
    }

    public static PropertyDelegateProvider l(m1 m1Var, d0 d0Var, Function0 function0, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            d0Var = g0.f();
        }
        return new g(m1Var, d0Var, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Bundle m(d0 d0Var, Object obj) {
        return androidx.core.os.e.b(new Pair("value", d0Var.a(new b(m1.f46876c), obj)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ReadOnlyProperty n(m1 m1Var, d0 d0Var, Function0 function0, Object obj, KProperty kProperty) {
        String str;
        if (obj != null) {
            str = ((ClassReference) Reflection.d(obj.getClass())).l() + org.apache.commons.io.j.f116242a;
        } else {
            str = "";
        }
        StringBuilder sbA = ob.a(str);
        sbA.append(kProperty.getName());
        final Object objI = i(m1Var, sbA.toString(), d0Var, function0);
        return new ReadOnlyProperty() { // from class: androidx.lifecycle.viewmodel.compose.j
            @Override // kotlin.properties.ReadOnlyProperty
            public final Object a(Object obj2, KProperty kProperty2) {
                return objI;
            }
        };
    }

    private static final Object o(Object obj, Object obj2, KProperty kProperty) {
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ReadWriteProperty p(m1 m1Var, d0 d0Var, Function0 function0, Object obj, KProperty kProperty) {
        String str;
        if (obj != null) {
            str = ((ClassReference) Reflection.d(obj.getClass())).l() + org.apache.commons.io.j.f116242a;
        } else {
            str = "";
        }
        StringBuilder sbA = ob.a(str);
        sbA.append(kProperty.getName());
        return new c(h(m1Var, sbA.toString(), d0Var, function0));
    }

    @qd.l
    @e
    @JvmName(name = "saveableMutableState")
    public static final <T, M extends e5<T>> PropertyDelegateProvider<Object, ReadWriteProperty<Object, T>> q(@qd.l m1 m1Var, @qd.l d0<T, ? extends Object> d0Var, @qd.l Function0<? extends M> function0) {
        return new i(m1Var, d0Var, function0);
    }

    public static PropertyDelegateProvider r(m1 m1Var, d0 d0Var, Function0 function0, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            d0Var = g0.f();
        }
        return new i(m1Var, d0Var, function0);
    }
}