package net.time4j.tz.spi;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import net.time4j.tz.k;

/* JADX INFO: compiled from: WinZoneID.java */
/* JADX INFO: loaded from: classes7.dex */
final class b implements k, Serializable {
    private static final long serialVersionUID = -4077231634935102213L;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private final String f114408id;

    b(String str) {
        e(str);
        this.f114408id = str;
    }

    private static void e(String str) {
        if (!str.startsWith("WINDOWS~")) {
            throw new IllegalArgumentException("Not a windows zone: ".concat(str));
        }
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        e(this.f114408id);
    }

    @Override // net.time4j.tz.k
    public String b() {
        return this.f114408id;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b) {
            return this.f114408id.equals(((b) obj).f114408id);
        }
        return false;
    }

    public int hashCode() {
        return this.f114408id.hashCode();
    }

    public String toString() {
        return this.f114408id;
    }
}