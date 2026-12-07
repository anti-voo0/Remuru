package androidx.compose.foundation.contextmenu;

import androidx.compose.animation.c1;
import androidx.compose.animation.d1;
import androidx.compose.runtime.a9;
import androidx.compose.ui.graphics.h2;
import kotlin.Metadata;
import kotlin.ULong;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ContextMenuUi.kt */
/* JADX INFO: loaded from: classes.dex */
@a9
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\b\u0001\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0018\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u001a\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u0019\u0010\u0016R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0017\u0010\u0016¨\u0006\u001b"}, d2 = {"Landroidx/compose/foundation/contextmenu/j;", "", "Landroidx/compose/ui/graphics/h2;", "backgroundColor", "textColor", "iconColor", "disabledTextColor", "disabledIconColor", "<init>", "(JJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "J", "()J", "b", "e", "c", "d", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class j {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f7915f = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f7916a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f7917b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f7918c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f7919d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f7920e;

    public /* synthetic */ j(long j10, long j11, long j12, long j13, long j14, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, j12, j13, j14);
    }

    public final long a() {
        return this.f7916a;
    }

    public final long b() {
        return this.f7920e;
    }

    public final long c() {
        return this.f7919d;
    }

    public final long d() {
        return this.f7918c;
    }

    public final long e() {
        return this.f7917b;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return h2.y(this.f7916a, jVar.f7916a) && ULong.o(this.f7917b, jVar.f7917b) && ULong.o(this.f7918c, jVar.f7918c) && ULong.o(this.f7919d, jVar.f7919d) && ULong.o(this.f7920e, jVar.f7920e);
    }

    public int hashCode() {
        return ULong.u(this.f7920e) + d1.a(this.f7919d, d1.a(this.f7918c, d1.a(this.f7917b, h2.K(this.f7916a) * 31, 31), 31), 31);
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("ContextMenuColors(backgroundColor=");
        c1.a(this.f7916a, sb2, ", textColor=");
        c1.a(this.f7917b, sb2, ", iconColor=");
        c1.a(this.f7918c, sb2, ", disabledTextColor=");
        c1.a(this.f7919d, sb2, ", disabledIconColor=");
        sb2.append((Object) h2.L(this.f7920e));
        sb2.append(')');
        return sb2.toString();
    }

    private j(long j10, long j11, long j12, long j13, long j14) {
        this.f7916a = j10;
        this.f7917b = j11;
        this.f7918c = j12;
        this.f7919d = j13;
        this.f7920e = j14;
    }
}