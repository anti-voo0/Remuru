package androidx.compose.material3;

import androidx.compose.foundation.interaction.c;
import androidx.compose.foundation.interaction.e;
import androidx.compose.foundation.interaction.l;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: FloatingActionButton.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\u0002*\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fH\u0082@¢\u0006\u0004\b\r\u0010\u000eJ0\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0086@¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\tH\u0086@¢\u0006\u0004\b\u0012\u0010\u0013J\u0013\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0004\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0018R\u0016\u0010\u0005\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0018R\u0016\u0010\u0006\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0018R \u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u001a0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001bR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u001dR\u0018\u0010 \u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u001d¨\u0006!"}, d2 = {"Landroidx/compose/material3/og;", "", "Landroidx/compose/ui/unit/i;", "defaultElevation", "pressedElevation", "hoveredElevation", "focusedElevation", "<init>", "(FFFFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/foundation/interaction/g;", "d", "(Landroidx/compose/foundation/interaction/g;)F", "", "e", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "f", "(FFFFLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "to", "b", "(Landroidx/compose/foundation/interaction/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/runtime/d9;", "c", "()Landroidx/compose/runtime/d9;", "a", "F", "Landroidx/compose/animation/core/c;", "Landroidx/compose/animation/core/r;", "Landroidx/compose/animation/core/c;", "animatable", "Landroidx/compose/foundation/interaction/g;", "lastTargetInteraction", "g", "targetInteraction", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class og {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f25627a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f25628b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f25629c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f25630d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final androidx.compose.animation.core.c<androidx.compose.ui.unit.i, androidx.compose.animation.core.r> f25631e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.m
    private androidx.compose.foundation.interaction.g f25632f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.m
    private androidx.compose.foundation.interaction.g f25633g;

    /* JADX INFO: compiled from: FloatingActionButton.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.material3.FloatingActionButtonElevationAnimatable", f = "FloatingActionButton.kt", i = {0}, l = {753}, m = "animateElevation", n = {"to"}, s = {"L$0"})
    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f25634a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f25635b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f25637d;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f25635b = obj;
            this.f25637d |= Integer.MIN_VALUE;
            return og.this.b(null, this);
        }
    }

    /* JADX INFO: compiled from: FloatingActionButton.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.material3.FloatingActionButtonElevationAnimatable", f = "FloatingActionButton.kt", i = {}, l = {739}, m = "snapElevation", n = {}, s = {})
    static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f25638a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f25640c;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f25638a = obj;
            this.f25640c |= Integer.MIN_VALUE;
            return og.this.e(this);
        }
    }

    public /* synthetic */ og(float f10, float f11, float f12, float f13, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, f11, f12, f13);
    }

    private final float d(androidx.compose.foundation.interaction.g gVar) {
        return gVar instanceof l.b ? this.f25628b : gVar instanceof e.a ? this.f25629c : gVar instanceof c.a ? this.f25630d : this.f25627a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(Continuation<? super Unit> continuation) {
        b bVar;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i10 = bVar.f25640c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f25640c = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        }
        Object obj = bVar.f25638a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = bVar.f25640c;
        try {
            if (i11 == 0) {
                ResultKt.n(obj);
                float fD = d(this.f25633g);
                if (!androidx.compose.ui.unit.i.l(((androidx.compose.ui.unit.i) this.f25631e.s()).u(), fD)) {
                    androidx.compose.animation.core.c<androidx.compose.ui.unit.i, androidx.compose.animation.core.r> cVar = this.f25631e;
                    androidx.compose.ui.unit.i iVarD = androidx.compose.ui.unit.i.d(fD);
                    bVar.f25640c = 1;
                    if (cVar.C(iVarD, bVar) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
                return Unit.f107790a;
            }
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            return Unit.f107790a;
        } finally {
            this.f25632f = this.f25633g;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r6v0, types: [androidx.compose.foundation.interaction.g, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v1, types: [androidx.compose.foundation.interaction.g] */
    /* JADX WARN: Type inference failed for: r6v2, types: [androidx.compose.foundation.interaction.g] */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.Object, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(@qd.m androidx.compose.foundation.interaction.g gVar, @qd.l Continuation<? super Unit> continuation) {
        a aVar;
        ?? r62;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f25637d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f25637d = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        }
        Object obj = aVar.f25635b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = aVar.f25637d;
        try {
            if (i11 == 0) {
                ResultKt.n(obj);
                float fD = d(gVar);
                this.f25633g = gVar;
                r62 = gVar;
                if (!androidx.compose.ui.unit.i.l(((androidx.compose.ui.unit.i) this.f25631e.s()).u(), fD)) {
                    androidx.compose.animation.core.c<androidx.compose.ui.unit.i, androidx.compose.animation.core.r> cVar = this.f25631e;
                    androidx.compose.foundation.interaction.g gVar2 = this.f25632f;
                    aVar.f25634a = gVar;
                    aVar.f25637d = 1;
                    Object objD = androidx.compose.material3.internal.n2.d(cVar, fD, gVar2, gVar, aVar);
                    r62 = gVar;
                    if (objD == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                androidx.compose.foundation.interaction.g gVar3 = (androidx.compose.foundation.interaction.g) aVar.f25634a;
                ResultKt.n(obj);
                r62 = gVar3;
            }
            this.f25632f = r62;
            gVar = Unit.f107790a;
            return gVar;
        } catch (Throwable th) {
            this.f25632f = gVar;
            throw th;
        }
    }

    @qd.l
    public final androidx.compose.runtime.d9<androidx.compose.ui.unit.i> c() {
        return this.f25631e.j();
    }

    @qd.m
    public final Object f(float f10, float f11, float f12, float f13, @qd.l Continuation<? super Unit> continuation) {
        this.f25627a = f10;
        this.f25628b = f11;
        this.f25629c = f12;
        this.f25630d = f13;
        Object objE = e(continuation);
        return objE == CoroutineSingletons.COROUTINE_SUSPENDED ? objE : Unit.f107790a;
    }

    private og(float f10, float f11, float f12, float f13) {
        this.f25627a = f10;
        this.f25628b = f11;
        this.f25629c = f12;
        this.f25630d = f13;
        this.f25631e = new androidx.compose.animation.core.c<>(androidx.compose.ui.unit.i.d(f10), androidx.compose.animation.core.v4.L(androidx.compose.ui.unit.i.f37235b), null, null, 12, null);
    }
}