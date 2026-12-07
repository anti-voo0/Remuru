package androidx.media3.exoplayer.source;

import com.google.common.collect.k6;
import java.util.List;

/* JADX INFO: compiled from: DefaultCompositeSequenceableLoaderFactory.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public final class m implements h {
    @Override // androidx.media3.exoplayer.source.h
    public r1 a() {
        return new g(k6.I(), k6.I());
    }

    @Override // androidx.media3.exoplayer.source.h
    @Deprecated
    public r1 b(r1... r1VarArr) {
        return new g(r1VarArr);
    }

    @Override // androidx.media3.exoplayer.source.h
    public r1 c(List<? extends r1> list, List<List<Integer>> list2) {
        return new g(list, list2);
    }
}