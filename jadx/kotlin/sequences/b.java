package kotlin.sequences;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.EmptyIterator;

/* JADX INFO: compiled from: Sequences.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010(\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\bÂ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006H\u0096\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lkotlin/sequences/b;", "Lkotlin/sequences/Sequence;", "", "Lkotlin/sequences/DropTakeSequence;", "<init>", "()V", "", "iterator", "()Ljava/util/Iterator;", "", "n", "c", "(I)Lkotlin/sequences/b;", "d", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
final class b implements Sequence, DropTakeSequence {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final b f108664a = new b();

    private b() {
    }

    @Override // kotlin.sequences.DropTakeSequence
    public Sequence a(int i10) {
        return f108664a;
    }

    @Override // kotlin.sequences.DropTakeSequence
    public Sequence b(int i10) {
        return f108664a;
    }

    @qd.l
    public b c(int i10) {
        return f108664a;
    }

    @qd.l
    public b d(int i10) {
        return f108664a;
    }

    @Override // kotlin.sequences.Sequence
    @qd.l
    public Iterator iterator() {
        return EmptyIterator.f107854a;
    }
}