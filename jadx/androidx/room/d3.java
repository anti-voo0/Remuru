package androidx.room;

import android.database.SQLException;
import androidx.room.v2;
import androidx.room.x0;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptySet;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.collections.builders.SetBuilder;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.apache.http.HttpStatus;

/* JADX INFO: compiled from: InvalidationTracker.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0000\u0018\u0000 ]2\u00020\u0001:\u0001;Bo\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00070\u0004\u0012\u000e\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0018\u0010\u0010\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u0007\u0012\u0004\u0012\u00020\u000f0\r¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\t2\u000e\u0010\u0013\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\tH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J \u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u000eH\u0082@¢\u0006\u0004\b\u0019\u0010\u001aJ \u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u000eH\u0082@¢\u0006\u0004\b\u001b\u0010\u001aJ\u0016\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0007H\u0082@¢\u0006\u0004\b\u001c\u0010\u001dJ\u001e\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00072\u0006\u0010\u0017\u001a\u00020\u0016H\u0082@¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010!\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020 ¢\u0006\u0004\b!\u0010\"J9\u0010(\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00070'2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00050\t2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\u000bH\u0000¢\u0006\u0004\b(\u0010)J1\u0010+\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\t\u0012\u0004\u0012\u00020$0*2\u000e\u0010\u0013\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\tH\u0000¢\u0006\u0004\b+\u0010,J\u0017\u0010-\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020$H\u0000¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020$H\u0000¢\u0006\u0004\b/\u0010.J\u0010\u00100\u001a\u00020\u000fH\u0080@¢\u0006\u0004\b0\u0010\u001dJ@\u00105\u001a\u00020\u000b2\u000e\u00101\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\t2\u000e\b\u0002\u00103\u001a\b\u0012\u0004\u0012\u00020\u000f022\u000e\b\u0002\u00104\u001a\b\u0012\u0004\u0012\u00020\u000f02H\u0080@¢\u0006\u0004\b5\u00106J/\u00107\u001a\u00020\u000f2\u000e\b\u0002\u00103\u001a\b\u0012\u0004\u0012\u00020\u000f022\u000e\b\u0002\u00104\u001a\b\u0012\u0004\u0012\u00020\u000f02H\u0000¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\u000fH\u0000¢\u0006\u0004\b9\u0010:R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R&\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00070\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010>R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR&\u0010\u0010\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u0007\u0012\u0004\u0012\u00020\u000f0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR \u0010E\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000e0\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010>R\u001a\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00050\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0014\u0010L\u001a\u00020I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0014\u0010P\u001a\u00020M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u0018\u0010U\u001a\u00060Qj\u0002`R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR(\u0010\\\u001a\b\u0012\u0004\u0012\u00020\u000b028\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bV\u0010W\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[¨\u0006^"}, d2 = {"Landroidx/room/d3;", "", "Landroidx/room/u1;", "database", "", "", "shadowTablesMap", "", "viewTables", "", "tableNames", "", "useTempTable", "Lkotlin/Function1;", "", "", "onInvalidatedTablesIds", "<init>", "(Landroidx/room/u1;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;ZLkotlin/jvm/functions/Function1;)V", "names", "F", "([Ljava/lang/String;)[Ljava/lang/String;", "Landroidx/room/b1;", "connection", "tableId", "H", "(Landroidx/room/b1;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "I", "s", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "n", "(Landroidx/room/b1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lu3/c;", "p", "(Lu3/c;)V", "resolvedTableNames", "", "tableIds", "emitInitialState", "Lkotlinx/coroutines/flow/i;", "q", "([Ljava/lang/String;[IZ)Lkotlinx/coroutines/flow/i;", "Lkotlin/Pair;", "K", "([Ljava/lang/String;)Lkotlin/Pair;", "u", "([I)Z", "v", "J", "tables", "Lkotlin/Function0;", "onRefreshScheduled", "onRefreshCompleted", "y", "([Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "C", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "E", "()V", "a", "Landroidx/room/u1;", "b", "Ljava/util/Map;", "c", "d", "Z", "e", "Lkotlin/jvm/functions/Function1;", "f", "tableIdLookup", "g", "[Ljava/lang/String;", "tablesNames", "Landroidx/room/x0;", "h", "Landroidx/room/x0;", "observedTableStates", "Landroidx/room/y0;", "i", "Landroidx/room/y0;", "observedTableVersions", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Landroidx/room/concurrent/AtomicBoolean;", "j", "Ljava/util/concurrent/atomic/AtomicBoolean;", "pendingRefresh", "k", "Lkotlin/jvm/functions/Function0;", "r", "()Lkotlin/jvm/functions/Function0;", "G", "(Lkotlin/jvm/functions/Function0;)V", "onAllowRefresh", "l", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInvalidationTracker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InvalidationTracker.kt\nandroidx/room/TriggerBasedInvalidationTracker\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 6 CloseBarrier.kt\nandroidx/room/concurrent/CloseBarrierKt\n*L\n1#1,640:1\n216#2,2:641\n13472#3:643\n13473#3:645\n12667#3,2:657\n1#4:644\n37#5:646\n36#5,3:647\n99#6,7:650\n99#6,5:659\n*S KotlinDebug\n*F\n+ 1 InvalidationTracker.kt\nandroidx/room/TriggerBasedInvalidationTracker\n*L\n191#1:641,2\n289#1:643\n289#1:645\n374#1:657,2\n293#1:646\n293#1:647,3\n305#1:650,7\n407#1:659,5\n*E\n"})
public final class d3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final u1 f62222a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Map<String, String> f62223b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final Map<String, Set<String>> f62224c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f62225d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final Function1<Set<Integer>, Unit> f62226e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final Map<String, Integer> f62227f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final String[] f62228g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final x0 f62229h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final y0 f62230i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private final AtomicBoolean f62231j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private Function0<Boolean> f62232k;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private static final String f62217p = "invalidated";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.l
    private static final String f62218q = "CREATE TEMP TABLE IF NOT EXISTS room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.l
    private static final String f62219r = "DROP TABLE IF EXISTS room_table_modification_log";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.l
    private static final String f62220s = "SELECT * FROM room_table_modification_log WHERE invalidated = 1";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.l
    private static final String f62221t = "UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.l
    private static final String f62215n = "room_table_modification_log";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.l
    private static final String f62216o = "table_id";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    public static final a f62213l = new a();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    private static final String[] f62214m = {"INSERT", "UPDATE", "DELETE"};

    /* JADX INFO: compiled from: InvalidationTracker.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\rR\u0014\u0010\u0011\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\rR\u0014\u0010\u0012\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\rR\u0014\u0010\u0013\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\r¨\u0006\u0014"}, d2 = {"Landroidx/room/d3$a;", "", "<init>", "()V", "", "tableName", "triggerType", "b", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "", "TRIGGERS", "[Ljava/lang/String;", "UPDATE_TABLE_NAME", "Ljava/lang/String;", "TABLE_ID_COLUMN_NAME", "INVALIDATED_COLUMN_NAME", "CREATE_TRACKING_TABLE_SQL", "DROP_TRACKING_TABLE_SQL", "SELECT_UPDATED_TABLES_SQL", "RESET_UPDATED_TABLES_SQL", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String b(String str, String str2) {
            return "room_table_modification_trigger_" + str + '_' + str2;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: InvalidationTracker.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.room.TriggerBasedInvalidationTracker", f = "InvalidationTracker.kt", i = {0, 1}, l = {445, 453}, m = "checkInvalidatedTables", n = {"connection", "invalidatedTableIds"}, s = {"L$0", "L$0"})
    static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f62233a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f62234b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f62236d;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f62234b = obj;
            this.f62236d |= Integer.MIN_VALUE;
            return d3.this.n(null, this);
        }
    }

    /* JADX INFO: compiled from: InvalidationTracker.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/flow/j;", "", "", "", "<anonymous>", "(Lkotlinx/coroutines/flow/j;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.room.TriggerBasedInvalidationTracker$createFlow$1", f = "InvalidationTracker.kt", i = {0, 1}, l = {239, 239, 243}, m = "invokeSuspend", n = {"$this$flow", "$this$flow"}, s = {"L$0", "L$0"})
    static final class c extends SuspendLambda implements Function2<kotlinx.coroutines.flow.j<? super Set<? extends String>>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f62237a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f62238b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int[] f62240d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f62241e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ String[] f62242f;

        /* JADX INFO: compiled from: InvalidationTracker.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.room.TriggerBasedInvalidationTracker$createFlow$1$1", f = "InvalidationTracker.kt", i = {}, l = {239}, m = "invokeSuspend", n = {}, s = {})
        static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f62243a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ d3 f62244b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(d3 d3Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f62244b = d3Var;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f62244b, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f62243a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    d3 d3Var = this.f62244b;
                    this.f62243a = 1;
                    if (d3Var.J(this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                }
                return Unit.f107790a;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
                return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX INFO: compiled from: InvalidationTracker.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nInvalidationTracker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InvalidationTracker.kt\nandroidx/room/TriggerBasedInvalidationTracker$createFlow$1$2\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,640:1\n3912#2:641\n4011#2:642\n13537#2,2:643\n4012#2,2:645\n13539#2:647\n4014#2:648\n*S KotlinDebug\n*F\n+ 1 InvalidationTracker.kt\nandroidx/room/TriggerBasedInvalidationTracker$createFlow$1$2\n*L\n251#1:641\n251#1:642\n251#1:643,2\n251#1:645,2\n251#1:647\n251#1:648\n*E\n"})
        static final class b<T> implements kotlinx.coroutines.flow.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Ref.ObjectRef<int[]> f62245a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ boolean f62246b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ kotlinx.coroutines.flow.j<Set<String>> f62247c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ String[] f62248d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ int[] f62249e;

            /* JADX INFO: compiled from: InvalidationTracker.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "androidx.room.TriggerBasedInvalidationTracker$createFlow$1$2", f = "InvalidationTracker.kt", i = {0, 1}, l = {247, 256}, m = "emit", n = {"newVersions", "newVersions"}, s = {"L$0", "L$0"})
            static final class a extends ContinuationImpl {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                Object f62250a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                /* synthetic */ Object f62251b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ b<T> f62252c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                int f62253d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                a(b<? super T> bVar, Continuation<? super a> continuation) {
                    super(continuation);
                    this.f62252c = bVar;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f62251b = obj;
                    this.f62253d |= Integer.MIN_VALUE;
                    return this.f62252c.emit(null, this);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            b(Ref.ObjectRef<int[]> objectRef, boolean z10, kotlinx.coroutines.flow.j<? super Set<String>> jVar, String[] strArr, int[] iArr) {
                this.f62245a = objectRef;
                this.f62246b = z10;
                this.f62247c = jVar;
                this.f62248d = strArr;
                this.f62249e = iArr;
            }

            /* JADX WARN: Code restructure failed: missing block: B:21:0x0054, code lost:
            
                if (r14.emit(r2, r0) == r1) goto L37;
             */
            /* JADX WARN: Code restructure failed: missing block: B:36:0x009a, code lost:
            
                if (r14.emit(r2, r0) == r1) goto L37;
             */
            /* JADX WARN: Code restructure failed: missing block: B:37:0x009c, code lost:
            
                return r1;
             */
            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // kotlinx.coroutines.flow.j
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object emit(int[] iArr, Continuation<? super Unit> continuation) {
                a aVar;
                Object obj;
                if (continuation instanceof a) {
                    aVar = (a) continuation;
                    int i10 = aVar.f62253d;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        aVar.f62253d = i10 - Integer.MIN_VALUE;
                    } else {
                        aVar = new a(this, continuation);
                    }
                }
                Object obj2 = aVar.f62251b;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i11 = aVar.f62253d;
                if (i11 == 0) {
                    ResultKt.n(obj2);
                    Ref.ObjectRef<int[]> objectRef = this.f62245a;
                    if (objectRef.f108336a == null) {
                        obj = iArr;
                        if (this.f62246b) {
                            kotlinx.coroutines.flow.j<Set<String>> jVar = this.f62247c;
                            Set<String> setEz = ArraysKt.Ez(this.f62248d);
                            aVar.f62250a = iArr;
                            aVar.f62253d = 1;
                            obj = iArr;
                        }
                    } else {
                        String[] strArr = this.f62248d;
                        int[] iArr2 = this.f62249e;
                        ArrayList arrayList = new ArrayList();
                        int length = strArr.length;
                        int i12 = 0;
                        int i13 = 0;
                        while (i12 < length) {
                            String str = strArr[i12];
                            int i14 = i13 + 1;
                            int[] iArr3 = objectRef.f108336a;
                            if (iArr3 == null) {
                                throw new IllegalStateException("Required value was null.");
                            }
                            int i15 = iArr2[i13];
                            if (iArr3[i15] != iArr[i15]) {
                                arrayList.add(str);
                            }
                            i12++;
                            i13 = i14;
                        }
                        obj = iArr;
                        if (!arrayList.isEmpty()) {
                            kotlinx.coroutines.flow.j<Set<String>> jVar2 = this.f62247c;
                            Set<String> setF6 = CollectionsKt.f6(arrayList);
                            aVar.f62250a = iArr;
                            aVar.f62253d = 2;
                            obj = iArr;
                        }
                    }
                } else {
                    if (i11 != 1 && i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Object obj3 = (T) ((int[]) aVar.f62250a);
                    ResultKt.n(obj2);
                    obj = obj3;
                }
                this.f62245a.f108336a = (T) obj;
                return Unit.f107790a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(int[] iArr, boolean z10, String[] strArr, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f62240d = iArr;
            this.f62241e = z10;
            this.f62242f = strArr;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = d3.this.new c(this.f62240d, this.f62241e, this.f62242f, continuation);
            cVar.f62238b = obj;
            return cVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x006c, code lost:
        
            if (kotlinx.coroutines.i.h((kotlin.coroutines.CoroutineContext) r12, r5, r11) == r0) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x0090, code lost:
        
            if (r12.a(r4, r11) != r0) goto L29;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            kotlinx.coroutines.flow.j jVar;
            kotlinx.coroutines.flow.j jVar2;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f62237a;
            try {
                if (i10 == 0) {
                    ResultKt.n(obj);
                    kotlinx.coroutines.flow.j jVar3 = (kotlinx.coroutines.flow.j) this.f62238b;
                    if (d3.this.f62229h.i(this.f62240d)) {
                        u1 u1Var = d3.this.f62222a;
                        this.f62238b = jVar3;
                        this.f62237a = 1;
                        Object objF = androidx.room.util.c.f(u1Var, false, this);
                        if (objF != coroutineSingletons) {
                            jVar2 = jVar3;
                            obj = objF;
                        }
                        return coroutineSingletons;
                    }
                    jVar = jVar3;
                    Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    y0 y0Var = d3.this.f62230i;
                    b bVar = new b(objectRef, this.f62241e, jVar, this.f62242f, this.f62240d);
                    this.f62238b = null;
                    this.f62237a = 3;
                } else if (i10 == 1) {
                    jVar2 = (kotlinx.coroutines.flow.j) this.f62238b;
                    ResultKt.n(obj);
                } else {
                    if (i10 != 2) {
                        if (i10 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.n(obj);
                        throw new KotlinNothingValueException();
                    }
                    jVar2 = (kotlinx.coroutines.flow.j) this.f62238b;
                    ResultKt.n(obj);
                    jVar = jVar2;
                    Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                    y0 y0Var2 = d3.this.f62230i;
                    b bVar2 = new b(objectRef2, this.f62241e, jVar, this.f62242f, this.f62240d);
                    this.f62238b = null;
                    this.f62237a = 3;
                }
                a aVar = new a(d3.this, null);
                this.f62238b = jVar2;
                this.f62237a = 2;
            } catch (Throwable th) {
                d3.this.f62229h.j(this.f62240d);
                throw th;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.flow.j<? super Set<String>> jVar, Continuation<? super Unit> continuation) {
            return ((c) create(jVar, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: InvalidationTracker.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.room.TriggerBasedInvalidationTracker", f = "InvalidationTracker.kt", i = {0}, l = {HttpStatus.SC_EXPECTATION_FAILED}, m = "notifyInvalidation", n = {"$this$ifNotClosed$iv"}, s = {"L$0"})
    static final class d extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f62254a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f62255b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f62257d;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f62255b = obj;
            this.f62257d |= Integer.MIN_VALUE;
            return d3.this.s(this);
        }
    }

    /* JADX INFO: compiled from: InvalidationTracker.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/room/v2;", "connection", "", "", "<anonymous>", "(Landroidx/room/v2;)Ljava/util/Set;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.room.TriggerBasedInvalidationTracker$notifyInvalidation$2$invalidatedTableIds$1", f = "InvalidationTracker.kt", i = {0}, l = {418, 425}, m = "invokeSuspend", n = {"connection"}, s = {"L$0"})
    static final class e extends SuspendLambda implements Function2<v2, Continuation<? super Set<? extends Integer>>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f62258a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f62259b;

        /* JADX INFO: compiled from: InvalidationTracker.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/room/u2;", "", "", "<anonymous>", "(Landroidx/room/u2;)Ljava/util/Set;"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.room.TriggerBasedInvalidationTracker$notifyInvalidation$2$invalidatedTableIds$1$1", f = "InvalidationTracker.kt", i = {}, l = {426}, m = "invokeSuspend", n = {}, s = {})
        static final class a extends SuspendLambda implements Function2<u2<Set<? extends Integer>>, Continuation<? super Set<? extends Integer>>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f62261a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private /* synthetic */ Object f62262b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ d3 f62263c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(d3 d3Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f62263c = d3Var;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f62263c, continuation);
                aVar.f62262b = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f62261a;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                    return obj;
                }
                ResultKt.n(obj);
                u2 u2Var = (u2) this.f62262b;
                d3 d3Var = this.f62263c;
                this.f62261a = 1;
                Object objN = d3Var.n(u2Var, this);
                return objN == coroutineSingletons ? coroutineSingletons : objN;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(u2<Set<Integer>> u2Var, Continuation<? super Set<Integer>> continuation) {
                return ((a) create(u2Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            e eVar = d3.this.new e(continuation);
            eVar.f62259b = obj;
            return eVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x0050, code lost:
        
            if (r7 == r0) goto L20;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            v2 v2Var;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f62258a;
            try {
                if (i10 == 0) {
                    ResultKt.n(obj);
                    v2Var = (v2) this.f62259b;
                    this.f62259b = v2Var;
                    this.f62258a = 1;
                    obj = v2Var.e(this);
                    if (obj != coroutineSingletons) {
                    }
                    return coroutineSingletons;
                }
                if (i10 != 1) {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                    return (Set) obj;
                }
                v2Var = (v2) this.f62259b;
                ResultKt.n(obj);
                if (((Boolean) obj).booleanValue()) {
                    return EmptySet.f107857a;
                }
                v2.a aVar = v2.a.IMMEDIATE;
                a aVar2 = new a(d3.this, null);
                this.f62259b = null;
                this.f62258a = 2;
                obj = v2Var.d(aVar, aVar2, this);
            } catch (SQLException unused) {
                return EmptySet.f107857a;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(v2 v2Var, Continuation<? super Set<Integer>> continuation) {
            return ((e) create(v2Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: InvalidationTracker.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.room.TriggerBasedInvalidationTracker", f = "InvalidationTracker.kt", i = {0, 0}, l = {372}, m = "refreshInvalidation$room_runtime", n = {"onRefreshCompleted", "tableIds"}, s = {"L$0", "L$1"})
    static final class f extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f62264a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f62265b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f62266c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f62268e;

        f(Continuation<? super f> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f62266c = obj;
            this.f62268e |= Integer.MIN_VALUE;
            return d3.this.y(null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: InvalidationTracker.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.room.TriggerBasedInvalidationTracker$refreshInvalidationAsync$3", f = "InvalidationTracker.kt", i = {}, l = {394}, m = "invokeSuspend", n = {}, s = {})
    static final class g extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f62269a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f62271c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(Function0<Unit> function0, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f62271c = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return d3.this.new g(this.f62271c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f62269a;
            try {
                if (i10 == 0) {
                    ResultKt.n(obj);
                    d3 d3Var = d3.this;
                    this.f62269a = 1;
                    obj = d3Var.s(this);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                }
                this.f62271c.invoke();
                return Unit.f107790a;
            } catch (Throwable th) {
                this.f62271c.invoke();
                throw th;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((g) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: InvalidationTracker.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.room.TriggerBasedInvalidationTracker", f = "InvalidationTracker.kt", i = {0, 0, 1, 1, 1}, l = {328, 333}, m = "startTrackingTable", n = {"connection", "tableId", "connection", "tableName", "tableId"}, s = {"L$0", "I$0", "L$0", "L$1", "I$0"})
    static final class h extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f62272a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f62273b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f62274c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f62275d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f62276e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f62277f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        /* synthetic */ Object f62278g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f62280i;

        h(Continuation<? super h> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f62278g = obj;
            this.f62280i |= Integer.MIN_VALUE;
            return d3.this.H(null, 0, this);
        }
    }

    /* JADX INFO: compiled from: InvalidationTracker.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.room.TriggerBasedInvalidationTracker", f = "InvalidationTracker.kt", i = {0, 0}, l = {347}, m = "stopTrackingTable", n = {"connection", "tableName"}, s = {"L$0", "L$1"})
    static final class i extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f62281a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f62282b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f62283c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f62284d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f62285e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        /* synthetic */ Object f62286f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f62288h;

        i(Continuation<? super i> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f62286f = obj;
            this.f62288h |= Integer.MIN_VALUE;
            return d3.this.I(null, 0, this);
        }
    }

    /* JADX INFO: compiled from: InvalidationTracker.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.room.TriggerBasedInvalidationTracker", f = "InvalidationTracker.kt", i = {0}, l = {306}, m = "syncTriggers$room_runtime", n = {"$this$ifNotClosed$iv"}, s = {"L$0"})
    static final class j extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f62289a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f62290b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f62292d;

        j(Continuation<? super j> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f62290b = obj;
            this.f62292d |= Integer.MIN_VALUE;
            return d3.this.J(this);
        }
    }

    /* JADX INFO: compiled from: InvalidationTracker.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/room/v2;", "connection", "", "<anonymous>", "(Landroidx/room/v2;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.room.TriggerBasedInvalidationTracker$syncTriggers$2$1", f = "InvalidationTracker.kt", i = {0, 1, 1}, l = {307, 314}, m = "invokeSuspend", n = {"connection", "this_$iv", "$this$withLock$iv$iv"}, s = {"L$0", "L$0", "L$1"})
    @SourceDebugExtension({"SMAP\nInvalidationTracker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InvalidationTracker.kt\nandroidx/room/TriggerBasedInvalidationTracker$syncTriggers$2$1\n+ 2 InvalidationTracker.kt\nandroidx/room/ObservedTableStates\n+ 3 ReentrantLock.kt\nandroidx/room/concurrent/ReentrantLockKt\n*L\n1#1,640:1\n526#2:641\n527#2,21:645\n549#2,8:667\n28#3,3:642\n32#3:666\n*S KotlinDebug\n*F\n+ 1 InvalidationTracker.kt\nandroidx/room/TriggerBasedInvalidationTracker$syncTriggers$2$1\n*L\n313#1:641\n313#1:645,21\n313#1:667,8\n313#1:642,3\n313#1:666\n*E\n"})
    static final class k extends SuspendLambda implements Function2<v2, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f62293a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f62294b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f62295c;

        /* JADX INFO: compiled from: InvalidationTracker.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/room/u2;", "", "<anonymous>", "(Landroidx/room/u2;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.room.TriggerBasedInvalidationTracker$syncTriggers$2$1$1$1", f = "InvalidationTracker.kt", i = {0, 0, 1, 1}, l = {318, 319}, m = "invokeSuspend", n = {"$this$forEachIndexed$iv", "index$iv", "$this$forEachIndexed$iv", "index$iv"}, s = {"L$0", "I$0", "L$0", "I$0"})
        @SourceDebugExtension({"SMAP\nInvalidationTracker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InvalidationTracker.kt\nandroidx/room/TriggerBasedInvalidationTracker$syncTriggers$2$1$1$1\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,640:1\n13537#2,3:641\n*S KotlinDebug\n*F\n+ 1 InvalidationTracker.kt\nandroidx/room/TriggerBasedInvalidationTracker$syncTriggers$2$1$1$1\n*L\n315#1:641,3\n*E\n"})
        static final class a extends SuspendLambda implements Function2<u2<Unit>, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f62297a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Object f62298b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            Object f62299c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            int f62300d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            int f62301e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            int f62302f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            int f62303g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            final /* synthetic */ x0.a[] f62304h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            final /* synthetic */ d3 f62305i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            final /* synthetic */ v2 f62306j;

            /* JADX INFO: renamed from: androidx.room.d3$k$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: InvalidationTracker.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final /* synthetic */ class C0581a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final /* synthetic */ int[] f62307a;

                static {
                    int[] iArr = new int[x0.a.values().length];
                    try {
                        iArr[x0.a.NO_OP.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[x0.a.ADD.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[x0.a.REMOVE.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    f62307a = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(x0.a[] aVarArr, d3 d3Var, v2 v2Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f62304h = aVarArr;
                this.f62305i = d3Var;
                this.f62306j = v2Var;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f62304h, this.f62305i, this.f62306j, continuation);
            }

            /* JADX WARN: Code restructure failed: missing block: B:24:0x0081, code lost:
            
                if (r7.H(r12, r6, r11) == r0) goto L25;
             */
            /* JADX WARN: Code restructure failed: missing block: B:30:0x0066, code lost:
            
                r6 = r12;
                r5 = r9;
             */
            /* JADX WARN: Removed duplicated region for block: B:11:0x003c  */
            /* JADX WARN: Removed duplicated region for block: B:28:0x0087  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0084 -> B:27:0x0085). Please report as a decompilation issue!!! */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                int i10;
                x0.a[] aVarArr;
                d3 d3Var;
                v2 v2Var;
                int i11;
                int i12;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i13 = this.f62303g;
                if (i13 == 0) {
                    ResultKt.n(obj);
                    x0.a[] aVarArr2 = this.f62304h;
                    d3 d3Var2 = this.f62305i;
                    v2 v2Var2 = this.f62306j;
                    int length = aVarArr2.length;
                    i10 = 0;
                    aVarArr = aVarArr2;
                    d3Var = d3Var2;
                    v2Var = v2Var2;
                    i11 = length;
                    i12 = 0;
                    if (i12 >= i11) {
                    }
                } else {
                    if (i13 != 1 && i13 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i11 = this.f62302f;
                    i12 = this.f62301e;
                    int i14 = this.f62300d;
                    v2 v2Var3 = (v2) this.f62299c;
                    d3Var = (d3) this.f62298b;
                    aVarArr = (x0.a[]) this.f62297a;
                    ResultKt.n(obj);
                    v2Var = v2Var3;
                    i10 = i14;
                    i12++;
                    if (i12 >= i11) {
                        int i15 = i10 + 1;
                        int i16 = C0581a.f62307a[aVarArr[i12].ordinal()];
                        if (i16 == 1) {
                            i10 = i15;
                            i12++;
                            if (i12 >= i11) {
                                return Unit.f107790a;
                            }
                        } else {
                            if (i16 != 2) {
                                if (i16 != 3) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                this.f62297a = aVarArr;
                                this.f62298b = d3Var;
                                this.f62299c = v2Var;
                                this.f62300d = i15;
                                this.f62301e = i12;
                                this.f62302f = i11;
                                this.f62303g = 2;
                                if (d3Var.I(v2Var, i10, this) != coroutineSingletons) {
                                    v2Var3 = v2Var;
                                    i14 = i15;
                                    v2Var = v2Var3;
                                    i10 = i14;
                                }
                                return coroutineSingletons;
                            }
                            this.f62297a = aVarArr;
                            this.f62298b = d3Var;
                            this.f62299c = v2Var;
                            this.f62300d = i15;
                            this.f62301e = i12;
                            this.f62302f = i11;
                            this.f62303g = 1;
                            i12++;
                            if (i12 >= i11) {
                            }
                        }
                    }
                }
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(u2<Unit> u2Var, Continuation<? super Unit> continuation) {
                return ((a) create(u2Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        k(Continuation<? super k> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            k kVar = d3.this.new k(continuation);
            kVar.f62295c = obj;
            return kVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:72:0x00b8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            v2 v2Var;
            Object objE;
            x0 x0Var;
            ReentrantLock reentrantLock;
            x0.a[] aVarArr;
            x0.a aVar;
            x0 x0Var2;
            ReentrantLock reentrantLock2;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f62294b;
            boolean z10 = true;
            if (i10 == 0) {
                ResultKt.n(obj);
                v2Var = (v2) this.f62295c;
                this.f62295c = v2Var;
                this.f62294b = 1;
                objE = v2Var.e(this);
                if (objE != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                reentrantLock2 = (ReentrantLock) this.f62293a;
                x0Var2 = (x0) this.f62295c;
                try {
                    ResultKt.n(obj);
                    reentrantLock = reentrantLock2;
                    x0Var = x0Var2;
                    x0Var.f62998f = false;
                    Unit unit = Unit.f107790a;
                    reentrantLock.unlock();
                    return unit;
                } catch (Throwable th) {
                    th = th;
                    try {
                        x0Var2.f62998f = false;
                        throw th;
                    } catch (Throwable th2) {
                        th = th2;
                        reentrantLock = reentrantLock2;
                        reentrantLock.unlock();
                        throw th;
                    }
                }
            }
            v2Var = (v2) this.f62295c;
            ResultKt.n(obj);
            objE = obj;
            if (((Boolean) objE).booleanValue()) {
                return Unit.f107790a;
            }
            x0Var = d3.this.f62229h;
            d3 d3Var = d3.this;
            reentrantLock = x0Var.f62997e;
            reentrantLock.lock();
            try {
                x0Var.f62998f = true;
                ReentrantLock reentrantLock3 = x0Var.f62993a;
                reentrantLock3.lock();
                try {
                    if (x0Var.f62996d) {
                        x0Var.f62996d = false;
                        int length = x0Var.f62994b.length;
                        aVarArr = new x0.a[length];
                        int i11 = 0;
                        boolean z11 = false;
                        while (i11 < length) {
                            boolean z12 = x0Var.f62994b[i11] > 0 ? z10 : false;
                            if (z12 != x0Var.f62995c[i11]) {
                                x0Var.f62995c[i11] = z12;
                                aVar = z12 ? x0.a.ADD : x0.a.REMOVE;
                                z11 = true;
                            } else {
                                aVar = x0.a.NO_OP;
                            }
                            aVarArr[i11] = aVar;
                            i11++;
                            z10 = true;
                        }
                        if (!z11) {
                        }
                        if (aVarArr != null) {
                            try {
                                if (aVarArr.length != 0) {
                                    v2.a aVar2 = v2.a.IMMEDIATE;
                                    a aVar3 = new a(aVarArr, d3Var, v2Var, null);
                                    this.f62295c = x0Var;
                                    this.f62293a = reentrantLock;
                                    this.f62294b = 2;
                                    if (v2Var.d(aVar2, aVar3, this) != coroutineSingletons) {
                                        x0Var2 = x0Var;
                                        reentrantLock2 = reentrantLock;
                                        reentrantLock = reentrantLock2;
                                        x0Var = x0Var2;
                                    }
                                    return coroutineSingletons;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                x0Var2 = x0Var;
                                reentrantLock2 = reentrantLock;
                                x0Var2.f62998f = false;
                                throw th;
                            }
                        }
                        x0Var.f62998f = false;
                        Unit unit2 = Unit.f107790a;
                        reentrantLock.unlock();
                        return unit2;
                    }
                    aVarArr = null;
                    if (aVarArr != null) {
                    }
                    x0Var.f62998f = false;
                    Unit unit22 = Unit.f107790a;
                    reentrantLock.unlock();
                    return unit22;
                } finally {
                    reentrantLock3.unlock();
                }
            } catch (Throwable th4) {
                th = th4;
                reentrantLock.unlock();
                throw th;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(v2 v2Var, Continuation<? super Unit> continuation) {
            return ((k) create(v2Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public d3(@qd.l u1 database, @qd.l Map<String, String> shadowTablesMap, @qd.l Map<String, ? extends Set<String>> viewTables, @qd.l String[] tableNames, boolean z10, @qd.l Function1<? super Set<Integer>, Unit> onInvalidatedTablesIds) {
        String lowerCase;
        Intrinsics.p(database, "database");
        Intrinsics.p(shadowTablesMap, "shadowTablesMap");
        Intrinsics.p(viewTables, "viewTables");
        Intrinsics.p(tableNames, "tableNames");
        Intrinsics.p(onInvalidatedTablesIds, "onInvalidatedTablesIds");
        this.f62222a = database;
        this.f62223b = shadowTablesMap;
        this.f62224c = viewTables;
        this.f62225d = z10;
        this.f62226e = onInvalidatedTablesIds;
        this.f62231j = new AtomicBoolean(false);
        this.f62232k = new androidx.activity.compose.q0();
        this.f62227f = new LinkedHashMap();
        int length = tableNames.length;
        String[] strArr = new String[length];
        for (int i10 = 0; i10 < length; i10++) {
            String str = tableNames[i10];
            Locale locale = Locale.ROOT;
            String lowerCase2 = str.toLowerCase(locale);
            Intrinsics.o(lowerCase2, "toLowerCase(...)");
            this.f62227f.put(lowerCase2, Integer.valueOf(i10));
            String str2 = this.f62223b.get(tableNames[i10]);
            if (str2 != null) {
                lowerCase = str2.toLowerCase(locale);
                Intrinsics.o(lowerCase, "toLowerCase(...)");
            } else {
                lowerCase = null;
            }
            if (lowerCase != null) {
                lowerCase2 = lowerCase;
            }
            strArr[i10] = lowerCase2;
        }
        this.f62228g = strArr;
        for (Map.Entry<String, String> entry : this.f62223b.entrySet()) {
            String value = entry.getValue();
            Locale locale2 = Locale.ROOT;
            String lowerCase3 = value.toLowerCase(locale2);
            Intrinsics.o(lowerCase3, "toLowerCase(...)");
            if (this.f62227f.containsKey(lowerCase3)) {
                String lowerCase4 = entry.getKey().toLowerCase(locale2);
                Intrinsics.o(lowerCase4, "toLowerCase(...)");
                Map<String, Integer> map = this.f62227f;
                map.put(lowerCase4, (Integer) MapsKt.K(map, lowerCase3));
            }
        }
        this.f62229h = new x0(this.f62228g.length);
        this.f62230i = new y0(this.f62228g.length);
    }

    private static final Unit A() {
        return Unit.f107790a;
    }

    private static final Unit B() {
        return Unit.f107790a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void D(d3 d3Var, Function0 function0, Function0 function02, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            function0 = new z2();
        }
        if ((i10 & 2) != 0) {
            function02 = new a3();
        }
        d3Var.C(function0, function02);
    }

    private final String[] F(String[] strArr) {
        SetBuilder setBuilder = new SetBuilder();
        for (String str : strArr) {
            Map<String, Set<String>> map = this.f62224c;
            String lowerCase = str.toLowerCase(Locale.ROOT);
            Intrinsics.o(lowerCase, "toLowerCase(...)");
            Set<String> set = map.get(lowerCase);
            if (set != null) {
                setBuilder.addAll(set);
            } else {
                setBuilder.add(str);
            }
        }
        return (String[]) SetsKt.a(setBuilder).toArray(new String[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x007e, code lost:
    
        if (androidx.room.x2.d(r1, r3, r4) == r5) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00cd, code lost:
    
        if (androidx.room.x2.d(r11, r3, r4) == r5) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00cf, code lost:
    
        return r5;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00cd -> B:28:0x00d0). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object H(b1 b1Var, int i10, Continuation<? super Unit> continuation) {
        h hVar;
        b1 b1Var2;
        int length;
        String[] strArr;
        int i11;
        int i12;
        String str;
        b1 b1Var3 = b1Var;
        int i13 = i10;
        if (continuation instanceof h) {
            hVar = (h) continuation;
            int i14 = hVar.f62280i;
            if ((i14 & Integer.MIN_VALUE) != 0) {
                hVar.f62280i = i14 - Integer.MIN_VALUE;
            } else {
                hVar = new h(continuation);
            }
        }
        Object obj = hVar.f62278g;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i15 = hVar.f62280i;
        boolean z10 = true;
        if (i15 == 0) {
            ResultKt.n(obj);
            String str2 = "INSERT OR IGNORE INTO room_table_modification_log VALUES(" + i13 + ", 0)";
            hVar.f62272a = b1Var3;
            hVar.f62275d = i13;
            hVar.f62280i = 1;
        } else if (i15 == 1) {
            int i16 = hVar.f62275d;
            b1 b1Var4 = (b1) hVar.f62272a;
            ResultKt.n(obj);
            i13 = i16;
            b1Var3 = b1Var4;
        } else {
            if (i15 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            length = hVar.f62277f;
            i12 = hVar.f62276e;
            i11 = hVar.f62275d;
            strArr = (String[]) hVar.f62274c;
            str = (String) hVar.f62273b;
            b1Var2 = (b1) hVar.f62272a;
            ResultKt.n(obj);
            boolean z11 = true;
            i12++;
            z10 = z11;
            if (i12 < length) {
                return Unit.f107790a;
            }
            String str3 = strArr[i12];
            z11 = z10;
            StringBuilder sbA = androidx.constraintlayout.core.parser.b.a("CREATE ", this.f62225d ? "TEMP" : "", " TRIGGER IF NOT EXISTS `", f62213l.b(str, str3), "` AFTER ");
            androidx.constraintlayout.core.dsl.p.a(sbA, str3, " ON `", str, "` BEGIN UPDATE room_table_modification_log SET invalidated = 1 WHERE table_id = ");
            String strA = android.support.v4.media.b.a(sbA, i11, " AND invalidated = 0; END");
            hVar.f62272a = b1Var2;
            hVar.f62273b = str;
            hVar.f62274c = strArr;
            hVar.f62275d = i11;
            hVar.f62276e = i12;
            hVar.f62277f = length;
            hVar.f62280i = 2;
        }
        String str4 = this.f62228g[i13];
        String[] strArr2 = f62214m;
        b1Var2 = b1Var3;
        length = strArr2.length;
        strArr = strArr2;
        i11 = i13;
        i12 = 0;
        str = str4;
        if (i12 < length) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0075 -> B:20:0x0077). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object I(b1 b1Var, int i10, Continuation<? super Unit> continuation) {
        i iVar;
        int i11;
        b1 b1Var2;
        int length;
        String[] strArr;
        String str;
        if (continuation instanceof i) {
            iVar = (i) continuation;
            int i12 = iVar.f62288h;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                iVar.f62288h = i12 - Integer.MIN_VALUE;
            } else {
                iVar = new i(continuation);
            }
        }
        Object obj = iVar.f62286f;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i13 = iVar.f62288h;
        if (i13 == 0) {
            ResultKt.n(obj);
            String str2 = this.f62228g[i10];
            String[] strArr2 = f62214m;
            i11 = 0;
            b1Var2 = b1Var;
            length = strArr2.length;
            strArr = strArr2;
            str = str2;
            if (i11 < length) {
            }
        } else {
            if (i13 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            length = iVar.f62285e;
            int i14 = iVar.f62284d;
            strArr = (String[]) iVar.f62283c;
            String str3 = (String) iVar.f62282b;
            b1 b1Var3 = (b1) iVar.f62281a;
            ResultKt.n(obj);
            str = str3;
            i11 = i14 + 1;
            b1Var2 = b1Var3;
            if (i11 < length) {
                String strA = a0.c.a("DROP TRIGGER IF EXISTS `", f62213l.b(str, strArr[i11]), '`');
                iVar.f62281a = b1Var2;
                iVar.f62282b = str;
                iVar.f62283c = strArr;
                iVar.f62284d = i11;
                iVar.f62285e = length;
                iVar.f62288h = 1;
                if (x2.d(b1Var2, strA, iVar) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                b1Var3 = b1Var2;
                i14 = i11;
                i11 = i14 + 1;
                b1Var2 = b1Var3;
                if (i11 < length) {
                    return Unit.f107790a;
                }
            }
        }
    }

    public static Unit a() {
        return Unit.f107790a;
    }

    public static Unit b() {
        return Unit.f107790a;
    }

    public static /* synthetic */ boolean d() {
        return true;
    }

    public static Unit e() {
        return Unit.f107790a;
    }

    public static Unit f() {
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object n(b1 b1Var, Continuation<? super Set<Integer>> continuation) {
        b bVar;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i10 = bVar.f62236d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f62236d = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        }
        Object objC = bVar.f62234b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = bVar.f62236d;
        if (i11 == 0) {
            ResultKt.n(objC);
            y2 y2Var = new y2();
            bVar.f62233a = b1Var;
            bVar.f62236d = 1;
            objC = b1Var.c("SELECT * FROM room_table_modification_log WHERE invalidated = 1", y2Var, bVar);
            if (objC != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Set set = (Set) bVar.f62233a;
            ResultKt.n(objC);
            return set;
        }
        b1Var = (b1) bVar.f62233a;
        ResultKt.n(objC);
        Set set2 = (Set) objC;
        if (!set2.isEmpty()) {
            bVar.f62233a = set2;
            bVar.f62236d = 2;
            if (x2.d(b1Var, "UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1", bVar) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return set2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set o(u3.f statement) {
        Intrinsics.p(statement, "statement");
        SetBuilder setBuilder = new SetBuilder();
        while (statement.y2()) {
            setBuilder.add(Integer.valueOf((int) statement.getLong(0)));
        }
        return SetsKt.a(setBuilder);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object s(Continuation<? super Set<Integer>> continuation) throws Throwable {
        d dVar;
        o3.c cVar;
        Throwable th;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i10 = dVar.f62257d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f62257d = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new d(continuation);
            }
        }
        Object obj = dVar.f62255b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = dVar.f62257d;
        if (i11 == 0) {
            ResultKt.n(obj);
            o3.c cVarV = this.f62222a.v();
            if (!cVarV.a()) {
                return EmptySet.f107857a;
            }
            try {
                if (!this.f62231j.compareAndSet(true, false)) {
                    EmptySet emptySet = EmptySet.f107857a;
                    cVarV.d();
                    return emptySet;
                }
                if (!this.f62232k.invoke().booleanValue()) {
                    EmptySet emptySet2 = EmptySet.f107857a;
                    cVarV.d();
                    return emptySet2;
                }
                u1 u1Var = this.f62222a;
                e eVar = new e(null);
                dVar.f62254a = cVarV;
                dVar.f62257d = 1;
                Object objQ0 = u1Var.q0(false, eVar, dVar);
                if (objQ0 == coroutineSingletons) {
                    return coroutineSingletons;
                }
                cVar = cVarV;
                obj = objQ0;
            } catch (Throwable th2) {
                cVar = cVarV;
                th = th2;
                cVar.d();
                throw th;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            cVar = (o3.c) dVar.f62254a;
            try {
                ResultKt.n(obj);
            } catch (Throwable th3) {
                th = th3;
                cVar.d();
                throw th;
            }
        }
        Set<Integer> set = (Set) obj;
        if (!set.isEmpty()) {
            this.f62230i.b(set);
            this.f62226e.invoke(set);
        }
        cVar.d();
        return set;
    }

    private static final boolean t() {
        return true;
    }

    private static final Unit w() {
        return Unit.f107790a;
    }

    private static final Unit x() {
        return Unit.f107790a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object z(d3 d3Var, String[] strArr, Function0 function0, Function0 function02, Continuation continuation, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            function0 = new b3();
        }
        if ((i10 & 4) != 0) {
            function02 = new c3();
        }
        return d3Var.y(strArr, function0, function02, continuation);
    }

    public final void C(@qd.l Function0<Unit> onRefreshScheduled, @qd.l Function0<Unit> onRefreshCompleted) {
        Intrinsics.p(onRefreshScheduled, "onRefreshScheduled");
        Intrinsics.p(onRefreshCompleted, "onRefreshCompleted");
        if (this.f62231j.compareAndSet(false, true)) {
            onRefreshScheduled.invoke();
            kotlinx.coroutines.k.f(this.f62222a.w(), new kotlinx.coroutines.q0("Room Invalidation Tracker Refresh"), null, new g(onRefreshCompleted, null), 2, null);
        }
    }

    public final void E() {
        this.f62229h.l();
    }

    public final void G(@qd.l Function0<Boolean> function0) {
        Intrinsics.p(function0, "<set-?>");
        this.f62232k = function0;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object J(@qd.l Continuation<? super Unit> continuation) {
        j jVar;
        o3.c cVar;
        Throwable th;
        if (continuation instanceof j) {
            jVar = (j) continuation;
            int i10 = jVar.f62292d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                jVar.f62292d = i10 - Integer.MIN_VALUE;
            } else {
                jVar = new j(continuation);
            }
        }
        Object obj = jVar.f62290b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = jVar.f62292d;
        if (i11 == 0) {
            ResultKt.n(obj);
            o3.c cVarV = this.f62222a.v();
            if (cVarV.a()) {
                try {
                    u1 u1Var = this.f62222a;
                    k kVar = new k(null);
                    jVar.f62289a = cVarV;
                    jVar.f62292d = 1;
                    if (u1Var.q0(false, kVar, jVar) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    cVar = cVarV;
                    cVar.d();
                } catch (Throwable th2) {
                    cVar = cVarV;
                    th = th2;
                    cVar.d();
                    throw th;
                }
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            cVar = (o3.c) jVar.f62289a;
            try {
                ResultKt.n(obj);
                cVar.d();
            } catch (Throwable th3) {
                th = th3;
                cVar.d();
                throw th;
            }
        }
        return Unit.f107790a;
    }

    @qd.l
    public final Pair<String[], int[]> K(@qd.l String[] names) {
        Intrinsics.p(names, "names");
        String[] strArrF = F(names);
        int length = strArrF.length;
        int[] iArr = new int[length];
        for (int i10 = 0; i10 < length; i10++) {
            String str = strArrF[i10];
            Map<String, Integer> map = this.f62227f;
            String lowerCase = str.toLowerCase(Locale.ROOT);
            Intrinsics.o(lowerCase, "toLowerCase(...)");
            Integer num = map.get(lowerCase);
            if (num == null) {
                throw new IllegalArgumentException("There is no table with name ".concat(str));
            }
            iArr[i10] = num.intValue();
        }
        return new Pair<>(strArrF, iArr);
    }

    public final void p(@qd.l u3.c connection) throws Exception {
        Intrinsics.p(connection, "connection");
        u3.f fVarF2 = connection.F2("PRAGMA query_only");
        try {
            fVarF2.y2();
            boolean z10 = fVarF2.getBoolean(0);
            androidx.activity.c1.a(fVarF2);
            if (z10) {
                return;
            }
            u3.b.a(connection, "PRAGMA temp_store = MEMORY");
            u3.b.a(connection, "PRAGMA recursive_triggers = 1");
            u3.b.a(connection, "DROP TABLE IF EXISTS room_table_modification_log");
            if (this.f62225d) {
                u3.b.a(connection, "CREATE TEMP TABLE IF NOT EXISTS room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)");
            } else {
                u3.b.a(connection, StringsKt.z2("CREATE TEMP TABLE IF NOT EXISTS room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)", "TEMP", "", false, 4, null));
            }
            this.f62229h.h();
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AutoCloseableKt.c(fVarF2, th);
                throw th2;
            }
        }
    }

    @qd.l
    public final kotlinx.coroutines.flow.i<Set<String>> q(@qd.l String[] resolvedTableNames, @qd.l int[] tableIds, boolean z10) {
        Intrinsics.p(resolvedTableNames, "resolvedTableNames");
        Intrinsics.p(tableIds, "tableIds");
        return kotlinx.coroutines.flow.k.I0(new c(tableIds, z10, resolvedTableNames, null));
    }

    @qd.l
    public final Function0<Boolean> r() {
        return this.f62232k;
    }

    public final boolean u(@qd.l int[] tableIds) {
        Intrinsics.p(tableIds, "tableIds");
        return this.f62229h.i(tableIds);
    }

    public final boolean v(@qd.l int[] tableIds) {
        Intrinsics.p(tableIds, "tableIds");
        return this.f62229h.j(tableIds);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object y(@qd.l String[] strArr, @qd.l Function0<Unit> function0, @qd.l Function0<Unit> function02, @qd.l Continuation<? super Boolean> continuation) {
        f fVar;
        int[] iArrB;
        if (continuation instanceof f) {
            fVar = (f) continuation;
            int i10 = fVar.f62268e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                fVar.f62268e = i10 - Integer.MIN_VALUE;
            } else {
                fVar = new f(continuation);
            }
        }
        Object objS = fVar.f62266c;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = fVar.f62268e;
        boolean z10 = true;
        try {
            if (i11 == 0) {
                ResultKt.n(objS);
                iArrB = K(strArr).b();
                function0.invoke();
                fVar.f62264a = function02;
                fVar.f62265b = iArrB;
                fVar.f62268e = 1;
                objS = s(fVar);
                if (objS == obj) {
                    return obj;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                iArrB = (int[]) fVar.f62265b;
                function02 = (Function0) fVar.f62264a;
                ResultKt.n(objS);
            }
            Set set = (Set) objS;
            if (!(iArrB.length == 0)) {
                for (int i12 : iArrB) {
                    if (set.contains(new Integer(i12))) {
                        break;
                    }
                }
                z10 = false;
            } else if (set.isEmpty()) {
                z10 = false;
            }
            return Boolean.valueOf(z10);
        } finally {
            function02.invoke();
        }
    }
}