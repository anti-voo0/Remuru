package androidx.compose.ui.node;

import kotlin.Metadata;
import kotlin.jvm.JvmInline;

/* JADX INFO: compiled from: NodeKind.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0081@\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001c\u0010\b\u001a\u00020\u00032\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0000H\u0086\f¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\n\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0003H\u0086\f¢\u0006\u0004\b\n\u0010\tJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000f\u0088\u0001\u0004\u0092\u0001\u00020\u0003¨\u0006\u0016"}, d2 = {"Landroidx/compose/ui/node/o1;", "T", "", "", "mask", "b", "(I)I", "other", "g", "(II)I", "h", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "e", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@JvmInline
public final class o1<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f34739a;

    private /* synthetic */ o1(int i10) {
        this.f34739a = i10;
    }

    public static final /* synthetic */ o1 a(int i10) {
        return new o1(i10);
    }

    public static <T> int b(int i10) {
        return i10;
    }

    public static boolean c(int i10, Object obj) {
        return (obj instanceof o1) && i10 == ((o1) obj).f34739a;
    }

    public static final boolean d(int i10, int i11) {
        return i10 == i11;
    }

    public static int f(int i10) {
        return Integer.hashCode(i10);
    }

    public static final int g(int i10, int i11) {
        return i10 | i11;
    }

    public static final int h(int i10, int i11) {
        return i10 | i11;
    }

    public static String i(int i10) {
        return androidx.compose.animation.core.z.a("NodeKind(mask=", i10, ')');
    }

    public final int e() {
        return this.f34739a;
    }

    public boolean equals(Object obj) {
        return c(this.f34739a, obj);
    }

    public int hashCode() {
        return Integer.hashCode(this.f34739a);
    }

    public final /* synthetic */ int j() {
        return this.f34739a;
    }

    public String toString() {
        return i(this.f34739a);
    }
}