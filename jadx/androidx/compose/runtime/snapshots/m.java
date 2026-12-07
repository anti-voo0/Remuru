package androidx.compose.runtime.snapshots;

import androidx.collection.s2;
import androidx.compose.runtime.c3;
import androidx.compose.runtime.snapshots.m;
import androidx.compose.runtime.z5;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Snapshot.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b.\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \u00192\u00020\u0001:\u00011B\u001d\b\u0004\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bB\u0019\b\u0015\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0011\u001a\u00020\u00002\u0016\b\u0002\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\f\u0018\u00010\u000fH&¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b\u0014\u0010\u0015J$\u0010\u0019\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00162\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u0017H\u0086\b¢\u0006\u0004\b\u0019\u0010\u001aJ\u0011\u0010\u001b\u001a\u0004\u0018\u00010\u0000H\u0011¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001e\u001a\u00020\f2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0000H\u0011¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b \u0010\u001cJ\u0017\u0010\"\u001a\u00020\f2\b\u0010!\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\"\u0010\u001fJ\u0017\u0010#\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u0000H ¢\u0006\u0004\b#\u0010\u001fJ\u0017\u0010$\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u0000H ¢\u0006\u0004\b$\u0010\u001fJ\u0017\u0010'\u001a\u00020\f2\u0006\u0010&\u001a\u00020%H ¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\fH ¢\u0006\u0004\b)\u0010\u000eJ\u000f\u0010*\u001a\u00020\fH\u0000¢\u0006\u0004\b*\u0010\u000eJ\u000f\u0010+\u001a\u00020\fH\u0010¢\u0006\u0004\b+\u0010\u000eJ\u000f\u0010,\u001a\u00020\fH\u0010¢\u0006\u0004\b,\u0010\u000eJ\u000f\u0010-\u001a\u00020\fH\u0000¢\u0006\u0004\b-\u0010\u000eJ\u000f\u0010.\u001a\u00020\fH\u0000¢\u0006\u0004\b.\u0010\u000eJ\u000f\u0010/\u001a\u00020\tH\u0000¢\u0006\u0004\b/\u00100R\"\u0010\u0006\u001a\u00020\u00058\u0010@\u0010X\u0090\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R2\u0010\u0004\u001a\u00060\u0002j\u0002`\u00032\n\u00107\u001a\u00060\u0002j\u0002`\u00038\u0016@PX\u0096\u000e¢\u0006\u0012\n\u0004\b*\u0010 \u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\"\u0010@\u001a\u00020\u00138\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b+\u0010<\u001a\u0004\b=\u0010\u0015\"\u0004\b>\u0010?R\u001c\u0010B\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\b\r\u0010/\u0012\u0004\bA\u0010\u000eR\u001a\u0010\n\u001a\u00020\t8VX\u0097\u0004¢\u0006\f\u0012\u0004\bD\u0010\u000e\u001a\u0004\bC\u00100R(\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\f\u0018\u00010\u000f8 X¡\u0004¢\u0006\f\u0012\u0004\bG\u0010\u000e\u001a\u0004\bE\u0010FR$\u0010K\u001a\u00020\t2\u0006\u00107\u001a\u00020\t8P@PX\u0090\u000e¢\u0006\f\u001a\u0004\bH\u00100\"\u0004\bI\u0010JR\u0014\u0010M\u001a\u00020\u00008&X¦\u0004¢\u0006\u0006\u001a\u0004\bL\u0010\u001cR\u0014\u0010O\u001a\u00020\u00138&X¦\u0004¢\u0006\u0006\u001a\u0004\bN\u0010\u0015R\u0015\u0010Q\u001a\u00020\u00138À\u0002X\u0080\u0004¢\u0006\u0006\u001a\u0004\bP\u0010\u0015R\"\u0010S\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\f\u0018\u00010\u000f8 X \u0004¢\u0006\u0006\u001a\u0004\bR\u0010FR\u001c\u0010W\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010T8 X \u0004¢\u0006\u0006\u001a\u0004\bU\u0010V\u0082\u0001\u0004XYZ[¨\u0006\\"}, d2 = {"Landroidx/compose/runtime/snapshots/m;", "", "", "Landroidx/compose/runtime/snapshots/SnapshotId;", "snapshotId", "Landroidx/compose/runtime/snapshots/u;", "invalid", "<init>", "(JLandroidx/compose/runtime/snapshots/u;)V", "", "id", "(ILandroidx/compose/runtime/snapshots/u;)V", "", "d", "()V", "Lkotlin/Function1;", "readObserver", "G", "(Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/snapshots/m;", "", "s", "()Z", "T", "Lkotlin/Function0;", "block", "e", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "u", "()Landroidx/compose/runtime/snapshots/m;", "snapshot", "B", "(Landroidx/compose/runtime/snapshots/m;)V", "J", "oldSnapshot", "K", "v", "w", "Landroidx/compose/runtime/snapshots/c1;", "state", "y", "(Landroidx/compose/runtime/snapshots/c1;)V", "x", "b", "c", "A", "L", "z", "I", "()I", "a", "Landroidx/compose/runtime/snapshots/u;", "i", "()Landroidx/compose/runtime/snapshots/u;", "D", "(Landroidx/compose/runtime/snapshots/u;)V", "value", "p", "()J", "E", "(J)V", "Z", "f", "C", "(Z)V", "disposed", "k", "pinningTrackingHandle", "g", "h", "l", "()Lkotlin/jvm/functions/Function1;", "m", "q", "F", "(I)V", "writeCount", "o", "root", "n", "readOnly", "t", "isPinned", "r", "writeObserver", "Landroidx/collection/s2;", "j", "()Landroidx/collection/s2;", "modified", "Landroidx/compose/runtime/snapshots/e;", "Landroidx/compose/runtime/snapshots/g;", "Landroidx/compose/runtime/snapshots/j;", "Landroidx/compose/runtime/snapshots/j1;", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nSnapshot.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot\n+ 2 SnapshotId.jvmAndAndroid.kt\nandroidx/compose/runtime/snapshots/SnapshotId_jvmKt\n+ 3 Snapshot.kt\nandroidx/compose/runtime/snapshots/SnapshotKt\n+ 4 Synchronization.android.kt\nandroidx/compose/runtime/platform/Synchronization_androidKt\n+ 5 Preconditions.kt\nandroidx/compose/runtime/PreconditionsKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2541:1\n47#2:2542\n1941#3:2543\n1941#3:2549\n33#4:2544\n33#4:2550\n49#5,4:2545\n34#5,4:2551\n1#6:2555\n*S KotlinDebug\n*F\n+ 1 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot\n*L\n82#1:2542\n114#1:2543\n246#1:2549\n114#1:2544\n246#1:2550\n191#1:2545,4\n275#1:2551,4\n*E\n"})
public abstract class m {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    public static final a f31262e = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f31263f = 8;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f31264g = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private u f31265a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f31266b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f31267c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f31268d;

    /* JADX INFO: compiled from: Snapshot.kt */
    @Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\b\u001a\u00020\u00072\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ=\u0010\f\u001a\u00020\u000b2\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\f\u0010\rJ$\u0010\u0011\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u000e2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000fH\u0086\b¢\u0006\u0004\b\u0011\u0010\u0012J$\u0010\u0014\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00132\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000fH\u0086\b¢\u0006\u0004\b\u0014\u0010\u0012JQ\u0010\u0015\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u000e2\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f¢\u0006\u0004\b\u0015\u0010\u0016JV\u0010\u0017\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u000e2\u0016\b\n\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0016\b\n\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u000e\b\b\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000fH\u0080\b¢\u0006\u0004\b\u0017\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0007H\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001b\u001a\u00020\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u0007H\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ7\u0010\u001f\u001a\u00020\u00052\b\u0010\u001a\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u001d\u001a\u00020\u00072\u0014\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0001¢\u0006\u0004\b\u001f\u0010 J6\u0010\"\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u000e2\u0011\u0010\u0010\u001a\r\u0012\u0004\u0012\u00028\u00000\u000f¢\u0006\u0002\b!H\u0086\b\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0004\b\"\u0010\u0012J-\u0010&\u001a\u00020%2\u001e\u0010\u001e\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010$\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00050#¢\u0006\u0004\b&\u0010'J!\u0010(\u001a\u00020%2\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b(\u0010)J\r\u0010*\u001a\u00020\u0005¢\u0006\u0004\b*\u0010\u0003J\r\u0010+\u001a\u00020\u0005¢\u0006\u0004\b+\u0010\u0003J\u000f\u0010-\u001a\u00020,H\u0007¢\u0006\u0004\b-\u0010.J\u0011\u0010/\u001a\u0004\u0018\u00010\u0007H\u0001¢\u0006\u0004\b/\u0010\u0019J\u0019\u00100\u001a\u00020\u00052\b\u0010\u001a\u001a\u0004\u0018\u00010\u0007H\u0001¢\u0006\u0004\b0\u00101R\u001a\u00102\u001a\u00020,8\u0006X\u0086T¢\u0006\f\n\u0004\b2\u00103\u0012\u0004\b4\u0010\u0003R\u001c\u00107\u001a\u0004\u0018\u00010\u00078@X\u0081\u0004¢\u0006\f\u0012\u0004\b6\u0010\u0003\u001a\u0004\b5\u0010\u0019R\u0019\u0010<\u001a\u000209*\u0002088Â\u0002X\u0082\u0004¢\u0006\u0006\u001a\u0004\b:\u0010;R\u0019\u0010<\u001a\u000209*\u00020=8Â\u0002X\u0082\u0004¢\u0006\u0006\u001a\u0004\b>\u0010?R\u0011\u0010A\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b@\u0010\u0019R\u0011\u0010D\u001a\u0002098F¢\u0006\u0006\u001a\u0004\bB\u0010CR\u0011\u0010F\u001a\u0002098F¢\u0006\u0006\u001a\u0004\bE\u0010C¨\u0006G"}, d2 = {"Landroidx/compose/runtime/snapshots/m$a;", "", "<init>", "()V", "Lkotlin/Function1;", "", "readObserver", "Landroidx/compose/runtime/snapshots/m;", "D", "(Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/snapshots/m;", "writeObserver", "Landroidx/compose/runtime/snapshots/e;", "B", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/snapshots/e;", "T", "Lkotlin/Function0;", "block", "j", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "R", "F", "o", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "q", "c", "()Landroidx/compose/runtime/snapshots/m;", "previous", "m", "(Landroidx/compose/runtime/snapshots/m;)Landroidx/compose/runtime/snapshots/m;", "nonObservable", "observer", "z", "(Landroidx/compose/runtime/snapshots/m;Landroidx/compose/runtime/snapshots/m;Lkotlin/jvm/functions/Function1;)V", "Landroidx/compose/runtime/p1;", "G", "Lkotlin/Function2;", "", "Landroidx/compose/runtime/snapshots/h;", "t", "(Lkotlin/jvm/functions/Function2;)Landroidx/compose/runtime/snapshots/h;", "v", "(Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/snapshots/h;", "n", "A", "", "s", "()I", "x", "y", "(Landroidx/compose/runtime/snapshots/m;)V", "PreexistingSnapshotId", "I", "i", "g", "h", "currentThreadSnapshot", "Landroidx/compose/runtime/snapshots/i1;", "", "d", "(Landroidx/compose/runtime/snapshots/i1;)Z", "canBeReused", "Landroidx/compose/runtime/snapshots/j1;", "e", "(Landroidx/compose/runtime/snapshots/j1;)Z", "f", "current", "l", "()Z", "isInSnapshot", "k", "isApplyObserverNotificationPending", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSnapshot.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n+ 2 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot\n+ 3 Snapshot.kt\nandroidx/compose/runtime/snapshots/SnapshotKt\n+ 4 Synchronization.android.kt\nandroidx/compose/runtime/platform/Synchronization_androidKt\n*L\n1#1,2541:1\n497#1,7:2547\n557#1:2554\n505#1,34:2555\n540#1:2594\n557#1:2595\n557#1:2601\n560#1:2602\n150#2,5:2542\n150#2,5:2589\n150#2,5:2596\n1941#3:2603\n1941#3:2605\n1941#3:2607\n1941#3:2609\n1941#3:2611\n33#4:2604\n33#4:2606\n33#4:2608\n33#4:2610\n33#4:2612\n*S KotlinDebug\n*F\n+ 1 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n*L\n487#1:2547,7\n487#1:2554\n487#1:2555,34\n487#1:2594\n503#1:2595\n565#1:2601\n569#1:2602\n457#1:2542,5\n487#1:2589,5\n538#1:2596,5\n634#1:2603\n655#1:2605\n689#1:2607\n635#1:2609\n658#1:2611\n634#1:2604\n655#1:2606\n689#1:2608\n635#1:2610\n658#1:2612\n*E\n"})
    public static final class a {
        private a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ e C(a aVar, Function1 function1, Function1 function12, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                function1 = null;
            }
            if ((i10 & 2) != 0) {
                function12 = null;
            }
            return aVar.B(function1, function12);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ m E(a aVar, Function1 function1, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                function1 = null;
            }
            return aVar.D(function1);
        }

        private final boolean d(i1 i1Var) {
            return i1Var.l0() == androidx.compose.runtime.internal.c1.a();
        }

        private final boolean e(j1 j1Var) {
            return j1Var.O() == androidx.compose.runtime.internal.c1.a();
        }

        @PublishedApi
        public static /* synthetic */ void h() {
        }

        public static /* synthetic */ void i() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Object p(a aVar, Function1 function1, Function1 function12, Function0 function0, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                function1 = null;
            }
            if ((i10 & 2) != 0) {
                function12 = null;
            }
            return aVar.o(function1, function12, function0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Object r(a aVar, Function1 function1, Function1 function12, Function0 function0, int i10, Object obj) {
            m i1Var;
            Function1 function13 = (i10 & 1) != 0 ? null : function1;
            Function1 function14 = (i10 & 2) != 0 ? null : function12;
            if (function13 == null && function14 == null) {
                return function0.invoke();
            }
            m mVar = (m) a0.f31170c.a();
            if (mVar instanceof i1) {
                i1 i1Var2 = (i1) mVar;
                if (i1Var2.l0() == androidx.compose.runtime.internal.c1.a()) {
                    Function1<Object, Unit> function1U = i1Var2.l();
                    Function1<Object, Unit> function1R = i1Var2.r();
                    try {
                        ((i1) mVar).o0(a0.T(function13, function1U, false, 4, null));
                        ((i1) mVar).p0(a0.V(function14, function1R));
                        return function0.invoke();
                    } finally {
                        i1Var2.o0(function1U);
                        i1Var2.p0(function1R);
                    }
                }
            }
            if (mVar == 0 || (mVar instanceof e)) {
                i1Var = new i1(mVar instanceof e ? (e) mVar : null, function13, function14, true, false);
            } else {
                if (function13 == null) {
                    return function0.invoke();
                }
                i1Var = mVar.G(function13);
            }
            try {
                m mVarU = i1Var.u();
                try {
                    Object objInvoke = function0.invoke();
                    i1Var.B(mVarU);
                    i1Var.d();
                    return objInvoke;
                } catch (Throwable th) {
                    i1Var.B(mVarU);
                    throw th;
                }
            } catch (Throwable th2) {
                i1Var.d();
                throw th2;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void u(Function2 function2) {
            synchronized (a0.O()) {
                a0.f31176i = CollectionsKt.v4(a0.f31176i, function2);
                Unit unit = Unit.f107790a;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void w(Function1 function1) {
            synchronized (a0.O()) {
                a0.f31177j = CollectionsKt.v4(a0.f31177j, function1);
                Unit unit = Unit.f107790a;
            }
            a0.F();
        }

        public final void A() {
            boolean zS;
            synchronized (a0.O()) {
                zS = a0.f31178k.s();
            }
            if (zS) {
                a0.F();
            }
        }

        @qd.l
        public final e B(@qd.m Function1<Object, Unit> function1, @qd.m Function1<Object, Unit> function12) {
            e eVarG0;
            m mVarL = a0.L();
            e eVar = mVarL instanceof e ? (e) mVarL : null;
            if (eVar == null || (eVarG0 = eVar.g0(function1, function12)) == null) {
                throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
            }
            return eVarG0;
        }

        @qd.l
        public final m D(@qd.m Function1<Object, Unit> function1) {
            return a0.L().G(function1);
        }

        public final <R> R F(@qd.l Function0<? extends R> function0) {
            e eVarC = C(this, null, null, 3, null);
            try {
                m mVarU = eVarC.u();
                try {
                    R rInvoke = function0.invoke();
                    eVarC.P().a();
                    return rInvoke;
                } finally {
                    eVarC.B(mVarU);
                }
            } finally {
            }
        }

        public final <T> T G(@qd.l Function0<? extends T> function0) {
            m mVarG = g();
            Function1<Object, Unit> function1L = mVarG != null ? mVarG.l() : null;
            m mVarM = m(mVarG);
            try {
                return function0.invoke();
            } finally {
                z(mVarG, mVarM, function1L);
            }
        }

        @qd.l
        @PublishedApi
        public final m c() {
            return a0.I((m) a0.f31170c.a(), null, false, 6, null);
        }

        @qd.l
        public final m f() {
            return a0.L();
        }

        @qd.m
        public final m g() {
            return (m) a0.f31170c.a();
        }

        public final <T> T j(@qd.l Function0<? extends T> function0) {
            m mVarX = x();
            try {
                return function0.invoke();
            } finally {
                y(mVarX);
            }
        }

        public final boolean k() {
            return a0.f31180m.get() > 0;
        }

        public final boolean l() {
            return a0.f31170c.a() != null;
        }

        @qd.l
        @PublishedApi
        public final m m(@qd.m m mVar) {
            if (mVar instanceof i1) {
                i1 i1Var = (i1) mVar;
                if (i1Var.l0() == androidx.compose.runtime.internal.c1.a()) {
                    i1Var.o0(null);
                    return mVar;
                }
            }
            if (mVar instanceof j1) {
                j1 j1Var = (j1) mVar;
                if (j1Var.O() == androidx.compose.runtime.internal.c1.a()) {
                    j1Var.S(null);
                    return mVar;
                }
            }
            m mVarI = a0.I(mVar, null, false, 6, null);
            mVarI.u();
            return mVarI;
        }

        public final void n() {
            a0.L().x();
        }

        public final <T> T o(@qd.m Function1<Object, Unit> function1, @qd.m Function1<Object, Unit> function12, @qd.l Function0<? extends T> function0) {
            m i1Var;
            if (function1 == null && function12 == null) {
                return function0.invoke();
            }
            m mVar = (m) a0.f31170c.a();
            if (mVar instanceof i1) {
                i1 i1Var2 = (i1) mVar;
                if (i1Var2.l0() == androidx.compose.runtime.internal.c1.a()) {
                    Function1<Object, Unit> function1U = i1Var2.l();
                    Function1<Object, Unit> function1R = i1Var2.r();
                    try {
                        ((i1) mVar).o0(a0.T(function1, function1U, false, 4, null));
                        ((i1) mVar).p0(a0.V(function12, function1R));
                        return function0.invoke();
                    } finally {
                        i1Var2.o0(function1U);
                        i1Var2.p0(function1R);
                    }
                }
            }
            if (mVar == null || (mVar instanceof e)) {
                i1Var = new i1(mVar instanceof e ? (e) mVar : null, function1, function12, true, false);
            } else {
                if (function1 == null) {
                    return function0.invoke();
                }
                i1Var = mVar.G(function1);
            }
            try {
                m mVarU = i1Var.u();
                try {
                    T tInvoke = function0.invoke();
                    i1Var.B(mVarU);
                    i1Var.d();
                    return tInvoke;
                } catch (Throwable th) {
                    i1Var.B(mVarU);
                    throw th;
                }
            } catch (Throwable th2) {
                i1Var.d();
                throw th2;
            }
        }

        public final <T> T q(@qd.m Function1<Object, Unit> function1, @qd.m Function1<Object, Unit> function12, @qd.l Function0<? extends T> function0) {
            m i1Var;
            if (function1 == null && function12 == null) {
                return function0.invoke();
            }
            m mVar = (m) a0.f31170c.a();
            if (mVar instanceof i1) {
                i1 i1Var2 = (i1) mVar;
                if (i1Var2.l0() == androidx.compose.runtime.internal.c1.a()) {
                    Function1<Object, Unit> function1U = i1Var2.l();
                    Function1<Object, Unit> function1R = i1Var2.r();
                    try {
                        ((i1) mVar).o0(a0.T(function1, function1U, false, 4, null));
                        ((i1) mVar).p0(a0.V(function12, function1R));
                        return function0.invoke();
                    } finally {
                        i1Var2.o0(function1U);
                        i1Var2.p0(function1R);
                    }
                }
            }
            if (mVar == null || (mVar instanceof e)) {
                i1Var = new i1(mVar instanceof e ? (e) mVar : null, function1, function12, true, false);
            } else {
                if (function1 == null) {
                    return function0.invoke();
                }
                i1Var = mVar.G(function1);
            }
            try {
                m mVarU = i1Var.u();
                try {
                    T tInvoke = function0.invoke();
                    i1Var.B(mVarU);
                    i1Var.d();
                    return tInvoke;
                } catch (Throwable th) {
                    i1Var.B(mVarU);
                    throw th;
                }
            } catch (Throwable th2) {
                i1Var.d();
                throw th2;
            }
        }

        @c3
        public final int s() {
            return CollectionsKt.a6(a0.f31172e).size();
        }

        @qd.l
        public final h t(@qd.l final Function2<? super Set<? extends Object>, ? super m, Unit> function2) {
            a0.E(a0.f31168a);
            synchronized (a0.O()) {
                a0.f31176i = CollectionsKt.J4(a0.f31176i, function2);
                Unit unit = Unit.f107790a;
            }
            return new h() { // from class: androidx.compose.runtime.snapshots.k
                @Override // androidx.compose.runtime.snapshots.h
                public final void dispose() {
                    m.a.u(function2);
                }
            };
        }

        @qd.l
        public final h v(@qd.l final Function1<Object, Unit> function1) {
            synchronized (a0.O()) {
                a0.f31177j = CollectionsKt.J4(a0.f31177j, function1);
                Unit unit = Unit.f107790a;
            }
            a0.F();
            return new h() { // from class: androidx.compose.runtime.snapshots.l
                @Override // androidx.compose.runtime.snapshots.h
                public final void dispose() {
                    m.a.w(function1);
                }
            };
        }

        @qd.m
        @PublishedApi
        public final m x() {
            m mVar = (m) a0.f31170c.a();
            if (mVar != null) {
                a0.f31170c.b(null);
            }
            return mVar;
        }

        @PublishedApi
        public final void y(@qd.m m mVar) {
            if (mVar != null) {
                a0.f31170c.b(mVar);
            }
        }

        @PublishedApi
        public final void z(@qd.m m mVar, @qd.l m mVar2, @qd.m Function1<Object, Unit> function1) {
            if (mVar != mVar2) {
                mVar2.B(mVar);
                mVar2.d();
            } else if (mVar instanceof i1) {
                ((i1) mVar).o0(function1);
            } else if (mVar instanceof j1) {
                ((j1) mVar).S(function1);
            } else {
                throw new IllegalStateException(("Non-transparent snapshot was reused: " + mVar).toString());
            }
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Use id: Long constructor instead")
    private m(int i10, u uVar) {
        this(i10, uVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ m H(m mVar, Function1 function1, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: takeNestedSnapshot");
        }
        if ((i10 & 1) != 0) {
            function1 = null;
        }
        return mVar.G(function1);
    }

    @Deprecated(message = "Use snapshotId instead", replaceWith = @ReplaceWith(expression = "snapshotId", imports = {}))
    public static /* synthetic */ void h() {
    }

    private static /* synthetic */ void k() {
    }

    @PublishedApi
    public static /* synthetic */ void m() {
    }

    public void A() {
        z();
    }

    @PublishedApi
    public void B(@qd.m m mVar) {
        a0.f31170c.b(mVar);
    }

    public final void C(boolean z10) {
        this.f31267c = z10;
    }

    public void D(@qd.l u uVar) {
        this.f31265a = uVar;
    }

    public void E(long j10) {
        this.f31266b = j10;
    }

    public void F(int i10) {
        throw new IllegalStateException("Updating write count is not supported for this snapshot");
    }

    @qd.l
    public abstract m G(@qd.m Function1<Object, Unit> function1);

    public final int I() {
        int i10 = this.f31268d;
        this.f31268d = -1;
        return i10;
    }

    @qd.m
    public final m J() {
        return u();
    }

    public final void K(@qd.m m mVar) {
        if (!(a0.f31170c.a() == this)) {
            z5.e("Cannot leave snapshot; " + this + " is not the current snapshot");
        }
        B(mVar);
    }

    public final void L() {
        if (this.f31267c) {
            z5.d("Cannot use a disposed snapshot");
        }
    }

    public final void b() {
        synchronized (a0.O()) {
            c();
            A();
            Unit unit = Unit.f107790a;
        }
    }

    public void c() {
        a0.f31172e = a0.f31172e.n(p());
    }

    public void d() {
        this.f31267c = true;
        synchronized (a0.O()) {
            z();
            Unit unit = Unit.f107790a;
        }
    }

    public final <T> T e(@qd.l Function0<? extends T> function0) {
        m mVarU = u();
        try {
            return function0.invoke();
        } finally {
            B(mVarU);
        }
    }

    public final boolean f() {
        return this.f31267c;
    }

    public int g() {
        return (int) p();
    }

    @qd.l
    public u i() {
        return this.f31265a;
    }

    @qd.m
    public abstract s2<c1> j();

    @qd.m
    public abstract Function1<Object, Unit> l();

    public abstract boolean n();

    @qd.l
    public abstract m o();

    public long p() {
        return this.f31266b;
    }

    public int q() {
        return 0;
    }

    @qd.m
    public abstract Function1<Object, Unit> r();

    public abstract boolean s();

    public final boolean t() {
        return this.f31268d >= 0;
    }

    @qd.m
    @PublishedApi
    public m u() {
        m mVar = (m) a0.f31170c.a();
        a0.f31170c.b(this);
        return mVar;
    }

    public abstract void v(@qd.l m mVar);

    public abstract void w(@qd.l m mVar);

    public abstract void x();

    public abstract void y(@qd.l c1 c1Var);

    public final void z() {
        int i10 = this.f31268d;
        if (i10 >= 0) {
            a0.k0(i10);
            this.f31268d = -1;
        }
    }

    public m(int i10, u uVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, uVar);
    }

    public /* synthetic */ m(long j10, u uVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, uVar);
    }

    private m(long j10, u uVar) {
        this.f31265a = uVar;
        this.f31266b = j10;
        this.f31268d = j10 != a0.f31169b ? a0.q0(j10, i()) : -1;
    }
}