package androidx.room.util;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SchemaInfoUtil.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0012\u001a\u0004\b\u0010\u0010\u0013R\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0014\u0010\u0013¨\u0006\u0015"}, d2 = {"Landroidx/room/util/g;", "", "", "id", "sequence", "", "from", "to", "<init>", "(IILjava/lang/String;Ljava/lang/String;)V", "other", "a", "(Landroidx/room/util/g;)I", "I", "c", "()I", "b", "d", "Ljava/lang/String;", "()Ljava/lang/String;", "e", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class g implements Comparable<g> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f62918a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f62919b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final String f62920c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final String f62921d;

    public g(int i10, int i11, @qd.l String from, @qd.l String to) {
        Intrinsics.p(from, "from");
        Intrinsics.p(to, "to");
        this.f62918a = i10;
        this.f62919b = i11;
        this.f62920c = from;
        this.f62921d = to;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(@qd.l g other) {
        Intrinsics.p(other, "other");
        int i10 = this.f62918a - other.f62918a;
        return i10 == 0 ? this.f62919b - other.f62919b : i10;
    }

    @qd.l
    public final String b() {
        return this.f62920c;
    }

    public final int c() {
        return this.f62918a;
    }

    public final int d() {
        return this.f62919b;
    }

    @qd.l
    public final String e() {
        return this.f62921d;
    }
}