package net.time4j.engine;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: compiled from: TimeSpan.java */
/* JADX INFO: loaded from: classes7.dex */
public interface n0<U> {

    /* JADX INFO: compiled from: TimeSpan.java */
    public static final class a<U> implements Serializable {
        private static final long serialVersionUID = 1564804888291509484L;
        private final long amount;
        private final U unit;

        private a(long j10, U u10) {
            if (u10 == null) {
                throw new NullPointerException("Missing chronological unit.");
            }
            if (j10 < 0) {
                throw new IllegalArgumentException(androidx.camera.camera2.internal.u.a("Temporal amount must be positive or zero: ", j10));
            }
            this.amount = j10;
            this.unit = u10;
        }

        public static <U> a<U> c(long j10, U u10) {
            return new a<>(j10, u10);
        }

        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            if (this.unit == null || this.amount < 0) {
                throw new InvalidObjectException("Inconsistent state.");
            }
        }

        public long a() {
            return this.amount;
        }

        public U b() {
            return this.unit;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof a) {
                a aVar = (a) a.class.cast(obj);
                if (this.amount == aVar.amount && this.unit.equals(aVar.unit)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            int iHashCode = this.unit.hashCode() * 29;
            long j10 = this.amount;
            return iHashCode + ((int) (j10 ^ (j10 >>> 32)));
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("P");
            sb2.append(this.amount);
            sb2.append('{');
            return androidx.compose.foundation.text.modifiers.g.a(sb2, this.unit, '}');
        }
    }

    <T extends m0<? super U, T>> T a(T t10);

    <T extends m0<? super U, T>> T b(T t10);

    boolean c();

    /* JADX INFO: renamed from: contains */
    boolean h(U u10);

    boolean d();

    /* JADX INFO: renamed from: e */
    long j(U u10);

    List<a<U>> f();

    boolean isEmpty();
}