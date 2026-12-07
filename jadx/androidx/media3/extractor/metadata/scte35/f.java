package androidx.media3.extractor.metadata.scte35;

import androidx.media3.common.util.h1;
import androidx.media3.common.util.s0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: SpliceScheduleCommand.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class f extends androidx.media3.extractor.metadata.scte35.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<c> f55734a;

    /* JADX INFO: compiled from: SpliceScheduleCommand.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f55735a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f55736b;

        private b(int i10, long j10) {
            this.f55735a = i10;
            this.f55736b = j10;
        }
    }

    /* JADX INFO: compiled from: SpliceScheduleCommand.java */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f55737a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f55738b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f55739c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f55740d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final long f55741e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final List<b> f55742f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f55743g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final long f55744h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f55745i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final int f55746j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final int f55747k;

        private c(long j10, boolean z10, boolean z11, boolean z12, List<b> list, long j11, boolean z13, long j12, int i10, int i11, int i12) {
            this.f55737a = j10;
            this.f55738b = z10;
            this.f55739c = z11;
            this.f55740d = z12;
            this.f55742f = Collections.unmodifiableList(list);
            this.f55741e = j11;
            this.f55743g = z13;
            this.f55744h = j12;
            this.f55745i = i10;
            this.f55746j = i11;
            this.f55747k = i12;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static c b(s0 s0Var) {
            boolean z10;
            ArrayList arrayList;
            boolean z11;
            boolean z12;
            long j10;
            boolean z13;
            long j11;
            int i10;
            int i11;
            int iU;
            boolean z14;
            long jW;
            long jW2 = s0Var.W();
            boolean z15 = true;
            if ((s0Var.U() & 128) != 0) {
                z10 = true;
            } else {
                z10 = true;
                z15 = false;
            }
            ArrayList arrayList2 = new ArrayList();
            if (z15) {
                arrayList = arrayList2;
                z11 = false;
                z12 = false;
                j10 = -9223372036854775807L;
                z13 = false;
                j11 = -9223372036854775807L;
                i10 = 0;
                i11 = 0;
                iU = 0;
            } else {
                int iU2 = s0Var.U();
                boolean z16 = (iU2 & 128) != 0 ? z10 : false;
                boolean z17 = (iU2 & 64) != 0 ? z10 : false;
                boolean z18 = (iU2 & 32) != 0 ? z10 : false;
                long jW3 = z17 ? s0Var.W() : -9223372036854775807L;
                if (!z17) {
                    int iU3 = s0Var.U();
                    ArrayList arrayList3 = new ArrayList(iU3);
                    int i12 = 0;
                    while (i12 < iU3) {
                        arrayList3.add(new b(s0Var.U(), s0Var.W()));
                        i12++;
                        iU3 = iU3;
                    }
                    arrayList2 = arrayList3;
                }
                if (z18) {
                    long jU = s0Var.U();
                    boolean z19 = (128 & jU) != 0;
                    jW = ((((jU & 1) << 32) | s0Var.W()) * 1000) / 90;
                    z14 = z19;
                } else {
                    z14 = false;
                    jW = -9223372036854775807L;
                }
                int iC0 = s0Var.c0();
                int iU4 = s0Var.U();
                boolean z20 = z16;
                z13 = z14;
                z11 = z20;
                iU = s0Var.U();
                long j12 = jW3;
                i10 = iC0;
                i11 = iU4;
                long j13 = jW;
                arrayList = arrayList2;
                z12 = z17;
                j10 = j12;
                j11 = j13;
            }
            return new c(jW2, z15, z11, z12, arrayList, j10, z13, j11, i10, i11, iU);
        }
    }

    private f(List<c> list) {
        this.f55734a = Collections.unmodifiableList(list);
    }

    static f d(s0 s0Var) {
        int iU = s0Var.U();
        ArrayList arrayList = new ArrayList(iU);
        for (int i10 = 0; i10 < iU; i10++) {
            arrayList.add(c.b(s0Var));
        }
        return new f(arrayList);
    }
}