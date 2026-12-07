package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.ULong;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Chip.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001Bo\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u008f\u0001\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u00022\b\b\u0002\u0010\r\u001a\u00020\u00022\b\b\u0002\u0010\u000e\u001a\u00020\u00022\b\b\u0002\u0010\u000f\u001a\u00020\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0019\u0010\u0018J\u001f\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u001a\u0010\u0018J\u001f\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u001b\u0010\u0018J\u001a\u0010\u001d\u001a\u00020\u00142\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\"R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\"R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\"R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\"R\u0014\u0010\u0007\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\"R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\"R\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010\"R\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\"R\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010\"R\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\"R\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010\"R\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010\"R\u0014\u0010\u000f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010\"¨\u0006+"}, d2 = {"Landroidx/compose/material3/vw;", "", "Landroidx/compose/ui/graphics/h2;", "containerColor", "labelColor", "leadingIconColor", "trailingIconColor", "disabledContainerColor", "disabledLabelColor", "disabledLeadingIconColor", "disabledTrailingIconColor", "selectedContainerColor", "disabledSelectedContainerColor", "selectedLabelColor", "selectedLeadingIconColor", "selectedTrailingIconColor", "<init>", "(JJJJJJJJJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "b", "(JJJJJJJJJJJJJ)Landroidx/compose/material3/vw;", "", "enabled", "selected", "a", "(ZZ)J", "d", "e", "f", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "J", "c", "g", "h", "i", "j", "k", "l", "m", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nChip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Chip.kt\nandroidx/compose/material3/SelectableChipColors\n+ 2 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n*L\n1#1,2969:1\n646#2:2970\n635#2:2971\n646#2:2972\n635#2:2973\n646#2:2974\n635#2:2975\n646#2:2976\n635#2:2977\n646#2:2978\n635#2:2979\n646#2:2980\n635#2:2981\n646#2:2982\n635#2:2983\n646#2:2984\n635#2:2985\n646#2:2986\n635#2:2987\n646#2:2988\n635#2:2989\n646#2:2990\n635#2:2991\n646#2:2992\n635#2:2993\n646#2:2994\n635#2:2995\n*S KotlinDebug\n*F\n+ 1 Chip.kt\nandroidx/compose/material3/SelectableChipColors\n*L\n2783#1:2970\n2783#1:2971\n2784#1:2972\n2784#1:2973\n2785#1:2974\n2785#1:2975\n2786#1:2976\n2786#1:2977\n2787#1:2978\n2787#1:2979\n2788#1:2980\n2788#1:2981\n2789#1:2982\n2789#1:2983\n2790#1:2984\n2790#1:2985\n2791#1:2986\n2791#1:2987\n2792#1:2988\n2792#1:2989\n2793#1:2990\n2793#1:2991\n2794#1:2992\n2794#1:2993\n2795#1:2994\n2795#1:2995\n*E\n"})
public final class vw {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f28283n = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f28284a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f28285b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f28286c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f28287d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f28288e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f28289f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f28290g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final long f28291h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final long f28292i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final long f28293j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final long f28294k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final long f28295l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final long f28296m;

    public /* synthetic */ vw(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, j12, j13, j14, j15, j16, j17, j18, j19, j20, j21, j22);
    }

    public static /* synthetic */ vw c(vw vwVar, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, int i10, Object obj) {
        long j23;
        long j24;
        long j25 = (i10 & 1) != 0 ? vwVar.f28284a : j10;
        long j26 = (i10 & 2) != 0 ? vwVar.f28285b : j11;
        long j27 = (i10 & 4) != 0 ? vwVar.f28286c : j12;
        long j28 = (i10 & 8) != 0 ? vwVar.f28287d : j13;
        long j29 = (i10 & 16) != 0 ? vwVar.f28288e : j14;
        long j30 = (i10 & 32) != 0 ? vwVar.f28289f : j15;
        long j31 = (i10 & 64) != 0 ? vwVar.f28290g : j16;
        long j32 = j25;
        long j33 = (i10 & 128) != 0 ? vwVar.f28291h : j17;
        long j34 = (i10 & 256) != 0 ? vwVar.f28292i : j18;
        long j35 = (i10 & 512) != 0 ? vwVar.f28293j : j19;
        long j36 = (i10 & 1024) != 0 ? vwVar.f28294k : j20;
        long j37 = (i10 & 2048) != 0 ? vwVar.f28295l : j21;
        if ((i10 & 4096) != 0) {
            j24 = j37;
            j23 = vwVar.f28296m;
        } else {
            j23 = j22;
            j24 = j37;
        }
        return vwVar.b(j32, j26, j27, j28, j29, j30, j31, j33, j34, j35, j36, j24, j23);
    }

    @androidx.compose.runtime.a9
    public final long a(boolean z10, boolean z11) {
        return !z10 ? z11 ? this.f28293j : this.f28288e : !z11 ? this.f28284a : this.f28292i;
    }

    @qd.l
    public final vw b(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22) {
        return new vw(j10 != 16 ? j10 : this.f28284a, j11 != 16 ? j11 : this.f28285b, j12 != 16 ? j12 : this.f28286c, j13 != 16 ? j13 : this.f28287d, j14 != 16 ? j14 : this.f28288e, j15 != 16 ? j15 : this.f28289f, j16 != 16 ? j16 : this.f28290g, j17 != 16 ? j17 : this.f28291h, j18 != 16 ? j18 : this.f28292i, j19 != 16 ? j19 : this.f28293j, j20 != 16 ? j20 : this.f28294k, j21 != 16 ? j21 : this.f28295l, j22 != 16 ? j22 : this.f28296m);
    }

    @androidx.compose.runtime.a9
    public final long d(boolean z10, boolean z11) {
        return !z10 ? this.f28289f : !z11 ? this.f28285b : this.f28294k;
    }

    @androidx.compose.runtime.a9
    public final long e(boolean z10, boolean z11) {
        return !z10 ? this.f28290g : !z11 ? this.f28286c : this.f28295l;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof vw)) {
            return false;
        }
        vw vwVar = (vw) obj;
        return androidx.compose.ui.graphics.h2.y(this.f28284a, vwVar.f28284a) && ULong.o(this.f28285b, vwVar.f28285b) && ULong.o(this.f28286c, vwVar.f28286c) && ULong.o(this.f28287d, vwVar.f28287d) && ULong.o(this.f28288e, vwVar.f28288e) && ULong.o(this.f28289f, vwVar.f28289f) && ULong.o(this.f28290g, vwVar.f28290g) && ULong.o(this.f28291h, vwVar.f28291h) && ULong.o(this.f28292i, vwVar.f28292i) && ULong.o(this.f28293j, vwVar.f28293j) && ULong.o(this.f28294k, vwVar.f28294k) && ULong.o(this.f28295l, vwVar.f28295l) && ULong.o(this.f28296m, vwVar.f28296m);
    }

    @androidx.compose.runtime.a9
    public final long f(boolean z10, boolean z11) {
        return !z10 ? this.f28291h : !z11 ? this.f28287d : this.f28296m;
    }

    public int hashCode() {
        return ULong.u(this.f28296m) + androidx.compose.animation.d1.a(this.f28295l, androidx.compose.animation.d1.a(this.f28294k, androidx.compose.animation.d1.a(this.f28293j, androidx.compose.animation.d1.a(this.f28292i, androidx.compose.animation.d1.a(this.f28291h, androidx.compose.animation.d1.a(this.f28290g, androidx.compose.animation.d1.a(this.f28289f, androidx.compose.animation.d1.a(this.f28288e, androidx.compose.animation.d1.a(this.f28287d, androidx.compose.animation.d1.a(this.f28286c, androidx.compose.animation.d1.a(this.f28285b, androidx.compose.ui.graphics.h2.K(this.f28284a) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    private vw(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22) {
        this.f28284a = j10;
        this.f28285b = j11;
        this.f28286c = j12;
        this.f28287d = j13;
        this.f28288e = j14;
        this.f28289f = j15;
        this.f28290g = j16;
        this.f28291h = j17;
        this.f28292i = j18;
        this.f28293j = j19;
        this.f28294k = j20;
        this.f28295l = j21;
        this.f28296m = j22;
    }
}