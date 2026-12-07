package androidx.compose.material3;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ModalBottomSheet.android.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u001d\b\u0016\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0007B'\b\u0016\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\nB7\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\u0004\u0012\u0006\u0010\f\u001a\u00020\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\rB\u0011\b\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u000eB\u001d\b\u0017\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u000fB-\b\u0017\u0012\u0006\u0010\u000b\u001a\u00020\u0004\u0012\u0006\u0010\f\u001a\u00020\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001cR\u0017\u0010\u0006\u001a\u00020\u00048G¢\u0006\f\n\u0004\b\u001d\u0010\u001b\u001a\u0004\b\u001e\u0010\u001cR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001e\u0010 \u001a\u0004\b\u001d\u0010!¨\u0006\""}, d2 = {"Landroidx/compose/material3/nl;", "", "<init>", "()V", "", "shouldDismissOnBackPress", "shouldDismissOnClickOutside", "(ZZ)V", "Landroidx/compose/ui/window/x;", "securePolicy", "(Landroidx/compose/ui/window/x;ZZ)V", "isAppearanceLightStatusBars", "isAppearanceLightNavigationBars", "(ZZLandroidx/compose/ui/window/x;ZZ)V", "(Z)V", "(Landroidx/compose/ui/window/x;Z)V", "(ZZLandroidx/compose/ui/window/x;Z)V", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "Landroidx/compose/ui/window/x;", "()Landroidx/compose/ui/window/x;", "b", "Z", "()Z", "c", "e", "d", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@af
public final class nl {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f25196f = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.window.x f25197a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f25198b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f25199c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private final Boolean f25200d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private final Boolean f25201e;

    public nl() {
        this.f25197a = androidx.compose.ui.window.x.Inherit;
        this.f25198b = true;
        this.f25199c = true;
        this.f25200d = null;
        this.f25201e = null;
    }

    @qd.l
    public final androidx.compose.ui.window.x a() {
        return this.f25197a;
    }

    public final boolean b() {
        return this.f25198b;
    }

    @qd.m
    public final Boolean c() {
        return this.f25201e;
    }

    @qd.m
    public final Boolean d() {
        return this.f25200d;
    }

    @JvmName(name = "shouldDismissOnClickOutside")
    public final boolean e() {
        return this.f25199c;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nl)) {
            return false;
        }
        nl nlVar = (nl) obj;
        return this.f25197a == nlVar.f25197a && Intrinsics.g(this.f25200d, nlVar.f25200d) && Intrinsics.g(this.f25201e, nlVar.f25201e) && this.f25199c == nlVar.f25199c && this.f25198b == nlVar.f25198b;
    }

    public int hashCode() {
        int iA = androidx.compose.animation.y2.a(this.f25198b, this.f25197a.hashCode() * 31, 31);
        Boolean bool = this.f25200d;
        int iHashCode = (iA + (bool != null ? bool.hashCode() : 0)) * 31;
        Boolean bool2 = this.f25201e;
        return Boolean.hashCode(this.f25199c) + ((iHashCode + (bool2 != null ? bool2.hashCode() : 0)) * 31);
    }

    public nl(boolean z10, boolean z11) {
        this.f25197a = androidx.compose.ui.window.x.Inherit;
        this.f25198b = z10;
        this.f25199c = z11;
        this.f25201e = null;
        this.f25200d = null;
    }

    public /* synthetic */ nl(boolean z10, boolean z11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? true : z10, (i10 & 2) != 0 ? true : z11);
    }

    public /* synthetic */ nl(androidx.compose.ui.window.x xVar, boolean z10, boolean z11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? androidx.compose.ui.window.x.Inherit : xVar, (i10 & 2) != 0 ? true : z10, (i10 & 4) != 0 ? true : z11);
    }

    public nl(@qd.l androidx.compose.ui.window.x xVar, boolean z10, boolean z11) {
        this.f25197a = xVar;
        this.f25198b = z10;
        this.f25199c = z11;
        this.f25201e = null;
        this.f25200d = null;
    }

    public /* synthetic */ nl(boolean z10, boolean z11, androidx.compose.ui.window.x xVar, boolean z12, boolean z13, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(z10, z11, (i10 & 4) != 0 ? androidx.compose.ui.window.x.Inherit : xVar, (i10 & 8) != 0 ? true : z12, (i10 & 16) != 0 ? true : z13);
    }

    public nl(boolean z10, boolean z11, @qd.l androidx.compose.ui.window.x xVar, boolean z12, boolean z13) {
        this.f25198b = z12;
        this.f25199c = z13;
        this.f25197a = xVar;
        this.f25200d = Boolean.valueOf(z10);
        this.f25201e = Boolean.valueOf(z11);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Replaced with additional shouldDismissOnScrimClick param constructor.")
    public /* synthetic */ nl(boolean z10) {
        this(z10, true);
    }

    public /* synthetic */ nl(androidx.compose.ui.window.x xVar, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? androidx.compose.ui.window.x.Inherit : xVar, (i10 & 2) != 0 ? true : z10, true);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Use empty constructor or constructor including shouldDismissOnScrimClick param.")
    public /* synthetic */ nl(androidx.compose.ui.window.x xVar, boolean z10) {
        this(xVar, z10, true);
    }

    public /* synthetic */ nl(boolean z10, boolean z11, androidx.compose.ui.window.x xVar, boolean z12, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(z10, z11, (i10 & 4) != 0 ? androidx.compose.ui.window.x.Inherit : xVar, (i10 & 8) != 0 ? true : z12);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Use empty constructor or constructor including shouldDismissOnScrimClick param.")
    public /* synthetic */ nl(boolean z10, boolean z11, androidx.compose.ui.window.x xVar, boolean z12) {
        this.f25198b = z12;
        this.f25199c = true;
        this.f25197a = xVar;
        this.f25200d = Boolean.valueOf(z10);
        this.f25201e = Boolean.valueOf(z11);
    }
}