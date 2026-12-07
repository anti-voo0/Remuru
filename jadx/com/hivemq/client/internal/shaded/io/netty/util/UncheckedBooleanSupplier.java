package com.hivemq.client.internal.shaded.io.netty.util;

/* JADX INFO: loaded from: classes5.dex */
public interface UncheckedBooleanSupplier extends BooleanSupplier {
    public static final UncheckedBooleanSupplier FALSE_SUPPLIER = new UncheckedBooleanSupplier() { // from class: com.hivemq.client.internal.shaded.io.netty.util.UncheckedBooleanSupplier.1
        @Override // com.hivemq.client.internal.shaded.io.netty.util.UncheckedBooleanSupplier, com.hivemq.client.internal.shaded.io.netty.util.BooleanSupplier
        public boolean get() {
            return false;
        }
    };
    public static final UncheckedBooleanSupplier TRUE_SUPPLIER = new UncheckedBooleanSupplier() { // from class: com.hivemq.client.internal.shaded.io.netty.util.UncheckedBooleanSupplier.2
        @Override // com.hivemq.client.internal.shaded.io.netty.util.UncheckedBooleanSupplier, com.hivemq.client.internal.shaded.io.netty.util.BooleanSupplier
        public boolean get() {
            return true;
        }
    };

    @Override // com.hivemq.client.internal.shaded.io.netty.util.BooleanSupplier
    boolean get();
}