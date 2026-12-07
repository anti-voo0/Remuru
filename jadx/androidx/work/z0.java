package androidx.work;

import androidx.compose.foundation.h4;
import java.util.Set;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkInfo.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b#\u0018\u0000 <2\u00020\u0001:\u0003!%#B\u0083\u0001\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0016\u001a\u00020\f¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b#\u0010)\u001a\u0004\b*\u0010+R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0017\u0010\u000b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b0\u0010-\u001a\u0004\b1\u0010/R\u0017\u0010\r\u001a\u00020\f8\u0007¢\u0006\f\n\u0004\b.\u00102\u001a\u0004\b3\u0010\u001eR\u0017\u0010\u000e\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b4\u00102\u001a\u0004\b%\u0010\u001eR\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b1\u00105\u001a\u0004\b!\u00106R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b3\u00107\u001a\u0004\b,\u00108R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b'\u00109\u001a\u0004\b4\u0010:R\u0017\u0010\u0015\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b;\u00107\u001a\u0004\b0\u00108R\u0017\u0010\u0016\u001a\u00020\f8\u0007¢\u0006\f\n\u0004\b*\u00102\u001a\u0004\b;\u0010\u001e¨\u0006="}, d2 = {"Landroidx/work/z0;", "", "Ljava/util/UUID;", "id", "Landroidx/work/z0$c;", "state", "", "", "tags", "Landroidx/work/g;", "outputData", "progress", "", "runAttemptCount", "generation", "Landroidx/work/e;", "constraints", "", "initialDelayMillis", "Landroidx/work/z0$b;", "periodicityInfo", "nextScheduleTimeMillis", "stopReason", "<init>", "(Ljava/util/UUID;Landroidx/work/z0$c;Ljava/util/Set;Landroidx/work/g;Landroidx/work/g;IILandroidx/work/e;JLandroidx/work/z0$b;JI)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "a", "Ljava/util/UUID;", "c", "()Ljava/util/UUID;", "b", "Landroidx/work/z0$c;", "j", "()Landroidx/work/z0$c;", "Ljava/util/Set;", "l", "()Ljava/util/Set;", "d", "Landroidx/work/g;", "f", "()Landroidx/work/g;", "e", "h", "I", "i", "g", "Landroidx/work/e;", "()Landroidx/work/e;", "J", "()J", "Landroidx/work/z0$b;", "()Landroidx/work/z0$b;", "k", "m", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class z0 {
    public static final int A = 11;
    public static final int B = 12;
    public static final int C = 13;
    public static final int D = 14;
    public static final int E = 15;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    public static final a f65975m = new a();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f65976n = -128;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f65977o = -256;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f65978p = -512;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f65979q = 1;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f65980r = 2;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f65981s = 3;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f65982t = 4;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f65983u = 5;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f65984v = 6;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int f65985w = 7;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int f65986x = 8;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int f65987y = 9;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int f65988z = 10;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final UUID f65989a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final c f65990b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final Set<String> f65991c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final g f65992d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final g f65993e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f65994f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f65995g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final e f65996h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final long f65997i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.m
    private final b f65998j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final long f65999k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f66000l;

    /* JADX INFO: compiled from: WorkInfo.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0014\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0006R\u0014\u0010\f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u0006R\u0014\u0010\r\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u0006R\u0014\u0010\u000e\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u0006R\u0014\u0010\u000f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0006R\u0014\u0010\u0010\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0006R\u0014\u0010\u0011\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0006R\u0014\u0010\u0012\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0006R\u0014\u0010\u0013\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0006R\u0014\u0010\u0014\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0006R\u0014\u0010\u0015\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0006R\u0014\u0010\u0016\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0006R\u0014\u0010\u0017\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0006¨\u0006\u0018"}, d2 = {"Landroidx/work/z0$a;", "", "<init>", "()V", "", "STOP_REASON_APP_STANDBY", "I", "STOP_REASON_BACKGROUND_RESTRICTION", "STOP_REASON_CANCELLED_BY_APP", "STOP_REASON_CONSTRAINT_BATTERY_NOT_LOW", "STOP_REASON_CONSTRAINT_CHARGING", "STOP_REASON_CONSTRAINT_CONNECTIVITY", "STOP_REASON_CONSTRAINT_DEVICE_IDLE", "STOP_REASON_CONSTRAINT_STORAGE_NOT_LOW", "STOP_REASON_DEVICE_STATE", "STOP_REASON_ESTIMATED_APP_LAUNCH_TIME_CHANGED", "STOP_REASON_FOREGROUND_SERVICE_TIMEOUT", "STOP_REASON_NOT_STOPPED", "STOP_REASON_PREEMPT", "STOP_REASON_QUOTA", "STOP_REASON_SYSTEM_PROCESSING", "STOP_REASON_TIMEOUT", "STOP_REASON_UNKNOWN", "STOP_REASON_USER", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: WorkInfo.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0011\u0010\u0014¨\u0006\u0015"}, d2 = {"Landroidx/work/z0$b;", "", "", "repeatIntervalMillis", "flexIntervalMillis", "<init>", "(JJ)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "J", "b", "()J", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f66001a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f66002b;

        public b(long j10, long j11) {
            this.f66001a = j10;
            this.f66002b = j11;
        }

        public final long a() {
            return this.f66002b;
        }

        public final long b() {
            return this.f66001a;
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && b.class.equals(obj.getClass())) {
                b bVar = (b) obj;
                if (bVar.f66001a == this.f66001a && bVar.f66002b == this.f66002b) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return Long.hashCode(this.f66002b) + (Long.hashCode(this.f66001a) * 31);
        }

        @qd.l
        public String toString() {
            StringBuilder sb2 = new StringBuilder("PeriodicityInfo{repeatIntervalMillis=");
            sb2.append(this.f66001a);
            sb2.append(", flexIntervalMillis=");
            return androidx.activity.l.a(sb2, this.f66002b, '}');
        }
    }

    /* JADX INFO: compiled from: WorkInfo.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Landroidx/work/z0$c;", "", "<init>", "(Ljava/lang/String;I)V", "", "b", "()Z", "isFinished", "ENQUEUED", "RUNNING", "SUCCEEDED", "FAILED", "BLOCKED", "CANCELLED", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public enum c {
        ENQUEUED,
        RUNNING,
        SUCCEEDED,
        FAILED,
        BLOCKED,
        CANCELLED;

        public final boolean b() {
            return this == SUCCEEDED || this == FAILED || this == CANCELLED;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public z0(@qd.l UUID id2, @qd.l c state, @qd.l Set<String> tags) {
        this(id2, state, tags, null, null, 0, 0, null, 0L, null, 0L, 0, 4088, null);
        Intrinsics.p(id2, "id");
        Intrinsics.p(state, "state");
        Intrinsics.p(tags, "tags");
    }

    @qd.l
    public final e a() {
        return this.f65996h;
    }

    public final int b() {
        return this.f65995g;
    }

    @qd.l
    public final UUID c() {
        return this.f65989a;
    }

    public final long d() {
        return this.f65997i;
    }

    public final long e() {
        return this.f65999k;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !z0.class.equals(obj.getClass())) {
            return false;
        }
        z0 z0Var = (z0) obj;
        if (this.f65994f == z0Var.f65994f && this.f65995g == z0Var.f65995g && Intrinsics.g(this.f65989a, z0Var.f65989a) && this.f65990b == z0Var.f65990b && Intrinsics.g(this.f65992d, z0Var.f65992d) && Intrinsics.g(this.f65996h, z0Var.f65996h) && this.f65997i == z0Var.f65997i && Intrinsics.g(this.f65998j, z0Var.f65998j) && this.f65999k == z0Var.f65999k && this.f66000l == z0Var.f66000l && Intrinsics.g(this.f65991c, z0Var.f65991c)) {
            return Intrinsics.g(this.f65993e, z0Var.f65993e);
        }
        return false;
    }

    @qd.l
    public final g f() {
        return this.f65992d;
    }

    @qd.m
    public final b g() {
        return this.f65998j;
    }

    @qd.l
    public final g h() {
        return this.f65993e;
    }

    public int hashCode() {
        int iA = h4.a(this.f65997i, (this.f65996h.hashCode() + ((((((this.f65993e.hashCode() + ((this.f65991c.hashCode() + ((this.f65992d.hashCode() + ((this.f65990b.hashCode() + (this.f65989a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31) + this.f65994f) * 31) + this.f65995g) * 31)) * 31, 31);
        b bVar = this.f65998j;
        return Integer.hashCode(this.f66000l) + h4.a(this.f65999k, (iA + (bVar != null ? bVar.hashCode() : 0)) * 31, 31);
    }

    @androidx.annotation.g0(from = 0)
    public final int i() {
        return this.f65994f;
    }

    @qd.l
    public final c j() {
        return this.f65990b;
    }

    @androidx.annotation.x0(31)
    public final int k() {
        return this.f66000l;
    }

    @qd.l
    public final Set<String> l() {
        return this.f65991c;
    }

    @qd.l
    public String toString() {
        return "WorkInfo{id='" + this.f65989a + "', state=" + this.f65990b + ", outputData=" + this.f65992d + ", tags=" + this.f65991c + ", progress=" + this.f65993e + ", runAttemptCount=" + this.f65994f + ", generation=" + this.f65995g + ", constraints=" + this.f65996h + ", initialDelayMillis=" + this.f65997i + ", periodicityInfo=" + this.f65998j + ", nextScheduleTimeMillis=" + this.f65999k + "}, stopReason=" + this.f66000l;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public z0(@qd.l UUID id2, @qd.l c state, @qd.l Set<String> tags, @qd.l g outputData) {
        this(id2, state, tags, outputData, null, 0, 0, null, 0L, null, 0L, 0, 4080, null);
        Intrinsics.p(id2, "id");
        Intrinsics.p(state, "state");
        Intrinsics.p(tags, "tags");
        Intrinsics.p(outputData, "outputData");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public z0(@qd.l UUID id2, @qd.l c state, @qd.l Set<String> tags, @qd.l g outputData, @qd.l g progress) {
        this(id2, state, tags, outputData, progress, 0, 0, null, 0L, null, 0L, 0, 4064, null);
        Intrinsics.p(id2, "id");
        Intrinsics.p(state, "state");
        Intrinsics.p(tags, "tags");
        Intrinsics.p(outputData, "outputData");
        Intrinsics.p(progress, "progress");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public z0(@qd.l UUID id2, @qd.l c state, @qd.l Set<String> tags, @qd.l g outputData, @qd.l g progress, int i10) {
        this(id2, state, tags, outputData, progress, i10, 0, null, 0L, null, 0L, 0, net.minidev.json.parser.a.f112407u, null);
        Intrinsics.p(id2, "id");
        Intrinsics.p(state, "state");
        Intrinsics.p(tags, "tags");
        Intrinsics.p(outputData, "outputData");
        Intrinsics.p(progress, "progress");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public z0(@qd.l UUID id2, @qd.l c state, @qd.l Set<String> tags, @qd.l g outputData, @qd.l g progress, int i10, int i11) {
        this(id2, state, tags, outputData, progress, i10, i11, null, 0L, null, 0L, 0, okio.h1.f115769f, null);
        Intrinsics.p(id2, "id");
        Intrinsics.p(state, "state");
        Intrinsics.p(tags, "tags");
        Intrinsics.p(outputData, "outputData");
        Intrinsics.p(progress, "progress");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public z0(@qd.l UUID id2, @qd.l c state, @qd.l Set<String> tags, @qd.l g outputData, @qd.l g progress, int i10, int i11, @qd.l e constraints) {
        this(id2, state, tags, outputData, progress, i10, i11, constraints, 0L, null, 0L, 0, 3840, null);
        Intrinsics.p(id2, "id");
        Intrinsics.p(state, "state");
        Intrinsics.p(tags, "tags");
        Intrinsics.p(outputData, "outputData");
        Intrinsics.p(progress, "progress");
        Intrinsics.p(constraints, "constraints");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public z0(@qd.l UUID id2, @qd.l c state, @qd.l Set<String> tags, @qd.l g outputData, @qd.l g progress, int i10, int i11, @qd.l e constraints, long j10) {
        this(id2, state, tags, outputData, progress, i10, i11, constraints, j10, null, 0L, 0, 3584, null);
        Intrinsics.p(id2, "id");
        Intrinsics.p(state, "state");
        Intrinsics.p(tags, "tags");
        Intrinsics.p(outputData, "outputData");
        Intrinsics.p(progress, "progress");
        Intrinsics.p(constraints, "constraints");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public z0(@qd.l UUID id2, @qd.l c state, @qd.l Set<String> tags, @qd.l g outputData, @qd.l g progress, int i10, int i11, @qd.l e constraints, long j10, @qd.m b bVar) {
        this(id2, state, tags, outputData, progress, i10, i11, constraints, j10, bVar, 0L, 0, 3072, null);
        Intrinsics.p(id2, "id");
        Intrinsics.p(state, "state");
        Intrinsics.p(tags, "tags");
        Intrinsics.p(outputData, "outputData");
        Intrinsics.p(progress, "progress");
        Intrinsics.p(constraints, "constraints");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public z0(@qd.l UUID id2, @qd.l c state, @qd.l Set<String> tags, @qd.l g outputData, @qd.l g progress, int i10, int i11, @qd.l e constraints, long j10, @qd.m b bVar, long j11) {
        this(id2, state, tags, outputData, progress, i10, i11, constraints, j10, bVar, j11, 0, 2048, null);
        Intrinsics.p(id2, "id");
        Intrinsics.p(state, "state");
        Intrinsics.p(tags, "tags");
        Intrinsics.p(outputData, "outputData");
        Intrinsics.p(progress, "progress");
        Intrinsics.p(constraints, "constraints");
    }

    @JvmOverloads
    public z0(@qd.l UUID id2, @qd.l c state, @qd.l Set<String> tags, @qd.l g outputData, @qd.l g progress, int i10, int i11, @qd.l e constraints, long j10, @qd.m b bVar, long j11, int i12) {
        Intrinsics.p(id2, "id");
        Intrinsics.p(state, "state");
        Intrinsics.p(tags, "tags");
        Intrinsics.p(outputData, "outputData");
        Intrinsics.p(progress, "progress");
        Intrinsics.p(constraints, "constraints");
        this.f65989a = id2;
        this.f65990b = state;
        this.f65991c = tags;
        this.f65992d = outputData;
        this.f65993e = progress;
        this.f65994f = i10;
        this.f65995g = i11;
        this.f65996h = constraints;
        this.f65997i = j10;
        this.f65998j = bVar;
        this.f65999k = j11;
        this.f66000l = i12;
    }

    public /* synthetic */ z0(UUID uuid, c cVar, Set set, g gVar, g gVar2, int i10, int i11, e eVar, long j10, b bVar, long j11, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(uuid, cVar, set, (i13 & 8) != 0 ? g.f65003c : gVar, (i13 & 16) != 0 ? g.f65003c : gVar2, (i13 & 32) != 0 ? 0 : i10, (i13 & 64) != 0 ? 0 : i11, (i13 & 128) != 0 ? e.f64979k : eVar, (i13 & 256) != 0 ? 0L : j10, (i13 & 512) != 0 ? null : bVar, (i13 & 1024) != 0 ? Long.MAX_VALUE : j11, (i13 & 2048) != 0 ? -256 : i12);
    }
}