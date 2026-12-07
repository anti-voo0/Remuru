package androidx.compose.ui.adaptive;

import android.content.Context;
import android.content.pm.PackageManager;
import android.hardware.input.InputManager;
import androidx.compose.runtime.a9;
import androidx.compose.runtime.e5;
import androidx.compose.runtime.t8;
import androidx.compose.ui.o0;
import androidx.compose.ui.platform.s5;
import androidx.compose.ui.unit.m;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import qd.l;

/* JADX INFO: compiled from: MediaQuery.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@a9
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001c\u0010\u0010\u001a\n \r*\u0004\u0018\u00010\f0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR+\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00068F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R+\u0010\u001f\u001a\u00020\u00192\u0006\u0010\u0011\u001a\u00020\u00198F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001a\u0010\u0013\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR+\u0010$\u001a\u00020 2\u0006\u0010\u0011\u001a\u00020 8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b!\u0010\u0013\u001a\u0004\b\"\u0010\u001c\"\u0004\b#\u0010\u001eR+\u0010*\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\b8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b%\u0010\u0013\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R+\u0010.\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\b8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b+\u0010\u0013\u001a\u0004\b,\u0010'\"\u0004\b-\u0010)R+\u00102\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\b8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b/\u0010\u0013\u001a\u0004\b0\u0010'\"\u0004\b1\u0010)R\u0014\u00103\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b%\u0010'R\u0014\u00104\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b+\u0010'R\u0014\u00107\u001a\u0002058WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b/\u00106R\u0014\u00108\u001a\u0002058WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u00106R\u0014\u0010:\u001a\u00020\u00198VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b9\u0010\u001cR\u0014\u0010;\u001a\u00020 8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u001cR\u0014\u0010=\u001a\u00020<8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u001cR\u0014\u0010?\u001a\u00020>8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001c¨\u0006@"}, d2 = {"Landroidx/compose/ui/adaptive/b;", "Landroidx/compose/ui/o0;", "Landroid/content/Context;", "context", "Landroid/hardware/input/InputManager;", "inputManager", "Landroidx/compose/ui/platform/s5;", "windowInfo", "", "imeVisibility", "<init>", "(Landroid/content/Context;Landroid/hardware/input/InputManager;Landroidx/compose/ui/platform/s5;Z)V", "Landroid/content/pm/PackageManager;", "kotlin.jvm.PlatformType", "a", "Landroid/content/pm/PackageManager;", "packageManager", "<set-?>", "b", "Landroidx/compose/runtime/e5;", "k", "()Landroidx/compose/ui/platform/s5;", "s", "(Landroidx/compose/ui/platform/s5;)V", "_windowInfo", "Landroidx/compose/ui/o0$c;", "c", "l", "()Ljava/lang/String;", "t", "(Ljava/lang/String;)V", "_windowPosture", "Landroidx/compose/ui/o0$b;", "d", "j", "r", "_anyPointer", "e", "m", "()Z", "o", "(Z)V", "isDocked", "f", "n", "q", "isImeVisible", "g", "i", "p", "hasPhysicalKeyboard", "hasMicrophone", "hasCamera", "Landroidx/compose/ui/unit/i;", "()F", "windowWidth", "windowHeight", "h", "windowPosture", "pointerPrecision", "Landroidx/compose/ui/o0$a;", "keyboardKind", "Landroidx/compose/ui/o0$d;", "viewingDistance", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMediaQuery.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MediaQuery.android.kt\nandroidx/compose/ui/adaptive/UiMediaScopeImpl\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,297:1\n85#2:298\n117#2,2:299\n85#2:301\n117#2,2:302\n85#2:304\n117#2,2:305\n85#2:307\n117#2,2:308\n85#2:310\n117#2,2:311\n85#2:313\n117#2,2:314\n*S KotlinDebug\n*F\n+ 1 MediaQuery.android.kt\nandroidx/compose/ui/adaptive/UiMediaScopeImpl\n*L\n65#1:298\n65#1:299,2\n66#1:301\n66#1:302,2\n67#1:304\n67#1:305,2\n68#1:307\n68#1:308,2\n69#1:310\n69#1:311,2\n70#1:313\n70#1:314,2\n*E\n"})
public final class b implements o0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f31692h = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final PackageManager f31693a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private final e5 f31694b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    private final e5 f31695c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @l
    private final e5 f31696d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @l
    private final e5 f31697e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @l
    private final e5 f31698f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @l
    private final e5 f31699g;

    public b(@l Context context, @l InputManager inputManager, @l s5 s5Var, boolean z10) {
        this.f31693a = context.getPackageManager();
        this.f31694b = t8.l(s5Var, null, 2, null);
        o0.c.f34930b.getClass();
        this.f31695c = t8.l(o0.c.d(o0.c.f34931c), null, 2, null);
        this.f31696d = t8.l(o0.b.e(MediaQuery_androidKt.h(inputManager)), null, 2, null);
        this.f31697e = t8.l(Boolean.FALSE, null, 2, null);
        this.f31698f = t8.l(Boolean.valueOf(z10), null, 2, null);
        this.f31699g = t8.l(Boolean.valueOf(MediaQuery_androidKt.a(inputManager)), null, 2, null);
    }

    @Override // androidx.compose.ui.o0
    @l
    public String a() {
        if (i()) {
            o0.a.f34919b.getClass();
            return o0.a.f34920c;
        }
        if (n()) {
            o0.a.f34919b.getClass();
            return o0.a.f34921d;
        }
        o0.a.f34919b.getClass();
        return o0.a.f34922e;
    }

    @Override // androidx.compose.ui.o0
    @l
    public String b() {
        return j();
    }

    @Override // androidx.compose.ui.o0
    @l
    public String c() {
        if (this.f31693a.hasSystemFeature("android.software.leanback")) {
            o0.d.f34935b.getClass();
            return o0.d.f34938e;
        }
        if (this.f31693a.hasSystemFeature("android.hardware.type.automotive") || m()) {
            o0.d.f34935b.getClass();
            return o0.d.f34937d;
        }
        o0.d.f34935b.getClass();
        return o0.d.f34936c;
    }

    @Override // androidx.compose.ui.o0
    @d0.b
    public float d() {
        return m.m(k().a());
    }

    @Override // androidx.compose.ui.o0
    public boolean e() {
        return this.f31693a.hasSystemFeature("android.hardware.microphone");
    }

    @Override // androidx.compose.ui.o0
    public boolean f() {
        return this.f31693a.hasSystemFeature("android.hardware.camera.any");
    }

    @Override // androidx.compose.ui.o0
    @d0.b
    public float g() {
        return m.p(k().a());
    }

    @Override // androidx.compose.ui.o0
    @l
    public String h() {
        return l();
    }

    public final boolean i() {
        return ((Boolean) this.f31699g.getValue()).booleanValue();
    }

    @l
    public final String j() {
        return ((o0.b) this.f31696d.getValue()).k();
    }

    @l
    public final s5 k() {
        return (s5) this.f31694b.getValue();
    }

    @l
    public final String l() {
        return ((o0.c) this.f31695c.getValue()).j();
    }

    public final boolean m() {
        return ((Boolean) this.f31697e.getValue()).booleanValue();
    }

    public final boolean n() {
        return ((Boolean) this.f31698f.getValue()).booleanValue();
    }

    public final void o(boolean z10) {
        this.f31697e.setValue(Boolean.valueOf(z10));
    }

    public final void p(boolean z10) {
        this.f31699g.setValue(Boolean.valueOf(z10));
    }

    public final void q(boolean z10) {
        this.f31698f.setValue(Boolean.valueOf(z10));
    }

    public final void r(@l String str) {
        this.f31696d.setValue(o0.b.e(str));
    }

    public final void s(@l s5 s5Var) {
        this.f31694b.setValue(s5Var);
    }

    public final void t(@l String str) {
        this.f31695c.setValue(o0.c.d(str));
    }
}