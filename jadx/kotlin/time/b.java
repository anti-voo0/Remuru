package kotlin.time;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.TimeMark;
import qd.l;

/* JADX INFO: compiled from: TimeSource.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\n\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\u0003H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0002\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\u0007\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\b¨\u0006\u0012"}, d2 = {"Lkotlin/time/b;", "Lkotlin/time/TimeMark;", "mark", "Lkotlin/time/Duration;", "adjustment", "<init>", "(Lkotlin/time/TimeMark;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "a", "()J", "duration", "a0", "(J)Lkotlin/time/TimeMark;", "Lkotlin/time/TimeMark;", "e", "()Lkotlin/time/TimeMark;", "b", "J", "d", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
final class b implements TimeMark {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final TimeMark f108915a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f108916b;

    public /* synthetic */ b(TimeMark timeMark, long j10, DefaultConstructorMarker defaultConstructorMarker) {
        this(timeMark, j10);
    }

    @Override // kotlin.time.TimeMark
    public long a() {
        return Duration.O(this.f108915a.a(), this.f108916b);
    }

    @Override // kotlin.time.TimeMark
    @l
    public TimeMark a0(long j10) {
        return new b(this.f108915a, Duration.P(this.f108916b, j10));
    }

    @Override // kotlin.time.TimeMark
    public boolean b() {
        return Duration.M(a());
    }

    @Override // kotlin.time.TimeMark
    public boolean c() {
        return !Duration.M(a());
    }

    public final long d() {
        return this.f108916b;
    }

    @l
    public final TimeMark e() {
        return this.f108915a;
    }

    @Override // kotlin.time.TimeMark
    @l
    public /* bridge */ TimeMark e0(long j10) {
        return TimeMark.DefaultImpls.c(this, j10);
    }

    private b(TimeMark mark, long j10) {
        Intrinsics.p(mark, "mark");
        this.f108915a = mark;
        this.f108916b = j10;
    }
}