package a0;

import androidx.compose.runtime.internal.y0;
import kotlin.Metadata;
import qd.m;

/* JADX INFO: compiled from: TextContextMenuData.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000b¨\u0006\u000e"}, d2 = {"La0/a;", "", "", "id", "<init>", "(I)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "a", "I", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 1)
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f7b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f8a;

    public a(int i10) {
        this.f8a = i10;
    }

    public final int a() {
        return this.f8a;
    }

    public boolean equals(@m Object obj) {
        return (obj instanceof a) && this.f8a == ((a) obj).f8a;
    }

    public int hashCode() {
        return this.f8a;
    }
}