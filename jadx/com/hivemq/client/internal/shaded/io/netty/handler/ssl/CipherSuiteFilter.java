package com.hivemq.client.internal.shaded.io.netty.handler.ssl;

import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public interface CipherSuiteFilter {
    String[] filterCipherSuites(Iterable<String> iterable, List<String> list, Set<String> set);
}