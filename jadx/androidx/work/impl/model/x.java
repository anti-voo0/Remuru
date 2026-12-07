package androidx.work.impl.model;

import androidx.annotation.c1;
import androidx.compose.animation.core.r1;
import androidx.compose.animation.y2;
import androidx.compose.foundation.h4;
import androidx.compose.foundation.layout.bc;
import androidx.compose.foundation.layout.c5;
import androidx.compose.foundation.text.modifiers.k0;
import androidx.room.i1;
import androidx.room.m0;
import androidx.work.OverwritingInputMerger;
import androidx.work.o0;
import androidx.work.p0;
import androidx.work.z0;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: WorkSpec.kt */
/* JADX INFO: loaded from: classes3.dex */
@androidx.room.w(indices = {@m0({"schedule_requested_at"}), @m0({"last_enqueue_time"})})
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0002\n\u0002\bH\b\u0087\b\u0018\u0000 >2\u00020\u0001:\u0003Y[0Bõ\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0003\u0010\u0012\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0019\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u001b\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u000b\u0012\b\b\u0002\u0010 \u001a\u00020\u0011\u0012\b\b\u0002\u0010!\u001a\u00020\u0011\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b#\u0010$B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010%\u001a\u00020\u0002¢\u0006\u0004\b#\u0010&B\u0019\b\u0016\u0012\u0006\u0010'\u001a\u00020\u0002\u0012\u0006\u0010(\u001a\u00020\u0000¢\u0006\u0004\b#\u0010)J\u0015\u0010+\u001a\u00020*2\u0006\u0010\u0015\u001a\u00020\u000b¢\u0006\u0004\b+\u0010,J\u0015\u0010-\u001a\u00020*2\u0006\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b-\u0010,J\u001d\u0010.\u001a\u00020*2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b.\u0010/J\r\u00100\u001a\u00020\u000b¢\u0006\u0004\b0\u00101J\r\u00102\u001a\u00020\u0019¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u0002H\u0016¢\u0006\u0004\b4\u00105J\u0010\u00106\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b6\u00105J\u0010\u00107\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b7\u00108J\u0010\u00109\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b9\u00105J\u0010\u0010:\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b:\u00105J\u0010\u0010;\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b;\u0010<J\u0010\u0010=\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b=\u0010<J\u0010\u0010>\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b>\u00101J\u0010\u0010?\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b?\u00101J\u0010\u0010@\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b@\u00101J\u0010\u0010A\u001a\u00020\u000fHÆ\u0003¢\u0006\u0004\bA\u0010BJ\u0010\u0010C\u001a\u00020\u0011HÆ\u0003¢\u0006\u0004\bC\u0010DJ\u0010\u0010E\u001a\u00020\u0013HÆ\u0003¢\u0006\u0004\bE\u0010FJ\u0010\u0010G\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\bG\u00101J\u0010\u0010H\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\bH\u00101J\u0010\u0010I\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\bI\u00101J\u0010\u0010J\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\bJ\u00101J\u0010\u0010K\u001a\u00020\u0019HÆ\u0003¢\u0006\u0004\bK\u00103J\u0010\u0010L\u001a\u00020\u001bHÆ\u0003¢\u0006\u0004\bL\u0010MJ\u0010\u0010N\u001a\u00020\u0011HÆ\u0003¢\u0006\u0004\bN\u0010DJ\u0010\u0010O\u001a\u00020\u0011HÆ\u0003¢\u0006\u0004\bO\u0010DJ\u0010\u0010P\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\bP\u00101J\u0010\u0010Q\u001a\u00020\u0011HÆ\u0003¢\u0006\u0004\bQ\u0010DJ\u0010\u0010R\u001a\u00020\u0011HÆ\u0003¢\u0006\u0004\bR\u0010DJ\u0012\u0010S\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bS\u00105J\u0082\u0002\u0010T\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u000b2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0003\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u000b2\b\b\u0002\u0010\u0016\u001a\u00020\u000b2\b\b\u0002\u0010\u0017\u001a\u00020\u000b2\b\b\u0002\u0010\u0018\u001a\u00020\u000b2\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\b\b\u0002\u0010\u001d\u001a\u00020\u00112\b\b\u0002\u0010\u001e\u001a\u00020\u00112\b\b\u0002\u0010\u001f\u001a\u00020\u000b2\b\b\u0002\u0010 \u001a\u00020\u00112\b\b\u0002\u0010!\u001a\u00020\u00112\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\bT\u0010UJ\u0010\u0010V\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\bV\u0010DJ\u001a\u0010W\u001a\u00020\u00192\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\bW\u0010XR\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR\u0016\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\u0016\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b0\u0010ZR\u0016\u0010\u0007\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b6\u0010ZR\u0016\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\bA\u0010]R\u0016\u0010\n\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\bC\u0010]R\u0016\u0010\f\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\bE\u00102R\u0016\u0010\r\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\bG\u00102R\u0016\u0010\u000e\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\bH\u00102R\u0016\u0010\u0010\u001a\u00020\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\bI\u0010^R\u0016\u0010\u0012\u001a\u00020\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\bJ\u0010_R\u0016\u0010\u0014\u001a\u00020\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\bK\u0010`R\u0016\u0010\u0015\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\bL\u00102R\u0016\u0010\u0016\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\bN\u00102R\u0016\u0010\u0017\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b7\u00102R\u0016\u0010\u0018\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\bO\u00102R\u0016\u0010\u001a\u001a\u00020\u00198\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\bP\u0010aR\u0016\u0010\u001c\u001a\u00020\u001b8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\bQ\u0010bR\"\u0010\u001d\u001a\u00020\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bR\u0010_\u001a\u0004\bc\u0010D\"\u0004\bd\u0010eR\u001a\u0010\u001e\u001a\u00020\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\bS\u0010_\u001a\u0004\bf\u0010DR\"\u0010\u001f\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b9\u00102\u001a\u0004\bg\u00101\"\u0004\bh\u0010,R\"\u0010 \u001a\u00020\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b:\u0010_\u001a\u0004\bi\u0010D\"\u0004\bj\u0010eR\u001a\u0010!\u001a\u00020\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b;\u0010_\u001a\u0004\bk\u0010DR$\u0010\"\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b=\u0010Z\u001a\u0004\b_\u00105\"\u0004\bl\u0010mR\u0011\u0010o\u001a\u00020\u00198F¢\u0006\u0006\u001a\u0004\bn\u00103R\u0011\u0010q\u001a\u00020\u00198F¢\u0006\u0006\u001a\u0004\bp\u00103¨\u0006r"}, d2 = {"Landroidx/work/impl/model/x;", "", "", "id", "Landroidx/work/z0$c;", "state", "workerClassName", "inputMergerClassName", "Landroidx/work/g;", "input", "output", "", "initialDelay", "intervalDuration", "flexDuration", "Landroidx/work/e;", "constraints", "", "runAttemptCount", "Landroidx/work/a;", "backoffPolicy", "backoffDelayDuration", "lastEnqueueTime", "minimumRetentionDuration", "scheduleRequestedAt", "", "expedited", "Landroidx/work/o0;", "outOfQuotaPolicy", "periodCount", "generation", "nextScheduleTimeOverride", "nextScheduleTimeOverrideGeneration", "stopReason", "traceTag", "<init>", "(Ljava/lang/String;Landroidx/work/z0$c;Ljava/lang/String;Ljava/lang/String;Landroidx/work/g;Landroidx/work/g;JJJLandroidx/work/e;ILandroidx/work/a;JJJJZLandroidx/work/o0;IIJIILjava/lang/String;)V", "workerClassName_", "(Ljava/lang/String;Ljava/lang/String;)V", "newId", "other", "(Ljava/lang/String;Landroidx/work/impl/model/x;)V", "", "M", "(J)V", "Q", "R", "(JJ)V", "c", "()J", "J", "()Z", "toString", "()Ljava/lang/String;", "d", "o", "()Landroidx/work/z0$c;", "u", "v", "w", "()Landroidx/work/g;", "x", "y", "z", "A", "e", "()Landroidx/work/e;", "f", "()I", "g", "()Landroidx/work/a;", "h", "i", "j", "k", "l", "m", "()Landroidx/work/o0;", "n", "p", "q", "r", "s", "t", "B", "(Ljava/lang/String;Landroidx/work/z0$c;Ljava/lang/String;Ljava/lang/String;Landroidx/work/g;Landroidx/work/g;JJJLandroidx/work/e;ILandroidx/work/a;JJJJZLandroidx/work/o0;IIJIILjava/lang/String;)Landroidx/work/impl/model/x;", "hashCode", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "Landroidx/work/z0$c;", "Landroidx/work/g;", "Landroidx/work/e;", "I", "Landroidx/work/a;", "Z", "Landroidx/work/o0;", "G", "P", "(I)V", "D", "E", "N", "F", "O", "H", "S", "(Ljava/lang/String;)V", "L", "isPeriodic", "K", "isBackedOff", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@c1({c1.a.LIBRARY_GROUP})
@SourceDebugExtension({"SMAP\nWorkSpec.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WorkSpec.kt\nandroidx/work/impl/model/WorkSpec\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,463:1\n1549#2:464\n1620#2,3:465\n*S KotlinDebug\n*F\n+ 1 WorkSpec.kt\nandroidx/work/impl/model/WorkSpec\n*L\n402#1:464\n402#1:465,3\n*E\n"})
public final class x {
    public static final long A = -1;

    @qd.l
    @JvmField
    public static final i.a<List<c>, List<z0>> B;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @qd.l
    public static final a f65615y = new a();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @qd.l
    private static final String f65616z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    @JvmField
    @androidx.room.c1
    @androidx.room.j(name = "id")
    public final String f65617a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    @JvmField
    @androidx.room.j(name = "state")
    public z0.c f65618b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    @JvmField
    @androidx.room.j(name = "worker_class_name")
    public String f65619c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    @JvmField
    @androidx.room.j(name = "input_merger_class_name")
    public String f65620d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    @JvmField
    @androidx.room.j(name = "input")
    public androidx.work.g f65621e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    @JvmField
    @androidx.room.j(name = "output")
    public androidx.work.g f65622f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @JvmField
    @androidx.room.j(name = "initial_delay")
    public long f65623g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @JvmField
    @androidx.room.j(name = "interval_duration")
    public long f65624h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @JvmField
    @androidx.room.j(name = "flex_duration")
    public long f65625i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    @JvmField
    @androidx.room.v
    public androidx.work.e f65626j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @JvmField
    @androidx.room.j(name = "run_attempt_count")
    public int f65627k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    @JvmField
    @androidx.room.j(name = "backoff_policy")
    public androidx.work.a f65628l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @JvmField
    @androidx.room.j(name = "backoff_delay_duration")
    public long f65629m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @JvmField
    @androidx.room.j(defaultValue = "-1", name = "last_enqueue_time")
    public long f65630n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @JvmField
    @androidx.room.j(name = "minimum_retention_duration")
    public long f65631o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @JvmField
    @androidx.room.j(name = "schedule_requested_at")
    public long f65632p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @JvmField
    @androidx.room.j(name = "run_in_foreground")
    public boolean f65633q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.l
    @JvmField
    @androidx.room.j(name = "out_of_quota_policy")
    public o0 f65634r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @androidx.room.j(defaultValue = "0", name = "period_count")
    private int f65635s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @androidx.room.j(defaultValue = "0")
    private final int f65636t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @androidx.room.j(defaultValue = "9223372036854775807", name = "next_schedule_time_override")
    private long f65637u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @androidx.room.j(defaultValue = "0", name = "next_schedule_time_override_generation")
    private int f65638v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @androidx.room.j(defaultValue = "-256", name = "stop_reason")
    private final int f65639w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @qd.m
    @androidx.room.j(name = "trace_tag")
    private String f65640x;

    /* JADX INFO: compiled from: WorkSpec.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Je\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\n¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R,\u0010\u001e\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u001b0\u001a8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Landroidx/work/impl/model/x$a;", "", "<init>", "()V", "", "isBackedOff", "", "runAttemptCount", "Landroidx/work/a;", "backoffPolicy", "", "backoffDelayDuration", "lastEnqueueTime", "periodCount", "isPeriodic", "initialDelay", "flexDuration", "intervalDuration", "nextScheduleTimeOverride", "a", "(ZILandroidx/work/a;JJIZJJJJ)J", "SCHEDULE_NOT_REQUESTED_YET", "J", "", "TAG", "Ljava/lang/String;", "Li/a;", "", "Landroidx/work/impl/model/x$c;", "Landroidx/work/z0;", "WORK_INFO_MAPPER", "Li/a;", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public final long a(boolean z10, int i10, @qd.l androidx.work.a backoffPolicy, long j10, long j11, int i11, boolean z11, long j12, long j13, long j14, long j15) {
            Intrinsics.p(backoffPolicy, "backoffPolicy");
            if (j15 != Long.MAX_VALUE && z11) {
                if (i11 != 0) {
                    long j16 = j11 + p0.f65954j;
                    if (j15 < j16) {
                        return j16;
                    }
                }
                return j15;
            }
            if (z10) {
                long jScalb = backoffPolicy == androidx.work.a.LINEAR ? j10 * ((long) i10) : (long) Math.scalb(j10, i10 - 1);
                if (jScalb > androidx.work.c1.f64955f) {
                    jScalb = 18000000;
                }
                return j11 + jScalb;
            }
            if (z11) {
                long j17 = i11 == 0 ? j11 + j12 : j11 + j14;
                return (j13 == j14 || i11 != 0) ? j17 : (j14 - j13) + j17;
            }
            if (j11 == -1) {
                return Long.MAX_VALUE;
            }
            return j11 + j12;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: WorkSpec.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u0016R\u0016\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0017¨\u0006\u0018"}, d2 = {"Landroidx/work/impl/model/x$b;", "", "", "id", "Landroidx/work/z0$c;", "state", "<init>", "(Ljava/lang/String;Landroidx/work/z0$c;)V", "a", "()Ljava/lang/String;", "b", "()Landroidx/work/z0$c;", "c", "(Ljava/lang/String;Landroidx/work/z0$c;)Landroidx/work/impl/model/x$b;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "Landroidx/work/z0$c;", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        @JvmField
        @androidx.room.j(name = "id")
        public String f65641a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        @JvmField
        @androidx.room.j(name = "state")
        public z0.c f65642b;

        public b(@qd.l String id2, @qd.l z0.c state) {
            Intrinsics.p(id2, "id");
            Intrinsics.p(state, "state");
            this.f65641a = id2;
            this.f65642b = state;
        }

        public static /* synthetic */ b d(b bVar, String str, z0.c cVar, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = bVar.f65641a;
            }
            if ((i10 & 2) != 0) {
                cVar = bVar.f65642b;
            }
            return bVar.c(str, cVar);
        }

        @qd.l
        public final String a() {
            return this.f65641a;
        }

        @qd.l
        public final z0.c b() {
            return this.f65642b;
        }

        @qd.l
        public final b c(@qd.l String id2, @qd.l z0.c state) {
            Intrinsics.p(id2, "id");
            Intrinsics.p(state, "state");
            return new b(id2, state);
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.g(this.f65641a, bVar.f65641a) && this.f65642b == bVar.f65642b;
        }

        public int hashCode() {
            return this.f65642b.hashCode() + (this.f65641a.hashCode() * 31);
        }

        @qd.l
        public String toString() {
            return "IdAndState(id=" + this.f65641a + ", state=" + this.f65642b + ')';
        }
    }

    static {
        String strI = androidx.work.d0.i("WorkSpec");
        Intrinsics.o(strI, "tagWithPrefix(\"WorkSpec\")");
        f65616z = strI;
        B = new w();
    }

    public x(@qd.l String id2, @qd.l z0.c state, @qd.l String workerClassName, @qd.l String inputMergerClassName, @qd.l androidx.work.g input, @qd.l androidx.work.g output, long j10, long j11, long j12, @qd.l androidx.work.e constraints, @androidx.annotation.g0(from = 0) int i10, @qd.l androidx.work.a backoffPolicy, long j13, long j14, long j15, long j16, boolean z10, @qd.l o0 outOfQuotaPolicy, int i11, int i12, long j17, int i13, int i14, @qd.m String str) {
        Intrinsics.p(id2, "id");
        Intrinsics.p(state, "state");
        Intrinsics.p(workerClassName, "workerClassName");
        Intrinsics.p(inputMergerClassName, "inputMergerClassName");
        Intrinsics.p(input, "input");
        Intrinsics.p(output, "output");
        Intrinsics.p(constraints, "constraints");
        Intrinsics.p(backoffPolicy, "backoffPolicy");
        Intrinsics.p(outOfQuotaPolicy, "outOfQuotaPolicy");
        this.f65617a = id2;
        this.f65618b = state;
        this.f65619c = workerClassName;
        this.f65620d = inputMergerClassName;
        this.f65621e = input;
        this.f65622f = output;
        this.f65623g = j10;
        this.f65624h = j11;
        this.f65625i = j12;
        this.f65626j = constraints;
        this.f65627k = i10;
        this.f65628l = backoffPolicy;
        this.f65629m = j13;
        this.f65630n = j14;
        this.f65631o = j15;
        this.f65632p = j16;
        this.f65633q = z10;
        this.f65634r = outOfQuotaPolicy;
        this.f65635s = i11;
        this.f65636t = i12;
        this.f65637u = j17;
        this.f65638v = i13;
        this.f65639w = i14;
        this.f65640x = str;
    }

    public static /* synthetic */ x C(x xVar, String str, z0.c cVar, String str2, String str3, androidx.work.g gVar, androidx.work.g gVar2, long j10, long j11, long j12, androidx.work.e eVar, int i10, androidx.work.a aVar, long j13, long j14, long j15, long j16, boolean z10, o0 o0Var, int i11, int i12, long j17, int i13, int i14, String str4, int i15, Object obj) {
        String str5;
        int i16;
        androidx.work.a aVar2;
        long j18;
        long j19;
        long j20;
        long j21;
        o0 o0Var2;
        int i17;
        int i18;
        long j22;
        z0.c cVar2;
        int i19;
        boolean z11;
        String str6;
        String str7;
        androidx.work.g gVar3;
        androidx.work.g gVar4;
        long j23;
        long j24;
        long j25;
        androidx.work.e eVar2;
        int i20;
        String str8 = (i15 & 1) != 0 ? xVar.f65617a : str;
        z0.c cVar3 = (i15 & 2) != 0 ? xVar.f65618b : cVar;
        String str9 = (i15 & 4) != 0 ? xVar.f65619c : str2;
        String str10 = (i15 & 8) != 0 ? xVar.f65620d : str3;
        androidx.work.g gVar5 = (i15 & 16) != 0 ? xVar.f65621e : gVar;
        androidx.work.g gVar6 = (i15 & 32) != 0 ? xVar.f65622f : gVar2;
        long j26 = (i15 & 64) != 0 ? xVar.f65623g : j10;
        long j27 = (i15 & 128) != 0 ? xVar.f65624h : j11;
        long j28 = (i15 & 256) != 0 ? xVar.f65625i : j12;
        androidx.work.e eVar3 = (i15 & 512) != 0 ? xVar.f65626j : eVar;
        int i21 = (i15 & 1024) != 0 ? xVar.f65627k : i10;
        String str11 = str8;
        androidx.work.a aVar3 = (i15 & 2048) != 0 ? xVar.f65628l : aVar;
        z0.c cVar4 = cVar3;
        long j29 = (i15 & 4096) != 0 ? xVar.f65629m : j13;
        long j30 = (i15 & 8192) != 0 ? xVar.f65630n : j14;
        long j31 = (i15 & 16384) != 0 ? xVar.f65631o : j15;
        long j32 = (i15 & 32768) != 0 ? xVar.f65632p : j16;
        boolean z12 = (i15 & 65536) != 0 ? xVar.f65633q : z10;
        long j33 = j32;
        o0 o0Var3 = (i15 & 131072) != 0 ? xVar.f65634r : o0Var;
        int i22 = (i15 & 262144) != 0 ? xVar.f65635s : i11;
        o0 o0Var4 = o0Var3;
        int i23 = (i15 & 524288) != 0 ? xVar.f65636t : i12;
        int i24 = i22;
        long j34 = (i15 & 1048576) != 0 ? xVar.f65637u : j17;
        int i25 = (i15 & 2097152) != 0 ? xVar.f65638v : i13;
        int i26 = (i15 & 4194304) != 0 ? xVar.f65639w : i14;
        if ((i15 & 8388608) != 0) {
            i16 = i25;
            str5 = xVar.f65640x;
            j18 = j29;
            j19 = j30;
            j20 = j31;
            j21 = j33;
            o0Var2 = o0Var4;
            i17 = i24;
            i18 = i23;
            j22 = j34;
            cVar2 = cVar4;
            i19 = i26;
            z11 = z12;
            str6 = str9;
            str7 = str10;
            gVar3 = gVar5;
            gVar4 = gVar6;
            j23 = j26;
            j24 = j27;
            j25 = j28;
            eVar2 = eVar3;
            i20 = i21;
            aVar2 = aVar3;
        } else {
            str5 = str4;
            i16 = i25;
            aVar2 = aVar3;
            j18 = j29;
            j19 = j30;
            j20 = j31;
            j21 = j33;
            o0Var2 = o0Var4;
            i17 = i24;
            i18 = i23;
            j22 = j34;
            cVar2 = cVar4;
            i19 = i26;
            z11 = z12;
            str6 = str9;
            str7 = str10;
            gVar3 = gVar5;
            gVar4 = gVar6;
            j23 = j26;
            j24 = j27;
            j25 = j28;
            eVar2 = eVar3;
            i20 = i21;
        }
        return xVar.B(str11, cVar2, str6, str7, gVar3, gVar4, j23, j24, j25, eVar2, i20, aVar2, j18, j19, j20, j21, z11, o0Var2, i17, i18, j22, i16, i19, str5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List b(List list) {
        if (list == null) {
            return null;
        }
        List list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.d0(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((c) it.next()).S());
        }
        return arrayList;
    }

    public final long A() {
        return this.f65625i;
    }

    @qd.l
    public final x B(@qd.l String id2, @qd.l z0.c state, @qd.l String workerClassName, @qd.l String inputMergerClassName, @qd.l androidx.work.g input, @qd.l androidx.work.g output, long j10, long j11, long j12, @qd.l androidx.work.e constraints, @androidx.annotation.g0(from = 0) int i10, @qd.l androidx.work.a backoffPolicy, long j13, long j14, long j15, long j16, boolean z10, @qd.l o0 outOfQuotaPolicy, int i11, int i12, long j17, int i13, int i14, @qd.m String str) {
        Intrinsics.p(id2, "id");
        Intrinsics.p(state, "state");
        Intrinsics.p(workerClassName, "workerClassName");
        Intrinsics.p(inputMergerClassName, "inputMergerClassName");
        Intrinsics.p(input, "input");
        Intrinsics.p(output, "output");
        Intrinsics.p(constraints, "constraints");
        Intrinsics.p(backoffPolicy, "backoffPolicy");
        Intrinsics.p(outOfQuotaPolicy, "outOfQuotaPolicy");
        return new x(id2, state, workerClassName, inputMergerClassName, input, output, j10, j11, j12, constraints, i10, backoffPolicy, j13, j14, j15, j16, z10, outOfQuotaPolicy, i11, i12, j17, i13, i14, str);
    }

    public final int D() {
        return this.f65636t;
    }

    public final long E() {
        return this.f65637u;
    }

    public final int F() {
        return this.f65638v;
    }

    public final int G() {
        return this.f65635s;
    }

    public final int H() {
        return this.f65639w;
    }

    @qd.m
    public final String I() {
        return this.f65640x;
    }

    public final boolean J() {
        return !Intrinsics.g(androidx.work.e.f64979k, this.f65626j);
    }

    public final boolean K() {
        return this.f65618b == z0.c.ENQUEUED && this.f65627k > 0;
    }

    public final boolean L() {
        return this.f65624h != 0;
    }

    public final void M(long j10) {
        if (j10 > androidx.work.c1.f64955f) {
            androidx.work.d0.e().getClass();
        }
        if (j10 < 10000) {
            androidx.work.d0.e().getClass();
        }
        this.f65629m = RangesKt.K(j10, 10000L, androidx.work.c1.f64955f);
    }

    public final void N(long j10) {
        this.f65637u = j10;
    }

    public final void O(int i10) {
        this.f65638v = i10;
    }

    public final void P(int i10) {
        this.f65635s = i10;
    }

    public final void Q(long j10) {
        if (j10 < p0.f65954j) {
            androidx.work.d0.e().getClass();
        }
        long j11 = j10 < p0.f65954j ? 900000L : j10;
        if (j10 < p0.f65954j) {
            j10 = 900000;
        }
        R(j11, j10);
    }

    public final void R(long j10, long j11) {
        if (j10 < p0.f65954j) {
            androidx.work.d0.e().getClass();
        }
        if (j10 < p0.f65954j) {
            j10 = 900000;
        }
        this.f65624h = j10;
        if (j11 < 300000) {
            androidx.work.d0.e().getClass();
        }
        if (j11 > this.f65624h) {
            androidx.work.d0.e().getClass();
        }
        this.f65625i = RangesKt.K(j11, 300000L, this.f65624h);
    }

    public final void S(@qd.m String str) {
        this.f65640x = str;
    }

    public final long c() {
        return f65615y.a(K(), this.f65627k, this.f65628l, this.f65629m, this.f65630n, this.f65635s, L(), this.f65623g, this.f65625i, this.f65624h, this.f65637u);
    }

    @qd.l
    public final String d() {
        return this.f65617a;
    }

    @qd.l
    public final androidx.work.e e() {
        return this.f65626j;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return Intrinsics.g(this.f65617a, xVar.f65617a) && this.f65618b == xVar.f65618b && Intrinsics.g(this.f65619c, xVar.f65619c) && Intrinsics.g(this.f65620d, xVar.f65620d) && Intrinsics.g(this.f65621e, xVar.f65621e) && Intrinsics.g(this.f65622f, xVar.f65622f) && this.f65623g == xVar.f65623g && this.f65624h == xVar.f65624h && this.f65625i == xVar.f65625i && Intrinsics.g(this.f65626j, xVar.f65626j) && this.f65627k == xVar.f65627k && this.f65628l == xVar.f65628l && this.f65629m == xVar.f65629m && this.f65630n == xVar.f65630n && this.f65631o == xVar.f65631o && this.f65632p == xVar.f65632p && this.f65633q == xVar.f65633q && this.f65634r == xVar.f65634r && this.f65635s == xVar.f65635s && this.f65636t == xVar.f65636t && this.f65637u == xVar.f65637u && this.f65638v == xVar.f65638v && this.f65639w == xVar.f65639w && Intrinsics.g(this.f65640x, xVar.f65640x);
    }

    public final int f() {
        return this.f65627k;
    }

    @qd.l
    public final androidx.work.a g() {
        return this.f65628l;
    }

    public final long h() {
        return this.f65629m;
    }

    public int hashCode() {
        int iA = r1.a(this.f65639w, r1.a(this.f65638v, h4.a(this.f65637u, r1.a(this.f65636t, r1.a(this.f65635s, (this.f65634r.hashCode() + y2.a(this.f65633q, h4.a(this.f65632p, h4.a(this.f65631o, h4.a(this.f65630n, h4.a(this.f65629m, (this.f65628l.hashCode() + r1.a(this.f65627k, (this.f65626j.hashCode() + h4.a(this.f65625i, h4.a(this.f65624h, h4.a(this.f65623g, (this.f65622f.hashCode() + ((this.f65621e.hashCode() + k0.a(this.f65620d, k0.a(this.f65619c, (this.f65618b.hashCode() + (this.f65617a.hashCode() * 31)) * 31, 31), 31)) * 31)) * 31, 31), 31), 31)) * 31, 31)) * 31, 31), 31), 31), 31), 31)) * 31, 31), 31), 31), 31), 31);
        String str = this.f65640x;
        return iA + (str == null ? 0 : str.hashCode());
    }

    public final long i() {
        return this.f65630n;
    }

    public final long j() {
        return this.f65631o;
    }

    public final long k() {
        return this.f65632p;
    }

    public final boolean l() {
        return this.f65633q;
    }

    @qd.l
    public final o0 m() {
        return this.f65634r;
    }

    public final int n() {
        return this.f65635s;
    }

    @qd.l
    public final z0.c o() {
        return this.f65618b;
    }

    public final int p() {
        return this.f65636t;
    }

    public final long q() {
        return this.f65637u;
    }

    public final int r() {
        return this.f65638v;
    }

    public final int s() {
        return this.f65639w;
    }

    @qd.m
    public final String t() {
        return this.f65640x;
    }

    @qd.l
    public String toString() {
        return bc.a(new StringBuilder("{WorkSpec: "), this.f65617a, '}');
    }

    @qd.l
    public final String u() {
        return this.f65619c;
    }

    @qd.l
    public final String v() {
        return this.f65620d;
    }

    @qd.l
    public final androidx.work.g w() {
        return this.f65621e;
    }

    @qd.l
    public final androidx.work.g x() {
        return this.f65622f;
    }

    public final long y() {
        return this.f65623g;
    }

    public final long z() {
        return this.f65624h;
    }

    /* JADX INFO: compiled from: WorkSpec.kt */
    @Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b&\b\u0086\b\u0018\u00002\u00020\u0001B©\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\b\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0012\u001a\u00020\b\u0012\b\b\u0002\u0010\u0013\u001a\u00020\b\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u000e\u0012\u0006\u0010\u0015\u001a\u00020\u000e\u0012\u0006\u0010\u0016\u001a\u00020\b\u0012\u0006\u0010\u0017\u001a\u00020\u000e\u0012\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00020\u0018\u0012\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00060\u0018¢\u0006\u0004\b\u001b\u0010\u001cJ\u0011\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\bH\u0002¢\u0006\u0004\b \u0010!J\r\u0010#\u001a\u00020\"¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b)\u0010*J\u0010\u0010+\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b+\u0010!J\u0010\u0010,\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b,\u0010!J\u0010\u0010-\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b-\u0010!J\u0010\u0010.\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b.\u0010/J\u0010\u00100\u001a\u00020\u000eHÆ\u0003¢\u0006\u0004\b0\u00101J\u0010\u00102\u001a\u00020\u0010HÆ\u0003¢\u0006\u0004\b2\u00103J\u0010\u00104\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b4\u0010!J\u0010\u00105\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b5\u0010!J\u0010\u00106\u001a\u00020\u000eHÆ\u0003¢\u0006\u0004\b6\u00101J\u0010\u00107\u001a\u00020\u000eHÆ\u0003¢\u0006\u0004\b7\u00101J\u0010\u00108\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b8\u0010!J\u0010\u00109\u001a\u00020\u000eHÆ\u0003¢\u0006\u0004\b9\u00101J\u0016\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00020\u0018HÆ\u0003¢\u0006\u0004\b:\u0010;J\u0016\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00060\u0018HÆ\u0003¢\u0006\u0004\b<\u0010;JÆ\u0001\u0010=\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\b2\b\b\u0002\u0010\u0013\u001a\u00020\b2\b\b\u0002\u0010\u0014\u001a\u00020\u000e2\b\b\u0002\u0010\u0015\u001a\u00020\u000e2\b\b\u0002\u0010\u0016\u001a\u00020\b2\b\b\u0002\u0010\u0017\u001a\u00020\u000e2\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00020\u00182\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00060\u0018HÆ\u0001¢\u0006\u0004\b=\u0010>J\u0010\u0010?\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b?\u0010&J\u0010\u0010@\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b@\u00101J\u001a\u0010C\u001a\u00020B2\b\u0010A\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\bC\u0010DR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u0010E\u001a\u0004\bF\u0010&R\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b%\u0010G\u001a\u0004\bH\u0010(R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b4\u0010I\u001a\u0004\bJ\u0010*R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b5\u0010H\u001a\u0004\bK\u0010!R\u001a\u0010\n\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b6\u0010H\u001a\u0004\bL\u0010!R\u001a\u0010\u000b\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b7\u0010H\u001a\u0004\bM\u0010!R\u001a\u0010\r\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b8\u0010N\u001a\u0004\bO\u0010/R\u001a\u0010\u000f\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b9\u0010P\u001a\u0004\bP\u00101R\"\u0010\u0011\u001a\u00020\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b:\u0010Q\u001a\u0004\bR\u00103\"\u0004\bS\u0010TR\"\u0010\u0012\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b<\u0010H\u001a\u0004\bU\u0010!\"\u0004\bV\u0010WR\"\u0010\u0013\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b'\u0010H\u001a\u0004\bX\u0010!\"\u0004\bY\u0010WR\"\u0010\u0014\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b)\u0010P\u001a\u0004\bZ\u00101\"\u0004\b[\u0010\\R\u001a\u0010\u0015\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b+\u0010P\u001a\u0004\b]\u00101R\u001a\u0010\u0016\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b,\u0010H\u001a\u0004\b^\u0010!R\u001a\u0010\u0017\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b-\u0010P\u001a\u0004\b_\u00101R \u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00020\u00188\u0006X\u0087\u0004¢\u0006\f\n\u0004\b.\u0010`\u001a\u0004\ba\u0010;R \u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00060\u00188\u0006X\u0087\u0004¢\u0006\f\n\u0004\b0\u0010`\u001a\u0004\bb\u0010;R\u0011\u0010e\u001a\u00020B8F¢\u0006\u0006\u001a\u0004\bc\u0010dR\u0011\u0010g\u001a\u00020B8F¢\u0006\u0006\u001a\u0004\bf\u0010d¨\u0006h"}, d2 = {"Landroidx/work/impl/model/x$c;", "", "", "id", "Landroidx/work/z0$c;", "state", "Landroidx/work/g;", "output", "", "initialDelay", "intervalDuration", "flexDuration", "Landroidx/work/e;", "constraints", "", "runAttemptCount", "Landroidx/work/a;", "backoffPolicy", "backoffDelayDuration", "lastEnqueueTime", "periodCount", "generation", "nextScheduleTimeOverride", "stopReason", "", "tags", "progress", "<init>", "(Ljava/lang/String;Landroidx/work/z0$c;Landroidx/work/g;JJJLandroidx/work/e;ILandroidx/work/a;JJIIJILjava/util/List;Ljava/util/List;)V", "Landroidx/work/z0$b;", "G", "()Landroidx/work/z0$b;", "a", "()J", "Landroidx/work/z0;", "S", "()Landroidx/work/z0;", "b", "()Ljava/lang/String;", "k", "()Landroidx/work/z0$c;", "l", "()Landroidx/work/g;", "m", "n", "o", "p", "()Landroidx/work/e;", "q", "()I", "r", "()Landroidx/work/a;", "c", "d", "e", "f", "g", "h", "i", "()Ljava/util/List;", "j", "s", "(Ljava/lang/String;Landroidx/work/z0$c;Landroidx/work/g;JJJLandroidx/work/e;ILandroidx/work/a;JJIIJILjava/util/List;Ljava/util/List;)Landroidx/work/impl/model/x$c;", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "z", "Landroidx/work/z0$c;", "J", "Landroidx/work/g;", "E", "A", "B", "x", "Landroidx/work/e;", "w", "I", "Landroidx/work/a;", "v", "P", "(Landroidx/work/a;)V", "u", "O", "(J)V", "C", "Q", "F", "R", "(I)V", "y", "D", "K", "Ljava/util/List;", "L", "H", "N", "()Z", "isPeriodic", "M", "isBackedOff", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        @androidx.room.j(name = "id")
        private final String f65643a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        @androidx.room.j(name = "state")
        private final z0.c f65644b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        @androidx.room.j(name = "output")
        private final androidx.work.g f65645c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @androidx.room.j(name = "initial_delay")
        private final long f65646d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @androidx.room.j(name = "interval_duration")
        private final long f65647e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @androidx.room.j(name = "flex_duration")
        private final long f65648f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @qd.l
        @androidx.room.v
        private final androidx.work.e f65649g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @androidx.room.j(name = "run_attempt_count")
        private final int f65650h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @qd.l
        @androidx.room.j(name = "backoff_policy")
        private androidx.work.a f65651i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @androidx.room.j(name = "backoff_delay_duration")
        private long f65652j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        @androidx.room.j(name = "last_enqueue_time")
        private long f65653k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        @androidx.room.j(defaultValue = "0", name = "period_count")
        private int f65654l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        @androidx.room.j(name = "generation")
        private final int f65655m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        @androidx.room.j(name = "next_schedule_time_override")
        private final long f65656n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        @androidx.room.j(name = "stop_reason")
        private final int f65657o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        @i1(entity = e0.class, entityColumn = "work_spec_id", parentColumn = "id", projection = {"tag"})
        @qd.l
        private final List<String> f65658p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        @i1(entity = t.class, entityColumn = "work_spec_id", parentColumn = "id", projection = {"progress"})
        @qd.l
        private final List<androidx.work.g> f65659q;

        public c(@qd.l String id2, @qd.l z0.c state, @qd.l androidx.work.g output, long j10, long j11, long j12, @qd.l androidx.work.e constraints, int i10, @qd.l androidx.work.a backoffPolicy, long j13, long j14, int i11, int i12, long j15, int i13, @qd.l List<String> tags, @qd.l List<androidx.work.g> progress) {
            Intrinsics.p(id2, "id");
            Intrinsics.p(state, "state");
            Intrinsics.p(output, "output");
            Intrinsics.p(constraints, "constraints");
            Intrinsics.p(backoffPolicy, "backoffPolicy");
            Intrinsics.p(tags, "tags");
            Intrinsics.p(progress, "progress");
            this.f65643a = id2;
            this.f65644b = state;
            this.f65645c = output;
            this.f65646d = j10;
            this.f65647e = j11;
            this.f65648f = j12;
            this.f65649g = constraints;
            this.f65650h = i10;
            this.f65651i = backoffPolicy;
            this.f65652j = j13;
            this.f65653k = j14;
            this.f65654l = i11;
            this.f65655m = i12;
            this.f65656n = j15;
            this.f65657o = i13;
            this.f65658p = tags;
            this.f65659q = progress;
        }

        private final z0.b G() {
            long j10 = this.f65647e;
            if (j10 != 0) {
                return new z0.b(j10, this.f65648f);
            }
            return null;
        }

        private final long a() {
            if (this.f65644b == z0.c.ENQUEUED) {
                return x.f65615y.a(M(), this.f65650h, this.f65651i, this.f65652j, this.f65653k, this.f65654l, N(), this.f65646d, this.f65648f, this.f65647e, this.f65656n);
            }
            return Long.MAX_VALUE;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ c t(c cVar, String str, z0.c cVar2, androidx.work.g gVar, long j10, long j11, long j12, androidx.work.e eVar, int i10, androidx.work.a aVar, long j13, long j14, int i11, int i12, long j15, int i13, List list, List list2, int i14, Object obj) {
            String str2 = (i14 & 1) != 0 ? cVar.f65643a : str;
            z0.c cVar3 = (i14 & 2) != 0 ? cVar.f65644b : cVar2;
            return cVar.s(str2, cVar3, (i14 & 4) != 0 ? cVar.f65645c : gVar, (i14 & 8) != 0 ? cVar.f65646d : j10, (i14 & 16) != 0 ? cVar.f65647e : j11, (i14 & 32) != 0 ? cVar.f65648f : j12, (i14 & 64) != 0 ? cVar.f65649g : eVar, (i14 & 128) != 0 ? cVar.f65650h : i10, (i14 & 256) != 0 ? cVar.f65651i : aVar, (i14 & 512) != 0 ? cVar.f65652j : j13, (i14 & 1024) != 0 ? cVar.f65653k : j14, (i14 & 2048) != 0 ? cVar.f65654l : i11, (i14 & 4096) != 0 ? cVar.f65655m : i12, (i14 & 8192) != 0 ? cVar.f65656n : j15, (i14 & 16384) != 0 ? cVar.f65657o : i13, (32768 & i14) != 0 ? cVar.f65658p : list, (i14 & 65536) != 0 ? cVar.f65659q : list2);
        }

        public final long A() {
            return this.f65646d;
        }

        public final long B() {
            return this.f65647e;
        }

        public final long C() {
            return this.f65653k;
        }

        public final long D() {
            return this.f65656n;
        }

        @qd.l
        public final androidx.work.g E() {
            return this.f65645c;
        }

        public final int F() {
            return this.f65654l;
        }

        @qd.l
        public final List<androidx.work.g> H() {
            return this.f65659q;
        }

        public final int I() {
            return this.f65650h;
        }

        @qd.l
        public final z0.c J() {
            return this.f65644b;
        }

        public final int K() {
            return this.f65657o;
        }

        @qd.l
        public final List<String> L() {
            return this.f65658p;
        }

        public final boolean M() {
            return this.f65644b == z0.c.ENQUEUED && this.f65650h > 0;
        }

        public final boolean N() {
            return this.f65647e != 0;
        }

        public final void O(long j10) {
            this.f65652j = j10;
        }

        public final void P(@qd.l androidx.work.a aVar) {
            Intrinsics.p(aVar, "<set-?>");
            this.f65651i = aVar;
        }

        public final void Q(long j10) {
            this.f65653k = j10;
        }

        public final void R(int i10) {
            this.f65654l = i10;
        }

        @qd.l
        public final z0 S() {
            androidx.work.g gVar = !this.f65659q.isEmpty() ? this.f65659q.get(0) : androidx.work.g.f65003c;
            UUID uuidFromString = UUID.fromString(this.f65643a);
            Intrinsics.o(uuidFromString, "fromString(id)");
            return new z0(uuidFromString, this.f65644b, new HashSet(this.f65658p), this.f65645c, gVar, this.f65650h, this.f65655m, this.f65649g, this.f65646d, G(), a(), this.f65657o);
        }

        @qd.l
        public final String b() {
            return this.f65643a;
        }

        public final long c() {
            return this.f65652j;
        }

        public final long d() {
            return this.f65653k;
        }

        public final int e() {
            return this.f65654l;
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return Intrinsics.g(this.f65643a, cVar.f65643a) && this.f65644b == cVar.f65644b && Intrinsics.g(this.f65645c, cVar.f65645c) && this.f65646d == cVar.f65646d && this.f65647e == cVar.f65647e && this.f65648f == cVar.f65648f && Intrinsics.g(this.f65649g, cVar.f65649g) && this.f65650h == cVar.f65650h && this.f65651i == cVar.f65651i && this.f65652j == cVar.f65652j && this.f65653k == cVar.f65653k && this.f65654l == cVar.f65654l && this.f65655m == cVar.f65655m && this.f65656n == cVar.f65656n && this.f65657o == cVar.f65657o && Intrinsics.g(this.f65658p, cVar.f65658p) && Intrinsics.g(this.f65659q, cVar.f65659q);
        }

        public final int f() {
            return this.f65655m;
        }

        public final long g() {
            return this.f65656n;
        }

        public final int h() {
            return this.f65657o;
        }

        public int hashCode() {
            return this.f65659q.hashCode() + c5.a(this.f65658p, r1.a(this.f65657o, h4.a(this.f65656n, r1.a(this.f65655m, r1.a(this.f65654l, h4.a(this.f65653k, h4.a(this.f65652j, (this.f65651i.hashCode() + r1.a(this.f65650h, (this.f65649g.hashCode() + h4.a(this.f65648f, h4.a(this.f65647e, h4.a(this.f65646d, (this.f65645c.hashCode() + ((this.f65644b.hashCode() + (this.f65643a.hashCode() * 31)) * 31)) * 31, 31), 31), 31)) * 31, 31)) * 31, 31), 31), 31), 31), 31), 31), 31);
        }

        @qd.l
        public final List<String> i() {
            return this.f65658p;
        }

        @qd.l
        public final List<androidx.work.g> j() {
            return this.f65659q;
        }

        @qd.l
        public final z0.c k() {
            return this.f65644b;
        }

        @qd.l
        public final androidx.work.g l() {
            return this.f65645c;
        }

        public final long m() {
            return this.f65646d;
        }

        public final long n() {
            return this.f65647e;
        }

        public final long o() {
            return this.f65648f;
        }

        @qd.l
        public final androidx.work.e p() {
            return this.f65649g;
        }

        public final int q() {
            return this.f65650h;
        }

        @qd.l
        public final androidx.work.a r() {
            return this.f65651i;
        }

        @qd.l
        public final c s(@qd.l String id2, @qd.l z0.c state, @qd.l androidx.work.g output, long j10, long j11, long j12, @qd.l androidx.work.e constraints, int i10, @qd.l androidx.work.a backoffPolicy, long j13, long j14, int i11, int i12, long j15, int i13, @qd.l List<String> tags, @qd.l List<androidx.work.g> progress) {
            Intrinsics.p(id2, "id");
            Intrinsics.p(state, "state");
            Intrinsics.p(output, "output");
            Intrinsics.p(constraints, "constraints");
            Intrinsics.p(backoffPolicy, "backoffPolicy");
            Intrinsics.p(tags, "tags");
            Intrinsics.p(progress, "progress");
            return new c(id2, state, output, j10, j11, j12, constraints, i10, backoffPolicy, j13, j14, i11, i12, j15, i13, tags, progress);
        }

        @qd.l
        public String toString() {
            return "WorkInfoPojo(id=" + this.f65643a + ", state=" + this.f65644b + ", output=" + this.f65645c + ", initialDelay=" + this.f65646d + ", intervalDuration=" + this.f65647e + ", flexDuration=" + this.f65648f + ", constraints=" + this.f65649g + ", runAttemptCount=" + this.f65650h + ", backoffPolicy=" + this.f65651i + ", backoffDelayDuration=" + this.f65652j + ", lastEnqueueTime=" + this.f65653k + ", periodCount=" + this.f65654l + ", generation=" + this.f65655m + ", nextScheduleTimeOverride=" + this.f65656n + ", stopReason=" + this.f65657o + ", tags=" + this.f65658p + ", progress=" + this.f65659q + ')';
        }

        public final long u() {
            return this.f65652j;
        }

        @qd.l
        public final androidx.work.a v() {
            return this.f65651i;
        }

        @qd.l
        public final androidx.work.e w() {
            return this.f65649g;
        }

        public final long x() {
            return this.f65648f;
        }

        public final int y() {
            return this.f65655m;
        }

        @qd.l
        public final String z() {
            return this.f65643a;
        }

        public /* synthetic */ c(String str, z0.c cVar, androidx.work.g gVar, long j10, long j11, long j12, androidx.work.e eVar, int i10, androidx.work.a aVar, long j13, long j14, int i11, int i12, long j15, int i13, List list, List list2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, cVar, gVar, (i14 & 8) != 0 ? 0L : j10, (i14 & 16) != 0 ? 0L : j11, (i14 & 32) != 0 ? 0L : j12, eVar, i10, (i14 & 256) != 0 ? androidx.work.a.EXPONENTIAL : aVar, (i14 & 512) != 0 ? 30000L : j13, (i14 & 1024) != 0 ? 0L : j14, (i14 & 2048) != 0 ? 0 : i11, i12, j15, i13, list, list2);
        }
    }

    public /* synthetic */ x(String str, z0.c cVar, String str2, String str3, androidx.work.g gVar, androidx.work.g gVar2, long j10, long j11, long j12, androidx.work.e eVar, int i10, androidx.work.a aVar, long j13, long j14, long j15, long j16, boolean z10, o0 o0Var, int i11, int i12, long j17, int i13, int i14, String str4, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i15 & 2) != 0 ? z0.c.ENQUEUED : cVar, str2, (i15 & 8) != 0 ? OverwritingInputMerger.class.getName() : str3, (i15 & 16) != 0 ? androidx.work.g.f65003c : gVar, (i15 & 32) != 0 ? androidx.work.g.f65003c : gVar2, (i15 & 64) != 0 ? 0L : j10, (i15 & 128) != 0 ? 0L : j11, (i15 & 256) != 0 ? 0L : j12, (i15 & 512) != 0 ? androidx.work.e.f64979k : eVar, (i15 & 1024) != 0 ? 0 : i10, (i15 & 2048) != 0 ? androidx.work.a.EXPONENTIAL : aVar, (i15 & 4096) != 0 ? 30000L : j13, (i15 & 8192) != 0 ? -1L : j14, (i15 & 16384) == 0 ? j15 : 0L, (32768 & i15) != 0 ? -1L : j16, (65536 & i15) != 0 ? false : z10, (131072 & i15) != 0 ? o0.RUN_AS_NON_EXPEDITED_WORK_REQUEST : o0Var, (262144 & i15) != 0 ? 0 : i11, (524288 & i15) != 0 ? 0 : i12, (1048576 & i15) != 0 ? Long.MAX_VALUE : j17, (2097152 & i15) != 0 ? 0 : i13, (4194304 & i15) != 0 ? -256 : i14, (i15 & 8388608) != 0 ? null : str4);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public x(@qd.l String id2, @qd.l String workerClassName_) {
        this(id2, null, workerClassName_, null, null, null, 0L, 0L, 0L, null, 0, null, 0L, 0L, 0L, 0L, false, null, 0, 0, 0L, 0, 0, null, 16777210, null);
        Intrinsics.p(id2, "id");
        Intrinsics.p(workerClassName_, "workerClassName_");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public x(@qd.l String newId, @qd.l x other) {
        this(newId, other.f65618b, other.f65619c, other.f65620d, new androidx.work.g(other.f65621e), new androidx.work.g(other.f65622f), other.f65623g, other.f65624h, other.f65625i, new androidx.work.e(other.f65626j), other.f65627k, other.f65628l, other.f65629m, other.f65630n, other.f65631o, other.f65632p, other.f65633q, other.f65634r, other.f65635s, 0, other.f65637u, other.f65638v, other.f65639w, other.f65640x, 524288, null);
        Intrinsics.p(newId, "newId");
        Intrinsics.p(other, "other");
    }
}