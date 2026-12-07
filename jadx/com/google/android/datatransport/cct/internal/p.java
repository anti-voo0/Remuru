package com.google.android.datatransport.cct.internal;

import android.util.SparseArray;
import androidx.annotation.o0;
import androidx.annotation.q0;
import com.google.android.datatransport.cct.internal.f;
import r5.c;

/* JADX INFO: compiled from: ComplianceData.java */
/* JADX INFO: loaded from: classes3.dex */
@r5.c
public abstract class p {

    /* JADX INFO: compiled from: ComplianceData.java */
    @c.a
    public static abstract class a {
        @o0
        public abstract p a();

        @o0
        public abstract a b(@q0 s sVar);

        @o0
        public abstract a c(@q0 b bVar);
    }

    /* JADX INFO: compiled from: ComplianceData.java */
    public enum b {
        NOT_SET(0),
        EVENT_OVERRIDE(5);

        private static final SparseArray<b> valueMap;
        private final int value;

        static {
            b bVar = NOT_SET;
            b bVar2 = EVENT_OVERRIDE;
            SparseArray<b> sparseArray = new SparseArray<>();
            valueMap = sparseArray;
            sparseArray.put(0, bVar);
            sparseArray.put(5, bVar2);
        }

        b(int i10) {
            this.value = i10;
        }

        @q0
        public static b a(int i10) {
            return valueMap.get(i10);
        }

        public int b() {
            return this.value;
        }
    }

    @o0
    public static a a() {
        return new f.b();
    }

    @q0
    public abstract s b();

    @q0
    public abstract b c();
}