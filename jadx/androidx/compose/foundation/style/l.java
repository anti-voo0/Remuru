package androidx.compose.foundation.style;

import androidx.compose.runtime.internal.y0;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.m2;
import kotlinx.coroutines.r0;

/* JADX INFO: compiled from: StyleAnimations.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0011\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001:\u00015B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\b\u0018\u00010\bR\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J7\u0010\u0016\u001a\u00020\f2%\u0010\u0015\u001a!\u0012\u0017\u0012\u00150\bR\u00020\u0000¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\f0\u0011H\u0082\b¢\u0006\u0004\b\u0016\u0010\u0017J\u001e\u0010\u001a\u001a\u00020\f2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\f0\u0018H\u0082\b¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001d\u0010\u001eJ9\u0010%\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u001f2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\"0!¢\u0006\u0004\b%\u0010&J-\u0010,\u001a\u00020)2\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010+\u001a\u00020\u0006¢\u0006\u0004\b,\u0010-J-\u0010/\u001a\u00020\f2\u0006\u0010.\u001a\u00020)2\u0006\u0010(\u001a\u00020'2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010+\u001a\u00020\u0006¢\u0006\u0004\b/\u00100J\r\u00101\u001a\u00020\f¢\u0006\u0004\b1\u0010\u0010J%\u00103\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010(\u001a\u00020'2\u0006\u00102\u001a\u00020\u001c¢\u0006\u0004\b3\u00104R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u0014\u0010:\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00109R\"\u0010=\u001a\u000e\u0012\n\u0012\b\u0018\u00010\bR\u00020\u00000;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010<R\u0016\u0010?\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010>R\u0016\u0010A\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010@¨\u0006B"}, d2 = {"Landroidx/compose/foundation/style/l;", "", "Landroidx/compose/foundation/style/z;", "node", "<init>", "(Landroidx/compose/foundation/style/z;)V", "", "key", "Landroidx/compose/foundation/style/l$a;", "e", "(I)Landroidx/compose/foundation/style/l$a;", "requiredCapacity", "", "d", "(I)V", "c", "()V", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "value", "action", "f", "(Lkotlin/jvm/functions/Function1;)V", "Lkotlin/Function0;", "block", "l", "(Lkotlin/jvm/functions/Function0;)V", "", "h", "()Z", "Landroidx/compose/foundation/style/k;", "style", "Landroidx/compose/animation/core/n;", "", "toSpec", "fromSpec", "k", "(ILandroidx/compose/foundation/style/k;Landroidx/compose/animation/core/n;Landroidx/compose/animation/core/n;)V", "Landroidx/compose/ui/unit/e;", "density", "Landroidx/compose/foundation/style/h;", "staticStyle", "forChanges", "m", "(Landroidx/compose/ui/unit/e;Landroidx/compose/foundation/style/h;Landroidx/compose/foundation/style/z;I)Landroidx/compose/foundation/style/h;", "target", "b", "(Landroidx/compose/foundation/style/h;Landroidx/compose/ui/unit/e;Landroidx/compose/foundation/style/z;I)V", "j", "triggerAnimations", "i", "(Landroidx/compose/foundation/style/z;Landroidx/compose/ui/unit/e;Z)I", "a", "Landroidx/compose/foundation/style/z;", "g", "()Landroidx/compose/foundation/style/z;", "Landroidx/compose/foundation/style/h;", "currentStyle", "", "[Landroidx/compose/foundation/style/l$a;", "values", "I", "size", "Z", "inGuard", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nStyleAnimations.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StyleAnimations.kt\nandroidx/compose/foundation/style/StyleAnimations\n*L\n1#1,341:1\n321#1,7:342\n321#1,7:349\n321#1,7:356\n332#1,8:363\n*S KotlinDebug\n*F\n+ 1 StyleAnimations.kt\nandroidx/compose/foundation/style/StyleAnimations\n*L\n216#1:342,7\n240#1:349,7\n265#1:356,7\n312#1:363,8\n*E\n"})
public final class l {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f12960f = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final z f12961a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final h f12962b = new h();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private a[] f12963c = new a[2];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f12964d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f12965e;

    /* JADX INFO: compiled from: StyleAnimations.kt */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0012\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0013\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR(\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R(\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u001d\u001a\u0004\b\"\u0010\u001f\"\u0004\b#\u0010!R#\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020%0$8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b\u001c\u0010(R\u0017\u0010.\u001a\u00020*8\u0006¢\u0006\f\n\u0004\b\u0015\u0010+\u001a\u0004\b,\u0010-R\"\u00102\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u0010\u0014\u001a\u0004\b/\u0010\u0016\"\u0004\b0\u00101R$\u00108\u001a\u0004\u0018\u0001038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u00104\u001a\u0004\b&\u00105\"\u0004\b6\u00107¨\u00069"}, d2 = {"Landroidx/compose/foundation/style/l$a;", "", "", "key", "Landroidx/compose/foundation/style/k;", "style", "Landroidx/compose/animation/core/n;", "", "toSpec", "fromSpec", "<init>", "(Landroidx/compose/foundation/style/l;ILandroidx/compose/foundation/style/k;Landroidx/compose/animation/core/n;Landroidx/compose/animation/core/n;)V", "Lkotlinx/coroutines/r0;", "coroutineScope", "", "a", "(Lkotlinx/coroutines/r0;)V", "p", "b", "q", "I", "f", "()I", "Landroidx/compose/foundation/style/k;", "h", "()Landroidx/compose/foundation/style/k;", "n", "(Landroidx/compose/foundation/style/k;)V", "c", "Landroidx/compose/animation/core/n;", "j", "()Landroidx/compose/animation/core/n;", "o", "(Landroidx/compose/animation/core/n;)V", "d", "k", "Landroidx/compose/animation/core/c;", "Landroidx/compose/animation/core/r;", "e", "Landroidx/compose/animation/core/c;", "()Landroidx/compose/animation/core/c;", "anim", "Landroidx/compose/foundation/style/h;", "Landroidx/compose/foundation/style/h;", "i", "()Landroidx/compose/foundation/style/h;", "styleScope", "g", "m", "(I)V", "state", "Lkotlinx/coroutines/m2;", "Lkotlinx/coroutines/m2;", "()Lkotlinx/coroutines/m2;", "l", "(Lkotlinx/coroutines/m2;)V", "job", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f12966a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private k f12967b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        private androidx.compose.animation.core.n<Float> f12968c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        private androidx.compose.animation.core.n<Float> f12969d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        private final androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> f12970e = androidx.compose.animation.core.d.b(0.0f, 0.0f, 2, null);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @qd.l
        private final h f12971f = new h();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f12972g = 3;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @qd.m
        private m2 f12973h;

        /* JADX INFO: renamed from: androidx.compose.foundation.style.l$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: StyleAnimations.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.compose.foundation.style.StyleAnimations$Entry$animateIn$1", f = "StyleAnimations.kt", i = {}, l = {org.objectweb.asm.w.f117759y1}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C0095a extends SuspendLambda implements Function2<r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f12975a;

            C0095a(Continuation<? super C0095a> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return a.this.new C0095a(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f12975a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> cVarC = a.this.c();
                    Float f10 = new Float(1.0f);
                    androidx.compose.animation.core.n<Float> nVarJ = a.this.j();
                    this.f12975a = 1;
                    if (androidx.compose.animation.core.c.i(cVarC, f10, nVarJ, null, null, this, 12, null) == coroutineSingletons) {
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
                return ((C0095a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX INFO: compiled from: StyleAnimations.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.compose.foundation.style.StyleAnimations$Entry$animateOut$1", f = "StyleAnimations.kt", i = {}, l = {org.objectweb.asm.w.L1}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class b extends SuspendLambda implements Function2<r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f12977a;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ l f12979c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(l lVar, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f12979c = lVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return a.this.new b(this.f12979c, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                b bVar;
                Throwable th;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f12977a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    try {
                        androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> cVarC = a.this.c();
                        Float f10 = new Float(0.0f);
                        androidx.compose.animation.core.n<Float> nVarD = a.this.d();
                        this.f12977a = 1;
                        bVar = this;
                        try {
                            obj = androidx.compose.animation.core.c.i(cVarC, f10, nVarD, null, null, bVar, 12, null);
                            if (obj == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            th = th;
                            bVar.f12979c.c();
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        bVar = this;
                        th = th;
                        bVar.f12979c.c();
                        throw th;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    try {
                        ResultKt.n(obj);
                        bVar = this;
                    } catch (Throwable th4) {
                        th = th4;
                        bVar = this;
                        bVar.f12979c.c();
                        throw th;
                    }
                }
                bVar.f12979c.c();
                return Unit.f107790a;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(r0 r0Var, Continuation<? super Unit> continuation) {
                return ((b) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX INFO: compiled from: StyleAnimations.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.compose.foundation.style.StyleAnimations$Entry$snapIn$1", f = "StyleAnimations.kt", i = {}, l = {org.objectweb.asm.w.D1}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class c extends SuspendLambda implements Function2<r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f12980a;

            c(Continuation<? super c> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return a.this.new c(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f12980a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> cVarC = a.this.c();
                    Float f10 = new Float(1.0f);
                    this.f12980a = 1;
                    if (cVarC.C(f10, this) == coroutineSingletons) {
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
                return ((c) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX INFO: compiled from: StyleAnimations.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.compose.foundation.style.StyleAnimations$Entry$snapOut$1", f = "StyleAnimations.kt", i = {}, l = {org.objectweb.asm.w.Z1}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class d extends SuspendLambda implements Function2<r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f12982a;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ l f12984c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            d(l lVar, Continuation<? super d> continuation) {
                super(2, continuation);
                this.f12984c = lVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return a.this.new d(this.f12984c, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f12982a;
                try {
                    if (i10 == 0) {
                        ResultKt.n(obj);
                        androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> cVarC = a.this.c();
                        Float f10 = new Float(0.0f);
                        this.f12982a = 1;
                        if (cVarC.C(f10, this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.n(obj);
                    }
                    this.f12984c.c();
                    return Unit.f107790a;
                } catch (Throwable th) {
                    this.f12984c.c();
                    throw th;
                }
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(r0 r0Var, Continuation<? super Unit> continuation) {
                return ((d) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        public a(int i10, @qd.l k kVar, @qd.l androidx.compose.animation.core.n<Float> nVar, @qd.l androidx.compose.animation.core.n<Float> nVar2) {
            this.f12966a = i10;
            this.f12967b = kVar;
            this.f12968c = nVar;
            this.f12969d = nVar2;
        }

        public final void a(@qd.l r0 r0Var) {
            m2 m2Var = this.f12973h;
            if (m2Var != null) {
                m2.a.b(m2Var, null, 1, null);
            }
            this.f12973h = kotlinx.coroutines.k.f(r0Var, null, null, new C0095a(null), 3, null);
        }

        public final void b(@qd.l r0 r0Var) {
            m2 m2Var = this.f12973h;
            if (m2Var != null) {
                m2.a.b(m2Var, null, 1, null);
            }
            this.f12973h = kotlinx.coroutines.k.f(r0Var, null, null, new b(l.this, null), 3, null);
        }

        @qd.l
        public final androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> c() {
            return this.f12970e;
        }

        @qd.l
        public final androidx.compose.animation.core.n<Float> d() {
            return this.f12969d;
        }

        @qd.m
        public final m2 e() {
            return this.f12973h;
        }

        public final int f() {
            return this.f12966a;
        }

        public final int g() {
            return this.f12972g;
        }

        @qd.l
        public final k h() {
            return this.f12967b;
        }

        @qd.l
        public final h i() {
            return this.f12971f;
        }

        @qd.l
        public final androidx.compose.animation.core.n<Float> j() {
            return this.f12968c;
        }

        public final void k(@qd.l androidx.compose.animation.core.n<Float> nVar) {
            this.f12969d = nVar;
        }

        public final void l(@qd.m m2 m2Var) {
            this.f12973h = m2Var;
        }

        public final void m(int i10) {
            this.f12972g = i10;
        }

        public final void n(@qd.l k kVar) {
            this.f12967b = kVar;
        }

        public final void o(@qd.l androidx.compose.animation.core.n<Float> nVar) {
            this.f12968c = nVar;
        }

        public final void p(@qd.l r0 r0Var) {
            m2 m2Var = this.f12973h;
            if (m2Var != null) {
                m2.a.b(m2Var, null, 1, null);
            }
            this.f12973h = kotlinx.coroutines.k.f(r0Var, null, null, new c(null), 3, null);
        }

        public final void q(@qd.l r0 r0Var) {
            m2 m2Var = this.f12973h;
            if (m2Var != null) {
                m2.a.b(m2Var, null, 1, null);
            }
            this.f12973h = kotlinx.coroutines.k.f(r0Var, null, null, new d(l.this, null), 3, null);
        }
    }

    public l(@qd.l z zVar) {
        this.f12961a = zVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c() {
        a aVar;
        a[] aVarArr = this.f12963c;
        int i10 = this.f12964d;
        int i11 = 0;
        for (int i12 = 0; i12 < i10 && (aVar = aVarArr[i12]) != null; i12++) {
            if (aVar.g() != 4 || aVar.c().y()) {
                if (i11 != i12) {
                    aVarArr[i11] = aVar;
                    aVarArr[i12] = null;
                }
                i11++;
            } else {
                aVarArr[i12] = null;
            }
        }
        this.f12964d = i11;
        if (i10 == i11 || this.f12965e) {
            return;
        }
        this.f12965e = true;
        try {
            z.ed(this.f12961a, false, 1, null);
        } finally {
            this.f12965e = false;
        }
    }

    private final void d(int i10) {
        a[] aVarArr = this.f12963c;
        int length = aVarArr.length;
        if (i10 > length) {
            Object[] objArrCopyOf = Arrays.copyOf(aVarArr, Math.max(length * 2, 2));
            Intrinsics.o(objArrCopyOf, "copyOf(...)");
            this.f12963c = (a[]) objArrCopyOf;
        }
    }

    private final a e(int i10) {
        a[] aVarArr = this.f12963c;
        int i11 = this.f12964d;
        for (int i12 = 0; i12 < i11; i12++) {
            a aVar = aVarArr[i12];
            if (aVar != null && aVar.f() == i10) {
                return aVar;
            }
        }
        return null;
    }

    private final void f(Function1<? super a, Unit> function1) {
        a[] aVarArr = this.f12963c;
        int i10 = this.f12964d;
        for (int i11 = 0; i11 < i10; i11++) {
            a aVar = aVarArr[i11];
            if (aVar != null) {
                function1.invoke(aVar);
            }
        }
    }

    private final void l(Function0<Unit> function0) {
        if (this.f12965e) {
            return;
        }
        this.f12965e = true;
        try {
            function0.invoke();
        } finally {
            this.f12965e = false;
        }
    }

    public final void b(@qd.l h hVar, @qd.l androidx.compose.ui.unit.e eVar, @qd.l z zVar, int i10) {
        a[] aVarArr = this.f12963c;
        int i11 = this.f12964d;
        for (int i12 = 0; i12 < i11; i12++) {
            a aVar = aVarArr[i12];
            if (aVar != null) {
                hVar.S(aVar.i());
                aVar.i().C3(aVar.h(), zVar, eVar, true);
                if ((hVar.Y(aVar.i(), i10) & i10) != 0) {
                    j.n(hVar, aVar.i(), ((Number) aVar.c().v()).floatValue(), i10, hVar);
                }
            }
        }
    }

    @qd.l
    public final z g() {
        return this.f12961a;
    }

    public final boolean h() {
        return this.f12964d > 0;
    }

    public final int i(@qd.l z zVar, @qd.l androidx.compose.ui.unit.e eVar, boolean z10) {
        a[] aVarArr = this.f12963c;
        int i10 = this.f12964d;
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            a aVar = aVarArr[i12];
            if (aVar != null) {
                if (aVar.g() == 3) {
                    aVar.i().C3(aVar.h(), zVar, eVar, true);
                    i11 |= aVar.i().f12902d;
                    if (z10) {
                        aVar.a(zVar.z().Bb());
                    } else {
                        aVar.p(zVar.z().Bb());
                    }
                } else if (aVar.g() == 1) {
                    aVar.m(4);
                    aVar.i().w();
                    aVar.i().C3(aVar.h(), zVar, eVar, true);
                    i11 |= aVar.i().f12902d;
                    if (z10) {
                        aVar.b(zVar.z().Bb());
                    } else {
                        aVar.q(zVar.z().Bb());
                    }
                }
            }
        }
        return i11;
    }

    public final void j() {
        a[] aVarArr = this.f12963c;
        int i10 = this.f12964d;
        for (int i11 = 0; i11 < i10; i11++) {
            a aVar = aVarArr[i11];
            if (aVar != null) {
                int iG = aVar.g();
                int iG2 = 1;
                if (iG != 2 && iG != 3) {
                    iG2 = aVar.g();
                }
                aVar.m(iG2);
            }
        }
    }

    public final void k(int i10, @qd.l k kVar, @qd.l androidx.compose.animation.core.n<Float> nVar, @qd.l androidx.compose.animation.core.n<Float> nVar2) {
        a aVarE = e(i10);
        if (aVarE == null) {
            d(this.f12964d + 1);
            this.f12963c[this.f12964d] = new a(i10, kVar, nVar, nVar2);
            this.f12964d++;
            return;
        }
        aVarE.n(kVar);
        int iG = aVarE.g();
        if (iG == 1) {
            aVarE.m(2);
        } else {
            if (iG != 4) {
                return;
            }
            aVarE.m(3);
        }
    }

    @qd.l
    public final h m(@qd.l androidx.compose.ui.unit.e eVar, @qd.l h hVar, @qd.l z zVar, int i10) {
        h hVar2 = this.f12962b;
        hVar.S(hVar2);
        b(hVar2, eVar, zVar, i10);
        return hVar2;
    }
}