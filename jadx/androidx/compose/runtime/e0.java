package androidx.compose.runtime;

import com.hivemq.client.internal.shaded.io.netty.util.internal.StringUtil;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequenceScope;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: PausableComposition.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002BA\u0012\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u00108VX\u0096\u0004¢\u0006\f\u0012\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001f"}, d2 = {"Landroidx/compose/runtime/e0;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "Landroidx/collection/z2;", "", "instances", "reused", "Landroidx/collection/m0;", "operations", "", "lastOperation", "", "cause", "<init>", "(Landroidx/collection/z2;Landroidx/collection/z2;Landroidx/collection/m0;ILjava/lang/Throwable;)V", "Lkotlin/sequences/Sequence;", "", "f", "()Lkotlin/sequences/Sequence;", "a", "Landroidx/collection/z2;", "b", "c", "Landroidx/collection/m0;", "d", "I", "getMessage", "()Ljava/lang/String;", "e", "()V", "message", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class e0 extends RuntimeException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.collection.z2<Object> f30236a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.collection.z2<Object> f30237b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.collection.m0 f30238c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f30239d;

    /* JADX INFO: compiled from: PausableComposition.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlin/sequences/SequenceScope;", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.runtime.ComposePausableCompositionException$operationsSequence$1", f = "PausableComposition.kt", i = {0, 0, 0, 0}, l = {579}, m = "invokeSuspend", n = {"$this$sequence", "currentOperation", "currentInstance", "currentReused"}, s = {"L$0", "I$0", "I$1", "I$2"}, v = 1)
    @SourceDebugExtension({"SMAP\nPausableComposition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PausableComposition.kt\nandroidx/compose/runtime/ComposePausableCompositionException$operationsSequence$1\n+ 2 IntList.kt\nandroidx/collection/IntList\n*L\n1#1,592:1\n65#2:593\n*S KotlinDebug\n*F\n+ 1 PausableComposition.kt\nandroidx/compose/runtime/ComposePausableCompositionException$operationsSequence$1\n*L\n520#1:593\n*E\n"})
    static final class a extends RestrictedSuspendLambda implements Function2<SequenceScope<? super String>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f30240b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f30241c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f30242d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f30243e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private /* synthetic */ Object f30244f;

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = e0.this.new a(continuation);
            aVar.f30244f = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int i10;
            SequenceScope sequenceScope;
            int i11;
            int i12;
            String strA;
            int i13;
            int i14;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i15 = this.f30243e;
            if (i15 == 0) {
                ResultKt.n(obj);
                i10 = 0;
                sequenceScope = (SequenceScope) this.f30244f;
                i11 = 0;
                i12 = 0;
            } else {
                if (i15 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i16 = this.f30242d;
                int i17 = this.f30241c;
                int i18 = this.f30240b;
                sequenceScope = (SequenceScope) this.f30244f;
                ResultKt.n(obj);
                i11 = i17;
                i12 = i16;
                i10 = i18;
            }
            while (i10 < Math.min(e0.this.f30239d + 10, e0.this.f30238c.f6066b)) {
                int i19 = i10 + 1;
                int iW = e0.this.f30238c.w(i10);
                switch (iW) {
                    case 0:
                        strA = "up";
                        break;
                    case 1:
                        strA = d0.a("down ", e0.this.f30236a.y(i11));
                        i11++;
                        break;
                    case 2:
                        strA = "remove " + e0.this.f30238c.w(i19) + StringUtil.SPACE + e0.this.f30238c.w(i10 + 2);
                        i19 = i10 + 3;
                        break;
                    case 3:
                        strA = "move " + e0.this.f30238c.w(i19) + StringUtil.SPACE + e0.this.f30238c.w(i10 + 2) + StringUtil.SPACE + e0.this.f30238c.w(i10 + 3);
                        i19 = i10 + 4;
                        break;
                    case 4:
                        strA = "clear";
                        break;
                    case 5:
                        i13 = i10 + 2;
                        i14 = i11 + 1;
                        strA = "insertBottomUp " + e0.this.f30238c.w(i19) + StringUtil.SPACE + e0.this.f30236a.y(i11);
                        i19 = i13;
                        i11 = i14;
                        break;
                    case 6:
                        i13 = i10 + 2;
                        i14 = i11 + 1;
                        strA = "insertTopDown " + e0.this.f30238c.w(i19) + StringUtil.SPACE + e0.this.f30236a.y(i11);
                        i19 = i13;
                        i11 = i14;
                        break;
                    case 7:
                        Object objY = e0.this.f30236a.y(i11);
                        Intrinsics.n(objY, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Unit>");
                        TypeIntrinsics.q(objY, 2);
                        i11 += 2;
                        strA = "apply " + ((Function2) objY);
                        break;
                    case 8:
                        strA = "reuse " + e0.this.f30237b.y(i12);
                        i12++;
                        break;
                    case 9:
                        strA = "recompose pending";
                        break;
                    default:
                        strA = android.support.v4.media.a.a("unknown op: ", iW);
                        break;
                }
                String str = i10 + ": " + strA;
                this.f30244f = sequenceScope;
                this.f30240b = i19;
                this.f30241c = i11;
                this.f30242d = i12;
                this.f30243e = 1;
                if (sequenceScope.a(str, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                i10 = i19;
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(SequenceScope<? super String> sequenceScope, Continuation<? super Unit> continuation) {
            return ((a) create(sequenceScope, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public e0(@qd.l androidx.collection.z2<Object> z2Var, @qd.l androidx.collection.z2<Object> z2Var2, @qd.l androidx.collection.m0 m0Var, int i10, @qd.m Throwable th) {
        super(th);
        this.f30236a = z2Var;
        this.f30237b = z2Var2;
        this.f30238c = m0Var;
        this.f30239d = i10;
    }

    public static /* synthetic */ void e() {
    }

    private final Sequence<String> f() {
        return SequencesKt.b(new a(null));
    }

    @Override // java.lang.Throwable
    @qd.m
    public String getMessage() {
        StringBuilder sb2 = new StringBuilder("\n            |Failed to execute op number ");
        sb2.append(this.f30239d);
        sb2.append(":\n            |");
        return StringsKt.x(android.support.v4.media.c.a(sb2, CollectionsKt.r3(CollectionsKt.P5(SequencesKt.I3(f()), 50), "\n", null, null, 0, null, null, 62, null), "\n            "), null, 1, null);
    }
}