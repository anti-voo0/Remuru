package kotlinx.coroutines.flow;

import androidx.compose.foundation.gestures.i3;
import java.util.ArrayList;
import java.util.List;
import kotlin.BuilderInference;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.IndexedValue;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlinx.coroutines.a2;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: Transform.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000N\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\u001aL\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012$\b\u0004\u0010\u0006\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0002H\u0086\b¢\u0006\u0004\b\u0007\u0010\b\u001aL\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012$\b\u0004\u0010\u0006\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0002H\u0086\b¢\u0006\u0004\b\t\u0010\b\u001a&\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0006\b\u0000\u0010\n\u0018\u0001*\u0006\u0012\u0002\b\u00030\u0001H\u0086\b¢\u0006\u0004\b\u000b\u0010\f\u001a3\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\b\b\u0000\u0010\n*\u00020\u0005*\u0006\u0012\u0002\b\u00030\u00012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\r¢\u0006\u0004\b\u000f\u0010\u0010\u001a)\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\b\b\u0000\u0010\u0000*\u00020\u0005*\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0001¢\u0006\u0004\b\u0011\u0010\f\u001aa\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00010\u0001\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\n*\b\u0012\u0004\u0012\u00028\u00000\u000123\b\u0004\u0010\u0015\u001a-\b\u0001\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0002H\u0086\b¢\u0006\u0004\b\u0016\u0010\b\u001ag\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00010\u0001\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\n*\u00020\u0005*\b\u0012\u0004\u0012\u00028\u00000\u000125\b\u0004\u0010\u0015\u001a/\b\u0001\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0002H\u0086\b¢\u0006\u0004\b\u0017\u0010\b\u001a)\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00180\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u0019\u0010\f\u001aG\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\"\u0010\u001b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0002¢\u0006\u0004\b\u001c\u0010\b\u001a{\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00010\u0001\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\n*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u001d\u001a\u00028\u00012H\b\u0001\u0010 \u001aB\b\u0001\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u001f\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u001e¢\u0006\u0004\b!\u0010\"\u001a{\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00010\u0001\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\n*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u001d\u001a\u00028\u00012H\b\u0001\u0010 \u001aB\b\u0001\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u001f\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u001e¢\u0006\u0004\b#\u0010\"\u001ak\u0010$\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012F\u0010 \u001aB\b\u0001\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u001f\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u001e¢\u0006\u0004\b$\u0010%\u001a3\u0010)\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000(0\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010'\u001a\u00020&H\u0007¢\u0006\u0004\b)\u0010*¨\u0006+"}, d2 = {"T", "Lkotlinx/coroutines/flow/i;", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "", "predicate", "b", "(Lkotlinx/coroutines/flow/i;Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/flow/i;", "e", "R", "c", "(Lkotlinx/coroutines/flow/i;)Lkotlinx/coroutines/flow/i;", "Lkotlin/reflect/KClass;", "klass", "d", "(Lkotlinx/coroutines/flow/i;Lkotlin/reflect/KClass;)Lkotlinx/coroutines/flow/i;", "f", "Lkotlin/ParameterName;", "name", "value", "transform", "g", "h", "Lkotlin/collections/IndexedValue;", "m", "", "action", "i", "initial", "Lkotlin/Function3;", "accumulator", "operation", "l", "(Lkotlinx/coroutines/flow/i;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;)Lkotlinx/coroutines/flow/i;", "j", "k", "(Lkotlinx/coroutines/flow/i;Lkotlin/jvm/functions/Function3;)Lkotlinx/coroutines/flow/i;", "", "size", "", "a", "(Lkotlinx/coroutines/flow/i;I)Lkotlinx/coroutines/flow/i;", "kotlinx-coroutines-core"}, k = 5, mv = {2, 0, 0}, xi = 48, xs = "kotlinx/coroutines/flow/FlowKt")
@SourceDebugExtension({"SMAP\nTransform.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 3 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,167:1\n17#1:174\n19#1:178\n17#1:179\n19#1:183\n46#2:168\n51#2:170\n46#2:171\n51#2:173\n46#2:175\n51#2:177\n46#2:180\n51#2:182\n46#2:184\n51#2:186\n46#2:187\n51#2:189\n46#2:190\n51#2:192\n46#2:194\n51#2:196\n105#3:169\n105#3:172\n105#3:176\n105#3:181\n105#3:185\n105#3:188\n105#3:191\n105#3:193\n105#3:195\n105#3:197\n105#3:198\n105#3:200\n1#4:199\n*S KotlinDebug\n*F\n+ 1 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n*L\n32#1:174\n32#1:178\n37#1:179\n37#1:183\n17#1:168\n17#1:170\n24#1:171\n24#1:173\n32#1:175\n32#1:177\n37#1:180\n37#1:182\n42#1:184\n42#1:186\n49#1:187\n49#1:189\n56#1:190\n56#1:192\n74#1:194\n74#1:196\n17#1:169\n24#1:172\n32#1:176\n37#1:181\n42#1:185\n49#1:188\n56#1:191\n64#1:193\n74#1:195\n101#1:197\n121#1:198\n152#1:200\n*E\n"})
public final /* synthetic */ class e0 {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/flow/internal/x$a", "Lkotlinx/coroutines/flow/i;", "Lkotlinx/coroutines/flow/j;", "collector", "", "collect", "(Lkotlinx/coroutines/flow/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,108:1\n153#2,12:109\n165#2:122\n1#3:121\n*E\n"})
    public static final class a<T> implements kotlinx.coroutines.flow.i<List<? extends T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.flow.i f109555a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f109556b;

        /* JADX INFO: renamed from: kotlinx.coroutines.flow.e0$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__TransformKt$chunked$$inlined$unsafeFlow$1", f = "Transform.kt", i = {0, 0}, l = {org.objectweb.asm.w.W1, 120}, m = "collect", n = {"$this$chunked_u24lambda_u2413", "result"}, s = {"L$0", "L$1"})
        public static final class C1168a extends ContinuationImpl {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            /* synthetic */ Object f109557a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f109558b;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            Object f109560d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            Object f109561e;

            public C1168a(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f109557a = obj;
                this.f109558b |= Integer.MIN_VALUE;
                return a.this.collect(null, this);
            }
        }

        public a(kotlinx.coroutines.flow.i iVar, int i10) {
            this.f109555a = iVar;
            this.f109556b = i10;
        }

        /* JADX WARN: Code restructure failed: missing block: B:23:0x006b, code lost:
        
            if (r2.emit(r8, r0) == r1) goto L24;
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.i
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Object collect(kotlinx.coroutines.flow.j<? super List<? extends T>> jVar, Continuation<? super Unit> continuation) throws Throwable {
            C1168a c1168a;
            kotlinx.coroutines.flow.j jVar2;
            Ref.ObjectRef objectRef;
            if (continuation instanceof C1168a) {
                c1168a = (C1168a) continuation;
                int i10 = c1168a.f109558b;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c1168a.f109558b = i10 - Integer.MIN_VALUE;
                } else {
                    c1168a = new C1168a(continuation);
                }
            }
            Object obj = c1168a.f109557a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = c1168a.f109558b;
            if (i11 == 0) {
                Ref.ObjectRef objectRefA = i3.a(obj);
                kotlinx.coroutines.flow.i iVar = this.f109555a;
                b bVar = new b(objectRefA, this.f109556b, jVar);
                c1168a.f109560d = jVar;
                c1168a.f109561e = objectRefA;
                c1168a.f109558b = 1;
                if (iVar.collect(bVar, c1168a) != coroutineSingletons) {
                    jVar2 = jVar;
                    objectRef = objectRefA;
                }
                return coroutineSingletons;
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                return Unit.f107790a;
            }
            objectRef = (Ref.ObjectRef) c1168a.f109561e;
            jVar2 = (kotlinx.coroutines.flow.j) c1168a.f109560d;
            ResultKt.n(obj);
            ArrayList arrayList = (ArrayList) objectRef.f108336a;
            if (arrayList != null) {
                c1168a.f109560d = null;
                c1168a.f109561e = null;
                c1168a.f109558b = 2;
            }
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: Transform.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTransform.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt$chunked$2$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,167:1\n1#2:168\n*E\n"})
    static final class b<T> implements kotlinx.coroutines.flow.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef<ArrayList<T>> f109562a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f109563b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.flow.j<List<? extends T>> f109564c;

        /* JADX INFO: compiled from: Transform.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__TransformKt$chunked$2$1", f = "Transform.kt", i = {0}, l = {org.objectweb.asm.w.T2}, m = "emit", n = {"this"}, s = {"L$0"})
        static final class a extends ContinuationImpl {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f109565a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f109566b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ b<T> f109567c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            int f109568d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(b<? super T> bVar, Continuation<? super a> continuation) {
                super(continuation);
                this.f109567c = bVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f109566b = obj;
                this.f109568d |= Integer.MIN_VALUE;
                return this.f109567c.emit(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        b(Ref.ObjectRef<ArrayList<T>> objectRef, int i10, kotlinx.coroutines.flow.j<? super List<? extends T>> jVar) {
            this.f109562a = objectRef;
            this.f109563b = i10;
            this.f109564c = jVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.j
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object emit(T t10, Continuation<? super Unit> continuation) throws Throwable {
            a aVar;
            b<T> bVar;
            if (continuation instanceof a) {
                aVar = (a) continuation;
                int i10 = aVar.f109568d;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    aVar.f109568d = i10 - Integer.MIN_VALUE;
                } else {
                    aVar = new a(this, continuation);
                }
            }
            Object obj = aVar.f109566b;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = aVar.f109568d;
            if (i11 == 0) {
                ResultKt.n(obj);
                ArrayList arrayList = (ArrayList) this.f109562a.f108336a;
                if (arrayList == null) {
                    arrayList = new ArrayList(this.f109563b);
                    this.f109562a.f108336a = arrayList;
                }
                arrayList.add(t10);
                if (arrayList.size() == this.f109563b) {
                    kotlinx.coroutines.flow.j<List<? extends T>> jVar = this.f109564c;
                    aVar.f109565a = this;
                    aVar.f109568d = 1;
                    if (jVar.emit(arrayList, aVar) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    bVar = this;
                }
                return Unit.f107790a;
            }
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bVar = (b) aVar.f109565a;
            ResultKt.n(obj);
            bVar.f109562a.f108336a = null;
            return Unit.f107790a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b¸\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/i;", "Lkotlinx/coroutines/flow/j;", "collector", "", "collect", "(Lkotlinx/coroutines/flow/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/w$g", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class c<T> implements kotlinx.coroutines.flow.i<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.flow.i f109569a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2 f109570b;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
        public static final class a extends ContinuationImpl {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            /* synthetic */ Object f109571a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f109572b;

            public a(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f109571a = obj;
                this.f109572b |= Integer.MIN_VALUE;
                return c.this.collect(null, this);
            }
        }

        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n*L\n1#1,49:1\n18#2,2:50\n*E\n"})
        public static final class b<T> implements kotlinx.coroutines.flow.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ kotlinx.coroutines.flow.j f109574a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Function2 f109575b;

            @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
            @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__TransformKt$filter$$inlined$unsafeTransform$1$2", f = "Transform.kt", i = {0, 0}, l = {50, 50}, m = "emit", n = {"value", "$this$filter_u24lambda_u240"}, s = {"L$0", "L$1"})
            public static final class a extends ContinuationImpl {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                /* synthetic */ Object f109576a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                int f109577b;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                Object f109579d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                Object f109580e;

                public a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f109576a = obj;
                    this.f109577b |= Integer.MIN_VALUE;
                    return b.this.emit(null, this);
                }
            }

            public b(kotlinx.coroutines.flow.j jVar, Function2 function2) {
                this.f109574a = jVar;
                this.f109575b = function2;
            }

            public final Object a(Object obj, Continuation continuation) {
                new a(continuation);
                kotlinx.coroutines.flow.j jVar = this.f109574a;
                if (((Boolean) this.f109575b.invoke(obj, continuation)).booleanValue()) {
                    jVar.emit(obj, continuation);
                }
                return Unit.f107790a;
            }

            /* JADX WARN: Code restructure failed: missing block: B:23:0x0067, code lost:
            
                if (r7.emit(r2, r0) == r1) goto L24;
             */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // kotlinx.coroutines.flow.j
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object emit(T t10, Continuation<? super Unit> continuation) throws Throwable {
                a aVar;
                Object obj;
                kotlinx.coroutines.flow.j jVar;
                if (continuation instanceof a) {
                    aVar = (a) continuation;
                    int i10 = aVar.f109577b;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        aVar.f109577b = i10 - Integer.MIN_VALUE;
                    } else {
                        aVar = new a(continuation);
                    }
                }
                Object obj2 = aVar.f109576a;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i11 = aVar.f109577b;
                if (i11 == 0) {
                    ResultKt.n(obj2);
                    kotlinx.coroutines.flow.j jVar2 = this.f109574a;
                    Function2 function2 = this.f109575b;
                    aVar.f109579d = t10;
                    aVar.f109580e = jVar2;
                    aVar.f109577b = 1;
                    Object objInvoke = function2.invoke(t10, aVar);
                    if (objInvoke != coroutineSingletons) {
                        obj = t10;
                        jVar = jVar2;
                        obj2 = objInvoke;
                    }
                    return coroutineSingletons;
                }
                if (i11 != 1) {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj2);
                    return Unit.f107790a;
                }
                kotlinx.coroutines.flow.j jVar3 = (kotlinx.coroutines.flow.j) aVar.f109580e;
                obj = aVar.f109579d;
                ResultKt.n(obj2);
                jVar = jVar3;
                if (((Boolean) obj2).booleanValue()) {
                    aVar.f109579d = null;
                    aVar.f109580e = null;
                    aVar.f109577b = 2;
                }
                return Unit.f107790a;
            }
        }

        public c(kotlinx.coroutines.flow.i iVar, Function2 function2) {
            this.f109569a = iVar;
            this.f109570b = function2;
        }

        public Object c(kotlinx.coroutines.flow.j jVar, Continuation continuation) {
            new a(continuation);
            this.f109569a.collect(new b(jVar, this.f109570b), continuation);
            return Unit.f107790a;
        }

        @Override // kotlinx.coroutines.flow.i
        public Object collect(kotlinx.coroutines.flow.j jVar, Continuation continuation) {
            Object objCollect = this.f109569a.collect(new b(jVar, this.f109570b), continuation);
            return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b¸\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/i;", "Lkotlinx/coroutines/flow/j;", "collector", "", "collect", "(Lkotlinx/coroutines/flow/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/e0$c", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class d implements kotlinx.coroutines.flow.i<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.flow.i f109581a;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
        public static final class a extends ContinuationImpl {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            /* synthetic */ Object f109582a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f109583b;

            public a(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f109582a = obj;
                this.f109583b |= Integer.MIN_VALUE;
                d.this.getClass();
                Intrinsics.P();
                throw null;
            }
        }

        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n*L\n1#1,49:1\n18#2:50\n32#2:51\n19#2:52\n*E\n"})
        public static final class b<T> implements kotlinx.coroutines.flow.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ kotlinx.coroutines.flow.j f109585a;

            @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
            @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__TransformKt$filterIsInstance$$inlined$filter$1$2", f = "Transform.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
            public static final class a extends ContinuationImpl {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                /* synthetic */ Object f109586a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                int f109587b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                Object f109588c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                Object f109589d;

                public a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f109586a = obj;
                    this.f109587b |= Integer.MIN_VALUE;
                    return b.this.emit(null, this);
                }
            }

            public b(kotlinx.coroutines.flow.j jVar) {
                this.f109585a = jVar;
            }

            public final Object a(Object obj, Continuation continuation) {
                new a(continuation);
                Intrinsics.P();
                throw null;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // kotlinx.coroutines.flow.j
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object emit(Object obj, Continuation continuation) throws Throwable {
                a aVar;
                if (continuation instanceof a) {
                    aVar = (a) continuation;
                    int i10 = aVar.f109587b;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        aVar.f109587b = i10 - Integer.MIN_VALUE;
                    } else {
                        aVar = new a(continuation);
                    }
                }
                Object obj2 = aVar.f109586a;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i11 = aVar.f109587b;
                if (i11 == 0) {
                    ResultKt.n(obj2);
                    Intrinsics.P();
                    throw null;
                }
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj2);
                return Unit.f107790a;
            }
        }

        public d(kotlinx.coroutines.flow.i iVar) {
            this.f109581a = iVar;
        }

        public Object c(kotlinx.coroutines.flow.j jVar, Continuation continuation) {
            new a(continuation);
            Intrinsics.P();
            throw null;
        }

        @Override // kotlinx.coroutines.flow.i
        public Object collect(kotlinx.coroutines.flow.j<? super Object> jVar, Continuation continuation) {
            Intrinsics.P();
            throw null;
        }
    }

    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b¸\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/i;", "Lkotlinx/coroutines/flow/j;", "collector", "", "collect", "(Lkotlinx/coroutines/flow/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/e0$c", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class e implements kotlinx.coroutines.flow.i<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.flow.i f109591a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ KClass f109592b;

        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n*L\n1#1,49:1\n18#2:50\n37#2:51\n19#2:52\n*E\n"})
        public static final class a<T> implements kotlinx.coroutines.flow.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ kotlinx.coroutines.flow.j f109593a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ KClass f109594b;

            /* JADX INFO: renamed from: kotlinx.coroutines.flow.e0$e$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__TransformKt$filterIsInstance$$inlined$filter$2$2", f = "Transform.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
            public static final class C1169a extends ContinuationImpl {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                /* synthetic */ Object f109595a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                int f109596b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                Object f109597c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                Object f109598d;

                public C1169a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f109595a = obj;
                    this.f109596b |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(kotlinx.coroutines.flow.j jVar, KClass kClass) {
                this.f109593a = jVar;
                this.f109594b = kClass;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // kotlinx.coroutines.flow.j
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object emit(Object obj, Continuation continuation) throws Throwable {
                C1169a c1169a;
                if (continuation instanceof C1169a) {
                    c1169a = (C1169a) continuation;
                    int i10 = c1169a.f109596b;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c1169a.f109596b = i10 - Integer.MIN_VALUE;
                    } else {
                        c1169a = new C1169a(continuation);
                    }
                }
                Object obj2 = c1169a.f109595a;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i11 = c1169a.f109596b;
                if (i11 == 0) {
                    ResultKt.n(obj2);
                    kotlinx.coroutines.flow.j jVar = this.f109593a;
                    if (this.f109594b.M(obj)) {
                        c1169a.f109596b = 1;
                        if (jVar.emit(obj, c1169a) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj2);
                }
                return Unit.f107790a;
            }
        }

        public e(kotlinx.coroutines.flow.i iVar, KClass kClass) {
            this.f109591a = iVar;
            this.f109592b = kClass;
        }

        @Override // kotlinx.coroutines.flow.i
        public Object collect(kotlinx.coroutines.flow.j<? super Object> jVar, Continuation continuation) {
            Object objCollect = this.f109591a.collect(new a(jVar, this.f109592b), continuation);
            return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.f107790a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b¸\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/i;", "Lkotlinx/coroutines/flow/j;", "collector", "", "collect", "(Lkotlinx/coroutines/flow/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/w$g", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class f<T> implements kotlinx.coroutines.flow.i<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.flow.i f109600a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2 f109601b;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
        public static final class a extends ContinuationImpl {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            /* synthetic */ Object f109602a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f109603b;

            public a(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f109602a = obj;
                this.f109603b |= Integer.MIN_VALUE;
                return f.this.collect(null, this);
            }
        }

        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n*L\n1#1,49:1\n25#2,2:50\n*E\n"})
        public static final class b<T> implements kotlinx.coroutines.flow.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ kotlinx.coroutines.flow.j f109605a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Function2 f109606b;

            @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
            @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__TransformKt$filterNot$$inlined$unsafeTransform$1$2", f = "Transform.kt", i = {0, 0}, l = {50, 50}, m = "emit", n = {"value", "$this$filterNot_u24lambda_u241"}, s = {"L$0", "L$1"})
            public static final class a extends ContinuationImpl {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                /* synthetic */ Object f109607a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                int f109608b;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                Object f109610d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                Object f109611e;

                public a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f109607a = obj;
                    this.f109608b |= Integer.MIN_VALUE;
                    return b.this.emit(null, this);
                }
            }

            public b(kotlinx.coroutines.flow.j jVar, Function2 function2) {
                this.f109605a = jVar;
                this.f109606b = function2;
            }

            public final Object a(Object obj, Continuation continuation) {
                new a(continuation);
                kotlinx.coroutines.flow.j jVar = this.f109605a;
                if (!((Boolean) this.f109606b.invoke(obj, continuation)).booleanValue()) {
                    jVar.emit(obj, continuation);
                }
                return Unit.f107790a;
            }

            /* JADX WARN: Code restructure failed: missing block: B:23:0x0067, code lost:
            
                if (r7.emit(r2, r0) == r1) goto L24;
             */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // kotlinx.coroutines.flow.j
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object emit(T t10, Continuation<? super Unit> continuation) throws Throwable {
                a aVar;
                Object obj;
                kotlinx.coroutines.flow.j jVar;
                if (continuation instanceof a) {
                    aVar = (a) continuation;
                    int i10 = aVar.f109608b;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        aVar.f109608b = i10 - Integer.MIN_VALUE;
                    } else {
                        aVar = new a(continuation);
                    }
                }
                Object obj2 = aVar.f109607a;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i11 = aVar.f109608b;
                if (i11 == 0) {
                    ResultKt.n(obj2);
                    kotlinx.coroutines.flow.j jVar2 = this.f109605a;
                    Function2 function2 = this.f109606b;
                    aVar.f109610d = t10;
                    aVar.f109611e = jVar2;
                    aVar.f109608b = 1;
                    Object objInvoke = function2.invoke(t10, aVar);
                    if (objInvoke != coroutineSingletons) {
                        obj = t10;
                        jVar = jVar2;
                        obj2 = objInvoke;
                    }
                    return coroutineSingletons;
                }
                if (i11 != 1) {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj2);
                    return Unit.f107790a;
                }
                kotlinx.coroutines.flow.j jVar3 = (kotlinx.coroutines.flow.j) aVar.f109611e;
                obj = aVar.f109610d;
                ResultKt.n(obj2);
                jVar = jVar3;
                if (!((Boolean) obj2).booleanValue()) {
                    aVar.f109610d = null;
                    aVar.f109611e = null;
                    aVar.f109608b = 2;
                }
                return Unit.f107790a;
            }
        }

        public f(kotlinx.coroutines.flow.i iVar, Function2 function2) {
            this.f109600a = iVar;
            this.f109601b = function2;
        }

        public Object c(kotlinx.coroutines.flow.j jVar, Continuation continuation) {
            new a(continuation);
            this.f109600a.collect(new b(jVar, this.f109601b), continuation);
            return Unit.f107790a;
        }

        @Override // kotlinx.coroutines.flow.i
        public Object collect(kotlinx.coroutines.flow.j jVar, Continuation continuation) {
            Object objCollect = this.f109600a.collect(new b(jVar, this.f109601b), continuation);
            return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.f107790a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b¸\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/i;", "Lkotlinx/coroutines/flow/j;", "collector", "", "collect", "(Lkotlinx/coroutines/flow/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/w$g", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class g<T> implements kotlinx.coroutines.flow.i<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.flow.i f109612a;

        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n*L\n1#1,49:1\n43#2,2:50\n*E\n"})
        public static final class a<T> implements kotlinx.coroutines.flow.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ kotlinx.coroutines.flow.j f109613a;

            /* JADX INFO: renamed from: kotlinx.coroutines.flow.e0$g$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__TransformKt$filterNotNull$$inlined$unsafeTransform$1$2", f = "Transform.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
            public static final class C1170a extends ContinuationImpl {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                /* synthetic */ Object f109614a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                int f109615b;

                public C1170a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f109614a = obj;
                    this.f109615b |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(kotlinx.coroutines.flow.j jVar) {
                this.f109613a = jVar;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // kotlinx.coroutines.flow.j
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object emit(T t10, Continuation<? super Unit> continuation) throws Throwable {
                C1170a c1170a;
                if (continuation instanceof C1170a) {
                    c1170a = (C1170a) continuation;
                    int i10 = c1170a.f109615b;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c1170a.f109615b = i10 - Integer.MIN_VALUE;
                    } else {
                        c1170a = new C1170a(continuation);
                    }
                }
                Object obj = c1170a.f109614a;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i11 = c1170a.f109615b;
                if (i11 == 0) {
                    ResultKt.n(obj);
                    kotlinx.coroutines.flow.j jVar = this.f109613a;
                    if (t10 != null) {
                        c1170a.f109615b = 1;
                        if (jVar.emit(t10, c1170a) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                }
                return Unit.f107790a;
            }
        }

        public g(kotlinx.coroutines.flow.i iVar) {
            this.f109612a = iVar;
        }

        @Override // kotlinx.coroutines.flow.i
        public Object collect(kotlinx.coroutines.flow.j jVar, Continuation continuation) {
            Object objCollect = this.f109612a.collect(new a(jVar), continuation);
            return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.f107790a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b¸\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/i;", "Lkotlinx/coroutines/flow/j;", "collector", "", "collect", "(Lkotlinx/coroutines/flow/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/w$g", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class h<R> implements kotlinx.coroutines.flow.i<R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.flow.i f109617a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2 f109618b;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
        public static final class a extends ContinuationImpl {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            /* synthetic */ Object f109619a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f109620b;

            public a(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f109619a = obj;
                this.f109620b |= Integer.MIN_VALUE;
                return h.this.collect(null, this);
            }
        }

        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n*L\n1#1,49:1\n50#2:50\n*E\n"})
        public static final class b<T> implements kotlinx.coroutines.flow.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ kotlinx.coroutines.flow.j f109622a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Function2 f109623b;

            @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
            @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2", f = "Transform.kt", i = {}, l = {50, 50}, m = "emit", n = {}, s = {})
            public static final class a extends ContinuationImpl {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                /* synthetic */ Object f109624a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                int f109625b;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                Object f109627d;

                public a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f109624a = obj;
                    this.f109625b |= Integer.MIN_VALUE;
                    return b.this.emit(null, this);
                }
            }

            public b(kotlinx.coroutines.flow.j jVar, Function2 function2) {
                this.f109622a = jVar;
                this.f109623b = function2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public final Object a(Object obj, Continuation continuation) {
                new a(continuation);
                this.f109622a.emit(this.f109623b.invoke(obj, continuation), continuation);
                return Unit.f107790a;
            }

            /* JADX WARN: Code restructure failed: missing block: B:21:0x0058, code lost:
            
                if (r7.emit(r8, r0) == r1) goto L22;
             */
            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // kotlinx.coroutines.flow.j
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object emit(T t10, Continuation<? super Unit> continuation) throws Throwable {
                a aVar;
                kotlinx.coroutines.flow.j jVar;
                if (continuation instanceof a) {
                    aVar = (a) continuation;
                    int i10 = aVar.f109625b;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        aVar.f109625b = i10 - Integer.MIN_VALUE;
                    } else {
                        aVar = new a(continuation);
                    }
                }
                Object obj = aVar.f109624a;
                Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i11 = aVar.f109625b;
                if (i11 == 0) {
                    ResultKt.n(obj);
                    kotlinx.coroutines.flow.j jVar2 = this.f109622a;
                    Function2 function2 = this.f109623b;
                    aVar.f109627d = jVar2;
                    aVar.f109625b = 1;
                    Object objInvoke = function2.invoke(t10, aVar);
                    if (objInvoke != obj2) {
                        obj = objInvoke;
                        jVar = jVar2;
                    }
                    return obj2;
                }
                if (i11 != 1) {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                    return Unit.f107790a;
                }
                kotlinx.coroutines.flow.j jVar3 = (kotlinx.coroutines.flow.j) aVar.f109627d;
                ResultKt.n(obj);
                jVar = jVar3;
                aVar.f109627d = null;
                aVar.f109625b = 2;
            }
        }

        public h(kotlinx.coroutines.flow.i iVar, Function2 function2) {
            this.f109617a = iVar;
            this.f109618b = function2;
        }

        public Object c(kotlinx.coroutines.flow.j jVar, Continuation continuation) {
            new a(continuation);
            this.f109617a.collect(new b(jVar, this.f109618b), continuation);
            return Unit.f107790a;
        }

        @Override // kotlinx.coroutines.flow.i
        public Object collect(kotlinx.coroutines.flow.j jVar, Continuation continuation) {
            Object objCollect = this.f109617a.collect(new b(jVar, this.f109618b), continuation);
            return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.f107790a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b¸\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/i;", "Lkotlinx/coroutines/flow/j;", "collector", "", "collect", "(Lkotlinx/coroutines/flow/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/w$g", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class i<R> implements kotlinx.coroutines.flow.i<R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.flow.i f109628a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2 f109629b;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
        public static final class a extends ContinuationImpl {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            /* synthetic */ Object f109630a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f109631b;

            public a(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f109630a = obj;
                this.f109631b |= Integer.MIN_VALUE;
                return i.this.collect(null, this);
            }
        }

        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n*L\n1#1,49:1\n57#2,2:50\n*E\n"})
        public static final class b<T> implements kotlinx.coroutines.flow.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ kotlinx.coroutines.flow.j f109633a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Function2 f109634b;

            @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
            @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__TransformKt$mapNotNull$$inlined$unsafeTransform$1$2", f = "Transform.kt", i = {0}, l = {50, 51}, m = "emit", n = {"$this$mapNotNull_u24lambda_u246"}, s = {"L$0"})
            public static final class a extends ContinuationImpl {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                /* synthetic */ Object f109635a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                int f109636b;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                Object f109638d;

                public a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f109635a = obj;
                    this.f109636b |= Integer.MIN_VALUE;
                    return b.this.emit(null, this);
                }
            }

            public b(kotlinx.coroutines.flow.j jVar, Function2 function2) {
                this.f109633a = jVar;
                this.f109634b = function2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public final Object a(Object obj, Continuation continuation) {
                new a(continuation);
                kotlinx.coroutines.flow.j jVar = this.f109633a;
                Object objInvoke = this.f109634b.invoke(obj, continuation);
                if (objInvoke != null) {
                    jVar.emit(objInvoke, continuation);
                }
                return Unit.f107790a;
            }

            /* JADX WARN: Code restructure failed: missing block: B:23:0x005b, code lost:
            
                if (r7.emit(r8, r0) == r1) goto L24;
             */
            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // kotlinx.coroutines.flow.j
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object emit(T t10, Continuation<? super Unit> continuation) throws Throwable {
                a aVar;
                kotlinx.coroutines.flow.j jVar;
                if (continuation instanceof a) {
                    aVar = (a) continuation;
                    int i10 = aVar.f109636b;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        aVar.f109636b = i10 - Integer.MIN_VALUE;
                    } else {
                        aVar = new a(continuation);
                    }
                }
                Object obj = aVar.f109635a;
                Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i11 = aVar.f109636b;
                if (i11 == 0) {
                    ResultKt.n(obj);
                    kotlinx.coroutines.flow.j jVar2 = this.f109633a;
                    Function2 function2 = this.f109634b;
                    aVar.f109638d = jVar2;
                    aVar.f109636b = 1;
                    Object objInvoke = function2.invoke(t10, aVar);
                    if (objInvoke != obj2) {
                        obj = objInvoke;
                        jVar = jVar2;
                    }
                    return obj2;
                }
                if (i11 != 1) {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                    return Unit.f107790a;
                }
                kotlinx.coroutines.flow.j jVar3 = (kotlinx.coroutines.flow.j) aVar.f109638d;
                ResultKt.n(obj);
                jVar = jVar3;
                if (obj != null) {
                    aVar.f109638d = null;
                    aVar.f109636b = 2;
                }
                return Unit.f107790a;
            }
        }

        public i(kotlinx.coroutines.flow.i iVar, Function2 function2) {
            this.f109628a = iVar;
            this.f109629b = function2;
        }

        public Object c(kotlinx.coroutines.flow.j jVar, Continuation continuation) {
            new a(continuation);
            this.f109628a.collect(new b(jVar, this.f109629b), continuation);
            return Unit.f107790a;
        }

        @Override // kotlinx.coroutines.flow.i
        public Object collect(kotlinx.coroutines.flow.j jVar, Continuation continuation) {
            Object objCollect = this.f109628a.collect(new b(jVar, this.f109629b), continuation);
            return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.f107790a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b¸\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/i;", "Lkotlinx/coroutines/flow/j;", "collector", "", "collect", "(Lkotlinx/coroutines/flow/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/w$g", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class j<T> implements kotlinx.coroutines.flow.i<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.flow.i f109639a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2 f109640b;

        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n*L\n1#1,49:1\n75#2,2:50\n*E\n"})
        public static final class a<T> implements kotlinx.coroutines.flow.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ kotlinx.coroutines.flow.j f109641a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Function2 f109642b;

            /* JADX INFO: renamed from: kotlinx.coroutines.flow.e0$j$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1$2", f = "Transform.kt", i = {0, 0}, l = {50, 51}, m = "emit", n = {"value", "$this$onEach_u24lambda_u248"}, s = {"L$0", "L$1"})
            public static final class C1171a extends ContinuationImpl {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                /* synthetic */ Object f109643a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                int f109644b;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                Object f109646d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                Object f109647e;

                public C1171a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f109643a = obj;
                    this.f109644b |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(kotlinx.coroutines.flow.j jVar, Function2 function2) {
                this.f109641a = jVar;
                this.f109642b = function2;
            }

            /* JADX WARN: Code restructure failed: missing block: B:21:0x005d, code lost:
            
                if (r6.emit(r2, r0) == r1) goto L22;
             */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // kotlinx.coroutines.flow.j
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object emit(T t10, Continuation<? super Unit> continuation) throws Throwable {
                C1171a c1171a;
                Object obj;
                kotlinx.coroutines.flow.j jVar;
                if (continuation instanceof C1171a) {
                    c1171a = (C1171a) continuation;
                    int i10 = c1171a.f109644b;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c1171a.f109644b = i10 - Integer.MIN_VALUE;
                    } else {
                        c1171a = new C1171a(continuation);
                    }
                }
                Object obj2 = c1171a.f109643a;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i11 = c1171a.f109644b;
                if (i11 == 0) {
                    ResultKt.n(obj2);
                    kotlinx.coroutines.flow.j jVar2 = this.f109641a;
                    Function2 function2 = this.f109642b;
                    c1171a.f109646d = t10;
                    c1171a.f109647e = jVar2;
                    c1171a.f109644b = 1;
                    if (function2.invoke(t10, c1171a) != coroutineSingletons) {
                        obj = t10;
                        jVar = jVar2;
                    }
                    return coroutineSingletons;
                }
                if (i11 != 1) {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj2);
                    return Unit.f107790a;
                }
                kotlinx.coroutines.flow.j jVar3 = (kotlinx.coroutines.flow.j) c1171a.f109647e;
                obj = c1171a.f109646d;
                ResultKt.n(obj2);
                jVar = jVar3;
                c1171a.f109646d = null;
                c1171a.f109647e = null;
                c1171a.f109644b = 2;
            }
        }

        public j(kotlinx.coroutines.flow.i iVar, Function2 function2) {
            this.f109639a = iVar;
            this.f109640b = function2;
        }

        @Override // kotlinx.coroutines.flow.i
        public Object collect(kotlinx.coroutines.flow.j jVar, Continuation continuation) {
            Object objCollect = this.f109639a.collect(new a(jVar, this.f109640b), continuation);
            return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.f107790a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/flow/internal/x$a", "Lkotlinx/coroutines/flow/i;", "Lkotlinx/coroutines/flow/j;", "collector", "", "collect", "(Lkotlinx/coroutines/flow/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n*L\n1#1,108:1\n102#2,7:109\n*E\n"})
    public static final class k<R> implements kotlinx.coroutines.flow.i<R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f109648a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.flow.i f109649b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function3 f109650c;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__TransformKt$runningFold$$inlined$unsafeFlow$1", f = "Transform.kt", i = {0, 0, 0}, l = {org.objectweb.asm.w.W1, org.objectweb.asm.w.X1}, m = "collect", n = {"this", "$this$runningFold_u24lambda_u249", "accumulator"}, s = {"L$0", "L$1", "L$2"})
        public static final class a extends ContinuationImpl {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            /* synthetic */ Object f109651a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f109652b;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            Object f109654d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            Object f109655e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            Object f109656f;

            public a(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f109651a = obj;
                this.f109652b |= Integer.MIN_VALUE;
                return k.this.collect(null, this);
            }
        }

        public k(Object obj, kotlinx.coroutines.flow.i iVar, Function3 function3) {
            this.f109648a = obj;
            this.f109649b = iVar;
            this.f109650c = function3;
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x0072, code lost:
        
            if (r8.collect(r5, r0) == r1) goto L22;
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.i
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Object collect(kotlinx.coroutines.flow.j<? super R> jVar, Continuation<? super Unit> continuation) throws Throwable {
            a aVar;
            k<R> kVar;
            kotlinx.coroutines.flow.j jVar2;
            Ref.ObjectRef objectRef;
            if (continuation instanceof a) {
                aVar = (a) continuation;
                int i10 = aVar.f109652b;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    aVar.f109652b = i10 - Integer.MIN_VALUE;
                } else {
                    aVar = new a(continuation);
                }
            }
            Object obj = aVar.f109651a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = aVar.f109652b;
            if (i11 == 0) {
                Ref.ObjectRef objectRefA = i3.a(obj);
                Object obj2 = this.f109648a;
                objectRefA.f108336a = obj2;
                aVar.f109654d = this;
                aVar.f109655e = jVar;
                aVar.f109656f = objectRefA;
                aVar.f109652b = 1;
                if (jVar.emit(obj2, aVar) != coroutineSingletons) {
                    kVar = this;
                    jVar2 = jVar;
                    objectRef = objectRefA;
                }
                return coroutineSingletons;
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                return Unit.f107790a;
            }
            objectRef = (Ref.ObjectRef) aVar.f109656f;
            kotlinx.coroutines.flow.j jVar3 = (kotlinx.coroutines.flow.j) aVar.f109655e;
            kVar = (k) aVar.f109654d;
            ResultKt.n(obj);
            jVar2 = jVar3;
            kotlinx.coroutines.flow.i iVar = kVar.f109649b;
            l lVar = new l(objectRef, kVar.f109650c, jVar2);
            aVar.f109654d = null;
            aVar.f109655e = null;
            aVar.f109656f = null;
            aVar.f109652b = 2;
        }
    }

    /* JADX INFO: compiled from: Transform.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class l<T> implements kotlinx.coroutines.flow.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef<R> f109657a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function3<R, T, Continuation<? super R>, Object> f109658b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.flow.j<R> f109659c;

        /* JADX INFO: compiled from: Transform.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__TransformKt$runningFold$1$1", f = "Transform.kt", i = {0}, l = {105, org.objectweb.asm.w.S1}, m = "emit", n = {"this"}, s = {"L$0"})
        static final class a extends ContinuationImpl {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f109660a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Object f109661b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            /* synthetic */ Object f109662c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ l<T> f109663d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            int f109664e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(l<? super T> lVar, Continuation<? super a> continuation) {
                super(continuation);
                this.f109663d = lVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f109662c = obj;
                this.f109664e |= Integer.MIN_VALUE;
                return this.f109663d.emit(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        l(Ref.ObjectRef<R> objectRef, Function3<? super R, ? super T, ? super Continuation<? super R>, ? extends Object> function3, kotlinx.coroutines.flow.j<? super R> jVar) {
            this.f109657a = objectRef;
            this.f109658b = function3;
            this.f109659c = jVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x006b, code lost:
        
            if (r7.emit((R) r8, r0) == r1) goto L22;
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // kotlinx.coroutines.flow.j
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object emit(T t10, Continuation<? super Unit> continuation) throws Throwable {
            a aVar;
            Ref.ObjectRef objectRef;
            l<T> lVar;
            if (continuation instanceof a) {
                aVar = (a) continuation;
                int i10 = aVar.f109664e;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    aVar.f109664e = i10 - Integer.MIN_VALUE;
                } else {
                    aVar = new a(this, continuation);
                }
            }
            Object obj = aVar.f109662c;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = aVar.f109664e;
            if (i11 == 0) {
                ResultKt.n(obj);
                Ref.ObjectRef objectRef2 = this.f109657a;
                Function3<R, T, Continuation<? super R>, Object> function3 = this.f109658b;
                Object obj2 = objectRef2.f108336a;
                aVar.f109660a = this;
                aVar.f109661b = objectRef2;
                aVar.f109664e = 1;
                Object objR = function3.r(obj2, t10, aVar);
                if (objR != coroutineSingletons) {
                    obj = objR;
                    objectRef = objectRef2;
                    lVar = this;
                }
                return coroutineSingletons;
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                return Unit.f107790a;
            }
            objectRef = (Ref.ObjectRef) aVar.f109661b;
            lVar = (l) aVar.f109660a;
            ResultKt.n(obj);
            objectRef.f108336a = obj;
            kotlinx.coroutines.flow.j<R> jVar = lVar.f109659c;
            Object obj3 = lVar.f109657a.f108336a;
            aVar.f109660a = null;
            aVar.f109661b = null;
            aVar.f109664e = 2;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/flow/internal/x$a", "Lkotlinx/coroutines/flow/i;", "Lkotlinx/coroutines/flow/j;", "collector", "", "collect", "(Lkotlinx/coroutines/flow/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n*L\n1#1,108:1\n122#2,10:109\n*E\n"})
    public static final class m<T> implements kotlinx.coroutines.flow.i<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.flow.i f109665a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function3 f109666b;

        public m(kotlinx.coroutines.flow.i iVar, Function3 function3) {
            this.f109665a = iVar;
            this.f109666b = function3;
        }

        @Override // kotlinx.coroutines.flow.i
        public Object collect(kotlinx.coroutines.flow.j<? super T> jVar, Continuation<? super Unit> continuation) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.f108336a = kotlinx.coroutines.flow.internal.s.f109950a;
            Object objCollect = this.f109665a.collect(new n(objectRef, this.f109666b, jVar), continuation);
            return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: Transform.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class n<T> implements kotlinx.coroutines.flow.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef<Object> f109667a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function3<T, T, Continuation<? super T>, Object> f109668b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.flow.j<T> f109669c;

        /* JADX INFO: compiled from: Transform.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__TransformKt$runningReduce$1$1", f = "Transform.kt", i = {0}, l = {127, 129}, m = "emit", n = {"this"}, s = {"L$0"})
        static final class a extends ContinuationImpl {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f109670a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Object f109671b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            /* synthetic */ Object f109672c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ n<T> f109673d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            int f109674e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(n<? super T> nVar, Continuation<? super a> continuation) {
                super(continuation);
                this.f109673d = nVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f109672c = obj;
                this.f109674e |= Integer.MIN_VALUE;
                return this.f109673d.emit(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        n(Ref.ObjectRef<Object> objectRef, Function3<? super T, ? super T, ? super Continuation<? super T>, ? extends Object> function3, kotlinx.coroutines.flow.j<? super T> jVar) {
            this.f109667a = objectRef;
            this.f109668b = function3;
            this.f109669c = jVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:25:0x0074, code lost:
        
            if (r8.emit((T) r9, r0) != r1) goto L27;
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.j
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object emit(T t10, Continuation<? super Unit> continuation) throws Throwable {
            a aVar;
            Ref.ObjectRef<Object> objectRef;
            Ref.ObjectRef<Object> objectRef2;
            n<T> nVar;
            if (continuation instanceof a) {
                aVar = (a) continuation;
                int i10 = aVar.f109674e;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    aVar.f109674e = i10 - Integer.MIN_VALUE;
                } else {
                    aVar = new a(this, continuation);
                }
            }
            Object obj = aVar.f109672c;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = aVar.f109674e;
            if (i11 == 0) {
                ResultKt.n(obj);
                objectRef = this.f109667a;
                Object obj2 = objectRef.f108336a;
                if (obj2 != kotlinx.coroutines.flow.internal.s.f109950a) {
                    Function3<T, T, Continuation<? super T>, Object> function3 = this.f109668b;
                    aVar.f109670a = this;
                    aVar.f109671b = objectRef;
                    aVar.f109674e = 1;
                    Object objR = function3.r(obj2, t10, aVar);
                    if (objR != coroutineSingletons) {
                        obj = objR;
                        objectRef2 = objectRef;
                        nVar = this;
                    }
                    return coroutineSingletons;
                }
                nVar = this;
                objectRef.f108336a = t10;
                kotlinx.coroutines.flow.j<T> jVar = nVar.f109669c;
                Object obj3 = nVar.f109667a.f108336a;
                aVar.f109670a = null;
                aVar.f109671b = null;
                aVar.f109674e = 2;
            } else {
                if (i11 != 1) {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                    return Unit.f107790a;
                }
                objectRef2 = (Ref.ObjectRef) aVar.f109671b;
                nVar = (n) aVar.f109670a;
                ResultKt.n(obj);
            }
            Object obj4 = obj;
            objectRef = objectRef2;
            t10 = (T) obj4;
            objectRef.f108336a = t10;
            kotlinx.coroutines.flow.j<T> jVar2 = nVar.f109669c;
            Object obj32 = nVar.f109667a.f108336a;
            aVar.f109670a = null;
            aVar.f109671b = null;
            aVar.f109674e = 2;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/flow/internal/x$a", "Lkotlinx/coroutines/flow/i;", "Lkotlinx/coroutines/flow/j;", "collector", "", "collect", "(Lkotlinx/coroutines/flow/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n*L\n1#1,108:1\n65#2,5:109\n*E\n"})
    public static final class o<T> implements kotlinx.coroutines.flow.i<IndexedValue<? extends T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.flow.i f109675a;

        public o(kotlinx.coroutines.flow.i iVar) {
            this.f109675a = iVar;
        }

        @Override // kotlinx.coroutines.flow.i
        public Object collect(kotlinx.coroutines.flow.j<? super IndexedValue<? extends T>> jVar, Continuation<? super Unit> continuation) {
            Object objCollect = this.f109675a.collect(new p(jVar, new Ref.IntRef()), continuation);
            return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: Transform.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTransform.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt$withIndex$1$1\n+ 2 FlowExceptions.common.kt\nkotlinx/coroutines/flow/internal/FlowExceptions_commonKt\n*L\n1#1,167:1\n29#2,4:168\n*S KotlinDebug\n*F\n+ 1 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt$withIndex$1$1\n*L\n67#1:168,4\n*E\n"})
    static final class p<T> implements kotlinx.coroutines.flow.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.flow.j<IndexedValue<? extends T>> f109676a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Ref.IntRef f109677b;

        /* JADX INFO: compiled from: Transform.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__TransformKt$withIndex$1$1", f = "Transform.kt", i = {}, l = {67}, m = "emit", n = {}, s = {})
        static final class a extends ContinuationImpl {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            /* synthetic */ Object f109678a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ p<T> f109679b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            int f109680c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(p<? super T> pVar, Continuation<? super a> continuation) {
                super(continuation);
                this.f109679b = pVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f109678a = obj;
                this.f109680c |= Integer.MIN_VALUE;
                return this.f109679b.emit(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        p(kotlinx.coroutines.flow.j<? super IndexedValue<? extends T>> jVar, Ref.IntRef intRef) {
            this.f109676a = jVar;
            this.f109677b = intRef;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.j
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object emit(T t10, Continuation<? super Unit> continuation) throws Throwable {
            a aVar;
            if (continuation instanceof a) {
                aVar = (a) continuation;
                int i10 = aVar.f109680c;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    aVar.f109680c = i10 - Integer.MIN_VALUE;
                } else {
                    aVar = new a(this, continuation);
                }
            }
            Object obj = aVar.f109678a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = aVar.f109680c;
            if (i11 == 0) {
                ResultKt.n(obj);
                kotlinx.coroutines.flow.j<IndexedValue<? extends T>> jVar = this.f109676a;
                Ref.IntRef intRef = this.f109677b;
                int i12 = intRef.f108334a;
                intRef.f108334a = i12 + 1;
                if (i12 < 0) {
                    throw new ArithmeticException("Index overflow has happened");
                }
                IndexedValue<? extends T> indexedValue = new IndexedValue<>(i12, t10);
                aVar.f109680c = 1;
                if (jVar.emit(indexedValue, aVar) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            return Unit.f107790a;
        }
    }

    @qd.l
    @a2
    public static final <T> kotlinx.coroutines.flow.i<List<T>> a(@qd.l kotlinx.coroutines.flow.i<? extends T> iVar, int i10) {
        if (i10 >= 1) {
            return new a(iVar, i10);
        }
        throw new IllegalArgumentException(android.support.v4.media.a.a("Expected positive chunk size, but got ", i10).toString());
    }

    @qd.l
    public static final <T> kotlinx.coroutines.flow.i<T> b(@qd.l kotlinx.coroutines.flow.i<? extends T> iVar, @qd.l Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> function2) {
        return new c(iVar, function2);
    }

    public static final <R> kotlinx.coroutines.flow.i<R> c(kotlinx.coroutines.flow.i<?> iVar) {
        Intrinsics.P();
        throw null;
    }

    @qd.l
    public static final <R> kotlinx.coroutines.flow.i<R> d(@qd.l kotlinx.coroutines.flow.i<?> iVar, @qd.l KClass<R> kClass) {
        return new e(iVar, kClass);
    }

    @qd.l
    public static final <T> kotlinx.coroutines.flow.i<T> e(@qd.l kotlinx.coroutines.flow.i<? extends T> iVar, @qd.l Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> function2) {
        return new f(iVar, function2);
    }

    @qd.l
    public static final <T> kotlinx.coroutines.flow.i<T> f(@qd.l kotlinx.coroutines.flow.i<? extends T> iVar) {
        return new g(iVar);
    }

    @qd.l
    public static final <T, R> kotlinx.coroutines.flow.i<R> g(@qd.l kotlinx.coroutines.flow.i<? extends T> iVar, @qd.l Function2<? super T, ? super Continuation<? super R>, ? extends Object> function2) {
        return new h(iVar, function2);
    }

    @qd.l
    public static final <T, R> kotlinx.coroutines.flow.i<R> h(@qd.l kotlinx.coroutines.flow.i<? extends T> iVar, @qd.l Function2<? super T, ? super Continuation<? super R>, ? extends Object> function2) {
        return new i(iVar, function2);
    }

    @qd.l
    public static final <T> kotlinx.coroutines.flow.i<T> i(@qd.l kotlinx.coroutines.flow.i<? extends T> iVar, @qd.l Function2<? super T, ? super Continuation<? super Unit>, ? extends Object> function2) {
        return new j(iVar, function2);
    }

    @qd.l
    public static final <T, R> kotlinx.coroutines.flow.i<R> j(@qd.l kotlinx.coroutines.flow.i<? extends T> iVar, R r10, @qd.l @BuilderInference Function3<? super R, ? super T, ? super Continuation<? super R>, ? extends Object> function3) {
        return new k(r10, iVar, function3);
    }

    @qd.l
    public static final <T> kotlinx.coroutines.flow.i<T> k(@qd.l kotlinx.coroutines.flow.i<? extends T> iVar, @qd.l Function3<? super T, ? super T, ? super Continuation<? super T>, ? extends Object> function3) {
        return new m(iVar, function3);
    }

    @qd.l
    public static final <T, R> kotlinx.coroutines.flow.i<R> l(@qd.l kotlinx.coroutines.flow.i<? extends T> iVar, R r10, @qd.l @BuilderInference Function3<? super R, ? super T, ? super Continuation<? super R>, ? extends Object> function3) {
        return new k(r10, iVar, function3);
    }

    @qd.l
    public static final <T> kotlinx.coroutines.flow.i<IndexedValue<T>> m(@qd.l kotlinx.coroutines.flow.i<? extends T> iVar) {
        return new o(iVar);
    }
}