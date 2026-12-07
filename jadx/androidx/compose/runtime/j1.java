package androidx.compose.runtime;

import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Composition.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001J\"\u0010\u0006\u001a\u00020\u00032\u0011\u0010\u0005\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u0004H&¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\u000b\u001a\u00020\u00032\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH&¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000e\u001a\u00020\r2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0011\u001a\u00020\u00032\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\tH&¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\tH&¢\u0006\u0004\b\u0016\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\rH&¢\u0006\u0004\b\u0017\u0010\u0018J+\u0010\u001d\u001a\u00020\u00032\u001a\u0010\u001c\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u001b\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u001a0\u0019H'¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u001fH'¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0003H&¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0003H&¢\u0006\u0004\b%\u0010$J\u000f\u0010&\u001a\u00020\u0003H&¢\u0006\u0004\b&\u0010$J\u000f\u0010'\u001a\u00020\u0003H&¢\u0006\u0004\b'\u0010$J\u000f\u0010(\u001a\u00020\u0003H&¢\u0006\u0004\b(\u0010$J\u000f\u0010)\u001a\u00020\u0003H'¢\u0006\u0004\b)\u0010$J5\u0010.\u001a\u00028\u0000\"\u0004\b\u0000\u0010*2\b\u0010+\u001a\u0004\u0018\u00010\u00002\u0006\u0010-\u001a\u00020,2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H&¢\u0006\u0004\b.\u0010/J\u001b\u00102\u001a\u0004\u0018\u0001002\b\u00101\u001a\u0004\u0018\u000100H&¢\u0006\u0004\b2\u00103R\u0014\u00105\u001a\u00020\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\b4\u0010\u0018R\u0014\u00107\u001a\u00020\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\b6\u0010\u0018\u0082\u0001\u00018ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u00069À\u0006\u0001"}, d2 = {"Landroidx/compose/runtime/j1;", "Landroidx/compose/runtime/l0;", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/q;", "content", "u0", "(Lkotlin/jvm/functions/Function2;)V", "", "", "values", "D0", "(Ljava/util/Set;)V", "", "s0", "(Ljava/util/Set;)Z", "block", "C0", "(Lkotlin/jvm/functions/Function0;)V", "value", "a", "(Ljava/lang/Object;)V", "G0", "A0", "()Z", "", "Lkotlin/Pair;", "Landroidx/compose/runtime/v4;", "references", "w0", "(Ljava/util/List;)V", "Landroidx/compose/runtime/u4;", "state", "r0", "(Landroidx/compose/runtime/u4;)V", "E0", "()V", "v0", "t0", "H0", "q0", "B0", "R", "to", "", "groupIndex", "y0", "(Landroidx/compose/runtime/j1;ILkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "Landroidx/compose/runtime/p7;", "shouldPause", "x0", "(Landroidx/compose/runtime/p7;)Landroidx/compose/runtime/p7;", "F0", "isComposing", "z0", "hasPendingChanges", "Landroidx/compose/runtime/p0;", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface j1 extends l0 {
    boolean A0();

    @c3
    void B0();

    void C0(@qd.l Function0<Unit> function0);

    void D0(@qd.l Set<? extends Object> set);

    void E0();

    boolean F0();

    void G0(@qd.l Object obj);

    void H0();

    void a(@qd.l Object obj);

    void q0();

    @c3
    void r0(@qd.l u4 u4Var);

    boolean s0(@qd.l Set<? extends Object> set);

    void t0();

    void u0(@qd.l Function2<? super h0, ? super Integer, Unit> function2);

    void v0();

    @c3
    void w0(@qd.l List<Pair<v4, v4>> list);

    @qd.m
    p7 x0(@qd.m p7 p7Var);

    <R> R y0(@qd.m j1 j1Var, int i10, @qd.l Function0<? extends R> function0);

    boolean z0();
}