package androidx.compose.ui.window;

import android.os.IBinder;
import androidx.compose.animation.y2;
import androidx.compose.runtime.z2;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AndroidDialog.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@z2
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001e\b\u0007\u0018\u00002\u00020\u0001BY\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010B'\b\u0016\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0011BE\b\u0017\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u0012B;\b\u0017\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0013B'\b\u0017\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u000f\u0010\u0014J\u001a\u0010\u0016\u001a\u00020\u00022\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001b\u001a\u0004\b\u001e\u0010\u001dR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001b\u001a\u0004\b\"\u0010\u001dR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001b\u001a\u0004\b\u001a\u0010\u001dR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b#\u0010%R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010\u0019R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b&\u0010*¨\u0006+"}, d2 = {"Landroidx/compose/ui/window/l;", "", "", "dismissOnBackPress", "dismissOnClickOutside", "Landroidx/compose/ui/window/x;", "securePolicy", "usePlatformDefaultWidth", "decorFitsSystemWindows", "", "windowTitle", "", "windowType", "Landroid/os/IBinder;", "windowToken", "<init>", "(ZZLandroidx/compose/ui/window/x;ZZLjava/lang/String;ILandroid/os/IBinder;)V", "(ZZZ)V", "(ZZLandroidx/compose/ui/window/x;ZZLjava/lang/String;)V", "(ZZLandroidx/compose/ui/window/x;ZZ)V", "(ZZLandroidx/compose/ui/window/x;)V", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "a", "Z", "b", "()Z", "c", "Landroidx/compose/ui/window/x;", "d", "()Landroidx/compose/ui/window/x;", "e", "f", "Ljava/lang/String;", "()Ljava/lang/String;", "g", "I", "h", "Landroid/os/IBinder;", "()Landroid/os/IBinder;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class l {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f37537i = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f37538a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f37539b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final x f37540c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f37541d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f37542e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final String f37543f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f37544g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.m
    private final IBinder f37545h;

    public l() {
        this(false, false, null, false, false, null, 0, null, 255, null);
    }

    public final boolean a() {
        return this.f37542e;
    }

    public final boolean b() {
        return this.f37538a;
    }

    public final boolean c() {
        return this.f37539b;
    }

    @qd.l
    public final x d() {
        return this.f37540c;
    }

    public final boolean e() {
        return this.f37541d;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.f37538a == lVar.f37538a && this.f37539b == lVar.f37539b && this.f37540c == lVar.f37540c && this.f37541d == lVar.f37541d && this.f37542e == lVar.f37542e && this.f37544g == lVar.f37544g && Intrinsics.g(this.f37545h, lVar.f37545h);
    }

    @qd.l
    public final String f() {
        return this.f37543f;
    }

    @qd.m
    public final IBinder g() {
        return this.f37545h;
    }

    public final int h() {
        return this.f37544g;
    }

    public int hashCode() {
        int iA = (y2.a(this.f37542e, y2.a(this.f37541d, (this.f37540c.hashCode() + y2.a(this.f37539b, Boolean.hashCode(this.f37538a) * 31, 31)) * 31, 31), 31) + this.f37544g) * 31;
        IBinder iBinder = this.f37545h;
        return iA + (iBinder != null ? iBinder.hashCode() : 0);
    }

    public l(boolean z10, boolean z11, @qd.l x xVar, boolean z12, boolean z13, @qd.l String str, int i10, @qd.m IBinder iBinder) {
        this.f37538a = z10;
        this.f37539b = z11;
        this.f37540c = xVar;
        this.f37541d = z12;
        this.f37542e = z13;
        this.f37543f = str;
        this.f37544g = i10;
        this.f37545h = iBinder;
    }

    public /* synthetic */ l(boolean z10, boolean z11, x xVar, boolean z12, boolean z13, String str, int i10, IBinder iBinder, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? true : z10, (i11 & 2) != 0 ? true : z11, (i11 & 4) != 0 ? x.Inherit : xVar, (i11 & 8) != 0 ? true : z12, (i11 & 16) != 0 ? true : z13, (i11 & 32) != 0 ? "" : str, (i11 & 64) != 0 ? 2 : i10, (i11 & 128) != 0 ? null : iBinder);
    }

    public /* synthetic */ l(boolean z10, boolean z11, boolean z12, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? true : z10, (i10 & 2) != 0 ? true : z11, (i10 & 4) != 0 ? true : z12);
    }

    public l(boolean z10, boolean z11, boolean z12) {
        this(z10, z11, x.Inherit, z12, true, null, 0, null, 224, null);
    }

    public /* synthetic */ l(boolean z10, boolean z11, x xVar, boolean z12, boolean z13, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? true : z10, (i10 & 2) != 0 ? true : z11, (i10 & 4) != 0 ? x.Inherit : xVar, (i10 & 8) != 0 ? true : z12, (i10 & 16) != 0 ? true : z13, (i10 & 32) != 0 ? "" : str);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility")
    public /* synthetic */ l(boolean z10, boolean z11, x xVar, boolean z12, boolean z13, String str) {
        this(z10, z11, xVar, z12, z13, str, 2, (IBinder) null);
    }

    public /* synthetic */ l(boolean z10, boolean z11, x xVar, boolean z12, boolean z13, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? true : z10, (i10 & 2) != 0 ? true : z11, (i10 & 4) != 0 ? x.Inherit : xVar, (i10 & 8) != 0 ? true : z12, (i10 & 16) != 0 ? true : z13);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility")
    public /* synthetic */ l(boolean z10, boolean z11, x xVar, boolean z12, boolean z13) {
        this(z10, z11, x.Inherit, z12, true, "", 0, null, 192, null);
    }

    public /* synthetic */ l(boolean z10, boolean z11, x xVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? true : z10, (i10 & 2) != 0 ? true : z11, (i10 & 4) != 0 ? x.Inherit : xVar);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility")
    public /* synthetic */ l(boolean z10, boolean z11, x xVar) {
        this(z10, z11, xVar, true, true, null, 0, null, 224, null);
    }
}