package net.time4j.calendar.frenchrev;

import java.io.Externalizable;
import java.io.IOException;
import java.io.InvalidClassException;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.io.ObjectStreamException;

/* JADX INFO: loaded from: classes7.dex */
final class SPX implements Externalizable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final int f113193c = 18;
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private transient Object f113194a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient int f113195b;

    public SPX() {
    }

    private c a(ObjectInput objectInput) throws IOException, ClassNotFoundException {
        int i10 = objectInput.readInt();
        short s10 = objectInput.readShort();
        if (s10 > 360) {
            return c.V0(i10, f.c(s10 - 360));
        }
        int i11 = s10 - 1;
        return c.S0(i10, (i11 / 30) + 1, (i11 % 30) + 1);
    }

    private void b(ObjectOutput objectOutput) throws IOException {
        c cVar = (c) this.f113194a;
        objectOutput.writeInt(cVar.l());
        objectOutput.writeShort(cVar.D0());
    }

    private Object readResolve() throws ObjectStreamException {
        return this.f113194a;
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException, ClassNotFoundException {
        if (objectInput.readByte() != 18) {
            throw new InvalidObjectException("Unknown calendar type.");
        }
        this.f113194a = a(objectInput);
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        objectOutput.writeByte(this.f113195b);
        if (this.f113195b != 18) {
            throw new InvalidClassException("Unsupported calendar type.");
        }
        b(objectOutput);
    }

    SPX(Object obj, int i10) {
        this.f113194a = obj;
        this.f113195b = i10;
    }
}