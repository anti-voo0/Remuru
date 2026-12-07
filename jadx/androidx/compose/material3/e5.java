package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.ULong;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Chip.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ]\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0013\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0014\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0015\u0010\u0012J\u001a\u0010\u0017\u001a\u00020\u000f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u001c\u001a\u0004\b\u001f\u0010\u001eR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001c\u001a\u0004\b!\u0010\u001eR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001c\u001a\u0004\b\"\u0010\u001eR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u001c\u001a\u0004\b#\u0010\u001eR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\u001c\u001a\u0004\b$\u0010\u001eR\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\u001c\u001a\u0004\b%\u0010\u001eR\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010\u001c\u001a\u0004\b&\u0010\u001e¨\u0006'"}, d2 = {"Landroidx/compose/material3/e5;", "", "Landroidx/compose/ui/graphics/h2;", "containerColor", "labelColor", "leadingIconContentColor", "trailingIconContentColor", "disabledContainerColor", "disabledLabelColor", "disabledLeadingIconContentColor", "disabledTrailingIconContentColor", "<init>", "(JJJJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "b", "(JJJJJJJJ)Landroidx/compose/material3/e5;", "", "enabled", "a", "(Z)J", "l", "m", "n", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "J", "d", "()J", "i", "c", "j", "k", "e", "f", "g", "h", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nChip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Chip.kt\nandroidx/compose/material3/ChipColors\n+ 2 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n*L\n1#1,2969:1\n646#2:2970\n635#2:2971\n646#2:2972\n635#2:2973\n646#2:2974\n635#2:2975\n646#2:2976\n635#2:2977\n646#2:2978\n635#2:2979\n646#2:2980\n635#2:2981\n646#2:2982\n635#2:2983\n646#2:2984\n635#2:2985\n*S KotlinDebug\n*F\n+ 1 Chip.kt\nandroidx/compose/material3/ChipColors\n*L\n2643#1:2970\n2643#1:2971\n2644#1:2972\n2644#1:2973\n2645#1:2974\n2645#1:2975\n2646#1:2976\n2646#1:2977\n2647#1:2978\n2647#1:2979\n2648#1:2980\n2648#1:2981\n2649#1:2982\n2649#1:2983\n2650#1:2984\n2650#1:2985\n*E\n"})
public final class e5 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f21578i = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f21579a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f21580b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f21581c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f21582d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f21583e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f21584f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f21585g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final long f21586h;

    public /* synthetic */ e5(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, j12, j13, j14, j15, j16, j17);
    }

    public static /* synthetic */ e5 c(e5 e5Var, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, int i10, Object obj) {
        long j18;
        long j19;
        long j20 = (i10 & 1) != 0 ? e5Var.f21579a : j10;
        long j21 = (i10 & 2) != 0 ? e5Var.f21580b : j11;
        long j22 = (i10 & 4) != 0 ? e5Var.f21581c : j12;
        long j23 = (i10 & 8) != 0 ? e5Var.f21582d : j13;
        long j24 = (i10 & 16) != 0 ? e5Var.f21583e : j14;
        long j25 = (i10 & 32) != 0 ? e5Var.f21584f : j15;
        long j26 = (i10 & 64) != 0 ? e5Var.f21585g : j16;
        if ((i10 & 128) != 0) {
            j18 = e5Var.f21586h;
            j19 = j20;
        } else {
            j18 = j17;
            j19 = j20;
        }
        return e5Var.b(j19, j21, j22, j23, j24, j25, j26, j18);
    }

    @androidx.compose.runtime.a9
    public final long a(boolean z10) {
        return z10 ? this.f21579a : this.f21583e;
    }

    @qd.l
    public final e5 b(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17) {
        return new e5(j10 != 16 ? j10 : this.f21579a, j11 != 16 ? j11 : this.f21580b, j12 != 16 ? j12 : this.f21581c, j13 != 16 ? j13 : this.f21582d, j14 != 16 ? j14 : this.f21583e, j15 != 16 ? j15 : this.f21584f, j16 != 16 ? j16 : this.f21585g, j17 != 16 ? j17 : this.f21586h);
    }

    public final long d() {
        return this.f21579a;
    }

    public final long e() {
        return this.f21583e;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof e5)) {
            return false;
        }
        e5 e5Var = (e5) obj;
        return androidx.compose.ui.graphics.h2.y(this.f21579a, e5Var.f21579a) && ULong.o(this.f21580b, e5Var.f21580b) && ULong.o(this.f21581c, e5Var.f21581c) && ULong.o(this.f21582d, e5Var.f21582d) && ULong.o(this.f21583e, e5Var.f21583e) && ULong.o(this.f21584f, e5Var.f21584f) && ULong.o(this.f21585g, e5Var.f21585g) && ULong.o(this.f21586h, e5Var.f21586h);
    }

    public final long f() {
        return this.f21584f;
    }

    public final long g() {
        return this.f21585g;
    }

    public final long h() {
        return this.f21586h;
    }

    public int hashCode() {
        return ULong.u(this.f21586h) + androidx.compose.animation.d1.a(this.f21585g, androidx.compose.animation.d1.a(this.f21584f, androidx.compose.animation.d1.a(this.f21583e, androidx.compose.animation.d1.a(this.f21582d, androidx.compose.animation.d1.a(this.f21581c, androidx.compose.animation.d1.a(this.f21580b, androidx.compose.ui.graphics.h2.K(this.f21579a) * 31, 31), 31), 31), 31), 31), 31);
    }

    public final long i() {
        return this.f21580b;
    }

    public final long j() {
        return this.f21581c;
    }

    public final long k() {
        return this.f21582d;
    }

    @androidx.compose.runtime.a9
    public final long l(boolean z10) {
        return z10 ? this.f21580b : this.f21584f;
    }

    @androidx.compose.runtime.a9
    public final long m(boolean z10) {
        return z10 ? this.f21581c : this.f21585g;
    }

    @androidx.compose.runtime.a9
    public final long n(boolean z10) {
        return z10 ? this.f21582d : this.f21586h;
    }

    private e5(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17) {
        this.f21579a = j10;
        this.f21580b = j11;
        this.f21581c = j12;
        this.f21582d = j13;
        this.f21583e = j14;
        this.f21584f = j15;
        this.f21585g = j16;
        this.f21586h = j17;
    }
}