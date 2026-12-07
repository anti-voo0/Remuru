package androidx.compose.runtime.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;

/* JADX INFO: compiled from: IntRef.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000b\"\u0004\b\f\u0010\u0005¨\u0006\r"}, d2 = {"Landroidx/compose/runtime/internal/m0;", "", "", "element", "<init>", "(I)V", "", "toString", "()Ljava/lang/String;", "a", "I", "()I", "b", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
public final class m0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f30612b = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f30613a;

    public m0() {
        this(0, 1, null);
    }

    public final int a() {
        return this.f30613a;
    }

    public final void b(int i10) {
        this.f30613a = i10;
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("IntRef(element = ");
        sb2.append(this.f30613a);
        sb2.append(")@");
        int iHashCode = hashCode();
        CharsKt.a(16);
        String string = Integer.toString(iHashCode, 16);
        Intrinsics.o(string, "toString(...)");
        sb2.append(string);
        return sb2.toString();
    }

    public m0(int i10) {
        this.f30613a = i10;
    }

    public /* synthetic */ m0(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 0 : i10);
    }
}