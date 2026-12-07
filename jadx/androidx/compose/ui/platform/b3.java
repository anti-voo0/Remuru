package androidx.compose.ui.platform;

import android.graphics.Outline;
import android.os.Build;
import androidx.compose.ui.graphics.y3;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: OutlineResolver.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\"\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J-\u0010\u0019\u001a\u00020\u0018*\u0004\u0018\u00010\n2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ7\u0010 \u001a\u00020\u00182\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b \u0010!J\u0015\u0010#\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020\u0012¢\u0006\u0004\b#\u0010$J\u0015\u0010'\u001a\u00020\u00042\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b'\u0010(R\u0016\u0010*\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010)R\u0014\u0010.\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u00103\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u00105\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00102R$\u00108\u001a\u00020\u00182\u0006\u00106\u001a\u00020\u00188\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b#\u0010)\u001a\u0004\b/\u00107R\u0016\u00109\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010)R\u0018\u0010:\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u00102R\u0018\u0010<\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010;R\u0016\u0010>\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010=R\u0016\u0010@\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010?R\u0016\u0010A\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010?R\u0016\u0010C\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010)R\u0018\u0010E\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u00102R\u0018\u0010G\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u00102R\u0013\u0010I\u001a\u0004\u0018\u00010+8F¢\u0006\u0006\u001a\u0004\b,\u0010HR\u0011\u0010J\u001a\u00020\u00188F¢\u0006\u0006\u001a\u0004\b4\u00107R\u0013\u0010L\u001a\u0004\u0018\u00010\u000e8F¢\u0006\u0006\u001a\u0004\b1\u0010K¨\u0006M"}, d2 = {"Landroidx/compose/ui/platform/b3;", "", "<init>", "()V", "", "i", "Lo0/j;", "rect", "k", "(Lo0/j;)V", "Lo0/l;", "roundRect", "l", "(Lo0/l;)V", "Landroidx/compose/ui/graphics/d4;", "composePath", "j", "(Landroidx/compose/ui/graphics/d4;)V", "Lo0/g;", "offset", "Lo0/n;", "size", "", "radius", "", "g", "(Lo0/l;JJF)Z", "Landroidx/compose/ui/graphics/y3;", "outline", "alpha", "clipToOutline", "elevation", "h", "(Landroidx/compose/ui/graphics/y3;FZFJ)Z", "position", "f", "(J)Z", "Landroidx/compose/ui/graphics/z1;", "canvas", "a", "(Landroidx/compose/ui/graphics/z1;)V", "Z", "isSupportedOutline", "Landroid/graphics/Outline;", "b", "Landroid/graphics/Outline;", "cachedOutline", "c", "Landroidx/compose/ui/graphics/y3;", "d", "Landroidx/compose/ui/graphics/d4;", "cachedRrectPath", "e", "outlinePath", "value", "()Z", "cacheIsDirty", "usePathForClip", "tmpPath", "Lo0/l;", "tmpRoundRect", "F", "roundedCornerRadius", "J", "rectTopLeft", "rectSize", "m", "outlineNeeded", "n", "tmpTouchPointPath", "o", "tmpOpPath", "()Landroid/graphics/Outline;", "androidOutline", "outlineClipSupported", "()Landroidx/compose/ui/graphics/d4;", "clipPath", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nOutlineResolver.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OutlineResolver.android.kt\nandroidx/compose/ui/platform/OutlineResolver\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 7 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadiusKt\n+ 8 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 9 Rect.kt\nandroidx/compose/ui/geometry/Rect\n+ 10 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 11 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadius\n+ 12 AndroidPath.android.kt\nandroidx/compose/ui/graphics/AndroidPath_androidKt\n*L\n1#1,322:1\n1#2:323\n65#3:324\n69#3:327\n65#3:329\n69#3:332\n65#3:335\n69#3:339\n65#3:347\n69#3:350\n65#3:353\n69#3:357\n65#3:404\n69#3:407\n65#3:410\n69#3:414\n60#4:325\n70#4:328\n60#4:330\n70#4:333\n60#4:336\n70#4:340\n53#4,3:344\n60#4:348\n70#4:351\n60#4:354\n70#4:358\n60#4:362\n70#4:365\n53#4,3:367\n53#4,3:377\n60#4:385\n53#4,3:388\n53#4,3:392\n60#4:405\n70#4:408\n60#4:411\n70#4:415\n60#4:419\n23#5:326\n23#5:331\n23#5:334\n23#5:337\n23#5:341\n23#5:349\n23#5:352\n23#5:355\n23#5:359\n23#5:363\n27#5:380\n27#5:381\n27#5:382\n27#5:383\n23#5:386\n27#5:395\n27#5:396\n27#5:397\n27#5:398\n23#5:406\n23#5:409\n23#5:412\n23#5:416\n23#5:420\n57#6:338\n61#6:342\n57#6:356\n61#6:360\n57#6:361\n61#6:364\n57#6:413\n61#6:417\n33#7:343\n30#8:366\n30#8:387\n57#9,6:370\n33#10:376\n33#10:391\n48#11:384\n48#11:418\n36#12,5:399\n*S KotlinDebug\n*F\n+ 1 OutlineResolver.android.kt\nandroidx/compose/ui/platform/OutlineResolver\n*L\n166#1:324\n166#1:327\n194#1:329\n195#1:332\n196#1:335\n197#1:339\n213#1:347\n214#1:350\n215#1:353\n216#1:357\n306#1:404\n307#1:407\n308#1:410\n309#1:414\n166#1:325\n166#1:328\n194#1:330\n195#1:333\n196#1:336\n197#1:340\n198#1:344,3\n213#1:348\n214#1:351\n215#1:354\n216#1:358\n231#1:362\n231#1:365\n249#1:367,3\n250#1:377,3\n260#1:385\n261#1:388,3\n262#1:392,3\n306#1:405\n307#1:408\n308#1:411\n309#1:415\n310#1:419\n166#1:326\n194#1:331\n195#1:334\n196#1:337\n197#1:341\n213#1:349\n214#1:352\n215#1:355\n216#1:359\n231#1:363\n252#1:380\n253#1:381\n254#1:382\n255#1:383\n260#1:386\n265#1:395\n266#1:396\n267#1:397\n268#1:398\n306#1:406\n307#1:409\n308#1:412\n309#1:416\n310#1:420\n196#1:338\n197#1:342\n215#1:356\n216#1:360\n231#1:361\n231#1:364\n308#1:413\n309#1:417\n198#1:343\n249#1:366\n261#1:387\n250#1:370,6\n250#1:376\n262#1:391\n260#1:384\n310#1:418\n286#1:399,5\n*E\n"})
public final class b3 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f35159p = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f35160a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Outline f35161b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.graphics.y3 f35162c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.graphics.d4 f35163d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.graphics.d4 f35164e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f35165f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f35166g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.graphics.d4 f35167h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.m
    private o0.l f35168i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f35169j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f35170k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f35171l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f35172m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.graphics.d4 f35173n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.graphics.d4 f35174o;

    public b3() {
        Outline outline = new Outline();
        outline.setAlpha(1.0f);
        this.f35161b = outline;
        o0.g.f114490b.getClass();
        this.f35170k = o0.g.f114491c;
        o0.n.f114514b.getClass();
        this.f35171l = o0.n.f114515c;
    }

    private final boolean g(o0.l lVar, long j10, long j11, float f10) {
        if (lVar != null && o0.m.q(lVar)) {
            int i10 = (int) (j10 >> 32);
            if (lVar.q() == Float.intBitsToFloat(i10)) {
                int i11 = (int) (j10 & 4294967295L);
                if (lVar.s() == Float.intBitsToFloat(i11)) {
                    if (lVar.r() == Float.intBitsToFloat((int) (j11 >> 32)) + Float.intBitsToFloat(i10)) {
                        if (lVar.m() == Float.intBitsToFloat((int) (j11 & 4294967295L)) + Float.intBitsToFloat(i11) && Float.intBitsToFloat((int) (lVar.t() >> 32)) == f10) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    private final void i() {
        if (this.f35165f) {
            o0.g.f114490b.getClass();
            this.f35170k = o0.g.f114491c;
            this.f35169j = 0.0f;
            this.f35164e = null;
            this.f35165f = false;
            this.f35166g = false;
            androidx.compose.ui.graphics.y3 y3Var = this.f35162c;
            if (y3Var == null || !this.f35172m || Float.intBitsToFloat((int) (this.f35171l >> 32)) <= 0.0f || Float.intBitsToFloat((int) (this.f35171l & 4294967295L)) <= 0.0f) {
                this.f35161b.setEmpty();
                return;
            }
            this.f35160a = true;
            if (y3Var instanceof y3.b) {
                k(((y3.b) y3Var).b());
            } else if (y3Var instanceof y3.c) {
                l(((y3.c) y3Var).b());
            } else {
                if (!(y3Var instanceof y3.a)) {
                    throw new NoWhenBranchMatchedException();
                }
                j(((y3.a) y3Var).b());
            }
        }
    }

    private final void j(androidx.compose.ui.graphics.d4 d4Var) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 > 28 || d4Var.J()) {
            if (i10 >= 30) {
                c3.f35204a.a(this.f35161b, d4Var);
            } else {
                Outline outline = this.f35161b;
                if (!(d4Var instanceof androidx.compose.ui.graphics.v0)) {
                    throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
                }
                outline.setConvexPath(((androidx.compose.ui.graphics.v0) d4Var).Y());
            }
            this.f35166g = !this.f35161b.canClip();
        } else {
            this.f35160a = false;
            this.f35161b.setEmpty();
            this.f35166g = true;
        }
        this.f35164e = d4Var;
    }

    private final void k(o0.j jVar) {
        float fT = jVar.t();
        this.f35170k = (((long) Float.floatToRawIntBits(jVar.B())) & 4294967295L) | (Float.floatToRawIntBits(fT) << 32);
        float fX = jVar.x() - jVar.t();
        this.f35171l = (((long) Float.floatToRawIntBits(jVar.j() - jVar.B())) & 4294967295L) | (Float.floatToRawIntBits(fX) << 32);
        this.f35161b.setRect(Math.round(jVar.t()), Math.round(jVar.B()), Math.round(jVar.x()), Math.round(jVar.j()));
    }

    private final void l(o0.l lVar) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (lVar.t() >> 32));
        float fQ = lVar.q();
        this.f35170k = (((long) Float.floatToRawIntBits(lVar.s())) & 4294967295L) | (Float.floatToRawIntBits(fQ) << 32);
        float fV = lVar.v();
        this.f35171l = (((long) Float.floatToRawIntBits(lVar.p())) & 4294967295L) | (Float.floatToRawIntBits(fV) << 32);
        if (o0.m.q(lVar)) {
            this.f35161b.setRoundRect(Math.round(lVar.q()), Math.round(lVar.s()), Math.round(lVar.r()), Math.round(lVar.m()), fIntBitsToFloat);
            this.f35169j = fIntBitsToFloat;
            return;
        }
        androidx.compose.ui.graphics.d4 d4VarA = this.f35163d;
        if (d4VarA == null) {
            d4VarA = androidx.compose.ui.graphics.c1.a();
            this.f35163d = d4VarA;
        }
        d4VarA.reset();
        androidx.compose.ui.graphics.d4.A(d4VarA, lVar, null, 2, null);
        j(d4VarA);
    }

    public final void a(@qd.l androidx.compose.ui.graphics.z1 z1Var) {
        b3 b3Var;
        i();
        androidx.compose.ui.graphics.d4 d4Var = this.f35164e;
        if (d4Var != null) {
            androidx.compose.ui.graphics.z1.z(z1Var, d4Var, 0, 2, null);
            return;
        }
        float f10 = this.f35169j;
        if (f10 <= 0.0f) {
            androidx.compose.ui.graphics.z1.C(z1Var, Float.intBitsToFloat((int) (this.f35170k >> 32)), Float.intBitsToFloat((int) (this.f35170k & 4294967295L)), Float.intBitsToFloat((int) (this.f35171l >> 32)) + Float.intBitsToFloat((int) (this.f35170k >> 32)), Float.intBitsToFloat((int) (this.f35171l & 4294967295L)) + Float.intBitsToFloat((int) (this.f35170k & 4294967295L)), 0, 16, null);
            return;
        }
        androidx.compose.ui.graphics.d4 d4VarA = this.f35167h;
        o0.l lVar = this.f35168i;
        if (d4VarA != null) {
            b3Var = this;
            if (!g(lVar, this.f35170k, this.f35171l, f10)) {
            }
            androidx.compose.ui.graphics.z1.z(z1Var, d4VarA, 0, 2, null);
        }
        b3Var = this;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (b3Var.f35170k >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (b3Var.f35170k & 4294967295L));
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (b3Var.f35171l >> 32)) + Float.intBitsToFloat((int) (b3Var.f35170k >> 32));
        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (b3Var.f35171l & 4294967295L)) + Float.intBitsToFloat((int) (b3Var.f35170k & 4294967295L));
        float f11 = b3Var.f35169j;
        o0.l lVarE = o0.m.e(fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat3, fIntBitsToFloat4, (((long) Float.floatToRawIntBits(f11)) << 32) | (((long) Float.floatToRawIntBits(f11)) & 4294967295L));
        if (d4VarA == null) {
            d4VarA = androidx.compose.ui.graphics.c1.a();
        } else {
            d4VarA.reset();
        }
        androidx.compose.ui.graphics.d4.A(d4VarA, lVarE, null, 2, null);
        b3Var.f35168i = lVarE;
        b3Var.f35167h = d4VarA;
        androidx.compose.ui.graphics.z1.z(z1Var, d4VarA, 0, 2, null);
    }

    @qd.m
    public final Outline b() {
        i();
        if (this.f35172m && this.f35160a) {
            return this.f35161b;
        }
        return null;
    }

    public final boolean c() {
        return this.f35165f;
    }

    @qd.m
    public final androidx.compose.ui.graphics.d4 d() {
        i();
        return this.f35164e;
    }

    public final boolean e() {
        return !this.f35166g;
    }

    public final boolean f(long j10) {
        androidx.compose.ui.graphics.y3 y3Var;
        if (this.f35172m && (y3Var = this.f35162c) != null) {
            return u4.b(y3Var, Float.intBitsToFloat((int) (j10 >> 32)), Float.intBitsToFloat((int) (j10 & 4294967295L)), this.f35173n, this.f35174o);
        }
        return true;
    }

    public final boolean h(@qd.m androidx.compose.ui.graphics.y3 y3Var, float f10, boolean z10, float f11, long j10) {
        this.f35161b.setAlpha(f10);
        boolean zG = Intrinsics.g(this.f35162c, y3Var);
        boolean z11 = !zG;
        if (!zG) {
            this.f35162c = y3Var;
            this.f35165f = true;
        }
        this.f35171l = j10;
        boolean z12 = y3Var != null && (z10 || f11 > 0.0f);
        if (this.f35172m != z12) {
            this.f35172m = z12;
            this.f35165f = true;
        }
        return z11;
    }
}