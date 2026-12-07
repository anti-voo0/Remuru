package androidx.compose.animation;

import androidx.compose.animation.core.v4;
import androidx.compose.runtime.e5;
import androidx.compose.runtime.y8;
import androidx.compose.ui.layout.t2;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AnimationModifier.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001:\u0001GB[\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012:\b\u0002\u0010\r\u001a4\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0016\u0010\u0015J#\u0010\u001c\u001a\u00020\u001b*\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u0003¢\u0006\u0004\b\u001f\u0010\u0013R(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+RT\u0010\r\u001a4\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u0016\u00104\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R$\u00109\u001a\u00020\u00102\u0006\u00105\u001a\u00020\u00108\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b6\u00103\"\u0004\b7\u00108R\u0016\u0010=\u001a\u00020:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R/\u0010F\u001a\u0004\u0018\u00010>2\b\u0010?\u001a\u0004\u0018\u00010>8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010E¨\u0006H"}, d2 = {"Landroidx/compose/animation/k2;", "Landroidx/compose/animation/b1;", "Landroidx/compose/animation/core/n;", "Landroidx/compose/ui/unit/v;", "animationSpec", "Landroidx/compose/ui/e;", "alignment", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "startSize", "endSize", "", "listener", "<init>", "(Landroidx/compose/animation/core/n;Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function2;)V", "Landroidx/compose/ui/unit/c;", "default", "qc", "(J)J", "Rb", "()V", "Pb", "Landroidx/compose/ui/layout/h1;", "Landroidx/compose/ui/layout/e1;", "measurable", "constraints", "Landroidx/compose/ui/layout/g1;", "i", "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;", "targetSize", "gc", "q", "Landroidx/compose/animation/core/n;", "jc", "()Landroidx/compose/animation/core/n;", "nc", "(Landroidx/compose/animation/core/n;)V", "r", "Landroidx/compose/ui/e;", "hc", "()Landroidx/compose/ui/e;", "lc", "(Landroidx/compose/ui/e;)V", "s", "Lkotlin/jvm/functions/Function2;", "kc", "()Lkotlin/jvm/functions/Function2;", "oc", "(Lkotlin/jvm/functions/Function2;)V", "t", "J", "lookaheadSize", "value", "u", "pc", "(J)V", "lookaheadConstraints", "", "v", "Z", "lookaheadConstraintsAvailable", "Landroidx/compose/animation/k2$a;", "<set-?>", "w", "Landroidx/compose/runtime/e5;", "ic", "()Landroidx/compose/animation/k2$a;", "mc", "(Landroidx/compose/animation/k2$a;)V", "animData", "a", "animation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAnimationModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimationModifier.kt\nandroidx/compose/animation/SizeAnimationModifierNode\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n*L\n1#1,281:1\n85#2:282\n117#2,2:283\n30#3:285\n30#3:293\n80#4:286\n85#4:289\n90#4:292\n80#4:294\n61#5:287\n54#5:288\n63#5:290\n59#5:291\n*S KotlinDebug\n*F\n+ 1 AnimationModifier.kt\nandroidx/compose/animation/SizeAnimationModifierNode\n*L\n180#1:282\n180#1:283,2\n208#1:285\n250#1:293\n208#1:286\n209#1:289\n209#1:292\n250#1:294\n209#1:287\n209#1:288\n209#1:290\n209#1:291\n*E\n"})
final class k2 extends b1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.l
    private androidx.compose.animation.core.n<androidx.compose.ui.unit.v> f7274q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.l
    private androidx.compose.ui.e f7275r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.m
    private Function2<? super androidx.compose.ui.unit.v, ? super androidx.compose.ui.unit.v, Unit> f7276s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f7277t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f7278u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f7279v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @qd.l
    private final e5 f7280w;

    /* JADX INFO: compiled from: AnimationModifier.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u001c\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ0\u0010\r\u001a\u00020\u00002\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0019\u001a\u0004\b\u001a\u0010\nR\"\u0010\u0006\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u001b\u001a\u0004\b\u001c\u0010\f\"\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Landroidx/compose/animation/k2$a;", "", "Landroidx/compose/animation/core/c;", "Landroidx/compose/ui/unit/v;", "Landroidx/compose/animation/core/s;", "anim", "startSize", "<init>", "(Landroidx/compose/animation/core/c;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "a", "()Landroidx/compose/animation/core/c;", "b", "()J", "c", "(Landroidx/compose/animation/core/c;J)Landroidx/compose/animation/k2$a;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/animation/core/c;", "e", "J", "f", "g", "(J)V", "animation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @androidx.compose.runtime.internal.y0(parameters = 0)
    public static final class a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f7281c = 8;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final androidx.compose.animation.core.c<androidx.compose.ui.unit.v, androidx.compose.animation.core.s> f7282a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f7283b;

        public /* synthetic */ a(androidx.compose.animation.core.c cVar, long j10, DefaultConstructorMarker defaultConstructorMarker) {
            this(cVar, j10);
        }

        public static a d(a aVar, androidx.compose.animation.core.c cVar, long j10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                cVar = aVar.f7282a;
            }
            if ((i10 & 2) != 0) {
                j10 = aVar.f7283b;
            }
            aVar.getClass();
            return new a(cVar, j10);
        }

        @qd.l
        public final androidx.compose.animation.core.c<androidx.compose.ui.unit.v, androidx.compose.animation.core.s> a() {
            return this.f7282a;
        }

        public final long b() {
            return this.f7283b;
        }

        @qd.l
        public final a c(@qd.l androidx.compose.animation.core.c<androidx.compose.ui.unit.v, androidx.compose.animation.core.s> cVar, long j10) {
            return new a(cVar, j10);
        }

        @qd.l
        public final androidx.compose.animation.core.c<androidx.compose.ui.unit.v, androidx.compose.animation.core.s> e() {
            return this.f7282a;
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.g(this.f7282a, aVar.f7282a) && androidx.compose.ui.unit.v.h(this.f7283b, aVar.f7283b);
        }

        public final long f() {
            return this.f7283b;
        }

        public final void g(long j10) {
            this.f7283b = j10;
        }

        public int hashCode() {
            return Long.hashCode(this.f7283b) + (this.f7282a.hashCode() * 31);
        }

        @qd.l
        public String toString() {
            return "AnimData(anim=" + this.f7282a + ", startSize=" + ((Object) androidx.compose.ui.unit.v.p(this.f7283b)) + ')';
        }

        private a(androidx.compose.animation.core.c<androidx.compose.ui.unit.v, androidx.compose.animation.core.s> cVar, long j10) {
            this.f7282a = cVar;
            this.f7283b = j10;
        }
    }

    /* JADX INFO: compiled from: AnimationModifier.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.animation.SizeAnimationModifierNode$animateTo$data$1$1", f = "AnimationModifier.kt", i = {}, l = {242}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f7284a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ a f7285b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f7286c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ k2 f7287d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(a aVar, long j10, k2 k2Var, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f7285b = aVar;
            this.f7286c = j10;
            this.f7287d = k2Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f7285b, this.f7286c, this.f7287d, continuation);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            b bVar;
            Function2<androidx.compose.ui.unit.v, androidx.compose.ui.unit.v, Unit> function2Kc;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f7284a;
            if (i10 == 0) {
                ResultKt.n(obj);
                androidx.compose.animation.core.c<androidx.compose.ui.unit.v, androidx.compose.animation.core.s> cVarE = this.f7285b.e();
                androidx.compose.ui.unit.v vVarB = androidx.compose.ui.unit.v.b(this.f7286c);
                androidx.compose.animation.core.n<androidx.compose.ui.unit.v> nVarJc = this.f7287d.jc();
                this.f7284a = 1;
                bVar = this;
                obj = androidx.compose.animation.core.c.i(cVarE, vVarB, nVarJc, null, null, bVar, 12, null);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                bVar = this;
            }
            androidx.compose.animation.core.l lVar = (androidx.compose.animation.core.l) obj;
            if (lVar.a() == androidx.compose.animation.core.i.Finished && (function2Kc = bVar.f7287d.kc()) != 0) {
                function2Kc.invoke(androidx.compose.ui.unit.v.b(bVar.f7285b.f()), lVar.b().getValue());
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((b) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: AnimationModifier.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/t2$a;", "", "d", "(Landroidx/compose/ui/layout/t2$a;)V"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nAnimationModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimationModifier.kt\nandroidx/compose/animation/SizeAnimationModifierNode$measure$2\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,281:1\n30#2:282\n80#3:283\n*S KotlinDebug\n*F\n+ 1 AnimationModifier.kt\nandroidx/compose/animation/SizeAnimationModifierNode$measure$2\n*L\n224#1:282\n224#1:283\n*E\n"})
    static final class c extends Lambda implements Function1<t2.a, Unit> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f7289c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f7290d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f7291e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.layout.h1 f7292f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.layout.t2 f7293g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(long j10, int i10, int i11, androidx.compose.ui.layout.h1 h1Var, androidx.compose.ui.layout.t2 t2Var) {
            super(1);
            this.f7289c = j10;
            this.f7290d = i10;
            this.f7291e = i11;
            this.f7292f = h1Var;
            this.f7293g = t2Var;
        }

        public final void d(t2.a aVar) {
            t2.a.T(aVar, this.f7293g, k2.this.hc().a(this.f7289c, (((long) this.f7290d) << 32) | (((long) this.f7291e) & 4294967295L), this.f7292f.getLayoutDirection()), 0.0f, 2, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(t2.a aVar) {
            d(aVar);
            return Unit.f107790a;
        }
    }

    public /* synthetic */ k2(androidx.compose.animation.core.n nVar, androidx.compose.ui.e eVar, Function2 function2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(nVar, (i10 & 2) != 0 ? androidx.compose.ui.e.f31990a.C() : eVar, (i10 & 4) != 0 ? null : function2);
    }

    private final void pc(long j10) {
        this.f7278u = j10;
        this.f7279v = true;
    }

    private final long qc(long j10) {
        return this.f7279v ? this.f7278u : j10;
    }

    @Override // androidx.compose.ui.g0.d
    public void Pb() {
        this.f7277t = s.e();
        this.f7279v = false;
    }

    @Override // androidx.compose.ui.g0.d
    public void Rb() {
        mc(null);
    }

    public final long gc(long j10) {
        a aVarIc = ic();
        if (aVarIc != null) {
            boolean z10 = (androidx.compose.ui.unit.v.h(j10, ((androidx.compose.ui.unit.v) aVarIc.e().v()).q()) || aVarIc.e().y()) ? false : true;
            if (!androidx.compose.ui.unit.v.h(j10, ((androidx.compose.ui.unit.v) aVarIc.e().s()).q()) || z10) {
                aVarIc.g(((androidx.compose.ui.unit.v) aVarIc.e().v()).q());
                kotlinx.coroutines.k.f(Bb(), null, null, new b(aVarIc, j10, this, null), 3, null);
            }
        } else {
            long j11 = 1;
            aVarIc = new a(new androidx.compose.animation.core.c(androidx.compose.ui.unit.v.b(j10), v4.O(androidx.compose.ui.unit.v.f37266b), androidx.compose.ui.unit.v.b((j11 & 4294967295L) | (j11 << 32)), null, 8, null), j10, null);
        }
        mc(aVarIc);
        return ((androidx.compose.ui.unit.v) aVarIc.e().v()).q();
    }

    @qd.l
    public final androidx.compose.ui.e hc() {
        return this.f7275r;
    }

    @Override // androidx.compose.ui.node.g0
    @qd.l
    public androidx.compose.ui.layout.g1 i(@qd.l androidx.compose.ui.layout.h1 h1Var, @qd.l androidx.compose.ui.layout.e1 e1Var, long j10) {
        androidx.compose.ui.layout.t2 t2VarZ0;
        long jF;
        if (h1Var.M7()) {
            pc(j10);
            t2VarZ0 = e1Var.Z0(j10);
        } else {
            t2VarZ0 = e1Var.Z0(qc(j10));
        }
        androidx.compose.ui.layout.t2 t2Var = t2VarZ0;
        long jW1 = (((long) t2Var.w1()) << 32) | (((long) t2Var.t1()) & 4294967295L);
        if (h1Var.M7()) {
            this.f7277t = jW1;
            jF = jW1;
        } else {
            jF = androidx.compose.ui.unit.d.f(j10, gc(s.f(this.f7277t) ? this.f7277t : jW1));
        }
        int i10 = (int) (jF >> 32);
        int i11 = (int) (jF & 4294967295L);
        return androidx.compose.ui.layout.h1.h8(h1Var, i10, i11, null, new c(jW1, i10, i11, h1Var, t2Var), 4, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @qd.m
    public final a ic() {
        return (a) this.f7280w.getValue();
    }

    @qd.l
    public final androidx.compose.animation.core.n<androidx.compose.ui.unit.v> jc() {
        return this.f7274q;
    }

    @qd.m
    public final Function2<androidx.compose.ui.unit.v, androidx.compose.ui.unit.v, Unit> kc() {
        return this.f7276s;
    }

    public final void lc(@qd.l androidx.compose.ui.e eVar) {
        this.f7275r = eVar;
    }

    public final void mc(@qd.m a aVar) {
        this.f7280w.setValue(aVar);
    }

    public final void nc(@qd.l androidx.compose.animation.core.n<androidx.compose.ui.unit.v> nVar) {
        this.f7274q = nVar;
    }

    public final void oc(@qd.m Function2<? super androidx.compose.ui.unit.v, ? super androidx.compose.ui.unit.v, Unit> function2) {
        this.f7276s = function2;
    }

    public k2(@qd.l androidx.compose.animation.core.n<androidx.compose.ui.unit.v> nVar, @qd.l androidx.compose.ui.e eVar, @qd.m Function2<? super androidx.compose.ui.unit.v, ? super androidx.compose.ui.unit.v, Unit> function2) {
        this.f7274q = nVar;
        this.f7275r = eVar;
        this.f7276s = function2;
        this.f7277t = s.e();
        this.f7278u = androidx.compose.ui.unit.d.b(0, 0, 0, 0, 15, null);
        this.f7280w = y8.g(null, null, 2, null);
    }
}