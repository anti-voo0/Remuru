package androidx.compose.foundation;

import androidx.compose.foundation.interaction.c;
import androidx.compose.foundation.interaction.e;
import androidx.compose.foundation.interaction.l;
import androidx.compose.ui.g0;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: Indication.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u00020\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Landroidx/compose/foundation/n2;", "Landroidx/compose/foundation/e4;", "<init>", "()V", "Landroidx/compose/foundation/interaction/h;", "interactionSource", "Landroidx/compose/ui/node/j;", "a", "(Landroidx/compose/foundation/interaction/h;)Landroidx/compose/ui/node/j;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class n2 implements e4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final n2 f12239a = new n2();

    /* JADX INFO: compiled from: Indication.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\u000b\u001a\u00020\u0007*\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0016\u0010\u0012\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0014\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011R\u0016\u0010\u0016\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0011¨\u0006\u0017"}, d2 = {"Landroidx/compose/foundation/n2$a;", "Landroidx/compose/ui/g0$d;", "Landroidx/compose/ui/node/t;", "Landroidx/compose/foundation/interaction/h;", "interactionSource", "<init>", "(Landroidx/compose/foundation/interaction/h;)V", "", "Pb", "()V", "Landroidx/compose/ui/graphics/drawscope/c;", "S", "(Landroidx/compose/ui/graphics/drawscope/c;)V", "p", "Landroidx/compose/foundation/interaction/h;", "", "q", "Z", "isPressed", "r", "isHovered", "s", "isFocused", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class a extends g0.d implements androidx.compose.ui.node.t {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        @qd.l
        private final androidx.compose.foundation.interaction.h f12240p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private boolean f12241q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private boolean f12242r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private boolean f12243s;

        /* JADX INFO: renamed from: androidx.compose.foundation.n2$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Indication.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.compose.foundation.DefaultDebugIndication$DefaultDebugIndicationInstance$onAttach$1", f = "Indication.kt", i = {}, l = {228}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C0088a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f12244a;

            /* JADX INFO: renamed from: androidx.compose.foundation.n2$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Indication.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            static final class C0089a<T> implements kotlinx.coroutines.flow.j {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ Ref.IntRef f12246a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ Ref.IntRef f12247b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ Ref.IntRef f12248c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                final /* synthetic */ a f12249d;

                C0089a(Ref.IntRef intRef, Ref.IntRef intRef2, Ref.IntRef intRef3, a aVar) {
                    this.f12246a = intRef;
                    this.f12247b = intRef2;
                    this.f12248c = intRef3;
                    this.f12249d = aVar;
                }

                @Override // kotlinx.coroutines.flow.j
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object emit(androidx.compose.foundation.interaction.g gVar, Continuation<? super Unit> continuation) {
                    boolean z10 = true;
                    if (gVar instanceof l.b) {
                        this.f12246a.f108334a++;
                    } else if (gVar instanceof l.c) {
                        Ref.IntRef intRef = this.f12246a;
                        intRef.f108334a--;
                    } else if (gVar instanceof l.a) {
                        Ref.IntRef intRef2 = this.f12246a;
                        intRef2.f108334a--;
                    } else if (gVar instanceof e.a) {
                        this.f12247b.f108334a++;
                    } else if (gVar instanceof e.b) {
                        Ref.IntRef intRef3 = this.f12247b;
                        intRef3.f108334a--;
                    } else if (gVar instanceof c.a) {
                        this.f12248c.f108334a++;
                    } else if (gVar instanceof c.b) {
                        Ref.IntRef intRef4 = this.f12248c;
                        intRef4.f108334a--;
                    }
                    boolean z11 = false;
                    boolean z12 = this.f12246a.f108334a > 0;
                    boolean z13 = this.f12247b.f108334a > 0;
                    boolean z14 = this.f12248c.f108334a > 0;
                    if (this.f12249d.f12241q != z12) {
                        this.f12249d.f12241q = z12;
                        z11 = true;
                    }
                    if (this.f12249d.f12242r != z13) {
                        this.f12249d.f12242r = z13;
                        z11 = true;
                    }
                    if (this.f12249d.f12243s != z14) {
                        this.f12249d.f12243s = z14;
                    } else {
                        z10 = z11;
                    }
                    if (z10) {
                        androidx.compose.ui.node.u.b(this.f12249d);
                    }
                    return Unit.f107790a;
                }
            }

            C0088a(Continuation<? super C0088a> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return a.this.new C0088a(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f12244a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    Ref.IntRef intRef = new Ref.IntRef();
                    Ref.IntRef intRef2 = new Ref.IntRef();
                    Ref.IntRef intRef3 = new Ref.IntRef();
                    kotlinx.coroutines.flow.i<androidx.compose.foundation.interaction.g> iVarC = a.this.f12240p.c();
                    C0089a c0089a = new C0089a(intRef, intRef2, intRef3, a.this);
                    this.f12244a = 1;
                    if (iVarC.collect(c0089a, this) == coroutineSingletons) {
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
                return ((C0088a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        public a(@qd.l androidx.compose.foundation.interaction.h hVar) {
            this.f12240p = hVar;
        }

        @Override // androidx.compose.ui.g0.d
        public void Pb() {
            kotlinx.coroutines.k.f(Bb(), null, null, new C0088a(null), 3, null);
        }

        @Override // androidx.compose.ui.node.t
        public void S(@qd.l androidx.compose.ui.graphics.drawscope.c cVar) {
            cVar.d6();
            if (this.f12241q) {
                androidx.compose.ui.graphics.h2.f32494b.getClass();
                androidx.compose.ui.graphics.drawscope.f.e5(cVar, androidx.compose.ui.graphics.h2.w(androidx.compose.ui.graphics.h2.f32495c, 0.3f, 0.0f, 0.0f, 0.0f, 14, null), 0L, cVar.e(), 0.0f, null, null, 0, 122, null);
            } else if (this.f12242r || this.f12243s) {
                androidx.compose.ui.graphics.h2.f32494b.getClass();
                androidx.compose.ui.graphics.drawscope.f.e5(cVar, androidx.compose.ui.graphics.h2.w(androidx.compose.ui.graphics.h2.f32495c, 0.1f, 0.0f, 0.0f, 0.0f, 14, null), 0L, cVar.e(), 0.0f, null, null, 0, 122, null);
            }
        }
    }

    private n2() {
    }

    @Override // androidx.compose.foundation.e4
    @qd.l
    public androidx.compose.ui.node.j a(@qd.l androidx.compose.foundation.interaction.h hVar) {
        return new a(hVar);
    }

    @Override // androidx.compose.foundation.e4
    public boolean equals(@qd.m Object obj) {
        return obj == this;
    }

    @Override // androidx.compose.foundation.e4
    public int hashCode() {
        return -1;
    }
}