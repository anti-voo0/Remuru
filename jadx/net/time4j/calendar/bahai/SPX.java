package net.time4j.calendar.bahai;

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
    static final int f113109c = 19;
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private transient Object f113110a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient int f113111b;

    public SPX() {
    }

    private a a(ObjectInput objectInput) throws IOException {
        byte b10 = objectInput.readByte();
        byte b11 = objectInput.readByte();
        byte b12 = objectInput.readByte();
        byte b13 = objectInput.readByte();
        return a.i1(b10, b11, b12, b13 == 0 ? d.AYYAM_I_HA : e.e(b13), objectInput.readByte());
    }

    private void b(ObjectOutput objectOutput) throws IOException {
        a aVar = (a) this.f113110a;
        objectOutput.writeByte(aVar.Q0());
        objectOutput.writeByte(aVar.W0());
        objectOutput.writeByte(aVar.Y0());
        objectOutput.writeByte(aVar.Z0() ? aVar.S0().d() : 0);
        objectOutput.writeByte(aVar.I0());
    }

    private Object readResolve() throws ObjectStreamException {
        return this.f113110a;
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        if (objectInput.readByte() != 19) {
            throw new InvalidObjectException("Unknown calendar type.");
        }
        this.f113110a = a(objectInput);
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        objectOutput.writeByte(this.f113111b);
        if (this.f113111b != 19) {
            throw new InvalidClassException("Unsupported calendar type.");
        }
        b(objectOutput);
    }

    SPX(Object obj, int i10) {
        this.f113110a = obj;
        this.f113111b = i10;
    }
}