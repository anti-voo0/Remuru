package net.time4j.history;

import java.io.DataInput;
import java.io.DataOutput;
import java.io.Externalizable;
import java.io.IOException;
import java.io.InvalidClassException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.io.ObjectStreamException;
import java.io.StreamCorruptedException;
import net.time4j.engine.b0;
import net.time4j.l0;

/* JADX INFO: loaded from: classes7.dex */
final class SPX implements Externalizable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final int f113883c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final int f113884d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final int f113885e = 3;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int[] f113886f = new int[0];
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private transient Object f113887a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient int f113888b;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f113889a;

        static {
            int[] iArr = new int[net.time4j.history.internal.b.values().length];
            f113889a = iArr;
            try {
                iArr[net.time4j.history.internal.b.PROLEPTIC_GREGORIAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f113889a[net.time4j.history.internal.b.PROLEPTIC_JULIAN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f113889a[net.time4j.history.internal.b.PROLEPTIC_BYZANTINE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f113889a[net.time4j.history.internal.b.SWEDEN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f113889a[net.time4j.history.internal.b.INTRODUCTION_ON_1582_10_15.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public SPX() {
    }

    private static net.time4j.history.internal.b a(int i10) throws StreamCorruptedException {
        for (net.time4j.history.internal.b bVar : net.time4j.history.internal.b.values()) {
            if (bVar.a() == i10) {
                return bVar;
            }
        }
        throw new StreamCorruptedException("Unknown variant of chronological history.");
    }

    private d b(DataInput dataInput, byte b10) throws IOException, ClassNotFoundException {
        int i10 = a.f113889a[a(b10 & com.google.common.base.c.f81826q).ordinal()];
        return i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? i10 != 5 ? d.G(l0.C1(dataInput.readLong(), b0.MODIFIED_JULIAN_DATE)) : d.E() : d.H() : d.f113901s : d.f113900r : d.f113899q;
    }

    private static net.time4j.history.a c(DataInput dataInput) throws IOException {
        int i10 = dataInput.readInt();
        if (i10 <= 0) {
            return null;
        }
        int[] iArr = new int[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            iArr[i11] = 1 - dataInput.readInt();
        }
        return net.time4j.history.a.f(iArr);
    }

    private void d(DataOutput dataOutput) throws IOException {
        d dVar = (d) this.f113887a;
        dataOutput.writeByte(dVar.s().a() | (this.f113888b << 4));
        if (dVar.s() == net.time4j.history.internal.b.SINGLE_CUTOVER_DATE) {
            dataOutput.writeLong(dVar.p().get(0).f113926a);
        }
        int[] iArrE = dVar.x() ? dVar.l().e() : f113886f;
        dataOutput.writeInt(iArrE.length);
        for (int i10 : iArrE) {
            dataOutput.writeInt(i10);
        }
        dVar.w().g(dataOutput);
        dVar.o().j(dataOutput);
    }

    private Object readResolve() throws ObjectStreamException {
        return this.f113887a;
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException, ClassNotFoundException {
        d dVarB;
        byte b10 = objectInput.readByte();
        int i10 = (b10 & 255) >> 4;
        if (i10 == 1) {
            dVarB = b(objectInput, b10);
        } else if (i10 == 2) {
            d dVarB2 = b(objectInput, b10);
            net.time4j.history.a aVarC = c(objectInput);
            dVarB = aVarC != null ? dVarB2.I(aVarC) : dVarB2;
        } else {
            if (i10 != 3) {
                throw new StreamCorruptedException("Unknown serialized type.");
            }
            d dVarB3 = b(objectInput, b10);
            net.time4j.history.a aVarC2 = c(objectInput);
            if (aVarC2 != null) {
                dVarB3 = dVarB3.I(aVarC2);
            }
            dVarB = dVarB3.K(o.e(objectInput)).J(g.i(objectInput));
        }
        this.f113887a = dVarB;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        int i10 = this.f113888b;
        if (i10 != 1 && i10 != 2 && i10 != 3) {
            throw new InvalidClassException("Unknown serialized type.");
        }
        d(objectOutput);
    }

    SPX(Object obj, int i10) {
        this.f113887a = obj;
        this.f113888b = i10;
    }
}