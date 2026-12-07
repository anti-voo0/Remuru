package androidx.constraintlayout.core.widgets;

/* JADX INFO: compiled from: Rectangle.java */
/* JADX INFO: loaded from: classes2.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f40122a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f40123b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f40124c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f40125d;

    public boolean a(int i10, int i11) {
        int i12;
        int i13 = this.f40122a;
        return i10 >= i13 && i10 < i13 + this.f40124c && i11 >= (i12 = this.f40123b) && i11 < i12 + this.f40125d;
    }

    public int b() {
        return (this.f40122a + this.f40124c) / 2;
    }

    public int c() {
        return (this.f40123b + this.f40125d) / 2;
    }

    void d(int i10, int i11) {
        this.f40122a -= i10;
        this.f40123b -= i11;
        this.f40124c = (i10 * 2) + this.f40124c;
        this.f40125d = (i11 * 2) + this.f40125d;
    }

    boolean e(m mVar) {
        int i10;
        int i11;
        int i12 = this.f40122a;
        int i13 = mVar.f40122a;
        return i12 >= i13 && i12 < i13 + mVar.f40124c && (i10 = this.f40123b) >= (i11 = mVar.f40123b) && i10 < i11 + mVar.f40125d;
    }

    public void f(int i10, int i11, int i12, int i13) {
        this.f40122a = i10;
        this.f40123b = i11;
        this.f40124c = i12;
        this.f40125d = i13;
    }
}