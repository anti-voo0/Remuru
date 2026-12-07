package androidx.compose.foundation.lazy.layout;

import androidx.compose.foundation.lazy.layout.p0;
import androidx.compose.foundation.lazy.layout.p0.a.C0086a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LazyLayoutItemContentFactory.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001:\u0001\u0013B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u0004\u0018\u00010\u00012\b\u0010\t\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\n\u0010\u000bJ2\u0010\u0011\u001a\r\u0012\u0004\u0012\u00020\u000f0\u0004¢\u0006\u0002\b\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u00012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R$\u0010\u001b\u001a\u0012\u0012\u0004\u0012\u00020\u0001\u0012\b\u0012\u00060\u0019R\u00020\u00000\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001a¨\u0006\u001c"}, d2 = {"Landroidx/compose/foundation/lazy/layout/p0;", "", "Landroidx/compose/runtime/saveable/n;", "saveableStateHolder", "Lkotlin/Function0;", "Landroidx/compose/foundation/lazy/layout/t0;", "itemProvider", "<init>", "(Landroidx/compose/runtime/saveable/n;Lkotlin/jvm/functions/Function0;)V", "key", "c", "(Ljava/lang/Object;)Ljava/lang/Object;", "", "index", "contentType", "", "Landroidx/compose/runtime/q;", "b", "(ILjava/lang/Object;Ljava/lang/Object;)Lkotlin/jvm/functions/Function2;", "a", "Landroidx/compose/runtime/saveable/n;", "Lkotlin/jvm/functions/Function0;", "d", "()Lkotlin/jvm/functions/Function0;", "Landroidx/collection/r2;", "Landroidx/compose/foundation/lazy/layout/p0$a;", "Landroidx/collection/r2;", "lambdasCache", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class p0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f11596d = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.saveable.n f11597a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Function0<t0> f11598b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.collection.r2<Object, a> f11599c = androidx.collection.i3.u();

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: LazyLayoutItemContentFactory.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0082\u0004\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0001\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\r\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0002\b\nH\u0002¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00018\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010R$\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00028\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R#\u0010\u0019\u001a\u000f\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0002\b\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0018R\u001c\u0010\u001b\u001a\r\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0002\b\n8F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\f¨\u0006\u001c"}, d2 = {"Landroidx/compose/foundation/lazy/layout/p0$a;", "", "", "index", "key", "contentType", "<init>", "(Landroidx/compose/foundation/lazy/layout/p0;ILjava/lang/Object;Ljava/lang/Object;)V", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/q;", "d", "()Lkotlin/jvm/functions/Function2;", "a", "Ljava/lang/Object;", "j", "()Ljava/lang/Object;", "b", "h", "value", "c", "I", "i", "()I", "Lkotlin/jvm/functions/Function2;", "_content", "g", "content", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLazyLayoutItemContentFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutItemContentFactory.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutItemContentFactory$CachedItemContent\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,130:1\n1#2:131\n68#3,5:132\n1047#4,6:137\n*S KotlinDebug\n*F\n+ 1 LazyLayoutItemContentFactory.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutItemContentFactory$CachedItemContent\n*L\n103#1:132,5\n102#1:137,6\n*E\n"})
    final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final Object f11600a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.m
        private final Object f11601b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f11602c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.m
        private Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> f11603d;

        /* JADX INFO: renamed from: androidx.compose.foundation.lazy.layout.p0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Effects.kt */
        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"androidx/compose/runtime/s1$a", "Landroidx/compose/runtime/r1;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 LazyLayoutItemContentFactory.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutItemContentFactory$CachedItemContent\n*L\n1#1,629:1\n106#2,2:630\n*E\n"})
        public static final class C0086a implements androidx.compose.runtime.r1 {
            public C0086a() {
            }

            @Override // androidx.compose.runtime.r1
            public void dispose() {
                a.this.f11603d = null;
            }
        }

        public a(int i10, @qd.l Object obj, @qd.m Object obj2) {
            this.f11600a = obj;
            this.f11601b = obj2;
            this.f11602c = i10;
        }

        public static androidx.compose.runtime.r1 b(a aVar, androidx.compose.runtime.s1 s1Var) {
            return aVar.new C0086a();
        }

        private final Function2<androidx.compose.runtime.h0, Integer, Unit> d() {
            final p0 p0Var = p0.this;
            return new androidx.compose.runtime.internal.z(818252804, true, new Function2() { // from class: androidx.compose.foundation.lazy.layout.n0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return p0.a.e(p0Var, this, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        @androidx.compose.runtime.internal.k0(endOffset = 4198, key = 818252804, startOffset = 3314)
        @androidx.compose.runtime.q
        public static final Unit e(p0 p0Var, final a aVar, androidx.compose.runtime.h0 h0Var, int i10) {
            androidx.compose.runtime.h0 h0Var2;
            if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(818252804, i10, -1, "androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactory.CachedItemContent.createContentLambda.<anonymous> (LazyLayoutItemContentFactory.kt:85)");
                }
                t0 t0VarInvoke = p0Var.d().invoke();
                int iH0 = aVar.f11602c;
                if ((iH0 >= t0VarInvoke.a() || !t0VarInvoke.g0(iH0).equals(aVar.f11600a)) && (iH0 = t0VarInvoke.h0(aVar.f11600a)) != -1) {
                    aVar.f11602c = iH0;
                }
                int i11 = iH0;
                if (i11 != -1) {
                    h0Var.N(-1664741271);
                    h0Var2 = h0Var;
                    s0.c(t0VarInvoke, p0Var.f11597a, i11, aVar.f11600a, h0Var2, 0);
                    h0Var2.J();
                } else {
                    h0Var2 = h0Var;
                    h0Var2.N(-1664505826);
                    h0Var2.J();
                }
                Object obj = aVar.f11600a;
                boolean zT0 = h0Var2.t0(aVar);
                Object objR0 = h0Var2.r0();
                if (zT0 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                    objR0 = new Function1() { // from class: androidx.compose.foundation.lazy.layout.o0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return this.f11583a.new C0086a();
                        }
                    };
                    h0Var2.h0(objR0);
                }
                androidx.compose.runtime.y1.d(obj, (Function1) objR0, h0Var2, 0);
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
            } else {
                h0Var.E();
            }
            return Unit.f107790a;
        }

        private static final androidx.compose.runtime.r1 f(a aVar, androidx.compose.runtime.s1 s1Var) {
            return aVar.new C0086a();
        }

        @qd.l
        public final Function2<androidx.compose.runtime.h0, Integer, Unit> g() {
            Function2 function2 = this.f11603d;
            if (function2 != null) {
                return function2;
            }
            Function2<androidx.compose.runtime.h0, Integer, Unit> function2D = d();
            this.f11603d = function2D;
            return function2D;
        }

        @qd.m
        public final Object h() {
            return this.f11601b;
        }

        public final int i() {
            return this.f11602c;
        }

        @qd.l
        public final Object j() {
            return this.f11600a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public p0(@qd.l androidx.compose.runtime.saveable.n nVar, @qd.l Function0<? extends t0> function0) {
        this.f11597a = nVar;
        this.f11598b = function0;
    }

    @qd.l
    public final Function2<androidx.compose.runtime.h0, Integer, Unit> b(int i10, @qd.l Object obj, @qd.m Object obj2) {
        a aVar = (a) this.f11599c.p(obj);
        if (aVar != null && aVar.i() == i10 && Intrinsics.g(aVar.h(), obj2)) {
            return aVar.g();
        }
        a aVar2 = new a(i10, obj, obj2);
        this.f11599c.q0(obj, aVar2);
        return aVar2.g();
    }

    @qd.m
    public final Object c(@qd.m Object obj) {
        if (obj == null) {
            return null;
        }
        a aVar = (a) this.f11599c.p(obj);
        if (aVar != null) {
            return aVar.h();
        }
        t0 t0VarInvoke = this.f11598b.invoke();
        int iH0 = t0VarInvoke.h0(obj);
        if (iH0 != -1) {
            return t0VarInvoke.i0(iH0);
        }
        return null;
    }

    @qd.l
    public final Function0<t0> d() {
        return this.f11598b;
    }
}