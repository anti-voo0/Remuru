package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.r1;
import java.util.List;

/* JADX INFO: compiled from: ListFieldSchemaLite.java */
/* JADX INFO: loaded from: classes5.dex */
final class b2 implements a2 {
    b2() {
    }

    static <E> r1.l<E> d(Object message, long offset) {
        return (r1.l) s4.Q(message, offset);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r6v2, types: [com.google.crypto.tink.shaded.protobuf.r1$l, java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v4 */
    @Override // com.google.crypto.tink.shaded.protobuf.a2
    public <E> void a(Object obj, Object obj2, long j10) {
        r1.l lVar = (r1.l) s4.Q(obj, j10);
        ?? r62 = (r1.l) s4.Q(obj2, j10);
        int size = lVar.size();
        int size2 = r62.size();
        ?? r02 = lVar;
        r02 = lVar;
        if (size > 0 && size2 > 0) {
            boolean zB0 = lVar.b0();
            ?? A2 = lVar;
            if (!zB0) {
                A2 = lVar.a2(size2 + size);
            }
            A2.addAll(r62);
            r02 = A2;
        }
        if (size > 0) {
            r62 = r02;
        }
        s4.t0(obj, j10, r62);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.a2
    public void b(Object message, long offset) {
        ((r1.l) s4.Q(message, offset)).R();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.a2
    public <L> List<L> c(Object message, long offset) {
        r1.l lVar = (r1.l) s4.Q(message, offset);
        if (lVar.b0()) {
            return lVar;
        }
        int size = lVar.size();
        r1.l lVarA2 = lVar.a2(size == 0 ? 10 : size * 2);
        s4.t0(message, offset, lVarA2);
        return lVarA2;
    }
}