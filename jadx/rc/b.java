package rc;

import androidx.camera.camera2.internal.q2;
import java.util.Arrays;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;
import java.util.StringJoiner;

/* JADX INFO: compiled from: I18nConversionCategory.java */
/* JADX INFO: loaded from: classes7.dex */
public enum b {
    UNUSED(null, null),
    GENERAL(null, null),
    DATE(new Class[]{Date.class, Number.class}, new String[]{"date", "time"}),
    NUMBER(new Class[]{Number.class}, new String[]{"number", "choice"});

    private static final b[] conversionCategoriesForIntersect;
    private static final b[] namedCategories;
    public final String[] strings;
    public final Class<?>[] types;

    static {
        b bVar = DATE;
        b bVar2 = NUMBER;
        namedCategories = new b[]{bVar, bVar2};
        conversionCategoriesForIntersect = new b[]{bVar, bVar2};
    }

    b(Class[] clsArr, String[] strArr) {
        this.types = clsArr;
        this.strings = strArr;
    }

    private static <E> Set<E> b(E[] eArr) {
        return new HashSet(Arrays.asList(eArr));
    }

    public static b c(b bVar, b bVar2) {
        b bVar3 = UNUSED;
        if (bVar != bVar3) {
            if (bVar2 != bVar3) {
                b bVar4 = GENERAL;
                if (bVar != bVar4) {
                    if (bVar2 != bVar4) {
                        Set setB = b(bVar.types);
                        setB.retainAll(b(bVar2.types));
                        for (b bVar5 : conversionCategoriesForIntersect) {
                            if (b(bVar5.types).equals(setB)) {
                                return bVar5;
                            }
                        }
                        throw new RuntimeException();
                    }
                }
            }
            return bVar;
        }
        return bVar2;
    }

    public static boolean e(b bVar, b bVar2) {
        return c(bVar, bVar2) == bVar;
    }

    public static b f(String str) {
        String lowerCase = str.toLowerCase();
        for (b bVar : namedCategories) {
            for (String str2 : bVar.strings) {
                if (str2.equals(lowerCase)) {
                    return bVar;
                }
            }
        }
        throw new IllegalArgumentException(q2.a("Invalid format type ", lowerCase));
    }

    public static b g(b bVar, b bVar2) {
        b bVar3 = UNUSED;
        return (bVar == bVar3 || bVar2 == bVar3 || bVar == (bVar3 = GENERAL) || bVar2 == bVar3 || bVar == (bVar3 = DATE) || bVar2 == bVar3) ? bVar3 : NUMBER;
    }

    public boolean d(Class<?> cls) {
        Class<?>[] clsArr = this.types;
        if (clsArr == null || cls == Void.TYPE) {
            return true;
        }
        for (Class<?> cls2 : clsArr) {
            if (cls2.isAssignableFrom(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        StringBuilder sb2 = new StringBuilder(name());
        if (this.types == null) {
            sb2.append(" conversion category (all types)");
        } else {
            StringJoiner stringJoiner = new StringJoiner(", ", " conversion category (one of: ", ")");
            for (Class<?> cls : this.types) {
                stringJoiner.add(cls.getCanonicalName());
            }
            sb2.append(stringJoiner);
        }
        return sb2.toString();
    }
}