package org.java_websocket_new.drafts;

import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.java_websocket_new.d;
import org.java_websocket_new.exceptions.IncompleteHandshakeException;
import org.java_websocket_new.exceptions.InvalidDataException;
import org.java_websocket_new.exceptions.InvalidHandshakeException;
import org.java_websocket_new.framing.d;
import pd.f;
import pd.h;
import pd.i;

/* JADX INFO: compiled from: Draft.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static int f116574c = 1000;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static int f116575d = 64;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final byte[] f116576e = org.java_websocket_new.util.b.g("<policy-file-request/>\u0000");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected d.b f116577a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected d.a f116578b = null;

    /* JADX INFO: renamed from: org.java_websocket_new.drafts.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Draft.java */
    public enum EnumC1278a {
        NONE,
        ONEWAY,
        TWOWAY;

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static EnumC1278a[] valuesCustom() {
            EnumC1278a[] enumC1278aArrValuesCustom = values();
            int length = enumC1278aArrValuesCustom.length;
            EnumC1278a[] enumC1278aArr = new EnumC1278a[length];
            System.arraycopy(enumC1278aArrValuesCustom, 0, enumC1278aArr, 0, length);
            return enumC1278aArr;
        }
    }

    /* JADX INFO: compiled from: Draft.java */
    public enum b {
        MATCHED,
        NOT_MATCHED;

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static b[] valuesCustom() {
            b[] bVarArrValuesCustom = values();
            int length = bVarArrValuesCustom.length;
            b[] bVarArr = new b[length];
            System.arraycopy(bVarArrValuesCustom, 0, bVarArr, 0, length);
            return bVarArr;
        }
    }

    public static ByteBuffer p(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBuffer.remaining());
        byte b10 = 48;
        while (byteBuffer.hasRemaining()) {
            byte b11 = byteBuffer.get();
            byteBufferAllocate.put(b11);
            if (b10 == 13 && b11 == 10) {
                byteBufferAllocate.limit(byteBufferAllocate.position() - 2);
                byteBufferAllocate.position(0);
                return byteBufferAllocate;
            }
            b10 = b11;
        }
        byteBuffer.position(byteBuffer.position() - byteBufferAllocate.position());
        return null;
    }

    public static String q(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferP = p(byteBuffer);
        if (byteBufferP == null) {
            return null;
        }
        return org.java_websocket_new.util.b.d(byteBufferP.array(), 0, byteBufferP.limit());
    }

    public static pd.c v(ByteBuffer byteBuffer, d.b bVar) throws IncompleteHandshakeException, InvalidHandshakeException {
        pd.c cVar;
        String strQ = q(byteBuffer);
        if (strQ == null) {
            throw new IncompleteHandshakeException(byteBuffer.capacity() + 128);
        }
        String[] strArrSplit = strQ.split(" ", 3);
        if (strArrSplit.length != 3) {
            throw new InvalidHandshakeException();
        }
        if (bVar == d.b.CLIENT) {
            pd.e eVar = new pd.e();
            eVar.k(Short.parseShort(strArrSplit[1]));
            eVar.e(strArrSplit[2]);
            cVar = eVar;
        } else {
            pd.d dVar = new pd.d();
            dVar.c(strArrSplit[1]);
            cVar = dVar;
        }
        String strQ2 = q(byteBuffer);
        while (strQ2 != null && strQ2.length() > 0) {
            String[] strArrSplit2 = strQ2.split(":", 2);
            if (strArrSplit2.length != 2) {
                throw new InvalidHandshakeException("not an http header");
            }
            cVar.a(strArrSplit2[0], strArrSplit2[1].replaceFirst("^ +", ""));
            strQ2 = q(byteBuffer);
        }
        if (strQ2 != null) {
            return cVar;
        }
        throw new IncompleteHandshakeException();
    }

    public abstract b a(pd.a aVar, h hVar) throws InvalidHandshakeException;

    public abstract b b(pd.a aVar) throws InvalidHandshakeException;

    protected boolean c(f fVar) {
        return fVar.g("Upgrade").equalsIgnoreCase("websocket") && fVar.g("Connection").toLowerCase(Locale.ENGLISH).contains("upgrade");
    }

    public int d(int i10) throws InvalidDataException {
        if (i10 >= 0) {
            return i10;
        }
        throw new InvalidDataException(1002, "Negative count");
    }

    public List<org.java_websocket_new.framing.d> e(d.a aVar, ByteBuffer byteBuffer, boolean z10) {
        d.a aVar2;
        if (aVar != d.a.BINARY && aVar != (aVar2 = d.a.TEXT) && aVar != aVar2) {
            throw new IllegalArgumentException("Only Opcode.BINARY or  Opcode.TEXT are allowed");
        }
        if (this.f116578b != null) {
            this.f116578b = d.a.CONTINUOUS;
        } else {
            this.f116578b = aVar;
        }
        org.java_websocket_new.framing.e eVar = new org.java_websocket_new.framing.e(this.f116578b);
        try {
            eVar.h(byteBuffer);
            eVar.d(z10);
            if (z10) {
                this.f116578b = null;
            } else {
                this.f116578b = aVar;
            }
            return Collections.singletonList(eVar);
        } catch (InvalidDataException e10) {
            throw new RuntimeException(e10);
        }
    }

    public abstract a f();

    public abstract ByteBuffer g(org.java_websocket_new.framing.d dVar);

    public abstract List<org.java_websocket_new.framing.d> h(String str, boolean z10);

    public abstract List<org.java_websocket_new.framing.d> i(ByteBuffer byteBuffer, boolean z10);

    public List<ByteBuffer> j(f fVar, d.b bVar) {
        return k(fVar, bVar, true);
    }

    public List<ByteBuffer> k(f fVar, d.b bVar, boolean z10) {
        StringBuilder sb2 = new StringBuilder(100);
        if (fVar instanceof pd.a) {
            sb2.append("GET ");
            sb2.append(((pd.a) fVar).d());
            sb2.append(" HTTP/1.1");
        } else {
            if (!(fVar instanceof h)) {
                throw new RuntimeException("unknow role");
            }
            sb2.append("HTTP/1.1 101 " + ((h) fVar).b());
        }
        sb2.append("\r\n");
        Iterator<String> itJ = fVar.j();
        while (itJ.hasNext()) {
            String next = itJ.next();
            String strG = fVar.g(next);
            sb2.append(next);
            sb2.append(": ");
            sb2.append(strG);
            sb2.append("\r\n");
        }
        sb2.append("\r\n");
        byte[] bArrA = org.java_websocket_new.util.b.a(sb2.toString());
        byte[] content = z10 ? fVar.getContent() : null;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate((content == null ? 0 : content.length) + bArrA.length);
        byteBufferAllocate.put(bArrA);
        if (content != null) {
            byteBufferAllocate.put(content);
        }
        byteBufferAllocate.flip();
        return Collections.singletonList(byteBufferAllocate);
    }

    public abstract EnumC1278a l();

    public d.b m() {
        return this.f116577a;
    }

    public abstract pd.b n(pd.b bVar) throws InvalidHandshakeException;

    public abstract pd.c o(pd.a aVar, i iVar) throws InvalidHandshakeException;

    public abstract void r();

    public void s(d.b bVar) {
        this.f116577a = bVar;
    }

    public abstract List<org.java_websocket_new.framing.d> t(ByteBuffer byteBuffer) throws InvalidDataException;

    public f u(ByteBuffer byteBuffer) throws InvalidHandshakeException {
        return v(byteBuffer, this.f116577a);
    }
}