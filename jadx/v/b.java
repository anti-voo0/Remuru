package v;

import android.net.Uri;
import android.os.Bundle;
import androidx.compose.foundation.w2;
import androidx.compose.runtime.internal.y0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: TransferableContent.android.kt */
/* JADX INFO: loaded from: classes.dex */
@w2
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0000\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, d2 = {"Lv/b;", "", "Landroid/net/Uri;", "linkUri", "Landroid/os/Bundle;", "extras", "<init>", "(Landroid/net/Uri;Landroid/os/Bundle;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "Landroid/net/Uri;", "b", "()Landroid/net/Uri;", "Landroid/os/Bundle;", "()Landroid/os/Bundle;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
public final class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f119175c = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @m
    private final Uri f119176a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private final Bundle f119177b;

    public b(@m Uri uri, @l Bundle bundle) {
        this.f119176a = uri;
        this.f119177b = bundle;
    }

    @l
    public final Bundle a() {
        return this.f119177b;
    }

    @m
    public final Uri b() {
        return this.f119176a;
    }

    public boolean equals(@m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.g(this.f119176a, bVar.f119176a) && Intrinsics.g(this.f119177b, bVar.f119177b);
    }

    public int hashCode() {
        Uri uri = this.f119176a;
        return this.f119177b.hashCode() + ((uri != null ? uri.hashCode() : 0) * 31);
    }

    @l
    public String toString() {
        return "PlatformTransferableContent(linkUri=" + this.f119176a + ", extras=" + this.f119177b + ')';
    }
}