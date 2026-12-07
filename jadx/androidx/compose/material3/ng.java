package androidx.compose.material3;

import androidx.compose.foundation.interaction.c;
import androidx.compose.foundation.interaction.e;
import androidx.compose.foundation.interaction.l;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: FloatingActionButton.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.a9
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0017\u0018\u00002\u00020\u0001B)\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0003¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0001¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0019R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0019¨\u0006\u001d"}, d2 = {"Landroidx/compose/material3/ng;", "", "Landroidx/compose/ui/unit/i;", "defaultElevation", "pressedElevation", "focusedElevation", "hoveredElevation", "<init>", "(FFFFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/foundation/interaction/h;", "interactionSource", "Landroidx/compose/runtime/d9;", "e", "(Landroidx/compose/foundation/interaction/h;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;", "f", "g", "()F", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "F", "b", "c", "d", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFloatingActionButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FloatingActionButton.kt\nandroidx/compose/material3/FloatingActionButtonElevation\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,815:1\n1282#2,6:816\n1282#2,6:822\n1282#2,6:828\n*S KotlinDebug\n*F\n+ 1 FloatingActionButton.kt\nandroidx/compose/material3/FloatingActionButtonElevation\n*L\n631#1:816,6\n640#1:822,6\n649#1:828,6\n*E\n"})
public class ng {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f25169e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f25170a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f25171b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f25172c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f25173d;

    /* JADX INFO: compiled from: FloatingActionButton.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.FloatingActionButtonElevation$animateElevation$1$1", f = "FloatingActionButton.kt", i = {}, l = {641}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f25174a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ og f25175b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ng f25176c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(og ogVar, ng ngVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f25175b = ogVar;
            this.f25176c = ngVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f25175b, this.f25176c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f25174a;
            if (i10 == 0) {
                ResultKt.n(obj);
                og ogVar = this.f25175b;
                float f10 = this.f25176c.f25170a;
                float f11 = this.f25176c.f25171b;
                float f12 = this.f25176c.f25173d;
                float f13 = this.f25176c.f25172c;
                this.f25174a = 1;
                if (ogVar.f(f10, f11, f12, f13, this) == coroutineSingletons) {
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
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: FloatingActionButton.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.FloatingActionButtonElevation$animateElevation$2$1", f = "FloatingActionButton.kt", i = {}, l = {651}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f25177a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f25178b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.interaction.h f25179c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ og f25180d;

        /* JADX INFO: compiled from: FloatingActionButton.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class a<T> implements kotlinx.coroutines.flow.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ List<androidx.compose.foundation.interaction.g> f25181a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ kotlinx.coroutines.r0 f25182b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ og f25183c;

            /* JADX INFO: renamed from: androidx.compose.material3.ng$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: FloatingActionButton.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
            @DebugMetadata(c = "androidx.compose.material3.FloatingActionButtonElevation$animateElevation$2$1$1$1", f = "FloatingActionButton.kt", i = {}, l = {676}, m = "invokeSuspend", n = {}, s = {})
            static final class C0192a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f25184a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ og f25185b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ androidx.compose.foundation.interaction.g f25186c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0192a(og ogVar, androidx.compose.foundation.interaction.g gVar, Continuation<? super C0192a> continuation) {
                    super(2, continuation);
                    this.f25185b = ogVar;
                    this.f25186c = gVar;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0192a(this.f25185b, this.f25186c, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i10 = this.f25184a;
                    if (i10 == 0) {
                        ResultKt.n(obj);
                        og ogVar = this.f25185b;
                        androidx.compose.foundation.interaction.g gVar = this.f25186c;
                        this.f25184a = 1;
                        if (ogVar.b(gVar, this) == coroutineSingletons) {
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
                public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
                    return ((C0192a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
                }
            }

            a(List<androidx.compose.foundation.interaction.g> list, kotlinx.coroutines.r0 r0Var, og ogVar) {
                this.f25181a = list;
                this.f25182b = r0Var;
                this.f25183c = ogVar;
            }

            @Override // kotlinx.coroutines.flow.j
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(androidx.compose.foundation.interaction.g gVar, Continuation<? super Unit> continuation) {
                if (gVar instanceof e.a) {
                    this.f25181a.add(gVar);
                } else if (gVar instanceof e.b) {
                    this.f25181a.remove(((e.b) gVar).a());
                } else if (gVar instanceof c.a) {
                    this.f25181a.add(gVar);
                } else if (gVar instanceof c.b) {
                    this.f25181a.remove(((c.b) gVar).a());
                } else if (gVar instanceof l.b) {
                    this.f25181a.add(gVar);
                } else if (gVar instanceof l.c) {
                    this.f25181a.remove(((l.c) gVar).a());
                } else if (gVar instanceof l.a) {
                    this.f25181a.remove(((l.a) gVar).a());
                }
                kotlinx.coroutines.k.f(this.f25182b, null, null, new C0192a(this.f25183c, (androidx.compose.foundation.interaction.g) CollectionsKt.A3(this.f25181a), null), 3, null);
                return Unit.f107790a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(androidx.compose.foundation.interaction.h hVar, og ogVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f25179c = hVar;
            this.f25180d = ogVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f25179c, this.f25180d, continuation);
            bVar.f25178b = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f25177a;
            if (i10 == 0) {
                ResultKt.n(obj);
                kotlinx.coroutines.r0 r0Var = (kotlinx.coroutines.r0) this.f25178b;
                ArrayList arrayList = new ArrayList();
                kotlinx.coroutines.flow.i iVarC = this.f25179c.c();
                a aVar = new a(arrayList, r0Var, this.f25180d);
                this.f25177a = 1;
                if (iVarC.collect(aVar, this) == coroutineSingletons) {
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
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((b) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public /* synthetic */ ng(float f10, float f11, float f12, float f13, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, f11, f12, f13);
    }

    @androidx.compose.runtime.q
    private final androidx.compose.runtime.d9<androidx.compose.ui.unit.i> e(androidx.compose.foundation.interaction.h hVar, androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1845106002, i10, -1, "androidx.compose.material3.FloatingActionButtonElevation.animateElevation (FloatingActionButton.kt:628)");
        }
        int i11 = i10 & 14;
        int i12 = i11 ^ 6;
        boolean z10 = (i12 > 4 && h0Var.M(hVar)) || (i10 & 6) == 4;
        Object objR0 = h0Var.r0();
        if (z10 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            Object ogVar = new og(this.f25170a, this.f25171b, this.f25173d, this.f25172c, null);
            h0Var.h0(ogVar);
            objR0 = ogVar;
        }
        og ogVar2 = (og) objR0;
        boolean zT0 = h0Var.t0(ogVar2) | ((((i10 & org.objectweb.asm.w.Y1) ^ 48) > 32 && h0Var.M(this)) || (i10 & 48) == 32);
        Object objR02 = h0Var.r0();
        if (zT0 || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
            objR02 = new a(ogVar2, this, null);
            h0Var.h0(objR02);
        }
        androidx.compose.runtime.y1.i(this, (Function2) objR02, h0Var, (i10 >> 3) & 14);
        boolean zT02 = h0Var.t0(ogVar2) | ((i12 > 4 && h0Var.M(hVar)) || (i10 & 6) == 4);
        Object objR03 = h0Var.r0();
        if (zT02 || objR03 == androidx.compose.runtime.h0.f30440a.a()) {
            objR03 = new b(hVar, ogVar2, null);
            h0Var.h0(objR03);
        }
        androidx.compose.runtime.y1.i(hVar, (Function2) objR03, h0Var, i11);
        androidx.compose.runtime.d9<androidx.compose.ui.unit.i> d9VarC = ogVar2.c();
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return d9VarC;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ng)) {
            return false;
        }
        ng ngVar = (ng) obj;
        if (androidx.compose.ui.unit.i.l(this.f25170a, ngVar.f25170a) && androidx.compose.ui.unit.i.l(this.f25171b, ngVar.f25171b) && androidx.compose.ui.unit.i.l(this.f25172c, ngVar.f25172c)) {
            return androidx.compose.ui.unit.i.l(this.f25173d, ngVar.f25173d);
        }
        return false;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final androidx.compose.runtime.d9<androidx.compose.ui.unit.i> f(@qd.l androidx.compose.foundation.interaction.h hVar, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-424810125, i10, -1, "androidx.compose.material3.FloatingActionButtonElevation.shadowElevation (FloatingActionButton.kt:619)");
        }
        androidx.compose.runtime.d9<androidx.compose.ui.unit.i> d9VarE = e(hVar, h0Var, i10 & 126);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return d9VarE;
    }

    public final float g() {
        return this.f25170a;
    }

    public int hashCode() {
        return Float.hashCode(this.f25173d) + androidx.compose.animation.v0.a(this.f25172c, androidx.compose.animation.v0.a(this.f25171b, Float.hashCode(this.f25170a) * 31, 31), 31);
    }

    private ng(float f10, float f11, float f12, float f13) {
        this.f25170a = f10;
        this.f25171b = f11;
        this.f25172c = f12;
        this.f25173d = f13;
    }
}