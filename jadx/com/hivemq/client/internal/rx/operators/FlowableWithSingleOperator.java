package com.hivemq.client.internal.rx.operators;

import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.rx.FlowableWithSingle;

/* JADX INFO: loaded from: classes5.dex */
abstract class FlowableWithSingleOperator<FU, SU, F, S> extends FlowableWithSingle<F, S> {

    @NotNull
    final FlowableWithSingle<FU, SU> source;

    FlowableWithSingleOperator(@NotNull FlowableWithSingle<FU, SU> flowableWithSingle) {
        this.source = flowableWithSingle;
    }
}