package androidx.compose.foundation.lazy.layout;

import androidx.compose.runtime.m6;
import androidx.compose.runtime.n6;
import androidx.compose.runtime.o7;
import androidx.compose.runtime.saveable.w;
import androidx.media3.exoplayer.i5;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LazySaveableStateHolder.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u0000 \u00172\u00020\u00012\u00020\u0002:\u0001!B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006B9\b\u0016\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0001\u0012\u001c\u0010\f\u001a\u0018\u0012\u0004\u0012\u00020\t\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n\u0018\u00010\b\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\rJ#\u0010\u000e\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n0\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ*\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u000b2\u0011\u0010\u0014\u001a\r\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\u0002\b\u0013H\u0017¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u0019\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0010\u001a\u00020\tH\u0096\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ(\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0010\u001a\u00020\t2\u000e\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0011H\u0096\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0018\u0010!\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u000bH\u0096\u0001¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0003\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010#R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010$R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020\u000b0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010&¨\u0006("}, d2 = {"Landroidx/compose/foundation/lazy/layout/q2;", "Landroidx/compose/runtime/saveable/w;", "Landroidx/compose/runtime/saveable/n;", "wrappedRegistry", "wrappedHolder", "<init>", "(Landroidx/compose/runtime/saveable/w;Landroidx/compose/runtime/saveable/n;)V", "parentRegistry", "", "", "", "", "restoredValues", "(Landroidx/compose/runtime/saveable/w;Ljava/util/Map;Landroidx/compose/runtime/saveable/n;)V", "c", "()Ljava/util/Map;", "key", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/q;", "content", "e", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V", "d", "(Ljava/lang/Object;)V", "f", "(Ljava/lang/String;)Ljava/lang/Object;", "valueProvider", "Landroidx/compose/runtime/saveable/w$a;", "b", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/saveable/w$a;", "value", "", "a", "(Ljava/lang/Object;)Z", "Landroidx/compose/runtime/saveable/w;", "Landroidx/compose/runtime/saveable/n;", "Landroidx/collection/s2;", "Landroidx/collection/s2;", "previouslyComposedKeys", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazySaveableStateHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazySaveableStateHolder.kt\nandroidx/compose/foundation/lazy/layout/LazySaveableStateHolder\n+ 2 ScatterSet.kt\nandroidx/collection/ScatterSet\n+ 3 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,97:1\n231#2,3:98\n200#2,7:101\n211#2,3:109\n214#2,9:113\n234#2:122\n1399#3:108\n1270#3:112\n1047#4,6:123\n68#5,5:129\n*S KotlinDebug\n*F\n+ 1 LazySaveableStateHolder.kt\nandroidx/compose/foundation/lazy/layout/LazySaveableStateHolder\n*L\n70#1:98,3\n70#1:101,7\n70#1:109,3\n70#1:113,9\n70#1:122\n70#1:108\n70#1:112\n77#1:123,6\n79#1:129,5\n*E\n"})
final class q2 implements androidx.compose.runtime.saveable.w, androidx.compose.runtime.saveable.n {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    public static final a f11619d = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.saveable.w f11620a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.saveable.n f11621b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.collection.s2<Object> f11622c;

    /* JADX INFO: compiled from: LazySaveableStateHolder.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J?\u0010\r\u001a\"\u0012\u0004\u0012\u00020\t\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u000b\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\f0\n0\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/compose/foundation/lazy/layout/q2$a;", "", "<init>", "()V", "Landroidx/compose/runtime/saveable/w;", "parentRegistry", "Landroidx/compose/runtime/saveable/n;", "wrappedHolder", "Landroidx/compose/runtime/saveable/d0;", "Landroidx/compose/foundation/lazy/layout/q2;", "", "", "", "c", "(Landroidx/compose/runtime/saveable/w;Landroidx/compose/runtime/saveable/n;)Landroidx/compose/runtime/saveable/d0;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLazySaveableStateHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazySaveableStateHolder.kt\nandroidx/compose/foundation/lazy/layout/LazySaveableStateHolder$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,97:1\n1#2:98\n*E\n"})
    public static final class a {
        private a() {
        }

        public static q2 a(androidx.compose.runtime.saveable.w wVar, androidx.compose.runtime.saveable.n nVar, Map map) {
            return new q2(wVar, map, nVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Map d(androidx.compose.runtime.saveable.h0 h0Var, q2 q2Var) {
            Map<String, List<Object>> mapC = q2Var.c();
            if (mapC.isEmpty()) {
                return null;
            }
            return mapC;
        }

        private static final q2 e(androidx.compose.runtime.saveable.w wVar, androidx.compose.runtime.saveable.n nVar, Map map) {
            return new q2(wVar, map, nVar);
        }

        @qd.l
        public final androidx.compose.runtime.saveable.d0<q2, Map<String, List<Object>>> c(@qd.m final androidx.compose.runtime.saveable.w wVar, @qd.l final androidx.compose.runtime.saveable.n nVar) {
            return androidx.compose.runtime.saveable.g0.e(new o2(), new Function1() { // from class: androidx.compose.foundation.lazy.layout.p2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return new q2(wVar, (Map) obj, nVar);
                }
            });
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: Effects.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"androidx/compose/runtime/s1$a", "Landroidx/compose/runtime/r1;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 LazySaveableStateHolder.kt\nandroidx/compose/foundation/lazy/layout/LazySaveableStateHolder\n*L\n1#1,629:1\n79#2:630\n*E\n"})
    public static final class b implements androidx.compose.runtime.r1 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object f11624b;

        public b(Object obj) {
            this.f11624b = obj;
        }

        @Override // androidx.compose.runtime.r1
        public void dispose() {
            q2.this.f11622c.d0(this.f11624b);
        }
    }

    public q2(@qd.l androidx.compose.runtime.saveable.w wVar, @qd.l androidx.compose.runtime.saveable.n nVar) {
        this.f11620a = wVar;
        this.f11621b = nVar;
        this.f11622c = androidx.collection.k3.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.runtime.r1 j(q2 q2Var, Object obj, androidx.compose.runtime.s1 s1Var) {
        q2Var.f11622c.W(obj);
        return q2Var.new b(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(q2 q2Var, Object obj, Function2 function2, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        q2Var.e(obj, function2, h0Var, n6.a(i10 | 1));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean l(androidx.compose.runtime.saveable.w wVar, Object obj) {
        if (wVar != null) {
            return wVar.a(obj);
        }
        return true;
    }

    @Override // androidx.compose.runtime.saveable.w
    public boolean a(@qd.l Object obj) {
        return this.f11620a.a(obj);
    }

    @Override // androidx.compose.runtime.saveable.w
    @qd.l
    public w.a b(@qd.l String str, @qd.l Function0<? extends Object> function0) {
        return this.f11620a.b(str, function0);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0042  */
    @Override // androidx.compose.runtime.saveable.w
    @qd.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Map<String, List<Object>> c() {
        androidx.collection.s2<Object> s2Var = this.f11622c;
        Object[] objArr = s2Var.f6033b;
        long[] jArr = s2Var.f6032a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i10 = 0;
            while (true) {
                long j10 = jArr[i10];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((255 & j10) < 128) {
                            this.f11621b.d(objArr[(i10 << 3) + i12]);
                        }
                        j10 >>= 8;
                    }
                    if (i11 != 8) {
                        break;
                    }
                    if (i10 == length) {
                        break;
                    }
                    i10++;
                }
            }
        }
        return this.f11620a.c();
    }

    @Override // androidx.compose.runtime.saveable.n
    public void d(@qd.l Object obj) {
        this.f11621b.d(obj);
    }

    @Override // androidx.compose.runtime.saveable.n
    @androidx.compose.runtime.internal.k0(endOffset = 3486, key = -858296452, startOffset = 3212)
    @androidx.compose.runtime.q
    public void e(@qd.l final Object obj, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-858296452);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.t0(obj) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.t0(function2) ? 32 : 16;
        }
        if ((i10 & i5.R0) == 0) {
            i11 |= h0VarA0.t0(this) ? 256 : 128;
        }
        if (h0VarA0.r((i11 & org.objectweb.asm.w.H2) != 146, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-858296452, i11, -1, "androidx.compose.foundation.lazy.layout.LazySaveableStateHolder.SaveableStateProvider (LazySaveableStateHolder.kt:74)");
            }
            int i12 = i11 & 14;
            this.f11621b.e(obj, function2, h0VarA0, i11 & 126);
            boolean zT0 = h0VarA0.t0(this) | h0VarA0.t0(obj);
            Object objR0 = h0VarA0.r0();
            if (zT0 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new Function1() { // from class: androidx.compose.foundation.lazy.layout.l2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return q2.j(this.f11556a, obj, (androidx.compose.runtime.s1) obj2);
                    }
                };
                h0VarA0.h0(objR0);
            }
            androidx.compose.runtime.y1.d(obj, (Function1) objR0, h0VarA0, i12);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.lazy.layout.m2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return q2.k(this.f11563a, obj, function2, i10, (androidx.compose.runtime.h0) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    @Override // androidx.compose.runtime.saveable.w
    @qd.m
    public Object f(@qd.l String str) {
        return this.f11620a.f(str);
    }

    public q2(@qd.m final androidx.compose.runtime.saveable.w wVar, @qd.m Map<String, ? extends List<? extends Object>> map, @qd.l androidx.compose.runtime.saveable.n nVar) {
        this(androidx.compose.runtime.saveable.z.c(map, new Function1() { // from class: androidx.compose.foundation.lazy.layout.n2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(q2.l(wVar, obj));
            }
        }), nVar);
    }
}