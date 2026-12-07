package androidx.compose.animation;

import androidx.compose.runtime.a9;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EnterExitTransition.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0000H\u0087\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00118 X \u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013\u0082\u0001\u0001\u0016¨\u0006\u0017"}, d2 = {"Landroidx/compose/animation/p0;", "", "<init>", "()V", "exit", "d", "(Landroidx/compose/animation/p0;)Landroidx/compose/animation/p0;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "Landroidx/compose/animation/z2;", "c", "()Landroidx/compose/animation/z2;", "data", "a", "Landroidx/compose/animation/q0;", "animation"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final a f7554a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f7555b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final p0 f7556c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final p0 f7557d;

    /* JADX INFO: compiled from: EnterExitTransition.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\b¨\u0006\u000b"}, d2 = {"Landroidx/compose/animation/p0$a;", "", "<init>", "()V", "Landroidx/compose/animation/p0;", "None", "Landroidx/compose/animation/p0;", "b", "()Landroidx/compose/animation/p0;", "KeepUntilTransitionsFinished", "a", "animation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @qd.l
        public final p0 a() {
            return p0.f7557d;
        }

        @qd.l
        public final p0 b() {
            return p0.f7556c;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        u0 u0Var = null;
        q2 q2Var = null;
        b0 b0Var = null;
        p1 p1Var = null;
        d3 d3Var = null;
        Map map = null;
        f7556c = new q0(new z2(u0Var, q2Var, b0Var, p1Var, d3Var, false, map, 127, defaultConstructorMarker));
        f7557d = new q0(new z2(u0Var, q2Var, b0Var, p1Var, d3Var, true, map, 95, defaultConstructorMarker));
    }

    public /* synthetic */ p0(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @qd.l
    public abstract z2 c();

    @a9
    @qd.l
    public final p0 d(@qd.l p0 p0Var) {
        u0 u0VarL = p0Var.c().l();
        if (u0VarL == null) {
            u0VarL = c().l();
        }
        q2 q2VarO = p0Var.c().o();
        if (q2VarO == null) {
            q2VarO = c().o();
        }
        b0 b0VarJ = p0Var.c().j();
        if (b0VarJ == null) {
            b0VarJ = c().j();
        }
        p1 p1VarN = p0Var.c().n();
        if (p1VarN == null) {
            p1VarN = c().n();
        }
        d3 d3VarP = p0Var.c().p();
        if (d3VarP == null) {
            d3VarP = c().p();
        }
        return new q0(new z2(u0VarL, q2VarO, b0VarJ, p1VarN, d3VarP, p0Var.c().m() || c().m(), MapsKt.n0(c().k(), p0Var.c().k())));
    }

    public boolean equals(@qd.m Object obj) {
        return (obj instanceof p0) && Intrinsics.g(((p0) obj).c(), c());
    }

    public int hashCode() {
        return c().hashCode();
    }

    @qd.l
    public String toString() {
        if (equals(f7556c)) {
            return "ExitTransition.None";
        }
        if (equals(f7557d)) {
            return "ExitTransition.KeepUntilTransitionsFinished";
        }
        z2 z2VarC = c();
        StringBuilder sb2 = new StringBuilder("ExitTransition: \nFade - ");
        u0 u0VarL = z2VarC.l();
        sb2.append(u0VarL != null ? u0VarL.toString() : null);
        sb2.append(",\nSlide - ");
        q2 q2VarO = z2VarC.o();
        sb2.append(q2VarO != null ? q2VarO.toString() : null);
        sb2.append(",\nShrink - ");
        b0 b0VarJ = z2VarC.j();
        sb2.append(b0VarJ != null ? b0VarJ.toString() : null);
        sb2.append(",\nScale - ");
        p1 p1VarN = z2VarC.n();
        sb2.append(p1VarN != null ? p1VarN.toString() : null);
        sb2.append(",\nKeepUntilTransitionsFinished - ");
        sb2.append(z2VarC.m());
        return sb2.toString();
    }

    private p0() {
    }
}