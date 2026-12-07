package androidx.privacysandbox.ads.adservices.topics;

import androidx.camera.camera2.internal.q2;
import androidx.compose.foundation.h4;
import kotlin.Metadata;

/* JADX INFO: compiled from: Topic.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0012\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0011¨\u0006\u0018"}, d2 = {"Landroidx/privacysandbox/ads/adservices/topics/c;", "", "", "taxonomyVersion", "modelVersion", "", "topicId", "<init>", "(JJI)V", "", "toString", "()Ljava/lang/String;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "a", "J", "b", "()J", "c", "I", "ads-adservices_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f61129a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f61130b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f61131c;

    public c(long j10, long j11, int i10) {
        this.f61129a = j10;
        this.f61130b = j11;
        this.f61131c = i10;
    }

    public final long a() {
        return this.f61130b;
    }

    public final long b() {
        return this.f61129a;
    }

    public final int c() {
        return this.f61131c;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f61129a == cVar.f61129a && this.f61130b == cVar.f61130b && this.f61131c == cVar.f61131c;
    }

    public int hashCode() {
        return Integer.hashCode(this.f61131c) + h4.a(this.f61130b, Long.hashCode(this.f61129a) * 31, 31);
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("TaxonomyVersion=");
        sb2.append(this.f61129a);
        sb2.append(", ModelVersion=");
        sb2.append(this.f61130b);
        sb2.append(", TopicCode=");
        return q2.a("Topic { ", android.support.v4.media.b.a(sb2, this.f61131c, " }"));
    }
}