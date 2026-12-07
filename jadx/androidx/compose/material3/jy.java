package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.ULong;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Slider.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000eJq\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0018\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00112\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001f\u001a\u0004\b#\u0010!R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\u001f\u001a\u0004\b$\u0010!R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u001f\u001a\u0004\b%\u0010!R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010\u001f\u001a\u0004\b'\u0010!R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b(\u0010\u001f\u001a\u0004\b)\u0010!R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b*\u0010\u001f\u001a\u0004\b(\u0010!R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b+\u0010\u001f\u001a\u0004\b&\u0010!R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b)\u0010\u001f\u001a\u0004\b+\u0010!R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010\u001f\u001a\u0004\b*\u0010!¨\u0006,"}, d2 = {"Landroidx/compose/material3/jy;", "", "Landroidx/compose/ui/graphics/h2;", "thumbColor", "activeTrackColor", "activeTickColor", "inactiveTrackColor", "inactiveTickColor", "disabledThumbColor", "disabledActiveTrackColor", "disabledActiveTickColor", "disabledInactiveTrackColor", "disabledInactiveTickColor", "<init>", "(JJJJJJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "a", "(JJJJJJJJJJ)Landroidx/compose/material3/jy;", "", "enabled", "m", "(Z)J", "active", "o", "(ZZ)J", "n", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "J", "l", "()J", "b", "d", "c", "k", "e", "j", "f", "i", "g", "h", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSlider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Slider.kt\nandroidx/compose/material3/SliderColors\n+ 2 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n*L\n1#1,3223:1\n646#2:3224\n635#2:3225\n646#2:3226\n635#2:3227\n646#2:3228\n635#2:3229\n646#2:3230\n635#2:3231\n646#2:3232\n635#2:3233\n646#2:3234\n635#2:3235\n646#2:3236\n635#2:3237\n646#2:3238\n635#2:3239\n646#2:3240\n635#2:3241\n646#2:3242\n635#2:3243\n*S KotlinDebug\n*F\n+ 1 Slider.kt\nandroidx/compose/material3/SliderColors\n*L\n2586#1:3224\n2586#1:3225\n2587#1:3226\n2587#1:3227\n2588#1:3228\n2588#1:3229\n2589#1:3230\n2589#1:3231\n2590#1:3232\n2590#1:3233\n2591#1:3234\n2591#1:3235\n2592#1:3236\n2592#1:3237\n2593#1:3238\n2593#1:3239\n2594#1:3240\n2594#1:3241\n2595#1:3242\n2595#1:3243\n*E\n"})
public final class jy {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f23998k = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f23999a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f24000b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f24001c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f24002d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f24003e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f24004f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f24005g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final long f24006h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final long f24007i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final long f24008j;

    public /* synthetic */ jy(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, j12, j13, j14, j15, j16, j17, j18, j19);
    }

    public static /* synthetic */ jy b(jy jyVar, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, int i10, Object obj) {
        long j20;
        long j21;
        long j22 = (i10 & 1) != 0 ? jyVar.f23999a : j10;
        long j23 = (i10 & 2) != 0 ? jyVar.f24000b : j11;
        long j24 = (i10 & 4) != 0 ? jyVar.f24001c : j12;
        long j25 = (i10 & 8) != 0 ? jyVar.f24002d : j13;
        long j26 = (i10 & 16) != 0 ? jyVar.f24003e : j14;
        long j27 = (i10 & 32) != 0 ? jyVar.f24004f : j15;
        long j28 = (i10 & 64) != 0 ? jyVar.f24005g : j16;
        long j29 = j22;
        long j30 = (i10 & 128) != 0 ? jyVar.f24006h : j17;
        long j31 = (i10 & 256) != 0 ? jyVar.f24007i : j18;
        if ((i10 & 512) != 0) {
            j21 = j31;
            j20 = jyVar.f24008j;
        } else {
            j20 = j19;
            j21 = j31;
        }
        return jyVar.a(j29, j23, j24, j25, j26, j27, j28, j30, j21, j20);
    }

    @qd.l
    public final jy a(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19) {
        return new jy(j10 != 16 ? j10 : this.f23999a, j11 != 16 ? j11 : this.f24000b, j12 != 16 ? j12 : this.f24001c, j13 != 16 ? j13 : this.f24002d, j14 != 16 ? j14 : this.f24003e, j15 != 16 ? j15 : this.f24004f, j16 != 16 ? j16 : this.f24005g, j17 != 16 ? j17 : this.f24006h, j18 != 16 ? j18 : this.f24007i, j19 != 16 ? j19 : this.f24008j);
    }

    public final long c() {
        return this.f24001c;
    }

    public final long d() {
        return this.f24000b;
    }

    public final long e() {
        return this.f24006h;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof jy)) {
            return false;
        }
        jy jyVar = (jy) obj;
        return androidx.compose.ui.graphics.h2.y(this.f23999a, jyVar.f23999a) && ULong.o(this.f24000b, jyVar.f24000b) && ULong.o(this.f24001c, jyVar.f24001c) && ULong.o(this.f24002d, jyVar.f24002d) && ULong.o(this.f24003e, jyVar.f24003e) && ULong.o(this.f24004f, jyVar.f24004f) && ULong.o(this.f24005g, jyVar.f24005g) && ULong.o(this.f24006h, jyVar.f24006h) && ULong.o(this.f24007i, jyVar.f24007i) && ULong.o(this.f24008j, jyVar.f24008j);
    }

    public final long f() {
        return this.f24005g;
    }

    public final long g() {
        return this.f24008j;
    }

    public final long h() {
        return this.f24007i;
    }

    public int hashCode() {
        return ULong.u(this.f24008j) + androidx.compose.animation.d1.a(this.f24007i, androidx.compose.animation.d1.a(this.f24006h, androidx.compose.animation.d1.a(this.f24005g, androidx.compose.animation.d1.a(this.f24004f, androidx.compose.animation.d1.a(this.f24003e, androidx.compose.animation.d1.a(this.f24002d, androidx.compose.animation.d1.a(this.f24001c, androidx.compose.animation.d1.a(this.f24000b, androidx.compose.ui.graphics.h2.K(this.f23999a) * 31, 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final long i() {
        return this.f24004f;
    }

    public final long j() {
        return this.f24003e;
    }

    public final long k() {
        return this.f24002d;
    }

    public final long l() {
        return this.f23999a;
    }

    @androidx.compose.runtime.a9
    public final long m(boolean z10) {
        return z10 ? this.f23999a : this.f24004f;
    }

    @androidx.compose.runtime.a9
    public final long n(boolean z10, boolean z11) {
        return z10 ? z11 ? this.f24001c : this.f24003e : z11 ? this.f24006h : this.f24008j;
    }

    @androidx.compose.runtime.a9
    public final long o(boolean z10, boolean z11) {
        return z10 ? z11 ? this.f24000b : this.f24002d : z11 ? this.f24005g : this.f24007i;
    }

    private jy(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19) {
        this.f23999a = j10;
        this.f24000b = j11;
        this.f24001c = j12;
        this.f24002d = j13;
        this.f24003e = j14;
        this.f24004f = j15;
        this.f24005g = j16;
        this.f24006h = j17;
        this.f24007i = j18;
        this.f24008j = j19;
    }
}