package kotlin.sequences;

import androidx.compose.runtime.saveable.f0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.SinceKotlin;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.internal.InlineOnly;
import kotlin.internal.LowPriorityInOverloadResolution;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: Sequences.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000T\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u000f\n\u0002\u0010\u001c\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\t\u001a5\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u00002\u0014\b\u0004\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u0001H\u0087\bø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a#\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a-\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u00002\u0012\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\t\"\u00028\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a#\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u00002\u0006\u0010\r\u001a\u00028\u0000H\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u001c\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u0000H\u0087\b¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0019\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u0000¢\u0006\u0004\b\u0012\u0010\u0011\u001a(\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0004H\u0087\b¢\u0006\u0004\b\u0013\u0010\u0014\u001a9\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00042\u0012\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u0001H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a)\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u0004¢\u0006\u0004\b\u0018\u0010\u0014\u001a+\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00190\u0004H\u0007¢\u0006\u0004\b\u001a\u0010\u0014\u001aE\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u001b*\b\u0012\u0004\u0012\u00028\u00000\u00042\u0018\u0010\u0003\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00020\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001e\u001aG\u0010!\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000 \u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010 0\u001f\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u001b*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001f0\u0004¢\u0006\u0004\b!\u0010\"\u001a%\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0007¢\u0006\u0004\b#\u0010\u0014\u001a-\u0010&\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010%\u001a\u00020$H\u0007¢\u0006\u0004\b&\u0010'\u001ai\u0010,\u001a\b\u0012\u0004\u0012\u00028\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u000b\"\u0004\b\u0002\u0010\u001b2\f\u0010(\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u0018\u0010+\u001a\u0014\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010)2\u0018\u0010\u0003\u001a\u0014\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\u00020\u001cH\u0000¢\u0006\u0004\b,\u0010-\u001a#\u0010.\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0004\b.\u0010\u0014\u001a-\u00101\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\b\b\u0000\u0010\u0000*\u00020/2\u000e\u00100\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0001¢\u0006\u0004\b1\u0010\u0006\u001a?\u00103\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\b\b\u0000\u0010\u0000*\u00020/2\b\u00102\u001a\u0004\u0018\u00018\u00002\u0014\u00100\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u001cH\u0007¢\u0006\u0004\b3\u00104\u001aC\u00106\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\b\b\u0000\u0010\u0000*\u00020/2\u000e\u00105\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00012\u0014\u00100\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u001c¢\u0006\u0004\b6\u00107\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u00068"}, d2 = {"T", "Lkotlin/Function0;", "", "iterator", "Lkotlin/sequences/Sequence;", "i", "(Lkotlin/jvm/functions/Function0;)Lkotlin/sequences/Sequence;", "j", "(Ljava/util/Iterator;)Lkotlin/sequences/Sequence;", "", "elements", "C", "([Ljava/lang/Object;)Lkotlin/sequences/Sequence;", "element", "B", "(Ljava/lang/Object;)Lkotlin/sequences/Sequence;", "A", "()Lkotlin/sequences/Sequence;", "l", "z", "(Lkotlin/sequences/Sequence;)Lkotlin/sequences/Sequence;", "defaultValue", "y", "(Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function0;)Lkotlin/sequences/Sequence;", "n", "", "s", "R", "Lkotlin/Function1;", "o", "(Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence;", "Lkotlin/Pair;", "", "F", "(Lkotlin/sequences/Sequence;)Lkotlin/Pair;", "D", "Lkotlin/random/Random;", "random", "E", "(Lkotlin/sequences/Sequence;Lkotlin/random/Random;)Lkotlin/sequences/Sequence;", "source", "Lkotlin/Function2;", "", "transform", "m", "(Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence;", "k", "", "nextFunction", "u", "seed", "t", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence;", "seedFunction", "v", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence;", "kotlin-stdlib"}, k = 5, mv = {2, 2, 0}, xi = 49, xs = "kotlin/sequences/SequencesKt")
public class SequencesKt__SequencesKt extends d {

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: compiled from: Sequences.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "R", "Lkotlin/sequences/SequenceScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "kotlin.sequences.SequencesKt__SequencesKt$flatMapIndexed$1", f = "Sequences.kt", i = {0, 0, 0, 0}, l = {383}, m = "invokeSuspend", n = {"$this$sequence", "element", "result", "index"}, nl = {385}, s = {"L$0", "L$2", "L$3", "I$0"}, v = 2)
    static final class a<R> extends RestrictedSuspendLambda implements Function2<SequenceScope<? super R>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f108554b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f108555c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f108556d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f108557e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f108558f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private /* synthetic */ Object f108559g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ Sequence<T> f108560h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ Function2<Integer, T, C> f108561i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ Function1<C, Iterator<R>> f108562j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(Sequence<? extends T> sequence, Function2<? super Integer, ? super T, ? extends C> function2, Function1<? super C, ? extends Iterator<? extends R>> function1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f108560h = sequence;
            this.f108561i = function2;
            this.f108562j = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f108560h, this.f108561i, this.f108562j, continuation);
            aVar.f108559g = obj;
            return aVar;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int i10;
            Iterator it;
            SequenceScope sequenceScope = (SequenceScope) this.f108559g;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = this.f108558f;
            if (i11 == 0) {
                ResultKt.n(obj);
                i10 = 0;
                it = this.f108560h.iterator();
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i10 = this.f108557e;
                it = (Iterator) this.f108554b;
                ResultKt.n(obj);
            }
            while (it.hasNext()) {
                Object next = it.next();
                Function2<Integer, T, C> function2 = this.f108561i;
                int i12 = i10 + 1;
                if (i10 < 0) {
                    CollectionsKt.b0();
                    throw null;
                }
                Iterator<R> itInvoke = this.f108562j.invoke((C) function2.invoke(new Integer(i10), (T) next));
                this.f108559g = sequenceScope;
                this.f108554b = it;
                this.f108555c = null;
                this.f108556d = null;
                this.f108557e = i12;
                this.f108558f = 1;
                if (sequenceScope.c(itInvoke, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                i10 = i12;
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(SequenceScope<? super R> sequenceScope, Continuation<? super Unit> continuation) {
            return ((a) create(sequenceScope, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Sequences.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "T", "Lkotlin/sequences/SequenceScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "kotlin.sequences.SequencesKt__SequencesKt$ifEmpty$1", f = "Sequences.kt", i = {0, 0, 1, 1}, l = {102, 104}, m = "invokeSuspend", n = {"$this$sequence", "iterator", "$this$sequence", "iterator"}, nl = {104, org.objectweb.asm.w.S1}, s = {"L$0", "L$1", "L$0", "L$1"}, v = 2)
    static final class b<T> extends RestrictedSuspendLambda implements Function2<SequenceScope<? super T>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f108564b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f108565c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private /* synthetic */ Object f108566d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Sequence<T> f108567e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Function0<Sequence<T>> f108568f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(Sequence<? extends T> sequence, Function0<? extends Sequence<? extends T>> function0, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f108567e = sequence;
            this.f108568f = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f108567e, this.f108568f, continuation);
            bVar.f108566d = obj;
            return bVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x003b, code lost:
        
            if (r0.c(r7, r6) == r1) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0050, code lost:
        
            if (r0.d(r7, r6) == r1) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0052, code lost:
        
            return r1;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            SequenceScope sequenceScope = (SequenceScope) this.f108566d;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f108565c;
            if (i10 == 0) {
                ResultKt.n(obj);
                Iterator<? extends T> it = this.f108567e.iterator();
                if (it.hasNext()) {
                    this.f108566d = null;
                    this.f108564b = null;
                    this.f108565c = 1;
                } else {
                    Sequence<T> sequenceInvoke = this.f108568f.invoke();
                    this.f108566d = null;
                    this.f108564b = null;
                    this.f108565c = 2;
                }
            } else {
                if (i10 != 1 && i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(SequenceScope<? super T> sequenceScope, Continuation<? super Unit> continuation) {
            return ((b) create(sequenceScope, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Sequences.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "T", "Lkotlin/sequences/SequenceScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "kotlin.sequences.SequencesKt__SequencesKt$shuffled$1", f = "Sequences.kt", i = {0, 0, 0, 0, 0}, l = {org.objectweb.asm.w.f117701m3}, m = "invokeSuspend", n = {"$this$sequence", "buffer", "last", "value", "j"}, nl = {org.objectweb.asm.w.f117711o3}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
    static final class c<T> extends RestrictedSuspendLambda implements Function2<SequenceScope<? super T>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f108569b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f108570c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f108571d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f108572e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f108573f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private /* synthetic */ Object f108574g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ Sequence<T> f108575h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ Random f108576i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        c(Sequence<? extends T> sequence, Random random, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f108575h = sequence;
            this.f108576i = random;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.f108575h, this.f108576i, continuation);
            cVar.f108574g = obj;
            return cVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List listJ3;
            SequenceScope sequenceScope = (SequenceScope) this.f108574g;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f108573f;
            if (i10 == 0) {
                ResultKt.n(obj);
                listJ3 = SequencesKt___SequencesKt.J3(this.f108575h);
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                listJ3 = (List) this.f108569b;
                ResultKt.n(obj);
            }
            while (!listJ3.isEmpty()) {
                int iM = this.f108576i.m(listJ3.size());
                Object objQ0 = CollectionsKt.Q0(listJ3);
                if (iM < listJ3.size()) {
                    objQ0 = listJ3.set(iM, objQ0);
                }
                this.f108574g = sequenceScope;
                this.f108569b = listJ3;
                this.f108570c = null;
                this.f108571d = null;
                this.f108572e = iM;
                this.f108573f = 1;
                if (sequenceScope.a(objQ0, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(SequenceScope<? super T> sequenceScope, Continuation<? super Unit> continuation) {
            return ((c) create(sequenceScope, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    @SinceKotlin(version = "2.2")
    @InlineOnly
    private static final <T> Sequence<T> A() {
        return kotlin.sequences.b.f108664a;
    }

    @SinceKotlin(version = "2.2")
    @qd.l
    public static <T> Sequence<T> B(T t10) {
        return new SequencesKt__SequencesKt$sequenceOf$$inlined$Sequence$1(t10);
    }

    @qd.l
    public static <T> Sequence<T> C(@qd.l T... elements) {
        Intrinsics.p(elements, "elements");
        return ArraysKt.T5(elements);
    }

    @SinceKotlin(version = "1.4")
    @qd.l
    public static final <T> Sequence<T> D(@qd.l Sequence<? extends T> sequence) {
        Intrinsics.p(sequence, "<this>");
        return E(sequence, Random.f108403a);
    }

    @SinceKotlin(version = "1.4")
    @qd.l
    public static final <T> Sequence<T> E(@qd.l Sequence<? extends T> sequence, @qd.l Random random) {
        Intrinsics.p(sequence, "<this>");
        Intrinsics.p(random, "random");
        return SequencesKt__SequenceBuilderKt.b(new c(sequence, random, null));
    }

    @qd.l
    public static final <T, R> Pair<List<T>, List<R>> F(@qd.l Sequence<? extends Pair<? extends T, ? extends R>> sequence) {
        Intrinsics.p(sequence, "<this>");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Pair<? extends T, ? extends R> pair : sequence) {
            arrayList.add(pair.e());
            arrayList2.add(pair.f());
        }
        return new Pair<>(arrayList, arrayList2);
    }

    public static Object e(Object obj) {
        return obj;
    }

    public static Object f(Object obj) {
        return obj;
    }

    @InlineOnly
    private static final <T> Sequence<T> i(final Function0<? extends Iterator<? extends T>> iterator) {
        Intrinsics.p(iterator, "iterator");
        return new Sequence<T>() { // from class: kotlin.sequences.SequencesKt__SequencesKt$Sequence$1
            @Override // kotlin.sequences.Sequence
            public Iterator<T> iterator() {
                return (Iterator) iterator.invoke();
            }
        };
    }

    @qd.l
    public static <T> Sequence<T> j(@qd.l final Iterator<? extends T> it) {
        Intrinsics.p(it, "<this>");
        return k(new Sequence<T>() { // from class: kotlin.sequences.SequencesKt__SequencesKt$asSequence$$inlined$Sequence$1
            @Override // kotlin.sequences.Sequence
            public Iterator<T> iterator() {
                return it;
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @qd.l
    public static <T> Sequence<T> k(@qd.l Sequence<? extends T> sequence) {
        Intrinsics.p(sequence, "<this>");
        return sequence instanceof ConstrainedOnceSequence ? sequence : new ConstrainedOnceSequence(sequence);
    }

    @qd.l
    public static <T> Sequence<T> l() {
        return kotlin.sequences.b.f108664a;
    }

    @qd.l
    public static final <T, C, R> Sequence<R> m(@qd.l Sequence<? extends T> source, @qd.l Function2<? super Integer, ? super T, ? extends C> transform, @qd.l Function1<? super C, ? extends Iterator<? extends R>> iterator) {
        Intrinsics.p(source, "source");
        Intrinsics.p(transform, "transform");
        Intrinsics.p(iterator, "iterator");
        return SequencesKt__SequenceBuilderKt.b(new a(source, transform, iterator, null));
    }

    @qd.l
    public static final <T> Sequence<T> n(@qd.l Sequence<? extends Sequence<? extends T>> sequence) {
        Intrinsics.p(sequence, "<this>");
        return o(sequence, new g());
    }

    private static final <T, R> Sequence<R> o(Sequence<? extends T> sequence, Function1<? super T, ? extends Iterator<? extends R>> function1) {
        return sequence instanceof TransformingSequence ? ((TransformingSequence) sequence).e(function1) : new FlatteningSequence(sequence, new f0(), function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Iterator p(Sequence it) {
        Intrinsics.p(it, "it");
        return it.iterator();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Iterator q(Iterable it) {
        Intrinsics.p(it, "it");
        return it.iterator();
    }

    private static final Object r(Object obj) {
        return obj;
    }

    @qd.l
    @JvmName(name = "flattenSequenceOfIterable")
    public static final <T> Sequence<T> s(@qd.l Sequence<? extends Iterable<? extends T>> sequence) {
        Intrinsics.p(sequence, "<this>");
        return o(sequence, new h());
    }

    @LowPriorityInOverloadResolution
    @qd.l
    public static <T> Sequence<T> t(@qd.m final T t10, @qd.l Function1<? super T, ? extends T> nextFunction) {
        Intrinsics.p(nextFunction, "nextFunction");
        return t10 == null ? kotlin.sequences.b.f108664a : new GeneratorSequence(new Function0() { // from class: kotlin.sequences.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return t10;
            }
        }, nextFunction);
    }

    @qd.l
    public static <T> Sequence<T> u(@qd.l final Function0<? extends T> nextFunction) {
        Intrinsics.p(nextFunction, "nextFunction");
        return k(new GeneratorSequence(nextFunction, new Function1() { // from class: kotlin.sequences.f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SequencesKt__SequencesKt.w(nextFunction, obj);
            }
        }));
    }

    @qd.l
    public static <T> Sequence<T> v(@qd.l Function0<? extends T> seedFunction, @qd.l Function1<? super T, ? extends T> nextFunction) {
        Intrinsics.p(seedFunction, "seedFunction");
        Intrinsics.p(nextFunction, "nextFunction");
        return new GeneratorSequence(seedFunction, nextFunction);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object w(Function0 function0, Object it) {
        Intrinsics.p(it, "it");
        return function0.invoke();
    }

    private static final Object x(Object obj) {
        return obj;
    }

    @SinceKotlin(version = "1.3")
    @qd.l
    public static final <T> Sequence<T> y(@qd.l Sequence<? extends T> sequence, @qd.l Function0<? extends Sequence<? extends T>> defaultValue) {
        Intrinsics.p(sequence, "<this>");
        Intrinsics.p(defaultValue, "defaultValue");
        return SequencesKt__SequenceBuilderKt.b(new b(sequence, defaultValue, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SinceKotlin(version = "1.3")
    @InlineOnly
    private static final <T> Sequence<T> z(Sequence<? extends T> sequence) {
        return sequence == 0 ? kotlin.sequences.b.f108664a : sequence;
    }
}