package androidx.compose.runtime.snapshots;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: StateObjectImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b!\u0018\u00002\u00020\u0001B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Landroidx/compose/runtime/snapshots/d1;", "Landroidx/compose/runtime/snapshots/c1;", "<init>", "()V", "Landroidx/compose/runtime/snapshots/i;", "reader", "", "Y", "(I)V", "", "X", "(I)Z", "Landroidx/compose/runtime/internal/c;", "a", "Landroidx/compose/runtime/internal/c;", "readerKind", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nStateObjectImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StateObjectImpl.kt\nandroidx/compose/runtime/snapshots/StateObjectImpl\n+ 2 StateObjectImpl.kt\nandroidx/compose/runtime/snapshots/ReaderKind\n*L\n1#1,60:1\n50#2:61\n47#2:62\n50#2:63\n*S KotlinDebug\n*F\n+ 1 StateObjectImpl.kt\nandroidx/compose/runtime/snapshots/StateObjectImpl\n*L\n34#1:61\n36#1:62\n41#1:63\n*E\n"})
public abstract class d1 implements c1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f31186b = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.internal.c f31187a = new androidx.compose.runtime.internal.c(0);

    public final boolean X(int i10) {
        return (i10 & this.f31187a.get()) != 0;
    }

    public final void Y(int i10) {
        int i11;
        do {
            i11 = this.f31187a.get();
            if ((i11 & i10) != 0) {
                return;
            }
        } while (!this.f31187a.compareAndSet(i11, i11 | i10));
    }
}