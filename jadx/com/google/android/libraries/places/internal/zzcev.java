package com.google.android.libraries.places.internal;

import java.io.IOException;
import java.nio.channels.WritableByteChannel;
import qd.l;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public interface zzcev extends WritableByteChannel, zzcfi {
    @Override // com.google.android.libraries.places.internal.zzcfi, java.io.Flushable
    void flush() throws IOException;

    @l
    zzcev zzH(@l String str) throws IOException;

    @l
    zzcev zzI(@l byte[] bArr) throws IOException;

    @l
    zzcev zzJ(int i10) throws IOException;

    @l
    zzcev zzK(int i10) throws IOException;

    @l
    zzcev zzL(int i10) throws IOException;
}