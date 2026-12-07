package androidx.compose.foundation.text.selection;

import android.content.Context;
import android.os.Build;
import android.os.LocaleList;
import android.view.textclassifier.TextClassification;
import android.view.textclassifier.TextClassifier;
import android.view.textclassifier.TextSelection;
import androidx.compose.runtime.y8;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.sync.a;

/* JADX INFO: compiled from: PlatformSelectionBehaviors.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ \u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0082@¢\u0006\u0004\b\u0011\u0010\u0012J(\u0010\u0015\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0013H\u0082@¢\u0006\u0004\b\u0015\u0010\u0016JA\u0010\u001d\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00172'\u0010\u001c\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0018¢\u0006\u0002\b\u001bH\u0082@¢\u0006\u0004\b\u001d\u0010\u001eJ\"\u0010\u001f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0096@¢\u0006\u0004\b\u001f\u0010\u0012J*\u0010\"\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010!\u001a\u0004\u0018\u00010 H\u0096@¢\u0006\u0004\b\"\u0010#J \u0010$\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0096@¢\u0006\u0004\b$\u0010\u0012J<\u0010(\u001a\u00020\u0010*\u00020%2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0017\u0010'\u001a\u0013\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u00100&¢\u0006\u0002\b\u001bH\u0000¢\u0006\u0004\b(\u0010)J\u001f\u0010+\u001a\u0004\u0018\u00010*2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b+\u0010,R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010-R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010.R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010/R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u00105\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u00108\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R/\u0010A\u001a\u0004\u0018\u0001092\b\u0010:\u001a\u0004\u0018\u0001098B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u0014\u0010D\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u0014\u0010H\u001a\u00020E8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bF\u0010G¨\u0006I"}, d2 = {"Landroidx/compose/foundation/text/selection/h0;", "Landroidx/compose/foundation/text/selection/b0;", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "Landroid/content/Context;", "context", "Landroidx/compose/foundation/text/selection/v0;", "selectedTextType", "La1/e;", "localeList", "<init>", "(Lkotlin/coroutines/CoroutineContext;Landroid/content/Context;Landroidx/compose/foundation/text/selection/v0;La1/e;)V", "", "text", "Landroidx/compose/ui/text/t4;", "selection", "", "r", "(Ljava/lang/CharSequence;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/view/textclassifier/TextClassifier;", "textClassifier", "o", "(Ljava/lang/CharSequence;JLandroid/view/textclassifier/TextClassifier;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "T", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "block", "s", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "c", "Lo0/g;", "secondaryClickLocation", "a", "(Ljava/lang/CharSequence;JLo0/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "Lz/a;", "Lkotlin/Function1;", "child", "n", "(Lz/a;Ljava/lang/CharSequence;JLkotlin/jvm/functions/Function1;)V", "Landroid/view/textclassifier/TextClassification;", "u", "(Ljava/lang/CharSequence;J)Landroid/view/textclassifier/TextClassification;", "Lkotlin/coroutines/CoroutineContext;", "Landroid/content/Context;", "Landroidx/compose/foundation/text/selection/v0;", "d", "La1/e;", "Lkotlinx/coroutines/sync/a;", "e", "Lkotlinx/coroutines/sync/a;", "mutex", "f", "Landroid/view/textclassifier/TextClassifier;", "textClassificationSession", "Landroidx/compose/foundation/text/selection/j4;", "<set-?>", "g", "Landroidx/compose/runtime/e5;", "q", "()Landroidx/compose/foundation/text/selection/j4;", "t", "(Landroidx/compose/foundation/text/selection/j4;)V", "textClassificationResult", "h", "Ljava/lang/Object;", "AssistantItemKey", "Landroid/os/LocaleList;", "p", "()Landroid/os/LocaleList;", "androidLocalList", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@androidx.annotation.x0(28)
@SourceDebugExtension({"SMAP\nPlatformSelectionBehaviors.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlatformSelectionBehaviors.android.kt\nandroidx/compose/foundation/text/selection/PlatformSelectionBehaviorsImpl\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 5 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,363:1\n85#2:364\n117#2,2:365\n1#3:367\n116#4,11:368\n116#4,11:379\n71#5,5:390\n*S KotlinDebug\n*F\n+ 1 PlatformSelectionBehaviors.android.kt\nandroidx/compose/foundation/text/selection/PlatformSelectionBehaviorsImpl\n*L\n121#1:364\n121#1:365,2\n192#1:368,11\n204#1:379,11\n230#1:390,5\n*E\n"})
public final class h0 implements b0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f15442i = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final CoroutineContext f15443a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Context f15444b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final v0 f15445c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private final a1.e f15446d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.m
    private TextClassifier f15448f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.sync.a f15447e = kotlinx.coroutines.sync.g.b(false, 1, null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f15449g = y8.g(null, null, 2, null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final Object f15450h = new Object();

    /* JADX INFO: compiled from: PlatformSelectionBehaviors.android.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.text.selection.PlatformSelectionBehaviorsImpl", f = "PlatformSelectionBehaviors.android.kt", i = {0, 0, 0, 0, 1, 1, 1, 1}, l = {369, 380}, m = "classifyText-M8tDOmk", n = {"text", "textClassifier", "$this$withLock_u24default$iv", "selection", "text", "textClassification", "$this$withLock_u24default$iv", "selection"}, s = {"L$0", "L$1", "L$2", "J$0", "L$0", "L$1", "L$2", "J$0"}, v = 1)
    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f15451a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f15452b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f15453c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        long f15454d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        /* synthetic */ Object f15455e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f15457g;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f15455e = obj;
            this.f15457g |= Integer.MIN_VALUE;
            return h0.this.o(null, 0L, null, this);
        }
    }

    /* JADX INFO: compiled from: PlatformSelectionBehaviors.android.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroid/view/textclassifier/TextClassifier;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.text.selection.PlatformSelectionBehaviorsImpl$onShowContextMenuOrSelectionToolbar$2", f = "PlatformSelectionBehaviors.android.kt", i = {}, l = {172}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<TextClassifier, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f15458a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f15459b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ CharSequence f15461d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ long f15462e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(CharSequence charSequence, long j10, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f15461d = charSequence;
            this.f15462e = j10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = h0.this.new b(this.f15461d, this.f15462e, continuation);
            bVar.f15459b = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f15458a;
            if (i10 == 0) {
                ResultKt.n(obj);
                TextClassifier textClassifier = (TextClassifier) this.f15459b;
                h0 h0Var = h0.this;
                CharSequence charSequence = this.f15461d;
                long j10 = this.f15462e;
                this.f15458a = 1;
                if (h0Var.o(charSequence, j10, textClassifier, this) == coroutineSingletons) {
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
        public final Object invoke(TextClassifier textClassifier, Continuation<? super Unit> continuation) {
            return ((b) create(textClassifier, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: PlatformSelectionBehaviors.android.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"T", "Lkotlinx/coroutines/r0;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.text.selection.PlatformSelectionBehaviorsImpl$requireTextClassificationSession$2", f = "PlatformSelectionBehaviors.android.kt", i = {0, 1}, l = {369, 273, 282}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$0"}, v = 1)
    @SourceDebugExtension({"SMAP\nPlatformSelectionBehaviors.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlatformSelectionBehaviors.android.kt\nandroidx/compose/foundation/text/selection/PlatformSelectionBehaviorsImpl$requireTextClassificationSession$2\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,363:1\n116#2,11:364\n*S KotlinDebug\n*F\n+ 1 PlatformSelectionBehaviors.android.kt\nandroidx/compose/foundation/text/selection/PlatformSelectionBehaviorsImpl$requireTextClassificationSession$2\n*L\n269#1:364,11\n*E\n"})
    static final class c<T> extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super T>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f15463a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f15464b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f15465c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function2<TextClassifier, Continuation<? super T>, Object> f15467e;

        /* JADX INFO: compiled from: PlatformSelectionBehaviors.android.kt */
        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"T", "Lkotlinx/coroutines/r0;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.compose.foundation.text.selection.PlatformSelectionBehaviorsImpl$requireTextClassificationSession$2$1", f = "PlatformSelectionBehaviors.android.kt", i = {}, l = {283}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super T>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f15468a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ TextClassifier f15469b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Function2<TextClassifier, Continuation<? super T>, Object> f15470c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(TextClassifier textClassifier, Function2<? super TextClassifier, ? super Continuation<? super T>, ? extends Object> function2, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f15469b = textClassifier;
                this.f15470c = function2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f15469b, this.f15470c, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f15468a;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                    return obj;
                }
                ResultKt.n(obj);
                TextClassifier textClassifier = this.f15469b;
                if (textClassifier == null) {
                    return null;
                }
                Function2<TextClassifier, Continuation<? super T>, Object> function2 = this.f15470c;
                this.f15468a = 1;
                Object objInvoke = function2.invoke(textClassifier, this);
                return objInvoke == coroutineSingletons ? coroutineSingletons : objInvoke;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super T> continuation) {
                return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX INFO: compiled from: PlatformSelectionBehaviors.android.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "Landroid/view/textclassifier/TextClassifier;", "<anonymous>", "(Lkotlinx/coroutines/r0;)Landroid/view/textclassifier/TextClassifier;"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.compose.foundation.text.selection.PlatformSelectionBehaviorsImpl$requireTextClassificationSession$2$textClassificationSession$1$1", f = "PlatformSelectionBehaviors.android.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super TextClassifier>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f15471a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ h0 f15472b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(h0 h0Var, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f15472b = h0Var;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.f15472b, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.f15471a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                TextClassifier textClassifierA = o4.f15573a.a(this.f15472b.f15444b, this.f15472b.f15445c);
                this.f15472b.f15448f = textClassifierA;
                return textClassifierA;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super TextClassifier> continuation) {
                return ((b) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        c(Function2<? super TextClassifier, ? super Continuation<? super T>, ? extends Object> function2, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f15467e = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return h0.this.new c(this.f15467e, continuation);
        }

        /* JADX WARN: Removed duplicated region for block: B:36:0x0091 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            kotlinx.coroutines.sync.a aVar;
            h0 h0Var;
            kotlinx.coroutines.sync.a aVar2;
            Throwable th;
            TextClassifier textClassifier;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f15465c;
            try {
                if (i10 == 0) {
                    ResultKt.n(obj);
                    aVar = h0.this.f15447e;
                    h0Var = h0.this;
                    this.f15463a = aVar;
                    this.f15464b = h0Var;
                    this.f15465c = 1;
                    if (aVar.h(null, this) != coroutineSingletons) {
                    }
                }
                if (i10 != 1) {
                    if (i10 != 2) {
                        if (i10 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.n(obj);
                        return obj;
                    }
                    aVar2 = (kotlinx.coroutines.sync.a) this.f15463a;
                    try {
                        ResultKt.n(obj);
                        textClassifier = (TextClassifier) obj;
                        aVar = aVar2;
                        aVar.i(null);
                        a aVar3 = new a(textClassifier, this.f15467e, null);
                        this.f15463a = null;
                        this.f15464b = null;
                        this.f15465c = 3;
                        Object objE = kotlinx.coroutines.w3.e(200L, aVar3, this);
                        return objE == coroutineSingletons ? coroutineSingletons : objE;
                    } catch (Throwable th2) {
                        th = th2;
                        aVar2.i(null);
                        throw th;
                    }
                }
                h0Var = (h0) this.f15464b;
                kotlinx.coroutines.sync.a aVar4 = (kotlinx.coroutines.sync.a) this.f15463a;
                ResultKt.n(obj);
                aVar = aVar4;
                textClassifier = h0Var.f15448f;
                if (textClassifier == null || textClassifier.isDestroyed()) {
                    b bVar = new b(h0Var, null);
                    this.f15463a = aVar;
                    this.f15464b = null;
                    this.f15465c = 2;
                    Object objE2 = kotlinx.coroutines.w3.e(300L, bVar, this);
                    if (objE2 != coroutineSingletons) {
                        aVar2 = aVar;
                        obj = objE2;
                        textClassifier = (TextClassifier) obj;
                        aVar = aVar2;
                        aVar.i(null);
                        a aVar32 = new a(textClassifier, this.f15467e, null);
                        this.f15463a = null;
                        this.f15464b = null;
                        this.f15465c = 3;
                        Object objE3 = kotlinx.coroutines.w3.e(200L, aVar32, this);
                        if (objE3 == coroutineSingletons) {
                        }
                    }
                } else {
                    aVar.i(null);
                    a aVar322 = new a(textClassifier, this.f15467e, null);
                    this.f15463a = null;
                    this.f15464b = null;
                    this.f15465c = 3;
                    Object objE32 = kotlinx.coroutines.w3.e(200L, aVar322, this);
                    if (objE32 == coroutineSingletons) {
                    }
                }
            } catch (Throwable th3) {
                aVar2 = aVar;
                th = th3;
                aVar2.i(null);
                throw th;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super T> continuation) {
            return ((c) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: PlatformSelectionBehaviors.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroid/view/textclassifier/TextClassifier;", "Landroidx/compose/ui/text/t4;", "<anonymous>", "(Landroid/view/textclassifier/TextClassifier;)Landroidx/compose/ui/text/t4;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.text.selection.PlatformSelectionBehaviorsImpl$suggestSelectionForLongPressOrDoubleClick$2", f = "PlatformSelectionBehaviors.android.kt", i = {0, 0, 0, 1}, l = {369, org.objectweb.asm.w.T2}, m = "invokeSuspend", n = {"suggestedSelection", "$this$withLock_u24default$iv", "newSelection", "newSelection"}, s = {"L$0", "L$1", "J$0", "J$0"}, v = 1)
    @SourceDebugExtension({"SMAP\nPlatformSelectionBehaviors.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlatformSelectionBehaviors.android.kt\nandroidx/compose/foundation/text/selection/PlatformSelectionBehaviorsImpl$suggestSelectionForLongPressOrDoubleClick$2\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,363:1\n116#2,11:364\n*S KotlinDebug\n*F\n+ 1 PlatformSelectionBehaviors.android.kt\nandroidx/compose/foundation/text/selection/PlatformSelectionBehaviorsImpl$suggestSelectionForLongPressOrDoubleClick$2\n*L\n150#1:364,11\n*E\n"})
    static final class d extends SuspendLambda implements Function2<TextClassifier, Continuation<? super androidx.compose.ui.text.t4>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f15473a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f15474b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f15475c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        long f15476d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f15477e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private /* synthetic */ Object f15478f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ CharSequence f15479g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ long f15480h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ h0 f15481i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(CharSequence charSequence, long j10, h0 h0Var, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f15479g = charSequence;
            this.f15480h = j10;
            this.f15481i = h0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = new d(this.f15479g, this.f15480h, this.f15481i, continuation);
            dVar.f15478f = obj;
            return dVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            long j10;
            h0 h0Var;
            kotlinx.coroutines.sync.a aVar;
            CharSequence charSequence;
            long j11;
            TextSelection textSelection;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f15477e;
            if (i10 == 0) {
                ResultKt.n(obj);
                TextClassifier textClassifier = (TextClassifier) this.f15478f;
                p0.a();
                TextSelection.Request.Builder defaultLocales = o0.a(this.f15479g, androidx.compose.ui.text.t4.l(this.f15480h), androidx.compose.ui.text.t4.k(this.f15480h)).setDefaultLocales(this.f15481i.p());
                int i11 = Build.VERSION.SDK_INT;
                if (i11 >= 31) {
                    defaultLocales.setIncludeTextClassification(true);
                }
                TextSelection textSelectionSuggestSelection = textClassifier.suggestSelection(defaultLocales.build());
                long jB = androidx.compose.ui.text.u4.b(textSelectionSuggestSelection.getSelectionStartIndex(), textSelectionSuggestSelection.getSelectionEndIndex());
                if (i11 < 31 || textSelectionSuggestSelection.getTextClassification() == null) {
                    h0 h0Var2 = this.f15481i;
                    CharSequence charSequence2 = this.f15479g;
                    this.f15476d = jB;
                    this.f15477e = 2;
                    if (h0Var2.o(charSequence2, jB, textClassifier, this) != coroutineSingletons) {
                        j10 = jB;
                        j11 = j10;
                    }
                } else {
                    kotlinx.coroutines.sync.a aVar2 = this.f15481i.f15447e;
                    h0Var = this.f15481i;
                    CharSequence charSequence3 = this.f15479g;
                    this.f15478f = textSelectionSuggestSelection;
                    this.f15473a = aVar2;
                    this.f15474b = h0Var;
                    this.f15475c = charSequence3;
                    this.f15476d = jB;
                    this.f15477e = 1;
                    if (aVar2.h(null, this) != coroutineSingletons) {
                        aVar = aVar2;
                        charSequence = charSequence3;
                        j11 = jB;
                        textSelection = textSelectionSuggestSelection;
                        TextClassification textClassification = textSelection.getTextClassification();
                        Intrinsics.m(textClassification);
                        h0Var.t(new j4(charSequence, j11, textClassification, null));
                        Unit unit = Unit.f107790a;
                    }
                }
                return coroutineSingletons;
            }
            if (i10 == 1) {
                long j12 = this.f15476d;
                CharSequence charSequence4 = (CharSequence) this.f15475c;
                h0Var = (h0) this.f15474b;
                aVar = (kotlinx.coroutines.sync.a) this.f15473a;
                textSelection = (TextSelection) this.f15478f;
                ResultKt.n(obj);
                j11 = j12;
                charSequence = charSequence4;
                try {
                    TextClassification textClassification2 = textSelection.getTextClassification();
                    Intrinsics.m(textClassification2);
                    h0Var.t(new j4(charSequence, j11, textClassification2, null));
                    Unit unit2 = Unit.f107790a;
                } finally {
                    aVar.i(null);
                }
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j10 = this.f15476d;
                ResultKt.n(obj);
                j11 = j10;
            }
            return androidx.compose.ui.text.t4.b(j11);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(TextClassifier textClassifier, Continuation<? super androidx.compose.ui.text.t4> continuation) {
            return ((d) create(textClassifier, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public h0(@qd.l CoroutineContext coroutineContext, @qd.l Context context, @qd.l v0 v0Var, @qd.m a1.e eVar) {
        this.f15443a = coroutineContext;
        this.f15444b = context;
        this.f15445c = v0Var;
        this.f15446d = eVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object o(CharSequence charSequence, long j10, TextClassifier textClassifier, Continuation<? super Unit> continuation) {
        a aVar;
        kotlinx.coroutines.sync.a aVar2;
        TextClassifier textClassifier2;
        long j11;
        CharSequence charSequence2;
        TextClassification textClassificationA;
        kotlinx.coroutines.sync.a aVar3;
        long j12;
        CharSequence charSequence3;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f15457g;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f15457g = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        }
        Object obj = aVar.f15455e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = aVar.f15457g;
        try {
            if (i11 == 0) {
                ResultKt.n(obj);
                aVar2 = this.f15447e;
                aVar.f15451a = charSequence;
                aVar.f15452b = textClassifier;
                aVar.f15453c = aVar2;
                aVar.f15454d = j10;
                aVar.f15457g = 1;
                if (aVar2.h(null, aVar) != coroutineSingletons) {
                    textClassifier2 = textClassifier;
                    j11 = j10;
                    charSequence2 = charSequence;
                }
                return coroutineSingletons;
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                long j13 = aVar.f15454d;
                aVar3 = (kotlinx.coroutines.sync.a) aVar.f15453c;
                textClassificationA = (TextClassification) aVar.f15452b;
                CharSequence charSequence4 = (CharSequence) aVar.f15451a;
                ResultKt.n(obj);
                charSequence3 = charSequence4;
                j12 = j13;
                try {
                    t(new j4(charSequence3, j12, textClassificationA, null));
                    return Unit.f107790a;
                } finally {
                }
            }
            j11 = aVar.f15454d;
            aVar2 = (kotlinx.coroutines.sync.a) aVar.f15453c;
            textClassifier2 = (TextClassifier) aVar.f15452b;
            charSequence2 = (CharSequence) aVar.f15451a;
            ResultKt.n(obj);
            j4 j4VarQ = q();
            if (j4VarQ != null && s0.g(j4VarQ, charSequence2, j11)) {
                return Unit.f107790a;
            }
            Unit unit = Unit.f107790a;
            aVar2.i(null);
            g0.a();
            textClassificationA = e0.a(textClassifier2, d0.a(c0.a(f0.a(charSequence2, androidx.compose.ui.text.t4.l(j11), androidx.compose.ui.text.t4.k(j11)), p())));
            kotlinx.coroutines.sync.a aVar4 = this.f15447e;
            aVar.f15451a = charSequence2;
            aVar.f15452b = textClassificationA;
            aVar.f15453c = aVar4;
            aVar.f15454d = j11;
            aVar.f15457g = 2;
            if (aVar4.h(null, aVar) != coroutineSingletons) {
                aVar3 = aVar4;
                j12 = j11;
                charSequence3 = charSequence2;
                t(new j4(charSequence3, j12, textClassificationA, null));
                return Unit.f107790a;
            }
            return coroutineSingletons;
        } finally {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LocaleList p() {
        a1.e eVar = this.f15446d;
        return eVar != null ? o4.f15573a.c(eVar) : new LocaleList(a1.d.f36b.a().b());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final j4 q() {
        return (j4) this.f15449g.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object r(CharSequence charSequence, long j10, Continuation<? super Unit> continuation) {
        return (charSequence.length() == 0 || androidx.compose.ui.text.t4.h(j10)) ? Unit.f107790a : s(new b(charSequence, j10, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <T> Object s(Function2<? super TextClassifier, ? super Continuation<? super T>, ? extends Object> function2, Continuation<? super T> continuation) {
        return kotlinx.coroutines.i.h(this.f15443a, new c(function2, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void t(j4 j4Var) {
        this.f15449g.setValue(j4Var);
    }

    @Override // androidx.compose.foundation.text.selection.b0
    @qd.m
    public Object a(@qd.l CharSequence charSequence, long j10, @qd.m o0.g gVar, @qd.l Continuation<? super Unit> continuation) {
        Object objR = r(charSequence, j10, continuation);
        return objR == CoroutineSingletons.COROUTINE_SUSPENDED ? objR : Unit.f107790a;
    }

    @Override // androidx.compose.foundation.text.selection.b0
    @qd.m
    public Object b(@qd.l CharSequence charSequence, long j10, @qd.l Continuation<? super Unit> continuation) {
        Object objR = r(charSequence, j10, continuation);
        return objR == CoroutineSingletons.COROUTINE_SUSPENDED ? objR : Unit.f107790a;
    }

    @Override // androidx.compose.foundation.text.selection.b0
    @qd.m
    public Object c(@qd.l CharSequence charSequence, long j10, @qd.l Continuation<? super androidx.compose.ui.text.t4> continuation) {
        if (charSequence.length() == 0 || androidx.compose.ui.text.t4.h(j10)) {
            return null;
        }
        return s(new d(charSequence, j10, this, null), continuation);
    }

    public final void n(@qd.l z.a aVar, @qd.l CharSequence charSequence, long j10, @qd.l Function1<? super z.a, Unit> function1) {
        TextClassification textClassificationU = u(charSequence, j10);
        if (textClassificationU == null) {
            function1.invoke(aVar);
            return;
        }
        if (!androidx.compose.foundation.text.contextmenu.internal.a1.a(textClassificationU).isEmpty()) {
            z.c.c(aVar, this.f15450h, textClassificationU, 0);
        } else if (o4.f15573a.b(textClassificationU)) {
            z.c.c(aVar, this.f15450h, textClassificationU, -1);
        }
        function1.invoke(aVar);
        List listA = androidx.compose.foundation.text.contextmenu.internal.a1.a(textClassificationU);
        int size = listA.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (i10 > 0) {
                z.c.c(aVar, this.f15450h, textClassificationU, i10);
            }
        }
    }

    @qd.m
    public final TextClassification u(@qd.l CharSequence charSequence, long j10) {
        if (!a.C1204a.c(this.f15447e, null, 1, null)) {
            return null;
        }
        j4 j4VarQ = q();
        TextClassification textClassificationH = (j4VarQ == null || !s0.g(j4VarQ, charSequence, j10)) ? null : j4VarQ.h();
        a.C1204a.d(this.f15447e, null, 1, null);
        return textClassificationH;
    }
}