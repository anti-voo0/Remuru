package kotlin.jvm.internal;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import kotlin.Function;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function10;
import kotlin.jvm.functions.Function11;
import kotlin.jvm.functions.Function12;
import kotlin.jvm.functions.Function13;
import kotlin.jvm.functions.Function14;
import kotlin.jvm.functions.Function15;
import kotlin.jvm.functions.Function16;
import kotlin.jvm.functions.Function17;
import kotlin.jvm.functions.Function18;
import kotlin.jvm.functions.Function19;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function20;
import kotlin.jvm.functions.Function21;
import kotlin.jvm.functions.Function22;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.functions.Function7;
import kotlin.jvm.functions.Function8;
import kotlin.jvm.functions.Function9;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.jvm.internal.markers.KMutableCollection;
import kotlin.jvm.internal.markers.KMutableIterable;
import kotlin.jvm.internal.markers.KMutableIterator;
import kotlin.jvm.internal.markers.KMutableList;
import kotlin.jvm.internal.markers.KMutableListIterator;
import kotlin.jvm.internal.markers.KMutableMap;
import kotlin.jvm.internal.markers.KMutableSet;

/* JADX INFO: loaded from: classes7.dex */
public class TypeIntrinsics {
    public static int A(Object obj) {
        if (obj instanceof FunctionBase) {
            return ((FunctionBase) obj).getArity();
        }
        if (obj instanceof Function0) {
            return 0;
        }
        if (obj instanceof Function1) {
            return 1;
        }
        if (obj instanceof Function2) {
            return 2;
        }
        if (obj instanceof Function3) {
            return 3;
        }
        if (obj instanceof Function4) {
            return 4;
        }
        if (obj instanceof Function5) {
            return 5;
        }
        if (obj instanceof Function6) {
            return 6;
        }
        if (obj instanceof Function7) {
            return 7;
        }
        if (obj instanceof Function8) {
            return 8;
        }
        if (obj instanceof Function9) {
            return 9;
        }
        if (obj instanceof Function10) {
            return 10;
        }
        if (obj instanceof Function11) {
            return 11;
        }
        if (obj instanceof Function12) {
            return 12;
        }
        if (obj instanceof Function13) {
            return 13;
        }
        if (obj instanceof Function14) {
            return 14;
        }
        if (obj instanceof Function15) {
            return 15;
        }
        if (obj instanceof Function16) {
            return 16;
        }
        if (obj instanceof Function17) {
            return 17;
        }
        if (obj instanceof Function18) {
            return 18;
        }
        if (obj instanceof Function19) {
            return 19;
        }
        if (obj instanceof Function20) {
            return 20;
        }
        if (obj instanceof Function21) {
            return 21;
        }
        return obj instanceof Function22 ? 22 : -1;
    }

    public static boolean B(Object obj, int i10) {
        return (obj instanceof Function) && A(obj) == i10;
    }

    public static boolean C(Object obj) {
        if (obj instanceof Collection) {
            return !(obj instanceof KMappedMarker) || (obj instanceof KMutableCollection);
        }
        return false;
    }

    public static boolean D(Object obj) {
        if (obj instanceof Iterable) {
            return !(obj instanceof KMappedMarker) || (obj instanceof KMutableIterable);
        }
        return false;
    }

    public static boolean E(Object obj) {
        if (obj instanceof Iterator) {
            return !(obj instanceof KMappedMarker) || (obj instanceof KMutableIterator);
        }
        return false;
    }

    public static boolean F(Object obj) {
        if (obj instanceof List) {
            return !(obj instanceof KMappedMarker) || (obj instanceof KMutableList);
        }
        return false;
    }

    public static boolean G(Object obj) {
        if (obj instanceof ListIterator) {
            return !(obj instanceof KMappedMarker) || (obj instanceof KMutableListIterator);
        }
        return false;
    }

    public static boolean H(Object obj) {
        if (obj instanceof Map) {
            return !(obj instanceof KMappedMarker) || (obj instanceof KMutableMap);
        }
        return false;
    }

    public static boolean I(Object obj) {
        if (obj instanceof Map.Entry) {
            return !(obj instanceof KMappedMarker) || (obj instanceof KMutableMap.Entry);
        }
        return false;
    }

    public static boolean J(Object obj) {
        if (obj instanceof Set) {
            return !(obj instanceof KMappedMarker) || (obj instanceof KMutableSet);
        }
        return false;
    }

    private static <T extends Throwable> T K(T t10) {
        Intrinsics.B(t10, TypeIntrinsics.class.getName());
        return t10;
    }

    public static ClassCastException L(ClassCastException classCastException) {
        K(classCastException);
        throw classCastException;
    }

    public static void M(Object obj, String str) {
        N((obj == null ? "null" : obj.getClass().getName()) + " cannot be cast to " + str);
        throw null;
    }

    public static void N(String str) {
        ClassCastException classCastException = new ClassCastException(str);
        K(classCastException);
        throw classCastException;
    }

    public static Collection a(Object obj) {
        if (!(obj instanceof KMappedMarker) || (obj instanceof KMutableCollection)) {
            return s(obj);
        }
        M(obj, "kotlin.collections.MutableCollection");
        throw null;
    }

    public static Collection b(Object obj, String str) {
        if (!(obj instanceof KMappedMarker) || (obj instanceof KMutableCollection)) {
            return s(obj);
        }
        N(str);
        throw null;
    }

    public static Iterable c(Object obj) {
        if (!(obj instanceof KMappedMarker) || (obj instanceof KMutableIterable)) {
            return t(obj);
        }
        M(obj, "kotlin.collections.MutableIterable");
        throw null;
    }

    public static Iterable d(Object obj, String str) {
        if (!(obj instanceof KMappedMarker) || (obj instanceof KMutableIterable)) {
            return t(obj);
        }
        N(str);
        throw null;
    }

    public static Iterator e(Object obj) {
        if (!(obj instanceof KMappedMarker) || (obj instanceof KMutableIterator)) {
            return u(obj);
        }
        M(obj, "kotlin.collections.MutableIterator");
        throw null;
    }

    public static Iterator f(Object obj, String str) {
        if (!(obj instanceof KMappedMarker) || (obj instanceof KMutableIterator)) {
            return u(obj);
        }
        N(str);
        throw null;
    }

    public static List g(Object obj) {
        if (!(obj instanceof KMappedMarker) || (obj instanceof KMutableList)) {
            return v(obj);
        }
        M(obj, "kotlin.collections.MutableList");
        throw null;
    }

    public static List h(Object obj, String str) {
        if (!(obj instanceof KMappedMarker) || (obj instanceof KMutableList)) {
            return v(obj);
        }
        N(str);
        throw null;
    }

    public static ListIterator i(Object obj) {
        if (!(obj instanceof KMappedMarker) || (obj instanceof KMutableListIterator)) {
            return w(obj);
        }
        M(obj, "kotlin.collections.MutableListIterator");
        throw null;
    }

    public static ListIterator j(Object obj, String str) {
        if (!(obj instanceof KMappedMarker) || (obj instanceof KMutableListIterator)) {
            return w(obj);
        }
        N(str);
        throw null;
    }

    public static Map k(Object obj) {
        if (!(obj instanceof KMappedMarker) || (obj instanceof KMutableMap)) {
            return x(obj);
        }
        M(obj, "kotlin.collections.MutableMap");
        throw null;
    }

    public static Map l(Object obj, String str) {
        if (!(obj instanceof KMappedMarker) || (obj instanceof KMutableMap)) {
            return x(obj);
        }
        N(str);
        throw null;
    }

    public static Map.Entry m(Object obj) {
        if (!(obj instanceof KMappedMarker) || (obj instanceof KMutableMap.Entry)) {
            return y(obj);
        }
        M(obj, "kotlin.collections.MutableMap.MutableEntry");
        throw null;
    }

    public static Map.Entry n(Object obj, String str) {
        if (!(obj instanceof KMappedMarker) || (obj instanceof KMutableMap.Entry)) {
            return y(obj);
        }
        N(str);
        throw null;
    }

    public static Set o(Object obj) {
        if (!(obj instanceof KMappedMarker) || (obj instanceof KMutableSet)) {
            return z(obj);
        }
        M(obj, "kotlin.collections.MutableSet");
        throw null;
    }

    public static Set p(Object obj, String str) {
        if (!(obj instanceof KMappedMarker) || (obj instanceof KMutableSet)) {
            return z(obj);
        }
        N(str);
        throw null;
    }

    public static Object q(Object obj, int i10) {
        if (obj == null || B(obj, i10)) {
            return obj;
        }
        M(obj, "kotlin.jvm.functions.Function" + i10);
        throw null;
    }

    public static Object r(Object obj, int i10, String str) {
        if (obj == null || B(obj, i10)) {
            return obj;
        }
        N(str);
        throw null;
    }

    public static Collection s(Object obj) {
        try {
            return (Collection) obj;
        } catch (ClassCastException e10) {
            K(e10);
            throw e10;
        }
    }

    public static Iterable t(Object obj) {
        try {
            return (Iterable) obj;
        } catch (ClassCastException e10) {
            K(e10);
            throw e10;
        }
    }

    public static Iterator u(Object obj) {
        try {
            return (Iterator) obj;
        } catch (ClassCastException e10) {
            K(e10);
            throw e10;
        }
    }

    public static List v(Object obj) {
        try {
            return (List) obj;
        } catch (ClassCastException e10) {
            K(e10);
            throw e10;
        }
    }

    public static ListIterator w(Object obj) {
        try {
            return (ListIterator) obj;
        } catch (ClassCastException e10) {
            K(e10);
            throw e10;
        }
    }

    public static Map x(Object obj) {
        try {
            return (Map) obj;
        } catch (ClassCastException e10) {
            K(e10);
            throw e10;
        }
    }

    public static Map.Entry y(Object obj) {
        try {
            return (Map.Entry) obj;
        } catch (ClassCastException e10) {
            K(e10);
            throw e10;
        }
    }

    public static Set z(Object obj) {
        try {
            return (Set) obj;
        } catch (ClassCastException e10) {
            K(e10);
            throw e10;
        }
    }
}