package org.objectweb.asm;

/* JADX INFO: compiled from: FieldVisitor.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final int f117490a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected m f117491b;

    protected m(int i10) {
        this(i10, null);
    }

    public a a(String str, boolean z10) {
        m mVar = this.f117491b;
        if (mVar != null) {
            return mVar.a(str, z10);
        }
        return null;
    }

    public void b(c cVar) {
        m mVar = this.f117491b;
        if (mVar != null) {
            mVar.b(cVar);
        }
    }

    public void c() {
        m mVar = this.f117491b;
        if (mVar != null) {
            mVar.c();
        }
    }

    public a d(int i10, c0 c0Var, String str, boolean z10) {
        if (this.f117490a < 327680) {
            throw new UnsupportedOperationException("This feature requires ASM5");
        }
        m mVar = this.f117491b;
        if (mVar != null) {
            return mVar.d(i10, c0Var, str, z10);
        }
        return null;
    }

    protected m(int i10, m mVar) {
        if (i10 != 589824 && i10 != 524288 && i10 != 458752 && i10 != 393216 && i10 != 327680 && i10 != 262144 && i10 != 17432576) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Unsupported api ", i10));
        }
        if (i10 == 17432576) {
            i.a(this);
        }
        this.f117490a = i10;
        this.f117491b = mVar;
    }
}