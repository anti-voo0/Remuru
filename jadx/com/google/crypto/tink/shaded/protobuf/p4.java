package com.google.crypto.tink.shaded.protobuf;

import java.io.IOException;

/* JADX INFO: compiled from: UnknownFieldSetLiteSchema.java */
/* JADX INFO: loaded from: classes5.dex */
@y
class p4 extends n4<o4, o4> {
    p4() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.crypto.tink.shaded.protobuf.n4
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public o4 f(Object message) {
        o4 o4VarG = g(message);
        if (o4VarG != o4.c()) {
            return o4VarG;
        }
        o4 o4VarO = o4.o();
        q(message, o4VarO);
        return o4VarO;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.crypto.tink.shaded.protobuf.n4
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public o4 g(Object message) {
        return ((k1) message).unknownFields;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.crypto.tink.shaded.protobuf.n4
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public int h(o4 unknowns) {
        return unknowns.d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.crypto.tink.shaded.protobuf.n4
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public int i(o4 unknowns) {
        return unknowns.e();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.crypto.tink.shaded.protobuf.n4
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public o4 k(o4 target, o4 source) {
        if (o4.c().equals(source)) {
            return target;
        }
        if (o4.c().equals(target)) {
            return o4.n(target, source);
        }
        target.k(source);
        return target;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.crypto.tink.shaded.protobuf.n4
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public o4 n() {
        return o4.o();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.crypto.tink.shaded.protobuf.n4
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public void o(Object message, o4 fields) {
        q(message, fields);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.crypto.tink.shaded.protobuf.n4
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public void q(Object message, o4 fields) {
        ((k1) message).unknownFields = fields;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.crypto.tink.shaded.protobuf.n4
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public o4 s(o4 fields) {
        fields.h();
        return fields;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.crypto.tink.shaded.protobuf.n4
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public void t(o4 fields, y4 writer) throws IOException {
        fields.u(writer);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.crypto.tink.shaded.protobuf.n4
    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public void u(o4 fields, y4 writer) throws IOException {
        fields.x(writer);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.n4
    void j(Object message) {
        g(message).h();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.n4
    boolean r(m3 reader) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.crypto.tink.shaded.protobuf.n4
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public void a(o4 fields, int number, int value) {
        fields.r((number << 3) | 5, Integer.valueOf(value));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.crypto.tink.shaded.protobuf.n4
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public void b(o4 fields, int number, long value) {
        fields.r((number << 3) | 1, Long.valueOf(value));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.crypto.tink.shaded.protobuf.n4
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public void c(o4 fields, int number, o4 subFieldSet) {
        fields.r((number << 3) | 3, subFieldSet);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.crypto.tink.shaded.protobuf.n4
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public void d(o4 fields, int number, u value) {
        fields.r((number << 3) | 2, value);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.crypto.tink.shaded.protobuf.n4
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public void e(o4 fields, int number, long value) {
        fields.r(number << 3, Long.valueOf(value));
    }
}