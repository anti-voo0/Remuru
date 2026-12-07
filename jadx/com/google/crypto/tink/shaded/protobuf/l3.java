package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: compiled from: RawMessageInfo.java */
/* JADX INFO: loaded from: classes5.dex */
@y
final class l3 implements m2 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f86894e = 1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f86895f = 4;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o2 f86896a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f86897b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object[] f86898c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f86899d;

    l3(o2 defaultInstance, String info, Object[] objects) {
        this.f86896a = defaultInstance;
        this.f86897b = info;
        this.f86898c = objects;
        char cCharAt = info.charAt(0);
        if (cCharAt < 55296) {
            this.f86899d = cCharAt;
            return;
        }
        int i10 = cCharAt & 8191;
        int i11 = 13;
        int i12 = 1;
        while (true) {
            int i13 = i12 + 1;
            char cCharAt2 = info.charAt(i12);
            if (cCharAt2 < 55296) {
                this.f86899d = i10 | (cCharAt2 << i11);
                return;
            } else {
                i10 |= (cCharAt2 & 8191) << i11;
                i11 += 13;
                i12 = i13;
            }
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.m2
    public boolean a() {
        return (this.f86899d & 2) == 2;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.m2
    public o2 b() {
        return this.f86896a;
    }

    Object[] c() {
        return this.f86898c;
    }

    String d() {
        return this.f86897b;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.m2
    public h3 i() {
        int i10 = this.f86899d;
        return (i10 & 1) != 0 ? h3.PROTO2 : (i10 & 4) == 4 ? h3.EDITIONS : h3.PROTO3;
    }
}