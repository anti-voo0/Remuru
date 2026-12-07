package net.time4j;

import java.io.DataInput;
import java.io.DataOutput;
import java.io.Externalizable;
import java.io.IOException;
import java.io.InvalidClassException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.io.ObjectStreamException;
import java.io.StreamCorruptedException;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Map;
import net.time4j.engine.n0;
import net.time4j.n;

/* JADX INFO: loaded from: classes7.dex */
final class SPX implements Externalizable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final int f112535c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final int f112536d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final int f112537e = 3;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final int f112538f = 4;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final int f112539g = 5;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final int f112540h = 6;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final int f112541i = 7;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final int f112542j = 8;
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private transient Object f112543a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient int f112544b;

    public SPX() {
    }

    private l0 a(DataInput dataInput, byte b10) throws IOException {
        int i10;
        int i11 = b10 & com.google.common.base.c.f81826q;
        byte b11 = dataInput.readByte();
        int i12 = (b11 >> 5) & 3;
        int i13 = b11 & com.google.common.base.c.I;
        if (i12 == 1) {
            i10 = dataInput.readByte() + 1978;
        } else if (i12 == 2) {
            i10 = dataInput.readShort();
        } else {
            if (i12 != 3) {
                throw new StreamCorruptedException("Unknown year range.");
            }
            i10 = dataInput.readInt();
        }
        return l0.B1(i10, e0.n(i11), i13);
    }

    private Object b(ObjectInput objectInput, byte b10) throws IOException, ClassNotFoundException {
        boolean z10 = (b10 & 1) == 1;
        if ((b10 & 2) == 2) {
            return new n.b(z10, n.v((Map) objectInput.readObject()));
        }
        String utf = objectInput.readUTF();
        String utf2 = objectInput.readUTF();
        int iIndexOf = utf.indexOf("-");
        return new n.b(z10, n.u(iIndexOf == -1 ? new Locale(utf) : new Locale(utf.substring(0, iIndexOf), utf.substring(iIndexOf + 1)), utf2));
    }

    private Object c(ObjectInput objectInput, byte b10) throws IOException, ClassNotFoundException {
        boolean z10 = (b10 & com.google.common.base.c.f81826q) == 1;
        int i10 = objectInput.readInt();
        if (i10 == 0) {
            return p.f0();
        }
        ArrayList arrayList = new ArrayList(i10);
        for (int i11 = 0; i11 < i10; i11++) {
            arrayList.add(n0.a.c(z10 ? objectInput.readLong() : objectInput.readInt(), (z) objectInput.readObject()));
        }
        return new p(arrayList, objectInput.readBoolean());
    }

    private Object d(ObjectInput objectInput, byte b10) throws IOException {
        net.time4j.scale.f fVar = (b10 & 1) == 1 ? net.time4j.scale.f.UTC : net.time4j.scale.f.POSIX;
        long j10 = objectInput.readLong();
        int i10 = (b10 & 2) == 2 ? objectInput.readInt() : 0;
        return fVar == net.time4j.scale.f.UTC ? b0.D(j10, i10) : b0.A(j10, i10);
    }

    private Object e(DataInput dataInput, byte b10) throws IOException {
        return d0.g1(dataInput, (b10 & 1) != 0, ((b10 & 2) >>> 1) != 0);
    }

    private m0 f(DataInput dataInput) throws IOException {
        int i10;
        byte b10 = dataInput.readByte();
        if (b10 < 0) {
            return m0.f1(~b10);
        }
        int i11 = dataInput.readByte();
        int i12 = 0;
        if (i11 < 0) {
            i11 = ~i11;
            i10 = 0;
        } else {
            byte b11 = dataInput.readByte();
            if (b11 < 0) {
                i12 = ~b11;
                i10 = 0;
            } else {
                i10 = dataInput.readInt();
                i12 = b11;
            }
        }
        return m0.i1(b10, i11, i12, i10);
    }

    private Object g(DataInput dataInput, byte b10) throws IOException {
        return n0.E0(a(dataInput, b10), f(dataInput));
    }

    private Object h(DataInput dataInput, byte b10) throws IOException {
        byte b11 = dataInput.readByte();
        g1 g1VarK = g1.k(b11 >> 4);
        int i10 = b11 & com.google.common.base.c.f81826q;
        g1 g1VarK2 = g1.SATURDAY;
        g1 g1VarK3 = g1.SUNDAY;
        if ((b10 & com.google.common.base.c.f81826q) == 1) {
            byte b12 = dataInput.readByte();
            g1VarK2 = g1.k(b12 >> 4);
            g1VarK3 = g1.k(b12 & com.google.common.base.c.f81826q);
        }
        return i1.m(g1VarK, i10, g1VarK2, g1VarK3);
    }

    private void i(DataOutput dataOutput) throws IOException {
        j((l0) this.f112543a, 1, dataOutput);
    }

    private static void j(l0 l0Var, int i10, DataOutput dataOutput) throws IOException {
        int iL = l0Var.l();
        int i11 = (iL < 1850 || iL > 2100) ? Math.abs(iL) < 10000 ? 2 : 3 : 1;
        dataOutput.writeByte((i10 << 4) | l0Var.u());
        dataOutput.writeByte(l0Var.w() | (i11 << 5));
        if (i11 == 1) {
            dataOutput.writeByte(iL - 1978);
        } else if (i11 == 2) {
            dataOutput.writeShort(iL);
        } else {
            dataOutput.writeInt(iL);
        }
    }

    private void k(ObjectOutput objectOutput) throws IOException {
        n.b bVar = (n.b) n.b.class.cast(this.f112543a);
        Locale localeZ = bVar.Z();
        int i10 = bVar.d0() ? org.objectweb.asm.w.Z1 : org.objectweb.asm.w.Y1;
        if (localeZ == null) {
            i10 |= 2;
        }
        objectOutput.writeByte(i10);
        if (localeZ == null) {
            objectOutput.writeObject(bVar.R());
            return;
        }
        String language = localeZ.getLanguage();
        if (!localeZ.getCountry().isEmpty()) {
            StringBuilder sbA = androidx.camera.core.processing.util.e.a(language, "-");
            sbA.append(localeZ.getCountry());
            language = sbA.toString();
        }
        objectOutput.writeUTF(language);
        objectOutput.writeUTF(bVar.N());
    }

    private void l(ObjectOutput objectOutput) throws IOException {
        boolean z10;
        p pVar = (p) p.class.cast(this.f112543a);
        int size = pVar.f().size();
        int iMin = Math.min(size, 6);
        int i10 = 0;
        while (true) {
            if (i10 >= iMin) {
                z10 = false;
                break;
            } else {
                if (((n0.a) pVar.f().get(i10)).a() >= 1000) {
                    z10 = true;
                    break;
                }
                i10++;
            }
        }
        objectOutput.writeByte(z10 ? 97 : 96);
        objectOutput.writeInt(size);
        for (int i11 = 0; i11 < size; i11++) {
            n0.a aVar = (n0.a) pVar.f().get(i11);
            if (z10) {
                objectOutput.writeLong(aVar.a());
            } else {
                objectOutput.writeInt((int) aVar.a());
            }
            objectOutput.writeObject(aVar.b());
        }
        if (size > 0) {
            objectOutput.writeBoolean(pVar.d());
        }
    }

    private void m(ObjectOutput objectOutput) throws IOException {
        b0 b0Var = (b0) b0.class.cast(this.f112543a);
        int i10 = b0Var.m() == net.time4j.scale.f.UTC ? 81 : 80;
        if (b0Var.l() == 0) {
            objectOutput.writeByte(i10);
            objectOutput.writeLong(b0Var.n());
        } else {
            objectOutput.writeByte(i10 | 2);
            objectOutput.writeLong(b0Var.n());
            objectOutput.writeInt(b0Var.l());
        }
    }

    private void n(DataOutput dataOutput) throws IOException {
        ((d0) this.f112543a).u1(dataOutput);
    }

    private void o(DataOutput dataOutput) throws IOException {
        m0 m0Var = (m0) this.f112543a;
        dataOutput.writeByte(32);
        p(m0Var, dataOutput);
    }

    private static void p(m0 m0Var, DataOutput dataOutput) throws IOException {
        if (m0Var.a() != 0) {
            dataOutput.writeByte(m0Var.b());
            dataOutput.writeByte(m0Var.c());
            dataOutput.writeByte(m0Var.q());
            dataOutput.writeInt(m0Var.a());
            return;
        }
        if (m0Var.q() != 0) {
            dataOutput.writeByte(m0Var.b());
            dataOutput.writeByte(m0Var.c());
            dataOutput.writeByte(~m0Var.q());
        } else if (m0Var.c() == 0) {
            dataOutput.writeByte(~m0Var.b());
        } else {
            dataOutput.writeByte(m0Var.b());
            dataOutput.writeByte(~m0Var.c());
        }
    }

    private void q(DataOutput dataOutput) throws IOException {
        n0 n0Var = (n0) this.f112543a;
        j(n0Var.i0(), 8, dataOutput);
        p(n0Var.k0(), dataOutput);
    }

    private void r(DataOutput dataOutput) throws IOException {
        i1 i1Var = (i1) this.f112543a;
        boolean z10 = i1Var.i() == g1.SATURDAY && i1Var.e() == g1.SUNDAY;
        dataOutput.writeByte(!z10 ? 49 : 48);
        dataOutput.writeByte((i1Var.f().d() << 4) | i1Var.h());
        if (z10) {
            return;
        }
        dataOutput.writeByte(i1Var.e().d() | (i1Var.i().d() << 4));
    }

    private Object readResolve() throws ObjectStreamException {
        return this.f112543a;
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException, ClassNotFoundException {
        byte b10 = objectInput.readByte();
        switch ((b10 & 255) >> 4) {
            case 1:
                this.f112543a = a(objectInput, b10);
                return;
            case 2:
                this.f112543a = f(objectInput);
                return;
            case 3:
                this.f112543a = h(objectInput, b10);
                return;
            case 4:
                this.f112543a = e(objectInput, b10);
                return;
            case 5:
                this.f112543a = d(objectInput, b10);
                return;
            case 6:
                this.f112543a = c(objectInput, b10);
                return;
            case 7:
                this.f112543a = b(objectInput, b10);
                return;
            case 8:
                this.f112543a = n0.E0(a(objectInput, b10), f(objectInput));
                return;
            default:
                throw new StreamCorruptedException("Unknown serialized type.");
        }
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        switch (this.f112544b) {
            case 1:
                i(objectOutput);
                return;
            case 2:
                o(objectOutput);
                return;
            case 3:
                r(objectOutput);
                return;
            case 4:
                n(objectOutput);
                return;
            case 5:
                m(objectOutput);
                return;
            case 6:
                l(objectOutput);
                return;
            case 7:
                k(objectOutput);
                return;
            case 8:
                q(objectOutput);
                return;
            default:
                throw new InvalidClassException("Unknown serialized type.");
        }
    }

    SPX(Object obj, int i10) {
        this.f112543a = obj;
        this.f112544b = i10;
    }
}