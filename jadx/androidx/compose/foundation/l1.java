package androidx.compose.foundation;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BorderStroke.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Landroidx/compose/foundation/l1;", "", "Landroidx/compose/ui/unit/i;", "width", "Landroidx/compose/ui/graphics/x1;", "brush", "<init>", "(FLandroidx/compose/ui/graphics/x1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "(FLandroidx/compose/ui/graphics/x1;)Landroidx/compose/foundation/l1;", "F", "d", "()F", "b", "Landroidx/compose/ui/graphics/x1;", "c", "()Landroidx/compose/ui/graphics/x1;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class l1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f9725c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f9726a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.graphics.x1 f9727b;

    public /* synthetic */ l1(float f10, androidx.compose.ui.graphics.x1 x1Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, x1Var);
    }

    public static l1 b(l1 l1Var, float f10, androidx.compose.ui.graphics.x1 x1Var, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = l1Var.f9726a;
        }
        if ((i10 & 2) != 0) {
            x1Var = l1Var.f9727b;
        }
        l1Var.getClass();
        return new l1(f10, x1Var);
    }

    @qd.l
    public final l1 a(float f10, @qd.l androidx.compose.ui.graphics.x1 x1Var) {
        return new l1(f10, x1Var);
    }

    @qd.l
    public final androidx.compose.ui.graphics.x1 c() {
        return this.f9727b;
    }

    public final float d() {
        return this.f9726a;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l1)) {
            return false;
        }
        l1 l1Var = (l1) obj;
        return androidx.compose.ui.unit.i.l(this.f9726a, l1Var.f9726a) && Intrinsics.g(this.f9727b, l1Var.f9727b);
    }

    public int hashCode() {
        return this.f9727b.hashCode() + (Float.hashCode(this.f9726a) * 31);
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("BorderStroke(width=");
        j1.a(this.f9726a, sb2, ", brush=");
        sb2.append(this.f9727b);
        sb2.append(')');
        return sb2.toString();
    }

    private l1(float f10, androidx.compose.ui.graphics.x1 x1Var) {
        this.f9726a = f10;
        this.f9727b = x1Var;
    }
}