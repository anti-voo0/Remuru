package androidx.camera.core;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: UseCaseGroup.java */
/* JADX INFO: loaded from: classes.dex */
public final class u3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.q0
    private final v3 f5703a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.o0
    private final List<t3> f5704b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.o0
    private final List<r> f5705c;

    /* JADX INFO: compiled from: UseCaseGroup.java */
    public static final class a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final List<Integer> f5706d = Arrays.asList(1, 2, 4, 3, 7);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private v3 f5707a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List<t3> f5708b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List<r> f5709c = new ArrayList();

        private void d() {
            Iterator<r> it = this.f5709c.iterator();
            int i10 = 0;
            while (it.hasNext()) {
                int iG = it.next().g();
                androidx.camera.core.processing.z0.a(f5706d, iG);
                int i11 = i10 & iG;
                if (i11 > 0) {
                    throw new IllegalArgumentException(String.format(Locale.US, "More than one effects has targets %s.", androidx.camera.core.processing.z0.b(i11)));
                }
                i10 |= iG;
            }
        }

        @androidx.annotation.o0
        public a a(@androidx.annotation.o0 r rVar) {
            this.f5709c.add(rVar);
            return this;
        }

        @androidx.annotation.o0
        public a b(@androidx.annotation.o0 t3 t3Var) {
            this.f5708b.add(t3Var);
            return this;
        }

        @androidx.annotation.o0
        public u3 c() {
            androidx.core.util.t.b(!this.f5708b.isEmpty(), "UseCase must not be empty.");
            d();
            return new u3(this.f5707a, this.f5708b, this.f5709c);
        }

        @androidx.annotation.o0
        public a e(@androidx.annotation.o0 v3 v3Var) {
            this.f5707a = v3Var;
            return this;
        }
    }

    u3(@androidx.annotation.q0 v3 v3Var, @androidx.annotation.o0 List<t3> list, @androidx.annotation.o0 List<r> list2) {
        this.f5703a = v3Var;
        this.f5704b = list;
        this.f5705c = list2;
    }

    @androidx.annotation.o0
    public List<r> a() {
        return this.f5705c;
    }

    @androidx.annotation.o0
    public List<t3> b() {
        return this.f5704b;
    }

    @androidx.annotation.q0
    public v3 c() {
        return this.f5703a;
    }
}