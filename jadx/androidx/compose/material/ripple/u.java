package androidx.compose.material.ripple;

import androidx.collection.n2;
import androidx.compose.foundation.interaction.l;
import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.g0;
import androidx.compose.ui.graphics.o2;
import androidx.compose.ui.node.f0;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.r0;

/* JADX INFO: compiled from: Ripple.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b!\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B5\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0014H\u0016¢\u0006\u0004\b!\u0010\"J\u0013\u0010$\u001a\u00020\u0014*\u00020#H\u0016¢\u0006\u0004\b$\u0010%J\u0013\u0010'\u001a\u00020\u0014*\u00020&H&¢\u0006\u0004\b'\u0010(J'\u0010-\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020)2\u0006\u0010\u001e\u001a\u00020*2\u0006\u0010,\u001a\u00020+H&¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020)H&¢\u0006\u0004\b/\u00100R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u001a\u0010\b\u001a\u00020\u00078\u0004X\u0084\u0004¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R\u001a\u0010A\u001a\u00020\u00078\u0006X\u0086D¢\u0006\f\n\u0004\b?\u00104\u001a\u0004\b@\u00106R\u0018\u0010E\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\"\u0010,\u001a\u00020+8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u001f\u00108\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR$\u0010O\u001a\u00020*2\u0006\u0010J\u001a\u00020*8\u0004@BX\u0084\u000e¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bM\u0010NR\u0016\u0010Q\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u00104R\u001a\u0010U\u001a\b\u0012\u0004\u0012\u00020\u00120R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u0011\u0010X\u001a\u00020V8F¢\u0006\u0006\u001a\u0004\bW\u0010N¨\u0006Y"}, d2 = {"Landroidx/compose/material/ripple/u;", "Landroidx/compose/ui/g0$d;", "Landroidx/compose/ui/node/h;", "Landroidx/compose/ui/node/t;", "Landroidx/compose/ui/node/f0;", "Landroidx/compose/foundation/interaction/h;", "interactionSource", "", "bounded", "Landroidx/compose/ui/unit/i;", "radius", "Landroidx/compose/ui/graphics/o2;", "color", "Lkotlin/Function0;", "Landroidx/compose/material/ripple/l;", "rippleAlpha", "<init>", "(Landroidx/compose/foundation/interaction/h;ZFLandroidx/compose/ui/graphics/o2;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/foundation/interaction/l;", "pressInteraction", "", "sc", "(Landroidx/compose/foundation/interaction/l;)V", "Landroidx/compose/foundation/interaction/g;", "interaction", "Lkotlinx/coroutines/r0;", "scope", "vc", "(Landroidx/compose/foundation/interaction/g;Lkotlinx/coroutines/r0;)V", "Landroidx/compose/ui/unit/v;", "size", "w", "(J)V", "Pb", "()V", "Landroidx/compose/ui/graphics/drawscope/c;", "S", "(Landroidx/compose/ui/graphics/drawscope/c;)V", "Landroidx/compose/ui/graphics/drawscope/f;", "mc", "(Landroidx/compose/ui/graphics/drawscope/f;)V", "Landroidx/compose/foundation/interaction/l$b;", "Lo0/n;", "", "targetRadius", "lc", "(Landroidx/compose/foundation/interaction/l$b;JF)V", "tc", "(Landroidx/compose/foundation/interaction/l$b;)V", "p", "Landroidx/compose/foundation/interaction/h;", "q", "Z", "nc", "()Z", "r", "F", "s", "Landroidx/compose/ui/graphics/o2;", "t", "Lkotlin/jvm/functions/Function0;", "oc", "()Lkotlin/jvm/functions/Function0;", "u", "Ib", "shouldAutoInvalidate", "Landroidx/compose/material/ripple/z;", "v", "Landroidx/compose/material/ripple/z;", "stateLayer", "rc", "()F", "uc", "(F)V", "value", "x", "J", "qc", "()J", "rippleSize", "y", "hasValidSize", "Landroidx/collection/n2;", "z", "Landroidx/collection/n2;", "pendingInteractions", "Landroidx/compose/ui/graphics/h2;", "pc", "rippleColor", "material-ripple"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nRipple.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Ripple.kt\nandroidx/compose/material/ripple/RippleNode\n+ 2 ObjectList.kt\nandroidx/collection/ObjectListKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 ObjectList.kt\nandroidx/collection/ObjectList\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,530:1\n1516#2:531\n132#3:532\n287#4,6:533\n1#5:539\n*S KotlinDebug\n*F\n+ 1 Ripple.kt\nandroidx/compose/material/ripple/RippleNode\n*L\n338#1:531\n346#1:532\n358#1:533,6\n*E\n"})
public abstract class u extends g0.d implements androidx.compose.ui.node.h, androidx.compose.ui.node.t, f0 {
    public static final int A = 8;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.interaction.h f19170p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final boolean f19171q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final float f19172r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.l
    private final o2 f19173s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.l
    private final Function0<l> f19174t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final boolean f19175u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @qd.m
    private z f19176v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f19177w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f19178x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f19179y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @qd.l
    private final n2<androidx.compose.foundation.interaction.l> f19180z;

    /* JADX INFO: compiled from: Ripple.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.material.ripple.RippleNode$onAttach$1", f = "Ripple.kt", i = {}, l = {364}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f19181a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f19182b;

        /* JADX INFO: renamed from: androidx.compose.material.ripple.u$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Ripple.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nRipple.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Ripple.kt\nandroidx/compose/material/ripple/RippleNode$onAttach$1$1\n+ 2 ObjectList.kt\nandroidx/collection/MutableObjectList\n*L\n1#1,530:1\n919#2,2:531\n*S KotlinDebug\n*F\n+ 1 Ripple.kt\nandroidx/compose/material/ripple/RippleNode$onAttach$1$1\n*L\n371#1:531,2\n*E\n"})
        static final class C0146a<T> implements kotlinx.coroutines.flow.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ u f19184a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ r0 f19185b;

            C0146a(u uVar, r0 r0Var) {
                this.f19184a = uVar;
                this.f19185b = r0Var;
            }

            @Override // kotlinx.coroutines.flow.j
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(androidx.compose.foundation.interaction.g gVar, Continuation<? super Unit> continuation) {
                if (!(gVar instanceof androidx.compose.foundation.interaction.l)) {
                    this.f19184a.vc(gVar, this.f19185b);
                } else if (this.f19184a.f19179y) {
                    this.f19184a.sc((androidx.compose.foundation.interaction.l) gVar);
                } else {
                    this.f19184a.f19180z.a0(gVar);
                }
                return Unit.f107790a;
            }
        }

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = u.this.new a(continuation);
            aVar.f19182b = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f19181a;
            if (i10 == 0) {
                ResultKt.n(obj);
                r0 r0Var = (r0) this.f19182b;
                kotlinx.coroutines.flow.i iVarC = u.this.f19170p.c();
                C0146a c0146a = new C0146a(u.this, r0Var);
                this.f19181a = 1;
                if (iVarC.collect(c0146a, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(r0 r0Var, Continuation<? super Unit> continuation) {
            return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public /* synthetic */ u(androidx.compose.foundation.interaction.h hVar, boolean z10, float f10, o2 o2Var, Function0 function0, DefaultConstructorMarker defaultConstructorMarker) {
        this(hVar, z10, f10, o2Var, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sc(androidx.compose.foundation.interaction.l lVar) {
        if (lVar instanceof l.b) {
            lc((l.b) lVar, this.f19178x, this.f19177w);
        } else if (lVar instanceof l.c) {
            tc(((l.c) lVar).a());
        } else if (lVar instanceof l.a) {
            tc(((l.a) lVar).a());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void vc(androidx.compose.foundation.interaction.g gVar, r0 r0Var) {
        z zVar = this.f19176v;
        if (zVar == null) {
            zVar = new z(this.f19171q, this.f19174t);
            androidx.compose.ui.node.u.b(this);
            this.f19176v = zVar;
        }
        zVar.c(gVar, r0Var);
    }

    @Override // androidx.compose.ui.g0.d
    public final boolean Ib() {
        return this.f19175u;
    }

    @Override // androidx.compose.ui.g0.d
    public void Pb() {
        kotlinx.coroutines.k.f(Bb(), null, null, new a(null), 3, null);
    }

    @Override // androidx.compose.ui.node.t
    public void S(@qd.l androidx.compose.ui.graphics.drawscope.c cVar) {
        cVar.d6();
        z zVar = this.f19176v;
        if (zVar != null) {
            zVar.b(cVar, this.f19177w, this.f19173s.a());
        }
        mc(cVar);
    }

    public abstract void lc(@qd.l l.b bVar, long j10, float f10);

    public abstract void mc(@qd.l androidx.compose.ui.graphics.drawscope.f fVar);

    protected final boolean nc() {
        return this.f19171q;
    }

    @qd.l
    protected final Function0<l> oc() {
        return this.f19174t;
    }

    public final long pc() {
        return this.f19173s.a();
    }

    protected final long qc() {
        return this.f19178x;
    }

    protected final float rc() {
        return this.f19177w;
    }

    public abstract void tc(@qd.l l.b bVar);

    protected final void uc(float f10) {
        this.f19177w = f10;
    }

    @Override // androidx.compose.ui.node.f0, androidx.compose.ui.node.e1
    public void w(long j10) {
        this.f19179y = true;
        androidx.compose.ui.unit.e eVarA = androidx.compose.ui.node.k.z(this).a();
        this.f19178x = androidx.compose.ui.unit.w.h(j10);
        this.f19177w = Float.isNaN(this.f19172r) ? n.a(eVarA, this.f19171q, this.f19178x) : eVarA.va(this.f19172r);
        n2<androidx.compose.foundation.interaction.l> n2Var = this.f19180z;
        Object[] objArr = n2Var.f6297a;
        int i10 = n2Var.f6298b;
        for (int i11 = 0; i11 < i10; i11++) {
            sc((androidx.compose.foundation.interaction.l) objArr[i11]);
        }
        this.f19180z.l0();
    }

    private u(androidx.compose.foundation.interaction.h hVar, boolean z10, float f10, o2 o2Var, Function0<l> function0) {
        this.f19170p = hVar;
        this.f19171q = z10;
        this.f19172r = f10;
        this.f19173s = o2Var;
        this.f19174t = function0;
        o0.n.f114514b.getClass();
        this.f19178x = o0.n.f114515c;
        this.f19180z = new n2<>(0, 1, null);
    }
}