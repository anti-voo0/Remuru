package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: compiled from: GeneratedMessageInfoFactory.java */
/* JADX INFO: loaded from: classes5.dex */
class j1 implements n2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final j1 f86857a = new j1();

    private j1() {
    }

    public static j1 c() {
        return f86857a;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.n2
    public m2 a(Class<?> messageType) {
        if (!k1.class.isAssignableFrom(messageType)) {
            throw new IllegalArgumentException("Unsupported message type: ".concat(messageType.getName()));
        }
        try {
            return (m2) k1.W8(messageType.asSubclass(k1.class)).E5();
        } catch (Exception e10) {
            throw new RuntimeException("Unable to get message info for ".concat(messageType.getName()), e10);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.n2
    public boolean b(Class<?> messageType) {
        return k1.class.isAssignableFrom(messageType);
    }
}