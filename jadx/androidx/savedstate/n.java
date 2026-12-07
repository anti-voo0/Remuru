package androidx.savedstate;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SavedStateWriter.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000È\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\u0018\n\u0002\b\u0002\n\u0002\u0010\u0019\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0013\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0016\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0087@\u0018\u00002\u00020\u0001B\u0015\b\u0001\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u001d¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010!\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020 ¢\u0006\u0004\b!\u0010\"J\u0015\u0010#\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b#\u0010$J'\u0010'\u001a\u00020\u000b\"\b\b\u0000\u0010&*\u00020%2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00028\u0000¢\u0006\u0004\b'\u0010(J'\u0010*\u001a\u00020\u000b\"\b\b\u0000\u0010&*\u00020)2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00028\u0000¢\u0006\u0004\b*\u0010+J\u001d\u0010-\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020,¢\u0006\u0004\b-\u0010.J\u001d\u00100\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020/¢\u0006\u0004\b0\u00101J\u001d\u00102\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b2\u00103J#\u00105\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u001d04¢\u0006\u0004\b5\u00106J#\u00107\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u001404¢\u0006\u0004\b7\u00106J'\u00108\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0010\u0010\n\u001a\f\u0012\b\u0012\u00060\u0002j\u0002`\u000304¢\u0006\u0004\b8\u00106J#\u00109\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000704¢\u0006\u0004\b9\u00106J-\u0010:\u001a\u00020\u000b\"\b\b\u0000\u0010&*\u00020%2\u0006\u0010\b\u001a\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u000004¢\u0006\u0004\b:\u00106J\u001d\u0010<\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020;¢\u0006\u0004\b<\u0010=J\u001d\u0010?\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020>¢\u0006\u0004\b?\u0010@J#\u0010B\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00140A¢\u0006\u0004\bB\u0010CJ\u001d\u0010E\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020D¢\u0006\u0004\bE\u0010FJ\u001d\u0010H\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020G¢\u0006\u0004\bH\u0010IJ\u001d\u0010K\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020J¢\u0006\u0004\bK\u0010LJ\u001d\u0010N\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020M¢\u0006\u0004\bN\u0010OJ'\u0010P\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0010\u0010\n\u001a\f\u0012\b\u0012\u00060\u0002j\u0002`\u00030A¢\u0006\u0004\bP\u0010QJ#\u0010R\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070A¢\u0006\u0004\bR\u0010SJ-\u0010T\u001a\u00020\u000b\"\b\b\u0000\u0010&*\u00020%2\u0006\u0010\b\u001a\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000A¢\u0006\u0004\bT\u0010UJ-\u0010W\u001a\u00020\u000b\"\b\b\u0000\u0010&*\u00020%2\u0006\u0010\b\u001a\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000V¢\u0006\u0004\bW\u0010XJ!\u0010Y\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\n\u0010\n\u001a\u00060\u0002j\u0002`\u0003¢\u0006\u0004\bY\u0010ZJ\u0019\u0010\\\u001a\u00020\u000b2\n\u0010[\u001a\u00060\u0002j\u0002`\u0003¢\u0006\u0004\b\\\u0010]J\u0015\u0010^\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b^\u0010$J\r\u0010_\u001a\u00020\u000b¢\u0006\u0004\b_\u0010`J\u0010\u0010a\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\ba\u0010bJ\u0010\u0010c\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\bc\u0010dJ\u001a\u0010f\u001a\u00020\u000e2\b\u0010e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\bf\u0010gR\u0018\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010i\u0088\u0001\u0004\u0092\u0001\u00060\u0002j\u0002`\u0003¨\u0006j"}, d2 = {"Landroidx/savedstate/n;", "", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "source", "c", "(Landroid/os/Bundle;)Landroid/os/Bundle;", "", "key", "Landroid/os/IBinder;", "value", "", "h", "(Landroid/os/Bundle;Ljava/lang/String;Landroid/os/IBinder;)V", "", "i", "(Landroid/os/Bundle;Ljava/lang/String;Z)V", "", "k", "(Landroid/os/Bundle;Ljava/lang/String;C)V", "", "m", "(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/CharSequence;)V", "", "p", "(Landroid/os/Bundle;Ljava/lang/String;D)V", "", "r", "(Landroid/os/Bundle;Ljava/lang/String;F)V", "", "t", "(Landroid/os/Bundle;Ljava/lang/String;I)V", "", "x", "(Landroid/os/Bundle;Ljava/lang/String;J)V", "z", "(Landroid/os/Bundle;Ljava/lang/String;)V", "Landroid/os/Parcelable;", "T", "A", "(Landroid/os/Bundle;Ljava/lang/String;Landroid/os/Parcelable;)V", "Ljava/io/Serializable;", "w", "(Landroid/os/Bundle;Ljava/lang/String;Ljava/io/Serializable;)V", "Landroid/util/Size;", "G", "(Landroid/os/Bundle;Ljava/lang/String;Landroid/util/Size;)V", "Landroid/util/SizeF;", "H", "(Landroid/os/Bundle;Ljava/lang/String;Landroid/util/SizeF;)V", "J", "(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;)V", "", "v", "(Landroid/os/Bundle;Ljava/lang/String;Ljava/util/List;)V", "o", "F", "L", "C", "", "j", "(Landroid/os/Bundle;Ljava/lang/String;[Z)V", "", "l", "(Landroid/os/Bundle;Ljava/lang/String;[C)V", "", "n", "(Landroid/os/Bundle;Ljava/lang/String;[Ljava/lang/CharSequence;)V", "", "q", "(Landroid/os/Bundle;Ljava/lang/String;[D)V", "", "s", "(Landroid/os/Bundle;Ljava/lang/String;[F)V", "", "u", "(Landroid/os/Bundle;Ljava/lang/String;[I)V", "", "y", "(Landroid/os/Bundle;Ljava/lang/String;[J)V", "E", "(Landroid/os/Bundle;Ljava/lang/String;[Landroid/os/Bundle;)V", "K", "(Landroid/os/Bundle;Ljava/lang/String;[Ljava/lang/String;)V", "B", "(Landroid/os/Bundle;Ljava/lang/String;[Landroid/os/Parcelable;)V", "Landroid/util/SparseArray;", "I", "(Landroid/os/Bundle;Ljava/lang/String;Landroid/util/SparseArray;)V", "D", "(Landroid/os/Bundle;Ljava/lang/String;Landroid/os/Bundle;)V", "from", "g", "(Landroid/os/Bundle;Landroid/os/Bundle;)V", "M", "b", "(Landroid/os/Bundle;)V", "N", "(Landroid/os/Bundle;)Ljava/lang/String;", "f", "(Landroid/os/Bundle;)I", "other", "d", "(Landroid/os/Bundle;Ljava/lang/Object;)Z", "a", "Landroid/os/Bundle;", "savedstate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@JvmInline
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Bundle f63062a;

    @PublishedApi
    private /* synthetic */ n(Bundle bundle) {
        this.f63062a = bundle;
    }

    public static final <T extends Parcelable> void A(Bundle bundle, @qd.l String key, @qd.l T value) {
        Intrinsics.p(key, "key");
        Intrinsics.p(value, "value");
        bundle.putParcelable(key, value);
    }

    public static final <T extends Parcelable> void B(Bundle bundle, @qd.l String key, @qd.l T[] value) {
        Intrinsics.p(key, "key");
        Intrinsics.p(value, "value");
        bundle.putParcelableArray(key, value);
    }

    public static final <T extends Parcelable> void C(Bundle bundle, @qd.l String key, @qd.l List<? extends T> value) {
        Intrinsics.p(key, "key");
        Intrinsics.p(value, "value");
        bundle.putParcelableArrayList(key, p.a(value));
    }

    public static final void D(Bundle bundle, @qd.l String key, @qd.l Bundle value) {
        Intrinsics.p(key, "key");
        Intrinsics.p(value, "value");
        bundle.putBundle(key, value);
    }

    public static final void E(Bundle bundle, @qd.l String key, @qd.l Bundle[] value) {
        Intrinsics.p(key, "key");
        Intrinsics.p(value, "value");
        B(bundle, key, value);
    }

    public static final void F(Bundle bundle, @qd.l String key, @qd.l List<Bundle> value) {
        Intrinsics.p(key, "key");
        Intrinsics.p(value, "value");
        C(bundle, key, value);
    }

    public static final void G(Bundle bundle, @qd.l String key, @qd.l Size value) {
        Intrinsics.p(key, "key");
        Intrinsics.p(value, "value");
        bundle.putSize(key, value);
    }

    public static final void H(Bundle bundle, @qd.l String key, @qd.l SizeF value) {
        Intrinsics.p(key, "key");
        Intrinsics.p(value, "value");
        bundle.putSizeF(key, value);
    }

    public static final <T extends Parcelable> void I(Bundle bundle, @qd.l String key, @qd.l SparseArray<T> value) {
        Intrinsics.p(key, "key");
        Intrinsics.p(value, "value");
        bundle.putSparseParcelableArray(key, value);
    }

    public static final void J(Bundle bundle, @qd.l String key, @qd.l String value) {
        Intrinsics.p(key, "key");
        Intrinsics.p(value, "value");
        bundle.putString(key, value);
    }

    public static final void K(Bundle bundle, @qd.l String key, @qd.l String[] value) {
        Intrinsics.p(key, "key");
        Intrinsics.p(value, "value");
        bundle.putStringArray(key, value);
    }

    public static final void L(Bundle bundle, @qd.l String key, @qd.l List<String> value) {
        Intrinsics.p(key, "key");
        Intrinsics.p(value, "value");
        bundle.putStringArrayList(key, p.a(value));
    }

    public static final void M(Bundle bundle, @qd.l String key) {
        Intrinsics.p(key, "key");
        bundle.remove(key);
    }

    public static String N(Bundle bundle) {
        return "SavedStateWriter(source=" + bundle + ')';
    }

    public static final /* synthetic */ n a(Bundle bundle) {
        return new n(bundle);
    }

    public static final void b(Bundle bundle) {
        bundle.clear();
    }

    @qd.l
    @PublishedApi
    public static Bundle c(@qd.l Bundle source) {
        Intrinsics.p(source, "source");
        return source;
    }

    public static boolean d(Bundle bundle, Object obj) {
        return (obj instanceof n) && Intrinsics.g(bundle, ((n) obj).f63062a);
    }

    public static final boolean e(Bundle bundle, Bundle bundle2) {
        return Intrinsics.g(bundle, bundle2);
    }

    public static int f(Bundle bundle) {
        return bundle.hashCode();
    }

    public static final void g(Bundle bundle, @qd.l Bundle from) {
        Intrinsics.p(from, "from");
        bundle.putAll(from);
    }

    public static final void h(Bundle bundle, @qd.l String key, @qd.l IBinder value) {
        Intrinsics.p(key, "key");
        Intrinsics.p(value, "value");
        bundle.putBinder(key, value);
    }

    public static final void i(Bundle bundle, @qd.l String key, boolean z10) {
        Intrinsics.p(key, "key");
        bundle.putBoolean(key, z10);
    }

    public static final void j(Bundle bundle, @qd.l String key, @qd.l boolean[] value) {
        Intrinsics.p(key, "key");
        Intrinsics.p(value, "value");
        bundle.putBooleanArray(key, value);
    }

    public static final void k(Bundle bundle, @qd.l String key, char c10) {
        Intrinsics.p(key, "key");
        bundle.putChar(key, c10);
    }

    public static final void l(Bundle bundle, @qd.l String key, @qd.l char[] value) {
        Intrinsics.p(key, "key");
        Intrinsics.p(value, "value");
        bundle.putCharArray(key, value);
    }

    public static final void m(Bundle bundle, @qd.l String key, @qd.l CharSequence value) {
        Intrinsics.p(key, "key");
        Intrinsics.p(value, "value");
        bundle.putCharSequence(key, value);
    }

    public static final void n(Bundle bundle, @qd.l String key, @qd.l CharSequence[] value) {
        Intrinsics.p(key, "key");
        Intrinsics.p(value, "value");
        bundle.putCharSequenceArray(key, value);
    }

    public static final void o(Bundle bundle, @qd.l String key, @qd.l List<? extends CharSequence> value) {
        Intrinsics.p(key, "key");
        Intrinsics.p(value, "value");
        bundle.putCharSequenceArrayList(key, p.a(value));
    }

    public static final void p(Bundle bundle, @qd.l String key, double d10) {
        Intrinsics.p(key, "key");
        bundle.putDouble(key, d10);
    }

    public static final void q(Bundle bundle, @qd.l String key, @qd.l double[] value) {
        Intrinsics.p(key, "key");
        Intrinsics.p(value, "value");
        bundle.putDoubleArray(key, value);
    }

    public static final void r(Bundle bundle, @qd.l String key, float f10) {
        Intrinsics.p(key, "key");
        bundle.putFloat(key, f10);
    }

    public static final void s(Bundle bundle, @qd.l String key, @qd.l float[] value) {
        Intrinsics.p(key, "key");
        Intrinsics.p(value, "value");
        bundle.putFloatArray(key, value);
    }

    public static final void t(Bundle bundle, @qd.l String key, int i10) {
        Intrinsics.p(key, "key");
        bundle.putInt(key, i10);
    }

    public static final void u(Bundle bundle, @qd.l String key, @qd.l int[] value) {
        Intrinsics.p(key, "key");
        Intrinsics.p(value, "value");
        bundle.putIntArray(key, value);
    }

    public static final void v(Bundle bundle, @qd.l String key, @qd.l List<Integer> value) {
        Intrinsics.p(key, "key");
        Intrinsics.p(value, "value");
        bundle.putIntegerArrayList(key, p.a(value));
    }

    public static final <T extends Serializable> void w(Bundle bundle, @qd.l String key, @qd.l T value) {
        Intrinsics.p(key, "key");
        Intrinsics.p(value, "value");
        bundle.putSerializable(key, value);
    }

    public static final void x(Bundle bundle, @qd.l String key, long j10) {
        Intrinsics.p(key, "key");
        bundle.putLong(key, j10);
    }

    public static final void y(Bundle bundle, @qd.l String key, @qd.l long[] value) {
        Intrinsics.p(key, "key");
        Intrinsics.p(value, "value");
        bundle.putLongArray(key, value);
    }

    public static final void z(Bundle bundle, @qd.l String key) {
        Intrinsics.p(key, "key");
        bundle.putString(key, null);
    }

    public final /* synthetic */ Bundle O() {
        return this.f63062a;
    }

    public boolean equals(Object obj) {
        return d(this.f63062a, obj);
    }

    public int hashCode() {
        return this.f63062a.hashCode();
    }

    public String toString() {
        return N(this.f63062a);
    }
}