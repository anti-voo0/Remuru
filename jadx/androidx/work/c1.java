package androidx.work;

import android.annotation.SuppressLint;
import androidx.annotation.c1;
import androidx.annotation.m1;
import androidx.work.z0;
import java.time.Duration;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: WorkRequest.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0010\b&\u0018\u0000 \u00102\u00020\u0001:\u0002\u000b\u000eB'\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0007¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0011\u0010\u0016\u001a\u00020\u00078G¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0015¨\u0006\u0017"}, d2 = {"Landroidx/work/c1;", "", "Ljava/util/UUID;", "id", "Landroidx/work/impl/model/x;", "workSpec", "", "", "tags", "<init>", "(Ljava/util/UUID;Landroidx/work/impl/model/x;Ljava/util/Set;)V", "a", "Ljava/util/UUID;", "()Ljava/util/UUID;", "b", "Landroidx/work/impl/model/x;", "d", "()Landroidx/work/impl/model/x;", "c", "Ljava/util/Set;", "()Ljava/util/Set;", "()Ljava/lang/String;", "stringId", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class c1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    public static final b f64953d = new b();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final long f64954e = 30000;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @SuppressLint({"MinMaxConstant"})
    public static final long f64955f = 18000000;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @SuppressLint({"MinMaxConstant"})
    public static final long f64956g = 10000;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f64957h = 127;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final UUID f64958a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.work.impl.model.x f64959b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final Set<String> f64960c;

    /* JADX INFO: compiled from: WorkRequest.kt */
    @Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010#\n\u0002\b\b\b&\u0018\u0000*\u0012\b\u0000\u0010\u0001*\f\u0012\u0004\u0012\u00028\u0000\u0012\u0002\b\u00030\u0000*\b\b\u0001\u0010\u0003*\u00020\u00022\u00020\u0004B\u0019\b\u0000\u0012\u000e\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ%\u0010\u0014\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0018\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001c\u001a\u00028\u00002\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010 \u001a\u00028\u00002\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\u0015\u0010$\u001a\u00028\u00002\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b$\u0010%J\u0015\u0010'\u001a\u00028\u00002\u0006\u0010&\u001a\u00020\"¢\u0006\u0004\b'\u0010%J\u001d\u0010(\u001a\u00028\u00002\u0006\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00028\u00002\u0006\u0010\u0017\u001a\u00020\u0016H\u0007¢\u0006\u0004\b*\u0010+J\u001f\u0010,\u001a\u00028\u00002\u0006\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b,\u0010)J\u0017\u0010-\u001a\u00028\u00002\u0006\u0010\u0017\u001a\u00020\u0016H\u0017¢\u0006\u0004\b-\u0010+J\u0017\u00100\u001a\u00028\u00002\u0006\u0010/\u001a\u00020.H\u0017¢\u0006\u0004\b0\u00101J\r\u00102\u001a\u00028\u0001¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00028\u0001H ¢\u0006\u0004\b4\u00103J\u0017\u00107\u001a\u00028\u00002\u0006\u00106\u001a\u000205H\u0007¢\u0006\u0004\b7\u00108J\u0017\u0010;\u001a\u00028\u00002\u0006\u0010:\u001a\u000209H\u0007¢\u0006\u0004\b;\u0010<J\u001f\u0010>\u001a\u00028\u00002\u0006\u0010=\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b>\u0010)J\u001f\u0010@\u001a\u00028\u00002\u0006\u0010?\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b@\u0010)R\"\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b$\u0010A\u001a\u0004\bB\u0010CR\"\u0010J\u001a\u00020D8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b2\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR\"\u0010\u000b\u001a\u00020\n8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b4\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\"\u0010V\u001a\u00020P8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bF\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR \u0010[\u001a\b\u0012\u0004\u0012\u00020\"0W8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bL\u0010X\u001a\u0004\bY\u0010ZR\u0014\u0010^\u001a\u00028\u00008 X \u0004¢\u0006\u0006\u001a\u0004\b\\\u0010]¨\u0006_"}, d2 = {"Landroidx/work/c1$a;", "B", "Landroidx/work/c1;", "W", "", "Ljava/lang/Class;", "Landroidx/work/c0;", "workerClass", "<init>", "(Ljava/lang/Class;)V", "Ljava/util/UUID;", "id", "q", "(Ljava/util/UUID;)Landroidx/work/c1$a;", "Landroidx/work/a;", "backoffPolicy", "", "backoffDelay", "Ljava/util/concurrent/TimeUnit;", "timeUnit", "l", "(Landroidx/work/a;JLjava/util/concurrent/TimeUnit;)Landroidx/work/c1$a;", "Ljava/time/Duration;", "duration", "m", "(Landroidx/work/a;Ljava/time/Duration;)Landroidx/work/c1$a;", "Landroidx/work/e;", "constraints", "o", "(Landroidx/work/e;)Landroidx/work/c1$a;", "Landroidx/work/g;", "inputData", "w", "(Landroidx/work/g;)Landroidx/work/c1$a;", "", "tag", "a", "(Ljava/lang/String;)Landroidx/work/c1$a;", "traceTag", "z", "j", "(JLjava/util/concurrent/TimeUnit;)Landroidx/work/c1$a;", "k", "(Ljava/time/Duration;)Landroidx/work/c1$a;", "s", "t", "Landroidx/work/o0;", "policy", "p", "(Landroidx/work/o0;)Landroidx/work/c1$a;", "b", "()Landroidx/work/c1;", "c", "Landroidx/work/z0$c;", "state", "v", "(Landroidx/work/z0$c;)Landroidx/work/c1$a;", "", "runAttemptCount", "u", "(I)Landroidx/work/c1$a;", "lastEnqueueTime", "x", "scheduleRequestedAt", "y", "Ljava/lang/Class;", "i", "()Ljava/lang/Class;", "", "Z", "d", "()Z", "n", "(Z)V", "backoffCriteriaSet", "Ljava/util/UUID;", "e", "()Ljava/util/UUID;", "r", "(Ljava/util/UUID;)V", "Landroidx/work/impl/model/x;", "Landroidx/work/impl/model/x;", "h", "()Landroidx/work/impl/model/x;", "A", "(Landroidx/work/impl/model/x;)V", "workSpec", "", "Ljava/util/Set;", "f", "()Ljava/util/Set;", "tags", "g", "()Landroidx/work/c1$a;", "thisObject", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nWorkRequest.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WorkRequest.kt\nandroidx/work/WorkRequest$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,387:1\n1#2:388\n*E\n"})
    public static abstract class a<B extends a<B, ?>, W extends c1> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final Class<? extends c0> f64961a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f64962b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        private UUID f64963c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        private androidx.work.impl.model.x f64964d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        private final Set<String> f64965e;

        public a(@qd.l Class<? extends c0> workerClass) {
            Intrinsics.p(workerClass, "workerClass");
            this.f64961a = workerClass;
            UUID uuidRandomUUID = UUID.randomUUID();
            Intrinsics.o(uuidRandomUUID, "randomUUID()");
            this.f64963c = uuidRandomUUID;
            String string = this.f64963c.toString();
            Intrinsics.o(string, "id.toString()");
            this.f64964d = new androidx.work.impl.model.x(string, workerClass.getName());
            this.f64965e = SetsKt.q(workerClass.getName());
        }

        public final void A(@qd.l androidx.work.impl.model.x xVar) {
            Intrinsics.p(xVar, "<set-?>");
            this.f64964d = xVar;
        }

        @qd.l
        public final B a(@qd.l String tag) {
            Intrinsics.p(tag, "tag");
            this.f64965e.add(tag);
            return (B) g();
        }

        @qd.l
        public final W b() {
            W w10 = (W) c();
            e eVar = this.f64964d.f65626j;
            boolean z10 = eVar.g() || eVar.h() || eVar.i() || eVar.j();
            androidx.work.impl.model.x xVar = this.f64964d;
            if (xVar.f65633q) {
                if (z10) {
                    throw new IllegalArgumentException("Expedited jobs only support network and storage constraints");
                }
                if (xVar.f65623g > 0) {
                    throw new IllegalArgumentException("Expedited jobs cannot be delayed");
                }
            }
            if (xVar.I() == null) {
                androidx.work.impl.model.x xVar2 = this.f64964d;
                xVar2.S(c1.f64953d.b(xVar2.f65619c));
            }
            UUID uuidRandomUUID = UUID.randomUUID();
            Intrinsics.o(uuidRandomUUID, "randomUUID()");
            q(uuidRandomUUID);
            return w10;
        }

        @qd.l
        public abstract W c();

        public final boolean d() {
            return this.f64962b;
        }

        @qd.l
        public final UUID e() {
            return this.f64963c;
        }

        @qd.l
        public final Set<String> f() {
            return this.f64965e;
        }

        @qd.l
        public abstract B g();

        @qd.l
        public final androidx.work.impl.model.x h() {
            return this.f64964d;
        }

        @qd.l
        public final Class<? extends c0> i() {
            return this.f64961a;
        }

        @qd.l
        public final B j(long j10, @qd.l TimeUnit timeUnit) {
            Intrinsics.p(timeUnit, "timeUnit");
            this.f64964d.f65631o = timeUnit.toMillis(j10);
            return (B) g();
        }

        @qd.l
        @androidx.annotation.x0(26)
        public final B k(@qd.l Duration duration) {
            Intrinsics.p(duration, "duration");
            this.f64964d.f65631o = duration.toMillis();
            return (B) g();
        }

        @qd.l
        public final B l(@qd.l androidx.work.a backoffPolicy, long j10, @qd.l TimeUnit timeUnit) {
            Intrinsics.p(backoffPolicy, "backoffPolicy");
            Intrinsics.p(timeUnit, "timeUnit");
            this.f64962b = true;
            androidx.work.impl.model.x xVar = this.f64964d;
            xVar.f65628l = backoffPolicy;
            xVar.M(timeUnit.toMillis(j10));
            return (B) g();
        }

        @qd.l
        @androidx.annotation.x0(26)
        public final B m(@qd.l androidx.work.a backoffPolicy, @qd.l Duration duration) {
            Intrinsics.p(backoffPolicy, "backoffPolicy");
            Intrinsics.p(duration, "duration");
            this.f64962b = true;
            androidx.work.impl.model.x xVar = this.f64964d;
            xVar.f65628l = backoffPolicy;
            xVar.M(duration.toMillis());
            return (B) g();
        }

        public final void n(boolean z10) {
            this.f64962b = z10;
        }

        @qd.l
        public final B o(@qd.l e constraints) {
            Intrinsics.p(constraints, "constraints");
            this.f64964d.f65626j = constraints;
            return (B) g();
        }

        @qd.l
        @SuppressLint({"MissingGetterMatchingBuilder"})
        public B p(@qd.l o0 policy) {
            Intrinsics.p(policy, "policy");
            androidx.work.impl.model.x xVar = this.f64964d;
            xVar.f65633q = true;
            xVar.f65634r = policy;
            return (B) g();
        }

        @qd.l
        public final B q(@qd.l UUID id2) {
            Intrinsics.p(id2, "id");
            this.f64963c = id2;
            String string = id2.toString();
            Intrinsics.o(string, "id.toString()");
            this.f64964d = new androidx.work.impl.model.x(string, this.f64964d);
            return (B) g();
        }

        public final void r(@qd.l UUID uuid) {
            Intrinsics.p(uuid, "<set-?>");
            this.f64963c = uuid;
        }

        @qd.l
        public B s(long j10, @qd.l TimeUnit timeUnit) {
            Intrinsics.p(timeUnit, "timeUnit");
            this.f64964d.f65623g = timeUnit.toMillis(j10);
            if (Long.MAX_VALUE - System.currentTimeMillis() > this.f64964d.f65623g) {
                return (B) g();
            }
            throw new IllegalArgumentException("The given initial delay is too large and will cause an overflow!");
        }

        @qd.l
        @androidx.annotation.x0(26)
        public B t(@qd.l Duration duration) {
            Intrinsics.p(duration, "duration");
            this.f64964d.f65623g = duration.toMillis();
            if (Long.MAX_VALUE - System.currentTimeMillis() > this.f64964d.f65623g) {
                return (B) g();
            }
            throw new IllegalArgumentException("The given initial delay is too large and will cause an overflow!");
        }

        @qd.l
        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @m1
        public final B u(int i10) {
            this.f64964d.f65627k = i10;
            return (B) g();
        }

        @qd.l
        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @m1
        public final B v(@qd.l z0.c state) {
            Intrinsics.p(state, "state");
            this.f64964d.f65618b = state;
            return (B) g();
        }

        @qd.l
        public final B w(@qd.l g inputData) {
            Intrinsics.p(inputData, "inputData");
            this.f64964d.f65621e = inputData;
            return (B) g();
        }

        @qd.l
        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @m1
        public final B x(long j10, @qd.l TimeUnit timeUnit) {
            Intrinsics.p(timeUnit, "timeUnit");
            this.f64964d.f65630n = timeUnit.toMillis(j10);
            return (B) g();
        }

        @qd.l
        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @m1
        public final B y(long j10, @qd.l TimeUnit timeUnit) {
            Intrinsics.p(timeUnit, "timeUnit");
            this.f64964d.f65632p = timeUnit.toMillis(j10);
            return (B) g();
        }

        @qd.l
        public final B z(@qd.l String traceTag) {
            Intrinsics.p(traceTag, "traceTag");
            this.f64964d.S(traceTag);
            return (B) g();
        }
    }

    /* JADX INFO: compiled from: WorkRequest.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\t\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\b8\u0006X\u0087T¢\u0006\u0006\n\u0004\b\u000b\u0010\nR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\b8\u0006X\u0087T¢\u0006\u0006\n\u0004\b\u000f\u0010\n¨\u0006\u0010"}, d2 = {"Landroidx/work/c1$b;", "", "<init>", "()V", "", "workerClassName", "b", "(Ljava/lang/String;)Ljava/lang/String;", "", "DEFAULT_BACKOFF_DELAY_MILLIS", "J", "MAX_BACKOFF_MILLIS", "", "MAX_TRACE_SPAN_LENGTH", "I", "MIN_BACKOFF_MILLIS", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class b {
        private b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String b(String str) {
            List listO5 = StringsKt.o5(str, new String[]{"."}, false, 0, 6, null);
            String str2 = listO5.size() == 1 ? (String) listO5.get(0) : (String) CollectionsKt.u3(listO5);
            return str2.length() <= 127 ? str2 : StringsKt.A9(str2, 127);
        }

        public b(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public c1(@qd.l UUID id2, @qd.l androidx.work.impl.model.x workSpec, @qd.l Set<String> tags) {
        Intrinsics.p(id2, "id");
        Intrinsics.p(workSpec, "workSpec");
        Intrinsics.p(tags, "tags");
        this.f64958a = id2;
        this.f64959b = workSpec;
        this.f64960c = tags;
    }

    @qd.l
    public UUID a() {
        return this.f64958a;
    }

    @qd.l
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public final String b() {
        String string = a().toString();
        Intrinsics.o(string, "id.toString()");
        return string;
    }

    @qd.l
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public final Set<String> c() {
        return this.f64960c;
    }

    @qd.l
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public final androidx.work.impl.model.x d() {
        return this.f64959b;
    }
}