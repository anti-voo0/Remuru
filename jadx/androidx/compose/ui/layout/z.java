package androidx.compose.ui.layout;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import androidx.compose.runtime.b8;
import androidx.compose.runtime.c5;
import androidx.compose.runtime.e5;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.runtime.t8;
import androidx.compose.ui.layout.x3;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.core.view.r2;
import com.hivemq.client.internal.shaded.io.netty.util.internal.StringUtil;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: WindowInsetsRulers.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001a\u001a\u00020\u00182\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ%\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b \u0010\u0017J\u001f\u0010#\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020!2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\rH\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020\r2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020\r2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b)\u0010(R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010*\u001a\u0004\b+\u0010,R\u0016\u0010/\u001a\u00020-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010.R\u0016\u00103\u001a\u0002008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u00106\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R#\u0010=\u001a\u000e\u0012\u0004\u0012\u000208\u0012\u0004\u0012\u00020\t078\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R\u0017\u0010A\u001a\u00020>8\u0006¢\u0006\f\n\u0004\b;\u0010?\u001a\u0004\b9\u0010@R#\u0010G\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020D0C0B8\u0006¢\u0006\f\n\u0004\b\u0010\u0010E\u001a\u0004\b4\u0010FR\u001d\u0010L\u001a\b\u0012\u0004\u0012\u00020I0H8\u0006¢\u0006\f\n\u0004\b\u000e\u0010J\u001a\u0004\b1\u0010K¨\u0006M"}, d2 = {"Landroidx/compose/ui/layout/z;", "Landroidx/core/view/r2$b;", "Ljava/lang/Runnable;", "Landroidx/core/view/d1;", "Landroid/view/View$OnAttachStateChangeListener;", "Landroidx/compose/ui/platform/AndroidComposeView;", "composeView", "<init>", "(Landroidx/compose/ui/platform/AndroidComposeView;)V", "Landroidx/compose/ui/layout/b4;", "insetsValue", "Landroidx/core/view/r2;", "animation", "", "l", "(Landroidx/compose/ui/layout/b4;Landroidx/core/view/r2;)V", "k", "(Landroidx/compose/ui/layout/b4;)V", "Landroidx/core/view/o3;", "insets", "m", "(Landroidx/core/view/o3;)V", "c", "(Landroidx/core/view/r2;)V", "Landroidx/core/view/r2$a;", "bounds", "e", "(Landroidx/core/view/r2;Landroidx/core/view/r2$a;)Landroidx/core/view/r2$a;", "", "runningAnimations", "d", "(Landroidx/core/view/o3;Ljava/util/List;)Landroidx/core/view/o3;", "b", "Landroid/view/View;", "view", "onApplyWindowInsets", "(Landroid/view/View;Landroidx/core/view/o3;)Landroidx/core/view/o3;", "run", "()V", "onViewAttachedToWindow", "(Landroid/view/View;)V", "onViewDetachedFromWindow", "Landroidx/compose/ui/platform/AndroidComposeView;", "f", "()Landroidx/compose/ui/platform/AndroidComposeView;", "", "Z", "prepared", "", "g", "I", "runningAnimationMask", "h", "Landroidx/core/view/o3;", "savedInsets", "Landroidx/collection/h3;", "", "i", "Landroidx/collection/h3;", "j", "()Landroidx/collection/h3;", "insetsValues", "Landroidx/compose/runtime/c5;", "Landroidx/compose/runtime/c5;", "()Landroidx/compose/runtime/c5;", "generation", "Landroidx/collection/n2;", "Landroidx/compose/runtime/e5;", "Landroid/graphics/Rect;", "Landroidx/collection/n2;", "()Landroidx/collection/n2;", "displayCutouts", "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "Landroidx/compose/ui/layout/x2;", "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "()Landroidx/compose/runtime/snapshots/SnapshotStateList;", "displayCutoutRulers", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nWindowInsetsRulers.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowInsetsRulers.android.kt\nandroidx/compose/ui/layout/InsetsListener\n+ 2 ValueInsets.android.kt\nandroidx/compose/ui/layout/ValueInsets_androidKt\n+ 3 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 4 IntObjectMap.kt\nandroidx/collection/IntObjectMap\n+ 5 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 6 ObjectList.kt\nandroidx/collection/MutableObjectList\n*L\n1#1,477:1\n47#2,4:478\n46#2,6:482\n47#2,4:510\n46#2,6:514\n47#2,4:520\n46#2,6:524\n47#2,4:537\n46#2,6:541\n35#3,5:488\n71#3,5:549\n382#4,4:493\n354#4,6:497\n364#4,3:504\n367#4,2:508\n370#4,6:530\n386#4:536\n1399#5:503\n1270#5:507\n919#6,2:547\n*S KotlinDebug\n*F\n+ 1 WindowInsetsRulers.android.kt\nandroidx/compose/ui/layout/InsetsListener\n*L\n241#1:478,4\n241#1:482,6\n338#1:510,4\n338#1:514,6\n348#1:520,4\n348#1:524,6\n364#1:537,4\n364#1:541,6\n271#1:488,5\n396#1:549,5\n337#1:493,4\n337#1:497,6\n337#1:504,3\n337#1:508,2\n337#1:530,6\n337#1:536\n337#1:503\n337#1:507\n390#1:547,2\n*E\n"})
public final class z extends r2.b implements Runnable, androidx.core.view.d1, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f34432m = 8;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final AndroidComposeView f34433e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f34434f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f34435g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.m
    private androidx.core.view.o3 f34436h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final androidx.collection.h3<Object, b4> f34437i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private final c5 f34438j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private final androidx.collection.n2<e5<Rect>> f34439k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private final SnapshotStateList<x2> f34440l;

    public z(@qd.l AndroidComposeView androidComposeView) {
        super(1);
        this.f34433e = androidComposeView;
        androidx.collection.r2 r2Var = new androidx.collection.r2(9);
        x3.a aVar = x3.f34403a;
        r2Var.q0(aVar.a(), new b4("caption bar"));
        r2Var.q0(aVar.b(), new b4("display cutout"));
        r2Var.q0(aVar.c(), new b4("ime"));
        r2Var.q0(aVar.d(), new b4("mandatory system gestures"));
        r2Var.q0(aVar.e(), new b4("navigation bars"));
        r2Var.q0(aVar.i(), new b4("status bars"));
        r2Var.q0(aVar.k(), new b4("system gestures"));
        r2Var.q0(aVar.l(), new b4("tappable element"));
        r2Var.q0(aVar.m(), new b4("waterfall"));
        this.f34437i = r2Var;
        this.f34438j = b8.b(0);
        this.f34439k = new androidx.collection.n2<>(4, null);
        this.f34440l = new SnapshotStateList<>();
    }

    private final void k(b4 b4Var) {
        b4Var.j(false);
        b4Var.o(s3.c());
        b4Var.p(s3.c());
    }

    private final void l(b4 b4Var, androidx.core.view.r2 r2Var) {
        b4Var.m(r2Var.d());
        b4Var.i(r2Var.a());
        b4Var.l(r2Var.b());
    }

    private final void m(androidx.core.view.o3 o3Var) {
        char c10;
        char c11;
        boolean z10;
        char c12;
        boolean z11;
        boolean z12;
        long jD;
        long[] jArr;
        int[] iArr;
        Object[] objArr;
        long[] jArr2;
        int[] iArr2;
        Object[] objArr2;
        long j10;
        char c13;
        androidx.collection.q0 q0VarA = a4.a();
        int[] iArr3 = q0VarA.f6156b;
        Object[] objArr3 = q0VarA.f6157c;
        long[] jArr3 = q0VarA.f6155a;
        int length = jArr3.length - 2;
        if (length >= 0) {
            int i10 = 0;
            z11 = false;
            z12 = false;
            char c14 = 16;
            c10 = StringUtil.SPACE;
            while (true) {
                long j11 = jArr3[i10];
                c11 = '0';
                z10 = true;
                if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i11 = 8;
                    int i12 = 8 - ((~(i10 - length)) >>> 31);
                    int i13 = 0;
                    while (i13 < i12) {
                        if ((j11 & 255) < 128) {
                            int i14 = (i10 << 3) + i13;
                            c13 = c14;
                            int i15 = iArr3[i14];
                            x3 x3Var = (x3) objArr3[i14];
                            androidx.core.graphics.m mVarF = o3Var.f(i15);
                            jArr2 = jArr3;
                            iArr2 = iArr3;
                            long j12 = (((long) mVarF.f43020a) << 48) | (((long) mVarF.f43021b) << 32) | (((long) mVarF.f43022c) << c13) | ((long) mVarF.f43023d);
                            Object objP = this.f34437i.p(x3Var);
                            Intrinsics.m(objP);
                            b4 b4Var = (b4) objP;
                            j10 = j11;
                            if (!r3.d(j12, b4Var.e())) {
                                b4Var.k(j12);
                                z11 = true;
                                if (!r3.d(j12, s3.d())) {
                                    z12 = true;
                                }
                            }
                            if (i15 != 8) {
                                androidx.core.graphics.m mVarG = o3Var.g(i15);
                                objArr2 = objArr3;
                                long j13 = (((long) mVarG.f43021b) << 32) | (((long) mVarG.f43020a) << 48) | (((long) mVarG.f43022c) << c13) | ((long) mVarG.f43023d);
                                if (!r3.d(b4Var.f(), j13)) {
                                    b4Var.n(j13);
                                    z11 = true;
                                    if (!r3.d(j13, s3.d())) {
                                        z12 = true;
                                    }
                                }
                            } else {
                                objArr2 = objArr3;
                            }
                            b4Var.q(o3Var.C(i15));
                        } else {
                            jArr2 = jArr3;
                            iArr2 = iArr3;
                            objArr2 = objArr3;
                            j10 = j11;
                            c13 = c14;
                        }
                        j11 = j10 >> 8;
                        i13++;
                        objArr3 = objArr2;
                        c14 = c13;
                        iArr3 = iArr2;
                        i11 = 8;
                        jArr3 = jArr2;
                    }
                    jArr = jArr3;
                    iArr = iArr3;
                    int i16 = i11;
                    c12 = c14;
                    objArr = objArr3;
                    if (i12 != i16) {
                        break;
                    }
                } else {
                    jArr = jArr3;
                    iArr = iArr3;
                    objArr = objArr3;
                    c12 = c14;
                }
                if (i10 == length) {
                    break;
                }
                i10++;
                objArr3 = objArr;
                c14 = c12;
                jArr3 = jArr;
                iArr3 = iArr;
            }
        } else {
            c10 = StringUtil.SPACE;
            c11 = '0';
            z10 = true;
            c12 = 16;
            z11 = false;
            z12 = false;
        }
        androidx.core.view.z zVarE = o3Var.e();
        if (zVarE == null) {
            jD = s3.d();
        } else {
            androidx.core.graphics.m mVarH = zVarE.h();
            jD = (((long) mVarH.f43020a) << c11) | (((long) mVarH.f43021b) << c10) | (((long) mVarH.f43022c) << c12) | ((long) mVarH.f43023d);
        }
        Object objP2 = this.f34437i.p(x3.f34403a.m());
        Intrinsics.m(objP2);
        b4 b4Var2 = (b4) objP2;
        b4Var2.q(!r3.d(jD, s3.d()));
        if (!r3.d(b4Var2.e(), jD)) {
            b4Var2.k(jD);
            b4Var2.n(jD);
            z11 = z10;
            if (!r3.d(jD, s3.d())) {
                z12 = z11;
            }
        }
        if (zVarE == null) {
            androidx.collection.n2<e5<Rect>> n2Var = this.f34439k;
            if (n2Var.f6298b > 0) {
                n2Var.l0();
                this.f34440l.clear();
                z11 = z10;
            }
        } else {
            List<Rect> listB = zVarE.b();
            int size = listB.size();
            androidx.collection.n2<e5<Rect>> n2Var2 = this.f34439k;
            if (size < n2Var2.f6298b) {
                n2Var2.L0(listB.size(), this.f34439k.f6298b);
                this.f34440l.o(listB.size(), this.f34440l.m());
                z11 = z10;
            } else {
                int size2 = listB.size() - this.f34439k.f6298b;
                int i17 = 0;
                while (i17 < size2) {
                    androidx.collection.n2<e5<Rect>> n2Var3 = this.f34439k;
                    n2Var3.a0(t8.l(listB.get(n2Var3.f6298b), null, 2, null));
                    this.f34440l.add(new y2("display cutout rect " + this.f34439k.f6298b));
                    i17++;
                    z11 = z10;
                }
            }
            List<Rect> list = listB;
            int size3 = list.size();
            for (int i18 = 0; i18 < size3; i18++) {
                Rect rect = listB.get(i18);
                e5 e5Var = (e5) this.f34439k.y(i18);
                if (!Intrinsics.g(e5Var.getValue(), rect)) {
                    e5Var.setValue(rect);
                    z11 = z10;
                }
            }
            if (!list.isEmpty()) {
                z12 = z10;
            }
        }
        if ((z12 || this.f34438j.h() != 0) && z11) {
            c5 c5Var = this.f34438j;
            c5Var.o(c5Var.h() + 1);
            androidx.compose.runtime.snapshots.m.f31262e.A();
        }
    }

    @Override // androidx.core.view.r2.b
    public void b(@qd.l androidx.core.view.r2 r2Var) {
        this.f34434f = false;
        int iF = r2Var.f();
        this.f34435g &= ~iF;
        this.f34436h = null;
        x3 x3Var = (x3) a4.a().n(iF);
        if (x3Var != null) {
            Object objP = this.f34437i.p(x3Var);
            Intrinsics.m(objP);
            b4 b4Var = (b4) objP;
            b4Var.m(0.0f);
            b4Var.i(1.0f);
            b4Var.l(0L);
            b4Var.m(0.0f);
            k(b4Var);
            c5 c5Var = this.f34438j;
            c5Var.o(c5Var.h() + 1);
            androidx.compose.runtime.snapshots.m.f31262e.A();
        }
    }

    @Override // androidx.core.view.r2.b
    public void c(@qd.l androidx.core.view.r2 r2Var) {
        this.f34434f = true;
    }

    @Override // androidx.core.view.r2.b
    @qd.l
    public androidx.core.view.o3 d(@qd.l androidx.core.view.o3 o3Var, @qd.l List<androidx.core.view.r2> list) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            androidx.core.view.r2 r2Var = list.get(i10);
            x3 x3Var = (x3) a4.a().n(r2Var.f());
            if (x3Var != null) {
                Object objP = this.f34437i.p(x3Var);
                Intrinsics.m(objP);
                b4 b4Var = (b4) objP;
                if (b4Var.b()) {
                    l(b4Var, r2Var);
                }
            }
        }
        m(o3Var);
        return o3Var;
    }

    @Override // androidx.core.view.r2.b
    @qd.l
    public r2.a e(@qd.l androidx.core.view.r2 r2Var, @qd.l r2.a aVar) {
        androidx.core.view.o3 o3Var = this.f34436h;
        this.f34434f = false;
        this.f34436h = null;
        if (r2Var.b() > 0 && o3Var != null) {
            int iF = r2Var.f();
            this.f34435g |= iF;
            x3 x3Var = (x3) a4.a().n(iF);
            if (x3Var != null) {
                Object objP = this.f34437i.p(x3Var);
                Intrinsics.m(objP);
                b4 b4Var = (b4) objP;
                androidx.core.graphics.m mVarF = o3Var.f(iF);
                long j10 = ((long) mVarF.f43023d) | (((long) mVarF.f43020a) << 48) | (((long) mVarF.f43021b) << 32) | (((long) mVarF.f43022c) << 16);
                long jE = b4Var.e();
                if (!r3.d(j10, jE)) {
                    b4Var.o(jE);
                    b4Var.p(j10);
                    b4Var.j(true);
                    l(b4Var, r2Var);
                    c5 c5Var = this.f34438j;
                    c5Var.o(c5Var.h() + 1);
                    androidx.compose.runtime.snapshots.m.f31262e.A();
                }
            }
        }
        return aVar;
    }

    @qd.l
    public final AndroidComposeView f() {
        return this.f34433e;
    }

    @qd.l
    public final SnapshotStateList<x2> g() {
        return this.f34440l;
    }

    @qd.l
    public final androidx.collection.n2<e5<Rect>> h() {
        return this.f34439k;
    }

    @qd.l
    public final c5 i() {
        return this.f34438j;
    }

    @qd.l
    public final androidx.collection.h3<Object, b4> j() {
        return this.f34437i;
    }

    @Override // androidx.core.view.d1
    @qd.l
    public androidx.core.view.o3 onApplyWindowInsets(@qd.l View view, @qd.l androidx.core.view.o3 o3Var) {
        if (this.f34434f) {
            this.f34436h = o3Var;
            if (Build.VERSION.SDK_INT == 30) {
                view.post(this);
                return o3Var;
            }
        } else if (this.f34435g == 0) {
            m(o3Var);
        }
        return o3Var;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(@qd.l View view) {
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        if (view2 != null) {
            view = view2;
        }
        androidx.core.view.y1.l2(view, this);
        androidx.core.view.y1.I2(view, this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(@qd.l View view) {
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        if (view2 != null) {
            view = view2;
        }
        androidx.core.view.y1.l2(view, null);
        androidx.core.view.y1.I2(view, null);
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f34434f) {
            this.f34435g = 0;
            this.f34434f = false;
            androidx.core.view.o3 o3Var = this.f34436h;
            if (o3Var != null) {
                m(o3Var);
                this.f34436h = null;
            }
        }
    }
}