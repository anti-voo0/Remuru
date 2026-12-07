package net.time4j.calendar.hindu;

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
    static final int f113233c = 20;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final int f113234d = 21;
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private transient Object f113235a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient int f113236b;

    public SPX() {
    }

    private d a(ObjectInput objectInput) throws IOException {
        j jVarE = j.e(objectInput.readUTF());
        return jVarE.f().f(objectInput.readLong());
    }

    private j b(ObjectInput objectInput) throws IOException {
        return j.e(objectInput.readUTF());
    }

    private void c(ObjectOutput objectOutput) throws IOException {
        d dVar = (d) this.f113235a;
        objectOutput.writeUTF(dVar.t());
        objectOutput.writeLong(dVar.d());
    }

    private void d(ObjectOutput objectOutput) throws IOException {
        objectOutput.writeUTF(((j) this.f113235a).t());
    }

    private Object readResolve() throws ObjectStreamException {
        return this.f113235a;
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        byte b10 = objectInput.readByte();
        if (b10 == 20) {
            this.f113235a = a(objectInput);
        } else {
            if (b10 != 21) {
                throw new InvalidObjectException("Unknown calendar type.");
            }
            this.f113235a = j.e(objectInput.readUTF());
        }
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        objectOutput.writeByte(this.f113236b);
        int i10 = this.f113236b;
        if (i10 == 20) {
            c(objectOutput);
        } else {
            if (i10 != 21) {
                throw new InvalidClassException("Unsupported calendar type.");
            }
            d(objectOutput);
        }
    }

    SPX(Object obj, int i10) {
        this.f113235a = obj;
        this.f113236b = i10;
    }
}