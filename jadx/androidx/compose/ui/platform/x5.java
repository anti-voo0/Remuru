package androidx.compose.ui.platform;

import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.view.View;
import androidx.compose.runtime.w6;
import androidx.compose.ui.i0;
import androidx.lifecycle.d0;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.s0;

/* JADX INFO: compiled from: WindowRecomposer.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\t2\u0006\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a'\u0010\u0011\u001a\u00020\u0010*\u00020\u00002\b\b\u0002\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0011\u0010\u0012\"&\u0010\u0016\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\t0\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015\",\u0010\u001b\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\b\u0010\u0017\u001a\u0004\u0018\u00010\u00018F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0018\u0010\u0003\"\u0004\b\u0019\u0010\u001a\"\u0018\u0010\u001e\u001a\u00020\u0000*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d\"\u001e\u0010#\u001a\u00020\u0010*\u00020\u00008@X\u0080\u0004¢\u0006\f\u0012\u0004\b!\u0010\"\u001a\u0004\b\u001f\u0010 ¨\u0006$"}, d2 = {"Landroid/view/View;", "Landroidx/compose/runtime/m0;", "e", "(Landroid/view/View;)Landroidx/compose/runtime/m0;", "Landroid/content/Context;", "", "k", "(Landroid/content/Context;)F", "applicationContext", "Lkotlinx/coroutines/flow/x0;", "f", "(Landroid/content/Context;)Lkotlinx/coroutines/flow/x0;", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "Landroidx/lifecycle/d0;", "lifecycle", "Landroidx/compose/runtime/w6;", "c", "(Landroid/view/View;Lkotlin/coroutines/CoroutineContext;Landroidx/lifecycle/d0;)Landroidx/compose/runtime/w6;", "Landroidx/collection/r2;", "a", "Landroidx/collection/r2;", "animationScale", "value", "g", "l", "(Landroid/view/View;Landroidx/compose/runtime/m0;)V", "compositionContext", "h", "(Landroid/view/View;)Landroid/view/View;", "contentChild", "i", "(Landroid/view/View;)Landroidx/compose/runtime/w6;", "j", "(Landroid/view/View;)V", "windowRecomposer", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWindowRecomposer.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowRecomposer.android.kt\nandroidx/compose/ui/platform/WindowRecomposer_androidKt\n+ 2 Synchronization.android.kt\nandroidx/compose/ui/platform/Synchronization_androidKt\n+ 3 ScatterMap.kt\nandroidx/collection/MutableScatterMap\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n*L\n1#1,450:1\n32#2:451\n683#3:452\n1#4:453\n1#4:458\n57#5,4:454\n78#5,5:459\n*S KotlinDebug\n*F\n+ 1 WindowRecomposer.android.kt\nandroidx/compose/ui/platform/WindowRecomposer_androidKt\n*L\n102#1:451\n103#1:452\n103#1:453\n288#1:454,4\n346#1:459,5\n*E\n"})
public final class x5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final androidx.collection.r2<Context, kotlinx.coroutines.flow.x0<Float>> f35770a = androidx.collection.i3.u();

    /* JADX INFO: compiled from: WindowRecomposer.android.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"androidx/compose/ui/platform/x5$a", "Landroid/view/View$OnAttachStateChangeListener;", "Landroid/view/View;", "v", "", "onViewAttachedToWindow", "(Landroid/view/View;)V", "onViewDetachedFromWindow", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f35771a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ w6 f35772b;

        a(View view, w6 w6Var) {
            this.f35771a = view;
            this.f35772b = w6Var;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            this.f35771a.removeOnAttachStateChangeListener(this);
            this.f35772b.x0();
        }
    }

    /* JADX INFO: compiled from: WindowRecomposer.android.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"androidx/compose/ui/platform/x5$b", "Landroidx/lifecycle/j0;", "Landroidx/lifecycle/o0;", "source", "Landroidx/lifecycle/d0$a;", "event", "", "k", "(Landroidx/lifecycle/o0;Landroidx/lifecycle/d0$a;)V", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements androidx.lifecycle.j0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.r0 f35773a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.runtime.u5 f35774b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ w6 f35775c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef<v2> f35776d;

        /* JADX INFO: compiled from: WindowRecomposer.android.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f35777a;

            static {
                int[] iArr = new int[d0.a.values().length];
                try {
                    iArr[d0.a.ON_CREATE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[d0.a.ON_START.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[d0.a.ON_STOP.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[d0.a.ON_DESTROY.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[d0.a.ON_PAUSE.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[d0.a.ON_RESUME.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[d0.a.ON_ANY.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                f35777a = iArr;
            }
        }

        /* JADX INFO: renamed from: androidx.compose.ui.platform.x5$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: WindowRecomposer.android.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.compose.ui.platform.WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1", f = "WindowRecomposer.android.kt", i = {}, l = {379}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C0273b extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f35778a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Ref.ObjectRef<v2> f35779b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ w6 f35780c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ androidx.lifecycle.o0 f35781d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ b f35782e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0273b(Ref.ObjectRef<v2> objectRef, w6 w6Var, androidx.lifecycle.o0 o0Var, b bVar, Continuation<? super C0273b> continuation) {
                super(2, continuation);
                this.f35779b = objectRef;
                this.f35780c = w6Var;
                this.f35781d = o0Var;
                this.f35782e = bVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0273b(this.f35779b, this.f35780c, this.f35781d, this.f35782e, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f35778a;
                try {
                    if (i10 == 0) {
                        ResultKt.n(obj);
                        v2 v2Var = this.f35779b.f108336a;
                        if (v2Var != null) {
                            v2Var.n(kotlinx.coroutines.s0.a(this.f35780c.k()));
                        }
                        w6 w6Var = this.f35780c;
                        this.f35778a = 1;
                        if (w6Var.q1(this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.n(obj);
                    }
                    this.f35781d.getLifecycle().g(this.f35782e);
                    return Unit.f107790a;
                } catch (Throwable th) {
                    this.f35781d.getLifecycle().g(this.f35782e);
                    throw th;
                }
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
                return ((C0273b) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        b(kotlinx.coroutines.r0 r0Var, androidx.compose.runtime.u5 u5Var, w6 w6Var, Ref.ObjectRef<v2> objectRef) {
            this.f35773a = r0Var;
            this.f35774b = u5Var;
            this.f35775c = w6Var;
            this.f35776d = objectRef;
        }

        @Override // androidx.lifecycle.j0
        public void k(androidx.lifecycle.o0 o0Var, d0.a aVar) {
            switch (a.f35777a[aVar.ordinal()]) {
                case 1:
                    kotlinx.coroutines.k.f(this.f35773a, null, kotlinx.coroutines.t0.UNDISPATCHED, new C0273b(this.f35776d, this.f35775c, o0Var, this, null), 1, null);
                    return;
                case 2:
                    androidx.compose.runtime.u5 u5Var = this.f35774b;
                    if (u5Var != null) {
                        u5Var.l();
                    }
                    this.f35775c.o1();
                    return;
                case 3:
                    this.f35775c.X0();
                    return;
                case 4:
                    this.f35775c.x0();
                    return;
                case 5:
                case 6:
                case 7:
                    return;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
    }

    /* JADX INFO: compiled from: WindowRecomposer.android.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/flow/j;", "", "", "<anonymous>", "(Lkotlinx/coroutines/flow/j;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.ui.platform.WindowRecomposer_androidKt$getAnimationScaleFlowFor$1$1$1", f = "WindowRecomposer.android.kt", i = {0, 1}, l = {org.objectweb.asm.w.f117665f2, org.objectweb.asm.w.f117675h2}, m = "invokeSuspend", n = {"$this$flow", "$this$flow"}, s = {"L$0", "L$0"}, v = 1)
    static final class c extends SuspendLambda implements Function2<kotlinx.coroutines.flow.j<? super Float>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f35783a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f35784b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private /* synthetic */ Object f35785c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ ContentResolver f35786d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Uri f35787e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ d f35788f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.channels.p<Unit> f35789g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ Context f35790h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(ContentResolver contentResolver, Uri uri, d dVar, kotlinx.coroutines.channels.p<Unit> pVar, Context context, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f35786d = contentResolver;
            this.f35787e = uri;
            this.f35788f = dVar;
            this.f35789g = pVar;
            this.f35790h = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.f35786d, this.f35787e, this.f35788f, this.f35789g, this.f35790h, continuation);
            cVar.f35785c = obj;
            return cVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:25:0x0076, code lost:
        
            if (r4.emit(r5, r8) == r0) goto L26;
         */
        /* JADX WARN: Removed duplicated region for block: B:20:0x0052  */
        /* JADX WARN: Removed duplicated region for block: B:21:0x0053  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x005e A[Catch: all -> 0x0019, TRY_LEAVE, TryCatch #0 {all -> 0x0019, blocks: (B:7:0x0014, B:18:0x0046, B:22:0x0056, B:24:0x005e, B:14:0x002b, B:17:0x0040), top: B:31:0x0006 }] */
        /* JADX WARN: Removed duplicated region for block: B:27:0x0079  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0076 -> B:8:0x0017). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            kotlinx.coroutines.flow.j jVar;
            kotlinx.coroutines.channels.r<Unit> it;
            kotlinx.coroutines.flow.j jVar2;
            Object objC;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f35784b;
            try {
                if (i10 == 0) {
                    ResultKt.n(obj);
                    jVar = (kotlinx.coroutines.flow.j) this.f35785c;
                    this.f35786d.registerContentObserver(this.f35787e, false, this.f35788f);
                    it = this.f35789g.iterator();
                    this.f35785c = jVar;
                    this.f35783a = it;
                    this.f35784b = 1;
                    objC = it.c(this);
                    if (objC != coroutineSingletons) {
                    }
                } else if (i10 == 1) {
                    it = (kotlinx.coroutines.channels.r) this.f35783a;
                    jVar2 = (kotlinx.coroutines.flow.j) this.f35785c;
                    ResultKt.n(obj);
                    if (((Boolean) obj).booleanValue()) {
                    }
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    it = (kotlinx.coroutines.channels.r) this.f35783a;
                    jVar2 = (kotlinx.coroutines.flow.j) this.f35785c;
                    ResultKt.n(obj);
                    jVar = jVar2;
                    this.f35785c = jVar;
                    this.f35783a = it;
                    this.f35784b = 1;
                    objC = it.c(this);
                    if (objC != coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    jVar2 = jVar;
                    obj = objC;
                    if (((Boolean) obj).booleanValue()) {
                        this.f35786d.unregisterContentObserver(this.f35788f);
                        return Unit.f107790a;
                    }
                    it.next();
                    Float f10 = new Float(x5.k(this.f35790h));
                    this.f35785c = jVar2;
                    this.f35783a = it;
                    this.f35784b = 2;
                }
            } catch (Throwable th) {
                this.f35786d.unregisterContentObserver(this.f35788f);
                throw th;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.flow.j<? super Float> jVar, Continuation<? super Unit> continuation) {
            return ((c) create(jVar, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: WindowRecomposer.android.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"androidx/compose/ui/platform/x5$d", "Landroid/database/ContentObserver;", "", "selfChange", "Landroid/net/Uri;", "uri", "", "onChange", "(ZLandroid/net/Uri;)V", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d extends ContentObserver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.channels.p<Unit> f35791a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(kotlinx.coroutines.channels.p<Unit> pVar, Handler handler) {
            super(handler);
            this.f35791a = pVar;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z10, Uri uri) {
            this.f35791a.n(Unit.f107790a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v3, types: [kotlin.coroutines.CoroutineContext] */
    /* JADX WARN: Type inference failed for: r3v5, types: [T, androidx.compose.ui.platform.v2] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r6v3, types: [kotlin.coroutines.CoroutineContext] */
    @qd.l
    public static final w6 c(@qd.l View view, @qd.l CoroutineContext coroutineContext, @qd.m androidx.lifecycle.d0 d0Var) {
        androidx.compose.runtime.u5 u5Var;
        if (coroutineContext.e(ContinuationInterceptor.X1) == null || coroutineContext.e(androidx.compose.runtime.a4.K) == null) {
            coroutineContext = k0.f35397m.a().P(coroutineContext);
        }
        androidx.compose.runtime.a4 a4Var = (androidx.compose.runtime.a4) coroutineContext.e(androidx.compose.runtime.a4.K);
        if (a4Var != null) {
            u5Var = new androidx.compose.runtime.u5(a4Var);
            u5Var.j();
        } else {
            u5Var = null;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        androidx.compose.ui.h0 h0Var = (androidx.compose.ui.h0) coroutineContext.e(androidx.compose.ui.h0.P);
        ?? r32 = h0Var;
        if (h0Var == null) {
            ?? v2Var = new v2(view.getContext().getApplicationContext());
            objectRef.f108336a = v2Var;
            r32 = v2Var;
        }
        CoroutineContext coroutineContextP = coroutineContext.P(u5Var != null ? u5Var : EmptyCoroutineContext.f108033a).P(r32);
        w6 w6Var = new w6(coroutineContextP);
        w6Var.X0();
        kotlinx.coroutines.r0 r0VarA = kotlinx.coroutines.s0.a(coroutineContextP);
        if (d0Var == null) {
            androidx.lifecycle.o0 o0VarA = androidx.lifecycle.q2.a(view);
            d0Var = o0VarA != null ? o0VarA.getLifecycle() : null;
        }
        if (d0Var != null) {
            view.addOnAttachStateChangeListener(new a(view, w6Var));
            d0Var.c(new b(r0VarA, u5Var, w6Var, objectRef));
            return w6Var;
        }
        u0.a.j("ViewTreeLifecycleOwner not found from " + view);
        throw new KotlinNothingValueException();
    }

    public static /* synthetic */ w6 d(View view, CoroutineContext coroutineContext, androidx.lifecycle.d0 d0Var, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.f108033a;
        }
        if ((i10 & 2) != 0) {
            d0Var = null;
        }
        return c(view, coroutineContext, d0Var);
    }

    @qd.m
    public static final androidx.compose.runtime.m0 e(@qd.l View view) {
        androidx.compose.runtime.m0 m0VarG = g(view);
        if (m0VarG != null) {
            return m0VarG;
        }
        Object parent = view.getParent();
        while (m0VarG == null && (parent instanceof View)) {
            View view2 = (View) parent;
            m0VarG = g(view2);
            parent = r1.b.a(view2);
        }
        return m0VarG;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlinx.coroutines.flow.x0<Float> f(Context context) {
        kotlinx.coroutines.flow.x0<Float> x0Var;
        androidx.collection.r2<Context, kotlinx.coroutines.flow.x0<Float>> r2Var = f35770a;
        synchronized (r2Var) {
            try {
                Object objP = r2Var.p(context);
                if (objP == null) {
                    ContentResolver contentResolver = context.getContentResolver();
                    Uri uriFor = Settings.Global.getUriFor("animator_duration_scale");
                    kotlinx.coroutines.channels.p pVarD = kotlinx.coroutines.channels.s.d(-1, null, null, 6, null);
                    objP = kotlinx.coroutines.flow.k.N1(kotlinx.coroutines.flow.k.I0(new c(contentResolver, uriFor, new d(pVarD, androidx.core.os.k.a(Looper.getMainLooper())), pVarD, context, null)), kotlinx.coroutines.s0.b(), s0.a.b(kotlinx.coroutines.flow.s0.f110106a, 0L, 0L, 3, null), Float.valueOf(k(context)));
                    r2Var.q0(context, objP);
                }
                x0Var = (kotlinx.coroutines.flow.x0) objP;
            } catch (Throwable th) {
                throw th;
            }
        }
        return x0Var;
    }

    @qd.m
    public static final androidx.compose.runtime.m0 g(@qd.l View view) {
        Object tag = view.getTag(i0.b.H);
        if (tag instanceof androidx.compose.runtime.m0) {
            return (androidx.compose.runtime.m0) tag;
        }
        return null;
    }

    @qd.l
    public static final View h(@qd.l View view) {
        Object objA = r1.b.a(view);
        while (objA instanceof View) {
            View view2 = (View) objA;
            if (view2.getId() == 16908290) {
                break;
            }
            objA = view2.getParent();
            view = view2;
        }
        return view;
    }

    @qd.l
    public static final w6 i(@qd.l View view) {
        if (!view.isAttachedToWindow()) {
            u0.a.i("Cannot locate windowRecomposer; View " + view + " is not attached to a window");
        }
        View viewH = h(view);
        androidx.compose.runtime.m0 m0VarG = g(viewH);
        if (m0VarG == null) {
            return w5.f35746a.b(viewH);
        }
        if (m0VarG instanceof w6) {
            return (w6) m0VarG;
        }
        throw new IllegalStateException("root viewTreeParentCompositionContext is not a Recomposer");
    }

    public static /* synthetic */ void j(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float k(Context context) {
        return Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f);
    }

    public static final void l(@qd.l View view, @qd.m androidx.compose.runtime.m0 m0Var) {
        view.setTag(i0.b.H, m0Var);
    }
}