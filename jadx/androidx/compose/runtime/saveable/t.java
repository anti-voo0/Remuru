package androidx.compose.runtime.saveable;

import androidx.collection.i3;
import androidx.collection.r2;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.h6;
import androidx.compose.runtime.internal.k0;
import androidx.compose.runtime.j0;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.n6;
import androidx.compose.runtime.o7;
import androidx.compose.runtime.r1;
import androidx.compose.runtime.s1;
import androidx.compose.runtime.saveable.g0;
import androidx.compose.runtime.y0;
import androidx.compose.runtime.y1;
import androidx.media3.exoplayer.i5;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SaveableStateHolder.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0002\u0018\u0000 \u00152\u00020\u0001:\u0001\u0019B1\u0012(\b\u0002\u0010\u0007\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0005\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00060\u00040\u0002¢\u0006\u0004\b\b\u0010\tJ1\u0010\n\u001a$\u0012\u0004\u0012\u00020\u0003\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0005\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00060\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\n\u0010\u000bJC\u0010\u0010\u001a\u00020\u000f*\u00020\f2&\u0010\r\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0005\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00060\u00040\u00022\u0006\u0010\u000e\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J*\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u00032\u0011\u0010\u0014\u001a\r\u0012\u0004\u0012\u00020\u000f0\u0012¢\u0006\u0002\b\u0013H\u0017¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R4\u0010\u0007\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0005\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00060\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR \u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\f0\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR$\u0010%\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R \u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020'0&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010(¨\u0006*"}, d2 = {"Landroidx/compose/runtime/saveable/t;", "Landroidx/compose/runtime/saveable/n;", "", "", "", "", "", "savedStates", "<init>", "(Ljava/util/Map;)V", "r", "()Ljava/util/Map;", "Landroidx/compose/runtime/saveable/w;", "map", "key", "", "s", "(Landroidx/compose/runtime/saveable/w;Ljava/util/Map;Ljava/lang/Object;)V", "Lkotlin/Function0;", "Landroidx/compose/runtime/q;", "content", "e", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V", "d", "(Ljava/lang/Object;)V", "a", "Ljava/util/Map;", "Landroidx/collection/r2;", "b", "Landroidx/collection/r2;", "registries", "c", "Landroidx/compose/runtime/saveable/w;", "q", "()Landroidx/compose/runtime/saveable/w;", "t", "(Landroidx/compose/runtime/saveable/w;)V", "parentSaveableStateRegistry", "Lkotlin/Function1;", "", "Lkotlin/jvm/functions/Function1;", "canBeSaved", "runtime-saveable"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSaveableStateHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SaveableStateHolder.kt\nandroidx/compose/runtime/saveable/SaveableStateHolderImpl\n+ 2 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 5 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 7 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,129:1\n142#2,3:130\n145#2,2:145\n1047#3,6:133\n1047#3,6:139\n357#4,4:147\n329#4,6:151\n339#4,3:158\n342#4,9:162\n361#4:171\n1399#5:157\n1270#5:161\n1#6:172\n68#7,5:173\n*S KotlinDebug\n*F\n+ 1 SaveableStateHolder.kt\nandroidx/compose/runtime/saveable/SaveableStateHolderImpl\n*L\n72#1:130,3\n72#1:145,2\n73#1:133,6\n87#1:139,6\n102#1:147,4\n102#1:151,6\n102#1:158,3\n102#1:162,9\n102#1:171\n102#1:157\n102#1:161\n91#1:173,5\n*E\n"})
final class t implements n {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    public static final a f31144e = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private static final d0<t, ?> f31145f = new g0.a(new r(), new s());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Map<Object, Map<String, List<Object>>> f31146a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final r2<Object, w> f31147b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private w f31148c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final Function1<Object, Boolean> f31149d;

    /* JADX INFO: compiled from: SaveableStateHolder.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R!\u0010\u0006\u001a\f\u0012\u0004\u0012\u00020\u0005\u0012\u0002\b\u00030\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/compose/runtime/saveable/t$a;", "", "<init>", "()V", "Landroidx/compose/runtime/saveable/d0;", "Landroidx/compose/runtime/saveable/t;", "Saver", "Landroidx/compose/runtime/saveable/d0;", "a", "()Landroidx/compose/runtime/saveable/d0;", "runtime-saveable"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @qd.l
        public final d0<t, ?> a() {
            return t.f31145f;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: Effects.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"androidx/compose/runtime/s1$a", "Landroidx/compose/runtime/r1;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 SaveableStateHolder.kt\nandroidx/compose/runtime/saveable/SaveableStateHolderImpl\n*L\n1#1,629:1\n92#2,4:630\n*E\n"})
    public static final class b implements r1 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object f31151b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ b0 f31152c;

        public b(Object obj, b0 b0Var) {
            this.f31151b = obj;
            this.f31152c = b0Var;
        }

        @Override // androidx.compose.runtime.r1
        public void dispose() {
            Object objL0 = t.this.f31147b.l0(this.f31151b);
            b0 b0Var = this.f31152c;
            if (objL0 == b0Var) {
                t tVar = t.this;
                tVar.s(b0Var, tVar.f31146a, this.f31151b);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public t() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static t a(Map map) {
        return new t(map);
    }

    public static Map f(h0 h0Var, t tVar) {
        return tVar.r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r1 h(t tVar, Object obj, b0 b0Var, s1 s1Var) {
        if (!tVar.f31147b.f(obj)) {
            tVar.f31146a.remove(obj);
            tVar.f31147b.q0(obj, b0Var);
            return tVar.new b(obj, b0Var);
        }
        throw new IllegalArgumentException(("Key " + obj + " was used multiple times ").toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(t tVar, Object obj, Function2 function2, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        tVar.e(obj, function2, h0Var, n6.a(i10 | 1));
        return Unit.f107790a;
    }

    private static final Map j(h0 h0Var, t tVar) {
        return tVar.r();
    }

    private static final t k(Map map) {
        return new t(map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean p(t tVar, Object obj) {
        w wVar = tVar.f31148c;
        if (wVar != null) {
            return wVar.a(obj);
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Map<Object, Map<String, List<Object>>> r() {
        Map<Object, Map<String, List<Object>>> map = this.f31146a;
        r2<Object, w> r2Var = this.f31147b;
        Object[] objArr = r2Var.f6001b;
        Object[] objArr2 = r2Var.f6002c;
        long[] jArr = r2Var.f6000a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i10 = 0;
            while (true) {
                long j10 = jArr[i10];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((255 & j10) < 128) {
                            int i13 = (i10 << 3) + i12;
                            s((w) objArr2[i13], map, objArr[i13]);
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
        if (map.isEmpty()) {
            return null;
        }
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void s(w wVar, Map<Object, Map<String, List<Object>>> map, Object obj) {
        Map<String, List<Object>> mapC = wVar.c();
        if (mapC.isEmpty()) {
            map.remove(obj);
        } else {
            map.put(obj, mapC);
        }
    }

    @Override // androidx.compose.runtime.saveable.n
    public void d(@qd.l Object obj) {
        if (this.f31147b.l0(obj) == null) {
            this.f31146a.remove(obj);
        }
    }

    @Override // androidx.compose.runtime.saveable.n
    @k0(endOffset = 4337, key = 533563200, startOffset = 3169)
    @androidx.compose.runtime.q
    public void e(@qd.l final Object obj, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(533563200);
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
            if (j0.G()) {
                j0.Q(533563200, i11, -1, "androidx.compose.runtime.saveable.SaveableStateHolderImpl.SaveableStateProvider (SaveableStateHolder.kt:70)");
            }
            h0VarA0.B(207, obj);
            Object objR0 = h0VarA0.r0();
            h0.a aVar = androidx.compose.runtime.h0.f30440a;
            if (objR0 == aVar.a()) {
                if (!this.f31149d.invoke(obj).booleanValue()) {
                    throw new IllegalArgumentException(("Type of the key " + obj + " is not supported. On Android you can only use types which can be stored inside the Bundle.").toString());
                }
                objR0 = new b0(z.c(this.f31146a.get(obj), this.f31149d));
                h0VarA0.h0(objR0);
            }
            final b0 b0Var = (b0) objR0;
            y0.g(new h6[]{z.g().e(b0Var), q3.b.c().e(b0Var)}, function2, h0VarA0, (i11 & org.objectweb.asm.w.Y1) | h6.f30453i);
            Unit unit = Unit.f107790a;
            boolean zT0 = h0VarA0.t0(this) | h0VarA0.t0(obj) | h0VarA0.t0(b0Var);
            Object objR02 = h0VarA0.r0();
            if (zT0 || objR02 == aVar.a()) {
                objR02 = new Function1() { // from class: androidx.compose.runtime.saveable.p
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return t.h(this.f31137a, obj, b0Var, (s1) obj2);
                    }
                };
                h0VarA0.h0(objR02);
            }
            y1.d(unit, (Function1) objR02, h0VarA0, 6);
            h0VarA0.p0();
            if (j0.G()) {
                j0.P();
            }
        } else {
            h0VarA0.E();
        }
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.runtime.saveable.q
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return t.i(this.f31140a, obj, function2, i10, (androidx.compose.runtime.h0) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    @qd.m
    public final w q() {
        return this.f31148c;
    }

    public final void t(@qd.m w wVar) {
        this.f31148c = wVar;
    }

    public t(@qd.l Map<Object, Map<String, List<Object>>> map) {
        this.f31146a = map;
        this.f31147b = i3.u();
        this.f31149d = new Function1() { // from class: androidx.compose.runtime.saveable.o
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(t.p(this.f31136a, obj));
            }
        };
    }

    public /* synthetic */ t(Map map, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? new LinkedHashMap() : map);
    }
}