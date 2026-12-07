package androidx.compose.ui.spatial;

import androidx.collection.a2;
import androidx.collection.r0;
import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.node.j;
import androidx.compose.ui.node.l0;
import androidx.compose.ui.node.p0;
import androidx.compose.ui.unit.r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ThrottledCallbacks.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b,\b\u0001\u0018\u00002\u00020\u0001:\u0001HB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J=\u0010\u0011\u001a\u00020\u00102\n\u0010\t\u001a\u00060\bR\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0012JE\u0010\u0014\u001a\u00020\u00042\n\u0010\t\u001a\u00060\bR\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u0016\u001a\u00020\u00102\n\u0010\t\u001a\u00060\bR\u00020\u0000H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001b\u0010\u0005\u001a\u00020\u00182\n\u0010\t\u001a\u00060\bR\u00020\u0000H\u0002¢\u0006\u0004\b\u0005\u0010\u0019J0\u0010\u001c\u001a\u00020\u0010*\u00060\bR\u00020\u00002\u0016\u0010\u001b\u001a\u0012\u0012\b\u0012\u00060\bR\u00020\u0000\u0012\u0004\u0012\u00020\u00100\u001aH\u0082\b¢\u0006\u0004\b\u001c\u0010\u001dJ6\u0010\u001f\u001a\u00020\u0010*\f\u0012\b\u0012\u00060\bR\u00020\u00000\u001e2\u0016\u0010\u001b\u001a\u0012\u0012\b\u0012\u00060\bR\u00020\u0000\u0012\u0004\u0012\u00020\u00100\u001aH\u0082\b¢\u0006\u0004\b\u001f\u0010 J>\u0010#\u001a\u00020\u0010*\f\u0012\b\u0012\u00060\bR\u00020\u00000\u001e2\u0006\u0010\"\u001a\u00020!2\u0016\u0010\u001b\u001a\u0012\u0012\b\u0012\u00060\bR\u00020\u0000\u0012\u0004\u0012\u00020\u00100\u001aH\u0082\b¢\u0006\u0004\b#\u0010$J5\u0010'\u001a\u00060\bR\u00020\u0000*\f\u0012\b\u0012\u00060\bR\u00020\u00000\u001e2\u0006\u0010%\u001a\u00020!2\n\u0010&\u001a\u00060\bR\u00020\u0000H\u0002¢\u0006\u0004\b'\u0010(J1\u0010)\u001a\u00020\u0018*\f\u0012\b\u0012\u00060\bR\u00020\u00000\u001e2\u0006\u0010%\u001a\u00020!2\n\u0010&\u001a\u00060\bR\u00020\u0000H\u0002¢\u0006\u0004\b)\u0010*J7\u00100\u001a\u00020\u00182\u0006\u0010+\u001a\u00020\n2\u0006\u0010,\u001a\u00020\n2\b\u0010-\u001a\u0004\u0018\u00010\r2\u0006\u0010.\u001a\u00020!2\u0006\u0010/\u001a\u00020!¢\u0006\u0004\b0\u00101JA\u00109\u001a\u0002082\u0006\u0010\"\u001a\u00020!2\u0006\u00102\u001a\u00020\u00042\u0006\u00103\u001a\u00020\u00042\u0006\u00105\u001a\u0002042\u0012\u00107\u001a\u000e\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00020\u00100\u001a¢\u0006\u0004\b9\u0010:JA\u0010;\u001a\u0002082\u0006\u0010\"\u001a\u00020!2\u0006\u00102\u001a\u00020\u00042\u0006\u00103\u001a\u00020\u00042\u0006\u00105\u001a\u0002042\u0012\u00107\u001a\u000e\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00020\u00100\u001a¢\u0006\u0004\b;\u0010:J-\u0010>\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020!2\u0006\u0010<\u001a\u00020\u00042\u0006\u0010=\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b>\u0010?J(\u0010@\u001a\u00020\u00102\u0016\u00107\u001a\u0012\u0012\b\u0012\u00060\bR\u00020\u0000\u0012\u0004\u0012\u00020\u00100\u001aH\u0086\b¢\u0006\u0004\b@\u0010AJ\u0015\u0010B\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\bB\u0010CJ\u0015\u0010D\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\bD\u0010CJ\u0015\u0010E\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\bE\u0010CJ3\u0010F\u001a\u00020\u00102\n\u0010\t\u001a\u00060\bR\u00020\u00002\u0006\u0010<\u001a\u00020\u00042\u0006\u0010=\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004H\u0000¢\u0006\u0004\bF\u0010GR!\u0010L\u001a\f\u0012\b\u0012\u00060\bR\u00020\u00000\u001e8\u0006¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010KR(\u0010R\u001a\b\u0018\u00010\bR\u00020\u00008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010\u0017R\"\u0010W\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u0010CR\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010S\u001a\u0004\bX\u0010U\"\u0004\bY\u0010CR\"\u0010\f\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010S\u001a\u0004\bZ\u0010U\"\u0004\b[\u0010CR\"\u0010^\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bD\u0010S\u001a\u0004\b\\\u0010U\"\u0004\b]\u0010CR$\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bB\u0010_\u001a\u0004\b`\u0010a\"\u0004\bb\u0010c¨\u0006d"}, d2 = {"Landroidx/compose/ui/spatial/m;", "", "<init>", "()V", "", "x", "y", "(J)J", "Landroidx/compose/ui/spatial/m$a;", "entry", "Landroidx/compose/ui/unit/r;", "windowOffset", "screenOffset", "Landroidx/compose/ui/graphics/v3;", "viewToWindowMatrix", "currentMillis", "", "e", "(Landroidx/compose/ui/spatial/m$a;JJ[FJ)V", "minDeadline", "d", "(Landroidx/compose/ui/spatial/m$a;JJ[FJJ)J", "c", "(Landroidx/compose/ui/spatial/m$a;)V", "", "(Landroidx/compose/ui/spatial/m$a;)Z", "Lkotlin/Function1;", "block", "r", "(Landroidx/compose/ui/spatial/m$a;Lkotlin/jvm/functions/Function1;)V", "Landroidx/collection/a2;", "s", "(Landroidx/collection/a2;Lkotlin/jvm/functions/Function1;)V", "", "id", "z", "(Landroidx/collection/a2;ILkotlin/jvm/functions/Function1;)V", "key", "value", "t", "(Landroidx/collection/a2;ILandroidx/compose/ui/spatial/m$a;)Landroidx/compose/ui/spatial/m$a;", "u", "(Landroidx/collection/a2;ILandroidx/compose/ui/spatial/m$a;)Z", "screen", "window", "matrix", "windowWidth", "windowHeight", "H", "(JJ[FII)Z", "throttleMillis", "debounceMillis", "Landroidx/compose/ui/node/j;", "node", "Landroidx/compose/ui/spatial/l;", "callback", "Landroidx/compose/ui/node/j$a;", "w", "(IJJLandroidx/compose/ui/node/j;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/node/j$a;", "v", "topLeft", "bottomRight", "h", "(IJJJ)V", "j", "(Lkotlin/jvm/functions/Function1;)V", "g", "(J)V", "f", "G", "i", "(Landroidx/compose/ui/spatial/m$a;JJJ)V", "a", "Landroidx/collection/a2;", "m", "()Landroidx/collection/a2;", "rectChangedMap", "b", "Landroidx/compose/ui/spatial/m$a;", "k", "()Landroidx/compose/ui/spatial/m$a;", "A", "globalChangeEntries", "J", "l", "()J", "B", "minDebounceDeadline", "p", "E", "n", "C", "q", "F", "windowSize", "[F", "o", "()[F", "D", "([F)V", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nThrottledCallbacks.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ThrottledCallbacks.kt\nandroidx/compose/ui/spatial/ThrottledCallbacks\n+ 2 RectList.kt\nandroidx/compose/ui/spatial/RectListKt\n+ 3 IntObjectMap.kt\nandroidx/collection/IntObjectMap\n+ 4 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 5 IntObjectMap.kt\nandroidx/collection/MutableIntObjectMap\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,535:1\n437#1,7:537\n427#1:568\n428#1,6:585\n434#1:598\n419#1,3:599\n422#1,3:603\n427#1:606\n428#1,6:623\n434#1:636\n419#1,6:637\n1051#2:536\n1051#2:602\n397#3,3:544\n354#3,6:547\n364#3,3:554\n367#3,9:558\n400#3:567\n397#3,3:569\n354#3,6:572\n364#3,3:579\n367#3,2:583\n370#3,6:591\n400#3:597\n397#3,3:607\n354#3,6:610\n364#3,3:617\n367#3,2:621\n370#3,6:629\n400#3:635\n397#3,3:643\n354#3,6:646\n364#3,3:653\n367#3,9:657\n400#3:666\n1399#4:553\n1270#4:557\n1399#4:578\n1270#4:582\n1399#4:616\n1270#4:620\n1399#4:652\n1270#4:656\n679#5:667\n1#6:668\n*S KotlinDebug\n*F\n+ 1 ThrottledCallbacks.kt\nandroidx/compose/ui/spatial/ThrottledCallbacks\n*L\n186#1:537,7\n208#1:568\n208#1:585,6\n208#1:598\n224#1:599,3\n224#1:603,3\n252#1:606\n252#1:623,6\n252#1:636\n263#1:637,6\n123#1:536\n231#1:602\n192#1:544,3\n192#1:547,6\n192#1:554,3\n192#1:558,9\n192#1:567\n208#1:569,3\n208#1:572,6\n208#1:579,3\n208#1:583,2\n208#1:591,6\n208#1:597\n252#1:607,3\n252#1:610,6\n252#1:617,3\n252#1:621,2\n252#1:629,6\n252#1:635\n427#1:643,3\n427#1:646,6\n427#1:653,3\n427#1:657,9\n427#1:666\n192#1:553\n192#1:557\n208#1:578\n208#1:582\n252#1:616\n252#1:620\n427#1:652\n427#1:656\n446#1:667\n446#1:668\n*E\n"})
public final class m {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f36119h = 8;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private a f36121b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f36123d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f36124e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f36125f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.m
    private float[] f36126g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final a2<a> f36120a = r0.j();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f36122c = -1;

    /* JADX INFO: compiled from: ThrottledCallbacks.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0086\u0004\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J7\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010\u001d\u001a\u0004\b!\u0010\u001fR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R#\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t8\u0006¢\u0006\f\n\u0004\b!\u0010&\u001a\u0004\b\"\u0010'R(\u0010.\u001a\b\u0018\u00010\u0000R\u00020(8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u0010\u0011\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u0010\u001d\u001a\u0004\b0\u0010\u001f\"\u0004\b1\u00102R\"\u0010\u0012\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u0010\u001d\u001a\u0004\b \u0010\u001f\"\u0004\b4\u00102R\"\u00106\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010\u001d\u001a\u0004\b/\u0010\u001f\"\u0004\b5\u00102R\"\u00108\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010\u001d\u001a\u0004\b3\u0010\u001f\"\u0004\b7\u00102¨\u00069"}, d2 = {"Landroidx/compose/ui/spatial/m$a;", "Landroidx/compose/ui/node/j$a;", "", "id", "", "throttleMillis", "debounceMillis", "Landroidx/compose/ui/node/j;", "node", "Lkotlin/Function1;", "Landroidx/compose/ui/spatial/l;", "", "callback", "<init>", "(Landroidx/compose/ui/spatial/m;IJJLandroidx/compose/ui/node/j;Lkotlin/jvm/functions/Function1;)V", "a", "()V", "topLeft", "bottomRight", "Landroidx/compose/ui/unit/r;", "windowOffset", "screenOffset", "Landroidx/compose/ui/graphics/v3;", "viewToWindowMatrix", "b", "(JJJJ[F)V", "I", "f", "()I", "J", "k", "()J", "c", "e", "d", "Landroidx/compose/ui/node/j;", "j", "()Landroidx/compose/ui/node/j;", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "Landroidx/compose/ui/spatial/m;", "Landroidx/compose/ui/spatial/m$a;", "i", "()Landroidx/compose/ui/spatial/m$a;", "p", "(Landroidx/compose/ui/spatial/m$a;)V", "next", "g", "l", "q", "(J)V", "h", "m", "n", "lastInvokeMillis", "o", "lastUninvokedFireMillis", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class a implements j.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f36127a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f36128b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f36129c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        private final androidx.compose.ui.node.j f36130d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        private final Function1<l, Unit> f36131e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @qd.m
        private a f36132f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f36133g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private long f36134h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private long f36135i = Long.MIN_VALUE;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private long f36136j = -1;

        /* JADX WARN: Multi-variable type inference failed */
        public a(int i10, long j10, long j11, @qd.l androidx.compose.ui.node.j jVar, @qd.l Function1<? super l, Unit> function1) {
            this.f36127a = i10;
            this.f36128b = j10;
            this.f36129c = j11;
            this.f36130d = jVar;
            this.f36131e = function1;
        }

        @Override // androidx.compose.ui.node.j.a
        public void a() {
            m mVar = m.this;
            if (mVar.u(mVar.m(), this.f36127a, this)) {
                return;
            }
            m.this.x(this);
        }

        public final void b(long j10, long j11, long j12, long j13, @qd.m float[] fArr) {
            l lVarA = n.a(this.f36130d, j10, j11, j12, j13, m.this.q(), fArr);
            if (lVarA == null) {
                return;
            }
            this.f36131e.invoke(lVarA);
        }

        public final long c() {
            return this.f36134h;
        }

        @qd.l
        public final Function1<l, Unit> d() {
            return this.f36131e;
        }

        public final long e() {
            return this.f36129c;
        }

        public final int f() {
            return this.f36127a;
        }

        public final long g() {
            return this.f36135i;
        }

        public final long h() {
            return this.f36136j;
        }

        @qd.m
        public final a i() {
            return this.f36132f;
        }

        @qd.l
        public final androidx.compose.ui.node.j j() {
            return this.f36130d;
        }

        public final long k() {
            return this.f36128b;
        }

        public final long l() {
            return this.f36133g;
        }

        public final void m(long j10) {
            this.f36134h = j10;
        }

        public final void n(long j10) {
            this.f36135i = j10;
        }

        public final void o(long j10) {
            this.f36136j = j10;
        }

        public final void p(@qd.m a aVar) {
            this.f36132f = aVar;
        }

        public final void q(long j10) {
            this.f36133g = j10;
        }
    }

    public m() {
        r.a aVar = r.f37255b;
        aVar.getClass();
        this.f36123d = r.f37256c;
        aVar.getClass();
        this.f36124e = r.f37256c;
    }

    private final void c(a aVar) {
        aVar.p(this.f36121b);
        this.f36121b = aVar;
    }

    private final long d(a aVar, long j10, long j11, float[] fArr, long j12, long j13) {
        if (aVar.e() <= 0 || aVar.h() <= 0) {
            return j13;
        }
        if (j12 - aVar.h() < aVar.e()) {
            return Math.min(j13, aVar.e() + aVar.h());
        }
        aVar.n(j12);
        aVar.o(-1L);
        aVar.b(aVar.l(), aVar.c(), j10, j11, fArr);
        return j13;
    }

    private final void e(a aVar, long j10, long j11, float[] fArr, long j12) {
        long jG = aVar.g();
        boolean z10 = j12 - jG > aVar.k() || jG == Long.MIN_VALUE;
        boolean z11 = aVar.e() == 0;
        aVar.o(j12);
        if (z10 && z11) {
            aVar.n(j12);
            aVar.b(aVar.l(), aVar.c(), j10, j11, fArr);
        }
        if (z11) {
            return;
        }
        long j13 = this.f36122c;
        long jE = aVar.e() + j12;
        if (j13 <= 0 || jE >= j13) {
            return;
        }
        this.f36122c = j13;
    }

    private final void r(a aVar, Function1<? super a, Unit> function1) {
        while (aVar != null) {
            function1.invoke(aVar);
            aVar = aVar.i();
        }
    }

    private final void s(a2<a> a2Var, Function1<? super a, Unit> function1) {
        Object[] objArr = a2Var.f6157c;
        long[] jArr = a2Var.f6155a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            long j10 = jArr[i10];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8 - ((~(i10 - length)) >>> 31);
                for (int i12 = 0; i12 < i11; i12++) {
                    if ((255 & j10) < 128) {
                        for (a aVarI = (a) objArr[(i10 << 3) + i12]; aVarI != null; aVarI = aVarI.i()) {
                            function1.invoke(aVarI);
                        }
                    }
                    j10 >>= 8;
                }
                if (i11 != 8) {
                    return;
                }
            }
            if (i10 == length) {
                return;
            } else {
                i10++;
            }
        }
    }

    private final a t(a2<a> a2Var, int i10, a aVar) {
        Object objN = a2Var.n(i10);
        if (objN == null) {
            a2Var.j0(i10, aVar);
            objN = aVar;
        }
        a aVarI = (a) objN;
        if (aVarI != aVar) {
            while (aVarI.i() != null) {
                aVarI = aVarI.i();
                Intrinsics.m(aVarI);
            }
            aVarI.p(aVar);
        }
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean u(a2<a> a2Var, int i10, a aVar) {
        a aVarI = (a) a2Var.e0(i10);
        if (aVarI == null) {
            return false;
        }
        if (aVarI.equals(aVar)) {
            a aVarI2 = aVar.i();
            aVar.p(null);
            if (aVarI2 != null) {
                a2Var.c0(i10, aVarI2);
                return true;
            }
            l0 l0VarZ = androidx.compose.ui.node.k.z(aVar.j().z());
            if (l0VarZ.P()) {
                p0.c(l0VarZ).m0().B(l0VarZ);
                return true;
            }
        } else {
            a2Var.c0(i10, aVarI);
            while (aVarI != null) {
                a aVarI3 = aVarI.i();
                if (aVarI3 == null) {
                    return false;
                }
                if (aVarI3 == aVar) {
                    aVarI.p(aVar.i());
                    aVar.p(null);
                    return true;
                }
                aVarI = aVarI.i();
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean x(a aVar) {
        a aVar2 = this.f36121b;
        if (aVar2 == aVar) {
            this.f36121b = aVar2.i();
            aVar.p(null);
            return true;
        }
        a aVarI = aVar2 != null ? aVar2.i() : null;
        while (true) {
            a aVar3 = aVarI;
            a aVar4 = aVar2;
            aVar2 = aVar3;
            if (aVar2 == null) {
                return false;
            }
            if (aVar2 == aVar) {
                if (aVar4 != null) {
                    aVar4.p(aVar2.i());
                }
                aVar.p(null);
                return true;
            }
            aVarI = aVar2.i();
        }
    }

    private final long y(long j10) {
        return (j10 >> 3) << 3;
    }

    private final void z(a2<a> a2Var, int i10, Function1<? super a, Unit> function1) {
        a aVar = (a) a2Var.n(i10);
        while (aVar != null) {
            a aVarI = aVar.i();
            function1.invoke(aVar);
            aVar = aVarI;
        }
    }

    public final void A(@qd.m a aVar) {
        this.f36121b = aVar;
    }

    public final void B(long j10) {
        this.f36122c = j10;
    }

    public final void C(long j10) {
        this.f36124e = j10;
    }

    public final void D(@qd.m float[] fArr) {
        this.f36126g = fArr;
    }

    public final void E(long j10) {
        this.f36123d = j10;
    }

    public final void F(long j10) {
        this.f36125f = j10;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x008c A[LOOP:0: B:8:0x0023->B:25:0x008c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0096 A[EDGE_INSN: B:39:0x0096->B:27:0x0096 BREAK  A[LOOP:0: B:8:0x0023->B:25:0x008c], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void G(long j10) {
        long j11;
        long jD;
        int i10;
        if (this.f36122c > j10) {
            return;
        }
        long j12 = this.f36123d;
        long j13 = this.f36124e;
        float[] fArr = this.f36126g;
        a2<a> a2Var = this.f36120a;
        Object[] objArr = a2Var.f6157c;
        long[] jArr = a2Var.f6155a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i11 = 0;
            jD = Long.MAX_VALUE;
            while (true) {
                long j14 = jArr[i11];
                j11 = Long.MAX_VALUE;
                if ((((~j14) << 7) & j14 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i12 = 8 - ((~(i11 - length)) >>> 31);
                    long j15 = j14;
                    int i13 = 0;
                    while (i13 < i12) {
                        if ((j15 & 255) < 128) {
                            a aVarI = (a) objArr[(i11 << 3) + i13];
                            while (aVarI != null) {
                                int i14 = i11;
                                a aVar = aVarI;
                                jD = d(aVar, j12, j13, fArr, j10, jD);
                                i13 = i13;
                                aVarI = aVar.i();
                                i11 = i14;
                            }
                            i10 = i13;
                        } else {
                            i10 = i13;
                        }
                        j15 >>= 8;
                        i13 = i10 + 1;
                        i11 = i11;
                    }
                    int i15 = i11;
                    if (i12 != 8) {
                        break;
                    }
                    i11 = i15;
                    if (i11 != length) {
                        break;
                    } else {
                        i11++;
                    }
                } else if (i11 != length) {
                }
            }
        } else {
            j11 = Long.MAX_VALUE;
            jD = Long.MAX_VALUE;
        }
        a aVarI2 = this.f36121b;
        if (aVarI2 != null) {
            long jD2 = jD;
            while (aVarI2 != null) {
                jD2 = d(aVarI2, j12, j13, fArr, j10, jD2);
                aVarI2 = aVarI2.i();
            }
            jD = jD2;
        }
        if (jD == j11) {
            jD = -1;
        }
        this.f36122c = jD;
    }

    public final boolean H(long j10, long j11, @qd.m float[] fArr, int i10, int i11) {
        boolean z10;
        if (r.k(j11, this.f36123d)) {
            z10 = false;
        } else {
            this.f36123d = j11;
            z10 = true;
        }
        if (!r.k(j10, this.f36124e)) {
            this.f36124e = j10;
            z10 = true;
        }
        if (fArr != null) {
            this.f36126g = fArr;
            z10 = true;
        }
        long j12 = (((long) i10) << 32) | (((long) i11) & 4294967295L);
        if (j12 == this.f36125f) {
            return z10;
        }
        this.f36125f = j12;
        return true;
    }

    public final void f(long j10) {
        long j11 = this.f36123d;
        long j12 = this.f36124e;
        float[] fArr = this.f36126g;
        a aVar = this.f36121b;
        if (aVar != null) {
            for (a aVarI = aVar; aVarI != null; aVarI = aVarI.i()) {
                l0 l0VarZ = androidx.compose.ui.node.k.z(aVarI.j());
                long jE = p0.c(l0VarZ).m0().e(l0VarZ);
                aVarI.q(jE);
                aVarI.m((((long) (l0VarZ.getWidth() + ((int) (jE >> 32)))) << 32) | (((long) (l0VarZ.getHeight() + ((int) (jE & 4294967295L)))) & 4294967295L));
                e(aVarI, j11, j12, fArr, j10);
            }
        }
    }

    public final void g(long j10) {
        m mVar = this;
        long j11 = mVar.f36123d;
        long j12 = mVar.f36124e;
        float[] fArr = mVar.f36126g;
        a2<a> a2Var = mVar.f36120a;
        Object[] objArr = a2Var.f6157c;
        long[] jArr = a2Var.f6155a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            long j13 = jArr[i10];
            if ((((~j13) << 7) & j13 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8 - ((~(i10 - length)) >>> 31);
                long j14 = j13;
                int i12 = 0;
                while (i12 < i11) {
                    if ((j14 & 255) < 128) {
                        a aVarI = (a) objArr[(i10 << 3) + i12];
                        while (aVarI != null) {
                            int i13 = i12;
                            a aVar = aVarI;
                            mVar.e(aVar, j11, j12, fArr, j10);
                            aVarI = aVar.i();
                            mVar = this;
                            i12 = i13;
                        }
                    }
                    j14 >>= 8;
                    i12++;
                    mVar = this;
                }
                if (i11 != 8) {
                    return;
                }
            }
            if (i10 == length) {
                return;
            }
            i10++;
            mVar = this;
        }
    }

    public final void h(int i10, long j10, long j11, long j12) {
        a aVarI = (a) this.f36120a.n(i10);
        while (true) {
            a aVar = aVarI;
            if (aVar == null) {
                return;
            }
            aVarI = aVar.i();
            i(aVar, j10, j11, j12);
        }
    }

    public final void i(@qd.l a aVar, long j10, long j11, long j12) {
        long jG = aVar.g();
        long jK = aVar.k();
        long jE = aVar.e();
        boolean z10 = j12 - jG >= jK || jG == Long.MIN_VALUE;
        boolean z11 = jE == 0;
        boolean z12 = jK == 0;
        aVar.q(j10);
        aVar.m(j11);
        boolean z13 = !(z11 || z12) || z11;
        if (z10 && z13) {
            aVar.o(-1L);
            aVar.n(j12);
            aVar.b(j10, j11, this.f36123d, this.f36124e, this.f36126g);
        } else {
            if (z11) {
                return;
            }
            aVar.o(j12);
            long j13 = this.f36122c;
            long j14 = j12 + jE;
            if (j13 <= 0 || j14 >= j13) {
                return;
            }
            this.f36122c = j13;
        }
    }

    public final void j(@qd.l Function1<? super a, Unit> function1) {
        a2<a> a2Var = this.f36120a;
        Object[] objArr = a2Var.f6157c;
        long[] jArr = a2Var.f6155a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            long j10 = jArr[i10];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8 - ((~(i10 - length)) >>> 31);
                for (int i12 = 0; i12 < i11; i12++) {
                    if ((255 & j10) < 128) {
                        a aVar = (a) objArr[(i10 << 3) + i12];
                        for (a aVarI = aVar; aVarI != null; aVarI = aVarI.i()) {
                            if (aVar.g() == Long.MIN_VALUE) {
                                function1.invoke(aVar);
                            }
                        }
                    }
                    j10 >>= 8;
                }
                if (i11 != 8) {
                    return;
                }
            }
            if (i10 == length) {
                return;
            } else {
                i10++;
            }
        }
    }

    @qd.m
    public final a k() {
        return this.f36121b;
    }

    public final long l() {
        return this.f36122c;
    }

    @qd.l
    public final a2<a> m() {
        return this.f36120a;
    }

    public final long n() {
        return this.f36124e;
    }

    @qd.m
    public final float[] o() {
        return this.f36126g;
    }

    public final long p() {
        return this.f36123d;
    }

    public final long q() {
        return this.f36125f;
    }

    @qd.l
    public final j.a v(int i10, long j10, long j11, @qd.l androidx.compose.ui.node.j jVar, @qd.l Function1<? super l, Unit> function1) {
        a aVar = new a(i10, j10, j11 == 0 ? j10 : j11, jVar, function1);
        aVar.p(this.f36121b);
        this.f36121b = aVar;
        return aVar;
    }

    @qd.l
    public final j.a w(int i10, long j10, long j11, @qd.l androidx.compose.ui.node.j jVar, @qd.l Function1<? super l, Unit> function1) {
        long j12 = j11 == 0 ? j10 : j11;
        a2<a> a2Var = this.f36120a;
        a aVar = new a(i10, j10, j12, jVar, function1);
        t(a2Var, i10, aVar);
        return aVar;
    }
}