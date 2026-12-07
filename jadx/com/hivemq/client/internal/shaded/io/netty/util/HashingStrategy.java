package com.hivemq.client.internal.shaded.io.netty.util;

/* JADX INFO: loaded from: classes5.dex */
public interface HashingStrategy<T> {
    public static final HashingStrategy JAVA_HASHER = new HashingStrategy() { // from class: com.hivemq.client.internal.shaded.io.netty.util.HashingStrategy.1
        @Override // com.hivemq.client.internal.shaded.io.netty.util.HashingStrategy
        public boolean equals(Object obj, Object obj2) {
            if (obj != obj2) {
                return obj != null && obj.equals(obj2);
            }
            return true;
        }

        @Override // com.hivemq.client.internal.shaded.io.netty.util.HashingStrategy
        public int hashCode(Object obj) {
            if (obj != null) {
                return obj.hashCode();
            }
            return 0;
        }
    };

    boolean equals(T t10, T t11);

    int hashCode(T t10);
}