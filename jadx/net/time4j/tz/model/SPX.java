package net.time4j.tz.model;

import com.amap.api.services.core.AMapException;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.Externalizable;
import java.io.IOException;
import java.io.InvalidClassException;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.io.ObjectStreamException;
import java.io.StreamCorruptedException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.time4j.e0;
import net.time4j.g1;
import net.time4j.m0;
import net.time4j.tz.p;
import net.time4j.tz.q;
import okio.h1;
import org.objectweb.asm.w;

/* JADX INFO: loaded from: classes7.dex */
final class SPX implements Externalizable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final int f114331c = 120;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final int f114332d = 121;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final int f114333e = 122;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final int f114334f = 125;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final int f114335g = 126;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final int f114336h = 127;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final long f114337i = -4575744000L;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final long f114338j = 22642848000L;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final long f114339k = 15040511099L;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f114340l = 0;
    private static final long serialVersionUID = 6526945678752534989L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private transient Object f114341a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient int f114342b;

    public SPX() {
    }

    private static Object a(ObjectInput objectInput) throws IOException {
        return new a(j(objectInput), false, false);
    }

    private static Object b(ObjectInput objectInput) throws IOException, ClassNotFoundException {
        List<q> listJ = j(objectInput);
        return l.p(p.s(listJ.get(0).f()), listJ, h(objectInput), false, false);
    }

    private static d c(DataInput dataInput) throws IOException {
        byte b10 = dataInput.readByte();
        e0 e0VarN = e0.n((b10 & 255) >>> 4);
        int i10 = b10 & com.google.common.base.c.f81826q;
        i iVar = i.VALUES[i10 % 3];
        int i11 = i(i10);
        byte b11 = dataInput.readByte();
        int i12 = (b11 & 255) >>> 3;
        g1 g1VarK = g1.k(b11 & 7);
        byte b12 = dataInput.readByte();
        boolean z10 = ((b12 & 255) >>> 7) == 1;
        int i13 = b12 & h1.f115764a;
        if (i11 == -1) {
            i11 = f(dataInput);
        }
        return new c(e0VarN, i12, g1VarK, i13 == 63 ? dataInput.readInt() : i13 * AMapException.f71874h3, iVar, i11, z10);
    }

    private static d d(DataInput dataInput) throws IOException {
        byte b10 = dataInput.readByte();
        int i10 = (b10 & 255) >>> 4;
        int i11 = b10 & com.google.common.base.c.f81826q;
        i iVar = i.VALUES[i11 % 3];
        int i12 = i(i11);
        byte b11 = dataInput.readByte();
        int i13 = (b11 & 255) >>> 3;
        int iN = n(b11 & 7);
        if (i12 == -1) {
            i12 = f(dataInput);
        }
        int i14 = i12;
        if (iN == -1) {
            iN = dataInput.readInt();
        }
        return new f(e0.n(i10), i13, iN, iVar, i14);
    }

    private static d e(DataInput dataInput) throws IOException {
        byte b10 = dataInput.readByte();
        e0 e0VarN = e0.n((b10 & 255) >>> 4);
        int i10 = b10 & com.google.common.base.c.f81826q;
        i iVar = i.VALUES[i10 % 3];
        int i11 = i(i10);
        byte b11 = dataInput.readByte();
        g1 g1VarK = g1.k((b11 & 255) >>> 5);
        int i12 = b11 & com.google.common.base.c.I;
        if (i11 == -1) {
            i11 = f(dataInput);
        }
        return new h(e0VarN, g1VarK, i12 == 31 ? dataInput.readInt() : i12 * 3600, iVar, i11);
    }

    private static int f(DataInput dataInput) throws IOException {
        byte b10 = dataInput.readByte();
        return b10 == 127 ? dataInput.readInt() : b10 * 900;
    }

    private static Object g(ObjectInput objectInput) throws IOException, ClassNotFoundException {
        long j10;
        int i10 = objectInput.readByte() & 255;
        if (i10 == 255) {
            j10 = objectInput.readLong();
        } else {
            j10 = (((long) ((i10 << 16) + ((objectInput.readByte() & 255) << 8) + (255 & objectInput.readByte()))) * 900) + f114337i;
        }
        return new j(new q(j10, f(objectInput), f(objectInput), f(objectInput)), h(objectInput), false);
    }

    private static List<d> h(ObjectInput objectInput) throws IOException, ClassNotFoundException {
        d dVarD;
        byte b10 = objectInput.readByte();
        if (b10 == 0) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList(b10);
        d dVar = null;
        int i10 = 0;
        while (i10 < b10) {
            switch (objectInput.readByte()) {
                case 120:
                    dVarD = d(objectInput);
                    break;
                case 121:
                    dVarD = c(objectInput);
                    break;
                case 122:
                    dVarD = e(objectInput);
                    break;
                default:
                    dVarD = (d) objectInput.readObject();
                    break;
            }
            if (dVar != null && k.INSTANCE.compare(dVar, dVarD) >= 0) {
                throw new InvalidObjectException("Order of daylight saving rules is not ascending.");
            }
            arrayList.add(dVarD);
            i10++;
            dVar = dVarD;
        }
        return arrayList;
    }

    private static int i(int i10) {
        int i11 = i10 / 3;
        if (i11 == 0) {
            return 0;
        }
        if (i11 == 1) {
            return AMapException.f71874h3;
        }
        if (i11 != 2) {
            return i11 != 3 ? -1 : 7200;
        }
        return 3600;
    }

    private static List<q> j(ObjectInput objectInput) throws IOException {
        long j10;
        long j11;
        int i10 = objectInput.readInt();
        if (i10 == 0) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList(i10);
        int iF = f(objectInput);
        long j12 = Long.MIN_VALUE;
        int i11 = iF;
        int i12 = 0;
        while (i12 < i10) {
            byte b10 = objectInput.readByte();
            boolean z10 = b10 < 0;
            int i13 = (b10 >>> 5) & 3;
            int iO = o((b10 >>> 2) & 7);
            if (iO == -1) {
                j11 = objectInput.readLong();
                j10 = j12;
            } else {
                j10 = j12;
                j11 = ((((((long) ((((b10 & 3) << 16) | ((objectInput.readByte() & 255) << 8)) | (objectInput.readByte() & 255))) * 86400) + f114337i) + ((long) iO)) - 7200) - ((long) iF);
            }
            long j13 = j11;
            if (j13 <= j10) {
                throw new StreamCorruptedException("Wrong order of transitions.");
            }
            int iF2 = i13 != 1 ? i13 != 2 ? i13 != 3 ? f(objectInput) : 7200 : 3600 : 0;
            if (z10) {
                iF = f(objectInput);
            }
            int i14 = iF + (iF2 == Integer.MAX_VALUE ? 0 : iF2);
            arrayList.add(new q(j13, i11, i14, iF2));
            i12++;
            j12 = j13;
            i11 = i14;
        }
        return arrayList;
    }

    private static int k(int i10) {
        if (i10 == 0) {
            return 1;
        }
        if (i10 == 3600) {
            return 2;
        }
        if (i10 == 7200) {
            return 3;
        }
        if (i10 == 10800) {
            return 4;
        }
        if (i10 == 79200) {
            return 5;
        }
        if (i10 != 82800) {
            return i10 != 86400 ? 0 : 7;
        }
        return 6;
    }

    private static int l(int i10) {
        if (i10 == 0) {
            return 1;
        }
        if (i10 == 60) {
            return 2;
        }
        if (i10 == 3600) {
            return 3;
        }
        if (i10 == 7200) {
            return 4;
        }
        if (i10 == 10800) {
            return 5;
        }
        if (i10 != 14400) {
            return i10 != 18000 ? 0 : 7;
        }
        return 6;
    }

    private static int m(g gVar) {
        return net.time4j.base.c.g(gVar.c() * 86400) + gVar.f().s(m0.C);
    }

    private static int n(int i10) {
        switch (i10) {
            case 1:
                return 0;
            case 2:
                return 3600;
            case 3:
                return 7200;
            case 4:
                return 10800;
            case 5:
                return 79200;
            case 6:
                return 82800;
            case 7:
                return 86400;
            default:
                return -1;
        }
    }

    private static int o(int i10) {
        switch (i10) {
            case 1:
                return 0;
            case 2:
                return 60;
            case 3:
                return 3600;
            case 4:
                return 7200;
            case 5:
                return 10800;
            case 6:
                return 14400;
            case 7:
                return 18000;
            default:
                return -1;
        }
    }

    private static void p(Object obj, ObjectOutput objectOutput) throws IOException {
        ((a) obj).E(objectOutput);
    }

    private static void q(Object obj, ObjectOutput objectOutput) throws IOException {
        b bVar = (b) obj;
        bVar.u(objectOutput);
        x(bVar.t(), objectOutput);
    }

    private static void r(Object obj, DataOutput dataOutput) throws IOException {
        int i10;
        c cVar = (c) obj;
        boolean zU = u(cVar, dataOutput);
        dataOutput.writeByte(((cVar.v() << 3) | cVar.w()) & 255);
        boolean z10 = false;
        int i11 = cVar.x() ? 128 : 0;
        int iM = m(cVar);
        if (iM % AMapException.f71874h3 == 0) {
            i10 = i11 | (iM / AMapException.f71874h3);
            z10 = true;
        } else {
            i10 = i11 | 63;
        }
        dataOutput.writeByte(i10 & 255);
        if (!zU) {
            v(dataOutput, cVar.e());
        }
        if (z10) {
            return;
        }
        dataOutput.writeInt(iM);
    }

    private Object readResolve() throws ObjectStreamException {
        return this.f114341a;
    }

    private static void s(Object obj, DataOutput dataOutput) throws IOException {
        f fVar = (f) obj;
        boolean zU = u(fVar, dataOutput);
        int iV = fVar.v() << 3;
        int iM = m(fVar);
        int iK = k(iM);
        dataOutput.writeByte((iV | iK) & 255);
        if (!zU) {
            v(dataOutput, fVar.e());
        }
        if (iK == 0) {
            dataOutput.writeInt(iM);
        }
    }

    private static void t(Object obj, DataOutput dataOutput) throws IOException {
        int i10;
        boolean z10;
        h hVar = (h) obj;
        boolean zU = u(hVar, dataOutput);
        int iV = hVar.v() << 5;
        int iM = m(hVar);
        if (iM % 3600 == 0) {
            i10 = iV | (iM / 3600);
            z10 = true;
        } else {
            i10 = iV | 31;
            z10 = false;
        }
        dataOutput.writeByte(i10 & 255);
        if (!zU) {
            v(dataOutput, hVar.e());
        }
        if (z10) {
            return;
        }
        dataOutput.writeInt(iM);
    }

    private static boolean u(g gVar, DataOutput dataOutput) throws IOException {
        int i10;
        int iL = gVar.l() << 4;
        int iOrdinal = gVar.d().ordinal();
        int iE = gVar.e();
        boolean z10 = true;
        if (iE == 0) {
            i10 = iL | iOrdinal;
        } else {
            if (iE == 1800) {
                iOrdinal += 3;
            } else if (iE == 3600) {
                iOrdinal += 6;
            } else if (iE != 7200) {
                i10 = iL | (iOrdinal + 12);
                z10 = false;
            } else {
                iOrdinal += 9;
            }
            i10 = iL | iOrdinal;
        }
        dataOutput.writeByte(i10 & 255);
        return z10;
    }

    private static void v(DataOutput dataOutput, int i10) throws IOException {
        if (i10 % 900 == 0) {
            dataOutput.writeByte(i10 / 900);
        } else {
            dataOutput.writeByte(127);
            dataOutput.writeInt(i10);
        }
    }

    private static void w(Object obj, ObjectOutput objectOutput) throws IOException {
        j jVar = (j) obj;
        q qVarU = jVar.u();
        long jE = qVarU.e();
        if (jE < f114337i || jE >= 10464767099L || jE % 900 != 0) {
            objectOutput.writeByte(255);
            objectOutput.writeLong(qVarU.e());
        } else {
            int i10 = (int) ((jE - f114337i) / 900);
            objectOutput.writeByte((i10 >>> 16) & 255);
            objectOutput.writeByte((i10 >>> 8) & 255);
            objectOutput.writeByte(i10 & 255);
        }
        v(objectOutput, qVarU.f());
        v(objectOutput, qVarU.i());
        v(objectOutput, qVarU.d());
        x(jVar.w(), objectOutput);
    }

    private static void x(List<d> list, ObjectOutput objectOutput) throws IOException {
        objectOutput.writeByte(list.size());
        for (d dVar : list) {
            objectOutput.writeByte(dVar.g());
            switch (dVar.g()) {
                case 120:
                    s(dVar, objectOutput);
                    break;
                case 121:
                    r(dVar, objectOutput);
                    break;
                case 122:
                    t(dVar, objectOutput);
                    break;
                default:
                    objectOutput.writeObject(dVar);
                    break;
            }
        }
    }

    private static int y(q qVar, int i10, DataOutput dataOutput) throws IOException {
        int iH = qVar.h();
        int iL = 0;
        boolean z10 = iH != i10;
        byte b10 = z10 ? (byte) 128 : (byte) 0;
        int iD = qVar.d();
        int i11 = iD != 0 ? iD != 3600 ? iD != 7200 ? 0 : 3 : 2 : 1;
        byte b11 = (byte) (b10 | (i11 << 5));
        long jE = qVar.e() + ((long) i10);
        long j10 = 7200 + jE;
        if (j10 >= f114337i && j10 < 18067104000L) {
            iL = l(net.time4j.base.c.d(j10, 86400));
        }
        byte b12 = (byte) ((iL << 2) | b11);
        if (iL == 0) {
            dataOutput.writeByte(b12);
            dataOutput.writeLong(qVar.e());
        } else {
            int i12 = (int) ((jE + 4575751200L) / 86400);
            dataOutput.writeByte((byte) (b12 | ((byte) ((i12 >>> 16) & 3))));
            dataOutput.writeByte((i12 >>> 8) & 255);
            dataOutput.writeByte(i12 & 255);
        }
        if (i11 == 0) {
            v(dataOutput, iD);
        }
        if (z10) {
            v(dataOutput, iH);
        }
        return iH;
    }

    static void z(q[] qVarArr, int i10, DataOutput dataOutput) throws IOException {
        int iMin = Math.min(i10, qVarArr.length);
        dataOutput.writeInt(iMin);
        if (iMin > 0) {
            int iF = qVarArr[0].f();
            v(dataOutput, iF);
            for (int i11 = 0; i11 < iMin; i11++) {
                iF = y(qVarArr[i11], iF, dataOutput);
            }
        }
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException, ClassNotFoundException {
        switch (objectInput.readByte()) {
            case 120:
                this.f114341a = d(objectInput);
                return;
            case 121:
                this.f114341a = c(objectInput);
                return;
            case 122:
                this.f114341a = e(objectInput);
                return;
            case w.f117685j2 /* 123 */:
            case w.f117690k2 /* 124 */:
            default:
                throw new StreamCorruptedException("Unknown serialized type.");
            case 125:
                this.f114341a = g(objectInput);
                return;
            case 126:
                this.f114341a = a(objectInput);
                return;
            case 127:
                this.f114341a = b(objectInput);
                return;
        }
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        objectOutput.writeByte(this.f114342b);
        switch (this.f114342b) {
            case 120:
                s(this.f114341a, objectOutput);
                return;
            case 121:
                r(this.f114341a, objectOutput);
                return;
            case 122:
                t(this.f114341a, objectOutput);
                return;
            case w.f117685j2 /* 123 */:
            case w.f117690k2 /* 124 */:
            default:
                throw new InvalidClassException("Unknown serialized type.");
            case 125:
                w(this.f114341a, objectOutput);
                return;
            case 126:
                p(this.f114341a, objectOutput);
                return;
            case 127:
                q(this.f114341a, objectOutput);
                return;
        }
    }

    SPX(Object obj, int i10) {
        this.f114341a = obj;
        this.f114342b = i10;
    }
}