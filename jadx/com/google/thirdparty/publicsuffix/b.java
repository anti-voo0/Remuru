package com.google.thirdparty.publicsuffix;

import androidx.compose.runtime.tooling.f0;
import com.hivemq.client.internal.shaded.io.netty.util.internal.StringUtil;

/* JADX INFO: compiled from: PublicSuffixType.java */
/* JADX INFO: loaded from: classes5.dex */
@com.google.common.annotations.a
@com.google.common.annotations.b
public enum b {
    PRIVATE(':', StringUtil.COMMA),
    REGISTRY('!', '?');

    private final char innerNodeCode;
    private final char leafNodeCode;

    b(char innerNodeCode, char leafNodeCode) {
        this.innerNodeCode = innerNodeCode;
        this.leafNodeCode = leafNodeCode;
    }

    static b b(char code) {
        for (b bVar : values()) {
            if (bVar.innerNodeCode == code || bVar.leafNodeCode == code) {
                return bVar;
            }
        }
        throw new IllegalArgumentException(f0.a("No enum corresponding to given code: ", code));
    }

    char c() {
        return this.innerNodeCode;
    }

    char d() {
        return this.leafNodeCode;
    }
}