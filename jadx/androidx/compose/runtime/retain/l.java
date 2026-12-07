package androidx.compose.runtime.retain;

import androidx.compose.foundation.h4;
import androidx.compose.runtime.a9;
import java.util.Arrays;
import kotlin.Metadata;

/* JADX INFO: compiled from: Retain.kt */
/* JADX INFO: loaded from: classes2.dex */
@a9
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\f\b\u0003\u0018\u00002\u00020\u0001B/\u0012\u0012\u0010\u0003\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0002\u0012\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R \u0010\u0003\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0006\u001a\u00060\u0004j\u0002`\u00058\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0010¨\u0006\u0018"}, d2 = {"Landroidx/compose/runtime/retain/l;", "", "", "keys", "", "Landroidx/compose/runtime/CompositeKeyHashCode;", "positionalKey", "", "typeHash", "<init>", "([Ljava/lang/Object;JI)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "a", "[Ljava/lang/Object;", "b", "J", "()J", "c", "I", "runtime-retain"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.m
    private final Object[] f31070a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f31071b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f31072c;

    public l(@qd.m Object[] objArr, long j10, int i10) {
        this.f31070a = objArr;
        this.f31071b = j10;
        this.f31072c = i10;
    }

    public final long a() {
        return this.f31071b;
    }

    public final int b() {
        return this.f31072c;
    }

    public boolean equals(@qd.m Object obj) {
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return lVar.f31071b == this.f31071b && lVar.f31072c == this.f31072c && Arrays.equals(lVar.f31070a, this.f31070a);
    }

    public int hashCode() {
        Object[] objArr = this.f31070a;
        return Integer.hashCode(this.f31072c) + h4.a(this.f31071b, (objArr != null ? Arrays.hashCode(objArr) : 0) * 31, 31);
    }
}