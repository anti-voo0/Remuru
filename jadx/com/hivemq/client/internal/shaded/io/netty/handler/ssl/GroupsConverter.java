package com.hivemq.client.internal.shaded.io.netty.handler.ssl;

import com.amap.api.col.s.b0;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
final class GroupsConverter {
    private static final Map<String, String> mappings;

    static {
        HashMap mapA = b0.a("secp224r1", "P-224", "prime256v1", "P-256");
        mapA.put("secp256r1", "P-256");
        mapA.put("secp384r1", "P-384");
        mapA.put("secp521r1", "P-521");
        mapA.put("x25519", "X25519");
        mappings = Collections.unmodifiableMap(mapA);
    }

    private GroupsConverter() {
    }

    static String toOpenSsl(String str) {
        String str2 = mappings.get(str);
        return str2 == null ? str : str2;
    }
}