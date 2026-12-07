package androidx.navigation.compose;

import androidx.compose.runtime.h6;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.n6;
import androidx.compose.runtime.o7;
import androidx.lifecycle.o2;
import androidx.lifecycle.p1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import x2.a;

/* JADX INFO: compiled from: NavBackStackEntryProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a.\u0010\u0007\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0011\u0010\u0006\u001a\r\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\b\u0005H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a&\u0010\t\u001a\u00020\u0004*\u00020\u00012\u0011\u0010\u0006\u001a\r\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\b\u0005H\u0003¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/navigation/p0;", "Landroidx/compose/runtime/saveable/n;", "saveableStateHolder", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/q;", "content", "d", "(Landroidx/navigation/p0;Landroidx/compose/runtime/saveable/n;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V", "f", "(Landroidx/compose/runtime/saveable/n;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V", "navigation-compose_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@JvmName(name = "NavBackStackEntryProviderKt")
@SourceDebugExtension({"SMAP\nNavBackStackEntryProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavBackStackEntryProvider.kt\nandroidx/navigation/compose/NavBackStackEntryProviderKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 ViewModel.kt\nandroidx/lifecycle/viewmodel/compose/ViewModelKt__ViewModelKt\n+ 4 InitializerViewModelFactory.kt\nandroidx/lifecycle/viewmodel/InitializerViewModelFactoryKt\n*L\n1#1,91:1\n1225#2,6:92\n134#3:98\n128#3,11:99\n139#3,4:113\n32#4:110\n69#4,2:111\n*S KotlinDebug\n*F\n+ 1 NavBackStackEntryProvider.kt\nandroidx/navigation/compose/NavBackStackEntryProviderKt\n*L\n62#1:92,6\n62#1:98\n62#1:99,11\n62#1:113,4\n62#1:110\n62#1:111,2\n*E\n"})
public final class s {

    /* JADX INFO: compiled from: NavBackStackEntryProvider.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.runtime.saveable.n f58905a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f58906b;

        /* JADX WARN: Multi-variable type inference failed */
        a(androidx.compose.runtime.saveable.n nVar, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2) {
            this.f58905a = nVar;
            this.f58906b = function2;
        }

        @androidx.compose.runtime.q
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if ((i10 & 3) == 2 && h0Var.n()) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1808964477, i10, -1, "androidx.navigation.compose.LocalOwnersProvider.<anonymous> (NavBackStackEntryProvider.kt:55)");
            }
            s.f(this.f58905a, this.f58906b, h0Var, 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    @androidx.compose.runtime.q
    public static final void d(@qd.l final androidx.navigation.p0 p0Var, @qd.l final androidx.compose.runtime.saveable.n nVar, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(233973821);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.t0(p0Var) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.t0(nVar) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= h0VarA0.t0(function2) ? 256 : 128;
        }
        if ((i11 & org.objectweb.asm.w.H2) == 146 && h0VarA0.n()) {
            h0VarA0.E();
        } else {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(233973821, i11, -1, "androidx.navigation.compose.LocalOwnersProvider (NavBackStackEntryProvider.kt:49)");
            }
            androidx.compose.runtime.y0.g(new h6[]{androidx.lifecycle.viewmodel.compose.b.f46991a.d(p0Var), androidx.lifecycle.compose.d0.c().e(p0Var), q3.b.c().e(p0Var)}, androidx.compose.runtime.internal.a0.e(1808964477, true, new a(nVar, function2), h0VarA0, 54), h0VarA0, h6.f30453i | 48);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new Function2() { // from class: androidx.navigation.compose.r
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return s.e(p0Var, nVar, function2, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(androidx.navigation.p0 p0Var, androidx.compose.runtime.saveable.n nVar, Function2 function2, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        d(p0Var, nVar, function2, h0Var, n6.a(i10 | 1));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.q
    public static final void f(final androidx.compose.runtime.saveable.n nVar, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(832919318);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.t0(nVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.t0(function2) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && h0VarA0.n()) {
            h0VarA0.E();
        } else {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(832919318, i11, -1, "androidx.navigation.compose.SaveableStateProvider (NavBackStackEntryProvider.kt:60)");
            }
            Object objR0 = h0VarA0.r0();
            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new p();
                h0VarA0.h0(objR0);
            }
            Function1 function1 = (Function1) objR0;
            o2 o2VarC = androidx.lifecycle.viewmodel.compose.b.f46991a.c(h0VarA0, 6);
            if (o2VarC == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            KClass kClassD = Reflection.d(androidx.navigation.compose.a.class);
            x2.d dVar = new x2.d();
            dVar.a(Reflection.d(androidx.navigation.compose.a.class), function1);
            androidx.navigation.compose.a aVar = (androidx.navigation.compose.a) androidx.lifecycle.viewmodel.compose.l.h(kClassD, o2VarC, null, dVar.b(), o2VarC instanceof androidx.lifecycle.a0 ? ((androidx.lifecycle.a0) o2VarC).getDefaultViewModelCreationExtras() : a.b.f119643c, h0VarA0, 0, 0);
            aVar.f58704c = new e3.c(nVar);
            nVar.e(aVar.b(), function2, h0VarA0, ((i11 << 6) & 896) | (i11 & org.objectweb.asm.w.Y1));
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new Function2() { // from class: androidx.navigation.compose.q
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return s.h(nVar, function2, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.navigation.compose.a g(x2.a aVar) {
        return new androidx.navigation.compose.a(p1.b(aVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(androidx.compose.runtime.saveable.n nVar, Function2 function2, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        f(nVar, function2, h0Var, n6.a(i10 | 1));
        return Unit.f107790a;
    }
}