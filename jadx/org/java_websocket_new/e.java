package org.java_websocket_new;

import java.net.InetSocketAddress;
import org.java_websocket_new.exceptions.InvalidDataException;
import org.java_websocket_new.exceptions.InvalidHandshakeException;
import org.java_websocket_new.framing.d;

/* JADX INFO: compiled from: WebSocketAdapter.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class e implements h {
    @Override // org.java_websocket_new.h
    public void C(d dVar, pd.a aVar) throws InvalidDataException {
    }

    @Override // org.java_websocket_new.h
    public void J(d dVar, pd.a aVar, pd.h hVar) throws InvalidDataException {
    }

    @Override // org.java_websocket_new.h
    public void e(d dVar, org.java_websocket_new.framing.d dVar2) {
    }

    @Override // org.java_websocket_new.h
    public void h(d dVar, org.java_websocket_new.framing.d dVar2) {
    }

    @Override // org.java_websocket_new.h
    public void j(d dVar, org.java_websocket_new.framing.d dVar2) {
        org.java_websocket_new.framing.e eVar = new org.java_websocket_new.framing.e(dVar2);
        eVar.c(d.a.PONG);
        dVar.o(eVar);
    }

    @Override // org.java_websocket_new.h
    public pd.i s(d dVar, org.java_websocket_new.drafts.a aVar, pd.a aVar2) throws InvalidDataException {
        return new pd.e();
    }

    @Override // org.java_websocket_new.h
    public String u(d dVar) throws InvalidDataException {
        InetSocketAddress inetSocketAddressX = dVar.x();
        if (inetSocketAddressX == null) {
            throw new InvalidHandshakeException("socket not bound");
        }
        StringBuffer stringBuffer = new StringBuffer(90);
        stringBuffer.append("<cross-domain-policy><allow-access-from domain=\"*\" to-ports=\"");
        stringBuffer.append(inetSocketAddressX.getPort());
        stringBuffer.append("\" /></cross-domain-policy>\u0000");
        return stringBuffer.toString();
    }
}