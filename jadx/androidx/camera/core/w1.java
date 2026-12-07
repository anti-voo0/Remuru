package androidx.camera.core;

import android.graphics.Bitmap;
import androidx.camera.core.u1;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ImageCaptureExt.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aV\u0010\n\u001a\u00020\t*\u00020\u00002\u0010\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00012\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00042\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004H\u0086@¢\u0006\u0004\b\n\u0010\u000b\u001a^\u0010\u000f\u001a\u00020\u000e*\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0010\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00012\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00042\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004H\u0086@¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u0011*\u00020\u0000H\u0001¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Landroidx/camera/core/u1;", "Lkotlin/Function0;", "", "onCaptureStarted", "Lkotlin/Function1;", "", "onCaptureProcessProgressed", "Landroid/graphics/Bitmap;", "onPostviewBitmapAvailable", "Landroidx/camera/core/c2;", "c", "(Landroidx/camera/core/u1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/camera/core/u1$l;", "outputFileOptions", "Landroidx/camera/core/u1$m;", "b", "(Landroidx/camera/core/u1;Landroidx/camera/core/u1$l;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/camera/core/imagecapture/f1;", "a", "(Landroidx/camera/core/u1;)Landroidx/camera/core/imagecapture/f1;", "camera-core_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nImageCaptureExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageCaptureExt.kt\nandroidx/camera/core/ImageCaptureExtKt\n+ 2 CoroutineScope.kt\nkotlinx/coroutines/CoroutineScopeKt\n+ 3 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,203:1\n329#2:204\n329#2:216\n314#3,11:205\n314#3,11:217\n*S KotlinDebug\n*F\n+ 1 ImageCaptureExt.kt\nandroidx/camera/core/ImageCaptureExtKt\n*L\n50#1:204\n102#1:216\n52#1:205,11\n104#1:217,11\n*E\n"})
public final class w1 {

    /* JADX INFO: compiled from: ImageCaptureExt.kt */
    @Metadata(d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"androidx/camera/core/w1$a", "Landroidx/camera/core/u1$j;", "", "b", "()V", "", "progress", "a", "(I)V", "Landroid/graphics/Bitmap;", "bitmap", "e", "(Landroid/graphics/Bitmap;)V", "Landroidx/camera/core/c2;", "imageProxy", "c", "(Landroidx/camera/core/c2;)V", "Landroidx/camera/core/ImageCaptureException;", "exception", "d", "(Landroidx/camera/core/ImageCaptureException;)V", "camera-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a extends u1.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f5729a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function1<Integer, Unit> f5730b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function1<Bitmap, Unit> f5731c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef<j0> f5732d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.n<c2> f5733e;

        /* JADX WARN: Multi-variable type inference failed */
        a(Function0<Unit> function0, Function1<? super Integer, Unit> function1, Function1<? super Bitmap, Unit> function12, Ref.ObjectRef<j0> objectRef, kotlinx.coroutines.n<? super c2> nVar) {
            this.f5729a = function0;
            this.f5730b = function1;
            this.f5731c = function12;
            this.f5732d = objectRef;
            this.f5733e = nVar;
        }

        @Override // androidx.camera.core.u1.j
        public void a(int i10) {
            Function1<Integer, Unit> function1 = this.f5730b;
            if (function1 != null) {
                function1.invoke(Integer.valueOf(i10));
            }
        }

        @Override // androidx.camera.core.u1.j
        public void b() {
            Function0<Unit> function0 = this.f5729a;
            if (function0 != null) {
                function0.invoke();
            }
        }

        @Override // androidx.camera.core.u1.j
        public void c(@qd.l c2 imageProxy) {
            Intrinsics.p(imageProxy, "imageProxy");
            j0 j0Var = this.f5732d.f108336a;
            if (j0Var == null) {
                Intrinsics.S("delegatingCallback");
                throw null;
            }
            j0Var.f();
            kotlinx.coroutines.n<c2> nVar = this.f5733e;
            Result.Companion companion = Result.f107742b;
            nVar.resumeWith(imageProxy);
        }

        @Override // androidx.camera.core.u1.j
        public void d(@qd.l ImageCaptureException exception) {
            Intrinsics.p(exception, "exception");
            j0 j0Var = this.f5732d.f108336a;
            if (j0Var == null) {
                Intrinsics.S("delegatingCallback");
                throw null;
            }
            j0Var.f();
            kotlinx.coroutines.n<c2> nVar = this.f5733e;
            Result.Companion companion = Result.f107742b;
            nVar.resumeWith(ResultKt.a(exception));
        }

        @Override // androidx.camera.core.u1.j
        public void e(@qd.l Bitmap bitmap) {
            Intrinsics.p(bitmap, "bitmap");
            Function1<Bitmap, Unit> function1 = this.f5731c;
            if (function1 != null) {
                function1.invoke(bitmap);
            }
        }
    }

    /* JADX INFO: compiled from: ImageCaptureExt.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "", "d", "(Ljava/lang/Throwable;)V"}, k = 3, mv = {1, 8, 0})
    static final class b extends Lambda implements Function1<Throwable, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef<j0> f5734b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Ref.ObjectRef<j0> objectRef) {
            super(1);
            this.f5734b = objectRef;
        }

        public final void d(@qd.m Throwable th) {
            j0 j0Var = this.f5734b.f108336a;
            if (j0Var != null) {
                j0Var.f();
            } else {
                Intrinsics.S("delegatingCallback");
                throw null;
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
            d(th);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: ImageCaptureExt.kt */
    @Metadata(d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"androidx/camera/core/w1$c", "Landroidx/camera/core/u1$k;", "", "b", "()V", "", "progress", "a", "(I)V", "Landroid/graphics/Bitmap;", "bitmap", "c", "(Landroid/graphics/Bitmap;)V", "Landroidx/camera/core/u1$m;", "outputFileResults", "e", "(Landroidx/camera/core/u1$m;)V", "Landroidx/camera/core/ImageCaptureException;", "exception", "d", "(Landroidx/camera/core/ImageCaptureException;)V", "camera-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class c implements u1.k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f5735a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function1<Integer, Unit> f5736b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function1<Bitmap, Unit> f5737c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef<k0> f5738d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.n<u1.m> f5739e;

        /* JADX WARN: Multi-variable type inference failed */
        c(Function0<Unit> function0, Function1<? super Integer, Unit> function1, Function1<? super Bitmap, Unit> function12, Ref.ObjectRef<k0> objectRef, kotlinx.coroutines.n<? super u1.m> nVar) {
            this.f5735a = function0;
            this.f5736b = function1;
            this.f5737c = function12;
            this.f5738d = objectRef;
            this.f5739e = nVar;
        }

        @Override // androidx.camera.core.u1.k
        public void a(int i10) {
            Function1<Integer, Unit> function1 = this.f5736b;
            if (function1 != null) {
                function1.invoke(Integer.valueOf(i10));
            }
        }

        @Override // androidx.camera.core.u1.k
        public void b() {
            Function0<Unit> function0 = this.f5735a;
            if (function0 != null) {
                function0.invoke();
            }
        }

        @Override // androidx.camera.core.u1.k
        public void c(@qd.l Bitmap bitmap) {
            Intrinsics.p(bitmap, "bitmap");
            Function1<Bitmap, Unit> function1 = this.f5737c;
            if (function1 != null) {
                function1.invoke(bitmap);
            }
        }

        @Override // androidx.camera.core.u1.k
        public void d(@qd.l ImageCaptureException exception) {
            Intrinsics.p(exception, "exception");
            k0 k0Var = this.f5738d.f108336a;
            if (k0Var == null) {
                Intrinsics.S("delegatingCallback");
                throw null;
            }
            k0Var.f();
            kotlinx.coroutines.n<u1.m> nVar = this.f5739e;
            Result.Companion companion = Result.f107742b;
            nVar.resumeWith(ResultKt.a(exception));
        }

        @Override // androidx.camera.core.u1.k
        public void e(@qd.l u1.m outputFileResults) {
            Intrinsics.p(outputFileResults, "outputFileResults");
            k0 k0Var = this.f5738d.f108336a;
            if (k0Var == null) {
                Intrinsics.S("delegatingCallback");
                throw null;
            }
            k0Var.f();
            kotlinx.coroutines.n<u1.m> nVar = this.f5739e;
            Result.Companion companion = Result.f107742b;
            nVar.resumeWith(outputFileResults);
        }
    }

    /* JADX INFO: compiled from: ImageCaptureExt.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "", "d", "(Ljava/lang/Throwable;)V"}, k = 3, mv = {1, 8, 0})
    static final class d extends Lambda implements Function1<Throwable, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef<k0> f5740b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Ref.ObjectRef<k0> objectRef) {
            super(1);
            this.f5740b = objectRef;
        }

        public final void d(@qd.m Throwable th) {
            k0 k0Var = this.f5740b.f108336a;
            if (k0Var != null) {
                k0Var.f();
            } else {
                Intrinsics.S("delegatingCallback");
                throw null;
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
            d(th);
            return Unit.f107790a;
        }
    }

    @qd.m
    @androidx.annotation.m1
    public static final androidx.camera.core.imagecapture.f1 a(@qd.l u1 u1Var) {
        Intrinsics.p(u1Var, "<this>");
        androidx.camera.core.imagecapture.t0 t0VarF = u1Var.H0().f();
        if (t0VarF != null) {
            return t0VarF.q();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v2, types: [T, androidx.camera.core.k0] */
    @qd.m
    public static final Object b(@qd.l u1 u1Var, @qd.l u1.l lVar, @qd.m Function0<Unit> function0, @qd.m Function1<? super Integer, Unit> function1, @qd.m Function1<? super Bitmap, Unit> function12, @qd.l Continuation<? super u1.m> continuation) {
        Executor executorB;
        CoroutineContext.Element elementE = continuation.getContext().e(ContinuationInterceptor.X1);
        kotlinx.coroutines.m0 m0Var = elementE instanceof kotlinx.coroutines.m0 ? (kotlinx.coroutines.m0) elementE : null;
        if (m0Var != null) {
            executorB = kotlinx.coroutines.z1.b(m0Var);
        } else {
            executorB = androidx.camera.core.impl.utils.executor.c.b();
            Intrinsics.o(executorB, "directExecutor()");
        }
        kotlinx.coroutines.p pVar = new kotlinx.coroutines.p(IntrinsicsKt.e(continuation), 1);
        pVar.j0();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.f108336a = new k0(new c(function0, function1, function12, objectRef, pVar));
        pVar.Y(new d(objectRef));
        T t10 = objectRef.f108336a;
        if (t10 == 0) {
            Intrinsics.S("delegatingCallback");
            throw null;
        }
        u1Var.Y0(lVar, executorB, (k0) t10);
        Object objX = pVar.x();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objX;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v2, types: [T, androidx.camera.core.j0] */
    @qd.m
    public static final Object c(@qd.l u1 u1Var, @qd.m Function0<Unit> function0, @qd.m Function1<? super Integer, Unit> function1, @qd.m Function1<? super Bitmap, Unit> function12, @qd.l Continuation<? super c2> continuation) {
        Executor executorB;
        CoroutineContext.Element elementE = continuation.getContext().e(ContinuationInterceptor.X1);
        kotlinx.coroutines.m0 m0Var = elementE instanceof kotlinx.coroutines.m0 ? (kotlinx.coroutines.m0) elementE : null;
        if (m0Var != null) {
            executorB = kotlinx.coroutines.z1.b(m0Var);
        } else {
            executorB = androidx.camera.core.impl.utils.executor.c.b();
            Intrinsics.o(executorB, "directExecutor()");
        }
        kotlinx.coroutines.p pVar = new kotlinx.coroutines.p(IntrinsicsKt.e(continuation), 1);
        pVar.j0();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.f108336a = new j0(new a(function0, function1, function12, objectRef, pVar));
        pVar.Y(new b(objectRef));
        T t10 = objectRef.f108336a;
        if (t10 == 0) {
            Intrinsics.S("delegatingCallback");
            throw null;
        }
        u1Var.Z0(executorB, (j0) t10);
        Object objX = pVar.x();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objX;
    }

    public static /* synthetic */ Object d(u1 u1Var, u1.l lVar, Function0 function0, Function1 function1, Function1 function12, Continuation continuation, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            function0 = null;
        }
        if ((i10 & 4) != 0) {
            function1 = null;
        }
        if ((i10 & 8) != 0) {
            function12 = null;
        }
        return b(u1Var, lVar, function0, function1, function12, continuation);
    }

    public static /* synthetic */ Object e(u1 u1Var, Function0 function0, Function1 function1, Function1 function12, Continuation continuation, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            function0 = null;
        }
        if ((i10 & 2) != 0) {
            function1 = null;
        }
        if ((i10 & 4) != 0) {
            function12 = null;
        }
        return c(u1Var, function0, function1, function12, continuation);
    }
}