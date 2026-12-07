package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.ULong;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SegmentedButton.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001Bg\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0085\u0001\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u00022\b\b\u0002\u0010\r\u001a\u00020\u00022\b\b\u0002\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0019\u0010\u0017J\u001f\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u001a\u0010\u0017J\u001a\u0010\u001c\u001a\u00020\u00132\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010!\u001a\u0004\b$\u0010#R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010!\u001a\u0004\b%\u0010#R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010!\u001a\u0004\b&\u0010#R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010!\u001a\u0004\b(\u0010#R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010!\u001a\u0004\b)\u0010#R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010!\u001a\u0004\b*\u0010#R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010!\u001a\u0004\b+\u0010#R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b,\u0010!\u001a\u0004\b,\u0010#R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b*\u0010!\u001a\u0004\b-\u0010#R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b+\u0010!\u001a\u0004\b.\u0010#R\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b/\u0010!\u001a\u0004\b/\u0010#¨\u00060"}, d2 = {"Landroidx/compose/material3/ew;", "", "Landroidx/compose/ui/graphics/h2;", "activeContainerColor", "activeContentColor", "activeBorderColor", "inactiveContainerColor", "inactiveContentColor", "inactiveBorderColor", "disabledActiveContainerColor", "disabledActiveContentColor", "disabledActiveBorderColor", "disabledInactiveContainerColor", "disabledInactiveContentColor", "disabledInactiveBorderColor", "<init>", "(JJJJJJJJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "d", "(JJJJJJJJJJJJ)Landroidx/compose/material3/ew;", "", "enabled", "active", "a", "(ZZ)J", "checked", "c", "b", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "J", "g", "()J", "h", "f", "p", "e", "q", "o", "j", "k", "i", "m", "n", "l", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSegmentedButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SegmentedButton.kt\nandroidx/compose/material3/SegmentedButtonColors\n+ 2 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n*L\n1#1,848:1\n646#2:849\n635#2:850\n646#2:851\n635#2:852\n646#2:853\n635#2:854\n646#2:855\n635#2:856\n646#2:857\n635#2:858\n646#2:859\n635#2:860\n646#2:861\n635#2:862\n646#2:863\n635#2:864\n646#2:865\n635#2:866\n646#2:867\n635#2:868\n646#2:869\n635#2:870\n646#2:871\n635#2:872\n*S KotlinDebug\n*F\n+ 1 SegmentedButton.kt\nandroidx/compose/material3/SegmentedButtonColors\n*L\n728#1:849\n728#1:850\n729#1:851\n729#1:852\n730#1:853\n730#1:854\n731#1:855\n731#1:856\n732#1:857\n732#1:858\n733#1:859\n733#1:860\n734#1:861\n734#1:862\n735#1:863\n735#1:864\n736#1:865\n736#1:866\n737#1:867\n737#1:868\n738#1:869\n738#1:870\n739#1:871\n739#1:872\n*E\n"})
public final class ew {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f21816m = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f21817a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f21818b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f21819c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f21820d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f21821e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f21822f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f21823g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final long f21824h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final long f21825i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final long f21826j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final long f21827k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final long f21828l;

    public /* synthetic */ ew(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, j12, j13, j14, j15, j16, j17, j18, j19, j20, j21);
    }

    public static /* synthetic */ ew e(ew ewVar, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, int i10, Object obj) {
        long j22;
        long j23;
        long j24 = (i10 & 1) != 0 ? ewVar.f21817a : j10;
        long j25 = (i10 & 2) != 0 ? ewVar.f21818b : j11;
        long j26 = (i10 & 4) != 0 ? ewVar.f21819c : j12;
        long j27 = (i10 & 8) != 0 ? ewVar.f21820d : j13;
        long j28 = (i10 & 16) != 0 ? ewVar.f21821e : j14;
        long j29 = (i10 & 32) != 0 ? ewVar.f21822f : j15;
        long j30 = (i10 & 64) != 0 ? ewVar.f21823g : j16;
        long j31 = j24;
        long j32 = (i10 & 128) != 0 ? ewVar.f21824h : j17;
        long j33 = (i10 & 256) != 0 ? ewVar.f21825i : j18;
        long j34 = (i10 & 512) != 0 ? ewVar.f21826j : j19;
        long j35 = (i10 & 1024) != 0 ? ewVar.f21827k : j20;
        if ((i10 & 2048) != 0) {
            j23 = j35;
            j22 = ewVar.f21828l;
        } else {
            j22 = j21;
            j23 = j35;
        }
        return ewVar.d(j31, j25, j26, j27, j28, j29, j30, j32, j33, j34, j23, j22);
    }

    @androidx.compose.runtime.a9
    public final long a(boolean z10, boolean z11) {
        return (z10 && z11) ? this.f21819c : (!z10 || z11) ? (z10 || !z11) ? this.f21828l : this.f21825i : this.f21822f;
    }

    @androidx.compose.runtime.a9
    public final long b(boolean z10, boolean z11) {
        return (z10 && z11) ? this.f21817a : (!z10 || z11) ? (z10 || !z11) ? this.f21826j : this.f21823g : this.f21820d;
    }

    @androidx.compose.runtime.a9
    public final long c(boolean z10, boolean z11) {
        return (z10 && z11) ? this.f21818b : (!z10 || z11) ? (z10 || !z11) ? this.f21827k : this.f21824h : this.f21821e;
    }

    @qd.l
    public final ew d(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21) {
        return new ew(j10 != 16 ? j10 : this.f21817a, j11 != 16 ? j11 : this.f21818b, j12 != 16 ? j12 : this.f21819c, j13 != 16 ? j13 : this.f21820d, j14 != 16 ? j14 : this.f21821e, j15 != 16 ? j15 : this.f21822f, j16 != 16 ? j16 : this.f21823g, j17 != 16 ? j17 : this.f21824h, j18 != 16 ? j18 : this.f21825i, j19 != 16 ? j19 : this.f21826j, j20 != 16 ? j20 : this.f21827k, j21 != 16 ? j21 : this.f21828l);
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ew.class != obj.getClass()) {
            return false;
        }
        ew ewVar = (ew) obj;
        return androidx.compose.ui.graphics.h2.y(this.f21819c, ewVar.f21819c) && ULong.o(this.f21818b, ewVar.f21818b) && ULong.o(this.f21817a, ewVar.f21817a) && ULong.o(this.f21822f, ewVar.f21822f) && ULong.o(this.f21821e, ewVar.f21821e) && ULong.o(this.f21820d, ewVar.f21820d) && ULong.o(this.f21825i, ewVar.f21825i) && ULong.o(this.f21824h, ewVar.f21824h) && ULong.o(this.f21823g, ewVar.f21823g) && ULong.o(this.f21828l, ewVar.f21828l) && ULong.o(this.f21827k, ewVar.f21827k) && ULong.o(this.f21826j, ewVar.f21826j);
    }

    public final long f() {
        return this.f21819c;
    }

    public final long g() {
        return this.f21817a;
    }

    public final long h() {
        return this.f21818b;
    }

    public int hashCode() {
        return ULong.u(this.f21826j) + androidx.compose.animation.d1.a(this.f21827k, androidx.compose.animation.d1.a(this.f21828l, androidx.compose.animation.d1.a(this.f21823g, androidx.compose.animation.d1.a(this.f21824h, androidx.compose.animation.d1.a(this.f21825i, androidx.compose.animation.d1.a(this.f21820d, androidx.compose.animation.d1.a(this.f21821e, androidx.compose.animation.d1.a(this.f21822f, androidx.compose.animation.d1.a(this.f21817a, androidx.compose.animation.d1.a(this.f21818b, androidx.compose.ui.graphics.h2.K(this.f21819c) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final long i() {
        return this.f21825i;
    }

    public final long j() {
        return this.f21823g;
    }

    public final long k() {
        return this.f21824h;
    }

    public final long l() {
        return this.f21828l;
    }

    public final long m() {
        return this.f21826j;
    }

    public final long n() {
        return this.f21827k;
    }

    public final long o() {
        return this.f21822f;
    }

    public final long p() {
        return this.f21820d;
    }

    public final long q() {
        return this.f21821e;
    }

    private ew(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21) {
        this.f21817a = j10;
        this.f21818b = j11;
        this.f21819c = j12;
        this.f21820d = j13;
        this.f21821e = j14;
        this.f21822f = j15;
        this.f21823g = j16;
        this.f21824h = j17;
        this.f21825i = j18;
        this.f21826j = j19;
        this.f21827k = j20;
        this.f21828l = j21;
    }
}