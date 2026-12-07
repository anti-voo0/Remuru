package androidx.emoji2.text.flatbuffer;

/* JADX INFO: compiled from: ReadWriteBuf.java */
/* JADX INFO: loaded from: classes2.dex */
interface q extends p {
    void a(float f10);

    void b(int i10);

    void c(long j10);

    void d(double d10);

    void e(short s10);

    void f(boolean z10);

    boolean g(int i10);

    void h(int i10, boolean z10);

    void i(int i10, byte b10);

    int j();

    void k(byte b10);

    void l(int i10, byte[] bArr, int i11, int i12);

    @Override // androidx.emoji2.text.flatbuffer.p
    int limit();

    void n(int i10, short s10);

    void p(int i10, int i11);

    void q(byte[] bArr, int i10, int i11);

    void r(int i10, float f10);

    void u(int i10, double d10);

    void v(int i10, long j10);
}