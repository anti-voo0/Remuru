package com.hivemq.client.rx.reactivestreams;

import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import org.reactivestreams.u;

/* JADX INFO: loaded from: classes5.dex */
public interface PublisherWithSingle<T, S> extends u<T> {
    void subscribeBoth(@NotNull WithSingleSubscriber<? super T, ? super S> withSingleSubscriber);
}