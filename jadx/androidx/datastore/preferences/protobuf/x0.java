package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.p1;
import java.lang.reflect.Field;

/* JADX INFO: compiled from: FieldInfo.java */
/* JADX INFO: loaded from: classes2.dex */
final class x0 implements Comparable<x0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Field f45204a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d1 f45205b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Class<?> f45206c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f45207d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Field f45208e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f45209f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f45210g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f45211h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final a3 f45212i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Field f45213j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Class<?> f45214k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Object f45215l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final p1.e f45216m;

    /* JADX INFO: compiled from: FieldInfo.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f45217a;

        static {
            int[] iArr = new int[d1.values().length];
            f45217a = iArr;
            try {
                iArr[d1.MESSAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f45217a[d1.GROUP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f45217a[d1.MESSAGE_LIST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f45217a[d1.GROUP_LIST.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: compiled from: FieldInfo.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Field f45218a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private d1 f45219b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f45220c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Field f45221d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f45222e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f45223f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f45224g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private a3 f45225h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private Class<?> f45226i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private Object f45227j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private p1.e f45228k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private Field f45229l;

        private b() {
        }

        public x0 a() {
            a3 a3Var = this.f45225h;
            if (a3Var != null) {
                return x0.f(this.f45220c, this.f45219b, a3Var, this.f45226i, this.f45224g, this.f45228k);
            }
            Object obj = this.f45227j;
            if (obj != null) {
                return x0.e(this.f45218a, this.f45220c, obj, this.f45228k);
            }
            Field field = this.f45221d;
            if (field != null) {
                return this.f45223f ? x0.j(this.f45218a, this.f45220c, this.f45219b, field, this.f45222e, this.f45224g, this.f45228k) : x0.i(this.f45218a, this.f45220c, this.f45219b, field, this.f45222e, this.f45224g, this.f45228k);
            }
            p1.e eVar = this.f45228k;
            if (eVar != null) {
                Field field2 = this.f45229l;
                return field2 == null ? x0.d(this.f45218a, this.f45220c, this.f45219b, eVar) : x0.h(this.f45218a, this.f45220c, this.f45219b, eVar, field2);
            }
            Field field3 = this.f45229l;
            return field3 == null ? x0.c(this.f45218a, this.f45220c, this.f45219b, this.f45224g) : x0.g(this.f45218a, this.f45220c, this.f45219b, field3);
        }

        public b b(Field field) {
            this.f45229l = field;
            return this;
        }

        public b c(boolean z10) {
            this.f45224g = z10;
            return this;
        }

        public b d(p1.e eVar) {
            this.f45228k = eVar;
            return this;
        }

        public b e(Field field) {
            if (this.f45225h != null) {
                throw new IllegalStateException("Cannot set field when building a oneof.");
            }
            this.f45218a = field;
            return this;
        }

        public b f(int i10) {
            this.f45220c = i10;
            return this;
        }

        public b g(Object obj) {
            this.f45227j = obj;
            return this;
        }

        public b h(a3 a3Var, Class<?> cls) {
            if (this.f45218a != null || this.f45221d != null) {
                throw new IllegalStateException("Cannot set oneof when field or presenceField have been provided");
            }
            this.f45225h = a3Var;
            this.f45226i = cls;
            return this;
        }

        public b i(Field field, int i10) {
            p1.e(field, "presenceField");
            this.f45221d = field;
            this.f45222e = i10;
            return this;
        }

        public b j(boolean z10) {
            this.f45223f = z10;
            return this;
        }

        public b k(d1 d1Var) {
            this.f45219b = d1Var;
            return this;
        }

        b(a aVar) {
        }
    }

    private x0(Field field, int i10, d1 d1Var, Class<?> cls, Field field2, int i11, boolean z10, boolean z11, a3 a3Var, Class<?> cls2, Object obj, p1.e eVar, Field field3) {
        this.f45204a = field;
        this.f45205b = d1Var;
        this.f45206c = cls;
        this.f45207d = i10;
        this.f45208e = field2;
        this.f45209f = i11;
        this.f45210g = z10;
        this.f45211h = z11;
        this.f45212i = a3Var;
        this.f45214k = cls2;
        this.f45215l = obj;
        this.f45216m = eVar;
        this.f45213j = field3;
    }

    public static b A() {
        return new b();
    }

    private static void a(int i10) {
        if (i10 <= 0) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("fieldNumber must be positive: ", i10));
        }
    }

    public static x0 c(Field field, int i10, d1 d1Var, boolean z10) {
        a(i10);
        p1.e(field, "field");
        p1.e(d1Var, "fieldType");
        if (d1Var == d1.MESSAGE_LIST || d1Var == d1.GROUP_LIST) {
            throw new IllegalStateException("Shouldn't be called for repeated message fields.");
        }
        return new x0(field, i10, d1Var, null, null, 0, false, z10, null, null, null, null, null);
    }

    public static x0 d(Field field, int i10, d1 d1Var, p1.e eVar) {
        a(i10);
        p1.e(field, "field");
        return new x0(field, i10, d1Var, null, null, 0, false, false, null, null, null, eVar, null);
    }

    public static x0 e(Field field, int i10, Object obj, p1.e eVar) {
        p1.e(obj, "mapDefaultEntry");
        a(i10);
        p1.e(field, "field");
        return new x0(field, i10, d1.MAP, null, null, 0, false, true, null, null, obj, eVar, null);
    }

    public static x0 f(int i10, d1 d1Var, a3 a3Var, Class<?> cls, boolean z10, p1.e eVar) {
        a(i10);
        p1.e(d1Var, "fieldType");
        p1.e(a3Var, "oneof");
        p1.e(cls, "oneofStoredType");
        if (d1Var.h()) {
            return new x0(null, i10, d1Var, null, null, 0, false, z10, a3Var, cls, null, eVar, null);
        }
        throw new IllegalArgumentException("Oneof is only supported for scalar fields. Field " + i10 + " is of type " + d1Var);
    }

    public static x0 g(Field field, int i10, d1 d1Var, Field field2) {
        a(i10);
        p1.e(field, "field");
        p1.e(d1Var, "fieldType");
        if (d1Var == d1.MESSAGE_LIST || d1Var == d1.GROUP_LIST) {
            throw new IllegalStateException("Shouldn't be called for repeated message fields.");
        }
        return new x0(field, i10, d1Var, null, null, 0, false, false, null, null, null, null, field2);
    }

    public static x0 h(Field field, int i10, d1 d1Var, p1.e eVar, Field field2) {
        a(i10);
        p1.e(field, "field");
        return new x0(field, i10, d1Var, null, null, 0, false, false, null, null, null, eVar, field2);
    }

    public static x0 i(Field field, int i10, d1 d1Var, Field field2, int i11, boolean z10, p1.e eVar) {
        a(i10);
        p1.e(field, "field");
        p1.e(d1Var, "fieldType");
        p1.e(field2, "presenceField");
        if (y(i11)) {
            return new x0(field, i10, d1Var, null, field2, i11, false, z10, null, null, null, eVar, null);
        }
        throw new IllegalArgumentException(android.support.v4.media.a.a("presenceMask must have exactly one bit set: ", i11));
    }

    public static x0 j(Field field, int i10, d1 d1Var, Field field2, int i11, boolean z10, p1.e eVar) {
        a(i10);
        p1.e(field, "field");
        p1.e(d1Var, "fieldType");
        p1.e(field2, "presenceField");
        if (y(i11)) {
            return new x0(field, i10, d1Var, null, field2, i11, true, z10, null, null, null, eVar, null);
        }
        throw new IllegalArgumentException(android.support.v4.media.a.a("presenceMask must have exactly one bit set: ", i11));
    }

    public static x0 k(Field field, int i10, d1 d1Var, Class<?> cls) {
        a(i10);
        p1.e(field, "field");
        p1.e(d1Var, "fieldType");
        p1.e(cls, "messageClass");
        return new x0(field, i10, d1Var, cls, null, 0, false, false, null, null, null, null, null);
    }

    private static boolean y(int i10) {
        return i10 != 0 && (i10 & (i10 + (-1))) == 0;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(x0 x0Var) {
        return this.f45207d - x0Var.f45207d;
    }

    public Field l() {
        return this.f45213j;
    }

    public p1.e m() {
        return this.f45216m;
    }

    public Field n() {
        return this.f45204a;
    }

    public int o() {
        return this.f45207d;
    }

    public Class<?> p() {
        return this.f45206c;
    }

    public Object q() {
        return this.f45215l;
    }

    public Class<?> r() {
        int i10 = a.f45217a[this.f45205b.ordinal()];
        if (i10 == 1 || i10 == 2) {
            Field field = this.f45204a;
            return field != null ? field.getType() : this.f45214k;
        }
        if (i10 == 3 || i10 == 4) {
            return this.f45206c;
        }
        return null;
    }

    public a3 s() {
        return this.f45212i;
    }

    public Class<?> t() {
        return this.f45214k;
    }

    public Field u() {
        return this.f45208e;
    }

    public int v() {
        return this.f45209f;
    }

    public d1 w() {
        return this.f45205b;
    }

    public boolean x() {
        return this.f45211h;
    }

    public boolean z() {
        return this.f45210g;
    }
}