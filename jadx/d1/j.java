package d1;

import kotlin.Metadata;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;

/* JADX INFO: compiled from: PreviewParameter.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Ld1/j;", "T", "", "", "index", "", "b", "(I)Ljava/lang/String;", "Lkotlin/sequences/Sequence;", "f0", "()Lkotlin/sequences/Sequence;", "values", "getCount", "()I", "count", "ui-tooling-preview"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface j<T> {

    /* JADX INFO: compiled from: PreviewParameter.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        @Deprecated
        public static <T> int a(@qd.l j<T> jVar) {
            return j.super.getCount();
        }

        @qd.m
        @Deprecated
        public static <T> String b(@qd.l j<T> jVar, int i10) {
            jVar.getClass();
            return null;
        }
    }

    static /* synthetic */ String c(j jVar, int i10) {
        jVar.getClass();
        return null;
    }

    @qd.m
    default String b(int i10) {
        return null;
    }

    @qd.l
    Sequence<T> f0();

    default int getCount() {
        return SequencesKt.E0(f0());
    }
}