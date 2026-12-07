package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.ULong;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Switch.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0016\b\u0007\u0018\u00002\u00020\u0001B\u0087\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u0002\u0012\u0006\u0010\u0011\u001a\u00020\u0002\u0012\u0006\u0010\u0012\u001a\u00020\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u00ad\u0001\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u00022\b\b\u0002\u0010\r\u001a\u00020\u00022\b\b\u0002\u0010\u000e\u001a\u00020\u00022\b\b\u0002\u0010\u000f\u001a\u00020\u00022\b\b\u0002\u0010\u0010\u001a\u00020\u00022\b\b\u0002\u0010\u0011\u001a\u00020\u00022\b\b\u0002\u0010\u0012\u001a\u00020\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0017H\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0017H\u0001¢\u0006\u0004\b\u001c\u0010\u001bJ\u001f\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0017H\u0001¢\u0006\u0004\b\u001d\u0010\u001bJ\u001f\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0017H\u0001¢\u0006\u0004\b\u001e\u0010\u001bJ\u001a\u0010 \u001a\u00020\u00172\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010%\u001a\u0004\b(\u0010'R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b)\u0010%\u001a\u0004\b*\u0010'R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b*\u0010%\u001a\u0004\b+\u0010'R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b+\u0010%\u001a\u0004\b,\u0010'R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010%\u001a\u0004\b-\u0010'R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b(\u0010%\u001a\u0004\b.\u0010'R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b/\u0010%\u001a\u0004\b0\u0010'R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b1\u0010%\u001a\u0004\b2\u0010'R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b2\u0010%\u001a\u0004\b3\u0010'R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b3\u0010%\u001a\u0004\b/\u0010'R\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b4\u0010%\u001a\u0004\b1\u0010'R\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b5\u0010%\u001a\u0004\b6\u0010'R\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b6\u0010%\u001a\u0004\b7\u0010'R\u0017\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b7\u0010%\u001a\u0004\b4\u0010'R\u0017\u0010\u0012\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b.\u0010%\u001a\u0004\b5\u0010'¨\u00068"}, d2 = {"Landroidx/compose/material3/o20;", "", "Landroidx/compose/ui/graphics/h2;", "checkedThumbColor", "checkedTrackColor", "checkedBorderColor", "checkedIconColor", "uncheckedThumbColor", "uncheckedTrackColor", "uncheckedBorderColor", "uncheckedIconColor", "disabledCheckedThumbColor", "disabledCheckedTrackColor", "disabledCheckedBorderColor", "disabledCheckedIconColor", "disabledUncheckedThumbColor", "disabledUncheckedTrackColor", "disabledUncheckedBorderColor", "disabledUncheckedIconColor", "<init>", "(JJJJJJJJJJJJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "b", "(JJJJJJJJJJJJJJJJ)Landroidx/compose/material3/o20;", "", "enabled", "checked", "u", "(ZZ)J", "v", "a", "t", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "J", "f", "()J", "g", "c", "d", "e", "r", "s", "p", "h", "q", "i", "j", "k", "l", "m", "n", "o", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSwitch.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Switch.kt\nandroidx/compose/material3/SwitchColors\n+ 2 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n*L\n1#1,631:1\n646#2:632\n635#2:633\n646#2:634\n635#2:635\n646#2:636\n635#2:637\n646#2:638\n635#2:639\n646#2:640\n635#2:641\n646#2:642\n635#2:643\n646#2:644\n635#2:645\n646#2:646\n635#2:647\n646#2:648\n635#2:649\n646#2:650\n635#2:651\n646#2:652\n635#2:653\n646#2:654\n635#2:655\n646#2:656\n635#2:657\n646#2:658\n635#2:659\n646#2:660\n635#2:661\n646#2:662\n635#2:663\n*S KotlinDebug\n*F\n+ 1 Switch.kt\nandroidx/compose/material3/SwitchColors\n*L\n504#1:632\n504#1:633\n505#1:634\n505#1:635\n506#1:636\n506#1:637\n507#1:638\n507#1:639\n508#1:640\n508#1:641\n509#1:642\n509#1:643\n510#1:644\n510#1:645\n511#1:646\n511#1:647\n512#1:648\n512#1:649\n513#1:650\n513#1:651\n514#1:652\n514#1:653\n515#1:654\n515#1:655\n516#1:656\n516#1:657\n517#1:658\n517#1:659\n518#1:660\n518#1:661\n519#1:662\n519#1:663\n*E\n"})
public final class o20 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f25500q = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f25501a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f25502b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f25503c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f25504d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f25505e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f25506f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f25507g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final long f25508h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final long f25509i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final long f25510j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final long f25511k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final long f25512l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final long f25513m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final long f25514n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final long f25515o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final long f25516p;

    public /* synthetic */ o20(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, j12, j13, j14, j15, j16, j17, j18, j19, j20, j21, j22, j23, j24, j25);
    }

    public static /* synthetic */ o20 c(o20 o20Var, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, int i10, Object obj) {
        long j26;
        long j27;
        long j28;
        long j29;
        long j30;
        long j31;
        long j32;
        long j33;
        long j34;
        o20 o20Var2;
        long j35;
        long j36;
        long j37;
        long j38;
        long j39;
        long j40;
        long j41 = (i10 & 1) != 0 ? o20Var.f25501a : j10;
        long j42 = (i10 & 2) != 0 ? o20Var.f25502b : j11;
        long j43 = (i10 & 4) != 0 ? o20Var.f25503c : j12;
        long j44 = (i10 & 8) != 0 ? o20Var.f25504d : j13;
        long j45 = (i10 & 16) != 0 ? o20Var.f25505e : j14;
        long j46 = (i10 & 32) != 0 ? o20Var.f25506f : j15;
        long j47 = (i10 & 64) != 0 ? o20Var.f25507g : j16;
        long j48 = j41;
        long j49 = (i10 & 128) != 0 ? o20Var.f25508h : j17;
        long j50 = (i10 & 256) != 0 ? o20Var.f25509i : j18;
        long j51 = (i10 & 512) != 0 ? o20Var.f25510j : j19;
        long j52 = (i10 & 1024) != 0 ? o20Var.f25511k : j20;
        long j53 = (i10 & 2048) != 0 ? o20Var.f25512l : j21;
        long j54 = (i10 & 4096) != 0 ? o20Var.f25513m : j22;
        long j55 = (i10 & 8192) != 0 ? o20Var.f25514n : j23;
        long j56 = (i10 & 16384) != 0 ? o20Var.f25515o : j24;
        if ((i10 & 32768) != 0) {
            j27 = j56;
            j26 = o20Var.f25516p;
            j29 = j50;
            j30 = j51;
            j31 = j52;
            j32 = j53;
            j33 = j54;
            j34 = j55;
            j35 = j42;
            j36 = j43;
            j37 = j44;
            j38 = j45;
            j39 = j46;
            j40 = j47;
            j28 = j49;
            o20Var2 = o20Var;
        } else {
            j26 = j25;
            j27 = j56;
            j28 = j49;
            j29 = j50;
            j30 = j51;
            j31 = j52;
            j32 = j53;
            j33 = j54;
            j34 = j55;
            o20Var2 = o20Var;
            j35 = j42;
            j36 = j43;
            j37 = j44;
            j38 = j45;
            j39 = j46;
            j40 = j47;
        }
        return o20Var2.b(j48, j35, j36, j37, j38, j39, j40, j28, j29, j30, j31, j32, j33, j34, j27, j26);
    }

    @androidx.compose.runtime.a9
    public final long a(boolean z10, boolean z11) {
        return z10 ? z11 ? this.f25503c : this.f25507g : z11 ? this.f25511k : this.f25515o;
    }

    @qd.l
    public final o20 b(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25) {
        return new o20(j10 != 16 ? j10 : this.f25501a, j11 != 16 ? j11 : this.f25502b, j12 != 16 ? j12 : this.f25503c, j13 != 16 ? j13 : this.f25504d, j14 != 16 ? j14 : this.f25505e, j15 != 16 ? j15 : this.f25506f, j16 != 16 ? j16 : this.f25507g, j17 != 16 ? j17 : this.f25508h, j18 != 16 ? j18 : this.f25509i, j19 != 16 ? j19 : this.f25510j, j20 != 16 ? j20 : this.f25511k, j21 != 16 ? j21 : this.f25512l, j22 != 16 ? j22 : this.f25513m, j23 != 16 ? j23 : this.f25514n, j24 != 16 ? j24 : this.f25515o, j25 != 16 ? j25 : this.f25516p);
    }

    public final long d() {
        return this.f25503c;
    }

    public final long e() {
        return this.f25504d;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof o20)) {
            return false;
        }
        o20 o20Var = (o20) obj;
        return androidx.compose.ui.graphics.h2.y(this.f25501a, o20Var.f25501a) && ULong.o(this.f25502b, o20Var.f25502b) && ULong.o(this.f25503c, o20Var.f25503c) && ULong.o(this.f25504d, o20Var.f25504d) && ULong.o(this.f25505e, o20Var.f25505e) && ULong.o(this.f25506f, o20Var.f25506f) && ULong.o(this.f25507g, o20Var.f25507g) && ULong.o(this.f25508h, o20Var.f25508h) && ULong.o(this.f25509i, o20Var.f25509i) && ULong.o(this.f25510j, o20Var.f25510j) && ULong.o(this.f25511k, o20Var.f25511k) && ULong.o(this.f25512l, o20Var.f25512l) && ULong.o(this.f25513m, o20Var.f25513m) && ULong.o(this.f25514n, o20Var.f25514n) && ULong.o(this.f25515o, o20Var.f25515o) && ULong.o(this.f25516p, o20Var.f25516p);
    }

    public final long f() {
        return this.f25501a;
    }

    public final long g() {
        return this.f25502b;
    }

    public final long h() {
        return this.f25511k;
    }

    public int hashCode() {
        return ULong.u(this.f25516p) + androidx.compose.animation.d1.a(this.f25515o, androidx.compose.animation.d1.a(this.f25514n, androidx.compose.animation.d1.a(this.f25513m, androidx.compose.animation.d1.a(this.f25512l, androidx.compose.animation.d1.a(this.f25511k, androidx.compose.animation.d1.a(this.f25510j, androidx.compose.animation.d1.a(this.f25509i, androidx.compose.animation.d1.a(this.f25508h, androidx.compose.animation.d1.a(this.f25507g, androidx.compose.animation.d1.a(this.f25506f, androidx.compose.animation.d1.a(this.f25505e, androidx.compose.animation.d1.a(this.f25504d, androidx.compose.animation.d1.a(this.f25503c, androidx.compose.animation.d1.a(this.f25502b, androidx.compose.ui.graphics.h2.K(this.f25501a) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final long i() {
        return this.f25512l;
    }

    public final long j() {
        return this.f25509i;
    }

    public final long k() {
        return this.f25510j;
    }

    public final long l() {
        return this.f25515o;
    }

    public final long m() {
        return this.f25516p;
    }

    public final long n() {
        return this.f25513m;
    }

    public final long o() {
        return this.f25514n;
    }

    public final long p() {
        return this.f25507g;
    }

    public final long q() {
        return this.f25508h;
    }

    public final long r() {
        return this.f25505e;
    }

    public final long s() {
        return this.f25506f;
    }

    @androidx.compose.runtime.a9
    public final long t(boolean z10, boolean z11) {
        return z10 ? z11 ? this.f25504d : this.f25508h : z11 ? this.f25512l : this.f25516p;
    }

    @androidx.compose.runtime.a9
    public final long u(boolean z10, boolean z11) {
        return z10 ? z11 ? this.f25501a : this.f25505e : z11 ? this.f25509i : this.f25513m;
    }

    @androidx.compose.runtime.a9
    public final long v(boolean z10, boolean z11) {
        return z10 ? z11 ? this.f25502b : this.f25506f : z11 ? this.f25510j : this.f25514n;
    }

    private o20(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25) {
        this.f25501a = j10;
        this.f25502b = j11;
        this.f25503c = j12;
        this.f25504d = j13;
        this.f25505e = j14;
        this.f25506f = j15;
        this.f25507g = j16;
        this.f25508h = j17;
        this.f25509i = j18;
        this.f25510j = j19;
        this.f25511k = j20;
        this.f25512l = j21;
        this.f25513m = j22;
        this.f25514n = j23;
        this.f25515o = j24;
        this.f25516p = j25;
    }
}