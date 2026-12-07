package androidx.compose.runtime;

import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Stack.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\b\u0081@\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B!\u0012\u0018\b\u0002\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00028\u00000\u0003j\b\u0012\u0004\u0012\u00028\u0000`\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00028\u0000¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00028\u0000¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00028\u0000¢\u0006\u0004\b\u000e\u0010\rJ\u0015\u0010\u0011\u001a\u00028\u00002\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\t¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\t¢\u0006\u0004\b\u0015\u0010\u0014J\r\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0013\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010\"\u001a\u00020\t2\b\u0010!\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\"\u0010#R$\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00028\u00000\u0003j\b\u0012\u0004\u0012\u00028\u0000`\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0011\u0010(\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b&\u0010'\u0088\u0001\u0005\u0092\u0001\u0012\u0012\u0004\u0012\u00028\u00000\u0003j\b\u0012\u0004\u0012\u00028\u0000`\u0004¨\u0006)"}, d2 = {"Landroidx/compose/runtime/c9;", "T", "", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "backing", "c", "(Ljava/util/ArrayList;)Ljava/util/ArrayList;", "value", "", "n", "(Ljava/util/ArrayList;Ljava/lang/Object;)Z", "m", "(Ljava/util/ArrayList;)Ljava/lang/Object;", "k", "", "index", "l", "(Ljava/util/ArrayList;I)Ljava/lang/Object;", "i", "(Ljava/util/ArrayList;)Z", "j", "", "b", "(Ljava/util/ArrayList;)V", "", "o", "(Ljava/util/ArrayList;)[Ljava/lang/Object;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/ArrayList;", "g", "(Ljava/util/ArrayList;)I", "size", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@JvmInline
public final class c9<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final ArrayList<T> f29583a;

    private /* synthetic */ c9(ArrayList arrayList) {
        this.f29583a = arrayList;
    }

    public static final /* synthetic */ c9 a(ArrayList arrayList) {
        return new c9(arrayList);
    }

    public static final void b(ArrayList<T> arrayList) {
        arrayList.clear();
    }

    @qd.l
    public static <T> ArrayList<T> c(@qd.l ArrayList<T> arrayList) {
        return arrayList;
    }

    public static ArrayList d(ArrayList arrayList, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        return (i10 & 1) != 0 ? new ArrayList() : arrayList;
    }

    public static boolean e(ArrayList<T> arrayList, Object obj) {
        return (obj instanceof c9) && Intrinsics.g(arrayList, ((c9) obj).f29583a);
    }

    public static final boolean f(ArrayList<Object> arrayList, ArrayList<Object> arrayList2) {
        return Intrinsics.g(arrayList, arrayList2);
    }

    public static final int g(ArrayList<T> arrayList) {
        return arrayList.size();
    }

    public static int h(ArrayList<T> arrayList) {
        return arrayList.hashCode();
    }

    public static final boolean i(ArrayList<T> arrayList) {
        return arrayList.isEmpty();
    }

    public static final boolean j(ArrayList<T> arrayList) {
        return !arrayList.isEmpty();
    }

    public static final T k(ArrayList<T> arrayList) {
        return (T) l2.a(arrayList, 1);
    }

    public static final T l(ArrayList<T> arrayList, int i10) {
        return arrayList.get(i10);
    }

    public static final T m(ArrayList<T> arrayList) {
        return arrayList.remove(arrayList.size() - 1);
    }

    public static final boolean n(ArrayList<T> arrayList, T t10) {
        return arrayList.add(t10);
    }

    @qd.l
    public static final T[] o(ArrayList<T> arrayList) {
        int size = arrayList.size();
        T[] tArr = (T[]) new Object[size];
        for (int i10 = 0; i10 < size; i10++) {
            tArr[i10] = arrayList.get(i10);
        }
        return tArr;
    }

    public static String p(ArrayList<T> arrayList) {
        return "Stack(backing=" + arrayList + ')';
    }

    public boolean equals(Object obj) {
        return e(this.f29583a, obj);
    }

    public int hashCode() {
        return this.f29583a.hashCode();
    }

    public final /* synthetic */ ArrayList q() {
        return this.f29583a;
    }

    public String toString() {
        return p(this.f29583a);
    }
}