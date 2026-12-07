package androidx.compose.material.pullrefresh;

import androidx.compose.ui.unit.d0;
import androidx.compose.ui.unit.e0;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import org.objectweb.asm.w;

/* JADX INFO: compiled from: PullRefresh.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001Be\u0012!\u0010\u0007\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00030\u0002\u00121\u0010\f\u001a-\b\u0001\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0018\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0012\u001a\u00020\u001aH\u0096@¢\u0006\u0004\b\u001b\u0010\u001cR/\u0010\u0007\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR?\u0010\f\u001a-\b\u0001\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Landroidx/compose/material/pullrefresh/o;", "Landroidx/compose/ui/input/nestedscroll/a;", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "pullDelta", "onPull", "Lkotlin/Function2;", "flingVelocity", "Lkotlin/coroutines/Continuation;", "", "onRelease", "", "enabled", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Z)V", "Lo0/g;", "available", "Landroidx/compose/ui/input/nestedscroll/g;", "source", "ja", "(JI)J", "consumed", "L2", "(JJI)J", "Landroidx/compose/ui/unit/d0;", "k5", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Lkotlin/jvm/functions/Function1;", "b", "Lkotlin/jvm/functions/Function2;", "c", "Z", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPullRefresh.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PullRefresh.kt\nandroidx/compose/material/pullrefresh/PullRefreshNestedScrollConnection\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n*L\n1#1,101:1\n69#2:102\n69#2:105\n69#2:112\n69#2:115\n70#3:103\n70#3:106\n53#3,3:109\n70#3:113\n70#3:116\n53#3,3:119\n22#4:104\n22#4:107\n22#4:114\n22#4:117\n30#5:108\n30#5:118\n*S KotlinDebug\n*F\n+ 1 PullRefresh.kt\nandroidx/compose/material/pullrefresh/PullRefreshNestedScrollConnection\n*L\n80#1:102\n81#1:105\n92#1:112\n93#1:115\n80#1:103\n81#1:106\n81#1:109,3\n92#1:113\n93#1:116\n93#1:119,3\n80#1:104\n81#1:107\n92#1:114\n93#1:117\n81#1:108\n93#1:118\n*E\n"})
final class o implements androidx.compose.ui.input.nestedscroll.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Function1<Float, Float> f18761a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Function2<Float, Continuation<? super Float>, Object> f18762b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f18763c;

    /* JADX INFO: compiled from: PullRefresh.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.material.pullrefresh.PullRefreshNestedScrollConnection", f = "PullRefresh.kt", i = {}, l = {w.K1}, m = "onPreFling-QWom1Mo", n = {}, s = {}, v = 1)
    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float f18764a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f18765b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f18767d;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f18765b = obj;
            this.f18767d |= Integer.MIN_VALUE;
            return o.this.k5(0L, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public o(@qd.l Function1<? super Float, Float> function1, @qd.l Function2<? super Float, ? super Continuation<? super Float>, ? extends Object> function2, boolean z10) {
        this.f18761a = function1;
        this.f18762b = function2;
        this.f18763c = z10;
    }

    @Override // androidx.compose.ui.input.nestedscroll.a
    public long L2(long j10, long j11, int i10) {
        if (!this.f18763c) {
            o0.g.f114490b.getClass();
            return o0.g.f114491c;
        }
        androidx.compose.ui.input.nestedscroll.g.f33759b.getClass();
        if (i10 == androidx.compose.ui.input.nestedscroll.g.f33760c) {
            int i11 = (int) (j11 & 4294967295L);
            if (Float.intBitsToFloat(i11) > 0.0f) {
                return (4294967295L & ((long) Float.floatToRawIntBits(this.f18761a.invoke(Float.valueOf(Float.intBitsToFloat(i11))).floatValue()))) | (Float.floatToRawIntBits(0.0f) << 32);
            }
        }
        o0.g.f114490b.getClass();
        return o0.g.f114491c;
    }

    @Override // androidx.compose.ui.input.nestedscroll.a
    public long ja(long j10, int i10) {
        if (!this.f18763c) {
            o0.g.f114490b.getClass();
            return o0.g.f114491c;
        }
        androidx.compose.ui.input.nestedscroll.g.f33759b.getClass();
        if (i10 == androidx.compose.ui.input.nestedscroll.g.f33760c) {
            int i11 = (int) (j10 & 4294967295L);
            if (Float.intBitsToFloat(i11) < 0.0f) {
                float fFloatValue = this.f18761a.invoke(Float.valueOf(Float.intBitsToFloat(i11))).floatValue();
                return (((long) Float.floatToRawIntBits(0.0f)) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(fFloatValue)));
            }
        }
        o0.g.f114490b.getClass();
        return o0.g.f114491c;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.compose.ui.input.nestedscroll.a
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object k5(long j10, @qd.l Continuation<? super d0> continuation) {
        a aVar;
        float f10;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f18767d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f18767d = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        }
        Object objInvoke = aVar.f18765b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = aVar.f18767d;
        if (i11 == 0) {
            ResultKt.n(objInvoke);
            Function2<Float, Continuation<? super Float>, Object> function2 = this.f18762b;
            Float f11 = new Float(d0.n(j10));
            f10 = 0.0f;
            aVar.f18764a = 0.0f;
            aVar.f18767d = 1;
            objInvoke = function2.invoke(f11, aVar);
            if (objInvoke == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f10 = aVar.f18764a;
            ResultKt.n(objInvoke);
        }
        return d0.b(e0.a(f10, ((Number) objInvoke).floatValue()));
    }
}