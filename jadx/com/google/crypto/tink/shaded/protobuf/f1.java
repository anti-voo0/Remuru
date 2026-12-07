package com.google.crypto.tink.shaded.protobuf;

import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.List;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'DOUBLE' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: FieldType.java */
/* JADX INFO: loaded from: classes5.dex */
public final class f1 {
    private static final /* synthetic */ f1[] $VALUES;
    public static final f1 BOOL;
    public static final f1 BOOL_LIST;
    public static final f1 BOOL_LIST_PACKED;
    public static final f1 BYTES;
    public static final f1 BYTES_LIST;
    public static final f1 DOUBLE;
    public static final f1 DOUBLE_LIST;
    public static final f1 DOUBLE_LIST_PACKED;
    private static final Type[] EMPTY_TYPES;
    public static final f1 ENUM;
    public static final f1 ENUM_LIST;
    public static final f1 ENUM_LIST_PACKED;
    public static final f1 FIXED32;
    public static final f1 FIXED32_LIST;
    public static final f1 FIXED32_LIST_PACKED;
    public static final f1 FIXED64;
    public static final f1 FIXED64_LIST;
    public static final f1 FIXED64_LIST_PACKED;
    public static final f1 FLOAT;
    public static final f1 FLOAT_LIST;
    public static final f1 FLOAT_LIST_PACKED;
    public static final f1 GROUP;
    public static final f1 GROUP_LIST;
    public static final f1 INT32;
    public static final f1 INT32_LIST;
    public static final f1 INT32_LIST_PACKED;
    public static final f1 INT64;
    public static final f1 INT64_LIST;
    public static final f1 INT64_LIST_PACKED;
    public static final f1 MAP;
    public static final f1 MESSAGE;
    public static final f1 MESSAGE_LIST;
    public static final f1 SFIXED32;
    public static final f1 SFIXED32_LIST;
    public static final f1 SFIXED32_LIST_PACKED;
    public static final f1 SFIXED64;
    public static final f1 SFIXED64_LIST;
    public static final f1 SFIXED64_LIST_PACKED;
    public static final f1 SINT32;
    public static final f1 SINT32_LIST;
    public static final f1 SINT32_LIST_PACKED;
    public static final f1 SINT64;
    public static final f1 SINT64_LIST;
    public static final f1 SINT64_LIST_PACKED;
    public static final f1 STRING;
    public static final f1 STRING_LIST;
    public static final f1 UINT32;
    public static final f1 UINT32_LIST;
    public static final f1 UINT32_LIST_PACKED;
    public static final f1 UINT64;
    public static final f1 UINT64_LIST;
    public static final f1 UINT64_LIST_PACKED;
    private static final f1[] VALUES;
    private final b collection;
    private final Class<?> elementType;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private final int f86824id;
    private final v1 javaType;
    private final boolean primitiveScalar;

    /* JADX INFO: compiled from: FieldType.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f86825a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f86826b;

        static {
            int[] iArr = new int[v1.values().length];
            f86826b = iArr;
            try {
                iArr[v1.BYTE_STRING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f86826b[v1.MESSAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f86826b[v1.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[b.values().length];
            f86825a = iArr2;
            try {
                iArr2[b.MAP.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f86825a[b.VECTOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f86825a[b.SCALAR.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX INFO: compiled from: FieldType.java */
    enum b {
        SCALAR(false),
        VECTOR(true),
        PACKED_VECTOR(true),
        MAP(false);

        private final boolean isList;

        b(boolean isList) {
            this.isList = isList;
        }

        public boolean a() {
            return this.isList;
        }
    }

    static {
        b bVar = b.SCALAR;
        v1 v1Var = v1.DOUBLE;
        f1 f1Var = new f1("DOUBLE", 0, 0, bVar, v1Var);
        DOUBLE = f1Var;
        v1 v1Var2 = v1.FLOAT;
        f1 f1Var2 = new f1("FLOAT", 1, 1, bVar, v1Var2);
        FLOAT = f1Var2;
        v1 v1Var3 = v1.LONG;
        f1 f1Var3 = new f1("INT64", 2, 2, bVar, v1Var3);
        INT64 = f1Var3;
        f1 f1Var4 = new f1("UINT64", 3, 3, bVar, v1Var3);
        UINT64 = f1Var4;
        v1 v1Var4 = v1.INT;
        f1 f1Var5 = new f1("INT32", 4, 4, bVar, v1Var4);
        INT32 = f1Var5;
        f1 f1Var6 = new f1("FIXED64", 5, 5, bVar, v1Var3);
        FIXED64 = f1Var6;
        f1 f1Var7 = new f1("FIXED32", 6, 6, bVar, v1Var4);
        FIXED32 = f1Var7;
        v1 v1Var5 = v1.BOOLEAN;
        f1 f1Var8 = new f1("BOOL", 7, 7, bVar, v1Var5);
        BOOL = f1Var8;
        v1 v1Var6 = v1.STRING;
        f1 f1Var9 = new f1("STRING", 8, 8, bVar, v1Var6);
        STRING = f1Var9;
        v1 v1Var7 = v1.MESSAGE;
        f1 f1Var10 = new f1("MESSAGE", 9, 9, bVar, v1Var7);
        MESSAGE = f1Var10;
        v1 v1Var8 = v1.BYTE_STRING;
        f1 f1Var11 = new f1("BYTES", 10, 10, bVar, v1Var8);
        BYTES = f1Var11;
        f1 f1Var12 = new f1("UINT32", 11, 11, bVar, v1Var4);
        UINT32 = f1Var12;
        v1 v1Var9 = v1.ENUM;
        f1 f1Var13 = new f1("ENUM", 12, 12, bVar, v1Var9);
        ENUM = f1Var13;
        f1 f1Var14 = new f1("SFIXED32", 13, 13, bVar, v1Var4);
        SFIXED32 = f1Var14;
        f1 f1Var15 = new f1("SFIXED64", 14, 14, bVar, v1Var3);
        SFIXED64 = f1Var15;
        f1 f1Var16 = new f1("SINT32", 15, 15, bVar, v1Var4);
        SINT32 = f1Var16;
        f1 f1Var17 = new f1("SINT64", 16, 16, bVar, v1Var3);
        SINT64 = f1Var17;
        f1 f1Var18 = new f1("GROUP", 17, 17, bVar, v1Var7);
        GROUP = f1Var18;
        b bVar2 = b.VECTOR;
        f1 f1Var19 = new f1("DOUBLE_LIST", 18, 18, bVar2, v1Var);
        DOUBLE_LIST = f1Var19;
        f1 f1Var20 = new f1("FLOAT_LIST", 19, 19, bVar2, v1Var2);
        FLOAT_LIST = f1Var20;
        f1 f1Var21 = new f1("INT64_LIST", 20, 20, bVar2, v1Var3);
        INT64_LIST = f1Var21;
        f1 f1Var22 = new f1("UINT64_LIST", 21, 21, bVar2, v1Var3);
        UINT64_LIST = f1Var22;
        f1 f1Var23 = new f1("INT32_LIST", 22, 22, bVar2, v1Var4);
        INT32_LIST = f1Var23;
        f1 f1Var24 = new f1("FIXED64_LIST", 23, 23, bVar2, v1Var3);
        FIXED64_LIST = f1Var24;
        f1 f1Var25 = new f1("FIXED32_LIST", 24, 24, bVar2, v1Var4);
        FIXED32_LIST = f1Var25;
        f1 f1Var26 = new f1("BOOL_LIST", 25, 25, bVar2, v1Var5);
        BOOL_LIST = f1Var26;
        f1 f1Var27 = new f1("STRING_LIST", 26, 26, bVar2, v1Var6);
        STRING_LIST = f1Var27;
        f1 f1Var28 = new f1("MESSAGE_LIST", 27, 27, bVar2, v1Var7);
        MESSAGE_LIST = f1Var28;
        f1 f1Var29 = new f1("BYTES_LIST", 28, 28, bVar2, v1Var8);
        BYTES_LIST = f1Var29;
        f1 f1Var30 = new f1("UINT32_LIST", 29, 29, bVar2, v1Var4);
        UINT32_LIST = f1Var30;
        f1 f1Var31 = new f1("ENUM_LIST", 30, 30, bVar2, v1Var9);
        ENUM_LIST = f1Var31;
        f1 f1Var32 = new f1("SFIXED32_LIST", 31, 31, bVar2, v1Var4);
        SFIXED32_LIST = f1Var32;
        f1 f1Var33 = new f1("SFIXED64_LIST", 32, 32, bVar2, v1Var3);
        SFIXED64_LIST = f1Var33;
        f1 f1Var34 = new f1("SINT32_LIST", 33, 33, bVar2, v1Var4);
        SINT32_LIST = f1Var34;
        f1 f1Var35 = new f1("SINT64_LIST", 34, 34, bVar2, v1Var3);
        SINT64_LIST = f1Var35;
        b bVar3 = b.PACKED_VECTOR;
        f1 f1Var36 = new f1("DOUBLE_LIST_PACKED", 35, 35, bVar3, v1Var);
        DOUBLE_LIST_PACKED = f1Var36;
        f1 f1Var37 = new f1("FLOAT_LIST_PACKED", 36, 36, bVar3, v1Var2);
        FLOAT_LIST_PACKED = f1Var37;
        f1 f1Var38 = new f1("INT64_LIST_PACKED", 37, 37, bVar3, v1Var3);
        INT64_LIST_PACKED = f1Var38;
        f1 f1Var39 = new f1("UINT64_LIST_PACKED", 38, 38, bVar3, v1Var3);
        UINT64_LIST_PACKED = f1Var39;
        f1 f1Var40 = new f1("INT32_LIST_PACKED", 39, 39, bVar3, v1Var4);
        INT32_LIST_PACKED = f1Var40;
        f1 f1Var41 = new f1("FIXED64_LIST_PACKED", 40, 40, bVar3, v1Var3);
        FIXED64_LIST_PACKED = f1Var41;
        f1 f1Var42 = new f1("FIXED32_LIST_PACKED", 41, 41, bVar3, v1Var4);
        FIXED32_LIST_PACKED = f1Var42;
        f1 f1Var43 = new f1("BOOL_LIST_PACKED", 42, 42, bVar3, v1Var5);
        BOOL_LIST_PACKED = f1Var43;
        f1 f1Var44 = new f1("UINT32_LIST_PACKED", 43, 43, bVar3, v1Var4);
        UINT32_LIST_PACKED = f1Var44;
        f1 f1Var45 = new f1("ENUM_LIST_PACKED", 44, 44, bVar3, v1Var9);
        ENUM_LIST_PACKED = f1Var45;
        f1 f1Var46 = new f1("SFIXED32_LIST_PACKED", 45, 45, bVar3, v1Var4);
        SFIXED32_LIST_PACKED = f1Var46;
        f1 f1Var47 = new f1("SFIXED64_LIST_PACKED", 46, 46, bVar3, v1Var3);
        SFIXED64_LIST_PACKED = f1Var47;
        f1 f1Var48 = new f1("SINT32_LIST_PACKED", 47, 47, bVar3, v1Var4);
        SINT32_LIST_PACKED = f1Var48;
        f1 f1Var49 = new f1("SINT64_LIST_PACKED", 48, 48, bVar3, v1Var3);
        SINT64_LIST_PACKED = f1Var49;
        f1 f1Var50 = new f1("GROUP_LIST", 49, 49, bVar2, v1Var7);
        GROUP_LIST = f1Var50;
        f1 f1Var51 = new f1("MAP", 50, 50, b.MAP, v1.VOID);
        MAP = f1Var51;
        $VALUES = new f1[]{f1Var, f1Var2, f1Var3, f1Var4, f1Var5, f1Var6, f1Var7, f1Var8, f1Var9, f1Var10, f1Var11, f1Var12, f1Var13, f1Var14, f1Var15, f1Var16, f1Var17, f1Var18, f1Var19, f1Var20, f1Var21, f1Var22, f1Var23, f1Var24, f1Var25, f1Var26, f1Var27, f1Var28, f1Var29, f1Var30, f1Var31, f1Var32, f1Var33, f1Var34, f1Var35, f1Var36, f1Var37, f1Var38, f1Var39, f1Var40, f1Var41, f1Var42, f1Var43, f1Var44, f1Var45, f1Var46, f1Var47, f1Var48, f1Var49, f1Var50, f1Var51};
        EMPTY_TYPES = new Type[0];
        f1[] f1VarArrValues = values();
        VALUES = new f1[f1VarArrValues.length];
        for (f1 f1Var52 : f1VarArrValues) {
            VALUES[f1Var52.f86824id] = f1Var52;
        }
    }

    private f1(String $enum$name, int $enum$ordinal, int id2, b collection, v1 javaType) {
        int i10;
        this.f86824id = id2;
        this.collection = collection;
        this.javaType = javaType;
        int i11 = a.f86825a[collection.ordinal()];
        if (i11 == 1 || i11 == 2) {
            this.elementType = javaType.a();
        } else {
            this.elementType = null;
        }
        this.primitiveScalar = (collection != b.SCALAR || (i10 = a.f86826b[javaType.ordinal()]) == 1 || i10 == 2 || i10 == 3) ? false : true;
    }

    public static f1 a(int id2) {
        if (id2 < 0) {
            return null;
        }
        f1[] f1VarArr = VALUES;
        if (id2 >= f1VarArr.length) {
            return null;
        }
        return f1VarArr[id2];
    }

    private static Type b(Class<?> clazz) {
        for (Type type : clazz.getGenericInterfaces()) {
            if ((type instanceof ParameterizedType) && List.class.isAssignableFrom((Class) ((ParameterizedType) type).getRawType())) {
                return type;
            }
        }
        Type genericSuperclass = clazz.getGenericSuperclass();
        if ((genericSuperclass instanceof ParameterizedType) && List.class.isAssignableFrom((Class) ((ParameterizedType) genericSuperclass).getRawType())) {
            return genericSuperclass;
        }
        return null;
    }

    private static Type d(Class<?> clazz, Type[] realTypes) {
        while (true) {
            int i10 = 0;
            if (clazz == List.class) {
                if (realTypes.length == 1) {
                    return realTypes[0];
                }
                throw new RuntimeException("Unable to identify parameter type for List<T>");
            }
            Type typeB = b(clazz);
            if (typeB == null) {
                realTypes = EMPTY_TYPES;
                Class<?>[] interfaces = clazz.getInterfaces();
                int length = interfaces.length;
                while (true) {
                    if (i10 >= length) {
                        clazz = clazz.getSuperclass();
                        break;
                    }
                    Class<?> cls = interfaces[i10];
                    if (List.class.isAssignableFrom(cls)) {
                        clazz = cls;
                        break;
                    }
                    i10++;
                }
            } else {
                ParameterizedType parameterizedType = (ParameterizedType) typeB;
                Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
                for (int i11 = 0; i11 < actualTypeArguments.length; i11++) {
                    Type type = actualTypeArguments[i11];
                    if (type instanceof TypeVariable) {
                        TypeVariable<Class<?>>[] typeParameters = clazz.getTypeParameters();
                        if (realTypes.length != typeParameters.length) {
                            throw new RuntimeException("Type array mismatch");
                        }
                        for (int i12 = 0; i12 < typeParameters.length; i12++) {
                            if (type == typeParameters[i12]) {
                                actualTypeArguments[i11] = realTypes[i12];
                            }
                        }
                        throw new RuntimeException("Unable to find replacement for " + type);
                    }
                }
                clazz = (Class) parameterizedType.getRawType();
                realTypes = actualTypeArguments;
            }
        }
    }

    private boolean j(Field field) {
        Class<?> type = field.getType();
        if (!this.javaType.c().isAssignableFrom(type)) {
            return false;
        }
        Type[] actualTypeArguments = EMPTY_TYPES;
        if (field.getGenericType() instanceof ParameterizedType) {
            actualTypeArguments = ((ParameterizedType) field.getGenericType()).getActualTypeArguments();
        }
        Type typeD = d(type, actualTypeArguments);
        if (typeD instanceof Class) {
            return this.elementType.isAssignableFrom((Class) typeD);
        }
        return true;
    }

    public static f1 valueOf(String name) {
        return (f1) Enum.valueOf(f1.class, name);
    }

    public static f1[] values() {
        return (f1[]) $VALUES.clone();
    }

    public v1 c() {
        return this.javaType;
    }

    public boolean e() {
        return this.collection.a();
    }

    public boolean f() {
        return this.collection == b.MAP;
    }

    public boolean g() {
        return this.primitiveScalar;
    }

    public boolean h() {
        return this.collection == b.SCALAR;
    }

    public boolean i(Field field) {
        return b.VECTOR.equals(this.collection) ? j(field) : this.javaType.c().isAssignableFrom(field.getType());
    }

    public int id() {
        return this.f86824id;
    }

    public boolean p0() {
        return b.PACKED_VECTOR.equals(this.collection);
    }
}