package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.i1;
import com.hivemq.client.internal.shaded.io.netty.util.internal.StringUtil;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;

/* JADX INFO: compiled from: MessageLiteToString.java */
/* JADX INFO: loaded from: classes2.dex */
final class k2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f44894a = "List";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f44895b = "OrBuilderList";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f44896c = "Map";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f44897d = "Bytes";

    k2() {
    }

    private static final String a(String str) {
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < str.length(); i10++) {
            char cCharAt = str.charAt(i10);
            if (Character.isUpperCase(cCharAt)) {
                sb2.append("_");
            }
            sb2.append(Character.toLowerCase(cCharAt));
        }
        return sb2.toString();
    }

    private static boolean b(Object obj) {
        if (obj instanceof Boolean) {
            return !((Boolean) obj).booleanValue();
        }
        if (obj instanceof Integer) {
            if (((Integer) obj).intValue() != 0) {
                return false;
            }
        } else if (obj instanceof Float) {
            if (((Float) obj).floatValue() != 0.0f) {
                return false;
            }
        } else if (obj instanceof Double) {
            if (((Double) obj).doubleValue() != 0.0d) {
                return false;
            }
        } else {
            if (obj instanceof String) {
                return obj.equals("");
            }
            if (obj instanceof w) {
                return obj.equals(w.f45174e);
            }
            if (obj instanceof i2) {
                if (obj != ((i2) obj).U0()) {
                    return false;
                }
            } else if (!(obj instanceof Enum) || ((Enum) obj).ordinal() != 0) {
                return false;
            }
        }
        return true;
    }

    static final void c(StringBuilder sb2, int i10, String str, Object obj) {
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                c(sb2, i10, str, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                c(sb2, i10, str, (Map.Entry) it2.next());
            }
            return;
        }
        sb2.append('\n');
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            sb2.append(StringUtil.SPACE);
        }
        sb2.append(str);
        if (obj instanceof String) {
            sb2.append(": \"");
            sb2.append(b4.e((String) obj));
            sb2.append('\"');
            return;
        }
        if (obj instanceof w) {
            sb2.append(": \"");
            sb2.append(b4.a((w) obj));
            sb2.append('\"');
            return;
        }
        if (obj instanceof i1) {
            sb2.append(" {");
            d((i1) obj, sb2, i10 + 2);
            sb2.append("\n");
            while (i11 < i10) {
                sb2.append(StringUtil.SPACE);
                i11++;
            }
            sb2.append("}");
            return;
        }
        if (!(obj instanceof Map.Entry)) {
            sb2.append(": ");
            sb2.append(obj.toString());
            return;
        }
        sb2.append(" {");
        Map.Entry entry = (Map.Entry) obj;
        int i13 = i10 + 2;
        c(sb2, i13, "key", entry.getKey());
        c(sb2, i13, "value", entry.getValue());
        sb2.append("\n");
        while (i11 < i10) {
            sb2.append(StringUtil.SPACE);
            i11++;
        }
        sb2.append("}");
    }

    private static void d(i2 i2Var, StringBuilder sb2, int i10) {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        TreeSet<String> treeSet = new TreeSet();
        for (Method method : i2Var.getClass().getDeclaredMethods()) {
            map2.put(method.getName(), method);
            if (method.getParameterTypes().length == 0) {
                map.put(method.getName(), method);
                if (method.getName().startsWith("get")) {
                    treeSet.add(method.getName());
                }
            }
        }
        for (String str : treeSet) {
            String strReplaceFirst = str.replaceFirst("get", "");
            boolean zBooleanValue = true;
            if (strReplaceFirst.endsWith("List") && !strReplaceFirst.endsWith("OrBuilderList") && !strReplaceFirst.equals("List")) {
                String str2 = strReplaceFirst.substring(0, 1).toLowerCase() + strReplaceFirst.substring(1, strReplaceFirst.length() - 4);
                Method method2 = (Method) map.get(str);
                if (method2 != null && method2.getReturnType().equals(List.class)) {
                    c(sb2, i10, a(str2), i1.V0(method2, i2Var, new Object[0]));
                }
            }
            if (strReplaceFirst.endsWith("Map") && !strReplaceFirst.equals("Map")) {
                String str3 = strReplaceFirst.substring(0, 1).toLowerCase() + strReplaceFirst.substring(1, strReplaceFirst.length() - 3);
                Method method3 = (Method) map.get(str);
                if (method3 != null && method3.getReturnType().equals(Map.class) && !method3.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method3.getModifiers())) {
                    c(sb2, i10, a(str3), i1.V0(method3, i2Var, new Object[0]));
                }
            }
            if (((Method) map2.get("set".concat(strReplaceFirst))) != null) {
                if (strReplaceFirst.endsWith("Bytes")) {
                    if (map.containsKey("get" + strReplaceFirst.substring(0, strReplaceFirst.length() - 5))) {
                    }
                }
                String str4 = strReplaceFirst.substring(0, 1).toLowerCase() + strReplaceFirst.substring(1);
                Method method4 = (Method) map.get("get".concat(strReplaceFirst));
                Method method5 = (Method) map.get("has".concat(strReplaceFirst));
                if (method4 != null) {
                    Object objV0 = i1.V0(method4, i2Var, new Object[0]);
                    if (method5 != null) {
                        zBooleanValue = ((Boolean) i1.V0(method5, i2Var, new Object[0])).booleanValue();
                    } else if (b(objV0)) {
                        zBooleanValue = false;
                    }
                    if (zBooleanValue) {
                        c(sb2, i10, a(str4), objV0);
                    }
                }
            }
        }
        if (i2Var instanceof i1.e) {
            Iterator itH = ((i1.e) i2Var).extensions.H();
            while (itH.hasNext()) {
                Map.Entry entry = (Map.Entry) itH.next();
                c(sb2, i10, android.support.v4.media.b.a(new StringBuilder("["), ((i1.g) entry.getKey()).f44880b, "]"), entry.getValue());
            }
        }
        n4 n4Var = ((i1) i2Var).unknownFields;
        if (n4Var != null) {
            n4Var.q(sb2, i10);
        }
    }

    static String e(i2 i2Var, String str) {
        StringBuilder sbA = androidx.camera.core.processing.util.e.a("# ", str);
        d(i2Var, sbA, 0);
        return sbA.toString();
    }
}