package w5;

import com.google.crypto.tink.b1;
import com.google.crypto.tink.proto.j5;
import com.google.crypto.tink.tinkkey.d;
import y5.j;

/* JADX INFO: compiled from: ProtoKey.java */
/* JADX INFO: loaded from: classes5.dex */
@j
public final class b implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j5 f119420a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f119421b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b1.b f119422c;

    public b(j5 keyData, b1.b opt) {
        this.f119421b = e(keyData);
        this.f119420a = keyData;
        this.f119422c = opt;
    }

    private static boolean e(j5 keyData) {
        return keyData.h6() == j5.c.UNKNOWN_KEYMATERIAL || keyData.h6() == j5.c.SYMMETRIC || keyData.h6() == j5.c.ASYMMETRIC_PRIVATE;
    }

    @Override // com.google.crypto.tink.tinkkey.d
    public boolean a() {
        return this.f119421b;
    }

    @Override // com.google.crypto.tink.tinkkey.d
    public b1 b() {
        throw new UnsupportedOperationException();
    }

    public b1.b c() {
        return this.f119422c;
    }

    public j5 d() {
        return this.f119420a;
    }
}