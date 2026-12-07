package kotlinx.coroutines.internal;

import androidx.compose.foundation.layout.bc;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.b1;
import kotlinx.coroutines.w2;

/* JADX INFO: compiled from: MainDispatchers.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\r\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u001d\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J+\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0018\u001a\u00020\u00172\n\u0010\u001b\u001a\u00060\u0019j\u0002`\u001a2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ#\u0010\u001f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\n\u0010\u001b\u001a\u00060\u0019j\u0002`\u001aH\u0016¢\u0006\u0004\b\u001f\u0010 J%\u0010$\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u00172\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!H\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0005H\u0016¢\u0006\u0004\b&\u0010'R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010.\u001a\u00020\u00018VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b,\u0010-¨\u0006/"}, d2 = {"Lkotlinx/coroutines/internal/k0;", "Lkotlinx/coroutines/w2;", "Lkotlinx/coroutines/b1;", "", "cause", "", "errorHint", "<init>", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "", "b1", "()Ljava/lang/Void;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "H0", "(Lkotlin/coroutines/CoroutineContext;)Z", "", "parallelism", "name", "Lkotlinx/coroutines/m0;", "M0", "(ILjava/lang/String;)Lkotlinx/coroutines/m0;", "", "timeMillis", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "block", "Lkotlinx/coroutines/m1;", "l0", "(JLjava/lang/Runnable;Lkotlin/coroutines/CoroutineContext;)Lkotlinx/coroutines/m1;", "W0", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Runnable;)Ljava/lang/Void;", "Lkotlinx/coroutines/n;", "", "continuation", "h1", "(JLkotlinx/coroutines/n;)Ljava/lang/Void;", "toString", "()Ljava/lang/String;", "c", "Ljava/lang/Throwable;", "d", "Ljava/lang/String;", "U0", "()Lkotlinx/coroutines/w2;", "immediate", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMainDispatchers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MainDispatchers.kt\nkotlinx/coroutines/internal/MissingMainCoroutineDispatcher\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,130:1\n1#2:131\n*E\n"})
final class k0 extends w2 implements kotlinx.coroutines.b1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private final Throwable f110453c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private final String f110454d;

    public /* synthetic */ k0(Throwable th, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(th, (i10 & 2) != 0 ? null : str);
    }

    private final Void b1() {
        String strConcat;
        if (this.f110453c == null) {
            j0.e();
            throw null;
        }
        String str = this.f110454d;
        if (str == null || (strConcat = ". ".concat(str)) == null) {
            strConcat = "";
        }
        throw new IllegalStateException("Module with the Main dispatcher had failed to initialize".concat(strConcat), this.f110453c);
    }

    @Override // kotlinx.coroutines.m0
    public boolean H0(@qd.l CoroutineContext coroutineContext) {
        b1();
        throw null;
    }

    @Override // kotlinx.coroutines.w2, kotlinx.coroutines.m0
    @qd.l
    public kotlinx.coroutines.m0 M0(int i10, @qd.m String str) {
        b1();
        throw null;
    }

    @Override // kotlinx.coroutines.w2
    @qd.l
    public w2 U0() {
        return this;
    }

    @qd.l
    public Void W0(@qd.l CoroutineContext coroutineContext, @qd.l Runnable runnable) {
        b1();
        throw null;
    }

    @Override // kotlinx.coroutines.b1
    public void c0(long j10, kotlinx.coroutines.n nVar) {
        b1();
        throw null;
    }

    @qd.l
    public Void h1(long j10, @qd.l kotlinx.coroutines.n<? super Unit> nVar) {
        b1();
        throw null;
    }

    @Override // kotlinx.coroutines.b1
    @qd.l
    public kotlinx.coroutines.m1 l0(long j10, @qd.l Runnable runnable, @qd.l CoroutineContext coroutineContext) {
        b1();
        throw null;
    }

    @Override // kotlinx.coroutines.b1
    @Deprecated(level = DeprecationLevel.ERROR, message = "Deprecated without replacement as an internal method never intended for public use")
    @qd.m
    public Object p0(long j10, @qd.l Continuation<? super Unit> continuation) {
        return b1.a.a(this, j10, continuation);
    }

    @Override // kotlinx.coroutines.m0
    public void q0(CoroutineContext coroutineContext, Runnable runnable) {
        b1();
        throw null;
    }

    @Override // kotlinx.coroutines.w2, kotlinx.coroutines.m0
    @qd.l
    public String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("Dispatchers.Main[missing");
        if (this.f110453c != null) {
            str = ", cause=" + this.f110453c;
        } else {
            str = "";
        }
        return bc.a(sb2, str, ']');
    }

    public k0(@qd.m Throwable th, @qd.m String str) {
        this.f110453c = th;
        this.f110454d = str;
    }
}