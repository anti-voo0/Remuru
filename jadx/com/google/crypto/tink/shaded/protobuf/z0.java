package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.r1;
import java.lang.reflect.Field;

/* JADX INFO: compiled from: FieldInfo.java */
/* JADX INFO: loaded from: classes5.dex */
@y
final class z0 implements Comparable<z0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Field f87262a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f1 f87263b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Class<?> f87264c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f87265d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Field f87266e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f87267f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f87268g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f87269h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final c3 f87270i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Field f87271j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Class<?> f87272k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Object f87273l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final r1.e f87274m;

    /* JADX INFO: compiled from: FieldInfo.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f87275a;

        static {
            int[] iArr = new int[f1.values().length];
            f87275a = iArr;
            try {
                iArr[f1.MESSAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f87275a[f1.GROUP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f87275a[f1.MESSAGE_LIST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f87275a[f1.GROUP_LIST.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: compiled from: FieldInfo.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Field f87276a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private f1 f87277b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f87278c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Field f87279d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f87280e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f87281f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f87282g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private c3 f87283h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private Class<?> f87284i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private Object f87285j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private r1.e f87286k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private Field f87287l;

        private b() {
        }

        public z0 a() {
            c3 c3Var = this.f87283h;
            if (c3Var != null) {
                return z0.h(this.f87278c, this.f87277b, c3Var, this.f87284i, this.f87282g, this.f87286k);
            }
            Object obj = this.f87285j;
            if (obj != null) {
                return z0.g(this.f87276a, this.f87278c, obj, this.f87286k);
            }
            Field field = this.f87279d;
            if (field != null) {
                return this.f87281f ? z0.f(this.f87276a, this.f87278c, this.f87277b, field, this.f87280e, this.f87282g, this.f87286k) : z0.c(this.f87276a, this.f87278c, this.f87277b, field, this.f87280e, this.f87282g, this.f87286k);
            }
            r1.e eVar = this.f87286k;
            if (eVar != null) {
                Field field2 = this.f87287l;
                return field2 == null ? z0.e(this.f87276a, this.f87278c, this.f87277b, eVar) : z0.j(this.f87276a, this.f87278c, this.f87277b, eVar, field2);
            }
            Field field3 = this.f87287l;
            return field3 == null ? z0.d(this.f87276a, this.f87278c, this.f87277b, this.f87282g) : z0.i(this.f87276a, this.f87278c, this.f87277b, field3);
        }

        public b b(Field cachedSizeField) {
            this.f87287l = cachedSizeField;
            return this;
        }

        public b c(boolean enforceUtf8) {
            this.f87282g = enforceUtf8;
            return this;
        }

        public b d(r1.e enumVerifier) {
            this.f87286k = enumVerifier;
            return this;
        }

        public b e(Field field) {
            if (this.f87283h != null) {
                throw new IllegalStateException("Cannot set field when building a oneof.");
            }
            this.f87276a = field;
            return this;
        }

        public b f(int fieldNumber) {
            this.f87278c = fieldNumber;
            return this;
        }

        public b g(Object mapDefaultEntry) {
            this.f87285j = mapDefaultEntry;
            return this;
        }

        public b h(c3 oneof, Class<?> oneofStoredType) {
            if (this.f87276a != null || this.f87279d != null) {
                throw new IllegalStateException("Cannot set oneof when field or presenceField have been provided");
            }
            this.f87283h = oneof;
            this.f87284i = oneofStoredType;
            return this;
        }

        public b i(Field presenceField, int presenceMask) {
            r1.e(presenceField, "presenceField");
            this.f87279d = presenceField;
            this.f87280e = presenceMask;
            return this;
        }

        public b j(boolean required) {
            this.f87281f = required;
            return this;
        }

        public b k(f1 type) {
            this.f87277b = type;
            return this;
        }

        b(a aVar) {
        }
    }

    private z0(Field field, int fieldNumber, f1 type, Class<?> messageClass, Field presenceField, int presenceMask, boolean required, boolean enforceUtf8, c3 oneof, Class<?> oneofStoredType, Object mapDefaultEntry, r1.e enumVerifier, Field cachedSizeField) {
        this.f87262a = field;
        this.f87263b = type;
        this.f87264c = messageClass;
        this.f87265d = fieldNumber;
        this.f87266e = presenceField;
        this.f87267f = presenceMask;
        this.f87268g = required;
        this.f87269h = enforceUtf8;
        this.f87270i = oneof;
        this.f87272k = oneofStoredType;
        this.f87273l = mapDefaultEntry;
        this.f87274m = enumVerifier;
        this.f87271j = cachedSizeField;
    }

    public static b A() {
        return new b();
    }

    private static void a(int fieldNumber) {
        if (fieldNumber <= 0) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("fieldNumber must be positive: ", fieldNumber));
        }
    }

    public static z0 c(Field field, int fieldNumber, f1 fieldType, Field presenceField, int presenceMask, boolean enforceUtf8, r1.e enumVerifier) {
        a(fieldNumber);
        r1.e(field, "field");
        r1.e(fieldType, "fieldType");
        r1.e(presenceField, "presenceField");
        if (y(presenceMask)) {
            return new z0(field, fieldNumber, fieldType, null, presenceField, presenceMask, false, enforceUtf8, null, null, null, enumVerifier, null);
        }
        throw new IllegalArgumentException(android.support.v4.media.a.a("presenceMask must have exactly one bit set: ", presenceMask));
    }

    public static z0 d(Field field, int fieldNumber, f1 fieldType, boolean enforceUtf8) {
        a(fieldNumber);
        r1.e(field, "field");
        r1.e(fieldType, "fieldType");
        if (fieldType == f1.MESSAGE_LIST || fieldType == f1.GROUP_LIST) {
            throw new IllegalStateException("Shouldn't be called for repeated message fields.");
        }
        return new z0(field, fieldNumber, fieldType, null, null, 0, false, enforceUtf8, null, null, null, null, null);
    }

    public static z0 e(Field field, int fieldNumber, f1 fieldType, r1.e enumVerifier) {
        a(fieldNumber);
        r1.e(field, "field");
        return new z0(field, fieldNumber, fieldType, null, null, 0, false, false, null, null, null, enumVerifier, null);
    }

    public static z0 f(Field field, int fieldNumber, f1 fieldType, Field presenceField, int presenceMask, boolean enforceUtf8, r1.e enumVerifier) {
        a(fieldNumber);
        r1.e(field, "field");
        r1.e(fieldType, "fieldType");
        r1.e(presenceField, "presenceField");
        if (y(presenceMask)) {
            return new z0(field, fieldNumber, fieldType, null, presenceField, presenceMask, true, enforceUtf8, null, null, null, enumVerifier, null);
        }
        throw new IllegalArgumentException(android.support.v4.media.a.a("presenceMask must have exactly one bit set: ", presenceMask));
    }

    public static z0 g(Field field, int fieldNumber, Object mapDefaultEntry, r1.e enumVerifier) {
        r1.e(mapDefaultEntry, "mapDefaultEntry");
        a(fieldNumber);
        r1.e(field, "field");
        return new z0(field, fieldNumber, f1.MAP, null, null, 0, false, true, null, null, mapDefaultEntry, enumVerifier, null);
    }

    public static z0 h(int fieldNumber, f1 fieldType, c3 oneof, Class<?> oneofStoredType, boolean enforceUtf8, r1.e enumVerifier) {
        a(fieldNumber);
        r1.e(fieldType, "fieldType");
        r1.e(oneof, "oneof");
        r1.e(oneofStoredType, "oneofStoredType");
        if (fieldType.h()) {
            return new z0(null, fieldNumber, fieldType, null, null, 0, false, enforceUtf8, oneof, oneofStoredType, null, enumVerifier, null);
        }
        throw new IllegalArgumentException("Oneof is only supported for scalar fields. Field " + fieldNumber + " is of type " + fieldType);
    }

    public static z0 i(Field field, int fieldNumber, f1 fieldType, Field cachedSizeField) {
        a(fieldNumber);
        r1.e(field, "field");
        r1.e(fieldType, "fieldType");
        if (fieldType == f1.MESSAGE_LIST || fieldType == f1.GROUP_LIST) {
            throw new IllegalStateException("Shouldn't be called for repeated message fields.");
        }
        return new z0(field, fieldNumber, fieldType, null, null, 0, false, false, null, null, null, null, cachedSizeField);
    }

    public static z0 j(Field field, int fieldNumber, f1 fieldType, r1.e enumVerifier, Field cachedSizeField) {
        a(fieldNumber);
        r1.e(field, "field");
        return new z0(field, fieldNumber, fieldType, null, null, 0, false, false, null, null, null, enumVerifier, cachedSizeField);
    }

    public static z0 k(Field field, int fieldNumber, f1 fieldType, Class<?> messageClass) {
        a(fieldNumber);
        r1.e(field, "field");
        r1.e(fieldType, "fieldType");
        r1.e(messageClass, "messageClass");
        return new z0(field, fieldNumber, fieldType, messageClass, null, 0, false, false, null, null, null, null, null);
    }

    private static boolean y(int value) {
        return value != 0 && (value & (value + (-1))) == 0;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(z0 o10) {
        return this.f87265d - o10.f87265d;
    }

    public Field l() {
        return this.f87271j;
    }

    public r1.e m() {
        return this.f87274m;
    }

    public Field n() {
        return this.f87262a;
    }

    public int o() {
        return this.f87265d;
    }

    public Class<?> p() {
        return this.f87264c;
    }

    public Object q() {
        return this.f87273l;
    }

    public Class<?> r() {
        int i10 = a.f87275a[this.f87263b.ordinal()];
        if (i10 == 1 || i10 == 2) {
            Field field = this.f87262a;
            return field != null ? field.getType() : this.f87272k;
        }
        if (i10 == 3 || i10 == 4) {
            return this.f87264c;
        }
        return null;
    }

    public c3 s() {
        return this.f87270i;
    }

    public Class<?> t() {
        return this.f87272k;
    }

    public Field u() {
        return this.f87266e;
    }

    public int v() {
        return this.f87267f;
    }

    public f1 w() {
        return this.f87263b;
    }

    public boolean x() {
        return this.f87269h;
    }

    public boolean z() {
        return this.f87268g;
    }
}