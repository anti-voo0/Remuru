package androidx.navigation;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.annotation.c1;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: NavType.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u001e\b&\u0018\u0000 '*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0006\u0010)*\u0017'$B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J+\u0010\u000e\u001a\u00020\r2\n\u0010\t\u001a\u00060\u0007j\u0002`\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00028\u0000H&¢\u0006\u0004\b\u000e\u0010\u000fJ&\u0010\u0010\u001a\u0004\u0018\u00018\u00002\n\u0010\t\u001a\u00060\u0007j\u0002`\b2\u0006\u0010\u000b\u001a\u00020\nH¦\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00028\u00002\u0006\u0010\f\u001a\u00020\nH&¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0015\u001a\u00028\u00002\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J+\u0010\u0017\u001a\u00028\u00002\n\u0010\t\u001a\u00060\u0007j\u0002`\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0017\u0010\u0018J5\u0010\u0019\u001a\u00028\u00002\n\u0010\t\u001a\u00060\u0007j\u0002`\b2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0014\u001a\u00028\u0000H\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\n2\u0006\u0010\f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001e\u001a\u00020\u00032\u0006\u0010\f\u001a\u00028\u00002\u0006\u0010\u001d\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\nH\u0016¢\u0006\u0004\b \u0010!R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u001a\u0010(\u001a\u00020\n8\u0016X\u0096D¢\u0006\f\n\u0004\b\u0010\u0010&\u001a\u0004\b'\u0010!¨\u0006+"}, d2 = {"Landroidx/navigation/g3;", "T", "", "", "isNullableAllowed", "<init>", "(Z)V", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "bundle", "", "key", "value", "", "k", "(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Object;)V", "b", "(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/Object;", "i", "(Ljava/lang/String;)Ljava/lang/Object;", "previousValue", "j", "(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;", "g", "(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;", "h", "(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;", "l", "(Ljava/lang/Object;)Ljava/lang/String;", "other", "m", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "toString", "()Ljava/lang/String;", "a", "Z", "f", "()Z", "Ljava/lang/String;", "c", "name", "e", "d", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class g3<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    public static final b f59069c = new b();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final g3<Integer> f59070d = new y(false);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final g3<Integer> f59071e = new a(false);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final g3<int[]> f59072f = new w(true);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final g3<List<Integer>> f59073g = new x(true);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final g3<Long> f59074h = new b0(false);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final g3<long[]> f59075i = new z(true);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final g3<List<Long>> f59076j = new a0(true);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final g3<Float> f59077k = new u(false);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final g3<float[]> f59078l = new s(true);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final g3<List<Float>> f59079m = new t(true);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final g3<Boolean> f59080n = new q(false);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final g3<boolean[]> f59081o = new o(true);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final g3<List<Boolean>> f59082p = new p(true);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final g3<String> f59083q = new g4(true);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final g3<String[]> f59084r = new e4(true);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final g3<List<String>> f59085s = new f4(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f59086a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final String f59087b = "nav_type";

    /* JADX INFO: compiled from: NavType.android.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J-\u0010\n\u001a\u00020\t2\n\u0010\u0005\u001a\u00060\u0003j\u0002`\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00022\n\u0010\u0005\u001a\u00060\u0003j\u0002`\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0097\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"androidx/navigation/g3$a", "Landroidx/navigation/g3;", "", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "bundle", "", "key", "value", "", "p", "(Landroid/os/Bundle;Ljava/lang/String;I)V", "n", "(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/Integer;", "o", "(Ljava/lang/String;)Ljava/lang/Integer;", "c", "()Ljava/lang/String;", "name", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nNavType.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavType.android.kt\nandroidx/navigation/NavType$Companion$ReferenceType$1\n+ 2 SavedState.kt\nandroidx/savedstate/SavedStateKt__SavedStateKt\n*L\n1#1,478:1\n106#2:479\n90#2:480\n*S KotlinDebug\n*F\n+ 1 NavType.android.kt\nandroidx/navigation/NavType$Companion$ReferenceType$1\n*L\n168#1:479\n173#1:480\n*E\n"})
    public static final class a extends g3<Integer> {
        a() {
            super(false);
        }

        @Override // androidx.navigation.g3
        public String c() {
            return "reference";
        }

        @Override // androidx.navigation.g3
        public /* bridge */ /* synthetic */ void k(Bundle bundle, String str, Integer num) {
            p(bundle, str, num.intValue());
        }

        @Override // androidx.navigation.g3
        @androidx.annotation.c
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public Integer b(Bundle bundle, String key) {
            Intrinsics.p(bundle, "bundle");
            Intrinsics.p(key, "key");
            return Integer.valueOf(androidx.savedstate.f.G(bundle, key));
        }

        @Override // androidx.navigation.g3
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public Integer o(String value) {
            int i10;
            Intrinsics.p(value, "value");
            if (StringsKt.J2(value, "0x", false, 2, null)) {
                String strSubstring = value.substring(2);
                Intrinsics.o(strSubstring, "substring(...)");
                CharsKt.a(16);
                i10 = Integer.parseInt(strSubstring, 16);
            } else {
                i10 = Integer.parseInt(value);
            }
            return Integer.valueOf(i10);
        }

        public void p(Bundle bundle, String key, @androidx.annotation.c int i10) {
            Intrinsics.p(bundle, "bundle");
            Intrinsics.p(key, "key");
            bundle.putInt(key, i10);
        }
    }

    /* JADX INFO: compiled from: NavType.android.kt */
    @Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0016\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0010\u0018\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0017¢\u0006\u0004\b\b\u0010\tJ)\u0010\u000e\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00072\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\n2\u0006\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\u0006\u0010\u0010\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0017R\u001c\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0017R\"\u0010\u001c\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u001b0\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0017R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u0017R\u001c\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b \u0010\u0017R\"\u0010!\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001b0\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0017R\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0017R\u001c\u0010%\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010$0\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b%\u0010\u0017R\"\u0010&\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\"\u0018\u00010\u001b0\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b&\u0010\u0017R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020\f0\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b'\u0010\u0017R\u001c\u0010)\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010(0\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b)\u0010\u0017R\"\u0010*\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u001b0\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b*\u0010\u0017R\u001c\u0010+\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b+\u0010\u0017R\"\u0010-\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010,0\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b-\u0010\u0017R\"\u0010.\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u001b0\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b.\u0010\u0017¨\u0006/"}, d2 = {"Landroidx/navigation/g3$b;", "", "<init>", "()V", "", "type", "packageName", "Landroidx/navigation/g3;", "a", "(Ljava/lang/String;Ljava/lang/String;)Landroidx/navigation/g3;", "Ljava/lang/Class;", "clazz", "", "isArray", "d", "(Ljava/lang/Class;Z)Landroidx/navigation/g3;", "value", "b", "(Ljava/lang/String;)Landroidx/navigation/g3;", "c", "(Ljava/lang/Object;)Landroidx/navigation/g3;", "", "IntType", "Landroidx/navigation/g3;", "ReferenceType", "", "IntArrayType", "", "IntListType", "", "LongType", "", "LongArrayType", "LongListType", "", "FloatType", "", "FloatArrayType", "FloatListType", "BoolType", "", "BoolArrayType", "BoolListType", "StringType", "", "StringArrayType", "StringListType", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b {
        private b() {
        }

        @JvmStatic
        @qd.l
        public g3<?> a(@qd.m String str, @qd.m String str2) {
            g3<?> g3VarA = h3.a(str);
            if (g3VarA != null) {
                return g3VarA;
            }
            g3<Integer> g3Var = g3.f59071e;
            if (Intrinsics.g(g3Var.c(), str)) {
                return g3Var;
            }
            if (str == null || str.length() == 0) {
                return g3.f59083q;
            }
            try {
                String strConcat = (!StringsKt.J2(str, ".", false, 2, null) || str2 == null) ? str : str2.concat(str);
                boolean zB2 = StringsKt.b2(str, "[]", false, 2, null);
                if (zB2) {
                    strConcat = strConcat.substring(0, strConcat.length() - 2);
                    Intrinsics.o(strConcat, "substring(...)");
                }
                g3<?> g3VarD = d(Class.forName(strConcat), zB2);
                if (g3VarD != null) {
                    return g3VarD;
                }
                throw new IllegalArgumentException((strConcat + " is not Serializable or Parcelable.").toString());
            } catch (ClassNotFoundException e10) {
                throw new RuntimeException(e10);
            }
        }

        @JvmStatic
        @qd.l
        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        public final g3<Object> b(@qd.l String value) {
            Intrinsics.p(value, "value");
            return h3.b(value);
        }

        @JvmStatic
        @qd.l
        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        public final g3<Object> c(@qd.m Object obj) {
            g3<Object> g3VarC = h3.c(obj);
            if (g3VarC != null) {
                return g3VarC;
            }
            if ((obj instanceof Object[]) && (((Object[]) obj) instanceof String[])) {
                g3<String[]> g3Var = g3.f59084r;
                Intrinsics.n(g3Var, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any>");
                return g3Var;
            }
            Intrinsics.m(obj);
            if (obj.getClass().isArray()) {
                Class<?> componentType = obj.getClass().getComponentType();
                Intrinsics.m(componentType);
                if (Parcelable.class.isAssignableFrom(componentType)) {
                    Class<?> componentType2 = obj.getClass().getComponentType();
                    Intrinsics.n(componentType2, "null cannot be cast to non-null type java.lang.Class<android.os.Parcelable>");
                    return new d(componentType2);
                }
            }
            if (obj.getClass().isArray()) {
                Class<?> componentType3 = obj.getClass().getComponentType();
                Intrinsics.m(componentType3);
                if (Serializable.class.isAssignableFrom(componentType3)) {
                    Class<?> componentType4 = obj.getClass().getComponentType();
                    Intrinsics.n(componentType4, "null cannot be cast to non-null type java.lang.Class<java.io.Serializable>");
                    return new f(componentType4);
                }
            }
            if (obj instanceof Parcelable) {
                return new e(obj.getClass());
            }
            if (obj instanceof Enum) {
                return new c(obj.getClass());
            }
            if (obj instanceof Serializable) {
                return new g(obj.getClass());
            }
            throw new IllegalArgumentException(f3.a(obj, new StringBuilder("Object of type "), " is not supported for navigation arguments."));
        }

        @qd.m
        public final g3<?> d(@qd.l Class<?> clazz, boolean z10) {
            Intrinsics.p(clazz, "clazz");
            if (Parcelable.class.isAssignableFrom(clazz)) {
                return z10 ? new d(clazz) : new e(clazz);
            }
            if (Enum.class.isAssignableFrom(clazz) && !z10) {
                return new c(clazz);
            }
            if (Serializable.class.isAssignableFrom(clazz)) {
                return z10 ? new f(clazz) : new g(clazz);
            }
            return null;
        }

        public b(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: NavType.android.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u0000*\f\b\u0001\u0010\u0002*\u0006\u0012\u0002\b\u00030\u00012\b\u0012\u0004\u0012\u00028\u00010\u0003B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00028\u00012\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Landroidx/navigation/g3$c;", "", "D", "Landroidx/navigation/g3$g;", "Ljava/lang/Class;", "type", "<init>", "(Ljava/lang/Class;)V", "", "value", "q", "(Ljava/lang/String;)Ljava/lang/Enum;", "u", "Ljava/lang/Class;", "c", "()Ljava/lang/String;", "name", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nNavType.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavType.android.kt\nandroidx/navigation/NavType$EnumType\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,478:1\n1#2:479\n1310#3,2:480\n*S KotlinDebug\n*F\n+ 1 NavType.android.kt\nandroidx/navigation/NavType$EnumType\n*L\n401#1:480,2\n*E\n"})
    public static final class c<D extends Enum<?>> extends g<D> {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        @qd.l
        private final Class<D> f59088u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(@qd.l Class<D> type) {
            super(false, type);
            Intrinsics.p(type, "type");
            if (type.isEnum()) {
                this.f59088u = type;
                return;
            }
            throw new IllegalArgumentException((type + " is not an Enum type.").toString());
        }

        @Override // androidx.navigation.g3.g, androidx.navigation.g3
        @qd.l
        public String c() {
            return this.f59088u.getName();
        }

        @Override // androidx.navigation.g3.g
        @qd.l
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public D o(@qd.l String value) {
            D d10;
            Intrinsics.p(value, "value");
            D[] enumConstants = this.f59088u.getEnumConstants();
            Intrinsics.o(enumConstants, "getEnumConstants(...)");
            int length = enumConstants.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    d10 = null;
                    break;
                }
                d10 = enumConstants[i10];
                if (StringsKt.c2(d10.name(), value, true)) {
                    break;
                }
                i10++;
            }
            D d11 = d10;
            if (d11 != null) {
                return d11;
            }
            StringBuilder sbA = androidx.appcompat.view.g.a("Enum value ", value, " not found for type ");
            sbA.append(this.f59088u.getName());
            sbA.append(org.apache.commons.io.j.f116242a);
            throw new IllegalArgumentException(sbA.toString());
        }
    }

    /* JADX INFO: compiled from: NavType.android.kt */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\u0018\u0000*\b\b\u0001\u0010\u0002*\u00020\u00012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00040\u0003B\u0015\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ3\u0010\u0010\u001a\u00020\u000f2\n\u0010\u000b\u001a\u00060\tj\u0002`\n2\u0006\u0010\r\u001a\u00020\f2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J,\u0010\u0012\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00042\n\u0010\u000b\u001a\u00060\tj\u0002`\n2\u0006\u0010\r\u001a\u00020\fH\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00010\u00042\u0006\u0010\u000e\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0096\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ/\u0010\u001e\u001a\u00020\u00182\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00042\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u001e\u0010\u001fR \u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00040\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010%\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$¨\u0006&"}, d2 = {"Landroidx/navigation/g3$d;", "Landroid/os/Parcelable;", "D", "Landroidx/navigation/g3;", "", "Ljava/lang/Class;", "type", "<init>", "(Ljava/lang/Class;)V", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "bundle", "", "key", "value", "", "p", "(Landroid/os/Bundle;Ljava/lang/String;[Landroid/os/Parcelable;)V", "n", "(Landroid/os/Bundle;Ljava/lang/String;)[Landroid/os/Parcelable;", "o", "(Ljava/lang/String;)[Landroid/os/Parcelable;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "q", "([Landroid/os/Parcelable;[Landroid/os/Parcelable;)Z", "t", "Ljava/lang/Class;", "arrayType", "c", "()Ljava/lang/String;", "name", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class d<D extends Parcelable> extends g3<D[]> {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        @qd.l
        private final Class<D[]> f59089t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(@qd.l Class<D> type) {
            super(true);
            Intrinsics.p(type, "type");
            if (!Parcelable.class.isAssignableFrom(type)) {
                throw new IllegalArgumentException((type + " does not implement Parcelable.").toString());
            }
            try {
                this.f59089t = (Class<D[]>) Class.forName("[L" + type.getName() + ';');
            } catch (ClassNotFoundException e10) {
                throw new RuntimeException(e10);
            }
        }

        @Override // androidx.navigation.g3
        @qd.l
        public String c() {
            return this.f59089t.getName();
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !d.class.equals(obj.getClass())) {
                return false;
            }
            return Intrinsics.g(this.f59089t, ((d) obj).f59089t);
        }

        public int hashCode() {
            return this.f59089t.hashCode();
        }

        @Override // androidx.navigation.g3
        /* JADX INFO: renamed from: i */
        public /* bridge */ /* synthetic */ Object o(String str) {
            o(str);
            throw null;
        }

        @Override // androidx.navigation.g3
        public boolean m(Object obj, Object obj2) {
            return ArraysKt.g((Parcelable[]) obj, (Parcelable[]) obj2);
        }

        @Override // androidx.navigation.g3
        @qd.m
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public D[] b(@qd.l Bundle bundle, @qd.l String key) {
            Intrinsics.p(bundle, "bundle");
            Intrinsics.p(key, "key");
            return (D[]) ((Parcelable[]) bundle.get(key));
        }

        @qd.l
        public D[] o(@qd.l String value) {
            Intrinsics.p(value, "value");
            throw new UnsupportedOperationException("Arrays don't support default values.");
        }

        @Override // androidx.navigation.g3
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public void k(@qd.l Bundle bundle, @qd.l String key, @qd.m D[] dArr) {
            Intrinsics.p(bundle, "bundle");
            Intrinsics.p(key, "key");
            this.f59089t.cast(dArr);
            bundle.putParcelableArray(key, dArr);
        }

        public boolean q(@qd.m D[] dArr, @qd.m D[] dArr2) {
            return ArraysKt.g(dArr, dArr2);
        }
    }

    /* JADX INFO: compiled from: NavType.android.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u00028\u00010\u0002B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J+\u0010\u000e\u001a\u00020\r2\n\u0010\t\u001a\u00060\u0007j\u0002`\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ&\u0010\u0010\u001a\u0004\u0018\u00018\u00012\n\u0010\t\u001a\u00060\u0007j\u0002`\b2\u0006\u0010\u000b\u001a\u00020\nH\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00028\u00012\u0006\u0010\f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010 \u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Landroidx/navigation/g3$e;", "D", "Landroidx/navigation/g3;", "Ljava/lang/Class;", "type", "<init>", "(Ljava/lang/Class;)V", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "bundle", "", "key", "value", "", "k", "(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Object;)V", "b", "(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/Object;", "i", "(Ljava/lang/String;)Ljava/lang/Object;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "t", "Ljava/lang/Class;", "c", "()Ljava/lang/String;", "name", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class e<D> extends g3<D> {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        @qd.l
        private final Class<D> f59090t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(@qd.l Class<D> type) {
            super(true);
            Intrinsics.p(type, "type");
            if (Parcelable.class.isAssignableFrom(type) || Serializable.class.isAssignableFrom(type)) {
                this.f59090t = type;
                return;
            }
            throw new IllegalArgumentException((type + " does not implement Parcelable or Serializable.").toString());
        }

        @Override // androidx.navigation.g3
        @qd.m
        public D b(@qd.l Bundle bundle, @qd.l String key) {
            Intrinsics.p(bundle, "bundle");
            Intrinsics.p(key, "key");
            return (D) bundle.get(key);
        }

        @Override // androidx.navigation.g3
        @qd.l
        public String c() {
            return this.f59090t.getName();
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !e.class.equals(obj.getClass())) {
                return false;
            }
            return Intrinsics.g(this.f59090t, ((e) obj).f59090t);
        }

        public int hashCode() {
            return this.f59090t.hashCode();
        }

        @Override // androidx.navigation.g3
        /* JADX INFO: renamed from: i */
        public D o(@qd.l String value) {
            Intrinsics.p(value, "value");
            throw new UnsupportedOperationException("Parcelables don't support default values.");
        }

        @Override // androidx.navigation.g3
        public void k(@qd.l Bundle bundle, @qd.l String key, D d10) {
            Intrinsics.p(bundle, "bundle");
            Intrinsics.p(key, "key");
            this.f59090t.cast(d10);
            if (d10 == null || (d10 instanceof Parcelable)) {
                bundle.putParcelable(key, (Parcelable) d10);
            } else if (d10 instanceof Serializable) {
                bundle.putSerializable(key, (Serializable) d10);
            }
        }
    }

    /* JADX INFO: compiled from: NavType.android.kt */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\u0018\u0000*\b\b\u0001\u0010\u0002*\u00020\u00012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00040\u0003B\u0015\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ3\u0010\u0010\u001a\u00020\u000f2\n\u0010\u000b\u001a\u00060\tj\u0002`\n2\u0006\u0010\r\u001a\u00020\f2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J,\u0010\u0012\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00042\n\u0010\u000b\u001a\u00060\tj\u0002`\n2\u0006\u0010\r\u001a\u00020\fH\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00010\u00042\u0006\u0010\u000e\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0096\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ/\u0010\u001e\u001a\u00020\u00182\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00042\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u001e\u0010\u001fR \u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00040\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010%\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$¨\u0006&"}, d2 = {"Landroidx/navigation/g3$f;", "Ljava/io/Serializable;", "D", "Landroidx/navigation/g3;", "", "Ljava/lang/Class;", "type", "<init>", "(Ljava/lang/Class;)V", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "bundle", "", "key", "value", "", "p", "(Landroid/os/Bundle;Ljava/lang/String;[Ljava/io/Serializable;)V", "n", "(Landroid/os/Bundle;Ljava/lang/String;)[Ljava/io/Serializable;", "o", "(Ljava/lang/String;)[Ljava/io/Serializable;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "q", "([Ljava/io/Serializable;[Ljava/io/Serializable;)Z", "t", "Ljava/lang/Class;", "arrayType", "c", "()Ljava/lang/String;", "name", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class f<D extends Serializable> extends g3<D[]> {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        @qd.l
        private final Class<D[]> f59091t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(@qd.l Class<D> type) {
            super(true);
            Intrinsics.p(type, "type");
            if (!Serializable.class.isAssignableFrom(type)) {
                throw new IllegalArgumentException((type + " does not implement Serializable.").toString());
            }
            try {
                this.f59091t = (Class<D[]>) Class.forName("[L" + type.getName() + ';');
            } catch (ClassNotFoundException e10) {
                throw new RuntimeException(e10);
            }
        }

        @Override // androidx.navigation.g3
        @qd.l
        public String c() {
            return this.f59091t.getName();
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !f.class.equals(obj.getClass())) {
                return false;
            }
            return Intrinsics.g(this.f59091t, ((f) obj).f59091t);
        }

        public int hashCode() {
            return this.f59091t.hashCode();
        }

        @Override // androidx.navigation.g3
        /* JADX INFO: renamed from: i */
        public /* bridge */ /* synthetic */ Object o(String str) {
            o(str);
            throw null;
        }

        @Override // androidx.navigation.g3
        public boolean m(Object obj, Object obj2) {
            return ArraysKt.g((Serializable[]) obj, (Serializable[]) obj2);
        }

        @Override // androidx.navigation.g3
        @qd.m
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public D[] b(@qd.l Bundle bundle, @qd.l String key) {
            Intrinsics.p(bundle, "bundle");
            Intrinsics.p(key, "key");
            return (D[]) ((Serializable[]) bundle.get(key));
        }

        @qd.l
        public D[] o(@qd.l String value) {
            Intrinsics.p(value, "value");
            throw new UnsupportedOperationException("Arrays don't support default values.");
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.navigation.g3
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public void k(@qd.l Bundle bundle, @qd.l String key, @qd.m D[] dArr) {
            Intrinsics.p(bundle, "bundle");
            Intrinsics.p(key, "key");
            this.f59091t.cast(dArr);
            bundle.putSerializable(key, dArr);
        }

        public boolean q(@qd.m D[] dArr, @qd.m D[] dArr2) {
            return ArraysKt.g(dArr, dArr2);
        }
    }

    public g3(boolean z10) {
        this.f59086a = z10;
    }

    @JvmStatic
    @qd.l
    public static g3<?> a(@qd.m String str, @qd.m String str2) {
        return f59069c.a(str, str2);
    }

    @JvmStatic
    @qd.l
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public static final g3<Object> d(@qd.l String str) {
        return f59069c.b(str);
    }

    @JvmStatic
    @qd.l
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public static final g3<Object> e(@qd.m Object obj) {
        return f59069c.c(obj);
    }

    @qd.m
    public abstract T b(@qd.l Bundle bundle, @qd.l String str);

    @qd.l
    public String c() {
        return this.f59087b;
    }

    public boolean f() {
        return this.f59086a;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public final T g(@qd.l Bundle bundle, @qd.l String key, @qd.l String value) {
        Intrinsics.p(bundle, "bundle");
        Intrinsics.p(key, "key");
        Intrinsics.p(value, "value");
        return (T) h3.d(this, bundle, key, value);
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public final T h(@qd.l Bundle bundle, @qd.l String key, @qd.m String str, T t10) {
        Intrinsics.p(bundle, "bundle");
        Intrinsics.p(key, "key");
        return (T) h3.e(this, bundle, key, str, t10);
    }

    /* JADX INFO: renamed from: i */
    public abstract T o(@qd.l String str);

    public T j(@qd.l String value, T t10) {
        Intrinsics.p(value, "value");
        return o(value);
    }

    public abstract void k(@qd.l Bundle bundle, @qd.l String str, T t10);

    @qd.l
    public String l(T t10) {
        return String.valueOf(t10);
    }

    public boolean m(T t10, T t11) {
        return Intrinsics.g(t10, t11);
    }

    @qd.l
    public String toString() {
        return c();
    }

    /* JADX INFO: compiled from: NavType.android.kt */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\b\u0016\u0018\u0000*\b\b\u0001\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00010\u0003B\u0017\b\u0016\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u001f\b\u0010\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004¢\u0006\u0004\b\u0006\u0010\nJ+\u0010\u0012\u001a\u00020\u00112\n\u0010\r\u001a\u00060\u000bj\u0002`\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J&\u0010\u0014\u001a\u0004\u0018\u00018\u00012\n\u0010\r\u001a\u00060\u000bj\u0002`\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00028\u00012\u0006\u0010\u0010\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0096\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010#\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Landroidx/navigation/g3$g;", "Ljava/io/Serializable;", "D", "Landroidx/navigation/g3;", "Ljava/lang/Class;", "type", "<init>", "(Ljava/lang/Class;)V", "", "nullableAllowed", "(ZLjava/lang/Class;)V", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "bundle", "", "key", "value", "", "p", "(Landroid/os/Bundle;Ljava/lang/String;Ljava/io/Serializable;)V", "n", "(Landroid/os/Bundle;Ljava/lang/String;)Ljava/io/Serializable;", "o", "(Ljava/lang/String;)Ljava/io/Serializable;", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "t", "Ljava/lang/Class;", "c", "()Ljava/lang/String;", "name", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nNavType.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavType.android.kt\nandroidx/navigation/NavType$SerializableType\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,478:1\n1#2:479\n*E\n"})
    public static class g<D extends Serializable> extends g3<D> {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        @qd.l
        private final Class<D> f59092t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(@qd.l Class<D> type) {
            super(true);
            Intrinsics.p(type, "type");
            if (!Serializable.class.isAssignableFrom(type)) {
                throw new IllegalArgumentException((type + " does not implement Serializable.").toString());
            }
            if (!type.isEnum()) {
                this.f59092t = type;
                return;
            }
            throw new IllegalArgumentException((type + " is an Enum. You should use EnumType instead.").toString());
        }

        @Override // androidx.navigation.g3
        @qd.l
        public String c() {
            return this.f59092t.getName();
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof g) {
                return Intrinsics.g(this.f59092t, ((g) obj).f59092t);
            }
            return false;
        }

        public int hashCode() {
            return this.f59092t.hashCode();
        }

        @Override // androidx.navigation.g3
        @qd.m
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public D b(@qd.l Bundle bundle, @qd.l String key) {
            Intrinsics.p(bundle, "bundle");
            Intrinsics.p(key, "key");
            return (D) bundle.get(key);
        }

        @Override // androidx.navigation.g3
        @qd.l
        public D o(@qd.l String value) {
            Intrinsics.p(value, "value");
            throw new UnsupportedOperationException("Serializables don't support default values.");
        }

        @Override // androidx.navigation.g3
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public void k(@qd.l Bundle bundle, @qd.l String key, @qd.l D value) {
            Intrinsics.p(bundle, "bundle");
            Intrinsics.p(key, "key");
            Intrinsics.p(value, "value");
            this.f59092t.cast(value);
            bundle.putSerializable(key, value);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(boolean z10, @qd.l Class<D> type) {
            super(z10);
            Intrinsics.p(type, "type");
            if (Serializable.class.isAssignableFrom(type)) {
                this.f59092t = type;
                return;
            }
            throw new IllegalArgumentException((type + " does not implement Serializable.").toString());
        }
    }
}