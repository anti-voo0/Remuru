package com.hivemq.client.rx.reactivestreams;

import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import org.reactivestreams.v;

/* JADX INFO: loaded from: classes5.dex */
public interface WithSingleSubscriber<T, S> extends v<T> {
    void onSingle(@NotNull S s10);
}