package androidx.media3.extractor.metadata.scte35;

import androidx.media3.common.util.c1;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.s0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: SpliceInsertCommand.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class d extends androidx.media3.extractor.metadata.scte35.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f55718a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f55719b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f55720c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f55721d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f55722e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f55723f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f55724g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List<b> f55725h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f55726i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f55727j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f55728k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f55729l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f55730m;

    /* JADX INFO: compiled from: SpliceInsertCommand.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f55731a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f55732b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f55733c;

        private b(int i10, long j10, long j11) {
            this.f55731a = i10;
            this.f55732b = j10;
            this.f55733c = j11;
        }
    }

    private d(long j10, boolean z10, boolean z11, boolean z12, boolean z13, long j11, long j12, List<b> list, boolean z14, long j13, int i10, int i11, int i12) {
        this.f55718a = j10;
        this.f55719b = z10;
        this.f55720c = z11;
        this.f55721d = z12;
        this.f55722e = z13;
        this.f55723f = j11;
        this.f55724g = j12;
        this.f55725h = Collections.unmodifiableList(list);
        this.f55726i = z14;
        this.f55727j = j13;
        this.f55728k = i10;
        this.f55729l = i11;
        this.f55730m = i12;
    }

    static d d(s0 s0Var, long j10, c1 c1Var) {
        List list;
        long j11;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        int i10;
        int iU;
        int iU2;
        boolean z14;
        int i11;
        long jE;
        long jW = s0Var.W();
        boolean z15 = (s0Var.U() & 128) != 0;
        List list2 = Collections.EMPTY_LIST;
        long jW2 = -9223372036854775807L;
        if (z15) {
            list = list2;
            j11 = -9223372036854775807L;
            z10 = false;
            z11 = false;
            z12 = false;
            z13 = false;
            i10 = 0;
            iU = 0;
            iU2 = 0;
        } else {
            int iU3 = s0Var.U();
            boolean z16 = (iU3 & 128) != 0;
            boolean z17 = (iU3 & 64) != 0;
            boolean z18 = (iU3 & 32) != 0;
            boolean z19 = (iU3 & 16) != 0;
            long jE2 = (!z17 || z19) ? -9223372036854775807L : g.e(s0Var, j10);
            if (!z17) {
                int iU4 = s0Var.U();
                ArrayList arrayList = new ArrayList(iU4);
                int i12 = 0;
                while (i12 < iU4) {
                    int iU5 = s0Var.U();
                    if (z19) {
                        i11 = iU4;
                        jE = -9223372036854775807L;
                    } else {
                        i11 = iU4;
                        jE = g.e(s0Var, j10);
                    }
                    arrayList.add(new b(iU5, jE, c1Var.b(jE)));
                    i12++;
                    iU4 = i11;
                }
                list2 = arrayList;
            }
            if (z18) {
                long jU = s0Var.U();
                boolean z20 = (128 & jU) != 0;
                jW2 = ((((jU & 1) << 32) | s0Var.W()) * 1000) / 90;
                z14 = z20;
            } else {
                z14 = false;
            }
            int iC0 = s0Var.c0();
            long j12 = jE2;
            j11 = jW2;
            jW2 = j12;
            iU = s0Var.U();
            iU2 = s0Var.U();
            i10 = iC0;
            z13 = z14;
            z10 = z16;
            z11 = z17;
            list = list2;
            z12 = z19;
        }
        return new d(jW, z15, z10, z11, z12, jW2, c1Var.b(jW2), list, z13, j11, i10, iU, iU2);
    }

    @Override // androidx.media3.extractor.metadata.scte35.b
    public String toString() {
        StringBuilder sb2 = new StringBuilder("SCTE-35 SpliceInsertCommand { programSplicePts=");
        sb2.append(this.f55723f);
        sb2.append(", programSplicePlaybackPositionUs= ");
        return android.support.v4.media.session.b.a(sb2, this.f55724g, " }");
    }
}