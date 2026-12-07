package androidx.compose.material;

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
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0017¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0016R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0016R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0016¨\u0006\u001a"}, d2 = {"Landroidx/compose/material/j7;", "Landroidx/compose/material/jb;", "Landroidx/compose/ui/unit/i;", "defaultElevation", "pressedElevation", "hoveredElevation", "focusedElevation", "<init>", "(FFFFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/foundation/interaction/h;", "interactionSource", "Landroidx/compose/runtime/d9;", "a", "(Landroidx/compose/foundation/interaction/h;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "F", "b", "c", "d", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFloatingActionButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FloatingActionButton.kt\nandroidx/compose/material/DefaultFloatingActionButtonElevation\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,398:1\n1047#2,6:399\n1047#2,6:405\n1047#2,6:411\n*S KotlinDebug\n*F\n+ 1 FloatingActionButton.kt\nandroidx/compose/material/DefaultFloatingActionButtonElevation\n*L\n262#1:399,6\n271#1:405,6\n280#1:411,6\n*E\n"})
final class j7 implements jb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f17782a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f17783b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f17784c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f17785d;

    /* JADX INFO: compiled from: FloatingActionButton.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.material.DefaultFloatingActionButtonElevation$elevation$1$1", f = "FloatingActionButton.kt", i = {}, l = {272}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f17786a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ kb f17787b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ j7 f17788c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(kb kbVar, j7 j7Var, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f17787b = kbVar;
            this.f17788c = j7Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f17787b, this.f17788c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f17786a;
            if (i10 == 0) {
                ResultKt.n(obj);
                kb kbVar = this.f17787b;
                float f10 = this.f17788c.f17782a;
                float f11 = this.f17788c.f17783b;
                float f12 = this.f17788c.f17784c;
                float f13 = this.f17788c.f17785d;
                this.f17786a = 1;
                if (kbVar.f(f10, f11, f12, f13, this) == coroutineSingletons) {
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
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.material.DefaultFloatingActionButtonElevation$elevation$2$1", f = "FloatingActionButton.kt", i = {}, l = {282}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f17789a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f17790b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.interaction.h f17791c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ kb f17792d;

        /* JADX INFO: compiled from: FloatingActionButton.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class a<T> implements kotlinx.coroutines.flow.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ List<androidx.compose.foundation.interaction.g> f17793a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ kotlinx.coroutines.r0 f17794b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ kb f17795c;

            /* JADX INFO: renamed from: androidx.compose.material.j7$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: FloatingActionButton.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
            @DebugMetadata(c = "androidx.compose.material.DefaultFloatingActionButtonElevation$elevation$2$1$1$1", f = "FloatingActionButton.kt", i = {}, l = {307}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class C0138a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f17796a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ kb f17797b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ androidx.compose.foundation.interaction.g f17798c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0138a(kb kbVar, androidx.compose.foundation.interaction.g gVar, Continuation<? super C0138a> continuation) {
                    super(2, continuation);
                    this.f17797b = kbVar;
                    this.f17798c = gVar;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0138a(this.f17797b, this.f17798c, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i10 = this.f17796a;
                    if (i10 == 0) {
                        ResultKt.n(obj);
                        kb kbVar = this.f17797b;
                        androidx.compose.foundation.interaction.g gVar = this.f17798c;
                        this.f17796a = 1;
                        if (kbVar.b(gVar, this) == coroutineSingletons) {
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
                    return ((C0138a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
                }
            }

            a(List<androidx.compose.foundation.interaction.g> list, kotlinx.coroutines.r0 r0Var, kb kbVar) {
                this.f17793a = list;
                this.f17794b = r0Var;
                this.f17795c = kbVar;
            }

            @Override // kotlinx.coroutines.flow.j
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(androidx.compose.foundation.interaction.g gVar, Continuation<? super Unit> continuation) {
                if (gVar instanceof e.a) {
                    this.f17793a.add(gVar);
                } else if (gVar instanceof e.b) {
                    this.f17793a.remove(((e.b) gVar).a());
                } else if (gVar instanceof c.a) {
                    this.f17793a.add(gVar);
                } else if (gVar instanceof c.b) {
                    this.f17793a.remove(((c.b) gVar).a());
                } else if (gVar instanceof l.b) {
                    this.f17793a.add(gVar);
                } else if (gVar instanceof l.c) {
                    this.f17793a.remove(((l.c) gVar).a());
                } else if (gVar instanceof l.a) {
                    this.f17793a.remove(((l.a) gVar).a());
                }
                kotlinx.coroutines.k.f(this.f17794b, null, null, new C0138a(this.f17795c, (androidx.compose.foundation.interaction.g) CollectionsKt.A3(this.f17793a), null), 3, null);
                return Unit.f107790a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(androidx.compose.foundation.interaction.h hVar, kb kbVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f17791c = hVar;
            this.f17792d = kbVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f17791c, this.f17792d, continuation);
            bVar.f17790b = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f17789a;
            if (i10 == 0) {
                ResultKt.n(obj);
                kotlinx.coroutines.r0 r0Var = (kotlinx.coroutines.r0) this.f17790b;
                ArrayList arrayList = new ArrayList();
                kotlinx.coroutines.flow.i iVarC = this.f17791c.c();
                a aVar = new a(arrayList, r0Var, this.f17792d);
                this.f17789a = 1;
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

    public /* synthetic */ j7(float f10, float f11, float f12, float f13, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, f11, f12, f13);
    }

    @Override // androidx.compose.material.jb
    @androidx.compose.runtime.internal.k0(endOffset = 13346, key = -478475335, startOffset = 11221)
    @qd.l
    @androidx.compose.runtime.q
    public androidx.compose.runtime.d9<androidx.compose.ui.unit.i> a(@qd.l androidx.compose.foundation.interaction.h hVar, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        h0Var.N(-478475335);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-478475335, i10, -1, "androidx.compose.material.DefaultFloatingActionButtonElevation.elevation (FloatingActionButton.kt:259)");
        }
        int i11 = i10 & 14;
        int i12 = i11 ^ 6;
        boolean z10 = (i12 > 4 && h0Var.M(hVar)) || (i10 & 6) == 4;
        Object objR0 = h0Var.r0();
        if (z10 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            Object kbVar = new kb(this.f17782a, this.f17783b, this.f17784c, this.f17785d, null);
            h0Var.h0(kbVar);
            objR0 = kbVar;
        }
        kb kbVar2 = (kb) objR0;
        boolean zT0 = h0Var.t0(kbVar2) | ((((i10 & org.objectweb.asm.w.Y1) ^ 48) > 32 && h0Var.M(this)) || (i10 & 48) == 32);
        Object objR02 = h0Var.r0();
        if (zT0 || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
            objR02 = new a(kbVar2, this, null);
            h0Var.h0(objR02);
        }
        androidx.compose.runtime.y1.i(this, (Function2) objR02, h0Var, (i10 >> 3) & 14);
        boolean zT02 = h0Var.t0(kbVar2) | ((i12 > 4 && h0Var.M(hVar)) || (i10 & 6) == 4);
        Object objR03 = h0Var.r0();
        if (zT02 || objR03 == androidx.compose.runtime.h0.f30440a.a()) {
            objR03 = new b(hVar, kbVar2, null);
            h0Var.h0(objR03);
        }
        androidx.compose.runtime.y1.i(hVar, (Function2) objR03, h0Var, i11);
        androidx.compose.runtime.d9<androidx.compose.ui.unit.i> d9VarC = kbVar2.c();
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var.J();
        return d9VarC;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j7)) {
            return false;
        }
        j7 j7Var = (j7) obj;
        if (androidx.compose.ui.unit.i.l(this.f17782a, j7Var.f17782a) && androidx.compose.ui.unit.i.l(this.f17783b, j7Var.f17783b) && androidx.compose.ui.unit.i.l(this.f17784c, j7Var.f17784c)) {
            return androidx.compose.ui.unit.i.l(this.f17785d, j7Var.f17785d);
        }
        return false;
    }

    public int hashCode() {
        return Float.hashCode(this.f17785d) + androidx.compose.animation.v0.a(this.f17784c, androidx.compose.animation.v0.a(this.f17783b, Float.hashCode(this.f17782a) * 31, 31), 31);
    }

    private j7(float f10, float f11, float f12, float f13) {
        this.f17782a = f10;
        this.f17783b = f11;
        this.f17784c = f12;
        this.f17785d = f13;
    }
}