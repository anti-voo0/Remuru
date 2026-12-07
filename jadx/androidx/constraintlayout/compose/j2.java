package androidx.constraintlayout.compose;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MotionSceneScope.kt */
/* JADX INFO: loaded from: classes2.dex */
@s0
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001B/\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0002¢\u0006\u0004\b\b\u0010\tJ#\u0010\r\u001a\u00020\f2\b\u0010\n\u001a\u0004\u0018\u00010\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0013\u001a\u00020\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0013\u0010\u000eJ\u0019\u0010\u0015\u001a\u00020\f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0018\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0018\u0010\u0011J\u0017\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0014\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0014\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010$\u001a\u00020#2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0096\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0019H\u0016¢\u0006\u0004\b&\u0010'R \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010)¨\u0006+"}, d2 = {"Landroidx/constraintlayout/compose/j2;", "Landroidx/constraintlayout/compose/i2;", "", "", "Landroidx/constraintlayout/compose/a0;", "constraintSetsByName", "Landroidx/constraintlayout/compose/d3;", "transitionsByName", "<init>", "(Ljava/util/Map;Ljava/util/Map;)V", "elementName", "toJSON", "", "h", "(Ljava/lang/String;Ljava/lang/String;)V", "ext", "x", "(Ljava/lang/String;)Ljava/lang/String;", "csName", "i", "name", "B", "(Ljava/lang/String;)V", "str", "w", "", "index", "A", "(I)Ljava/lang/String;", "j", "(Ljava/lang/String;)Landroidx/constraintlayout/compose/a0;", "u", "(Ljava/lang/String;)Landroidx/constraintlayout/compose/d3;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "a", "Ljava/util/Map;", "b", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class j2 implements i2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f38095c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Map<String, a0> f38096a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Map<String, d3> f38097b;

    /* JADX WARN: Multi-variable type inference failed */
    public j2(@qd.l Map<String, ? extends a0> map, @qd.l Map<String, ? extends d3> map2) {
        this.f38096a = map;
        this.f38097b = map2;
    }

    @Override // androidx.constraintlayout.core.state.c
    @qd.l
    public String A(int i10) {
        return "";
    }

    @Override // androidx.constraintlayout.core.state.c
    public void B(@qd.m String str) {
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!j2.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.n(obj, "null cannot be cast to non-null type androidx.constraintlayout.compose.MotionSceneDslImpl");
        j2 j2Var = (j2) obj;
        return Intrinsics.g(this.f38096a, j2Var.f38096a) && Intrinsics.g(this.f38097b, j2Var.f38097b);
    }

    @Override // androidx.constraintlayout.core.state.c
    public void h(@qd.m String str, @qd.m String str2) {
    }

    public int hashCode() {
        return this.f38097b.hashCode() + (this.f38096a.hashCode() * 31);
    }

    @Override // androidx.constraintlayout.core.state.c
    public void i(@qd.m String str, @qd.m String str2) {
    }

    @Override // androidx.constraintlayout.compose.i2
    @qd.m
    public a0 j(@qd.l String str) {
        return this.f38096a.get(str);
    }

    @Override // androidx.constraintlayout.compose.i2
    @qd.m
    public d3 u(@qd.l String str) {
        return this.f38097b.get(str);
    }

    @Override // androidx.constraintlayout.core.state.c
    @qd.l
    public String w(@qd.m String str) {
        return "";
    }

    @Override // androidx.constraintlayout.core.state.c
    @qd.l
    public String x(@qd.m String str) {
        return "";
    }
}