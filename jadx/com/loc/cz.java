package com.loc;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: RobustFlatBufferBuilder.java */
/* JADX INFO: loaded from: classes5.dex */
public final class cz extends gf {
    cz(ByteBuffer byteBuffer) {
        super(byteBuffer);
    }

    @Override // com.loc.gf
    public final int a(CharSequence charSequence) {
        try {
            return super.a(charSequence);
        } catch (Throwable th) {
            el.a(th);
            return super.a("");
        }
    }
}