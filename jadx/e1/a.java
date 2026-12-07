package e1;

import androidx.compose.runtime.internal.y0;
import d1.j;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.sequences.Sequence;
import qd.l;

/* JADX INFO: compiled from: CollectionPreviewParameterProvider.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u001e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Le1/a;", "T", "Ld1/j;", "", "collection", "<init>", "(Ljava/util/Collection;)V", "a", "Ljava/util/Collection;", "Lkotlin/sequences/Sequence;", "f0", "()Lkotlin/sequences/Sequence;", "values", "ui-tooling-preview"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
public class a<T> implements j<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f96529b = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final Collection<T> f96530a;

    /* JADX WARN: Multi-variable type inference failed */
    public a(@l Collection<? extends T> collection) {
        this.f96530a = collection;
    }

    @Override // d1.j
    @l
    public Sequence<T> f0() {
        return CollectionsKt.E1(this.f96530a);
    }
}