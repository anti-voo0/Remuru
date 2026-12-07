package kotlin.text;

import java.util.Iterator;
import java.util.regex.Matcher;
import kotlin.Metadata;
import kotlin.collections.AbstractCollection;
import kotlin.collections.CollectionsKt;
import kotlin.internal.PlatformImplementationsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.sequences.SequencesKt;
import kotlin.sequences.TransformingSequence;

/* JADX INFO: compiled from: Regex.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010(\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0007H\u0096\u0002¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u000b\u001a\u00020\nH\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\f\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u000f\u001a\u00020\u000eH\u0096\u0002¢\u0006\u0004\b\f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"kotlin/text/MatcherMatchResult$groups$1", "Lkotlin/text/MatchNamedGroupCollection;", "Lkotlin/collections/AbstractCollection;", "Lkotlin/text/MatchGroup;", "", "isEmpty", "()Z", "", "iterator", "()Ljava/util/Iterator;", "", "index", "get", "(I)Lkotlin/text/MatchGroup;", "", "name", "(Ljava/lang/String;)Lkotlin/text/MatchGroup;", "c", "()I", "size", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MatcherMatchResult$groups$1 extends AbstractCollection<MatchGroup> implements MatchNamedGroupCollection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ MatcherMatchResult f108760a;

    MatcherMatchResult$groups$1(MatcherMatchResult matcherMatchResult) {
        this.f108760a = matcherMatchResult;
    }

    public static MatchGroup i(MatcherMatchResult$groups$1 matcherMatchResult$groups$1, int i10) {
        return matcherMatchResult$groups$1.get(i10);
    }

    private static final MatchGroup l(MatcherMatchResult$groups$1 matcherMatchResult$groups$1, int i10) {
        return matcherMatchResult$groups$1.get(i10);
    }

    @Override // kotlin.collections.AbstractCollection
    public int c() {
        return ((Matcher) MatcherMatchResult.e(this.f108760a)).groupCount() + 1;
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection, java.util.Set
    public final /* bridge */ boolean contains(Object obj) {
        if (obj == null ? true : obj instanceof MatchGroup) {
            return super.contains((MatchGroup) obj);
        }
        return false;
    }

    @Override // kotlin.text.MatchGroupCollection
    public MatchGroup get(int i10) {
        IntRange intRangeJ = RegexKt.j(MatcherMatchResult.e(this.f108760a), i10);
        if (intRangeJ.B().intValue() < 0) {
            return null;
        }
        String strGroup = ((Matcher) MatcherMatchResult.e(this.f108760a)).group(i10);
        Intrinsics.o(strGroup, "group(...)");
        return new MatchGroup(strGroup, intRangeJ);
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        return false;
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<MatchGroup> iterator() {
        return ((TransformingSequence) SequencesKt.N1(CollectionsKt.E1(CollectionsKt.K(this)), new Function1() { // from class: kotlin.text.f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.f108825a.get(((Integer) obj).intValue());
            }
        })).iterator();
    }

    public /* bridge */ boolean j(MatchGroup matchGroup) {
        return super.contains(matchGroup);
    }

    @Override // kotlin.text.MatchNamedGroupCollection
    public MatchGroup get(String name) {
        Intrinsics.p(name, "name");
        return PlatformImplementationsKt.f108073a.c(MatcherMatchResult.e(this.f108760a), name);
    }
}