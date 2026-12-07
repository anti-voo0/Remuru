package com.hivemq.client.internal.shaded.io.netty.channel;

import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
public interface ChannelId extends Serializable, Comparable<ChannelId> {
    String asLongText();

    String asShortText();
}