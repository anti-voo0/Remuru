package kotlinx.coroutines.channels;

import androidx.camera.camera2.internal.y4;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.channels.t;
import kotlinx.coroutines.internal.UndeliveredElementException;

/* JADX INFO: compiled from: ConflatedBufferedChannel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\n\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B;\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\"\b\u0002\u0010\n\u001a\u001c\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007j\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001`\t¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\u00102\u0006\u0010\r\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u00102\u0006\u0010\r\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u0018\u0010\u0014\u001a\u00020\b2\u0006\u0010\r\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\u0014\u0010\u0015J\u0018\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00028\u0000H\u0090@¢\u0006\u0004\b\u0016\u0010\u0015J\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\b0\u00102\u0006\u0010\r\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J%\u0010\u001c\u001a\u00020\b2\n\u0010\u001a\u001a\u0006\u0012\u0002\b\u00030\u00192\b\u0010\r\u001a\u0004\u0018\u00010\u001bH\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u000eH\u0010¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\"R\u0014\u0010$\u001a\u00020\u000e8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b#\u0010\u001f¨\u0006%"}, d2 = {"Lkotlinx/coroutines/channels/d0;", "E", "Lkotlinx/coroutines/channels/n;", "", "capacity", "Lkotlinx/coroutines/channels/j;", "onBufferOverflow", "Lkotlin/Function1;", "", "Lkotlinx/coroutines/internal/OnUndeliveredElement;", "onUndeliveredElement", "<init>", "(ILkotlinx/coroutines/channels/j;Lkotlin/jvm/functions/Function1;)V", "element", "", "isSendOp", "Lkotlinx/coroutines/channels/t;", "E2", "(Ljava/lang/Object;Z)Ljava/lang/Object;", "D2", "r0", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "W1", "n", "(Ljava/lang/Object;)Ljava/lang/Object;", "Lkotlinx/coroutines/selects/m;", "select", "", "Q1", "(Lkotlinx/coroutines/selects/m;Ljava/lang/Object;)V", "m2", "()Z", "m", "I", "Lkotlinx/coroutines/channels/j;", "f1", "isConflatedDropOldest", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nConflatedBufferedChannel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConflatedBufferedChannel.kt\nkotlinx/coroutines/channels/ConflatedBufferedChannel\n+ 2 Channel.kt\nkotlinx/coroutines/channels/ChannelKt\n*L\n1#1,90:1\n562#2,2:91\n529#2,2:93\n529#2,2:95\n562#2,2:97\n*S KotlinDebug\n*F\n+ 1 ConflatedBufferedChannel.kt\nkotlinx/coroutines/channels/ConflatedBufferedChannel\n*L\n33#1:91,2\n45#1:93,2\n77#1:95,2\n80#1:97,2\n*E\n"})
public class d0<E> extends n<E> {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f109152m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.l
    private final j f109153n;

    public /* synthetic */ d0(int i10, j jVar, Function1 function1, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, jVar, (i11 & 4) != 0 ? null : function1);
    }

    static /* synthetic */ <E> Object B2(d0<E> d0Var, E e10, Continuation<? super Unit> continuation) throws Throwable {
        UndeliveredElementException undeliveredElementExceptionC;
        Object objE2 = d0Var.E2(e10, true);
        if (!(objE2 instanceof t.a)) {
            return Unit.f107790a;
        }
        t.f(objE2);
        Function1<E, Unit> function1 = d0Var.f109205b;
        if (function1 == null || (undeliveredElementExceptionC = kotlinx.coroutines.internal.p0.c(function1, e10, null, 2, null)) == null) {
            throw d0Var.N0();
        }
        ExceptionsKt.a(undeliveredElementExceptionC, d0Var.N0());
        throw undeliveredElementExceptionC;
    }

    static <E> Object C2(d0<E> d0Var, E e10, Continuation<? super Boolean> continuation) {
        Object objE2 = d0Var.E2(e10, true);
        if (objE2 instanceof t.c) {
            return Boolean.FALSE;
        }
        return Boolean.TRUE;
    }

    private final Object D2(E e10, boolean z10) {
        Function1<E, Unit> function1;
        UndeliveredElementException undeliveredElementExceptionC;
        Object objN = super.n(e10);
        if (!(objN instanceof t.c) || (objN instanceof t.a)) {
            return objN;
        }
        if (z10 && (function1 = this.f109205b) != null && (undeliveredElementExceptionC = kotlinx.coroutines.internal.p0.c(function1, e10, null, 2, null)) != null) {
            throw undeliveredElementExceptionC;
        }
        t.b bVar = t.f109294b;
        Unit unit = Unit.f107790a;
        bVar.getClass();
        return unit;
    }

    private final Object E2(E e10, boolean z10) {
        return this.f109153n == j.DROP_LATEST ? D2(e10, z10) : q2(e10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.coroutines.channels.n
    protected void Q1(@qd.l kotlinx.coroutines.selects.m<?> mVar, @qd.m Object obj) {
        Object objN = n(obj);
        if (!(objN instanceof t.c)) {
            mVar.f(Unit.f107790a);
        } else {
            if (!(objN instanceof t.a)) {
                throw new IllegalStateException("unreachable");
            }
            t.f(objN);
            mVar.f(o.z());
        }
    }

    @Override // kotlinx.coroutines.channels.n
    @qd.m
    public Object W1(E e10, @qd.l Continuation<? super Boolean> continuation) {
        return C2(this, e10, continuation);
    }

    @Override // kotlinx.coroutines.channels.n
    protected boolean f1() {
        return this.f109153n == j.DROP_OLDEST;
    }

    @Override // kotlinx.coroutines.channels.n
    public boolean m2() {
        return false;
    }

    @Override // kotlinx.coroutines.channels.n, kotlinx.coroutines.channels.m0
    @qd.l
    public Object n(E e10) {
        return E2(e10, false);
    }

    @Override // kotlinx.coroutines.channels.n, kotlinx.coroutines.channels.m0
    @qd.m
    public Object r0(E e10, @qd.l Continuation<? super Unit> continuation) {
        return B2(this, e10, continuation);
    }

    public d0(int i10, @qd.l j jVar, @qd.m Function1<? super E, Unit> function1) {
        super(i10, function1);
        this.f109152m = i10;
        this.f109153n = jVar;
        if (jVar != j.SUSPEND) {
            if (i10 < 1) {
                throw new IllegalArgumentException(y4.a("Buffered channel capacity must be at least 1, but ", i10, " was specified").toString());
            }
        } else {
            throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + ((ClassReference) Reflection.d(n.class)).V() + " instead").toString());
        }
    }
}