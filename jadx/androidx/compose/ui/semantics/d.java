package androidx.compose.ui.semantics;

import androidx.compose.runtime.internal.y0;
import kotlin.Metadata;

/* JADX INFO: compiled from: SemanticsProperties.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0010\u0010\f¨\u0006\u0013"}, d2 = {"Landroidx/compose/ui/semantics/d;", "", "", "rowCount", "columnCount", "<init>", "(II)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "I", "b", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 1)
public final class d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f35893c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f35894a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f35895b;

    public d(int i10, int i11) {
        this.f35894a = i10;
        this.f35895b = i11;
    }

    public final int a() {
        return this.f35895b;
    }

    public final int b() {
        return this.f35894a;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f35894a == dVar.f35894a && this.f35895b == dVar.f35895b;
    }

    public int hashCode() {
        return Integer.hashCode(this.f35895b) + (Integer.hashCode(this.f35894a) * 31);
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("CollectionInfo(rowCount=");
        sb2.append(this.f35894a);
        sb2.append(", columnCount=");
        return androidx.collection.j0.a(sb2, this.f35895b, ')');
    }
}