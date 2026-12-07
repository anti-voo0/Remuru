package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.ULong;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TimePicker.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0014\b\u0007\u0018\u00002\u00020\u0001Bw\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0099\u0001\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u00022\b\b\u0002\u0010\r\u001a\u00020\u00022\b\b\u0002\u0010\u000e\u001a\u00020\u00022\b\b\u0002\u0010\u000f\u001a\u00020\u00022\b\b\u0002\u0010\u0010\u001a\u00020\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0015H\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0015H\u0001¢\u0006\u0004\b\u0019\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0015H\u0001¢\u0006\u0004\b\u001a\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0015H\u0001¢\u0006\u0004\b\u001b\u0010\u0018J\u0017\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0015H\u0001¢\u0006\u0004\b\u001c\u0010\u0018J\u001a\u0010\u001e\u001a\u00020\u00152\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010#\u001a\u0004\b&\u0010%R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010#\u001a\u0004\b(\u0010%R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010#\u001a\u0004\b)\u0010%R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b*\u0010#\u001a\u0004\b*\u0010%R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b+\u0010#\u001a\u0004\b+\u0010%R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b(\u0010#\u001a\u0004\b,\u0010%R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b)\u0010#\u001a\u0004\b-\u0010%R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b,\u0010#\u001a\u0004\b.\u0010%R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b.\u0010#\u001a\u0004\b/\u0010%R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b-\u0010#\u001a\u0004\b0\u0010%R\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b/\u0010#\u001a\u0004\b1\u0010%R\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010#\u001a\u0004\b2\u0010%R\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b0\u0010#\u001a\u0004\b3\u0010%¨\u00064"}, d2 = {"Landroidx/compose/material3/v50;", "", "Landroidx/compose/ui/graphics/h2;", "clockDialColor", "selectorColor", "containerColor", "periodSelectorBorderColor", "clockDialSelectedContentColor", "clockDialUnselectedContentColor", "periodSelectorSelectedContainerColor", "periodSelectorUnselectedContainerColor", "periodSelectorSelectedContentColor", "periodSelectorUnselectedContentColor", "timeSelectorSelectedContainerColor", "timeSelectorUnselectedContainerColor", "timeSelectorSelectedContentColor", "timeSelectorUnselectedContentColor", "<init>", "(JJJJJJJJJJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "b", "(JJJJJJJJJJJJJJ)Landroidx/compose/material3/v50;", "", "selected", "r", "(Z)J", "s", "t", "u", "a", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "J", "d", "()J", "m", "c", "g", "h", "e", "f", "i", "k", "j", "l", "n", "p", "o", "q", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@af
@SourceDebugExtension({"SMAP\nTimePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerColors\n+ 2 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n*L\n1#1,2144:1\n646#2:2145\n635#2:2146\n646#2:2147\n635#2:2148\n646#2:2149\n635#2:2150\n646#2:2151\n635#2:2152\n646#2:2153\n635#2:2154\n646#2:2155\n635#2:2156\n646#2:2157\n635#2:2158\n646#2:2159\n635#2:2160\n646#2:2161\n635#2:2162\n646#2:2163\n635#2:2164\n646#2:2165\n635#2:2166\n646#2:2167\n635#2:2168\n646#2:2169\n635#2:2170\n646#2:2171\n635#2:2172\n*S KotlinDebug\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerColors\n*L\n454#1:2145\n454#1:2146\n455#1:2147\n455#1:2148\n456#1:2149\n456#1:2150\n457#1:2151\n457#1:2152\n458#1:2153\n458#1:2154\n459#1:2155\n459#1:2156\n460#1:2157\n460#1:2158\n463#1:2159\n463#1:2160\n466#1:2161\n466#1:2162\n469#1:2163\n469#1:2164\n472#1:2165\n472#1:2166\n475#1:2167\n475#1:2168\n478#1:2169\n478#1:2170\n479#1:2171\n479#1:2172\n*E\n"})
public final class v50 {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f28126o = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f28127a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f28128b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f28129c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f28130d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f28131e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f28132f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f28133g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final long f28134h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final long f28135i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final long f28136j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final long f28137k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final long f28138l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final long f28139m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final long f28140n;

    public /* synthetic */ v50(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, j12, j13, j14, j15, j16, j17, j18, j19, j20, j21, j22, j23);
    }

    public static /* synthetic */ v50 c(v50 v50Var, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, int i10, Object obj) {
        long j24;
        long j25;
        long j26 = (i10 & 1) != 0 ? v50Var.f28129c : j10;
        long j27 = (i10 & 2) != 0 ? v50Var.f28128b : j11;
        long j28 = (i10 & 4) != 0 ? v50Var.f28129c : j12;
        long j29 = (i10 & 8) != 0 ? v50Var.f28130d : j13;
        long j30 = (i10 & 16) != 0 ? v50Var.f28131e : j14;
        long j31 = (i10 & 32) != 0 ? v50Var.f28132f : j15;
        long j32 = (i10 & 64) != 0 ? v50Var.f28133g : j16;
        long j33 = j26;
        long j34 = (i10 & 128) != 0 ? v50Var.f28134h : j17;
        long j35 = (i10 & 256) != 0 ? v50Var.f28135i : j18;
        long j36 = (i10 & 512) != 0 ? v50Var.f28136j : j19;
        long j37 = (i10 & 1024) != 0 ? v50Var.f28137k : j20;
        long j38 = (i10 & 2048) != 0 ? v50Var.f28138l : j21;
        long j39 = (i10 & 4096) != 0 ? v50Var.f28139m : j22;
        if ((i10 & 8192) != 0) {
            j25 = j39;
            j24 = v50Var.f28140n;
        } else {
            j24 = j23;
            j25 = j39;
        }
        return v50Var.b(j33, j27, j28, j29, j30, j31, j32, j34, j35, j36, j37, j38, j25, j24);
    }

    @androidx.compose.runtime.a9
    public final long a(boolean z10) {
        return z10 ? this.f28131e : this.f28132f;
    }

    @qd.l
    public final v50 b(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23) {
        return new v50(j10 != 16 ? j10 : this.f28127a, j11 != 16 ? j11 : this.f28128b, j12 != 16 ? j12 : this.f28129c, j13 != 16 ? j13 : this.f28130d, j14 != 16 ? j14 : this.f28131e, j15 != 16 ? j15 : this.f28132f, j16 != 16 ? j16 : this.f28133g, j17 != 16 ? j17 : this.f28134h, j18 != 16 ? j18 : this.f28135i, j19 != 16 ? j19 : this.f28136j, j20 != 16 ? j20 : this.f28137k, j21 != 16 ? j21 : this.f28138l, j22 != 16 ? j22 : this.f28139m, j23 != 16 ? j23 : this.f28140n);
    }

    public final long d() {
        return this.f28127a;
    }

    public final long e() {
        return this.f28131e;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || v50.class != obj.getClass()) {
            return false;
        }
        v50 v50Var = (v50) obj;
        return androidx.compose.ui.graphics.h2.y(this.f28127a, v50Var.f28127a) && ULong.o(this.f28128b, v50Var.f28128b) && ULong.o(this.f28129c, v50Var.f28129c) && ULong.o(this.f28130d, v50Var.f28130d) && ULong.o(this.f28133g, v50Var.f28133g) && ULong.o(this.f28134h, v50Var.f28134h) && ULong.o(this.f28135i, v50Var.f28135i) && ULong.o(this.f28136j, v50Var.f28136j) && ULong.o(this.f28137k, v50Var.f28137k) && ULong.o(this.f28138l, v50Var.f28138l) && ULong.o(this.f28139m, v50Var.f28139m) && ULong.o(this.f28140n, v50Var.f28140n);
    }

    public final long f() {
        return this.f28132f;
    }

    public final long g() {
        return this.f28129c;
    }

    public final long h() {
        return this.f28130d;
    }

    public int hashCode() {
        return ULong.u(this.f28140n) + androidx.compose.animation.d1.a(this.f28139m, androidx.compose.animation.d1.a(this.f28138l, androidx.compose.animation.d1.a(this.f28137k, androidx.compose.animation.d1.a(this.f28136j, androidx.compose.animation.d1.a(this.f28135i, androidx.compose.animation.d1.a(this.f28134h, androidx.compose.animation.d1.a(this.f28133g, androidx.compose.animation.d1.a(this.f28130d, androidx.compose.animation.d1.a(this.f28129c, androidx.compose.animation.d1.a(this.f28128b, androidx.compose.ui.graphics.h2.K(this.f28127a) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final long i() {
        return this.f28133g;
    }

    public final long j() {
        return this.f28135i;
    }

    public final long k() {
        return this.f28134h;
    }

    public final long l() {
        return this.f28136j;
    }

    public final long m() {
        return this.f28128b;
    }

    public final long n() {
        return this.f28137k;
    }

    public final long o() {
        return this.f28139m;
    }

    public final long p() {
        return this.f28138l;
    }

    public final long q() {
        return this.f28140n;
    }

    @androidx.compose.runtime.a9
    public final long r(boolean z10) {
        return z10 ? this.f28133g : this.f28134h;
    }

    @androidx.compose.runtime.a9
    public final long s(boolean z10) {
        return z10 ? this.f28135i : this.f28136j;
    }

    @androidx.compose.runtime.a9
    public final long t(boolean z10) {
        return z10 ? this.f28137k : this.f28138l;
    }

    @androidx.compose.runtime.a9
    public final long u(boolean z10) {
        return z10 ? this.f28139m : this.f28140n;
    }

    private v50(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23) {
        this.f28127a = j10;
        this.f28128b = j11;
        this.f28129c = j12;
        this.f28130d = j13;
        this.f28131e = j14;
        this.f28132f = j15;
        this.f28133g = j16;
        this.f28134h = j17;
        this.f28135i = j18;
        this.f28136j = j19;
        this.f28137k = j20;
        this.f28138l = j21;
        this.f28139m = j22;
        this.f28140n = j23;
    }
}