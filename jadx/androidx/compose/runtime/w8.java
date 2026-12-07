package androidx.compose.runtime;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SnapshotFlow.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u001a/\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001aA\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004\"\b\b\u0000\u0010\u0000*\u00028\u0001\"\u0004\b\u0001\u0010\u0007*\b\u0012\u0004\u0012\u00028\u00000\b2\u0006\u0010\t\u001a\u00028\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a3\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\u0004\b\u0000\u0010\u00002\b\u0010\r\u001a\u0004\u0018\u00010\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a'\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\u0004\b\u0000\u0010\u00002\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e¢\u0006\u0004\b\u0012\u0010\u0013\u001a1\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0014\u001a\u00020\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0007¢\u0006\u0004\b\u0015\u0010\u0011¨\u0006\u0016"}, d2 = {"T", "Lkotlinx/coroutines/flow/x0;", "Lkotlin/coroutines/CoroutineContext;", "context", "Landroidx/compose/runtime/d9;", "b", "(Lkotlinx/coroutines/flow/x0;Lkotlin/coroutines/CoroutineContext;Landroidx/compose/runtime/h0;II)Landroidx/compose/runtime/d9;", "R", "Lkotlinx/coroutines/flow/i;", "initial", "a", "(Lkotlinx/coroutines/flow/i;Ljava/lang/Object;Lkotlin/coroutines/CoroutineContext;Landroidx/compose/runtime/h0;II)Landroidx/compose/runtime/d9;", "Landroidx/compose/runtime/z7;", "externalManager", "Lkotlin/Function0;", "block", "e", "(Landroidx/compose/runtime/z7;Lkotlin/jvm/functions/Function0;)Lkotlinx/coroutines/flow/i;", "d", "(Lkotlin/jvm/functions/Function0;)Lkotlinx/coroutines/flow/i;", "manager", "c", "runtime"}, k = 5, mv = {2, 1, 0}, xi = 48, xs = "androidx/compose/runtime/SnapshotStateKt")
@SourceDebugExtension({"SMAP\nSnapshotFlow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotFlow.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotFlowKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,587:1\n1047#2,6:588\n*S KotlinDebug\n*F\n+ 1 SnapshotFlow.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotFlowKt\n*L\n70#1:588,6\n*E\n"})
final /* synthetic */ class w8 {

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: compiled from: SnapshotFlow.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"R", "Landroidx/compose/runtime/e6;", "", "<anonymous>", "(Landroidx/compose/runtime/e6;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.runtime.SnapshotStateKt__SnapshotFlowKt$collectAsState$1$1", f = "SnapshotFlow.kt", i = {}, l = {72, org.objectweb.asm.d0.f117365u}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a<R> extends SuspendLambda implements Function2<e6<R>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f31596a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f31597b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ CoroutineContext f31598c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.flow.i<T> f31599d;

        /* JADX INFO: renamed from: androidx.compose.runtime.w8$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SnapshotFlow.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class C0221a<T> implements kotlinx.coroutines.flow.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ e6<R> f31600a;

            C0221a(e6<R> e6Var) {
                this.f31600a = e6Var;
            }

            @Override // kotlinx.coroutines.flow.j
            public final Object emit(T t10, Continuation<? super Unit> continuation) {
                this.f31600a.setValue(t10);
                return Unit.f107790a;
            }
        }

        /* JADX INFO: compiled from: SnapshotFlow.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.compose.runtime.SnapshotStateKt__SnapshotFlowKt$collectAsState$1$1$2", f = "SnapshotFlow.kt", i = {}, l = {org.objectweb.asm.d0.f117365u}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f31601a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ kotlinx.coroutines.flow.i<T> f31602b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ e6<R> f31603c;

            /* JADX INFO: renamed from: androidx.compose.runtime.w8$a$b$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: SnapshotFlow.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            static final class C0222a<T> implements kotlinx.coroutines.flow.j {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ e6<R> f31604a;

                C0222a(e6<R> e6Var) {
                    this.f31604a = e6Var;
                }

                @Override // kotlinx.coroutines.flow.j
                public final Object emit(T t10, Continuation<? super Unit> continuation) {
                    this.f31604a.setValue(t10);
                    return Unit.f107790a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            b(kotlinx.coroutines.flow.i<? extends T> iVar, e6<R> e6Var, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f31602b = iVar;
                this.f31603c = e6Var;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.f31602b, this.f31603c, continuation);
            }

            /* JADX WARN: Type inference incomplete: some casts might be missing */
            /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
                jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type kotlin.coroutines.Continuation to androidx.compose.runtime.w8$a$b for r4v1 'this'  kotlin.coroutines.Continuation
                	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
                	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
                	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
                	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
                	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
                */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                /*
                    r4 = this;
                    kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                    int r1 = r4.f31601a
                    r2 = 1
                    if (r1 == 0) goto L15
                    if (r1 != r2) goto Ld
                    kotlin.ResultKt.n(r5)
                    goto L2a
                Ld:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r0)
                    throw r5
                L15:
                    kotlin.ResultKt.n(r5)
                    kotlinx.coroutines.flow.i<T> r5 = r4.f31602b
                    androidx.compose.runtime.w8$a$b$a r1 = new androidx.compose.runtime.w8$a$b$a
                    androidx.compose.runtime.e6<R> r3 = r4.f31603c
                    r1.<init>(r3)
                    r4.f31601a = r2
                    java.lang.Object r5 = r5.collect(r1, r4)
                    if (r5 != r0) goto L2a
                    return r0
                L2a:
                    kotlin.Unit r5 = kotlin.Unit.f107790a
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.w8.a.b.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
                return ((b) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(CoroutineContext coroutineContext, kotlinx.coroutines.flow.i<? extends T> iVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f31598c = coroutineContext;
            this.f31599d = iVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f31598c, this.f31599d, continuation);
            aVar.f31597b = obj;
            return aVar;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type kotlin.coroutines.Continuation to androidx.compose.runtime.w8$a<R> for r6v1 'this'  kotlin.coroutines.Continuation
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r1 = r6.f31596a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L19
                if (r1 == r3) goto L15
                if (r1 != r2) goto Ld
                goto L15
            Ld:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L15:
                kotlin.ResultKt.n(r7)
                goto L4d
            L19:
                kotlin.ResultKt.n(r7)
                java.lang.Object r7 = r6.f31597b
                androidx.compose.runtime.e6 r7 = (androidx.compose.runtime.e6) r7
                kotlin.coroutines.CoroutineContext r1 = r6.f31598c
                kotlin.coroutines.EmptyCoroutineContext r4 = kotlin.coroutines.EmptyCoroutineContext.f108033a
                boolean r1 = kotlin.jvm.internal.Intrinsics.g(r1, r4)
                if (r1 == 0) goto L3a
                kotlinx.coroutines.flow.i<T> r1 = r6.f31599d
                androidx.compose.runtime.w8$a$a r2 = new androidx.compose.runtime.w8$a$a
                r2.<init>(r7)
                r6.f31596a = r3
                java.lang.Object r7 = r1.collect(r2, r6)
                if (r7 != r0) goto L4d
                goto L4c
            L3a:
                kotlin.coroutines.CoroutineContext r1 = r6.f31598c
                androidx.compose.runtime.w8$a$b r3 = new androidx.compose.runtime.w8$a$b
                kotlinx.coroutines.flow.i<T> r4 = r6.f31599d
                r5 = 0
                r3.<init>(r4, r7, r5)
                r6.f31596a = r2
                java.lang.Object r7 = kotlinx.coroutines.i.h(r1, r3, r6)
                if (r7 != r0) goto L4d
            L4c:
                return r0
            L4d:
                kotlin.Unit r7 = kotlin.Unit.f107790a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.w8.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(e6<R> e6Var, Continuation<? super Unit> continuation) {
            return ((a) create(e6Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: SnapshotFlow.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lkotlinx/coroutines/flow/j;", "", "<anonymous>", "(Lkotlinx/coroutines/flow/j;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.runtime.SnapshotStateKt__SnapshotFlowKt$snapshotFlowImpl$1", f = "SnapshotFlow.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2}, l = {476, 479, 484}, m = "invokeSuspend", n = {"$this$flow", "manager", "needToRerunBlock", "lastValue", "$this$flow", "manager", "needToRerunBlock", "lastValue", "$this$flow", "manager", "needToRerunBlock", "lastValue"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3"}, v = 1)
    static final class b<T> extends SuspendLambda implements Function2<kotlinx.coroutines.flow.j<? super T>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f31605a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f31606b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f31607c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f31608d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private /* synthetic */ Object f31609e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ z7 f31610f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Function0<T> f31611g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(z7 z7Var, Function0<? extends T> function0, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f31610f = z7Var;
            this.f31611g = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f31610f, this.f31611g, continuation);
            bVar.f31609e = obj;
            return bVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Path cross not found for [B:26:0x007d, B:31:0x009a], limit reached: 41 */
        /* JADX WARN: Path cross not found for [B:31:0x009a, B:26:0x007d], limit reached: 41 */
        /* JADX WARN: Removed duplicated region for block: B:28:0x008d  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x008e A[Catch: all -> 0x0021, PHI: r1 r4 r5 r6
          0x008e: PHI (r1v4 java.lang.Object) = (r1v7 java.lang.Object), (r1v10 java.lang.Object) binds: [B:27:0x008b, B:15:0x003a] A[DONT_GENERATE, DONT_INLINE]
          0x008e: PHI (r4v6 ??) = (r4v20 ??), (r4v21 ??) binds: [B:27:0x008b, B:15:0x003a] A[DONT_GENERATE, DONT_INLINE]
          0x008e: PHI (r5v3 ??) = (r5v18 ??), (r5v19 ??) binds: [B:27:0x008b, B:15:0x003a] A[DONT_GENERATE, DONT_INLINE]
          0x008e: PHI (r6v2 ??) = (r6v17 ??), (r6v18 ??) binds: [B:27:0x008b, B:15:0x003a] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0021, blocks: (B:8:0x001d, B:26:0x007d, B:29:0x008e, B:31:0x009a, B:15:0x003a), top: B:41:0x0007 }] */
        /* JADX WARN: Removed duplicated region for block: B:31:0x009a A[Catch: all -> 0x0021, TRY_LEAVE, TryCatch #0 {all -> 0x0021, blocks: (B:8:0x001d, B:26:0x007d, B:29:0x008e, B:31:0x009a, B:15:0x003a), top: B:41:0x0007 }] */
        /* JADX WARN: Type inference failed for: r4v0 */
        /* JADX WARN: Type inference failed for: r4v1 */
        /* JADX WARN: Type inference failed for: r4v17 */
        /* JADX WARN: Type inference failed for: r4v18 */
        /* JADX WARN: Type inference failed for: r4v19 */
        /* JADX WARN: Type inference failed for: r4v2, types: [kotlinx.coroutines.channels.m0] */
        /* JADX WARN: Type inference failed for: r4v20 */
        /* JADX WARN: Type inference failed for: r4v21 */
        /* JADX WARN: Type inference failed for: r4v3 */
        /* JADX WARN: Type inference failed for: r4v5 */
        /* JADX WARN: Type inference failed for: r4v6, types: [java.lang.Object, kotlinx.coroutines.channels.m0] */
        /* JADX WARN: Type inference failed for: r4v7, types: [java.lang.Object, kotlinx.coroutines.channels.l0] */
        /* JADX WARN: Type inference failed for: r5v1, types: [androidx.compose.runtime.z7] */
        /* JADX WARN: Type inference failed for: r5v14 */
        /* JADX WARN: Type inference failed for: r5v15 */
        /* JADX WARN: Type inference failed for: r5v16 */
        /* JADX WARN: Type inference failed for: r5v17 */
        /* JADX WARN: Type inference failed for: r5v18 */
        /* JADX WARN: Type inference failed for: r5v19 */
        /* JADX WARN: Type inference failed for: r5v2, types: [androidx.compose.runtime.z7, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r5v3, types: [androidx.compose.runtime.z7, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r5v4, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Object, kotlinx.coroutines.flow.j] */
        /* JADX WARN: Type inference failed for: r6v13 */
        /* JADX WARN: Type inference failed for: r6v14 */
        /* JADX WARN: Type inference failed for: r6v15 */
        /* JADX WARN: Type inference failed for: r6v16 */
        /* JADX WARN: Type inference failed for: r6v17 */
        /* JADX WARN: Type inference failed for: r6v18 */
        /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object, kotlinx.coroutines.flow.j] */
        /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.Object] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x0098 -> B:26:0x007d). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00ab -> B:26:0x007d). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            ?? r52;
            Object objC;
            ?? r62;
            ?? r53;
            ?? r42;
            Object objC2;
            ?? r63;
            kotlinx.coroutines.flow.j jVar;
            z7 z7Var;
            kotlinx.coroutines.channels.p pVar;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f31608d;
            ?? r43 = 1;
            try {
                if (i10 == 0) {
                    ResultKt.n(obj);
                    ?? r64 = (kotlinx.coroutines.flow.j) this.f31609e;
                    z7 z7Var2 = this.f31610f;
                    if (z7Var2 == null) {
                        z7Var2 = new z7();
                    }
                    r52 = z7Var2;
                    kotlinx.coroutines.channels.p pVarD = kotlinx.coroutines.channels.s.d(1, null, null, 6, null);
                    try {
                        objC = r52.c(pVarD, this.f31611g);
                        this.f31609e = r64;
                        this.f31605a = r52;
                        this.f31606b = pVarD;
                        this.f31607c = objC;
                        this.f31608d = 1;
                        if (r64.emit(objC, this) != coroutineSingletons) {
                            r43 = pVarD;
                            r52 = r52;
                            r63 = r64;
                        }
                        return coroutineSingletons;
                    } catch (Throwable th) {
                        r43 = pVarD;
                        th = th;
                        r52.b(r43);
                        if (this.f31610f == null) {
                            r52.a();
                        }
                        throw th;
                    }
                }
                if (i10 == 1) {
                    objC = this.f31607c;
                    kotlinx.coroutines.channels.p pVar2 = (kotlinx.coroutines.channels.p) this.f31606b;
                    pVar = pVar2;
                    z7Var = (z7) this.f31605a;
                    jVar = (kotlinx.coroutines.flow.j) this.f31609e;
                } else if (i10 == 2) {
                    objC = this.f31607c;
                    kotlinx.coroutines.channels.p pVar3 = (kotlinx.coroutines.channels.p) this.f31606b;
                    z7 z7Var3 = (z7) this.f31605a;
                    kotlinx.coroutines.flow.j jVar2 = (kotlinx.coroutines.flow.j) this.f31609e;
                    ResultKt.n(obj);
                    r42 = pVar3;
                    r53 = z7Var3;
                    r62 = jVar2;
                    objC2 = r53.c(r42, this.f31611g);
                    r43 = r42;
                    r52 = r53;
                    r63 = r62;
                    if (!Intrinsics.g(objC2, objC)) {
                        this.f31609e = r62;
                        this.f31605a = r53;
                        this.f31606b = r42;
                        this.f31607c = objC2;
                        this.f31608d = 3;
                        if (r62.emit(objC2, this) != coroutineSingletons) {
                            objC = objC2;
                            r43 = r42;
                            r52 = r53;
                            r63 = r62;
                        }
                        return coroutineSingletons;
                    }
                } else {
                    if (i10 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    objC = this.f31607c;
                    kotlinx.coroutines.channels.p pVar4 = (kotlinx.coroutines.channels.p) this.f31606b;
                    pVar = pVar4;
                    z7Var = (z7) this.f31605a;
                    jVar = (kotlinx.coroutines.flow.j) this.f31609e;
                }
                ResultKt.n(obj);
                r43 = pVar;
                r52 = z7Var;
                r63 = jVar;
                this.f31609e = r63;
                this.f31605a = r52;
                this.f31606b = r43;
                this.f31607c = objC;
                this.f31608d = 2;
                Object objX = r43.X(this);
                r42 = r43;
                r53 = r52;
                r62 = r63;
                if (objX == coroutineSingletons) {
                    objC2 = r53.c(r42, this.f31611g);
                    r43 = r42;
                    r52 = r53;
                    r63 = r62;
                    if (!Intrinsics.g(objC2, objC)) {
                    }
                    this.f31609e = r63;
                    this.f31605a = r52;
                    this.f31606b = r43;
                    this.f31607c = objC;
                    this.f31608d = 2;
                    Object objX2 = r43.X(this);
                    r42 = r43;
                    r53 = r52;
                    r62 = r63;
                    if (objX2 == coroutineSingletons) {
                    }
                }
                return coroutineSingletons;
            } catch (Throwable th2) {
                th = th2;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.flow.j<? super T> jVar, Continuation<? super Unit> continuation) {
            return ((b) create(jVar, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    @androidx.compose.runtime.internal.k0(endOffset = 2948, key = -606625098, startOffset = 2630)
    @qd.l
    @q
    public static final <T extends R, R> d9<R> a(@qd.l kotlinx.coroutines.flow.i<? extends T> iVar, R r10, @qd.m CoroutineContext coroutineContext, @qd.m h0 h0Var, int i10, int i11) {
        if ((i11 & 2) != 0) {
            coroutineContext = EmptyCoroutineContext.f108033a;
        }
        CoroutineContext coroutineContext2 = coroutineContext;
        if (j0.G()) {
            j0.Q(-606625098, i10, -1, "androidx.compose.runtime.collectAsState (SnapshotFlow.kt:69)");
        }
        boolean zT0 = h0Var.t0(coroutineContext2) | h0Var.t0(iVar);
        Object objR0 = h0Var.r0();
        if (zT0 || objR0 == h0.f30440a.a()) {
            objR0 = new a(coroutineContext2, iVar, null);
            h0Var.h0(objR0);
        }
        d9<R> d9VarB = v8.b(r10, iVar, coroutineContext2, (Function2) objR0, h0Var, ((i10 >> 3) & 14) | ((i10 << 3) & org.objectweb.asm.w.Y1) | (i10 & 896));
        if (j0.G()) {
            j0.P();
        }
        return d9VarB;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 2147, key = -1439883919, startOffset = 2012)
    @qd.l
    @q
    public static final <T> d9<T> b(@qd.l kotlinx.coroutines.flow.x0<? extends T> x0Var, @qd.m CoroutineContext coroutineContext, @qd.m h0 h0Var, int i10, int i11) {
        if ((i11 & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.f108033a;
        }
        CoroutineContext coroutineContext2 = coroutineContext;
        if (j0.G()) {
            j0.Q(-1439883919, i10, -1, "androidx.compose.runtime.collectAsState (SnapshotFlow.kt:53)");
        }
        d9<T> d9VarA = a(x0Var, x0Var.getValue(), coroutineContext2, h0Var, (i10 & 14) | ((i10 << 3) & 896), 0);
        if (j0.G()) {
            j0.P();
        }
        return d9VarA;
    }

    @a2
    @qd.l
    public static final <T> kotlinx.coroutines.flow.i<T> c(@qd.l z7 z7Var, @qd.l Function0<? extends T> function0) {
        return e(z7Var, function0);
    }

    @qd.l
    public static final <T> kotlinx.coroutines.flow.i<T> d(@qd.l Function0<? extends T> function0) {
        return e(null, function0);
    }

    private static final <T> kotlinx.coroutines.flow.i<T> e(z7 z7Var, Function0<? extends T> function0) {
        return kotlinx.coroutines.flow.k.I0(new b(z7Var, function0, null));
    }
}