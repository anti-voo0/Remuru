package androidx.camera.core;

import androidx.annotation.c1;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: compiled from: CameraSelector.java */
/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f5741c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f5742d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f5743e = 1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @q0
    public static final int f5744f = 2;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @androidx.annotation.o0
    public static final x f5745g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @androidx.annotation.o0
    public static final x f5746h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.o0
    private final LinkedHashSet<u> f5747a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.q0
    private final String f5748b;

    /* JADX INFO: compiled from: CameraSelector.java */
    @Target({ElementType.TYPE, ElementType.TYPE_USE, ElementType.FIELD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE})
    @androidx.annotation.s0(markerClass = {q0.class})
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    static {
        a aVar = new a();
        aVar.d(0);
        f5745g = aVar.b();
        a aVar2 = new a();
        aVar2.d(1);
        f5746h = aVar2.b();
    }

    x(@androidx.annotation.o0 LinkedHashSet<u> linkedHashSet, @androidx.annotation.q0 String str) {
        this.f5747a = linkedHashSet;
        this.f5748b = str;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @androidx.annotation.o0
    public LinkedHashSet<androidx.camera.core.impl.i0> a(@androidx.annotation.o0 LinkedHashSet<androidx.camera.core.impl.i0> linkedHashSet) {
        ArrayList arrayList = new ArrayList();
        Iterator<androidx.camera.core.impl.i0> it = linkedHashSet.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().b());
        }
        List<v> listB = b(arrayList);
        LinkedHashSet<androidx.camera.core.impl.i0> linkedHashSet2 = new LinkedHashSet<>();
        for (androidx.camera.core.impl.i0 i0Var : linkedHashSet) {
            if (listB.contains(i0Var.b())) {
                linkedHashSet2.add(i0Var);
            }
        }
        return linkedHashSet2;
    }

    @androidx.annotation.o0
    public List<v> b(@androidx.annotation.o0 List<v> list) {
        List<v> arrayList = new ArrayList<>(list);
        Iterator<u> it = this.f5747a.iterator();
        while (it.hasNext()) {
            arrayList = it.next().b(Collections.unmodifiableList(arrayList));
        }
        arrayList.retainAll(list);
        return arrayList;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @androidx.annotation.o0
    public LinkedHashSet<u> c() {
        return this.f5747a;
    }

    @androidx.annotation.q0
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public Integer d() {
        Integer num = null;
        for (u uVar : this.f5747a) {
            if (uVar instanceof androidx.camera.core.impl.y1) {
                Integer numValueOf = Integer.valueOf(((androidx.camera.core.impl.y1) uVar).c());
                if (num == null) {
                    num = numValueOf;
                } else if (!num.equals(numValueOf)) {
                    throw new IllegalStateException("Multiple conflicting lens facing requirements exist.");
                }
            }
        }
        return num;
    }

    @androidx.annotation.q0
    public String e() {
        return this.f5748b;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @androidx.annotation.o0
    public androidx.camera.core.impl.i0 f(@androidx.annotation.o0 LinkedHashSet<androidx.camera.core.impl.i0> linkedHashSet) {
        Iterator<androidx.camera.core.impl.i0> it = a(linkedHashSet).iterator();
        if (it.hasNext()) {
            return it.next();
        }
        throw new IllegalArgumentException("No available camera can be found");
    }

    /* JADX INFO: compiled from: CameraSelector.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @androidx.annotation.o0
        private final LinkedHashSet<u> f5749a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @androidx.annotation.q0
        private String f5750b;

        public a() {
            this.f5749a = new LinkedHashSet<>();
        }

        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public static a c(@androidx.annotation.o0 x xVar) {
            return new a(xVar.c());
        }

        @androidx.annotation.o0
        public a a(@androidx.annotation.o0 u uVar) {
            this.f5749a.add(uVar);
            return this;
        }

        @androidx.annotation.o0
        public x b() {
            return new x(this.f5749a, this.f5750b);
        }

        @androidx.annotation.o0
        public a d(int i10) {
            androidx.core.util.t.o(i10 != -1, "The specified lens facing is invalid.");
            this.f5749a.add(new androidx.camera.core.impl.y1(i10));
            return this;
        }

        @androidx.annotation.o0
        public a e(@androidx.annotation.o0 String str) {
            this.f5750b = str;
            return this;
        }

        private a(@androidx.annotation.o0 LinkedHashSet<u> linkedHashSet) {
            this.f5749a = new LinkedHashSet<>(linkedHashSet);
        }
    }
}