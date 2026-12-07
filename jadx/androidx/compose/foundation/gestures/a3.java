package androidx.compose.foundation.gestures;

import androidx.compose.foundation.gestures.d1;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import o0.g;

/* JADX INFO: compiled from: IndirectPointerInputDragCycleDetector.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0001\u0018\u00002\u00020\u0001:\u0001@B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ3\u0010\u0015\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010\u001c\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ'\u0010$\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%J'\u0010'\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020&H\u0002¢\u0006\u0004\b'\u0010(J'\u0010*\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020)H\u0002¢\u0006\u0004\b*\u0010+J'\u0010-\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020,H\u0002¢\u0006\u0004\b-\u0010.J1\u00104\u001a\u00020\u00142\u0006\u0010/\u001a\u00020\f2\u0006\u00100\u001a\u00020\f2\b\u00102\u001a\u0004\u0018\u0001012\u0006\u00103\u001a\u00020\u0010H\u0002¢\u0006\u0004\b4\u00105J)\u00108\u001a\u00020\u00142\u0006\u00106\u001a\u00020\f2\b\u00102\u001a\u0004\u0018\u0001012\u0006\u00107\u001a\u00020\u0010H\u0002¢\u0006\u0004\b8\u00109J!\u0010:\u001a\u00020\u00142\u0006\u00106\u001a\u00020\f2\b\u00102\u001a\u0004\u0018\u000101H\u0002¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\u0014H\u0002¢\u0006\u0004\b<\u0010\u001aJ\u001d\u0010=\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b=\u0010>J\r\u0010?\u001a\u00020\u0014¢\u0006\u0004\b?\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR\u0018\u0010F\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0018\u0010I\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0018\u0010L\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0018\u0010N\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010MR\u0018\u0010Q\u001a\u0004\u0018\u00010O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010PR\u0018\u0010S\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010RR\u0016\u0010U\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010TR\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010WR\u0014\u0010Z\u001a\u00020X8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010YR\u0014\u0010]\u001a\u00020[8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010\\R\u0016\u0010^\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010TR\u0014\u0010`\u001a\u00020\"8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b@\u0010_R\u0014\u0010b\u001a\u00020,8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bJ\u0010aR\u0014\u0010d\u001a\u00020&8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bG\u0010cR\u0014\u0010f\u001a\u00020)8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bD\u0010e¨\u0006g"}, d2 = {"Landroidx/compose/foundation/gestures/a3;", "", "Landroidx/compose/foundation/gestures/e2;", "node", "<init>", "(Landroidx/compose/foundation/gestures/e2;)V", "Landroidx/compose/foundation/gestures/o5;", "p", "()Landroidx/compose/foundation/gestures/o5;", "Lt0/h;", "q", "()Lt0/h;", "Ls0/f;", "initialDown", "Landroidx/compose/ui/input/pointer/e0;", "pointerId", "Lo0/g;", "initialTouchSlopPositionChange", "", "verifyConsumptionInFinalPass", "", "h", "(Ls0/f;JJZ)V", "j", "(J)V", "f", "()V", "touchSlopDetector", "g", "(Ls0/f;JLandroidx/compose/foundation/gestures/o5;)V", "Ls0/c;", "indirectPointerInputEvent", "Landroidx/compose/ui/input/pointer/u;", "pass", "Landroidx/compose/foundation/gestures/a3$a$a;", "state", "o", "(Ls0/c;Landroidx/compose/ui/input/pointer/u;Landroidx/compose/foundation/gestures/a3$a$a;)V", "Landroidx/compose/foundation/gestures/a3$a$c;", "l", "(Ls0/c;Landroidx/compose/ui/input/pointer/u;Landroidx/compose/foundation/gestures/a3$a$c;)V", "Landroidx/compose/foundation/gestures/a3$a$b;", "k", "(Ls0/c;Landroidx/compose/ui/input/pointer/u;Landroidx/compose/foundation/gestures/a3$a$b;)V", "Landroidx/compose/foundation/gestures/a3$a$d;", "m", "(Ls0/c;Landroidx/compose/ui/input/pointer/u;Landroidx/compose/foundation/gestures/a3$a$d;)V", "down", "slopTriggerChange", "Ls0/d;", "primaryDirectionalMotionAxis", "overSlopOffset", "u", "(Ls0/f;Ls0/f;Ls0/d;J)V", "change", "dragAmount", "t", "(Ls0/f;Ls0/d;J)V", "v", "(Ls0/f;Ls0/d;)V", "s", "n", "(Ls0/c;Landroidx/compose/ui/input/pointer/u;)V", "r", "a", "Landroidx/compose/foundation/gestures/e2;", "e", "()Landroidx/compose/foundation/gestures/e2;", "b", "Landroidx/compose/foundation/gestures/a3$a$a;", "_awaitDownState", "c", "Landroidx/compose/foundation/gestures/a3$a$d;", "_draggingState", "d", "Landroidx/compose/foundation/gestures/a3$a$c;", "_awaitTouchSlopState", "Landroidx/compose/foundation/gestures/a3$a$b;", "_awaitGesturePickupState", "Landroidx/compose/foundation/gestures/a3$a;", "Landroidx/compose/foundation/gestures/a3$a;", "currentDragState", "Lt0/h;", "velocityTracker", "J", "previousPositionOnScreen", "i", "Landroidx/compose/foundation/gestures/o5;", "Landroidx/compose/foundation/gestures/e3;", "Landroidx/compose/foundation/gestures/e3;", "touchSmooth", "Landroidx/compose/foundation/gestures/s3;", "Landroidx/compose/foundation/gestures/s3;", "offsetSmoother", "nodeOffset", "()Landroidx/compose/foundation/gestures/a3$a$a;", "awaitDownState", "()Landroidx/compose/foundation/gestures/a3$a$d;", "draggingState", "()Landroidx/compose/foundation/gestures/a3$a$c;", "awaitTouchSlopState", "()Landroidx/compose/foundation/gestures/a3$a$b;", "awaitGesturePickupState", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nIndirectPointerInputDragCycleDetector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IndirectPointerInputDragCycleDetector.kt\nandroidx/compose/foundation/gestures/IndirectPointerInputDragCycleDetector\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n*L\n1#1,779:1\n1#2:780\n88#3:781\n35#3,5:782\n89#3:787\n118#3:788\n35#3,5:789\n119#3:794\n118#3:795\n35#3,5:796\n119#3:801\n118#3:802\n35#3,5:803\n119#3:808\n88#3:810\n35#3,5:811\n89#3:816\n103#3:817\n35#3,5:818\n104#3:823\n118#3:824\n35#3,5:825\n119#3:830\n118#3:831\n35#3,5:832\n119#3:837\n273#4:809\n*S KotlinDebug\n*F\n+ 1 IndirectPointerInputDragCycleDetector.kt\nandroidx/compose/foundation/gestures/IndirectPointerInputDragCycleDetector\n*L\n173#1:781\n173#1:782,5\n173#1:787\n235#1:788\n235#1:789,5\n235#1:794\n244#1:795\n244#1:796,5\n244#1:801\n266#1:802\n266#1:803,5\n266#1:808\n360#1:810\n360#1:811,5\n360#1:816\n361#1:817\n361#1:818,5\n361#1:823\n402#1:824\n402#1:825,5\n402#1:830\n404#1:831\n404#1:832,5\n404#1:837\n291#1:809\n*E\n"})
public final class a3 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f8255m = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final e2 f8256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private a.C0055a f8257b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private a.d f8258c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private a.c f8259d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private a.b f8260e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.m
    private a f8261f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.m
    private t0.h f8262g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f8263h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.m
    private o5 f8264i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private final e3 f8265j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private final s3 f8266k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f8267l;

    /* JADX INFO: compiled from: IndirectPointerInputDragCycleDetector.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Landroidx/compose/foundation/gestures/a3$a;", "", "<init>", "()V", "a", "c", "b", "d", "Landroidx/compose/foundation/gestures/a3$a$a;", "Landroidx/compose/foundation/gestures/a3$a$b;", "Landroidx/compose/foundation/gestures/a3$a$c;", "Landroidx/compose/foundation/gestures/a3$a$d;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @androidx.compose.runtime.internal.y0(parameters = 1)
    public static abstract class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final int f8268a = 0;

        /* JADX INFO: renamed from: androidx.compose.foundation.gestures.a3$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: IndirectPointerInputDragCycleDetector.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001:\u0001\nB\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u000e\u001a\u0004\b\b\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Landroidx/compose/foundation/gestures/a3$a$a;", "Landroidx/compose/foundation/gestures/a3$a;", "Landroidx/compose/foundation/gestures/a3$a$a$a;", "awaitTouchSlop", "", "consumedOnInitial", "<init>", "(Landroidx/compose/foundation/gestures/a3$a$a$a;Z)V", "b", "Landroidx/compose/foundation/gestures/a3$a$a$a;", "a", "()Landroidx/compose/foundation/gestures/a3$a$a$a;", "c", "(Landroidx/compose/foundation/gestures/a3$a$a$a;)V", "Z", "()Z", "d", "(Z)V", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @androidx.compose.runtime.internal.y0(parameters = 0)
        public static final class C0055a extends a {

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public static final int f8269d = 8;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            @qd.l
            private EnumC0056a f8270b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private boolean f8271c;

            /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
            /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
            /* JADX INFO: renamed from: androidx.compose.foundation.gestures.a3$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: IndirectPointerInputDragCycleDetector.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/foundation/gestures/a3$a$a$a;", "", "<init>", "(Ljava/lang/String;I)V", "Yes", "No", "NotInitialized", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
            public static final class EnumC0056a {
                private static final /* synthetic */ EnumEntries $ENTRIES;
                private static final /* synthetic */ EnumC0056a[] $VALUES;
                public static final EnumC0056a Yes = new EnumC0056a("Yes", 0);
                public static final EnumC0056a No = new EnumC0056a("No", 1);
                public static final EnumC0056a NotInitialized = new EnumC0056a("NotInitialized", 2);

                static {
                    EnumC0056a[] enumC0056aArrA = a();
                    $VALUES = enumC0056aArrA;
                    $ENTRIES = EnumEntriesKt.c(enumC0056aArrA);
                }

                private EnumC0056a(String str, int i10) {
                }

                private static final /* synthetic */ EnumC0056a[] a() {
                    return new EnumC0056a[]{Yes, No, NotInitialized};
                }

                @qd.l
                public static EnumEntries<EnumC0056a> b() {
                    return $ENTRIES;
                }

                public static EnumC0056a valueOf(String str) {
                    return (EnumC0056a) Enum.valueOf(EnumC0056a.class, str);
                }

                public static EnumC0056a[] values() {
                    return (EnumC0056a[]) $VALUES.clone();
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public C0055a() {
                this(null, false, 3, 0 == true ? 1 : 0);
            }

            @qd.l
            public final EnumC0056a a() {
                return this.f8270b;
            }

            public final boolean b() {
                return this.f8271c;
            }

            public final void c(@qd.l EnumC0056a enumC0056a) {
                this.f8270b = enumC0056a;
            }

            public final void d(boolean z10) {
                this.f8271c = z10;
            }

            public C0055a(@qd.l EnumC0056a enumC0056a, boolean z10) {
                super(null);
                this.f8270b = enumC0056a;
                this.f8271c = z10;
            }

            public /* synthetic */ C0055a(EnumC0056a enumC0056a, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                this((i10 & 1) != 0 ? EnumC0056a.NotInitialized : enumC0056a, (i10 & 2) != 0 ? false : z10);
            }
        }

        /* JADX INFO: compiled from: IndirectPointerInputDragCycleDetector.kt */
        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0007\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\n\u0010\u0012\"\u0004\b\u0013\u0010\u0014R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0015\u001a\u0004\b\u0010\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Landroidx/compose/foundation/gestures/a3$a$b;", "Landroidx/compose/foundation/gestures/a3$a;", "Ls0/f;", "initialDown", "Landroidx/compose/ui/input/pointer/e0;", "pointerId", "Landroidx/compose/foundation/gestures/o5;", "touchSlopDetector", "<init>", "(Ls0/f;JLandroidx/compose/foundation/gestures/o5;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "b", "Ls0/f;", "a", "()Ls0/f;", "d", "(Ls0/f;)V", "c", "J", "()J", "e", "(J)V", "Landroidx/compose/foundation/gestures/o5;", "()Landroidx/compose/foundation/gestures/o5;", "f", "(Landroidx/compose/foundation/gestures/o5;)V", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @androidx.compose.runtime.internal.y0(parameters = 0)
        public static final class b extends a {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public static final int f8272e = 8;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            @qd.m
            private s0.f f8273b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private long f8274c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            @qd.m
            private o5 f8275d;

            public b(s0.f fVar, long j10, o5 o5Var, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                this((i10 & 1) != 0 ? null : fVar, (i10 & 2) != 0 ? Long.MAX_VALUE : j10, (i10 & 4) != 0 ? null : o5Var);
            }

            @qd.m
            public final s0.f a() {
                return this.f8273b;
            }

            public final long b() {
                return this.f8274c;
            }

            @qd.m
            public final o5 c() {
                return this.f8275d;
            }

            public final void d(@qd.m s0.f fVar) {
                this.f8273b = fVar;
            }

            public final void e(long j10) {
                this.f8274c = j10;
            }

            public final void f(@qd.m o5 o5Var) {
                this.f8275d = o5Var;
            }

            public /* synthetic */ b(s0.f fVar, long j10, o5 o5Var, DefaultConstructorMarker defaultConstructorMarker) {
                this(fVar, j10, o5Var);
            }

            private b(s0.f fVar, long j10, o5 o5Var) {
                super(null);
                this.f8273b = fVar;
                this.f8274c = j10;
                this.f8275d = o5Var;
            }
        }

        /* JADX INFO: compiled from: IndirectPointerInputDragCycleDetector.kt */
        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0007\u0018\u00002\u00020\u0001B'\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\n\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0015\u001a\u0004\b\u0010\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Landroidx/compose/foundation/gestures/a3$a$c;", "Landroidx/compose/foundation/gestures/a3$a;", "Ls0/f;", "initialDown", "Landroidx/compose/ui/input/pointer/e0;", "pointerId", "", "verifyConsumptionInFinalPass", "<init>", "(Ls0/f;JZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "b", "Ls0/f;", "a", "()Ls0/f;", "d", "(Ls0/f;)V", "c", "J", "()J", "e", "(J)V", "Z", "()Z", "f", "(Z)V", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @androidx.compose.runtime.internal.y0(parameters = 0)
        public static final class c extends a {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public static final int f8276e = 8;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            @qd.m
            private s0.f f8277b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private long f8278c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private boolean f8279d;

            public c(s0.f fVar, long j10, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                this((i10 & 1) != 0 ? null : fVar, (i10 & 2) != 0 ? Long.MAX_VALUE : j10, (i10 & 4) != 0 ? false : z10);
            }

            @qd.m
            public final s0.f a() {
                return this.f8277b;
            }

            public final long b() {
                return this.f8278c;
            }

            public final boolean c() {
                return this.f8279d;
            }

            public final void d(@qd.m s0.f fVar) {
                this.f8277b = fVar;
            }

            public final void e(long j10) {
                this.f8278c = j10;
            }

            public final void f(boolean z10) {
                this.f8279d = z10;
            }

            public /* synthetic */ c(s0.f fVar, long j10, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
                this(fVar, j10, z10);
            }

            private c(s0.f fVar, long j10, boolean z10) {
                super(null);
                this.f8277b = fVar;
                this.f8278c = j10;
                this.f8279d = z10;
            }
        }

        /* JADX INFO: compiled from: IndirectPointerInputDragCycleDetector.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\u0006\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/foundation/gestures/a3$a$d;", "Landroidx/compose/foundation/gestures/a3$a;", "Landroidx/compose/ui/input/pointer/e0;", "pointerId", "<init>", "(JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "b", "J", "a", "()J", "(J)V", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @androidx.compose.runtime.internal.y0(parameters = 0)
        public static final class d extends a {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public static final int f8280c = 8;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private long f8281b;

            public d(long j10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                this((i10 & 1) != 0 ? Long.MAX_VALUE : j10);
            }

            public final long a() {
                return this.f8281b;
            }

            public final void b(long j10) {
                this.f8281b = j10;
            }

            public /* synthetic */ d(long j10, DefaultConstructorMarker defaultConstructorMarker) {
                this(j10);
            }

            private d(long j10) {
                super(null);
                this.f8281b = j10;
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: IndirectPointerInputDragCycleDetector.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f8282a;

        static {
            int[] iArr = new int[a.C0055a.EnumC0056a.values().length];
            try {
                iArr[a.C0055a.EnumC0056a.NotInitialized.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f8282a = iArr;
        }
    }

    public a3(@qd.l e2 e2Var) {
        this.f8256a = e2Var;
        g.a aVar = o0.g.f114490b;
        aVar.getClass();
        this.f8263h = o0.g.f114493e;
        this.f8265j = new e3();
        this.f8266k = new s3();
        aVar.getClass();
        this.f8267l = o0.g.f114491c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final a.C0055a a() {
        a.C0055a c0055a = this.f8257b;
        if (c0055a != null) {
            return c0055a;
        }
        a.C0055a c0055a2 = new a.C0055a(null, false, 3, 0 == true ? 1 : 0);
        this.f8257b = c0055a2;
        return c0055a2;
    }

    private final a.b b() {
        a.b bVar = this.f8260e;
        if (bVar != null) {
            return bVar;
        }
        a.b bVar2 = new a.b(null, 0L, null, 7, null);
        this.f8260e = bVar2;
        return bVar2;
    }

    private final a.c c() {
        a.c cVar = this.f8259d;
        if (cVar != null) {
            return cVar;
        }
        a.c cVar2 = new a.c(null, 0L, false, 7, null);
        this.f8259d = cVar2;
        return cVar2;
    }

    private final a.d d() {
        a.d dVar = this.f8258c;
        if (dVar != null) {
            return dVar;
        }
        a.d dVar2 = new a.d(0L, 1, null);
        this.f8258c = dVar2;
        return dVar2;
    }

    private final void f() {
        a.C0055a c0055aA = a();
        c0055aA.c(a.C0055a.EnumC0056a.NotInitialized);
        c0055aA.d(false);
        this.f8261f = c0055aA;
    }

    private final void g(s0.f fVar, long j10, o5 o5Var) {
        a.b bVarB = b();
        bVarB.d(fVar);
        bVarB.e(j10);
        o5.i(o5Var, 0L, 1, null);
        bVarB.f(o5Var);
        this.f8261f = bVarB;
    }

    private final void h(s0.f fVar, long j10, long j11, boolean z10) {
        a.c cVarC = c();
        cVarC.d(fVar);
        cVarC.e(j10);
        o5 o5Var = this.f8264i;
        if (o5Var == null) {
            this.f8264i = new o5(this.f8256a.Gc(), 0L, 2, null);
        } else {
            if (o5Var != null) {
                o5Var.j(this.f8256a.Gc());
            }
            o5 o5Var2 = this.f8264i;
            if (o5Var2 != null) {
                o5Var2.h(j11);
            }
        }
        cVarC.f(z10);
        this.f8261f = cVarC;
    }

    static void i(a3 a3Var, s0.f fVar, long j10, long j11, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            o0.g.f114490b.getClass();
            j11 = o0.g.f114491c;
        }
        long j12 = j11;
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        a3Var.h(fVar, j10, j12, z10);
    }

    private final void j(long j10) {
        a.d dVarD = d();
        dVarD.b(j10);
        this.f8261f = dVarD;
    }

    private final void k(s0.c cVar, androidx.compose.ui.input.pointer.u uVar, a.b bVar) {
        boolean z10;
        if (uVar != androidx.compose.ui.input.pointer.u.Final) {
            return;
        }
        List<s0.f> listC = cVar.c();
        int size = listC.size();
        int i10 = 0;
        int i11 = 0;
        while (true) {
            if (i11 >= size) {
                z10 = true;
                break;
            } else {
                if (listC.get(i11).j()) {
                    z10 = false;
                    break;
                }
                i11++;
            }
        }
        List<s0.f> listC2 = cVar.c();
        int size2 = listC2.size();
        while (true) {
            if (i10 >= size2) {
                break;
            }
            if (!listC2.get(i10).d()) {
                i10++;
            } else if (!cVar.c().isEmpty()) {
                if (z10) {
                    long jN = b3.n((s0.f) CollectionsKt.G2(cVar.c()), this.f8256a.Gc(), s0.d.d(cVar.a()));
                    s0.f fVarA = bVar.a();
                    Intrinsics.m(fVarA);
                    long jV = o0.g.v(jN, b3.n(fVarA, this.f8256a.Gc(), s0.d.d(cVar.a())));
                    s0.f fVarA2 = bVar.a();
                    if (fVarA2 == null) {
                        throw new IllegalArgumentException("AwaitGesturePickup.initialDown was not initialized.");
                    }
                    i(this, fVarA2, bVar.b(), jV, false, 8, null);
                    return;
                }
                return;
            }
        }
        f();
    }

    private final void l(s0.c cVar, androidx.compose.ui.input.pointer.u uVar, a.c cVar2) {
        s0.f fVar;
        s0.f fVar2;
        s0.f fVar3;
        if (uVar == androidx.compose.ui.input.pointer.u.Initial) {
            return;
        }
        List<s0.f> listC = cVar.c();
        int size = listC.size();
        int i10 = 0;
        while (true) {
            fVar = null;
            if (i10 >= size) {
                fVar2 = null;
                break;
            }
            fVar2 = listC.get(i10);
            if (androidx.compose.ui.input.pointer.e0.d(fVar2.b(), cVar2.b())) {
                break;
            } else {
                i10++;
            }
        }
        s0.f fVar4 = fVar2;
        if (fVar4 == null) {
            List<s0.f> listC2 = cVar.c();
            int size2 = listC2.size();
            int i11 = 0;
            while (true) {
                if (i11 >= size2) {
                    fVar3 = null;
                    break;
                }
                fVar3 = listC2.get(i11);
                if (fVar3.d()) {
                    break;
                } else {
                    i11++;
                }
            }
            fVar4 = fVar3;
            if (fVar4 == null) {
                f();
                return;
            }
            cVar2.e(fVar4.b());
        }
        s0.f fVar5 = fVar4;
        if (uVar == androidx.compose.ui.input.pointer.u.Main) {
            if (fVar5.j()) {
                s0.f fVarA = cVar2.a();
                if (fVarA == null) {
                    throw new IllegalArgumentException("AwaitTouchSlop.initialDown was not initialized");
                }
                long jB = cVar2.b();
                o5 o5Var = this.f8264i;
                if (o5Var == null) {
                    throw new IllegalArgumentException("AwaitTouchSlop.touchSlopDetector was not initialized");
                }
                g(fVarA, jB, o5Var);
            } else if (b3.i(fVar5)) {
                List<s0.f> listC3 = cVar.c();
                int size3 = listC3.size();
                int i12 = 0;
                while (true) {
                    if (i12 >= size3) {
                        break;
                    }
                    s0.f fVar6 = listC3.get(i12);
                    if (fVar6.d()) {
                        fVar = fVar6;
                        break;
                    }
                    i12++;
                }
                s0.f fVar7 = fVar;
                if (fVar7 == null) {
                    f();
                } else {
                    cVar2.e(fVar7.b());
                }
            } else {
                androidx.compose.ui.platform.l5 l5Var = (androidx.compose.ui.platform.l5) androidx.compose.ui.node.i.a(this.f8256a, androidx.compose.ui.platform.o1.G());
                androidx.compose.ui.input.pointer.t0.f33964b.getClass();
                long jE = o5.e(p(), b3.d(fVar5, this.f8256a.Gc(), s0.d.d(cVar.a())), x1.r0(l5Var, androidx.compose.ui.input.pointer.t0.f33966d), false, 4, null);
                if ((9223372034707292159L & jE) != o0.d.f114479d) {
                    fVar5.a();
                    s0.f fVarA2 = cVar2.a();
                    Intrinsics.m(fVarA2);
                    u(fVarA2, fVar5, s0.d.d(cVar.a()), jE);
                    t(fVar5, s0.d.d(cVar.a()), jE);
                    j(fVar5.b());
                } else {
                    cVar2.f(true);
                }
            }
        }
        if (uVar == androidx.compose.ui.input.pointer.u.Final && cVar2.c()) {
            if (!fVar5.j()) {
                cVar2.f(false);
                return;
            }
            s0.f fVarA3 = cVar2.a();
            if (fVarA3 == null) {
                throw new IllegalArgumentException("AwaitTouchSlop.initialDown was not initialized");
            }
            long jB2 = cVar2.b();
            o5 o5Var2 = this.f8264i;
            if (o5Var2 == null) {
                throw new IllegalArgumentException("AwaitTouchSlop.touchSlopDetector was not initialized");
            }
            g(fVarA3, jB2, o5Var2);
        }
    }

    private final void m(s0.c cVar, androidx.compose.ui.input.pointer.u uVar, a.d dVar) {
        s0.f fVar;
        s0.f fVar2;
        if (uVar != androidx.compose.ui.input.pointer.u.Main) {
            return;
        }
        long jA = dVar.a();
        List<s0.f> listC = cVar.c();
        int size = listC.size();
        int i10 = 0;
        int i11 = 0;
        while (true) {
            fVar = null;
            if (i11 >= size) {
                fVar2 = null;
                break;
            }
            fVar2 = listC.get(i11);
            if (androidx.compose.ui.input.pointer.e0.d(fVar2.b(), jA)) {
                break;
            } else {
                i11++;
            }
        }
        s0.f fVar3 = fVar2;
        if (fVar3 == null) {
            return;
        }
        if (!b3.i(fVar3)) {
            if (fVar3.j()) {
                s();
                return;
            } else {
                if (o0.g.m(b3.d(fVar3, this.f8256a.Gc(), s0.d.d(cVar.a()))) == 0.0f) {
                    return;
                }
                t(fVar3, s0.d.d(cVar.a()), b3.c(fVar3, this.f8256a.Gc(), s0.d.d(cVar.a())));
                fVar3.a();
                return;
            }
        }
        List<s0.f> listC2 = cVar.c();
        int size2 = listC2.size();
        while (true) {
            if (i10 >= size2) {
                break;
            }
            s0.f fVar4 = listC2.get(i10);
            if (fVar4.d()) {
                fVar = fVar4;
                break;
            }
            i10++;
        }
        s0.f fVar5 = fVar;
        if (fVar5 != null) {
            dVar.b(fVar5.b());
            return;
        }
        if (fVar3.j() || !b3.i(fVar3)) {
            s();
        } else {
            v(fVar3, s0.d.d(cVar.a()));
        }
        f();
    }

    private final void o(s0.c cVar, androidx.compose.ui.input.pointer.u uVar, a.C0055a c0055a) {
        if (!cVar.c().isEmpty()) {
            List<s0.f> listC = cVar.c();
            int size = listC.size();
            int i10 = 0;
            while (true) {
                if (i10 >= size) {
                    s0.f fVar = (s0.f) CollectionsKt.G2(cVar.c());
                    a.C0055a.EnumC0056a enumC0056aA = b.f8282a[c0055a.a().ordinal()] == 1 ? !this.f8256a.ld() ? a.C0055a.EnumC0056a.Yes : a.C0055a.EnumC0056a.No : c0055a.a();
                    c0055a.c(enumC0056aA);
                    if (uVar == androidx.compose.ui.input.pointer.u.Initial && enumC0056aA == a.C0055a.EnumC0056a.No) {
                        fVar.a();
                        c0055a.d(true);
                    }
                    if (uVar == androidx.compose.ui.input.pointer.u.Main) {
                        if (enumC0056aA == a.C0055a.EnumC0056a.Yes) {
                            i(this, fVar, fVar.b(), 0L, false, 12, null);
                            return;
                        } else if (c0055a.b()) {
                            s0.d dVarD = s0.d.d(cVar.a());
                            o0.g.f114490b.getClass();
                            u(fVar, fVar, dVarD, o0.g.f114491c);
                            t(fVar, s0.d.d(cVar.a()), o0.g.f114491c);
                            j(fVar.b());
                            return;
                        }
                    }
                } else if (!b3.h(listC.get(i10))) {
                    break;
                } else {
                    i10++;
                }
            }
        }
    }

    private final o5 p() {
        o5 o5Var = this.f8264i;
        if (o5Var != null) {
            return o5Var;
        }
        throw new IllegalArgumentException("Touch slop detector not initialized.");
    }

    private final t0.h q() {
        t0.h hVar = this.f8262g;
        if (hVar != null) {
            return hVar;
        }
        throw new IllegalArgumentException("Velocity Tracker not initialized.");
    }

    private final void s() {
        this.f8256a.Pc(d1.a.f8387b);
    }

    private final void t(s0.f fVar, s0.d dVar, long j10) {
        long j11 = androidx.compose.ui.layout.k0.j(androidx.compose.ui.node.k.x(this.f8256a));
        long j12 = this.f8263h;
        o0.g.f114490b.getClass();
        if (!o0.g.l(j12, o0.g.f114493e) && !o0.g.l(j11, this.f8263h)) {
            this.f8267l = o0.g.w(this.f8267l, o0.g.v(j11, this.f8263h));
        }
        this.f8263h = j11;
        u3 u3VarGc = this.f8256a.Gc();
        Intrinsics.m(u3VarGc);
        if (Math.abs(u2.j(j10, u3VarGc)) > 2.0f) {
            b3.f(q(), fVar, this.f8256a.Gc(), dVar, this.f8265j, this.f8267l);
            this.f8256a.Pc(new d1.b(this.f8266k.d(j10), true, null));
        }
    }

    private final void u(s0.f fVar, s0.f fVar2, s0.d dVar, long j10) {
        if (this.f8262g == null) {
            this.f8262g = new t0.h();
        }
        o0.g.f114490b.getClass();
        this.f8267l = o0.g.f114491c;
        b3.f(q(), fVar, this.f8256a.Gc(), dVar, this.f8265j, this.f8267l);
        long jV = o0.g.v(b3.n(fVar2, this.f8256a.Gc(), dVar), j10);
        Function1<androidx.compose.ui.input.pointer.t0, Boolean> function1Cc = this.f8256a.Cc();
        androidx.compose.ui.input.pointer.t0.f33964b.getClass();
        if (function1Cc.invoke(androidx.compose.ui.input.pointer.t0.f(androidx.compose.ui.input.pointer.t0.f33966d)).booleanValue()) {
            this.f8263h = androidx.compose.ui.layout.k0.j(androidx.compose.ui.node.k.x(this.f8256a));
            this.f8256a.Pc(new d1.c(jV, null));
        }
        this.f8266k.c();
    }

    private final void v(s0.f fVar, s0.d dVar) {
        b3.f(q(), fVar, this.f8256a.Gc(), dVar, this.f8265j, this.f8267l);
        float fM = ((androidx.compose.ui.platform.l5) androidx.compose.ui.node.i.a(this.f8256a, androidx.compose.ui.platform.o1.G())).m();
        long jC = q().c(androidx.compose.ui.unit.e0.a(fM, fM));
        q().e();
        this.f8256a.Pc(new d1.d(u2.l(jC), true, null));
    }

    @qd.l
    public final e2 e() {
        return this.f8256a;
    }

    public final void n(@qd.l s0.c cVar, @qd.l androidx.compose.ui.input.pointer.u uVar) {
        if (this.f8261f == null) {
            this.f8261f = a();
        }
        a aVar = this.f8261f;
        if (aVar == null) {
            throw new IllegalArgumentException("currentDragState should not be null");
        }
        if (aVar instanceof a.C0055a) {
            o(cVar, uVar, (a.C0055a) aVar);
            return;
        }
        if (aVar instanceof a.c) {
            l(cVar, uVar, (a.c) aVar);
        } else if (aVar instanceof a.b) {
            k(cVar, uVar, (a.b) aVar);
        } else {
            if (!(aVar instanceof a.d)) {
                throw new NoWhenBranchMatchedException();
            }
            m(cVar, uVar, (a.d) aVar);
        }
    }

    public final void r() {
        f();
        if (this.f8256a.Ic()) {
            s();
        }
        this.f8262g = null;
        this.f8266k.c();
    }
}