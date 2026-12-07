package androidx.compose.foundation.content.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: ReceiveContentConfiguration.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0082\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, d2 = {"Landroidx/compose/foundation/content/internal/d;", "Landroidx/compose/foundation/content/internal/c;", "Lv/e;", "receiveContentListener", "<init>", "(Lv/e;)V", "c", "()Lv/e;", "d", "(Lv/e;)Landroidx/compose/foundation/content/internal/d;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lv/e;", "a", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class d extends c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    private final v.e f7862c;

    public d(@l v.e eVar) {
        this.f7862c = eVar;
    }

    public static d e(d dVar, v.e eVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            eVar = dVar.f7862c;
        }
        dVar.getClass();
        return new d(eVar);
    }

    @Override // androidx.compose.foundation.content.internal.c
    @l
    public v.e a() {
        return this.f7862c;
    }

    @l
    public final v.e c() {
        return this.f7862c;
    }

    @l
    public final d d(@l v.e eVar) {
        return new d(eVar);
    }

    public boolean equals(@m Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && Intrinsics.g(this.f7862c, ((d) obj).f7862c);
    }

    public int hashCode() {
        return this.f7862c.hashCode();
    }

    @l
    public String toString() {
        return "ReceiveContentConfigurationImpl(receiveContentListener=" + this.f7862c + ')';
    }
}