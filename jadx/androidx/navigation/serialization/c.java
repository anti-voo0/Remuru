package androidx.navigation.serialization;

import android.os.Bundle;
import androidx.navigation.g3;
import androidx.navigation.j3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: NavTypeConverter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0013\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001f\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u0007\u001a\u0004\b\r\u0010\tR\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0007\u001a\u0004\b\u0011\u0010\tR\u001f\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0007\u001a\u0004\b\u0010\u0010\tR\u001f\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0007\u001a\u0004\b\u0015\u0010\tR\u001f\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\u0007\u001a\u0004\b\u0018\u0010\tR\u001d\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0007\u001a\u0004\b\u001b\u0010\tR'\u0010\u001f\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u001a\u0018\u00010\u001d0\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0007\u001a\u0004\b\u001e\u0010\tR'\u0010\"\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u001a\u0018\u00010 0\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0007\u001a\u0004\b!\u0010\tR\u001f\u0010$\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010#0\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\u0007\u001a\u0004\b\u0006\u0010\tR%\u0010&\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010 0\u00048\u0006¢\u0006\f\n\u0004\b%\u0010\u0007\u001a\u0004\b\f\u0010\t¨\u0006'"}, d2 = {"Landroidx/navigation/serialization/c;", "", "<init>", "()V", "Landroidx/navigation/g3;", "", "b", "Landroidx/navigation/g3;", "g", "()Landroidx/navigation/g3;", "IntNullableType", "", "c", "a", "BoolNullableType", "", "d", "e", "DoubleType", "DoubleNullableType", "", "f", "FloatNullableType", "", "h", "LongNullableType", "", "i", "StringNonNullableType", "", "j", "StringNullableArrayType", "", "k", "StringNullableListType", "", "DoubleArrayType", "l", "DoubleListType", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final c f59314a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final g3<Integer> f59315b = new g(true);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final g3<Boolean> f59316c = new a(true);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final g3<Double> f59317d = new e(false);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private static final g3<Double> f59318e = new d(true);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private static final g3<Float> f59319f = new f(true);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private static final g3<Long> f59320g = new h(true);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private static final g3<String> f59321h = new i(false);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private static final g3<String[]> f59322i = new j(true);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private static final g3<List<String>> f59323j = new k(true);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private static final g3<double[]> f59324k = new b(true);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private static final g3<List<Double>> f59325l = new C0489c(true);

    /* JADX INFO: compiled from: NavTypeConverter.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J-\u0010\n\u001a\u00020\t2\n\u0010\u0005\u001a\u00060\u0003j\u0002`\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\f\u001a\u0004\u0018\u00010\u00022\n\u0010\u0005\u001a\u00060\u0003j\u0002`\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"androidx/navigation/serialization/c$a", "Landroidx/navigation/g3;", "", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "bundle", "", "key", "value", "", "p", "(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Boolean;)V", "n", "(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/Boolean;", "o", "(Ljava/lang/String;)Ljava/lang/Boolean;", "c", "()Ljava/lang/String;", "name", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nNavTypeConverter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavTypeConverter.kt\nandroidx/navigation/serialization/InternalNavType$BoolNullableType$1\n+ 2 SavedState.kt\nandroidx/savedstate/SavedStateKt__SavedStateKt\n*L\n1#1,454:1\n106#2:455\n90#2:456\n*S KotlinDebug\n*F\n+ 1 NavTypeConverter.kt\nandroidx/navigation/serialization/InternalNavType$BoolNullableType$1\n*L\n213#1:455\n218#1:456\n*E\n"})
    public static final class a extends g3<Boolean> {
        a() {
            super(true);
        }

        @Override // androidx.navigation.g3
        public String c() {
            return "boolean_nullable";
        }

        @Override // androidx.navigation.g3
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public Boolean b(Bundle bundle, String str) {
            if (!androidx.navigation.n.a(bundle, "bundle", str, "key", str) || androidx.savedstate.f.C0(bundle, str)) {
                return null;
            }
            return Boolean.valueOf(androidx.savedstate.f.k(bundle, str));
        }

        @Override // androidx.navigation.g3
        public Boolean o(String value) {
            Intrinsics.p(value, "value");
            if (value.equals("null")) {
                return null;
            }
            return (Boolean) g3.f59080n.o(value);
        }

        @Override // androidx.navigation.g3
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public void k(Bundle bundle, String key, Boolean bool) {
            Intrinsics.p(bundle, "bundle");
            Intrinsics.p(key, "key");
            if (bool == null) {
                androidx.savedstate.n.z(bundle, key);
            } else {
                g3.f59080n.k(bundle, key, bool);
            }
        }
    }

    /* JADX INFO: compiled from: NavTypeConverter.kt */
    @Metadata(d1 = {"\u00007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0013\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J-\u0010\n\u001a\u00020\t2\n\u0010\u0005\u001a\u00060\u0003j\u0002`\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\f\u001a\u0004\u0018\u00010\u00022\n\u0010\u0005\u001a\u00060\u0003j\u0002`\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0011\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0015\u001a\u00020\u00142\b\u0010\b\u001a\u0004\u0018\u00010\u00022\b\u0010\u0013\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00060\u00172\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001e\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"androidx/navigation/serialization/c$b", "Landroidx/navigation/r;", "", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "bundle", "", "key", "value", "", "t", "(Landroid/os/Bundle;Ljava/lang/String;[D)V", "q", "(Landroid/os/Bundle;Ljava/lang/String;)[D", "r", "(Ljava/lang/String;)[D", "previousValue", "s", "(Ljava/lang/String;[D)[D", "other", "", "v", "([D[D)Z", "", "u", "([D)Ljava/util/List;", "p", "()[D", "c", "()Ljava/lang/String;", "name", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nNavTypeConverter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavTypeConverter.kt\nandroidx/navigation/serialization/InternalNavType$DoubleArrayType$1\n+ 2 SavedState.kt\nandroidx/savedstate/SavedStateKt__SavedStateKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,454:1\n106#2:455\n90#2:456\n1557#3:457\n1628#3,3:458\n*S KotlinDebug\n*F\n+ 1 NavTypeConverter.kt\nandroidx/navigation/serialization/InternalNavType$DoubleArrayType$1\n*L\n396#1:455\n400#1:456\n415#1:457\n415#1:458,3\n*E\n"})
    public static final class b extends androidx.navigation.r<double[]> {
        b() {
            super(true);
        }

        @Override // androidx.navigation.g3
        public String c() {
            return "double[]";
        }

        @Override // androidx.navigation.r
        public double[] n() {
            return new double[0];
        }

        public double[] p() {
            return new double[0];
        }

        @Override // androidx.navigation.g3
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public double[] b(Bundle bundle, String str) {
            if (!androidx.navigation.n.a(bundle, "bundle", str, "key", str) || androidx.savedstate.f.C0(bundle, str)) {
                return null;
            }
            return androidx.savedstate.f.z(bundle, str);
        }

        @Override // androidx.navigation.g3
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public double[] o(String value) {
            Intrinsics.p(value, "value");
            return new double[]{((Number) c.f59314a.e().o(value)).doubleValue()};
        }

        @Override // androidx.navigation.g3
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public double[] j(String value, double[] dArr) {
            Intrinsics.p(value, "value");
            double[] dArrO = o(value);
            return dArr != null ? ArraysKt.m3(dArr, dArrO) : dArrO;
        }

        @Override // androidx.navigation.g3
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public void k(Bundle bundle, String key, double[] dArr) {
            Intrinsics.p(bundle, "bundle");
            Intrinsics.p(key, "key");
            if (dArr == null) {
                androidx.savedstate.n.z(bundle, key);
            } else {
                androidx.savedstate.n.q(bundle, key, dArr);
            }
        }

        @Override // androidx.navigation.r
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public List<String> o(double[] dArr) {
            List<Double> listYy;
            if (dArr == null || (listYy = ArraysKt.Yy(dArr)) == null) {
                return EmptyList.f107855a;
            }
            List<Double> list = listYy;
            ArrayList arrayList = new ArrayList(CollectionsKt.d0(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(String.valueOf(((Number) it.next()).doubleValue()));
            }
            return arrayList;
        }

        @Override // androidx.navigation.g3
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public boolean m(double[] dArr, double[] dArr2) {
            return ArraysKt.g(dArr != null ? ArraysKt.P4(dArr) : null, dArr2 != null ? ArraysKt.P4(dArr2) : null);
        }
    }

    /* JADX INFO: renamed from: androidx.navigation.serialization.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: NavTypeConverter.kt */
    @Metadata(d1 = {"\u00003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\n*\u0001\u0000\b\n\u0018\u00002\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u0001J3\u0010\u000b\u001a\u00020\n2\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u00052\u0006\u0010\b\u001a\u00020\u00072\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ,\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\t\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J/\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\t\u001a\u00020\u00072\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J/\u0010\u0016\u001a\u00020\u00152\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J%\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00070\u00022\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001e\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"androidx/navigation/serialization/c$c", "Landroidx/navigation/r;", "", "", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "bundle", "", "key", "value", "", "t", "(Landroid/os/Bundle;Ljava/lang/String;Ljava/util/List;)V", "q", "(Landroid/os/Bundle;Ljava/lang/String;)Ljava/util/List;", "r", "(Ljava/lang/String;)Ljava/util/List;", "previousValue", "s", "(Ljava/lang/String;Ljava/util/List;)Ljava/util/List;", "other", "", "v", "(Ljava/util/List;Ljava/util/List;)Z", "u", "(Ljava/util/List;)Ljava/util/List;", "p", "()Ljava/util/List;", "c", "()Ljava/lang/String;", "name", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nNavTypeConverter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavTypeConverter.kt\nandroidx/navigation/serialization/InternalNavType$DoubleListType$1\n+ 2 SavedState.kt\nandroidx/savedstate/SavedStateKt__SavedStateKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,454:1\n106#2:455\n90#2:456\n37#3,2:457\n37#3,2:459\n1557#4:461\n1628#4,3:462\n*S KotlinDebug\n*F\n+ 1 NavTypeConverter.kt\nandroidx/navigation/serialization/InternalNavType$DoubleListType$1\n*L\n426#1:455\n432#1:456\n443#1:457,2\n444#1:459,2\n449#1:461\n449#1:462,3\n*E\n"})
    public static final class C0489c extends androidx.navigation.r<List<? extends Double>> {
        C0489c() {
            super(true);
        }

        @Override // androidx.navigation.g3
        public String c() {
            return "List<Double>";
        }

        @Override // androidx.navigation.r
        public List<? extends Double> n() {
            return EmptyList.f107855a;
        }

        public List<Double> p() {
            return EmptyList.f107855a;
        }

        @Override // androidx.navigation.g3
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public List<Double> b(Bundle bundle, String str) {
            if (!androidx.navigation.n.a(bundle, "bundle", str, "key", str) || androidx.savedstate.f.C0(bundle, str)) {
                return null;
            }
            return ArraysKt.Yy(androidx.savedstate.f.z(bundle, str));
        }

        @Override // androidx.navigation.g3
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public List<Double> o(String value) {
            Intrinsics.p(value, "value");
            return CollectionsKt.l(c.f59314a.e().o(value));
        }

        @Override // androidx.navigation.g3
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public List<Double> j(String value, List<Double> list) {
            Intrinsics.p(value, "value");
            return list != null ? CollectionsKt.I4(list, o(value)) : o(value);
        }

        @Override // androidx.navigation.g3
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public void k(Bundle bundle, String key, List<Double> list) {
            Intrinsics.p(bundle, "bundle");
            Intrinsics.p(key, "key");
            if (list == null) {
                androidx.savedstate.n.z(bundle, key);
            } else {
                androidx.savedstate.n.q(bundle, key, CollectionsKt.W5(list));
            }
        }

        @Override // androidx.navigation.r
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public List<String> o(List<Double> list) {
            if (list == null) {
                return EmptyList.f107855a;
            }
            List<Double> list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.d0(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(String.valueOf(((Number) it.next()).doubleValue()));
            }
            return arrayList;
        }

        @Override // androidx.navigation.g3
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public boolean m(List<Double> list, List<Double> list2) {
            return ArraysKt.g(list != null ? (Double[]) list.toArray(new Double[0]) : null, list2 != null ? (Double[]) list2.toArray(new Double[0]) : null);
        }
    }

    /* JADX INFO: compiled from: NavTypeConverter.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J-\u0010\n\u001a\u00020\t2\n\u0010\u0005\u001a\u00060\u0003j\u0002`\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\f\u001a\u0004\u0018\u00010\u00022\n\u0010\u0005\u001a\u00060\u0003j\u0002`\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"androidx/navigation/serialization/c$d", "Landroidx/navigation/g3;", "", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "bundle", "", "key", "value", "", "p", "(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Double;)V", "n", "(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/Double;", "o", "(Ljava/lang/String;)Ljava/lang/Double;", "c", "()Ljava/lang/String;", "name", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nNavTypeConverter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavTypeConverter.kt\nandroidx/navigation/serialization/InternalNavType$DoubleNullableType$1\n+ 2 SavedState.kt\nandroidx/savedstate/SavedStateKt__SavedStateKt\n*L\n1#1,454:1\n106#2:455\n90#2:456\n*S KotlinDebug\n*F\n+ 1 NavTypeConverter.kt\nandroidx/navigation/serialization/InternalNavType$DoubleNullableType$1\n*L\n246#1:455\n251#1:456\n*E\n"})
    public static final class d extends g3<Double> {
        d() {
            super(true);
        }

        @Override // androidx.navigation.g3
        public String c() {
            return "double_nullable";
        }

        @Override // androidx.navigation.g3
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public Double b(Bundle bundle, String str) {
            if (!androidx.navigation.n.a(bundle, "bundle", str, "key", str) || androidx.savedstate.f.C0(bundle, str)) {
                return null;
            }
            return Double.valueOf(androidx.savedstate.f.y(bundle, str));
        }

        @Override // androidx.navigation.g3
        public Double o(String value) {
            Intrinsics.p(value, "value");
            if (value.equals("null")) {
                return null;
            }
            return (Double) c.f59314a.e().o(value);
        }

        @Override // androidx.navigation.g3
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public void k(Bundle bundle, String key, Double d10) {
            Intrinsics.p(bundle, "bundle");
            Intrinsics.p(key, "key");
            if (d10 == null) {
                androidx.savedstate.n.z(bundle, key);
            } else {
                c.f59314a.e().k(bundle, key, d10);
            }
        }
    }

    /* JADX INFO: compiled from: NavTypeConverter.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J+\u0010\n\u001a\u00020\t2\n\u0010\u0005\u001a\u00060\u0003j\u0002`\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00022\n\u0010\u0005\u001a\u00060\u0003j\u0002`\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"androidx/navigation/serialization/c$e", "Landroidx/navigation/g3;", "", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "bundle", "", "key", "value", "", "p", "(Landroid/os/Bundle;Ljava/lang/String;D)V", "n", "(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/Double;", "o", "(Ljava/lang/String;)Ljava/lang/Double;", "c", "()Ljava/lang/String;", "name", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nNavTypeConverter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavTypeConverter.kt\nandroidx/navigation/serialization/InternalNavType$DoubleType$1\n+ 2 SavedState.kt\nandroidx/savedstate/SavedStateKt__SavedStateKt\n*L\n1#1,454:1\n106#2:455\n90#2:456\n*S KotlinDebug\n*F\n+ 1 NavTypeConverter.kt\nandroidx/navigation/serialization/InternalNavType$DoubleType$1\n*L\n231#1:455\n235#1:456\n*E\n"})
    public static final class e extends g3<Double> {
        e() {
            super(false);
        }

        @Override // androidx.navigation.g3
        public String c() {
            return "double";
        }

        @Override // androidx.navigation.g3
        public /* bridge */ /* synthetic */ void k(Bundle bundle, String str, Double d10) {
            p(bundle, str, d10.doubleValue());
        }

        @Override // androidx.navigation.g3
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public Double b(Bundle bundle, String key) {
            Intrinsics.p(bundle, "bundle");
            Intrinsics.p(key, "key");
            return Double.valueOf(androidx.savedstate.f.y(bundle, key));
        }

        @Override // androidx.navigation.g3
        public Double o(String value) {
            Intrinsics.p(value, "value");
            return Double.valueOf(Double.parseDouble(value));
        }

        public void p(Bundle bundle, String key, double d10) {
            Intrinsics.p(bundle, "bundle");
            Intrinsics.p(key, "key");
            bundle.putDouble(key, d10);
        }
    }

    /* JADX INFO: compiled from: NavTypeConverter.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J-\u0010\n\u001a\u00020\t2\n\u0010\u0005\u001a\u00060\u0003j\u0002`\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\f\u001a\u0004\u0018\u00010\u00022\n\u0010\u0005\u001a\u00060\u0003j\u0002`\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"androidx/navigation/serialization/c$f", "Landroidx/navigation/g3;", "", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "bundle", "", "key", "value", "", "p", "(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Float;)V", "n", "(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/Float;", "o", "(Ljava/lang/String;)Ljava/lang/Float;", "c", "()Ljava/lang/String;", "name", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nNavTypeConverter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavTypeConverter.kt\nandroidx/navigation/serialization/InternalNavType$FloatNullableType$1\n+ 2 SavedState.kt\nandroidx/savedstate/SavedStateKt__SavedStateKt\n*L\n1#1,454:1\n106#2:455\n90#2:456\n*S KotlinDebug\n*F\n+ 1 NavTypeConverter.kt\nandroidx/navigation/serialization/InternalNavType$FloatNullableType$1\n*L\n264#1:455\n269#1:456\n*E\n"})
    public static final class f extends g3<Float> {
        f() {
            super(true);
        }

        @Override // androidx.navigation.g3
        public String c() {
            return "float_nullable";
        }

        @Override // androidx.navigation.g3
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public Float b(Bundle bundle, String str) {
            if (!androidx.navigation.n.a(bundle, "bundle", str, "key", str) || androidx.savedstate.f.C0(bundle, str)) {
                return null;
            }
            return Float.valueOf(androidx.savedstate.f.C(bundle, str));
        }

        @Override // androidx.navigation.g3
        public Float o(String value) {
            Intrinsics.p(value, "value");
            if (value.equals("null")) {
                return null;
            }
            return (Float) g3.f59077k.o(value);
        }

        @Override // androidx.navigation.g3
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public void k(Bundle bundle, String key, Float f10) {
            Intrinsics.p(bundle, "bundle");
            Intrinsics.p(key, "key");
            if (f10 == null) {
                androidx.savedstate.n.z(bundle, key);
            } else {
                g3.f59077k.k(bundle, key, f10);
            }
        }
    }

    /* JADX INFO: compiled from: NavTypeConverter.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J-\u0010\n\u001a\u00020\t2\n\u0010\u0005\u001a\u00060\u0003j\u0002`\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\f\u001a\u0004\u0018\u00010\u00022\n\u0010\u0005\u001a\u00060\u0003j\u0002`\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"androidx/navigation/serialization/c$g", "Landroidx/navigation/g3;", "", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "bundle", "", "key", "value", "", "p", "(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Integer;)V", "n", "(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/Integer;", "o", "(Ljava/lang/String;)Ljava/lang/Integer;", "c", "()Ljava/lang/String;", "name", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nNavTypeConverter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavTypeConverter.kt\nandroidx/navigation/serialization/InternalNavType$IntNullableType$1\n+ 2 SavedState.kt\nandroidx/savedstate/SavedStateKt__SavedStateKt\n*L\n1#1,454:1\n106#2:455\n90#2:456\n*S KotlinDebug\n*F\n+ 1 NavTypeConverter.kt\nandroidx/navigation/serialization/InternalNavType$IntNullableType$1\n*L\n195#1:455\n200#1:456\n*E\n"})
    public static final class g extends g3<Integer> {
        g() {
            super(true);
        }

        @Override // androidx.navigation.g3
        public String c() {
            return "integer_nullable";
        }

        @Override // androidx.navigation.g3
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public Integer b(Bundle bundle, String str) {
            if (!androidx.navigation.n.a(bundle, "bundle", str, "key", str) || androidx.savedstate.f.C0(bundle, str)) {
                return null;
            }
            return Integer.valueOf(androidx.savedstate.f.G(bundle, str));
        }

        @Override // androidx.navigation.g3
        public Integer o(String value) {
            Intrinsics.p(value, "value");
            if (value.equals("null")) {
                return null;
            }
            return (Integer) g3.f59070d.o(value);
        }

        @Override // androidx.navigation.g3
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public void k(Bundle bundle, String key, Integer num) {
            Intrinsics.p(bundle, "bundle");
            Intrinsics.p(key, "key");
            if (num == null) {
                androidx.savedstate.n.z(bundle, key);
            } else {
                g3.f59070d.k(bundle, key, num);
            }
        }
    }

    /* JADX INFO: compiled from: NavTypeConverter.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J-\u0010\n\u001a\u00020\t2\n\u0010\u0005\u001a\u00060\u0003j\u0002`\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\f\u001a\u0004\u0018\u00010\u00022\n\u0010\u0005\u001a\u00060\u0003j\u0002`\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"androidx/navigation/serialization/c$h", "Landroidx/navigation/g3;", "", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "bundle", "", "key", "value", "", "p", "(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Long;)V", "n", "(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/Long;", "o", "(Ljava/lang/String;)Ljava/lang/Long;", "c", "()Ljava/lang/String;", "name", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nNavTypeConverter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavTypeConverter.kt\nandroidx/navigation/serialization/InternalNavType$LongNullableType$1\n+ 2 SavedState.kt\nandroidx/savedstate/SavedStateKt__SavedStateKt\n*L\n1#1,454:1\n106#2:455\n90#2:456\n*S KotlinDebug\n*F\n+ 1 NavTypeConverter.kt\nandroidx/navigation/serialization/InternalNavType$LongNullableType$1\n*L\n282#1:455\n287#1:456\n*E\n"})
    public static final class h extends g3<Long> {
        h() {
            super(true);
        }

        @Override // androidx.navigation.g3
        public String c() {
            return "long_nullable";
        }

        @Override // androidx.navigation.g3
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public Long b(Bundle bundle, String str) {
            if (!androidx.navigation.n.a(bundle, "bundle", str, "key", str) || androidx.savedstate.f.C0(bundle, str)) {
                return null;
            }
            return Long.valueOf(androidx.savedstate.f.Q(bundle, str));
        }

        @Override // androidx.navigation.g3
        public Long o(String value) {
            Intrinsics.p(value, "value");
            if (value.equals("null")) {
                return null;
            }
            return (Long) g3.f59074h.o(value);
        }

        @Override // androidx.navigation.g3
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public void k(Bundle bundle, String key, Long l10) {
            Intrinsics.p(bundle, "bundle");
            Intrinsics.p(key, "key");
            if (l10 == null) {
                androidx.savedstate.n.z(bundle, key);
            } else {
                g3.f59074h.k(bundle, key, l10);
            }
        }
    }

    /* JADX INFO: compiled from: NavTypeConverter.kt */
    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000b*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J+\u0010\t\u001a\u00020\b2\n\u0010\u0005\u001a\u00060\u0003j\u0002`\u00042\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ$\u0010\u000b\u001a\u00020\u00022\n\u0010\u0005\u001a\u00060\u0003j\u0002`\u00042\u0006\u0010\u0006\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"androidx/navigation/serialization/c$i", "Landroidx/navigation/g3;", "", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "bundle", "key", "value", "", "p", "(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;)V", "n", "(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/String;", "o", "(Ljava/lang/String;)Ljava/lang/String;", "q", "c", "()Ljava/lang/String;", "name", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nNavTypeConverter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavTypeConverter.kt\nandroidx/navigation/serialization/InternalNavType$StringNonNullableType$1\n+ 2 SavedState.kt\nandroidx/savedstate/SavedStateKt__SavedStateKt\n*L\n1#1,454:1\n106#2:455\n90#2:456\n*S KotlinDebug\n*F\n+ 1 NavTypeConverter.kt\nandroidx/navigation/serialization/InternalNavType$StringNonNullableType$1\n*L\n300#1:455\n304#1:456\n*E\n"})
    public static final class i extends g3<String> {
        i() {
            super(false);
        }

        @Override // androidx.navigation.g3
        public String c() {
            return "string_non_nullable";
        }

        @Override // androidx.navigation.g3
        /* JADX INFO: renamed from: i */
        public String o(String value) {
            Intrinsics.p(value, "value");
            return value;
        }

        @Override // androidx.navigation.g3
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public String b(Bundle bundle, String str) {
            return (!androidx.navigation.n.a(bundle, "bundle", str, "key", str) || androidx.savedstate.f.C0(bundle, str)) ? "null" : androidx.savedstate.f.u0(bundle, str);
        }

        public String o(String value) {
            Intrinsics.p(value, "value");
            return value;
        }

        @Override // androidx.navigation.g3
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public void k(Bundle bundle, String key, String value) {
            Intrinsics.p(bundle, "bundle");
            Intrinsics.p(key, "key");
            Intrinsics.p(value, "value");
            androidx.savedstate.n.J(bundle, key, value);
        }

        @Override // androidx.navigation.g3
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public String l(String value) {
            Intrinsics.p(value, "value");
            return j3.c(j3.f59207a, value, null, 2, null);
        }
    }

    /* JADX INFO: compiled from: NavTypeConverter.kt */
    @Metadata(d1 = {"\u00005\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00020\u0001J5\u0010\n\u001a\u00020\t2\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u00052\u0006\u0010\u0007\u001a\u00020\u00032\u0010\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ.\u0010\f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00022\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u00052\u0006\u0010\u0007\u001a\u00020\u0003H\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u0006\u0010\b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ3\u0010\u0011\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u00032\u0010\u0010\u0010\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J3\u0010\u0015\u001a\u00020\u00142\u0010\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00022\u0010\u0010\u0013\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00030\u00172\u0010\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001a\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001e\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"androidx/navigation/serialization/c$j", "Landroidx/navigation/r;", "", "", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "bundle", "key", "value", "", "t", "(Landroid/os/Bundle;Ljava/lang/String;[Ljava/lang/String;)V", "q", "(Landroid/os/Bundle;Ljava/lang/String;)[Ljava/lang/String;", "r", "(Ljava/lang/String;)[Ljava/lang/String;", "previousValue", "s", "(Ljava/lang/String;[Ljava/lang/String;)[Ljava/lang/String;", "other", "", "v", "([Ljava/lang/String;[Ljava/lang/String;)Z", "", "u", "([Ljava/lang/String;)Ljava/util/List;", "p", "()[Ljava/lang/String;", "c", "()Ljava/lang/String;", "name", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nNavTypeConverter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavTypeConverter.kt\nandroidx/navigation/serialization/InternalNavType$StringNullableArrayType$1\n+ 2 SavedState.kt\nandroidx/savedstate/SavedStateKt__SavedStateKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,454:1\n106#2:455\n90#2:462\n11165#3:456\n11500#3,3:457\n11165#3:463\n11500#3,3:464\n11165#3:469\n11500#3,2:470\n11502#3:473\n37#4,2:460\n37#4,2:467\n1#5:472\n*S KotlinDebug\n*F\n+ 1 NavTypeConverter.kt\nandroidx/navigation/serialization/InternalNavType$StringNullableArrayType$1\n*L\n319#1:455\n327#1:462\n321#1:456\n321#1:457,3\n329#1:463\n329#1:464,3\n346#1:469\n346#1:470,2\n346#1:473\n321#1:460,2\n329#1:467,2\n*E\n"})
    public static final class j extends androidx.navigation.r<String[]> {
        j() {
            super(true);
        }

        @Override // androidx.navigation.g3
        public String c() {
            return "string_nullable[]";
        }

        @Override // androidx.navigation.g3
        public boolean m(Object obj, Object obj2) {
            return ArraysKt.g((String[]) obj, (String[]) obj2);
        }

        @Override // androidx.navigation.r
        public String[] n() {
            return new String[0];
        }

        public String[] p() {
            return new String[0];
        }

        @Override // androidx.navigation.g3
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public String[] b(Bundle bundle, String str) {
            if (!androidx.navigation.n.a(bundle, "bundle", str, "key", str) || androidx.savedstate.f.C0(bundle, str)) {
                return null;
            }
            String[] strArrV0 = androidx.savedstate.f.v0(bundle, str);
            ArrayList arrayList = new ArrayList(strArrV0.length);
            for (String str2 : strArrV0) {
                arrayList.add((String) g3.f59083q.o(str2));
            }
            return (String[]) arrayList.toArray(new String[0]);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.navigation.g3
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public String[] o(String value) {
            Intrinsics.p(value, "value");
            return new String[]{g3.f59083q.o(value)};
        }

        @Override // androidx.navigation.g3
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public String[] j(String value, String[] strArr) {
            Intrinsics.p(value, "value");
            String[] strArrO = o(value);
            return strArr != null ? (String[]) ArraysKt.y3(strArr, strArrO) : strArrO;
        }

        @Override // androidx.navigation.g3
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public void k(Bundle bundle, String key, String[] strArr) {
            Intrinsics.p(bundle, "bundle");
            Intrinsics.p(key, "key");
            if (strArr == null) {
                androidx.savedstate.n.z(bundle, key);
                return;
            }
            ArrayList arrayList = new ArrayList(strArr.length);
            for (String str : strArr) {
                if (str == null) {
                    str = "null";
                }
                arrayList.add(str);
            }
            androidx.savedstate.n.K(bundle, key, (String[]) arrayList.toArray(new String[0]));
        }

        @Override // androidx.navigation.r
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public List<String> o(String[] strArr) {
            if (strArr == null) {
                return EmptyList.f107855a;
            }
            ArrayList arrayList = new ArrayList(strArr.length);
            int length = strArr.length;
            for (int i10 = 0; i10 < length; i10++) {
                String str = strArr[i10];
                arrayList.add(str != null ? j3.c(j3.f59207a, str, null, 2, null) : "null");
            }
            return arrayList;
        }

        public boolean v(String[] strArr, String[] strArr2) {
            return ArraysKt.g(strArr, strArr2);
        }
    }

    /* JADX INFO: compiled from: NavTypeConverter.kt */
    @Metadata(d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\n*\u0001\u0000\b\n\u0018\u00002\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00020\u0001J5\u0010\n\u001a\u00020\t2\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u00052\u0006\u0010\u0007\u001a\u00020\u00032\u0010\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ.\u0010\f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00022\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u00052\u0006\u0010\u0007\u001a\u00020\u0003H\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u0006\u0010\b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ3\u0010\u0011\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u00032\u0010\u0010\u0010\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J3\u0010\u0015\u001a\u00020\u00142\u0010\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00022\u0010\u0010\u0013\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0010\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"androidx/navigation/serialization/c$k", "Landroidx/navigation/r;", "", "", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "bundle", "key", "value", "", "t", "(Landroid/os/Bundle;Ljava/lang/String;Ljava/util/List;)V", "q", "(Landroid/os/Bundle;Ljava/lang/String;)Ljava/util/List;", "r", "(Ljava/lang/String;)Ljava/util/List;", "previousValue", "s", "(Ljava/lang/String;Ljava/util/List;)Ljava/util/List;", "other", "", "v", "(Ljava/util/List;Ljava/util/List;)Z", "u", "(Ljava/util/List;)Ljava/util/List;", "p", "()Ljava/util/List;", "c", "()Ljava/lang/String;", "name", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nNavTypeConverter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavTypeConverter.kt\nandroidx/navigation/serialization/InternalNavType$StringNullableListType$1\n+ 2 SavedState.kt\nandroidx/savedstate/SavedStateKt__SavedStateKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,454:1\n106#2:455\n90#2:462\n1557#3:456\n1628#3,3:457\n1557#3:463\n1628#3,3:464\n1557#3:471\n1628#3,2:472\n1630#3:475\n37#4,2:460\n37#4,2:467\n37#4,2:469\n1#5:474\n*S KotlinDebug\n*F\n+ 1 NavTypeConverter.kt\nandroidx/navigation/serialization/InternalNavType$StringNullableListType$1\n*L\n357#1:455\n364#1:462\n359#1:456\n359#1:457,3\n366#1:463\n366#1:464,3\n385#1:471\n385#1:472,2\n385#1:475\n359#1:460,2\n379#1:467,2\n380#1:469,2\n*E\n"})
    public static final class k extends androidx.navigation.r<List<? extends String>> {
        k() {
            super(true);
        }

        @Override // androidx.navigation.g3
        public String c() {
            return "List<String?>";
        }

        @Override // androidx.navigation.r
        public List<? extends String> n() {
            return EmptyList.f107855a;
        }

        public List<String> p() {
            return EmptyList.f107855a;
        }

        @Override // androidx.navigation.g3
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public List<String> b(Bundle bundle, String str) {
            if (!androidx.navigation.n.a(bundle, "bundle", str, "key", str) || androidx.savedstate.f.C0(bundle, str)) {
                return null;
            }
            List listCz = ArraysKt.cz(androidx.savedstate.f.v0(bundle, str));
            ArrayList arrayList = new ArrayList(CollectionsKt.d0(listCz, 10));
            Iterator it = listCz.iterator();
            while (it.hasNext()) {
                arrayList.add((String) g3.f59083q.o((String) it.next()));
            }
            return arrayList;
        }

        @Override // androidx.navigation.g3
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public List<String> o(String value) {
            Intrinsics.p(value, "value");
            return CollectionsKt.l(g3.f59083q.o(value));
        }

        @Override // androidx.navigation.g3
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public List<String> j(String value, List<String> list) {
            Intrinsics.p(value, "value");
            return list != null ? CollectionsKt.I4(list, o(value)) : o(value);
        }

        @Override // androidx.navigation.g3
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public void k(Bundle bundle, String key, List<String> list) {
            Intrinsics.p(bundle, "bundle");
            Intrinsics.p(key, "key");
            if (list == null) {
                androidx.savedstate.n.z(bundle, key);
                return;
            }
            List<String> list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.d0(list2, 10));
            for (String str : list2) {
                if (str == null) {
                    str = "null";
                }
                arrayList.add(str);
            }
            androidx.savedstate.n.K(bundle, key, (String[]) arrayList.toArray(new String[0]));
        }

        @Override // androidx.navigation.r
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public List<String> o(List<String> list) {
            if (list == null) {
                return EmptyList.f107855a;
            }
            List<String> list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.d0(list2, 10));
            for (String str : list2) {
                arrayList.add(str != null ? j3.c(j3.f59207a, str, null, 2, null) : "null");
            }
            return arrayList;
        }

        @Override // androidx.navigation.g3
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public boolean m(List<String> list, List<String> list2) {
            return ArraysKt.g(list != null ? (String[]) list.toArray(new String[0]) : null, list2 != null ? (String[]) list2.toArray(new String[0]) : null);
        }
    }

    private c() {
    }

    @qd.l
    public final g3<Boolean> a() {
        return f59316c;
    }

    @qd.l
    public final g3<double[]> b() {
        return f59324k;
    }

    @qd.l
    public final g3<List<Double>> c() {
        return f59325l;
    }

    @qd.l
    public final g3<Double> d() {
        return f59318e;
    }

    @qd.l
    public final g3<Double> e() {
        return f59317d;
    }

    @qd.l
    public final g3<Float> f() {
        return f59319f;
    }

    @qd.l
    public final g3<Integer> g() {
        return f59315b;
    }

    @qd.l
    public final g3<Long> h() {
        return f59320g;
    }

    @qd.l
    public final g3<String> i() {
        return f59321h;
    }

    @qd.l
    public final g3<String[]> j() {
        return f59322i;
    }

    @qd.l
    public final g3<List<String>> k() {
        return f59323j;
    }
}