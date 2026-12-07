package androidx.constraintlayout.compose;

import androidx.compose.foundation.layout.bc;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MotionSceneScope.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÀ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u0007J\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0012\u001a\u0004\b\u0013\u0010\u0007¨\u0006\u0014"}, d2 = {"Landroidx/constraintlayout/compose/d0;", "", "", "name", "<init>", "(Ljava/lang/String;)V", "a", "()Ljava/lang/String;", "b", "(Ljava/lang/String;)Landroidx/constraintlayout/compose/d0;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "d", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class d0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f37817b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final String f37818a;

    public d0(@qd.l String str) {
        this.f37818a = str;
    }

    public static d0 c(d0 d0Var, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = d0Var.f37818a;
        }
        d0Var.getClass();
        return new d0(str);
    }

    @qd.l
    public final String a() {
        return this.f37818a;
    }

    @qd.l
    public final d0 b(@qd.l String str) {
        return new d0(str);
    }

    @qd.l
    public final String d() {
        return this.f37818a;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d0) && Intrinsics.g(this.f37818a, ((d0) obj).f37818a);
    }

    public int hashCode() {
        return this.f37818a.hashCode();
    }

    @qd.l
    public String toString() {
        return bc.a(new StringBuilder("ConstraintSetRef(name="), this.f37818a, ')');
    }
}