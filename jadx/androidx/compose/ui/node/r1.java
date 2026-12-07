package androidx.compose.ui.node;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;

/* JADX INFO: compiled from: NodeKind.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000È\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R!\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b\b\u0010\u0003\u001a\u0004\b\u0006\u0010\u0007R!\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\u00048Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b\f\u0010\u0003\u001a\u0004\b\u000b\u0010\u0007R!\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00048Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b\u0010\u0010\u0003\u001a\u0004\b\u000f\u0010\u0007R!\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u00048Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b\u0014\u0010\u0003\u001a\u0004\b\u0013\u0010\u0007R!\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00160\u00048Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b\u0018\u0010\u0003\u001a\u0004\b\u0017\u0010\u0007R!\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00048Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b\u001c\u0010\u0003\u001a\u0004\b\u001b\u0010\u0007R!\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00048Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b \u0010\u0003\u001a\u0004\b\u001f\u0010\u0007R!\u0010%\u001a\b\u0012\u0004\u0012\u00020\"0\u00048Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b$\u0010\u0003\u001a\u0004\b#\u0010\u0007R!\u0010)\u001a\b\u0012\u0004\u0012\u00020&0\u00048Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b(\u0010\u0003\u001a\u0004\b'\u0010\u0007R!\u0010-\u001a\b\u0012\u0004\u0012\u00020*0\u00048Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b,\u0010\u0003\u001a\u0004\b+\u0010\u0007R!\u00101\u001a\b\u0012\u0004\u0012\u00020.0\u00048Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b0\u0010\u0003\u001a\u0004\b/\u0010\u0007R!\u00105\u001a\b\u0012\u0004\u0012\u0002020\u00048Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b4\u0010\u0003\u001a\u0004\b3\u0010\u0007R!\u00109\u001a\b\u0012\u0004\u0012\u0002060\u00048Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b8\u0010\u0003\u001a\u0004\b7\u0010\u0007R!\u0010=\u001a\b\u0012\u0004\u0012\u00020:0\u00048Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b<\u0010\u0003\u001a\u0004\b;\u0010\u0007R!\u0010A\u001a\b\u0012\u0004\u0012\u00020>0\u00048Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b@\u0010\u0003\u001a\u0004\b?\u0010\u0007R!\u0010E\u001a\b\u0012\u0004\u0012\u00020B0\u00048Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\bD\u0010\u0003\u001a\u0004\bC\u0010\u0007R!\u0010I\u001a\b\u0012\u0004\u0012\u00020F0\u00048Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\bH\u0010\u0003\u001a\u0004\bG\u0010\u0007R!\u0010M\u001a\b\u0012\u0004\u0012\u00020J0\u00048Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\bL\u0010\u0003\u001a\u0004\bK\u0010\u0007R!\u0010Q\u001a\b\u0012\u0004\u0012\u00020N0\u00048Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\bP\u0010\u0003\u001a\u0004\bO\u0010\u0007R!\u0010U\u001a\b\u0012\u0004\u0012\u00020R0\u00048Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\bT\u0010\u0003\u001a\u0004\bS\u0010\u0007R!\u0010Y\u001a\b\u0012\u0004\u0012\u00020V0\u00048Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\bX\u0010\u0003\u001a\u0004\bW\u0010\u0007R!\u0010]\u001a\b\u0012\u0004\u0012\u00020Z0\u00048Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b\\\u0010\u0003\u001a\u0004\b[\u0010\u0007R!\u0010a\u001a\b\u0012\u0004\u0012\u00020^0\u00048Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b`\u0010\u0003\u001a\u0004\b_\u0010\u0007¨\u0006b"}, d2 = {"Landroidx/compose/ui/node/r1;", "", "<init>", "()V", "Landroidx/compose/ui/node/o1;", "Landroidx/compose/ui/g0$d;", "a", "()I", "b", "Any", "Landroidx/compose/ui/node/g0;", "y", "z", "Layout", "Landroidx/compose/ui/node/t;", "k", "l", "Draw", "Landroidx/compose/ui/node/k2;", "M", "N", "Semantics", "Landroidx/compose/ui/node/f2;", "I", "J", "PointerInput", "Landroidx/compose/ui/modifier/j;", "A", "B", "Locals", "Landroidx/compose/ui/node/c2;", "G", "H", "ParentData", "Landroidx/compose/ui/node/e1;", "E", "F", "OnRemeasured", "Landroidx/compose/ui/node/v;", "s", "t", "GlobalPositionAware", "Landroidx/compose/ui/layout/f;", "c", "d", "ApproachMeasure", "Landroidx/compose/ui/focus/z0;", "q", "r", "FocusTarget", "Landroidx/compose/ui/focus/g0;", "o", "p", "FocusProperties", "Landroidx/compose/ui/focus/m;", "m", "n", "FocusEvent", "Landroidx/compose/ui/input/key/h;", "w", "x", "KeyInput", "Landroidx/compose/ui/input/rotary/c;", "K", "L", "RotaryInput", "Landroidx/compose/ui/node/h;", "i", "j", "CompositionLocalConsumer", "Landroidx/compose/ui/input/key/l;", "O", "P", "SoftKeyboardKeyInput", "Landroidx/compose/ui/node/r2;", "Q", "R", "Traversable", "Landroidx/compose/ui/relocation/a;", "g", "h", "BringIntoView", "Landroidx/compose/ui/node/u2;", "S", "T", "Unplaced", "Ls0/g;", "u", "v", "IndirectPointerInput", "Landroidx/compose/ui/node/f0;", "C", "D", "OnPlaced", "Landroidx/compose/ui/layout/l;", "e", "f", "BeyondBoundsLayout", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class r1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final r1 f34785a = new r1();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f34786b = 0;

    private r1() {
    }

    public static final int A() {
        return 32;
    }

    @JvmStatic
    public static /* synthetic */ void B() {
    }

    public static final int C() {
        return 4194304;
    }

    @JvmStatic
    public static /* synthetic */ void D() {
    }

    public static final int E() {
        return 128;
    }

    @JvmStatic
    public static /* synthetic */ void F() {
    }

    public static final int G() {
        return 64;
    }

    @JvmStatic
    public static /* synthetic */ void H() {
    }

    public static final int I() {
        return 16;
    }

    @JvmStatic
    public static /* synthetic */ void J() {
    }

    public static final int K() {
        return 16384;
    }

    @JvmStatic
    public static /* synthetic */ void L() {
    }

    public static final int M() {
        return 8;
    }

    @JvmStatic
    public static /* synthetic */ void N() {
    }

    public static final int O() {
        return 131072;
    }

    @JvmStatic
    public static /* synthetic */ void P() {
    }

    public static final int Q() {
        return 262144;
    }

    @JvmStatic
    public static /* synthetic */ void R() {
    }

    public static final int S() {
        return 1048576;
    }

    @JvmStatic
    public static /* synthetic */ void T() {
    }

    public static final int a() {
        return 1;
    }

    @JvmStatic
    public static /* synthetic */ void b() {
    }

    public static final int c() {
        return 512;
    }

    @JvmStatic
    public static /* synthetic */ void d() {
    }

    public static final int e() {
        return 8388608;
    }

    @JvmStatic
    public static /* synthetic */ void f() {
    }

    public static final int g() {
        return 524288;
    }

    @JvmStatic
    public static /* synthetic */ void h() {
    }

    public static final int i() {
        return 32768;
    }

    @JvmStatic
    public static /* synthetic */ void j() {
    }

    public static final int k() {
        return 4;
    }

    @JvmStatic
    public static /* synthetic */ void l() {
    }

    public static final int m() {
        return 4096;
    }

    @JvmStatic
    public static /* synthetic */ void n() {
    }

    public static final int o() {
        return 2048;
    }

    @JvmStatic
    public static /* synthetic */ void p() {
    }

    public static final int q() {
        return 1024;
    }

    @JvmStatic
    public static /* synthetic */ void r() {
    }

    public static final int s() {
        return 256;
    }

    @JvmStatic
    public static /* synthetic */ void t() {
    }

    public static final int u() {
        return 2097152;
    }

    @JvmStatic
    public static /* synthetic */ void v() {
    }

    public static final int w() {
        return 8192;
    }

    @JvmStatic
    public static /* synthetic */ void x() {
    }

    public static final int y() {
        return 2;
    }

    @JvmStatic
    public static /* synthetic */ void z() {
    }
}