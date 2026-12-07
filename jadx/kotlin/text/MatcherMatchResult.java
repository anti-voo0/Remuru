package kotlin.text;

import java.util.List;
import java.util.regex.Matcher;
import kotlin.Metadata;
import kotlin.collections.AbstractList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.MatchResult;

/* JADX INFO: compiled from: Regex.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\b\u001a\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u001a\u0010\u0012\u001a\u00020\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\n\u0010\u0011R\u001e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u00188BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u001dR\u0014\u0010!\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\"¨\u0006$"}, d2 = {"Lkotlin/text/MatcherMatchResult;", "Lkotlin/text/MatchResult;", "Ljava/util/regex/Matcher;", "matcher", "", "input", "<init>", "(Ljava/util/regex/Matcher;Ljava/lang/CharSequence;)V", "next", "()Lkotlin/text/MatchResult;", "a", "Ljava/util/regex/Matcher;", "b", "Ljava/lang/CharSequence;", "Lkotlin/text/MatchGroupCollection;", "c", "Lkotlin/text/MatchGroupCollection;", "()Lkotlin/text/MatchGroupCollection;", "groups", "", "", "d", "Ljava/util/List;", "groupValues_", "Ljava/util/regex/MatchResult;", "f", "()Ljava/util/regex/MatchResult;", "matchResult", "Lkotlin/ranges/IntRange;", "()Lkotlin/ranges/IntRange;", "range", "getValue", "()Ljava/lang/String;", "value", "()Ljava/util/List;", "groupValues", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
final class MatcherMatchResult implements MatchResult {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Matcher f108755a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final CharSequence f108756b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final MatchGroupCollection f108757c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private List<String> f108758d;

    public MatcherMatchResult(@qd.l Matcher matcher, @qd.l CharSequence input) {
        Intrinsics.p(matcher, "matcher");
        Intrinsics.p(input, "input");
        this.f108755a = matcher;
        this.f108756b = input;
        this.f108757c = new MatcherMatchResult$groups$1(this);
    }

    public static final java.util.regex.MatchResult e(MatcherMatchResult matcherMatchResult) {
        return matcherMatchResult.f108755a;
    }

    private final java.util.regex.MatchResult f() {
        return this.f108755a;
    }

    @Override // kotlin.text.MatchResult
    @qd.l
    public MatchGroupCollection a() {
        return this.f108757c;
    }

    @Override // kotlin.text.MatchResult
    @qd.l
    public MatchResult.Destructured b() {
        return new MatchResult.Destructured(this);
    }

    @Override // kotlin.text.MatchResult
    @qd.l
    public List<String> c() {
        if (this.f108758d == null) {
            this.f108758d = new AbstractList<String>() { // from class: kotlin.text.MatcherMatchResult$groupValues$1
                @Override // kotlin.collections.AbstractList, kotlin.collections.AbstractCollection
                public int c() {
                    return ((Matcher) MatcherMatchResult.e(this.f108759c)).groupCount() + 1;
                }

                @Override // kotlin.collections.AbstractCollection, java.util.Collection, java.util.Set
                public final /* bridge */ boolean contains(Object obj) {
                    if (obj instanceof String) {
                        return super.contains((String) obj);
                    }
                    return false;
                }

                public /* bridge */ boolean i(String str) {
                    return super.contains(str);
                }

                @Override // kotlin.collections.AbstractList, java.util.List
                public final /* bridge */ int indexOf(Object obj) {
                    if (obj instanceof String) {
                        return super.indexOf((String) obj);
                    }
                    return -1;
                }

                @Override // kotlin.collections.AbstractList, java.util.List
                /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
                public String get(int i10) {
                    String strGroup = ((Matcher) MatcherMatchResult.e(this.f108759c)).group(i10);
                    return strGroup == null ? "" : strGroup;
                }

                public /* bridge */ int l(String str) {
                    return super.indexOf(str);
                }

                @Override // kotlin.collections.AbstractList, java.util.List
                public final /* bridge */ int lastIndexOf(Object obj) {
                    if (obj instanceof String) {
                        return super.lastIndexOf((String) obj);
                    }
                    return -1;
                }

                public /* bridge */ int m(String str) {
                    return super.lastIndexOf(str);
                }
            };
        }
        List<String> list = this.f108758d;
        Intrinsics.m(list);
        return list;
    }

    @Override // kotlin.text.MatchResult
    @qd.l
    public IntRange d() {
        return RegexKt.i(this.f108755a);
    }

    @Override // kotlin.text.MatchResult
    @qd.l
    public String getValue() {
        String strGroup = this.f108755a.group();
        Intrinsics.o(strGroup, "group(...)");
        return strGroup;
    }

    @Override // kotlin.text.MatchResult
    @qd.m
    public MatchResult next() {
        int iEnd = this.f108755a.end() + (this.f108755a.end() == this.f108755a.start() ? 1 : 0);
        if (iEnd > this.f108756b.length()) {
            return null;
        }
        Matcher matcher = this.f108755a.pattern().matcher(this.f108756b);
        Intrinsics.o(matcher, "matcher(...)");
        return RegexKt.f(matcher, iEnd, this.f108756b);
    }
}