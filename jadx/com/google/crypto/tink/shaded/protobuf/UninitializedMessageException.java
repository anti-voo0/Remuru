package com.google.crypto.tink.shaded.protobuf;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class UninitializedMessageException extends RuntimeException {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f86741b = -7466929953374883507L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<String> f86742a;

    public UninitializedMessageException(final o2 message) {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
        this.f86742a = null;
    }

    private static String b(final List<String> missingFields) {
        StringBuilder sb2 = new StringBuilder("Message missing required fields: ");
        boolean z10 = true;
        for (String str : missingFields) {
            if (z10) {
                z10 = false;
            } else {
                sb2.append(", ");
            }
            sb2.append(str);
        }
        return sb2.toString();
    }

    public InvalidProtocolBufferException a() {
        return new InvalidProtocolBufferException(getMessage());
    }

    public List<String> c() {
        return Collections.unmodifiableList(this.f86742a);
    }

    public UninitializedMessageException(final List<String> missingFields) {
        super(b(missingFields));
        this.f86742a = missingFields;
    }
}