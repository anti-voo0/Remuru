package androidx.paging;

import a0.d;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Separators.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001ad\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00028\u0000*\b\u0012\u0004\u0012\u00028\u00010\u00032.\u0010\u0006\u001a*\b\u0001\u0012\u0006\u0012\u0004\u0018\u00018\u0001\u0012\u0006\u0012\u0004\u0018\u00018\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u0004H\u0080@¢\u0006\u0004\b\u0007\u0010\b\u001a?\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\b\b\u0000\u0010\u0002*\u00020\u00002\u0006\u0010\t\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001aK\u0010\u0013\u001a\u00020\u0012\"\b\b\u0000\u0010\u0002*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u00112\b\u0010\t\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001am\u0010\u0017\u001a\u00020\u0012\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00028\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u00112\b\u0010\t\u001a\u0004\u0018\u00018\u00002\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00032\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00032\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001aw\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u001a0\u0019\"\b\b\u0000\u0010\u0002*\u00028\u0001\"\b\b\u0001\u0010\u0001*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001a0\u00192\u0006\u0010\u001c\u001a\u00020\u001b2.\u0010\u0006\u001a*\b\u0001\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u0004H\u0000¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"", "R", "T", "Landroidx/paging/h5;", "Lkotlin/Function3;", "Lkotlin/coroutines/Continuation;", "generator", "d", "(Landroidx/paging/h5;Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "separator", "", "originalPageOffsets", "", "hintOriginalPageOffset", "hintOriginalIndex", "e", "(Ljava/lang/Object;[III)Landroidx/paging/h5;", "", "", "b", "(Ljava/util/List;Ljava/lang/Object;[III)V", "adjacentPageBefore", "adjacentPageAfter", "a", "(Ljava/util/List;Ljava/lang/Object;Landroidx/paging/h5;Landroidx/paging/h5;II)V", "Lkotlinx/coroutines/flow/i;", "Landroidx/paging/b2;", "Landroidx/paging/g5;", "terminalSeparatorType", "c", "(Lkotlinx/coroutines/flow/i;Landroidx/paging/g5;Lkotlin/jvm/functions/Function3;)Lkotlinx/coroutines/flow/i;", "paging-common"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSeparators.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Separators.kt\nandroidx/paging/SeparatorsKt\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,619:1\n49#2:620\n51#2:624\n46#3:621\n51#3:623\n105#4:622\n*S KotlinDebug\n*F\n+ 1 Separators.kt\nandroidx/paging/SeparatorsKt\n*L\n617#1:620\n617#1:624\n617#1:621\n617#1:623\n617#1:622\n*E\n"})
public final class z4 {

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b¸\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/i;", "Lkotlinx/coroutines/flow/j;", "collector", "", "collect", "(Lkotlinx/coroutines/flow/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/e0$h", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class a<R> implements kotlinx.coroutines.flow.i<b2<R>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.flow.i f60904a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ y4 f60905b;

        /* JADX INFO: renamed from: androidx.paging.z4$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Separators.kt\nandroidx/paging/SeparatorsKt\n*L\n1#1,49:1\n50#2:50\n617#3:51\n*E\n"})
        public static final class C0542a<T> implements kotlinx.coroutines.flow.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ kotlinx.coroutines.flow.j f60906a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ y4 f60907b;

            /* JADX INFO: renamed from: androidx.paging.z4$a$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "androidx.paging.SeparatorsKt$insertEventSeparators$$inlined$map$1$2", f = "Separators.kt", i = {}, l = {51, 50}, m = "emit", n = {}, s = {}, v = 1)
            public static final class C0543a extends ContinuationImpl {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                /* synthetic */ Object f60908a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                int f60909b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                Object f60910c;

                public C0543a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f60908a = obj;
                    this.f60909b |= Integer.MIN_VALUE;
                    return C0542a.this.emit(null, this);
                }
            }

            public C0542a(kotlinx.coroutines.flow.j jVar, y4 y4Var) {
                this.f60906a = jVar;
                this.f60907b = y4Var;
            }

            /* JADX WARN: Code restructure failed: missing block: B:21:0x005a, code lost:
            
                if (r7.emit(r8, r0) == r1) goto L22;
             */
            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // kotlinx.coroutines.flow.j
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object emit(Object obj, Continuation continuation) {
                C0543a c0543a;
                kotlinx.coroutines.flow.j jVar;
                if (continuation instanceof C0543a) {
                    c0543a = (C0543a) continuation;
                    int i10 = c0543a.f60909b;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c0543a.f60909b = i10 - Integer.MIN_VALUE;
                    } else {
                        c0543a = new C0543a(continuation);
                    }
                }
                Object obj2 = c0543a.f60908a;
                Object obj3 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i11 = c0543a.f60909b;
                if (i11 == 0) {
                    ResultKt.n(obj2);
                    kotlinx.coroutines.flow.j jVar2 = this.f60906a;
                    y4 y4Var = this.f60907b;
                    c0543a.f60910c = jVar2;
                    c0543a.f60909b = 1;
                    Object objP = y4Var.p((b2) obj, c0543a);
                    if (objP != obj3) {
                        obj2 = objP;
                        jVar = jVar2;
                    }
                    return obj3;
                }
                if (i11 != 1) {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj2);
                    return Unit.f107790a;
                }
                kotlinx.coroutines.flow.j jVar3 = (kotlinx.coroutines.flow.j) c0543a.f60910c;
                ResultKt.n(obj2);
                jVar = jVar3;
                c0543a.f60910c = null;
                c0543a.f60909b = 2;
            }
        }

        public a(kotlinx.coroutines.flow.i iVar, y4 y4Var) {
            this.f60904a = iVar;
            this.f60905b = y4Var;
        }

        @Override // kotlinx.coroutines.flow.i
        public Object collect(kotlinx.coroutines.flow.j jVar, Continuation continuation) {
            Object objCollect = this.f60904a.collect(new C0542a(jVar, this.f60905b), continuation);
            return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.f107790a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R, T] */
    /* JADX INFO: compiled from: Separators.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\b\b\u0000\u0010\u0001*\u00020\u0002\"\b\b\u0001\u0010\u0003*\u0002H\u00012\b\u0010\u0004\u001a\u0004\u0018\u0001H\u00032\b\u0010\u0005\u001a\u0004\u0018\u0001H\u0003H\n"}, d2 = {"<anonymous>", "R", "", "T", "before", "after"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.paging.SeparatorsKt$insertEventSeparators$separatorState$1", f = "Separators.kt", i = {}, l = {616}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b<R, T> extends SuspendLambda implements Function3<T, T, Continuation<? super R>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f60912a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f60913b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f60914c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function3<T, T, Continuation<? super R>, Object> f60915d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(Function3<? super T, ? super T, ? super Continuation<? super R>, ? extends Object> function3, Continuation<? super b> continuation) {
            super(3, continuation);
            this.f60915d = function3;
        }

        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to androidx.paging.z4$b<R, T> for r5v1 'this'  java.lang.Object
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
                int r1 = r5.f60912a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                kotlin.ResultKt.n(r6)
                return r6
            Ld:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L15:
                kotlin.ResultKt.n(r6)
                java.lang.Object r6 = r5.f60913b
                java.lang.Object r1 = r5.f60914c
                kotlin.jvm.functions.Function3<T, T, kotlin.coroutines.Continuation<? super R>, java.lang.Object> r3 = r5.f60915d
                r4 = 0
                r5.f60913b = r4
                r5.f60912a = r2
                java.lang.Object r6 = r3.r(r6, r1, r5)
                if (r6 != r0) goto L2a
                return r0
            L2a:
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.paging.z4.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function3
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object r(T t10, T t11, Continuation<? super R> continuation) {
            b bVar = new b(this.f60915d, continuation);
            bVar.f60913b = t10;
            bVar.f60914c = t11;
            return bVar.invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: Separators.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.paging.SeparatorsKt", f = "Separators.kt", i = {0, 0, 0, 0, 0, 0}, l = {org.objectweb.asm.w.f117739u1}, m = "insertInternalSeparators", n = {"$this$insertInternalSeparators", "generator", "outputList", "outputIndices", "item", "i"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "I$0"}, v = 1)
    static final class c<R, T extends R> extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f60916a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f60917b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f60918c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f60919d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f60920e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f60921f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f60922g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        /* synthetic */ Object f60923h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f60924i;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f60923h = obj;
            this.f60924i |= Integer.MIN_VALUE;
            return z4.d(null, null, this);
        }
    }

    public static final <R, T extends R> void a(@qd.l List<h5<R>> list, @qd.m R r10, @qd.m h5<T> h5Var, @qd.m h5<T> h5Var2, int i10, int i11) {
        Intrinsics.p(list, "<this>");
        int[] iArrJ = h5Var != null ? h5Var.j() : null;
        int[] iArrJ2 = h5Var2 != null ? h5Var2.j() : null;
        if (iArrJ != null && iArrJ2 != null) {
            iArrJ = CollectionsKt.Z5(CollectionsKt.v5(ArraysKt.j9(ArraysKt.s3(iArrJ, iArrJ2))));
        } else if (iArrJ == null && iArrJ2 != null) {
            iArrJ = iArrJ2;
        } else if (iArrJ == null || iArrJ2 != null) {
            throw new IllegalArgumentException("Separator page expected adjacentPageBefore or adjacentPageAfter, but both were null.");
        }
        b(list, r10, iArrJ, i10, i11);
    }

    public static final <T> void b(@qd.l List<h5<T>> list, @qd.m T t10, @qd.l int[] originalPageOffsets, int i10, int i11) {
        Intrinsics.p(list, "<this>");
        Intrinsics.p(originalPageOffsets, "originalPageOffsets");
        if (t10 == null) {
            return;
        }
        list.add(e(t10, originalPageOffsets, i10, i11));
    }

    @qd.l
    public static final <T extends R, R> kotlinx.coroutines.flow.i<b2<R>> c(@qd.l kotlinx.coroutines.flow.i<? extends b2<T>> iVar, @qd.l g5 terminalSeparatorType, @qd.l Function3<? super T, ? super T, ? super Continuation<? super R>, ? extends Object> generator) {
        Intrinsics.p(iVar, "<this>");
        Intrinsics.p(terminalSeparatorType, "terminalSeparatorType");
        Intrinsics.p(generator, "generator");
        return new a(iVar, new y4(terminalSeparatorType, new b(generator, null)));
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x00cb -> B:12:0x003f). Please report as a decompilation issue!!! */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <R, T extends R> Object d(@qd.l h5<T> h5Var, @qd.l Function3<? super T, ? super T, ? super Continuation<? super R>, ? extends Object> function3, @qd.l Continuation<? super h5<R>> continuation) {
        c cVar;
        ArrayList arrayList;
        ArrayList arrayList2;
        c cVar2;
        Function3<? super T, ? super T, ? super Continuation<? super R>, ? extends Object> function32;
        h5<T> h5Var2;
        int size;
        int i10;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i11 = cVar.f60924i;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                cVar.f60924i = i11 - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        }
        Object obj = cVar.f60923h;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i12 = cVar.f60924i;
        if (i12 == 0) {
            ResultKt.n(obj);
            if (h5Var.g().isEmpty()) {
                return h5Var;
            }
            int size2 = h5Var.g().size() + 4;
            ArrayList arrayList3 = new ArrayList(size2);
            arrayList = new ArrayList(size2);
            arrayList3.add(CollectionsKt.G2(h5Var.g()));
            List listH = h5Var.h();
            arrayList.add(new Integer(listH != null ? ((Number) CollectionsKt.G2(listH)).intValue() : 0));
            arrayList2 = arrayList3;
            cVar2 = cVar;
            function32 = function3;
            h5Var2 = h5Var;
            size = h5Var.g().size();
            i10 = 1;
            if (i10 < size) {
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            size = cVar.f60922g;
            int i13 = cVar.f60921f;
            Object obj2 = cVar.f60920e;
            ArrayList arrayList4 = (ArrayList) cVar.f60919d;
            arrayList2 = (ArrayList) cVar.f60918c;
            Function3<? super T, ? super T, ? super Continuation<? super R>, ? extends Object> function33 = (Function3) cVar.f60917b;
            h5<T> h5Var3 = (h5) cVar.f60916a;
            ResultKt.n(obj);
            ArrayList arrayList5 = arrayList4;
            c cVar3 = cVar;
            function32 = function33;
            ArrayList arrayList6 = arrayList2;
            ArrayList arrayList7 = arrayList5;
            if (obj != null) {
                arrayList6.add(obj);
                arrayList7.add(new Integer(i13));
            }
            arrayList6.add(obj2);
            arrayList7.add(new Integer(i13));
            i10 = i13 + 1;
            cVar2 = cVar3;
            arrayList = arrayList7;
            arrayList2 = arrayList6;
            h5Var2 = h5Var3;
            if (i10 < size) {
                Object obj3 = h5Var2.g().get(i10);
                d.a aVar = (Object) h5Var2.g().get(i10 - 1);
                cVar2.f60916a = h5Var2;
                cVar2.f60917b = function32;
                cVar2.f60918c = arrayList2;
                cVar2.f60919d = arrayList;
                cVar2.f60920e = obj3;
                cVar2.f60921f = i10;
                cVar2.f60922g = size;
                cVar2.f60924i = 1;
                Object objR = function32.r(aVar, obj3, cVar2);
                if (objR == coroutineSingletons) {
                    return coroutineSingletons;
                }
                h5Var3 = h5Var2;
                i13 = i10;
                obj = objR;
                arrayList5 = arrayList;
                cVar3 = cVar2;
                obj2 = obj3;
                ArrayList arrayList62 = arrayList2;
                ArrayList arrayList72 = arrayList5;
                if (obj != null) {
                }
                arrayList62.add(obj2);
                arrayList72.add(new Integer(i13));
                i10 = i13 + 1;
                cVar2 = cVar3;
                arrayList = arrayList72;
                arrayList2 = arrayList62;
                h5Var2 = h5Var3;
                if (i10 < size) {
                    return arrayList2.size() == h5Var2.g().size() ? h5Var2 : new h5(h5Var2.j(), arrayList2, h5Var2.i(), arrayList);
                }
            }
        }
    }

    @qd.l
    public static final <T> h5<T> e(@qd.l T separator, @qd.l int[] originalPageOffsets, int i10, int i11) {
        Intrinsics.p(separator, "separator");
        Intrinsics.p(originalPageOffsets, "originalPageOffsets");
        return new h5<>(originalPageOffsets, CollectionsKt.l(separator), i10, CollectionsKt.l(Integer.valueOf(i11)));
    }
}