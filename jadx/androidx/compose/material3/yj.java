package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.ULong;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Menu.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJI\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH\u0001¢\u0006\u0004\b\u0011\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH\u0001¢\u0006\u0004\b\u0012\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\r2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u001d\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u001f\u0010\u001bR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u0019\u001a\u0004\b \u0010\u001bR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u0019\u001a\u0004\b\u001e\u0010\u001bR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0019\u001a\u0004\b!\u0010\u001b¨\u0006\""}, d2 = {"Landroidx/compose/material3/yj;", "", "Landroidx/compose/ui/graphics/h2;", "textColor", "leadingIconColor", "trailingIconColor", "disabledTextColor", "disabledLeadingIconColor", "disabledTrailingIconColor", "<init>", "(JJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "a", "(JJJJJJ)Landroidx/compose/material3/yj;", "", "enabled", "j", "(Z)J", "i", "k", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "J", "g", "()J", "b", "f", "c", "h", "d", "e", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Menu.kt\nandroidx/compose/material3/MenuItemColors\n+ 2 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n*L\n1#1,535:1\n646#2:536\n635#2:537\n646#2:538\n635#2:539\n646#2:540\n635#2:541\n646#2:542\n635#2:543\n646#2:544\n635#2:545\n646#2:546\n635#2:547\n*S KotlinDebug\n*F\n+ 1 Menu.kt\nandroidx/compose/material3/MenuItemColors\n*L\n299#1:536\n299#1:537\n300#1:538\n300#1:539\n301#1:540\n301#1:541\n302#1:542\n302#1:543\n303#1:544\n303#1:545\n304#1:546\n304#1:547\n*E\n"})
public final class yj {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f29195g = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f29196a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f29197b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f29198c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f29199d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f29200e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f29201f;

    public /* synthetic */ yj(long j10, long j11, long j12, long j13, long j14, long j15, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, j12, j13, j14, j15);
    }

    public static /* synthetic */ yj b(yj yjVar, long j10, long j11, long j12, long j13, long j14, long j15, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = yjVar.f29196a;
        }
        return yjVar.a(j10, (i10 & 2) != 0 ? yjVar.f29197b : j11, (i10 & 4) != 0 ? yjVar.f29198c : j12, (i10 & 8) != 0 ? yjVar.f29199d : j13, (i10 & 16) != 0 ? yjVar.f29200e : j14, (i10 & 32) != 0 ? yjVar.f29201f : j15);
    }

    @qd.l
    public final yj a(long j10, long j11, long j12, long j13, long j14, long j15) {
        return new yj(j10 != 16 ? j10 : this.f29196a, j11 != 16 ? j11 : this.f29197b, j12 != 16 ? j12 : this.f29198c, j13 != 16 ? j13 : this.f29199d, j14 != 16 ? j14 : this.f29200e, j15 != 16 ? j15 : this.f29201f);
    }

    public final long c() {
        return this.f29200e;
    }

    public final long d() {
        return this.f29199d;
    }

    public final long e() {
        return this.f29201f;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof yj)) {
            return false;
        }
        yj yjVar = (yj) obj;
        return androidx.compose.ui.graphics.h2.y(this.f29196a, yjVar.f29196a) && ULong.o(this.f29197b, yjVar.f29197b) && ULong.o(this.f29198c, yjVar.f29198c) && ULong.o(this.f29199d, yjVar.f29199d) && ULong.o(this.f29200e, yjVar.f29200e) && ULong.o(this.f29201f, yjVar.f29201f);
    }

    public final long f() {
        return this.f29197b;
    }

    public final long g() {
        return this.f29196a;
    }

    public final long h() {
        return this.f29198c;
    }

    public int hashCode() {
        return ULong.u(this.f29201f) + androidx.compose.animation.d1.a(this.f29200e, androidx.compose.animation.d1.a(this.f29199d, androidx.compose.animation.d1.a(this.f29198c, androidx.compose.animation.d1.a(this.f29197b, androidx.compose.ui.graphics.h2.K(this.f29196a) * 31, 31), 31), 31), 31);
    }

    @androidx.compose.runtime.a9
    public final long i(boolean z10) {
        return z10 ? this.f29197b : this.f29200e;
    }

    @androidx.compose.runtime.a9
    public final long j(boolean z10) {
        return z10 ? this.f29196a : this.f29199d;
    }

    @androidx.compose.runtime.a9
    public final long k(boolean z10) {
        return z10 ? this.f29198c : this.f29201f;
    }

    private yj(long j10, long j11, long j12, long j13, long j14, long j15) {
        this.f29196a = j10;
        this.f29197b = j11;
        this.f29198c = j12;
        this.f29199d = j13;
        this.f29200e = j14;
        this.f29201f = j15;
    }
}