package androidx.compose.ui.scrollcapture;

import androidx.camera.camera2.internal.o3;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: ComposeScrollCaptureCallback.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0015\b\u0002\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\"\u0010\u0007\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0005H\u0082@¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ \u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0002H\u0086@¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0018\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0005H\u0086@¢\u0006\u0004\b\u0017\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R0\u0010\u0007\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR$\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u00058\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0015\u0010\u001d\u001a\u0004\b\u001a\u0010\u001e¨\u0006 "}, d2 = {"Landroidx/compose/ui/scrollcapture/g;", "", "", "viewportSize", "Lkotlin/Function2;", "", "Lkotlin/coroutines/Continuation;", "scrollBy", "<init>", "(ILkotlin/jvm/functions/Function2;)V", "delta", "", "e", "(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "d", "()V", "min", "max", "f", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "offset", "c", "(I)I", "g", "a", "I", "b", "Lkotlin/jvm/functions/Function2;", "value", "F", "()F", "scrollAmount", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nComposeScrollCaptureCallback.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComposeScrollCaptureCallback.android.kt\nandroidx/compose/ui/scrollcapture/RelativeScroller\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,307:1\n1#2:308\n*E\n"})
final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f35868a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Function2<Float, Continuation<? super Float>, Object> f35869b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f35870c;

    /* JADX INFO: compiled from: ComposeScrollCaptureCallback.android.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.ui.scrollcapture.RelativeScroller", f = "ComposeScrollCaptureCallback.android.kt", i = {}, l = {296}, m = "scrollBy", n = {}, s = {}, v = 1)
    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f35871a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f35873c;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f35871a = obj;
            this.f35873c |= Integer.MIN_VALUE;
            return g.this.e(0.0f, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public g(int i10, @qd.l Function2<? super Float, ? super Continuation<? super Float>, ? extends Object> function2) {
        this.f35868a = i10;
        this.f35869b = function2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(float f10, Continuation<? super Unit> continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f35873c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f35873c = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        }
        Object objInvoke = aVar.f35871a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = aVar.f35873c;
        if (i11 == 0) {
            ResultKt.n(objInvoke);
            Function2<Float, Continuation<? super Float>, Object> function2 = this.f35869b;
            Float f11 = new Float(f10);
            aVar.f35873c = 1;
            objInvoke = function2.invoke(f11, aVar);
            if (objInvoke == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(objInvoke);
        }
        this.f35870c += ((Number) objInvoke).floatValue();
        return Unit.f107790a;
    }

    public final float b() {
        return this.f35870c;
    }

    public final int c(int i10) {
        return RangesKt.I(i10 - MathKt.L0(this.f35870c), 0, this.f35868a);
    }

    public final void d() {
        this.f35870c = 0.0f;
    }

    @qd.m
    public final Object f(int i10, int i11, @qd.l Continuation<? super Unit> continuation) {
        if (i10 > i11) {
            throw new IllegalArgumentException(androidx.compose.foundation.text.input.j.a("Expected min=", i10, " ≤ max=", i11).toString());
        }
        int i12 = i11 - i10;
        int i13 = this.f35868a;
        if (i12 > i13) {
            StringBuilder sbA = o3.a("Expected range (", i12, ") to be ≤ viewportSize=");
            sbA.append(this.f35868a);
            throw new IllegalArgumentException(sbA.toString().toString());
        }
        float f10 = i10;
        float f11 = this.f35870c;
        if (f10 >= f11 && i11 <= f11 + i13) {
            return Unit.f107790a;
        }
        Object objG = g(((i12 / 2) + i10) - (i13 / 2), continuation);
        return objG == CoroutineSingletons.COROUTINE_SUSPENDED ? objG : Unit.f107790a;
    }

    @qd.m
    public final Object g(float f10, @qd.l Continuation<? super Unit> continuation) {
        Object objE = e(f10 - this.f35870c, continuation);
        return objE == CoroutineSingletons.COROUTINE_SUSPENDED ? objE : Unit.f107790a;
    }
}