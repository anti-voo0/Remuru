package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: WideNavigationRail.android.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0013\b\u0016\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\bJ\u001a\u0010\n\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, d2 = {"Landroidx/compose/material3/cm;", "", "Landroidx/compose/ui/window/x;", "securePolicy", "", "shouldDismissOnBackPress", "<init>", "(Landroidx/compose/ui/window/x;Z)V", "(Z)V", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "Landroidx/compose/ui/window/x;", "()Landroidx/compose/ui/window/x;", "b", "Z", "()Z", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class cm {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f21187c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.window.x f21188a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f21189b;

    /* JADX WARN: Multi-variable type inference failed */
    public cm() {
        this(null, false, 3, 0 == true ? 1 : 0);
    }

    @qd.l
    public final androidx.compose.ui.window.x a() {
        return this.f21188a;
    }

    public final boolean b() {
        return this.f21189b;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof cm) && this.f21188a == ((cm) obj).f21188a;
    }

    public int hashCode() {
        return Boolean.hashCode(this.f21189b) + (this.f21188a.hashCode() * 31);
    }

    public cm(@qd.l androidx.compose.ui.window.x xVar, boolean z10) {
        this.f21188a = xVar;
        this.f21189b = z10;
    }

    public /* synthetic */ cm(androidx.compose.ui.window.x xVar, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? androidx.compose.ui.window.x.Inherit : xVar, (i10 & 2) != 0 ? true : z10);
    }

    public /* synthetic */ cm(boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? true : z10);
    }

    public cm(boolean z10) {
        this(androidx.compose.ui.window.x.Inherit, z10);
    }
}