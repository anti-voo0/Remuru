package androidx.compose.foundation.style;

import androidx.compose.foundation.interaction.c;
import androidx.compose.foundation.interaction.e;
import androidx.compose.foundation.interaction.l;
import androidx.compose.runtime.b8;
import androidx.compose.runtime.c5;
import androidx.compose.runtime.internal.y0;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: StyleState.kt */
/* JADX INFO: loaded from: classes.dex */
@c
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010\t\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ,\u0010\r\u001a\u00020\f\"\u0004\b\u0000\u0010\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\u0006\u0010\u000b\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u000f\u001a\u00020\f\"\u0004\b\u0000\u0010\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0011\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0000¢\u0006\u0004\b\u0011\u0010\nJ+\u0010\u0012\u001a\u00020\f\"\u0004\b\u0000\u0010\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\u0006\u0010\u000b\u001a\u00028\u0000H\u0000¢\u0006\u0004\b\u0012\u0010\u000eJ\u0018\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0002H\u0090@¢\u0006\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0010X\u0090\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R2\u0010!\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0007\u0012\u0004\u0012\u00020\u001a0\u00198\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R+\u0010*\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R$\u00100\u001a\u00020+2\u0006\u0010\u000b\u001a\u00020+8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R$\u00103\u001a\u00020+2\u0006\u0010\u000b\u001a\u00020+8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b1\u0010-\"\u0004\b2\u0010/R$\u00106\u001a\u00020+2\u0006\u0010\u000b\u001a\u00020+8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b4\u0010-\"\u0004\b5\u0010/R$\u00109\u001a\u00020+2\u0006\u0010\u000b\u001a\u00020+8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b7\u0010-\"\u0004\b8\u0010/R$\u0010<\u001a\u00020+2\u0006\u0010\u000b\u001a\u00020+8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b:\u0010-\"\u0004\b;\u0010/R$\u0010A\u001a\u00020=2\u0006\u0010\u000b\u001a\u00020=8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u001b\u0010>\"\u0004\b?\u0010@R$\u0010C\u001a\u00020+2\u0006\u0010\u000b\u001a\u00020+8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b$\u0010-\"\u0004\bB\u0010/¨\u0006D"}, d2 = {"Landroidx/compose/foundation/style/e;", "Landroidx/compose/foundation/style/c0;", "Landroidx/compose/foundation/interaction/h;", "interactionSource", "<init>", "(Landroidx/compose/foundation/interaction/h;)V", "T", "Landroidx/compose/foundation/style/d0;", "key", "a", "(Landroidx/compose/foundation/style/d0;)Ljava/lang/Object;", "value", "", "o", "(Landroidx/compose/foundation/style/d0;Ljava/lang/Object;)V", "n", "(Landroidx/compose/foundation/style/d0;)V", "l", "r", "interactions", "j", "(Landroidx/compose/foundation/interaction/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "Landroidx/compose/foundation/interaction/h;", "()Landroidx/compose/foundation/interaction/h;", "Landroidx/compose/runtime/snapshots/k0;", "", "c", "Landroidx/compose/runtime/snapshots/k0;", "k", "()Landroidx/compose/runtime/snapshots/k0;", "q", "(Landroidx/compose/runtime/snapshots/k0;)V", "customStates", "", "<set-?>", "d", "Landroidx/compose/runtime/c5;", "m", "()I", "v", "(I)V", "predefinedState", "", "e", "()Z", "s", "(Z)V", "isEnabled", "f", "t", "isFocused", "g", "u", "isHovered", "h", "w", "isPressed", "i", "x", "isSelected", "Lx0/a;", "()Lx0/a;", "y", "(Lx0/a;)V", "triStateToggle", "p", "isChecked", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nStyleState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StyleState.kt\nandroidx/compose/foundation/style/MutableStyleState\n+ 2 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n+ 3 StyleState.kt\nandroidx/compose/foundation/style/StyleStateKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,685:1\n78#2:686\n111#2,2:687\n182#3:689\n182#3:690\n182#3:691\n182#3:692\n182#3:693\n1#4:694\n*S KotlinDebug\n*F\n+ 1 StyleState.kt\nandroidx/compose/foundation/style/MutableStyleState\n*L\n500#1:686\n500#1:687,2\n505#1:689\n511#1:690\n517#1:691\n523#1:692\n529#1:693\n*E\n"})
public final class e extends c0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f12882e = 8;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private final androidx.compose.foundation.interaction.h f12883b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private androidx.compose.runtime.snapshots.k0<d0<?>, Object> f12884c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final c5 f12885d;

    /* JADX INFO: compiled from: StyleState.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nStyleState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StyleState.kt\nandroidx/compose/foundation/style/MutableStyleState$processInteractions$2\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,685:1\n216#2,2:686\n*S KotlinDebug\n*F\n+ 1 StyleState.kt\nandroidx/compose/foundation/style/MutableStyleState$processInteractions$2\n*L\n625#1:686,2\n*E\n"})
    static final class a<T> implements kotlinx.coroutines.flow.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ d<l.b> f12886a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e f12887b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ d<e.a> f12888c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ d<c.a> f12889d;

        /* JADX INFO: renamed from: androidx.compose.foundation.style.e$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: StyleState.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "androidx.compose.foundation.style.MutableStyleState$processInteractions$2", f = "StyleState.kt", i = {0}, l = {626}, m = "emit", n = {"interaction"}, s = {"L$0"}, v = 1)
        static final class C0094a extends ContinuationImpl {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f12890a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Object f12891b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            Object f12892c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            /* synthetic */ Object f12893d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ a<T> f12894e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            int f12895f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C0094a(a<? super T> aVar, Continuation<? super C0094a> continuation) {
                super(continuation);
                this.f12894e = aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f12893d = obj;
                this.f12895f |= Integer.MIN_VALUE;
                return this.f12894e.emit(null, this);
            }
        }

        a(d<l.b> dVar, e eVar, d<e.a> dVar2, d<c.a> dVar3) {
            this.f12886a = dVar;
            this.f12887b = eVar;
            this.f12888c = dVar2;
            this.f12889d = dVar3;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.j
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object emit(androidx.compose.foundation.interaction.g gVar, Continuation<? super Unit> continuation) {
            C0094a c0094a;
            e eVar;
            androidx.compose.foundation.interaction.g gVar2;
            Iterator<Map.Entry<d0<?>, Object>> it;
            if (continuation instanceof C0094a) {
                c0094a = (C0094a) continuation;
                int i10 = c0094a.f12895f;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c0094a.f12895f = i10 - Integer.MIN_VALUE;
                } else {
                    c0094a = new C0094a(this, continuation);
                }
            }
            Object obj = c0094a.f12893d;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = c0094a.f12895f;
            if (i11 == 0) {
                ResultKt.n(obj);
                if (gVar instanceof l.b) {
                    this.f12886a.a(gVar);
                    this.f12887b.w(true);
                } else if (gVar instanceof l.c) {
                    this.f12886a.c(((l.c) gVar).a());
                    this.f12887b.w(this.f12886a.b());
                } else if (gVar instanceof l.a) {
                    this.f12886a.c(((l.a) gVar).a());
                    this.f12887b.w(this.f12886a.b());
                } else if (gVar instanceof e.a) {
                    this.f12888c.a(gVar);
                    this.f12887b.u(true);
                } else if (gVar instanceof e.b) {
                    this.f12888c.c(((e.b) gVar).a());
                    this.f12887b.u(this.f12888c.b());
                } else if (gVar instanceof c.a) {
                    this.f12889d.a(gVar);
                    this.f12887b.t(true);
                } else if (gVar instanceof c.b) {
                    this.f12889d.c(((c.b) gVar).a());
                    this.f12887b.t(this.f12889d.b());
                } else {
                    androidx.compose.runtime.snapshots.k0<d0<?>, Object> k0VarK = this.f12887b.k();
                    eVar = this.f12887b;
                    Iterator<Map.Entry<d0<?>, Object>> it2 = k0VarK.entrySet().iterator();
                    gVar2 = gVar;
                    it = it2;
                }
                return Unit.f107790a;
            }
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (Iterator) c0094a.f12892c;
            eVar = (e) c0094a.f12891b;
            androidx.compose.foundation.interaction.g gVar3 = (androidx.compose.foundation.interaction.g) c0094a.f12890a;
            ResultKt.n(obj);
            gVar2 = gVar3;
            while (it.hasNext()) {
                d0<?> key = it.next().getKey();
                c0094a.f12890a = gVar2;
                c0094a.f12891b = eVar;
                c0094a.f12892c = it;
                c0094a.f12895f = 1;
                if (key.j(gVar2, eVar, c0094a) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            return Unit.f107790a;
        }
    }

    @d0.d
    public e(@qd.m androidx.compose.foundation.interaction.h hVar) {
        super(null);
        this.f12883b = hVar;
        this.f12884c = new androidx.compose.runtime.snapshots.k0<>();
        this.f12885d = b8.b(16);
    }

    @Override // androidx.compose.foundation.style.c0
    public <T> T a(@qd.l d0<T> d0Var) {
        return d0Var.g(this);
    }

    @Override // androidx.compose.foundation.style.c0
    @qd.m
    public androidx.compose.foundation.interaction.h b() {
        return this.f12883b;
    }

    @Override // androidx.compose.foundation.style.c0
    @qd.l
    public x0.a c() {
        return g.f12896i.g(this);
    }

    @Override // androidx.compose.foundation.style.c0
    public boolean d() {
        return g.f12896i.g(this) == x0.a.On;
    }

    @Override // androidx.compose.foundation.style.c0
    public boolean e() {
        return (this.f12885d.h() & 16) != 0;
    }

    @Override // androidx.compose.foundation.style.c0
    public boolean f() {
        return (this.f12885d.h() & 4) != 0;
    }

    @Override // androidx.compose.foundation.style.c0
    public boolean g() {
        return (this.f12885d.h() & 2) != 0;
    }

    @Override // androidx.compose.foundation.style.c0
    public boolean h() {
        return (this.f12885d.h() & 1) != 0;
    }

    @Override // androidx.compose.foundation.style.c0
    public boolean i() {
        return (this.f12885d.h() & 8) != 0;
    }

    @Override // androidx.compose.foundation.style.c0
    @qd.m
    public Object j(@qd.l androidx.compose.foundation.interaction.h hVar, @qd.l Continuation<? super Unit> continuation) {
        d dVar = new d();
        d dVar2 = new d();
        d dVar3 = new d();
        w(false);
        u(false);
        t(false);
        Object objCollect = hVar.c().collect(new a(dVar, this, dVar2, dVar3), continuation);
        return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.f107790a;
    }

    @qd.l
    public final androidx.compose.runtime.snapshots.k0<d0<?>, Object> k() {
        return this.f12884c;
    }

    public final <T> T l(@qd.l d0<T> d0Var) {
        T t10 = (T) this.f12884c.get(d0Var);
        return t10 == null ? d0Var.f() : t10;
    }

    public final int m() {
        return this.f12885d.h();
    }

    public final <T> void n(@qd.l d0<T> d0Var) {
        if (d0Var instanceof f) {
            throw new IllegalStateException("Cannot remove an internal StyleStateKey");
        }
        this.f12884c.remove(d0Var);
    }

    public final <T> void o(@qd.l d0<T> d0Var, T t10) {
        d0Var.k(t10, this);
    }

    public void p(boolean z10) {
        g.f12896i.k(z10 ? x0.a.On : x0.a.Off, this);
    }

    public final void q(@qd.l androidx.compose.runtime.snapshots.k0<d0<?>, Object> k0Var) {
        this.f12884c = k0Var;
    }

    public final <T> void r(@qd.l d0<T> d0Var, T t10) {
        androidx.compose.runtime.snapshots.k0<d0<?>, Object> k0Var = this.f12884c;
        Intrinsics.n(t10, "null cannot be cast to non-null type kotlin.Any");
        k0Var.put(d0Var, t10);
    }

    public void s(boolean z10) {
        v((z10 ? 16 : 0) | (this.f12885d.h() & (-17)));
    }

    public void t(boolean z10) {
        v((z10 ? 4 : 0) | (this.f12885d.h() & (-5)));
    }

    public void u(boolean z10) {
        v((z10 ? 2 : 0) | (this.f12885d.h() & (-3)));
    }

    public final void v(int i10) {
        this.f12885d.o(i10);
    }

    public void w(boolean z10) {
        v((z10 ? 1 : 0) | (this.f12885d.h() & (-2)));
    }

    public void x(boolean z10) {
        v((z10 ? 8 : 0) | (this.f12885d.h() & (-9)));
    }

    public void y(@qd.l x0.a aVar) {
        g.f12896i.k(aVar, this);
    }
}