package androidx.media3.exoplayer.text;

import com.google.common.base.j0;
import com.google.common.collect.k6;
import com.google.common.collect.n7;
import java.util.ArrayList;

/* JADX INFO: compiled from: ReplacingCuesResolver.java */
/* JADX INFO: loaded from: classes3.dex */
final class f implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList<androidx.media3.extractor.text.d> f53871a = new ArrayList<>();

    private int f(long j10) {
        for (int i10 = 0; i10 < this.f53871a.size(); i10++) {
            if (j10 < this.f53871a.get(i10).f56630b) {
                return i10;
            }
        }
        return this.f53871a.size();
    }

    @Override // androidx.media3.exoplayer.text.a
    public k6<androidx.media3.common.text.a> a(long j10) {
        int iF = f(j10);
        if (iF == 0) {
            return k6.I();
        }
        androidx.media3.extractor.text.d dVar = this.f53871a.get(iF - 1);
        long j11 = dVar.f56632d;
        return (j11 == -9223372036854775807L || j10 < j11) ? dVar.f56629a : k6.I();
    }

    @Override // androidx.media3.exoplayer.text.a
    public long b(long j10) {
        if (this.f53871a.isEmpty()) {
            return Long.MIN_VALUE;
        }
        if (j10 < this.f53871a.get(0).f56630b) {
            return this.f53871a.get(0).f56630b;
        }
        for (int i10 = 1; i10 < this.f53871a.size(); i10++) {
            androidx.media3.extractor.text.d dVar = this.f53871a.get(i10);
            if (j10 < dVar.f56630b) {
                long j11 = this.f53871a.get(i10 - 1).f56632d;
                return (j11 == -9223372036854775807L || j11 <= j10 || j11 >= dVar.f56630b) ? dVar.f56630b : j11;
            }
        }
        long j12 = ((androidx.media3.extractor.text.d) n7.w(this.f53871a)).f56632d;
        if (j12 == -9223372036854775807L || j10 >= j12) {
            return Long.MIN_VALUE;
        }
        return j12;
    }

    @Override // androidx.media3.exoplayer.text.a
    public void c(long j10) {
        int iF = f(j10);
        if (iF == 0) {
            return;
        }
        long j11 = this.f53871a.get(iF - 1).f56632d;
        if (j11 == -9223372036854775807L || j11 >= j10) {
            iF--;
        }
        this.f53871a.subList(0, iF).clear();
    }

    @Override // androidx.media3.exoplayer.text.a
    public void clear() {
        this.f53871a.clear();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0025  */
    @Override // androidx.media3.exoplayer.text.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean d(androidx.media3.extractor.text.d dVar, long j10) {
        boolean z10;
        j0.d(dVar.f56630b != -9223372036854775807L);
        if (dVar.f56630b <= j10) {
            long j11 = dVar.f56632d;
            z10 = j11 == -9223372036854775807L || j10 < j11;
        }
        for (int size = this.f53871a.size() - 1; size >= 0; size--) {
            if (dVar.f56630b >= this.f53871a.get(size).f56630b) {
                this.f53871a.add(size + 1, dVar);
                return z10;
            }
            if (this.f53871a.get(size).f56630b <= j10) {
                z10 = false;
            }
        }
        this.f53871a.add(0, dVar);
        return z10;
    }

    @Override // androidx.media3.exoplayer.text.a
    public long e(long j10) {
        if (this.f53871a.isEmpty() || j10 < this.f53871a.get(0).f56630b) {
            return -9223372036854775807L;
        }
        for (int i10 = 1; i10 < this.f53871a.size(); i10++) {
            long j11 = this.f53871a.get(i10).f56630b;
            if (j10 == j11) {
                return j11;
            }
            if (j10 < j11) {
                androidx.media3.extractor.text.d dVar = this.f53871a.get(i10 - 1);
                long j12 = dVar.f56632d;
                return (j12 == -9223372036854775807L || j12 > j10) ? dVar.f56630b : j12;
            }
        }
        androidx.media3.extractor.text.d dVar2 = (androidx.media3.extractor.text.d) n7.w(this.f53871a);
        long j13 = dVar2.f56632d;
        return (j13 == -9223372036854775807L || j10 < j13) ? dVar2.f56630b : j13;
    }
}