package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: RawMessageInfo.java */
/* JADX INFO: loaded from: classes2.dex */
final class k3 implements g2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i2 f44898a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f44899b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object[] f44900c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f44901d;

    k3(i2 i2Var, String str, Object[] objArr) {
        this.f44898a = i2Var;
        this.f44899b = str;
        this.f44900c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f44901d = cCharAt;
            return;
        }
        int i10 = cCharAt & 8191;
        int i11 = 13;
        int i12 = 1;
        while (true) {
            int i13 = i12 + 1;
            char cCharAt2 = str.charAt(i12);
            if (cCharAt2 < 55296) {
                this.f44901d = i10 | (cCharAt2 << i11);
                return;
            } else {
                i10 |= (cCharAt2 & 8191) << i11;
                i11 += 13;
                i12 = i13;
            }
        }
    }

    @Override // androidx.datastore.preferences.protobuf.g2
    public boolean a() {
        return (this.f44901d & 2) == 2;
    }

    @Override // androidx.datastore.preferences.protobuf.g2
    public i2 b() {
        return this.f44898a;
    }

    Object[] c() {
        return this.f44900c;
    }

    String d() {
        return this.f44899b;
    }

    @Override // androidx.datastore.preferences.protobuf.g2
    public f3 i() {
        return (this.f44901d & 1) == 1 ? f3.PROTO2 : f3.PROTO3;
    }
}