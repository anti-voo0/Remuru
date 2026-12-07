package androidx.emoji2.text.flatbuffer;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: Struct.java */
/* JADX INFO: loaded from: classes2.dex */
public class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected int f45565a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected ByteBuffer f45566b;

    public void a() {
        b(0, null);
    }

    protected void b(int i10, ByteBuffer byteBuffer) {
        this.f45566b = byteBuffer;
        if (byteBuffer != null) {
            this.f45565a = i10;
        } else {
            this.f45565a = 0;
        }
    }
}