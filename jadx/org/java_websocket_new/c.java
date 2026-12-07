package org.java_websocket_new;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import org.java_websocket_new.d;

/* JADX INFO: compiled from: SocketChannelIOHelper.java */
/* JADX INFO: loaded from: classes7.dex */
public class c {
    /* JADX WARN: Removed duplicated region for block: B:39:0x0060 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean a(g gVar, ByteChannel byteChannel) throws IOException {
        i iVar;
        ByteBuffer byteBufferPeek = gVar.f116634c.peek();
        if (byteBufferPeek == null) {
            if (byteChannel instanceof i) {
                iVar = (i) byteChannel;
                if (iVar.j1()) {
                    iVar.x3();
                }
            }
            if (gVar.f116634c.isEmpty() && gVar.f() && gVar.r() != null && gVar.r().m() != null && gVar.r().m() == d.b.SERVER) {
                synchronized (gVar) {
                    gVar.h();
                }
            }
            return iVar == null || !((i) byteChannel).j1();
        }
        do {
            byteChannel.write(byteBufferPeek);
            if (byteBufferPeek.remaining() > 0) {
                return false;
            }
            gVar.f116634c.poll();
            byteBufferPeek = gVar.f116634c.peek();
        } while (byteBufferPeek != null);
        iVar = null;
        if (gVar.f116634c.isEmpty()) {
            synchronized (gVar) {
            }
        }
        if (iVar == null) {
            return true;
        }
    }

    public static boolean b(ByteBuffer byteBuffer, g gVar, ByteChannel byteChannel) throws IOException {
        byteBuffer.clear();
        int i10 = byteChannel.read(byteBuffer);
        byteBuffer.flip();
        if (i10 != -1) {
            return i10 != 0;
        }
        gVar.q();
        return false;
    }

    public static boolean c(ByteBuffer byteBuffer, g gVar, i iVar) throws IOException {
        byteBuffer.clear();
        int iB3 = iVar.B3(byteBuffer);
        byteBuffer.flip();
        if (iB3 != -1) {
            return iVar.n1();
        }
        gVar.q();
        return false;
    }
}