package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.ULong;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: RadioButton.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ5\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ%\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001c\u0010\u0019R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0017\u001a\u0004\b\u001d\u0010\u0019¨\u0006\u001e"}, d2 = {"Landroidx/compose/material3/rs;", "", "Landroidx/compose/ui/graphics/h2;", "selectedColor", "unselectedColor", "disabledSelectedColor", "disabledUnselectedColor", "<init>", "(JJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "a", "(JJJJ)Landroidx/compose/material3/rs;", "", "enabled", "selected", "Landroidx/compose/runtime/d9;", "g", "(ZZLandroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "J", "e", "()J", "b", "f", "c", "d", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRadioButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RadioButton.kt\nandroidx/compose/material3/RadioButtonColors\n+ 2 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n*L\n1#1,267:1\n646#2:268\n635#2:269\n646#2:270\n635#2:271\n646#2:272\n635#2:273\n646#2:274\n635#2:275\n*S KotlinDebug\n*F\n+ 1 RadioButton.kt\nandroidx/compose/material3/RadioButtonColors\n*L\n210#1:268\n210#1:269\n211#1:270\n211#1:271\n212#1:272\n212#1:273\n213#1:274\n213#1:275\n*E\n"})
public final class rs {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f26861e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f26862a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f26863b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f26864c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f26865d;

    public /* synthetic */ rs(long j10, long j11, long j12, long j13, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, j12, j13);
    }

    public static /* synthetic */ rs b(rs rsVar, long j10, long j11, long j12, long j13, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = rsVar.f26862a;
        }
        long j14 = j10;
        if ((i10 & 2) != 0) {
            j11 = rsVar.f26863b;
        }
        long j15 = j11;
        if ((i10 & 4) != 0) {
            j12 = rsVar.f26864c;
        }
        return rsVar.a(j14, j15, j12, (i10 & 8) != 0 ? rsVar.f26865d : j13);
    }

    @qd.l
    public final rs a(long j10, long j11, long j12, long j13) {
        if (j10 == 16) {
            j10 = this.f26862a;
        }
        return new rs(j10, j11 != 16 ? j11 : this.f26863b, j12 != 16 ? j12 : this.f26864c, j13 != 16 ? j13 : this.f26865d);
    }

    public final long c() {
        return this.f26864c;
    }

    public final long d() {
        return this.f26865d;
    }

    public final long e() {
        return this.f26862a;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof rs)) {
            return false;
        }
        rs rsVar = (rs) obj;
        return androidx.compose.ui.graphics.h2.y(this.f26862a, rsVar.f26862a) && ULong.o(this.f26863b, rsVar.f26863b) && ULong.o(this.f26864c, rsVar.f26864c) && ULong.o(this.f26865d, rsVar.f26865d);
    }

    public final long f() {
        return this.f26863b;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> g(boolean z10, boolean z11, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> d9VarW;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1840145292, i10, -1, "androidx.compose.material3.RadioButtonColors.radioColor (RadioButton.kt:223)");
        }
        long j10 = (z10 && z11) ? this.f26862a : (!z10 || z11) ? (z10 || !z11) ? this.f26865d : this.f26864c : this.f26863b;
        if (z10) {
            h0Var.N(1194696477);
            d9VarW = androidx.compose.animation.i2.c(j10, jm.b(c0.h1.DefaultEffects, h0Var, 6), null, null, h0Var, 0, 12);
            h0Var.J();
        } else {
            h0Var.N(1194874138);
            d9VarW = androidx.compose.runtime.t8.w(androidx.compose.ui.graphics.h2.n(j10), h0Var, 0);
            h0Var.J();
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return d9VarW;
    }

    public int hashCode() {
        return ULong.u(this.f26865d) + androidx.compose.animation.d1.a(this.f26864c, androidx.compose.animation.d1.a(this.f26863b, androidx.compose.ui.graphics.h2.K(this.f26862a) * 31, 31), 31);
    }

    private rs(long j10, long j11, long j12, long j13) {
        this.f26862a = j10;
        this.f26863b = j11;
        this.f26864c = j12;
        this.f26865d = j13;
    }
}