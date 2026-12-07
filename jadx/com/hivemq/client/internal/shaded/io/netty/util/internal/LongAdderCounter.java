package com.hivemq.client.internal.shaded.io.netty.util.internal;

import java.util.concurrent.atomic.LongAdder;

/* JADX INFO: loaded from: classes5.dex */
@SuppressJava6Requirement(reason = "Usage guarded by java version check")
final class LongAdderCounter extends LongAdder implements LongCounter {
    LongAdderCounter() {
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.internal.LongCounter
    public long value() {
        return longValue();
    }
}