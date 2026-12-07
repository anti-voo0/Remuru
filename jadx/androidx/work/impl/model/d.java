package androidx.work.impl.model;

import androidx.annotation.c1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Preference.kt */
/* JADX INFO: loaded from: classes3.dex */
@c1({c1.a.LIBRARY_GROUP})
@androidx.room.w
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ&\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u000bJ\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0017\u001a\u0004\b\u0018\u0010\u000bR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0019\u001a\u0004\b\u001a\u0010\r¨\u0006\u001b"}, d2 = {"Landroidx/work/impl/model/d;", "", "", "key", "", "value", "<init>", "(Ljava/lang/String;Ljava/lang/Long;)V", "", "(Ljava/lang/String;Z)V", "a", "()Ljava/lang/String;", "b", "()Ljava/lang/Long;", "c", "(Ljava/lang/String;Ljava/lang/Long;)Landroidx/work/impl/model/d;", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "e", "Ljava/lang/Long;", "f", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    @androidx.room.c1
    @androidx.room.j(name = "key")
    private final String f65541a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    @androidx.room.j(name = "long_value")
    private final Long f65542b;

    public d(@qd.l String key, @qd.m Long l10) {
        Intrinsics.p(key, "key");
        this.f65541a = key;
        this.f65542b = l10;
    }

    public static /* synthetic */ d d(d dVar, String str, Long l10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = dVar.f65541a;
        }
        if ((i10 & 2) != 0) {
            l10 = dVar.f65542b;
        }
        return dVar.c(str, l10);
    }

    @qd.l
    public final String a() {
        return this.f65541a;
    }

    @qd.m
    public final Long b() {
        return this.f65542b;
    }

    @qd.l
    public final d c(@qd.l String key, @qd.m Long l10) {
        Intrinsics.p(key, "key");
        return new d(key, l10);
    }

    @qd.l
    public final String e() {
        return this.f65541a;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.g(this.f65541a, dVar.f65541a) && Intrinsics.g(this.f65542b, dVar.f65542b);
    }

    @qd.m
    public final Long f() {
        return this.f65542b;
    }

    public int hashCode() {
        int iHashCode = this.f65541a.hashCode() * 31;
        Long l10 = this.f65542b;
        return iHashCode + (l10 == null ? 0 : l10.hashCode());
    }

    @qd.l
    public String toString() {
        return "Preference(key=" + this.f65541a + ", value=" + this.f65542b + ')';
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public d(@qd.l String key, boolean z10) {
        this(key, Long.valueOf(z10 ? 1L : 0L));
        Intrinsics.p(key, "key");
    }
}