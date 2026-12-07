package com.google.crypto.tink.shaded.protobuf;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'INT' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: JavaType.java */
/* JADX INFO: loaded from: classes5.dex */
public final class v1 {
    private static final /* synthetic */ v1[] $VALUES;
    public static final v1 BOOLEAN;
    public static final v1 BYTE_STRING;
    public static final v1 DOUBLE;
    public static final v1 ENUM;
    public static final v1 FLOAT;
    public static final v1 INT;
    public static final v1 LONG;
    public static final v1 MESSAGE;
    public static final v1 STRING;
    public static final v1 VOID;
    private final Class<?> boxedType;
    private final Object defaultDefault;
    private final Class<?> type;

    static {
        v1 v1Var = new v1("VOID", 0, Void.class, Void.class, null);
        VOID = v1Var;
        Class cls = Integer.TYPE;
        v1 v1Var2 = new v1("INT", 1, cls, Integer.class, 0);
        INT = v1Var2;
        v1 v1Var3 = new v1("LONG", 2, Long.TYPE, Long.class, 0L);
        LONG = v1Var3;
        v1 v1Var4 = new v1("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        FLOAT = v1Var4;
        v1 v1Var5 = new v1("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        DOUBLE = v1Var5;
        v1 v1Var6 = new v1("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        BOOLEAN = v1Var6;
        v1 v1Var7 = new v1("STRING", 6, String.class, String.class, "");
        STRING = v1Var7;
        v1 v1Var8 = new v1("BYTE_STRING", 7, u.class, u.class, u.f87125f);
        BYTE_STRING = v1Var8;
        v1 v1Var9 = new v1("ENUM", 8, cls, Integer.class, null);
        ENUM = v1Var9;
        v1 v1Var10 = new v1("MESSAGE", 9, Object.class, Object.class, null);
        MESSAGE = v1Var10;
        $VALUES = new v1[]{v1Var, v1Var2, v1Var3, v1Var4, v1Var5, v1Var6, v1Var7, v1Var8, v1Var9, v1Var10};
    }

    private v1(String $enum$name, int $enum$ordinal, Class type, Class boxedType, Object defaultDefault) {
        this.type = type;
        this.boxedType = boxedType;
        this.defaultDefault = defaultDefault;
    }

    public static v1 valueOf(String name) {
        return (v1) Enum.valueOf(v1.class, name);
    }

    public static v1[] values() {
        return (v1[]) $VALUES.clone();
    }

    public Class<?> a() {
        return this.boxedType;
    }

    public Object b() {
        return this.defaultDefault;
    }

    public Class<?> c() {
        return this.type;
    }

    public boolean d(Class<?> t10) {
        return this.type.isAssignableFrom(t10);
    }
}