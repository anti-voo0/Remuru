package b5;

import androidx.annotation.o0;
import com.bumptech.glide.load.engine.u;
import com.bumptech.glide.util.k;

/* JADX INFO: compiled from: BytesResource.java */
/* JADX INFO: loaded from: classes3.dex */
public class b implements u<byte[]> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f66337a;

    public b(byte[] bArr) {
        k.e(bArr, "Argument must not be null");
        this.f66337a = bArr;
    }

    @Override // com.bumptech.glide.load.engine.u
    public void a() {
    }

    @Override // com.bumptech.glide.load.engine.u
    @o0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public byte[] get() {
        return this.f66337a;
    }

    @Override // com.bumptech.glide.load.engine.u
    @o0
    public Class<byte[]> c() {
        return byte[].class;
    }

    @Override // com.bumptech.glide.load.engine.u
    public int m() {
        return this.f66337a.length;
    }
}