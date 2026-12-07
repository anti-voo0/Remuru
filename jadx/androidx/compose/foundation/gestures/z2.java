package androidx.compose.foundation.gestures;

import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ForEachGesture.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a=\u0010\u0007\u001a\u00020\u0003*\u00020\u00002'\u0010\u0006\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0001¢\u0006\u0002\b\u0005H\u0087@¢\u0006\u0004\b\u0007\u0010\b\u001a\u0013\u0010\u000b\u001a\u00020\n*\u00020\tH\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u0014\u0010\r\u001a\u00020\u0003*\u00020\u0000H\u0080@¢\u0006\u0004\b\r\u0010\u000e\u001a\u001e\u0010\u0011\u001a\u00020\u0003*\u00020\t2\b\b\u0002\u0010\u0010\u001a\u00020\u000fH\u0080@¢\u0006\u0004\b\u0011\u0010\u0012\u001a=\u0010\u0013\u001a\u00020\u0003*\u00020\u00002'\u0010\u0006\u001a#\b\u0001\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0001¢\u0006\u0002\b\u0005H\u0086@¢\u0006\u0004\b\u0013\u0010\b¨\u0006\u0014"}, d2 = {"Landroidx/compose/ui/input/pointer/n0;", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "block", "f", "(Landroidx/compose/ui/input/pointer/n0;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/ui/input/pointer/c;", "", "a", "(Landroidx/compose/ui/input/pointer/c;)Z", "c", "(Landroidx/compose/ui/input/pointer/n0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/ui/input/pointer/u;", "pass", "b", "(Landroidx/compose/ui/input/pointer/c;Landroidx/compose/ui/input/pointer/u;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "e", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nForEachGesture.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ForEachGesture.kt\nandroidx/compose/foundation/gestures/ForEachGestureKt\n+ 2 CoroutineScope.kt\nkotlinx/coroutines/CoroutineScopeKt\n+ 3 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,120:1\n326#2:121\n326#2:136\n103#3:122\n35#3,5:123\n104#3:128\n103#3:129\n35#3,5:130\n104#3:135\n*S KotlinDebug\n*F\n+ 1 ForEachGesture.kt\nandroidx/compose/foundation/gestures/ForEachGestureKt\n*L\n45#1:121\n98#1:136\n71#1:122\n71#1:123,5\n71#1:128\n85#1:129\n85#1:130,5\n85#1:135\n*E\n"})
public final class z2 {

    /* JADX INFO: compiled from: ForEachGesture.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/c;", "", "<anonymous>", "(Landroidx/compose/ui/input/pointer/c;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.ForEachGestureKt$awaitAllPointersUp$2", f = "ForEachGesture.kt", i = {}, l = {75}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends RestrictedSuspendLambda implements Function2<androidx.compose.ui.input.pointer.c, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f9492b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private /* synthetic */ Object f9493c;

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(2, continuation);
            aVar.f9493c = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f9492b;
            if (i10 == 0) {
                ResultKt.n(obj);
                androidx.compose.ui.input.pointer.c cVar = (androidx.compose.ui.input.pointer.c) this.f9493c;
                this.f9492b = 1;
                if (z2.d(cVar, null, this, 1, null) == coroutineSingletons) {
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
        public final Object invoke(androidx.compose.ui.input.pointer.c cVar, Continuation<? super Unit> continuation) {
            return ((a) create(cVar, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: ForEachGesture.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.ForEachGestureKt", f = "ForEachGesture.kt", i = {0, 0}, l = {org.objectweb.asm.w.f117749w1}, m = "awaitAllPointersUp", n = {"$this$awaitAllPointersUp", "pass"}, s = {"L$0", "L$1"}, v = 1)
    static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f9494a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f9495b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f9496c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f9497d;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f9496c = obj;
            this.f9497d |= Integer.MIN_VALUE;
            return z2.b(null, null, this);
        }
    }

    /* JADX INFO: compiled from: ForEachGesture.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/c;", "", "<anonymous>", "(Landroidx/compose/ui/input/pointer/c;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.ForEachGestureKt$awaitEachGesture$2", f = "ForEachGesture.kt", i = {0, 1, 2}, l = {102, 105, org.objectweb.asm.w.W1}, m = "invokeSuspend", n = {"$this$awaitPointerEventScope", "$this$awaitPointerEventScope", "$this$awaitPointerEventScope"}, s = {"L$0", "L$0", "L$0"}, v = 1)
    static final class c extends RestrictedSuspendLambda implements Function2<androidx.compose.ui.input.pointer.c, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f9498b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private /* synthetic */ Object f9499c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ CoroutineContext f9500d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.ui.input.pointer.c, Continuation<? super Unit>, Object> f9501e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        c(CoroutineContext coroutineContext, Function2<? super androidx.compose.ui.input.pointer.c, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f9500d = coroutineContext;
            this.f9501e = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.f9500d, this.f9501e, continuation);
            cVar.f9499c = obj;
            return cVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:26:0x0058, code lost:
        
            if (r9 != r0) goto L12;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x006f, code lost:
        
            if (r9 == r0) goto L34;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:32:0x0067  */
        /* JADX WARN: Removed duplicated region for block: B:35:0x0072  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x0073  */
        /* JADX WARN: Removed duplicated region for block: B:38:0x0042 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Type inference failed for: r1v0, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1 */
        /* JADX WARN: Type inference failed for: r1v10 */
        /* JADX WARN: Type inference failed for: r1v11 */
        /* JADX WARN: Type inference failed for: r1v18 */
        /* JADX WARN: Type inference failed for: r1v19 */
        /* JADX WARN: Type inference failed for: r1v2, types: [androidx.compose.ui.input.pointer.c, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r1v20 */
        /* JADX WARN: Type inference failed for: r1v21 */
        /* JADX WARN: Type inference failed for: r1v22 */
        /* JADX WARN: Type inference failed for: r1v3, types: [androidx.compose.ui.input.pointer.c, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r1v7 */
        /* JADX WARN: Type inference failed for: r9v12 */
        /* JADX WARN: Type inference failed for: r9v5, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r9v8 */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0058 -> B:12:0x0027). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x006f -> B:12:0x0027). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            ?? r92;
            ?? r12;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            ?? r13 = this.f9498b;
            try {
            } catch (CancellationException e10) {
                e = e10;
                if (kotlinx.coroutines.o2.D(this.f9500d)) {
                }
            }
            if (r13 == 0) {
                ResultKt.n(obj);
                r92 = (androidx.compose.ui.input.pointer.c) this.f9499c;
                if (kotlinx.coroutines.o2.D(this.f9500d)) {
                }
            } else {
                if (r13 != 1) {
                    if (r13 == 2) {
                        androidx.compose.ui.input.pointer.c cVar = (androidx.compose.ui.input.pointer.c) this.f9499c;
                        ResultKt.n(obj);
                        r12 = cVar;
                    } else {
                        if (r13 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        androidx.compose.ui.input.pointer.c cVar2 = (androidx.compose.ui.input.pointer.c) this.f9499c;
                        ResultKt.n(obj);
                        r12 = cVar2;
                    }
                    r92 = r12;
                    if (kotlinx.coroutines.o2.D(this.f9500d)) {
                        return Unit.f107790a;
                    }
                    try {
                    } catch (CancellationException e11) {
                        r13 = r92;
                        e = e11;
                        if (kotlinx.coroutines.o2.D(this.f9500d)) {
                            throw e;
                        }
                        this.f9499c = r13;
                        this.f9498b = 3;
                        Object objD = z2.d(r13, null, this, 1, null);
                        r12 = r13;
                    }
                    Function2 function2 = this.f9501e;
                    this.f9499c = r92;
                    this.f9498b = 1;
                    if (function2.invoke(r92, this) != coroutineSingletons) {
                        r13 = r92;
                        this.f9499c = r13;
                        this.f9498b = 2;
                        Object objD2 = z2.d(r13, null, this, 1, null);
                        r12 = r13;
                    }
                    return coroutineSingletons;
                }
                androidx.compose.ui.input.pointer.c cVar3 = (androidx.compose.ui.input.pointer.c) this.f9499c;
                ResultKt.n(obj);
                r13 = cVar3;
                this.f9499c = r13;
                this.f9498b = 2;
                Object objD22 = z2.d(r13, null, this, 1, null);
                r12 = r13;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(androidx.compose.ui.input.pointer.c cVar, Continuation<? super Unit> continuation) {
            return ((c) create(cVar, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: ForEachGesture.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.ForEachGestureKt", f = "ForEachGesture.kt", i = {0, 0, 0, 1, 1, 1, 2, 2, 2}, l = {48, 51, 56}, m = "forEachGesture", n = {"$this$forEachGesture", "block", "currentContext", "$this$forEachGesture", "block", "currentContext", "$this$forEachGesture", "block", "currentContext"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2"}, v = 1)
    static final class d extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f9502a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f9503b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f9504c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f9505d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f9506e;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f9505d = obj;
            this.f9506e |= Integer.MIN_VALUE;
            return z2.f(null, null, this);
        }
    }

    public static final boolean a(@qd.l androidx.compose.ui.input.pointer.c cVar) {
        List<androidx.compose.ui.input.pointer.f0> listE = cVar.Z8().e();
        int size = listE.size();
        boolean z10 = false;
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                break;
            }
            if (listE.get(i10).z()) {
                z10 = true;
                break;
            }
            i10++;
        }
        return !z10;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0041, code lost:
    
        if (a(r7) == false) goto L16;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x004d -> B:19:0x0050). Please report as a decompilation issue!!! */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(@qd.l androidx.compose.ui.input.pointer.c cVar, @qd.l androidx.compose.ui.input.pointer.u uVar, @qd.l Continuation<? super Unit> continuation) {
        b bVar;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i10 = bVar.f9497d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f9497d = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        }
        Object objW8 = bVar.f9496c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = bVar.f9497d;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            androidx.compose.ui.input.pointer.u uVar2 = (androidx.compose.ui.input.pointer.u) bVar.f9495b;
            androidx.compose.ui.input.pointer.c cVar2 = (androidx.compose.ui.input.pointer.c) bVar.f9494a;
            ResultKt.n(objW8);
            uVar = uVar2;
            cVar = cVar2;
            List<androidx.compose.ui.input.pointer.f0> listE = ((androidx.compose.ui.input.pointer.s) objW8).e();
            int size = listE.size();
            int i12 = 0;
            while (i12 < size) {
                if (listE.get(i12).z()) {
                    bVar.f9494a = cVar;
                    bVar.f9495b = uVar;
                    bVar.f9497d = 1;
                    objW8 = cVar.W8(uVar, bVar);
                    if (objW8 == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    List<androidx.compose.ui.input.pointer.f0> listE2 = ((androidx.compose.ui.input.pointer.s) objW8).e();
                    int size2 = listE2.size();
                    int i122 = 0;
                    while (i122 < size2) {
                    }
                } else {
                    i122++;
                }
            }
            return Unit.f107790a;
        }
        ResultKt.n(objW8);
    }

    @qd.m
    public static final Object c(@qd.l androidx.compose.ui.input.pointer.n0 n0Var, @qd.l Continuation<? super Unit> continuation) {
        Object objT6 = n0Var.T6(new a(2, null), continuation);
        return objT6 == CoroutineSingletons.COROUTINE_SUSPENDED ? objT6 : Unit.f107790a;
    }

    public static /* synthetic */ Object d(androidx.compose.ui.input.pointer.c cVar, androidx.compose.ui.input.pointer.u uVar, Continuation continuation, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            uVar = androidx.compose.ui.input.pointer.u.Final;
        }
        return b(cVar, uVar, continuation);
    }

    @qd.m
    public static final Object e(@qd.l androidx.compose.ui.input.pointer.n0 n0Var, @qd.l Function2<? super androidx.compose.ui.input.pointer.c, ? super Continuation<? super Unit>, ? extends Object> function2, @qd.l Continuation<? super Unit> continuation) {
        Object objT6 = n0Var.T6(new c(continuation.getContext(), function2, null), continuation);
        return objT6 == CoroutineSingletons.COROUTINE_SUSPENDED ? objT6 : Unit.f107790a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x008f, code lost:
    
        if (r10 != r1) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00a9, code lost:
    
        if (r10 == r1) goto L40;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0072 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v6, types: [java.lang.Object, kotlin.coroutines.CoroutineContext] */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v2, types: [androidx.compose.ui.input.pointer.n0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v3, types: [androidx.compose.ui.input.pointer.n0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r8v0, types: [androidx.compose.ui.input.pointer.n0] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Object, kotlin.coroutines.CoroutineContext] */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x008f -> B:18:0x0050). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x00a9 -> B:18:0x0050). Please report as a decompilation issue!!! */
    @Deprecated(message = "Use awaitEachGesture instead. forEachGesture() can drop events between gestures.", replaceWith = @ReplaceWith(expression = "awaitEachGesture(block)", imports = {}))
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object f(@qd.l androidx.compose.ui.input.pointer.n0 n0Var, @qd.l Function2<? super androidx.compose.ui.input.pointer.n0, ? super Continuation<? super Unit>, ? extends Object> function2, @qd.l Continuation<? super Unit> continuation) {
        d dVar;
        ?? context;
        ?? r82;
        ?? r83;
        ?? r22;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i10 = dVar.f9506e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f9506e = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new d(continuation);
            }
        }
        Object obj = dVar.f9505d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        ?? r23 = dVar.f9506e;
        try {
        } catch (CancellationException e10) {
            e = e10;
            if (kotlinx.coroutines.o2.D(n0Var)) {
            }
        }
        if (r23 == 0) {
            ResultKt.n(obj);
            r82 = n0Var;
            context = dVar.getContext();
            if (kotlinx.coroutines.o2.D(context)) {
            }
        } else {
            if (r23 != 1) {
                if (r23 == 2) {
                    CoroutineContext coroutineContext = (CoroutineContext) dVar.f9504c;
                    function2 = (Function2) dVar.f9503b;
                    androidx.compose.ui.input.pointer.n0 n0Var2 = (androidx.compose.ui.input.pointer.n0) dVar.f9502a;
                    ResultKt.n(obj);
                    r22 = n0Var2;
                    r83 = coroutineContext;
                } else {
                    if (r23 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    CoroutineContext coroutineContext2 = (CoroutineContext) dVar.f9504c;
                    function2 = (Function2) dVar.f9503b;
                    androidx.compose.ui.input.pointer.n0 n0Var3 = (androidx.compose.ui.input.pointer.n0) dVar.f9502a;
                    ResultKt.n(obj);
                    r22 = n0Var3;
                    r83 = coroutineContext2;
                }
                context = r83;
                r82 = r22;
                if (kotlinx.coroutines.o2.D(context)) {
                    return Unit.f107790a;
                }
                try {
                } catch (CancellationException e11) {
                    r23 = r82;
                    n0Var = context;
                    e = e11;
                    if (kotlinx.coroutines.o2.D(n0Var)) {
                        throw e;
                    }
                    dVar.f9502a = r23;
                    dVar.f9503b = function2;
                    dVar.f9504c = n0Var;
                    dVar.f9506e = 3;
                    Object objC = c(r23, dVar);
                    r22 = r23;
                    r83 = n0Var;
                }
                dVar.f9502a = r82;
                dVar.f9503b = function2;
                dVar.f9504c = context;
                dVar.f9506e = 1;
                if (function2.invoke(r82, dVar) != coroutineSingletons) {
                    r23 = r82;
                    n0Var = context;
                    dVar.f9502a = r23;
                    dVar.f9503b = function2;
                    dVar.f9504c = n0Var;
                    dVar.f9506e = 2;
                    Object objC2 = c(r23, dVar);
                    r22 = r23;
                    r83 = n0Var;
                }
                return coroutineSingletons;
            }
            CoroutineContext coroutineContext3 = (CoroutineContext) dVar.f9504c;
            function2 = (Function2) dVar.f9503b;
            androidx.compose.ui.input.pointer.n0 n0Var4 = (androidx.compose.ui.input.pointer.n0) dVar.f9502a;
            ResultKt.n(obj);
            r23 = n0Var4;
            n0Var = coroutineContext3;
            dVar.f9502a = r23;
            dVar.f9503b = function2;
            dVar.f9504c = n0Var;
            dVar.f9506e = 2;
            Object objC22 = c(r23, dVar);
            r22 = r23;
            r83 = n0Var;
        }
    }
}