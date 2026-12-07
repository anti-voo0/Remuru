package org.java_websocket_new.framing;

import java.nio.ByteBuffer;
import org.java_websocket_new.exceptions.InvalidFrameException;

/* JADX INFO: compiled from: Framedata.java */
/* JADX INFO: loaded from: classes7.dex */
public interface d {

    /* JADX INFO: compiled from: Framedata.java */
    public enum a {
        CONTINUOUS,
        TEXT,
        BINARY,
        PING,
        PONG,
        CLOSING;

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static a[] valuesCustom() {
            a[] aVarArrValuesCustom = values();
            int length = aVarArrValuesCustom.length;
            a[] aVarArr = new a[length];
            System.arraycopy(aVarArrValuesCustom, 0, aVarArr, 0, length);
            return aVarArr;
        }
    }

    boolean b();

    ByteBuffer g();

    void i(d dVar) throws InvalidFrameException;

    a j();

    boolean k();
}