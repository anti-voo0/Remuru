package org.java_websocket_new.server;

import androidx.datastore.preferences.protobuf.n;
import java.io.IOException;
import java.lang.Thread;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.UnknownHostException;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.channels.CancelledKeyException;
import java.nio.channels.ClosedByInterruptException;
import java.nio.channels.SelectableChannel;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import java.nio.channels.ServerSocketChannel;
import java.nio.channels.SocketChannel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.java_websocket_new.d;
import org.java_websocket_new.e;
import org.java_websocket_new.exceptions.InvalidDataException;
import org.java_websocket_new.f;
import org.java_websocket_new.g;
import org.java_websocket_new.i;

/* JADX INFO: compiled from: WebSocketServer.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class c extends e implements Runnable {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static int f116652n = Runtime.getRuntime().availableProcessors();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static final /* synthetic */ boolean f116653o = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Collection<d> f116654a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InetSocketAddress f116655b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ServerSocketChannel f116656c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Selector f116657d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List<org.java_websocket_new.drafts.a> f116658e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Thread f116659f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final AtomicBoolean f116660g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private List<b> f116661h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private List<g> f116662i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private BlockingQueue<ByteBuffer> f116663j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f116664k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final AtomicInteger f116665l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private a f116666m;

    /* JADX INFO: compiled from: WebSocketServer.java */
    public interface a extends f {
        @Override // org.java_websocket_new.f
        g a(e eVar, List<org.java_websocket_new.drafts.a> list, Socket socket);

        @Override // org.java_websocket_new.f
        g b(e eVar, org.java_websocket_new.drafts.a aVar, Socket socket);

        ByteChannel c(SocketChannel socketChannel, SelectionKey selectionKey) throws IOException;
    }

    /* JADX INFO: compiled from: WebSocketServer.java */
    public class b extends Thread {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final /* synthetic */ boolean f116667c = false;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private BlockingQueue<g> f116668a = new LinkedBlockingQueue();

        /* JADX INFO: compiled from: WebSocketServer.java */
        class a implements Thread.UncaughtExceptionHandler {
            a() {
            }

            @Override // java.lang.Thread.UncaughtExceptionHandler
            public void uncaughtException(Thread thread, Throwable th) {
                Thread.getDefaultUncaughtExceptionHandler().uncaughtException(thread, th);
            }
        }

        public b() {
            setName("WebSocketWorker-" + getId());
            setUncaughtExceptionHandler(new a());
        }

        public void a(g gVar) throws InterruptedException {
            this.f116668a.put(gVar);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            g gVarTake;
            RuntimeException e10;
            c cVar;
            g gVar = null;
            while (true) {
                try {
                    try {
                        gVarTake = this.f116668a.take();
                    } catch (InterruptedException unused) {
                        return;
                    }
                } catch (RuntimeException e11) {
                    gVarTake = gVar;
                    e10 = e11;
                }
                try {
                    ByteBuffer byteBufferPoll = gVarTake.f116635d.poll();
                    try {
                        try {
                            gVarTake.k(byteBufferPoll);
                            cVar = c.this;
                        } catch (Exception e12) {
                            System.err.println("Error while reading from remote connection: " + e12);
                            cVar = c.this;
                        }
                        cVar.l0(byteBufferPoll);
                        gVar = gVarTake;
                    } catch (Throwable th) {
                        c.this.l0(byteBufferPoll);
                        throw th;
                    }
                } catch (RuntimeException e13) {
                    e10 = e13;
                    c.this.a0(gVarTake, e10);
                    return;
                }
            }
        }
    }

    public c(InetSocketAddress inetSocketAddress, int i10, List<org.java_websocket_new.drafts.a> list, Collection<d> collection) {
        this.f116660g = new AtomicBoolean(false);
        this.f116664k = 0;
        this.f116665l = new AtomicInteger(0);
        this.f116666m = new org.java_websocket_new.server.b();
        if (inetSocketAddress == null || i10 < 1 || collection == null) {
            throw new IllegalArgumentException("address and connectionscontainer must not be null and you need at least 1 decoder");
        }
        if (list == null) {
            this.f116658e = Collections.EMPTY_LIST;
        } else {
            this.f116658e = list;
        }
        this.f116655b = inetSocketAddress;
        this.f116654a = collection;
        this.f116662i = new LinkedList();
        this.f116661h = new ArrayList(i10);
        this.f116663j = new LinkedBlockingQueue();
        for (int i11 = 0; i11 < i10; i11++) {
            b bVar = new b();
            this.f116661h.add(bVar);
            bVar.start();
        }
    }

    private Socket X(d dVar) {
        return ((SocketChannel) ((g) dVar).f116632a.channel()).socket();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a0(d dVar, Exception exc) {
        g0(dVar, exc);
        try {
            r0();
        } catch (IOException e10) {
            g0(null, e10);
        } catch (InterruptedException e11) {
            Thread.currentThread().interrupt();
            g0(null, e11);
        }
    }

    private void b0(SelectionKey selectionKey, d dVar, IOException iOException) {
        SelectableChannel selectableChannelChannel;
        if (dVar != null) {
            dVar.I(1006, iOException.getMessage());
            return;
        }
        if (selectionKey == null || (selectableChannelChannel = selectionKey.channel()) == null || !selectableChannelChannel.isOpen()) {
            return;
        }
        try {
            selectableChannelChannel.close();
        } catch (IOException unused) {
        }
        if (g.f116629t) {
            System.out.println("Connection closed because of" + iOException);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l0(ByteBuffer byteBuffer) throws InterruptedException {
        if (this.f116663j.size() > this.f116665l.intValue()) {
            return;
        }
        this.f116663j.put(byteBuffer);
    }

    private void m0(g gVar) throws InterruptedException {
        if (gVar.f116636e == null) {
            List<b> list = this.f116661h;
            gVar.f116636e = list.get(this.f116664k % list.size());
            this.f116664k++;
        }
        gVar.f116636e.a(gVar);
    }

    private ByteBuffer u0() throws InterruptedException {
        return this.f116663j.take();
    }

    @Override // org.java_websocket_new.h
    public final void D(d dVar, String str) {
        i0(dVar, str);
    }

    @Override // org.java_websocket_new.h
    public final void E(d dVar, pd.f fVar) {
        if (O(dVar)) {
            k0(dVar, (pd.a) fVar);
        }
    }

    @Override // org.java_websocket_new.h
    public final void F(d dVar, Exception exc) {
        g0(dVar, exc);
    }

    protected boolean O(d dVar) {
        boolean zAdd;
        if (this.f116660g.get()) {
            dVar.A(1001);
            return true;
        }
        synchronized (this.f116654a) {
            zAdd = this.f116654a.add(dVar);
        }
        return zAdd;
    }

    protected void P(d dVar) throws InterruptedException {
        if (this.f116665l.get() >= n.a(this.f116661h, 2, 1)) {
            return;
        }
        this.f116665l.incrementAndGet();
        this.f116663j.put(R());
    }

    public Collection<d> Q() {
        return this.f116654a;
    }

    public ByteBuffer R() {
        return ByteBuffer.allocate(g.f116628s);
    }

    public InetSocketAddress S() {
        return this.f116655b;
    }

    public List<org.java_websocket_new.drafts.a> T() {
        return Collections.unmodifiableList(this.f116658e);
    }

    protected String U() {
        return "<cross-domain-policy><allow-access-from domain=\"*\" to-ports=\"" + W() + "\" /></cross-domain-policy>";
    }

    public int W() {
        ServerSocketChannel serverSocketChannel;
        int port = S().getPort();
        return (port != 0 || (serverSocketChannel = this.f116656c) == null) ? port : serverSocketChannel.socket().getLocalPort();
    }

    public final f Y() {
        return this.f116666m;
    }

    public abstract void c0(d dVar, int i10, String str, boolean z10);

    public void d0(d dVar, int i10, String str) {
    }

    public void e0(d dVar, int i10, String str, boolean z10) {
    }

    protected boolean f0(SelectionKey selectionKey) {
        return true;
    }

    @Override // org.java_websocket_new.h
    public final void g(d dVar, ByteBuffer byteBuffer) {
    }

    public abstract void g0(d dVar, Exception exc);

    @Override // org.java_websocket_new.e, org.java_websocket_new.h
    @Deprecated
    public void h(d dVar, org.java_websocket_new.framing.d dVar2) {
    }

    public void h0(d dVar, org.java_websocket_new.framing.d dVar2) {
    }

    @Override // org.java_websocket_new.h
    public final void i(d dVar, int i10, String str, boolean z10) {
        this.f116657d.wakeup();
        if (o0(dVar)) {
            c0(dVar, i10, str, z10);
        }
    }

    public abstract void i0(d dVar, String str);

    public void j0(d dVar, ByteBuffer byteBuffer) {
    }

    @Override // org.java_websocket_new.h
    public void k(d dVar, int i10, String str) {
    }

    public abstract void k0(d dVar, pd.a aVar);

    @Override // org.java_websocket_new.h
    public final void l(d dVar) {
        g gVar = (g) dVar;
        try {
            gVar.f116632a.interestOps(5);
        } catch (CancelledKeyException unused) {
            gVar.f116634c.clear();
        }
        this.f116657d.wakeup();
    }

    @Override // org.java_websocket_new.h
    public InetSocketAddress n(d dVar) {
        return (InetSocketAddress) X(dVar).getLocalSocketAddress();
    }

    protected void n0(d dVar) throws InterruptedException {
    }

    protected boolean o0(d dVar) {
        boolean zRemove;
        synchronized (this.f116654a) {
            zRemove = this.f116654a.remove(dVar);
        }
        if (this.f116660g.get() && this.f116654a.size() == 0) {
            this.f116659f.interrupt();
        }
        return zRemove;
    }

    public final void p0(a aVar) {
        this.f116666m = aVar;
    }

    @Override // org.java_websocket_new.h
    public void q(d dVar, int i10, String str, boolean z10) {
    }

    public void q0() {
        if (this.f116659f != null) {
            throw new IllegalStateException(getClass().getName().concat(" can only be started once."));
        }
        new Thread(this).start();
    }

    public void r0() throws InterruptedException, IOException {
        s0(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x01d0 A[Catch: all -> 0x00ca, RuntimeException -> 0x00cd, TRY_ENTER, TryCatch #3 {RuntimeException -> 0x00cd, blocks: (B:15:0x005e, B:30:0x008e, B:32:0x009f, B:34:0x00a5, B:37:0x00ae, B:38:0x00b6, B:39:0x00be, B:41:0x00c4, B:48:0x00d2, B:50:0x00d8, B:51:0x00e1, B:53:0x00e6, B:54:0x00e9, B:115:0x01d0, B:116:0x01d3, B:59:0x00f3, B:60:0x00f9, B:63:0x0100, B:65:0x0107, B:70:0x013c, B:72:0x0142, B:73:0x0148, B:74:0x014c, B:76:0x0154, B:78:0x015a, B:80:0x016b, B:82:0x0173, B:85:0x017b, B:86:0x017f, B:88:0x0184, B:89:0x0187, B:92:0x018a, B:94:0x0190, B:95:0x0196, B:97:0x019e, B:99:0x01a4), top: B:167:0x005e, outer: #4 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() {
        g gVarRemove;
        SelectionKey selectionKey;
        g gVar;
        synchronized (this) {
            try {
                if (this.f116659f != null) {
                    throw new IllegalStateException(getClass().getName().concat(" can only be started once."));
                }
                this.f116659f = Thread.currentThread();
                if (this.f116660g.get()) {
                    return;
                }
                this.f116659f.setName("WebsocketSelector" + this.f116659f.getId());
                try {
                    ServerSocketChannel serverSocketChannelOpen = ServerSocketChannel.open();
                    this.f116656c = serverSocketChannelOpen;
                    serverSocketChannelOpen.configureBlocking(false);
                    ServerSocket serverSocketSocket = this.f116656c.socket();
                    serverSocketSocket.setReceiveBufferSize(g.f116628s);
                    serverSocketSocket.bind(this.f116655b);
                    Selector selectorOpen = Selector.open();
                    this.f116657d = selectorOpen;
                    ServerSocketChannel serverSocketChannel = this.f116656c;
                    serverSocketChannel.register(selectorOpen, serverSocketChannel.validOps());
                    while (!this.f116659f.isInterrupted()) {
                        try {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                this.f116657d.select();
                                                Iterator<SelectionKey> it = this.f116657d.selectedKeys().iterator();
                                                selectionKey = null;
                                                g gVar2 = null;
                                                while (it.hasNext()) {
                                                    try {
                                                        SelectionKey next = it.next();
                                                        try {
                                                            if (next.isValid()) {
                                                                if (next.isAcceptable()) {
                                                                    SocketChannel socketChannelAccept = this.f116656c.accept();
                                                                    socketChannelAccept.configureBlocking(false);
                                                                    g gVarA = this.f116666m.a((e) this, this.f116658e, socketChannelAccept.socket());
                                                                    SelectionKey selectionKeyRegister = socketChannelAccept.register(this.f116657d, 1, gVarA);
                                                                    gVarA.f116632a = selectionKeyRegister;
                                                                    gVarA.f116633b = this.f116666m.c(socketChannelAccept, selectionKeyRegister);
                                                                    it.remove();
                                                                    P(gVarA);
                                                                } else {
                                                                    if (next.isReadable()) {
                                                                        gVar = (g) next.attachment();
                                                                        try {
                                                                            ByteBuffer byteBufferU0 = u0();
                                                                            try {
                                                                                if (org.java_websocket_new.c.b(byteBufferU0, gVar, gVar.f116633b) && byteBufferU0.hasRemaining()) {
                                                                                    gVar.f116635d.put(byteBufferU0);
                                                                                    m0(gVar);
                                                                                    it.remove();
                                                                                    ByteChannel byteChannel = gVar.f116633b;
                                                                                    if ((byteChannel instanceof i) && ((i) byteChannel).n1()) {
                                                                                        this.f116662i.add(gVar);
                                                                                    }
                                                                                } else {
                                                                                    l0(byteBufferU0);
                                                                                }
                                                                                gVar2 = gVar;
                                                                            } catch (IOException e10) {
                                                                                l0(byteBufferU0);
                                                                                throw e10;
                                                                            }
                                                                        } catch (IOException e11) {
                                                                            e = e11;
                                                                            gVarRemove = gVar;
                                                                            selectionKey = next;
                                                                            if (selectionKey != null) {
                                                                            }
                                                                            b0(selectionKey, gVarRemove, e);
                                                                        }
                                                                    }
                                                                    if (next.isWritable()) {
                                                                        g gVar3 = (g) next.attachment();
                                                                        if (org.java_websocket_new.c.a(gVar3, gVar3.f116633b) && next.isValid()) {
                                                                            next.interestOps(1);
                                                                        }
                                                                        gVar2 = gVar3;
                                                                    }
                                                                }
                                                            }
                                                            selectionKey = next;
                                                        } catch (IOException e12) {
                                                            gVar = gVar2;
                                                            e = e12;
                                                        }
                                                    } catch (IOException e13) {
                                                        g gVar4 = gVar2;
                                                        e = e13;
                                                        gVarRemove = gVar4;
                                                    }
                                                }
                                                while (!this.f116662i.isEmpty()) {
                                                    gVarRemove = this.f116662i.remove(0);
                                                    try {
                                                        i iVar = (i) gVarRemove.f116633b;
                                                        ByteBuffer byteBufferU02 = u0();
                                                        try {
                                                            if (org.java_websocket_new.c.c(byteBufferU02, gVarRemove, iVar)) {
                                                                this.f116662i.add(gVarRemove);
                                                            }
                                                            if (byteBufferU02.hasRemaining()) {
                                                                gVarRemove.f116635d.put(byteBufferU02);
                                                                m0(gVarRemove);
                                                            } else {
                                                                l0(byteBufferU02);
                                                            }
                                                        } catch (IOException e14) {
                                                            l0(byteBufferU02);
                                                            throw e14;
                                                        }
                                                    } catch (IOException e15) {
                                                        e = e15;
                                                        if (selectionKey != null) {
                                                            selectionKey.cancel();
                                                        }
                                                        b0(selectionKey, gVarRemove, e);
                                                    }
                                                }
                                            } catch (IOException e16) {
                                                e = e16;
                                                gVarRemove = null;
                                                selectionKey = null;
                                            }
                                        } catch (ClosedByInterruptException unused) {
                                            List<b> list = this.f116661h;
                                            if (list != null) {
                                                Iterator<b> it2 = list.iterator();
                                                while (it2.hasNext()) {
                                                    it2.next().interrupt();
                                                }
                                            }
                                            ServerSocketChannel serverSocketChannel2 = this.f116656c;
                                            if (serverSocketChannel2 != null) {
                                                serverSocketChannel2.close();
                                                return;
                                            }
                                            return;
                                        }
                                    } catch (InterruptedException unused2) {
                                        List<b> list2 = this.f116661h;
                                        if (list2 != null) {
                                            Iterator<b> it3 = list2.iterator();
                                            while (it3.hasNext()) {
                                                it3.next().interrupt();
                                            }
                                        }
                                        ServerSocketChannel serverSocketChannel3 = this.f116656c;
                                        if (serverSocketChannel3 != null) {
                                            serverSocketChannel3.close();
                                            return;
                                        }
                                        return;
                                    } catch (CancelledKeyException unused3) {
                                    }
                                } catch (IOException e17) {
                                    g0(null, e17);
                                    return;
                                }
                            } catch (RuntimeException e18) {
                                a0(null, e18);
                                List<b> list3 = this.f116661h;
                                if (list3 != null) {
                                    Iterator<b> it4 = list3.iterator();
                                    while (it4.hasNext()) {
                                        it4.next().interrupt();
                                    }
                                }
                                ServerSocketChannel serverSocketChannel4 = this.f116656c;
                                if (serverSocketChannel4 != null) {
                                    serverSocketChannel4.close();
                                    return;
                                }
                                return;
                            }
                        } catch (Throwable th) {
                            List<b> list4 = this.f116661h;
                            if (list4 != null) {
                                Iterator<b> it5 = list4.iterator();
                                while (it5.hasNext()) {
                                    it5.next().interrupt();
                                }
                            }
                            ServerSocketChannel serverSocketChannel5 = this.f116656c;
                            if (serverSocketChannel5 != null) {
                                try {
                                    serverSocketChannel5.close();
                                } catch (IOException e19) {
                                    g0(null, e19);
                                }
                            }
                            throw th;
                        }
                    }
                    List<b> list5 = this.f116661h;
                    if (list5 != null) {
                        Iterator<b> it6 = list5.iterator();
                        while (it6.hasNext()) {
                            it6.next().interrupt();
                        }
                    }
                    ServerSocketChannel serverSocketChannel6 = this.f116656c;
                    if (serverSocketChannel6 != null) {
                        serverSocketChannel6.close();
                    }
                } catch (IOException e20) {
                    a0(null, e20);
                }
            } finally {
            }
        }
    }

    @Override // org.java_websocket_new.e, org.java_websocket_new.h
    public pd.i s(d dVar, org.java_websocket_new.drafts.a aVar, pd.a aVar2) throws InvalidDataException {
        return new pd.e();
    }

    public void s0(int i10) throws InterruptedException {
        ArrayList arrayList;
        int i11 = 0;
        if (this.f116660g.compareAndSet(false, true)) {
            synchronized (this.f116654a) {
                arrayList = new ArrayList(this.f116654a);
            }
            int size = arrayList.size();
            while (i11 < size) {
                Object obj = arrayList.get(i11);
                i11++;
                ((d) obj).A(1001);
            }
            synchronized (this) {
                try {
                    Thread thread = this.f116659f;
                    if (thread != null && thread != Thread.currentThread()) {
                        this.f116657d.wakeup();
                        this.f116659f.interrupt();
                        this.f116659f.join(i10);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // org.java_websocket_new.h
    public InetSocketAddress w(d dVar) {
        return (InetSocketAddress) X(dVar).getRemoteSocketAddress();
    }

    public c() throws UnknownHostException {
        this(new InetSocketAddress(80), f116652n, null);
    }

    public c(InetSocketAddress inetSocketAddress) {
        this(inetSocketAddress, f116652n, null);
    }

    public c(InetSocketAddress inetSocketAddress, int i10) {
        this(inetSocketAddress, i10, null);
    }

    public c(InetSocketAddress inetSocketAddress, List<org.java_websocket_new.drafts.a> list) {
        this(inetSocketAddress, f116652n, list);
    }

    public c(InetSocketAddress inetSocketAddress, int i10, List<org.java_websocket_new.drafts.a> list) {
        this(inetSocketAddress, i10, list, new HashSet());
    }
}