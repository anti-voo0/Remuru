package kotlin.time;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Instant;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: Instant.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bs\u0018\u00002\u00020\u0001:\u0002\u0006\u0007J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004\u0082\u0001\u0002\b\t¨\u0006\n"}, d2 = {"Lkotlin/time/InstantParseResult;", "", "Lkotlin/time/Instant;", "b", "()Lkotlin/time/Instant;", "a", "Success", "Failure", "Lkotlin/time/InstantParseResult$Failure;", "Lkotlin/time/InstantParseResult$Success;", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
@ExperimentalTime
interface InstantParseResult {

    /* JADX INFO: compiled from: Instant.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lkotlin/time/InstantParseResult$Failure;", "Lkotlin/time/InstantParseResult;", "", "error", "", "input", "<init>", "(Ljava/lang/String;Ljava/lang/CharSequence;)V", "Lkotlin/time/Instant;", "b", "()Lkotlin/time/Instant;", "a", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "Ljava/lang/CharSequence;", "d", "()Ljava/lang/CharSequence;", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Failure implements InstantParseResult {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @l
        private final String f108889a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @l
        private final CharSequence f108890b;

        public Failure(@l String error, @l CharSequence input) {
            Intrinsics.p(error, "error");
            Intrinsics.p(input, "input");
            this.f108889a = error;
            this.f108890b = input;
        }

        @Override // kotlin.time.InstantParseResult
        @m
        public Instant a() {
            return null;
        }

        @Override // kotlin.time.InstantParseResult
        @l
        public Instant b() {
            throw new c(this.f108889a + " when parsing an Instant from \"" + InstantKt.i(this.f108890b, 64) + '\"');
        }

        @l
        public final String c() {
            return this.f108889a;
        }

        @l
        public final CharSequence d() {
            return this.f108890b;
        }
    }

    /* JADX INFO: compiled from: Instant.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lkotlin/time/InstantParseResult$Success;", "Lkotlin/time/InstantParseResult;", "", "epochSeconds", "", "nanosecondsOfSecond", "<init>", "(JI)V", "Lkotlin/time/Instant;", "b", "()Lkotlin/time/Instant;", "a", "J", "c", "()J", "I", "d", "()I", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Success implements InstantParseResult {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f108891a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f108892b;

        public Success(long j10, int i10) {
            this.f108891a = j10;
            this.f108892b = i10;
        }

        @Override // kotlin.time.InstantParseResult
        @m
        public Instant a() {
            long j10 = this.f108891a;
            Instant.Companion companion = Instant.f108866c;
            companion.getClass();
            if (j10 < Instant.b().d()) {
                return null;
            }
            long j11 = this.f108891a;
            companion.getClass();
            if (j11 > Instant.a().d()) {
                return null;
            }
            return companion.c(this.f108891a, this.f108892b);
        }

        @Override // kotlin.time.InstantParseResult
        @l
        public Instant b() {
            long j10 = this.f108891a;
            Instant.Companion companion = Instant.f108866c;
            companion.getClass();
            if (j10 >= Instant.b().d()) {
                long j11 = this.f108891a;
                companion.getClass();
                if (j11 <= Instant.a().d()) {
                    return companion.c(this.f108891a, this.f108892b);
                }
            }
            throw new c(androidx.activity.l.a(new StringBuilder("The parsed date is outside the range representable by Instant (Unix epoch second "), this.f108891a, ')'));
        }

        public final long c() {
            return this.f108891a;
        }

        public final int d() {
            return this.f108892b;
        }
    }

    @m
    Instant a();

    @l
    Instant b();
}