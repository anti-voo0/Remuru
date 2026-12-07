package androidx.window.embedding;

import android.app.Activity;
import android.content.Context;
import androidx.window.embedding.c4;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SplitController.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u001d2\u00020\u0001:\u0002\u001d#B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u001b\u001a\u00020\u00142\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u0017H\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010!\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\n2\u0006\u0010 \u001a\u00020\u0019H\u0007¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0011\u0010(\u001a\u00020%8F¢\u0006\u0006\u001a\u0004\b&\u0010'¨\u0006)"}, d2 = {"Landroidx/window/embedding/c4;", "", "Landroidx/window/embedding/j0;", "embeddingBackend", "<init>", "(Landroidx/window/embedding/j0;)V", "Landroid/app/Activity;", "activity", "Lkotlinx/coroutines/flow/i;", "", "Landroidx/window/embedding/f4;", "g", "(Landroid/app/Activity;)Lkotlinx/coroutines/flow/i;", "", "taskId", "Landroidx/window/embedding/i4;", "splitPinRule", "", "e", "(ILandroidx/window/embedding/i4;)Z", "", "h", "(I)V", "Lkotlin/Function1;", "Landroidx/window/embedding/b4;", "Landroidx/window/embedding/z3;", "calculator", "f", "(Lkotlin/jvm/functions/Function1;)V", "b", "()V", "splitInfo", "splitAttributes", "i", "(Landroidx/window/embedding/f4;Landroidx/window/embedding/z3;)V", "a", "Landroidx/window/embedding/j0;", "Landroidx/window/embedding/c4$b;", "d", "()Landroidx/window/embedding/c4$b;", "splitSupportStatus", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class c4 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final a f64362b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final boolean f64363c = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final j0 f64364a;

    /* JADX INFO: compiled from: SplitController.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Landroidx/window/embedding/c4$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroidx/window/embedding/c4;", "a", "(Landroid/content/Context;)Landroidx/window/embedding/c4;", "", "sDebug", "Z", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @JvmStatic
        @qd.l
        public final c4 a(@qd.l Context context) {
            Intrinsics.p(context, "context");
            return new c4(j0.f64477a.d(context));
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: SplitController.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u0000 \u000b2\u00020\u0001:\u0001\tB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Landroidx/window/embedding/c4$b;", "", "", "rawValue", "<init>", "(I)V", "", "toString", "()Ljava/lang/String;", "a", "I", "b", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        public static final a f64365b = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        @JvmField
        public static final b f64366c = new b(0);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        @JvmField
        public static final b f64367d = new b(1);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        @JvmField
        public static final b f64368e = new b(2);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f64369a;

        /* JADX INFO: compiled from: SplitController.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"Landroidx/window/embedding/c4$b$a;", "", "<init>", "()V", "Landroidx/window/embedding/c4$b;", "SPLIT_AVAILABLE", "Landroidx/window/embedding/c4$b;", "SPLIT_UNAVAILABLE", "SPLIT_ERROR_PROPERTY_NOT_DECLARED", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class a {
            private a() {
            }

            public a(DefaultConstructorMarker defaultConstructorMarker) {
            }
        }

        private b(int i10) {
            this.f64369a = i10;
        }

        @qd.l
        public String toString() {
            int i10 = this.f64369a;
            return i10 != 0 ? i10 != 1 ? i10 != 2 ? "UNKNOWN" : "SplitSupportStatus: ERROR_SPLIT_PROPERTY_NOT_DECLARED" : "SplitSupportStatus: UNAVAILABLE" : "SplitSupportStatus: AVAILABLE";
        }
    }

    /* JADX INFO: compiled from: SplitController.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/channels/j0;", "", "Landroidx/window/embedding/f4;", "", "<anonymous>", "(Lkotlinx/coroutines/channels/j0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.window.embedding.SplitController$splitInfoList$1", f = "SplitController.kt", i = {}, l = {61}, m = "invokeSuspend", n = {}, s = {})
    static final class c extends SuspendLambda implements Function2<kotlinx.coroutines.channels.j0<? super List<? extends f4>>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f64370a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f64371b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Activity f64373d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Activity activity, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f64373d = activity;
        }

        public static void l(kotlinx.coroutines.channels.j0 j0Var, List list) {
            j0Var.n(list);
        }

        private static final void q(kotlinx.coroutines.channels.j0 j0Var, List list) {
            j0Var.n(list);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit z(c4 c4Var, androidx.core.util.e eVar) {
            c4Var.f64364a.v(eVar);
            return Unit.f107790a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = c4.this.new c(this.f64373d, continuation);
            cVar.f64371b = obj;
            return cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f64370a;
            if (i10 == 0) {
                ResultKt.n(obj);
                final kotlinx.coroutines.channels.j0 j0Var = (kotlinx.coroutines.channels.j0) this.f64371b;
                final androidx.core.util.e<List<f4>> eVar = new androidx.core.util.e() { // from class: androidx.window.embedding.d4
                    @Override // androidx.core.util.e
                    public final void accept(Object obj2) {
                        j0Var.n((List) obj2);
                    }
                };
                c4.this.f64364a.A(this.f64373d, new androidx.media3.exoplayer.dash.offline.b(), eVar);
                final c4 c4Var = c4.this;
                Function0 function0 = new Function0() { // from class: androidx.window.embedding.e4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return c4.c.z(c4Var, eVar);
                    }
                };
                this.f64370a = 1;
                if (kotlinx.coroutines.channels.h0.b(j0Var, function0, this) == coroutineSingletons) {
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
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.channels.j0<? super List<f4>> j0Var, Continuation<? super Unit> continuation) {
            return ((c) create(j0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public c4(@qd.l j0 embeddingBackend) {
        Intrinsics.p(embeddingBackend, "embeddingBackend");
        this.f64364a = embeddingBackend;
    }

    @JvmStatic
    @qd.l
    public static final c4 c(@qd.l Context context) {
        return f64362b.a(context);
    }

    @androidx.window.c(version = 2)
    public final void b() {
        this.f64364a.p();
    }

    @qd.l
    public final b d() {
        return this.f64364a.y();
    }

    @androidx.window.c(version = 5)
    public final boolean e(int i10, @qd.l i4 splitPinRule) {
        Intrinsics.p(splitPinRule, "splitPinRule");
        return this.f64364a.q(i10, splitPinRule);
    }

    @androidx.window.c(version = 2)
    public final void f(@qd.l Function1<? super b4, z3> calculator) {
        Intrinsics.p(calculator, "calculator");
        this.f64364a.f(calculator);
    }

    @qd.l
    public final kotlinx.coroutines.flow.i<List<f4>> g(@qd.l Activity activity) {
        Intrinsics.p(activity, "activity");
        return kotlinx.coroutines.flow.k.r(new c(activity, null));
    }

    @androidx.window.c(version = 5)
    public final void h(int i10) {
        this.f64364a.c(i10);
    }

    @androidx.window.c(version = 3)
    public final void i(@qd.l f4 splitInfo, @qd.l z3 splitAttributes) {
        Intrinsics.p(splitInfo, "splitInfo");
        Intrinsics.p(splitAttributes, "splitAttributes");
        this.f64364a.i(splitInfo, splitAttributes);
    }
}