package androidx.compose.ui.input.pointer;

import androidx.compose.runtime.z2;
import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PointerEvent.kt */
/* JADX INFO: loaded from: classes2.dex */
@z2
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0014\n\u0002\u0010\u000e\n\u0002\b7\b\u0007\u0018\u00002\u00020\u0001Bw\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\u0004\u0012\u0006\u0010\r\u001a\u00020\u0006\u0012\u0006\u0010\u000e\u001a\u00020\b\u0012\u0006\u0010\u000f\u001a\u00020\b\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0013\u001a\u00020\n\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\u0016Bq\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\u0004\u0012\u0006\u0010\r\u001a\u00020\u0006\u0012\u0006\u0010\u000e\u001a\u00020\b\u0012\u0006\u0010\u000f\u001a\u00020\b\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0013\u001a\u00020\n\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\u0017Be\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\u0004\u0012\u0006\u0010\r\u001a\u00020\u0006\u0012\u0006\u0010\u000e\u001a\u00020\b\u0012\u0006\u0010\u000f\u001a\u00020\b\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\u0018B]\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\u0004\u0012\u0006\u0010\r\u001a\u00020\u0006\u0012\u0006\u0010\u000e\u001a\u00020\b\u0012\u0006\u0010\u000f\u001a\u00020\b\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\u0019BS\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\u0004\u0012\u0006\u0010\r\u001a\u00020\u0006\u0012\u0006\u0010\u000e\u001a\u00020\b\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0015\u0010\u001cB\u0087\u0001\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\u0004\u0012\u0006\u0010\r\u001a\u00020\u0006\u0012\u0006\u0010\u000e\u001a\u00020\b\u0012\u0006\u0010\u000f\u001a\u00020\b\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d\u0012\u0006\u0010\u0012\u001a\u00020\u0006\u0012\u0006\u0010\u0013\u001a\u00020\n\u0012\u0006\u0010\u0014\u001a\u00020\u0006\u0012\u0006\u0010 \u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010!J\r\u0010#\u001a\u00020\"¢\u0006\u0004\b#\u0010$Ji\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010%\u001a\u00020\u00042\b\b\u0002\u0010&\u001a\u00020\u00062\b\b\u0002\u0010'\u001a\u00020\b2\b\b\u0002\u0010(\u001a\u00020\u00042\b\b\u0002\u0010\r\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b)\u0010*Jg\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010%\u001a\u00020\u00042\b\b\u0002\u0010&\u001a\u00020\u00062\b\b\u0002\u0010'\u001a\u00020\b2\b\b\u0002\u0010(\u001a\u00020\u00042\b\b\u0002\u0010\r\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b+\u0010,Jq\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010%\u001a\u00020\u00042\b\b\u0002\u0010&\u001a\u00020\u00062\b\b\u0002\u0010'\u001a\u00020\b2\b\b\u0002\u0010(\u001a\u00020\u00042\b\b\u0002\u0010\r\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u0006H\u0007¢\u0006\u0004\b-\u0010.Jq\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010%\u001a\u00020\u00042\b\b\u0002\u0010&\u001a\u00020\u00062\b\b\u0002\u0010'\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010(\u001a\u00020\u00042\b\b\u0002\u0010\r\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b/\u00100Jw\u00101\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010%\u001a\u00020\u00042\b\b\u0002\u0010&\u001a\u00020\u00062\b\b\u0002\u0010'\u001a\u00020\b2\b\b\u0002\u0010(\u001a\u00020\u00042\b\b\u0002\u0010\r\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\b\b\u0002\u0010\u0012\u001a\u00020\u0006H\u0007¢\u0006\u0004\b1\u00102J\u0081\u0001\u00103\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010%\u001a\u00020\u00042\b\b\u0002\u0010&\u001a\u00020\u00062\b\b\u0002\u0010'\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010(\u001a\u00020\u00042\b\b\u0002\u0010\r\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\u000e\b\u0002\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\b\b\u0002\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b3\u00104J\u0095\u0001\u00105\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010%\u001a\u00020\u00042\b\b\u0002\u0010&\u001a\u00020\u00062\b\b\u0002\u0010'\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010(\u001a\u00020\u00042\b\b\u0002\u0010\r\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\u000e\b\u0002\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\b\b\u0002\u0010\u0012\u001a\u00020\u00062\b\b\u0002\u0010\u0013\u001a\u00020\n2\b\b\u0002\u0010\u0014\u001a\u00020\u0006¢\u0006\u0004\b5\u00106J\u000f\u00108\u001a\u000207H\u0016¢\u0006\u0004\b8\u00109R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010:\u001a\u0004\b;\u0010<R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b-\u0010:\u001a\u0004\b=\u0010<R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b>\u0010:\u001a\u0004\b?\u0010<R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b)\u0010@\u001a\u0004\bA\u0010BR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b+\u0010:\u001a\u0004\bG\u0010<R\u0017\u0010\r\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\bH\u0010:\u001a\u0004\bI\u0010<R\u0017\u0010\u000e\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b1\u0010@\u001a\u0004\bJ\u0010BR\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bM\u0010NR\u0017\u0010\u0012\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b/\u0010:\u001a\u0004\bD\u0010<R\u0017\u0010\u0013\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bO\u0010D\u001a\u0004\bP\u0010FR\u0017\u0010\u0014\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b5\u0010:\u001a\u0004\bQ\u0010<R\u001e\u0010T\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\"\u0010 \u001a\u00020\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b3\u0010:\u001a\u0004\bU\u0010<\"\u0004\bV\u0010WR\"\u0010\\\u001a\u00020\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bX\u0010@\u001a\u0004\bY\u0010B\"\u0004\bZ\u0010[R\"\u0010`\u001a\u00020\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b]\u0010@\u001a\u0004\b^\u0010B\"\u0004\b_\u0010[R$\u0010g\u001a\u0004\u0018\u00010\u00008\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\ba\u0010b\u001a\u0004\bc\u0010d\"\u0004\be\u0010fR\u001e\u0010i\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\bc\u0010h\u0012\u0004\bL\u0010$R\u001a\u0010\u001b\u001a\u00020\u001a8FX\u0087\u0004¢\u0006\f\u0012\u0004\ba\u0010$\u001a\u0004\b]\u0010jR\u0017\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8F¢\u0006\u0006\u001a\u0004\bk\u0010lR\u0011\u0010m\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b:\u0010B¨\u0006n"}, d2 = {"Landroidx/compose/ui/input/pointer/f0;", "", "Landroidx/compose/ui/input/pointer/e0;", "id", "", "uptimeMillis", "Lo0/g;", "position", "", "pressed", "", "pressure", "previousUptimeMillis", "previousPosition", "previousPressed", "isInitiallyConsumed", "Landroidx/compose/ui/input/pointer/t0;", "type", "scrollDelta", "scaleFactor", "panOffset", "<init>", "(JJJZFJJZZIJFJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "(JJJZJJZZIJFJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "(JJJZFJJZZIJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "(JJJZJJZZIJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/input/pointer/d;", "consumed", "(JJJZJJZLandroidx/compose/ui/input/pointer/d;ILkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "Landroidx/compose/ui/input/pointer/e;", "historical", "originalEventPosition", "(JJJZFJJZZILjava/util/List;JFJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "a", "()V", "currentTime", "currentPosition", "currentPressed", "previousTime", "d", "(JJJZJJZLandroidx/compose/ui/input/pointer/d;I)Landroidx/compose/ui/input/pointer/f0;", "f", "(JJJZJJZIJ)Landroidx/compose/ui/input/pointer/f0;", "b", "(JJJZJJZLandroidx/compose/ui/input/pointer/d;IJ)Landroidx/compose/ui/input/pointer/f0;", "j", "(JJJZFJJZIJ)Landroidx/compose/ui/input/pointer/f0;", "h", "(JJJZJJZILjava/util/List;J)Landroidx/compose/ui/input/pointer/f0;", "n", "(JJJZFJJZILjava/util/List;J)Landroidx/compose/ui/input/pointer/f0;", "l", "(JJJZFJJZILjava/util/List;JFJ)Landroidx/compose/ui/input/pointer/f0;", "", "toString", "()Ljava/lang/String;", "J", "u", "()J", "H", "c", "x", "Z", "z", "()Z", "e", "F", "A", "()F", "D", "g", "B", "C", "i", "I", "G", "()I", "k", "E", "w", "m", "Ljava/util/List;", "_historical", "v", "M", "(J)V", "o", "s", "L", "(Z)V", "downChange", "p", "y", "N", "positionChange", "q", "Landroidx/compose/ui/input/pointer/f0;", "r", "()Landroidx/compose/ui/input/pointer/f0;", "K", "(Landroidx/compose/ui/input/pointer/f0;)V", "consumedDelegate", "Landroidx/compose/ui/input/pointer/d;", "_consumed", "()Landroidx/compose/ui/input/pointer/d;", "t", "()Ljava/util/List;", "isConsumed", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class f0 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f33845s = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f33846a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f33847b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f33848c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f33849d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f33850e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f33851f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f33852g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f33853h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f33854i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final long f33855j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final float f33856k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final long f33857l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.m
    private List<e> f33858m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f33859n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f33860o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f33861p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.m
    private f0 f33862q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.m
    private d f33863r;

    public /* synthetic */ f0(long j10, long j11, long j12, boolean z10, float f10, long j13, long j14, boolean z11, boolean z12, int i10, long j15, float f11, long j16, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, j12, z10, f10, j13, j14, z11, z12, i10, j15, f11, j16);
    }

    private static /* synthetic */ void I() {
    }

    public static /* synthetic */ f0 c(f0 f0Var, long j10, long j11, long j12, boolean z10, long j13, long j14, boolean z11, d dVar, int i10, long j15, int i11, Object obj) {
        long j16;
        long j17 = (i11 & 1) != 0 ? f0Var.f33846a : j10;
        long j18 = (i11 & 2) != 0 ? f0Var.f33847b : j11;
        long j19 = (i11 & 4) != 0 ? f0Var.f33848c : j12;
        boolean z12 = (i11 & 8) != 0 ? f0Var.f33849d : z10;
        long j20 = (i11 & 16) != 0 ? f0Var.f33851f : j13;
        long j21 = (i11 & 32) != 0 ? f0Var.f33852g : j14;
        boolean z13 = (i11 & 64) != 0 ? f0Var.f33853h : z11;
        int i12 = (i11 & 256) != 0 ? f0Var.f33854i : i10;
        if ((i11 & 512) != 0) {
            j16 = f0Var.f33855j;
            j17 = j17;
        } else {
            j16 = j15;
        }
        return f0Var.b(j17, j18, j19, z12, j20, j21, z13, dVar, i12, j16);
    }

    public static /* synthetic */ f0 g(f0 f0Var, long j10, long j11, long j12, boolean z10, long j13, long j14, boolean z11, int i10, long j15, int i11, Object obj) {
        long j16;
        long j17;
        long j18 = (i11 & 1) != 0 ? f0Var.f33846a : j10;
        long j19 = (i11 & 2) != 0 ? f0Var.f33847b : j11;
        long j20 = (i11 & 4) != 0 ? f0Var.f33848c : j12;
        boolean z12 = (i11 & 8) != 0 ? f0Var.f33849d : z10;
        long j21 = (i11 & 16) != 0 ? f0Var.f33851f : j13;
        long j22 = (i11 & 32) != 0 ? f0Var.f33852g : j14;
        boolean z13 = (i11 & 64) != 0 ? f0Var.f33853h : z11;
        int i12 = (i11 & 128) != 0 ? f0Var.f33854i : i10;
        if ((i11 & 256) != 0) {
            j16 = f0Var.f33855j;
            j17 = j18;
        } else {
            j16 = j15;
            j17 = j18;
        }
        return f0Var.f(j17, j19, j20, z12, j21, j22, z13, i12, j16);
    }

    public static /* synthetic */ f0 i(f0 f0Var, long j10, long j11, long j12, boolean z10, long j13, long j14, boolean z11, int i10, List list, long j15, int i11, Object obj) {
        long j16;
        long j17 = (i11 & 1) != 0 ? f0Var.f33846a : j10;
        long j18 = (i11 & 2) != 0 ? f0Var.f33847b : j11;
        long j19 = (i11 & 4) != 0 ? f0Var.f33848c : j12;
        boolean z12 = (i11 & 8) != 0 ? f0Var.f33849d : z10;
        long j20 = (i11 & 16) != 0 ? f0Var.f33851f : j13;
        long j21 = (i11 & 32) != 0 ? f0Var.f33852g : j14;
        boolean z13 = (i11 & 64) != 0 ? f0Var.f33853h : z11;
        int i12 = (i11 & 128) != 0 ? f0Var.f33854i : i10;
        if ((i11 & 512) != 0) {
            j16 = f0Var.f33855j;
            j17 = j17;
        } else {
            j16 = j15;
        }
        return f0Var.h(j17, j18, j19, z12, j20, j21, z13, i12, list, j16);
    }

    public static /* synthetic */ f0 k(f0 f0Var, long j10, long j11, long j12, boolean z10, float f10, long j13, long j14, boolean z11, int i10, long j15, int i11, Object obj) {
        long j16;
        long j17;
        long j18 = (i11 & 1) != 0 ? f0Var.f33846a : j10;
        long j19 = (i11 & 2) != 0 ? f0Var.f33847b : j11;
        long j20 = (i11 & 4) != 0 ? f0Var.f33848c : j12;
        boolean z12 = (i11 & 8) != 0 ? f0Var.f33849d : z10;
        float f11 = (i11 & 16) != 0 ? f0Var.f33850e : f10;
        long j21 = (i11 & 32) != 0 ? f0Var.f33851f : j13;
        long j22 = (i11 & 64) != 0 ? f0Var.f33852g : j14;
        boolean z13 = (i11 & 128) != 0 ? f0Var.f33853h : z11;
        int i12 = (i11 & 256) != 0 ? f0Var.f33854i : i10;
        if ((i11 & 512) != 0) {
            j16 = f0Var.f33855j;
            j17 = j18;
        } else {
            j16 = j15;
            j17 = j18;
        }
        return f0Var.j(j17, j19, j20, z12, f11, j21, j22, z13, i12, j16);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ f0 m(f0 f0Var, long j10, long j11, long j12, boolean z10, float f10, long j13, long j14, boolean z11, int i10, List list, long j15, float f11, long j16, int i11, Object obj) {
        long j17;
        float f12;
        long j18 = (i11 & 1) != 0 ? f0Var.f33846a : j10;
        long j19 = (i11 & 2) != 0 ? f0Var.f33847b : j11;
        long j20 = (i11 & 4) != 0 ? f0Var.f33848c : j12;
        boolean z12 = (i11 & 8) != 0 ? f0Var.f33849d : z10;
        float f13 = (i11 & 16) != 0 ? f0Var.f33850e : f10;
        long j21 = (i11 & 32) != 0 ? f0Var.f33851f : j13;
        long j22 = (i11 & 64) != 0 ? f0Var.f33852g : j14;
        boolean z13 = (i11 & 128) != 0 ? f0Var.f33853h : z11;
        int i12 = (i11 & 256) != 0 ? f0Var.f33854i : i10;
        long j23 = j18;
        List listT = (i11 & 512) != 0 ? f0Var.t() : list;
        long j24 = (i11 & 1024) != 0 ? f0Var.f33855j : j15;
        float f14 = (i11 & 2048) != 0 ? f0Var.f33856k : f11;
        if ((i11 & 4096) != 0) {
            f12 = f14;
            j17 = f0Var.f33857l;
        } else {
            j17 = j16;
            f12 = f14;
        }
        return f0Var.l(j23, j19, j20, z12, f13, j21, j22, z13, i12, listT, j24, f12, j17);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ f0 o(f0 f0Var, long j10, long j11, long j12, boolean z10, float f10, long j13, long j14, boolean z11, int i10, List list, long j15, int i11, Object obj) {
        long j16;
        List list2;
        long j17 = (i11 & 1) != 0 ? f0Var.f33846a : j10;
        long j18 = (i11 & 2) != 0 ? f0Var.f33847b : j11;
        long j19 = (i11 & 4) != 0 ? f0Var.f33848c : j12;
        boolean z12 = (i11 & 8) != 0 ? f0Var.f33849d : z10;
        float f11 = (i11 & 16) != 0 ? f0Var.f33850e : f10;
        long j20 = (i11 & 32) != 0 ? f0Var.f33851f : j13;
        long j21 = (i11 & 64) != 0 ? f0Var.f33852g : j14;
        boolean z13 = (i11 & 128) != 0 ? f0Var.f33853h : z11;
        int i12 = (i11 & 256) != 0 ? f0Var.f33854i : i10;
        long j22 = j17;
        List listT = (i11 & 512) != 0 ? f0Var.t() : list;
        if ((i11 & 1024) != 0) {
            list2 = listT;
            j16 = f0Var.f33855j;
        } else {
            j16 = j15;
            list2 = listT;
        }
        return f0Var.n(j22, j18, j19, z12, f11, j20, j21, z13, i12, list2, j16);
    }

    @Deprecated(message = "use isConsumed and consume() pair of methods instead")
    public static /* synthetic */ void q() {
    }

    public final float A() {
        return this.f33850e;
    }

    public final long B() {
        return this.f33852g;
    }

    public final boolean C() {
        return this.f33853h;
    }

    public final long D() {
        return this.f33851f;
    }

    public final float E() {
        return this.f33856k;
    }

    public final long F() {
        return this.f33855j;
    }

    public final int G() {
        return this.f33854i;
    }

    public final long H() {
        return this.f33847b;
    }

    public final boolean J() {
        f0 f0Var = this.f33862q;
        return f0Var != null ? f0Var.J() : this.f33860o || this.f33861p;
    }

    public final void K(@qd.m f0 f0Var) {
        this.f33862q = f0Var;
    }

    public final void L(boolean z10) {
        this.f33860o = z10;
    }

    public final void M(long j10) {
        this.f33859n = j10;
    }

    public final void N(boolean z10) {
        this.f33861p = z10;
    }

    public final void a() {
        f0 f0Var = this.f33862q;
        if (f0Var == null) {
            this.f33860o = true;
            this.f33861p = true;
        } else if (f0Var != null) {
            f0Var.a();
        }
    }

    @Deprecated(message = "Partial consumption has been deprecated. Use copy() instead without `consumed` parameter to create a shallow copy or a constructor to create a new PointerInputChange", replaceWith = @ReplaceWith(expression = "copy(id, currentTime, currentPosition, currentPressed, previousTime, previousPosition, previousPressed, type, scrollDelta)", imports = {}))
    @qd.l
    public final f0 b(long j10, long j11, long j12, boolean z10, long j13, long j14, boolean z11, @qd.l d dVar, int i10, long j15) {
        f0 f0Var = new f0(j10, j11, j12, z10, this.f33850e, j13, j14, z11, dVar.a() || dVar.c(), i10, t(), j15, this.f33856k, this.f33857l, this.f33859n);
        f0Var.f33861p = this.f33861p;
        f0Var.f33860o = this.f33860o;
        return f0Var;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Use another copy() method with scrollDelta parameter instead", replaceWith = @ReplaceWith(expression = "copy(id,currentTime, currentPosition, currentPressed, previousTime,previousPosition, previousPressed, consumed, type, this.scrollDelta)", imports = {}))
    public final /* synthetic */ f0 d(long j10, long j11, long j12, boolean z10, long j13, long j14, boolean z11, d dVar, int i10) {
        f0 f0Var = new f0(j10, j11, j12, z10, this.f33850e, j13, j14, z11, dVar.a() || dVar.c(), i10, t(), this.f33855j, this.f33856k, this.f33857l, this.f33859n);
        f0Var.f33861p = this.f33861p;
        f0Var.f33860o = this.f33860o;
        return f0Var;
    }

    @qd.l
    public final f0 f(long j10, long j11, long j12, boolean z10, long j13, long j14, boolean z11, int i10, long j15) {
        f0 f0VarN = n(j10, j11, j12, z10, this.f33850e, j13, j14, z11, i10, t(), j15);
        f0 f0Var = this.f33862q;
        if (f0Var == null) {
            f0Var = this;
        }
        f0VarN.f33862q = f0Var;
        return f0VarN;
    }

    @qd.l
    @androidx.compose.ui.q
    public final f0 h(long j10, long j11, long j12, boolean z10, long j13, long j14, boolean z11, int i10, @qd.l List<e> list, long j15) {
        f0 f0VarN = n(j10, j11, j12, z10, this.f33850e, j13, j14, z11, i10, list, j15);
        f0 f0Var = this.f33862q;
        if (f0Var == null) {
            f0Var = this;
        }
        f0VarN.f33862q = f0Var;
        return f0VarN;
    }

    @qd.l
    public final f0 j(long j10, long j11, long j12, boolean z10, float f10, long j13, long j14, boolean z11, int i10, long j15) {
        f0 f0Var = new f0(j10, j11, j12, z10, f10, j13, j14, z11, false, i10, t(), j15, this.f33856k, this.f33857l, this.f33859n);
        f0 f0Var2 = this.f33862q;
        if (f0Var2 == null) {
            f0Var2 = this;
        }
        f0Var.f33862q = f0Var2;
        return f0Var;
    }

    @qd.l
    public final f0 l(long j10, long j11, long j12, boolean z10, float f10, long j13, long j14, boolean z11, int i10, @qd.l List<e> list, long j15, float f11, long j16) {
        f0 f0Var = new f0(j10, j11, j12, z10, f10, j13, j14, z11, false, i10, list, j15, f11, j16, this.f33859n);
        f0 f0Var2 = this.f33862q;
        if (f0Var2 == null) {
            f0Var2 = this;
        }
        f0Var.f33862q = f0Var2;
        return f0Var;
    }

    @qd.l
    public final f0 n(long j10, long j11, long j12, boolean z10, float f10, long j13, long j14, boolean z11, int i10, @qd.l List<e> list, long j15) {
        f0 f0Var = new f0(j10, j11, j12, z10, f10, j13, j14, z11, false, i10, list, j15, this.f33856k, this.f33857l, this.f33859n);
        f0 f0Var2 = this.f33862q;
        if (f0Var2 == null) {
            f0Var2 = this;
        }
        f0Var.f33862q = f0Var2;
        return f0Var;
    }

    @qd.l
    public final d p() {
        if (this.f33863r == null) {
            this.f33863r = new d(this);
        }
        d dVar = this.f33863r;
        Intrinsics.m(dVar);
        return dVar;
    }

    @qd.m
    public final f0 r() {
        return this.f33862q;
    }

    public final boolean s() {
        return this.f33860o;
    }

    @qd.l
    public final List<e> t() {
        List<e> list = this.f33858m;
        return list == null ? EmptyList.f107855a : list;
    }

    @qd.l
    public String toString() {
        return "PointerInputChange(id=" + ((Object) e0.g(this.f33846a)) + ", uptimeMillis=" + this.f33847b + ", position=" + ((Object) o0.g.z(this.f33848c)) + ", pressed=" + this.f33849d + ", pressure=" + this.f33850e + ", previousUptimeMillis=" + this.f33851f + ", previousPosition=" + ((Object) o0.g.z(this.f33852g)) + ", previousPressed=" + this.f33853h + ", isConsumed=" + J() + ", type=" + ((Object) t0.k(this.f33854i)) + ", historical=" + t() + ", scrollDelta=" + ((Object) o0.g.z(this.f33855j)) + ", scaleFactor=" + this.f33856k + ", panOffset=" + ((Object) o0.g.z(this.f33857l)) + ')';
    }

    public final long u() {
        return this.f33846a;
    }

    public final long v() {
        return this.f33859n;
    }

    public final long w() {
        return this.f33857l;
    }

    public final long x() {
        return this.f33848c;
    }

    public final boolean y() {
        return this.f33861p;
    }

    public final boolean z() {
        return this.f33849d;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility")
    public /* synthetic */ f0(long j10, long j11, long j12, boolean z10, float f10, long j13, long j14, boolean z11, boolean z12, int i10, long j15, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, j12, z10, f10, j13, j14, z11, z12, i10, j15);
    }

    private f0(long j10, long j11, long j12, boolean z10, float f10, long j13, long j14, boolean z11, boolean z12, int i10, List<e> list, long j15, float f11, long j16, long j17) {
        this(j10, j11, j12, z10, f10, j13, j14, z11, z12, i10, j15, f11, j16);
        this.f33858m = list;
        this.f33859n = j17;
    }

    public /* synthetic */ f0(long j10, long j11, long j12, boolean z10, float f10, long j13, long j14, boolean z11, boolean z12, int i10, List list, long j15, float f11, long j16, long j17, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, j12, z10, f10, j13, j14, z11, z12, i10, (List<e>) list, j15, f11, j16, j17);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Use another constructor with `scrollDelta` and without `ConsumedData` instead", replaceWith = @ReplaceWith(expression = "this(id, uptimeMillis, position, pressed, previousUptimeMillis, previousPosition, previousPressed, consumed.downChange || consumed.positionChange, type, Offset.Zero)", imports = {}))
    public /* synthetic */ f0(long j10, long j11, long j12, boolean z10, long j13, long j14, boolean z11, d dVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, j12, z10, j13, j14, z11, dVar, i10);
    }

    private f0(long j10, long j11, long j12, boolean z10, long j13, long j14, boolean z11, boolean z12, int i10, long j15, float f10, long j16) {
        this(j10, j11, j12, z10, 1.0f, j13, j14, z11, z12, i10, j15, f10, j16);
    }

    public /* synthetic */ f0(long j10, long j11, long j12, boolean z10, long j13, long j14, boolean z11, boolean z12, int i10, long j15, float f10, long j16, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, j12, z10, j13, j14, z11, z12, i10, j15, f10, j16);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility")
    public /* synthetic */ f0(long j10, long j11, long j12, boolean z10, long j13, long j14, boolean z11, boolean z12, int i10, long j15, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, j12, z10, j13, j14, z11, z12, i10, j15);
    }

    private f0(long j10, long j11, long j12, boolean z10, float f10, long j13, long j14, boolean z11, boolean z12, int i10, long j15, float f11, long j16) {
        this.f33846a = j10;
        this.f33847b = j11;
        this.f33848c = j12;
        this.f33849d = z10;
        this.f33850e = f10;
        this.f33851f = j13;
        this.f33852g = j14;
        this.f33853h = z11;
        this.f33854i = i10;
        this.f33855j = j15;
        this.f33856k = f11;
        this.f33857l = j16;
        o0.g.f114490b.getClass();
        this.f33859n = o0.g.f114491c;
        this.f33860o = z12;
        this.f33861p = z12;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public f0(long j10, long j11, long j12, boolean z10, float f10, long j13, long j14, boolean z11, boolean z12, int i10, long j15, float f11, long j16, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        int i12;
        long j17;
        long j18;
        if ((i11 & 512) != 0) {
            t0.f33964b.getClass();
            i12 = t0.f33966d;
        } else {
            i12 = i10;
        }
        if ((i11 & 1024) != 0) {
            o0.g.f114490b.getClass();
            j17 = o0.g.f114491c;
        } else {
            j17 = j15;
        }
        float f12 = (i11 & 2048) != 0 ? 1.0f : f11;
        if ((i11 & 4096) != 0) {
            o0.g.f114490b.getClass();
            j18 = o0.g.f114491c;
        } else {
            j18 = j16;
        }
        this(j10, j11, j12, z10, f10, j13, j14, z11, z12, i12, j17, f12, j18);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public f0(long j10, long j11, long j12, boolean z10, long j13, long j14, boolean z11, boolean z12, int i10, long j15, float f10, long j16, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        int i12;
        long j17;
        long j18;
        if ((i11 & 256) != 0) {
            t0.f33964b.getClass();
            i12 = t0.f33966d;
        } else {
            i12 = i10;
        }
        if ((i11 & 512) != 0) {
            o0.g.f114490b.getClass();
            j17 = o0.g.f114491c;
        } else {
            j17 = j15;
        }
        float f11 = (i11 & 1024) != 0 ? 1.0f : f10;
        if ((i11 & 2048) != 0) {
            o0.g.f114490b.getClass();
            j18 = o0.g.f114491c;
        } else {
            j18 = j16;
        }
        this(j10, j11, j12, z10, j13, j14, z11, z12, i12, j17, f11, j18);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public f0(long j10, long j11, long j12, boolean z10, float f10, long j13, long j14, boolean z11, boolean z12, int i10, long j15, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        int i12;
        long j16;
        if ((i11 & 512) != 0) {
            t0.f33964b.getClass();
            i12 = t0.f33966d;
        } else {
            i12 = i10;
        }
        if ((i11 & 1024) != 0) {
            o0.g.f114490b.getClass();
            j16 = o0.g.f114491c;
        } else {
            j16 = j15;
        }
        this(j10, j11, j12, z10, f10, j13, j14, z11, z12, i12, j16);
    }

    private f0(long j10, long j11, long j12, boolean z10, float f10, long j13, long j14, boolean z11, boolean z12, int i10, long j15) {
        this(j10, j11, j12, z10, f10, j13, j14, z11, z12, i10, j15, 0.0f, 0L, 6144, (DefaultConstructorMarker) null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public f0(long j10, long j11, long j12, boolean z10, long j13, long j14, boolean z11, boolean z12, int i10, long j15, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        int i12;
        long j16;
        if ((i11 & 256) != 0) {
            t0.f33964b.getClass();
            i12 = t0.f33966d;
        } else {
            i12 = i10;
        }
        if ((i11 & 512) != 0) {
            o0.g.f114490b.getClass();
            j16 = o0.g.f114491c;
        } else {
            j16 = j15;
        }
        this(j10, j11, j12, z10, j13, j14, z11, z12, i12, j16);
    }

    private f0(long j10, long j11, long j12, boolean z10, long j13, long j14, boolean z11, boolean z12, int i10, long j15) {
        this(j10, j11, j12, z10, j13, j14, z11, z12, i10, j15, 0.0f, 0L, 3072, (DefaultConstructorMarker) null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public f0(long j10, long j11, long j12, boolean z10, long j13, long j14, boolean z11, d dVar, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        int i12;
        if ((i11 & 256) != 0) {
            t0.f33964b.getClass();
            i12 = t0.f33966d;
        } else {
            i12 = i10;
        }
        this(j10, j11, j12, z10, j13, j14, z11, dVar, i12);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    private f0(long j10, long j11, long j12, boolean z10, long j13, long j14, boolean z11, d dVar, int i10) {
        boolean z12 = dVar.a() || dVar.c();
        o0.g.f114490b.getClass();
        this(j10, j11, j12, z10, 1.0f, j13, j14, z11, z12, i10, o0.g.f114491c, 0.0f, 0L, 6144, (DefaultConstructorMarker) null);
    }
}