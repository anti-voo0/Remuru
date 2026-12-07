package com.hivemq.client.internal.shaded.io.netty.handler.codec;

import com.hivemq.client.internal.shaded.io.netty.handler.codec.DefaultHeaders;
import com.hivemq.client.internal.shaded.io.netty.util.HashingStrategy;

/* JADX INFO: loaded from: classes5.dex */
public final class DefaultHeadersImpl<K, V> extends DefaultHeaders<K, V, DefaultHeadersImpl<K, V>> {
    public DefaultHeadersImpl(HashingStrategy<K> hashingStrategy, ValueConverter<V> valueConverter, DefaultHeaders.NameValidator<K> nameValidator) {
        super(hashingStrategy, valueConverter, nameValidator);
    }

    public DefaultHeadersImpl(HashingStrategy<K> hashingStrategy, ValueConverter<V> valueConverter, DefaultHeaders.NameValidator<K> nameValidator, int i10, DefaultHeaders.ValueValidator<V> valueValidator) {
        super(hashingStrategy, valueConverter, nameValidator, i10, valueValidator);
    }
}