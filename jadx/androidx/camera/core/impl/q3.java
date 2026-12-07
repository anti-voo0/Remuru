package androidx.camera.core.impl;

import androidx.camera.core.impl.t3;
import androidx.camera.core.impl.z2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: UseCaseAttachState.java */
/* JADX INFO: loaded from: classes.dex */
public final class q3 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f4621c = "UseCaseAttachState";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f4622a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, b> f4623b = new LinkedHashMap();

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: UseCaseAttachState.java */
    interface a {
        boolean a(b bVar);
    }

    /* JADX INFO: compiled from: UseCaseAttachState.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @androidx.annotation.o0
        private final z2 f4624a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @androidx.annotation.o0
        private final s3<?> f4625b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @androidx.annotation.q0
        private final f3 f4626c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @androidx.annotation.q0
        private final List<t3.b> f4627d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f4628e = false;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f4629f = false;

        b(@androidx.annotation.o0 z2 z2Var, @androidx.annotation.o0 s3<?> s3Var, @androidx.annotation.q0 f3 f3Var, @androidx.annotation.q0 List<t3.b> list) {
            this.f4624a = z2Var;
            this.f4625b = s3Var;
            this.f4626c = f3Var;
            this.f4627d = list;
        }

        boolean a() {
            return this.f4629f;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean b() {
            return this.f4628e;
        }

        @androidx.annotation.q0
        public List<t3.b> c() {
            return this.f4627d;
        }

        @androidx.annotation.o0
        public z2 d() {
            return this.f4624a;
        }

        @androidx.annotation.q0
        public f3 e() {
            return this.f4626c;
        }

        @androidx.annotation.o0
        public s3<?> f() {
            return this.f4625b;
        }

        void g(boolean z10) {
            this.f4629f = z10;
        }

        void h(boolean z10) {
            this.f4628e = z10;
        }

        @androidx.annotation.o0
        public String toString() {
            StringBuilder sb2 = new StringBuilder("UseCaseAttachInfo{mSessionConfig=");
            sb2.append(this.f4624a);
            sb2.append(", mUseCaseConfig=");
            sb2.append(this.f4625b);
            sb2.append(", mStreamSpec=");
            sb2.append(this.f4626c);
            sb2.append(", mCaptureTypes=");
            sb2.append(this.f4627d);
            sb2.append(", mAttached=");
            sb2.append(this.f4628e);
            sb2.append(", mActive=");
            return r3.a(sb2, this.f4629f, '}');
        }
    }

    public q3(@androidx.annotation.o0 String str) {
        this.f4622a = str;
    }

    public static /* synthetic */ boolean a(b bVar) {
        return bVar.a() && bVar.b();
    }

    private b k(@androidx.annotation.o0 String str, @androidx.annotation.o0 z2 z2Var, @androidx.annotation.o0 s3<?> s3Var, @androidx.annotation.q0 f3 f3Var, @androidx.annotation.q0 List<t3.b> list) {
        b bVar = this.f4623b.get(str);
        if (bVar != null) {
            return bVar;
        }
        b bVar2 = new b(z2Var, s3Var, f3Var, list);
        this.f4623b.put(str, bVar2);
        return bVar2;
    }

    private Collection<z2> l(a aVar) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, b> entry : this.f4623b.entrySet()) {
            if (aVar == null || aVar.a(entry.getValue())) {
                arrayList.add(entry.getValue().d());
            }
        }
        return arrayList;
    }

    private Collection<s3<?>> m(a aVar) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, b> entry : this.f4623b.entrySet()) {
            if (aVar == null || aVar.a(entry.getValue())) {
                arrayList.add(entry.getValue().f());
            }
        }
        return arrayList;
    }

    private Collection<b> n(a aVar) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, b> entry : this.f4623b.entrySet()) {
            if (aVar == null || aVar.a(entry.getValue())) {
                arrayList.add(entry.getValue());
            }
        }
        return arrayList;
    }

    @androidx.annotation.o0
    public z2.h e() {
        z2.h hVar = new z2.h();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, b> entry : this.f4623b.entrySet()) {
            b value = entry.getValue();
            if (value.a() && value.b()) {
                String key = entry.getKey();
                hVar.b(value.d());
                arrayList.add(key);
            }
        }
        androidx.camera.core.j2.a("UseCaseAttachState", "Active and attached use case: " + arrayList + " for camera: " + this.f4622a);
        return hVar;
    }

    @androidx.annotation.o0
    public Collection<z2> f() {
        return Collections.unmodifiableCollection(l(new p3()));
    }

    @androidx.annotation.o0
    public z2.h g() {
        z2.h hVar = new z2.h();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, b> entry : this.f4623b.entrySet()) {
            b value = entry.getValue();
            if (value.b()) {
                hVar.b(value.d());
                arrayList.add(entry.getKey());
            }
        }
        androidx.camera.core.j2.a("UseCaseAttachState", "All use case: " + arrayList + " for camera: " + this.f4622a);
        return hVar;
    }

    @androidx.annotation.o0
    public Collection<z2> h() {
        return Collections.unmodifiableCollection(l(new n3()));
    }

    @androidx.annotation.o0
    public Collection<s3<?>> i() {
        return Collections.unmodifiableCollection(m(new o3()));
    }

    @androidx.annotation.o0
    public Collection<b> j() {
        return Collections.unmodifiableCollection(n(new m3()));
    }

    public boolean o(@androidx.annotation.o0 String str) {
        if (this.f4623b.containsKey(str)) {
            return this.f4623b.get(str).b();
        }
        return false;
    }

    public void p(@androidx.annotation.o0 String str) {
        this.f4623b.remove(str);
    }

    public void q(@androidx.annotation.o0 String str, @androidx.annotation.o0 z2 z2Var, @androidx.annotation.o0 s3<?> s3Var, @androidx.annotation.q0 f3 f3Var, @androidx.annotation.q0 List<t3.b> list) {
        k(str, z2Var, s3Var, f3Var, list).g(true);
    }

    public void r(@androidx.annotation.o0 String str, @androidx.annotation.o0 z2 z2Var, @androidx.annotation.o0 s3<?> s3Var, @androidx.annotation.q0 f3 f3Var, @androidx.annotation.q0 List<t3.b> list) {
        k(str, z2Var, s3Var, f3Var, list).h(true);
        u(str, z2Var, s3Var, f3Var, list);
    }

    public void s(@androidx.annotation.o0 String str) {
        if (this.f4623b.containsKey(str)) {
            b bVar = this.f4623b.get(str);
            bVar.h(false);
            if (bVar.a()) {
                return;
            }
            this.f4623b.remove(str);
        }
    }

    public void t(@androidx.annotation.o0 String str) {
        if (this.f4623b.containsKey(str)) {
            b bVar = this.f4623b.get(str);
            bVar.g(false);
            if (bVar.b()) {
                return;
            }
            this.f4623b.remove(str);
        }
    }

    public void u(@androidx.annotation.o0 String str, @androidx.annotation.o0 z2 z2Var, @androidx.annotation.o0 s3<?> s3Var, @androidx.annotation.q0 f3 f3Var, @androidx.annotation.q0 List<t3.b> list) {
        if (this.f4623b.containsKey(str)) {
            b bVar = new b(z2Var, s3Var, f3Var, list);
            b bVar2 = this.f4623b.get(str);
            bVar.h(bVar2.b());
            bVar.g(bVar2.a());
            this.f4623b.put(str, bVar);
        }
    }
}