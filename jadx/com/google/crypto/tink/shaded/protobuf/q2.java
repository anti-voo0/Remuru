package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.k1;
import com.hivemq.client.internal.shaded.io.netty.util.internal.StringUtil;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: compiled from: MessageLiteToString.java */
/* JADX INFO: loaded from: classes5.dex */
final class q2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f86982a = "List";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f86983b = "OrBuilderList";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f86984c = "Map";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f86985d = "Bytes";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final char[] f86986e;

    static {
        char[] cArr = new char[80];
        f86986e = cArr;
        Arrays.fill(cArr, StringUtil.SPACE);
    }

    private q2() {
    }

    private static void a(int indent, StringBuilder buffer) {
        while (indent > 0) {
            char[] cArr = f86986e;
            int length = indent > cArr.length ? cArr.length : indent;
            buffer.append(cArr, 0, length);
            indent -= length;
        }
    }

    private static boolean b(Object o10) {
        if (o10 instanceof Boolean) {
            return !((Boolean) o10).booleanValue();
        }
        if (o10 instanceof Integer) {
            if (((Integer) o10).intValue() != 0) {
                return false;
            }
        } else if (o10 instanceof Float) {
            if (Float.floatToRawIntBits(((Float) o10).floatValue()) != 0) {
                return false;
            }
        } else if (o10 instanceof Double) {
            if (Double.doubleToRawLongBits(((Double) o10).doubleValue()) != 0) {
                return false;
            }
        } else {
            if (o10 instanceof String) {
                return o10.equals("");
            }
            if (o10 instanceof u) {
                return o10.equals(u.f87125f);
            }
            if (o10 instanceof o2) {
                if (o10 != ((o2) o10).U0()) {
                    return false;
                }
            } else if (!(o10 instanceof Enum) || ((Enum) o10).ordinal() != 0) {
                return false;
            }
        }
        return true;
    }

    private static String c(String pascalCase) {
        if (pascalCase.isEmpty()) {
            return pascalCase;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(Character.toLowerCase(pascalCase.charAt(0)));
        for (int i10 = 1; i10 < pascalCase.length(); i10++) {
            char cCharAt = pascalCase.charAt(i10);
            if (Character.isUpperCase(cCharAt)) {
                sb2.append("_");
            }
            sb2.append(Character.toLowerCase(cCharAt));
        }
        return sb2.toString();
    }

    static void d(StringBuilder buffer, int indent, String name, Object object) {
        if (object instanceof List) {
            Iterator it = ((List) object).iterator();
            while (it.hasNext()) {
                d(buffer, indent, name, it.next());
            }
            return;
        }
        if (object instanceof Map) {
            Iterator it2 = ((Map) object).entrySet().iterator();
            while (it2.hasNext()) {
                d(buffer, indent, name, (Map.Entry) it2.next());
            }
            return;
        }
        buffer.append('\n');
        a(indent, buffer);
        buffer.append(c(name));
        if (object instanceof String) {
            buffer.append(": \"");
            buffer.append(c4.e((String) object));
            buffer.append('\"');
            return;
        }
        if (object instanceof u) {
            buffer.append(": \"");
            buffer.append(c4.a((u) object));
            buffer.append('\"');
            return;
        }
        if (object instanceof k1) {
            buffer.append(" {");
            e((k1) object, buffer, indent + 2);
            buffer.append("\n");
            a(indent, buffer);
            buffer.append("}");
            return;
        }
        if (!(object instanceof Map.Entry)) {
            buffer.append(": ");
            buffer.append(object);
            return;
        }
        buffer.append(" {");
        Map.Entry entry = (Map.Entry) object;
        int i10 = indent + 2;
        d(buffer, i10, "key", entry.getKey());
        d(buffer, i10, "value", entry.getValue());
        buffer.append("\n");
        a(indent, buffer);
        buffer.append("}");
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x015a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void e(o2 messageLite, StringBuilder buffer, int indent) {
        int i10;
        int i11;
        Method method;
        Method method2;
        HashSet hashSet = new HashSet();
        HashMap map = new HashMap();
        TreeMap treeMap = new TreeMap();
        Method[] declaredMethods = messageLite.getClass().getDeclaredMethods();
        int length = declaredMethods.length;
        int i12 = 0;
        while (true) {
            i10 = 3;
            if (i12 >= length) {
                break;
            }
            Method method3 = declaredMethods[i12];
            if (!Modifier.isStatic(method3.getModifiers()) && method3.getName().length() >= 3) {
                if (method3.getName().startsWith("set")) {
                    hashSet.add(method3.getName());
                } else if (Modifier.isPublic(method3.getModifiers()) && method3.getParameterTypes().length == 0) {
                    if (method3.getName().startsWith("has")) {
                        map.put(method3.getName(), method3);
                    } else if (method3.getName().startsWith("get")) {
                        treeMap.put(method3.getName(), method3);
                    }
                }
            }
            i12++;
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            String strSubstring = ((String) entry.getKey()).substring(i10);
            if (!strSubstring.endsWith("List") || strSubstring.endsWith("OrBuilderList") || strSubstring.equals("List") || (method2 = (Method) entry.getValue()) == null || !method2.getReturnType().equals(List.class)) {
                if (!strSubstring.endsWith("Map") || strSubstring.equals("Map") || (method = (Method) entry.getValue()) == null || !method.getReturnType().equals(Map.class) || method.isAnnotationPresent(Deprecated.class) || !Modifier.isPublic(method.getModifiers())) {
                    i11 = 3;
                    if (hashSet.contains("set".concat(strSubstring))) {
                        if (strSubstring.endsWith("Bytes")) {
                            if (!treeMap.containsKey("get" + strSubstring.substring(0, strSubstring.length() - 5))) {
                                Method method4 = (Method) entry.getValue();
                                Method method5 = (Method) map.get("has".concat(strSubstring));
                                if (method4 != null) {
                                    Object objB9 = k1.b9(method4, messageLite, new Object[0]);
                                    if (method5 == null ? !b(objB9) : ((Boolean) k1.b9(method5, messageLite, new Object[0])).booleanValue()) {
                                        d(buffer, indent, strSubstring, objB9);
                                    }
                                }
                            }
                        }
                    }
                } else {
                    i11 = 3;
                    d(buffer, indent, androidx.core.content.g.a(strSubstring, 3, 0), k1.b9(method, messageLite, new Object[0]));
                }
                i10 = i11;
            } else {
                d(buffer, indent, androidx.core.content.g.a(strSubstring, 4, 0), k1.b9(method2, messageLite, new Object[0]));
                i10 = 3;
            }
        }
        if (messageLite instanceof k1.e) {
            Iterator itI = ((k1.e) messageLite).extensions.I();
            while (itI.hasNext()) {
                Map.Entry entry2 = (Map.Entry) itI.next();
                d(buffer, indent, android.support.v4.media.b.a(new StringBuilder("["), ((k1.g) entry2.getKey()).f86872b, "]"), entry2.getValue());
            }
        }
        o4 o4Var = ((k1) messageLite).unknownFields;
        if (o4Var != null) {
            o4Var.q(buffer, indent);
        }
    }

    static String f(o2 messageLite, String commentString) {
        StringBuilder sbA = androidx.camera.core.processing.util.e.a("# ", commentString);
        e(messageLite, sbA, 0);
        return sbA.toString();
    }
}