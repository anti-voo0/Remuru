package kotlin.sequences;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.sequences.FilteringSequence;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: compiled from: _Sequences.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010(\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u000f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0096\u0002¨\u0006\u0004"}, d2 = {"kotlin/sequences/SequencesKt___SequencesKt$minus$1", "Lkotlin/sequences/Sequence;", "iterator", "", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SequencesKt___SequencesKt$minus$1<T> implements Sequence<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Sequence<T> f108625a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ T f108626b;

    /* JADX WARN: Multi-variable type inference failed */
    SequencesKt___SequencesKt$minus$1(Sequence<? extends T> sequence, T t10) {
        this.f108625a = sequence;
        this.f108626b = t10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean d(Ref.BooleanRef booleanRef, Object obj, Object obj2) {
        if (booleanRef.f108329a || !Intrinsics.g(obj2, obj)) {
            return true;
        }
        booleanRef.f108329a = true;
        return false;
    }

    @Override // kotlin.sequences.Sequence
    public Iterator<T> iterator() {
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        Sequence<T> sequence = this.f108625a;
        final T t10 = this.f108626b;
        return new FilteringSequence.AnonymousClass1();
    }
}