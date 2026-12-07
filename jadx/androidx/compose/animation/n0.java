package androidx.compose.animation;

import androidx.compose.runtime.a9;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EnterExitTransition.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0000H\u0087\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00118 X \u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013\u0082\u0001\u0001\u0016¨\u0006\u0017"}, d2 = {"Landroidx/compose/animation/n0;", "", "<init>", "()V", "enter", "c", "(Landroidx/compose/animation/n0;)Landroidx/compose/animation/n0;", "", "toString", "()Ljava/lang/String;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Landroidx/compose/animation/z2;", "b", "()Landroidx/compose/animation/z2;", "data", "a", "Landroidx/compose/animation/o0;", "animation"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class n0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f7420b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final a f7419a = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final n0 f7421c = new o0(new z2(null, null, null, null, null, false, null, 127, null));

    /* JADX INFO: compiled from: EnterExitTransition.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/animation/n0$a;", "", "<init>", "()V", "Landroidx/compose/animation/n0;", "None", "Landroidx/compose/animation/n0;", "a", "()Landroidx/compose/animation/n0;", "animation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @qd.l
        public final n0 a() {
            return n0.f7421c;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public /* synthetic */ n0(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @qd.l
    public abstract z2 b();

    @a9
    @qd.l
    public final n0 c(@qd.l n0 n0Var) {
        u0 u0VarL = n0Var.b().l();
        if (u0VarL == null) {
            u0VarL = b().l();
        }
        q2 q2VarO = n0Var.b().o();
        if (q2VarO == null) {
            q2VarO = b().o();
        }
        b0 b0VarJ = n0Var.b().j();
        if (b0VarJ == null) {
            b0VarJ = b().j();
        }
        p1 p1VarN = n0Var.b().n();
        if (p1VarN == null) {
            p1VarN = b().n();
        }
        d3 d3VarP = n0Var.b().p();
        if (d3VarP == null) {
            d3VarP = b().p();
        }
        return new o0(new z2(u0VarL, q2VarO, b0VarJ, p1VarN, d3VarP, false, MapsKt.n0(b().k(), n0Var.b().k()), 32, null));
    }

    public boolean equals(@qd.m Object obj) {
        return (obj instanceof n0) && Intrinsics.g(((n0) obj).b(), b());
    }

    public int hashCode() {
        return b().hashCode();
    }

    @qd.l
    public String toString() {
        if (equals(f7421c)) {
            return "EnterTransition.None";
        }
        z2 z2VarB = b();
        StringBuilder sb2 = new StringBuilder("EnterTransition: \nFade - ");
        u0 u0VarL = z2VarB.l();
        sb2.append(u0VarL != null ? u0VarL.toString() : null);
        sb2.append(",\nSlide - ");
        q2 q2VarO = z2VarB.o();
        sb2.append(q2VarO != null ? q2VarO.toString() : null);
        sb2.append(",\nShrink - ");
        b0 b0VarJ = z2VarB.j();
        sb2.append(b0VarJ != null ? b0VarJ.toString() : null);
        sb2.append(",\nScale - ");
        p1 p1VarN = z2VarB.n();
        sb2.append(p1VarN != null ? p1VarN.toString() : null);
        return sb2.toString();
    }

    private n0() {
    }
}