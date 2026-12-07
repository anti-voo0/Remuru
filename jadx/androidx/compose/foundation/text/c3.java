package androidx.compose.foundation.text;

import android.R;
import android.os.Build;
import androidx.compose.foundation.x5;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ContextMenuStrings.android.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0081@\u0018\u0000 \u00042\u00020\u0001:\u0001\u000eB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\u0005J\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0012"}, d2 = {"Landroidx/compose/foundation/text/c3;", "", "", "value", "b", "(I)I", "", "g", "(I)Ljava/lang/String;", "f", "other", "", "c", "(ILjava/lang/Object;)Z", "a", "I", "e", "()I", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@JvmInline
public final class c3 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final a f13208b = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f13209a;

    /* JADX INFO: compiled from: ContextMenuStrings.android.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\t\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\b\u0010\u0006R\u0011\u0010\u000b\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\n\u0010\u0006R\u0011\u0010\r\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\f\u0010\u0006R\u0011\u0010\u000f\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0006¨\u0006\u0010"}, d2 = {"Landroidx/compose/foundation/text/c3$a;", "", "<init>", "()V", "Landroidx/compose/foundation/text/c3;", "c", "()I", "Cut", "b", "Copy", "d", "Paste", "e", "SelectAll", "a", "Autofill", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public final int a() {
            return Build.VERSION.SDK_INT <= 26 ? x5.b.f16188a : R.string.autofill;
        }

        public final int b() {
            return R.string.copy;
        }

        public final int c() {
            return R.string.cut;
        }

        public final int d() {
            return R.string.paste;
        }

        public final int e() {
            return R.string.selectAll;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    private /* synthetic */ c3(int i10) {
        this.f13209a = i10;
    }

    public static final /* synthetic */ c3 a(int i10) {
        return new c3(i10);
    }

    public static int b(int i10) {
        return i10;
    }

    public static boolean c(int i10, Object obj) {
        return (obj instanceof c3) && i10 == ((c3) obj).f13209a;
    }

    public static final boolean d(int i10, int i11) {
        return i10 == i11;
    }

    public static int f(int i10) {
        return Integer.hashCode(i10);
    }

    public static String g(int i10) {
        return androidx.compose.animation.core.z.a("ContextMenuStrings(value=", i10, ')');
    }

    public final int e() {
        return this.f13209a;
    }

    public boolean equals(Object obj) {
        return c(this.f13209a, obj);
    }

    public final /* synthetic */ int h() {
        return this.f13209a;
    }

    public int hashCode() {
        return Integer.hashCode(this.f13209a);
    }

    public String toString() {
        return g(this.f13209a);
    }
}