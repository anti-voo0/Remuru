package com.airbnb.lottie.model;

import androidx.annotation.c1;
import androidx.annotation.j;
import androidx.annotation.q0;
import androidx.camera.core.impl.r3;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: KeyPath.java */
/* JADX INFO: loaded from: classes3.dex */
public class e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e f70528c = new e("COMPOSITION");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<String> f70529a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @q0
    private f f70530b;

    public e(String... strArr) {
        this.f70529a = Arrays.asList(strArr);
    }

    private boolean b() {
        return ((String) androidx.appcompat.view.menu.d.a(this.f70529a, 1)).equals("**");
    }

    private boolean f(String str) {
        return "__container".equals(str);
    }

    @c1({c1.a.LIBRARY})
    @j
    public e a(String str) {
        e eVar = new e(this);
        eVar.f70529a.add(str);
        return eVar;
    }

    @c1({c1.a.LIBRARY})
    public boolean c(String str, int i10) {
        if (i10 >= this.f70529a.size()) {
            return false;
        }
        boolean z10 = i10 == this.f70529a.size() - 1;
        String str2 = this.f70529a.get(i10);
        if (!str2.equals("**")) {
            return (z10 || (i10 == this.f70529a.size() + (-2) && b())) && (str2.equals(str) || str2.equals("*"));
        }
        if (!z10 && this.f70529a.get(i10 + 1).equals(str)) {
            return i10 == this.f70529a.size() + (-2) || (i10 == this.f70529a.size() + (-3) && b());
        }
        if (z10) {
            return true;
        }
        int i11 = i10 + 1;
        if (i11 < this.f70529a.size() - 1) {
            return false;
        }
        return this.f70529a.get(i11).equals(str);
    }

    @q0
    @c1({c1.a.LIBRARY})
    public f d() {
        return this.f70530b;
    }

    @c1({c1.a.LIBRARY})
    public int e(String str, int i10) {
        if ("__container".equals(str)) {
            return 0;
        }
        if (this.f70529a.get(i10).equals("**")) {
            return (i10 != this.f70529a.size() - 1 && this.f70529a.get(i10 + 1).equals(str)) ? 2 : 0;
        }
        return 1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            e eVar = (e) obj;
            if (!this.f70529a.equals(eVar.f70529a)) {
                return false;
            }
            f fVar = this.f70530b;
            f fVar2 = eVar.f70530b;
            if (fVar != null) {
                return fVar.equals(fVar2);
            }
            if (fVar2 == null) {
                return true;
            }
        }
        return false;
    }

    public String g() {
        return this.f70529a.toString();
    }

    @c1({c1.a.LIBRARY})
    public boolean h(String str, int i10) {
        if ("__container".equals(str)) {
            return true;
        }
        if (i10 >= this.f70529a.size()) {
            return false;
        }
        return this.f70529a.get(i10).equals(str) || this.f70529a.get(i10).equals("**") || this.f70529a.get(i10).equals("*");
    }

    public int hashCode() {
        int iHashCode = this.f70529a.hashCode() * 31;
        f fVar = this.f70530b;
        return iHashCode + (fVar != null ? fVar.hashCode() : 0);
    }

    @c1({c1.a.LIBRARY})
    public boolean i(String str, int i10) {
        return "__container".equals(str) || i10 < this.f70529a.size() - 1 || this.f70529a.get(i10).equals("**");
    }

    @c1({c1.a.LIBRARY})
    public e j(f fVar) {
        e eVar = new e(this);
        eVar.f70530b = fVar;
        return eVar;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("KeyPath{keys=");
        sb2.append(this.f70529a);
        sb2.append(",resolved=");
        return r3.a(sb2, this.f70530b != null, '}');
    }

    private e(e eVar) {
        this.f70529a = new ArrayList(eVar.f70529a);
        this.f70530b = eVar.f70530b;
    }
}