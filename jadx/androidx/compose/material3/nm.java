package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.ULong;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: NavigationBar.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJS\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0013\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u000e2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001e\u0010\u001cR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b \u0010\u001cR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u001a\u001a\u0004\b\"\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u001a\u001a\u0004\b$\u0010\u001cR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001a\u001a\u0004\b\u001f\u0010\u001cR\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001a\u001a\u0004\b!\u0010\u001cR\u0014\u0010%\u001a\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b#\u0010\u001c¨\u0006&"}, d2 = {"Landroidx/compose/material3/nm;", "", "Landroidx/compose/ui/graphics/h2;", "selectedIconColor", "selectedTextColor", "selectedIndicatorColor", "unselectedIconColor", "unselectedTextColor", "disabledIconColor", "disabledTextColor", "<init>", "(JJJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "a", "(JJJJJJJ)Landroidx/compose/material3/nm;", "", "selected", "enabled", "k", "(ZZ)J", "l", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "J", "f", "()J", "b", "h", "c", "g", "d", "i", "e", "j", "indicatorColor", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNavigationBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavigationBar.kt\nandroidx/compose/material3/NavigationBarItemColors\n+ 2 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n*L\n1#1,815:1\n646#2:816\n635#2:817\n646#2:818\n635#2:819\n646#2:820\n635#2:821\n646#2:822\n635#2:823\n646#2:824\n635#2:825\n646#2:826\n635#2:827\n646#2:828\n635#2:829\n*S KotlinDebug\n*F\n+ 1 NavigationBar.kt\nandroidx/compose/material3/NavigationBarItemColors\n*L\n461#1:816\n461#1:817\n462#1:818\n462#1:819\n463#1:820\n463#1:821\n464#1:822\n464#1:823\n465#1:824\n465#1:825\n466#1:826\n466#1:827\n467#1:828\n467#1:829\n*E\n"})
public final class nm {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f25202h = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f25203a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f25204b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f25205c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f25206d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f25207e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f25208f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f25209g;

    public /* synthetic */ nm(long j10, long j11, long j12, long j13, long j14, long j15, long j16, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, j12, j13, j14, j15, j16);
    }

    @qd.l
    public final nm a(long j10, long j11, long j12, long j13, long j14, long j15, long j16) {
        return new nm(j10 != 16 ? j10 : this.f25203a, j11 != 16 ? j11 : this.f25204b, j12 != 16 ? j12 : this.f25205c, j13 != 16 ? j13 : this.f25206d, j14 != 16 ? j14 : this.f25207e, j15 != 16 ? j15 : this.f25208f, j16 != 16 ? j16 : this.f25209g);
    }

    public final long c() {
        return this.f25208f;
    }

    public final long d() {
        return this.f25209g;
    }

    public final long e() {
        return this.f25205c;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof nm)) {
            return false;
        }
        nm nmVar = (nm) obj;
        return androidx.compose.ui.graphics.h2.y(this.f25203a, nmVar.f25203a) && ULong.o(this.f25206d, nmVar.f25206d) && ULong.o(this.f25204b, nmVar.f25204b) && ULong.o(this.f25207e, nmVar.f25207e) && ULong.o(this.f25205c, nmVar.f25205c) && ULong.o(this.f25208f, nmVar.f25208f) && ULong.o(this.f25209g, nmVar.f25209g);
    }

    public final long f() {
        return this.f25203a;
    }

    public final long g() {
        return this.f25205c;
    }

    public final long h() {
        return this.f25204b;
    }

    public int hashCode() {
        return ULong.u(this.f25209g) + androidx.compose.animation.d1.a(this.f25208f, androidx.compose.animation.d1.a(this.f25205c, androidx.compose.animation.d1.a(this.f25207e, androidx.compose.animation.d1.a(this.f25204b, androidx.compose.animation.d1.a(this.f25206d, androidx.compose.ui.graphics.h2.K(this.f25203a) * 31, 31), 31), 31), 31), 31);
    }

    public final long i() {
        return this.f25206d;
    }

    public final long j() {
        return this.f25207e;
    }

    @androidx.compose.runtime.a9
    public final long k(boolean z10, boolean z11) {
        return !z11 ? this.f25208f : z10 ? this.f25203a : this.f25206d;
    }

    @androidx.compose.runtime.a9
    public final long l(boolean z10, boolean z11) {
        return !z11 ? this.f25209g : z10 ? this.f25204b : this.f25207e;
    }

    private nm(long j10, long j11, long j12, long j13, long j14, long j15, long j16) {
        this.f25203a = j10;
        this.f25204b = j11;
        this.f25205c = j12;
        this.f25206d = j13;
        this.f25207e = j14;
        this.f25208f = j15;
        this.f25209g = j16;
    }
}