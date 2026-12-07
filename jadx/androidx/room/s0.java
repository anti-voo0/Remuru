package androidx.room;

import android.content.Context;
import android.content.Intent;
import androidx.annotation.c1;
import androidx.room.w0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ReplaceWith;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.SpreadBuilder;

/* JADX INFO: compiled from: InvalidationTracker.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Æ\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u0000 02\u00020\u0001:\u0003TRNBX\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u001d\u0010\t\u001a\u0019\u0012\u0004\u0012\u00020\u0005\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\u0002\b\b0\u0004\u0012\u0012\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\n\"\u00020\u0005¢\u0006\u0004\b\f\u0010\rB%\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\n\"\u00020\u0005¢\u0006\u0004\b\f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0017\u0010\u0016J\u0015\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00120\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001d\u001a\u00020\u000f2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0007H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u001fH\u0000¢\u0006\u0004\b!\u0010\"J\u0017\u0010%\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020#H\u0000¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\u000fH\u0080@¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u000fH\u0001¢\u0006\u0004\b)\u0010\u0011J\r\u0010*\u001a\u00020\u000f¢\u0006\u0004\b*\u0010\u0011J$\u0010,\u001a\u00020\u00142\u0012\u0010+\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\n\"\u00020\u0005H\u0087@¢\u0006\u0004\b,\u0010-J9\u00100\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00070/2\u0012\u0010+\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\n\"\u00020\u00052\b\b\u0002\u0010.\u001a\u00020\u0014H\u0007¢\u0006\u0004\b0\u00101J\u0017\u00102\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0017¢\u0006\u0004\b2\u00103J\u0017\u00104\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0000¢\u0006\u0004\b4\u00103J\u0017\u00105\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0017¢\u0006\u0004\b5\u00103J\u0017\u00106\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0017¢\u0006\u0004\b6\u00103J\u000f\u00107\u001a\u00020\u000fH\u0016¢\u0006\u0004\b7\u0010\u0011J\u000f\u00108\u001a\u00020\u000fH\u0017¢\u0006\u0004\b8\u0010\u0011J\u001d\u00109\u001a\u00020\u000f2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007H\u0000¢\u0006\u0004\b9\u0010\u001eJ;\u0010>\u001a\b\u0012\u0004\u0012\u00028\u00000=\"\u0004\b\u0000\u0010:2\u000e\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\n2\u000e\u0010<\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000;H\u0017¢\u0006\u0004\b>\u0010?JC\u0010A\u001a\b\u0012\u0004\u0012\u00028\u00000=\"\u0004\b\u0000\u0010:2\u000e\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\n2\u0006\u0010@\u001a\u00020\u00142\u000e\u0010<\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000;H\u0017¢\u0006\u0004\bA\u0010BJI\u0010D\u001a\b\u0012\u0004\u0012\u00028\u00000=\"\u0004\b\u0000\u0010:2\u000e\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\n2\u0006\u0010@\u001a\u00020\u00142\u0014\u0010<\u001a\u0010\u0012\u0004\u0012\u00020#\u0012\u0006\u0012\u0004\u0018\u00018\u00000CH\u0007¢\u0006\u0004\bD\u0010EJ'\u0010K\u001a\u00020\u000f2\u0006\u0010G\u001a\u00020F2\u0006\u0010H\u001a\u00020\u00052\u0006\u0010J\u001a\u00020IH\u0000¢\u0006\u0004\bK\u0010LJ\u000f\u0010M\u001a\u00020\u000fH\u0000¢\u0006\u0004\bM\u0010\u0011R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\bP\u0010QR \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR+\u0010\t\u001a\u0019\u0012\u0004\u0012\u00020\u0005\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\u0002\b\b0\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010SR\"\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\n8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bU\u0010V\u001a\u0004\bW\u0010XR\u0014\u0010\\\u001a\u00020Y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[R \u0010`\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020^0]8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010SR\u0018\u0010e\u001a\u00060aj\u0002`b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010dR\u0018\u0010 \u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010gR\u001a\u0010k\u001a\b\u0012\u0004\u0012\u00020\u000f0h8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010jR\u001a\u0010l\u001a\b\u0012\u0004\u0012\u00020\u000f0h8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010jR\u0014\u0010o\u001a\u00020m8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010nR\u0018\u0010q\u001a\u0004\u0018\u00010I8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u0010pR\u0018\u0010t\u001a\u0004\u0018\u00010r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u0010sR\u0014\u0010w\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bu\u0010v¨\u0006x"}, d2 = {"Landroidx/room/s0;", "", "Landroidx/room/u1;", "database", "", "", "shadowTablesMap", "", "Lkotlin/jvm/JvmSuppressWildcards;", "viewTables", "", "tableNames", "<init>", "(Landroidx/room/u1;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;)V", "(Landroidx/room/u1;[Ljava/lang/String;)V", "", "A", "()V", "Landroidx/room/s0$c;", "observer", "", "k", "(Landroidx/room/s0$c;)Z", "I", "", "t", "()Ljava/util/List;", "", "tableIds", "y", "(Ljava/util/Set;)V", "Landroidx/room/support/b;", "autoCloser", "J", "(Landroidx/room/support/b;)V", "Lu3/c;", "connection", "x", "(Lu3/c;)V", "L", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "M", "E", "tables", "D", "([Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "emitInitialState", "Lkotlinx/coroutines/flow/i;", "o", "([Ljava/lang/String;Z)Lkotlinx/coroutines/flow/i;", "j", "(Landroidx/room/s0$c;)V", "l", "m", "H", "F", "G", "z", "T", "Ljava/util/concurrent/Callable;", "computeFunction", "Landroidx/lifecycle/v0;", "q", "([Ljava/lang/String;Ljava/util/concurrent/Callable;)Landroidx/lifecycle/v0;", "inTransaction", "r", "([Ljava/lang/String;ZLjava/util/concurrent/Callable;)Landroidx/lifecycle/v0;", "Lkotlin/Function1;", "s", "([Ljava/lang/String;ZLkotlin/jvm/functions/Function1;)Landroidx/lifecycle/v0;", "Landroid/content/Context;", "context", "name", "Landroid/content/Intent;", "serviceIntent", "w", "(Landroid/content/Context;Ljava/lang/String;Landroid/content/Intent;)V", "K", "a", "Landroidx/room/u1;", "u", "()Landroidx/room/u1;", "b", "Ljava/util/Map;", "c", "d", "[Ljava/lang/String;", "v", "()[Ljava/lang/String;", "Landroidx/room/d3;", "e", "Landroidx/room/d3;", "implementation", "", "Landroidx/room/z0;", "f", "observerMap", "Ljava/util/concurrent/locks/ReentrantLock;", "Landroidx/room/concurrent/ReentrantLock;", "g", "Ljava/util/concurrent/locks/ReentrantLock;", "observerMapLock", "h", "Landroidx/room/support/b;", "Lkotlin/Function0;", "i", "Lkotlin/jvm/functions/Function0;", "onRefreshScheduled", "onRefreshCompleted", "Landroidx/room/o0;", "Landroidx/room/o0;", "invalidationLiveDataContainer", "Landroid/content/Intent;", "multiInstanceInvalidationIntent", "Landroidx/room/w0;", "Landroidx/room/w0;", "multiInstanceInvalidationClient", "n", "Ljava/lang/Object;", "trackerLock", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInvalidationTracker.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InvalidationTracker.android.kt\nandroidx/room/InvalidationTracker\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 ReentrantLock.kt\nandroidx/room/concurrent/ReentrantLockKt\n*L\n1#1,592:1\n827#2:593\n855#2,2:594\n1869#2,2:617\n1869#2,2:624\n1#3:596\n28#4,5:597\n28#4,5:602\n28#4,5:607\n28#4,5:612\n28#4,5:619\n*S KotlinDebug\n*F\n+ 1 InvalidationTracker.android.kt\nandroidx/room/InvalidationTracker\n*L\n183#1:593\n183#1:594,2\n351#1:617,2\n365#1:624,2\n274#1:597,5\n318#1:602,5\n322#1:607,5\n350#1:612,5\n364#1:619,5\n*E\n"})
public class s0 {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.l
    public static final a f62588o = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final u1 f62589a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Map<String, String> f62590b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final Map<String, Set<String>> f62591c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final String[] f62592d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final d3 f62593e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final Map<c, z0> f62594f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final ReentrantLock f62595g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.m
    private androidx.room.support.b f62596h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final Function0<Unit> f62597i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private final Function0<Unit> f62598j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private final o0 f62599k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.m
    private Intent f62600l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.m
    private w0 f62601m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.l
    private final Object f62602n;

    /* JADX INFO: compiled from: InvalidationTracker.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/room/s0$a;", "", "<init>", "()V", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: InvalidationTracker.android.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ.\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0012\u0010\rJ\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u001c\u001a\u0004\b\u001d\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u001e\u001a\u0004\b\u001f\u0010\u000f¨\u0006 "}, d2 = {"Landroidx/room/s0$b;", "", "Landroid/content/Context;", "context", "", "name", "Landroid/content/Intent;", "serviceIntent", "<init>", "(Landroid/content/Context;Ljava/lang/String;Landroid/content/Intent;)V", "a", "()Landroid/content/Context;", "b", "()Ljava/lang/String;", "c", "()Landroid/content/Intent;", "d", "(Landroid/content/Context;Ljava/lang/String;Landroid/content/Intent;)Landroidx/room/s0$b;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroid/content/Context;", "f", "Ljava/lang/String;", "g", "Landroid/content/Intent;", "h", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final Context f62603a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private final String f62604b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        private final Intent f62605c;

        public b(@qd.l Context context, @qd.l String name, @qd.l Intent serviceIntent) {
            Intrinsics.p(context, "context");
            Intrinsics.p(name, "name");
            Intrinsics.p(serviceIntent, "serviceIntent");
            this.f62603a = context;
            this.f62604b = name;
            this.f62605c = serviceIntent;
        }

        public static /* synthetic */ b e(b bVar, Context context, String str, Intent intent, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                context = bVar.f62603a;
            }
            if ((i10 & 2) != 0) {
                str = bVar.f62604b;
            }
            if ((i10 & 4) != 0) {
                intent = bVar.f62605c;
            }
            return bVar.d(context, str, intent);
        }

        @qd.l
        public final Context a() {
            return this.f62603a;
        }

        @qd.l
        public final String b() {
            return this.f62604b;
        }

        @qd.l
        public final Intent c() {
            return this.f62605c;
        }

        @qd.l
        public final b d(@qd.l Context context, @qd.l String name, @qd.l Intent serviceIntent) {
            Intrinsics.p(context, "context");
            Intrinsics.p(name, "name");
            Intrinsics.p(serviceIntent, "serviceIntent");
            return new b(context, name, serviceIntent);
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.g(this.f62603a, bVar.f62603a) && Intrinsics.g(this.f62604b, bVar.f62604b) && Intrinsics.g(this.f62605c, bVar.f62605c);
        }

        @qd.l
        public final Context f() {
            return this.f62603a;
        }

        @qd.l
        public final String g() {
            return this.f62604b;
        }

        @qd.l
        public final Intent h() {
            return this.f62605c;
        }

        public int hashCode() {
            return this.f62605c.hashCode() + androidx.compose.foundation.text.modifiers.k0.a(this.f62604b, this.f62603a.hashCode() * 31, 31);
        }

        @qd.l
        public String toString() {
            return "MultiInstanceClientInitState(context=" + this.f62603a + ", name=" + this.f62604b + ", serviceIntent=" + this.f62605c + ')';
        }
    }

    /* JADX INFO: compiled from: InvalidationTracker.android.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\"\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006B%\b\u0014\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0012\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003¢\u0006\u0004\b\u0005\u0010\tJ\u001d\u0010\f\u001a\u00020\u000b2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\nH&¢\u0006\u0004\b\f\u0010\rR\"\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00118PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Landroidx/room/s0$c;", "", "", "", "tables", "<init>", "([Ljava/lang/String;)V", "firstTable", "rest", "(Ljava/lang/String;[Ljava/lang/String;)V", "", "", "c", "(Ljava/util/Set;)V", "a", "[Ljava/lang/String;", "()[Ljava/lang/String;", "", "b", "()Z", "isRemote", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final String[] f62606a;

        public c(@qd.l String[] tables) {
            Intrinsics.p(tables, "tables");
            this.f62606a = tables;
        }

        @qd.l
        public final String[] a() {
            return this.f62606a;
        }

        public boolean b() {
            return this instanceof w0.c;
        }

        public abstract void c(@qd.l Set<String> set);

        protected c(@qd.l String firstTable, @qd.l String... rest) {
            Intrinsics.p(firstTable, "firstTable");
            Intrinsics.p(rest, "rest");
            SpreadBuilder spreadBuilder = new SpreadBuilder(2);
            spreadBuilder.a(firstTable);
            spreadBuilder.b(rest);
            this((String[]) spreadBuilder.d(new String[spreadBuilder.c()]));
        }
    }

    /* JADX INFO: compiled from: InvalidationTracker.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.room.InvalidationTracker$addObserver$1", f = "InvalidationTracker.android.kt", i = {}, l = {253}, m = "invokeSuspend", n = {}, s = {})
    static final class d extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f62607a;

        d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return s0.this.new d(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f62607a;
            if (i10 == 0) {
                ResultKt.n(obj);
                d3 d3Var = s0.this.f62593e;
                this.f62607a = 1;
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
            return ((d) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: InvalidationTracker.android.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final /* synthetic */ class e extends FunctionReferenceImpl implements Function1<Set<? extends Integer>, Unit> {
        e(Object obj) {
            super(1, obj, s0.class, "notifyInvalidatedObservers", "notifyInvalidatedObservers(Ljava/util/Set;)V", 0);
        }

        public final void i(Set<Integer> p02) {
            Intrinsics.p(p02, "p0");
            ((s0) this.receiver).y(p02);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Set<? extends Integer> set) {
            i(set);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: InvalidationTracker.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.room.InvalidationTracker$refreshVersionsSync$1", f = "InvalidationTracker.android.kt", i = {}, l = {345}, m = "invokeSuspend", n = {}, s = {})
    static final class f extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f62609a;

        f(Continuation<? super f> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return s0.this.new f(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f62609a;
            if (i10 == 0) {
                ResultKt.n(obj);
                Function0<Unit> function0 = s0.this.f62597i;
                Function0<Unit> function02 = s0.this.f62598j;
                this.f62609a = 1;
                if (s0.this.f62593e.y(new String[0], function0, function02, this) == coroutineSingletons) {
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
            return ((f) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: InvalidationTracker.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.room.InvalidationTracker$removeObserver$1", f = "InvalidationTracker.android.kt", i = {}, l = {310}, m = "invokeSuspend", n = {}, s = {})
    static final class g extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f62611a;

        g(Continuation<? super g> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return s0.this.new g(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f62611a;
            if (i10 == 0) {
                ResultKt.n(obj);
                d3 d3Var = s0.this.f62593e;
                this.f62611a = 1;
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
            return ((g) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: InvalidationTracker.android.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final /* synthetic */ class h extends FunctionReferenceImpl implements Function0<Unit> {
        h(Object obj) {
            super(0, obj, s0.class, "onAutoCloseCallback", "onAutoCloseCallback()V", 0);
        }

        public final void i() {
            ((s0) this.receiver).A();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            i();
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: InvalidationTracker.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.room.InvalidationTracker$syncBlocking$1", f = "InvalidationTracker.android.kt", i = {}, l = {152}, m = "invokeSuspend", n = {}, s = {})
    static final class i extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f62613a;

        i(Continuation<? super i> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return s0.this.new i(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f62613a;
            if (i10 == 0) {
                ResultKt.n(obj);
                s0 s0Var = s0.this;
                this.f62613a = 1;
                if (s0Var.L(this) == coroutineSingletons) {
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
            return ((i) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public s0(@qd.l u1 database, @qd.l Map<String, String> shadowTablesMap, @qd.l Map<String, Set<String>> viewTables, @qd.l String... tableNames) {
        Intrinsics.p(database, "database");
        Intrinsics.p(shadowTablesMap, "shadowTablesMap");
        Intrinsics.p(viewTables, "viewTables");
        Intrinsics.p(tableNames, "tableNames");
        this.f62589a = database;
        this.f62590b = shadowTablesMap;
        this.f62591c = viewTables;
        this.f62592d = tableNames;
        d3 d3Var = new d3(database, shadowTablesMap, viewTables, tableNames, database.P(), new e(this));
        this.f62593e = d3Var;
        this.f62594f = new LinkedHashMap();
        this.f62595g = new ReentrantLock();
        this.f62597i = new Function0() { // from class: androidx.room.p0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return s0.C(this.f62502a);
            }
        };
        this.f62598j = new Function0() { // from class: androidx.room.q0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return s0.B(this.f62582a);
            }
        };
        this.f62599k = new o0(database);
        this.f62602n = new Object();
        d3Var.G(new Function0() { // from class: androidx.room.r0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(s0.d(this.f62584a));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void A() {
        synchronized (this.f62602n) {
            try {
                w0 w0Var = this.f62601m;
                if (w0Var != null) {
                    List<c> listT = t();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : listT) {
                        if (!((c) obj).b()) {
                            arrayList.add(obj);
                        }
                    }
                    if (arrayList.isEmpty()) {
                        w0Var.m();
                    }
                }
                this.f62593e.E();
                Unit unit = Unit.f107790a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit B(s0 s0Var) {
        androidx.room.support.b bVar = s0Var.f62596h;
        if (bVar != null) {
            bVar.g();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit C(s0 s0Var) {
        androidx.room.support.b bVar = s0Var.f62596h;
        if (bVar != null) {
            bVar.l();
        }
        return Unit.f107790a;
    }

    private final boolean I(c cVar) {
        ReentrantLock reentrantLock = this.f62595g;
        reentrantLock.lock();
        try {
            z0 z0VarRemove = this.f62594f.remove(cVar);
            return z0VarRemove != null && this.f62593e.v(z0VarRemove.b());
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean d(s0 s0Var) {
        return !s0Var.f62589a.Q() || s0Var.f62589a.Z();
    }

    private final boolean k(c cVar) {
        Pair<String[], int[]> pairK = this.f62593e.K(cVar.a());
        String[] strArrA = pairK.a();
        int[] iArrB = pairK.b();
        z0 z0Var = new z0(cVar, iArrB, strArrA);
        ReentrantLock reentrantLock = this.f62595g;
        reentrantLock.lock();
        try {
            z0 z0VarPut = this.f62594f.containsKey(cVar) ? (z0) MapsKt.K(this.f62594f, cVar) : this.f62594f.put(cVar, z0Var);
            reentrantLock.unlock();
            return z0VarPut == null && this.f62593e.u(iArrB);
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public static /* synthetic */ kotlinx.coroutines.flow.i p(s0 s0Var, String[] strArr, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createFlow");
        }
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        return s0Var.o(strArr, z10);
    }

    private final List<c> t() {
        ReentrantLock reentrantLock = this.f62595g;
        reentrantLock.lock();
        try {
            return CollectionsKt.a6(this.f62594f.keySet());
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void y(Set<Integer> set) {
        ReentrantLock reentrantLock = this.f62595g;
        reentrantLock.lock();
        try {
            List listA6 = CollectionsKt.a6(this.f62594f.values());
            reentrantLock.unlock();
            Iterator it = listA6.iterator();
            while (it.hasNext()) {
                ((z0) it.next()).c(set);
            }
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @qd.m
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public final Object D(@qd.l String[] strArr, @qd.l Continuation<? super Boolean> continuation) {
        return this.f62593e.y(strArr, this.f62597i, this.f62598j, continuation);
    }

    public final void E() {
        this.f62593e.C(this.f62597i, this.f62598j);
    }

    public void F() {
        this.f62593e.C(this.f62597i, this.f62598j);
    }

    @androidx.annotation.n1
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public void G() {
        androidx.room.coroutines.t.a(new f(null));
    }

    @androidx.annotation.n1
    public void H(@qd.l c observer) {
        Intrinsics.p(observer, "observer");
        if (I(observer)) {
            androidx.room.coroutines.t.a(new g(null));
        }
    }

    public final void J(@qd.l androidx.room.support.b autoCloser) {
        Intrinsics.p(autoCloser, "autoCloser");
        this.f62596h = autoCloser;
        autoCloser.p(new h(this));
    }

    public final void K() {
        w0 w0Var = this.f62601m;
        if (w0Var != null) {
            w0Var.m();
        }
    }

    @qd.m
    public final Object L(@qd.l Continuation<? super Unit> continuation) {
        Object objJ = this.f62593e.J(continuation);
        return objJ == CoroutineSingletons.COROUTINE_SUSPENDED ? objJ : Unit.f107790a;
    }

    @androidx.annotation.n1
    public final void M() {
        androidx.room.coroutines.t.a(new i(null));
    }

    @androidx.annotation.n1
    public void j(@qd.l c observer) {
        Intrinsics.p(observer, "observer");
        if (k(observer)) {
            androidx.room.coroutines.t.a(new d(null));
        }
    }

    public final void l(@qd.l c observer) {
        Intrinsics.p(observer, "observer");
        if (!observer.b()) {
            throw new IllegalStateException("isRemote was false of observer argument");
        }
        k(observer);
    }

    @androidx.annotation.n1
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public void m(@qd.l c observer) {
        Intrinsics.p(observer, "observer");
        j(new i3(this, observer));
    }

    @JvmOverloads
    @qd.l
    public final kotlinx.coroutines.flow.i<Set<String>> n(@qd.l String... tables) {
        Intrinsics.p(tables, "tables");
        return p(this, tables, false, 2, null);
    }

    @JvmOverloads
    @qd.l
    public final kotlinx.coroutines.flow.i<Set<String>> o(@qd.l String[] tables, boolean z10) {
        Intrinsics.p(tables, "tables");
        Pair<String[], int[]> pairK = this.f62593e.K(tables);
        String[] strArrA = pairK.a();
        kotlinx.coroutines.flow.i<Set<String>> iVarQ = this.f62593e.q(strArrA, pairK.b(), z10);
        w0 w0Var = this.f62601m;
        kotlinx.coroutines.flow.i<Set<String>> iVarH = w0Var != null ? w0Var.h(strArrA) : null;
        return iVarH != null ? kotlinx.coroutines.flow.k.a1(iVarQ, iVarH) : iVarQ;
    }

    @Deprecated(message = "Replaced with overload that takes 'inTransaction 'parameter.", replaceWith = @ReplaceWith(expression = "createLiveData(tableNames, false, computeFunction", imports = {}))
    @qd.l
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public <T> androidx.lifecycle.v0<T> q(@qd.l String[] tableNames, @qd.l Callable<T> computeFunction) {
        Intrinsics.p(tableNames, "tableNames");
        Intrinsics.p(computeFunction, "computeFunction");
        return r(tableNames, false, computeFunction);
    }

    @qd.l
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public <T> androidx.lifecycle.v0<T> r(@qd.l String[] tableNames, boolean z10, @qd.l Callable<T> computeFunction) {
        Intrinsics.p(tableNames, "tableNames");
        Intrinsics.p(computeFunction, "computeFunction");
        this.f62593e.K(tableNames);
        return this.f62599k.a(tableNames, z10, computeFunction);
    }

    @qd.l
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public final <T> androidx.lifecycle.v0<T> s(@qd.l String[] tableNames, boolean z10, @qd.l Function1<? super u3.c, ? extends T> computeFunction) {
        Intrinsics.p(tableNames, "tableNames");
        Intrinsics.p(computeFunction, "computeFunction");
        this.f62593e.K(tableNames);
        return this.f62599k.b(tableNames, z10, computeFunction);
    }

    @qd.l
    public final u1 u() {
        return this.f62589a;
    }

    @qd.l
    public final String[] v() {
        return this.f62592d;
    }

    public final void w(@qd.l Context context, @qd.l String name, @qd.l Intent serviceIntent) {
        Intrinsics.p(context, "context");
        Intrinsics.p(name, "name");
        Intrinsics.p(serviceIntent, "serviceIntent");
        this.f62600l = serviceIntent;
        this.f62601m = new w0(context, name, this);
    }

    public final void x(@qd.l u3.c connection) {
        Intrinsics.p(connection, "connection");
        this.f62593e.p(connection);
        synchronized (this.f62602n) {
            try {
                w0 w0Var = this.f62601m;
                if (w0Var != null) {
                    Intent intent = this.f62600l;
                    if (intent == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    w0Var.l(intent);
                    Unit unit = Unit.f107790a;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void z(@qd.l Set<String> tables) {
        Intrinsics.p(tables, "tables");
        ReentrantLock reentrantLock = this.f62595g;
        reentrantLock.lock();
        try {
            List<z0> listA6 = CollectionsKt.a6(this.f62594f.values());
            reentrantLock.unlock();
            for (z0 z0Var : listA6) {
                if (!z0Var.a().b()) {
                    z0Var.d(tables);
                }
            }
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Deprecated(message = "No longer called by generated implementation")
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public s0(@qd.l u1 database, @qd.l String... tableNames) {
        this(database, MapsKt.z(), MapsKt.z(), (String[]) Arrays.copyOf(tableNames, tableNames.length));
        Intrinsics.p(database, "database");
        Intrinsics.p(tableNames, "tableNames");
    }
}