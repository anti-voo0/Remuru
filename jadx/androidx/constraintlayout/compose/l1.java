package androidx.constraintlayout.compose;

import androidx.compose.foundation.layout.f7;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.properties.ObservableProperty;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: TransitionScope.kt */
/* JADX INFO: loaded from: classes2.dex */
@f7
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u001d\b\u0000\u0012\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J0\u0010\u000e\u001a\u00020\u000b2\b\b\u0001\u0010\b\u001a\u00020\u00072\u0017\u0010\r\u001a\u0013\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\f¢\u0006\u0004\b\u000e\u0010\u000fR+\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00108F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000e\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Landroidx/constraintlayout/compose/l1;", "Landroidx/constraintlayout/compose/g;", "", "Landroidx/constraintlayout/compose/q;", "targets", "<init>", "([Landroidx/constraintlayout/compose/q;)V", "", "frame", "Lkotlin/Function1;", "Landroidx/constraintlayout/compose/k1;", "", "Lkotlin/ExtensionFunctionType;", "keyFrameContent", "g", "(ILkotlin/jvm/functions/Function1;)V", "Landroidx/constraintlayout/compose/r2;", "<set-?>", "Lkotlin/properties/ObservableProperty;", "h", "()Landroidx/constraintlayout/compose/r2;", "i", "(Landroidx/constraintlayout/compose/r2;)V", "type", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@s0
public final class l1 extends g {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final /* synthetic */ KProperty<Object>[] f38127h = {f.a(l1.class, "type", "getType()Landroidx/constraintlayout/compose/RelativePosition;", 0)};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f38128i = 8;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final ObservableProperty f38129g;

    public l1(@qd.l q... qVarArr) {
        super((q[]) Arrays.copyOf(qVarArr, qVarArr.length), null);
        r2.f38315b.getClass();
        this.f38129g = g.b(this, r2.f38317d, null, 2, null);
    }

    public final void g(@androidx.annotation.g0(from = 0, to = 100) int i10, @qd.l Function1<? super k1, Unit> function1) {
        k1 k1Var = new k1();
        function1.invoke(k1Var);
        d().Q(new androidx.constraintlayout.core.parser.g(i10));
        k1Var.f(e());
    }

    @qd.l
    public final r2 h() {
        return (r2) this.f38129g.a(this, f38127h[0]);
    }

    public final void i(@qd.l r2 r2Var) {
        this.f38129g.b(this, f38127h[0], r2Var);
    }
}