package net.minidev.asm;

import androidx.navigation.f3;
import net.minidev.asm.ex.ConvertException;

/* JADX INFO: compiled from: DefaultConverter.java */
/* JADX INFO: loaded from: classes7.dex */
public class h {
    public static Boolean a(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj.getClass() == Boolean.class) {
            return (Boolean) obj;
        }
        if (obj instanceof String) {
            return Boolean.valueOf(Boolean.parseBoolean((String) obj));
        }
        throw new ConvertException(f3.a(obj, new StringBuilder("Primitive: Can not convert "), " to Boolean"));
    }

    public static Byte b(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj.getClass() == Byte.class) {
            return (Byte) obj;
        }
        if (obj instanceof Number) {
            return Byte.valueOf(((Number) obj).byteValue());
        }
        throw new ConvertException(f3.a(obj, new StringBuilder("Primitive: Can not convert "), " to Byte"));
    }

    public static Character c(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj.getClass() == Character.class) {
            return (Character) obj;
        }
        if (!(obj instanceof String)) {
            throw new ConvertException(f3.a(obj, new StringBuilder("Primitive: Can not convert "), " to Character"));
        }
        String str = (String) obj;
        if (str.length() > 0) {
            return Character.valueOf(str.charAt(0));
        }
        return ' ';
    }

    public static Double d(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj.getClass() == Double.class) {
            return (Double) obj;
        }
        if (obj instanceof Number) {
            return Double.valueOf(((Number) obj).doubleValue());
        }
        throw new ConvertException(f3.a(obj, new StringBuilder("Primitive: Can not convert "), " to Float"));
    }

    public static Float e(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj.getClass() == Float.class) {
            return (Float) obj;
        }
        if (obj instanceof Number) {
            return Float.valueOf(((Number) obj).floatValue());
        }
        throw new ConvertException(f3.a(obj, new StringBuilder("Primitive: Can not convert "), " to Float"));
    }

    public static Integer f(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj.getClass() == Integer.class) {
            return (Integer) obj;
        }
        if (obj instanceof Number) {
            return Integer.valueOf(((Number) obj).intValue());
        }
        throw new ConvertException(f3.a(obj, new StringBuilder("Primitive: Can not convert "), " to Integer"));
    }

    public static Long g(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj.getClass() == Long.class) {
            return (Long) obj;
        }
        if (obj instanceof Number) {
            return Long.valueOf(((Number) obj).longValue());
        }
        StringBuilder sb2 = new StringBuilder("Primitive: Can not convert value '");
        sb2.append(obj);
        sb2.append("' As ");
        throw new ConvertException(f3.a(obj, sb2, " to Long"));
    }

    public static Short h(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj.getClass() == Short.class) {
            return (Short) obj;
        }
        if (obj instanceof Number) {
            return Short.valueOf(((Number) obj).shortValue());
        }
        throw new ConvertException(f3.a(obj, new StringBuilder("Primitive: Can not convert "), " to Short"));
    }

    public static boolean i(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj.getClass() == Boolean.class) {
            return ((Boolean) obj).booleanValue();
        }
        if (obj instanceof String) {
            return Boolean.parseBoolean((String) obj);
        }
        if (obj instanceof Number) {
            return !obj.toString().equals("0");
        }
        throw new ConvertException(f3.a(obj, new StringBuilder("Primitive: Can not convert "), " to boolean"));
    }

    public static byte j(Object obj) {
        if (obj == null) {
            return (byte) 0;
        }
        if (obj instanceof Number) {
            return ((Number) obj).byteValue();
        }
        if (obj instanceof String) {
            return Byte.parseByte((String) obj);
        }
        throw new ConvertException(f3.a(obj, new StringBuilder("Primitive: Can not convert "), " to byte"));
    }

    public static char k(Object obj) {
        if (obj == null) {
            return ' ';
        }
        if (!(obj instanceof String)) {
            throw new ConvertException(f3.a(obj, new StringBuilder("Primitive: Can not convert "), " to char"));
        }
        String str = (String) obj;
        if (str.length() > 0) {
            return str.charAt(0);
        }
        return ' ';
    }

    public static double l(Object obj) {
        if (obj == null) {
            return 0.0d;
        }
        if (obj instanceof Number) {
            return ((Number) obj).doubleValue();
        }
        if (obj instanceof String) {
            return Double.parseDouble((String) obj);
        }
        throw new ConvertException(f3.a(obj, new StringBuilder("Primitive: Can not convert "), " to float"));
    }

    public static float m(Object obj) {
        if (obj == null) {
            return 0.0f;
        }
        if (obj instanceof Number) {
            return ((Number) obj).floatValue();
        }
        if (obj instanceof String) {
            return Float.parseFloat((String) obj);
        }
        throw new ConvertException(f3.a(obj, new StringBuilder("Primitive: Can not convert "), " to float"));
    }

    public static int n(Object obj) {
        if (obj == null) {
            return 0;
        }
        if (obj instanceof Number) {
            return ((Number) obj).intValue();
        }
        if (obj instanceof String) {
            return Integer.parseInt((String) obj);
        }
        throw new ConvertException(f3.a(obj, new StringBuilder("Primitive: Can not convert "), " to int"));
    }

    public static long o(Object obj) {
        if (obj == null) {
            return 0L;
        }
        if (obj instanceof Number) {
            return ((Number) obj).longValue();
        }
        if (obj instanceof String) {
            return Long.parseLong((String) obj);
        }
        throw new ConvertException(f3.a(obj, new StringBuilder("Primitive: Can not convert "), " to long"));
    }

    public static short p(Object obj) {
        if (obj == null) {
            return (short) 0;
        }
        if (obj instanceof Number) {
            return ((Number) obj).shortValue();
        }
        if (obj instanceof String) {
            return Short.parseShort((String) obj);
        }
        throw new ConvertException(f3.a(obj, new StringBuilder("Primitive: Can not convert "), " to short"));
    }
}