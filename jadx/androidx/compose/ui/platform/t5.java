package androidx.compose.ui.platform;

import androidx.compose.runtime.y8;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: WindowInfo.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\b\u0001\u0018\u0000 \u000f2\u00020\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0007R+\u0010\u0013\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u000e\u0010\u0007\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R$\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00148V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u0016\"\u0004\b\u0017\u0010\u0018R$\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00058V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\u001a\"\u0004\b\u001b\u0010\u001cR$\u0010\u001f\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\t8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0006\u0010\u001a\"\u0004\b\u001e\u0010\u001c¨\u0006 "}, d2 = {"Landroidx/compose/ui/platform/t5;", "Landroidx/compose/ui/platform/s5;", "<init>", "()V", "Landroidx/compose/runtime/e5;", "Landroidx/compose/ui/unit/v;", "a", "Landroidx/compose/runtime/e5;", "_containerSize", "Landroidx/compose/ui/unit/m;", "b", "_containerDpSize", "", "<set-?>", "c", "d", "()Z", "i", "(Z)V", "isWindowFocused", "Landroidx/compose/ui/input/pointer/s0;", "value", "()I", "h", "(I)V", "keyboardModifiers", "()J", "g", "(J)V", "containerSize", "f", "containerDpSize", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nWindowInfo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowInfo.kt\nandroidx/compose/ui/platform/WindowInfoImpl\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,94:1\n85#2:95\n117#2,2:96\n*S KotlinDebug\n*F\n+ 1 WindowInfo.kt\nandroidx/compose/ui/platform/WindowInfoImpl\n*L\n68#1:95\n68#1:96,2\n*E\n"})
public final class t5 implements s5 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f35686e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5<androidx.compose.ui.unit.v> f35688a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5<androidx.compose.ui.unit.m> f35689b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f35690c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    public static final a f35685d = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.runtime.e5<androidx.compose.ui.input.pointer.s0> f35687f = y8.g(androidx.compose.ui.input.pointer.s0.a(0), null, 2, null);

    /* JADX INFO: compiled from: WindowInfo.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/compose/ui/platform/t5$a;", "", "<init>", "()V", "Landroidx/compose/runtime/e5;", "Landroidx/compose/ui/input/pointer/s0;", "GlobalKeyboardModifiers", "Landroidx/compose/runtime/e5;", "a", "()Landroidx/compose/runtime/e5;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @qd.l
        public final androidx.compose.runtime.e5<androidx.compose.ui.input.pointer.s0> a() {
            return t5.f35687f;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public t5() {
        androidx.compose.ui.unit.v.f37266b.getClass();
        this.f35688a = y8.g(androidx.compose.ui.unit.v.b(androidx.compose.ui.unit.v.f37267c), null, 2, null);
        androidx.compose.ui.unit.m.f37250b.getClass();
        this.f35689b = y8.g(androidx.compose.ui.unit.m.c(androidx.compose.ui.unit.m.f37251c), null, 2, null);
        this.f35690c = y8.g(Boolean.FALSE, null, 2, null);
    }

    @Override // androidx.compose.ui.platform.s5
    public long a() {
        return this.f35689b.getValue().x();
    }

    @Override // androidx.compose.ui.platform.s5
    public int b() {
        return f35687f.getValue().g();
    }

    @Override // androidx.compose.ui.platform.s5
    public long c() {
        return this.f35688a.getValue().q();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.compose.ui.platform.s5
    public boolean d() {
        return ((Boolean) this.f35690c.getValue()).booleanValue();
    }

    public void f(long j10) {
        this.f35689b.setValue(androidx.compose.ui.unit.m.c(j10));
    }

    public void g(long j10) {
        this.f35688a.setValue(androidx.compose.ui.unit.v.b(j10));
    }

    public void h(int i10) {
        f35687f.setValue(androidx.compose.ui.input.pointer.s0.a(i10));
    }

    public void i(boolean z10) {
        this.f35690c.setValue(Boolean.valueOf(z10));
    }
}