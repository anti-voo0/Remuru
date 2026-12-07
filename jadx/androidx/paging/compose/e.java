package androidx.paging.compose;

import androidx.compose.runtime.h0;
import androidx.compose.runtime.j0;
import androidx.compose.runtime.q;
import androidx.compose.runtime.y1;
import androidx.paging.d3;
import androidx.paging.o1;
import androidx.paging.q1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.r0;
import org.apache.http.HttpStatus;
import org.objectweb.asm.w;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: LazyPagingItems.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a9\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\"\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b\"\u0014\u0010\u000f\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000e¨\u0006\u0010"}, d2 = {"", "T", "Lkotlinx/coroutines/flow/i;", "Landroidx/paging/d3;", "Lkotlin/coroutines/CoroutineContext;", "context", "Landroidx/paging/compose/d;", "b", "(Lkotlinx/coroutines/flow/i;Lkotlin/coroutines/CoroutineContext;Landroidx/compose/runtime/h0;II)Landroidx/paging/compose/d;", "Landroidx/paging/o1$c;", "a", "Landroidx/paging/o1$c;", "IncompleteLoadState", "Landroidx/paging/q1;", "Landroidx/paging/q1;", "InitialLoadStates", "paging-compose"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyPagingItems.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyPagingItems.kt\nandroidx/paging/compose/LazyPagingItemsKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,211:1\n1128#2,6:212\n1128#2,6:218\n1128#2,6:224\n*S KotlinDebug\n*F\n+ 1 LazyPagingItems.kt\nandroidx/paging/compose/LazyPagingItemsKt\n*L\n191#1:212,6\n193#1:218,6\n201#1:224,6\n*E\n"})
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private static final o1.c f59852a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private static final q1 f59853b;

    /* JADX INFO: compiled from: LazyPagingItems.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.paging.compose.LazyPagingItemsKt$collectAsLazyPagingItems$1$1", f = "LazyPagingItems.kt", i = {}, l = {w.D3, w.E3}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f59854a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CoroutineContext f59855b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ d<T> f59856c;

        /* JADX INFO: renamed from: androidx.paging.compose.e$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: LazyPagingItems.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.paging.compose.LazyPagingItemsKt$collectAsLazyPagingItems$1$1$1", f = "LazyPagingItems.kt", i = {}, l = {w.E3}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C0503a extends SuspendLambda implements Function2<r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f59857a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ d<T> f59858b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0503a(d<T> dVar, Continuation<? super C0503a> continuation) {
                super(2, continuation);
                this.f59858b = dVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0503a(this.f59858b, continuation);
            }

            /* JADX WARN: Type inference incomplete: some casts might be missing */
            /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
                jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type kotlin.coroutines.Continuation to androidx.paging.compose.e$a$a for r3v1 'this'  kotlin.coroutines.Continuation
                	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
                	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
                	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
                	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
                	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
                */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                /*
                    r3 = this;
                    kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                    int r1 = r3.f59857a
                    r2 = 1
                    if (r1 == 0) goto L15
                    if (r1 != r2) goto Ld
                    kotlin.ResultKt.n(r4)
                    goto L23
                Ld:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r0)
                    throw r4
                L15:
                    kotlin.ResultKt.n(r4)
                    androidx.paging.compose.d<T> r4 = r3.f59858b
                    r3.f59857a = r2
                    java.lang.Object r4 = r4.e(r3)
                    if (r4 != r0) goto L23
                    return r0
                L23:
                    kotlin.Unit r4 = kotlin.Unit.f107790a
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.paging.compose.e.a.C0503a.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(r0 r0Var, Continuation<? super Unit> continuation) {
                return ((C0503a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(CoroutineContext coroutineContext, d<T> dVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f59855b = coroutineContext;
            this.f59856c = dVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f59855b, this.f59856c, continuation);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type kotlin.coroutines.Continuation to androidx.paging.compose.e$a for r5v1 'this'  kotlin.coroutines.Continuation
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r1 = r5.f59854a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L19
                if (r1 == r3) goto L15
                if (r1 != r2) goto Ld
                goto L15
            Ld:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L15:
                kotlin.ResultKt.n(r6)
                goto L44
            L19:
                kotlin.ResultKt.n(r6)
                kotlin.coroutines.CoroutineContext r6 = r5.f59855b
                kotlin.coroutines.EmptyCoroutineContext r1 = kotlin.coroutines.EmptyCoroutineContext.f108033a
                boolean r6 = kotlin.jvm.internal.Intrinsics.g(r6, r1)
                if (r6 == 0) goto L31
                androidx.paging.compose.d<T> r6 = r5.f59856c
                r5.f59854a = r3
                java.lang.Object r6 = r6.e(r5)
                if (r6 != r0) goto L44
                goto L43
            L31:
                kotlin.coroutines.CoroutineContext r6 = r5.f59855b
                androidx.paging.compose.e$a$a r1 = new androidx.paging.compose.e$a$a
                androidx.paging.compose.d<T> r3 = r5.f59856c
                r4 = 0
                r1.<init>(r3, r4)
                r5.f59854a = r2
                java.lang.Object r6 = kotlinx.coroutines.i.h(r6, r1, r5)
                if (r6 != r0) goto L44
            L43:
                return r0
            L44:
                kotlin.Unit r6 = kotlin.Unit.f107790a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.paging.compose.e.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(r0 r0Var, Continuation<? super Unit> continuation) {
            return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: LazyPagingItems.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.paging.compose.LazyPagingItemsKt$collectAsLazyPagingItems$2$1", f = "LazyPagingItems.kt", i = {}, l = {203, HttpStatus.SC_RESET_CONTENT}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f59859a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CoroutineContext f59860b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ d<T> f59861c;

        /* JADX INFO: compiled from: LazyPagingItems.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.paging.compose.LazyPagingItemsKt$collectAsLazyPagingItems$2$1$1", f = "LazyPagingItems.kt", i = {}, l = {HttpStatus.SC_RESET_CONTENT}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class a extends SuspendLambda implements Function2<r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f59862a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ d<T> f59863b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(d<T> dVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f59863b = dVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f59863b, continuation);
            }

            /* JADX WARN: Type inference incomplete: some casts might be missing */
            /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
                jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type kotlin.coroutines.Continuation to androidx.paging.compose.e$b$a for r3v1 'this'  kotlin.coroutines.Continuation
                	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
                	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
                	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
                	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
                	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
                */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                /*
                    r3 = this;
                    kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                    int r1 = r3.f59862a
                    r2 = 1
                    if (r1 == 0) goto L15
                    if (r1 != r2) goto Ld
                    kotlin.ResultKt.n(r4)
                    goto L23
                Ld:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r0)
                    throw r4
                L15:
                    kotlin.ResultKt.n(r4)
                    androidx.paging.compose.d<T> r4 = r3.f59863b
                    r3.f59862a = r2
                    java.lang.Object r4 = r4.d(r3)
                    if (r4 != r0) goto L23
                    return r0
                L23:
                    kotlin.Unit r4 = kotlin.Unit.f107790a
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.paging.compose.e.b.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(r0 r0Var, Continuation<? super Unit> continuation) {
                return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(CoroutineContext coroutineContext, d<T> dVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f59860b = coroutineContext;
            this.f59861c = dVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f59860b, this.f59861c, continuation);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type kotlin.coroutines.Continuation to androidx.paging.compose.e$b for r5v1 'this'  kotlin.coroutines.Continuation
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r1 = r5.f59859a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L19
                if (r1 == r3) goto L15
                if (r1 != r2) goto Ld
                goto L15
            Ld:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L15:
                kotlin.ResultKt.n(r6)
                goto L44
            L19:
                kotlin.ResultKt.n(r6)
                kotlin.coroutines.CoroutineContext r6 = r5.f59860b
                kotlin.coroutines.EmptyCoroutineContext r1 = kotlin.coroutines.EmptyCoroutineContext.f108033a
                boolean r6 = kotlin.jvm.internal.Intrinsics.g(r6, r1)
                if (r6 == 0) goto L31
                androidx.paging.compose.d<T> r6 = r5.f59861c
                r5.f59859a = r3
                java.lang.Object r6 = r6.d(r5)
                if (r6 != r0) goto L44
                goto L43
            L31:
                kotlin.coroutines.CoroutineContext r6 = r5.f59860b
                androidx.paging.compose.e$b$a r1 = new androidx.paging.compose.e$b$a
                androidx.paging.compose.d<T> r3 = r5.f59861c
                r4 = 0
                r1.<init>(r3, r4)
                r5.f59859a = r2
                java.lang.Object r6 = kotlinx.coroutines.i.h(r6, r1, r5)
                if (r6 != r0) goto L44
            L43:
                return r0
            L44:
                kotlin.Unit r6 = kotlin.Unit.f107790a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.paging.compose.e.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(r0 r0Var, Continuation<? super Unit> continuation) {
            return ((b) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    static {
        o1.c cVar = new o1.c(false, null);
        f59852a = cVar;
        f59853b = new q1(o1.b.f60529b, cVar, cVar);
    }

    @l
    @q
    public static final <T> d<T> b(@l kotlinx.coroutines.flow.i<d3<T>> iVar, @m CoroutineContext coroutineContext, @m h0 h0Var, int i10, int i11) {
        if ((i11 & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.f108033a;
        }
        if (j0.G()) {
            j0.Q(388053246, i10, -1, "androidx.paging.compose.collectAsLazyPagingItems (LazyPagingItems.kt:188)");
        }
        boolean zM = h0Var.M(iVar);
        Object objR0 = h0Var.r0();
        if (zM || objR0 == h0.f30440a.a()) {
            objR0 = new d(iVar);
            h0Var.h0(objR0);
        }
        d<T> dVar = (d) objR0;
        boolean zT0 = h0Var.t0(coroutineContext) | h0Var.t0(dVar);
        Object objR02 = h0Var.r0();
        if (zT0 || objR02 == h0.f30440a.a()) {
            objR02 = new a(coroutineContext, dVar, null);
            h0Var.h0(objR02);
        }
        y1.i(dVar, (Function2) objR02, h0Var, 0);
        boolean zT02 = h0Var.t0(coroutineContext) | h0Var.t0(dVar);
        Object objR03 = h0Var.r0();
        if (zT02 || objR03 == h0.f30440a.a()) {
            objR03 = new b(coroutineContext, dVar, null);
            h0Var.h0(objR03);
        }
        y1.i(dVar, (Function2) objR03, h0Var, 0);
        if (j0.G()) {
            j0.P();
        }
        return dVar;
    }
}