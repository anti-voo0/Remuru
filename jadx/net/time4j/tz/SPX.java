package net.time4j.tz;

import androidx.media3.extractor.ts.c0;
import java.io.Externalizable;
import java.io.IOException;
import java.io.InvalidClassException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.io.ObjectStreamException;
import java.io.StreamCorruptedException;

/* JADX INFO: loaded from: classes7.dex */
final class SPX implements Externalizable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final int f114291c = 12;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final int f114292d = 13;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final int f114293e = 14;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final int f114294f = 15;
    private static final long serialVersionUID = -1000776907354520172L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private transient Object f114295a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient int f114296b;

    public SPX() {
    }

    private Object a(ObjectInput objectInput, byte b10) throws IOException, ClassNotFoundException {
        return new a((k) objectInput.readObject(), (l) objectInput.readObject());
    }

    private Object b(ObjectInput objectInput, byte b10) throws IOException {
        return p.t(objectInput.readInt(), (b10 & com.google.common.base.c.f81826q) == 1 ? objectInput.readInt() : 0);
    }

    private Object c(byte b10) {
        int i10 = b10 & com.google.common.base.c.f81826q;
        return n.e(b.values()[i10 / 2], g.values()[i10 % 2]);
    }

    private Object d(ObjectInput objectInput, byte b10) throws IOException, ClassNotFoundException {
        k kVar = (k) objectInput.readObject();
        m mVar = (m) objectInput.readObject();
        o oVar = l.f114306d;
        if ((b10 & com.google.common.base.c.f81826q) == 1) {
            oVar = (o) objectInput.readObject();
        }
        return new c(kVar, mVar, oVar);
    }

    private void e(ObjectOutput objectOutput) throws IOException {
        a aVar = (a) this.f114295a;
        objectOutput.writeByte(192);
        objectOutput.writeObject(aVar.G());
        objectOutput.writeObject(aVar.i0());
    }

    private void f(ObjectOutput objectOutput) throws IOException {
        p pVar = (p) this.f114295a;
        boolean z10 = pVar.l() != 0;
        objectOutput.writeByte(z10 ? 241 : c0.A);
        objectOutput.writeInt(pVar.m());
        if (z10) {
            objectOutput.writeInt(pVar.l());
        }
    }

    private void g(ObjectOutput objectOutput) throws IOException {
        objectOutput.writeByte(((n) this.f114295a).d() | 208);
    }

    private void h(ObjectOutput objectOutput) throws IOException {
        c cVar = (c) this.f114295a;
        boolean z10 = cVar.O() != l.f114306d;
        objectOutput.writeByte(z10 ? 225 : 224);
        objectOutput.writeObject(cVar.G());
        objectOutput.writeObject(cVar.F());
        if (z10) {
            objectOutput.writeObject(cVar.O());
        }
    }

    private Object readResolve() throws ObjectStreamException {
        return this.f114295a;
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException, ClassNotFoundException {
        byte b10 = objectInput.readByte();
        switch ((b10 & 255) >> 4) {
            case 12:
                this.f114295a = a(objectInput, b10);
                return;
            case 13:
                this.f114295a = c(b10);
                return;
            case 14:
                this.f114295a = d(objectInput, b10);
                return;
            case 15:
                this.f114295a = b(objectInput, b10);
                return;
            default:
                throw new StreamCorruptedException("Unknown serialized type.");
        }
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        switch (this.f114296b) {
            case 12:
                e(objectOutput);
                return;
            case 13:
                g(objectOutput);
                return;
            case 14:
                h(objectOutput);
                return;
            case 15:
                f(objectOutput);
                return;
            default:
                throw new InvalidClassException("Unknown serialized type.");
        }
    }

    SPX(Object obj, int i10) {
        this.f114295a = obj;
        this.f114296b = i10;
    }
}