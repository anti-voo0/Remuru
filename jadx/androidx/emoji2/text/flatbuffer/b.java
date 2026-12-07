package androidx.emoji2.text.flatbuffer;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: BaseVector.java */
/* JADX INFO: loaded from: classes2.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f45509a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f45510b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f45511c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected ByteBuffer f45512d;

    protected int a(int i10) {
        return (i10 * this.f45511c) + this.f45509a;
    }

    protected void b(int i10, int i11, ByteBuffer byteBuffer) {
        this.f45512d = byteBuffer;
        if (byteBuffer != null) {
            this.f45509a = i10;
            this.f45510b = byteBuffer.getInt(i10 - 4);
            this.f45511c = i11;
        } else {
            this.f45509a = 0;
            this.f45510b = 0;
            this.f45511c = 0;
        }
    }

    protected int c() {
        return this.f45509a;
    }

    public int d() {
        return this.f45510b;
    }

    public void e() {
        b(0, 0, null);
    }
}