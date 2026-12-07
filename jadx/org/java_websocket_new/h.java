package org.java_websocket_new;

import java.net.InetSocketAddress;
import java.nio.ByteBuffer;
import org.java_websocket_new.exceptions.InvalidDataException;

/* JADX INFO: compiled from: WebSocketListener.java */
/* JADX INFO: loaded from: classes7.dex */
public interface h {
    void C(d dVar, pd.a aVar) throws InvalidDataException;

    void D(d dVar, String str);

    void E(d dVar, pd.f fVar);

    void F(d dVar, Exception exc);

    void J(d dVar, pd.a aVar, pd.h hVar) throws InvalidDataException;

    void e(d dVar, org.java_websocket_new.framing.d dVar2);

    void g(d dVar, ByteBuffer byteBuffer);

    void h(d dVar, org.java_websocket_new.framing.d dVar2);

    void i(d dVar, int i10, String str, boolean z10);

    void j(d dVar, org.java_websocket_new.framing.d dVar2);

    void k(d dVar, int i10, String str);

    void l(d dVar);

    InetSocketAddress n(d dVar);

    void q(d dVar, int i10, String str, boolean z10);

    pd.i s(d dVar, org.java_websocket_new.drafts.a aVar, pd.a aVar2) throws InvalidDataException;

    String u(d dVar) throws InvalidDataException;

    InetSocketAddress w(d dVar);
}