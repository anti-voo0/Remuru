package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TabRow.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B!\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0012\u0010\u0015R\u0011\u0010\u0018\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0015¨\u0006\u0019"}, d2 = {"Landroidx/compose/material3/f30;", "", "Landroidx/compose/ui/unit/i;", "left", "width", "contentWidth", "<init>", "(FFFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "F", "b", "()F", "d", "c", "right", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTabRow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TabRow.kt\nandroidx/compose/material3/TabPosition\n+ 2 Dp.kt\nandroidx/compose/ui/unit/Dp\n*L\n1#1,1427:1\n49#2:1428\n*S KotlinDebug\n*F\n+ 1 TabRow.kt\nandroidx/compose/material3/TabPosition\n*L\n950#1:1428\n*E\n"})
public final class f30 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f21884d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f21885a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f21886b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f21887c;

    public /* synthetic */ f30(float f10, float f11, float f12, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, f11, f12);
    }

    public final float a() {
        return this.f21887c;
    }

    public final float b() {
        return this.f21885a;
    }

    public final float c() {
        return this.f21885a + this.f21886b;
    }

    public final float d() {
        return this.f21886b;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f30)) {
            return false;
        }
        f30 f30Var = (f30) obj;
        return androidx.compose.ui.unit.i.l(this.f21885a, f30Var.f21885a) && androidx.compose.ui.unit.i.l(this.f21886b, f30Var.f21886b) && androidx.compose.ui.unit.i.l(this.f21887c, f30Var.f21887c);
    }

    public int hashCode() {
        return Float.hashCode(this.f21887c) + androidx.compose.animation.v0.a(this.f21886b, Float.hashCode(this.f21885a) * 31, 31);
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("TabPosition(left=");
        sb2.append((Object) androidx.compose.ui.unit.i.s(this.f21885a));
        sb2.append(", right=");
        sb2.append((Object) androidx.compose.ui.unit.i.s(c()));
        sb2.append(", width=");
        androidx.compose.foundation.j1.a(this.f21886b, sb2, ", contentWidth=");
        sb2.append((Object) androidx.compose.ui.unit.i.s(this.f21887c));
        sb2.append(')');
        return sb2.toString();
    }

    private f30(float f10, float f11, float f12) {
        this.f21885a = f10;
        this.f21886b = f11;
        this.f21887c = f12;
    }
}