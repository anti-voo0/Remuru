package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.ULong;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: IconButton.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ5\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0001¢\u0006\u0004\b\u000f\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0016\u001a\u0004\b\u0019\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0016\u001a\u0004\b\u001a\u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001c\u0010\u0018¨\u0006\u001d"}, d2 = {"Landroidx/compose/material3/jh;", "", "Landroidx/compose/ui/graphics/h2;", "containerColor", "contentColor", "disabledContainerColor", "disabledContentColor", "<init>", "(JJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "c", "(JJJJ)Landroidx/compose/material3/jh;", "", "enabled", "a", "(Z)J", "b", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "J", "e", "()J", "f", "g", "d", "h", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nIconButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IconButton.kt\nandroidx/compose/material3/IconButtonColors\n+ 2 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n*L\n1#1,935:1\n646#2:936\n635#2:937\n646#2:938\n635#2:939\n646#2:940\n635#2:941\n646#2:942\n635#2:943\n*S KotlinDebug\n*F\n+ 1 IconButton.kt\nandroidx/compose/material3/IconButtonColors\n*L\n783#1:936\n783#1:937\n784#1:938\n784#1:939\n785#1:940\n785#1:941\n786#1:942\n786#1:943\n*E\n"})
public final class jh {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f23880e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f23881a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f23882b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f23883c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f23884d;

    public /* synthetic */ jh(long j10, long j11, long j12, long j13, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, j12, j13);
    }

    public static /* synthetic */ jh d(jh jhVar, long j10, long j11, long j12, long j13, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = jhVar.f23881a;
        }
        long j14 = j10;
        if ((i10 & 2) != 0) {
            j11 = jhVar.f23882b;
        }
        long j15 = j11;
        if ((i10 & 4) != 0) {
            j12 = jhVar.f23883c;
        }
        return jhVar.c(j14, j15, j12, (i10 & 8) != 0 ? jhVar.f23884d : j13);
    }

    @androidx.compose.runtime.a9
    public final long a(boolean z10) {
        return z10 ? this.f23881a : this.f23883c;
    }

    @androidx.compose.runtime.a9
    public final long b(boolean z10) {
        return z10 ? this.f23882b : this.f23884d;
    }

    @qd.l
    public final jh c(long j10, long j11, long j12, long j13) {
        if (j10 == 16) {
            j10 = this.f23881a;
        }
        return new jh(j10, j11 != 16 ? j11 : this.f23882b, j12 != 16 ? j12 : this.f23883c, j13 != 16 ? j13 : this.f23884d);
    }

    public final long e() {
        return this.f23881a;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof jh)) {
            return false;
        }
        jh jhVar = (jh) obj;
        return androidx.compose.ui.graphics.h2.y(this.f23881a, jhVar.f23881a) && ULong.o(this.f23882b, jhVar.f23882b) && ULong.o(this.f23883c, jhVar.f23883c) && ULong.o(this.f23884d, jhVar.f23884d);
    }

    public final long f() {
        return this.f23882b;
    }

    public final long g() {
        return this.f23883c;
    }

    public final long h() {
        return this.f23884d;
    }

    public int hashCode() {
        return ULong.u(this.f23884d) + androidx.compose.animation.d1.a(this.f23883c, androidx.compose.animation.d1.a(this.f23882b, androidx.compose.ui.graphics.h2.K(this.f23881a) * 31, 31), 31);
    }

    private jh(long j10, long j11, long j12, long j13) {
        this.f23881a = j10;
        this.f23882b = j11;
        this.f23883c = j12;
        this.f23884d = j13;
    }
}