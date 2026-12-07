package org.java_websocket_new.framing;

import java.nio.ByteBuffer;
import org.java_websocket_new.exceptions.InvalidDataException;
import org.java_websocket_new.framing.d;

/* JADX INFO: compiled from: FrameBuilder.java */
/* JADX INFO: loaded from: classes7.dex */
public interface c extends d {
    void c(d.a aVar);

    void d(boolean z10);

    void e(boolean z10);

    void h(ByteBuffer byteBuffer) throws InvalidDataException;
}