package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DragHandle.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0013\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0010\u001a\u0004\b\u000f\u0010\u0012¨\u0006\u0014"}, d2 = {"Landroidx/compose/material3/yd;", "", "Landroidx/compose/ui/graphics/j5;", "shape", "pressedShape", "draggedShape", "<init>", "(Landroidx/compose/ui/graphics/j5;Landroidx/compose/ui/graphics/j5;Landroidx/compose/ui/graphics/j5;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "Landroidx/compose/ui/graphics/j5;", "c", "()Landroidx/compose/ui/graphics/j5;", "b", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class yd {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f29165d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.graphics.j5 f29166a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.graphics.j5 f29167b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.graphics.j5 f29168c;

    public yd(@qd.l androidx.compose.ui.graphics.j5 j5Var, @qd.l androidx.compose.ui.graphics.j5 j5Var2, @qd.l androidx.compose.ui.graphics.j5 j5Var3) {
        this.f29166a = j5Var;
        this.f29167b = j5Var2;
        this.f29168c = j5Var3;
    }

    @qd.l
    public final androidx.compose.ui.graphics.j5 a() {
        return this.f29168c;
    }

    @qd.l
    public final androidx.compose.ui.graphics.j5 b() {
        return this.f29167b;
    }

    @qd.l
    public final androidx.compose.ui.graphics.j5 c() {
        return this.f29166a;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof yd)) {
            return false;
        }
        yd ydVar = (yd) obj;
        return Intrinsics.g(this.f29166a, ydVar.f29166a) && Intrinsics.g(this.f29167b, ydVar.f29167b) && Intrinsics.g(this.f29168c, ydVar.f29168c);
    }

    public int hashCode() {
        return this.f29168c.hashCode() + ((this.f29167b.hashCode() + (this.f29166a.hashCode() * 31)) * 31);
    }
}