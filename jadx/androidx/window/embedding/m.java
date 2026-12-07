package androidx.window.embedding;

import android.graphics.Rect;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EmbeddedActivityWindowInfo.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u00002\u00020\u0001B!\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\n\u001a\u00020\u00022\b\u0010\t\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0017\u001a\u0004\b\u0012\u0010\u0018¨\u0006\u0019"}, d2 = {"Landroidx/window/embedding/m;", "", "", "isEmbedded", "Landroid/graphics/Rect;", "parentHostBounds", "boundsInParentHost", "<init>", "(ZLandroid/graphics/Rect;Landroid/graphics/Rect;)V", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "Z", "c", "()Z", "b", "Landroid/graphics/Rect;", "()Landroid/graphics/Rect;", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f64575a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Rect f64576b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final Rect f64577c;

    public m(boolean z10, @qd.l Rect parentHostBounds, @qd.l Rect boundsInParentHost) {
        Intrinsics.p(parentHostBounds, "parentHostBounds");
        Intrinsics.p(boundsInParentHost, "boundsInParentHost");
        this.f64575a = z10;
        this.f64576b = parentHostBounds;
        this.f64577c = boundsInParentHost;
    }

    @qd.l
    public final Rect a() {
        return this.f64577c;
    }

    @qd.l
    public final Rect b() {
        return this.f64576b;
    }

    public final boolean c() {
        return this.f64575a;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return this.f64575a == mVar.f64575a && Intrinsics.g(this.f64576b, mVar.f64576b) && Intrinsics.g(this.f64577c, mVar.f64577c);
    }

    public int hashCode() {
        return this.f64577c.hashCode() + ((this.f64576b.hashCode() + (Boolean.hashCode(this.f64575a) * 31)) * 31);
    }

    @qd.l
    public String toString() {
        return "EmbeddedActivityWindowInfo{isEmbedded=" + this.f64575a + ", parentHostBounds=" + this.f64576b + ", boundsInParentHost=" + this.f64577c + '}';
    }
}