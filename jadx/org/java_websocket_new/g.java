package org.java_websocket_new;

import java.io.IOException;
import java.io.PrintStream;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.channels.SelectionKey;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import org.java_websocket_new.d;
import org.java_websocket_new.drafts.a;
import org.java_websocket_new.exceptions.IncompleteHandshakeException;
import org.java_websocket_new.exceptions.InvalidDataException;
import org.java_websocket_new.exceptions.InvalidHandshakeException;
import org.java_websocket_new.exceptions.WebsocketNotConnectedException;
import org.java_websocket_new.framing.d;
import org.java_websocket_new.server.c;

/* JADX INFO: compiled from: WebSocketImpl.java */
/* JADX INFO: loaded from: classes7.dex */
public class g implements d {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static int f116628s = 16384;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static boolean f116629t = true;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final List<org.java_websocket_new.drafts.a> f116630u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    static final /* synthetic */ boolean f116631v = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SelectionKey f116632a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ByteChannel f116633b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final BlockingQueue<ByteBuffer> f116634c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final BlockingQueue<ByteBuffer> f116635d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile c.b f116636e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile boolean f116637f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private d.a f116638g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final h f116639h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private List<org.java_websocket_new.drafts.a> f116640i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private org.java_websocket_new.drafts.a f116641j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private d.b f116642k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private d.a f116643l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private ByteBuffer f116644m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private pd.a f116645n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f116646o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Integer f116647p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Boolean f116648q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f116649r;

    static {
        ArrayList arrayList = new ArrayList(4);
        f116630u = arrayList;
        arrayList.add(new org.java_websocket_new.drafts.c());
        arrayList.add(new org.java_websocket_new.drafts.b());
        arrayList.add(new org.java_websocket_new.drafts.e());
        arrayList.add(new org.java_websocket_new.drafts.d());
    }

    public g(h hVar, List<org.java_websocket_new.drafts.a> list) {
        this(hVar, (org.java_websocket_new.drafts.a) null);
        this.f116642k = d.b.SERVER;
        if (list == null || list.isEmpty()) {
            this.f116640i = f116630u;
        } else {
            this.f116640i = list;
        }
    }

    private void C(ByteBuffer byteBuffer) {
        if (f116629t) {
            PrintStream printStream = System.out;
            StringBuilder sb2 = new StringBuilder("write(");
            sb2.append(byteBuffer.remaining());
            sb2.append("): {");
            sb2.append(byteBuffer.remaining() > 1000 ? "too big to display" : new String(byteBuffer.array()));
            sb2.append("}");
            printStream.println(sb2.toString());
        }
        this.f116634c.add(byteBuffer);
        this.f116639h.l(this);
    }

    private void D(List<ByteBuffer> list) {
        Iterator<ByteBuffer> it = list.iterator();
        while (it.hasNext()) {
            C(it.next());
        }
    }

    private void e(int i10, String str, boolean z10) {
        d.a aVar = this.f116638g;
        d.a aVar2 = d.a.CLOSING;
        if (aVar == aVar2 || aVar == d.a.CLOSED) {
            return;
        }
        if (aVar == d.a.OPEN) {
            if (i10 == 1006) {
                this.f116638g = aVar2;
                s(i10, str, false);
                return;
            }
            if (this.f116641j.l() != a.EnumC1278a.NONE) {
                try {
                    if (!z10) {
                        try {
                            this.f116639h.k(this, i10, str);
                        } catch (RuntimeException e10) {
                            this.f116639h.F(this, e10);
                        }
                    }
                    o(new org.java_websocket_new.framing.b(i10, str));
                } catch (InvalidDataException e11) {
                    this.f116639h.F(this, e11);
                    s(1006, "generated frame is invalid", false);
                }
            }
            s(i10, str, z10);
        } else if (i10 == -3) {
            s(-3, str, true);
        } else {
            s(-1, str, false);
        }
        if (i10 == 1002) {
            s(i10, str, z10);
        }
        this.f116638g = d.a.CLOSING;
        this.f116644m = null;
    }

    private void l(ByteBuffer byteBuffer) {
        int iF;
        String strA;
        try {
            for (org.java_websocket_new.framing.d dVar : this.f116641j.t(byteBuffer)) {
                if (f116629t) {
                    System.out.println("matched frame: " + dVar);
                }
                d.a aVarJ = dVar.j();
                boolean zK = dVar.k();
                if (aVarJ == d.a.CLOSING) {
                    if (dVar instanceof org.java_websocket_new.framing.a) {
                        org.java_websocket_new.framing.a aVar = (org.java_websocket_new.framing.a) dVar;
                        iF = aVar.f();
                        strA = aVar.a();
                    } else {
                        iF = 1005;
                        strA = "";
                    }
                    if (this.f116638g == d.a.CLOSING) {
                        i(iF, strA, true);
                    } else if (this.f116641j.l() == a.EnumC1278a.TWOWAY) {
                        e(iF, strA, true);
                    } else {
                        s(iF, strA, false);
                    }
                } else if (aVarJ == d.a.PING) {
                    this.f116639h.j(this, dVar);
                } else if (aVarJ == d.a.PONG) {
                    this.f116639h.getClass();
                } else if (!zK || aVarJ == d.a.CONTINUOUS) {
                    if (aVarJ != d.a.CONTINUOUS) {
                        if (this.f116643l != null) {
                            throw new InvalidDataException(1002, "Previous continuous frame sequence not completed.");
                        }
                        this.f116643l = aVarJ;
                    } else if (zK) {
                        if (this.f116643l == null) {
                            throw new InvalidDataException(1002, "Continuous frame sequence was not started.");
                        }
                        this.f116643l = null;
                    } else if (this.f116643l == null) {
                        throw new InvalidDataException(1002, "Continuous frame sequence was not started.");
                    }
                    try {
                        this.f116639h.h(this, dVar);
                    } catch (RuntimeException e10) {
                        this.f116639h.F(this, e10);
                    }
                } else {
                    if (this.f116643l != null) {
                        throw new InvalidDataException(1002, "Continuous frame sequence not completed.");
                    }
                    if (aVarJ == d.a.TEXT) {
                        try {
                            this.f116639h.D(this, org.java_websocket_new.util.b.e(dVar.g()));
                        } catch (RuntimeException e11) {
                            this.f116639h.F(this, e11);
                        }
                    } else {
                        if (aVarJ != d.a.BINARY) {
                            throw new InvalidDataException(1002, "non control or continious frame expected");
                        }
                        try {
                            this.f116639h.g(this, dVar.g());
                        } catch (RuntimeException e12) {
                            this.f116639h.F(this, e12);
                        }
                    }
                }
            }
        } catch (InvalidDataException e13) {
            this.f116639h.F(this, e13);
            g(e13);
        }
    }

    private boolean n(ByteBuffer byteBuffer) {
        ByteBuffer byteBuffer2;
        pd.f fVarU;
        if (this.f116644m.capacity() == 0) {
            byteBuffer2 = byteBuffer;
        } else {
            if (this.f116644m.remaining() < byteBuffer.remaining()) {
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBuffer.remaining() + this.f116644m.capacity());
                this.f116644m.flip();
                byteBufferAllocate.put(this.f116644m);
                this.f116644m = byteBufferAllocate;
            }
            this.f116644m.put(byteBuffer);
            this.f116644m.flip();
            byteBuffer2 = this.f116644m;
        }
        byteBuffer2.mark();
        try {
            if (this.f116641j == null && u(byteBuffer2) == a.b.MATCHED) {
                try {
                    C(ByteBuffer.wrap(org.java_websocket_new.util.b.g(this.f116639h.u(this))));
                    b(-3, "");
                    return false;
                } catch (InvalidDataException unused) {
                    e(1006, "remote peer closed connection before flashpolicy could be transmitted", true);
                }
            } else {
                try {
                    d.b bVar = this.f116642k;
                    if (bVar == d.b.SERVER) {
                        org.java_websocket_new.drafts.a aVar = this.f116641j;
                        if (aVar != null) {
                            pd.f fVarU2 = aVar.u(byteBuffer2);
                            if (!(fVarU2 instanceof pd.a)) {
                                s(1002, "wrong http function", false);
                                return false;
                            }
                            pd.a aVar2 = (pd.a) fVarU2;
                            if (this.f116641j.b(aVar2) == a.b.MATCHED) {
                                v(aVar2);
                                return true;
                            }
                            b(1002, "the handshake did finaly not match");
                            return false;
                        }
                        Iterator<org.java_websocket_new.drafts.a> it = this.f116640i.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                org.java_websocket_new.drafts.a aVarF = it.next().f();
                                try {
                                    aVarF.s(this.f116642k);
                                    byteBuffer2.reset();
                                    fVarU = aVarF.u(byteBuffer2);
                                } catch (InvalidHandshakeException unused2) {
                                }
                                if (!(fVarU instanceof pd.a)) {
                                    s(1002, "wrong http function", false);
                                    break;
                                }
                                pd.a aVar3 = (pd.a) fVarU;
                                if (aVarF.b(aVar3) == a.b.MATCHED) {
                                    this.f116649r = aVar3.d();
                                    try {
                                        D(aVarF.j(aVarF.o(aVar3, this.f116639h.s(this, aVarF, aVar3)), this.f116642k));
                                        this.f116641j = aVarF;
                                        v(aVar3);
                                        return true;
                                    } catch (RuntimeException e10) {
                                        this.f116639h.F(this, e10);
                                        s(-1, e10.getMessage(), false);
                                    } catch (InvalidDataException e11) {
                                        s(e11.a(), e11.getMessage(), false);
                                    }
                                }
                            } else if (this.f116641j == null) {
                                b(1002, "no draft matches");
                            }
                        }
                    } else if (bVar == d.b.CLIENT) {
                        this.f116641j.s(bVar);
                        pd.f fVarU3 = this.f116641j.u(byteBuffer2);
                        if (!(fVarU3 instanceof pd.h)) {
                            s(1002, "wrong http function", false);
                            return false;
                        }
                        pd.h hVar = (pd.h) fVarU3;
                        if (this.f116641j.a(this.f116645n, hVar) != a.b.MATCHED) {
                            b(1002, "draft " + this.f116641j + " refuses handshake");
                            return false;
                        }
                        try {
                            this.f116639h.getClass();
                            v(hVar);
                            return true;
                        } catch (RuntimeException e12) {
                            this.f116639h.F(this, e12);
                            s(-1, e12.getMessage(), false);
                        } catch (InvalidDataException e13) {
                            s(e13.a(), e13.getMessage(), false);
                        }
                    }
                } catch (InvalidHandshakeException e14) {
                    g(e14);
                }
            }
        } catch (IncompleteHandshakeException e15) {
            if (this.f116644m.capacity() == 0) {
                byteBuffer2.reset();
                int iA = e15.a();
                if (iA == 0) {
                    iA = byteBuffer2.capacity() + 16;
                }
                ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(iA);
                this.f116644m = byteBufferAllocate2;
                byteBufferAllocate2.put(byteBuffer);
            } else {
                ByteBuffer byteBuffer3 = this.f116644m;
                byteBuffer3.position(byteBuffer3.limit());
                ByteBuffer byteBuffer4 = this.f116644m;
                byteBuffer4.limit(byteBuffer4.capacity());
            }
        }
        return false;
    }

    private a.b u(ByteBuffer byteBuffer) throws IncompleteHandshakeException {
        byteBuffer.mark();
        int iLimit = byteBuffer.limit();
        byte[] bArr = org.java_websocket_new.drafts.a.f116576e;
        if (iLimit > bArr.length) {
            return a.b.NOT_MATCHED;
        }
        if (byteBuffer.limit() < bArr.length) {
            throw new IncompleteHandshakeException(bArr.length);
        }
        int i10 = 0;
        while (byteBuffer.hasRemaining()) {
            if (org.java_websocket_new.drafts.a.f116576e[i10] != byteBuffer.get()) {
                byteBuffer.reset();
                return a.b.NOT_MATCHED;
            }
            i10++;
        }
        return a.b.MATCHED;
    }

    private void v(pd.f fVar) {
        if (f116629t) {
            System.out.println("open using draft: ".concat(this.f116641j.getClass().getSimpleName()));
        }
        this.f116638g = d.a.OPEN;
        try {
            this.f116639h.E(this, fVar);
        } catch (RuntimeException e10) {
            this.f116639h.F(this, e10);
        }
    }

    private void w(Collection<org.java_websocket_new.framing.d> collection) {
        if (!isOpen()) {
            throw new WebsocketNotConnectedException();
        }
        Iterator<org.java_websocket_new.framing.d> it = collection.iterator();
        while (it.hasNext()) {
            o(it.next());
        }
    }

    @Override // org.java_websocket_new.d
    public void A(int i10) {
        e(i10, "", false);
    }

    @Override // org.java_websocket_new.d
    public void B(d.a aVar, ByteBuffer byteBuffer, boolean z10) {
        w(this.f116641j.e(aVar, byteBuffer, z10));
    }

    @Override // org.java_websocket_new.d
    public boolean G() {
        return !this.f116634c.isEmpty();
    }

    @Override // org.java_websocket_new.d
    public void I(int i10, String str) {
        i(i10, str, false);
    }

    @Override // org.java_websocket_new.d
    public void a(String str) throws WebsocketNotConnectedException {
        if (str == null) {
            throw new IllegalArgumentException("Cannot send 'null' data to a WebSocketImpl.");
        }
        w(this.f116641j.h(str, this.f116642k == d.b.CLIENT));
    }

    @Override // org.java_websocket_new.d
    public void b(int i10, String str) {
        e(i10, str, false);
    }

    @Override // org.java_websocket_new.d
    public void c(byte[] bArr) throws WebsocketNotConnectedException, IllegalArgumentException {
        t(ByteBuffer.wrap(bArr));
    }

    @Override // org.java_websocket_new.d
    public void close() {
        A(1000);
    }

    @Override // org.java_websocket_new.d
    public String d() {
        return this.f116649r;
    }

    @Override // org.java_websocket_new.d
    public boolean f() {
        return this.f116637f;
    }

    public void g(InvalidDataException invalidDataException) {
        e(invalidDataException.a(), invalidDataException.getMessage(), false);
    }

    public void h() {
        if (this.f116648q == null) {
            throw new IllegalStateException("this method must be used in conjuction with flushAndClose");
        }
        i(this.f116647p.intValue(), this.f116646o, this.f116648q.booleanValue());
    }

    public int hashCode() {
        return super.hashCode();
    }

    protected synchronized void i(int i10, String str, boolean z10) {
        try {
            if (this.f116638g == d.a.CLOSED) {
                return;
            }
            SelectionKey selectionKey = this.f116632a;
            if (selectionKey != null) {
                selectionKey.cancel();
            }
            ByteChannel byteChannel = this.f116633b;
            if (byteChannel != null) {
                try {
                    byteChannel.close();
                } catch (IOException e10) {
                    this.f116639h.F(this, e10);
                }
            }
            try {
                this.f116639h.i(this, i10, str, z10);
            } catch (RuntimeException e11) {
                this.f116639h.F(this, e11);
            }
            org.java_websocket_new.drafts.a aVar = this.f116641j;
            if (aVar != null) {
                aVar.r();
            }
            this.f116645n = null;
            this.f116638g = d.a.CLOSED;
            this.f116634c.clear();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // org.java_websocket_new.d
    public boolean isClosed() {
        return this.f116638g == d.a.CLOSED;
    }

    @Override // org.java_websocket_new.d
    public boolean isConnecting() {
        return this.f116638g == d.a.CONNECTING;
    }

    @Override // org.java_websocket_new.d
    public boolean isOpen() {
        return this.f116638g == d.a.OPEN;
    }

    protected void j(int i10, boolean z10) {
        i(i10, "", z10);
    }

    public void k(ByteBuffer byteBuffer) {
        if (f116629t) {
            PrintStream printStream = System.out;
            StringBuilder sb2 = new StringBuilder("process(");
            sb2.append(byteBuffer.remaining());
            sb2.append("): {");
            sb2.append(byteBuffer.remaining() > 1000 ? "too big to display" : new String(byteBuffer.array(), byteBuffer.position(), byteBuffer.remaining()));
            sb2.append("}");
            printStream.println(sb2.toString());
        }
        if (this.f116638g != d.a.NOT_YET_CONNECTED) {
            l(byteBuffer);
            return;
        }
        if (n(byteBuffer)) {
            if (byteBuffer.hasRemaining()) {
                l(byteBuffer);
            } else if (this.f116644m.hasRemaining()) {
                l(this.f116644m);
            }
        }
    }

    @Override // org.java_websocket_new.d
    public InetSocketAddress m() {
        return this.f116639h.w(this);
    }

    @Override // org.java_websocket_new.d
    public void o(org.java_websocket_new.framing.d dVar) {
        if (f116629t) {
            System.out.println("send frame: " + dVar);
        }
        C(this.f116641j.g(dVar));
    }

    @Override // org.java_websocket_new.d
    public boolean p() {
        return this.f116638g == d.a.CLOSING;
    }

    public void q() {
        if (z() == d.a.NOT_YET_CONNECTED) {
            j(-1, true);
            return;
        }
        if (this.f116637f) {
            i(this.f116647p.intValue(), this.f116646o, this.f116648q.booleanValue());
            return;
        }
        if (this.f116641j.l() == a.EnumC1278a.NONE) {
            j(1000, true);
            return;
        }
        if (this.f116641j.l() != a.EnumC1278a.ONEWAY) {
            j(1006, true);
        } else if (this.f116642k == d.b.SERVER) {
            j(1006, true);
        } else {
            j(1000, true);
        }
    }

    @Override // org.java_websocket_new.d
    public org.java_websocket_new.drafts.a r() {
        return this.f116641j;
    }

    protected synchronized void s(int i10, String str, boolean z10) {
        if (this.f116637f) {
            return;
        }
        this.f116647p = Integer.valueOf(i10);
        this.f116646o = str;
        this.f116648q = Boolean.valueOf(z10);
        this.f116637f = true;
        this.f116639h.l(this);
        try {
            this.f116639h.q(this, i10, str, z10);
        } catch (RuntimeException e10) {
            this.f116639h.F(this, e10);
        }
        org.java_websocket_new.drafts.a aVar = this.f116641j;
        if (aVar != null) {
            aVar.r();
        }
        this.f116645n = null;
    }

    @Override // org.java_websocket_new.d
    public void t(ByteBuffer byteBuffer) throws WebsocketNotConnectedException, IllegalArgumentException {
        if (byteBuffer == null) {
            throw new IllegalArgumentException("Cannot send 'null' data to a WebSocketImpl.");
        }
        w(this.f116641j.i(byteBuffer, this.f116642k == d.b.CLIENT));
    }

    public String toString() {
        return super.toString();
    }

    @Override // org.java_websocket_new.d
    public InetSocketAddress x() {
        return this.f116639h.n(this);
    }

    public void y(pd.b bVar) throws InvalidHandshakeException {
        this.f116645n = this.f116641j.n(bVar);
        this.f116649r = bVar.d();
        try {
            this.f116639h.getClass();
            D(this.f116641j.j(this.f116645n, this.f116642k));
        } catch (RuntimeException e10) {
            this.f116639h.F(this, e10);
            throw new InvalidHandshakeException("rejected because of" + e10);
        } catch (InvalidDataException unused) {
            throw new InvalidHandshakeException("Handshake data rejected by client.");
        }
    }

    @Override // org.java_websocket_new.d
    public d.a z() {
        return this.f116638g;
    }

    public g(h hVar, org.java_websocket_new.drafts.a aVar) {
        this.f116637f = false;
        this.f116638g = d.a.NOT_YET_CONNECTED;
        this.f116641j = null;
        this.f116643l = null;
        this.f116644m = ByteBuffer.allocate(0);
        this.f116645n = null;
        this.f116646o = null;
        this.f116647p = null;
        this.f116648q = null;
        this.f116649r = null;
        if (hVar != null && (aVar != null || this.f116642k != d.b.SERVER)) {
            this.f116634c = new LinkedBlockingQueue();
            this.f116635d = new LinkedBlockingQueue();
            this.f116639h = hVar;
            this.f116642k = d.b.CLIENT;
            if (aVar != null) {
                this.f116641j = aVar.f();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("parameters must not be null");
    }

    @Deprecated
    public g(h hVar, org.java_websocket_new.drafts.a aVar, Socket socket) {
        this(hVar, aVar);
    }

    @Deprecated
    public g(h hVar, List<org.java_websocket_new.drafts.a> list, Socket socket) {
        this(hVar, list);
    }
}