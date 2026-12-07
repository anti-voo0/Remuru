package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.ULong;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: DragHandle.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0010\u001a\u0004\b\u0013\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0012\u0010\u0011¨\u0006\u0014"}, d2 = {"Landroidx/compose/material3/pd;", "", "Landroidx/compose/ui/graphics/h2;", "color", "pressedColor", "draggedColor", "<init>", "(JJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "J", "()J", "b", "c", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class pd {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f25913d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f25914a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f25915b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f25916c;

    public /* synthetic */ pd(long j10, long j11, long j12, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, j12);
    }

    public final long a() {
        return this.f25914a;
    }

    public final long b() {
        return this.f25916c;
    }

    public final long c() {
        return this.f25915b;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof pd)) {
            return false;
        }
        pd pdVar = (pd) obj;
        return androidx.compose.ui.graphics.h2.y(this.f25914a, pdVar.f25914a) && ULong.o(this.f25915b, pdVar.f25915b) && ULong.o(this.f25916c, pdVar.f25916c);
    }

    public int hashCode() {
        return ULong.u(this.f25916c) + androidx.compose.animation.d1.a(this.f25915b, androidx.compose.ui.graphics.h2.K(this.f25914a) * 31, 31);
    }

    private pd(long j10, long j11, long j12) {
        this.f25914a = j10;
        this.f25915b = j11;
        this.f25916c = j12;
    }
}