package androidx.compose.foundation.gestures;

import androidx.compose.foundation.gestures.r5;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Transformable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B3\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J9\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u0011\u0010\rJ'\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001a\u0010\u0010R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\"\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010\n\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010\u000b\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010 R \u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u001eR\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020%0$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010,\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u00100\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0018\u00103\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102¨\u00064"}, d2 = {"Landroidx/compose/foundation/gestures/a6;", "Landroidx/compose/ui/node/m;", "Landroidx/compose/ui/node/f2;", "Landroidx/compose/ui/node/h;", "Landroidx/compose/foundation/gestures/b6;", "state", "Lkotlin/Function1;", "Lo0/g;", "", "canPan", "lockRotationOnZoomPan", "enabled", "<init>", "(Landroidx/compose/foundation/gestures/b6;Lkotlin/jvm/functions/Function1;ZZ)V", "", "Pb", "()V", "xc", "Landroidx/compose/ui/input/pointer/s;", "pointerEvent", "Landroidx/compose/ui/input/pointer/u;", "pass", "Landroidx/compose/ui/unit/v;", "bounds", "f7", "(Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;J)V", "s4", "s", "Landroidx/compose/foundation/gestures/b6;", "t", "Lkotlin/jvm/functions/Function1;", "u", "Z", "v", "w", "updatedCanPan", "Lkotlinx/coroutines/channels/p;", "Landroidx/compose/foundation/gestures/r5;", "x", "Lkotlinx/coroutines/channels/p;", "channel", "Landroidx/compose/foundation/gestures/y3;", "y", "Landroidx/compose/foundation/gestures/y3;", "scrollConfig", "Landroidx/compose/ui/input/pointer/c1;", "z", "Landroidx/compose/ui/input/pointer/c1;", "pointerInputNode", "A", "Landroidx/compose/ui/node/f2;", "pointerInputModifierMouse", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTransformable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transformable.kt\nandroidx/compose/foundation/gestures/TransformableNode\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,539:1\n103#2:540\n35#2,5:541\n104#2:546\n*S KotlinDebug\n*F\n+ 1 Transformable.kt\nandroidx/compose/foundation/gestures/TransformableNode\n*L\n241#1:540\n241#1:541,5\n241#1:546\n*E\n"})
final class a6 extends androidx.compose.ui.node.m implements androidx.compose.ui.node.f2, androidx.compose.ui.node.h {

    @qd.m
    private androidx.compose.ui.node.f2 A;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.l
    private b6 f8318s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.l
    private Function1<? super o0.g, Boolean> f8319t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f8320u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f8321v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @qd.l
    private final Function1<o0.g, Boolean> f8322w = new Function1() { // from class: androidx.compose.foundation.gestures.z5
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return Boolean.valueOf(a6.yc(this.f9541a, (o0.g) obj));
        }
    };

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.channels.p<r5> f8323x = kotlinx.coroutines.channels.s.d(Integer.MAX_VALUE, null, null, 6, null);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @qd.m
    private y3 f8324y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.input.pointer.c1 f8325z;

    /* JADX INFO: compiled from: Transformable.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class a implements PointerInputEventHandler {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ y3 f8327b;

        a(y3 y3Var) {
            this.f8327b = y3Var;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(androidx.compose.ui.input.pointer.n0 n0Var, Continuation<? super Unit> continuation) {
            Object objJ = y5.j(n0Var, a6.this.f8323x, this.f8327b, continuation);
            return objJ == CoroutineSingletons.COROUTINE_SUSPENDED ? objJ : Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: Transformable.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class b implements PointerInputEventHandler {

        /* JADX INFO: compiled from: Transformable.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.compose.foundation.gestures.TransformableNode$pointerInputNode$1$1", f = "Transformable.kt", i = {}, l = {199}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f8329a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private /* synthetic */ Object f8330b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ androidx.compose.ui.input.pointer.n0 f8331c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ a6 f8332d;

            /* JADX INFO: renamed from: androidx.compose.foundation.gestures.a6$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Transformable.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
            @DebugMetadata(c = "androidx.compose.foundation.gestures.TransformableNode$pointerInputNode$1$1$1", f = "Transformable.kt", i = {0, 0, 1}, l = {org.objectweb.asm.w.f117696l3, org.objectweb.asm.w.f117711o3}, m = "invokeSuspend", n = {"$this$launch", "event", "$this$launch"}, s = {"L$0", "L$1", "L$0"}, v = 1)
            static final class C0057a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                Object f8333a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                Object f8334b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                int f8335c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                private /* synthetic */ Object f8336d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                final /* synthetic */ a6 f8337e;

                /* JADX INFO: renamed from: androidx.compose.foundation.gestures.a6$b$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: Transformable.kt */
                @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/u5;", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/u5;)V"}, k = 3, mv = {2, 1, 0})
                @DebugMetadata(c = "androidx.compose.foundation.gestures.TransformableNode$pointerInputNode$1$1$1$1", f = "Transformable.kt", i = {0}, l = {org.objectweb.asm.w.f117761y3}, m = "invokeSuspend", n = {"$this$transform"}, s = {"L$0"}, v = 1)
                static final class C0058a extends SuspendLambda implements Function2<u5, Continuation<? super Unit>, Object> {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    Object f8338a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    int f8339b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    private /* synthetic */ Object f8340c;

                    /* JADX INFO: renamed from: d, reason: collision with root package name */
                    final /* synthetic */ Ref.ObjectRef<r5> f8341d;

                    /* JADX INFO: renamed from: e, reason: collision with root package name */
                    final /* synthetic */ a6 f8342e;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    C0058a(Ref.ObjectRef<r5> objectRef, a6 a6Var, Continuation<? super C0058a> continuation) {
                        super(2, continuation);
                        this.f8341d = objectRef;
                        this.f8342e = a6Var;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        C0058a c0058a = new C0058a(this.f8341d, this.f8342e, continuation);
                        c0058a.f8340c = obj;
                        return c0058a;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:11:0x002d  */
                    /* JADX WARN: Removed duplicated region for block: B:21:0x0062  */
                    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x005c -> B:20:0x005f). Please report as a decompilation issue!!! */
                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final Object invokeSuspend(Object obj) {
                        u5 u5Var;
                        r5 r5Var;
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                        int i10 = this.f8339b;
                        if (i10 == 0) {
                            ResultKt.n(obj);
                            u5Var = (u5) this.f8340c;
                            r5Var = this.f8341d.f108336a;
                            if (r5Var instanceof r5.c) {
                            }
                        } else {
                            if (i10 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            Ref.ObjectRef<r5> objectRef = (Ref.ObjectRef) this.f8338a;
                            u5Var = (u5) this.f8340c;
                            ResultKt.n(obj);
                            T t10 = obj;
                            objectRef.f108336a = t10;
                            r5Var = this.f8341d.f108336a;
                            if (r5Var instanceof r5.c) {
                                return Unit.f107790a;
                            }
                            r5.a aVar = r5Var instanceof r5.a ? (r5.a) r5Var : null;
                            if (aVar != null) {
                                u5Var.b(aVar.a(), aVar.d(), aVar.b(), aVar.c());
                            }
                            objectRef = this.f8341d;
                            kotlinx.coroutines.channels.p pVar = this.f8342e.f8323x;
                            this.f8340c = u5Var;
                            this.f8338a = objectRef;
                            this.f8339b = 1;
                            Object objX = pVar.X(this);
                            t10 = objX;
                            if (objX == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            objectRef.f108336a = t10;
                            r5Var = this.f8341d.f108336a;
                            if (r5Var instanceof r5.c) {
                            }
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
                    public final Object invoke(u5 u5Var, Continuation<? super Unit> continuation) {
                        return ((C0058a) create(u5Var, continuation)).invokeSuspend(Unit.f107790a);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0057a(a6 a6Var, Continuation<? super C0057a> continuation) {
                    super(2, continuation);
                    this.f8337e = a6Var;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C0057a c0057a = new C0057a(this.f8337e, continuation);
                    c0057a.f8336d = obj;
                    return c0057a;
                }

                /* JADX WARN: Code restructure failed: missing block: B:22:0x007b, code lost:
                
                    if (r10.c(r1, r6, r9) == r0) goto L23;
                 */
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:15:0x003a  */
                /* JADX WARN: Removed duplicated region for block: B:25:0x0080  */
                /* JADX WARN: Removed duplicated region for block: B:29:0x005f A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x007e -> B:13:0x0034). Please report as a decompilation issue!!! */
                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object invokeSuspend(Object obj) {
                    kotlinx.coroutines.r0 r0Var;
                    T t10;
                    kotlinx.coroutines.r0 r0Var2;
                    Ref.ObjectRef objectRef;
                    Ref.ObjectRef objectRef2;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i10 = this.f8335c;
                    if (i10 == 0) {
                        ResultKt.n(obj);
                        r0Var = (kotlinx.coroutines.r0) this.f8336d;
                    } else if (i10 == 1) {
                        objectRef2 = (Ref.ObjectRef) this.f8334b;
                        objectRef = (Ref.ObjectRef) this.f8333a;
                        r0Var2 = (kotlinx.coroutines.r0) this.f8336d;
                        ResultKt.n(obj);
                        t10 = obj;
                        objectRef2.f108336a = t10;
                        if (objectRef.f108336a instanceof r5.b) {
                            b6 b6Var = this.f8337e.f8318s;
                            androidx.compose.foundation.z4 z4Var = androidx.compose.foundation.z4.UserInput;
                            C0058a c0058a = new C0058a(objectRef, this.f8337e, null);
                            this.f8336d = r0Var2;
                            this.f8333a = null;
                            this.f8334b = null;
                            this.f8335c = 2;
                        }
                        r0Var = r0Var2;
                    } else {
                        if (i10 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        kotlinx.coroutines.r0 r0Var3 = (kotlinx.coroutines.r0) this.f8336d;
                        try {
                            ResultKt.n(obj);
                        } catch (CancellationException unused) {
                        }
                        r0Var = r0Var3;
                    }
                    if (!kotlinx.coroutines.s0.k(r0Var)) {
                        objectRef2 = new Ref.ObjectRef();
                        kotlinx.coroutines.channels.p pVar = this.f8337e.f8323x;
                        this.f8336d = r0Var;
                        this.f8333a = objectRef2;
                        this.f8334b = objectRef2;
                        this.f8335c = 1;
                        Object objX = pVar.X(this);
                        if (objX != coroutineSingletons) {
                            r0Var2 = r0Var;
                            t10 = objX;
                            objectRef = objectRef2;
                            objectRef2.f108336a = t10;
                            if (objectRef.f108336a instanceof r5.b) {
                            }
                            r0Var = r0Var2;
                            if (!kotlinx.coroutines.s0.k(r0Var)) {
                                return Unit.f107790a;
                            }
                        }
                        return coroutineSingletons;
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
                public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
                    return ((C0057a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
                }
            }

            /* JADX INFO: renamed from: androidx.compose.foundation.gestures.a6$b$a$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Transformable.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/c;", "", "<anonymous>", "(Landroidx/compose/ui/input/pointer/c;)V"}, k = 3, mv = {2, 1, 0})
            @DebugMetadata(c = "androidx.compose.foundation.gestures.TransformableNode$pointerInputNode$1$1$2", f = "Transformable.kt", i = {}, l = {201}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class C0059b extends RestrictedSuspendLambda implements Function2<androidx.compose.ui.input.pointer.c, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                int f8343b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                private /* synthetic */ Object f8344c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                final /* synthetic */ a6 f8345d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                final /* synthetic */ kotlinx.coroutines.r0 f8346e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0059b(a6 a6Var, kotlinx.coroutines.r0 r0Var, Continuation<? super C0059b> continuation) {
                    super(2, continuation);
                    this.f8345d = a6Var;
                    this.f8346e = r0Var;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C0059b c0059b = new C0059b(this.f8345d, this.f8346e, continuation);
                    c0059b.f8344c = obj;
                    return c0059b;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i10 = this.f8343b;
                    try {
                        try {
                            if (i10 == 0) {
                                ResultKt.n(obj);
                                androidx.compose.ui.input.pointer.c cVar = (androidx.compose.ui.input.pointer.c) this.f8344c;
                                boolean z10 = this.f8345d.f8320u;
                                kotlinx.coroutines.channels.p pVar = this.f8345d.f8323x;
                                Function1 function1 = this.f8345d.f8322w;
                                this.f8343b = 1;
                                if (y5.k(cVar, z10, pVar, function1, this) == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                            } else {
                                if (i10 != 1) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                ResultKt.n(obj);
                            }
                        } catch (CancellationException e10) {
                            if (!kotlinx.coroutines.s0.k(this.f8346e)) {
                                throw e10;
                            }
                        }
                        return Unit.f107790a;
                    } finally {
                        this.f8345d.f8323x.n(r5.c.f9032a);
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
                public final Object invoke(androidx.compose.ui.input.pointer.c cVar, Continuation<? super Unit> continuation) {
                    return ((C0059b) create(cVar, continuation)).invokeSuspend(Unit.f107790a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(androidx.compose.ui.input.pointer.n0 n0Var, a6 a6Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f8331c = n0Var;
                this.f8332d = a6Var;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f8331c, this.f8332d, continuation);
                aVar.f8330b = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f8329a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    kotlinx.coroutines.r0 r0Var = (kotlinx.coroutines.r0) this.f8330b;
                    kotlinx.coroutines.k.f(r0Var, null, kotlinx.coroutines.t0.UNDISPATCHED, new C0057a(this.f8332d, null), 1, null);
                    androidx.compose.ui.input.pointer.n0 n0Var = this.f8331c;
                    C0059b c0059b = new C0059b(this.f8332d, r0Var, null);
                    this.f8329a = 1;
                    if (z2.e(n0Var, c0059b, this) == coroutineSingletons) {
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

        b() {
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(androidx.compose.ui.input.pointer.n0 n0Var, Continuation<? super Unit> continuation) {
            if (!a6.this.f8321v) {
                return Unit.f107790a;
            }
            Object objG = kotlinx.coroutines.s0.g(new a(n0Var, a6.this, null), continuation);
            return objG == CoroutineSingletons.COROUTINE_SUSPENDED ? objG : Unit.f107790a;
        }
    }

    public a6(@qd.l b6 b6Var, @qd.l Function1<? super o0.g, Boolean> function1, boolean z10, boolean z11) {
        this.f8318s = b6Var;
        this.f8319t = function1;
        this.f8320u = z10;
        this.f8321v = z11;
        androidx.compose.ui.input.pointer.c1 c1VarA = androidx.compose.ui.input.pointer.a1.a(new b());
        gc(c1VarA);
        this.f8325z = c1VarA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean yc(a6 a6Var, o0.g gVar) {
        return a6Var.f8319t.invoke(gVar).booleanValue();
    }

    @Override // androidx.compose.ui.g0.d
    public void Pb() {
        this.f8324y = c0.a(this);
    }

    @Override // androidx.compose.ui.node.f2
    public void f7(@qd.l androidx.compose.ui.input.pointer.s sVar, @qd.l androidx.compose.ui.input.pointer.u uVar, long j10) {
        y3 y3Var = this.f8324y;
        if (this.f8321v) {
            List<androidx.compose.ui.input.pointer.f0> listE = sVar.e();
            int size = listE.size();
            int i10 = 0;
            while (true) {
                if (i10 >= size) {
                    break;
                }
                int iG = listE.get(i10).G();
                androidx.compose.ui.input.pointer.t0.f33964b.getClass();
                if (iG != androidx.compose.ui.input.pointer.t0.f33967e) {
                    i10++;
                } else if (y3Var != null && this.A == null) {
                    androidx.compose.ui.input.pointer.c1 c1VarA = androidx.compose.ui.input.pointer.a1.a(new a(y3Var));
                    gc(c1VarA);
                    this.A = c1VarA;
                }
            }
        }
        this.f8325z.f7(sVar, uVar, j10);
        androidx.compose.ui.node.f2 f2Var = this.A;
        if (f2Var != null) {
            f2Var.f7(sVar, uVar, j10);
        }
    }

    @Override // androidx.compose.ui.node.f2
    public void s4() {
        this.f8325z.s4();
        androidx.compose.ui.node.f2 f2Var = this.A;
        if (f2Var != null) {
            f2Var.s4();
        }
    }

    public final void xc(@qd.l b6 b6Var, @qd.l Function1<? super o0.g, Boolean> function1, boolean z10, boolean z11) {
        this.f8319t = function1;
        if (Intrinsics.g(this.f8318s, b6Var) && this.f8321v == z11 && this.f8320u == z10) {
            return;
        }
        this.f8318s = b6Var;
        this.f8321v = z11;
        this.f8320u = z10;
        this.f8325z.L8();
    }
}