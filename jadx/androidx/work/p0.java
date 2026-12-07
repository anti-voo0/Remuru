package androidx.work;

import android.annotation.SuppressLint;
import androidx.work.c1;
import java.time.Duration;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;

/* JADX INFO: compiled from: PeriodicWorkRequest.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00062\u00020\u0001:\u0002\u0007\bB\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\t"}, d2 = {"Landroidx/work/p0;", "Landroidx/work/c1;", "Landroidx/work/p0$a;", "builder", "<init>", "(Landroidx/work/p0$a;)V", "i", "a", "b", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class p0 extends c1 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    public static final b f65953i = new b();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @SuppressLint({"MinMaxConstant"})
    public static final long f65954j = 900000;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @SuppressLint({"MinMaxConstant"})
    public static final long f65955k = 300000;

    /* JADX INFO: compiled from: PeriodicWorkRequest.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0087T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0087T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"Landroidx/work/p0$b;", "", "<init>", "()V", "", "MIN_PERIODIC_FLEX_MILLIS", "J", "MIN_PERIODIC_INTERVAL_MILLIS", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class b {
        private b() {
        }

        public b(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(@qd.l a builder) {
        super(builder.e(), builder.h(), builder.f());
        Intrinsics.p(builder, "builder");
    }

    /* JADX INFO: compiled from: PeriodicWorkRequest.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B+\b\u0016\u0012\u0010\u0010\u0005\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bB)\b\u0016\u0012\u000e\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\f\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\rB!\b\u0017\u0012\u000e\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u000e¢\u0006\u0004\b\n\u0010\u000fB!\b\u0017\u0012\u000e\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\f\u0012\u0006\u0010\u0007\u001a\u00020\u000e¢\u0006\u0004\b\n\u0010\u0010B;\b\u0016\u0012\u0010\u0010\u0005\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u0011\u001a\u00020\u0006\u0012\u0006\u0010\u0012\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u0013B9\b\u0016\u0012\u000e\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\f\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u0011\u001a\u00020\u0006\u0012\u0006\u0010\u0012\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u0014B+\b\u0017\u0012\u0010\u0010\u0005\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b\n\u0010\u0015B)\b\u0017\u0012\u000e\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\f\u0012\u0006\u0010\u0007\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b\n\u0010\u0016J\u0015\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0002H\u0010¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u00008PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001b¨\u0006 "}, d2 = {"Landroidx/work/p0$a;", "Landroidx/work/c1$a;", "Landroidx/work/p0;", "Ljava/lang/Class;", "Landroidx/work/c0;", "workerClass", "", "repeatInterval", "Ljava/util/concurrent/TimeUnit;", "repeatIntervalTimeUnit", "<init>", "(Ljava/lang/Class;JLjava/util/concurrent/TimeUnit;)V", "Lkotlin/reflect/KClass;", "(Lkotlin/reflect/KClass;JLjava/util/concurrent/TimeUnit;)V", "Ljava/time/Duration;", "(Ljava/lang/Class;Ljava/time/Duration;)V", "(Lkotlin/reflect/KClass;Ljava/time/Duration;)V", "flexInterval", "flexIntervalTimeUnit", "(Ljava/lang/Class;JLjava/util/concurrent/TimeUnit;JLjava/util/concurrent/TimeUnit;)V", "(Lkotlin/reflect/KClass;JLjava/util/concurrent/TimeUnit;JLjava/util/concurrent/TimeUnit;)V", "(Ljava/lang/Class;Ljava/time/Duration;Ljava/time/Duration;)V", "(Lkotlin/reflect/KClass;Ljava/time/Duration;Ljava/time/Duration;)V", "nextScheduleTimeOverrideMillis", "E", "(J)Landroidx/work/p0$a;", "C", "()Landroidx/work/p0$a;", "B", "()Landroidx/work/p0;", "D", "thisObject", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nPeriodicWorkRequest.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PeriodicWorkRequest.kt\nandroidx/work/PeriodicWorkRequest$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,420:1\n1#2:421\n*E\n"})
    public static final class a extends c1.a<a, p0> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@qd.l Class<? extends c0> workerClass, long j10, @qd.l TimeUnit repeatIntervalTimeUnit) {
            super(workerClass);
            Intrinsics.p(workerClass, "workerClass");
            Intrinsics.p(repeatIntervalTimeUnit, "repeatIntervalTimeUnit");
            h().Q(repeatIntervalTimeUnit.toMillis(j10));
        }

        @Override // androidx.work.c1.a
        @qd.l
        /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
        public p0 c() {
            if (d() && h().f65626j.j()) {
                throw new IllegalArgumentException("Cannot set backoff criteria on an idle mode job");
            }
            if (h().f65633q) {
                throw new IllegalArgumentException("PeriodicWorkRequests cannot be expedited");
            }
            return new p0(this);
        }

        @qd.l
        public final a C() {
            h().N(Long.MAX_VALUE);
            h().O(1);
            return this;
        }

        @qd.l
        public a D() {
            return this;
        }

        @qd.l
        public final a E(long j10) {
            if (j10 == Long.MAX_VALUE) {
                throw new IllegalArgumentException("Cannot set Long.MAX_VALUE as the schedule override time");
            }
            h().N(j10);
            h().O(1);
            return this;
        }

        @Override // androidx.work.c1.a
        public c1.a g() {
            return this;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@qd.l KClass<? extends c0> workerClass, long j10, @qd.l TimeUnit repeatIntervalTimeUnit) {
            super(JvmClassMappingKt.e(workerClass));
            Intrinsics.p(workerClass, "workerClass");
            Intrinsics.p(repeatIntervalTimeUnit, "repeatIntervalTimeUnit");
            h().Q(repeatIntervalTimeUnit.toMillis(j10));
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        @androidx.annotation.x0(26)
        public a(@qd.l Class<? extends c0> workerClass, @qd.l Duration repeatInterval) {
            super(workerClass);
            Intrinsics.p(workerClass, "workerClass");
            Intrinsics.p(repeatInterval, "repeatInterval");
            h().Q(repeatInterval.toMillis());
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        @androidx.annotation.x0(26)
        public a(@qd.l KClass<? extends c0> workerClass, @qd.l Duration repeatInterval) {
            super(JvmClassMappingKt.e(workerClass));
            Intrinsics.p(workerClass, "workerClass");
            Intrinsics.p(repeatInterval, "repeatInterval");
            h().Q(repeatInterval.toMillis());
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@qd.l Class<? extends c0> workerClass, long j10, @qd.l TimeUnit repeatIntervalTimeUnit, long j11, @qd.l TimeUnit flexIntervalTimeUnit) {
            super(workerClass);
            Intrinsics.p(workerClass, "workerClass");
            Intrinsics.p(repeatIntervalTimeUnit, "repeatIntervalTimeUnit");
            Intrinsics.p(flexIntervalTimeUnit, "flexIntervalTimeUnit");
            h().R(repeatIntervalTimeUnit.toMillis(j10), flexIntervalTimeUnit.toMillis(j11));
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@qd.l KClass<? extends c0> workerClass, long j10, @qd.l TimeUnit repeatIntervalTimeUnit, long j11, @qd.l TimeUnit flexIntervalTimeUnit) {
            super(JvmClassMappingKt.e(workerClass));
            Intrinsics.p(workerClass, "workerClass");
            Intrinsics.p(repeatIntervalTimeUnit, "repeatIntervalTimeUnit");
            Intrinsics.p(flexIntervalTimeUnit, "flexIntervalTimeUnit");
            h().R(repeatIntervalTimeUnit.toMillis(j10), flexIntervalTimeUnit.toMillis(j11));
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        @androidx.annotation.x0(26)
        public a(@qd.l Class<? extends c0> workerClass, @qd.l Duration repeatInterval, @qd.l Duration flexInterval) {
            super(workerClass);
            Intrinsics.p(workerClass, "workerClass");
            Intrinsics.p(repeatInterval, "repeatInterval");
            Intrinsics.p(flexInterval, "flexInterval");
            h().R(repeatInterval.toMillis(), flexInterval.toMillis());
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        @androidx.annotation.x0(26)
        public a(@qd.l KClass<? extends c0> workerClass, @qd.l Duration repeatInterval, @qd.l Duration flexInterval) {
            super(JvmClassMappingKt.e(workerClass));
            Intrinsics.p(workerClass, "workerClass");
            Intrinsics.p(repeatInterval, "repeatInterval");
            Intrinsics.p(flexInterval, "flexInterval");
            h().R(repeatInterval.toMillis(), flexInterval.toMillis());
        }
    }
}