package androidx.compose.ui.autofill;

import kotlin.Metadata;
import kotlin.jvm.JvmInline;

/* JADX INFO: compiled from: ContentDataType.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0083@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\u0005J\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0012"}, d2 = {"Landroidx/compose/ui/autofill/g;", "Landroidx/compose/ui/autofill/x;", "", "androidAutofillType", "b", "(I)I", "", "g", "(I)Ljava/lang/String;", "f", "", "other", "", "c", "(ILjava/lang/Object;)Z", "I", "e", "()I", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@JvmInline
final class g implements x {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f31728b;

    private /* synthetic */ g(int i10) {
        this.f31728b = i10;
    }

    public static final /* synthetic */ g a(int i10) {
        return new g(i10);
    }

    public static int b(int i10) {
        return i10;
    }

    public static boolean c(int i10, Object obj) {
        return (obj instanceof g) && i10 == ((g) obj).f31728b;
    }

    public static final boolean d(int i10, int i11) {
        return i10 == i11;
    }

    public static int f(int i10) {
        return Integer.hashCode(i10);
    }

    public static String g(int i10) {
        return androidx.compose.animation.core.z.a("AndroidContentDataType(androidAutofillType=", i10, ')');
    }

    public final int e() {
        return this.f31728b;
    }

    public boolean equals(Object obj) {
        return c(this.f31728b, obj);
    }

    public final /* synthetic */ int h() {
        return this.f31728b;
    }

    public int hashCode() {
        return Integer.hashCode(this.f31728b);
    }

    public String toString() {
        return g(this.f31728b);
    }
}