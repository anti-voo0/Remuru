package net.minidev.asm;

import java.lang.reflect.Field;
import java.util.HashMap;
import org.objectweb.asm.b0;
import org.objectweb.asm.r;
import org.objectweb.asm.s;
import org.objectweb.asm.w;

/* JADX INFO: compiled from: ASMUtil.java */
/* JADX INFO: loaded from: classes7.dex */
public class a {
    public static void a(s sVar, Class<?> cls) {
        b(sVar, b0.B(cls));
    }

    protected static void b(s sVar, b0 b0Var) {
        switch (b0Var.A()) {
            case 1:
                sVar.w(184, "java/lang/Boolean", "valueOf", "(Z)Ljava/lang/Boolean;", false);
                break;
            case 2:
                sVar.w(184, "java/lang/Character", "valueOf", "(C)Ljava/lang/Character;", false);
                break;
            case 3:
                sVar.w(184, "java/lang/Byte", "valueOf", "(B)Ljava/lang/Byte;", false);
                break;
            case 4:
                sVar.w(184, "java/lang/Short", "valueOf", "(S)Ljava/lang/Short;", false);
                break;
            case 5:
                sVar.w(184, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;", false);
                break;
            case 6:
                sVar.w(184, "java/lang/Float", "valueOf", "(F)Ljava/lang/Float;", false);
                break;
            case 7:
                sVar.w(184, "java/lang/Long", "valueOf", "(J)Ljava/lang/Long;", false);
                break;
            case 8:
                sVar.w(184, "java/lang/Double", "valueOf", "(D)Ljava/lang/Double;", false);
                break;
        }
    }

    protected static void c(s sVar, b0 b0Var) {
        switch (b0Var.A()) {
            case 1:
                sVar.E(192, "java/lang/Boolean");
                sVar.w(w.f117721q3, "java/lang/Boolean", "booleanValue", "()Z", false);
                break;
            case 2:
                sVar.E(192, "java/lang/Character");
                sVar.w(w.f117721q3, "java/lang/Character", "charValue", "()C", false);
                break;
            case 3:
                sVar.E(192, "java/lang/Byte");
                sVar.w(w.f117721q3, "java/lang/Byte", "byteValue", "()B", false);
                break;
            case 4:
                sVar.E(192, "java/lang/Short");
                sVar.w(w.f117721q3, "java/lang/Short", "shortValue", "()S", false);
                break;
            case 5:
                sVar.E(192, "java/lang/Integer");
                sVar.w(w.f117721q3, "java/lang/Integer", "intValue", "()I", false);
                break;
            case 6:
                sVar.E(192, "java/lang/Float");
                sVar.w(w.f117721q3, "java/lang/Float", "floatValue", "()F", false);
                break;
            case 7:
                sVar.E(192, "java/lang/Long");
                sVar.w(w.f117721q3, "java/lang/Long", "longValue", "()J", false);
                break;
            case 8:
                sVar.E(192, "java/lang/Double");
                sVar.w(w.f117721q3, "java/lang/Double", "doubleValue", "()D", false);
                break;
            case 9:
                sVar.E(192, b0Var.n());
                break;
            default:
                sVar.E(192, b0Var.n());
                break;
        }
    }

    protected static void d(s sVar, b0 b0Var) {
        switch (b0Var.A()) {
            case 1:
                sVar.E(192, "java/lang/Boolean");
                sVar.w(w.f117721q3, "java/lang/Boolean", "booleanValue", "()Z", false);
                break;
            case 2:
                sVar.E(192, "java/lang/Character");
                sVar.w(w.f117721q3, "java/lang/Character", "charValue", "()C", false);
                break;
            case 3:
                sVar.E(192, "java/lang/Number");
                sVar.w(w.f117721q3, "java/lang/Number", "byteValue", "()B", false);
                break;
            case 4:
                sVar.E(192, "java/lang/Number");
                sVar.w(w.f117721q3, "java/lang/Number", "shortValue", "()S", false);
                break;
            case 5:
                sVar.E(192, "java/lang/Number");
                sVar.w(w.f117721q3, "java/lang/Number", "intValue", "()I", false);
                break;
            case 6:
                sVar.E(192, "java/lang/Number");
                sVar.w(w.f117721q3, "java/lang/Number", "floatValue", "()F", false);
                break;
            case 7:
                sVar.E(192, "java/lang/Number");
                sVar.w(w.f117721q3, "java/lang/Number", "longValue", "()J", false);
                break;
            case 8:
                sVar.E(192, "java/lang/Number");
                sVar.w(w.f117721q3, "java/lang/Number", "doubleValue", "()D", false);
                break;
            case 9:
                sVar.E(192, b0Var.n());
                break;
            default:
                sVar.E(192, b0Var.n());
                break;
        }
    }

    public static b[] e(Class<?> cls, j jVar) {
        HashMap map = new HashMap();
        if (jVar == null) {
            jVar = c.f112319a;
        }
        while (cls != Object.class) {
            for (Field field : cls.getDeclaredFields()) {
                String name = field.getName();
                if (!map.containsKey(name)) {
                    b bVar = new b(cls, field, jVar);
                    if (bVar.h()) {
                        map.put(name, bVar);
                    }
                }
            }
            cls = cls.getSuperclass();
        }
        return (b[]) map.values().toArray(new b[map.size()]);
    }

    public static String f(String str) {
        int length = str.length();
        char[] cArr = new char[length + 3];
        cArr[0] = 'g';
        cArr[1] = 'e';
        cArr[2] = 't';
        char cCharAt = str.charAt(0);
        if (cCharAt >= 'a' && cCharAt <= 'z') {
            cCharAt = (char) (cCharAt - ' ');
        }
        cArr[3] = cCharAt;
        for (int i10 = 1; i10 < length; i10++) {
            cArr[i10 + 3] = str.charAt(i10);
        }
        return new String(cArr);
    }

    public static String g(String str) {
        int length = str.length();
        char[] cArr = new char[length + 2];
        cArr[0] = 'i';
        cArr[1] = 's';
        char cCharAt = str.charAt(0);
        if (cCharAt >= 'a' && cCharAt <= 'z') {
            cCharAt = (char) (cCharAt - ' ');
        }
        cArr[2] = cCharAt;
        for (int i10 = 1; i10 < length; i10++) {
            cArr[i10 + 2] = str.charAt(i10);
        }
        return new String(cArr);
    }

    public static String h(String str) {
        int length = str.length();
        char[] cArr = new char[length + 3];
        cArr[0] = 's';
        cArr[1] = 'e';
        cArr[2] = 't';
        char cCharAt = str.charAt(0);
        if (cCharAt >= 'a' && cCharAt <= 'z') {
            cCharAt = (char) (cCharAt - ' ');
        }
        cArr[3] = cCharAt;
        for (int i10 = 1; i10 < length; i10++) {
            cArr[i10 + 3] = str.charAt(i10);
        }
        return new String(cArr);
    }

    public static r[] i(int i10) {
        r[] rVarArr = new r[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            rVarArr[i11] = new r();
        }
        return rVarArr;
    }
}