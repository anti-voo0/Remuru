package androidx.compose.ui.input.pointer;

import kotlin.Metadata;
import kotlin.jvm.JvmInline;

/* JADX INFO: compiled from: PointerInputEventProcessor.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\r\b\u0081@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\nR\u0012\u0010\u0014\u001a\u00020\f8Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0012\u0010\u0016\u001a\u00020\f8Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0013R\u0012\u0010\u0018\u001a\u00020\f8Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0013\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0019"}, d2 = {"Landroidx/compose/ui/input/pointer/v0;", "", "", "value", "b", "(I)I", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "h", "g", "(I)Z", "dispatchedToAPointerInputModifier", "f", "anyMovementConsumed", "e", "anyChangeConsumed", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@JvmInline
public final class v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f33971a;

    private /* synthetic */ v0(int i10) {
        this.f33971a = i10;
    }

    public static final /* synthetic */ v0 a(int i10) {
        return new v0(i10);
    }

    public static int b(int i10) {
        return i10;
    }

    public static boolean c(int i10, Object obj) {
        return (obj instanceof v0) && i10 == ((v0) obj).f33971a;
    }

    public static final boolean d(int i10, int i11) {
        return i10 == i11;
    }

    public static final boolean e(int i10) {
        return (i10 & 4) != 0;
    }

    public static final boolean f(int i10) {
        return (i10 & 2) != 0;
    }

    public static final boolean g(int i10) {
        return (i10 & 1) != 0;
    }

    public static int i(int i10) {
        return Integer.hashCode(i10);
    }

    public static String j(int i10) {
        return androidx.compose.animation.core.z.a("ProcessResult(value=", i10, ')');
    }

    public boolean equals(Object obj) {
        return c(this.f33971a, obj);
    }

    public final int h() {
        return this.f33971a;
    }

    public int hashCode() {
        return Integer.hashCode(this.f33971a);
    }

    public final /* synthetic */ int k() {
        return this.f33971a;
    }

    public String toString() {
        return j(this.f33971a);
    }
}