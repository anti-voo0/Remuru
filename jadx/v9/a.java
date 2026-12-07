package v9;

import androidx.camera.camera2.internal.compat.f0;
import androidx.compose.runtime.z2;
import androidx.compose.ui.graphics.h2;
import kotlin.Metadata;
import kotlin.ULong;
import kotlin.jvm.internal.DefaultConstructorMarker;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: ExtendedTheme.kt */
/* JADX INFO: loaded from: classes6.dex */
@z2
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u0017\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0016\u001a\u0004\b\u0018\u0010\b¨\u0006\u0019"}, d2 = {"Lv9/a;", "", "Landroidx/compose/ui/graphics/h2;", "appBar", "onAppBar", "<init>", "(JJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "a", "()J", "b", "c", "(JJ)Lv9/a;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "e", "f", "common_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f119259c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f119260a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f119261b;

    public /* synthetic */ a(long j10, long j11, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11);
    }

    public static a d(a aVar, long j10, long j11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = aVar.f119260a;
        }
        if ((i10 & 2) != 0) {
            j11 = aVar.f119261b;
        }
        aVar.getClass();
        return new a(j10, j11);
    }

    public final long a() {
        return this.f119260a;
    }

    public final long b() {
        return this.f119261b;
    }

    @l
    public final a c(long j10, long j11) {
        return new a(j10, j11);
    }

    public final long e() {
        return this.f119260a;
    }

    public boolean equals(@m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return h2.y(this.f119260a, aVar.f119260a) && ULong.o(this.f119261b, aVar.f119261b);
    }

    public final long f() {
        return this.f119261b;
    }

    public int hashCode() {
        return ULong.u(this.f119261b) + (h2.K(this.f119260a) * 31);
    }

    @l
    public String toString() {
        return f0.a("ExtendedColors(appBar=", h2.L(this.f119260a), ", onAppBar=", h2.L(this.f119261b), ")");
    }

    private a(long j10, long j11) {
        this.f119260a = j10;
        this.f119261b = j11;
    }
}