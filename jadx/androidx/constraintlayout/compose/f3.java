package androidx.constraintlayout.compose;

import androidx.constraintlayout.core.parser.CLParsingException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Transition.kt */
/* JADX INFO: loaded from: classes2.dex */
@s0
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0001\u0018\u0000 \u000f2\u00020\u0001:\u0001\rB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0096\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0018¨\u0006\u0019"}, d2 = {"Landroidx/constraintlayout/compose/f3;", "Landroidx/constraintlayout/compose/d3;", "Landroidx/constraintlayout/core/parser/h;", "parsedTransition", "<init>", "(Landroidx/constraintlayout/core/parser/h;)V", "Landroidx/constraintlayout/core/state/t;", "transition", "", "d", "(Landroidx/constraintlayout/core/state/t;)V", "e", "", "a", "()Ljava/lang/String;", "b", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Landroidx/constraintlayout/core/parser/h;", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class f3 implements d3 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f37990c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.constraintlayout.core.parser.h f37992a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final a f37989b = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final f3 f37991d = new f3(new androidx.constraintlayout.core.parser.h(new char[0]));

    /* JADX INFO: compiled from: Transition.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/constraintlayout/compose/f3$a;", "", "<init>", "()V", "Landroidx/constraintlayout/compose/f3;", "EMPTY", "Landroidx/constraintlayout/compose/f3;", "a", "()Landroidx/constraintlayout/compose/f3;", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @qd.l
        public final f3 a() {
            return f3.f37991d;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public f3(@qd.l androidx.constraintlayout.core.parser.h hVar) {
        this.f37992a = hVar;
    }

    @Override // androidx.constraintlayout.compose.d3
    @qd.l
    public String a() {
        String strU0 = this.f37992a.u0("from");
        return strU0 == null ? "start" : strU0;
    }

    @Override // androidx.constraintlayout.compose.d3
    @qd.l
    public String b() {
        String strU0 = this.f37992a.u0("to");
        return strU0 == null ? "end" : strU0;
    }

    public final void d(@qd.l androidx.constraintlayout.core.state.t tVar) {
        try {
            androidx.constraintlayout.core.state.u.c(this.f37992a, tVar);
        } catch (CLParsingException e10) {
            e10.toString();
        }
    }

    public final void e(@qd.l androidx.constraintlayout.core.state.t tVar) {
        try {
            androidx.constraintlayout.core.state.u.g(this.f37992a, tVar);
        } catch (CLParsingException e10) {
            e10.toString();
        }
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!f3.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.n(obj, "null cannot be cast to non-null type androidx.constraintlayout.compose.TransitionImpl");
        return Intrinsics.g(this.f37992a, ((f3) obj).f37992a);
    }

    public int hashCode() {
        return this.f37992a.hashCode();
    }
}