package com.hivemq.client.internal.checkpoint;

/* JADX INFO: loaded from: classes5.dex */
public interface Confirmable {
    boolean confirm();

    long getId();
}