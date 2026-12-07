package androidx.compose.ui.window;

import android.os.IBinder;
import androidx.compose.animation.y2;
import androidx.compose.runtime.z2;
import androidx.media3.exoplayer.i5;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AndroidPopup.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@z2
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001d\b\u0007\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eB;\b\u0016\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u0011BO\b\u0017\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u0012\b\b\u0002\u0010\b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u0014BC\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u0015B1\b\u0017\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u0016BE\b\u0016\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u0012\b\b\u0002\u0010\b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u0017Be\b\u0016\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u0012\b\b\u0002\u0010\b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u0018J\u001a\u0010\u001a\u001a\u00020\u00042\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u001dR\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b%\u0010\"\u001a\u0004\b!\u0010$R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b&\u0010\"\u001a\u0004\b%\u0010$R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010\"\u001a\u0004\b&\u0010$R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b'\u0010\"\u001a\u0004\b(\u0010$R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u001f\u001a\u0004\b)\u0010\u001dR\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0011\u0010\u000f\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b'\u0010$R\u0011\u0010\u0013\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b*\u0010.R\u0011\u0010\u0010\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u001e\u0010$¨\u0006/"}, d2 = {"Landroidx/compose/ui/window/w;", "", "", "flags", "", "inheritSecurePolicy", "dismissOnBackPress", "dismissOnClickOutside", "excludeFromSystemGesture", "usePlatformDefaultWidth", "windowType", "Landroid/os/IBinder;", "windowToken", "<init>", "(IZZZZZILandroid/os/IBinder;)V", "focusable", "clippingEnabled", "(ZZZZZ)V", "Landroidx/compose/ui/window/x;", "securePolicy", "(ZZZLandroidx/compose/ui/window/x;ZZZ)V", "(IZZZZZ)V", "(ZZZZ)V", "(ZZZLandroidx/compose/ui/window/x;ZZ)V", "(ZZZLandroidx/compose/ui/window/x;ZZZILandroid/os/IBinder;)V", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "a", "I", "e", "b", "Z", "g", "()Z", "c", "d", "f", "i", "k", "h", "Landroid/os/IBinder;", "j", "()Landroid/os/IBinder;", "()Landroidx/compose/ui/window/x;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class w {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f37555i = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f37556a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f37557b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f37558c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f37559d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f37560e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f37561f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f37562g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.m
    private final IBinder f37563h;

    public w(int i10, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, int i11, @qd.m IBinder iBinder) {
        this.f37556a = i10;
        this.f37557b = z10;
        this.f37558c = z11;
        this.f37559d = z12;
        this.f37560e = z13;
        this.f37561f = z14;
        this.f37562g = i11;
        this.f37563h = iBinder;
    }

    public final boolean a() {
        return (this.f37556a & 512) == 0;
    }

    public final boolean b() {
        return this.f37558c;
    }

    public final boolean c() {
        return this.f37559d;
    }

    public final boolean d() {
        return this.f37560e;
    }

    public final int e() {
        return this.f37556a;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return this.f37556a == wVar.f37556a && this.f37557b == wVar.f37557b && this.f37558c == wVar.f37558c && this.f37559d == wVar.f37559d && this.f37560e == wVar.f37560e && this.f37561f == wVar.f37561f && this.f37562g == wVar.f37562g && Intrinsics.g(this.f37563h, wVar.f37563h);
    }

    public final boolean f() {
        return (this.f37556a & 8) == 0;
    }

    public final boolean g() {
        return this.f37557b;
    }

    @qd.l
    public final x h() {
        return this.f37557b ? x.Inherit : (this.f37556a & 8192) == 0 ? x.SecureOff : x.SecureOn;
    }

    public int hashCode() {
        int iA = (y2.a(this.f37561f, y2.a(this.f37560e, y2.a(this.f37559d, y2.a(this.f37558c, y2.a(this.f37557b, this.f37556a * 31, 31), 31), 31), 31), 31) + this.f37562g) * 31;
        IBinder iBinder = this.f37563h;
        return iA + (iBinder != null ? iBinder.hashCode() : 0);
    }

    public final boolean i() {
        return this.f37561f;
    }

    @qd.m
    public final IBinder j() {
        return this.f37563h;
    }

    public final int k() {
        return this.f37562g;
    }

    public /* synthetic */ w(int i10, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, int i11, IBinder iBinder, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, (i12 & 2) != 0 ? true : z10, (i12 & 4) != 0 ? true : z11, (i12 & 8) != 0 ? true : z12, (i12 & 16) != 0 ? true : z13, (i12 & 32) != 0 ? false : z14, (i12 & 64) != 0 ? 1002 : i11, (i12 & 128) != 0 ? null : iBinder);
    }

    public /* synthetic */ w(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? true : z11, (i10 & 4) != 0 ? true : z12, (i10 & 8) != 0 ? true : z13, (i10 & 16) != 0 ? false : z14);
    }

    public w(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14) {
        this(z10, z11, z12, x.Inherit, true, z13, z14, 1002, (IBinder) null);
    }

    public /* synthetic */ w(boolean z10, boolean z11, boolean z12, x xVar, boolean z13, boolean z14, boolean z15, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? true : z11, (i10 & 4) != 0 ? true : z12, (i10 & 8) != 0 ? x.Inherit : xVar, (i10 & 16) != 0 ? true : z13, (i10 & 32) != 0 ? true : z14, (i10 & 64) != 0 ? false : z15);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility")
    public /* synthetic */ w(boolean z10, boolean z11, boolean z12, x xVar, boolean z13, boolean z14, boolean z15) {
        this(z10, z11, z12, xVar, z13, z14, z15, 1002, (IBinder) null);
    }

    public /* synthetic */ w(int i10, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, (i11 & 2) != 0 ? true : z10, (i11 & 4) != 0 ? true : z11, (i11 & 8) != 0 ? true : z12, (i11 & 16) != 0 ? true : z13, (i11 & 32) != 0 ? false : z14);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility")
    public /* synthetic */ w(int i10, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14) {
        this(i10, z10, z11, z12, z13, z14, 1002, (IBinder) null);
    }

    public /* synthetic */ w(boolean z10, boolean z11, boolean z12, boolean z13, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? true : z11, (i10 & 4) != 0 ? true : z12, (i10 & 8) != 0 ? true : z13);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility")
    public /* synthetic */ w(boolean z10, boolean z11, boolean z12, boolean z13) {
        this(z10, z11, z12, x.Inherit, true, z13);
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getPhiList()" because "resultVar" is null
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    public /* synthetic */ w(boolean r2, boolean r3, boolean r4, androidx.compose.ui.window.x r5, boolean r6, boolean r7, int r8, kotlin.jvm.internal.DefaultConstructorMarker r9) {
        /*
            r1 = this;
            r9 = r8 & 1
            if (r9 == 0) goto L5
            r2 = 0
        L5:
            r9 = r8 & 2
            r0 = 1
            if (r9 == 0) goto Lb
            r3 = r0
        Lb:
            r9 = r8 & 4
            if (r9 == 0) goto L10
            r4 = r0
        L10:
            r9 = r8 & 8
            if (r9 == 0) goto L16
            androidx.compose.ui.window.x r5 = androidx.compose.ui.window.x.Inherit
        L16:
            r9 = r8 & 16
            if (r9 == 0) goto L1b
            r6 = r0
        L1b:
            r8 = r8 & 32
            if (r8 == 0) goto L27
            r9 = r0
            r7 = r5
            r8 = r6
            r5 = r3
            r6 = r4
            r3 = r1
            r4 = r2
            goto L2e
        L27:
            r9 = r7
            r8 = r6
            r6 = r4
            r7 = r5
            r4 = r2
            r5 = r3
            r3 = r1
        L2e:
            r3.<init>(r4, r5, r6, r7, r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.window.w.<init>(boolean, boolean, boolean, androidx.compose.ui.window.x, boolean, boolean, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    public w(boolean z10, boolean z11, boolean z12, @qd.l x xVar, boolean z13, boolean z14) {
        this(z10, z11, z12, xVar, z13, z14, false, 0, null, i5.R0, null);
    }

    public /* synthetic */ w(boolean z10, boolean z11, boolean z12, x xVar, boolean z13, boolean z14, boolean z15, int i10, IBinder iBinder, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? false : z10, (i11 & 2) != 0 ? true : z11, (i11 & 4) != 0 ? true : z12, (i11 & 8) != 0 ? x.Inherit : xVar, (i11 & 16) != 0 ? true : z13, (i11 & 32) != 0 ? true : z14, (i11 & 64) != 0 ? false : z15, (i11 & 128) != 0 ? 1002 : i10, (i11 & 256) != 0 ? null : iBinder);
    }

    public w(boolean z10, boolean z11, boolean z12, @qd.l x xVar, boolean z13, boolean z14, boolean z15, int i10, @qd.m IBinder iBinder) {
        this(c.j(z10, xVar, z14), xVar == x.Inherit, z11, z12, z13, z15, i10, iBinder);
    }
}