package net.time4j.calendar.hindu;

import androidx.camera.camera2.internal.q2;
import java.io.Serializable;
import net.time4j.engine.o;

/* JADX INFO: compiled from: HinduDay.java */
/* JADX INFO: loaded from: classes7.dex */
public final class e extends h implements Comparable<e>, o<d>, Serializable {
    private final boolean leap;
    private final int value;

    private e(int i10, boolean z10) {
        if (i10 < 1 || i10 > 32) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Day-of-month value out of range: ", i10));
        }
        this.value = i10;
        this.leap = z10;
    }

    public static e e(int i10) {
        return new e(i10, false);
    }

    @Override // net.time4j.calendar.hindu.h
    public boolean a() {
        return this.leap;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(e eVar) {
        int i10 = this.value - eVar.value;
        return i10 == 0 ? this.leap ? !eVar.leap ? 1 : 0 : eVar.leap ? -1 : 0 : i10;
    }

    public int c() {
        return this.value;
    }

    @Override // net.time4j.engine.o
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean test(d dVar) {
        return equals(dVar.z0());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof e) {
            e eVar = (e) obj;
            if (this.value == eVar.value && this.leap == eVar.leap) {
                return true;
            }
        }
        return false;
    }

    public e f() {
        return this.leap ? this : new e(this.value, true);
    }

    public int hashCode() {
        return this.value + (this.leap ? 12 : 0);
    }

    public String toString() {
        String strValueOf = String.valueOf(this.value);
        return this.leap ? q2.a("*", strValueOf) : strValueOf;
    }
}