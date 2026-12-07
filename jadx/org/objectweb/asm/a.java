package org.objectweb.asm;

/* JADX INFO: compiled from: AnnotationVisitor.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final int f117285a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected a f117286b;

    protected a(int i10) {
        this(i10, null);
    }

    public void a(String str, Object obj) {
        a aVar = this.f117286b;
        if (aVar != null) {
            aVar.a(str, obj);
        }
    }

    public a b(String str, String str2) {
        a aVar = this.f117286b;
        if (aVar != null) {
            return aVar.b(str, str2);
        }
        return null;
    }

    public a c(String str) {
        a aVar = this.f117286b;
        if (aVar != null) {
            return aVar.c(str);
        }
        return null;
    }

    public void d() {
        a aVar = this.f117286b;
        if (aVar != null) {
            aVar.d();
        }
    }

    public void e(String str, String str2, String str3) {
        a aVar = this.f117286b;
        if (aVar != null) {
            aVar.e(str, str2, str3);
        }
    }

    protected a(int i10, a aVar) {
        if (i10 != 589824 && i10 != 524288 && i10 != 458752 && i10 != 393216 && i10 != 327680 && i10 != 262144 && i10 != 17432576) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Unsupported api ", i10));
        }
        if (i10 == 17432576) {
            i.a(this);
        }
        this.f117285a = i10;
        this.f117286b = aVar;
    }
}