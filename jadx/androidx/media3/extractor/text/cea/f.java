package androidx.media3.extractor.text.cea;

import androidx.media3.extractor.text.j;
import com.google.common.base.j0;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: CeaSubtitle.java */
/* JADX INFO: loaded from: classes3.dex */
final class f implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<androidx.media3.common.text.a> f56628a;

    public f(List<androidx.media3.common.text.a> list) {
        this.f56628a = list;
    }

    @Override // androidx.media3.extractor.text.j
    public long a(int i10) {
        j0.d(i10 == 0);
        return 0L;
    }

    @Override // androidx.media3.extractor.text.j
    public int b() {
        return 1;
    }

    @Override // androidx.media3.extractor.text.j
    public int c(long j10) {
        return j10 < 0 ? 0 : -1;
    }

    @Override // androidx.media3.extractor.text.j
    public List<androidx.media3.common.text.a> d(long j10) {
        return j10 >= 0 ? this.f56628a : Collections.EMPTY_LIST;
    }
}