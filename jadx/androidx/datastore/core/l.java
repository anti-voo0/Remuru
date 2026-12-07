package androidx.datastore.core;

import androidx.annotation.b0;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.ExceptionsKt;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.flow.i0;
import kotlinx.coroutines.flow.y;
import kotlinx.coroutines.flow.z0;
import kotlinx.coroutines.j1;
import kotlinx.coroutines.m3;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.s0;
import kotlinx.coroutines.x;
import kotlinx.coroutines.z;
import org.apache.http.HttpStatus;
import org.objectweb.asm.w;

/* JADX INFO: compiled from: SingleProcessDataStore.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 W*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0003-35B\u0081\u0001\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012?\b\u0002\u0010\u0011\u001a9\u00125\u00123\b\u0001\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00000\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00100\t0\b\u0012\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u001a\u001a\u00020\u000f2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u0018H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001e\u001a\u00020\u000f2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u001cH\u0082@ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ\u0013\u0010 \u001a\u00020\u000fH\u0082@ø\u0001\u0000¢\u0006\u0004\b \u0010!J\u0013\u0010\"\u001a\u00020\u000fH\u0082@ø\u0001\u0000¢\u0006\u0004\b\"\u0010!J\u0013\u0010#\u001a\u00020\u000fH\u0082@ø\u0001\u0000¢\u0006\u0004\b#\u0010!J\u0013\u0010$\u001a\u00028\u0000H\u0082@ø\u0001\u0000¢\u0006\u0004\b$\u0010!J\u0013\u0010%\u001a\u00028\u0000H\u0082@ø\u0001\u0000¢\u0006\u0004\b%\u0010!JN\u0010)\u001a\u00028\u000021\u0010&\u001a-\b\u0001\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00100\t2\u0006\u0010(\u001a\u00020'H\u0082@ø\u0001\u0000¢\u0006\u0004\b)\u0010*J\u0013\u0010+\u001a\u00020\u000f*\u00020\u0004H\u0002¢\u0006\u0004\b+\u0010,JF\u0010-\u001a\u00028\u000021\u0010&\u001a-\b\u0001\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00100\tH\u0096@ø\u0001\u0000¢\u0006\u0004\b-\u0010.J\u001b\u00100\u001a\u00020\u000f2\u0006\u0010/\u001a\u00028\u0000H\u0080@ø\u0001\u0000¢\u0006\u0004\b0\u00101R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u00102R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R \u0010>\u001a\b\u0012\u0004\u0012\u00028\u0000098\u0016X\u0096\u0004¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\u0014\u0010B\u001a\u00020?8\u0002X\u0082D¢\u0006\u0006\n\u0004\b@\u0010AR\u001b\u0010G\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR&\u0010N\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000I0H8\u0002X\u0082\u0004¢\u0006\f\n\u0004\bJ\u0010K\u0012\u0004\bL\u0010MRR\u0010Q\u001a;\u00125\u00123\b\u0001\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00000\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00100\t\u0018\u00010\b8\u0002@\u0002X\u0082\u000eø\u0001\u0000¢\u0006\u0006\n\u0004\bO\u0010PR \u0010V\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000S0R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010U\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006X"}, d2 = {"Landroidx/datastore/core/l;", "T", "Landroidx/datastore/core/e;", "Lkotlin/Function0;", "Ljava/io/File;", "produceFile", "Landroidx/datastore/core/j;", "serializer", "", "Lkotlin/Function2;", "Landroidx/datastore/core/h;", "Lkotlin/ParameterName;", "name", "api", "Lkotlin/coroutines/Continuation;", "", "", "initTasksList", "Landroidx/datastore/core/a;", "corruptionHandler", "Lkotlinx/coroutines/r0;", "scope", "<init>", "(Lkotlin/jvm/functions/Function0;Landroidx/datastore/core/j;Ljava/util/List;Landroidx/datastore/core/a;Lkotlinx/coroutines/r0;)V", "Landroidx/datastore/core/l$b$a;", "read", "s", "(Landroidx/datastore/core/l$b$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/datastore/core/l$b$b;", "update", "t", "(Landroidx/datastore/core/l$b$b;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "v", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "w", "u", "y", "x", "transform", "Lkotlin/coroutines/CoroutineContext;", "callerContext", "z", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "p", "(Ljava/io/File;)V", "a", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "newData", "A", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/jvm/functions/Function0;", "b", "Landroidx/datastore/core/j;", "c", "Landroidx/datastore/core/a;", "d", "Lkotlinx/coroutines/r0;", "Lkotlinx/coroutines/flow/i;", "e", "Lkotlinx/coroutines/flow/i;", "getData", "()Lkotlinx/coroutines/flow/i;", "data", "", "f", "Ljava/lang/String;", "SCRATCH_SUFFIX", "g", "Lkotlin/Lazy;", "r", "()Ljava/io/File;", "file", "Lkotlinx/coroutines/flow/i0;", "Landroidx/datastore/core/m;", "h", "Lkotlinx/coroutines/flow/i0;", "q", "()V", "downstreamFlow", "i", "Ljava/util/List;", "initTasks", "Landroidx/datastore/core/k;", "Landroidx/datastore/core/l$b;", "j", "Landroidx/datastore/core/k;", "actor", "k", "datastore-core"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class l<T> implements androidx.datastore.core.e<T> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    public static final a f44598k = new a();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    @b0("activeFilesLock")
    private static final Set<String> f44599l = new LinkedHashSet();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    private static final Object f44600m = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Function0<File> f44601a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.datastore.core.j<T> f44602b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.datastore.core.a<T> f44603c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final r0 f44604d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.flow.i<T> f44605e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final String f44606f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final Lazy f44607g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final i0<androidx.datastore.core.m<T>> f44608h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.m
    private List<? extends Function2<? super androidx.datastore.core.h<T>, ? super Continuation<? super Unit>, ? extends Object>> f44609i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private final androidx.datastore.core.k<b<T>> f44610j;

    /* JADX INFO: compiled from: SingleProcessDataStore.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0002\b\t\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0000X\u0081\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u00018\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Landroidx/datastore/core/l$a;", "", "<init>", "()V", "", "", "activeFiles", "Ljava/util/Set;", "a", "()Ljava/util/Set;", "activeFilesLock", "Ljava/lang/Object;", "b", "()Ljava/lang/Object;", "datastore-core"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class a {
        private a() {
        }

        @qd.l
        public final Set<String> a() {
            return l.f44599l;
        }

        @qd.l
        public final Object b() {
            return l.f44600m;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: SingleProcessDataStore.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002:\u0002\u0006\tB\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004R\u001c\u0010\b\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00058&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0002\n\u000b¨\u0006\f"}, d2 = {"Landroidx/datastore/core/l$b;", "T", "", "<init>", "()V", "Landroidx/datastore/core/m;", "a", "()Landroidx/datastore/core/m;", "lastState", "b", "Landroidx/datastore/core/l$b$a;", "Landroidx/datastore/core/l$b$b;", "datastore-core"}, k = 1, mv = {1, 5, 1}, xi = 48)
    private static abstract class b<T> {

        /* JADX INFO: compiled from: SingleProcessDataStore.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000*\u0004\b\u0002\u0010\u00012\b\u0012\u0004\u0012\u00028\u00020\u0002B\u0017\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00028\u0002\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00028\u0002\u0018\u00010\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\t¨\u0006\n"}, d2 = {"Landroidx/datastore/core/l$b$a;", "T", "Landroidx/datastore/core/l$b;", "Landroidx/datastore/core/m;", "lastState", "<init>", "(Landroidx/datastore/core/m;)V", "a", "Landroidx/datastore/core/m;", "()Landroidx/datastore/core/m;", "datastore-core"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final class a<T> extends b<T> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @qd.m
            private final androidx.datastore.core.m<T> f44611a;

            public a(@qd.m androidx.datastore.core.m<T> mVar) {
                super(null);
                this.f44611a = mVar;
            }

            @Override // androidx.datastore.core.l.b
            @qd.m
            public androidx.datastore.core.m<T> a() {
                return this.f44611a;
            }
        }

        /* JADX INFO: renamed from: androidx.datastore.core.l$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SingleProcessDataStore.kt */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u0000*\u0004\b\u0002\u0010\u00012\b\u0012\u0004\u0012\u00028\u00020\u0002Bc\u00121\u0010\t\u001a-\b\u0001\u0012\u0013\u0012\u00118\u0002¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0003\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00020\n\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00028\u0002\u0018\u00010\f\u0012\u0006\u0010\u000f\u001a\u00020\u000eø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011RE\u0010\t\u001a-\b\u0001\u0012\u0013\u0012\u00118\u0002¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00038\u0006ø\u0001\u0000¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\"\u0010\r\u001a\n\u0012\u0004\u0012\u00028\u0002\u0018\u00010\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0012\u0010\u001bR\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u001c\u001a\u0004\b\u0019\u0010\u001d\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001e"}, d2 = {"Landroidx/datastore/core/l$b$b;", "T", "Landroidx/datastore/core/l$b;", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "t", "Lkotlin/coroutines/Continuation;", "", "transform", "Lkotlinx/coroutines/x;", "ack", "Landroidx/datastore/core/m;", "lastState", "Lkotlin/coroutines/CoroutineContext;", "callerContext", "<init>", "(Lkotlin/jvm/functions/Function2;Lkotlinx/coroutines/x;Landroidx/datastore/core/m;Lkotlin/coroutines/CoroutineContext;)V", "a", "Lkotlin/jvm/functions/Function2;", "d", "()Lkotlin/jvm/functions/Function2;", "b", "Lkotlinx/coroutines/x;", "()Lkotlinx/coroutines/x;", "c", "Landroidx/datastore/core/m;", "()Landroidx/datastore/core/m;", "Lkotlin/coroutines/CoroutineContext;", "()Lkotlin/coroutines/CoroutineContext;", "datastore-core"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final class C0384b<T> extends b<T> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @qd.l
            private final Function2<T, Continuation<? super T>, Object> f44612a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            @qd.l
            private final x<T> f44613b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            @qd.m
            private final androidx.datastore.core.m<T> f44614c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            @qd.l
            private final CoroutineContext f44615d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C0384b(@qd.l Function2<? super T, ? super Continuation<? super T>, ? extends Object> transform, @qd.l x<T> ack, @qd.m androidx.datastore.core.m<T> mVar, @qd.l CoroutineContext callerContext) {
                super(null);
                Intrinsics.p(transform, "transform");
                Intrinsics.p(ack, "ack");
                Intrinsics.p(callerContext, "callerContext");
                this.f44612a = transform;
                this.f44613b = ack;
                this.f44614c = mVar;
                this.f44615d = callerContext;
            }

            @Override // androidx.datastore.core.l.b
            @qd.m
            public androidx.datastore.core.m<T> a() {
                return this.f44614c;
            }

            @qd.l
            public final x<T> b() {
                return this.f44613b;
            }

            @qd.l
            public final CoroutineContext c() {
                return this.f44615d;
            }

            @qd.l
            public final Function2<T, Continuation<? super T>, Object> d() {
                return this.f44612a;
            }
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @qd.m
        public abstract androidx.datastore.core.m<T> a();

        private b() {
        }
    }

    /* JADX INFO: compiled from: SingleProcessDataStore.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\f\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\t\u0010\fJ'\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016¨\u0006\u0017"}, d2 = {"Landroidx/datastore/core/l$c;", "Ljava/io/OutputStream;", "Ljava/io/FileOutputStream;", "fileOutputStream", "<init>", "(Ljava/io/FileOutputStream;)V", "", "b", "", "write", "(I)V", "", "([B)V", "bytes", "off", "len", "([BII)V", "close", "()V", "flush", "a", "Ljava/io/FileOutputStream;", "()Ljava/io/FileOutputStream;", "datastore-core"}, k = 1, mv = {1, 5, 1}, xi = 48)
    private static final class c extends OutputStream implements AutoCloseable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final FileOutputStream f44616a;

        public c(@qd.l FileOutputStream fileOutputStream) {
            Intrinsics.p(fileOutputStream, "fileOutputStream");
            this.f44616a = fileOutputStream;
        }

        @qd.l
        public final FileOutputStream a() {
            return this.f44616a;
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() throws IOException {
            this.f44616a.flush();
        }

        @Override // java.io.OutputStream
        public void write(int i10) throws IOException {
            this.f44616a.write(i10);
        }

        @Override // java.io.OutputStream
        public void write(@qd.l byte[] b10) throws IOException {
            Intrinsics.p(b10, "b");
            this.f44616a.write(b10);
        }

        @Override // java.io.OutputStream
        public void write(@qd.l byte[] bytes, int i10, int i11) throws IOException {
            Intrinsics.p(bytes, "bytes");
            this.f44616a.write(bytes, i10, i11);
        }
    }

    /* JADX INFO: compiled from: SingleProcessDataStore.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\n"}, d2 = {"<anonymous>", "", "T", "it", ""}, k = 3, mv = {1, 5, 1}, xi = 48)
    static final class d extends Lambda implements Function1<Throwable, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ l<T> f44617b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(l<T> lVar) {
            super(1);
            this.f44617b = lVar;
        }

        public final void d(@qd.m Throwable th) {
            if (th != null) {
                ((l) this.f44617b).f44608h.setValue(new androidx.datastore.core.g(th));
            }
            a aVar = l.f44598k;
            aVar.getClass();
            Object obj = l.f44600m;
            l<T> lVar = this.f44617b;
            synchronized (obj) {
                aVar.getClass();
                l.f44599l.remove(lVar.r().getAbsolutePath());
                Unit unit = Unit.f107790a;
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
            d(th);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: SingleProcessDataStore.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"T", "Landroidx/datastore/core/l$b;", "msg", "", "ex", "", "<anonymous>", "(Landroidx/datastore/core/l$b;Ljava/lang/Throwable;)V"}, k = 3, mv = {1, 5, 1})
    static final class e extends Lambda implements Function2<b<T>, Throwable, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final e f44618b = new e(2);

        e() {
            super(2);
        }

        public final void d(@qd.l b<T> msg, @qd.m Throwable th) {
            Intrinsics.p(msg, "msg");
            if (msg instanceof b.C0384b) {
                x<T> xVarB = ((b.C0384b) msg).b();
                if (th == null) {
                    th = new CancellationException("DataStore scope was cancelled before updateData could complete");
                }
                xVarB.g(th);
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Object obj, Throwable th) {
            d((b) obj, th);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: SingleProcessDataStore.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Landroidx/datastore/core/l$b;", "msg", "", "<anonymous>", "(Landroidx/datastore/core/l$b;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "androidx.datastore.core.SingleProcessDataStore$actor$3", f = "SingleProcessDataStore.kt", i = {}, l = {239, 242}, m = "invokeSuspend", n = {}, s = {})
    static final class f extends SuspendLambda implements Function2<b<T>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f44619a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f44620b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ l<T> f44621c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(l<T> lVar, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f44621c = lVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.l
        public final Continuation<Unit> create(@qd.m Object obj, @qd.l Continuation<?> continuation) {
            f fVar = new f(this.f44621c, continuation);
            fVar.f44620b = obj;
            return fVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x002e, code lost:
        
            if (r4.f44621c.s((androidx.datastore.core.l.b.a) r5, r4) == r0) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x003f, code lost:
        
            if (r4.f44621c.t((androidx.datastore.core.l.b.C0384b) r5, r4) == r0) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0041, code lost:
        
            return r0;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@qd.l Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f44619a;
            if (i10 == 0) {
                ResultKt.n(obj);
                b bVar = (b) this.f44620b;
                if (bVar instanceof b.a) {
                    this.f44619a = 1;
                } else if (bVar instanceof b.C0384b) {
                    this.f44619a = 2;
                }
            } else {
                if (i10 != 1 && i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        @qd.m
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@qd.l b<T> bVar, @qd.m Continuation<? super Unit> continuation) {
            return ((f) create(bVar, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: SingleProcessDataStore.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lkotlinx/coroutines/flow/j;", "", "<anonymous>", "(Lkotlinx/coroutines/flow/j;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "androidx.datastore.core.SingleProcessDataStore$data$1", f = "SingleProcessDataStore.kt", i = {}, l = {w.f117655d2}, m = "invokeSuspend", n = {}, s = {})
    static final class g extends SuspendLambda implements Function2<kotlinx.coroutines.flow.j<? super T>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f44622a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f44623b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ l<T> f44624c;

        /* JADX INFO: compiled from: SingleProcessDataStore.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Landroidx/datastore/core/m;", "it", "", "<anonymous>", "(Landroidx/datastore/core/m;)Z"}, k = 3, mv = {1, 5, 1})
        @DebugMetadata(c = "androidx.datastore.core.SingleProcessDataStore$data$1$1", f = "SingleProcessDataStore.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class a extends SuspendLambda implements Function2<androidx.datastore.core.m<T>, Continuation<? super Boolean>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f44625a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f44626b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ androidx.datastore.core.m<T> f44627c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(androidx.datastore.core.m<T> mVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f44627c = mVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @qd.l
            public final Continuation<Unit> create(@qd.m Object obj, @qd.l Continuation<?> continuation) {
                a aVar = new a(this.f44627c, continuation);
                aVar.f44626b = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @qd.m
            public final Object invokeSuspend(@qd.l Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.f44625a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                androidx.datastore.core.m<T> mVar = (androidx.datastore.core.m) this.f44626b;
                androidx.datastore.core.m<T> mVar2 = this.f44627c;
                boolean z10 = false;
                if (!(mVar2 instanceof androidx.datastore.core.b) && !(mVar2 instanceof androidx.datastore.core.g) && mVar == mVar2) {
                    z10 = true;
                }
                return Boolean.valueOf(z10);
            }

            @Override // kotlin.jvm.functions.Function2
            @qd.m
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(@qd.l androidx.datastore.core.m<T> mVar, @qd.m Continuation<? super Boolean> continuation) {
                return ((a) create(mVar, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX INFO: compiled from: SafeCollector.common.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J!\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\b¸\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/i;", "Lkotlinx/coroutines/flow/j;", "collector", "", "collect", "(Lkotlinx/coroutines/flow/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/e0$h", "kotlinx-coroutines-core"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final class b implements kotlinx.coroutines.flow.i<T> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ kotlinx.coroutines.flow.i f44628a;

            /* JADX INFO: compiled from: Collect.kt */
            @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001b\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007¸\u0006\u0006"}, d2 = {"kotlinx/coroutines/flow/FlowKt__CollectKt$collect$3", "Lkotlinx/coroutines/flow/j;", "value", "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/e0$h$b", "kotlinx-coroutines-core"}, k = 1, mv = {1, 5, 1}, xi = 48)
            public static final class a implements kotlinx.coroutines.flow.j<androidx.datastore.core.m<T>> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ kotlinx.coroutines.flow.j f44629a;

                /* JADX INFO: renamed from: androidx.datastore.core.l$g$b$a$a, reason: collision with other inner class name */
                @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
                @DebugMetadata(c = "androidx.datastore.core.SingleProcessDataStore$data$1$invokeSuspend$$inlined$map$1$2", f = "SingleProcessDataStore.kt", i = {}, l = {w.f117755x2}, m = "emit", n = {}, s = {})
                public static final class C0385a extends ContinuationImpl {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    /* synthetic */ Object f44630a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    int f44631b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    Object f44632c;

                    public C0385a(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @qd.m
                    public final Object invokeSuspend(@qd.l Object obj) {
                        this.f44630a = obj;
                        this.f44631b |= Integer.MIN_VALUE;
                        return a.this.emit(null, this);
                    }
                }

                public a(kotlinx.coroutines.flow.j jVar) {
                    this.f44629a = jVar;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.j
                @qd.m
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public Object emit(Object obj, @qd.l Continuation continuation) throws Throwable {
                    C0385a c0385a;
                    if (continuation instanceof C0385a) {
                        c0385a = (C0385a) continuation;
                        int i10 = c0385a.f44631b;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c0385a.f44631b = i10 - Integer.MIN_VALUE;
                        } else {
                            c0385a = new C0385a(continuation);
                        }
                    }
                    Object obj2 = c0385a.f44630a;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i11 = c0385a.f44631b;
                    if (i11 == 0) {
                        ResultKt.n(obj2);
                        kotlinx.coroutines.flow.j jVar = this.f44629a;
                        androidx.datastore.core.m mVar = (androidx.datastore.core.m) obj;
                        if (mVar instanceof androidx.datastore.core.i) {
                            throw ((androidx.datastore.core.i) mVar).a();
                        }
                        if (mVar instanceof androidx.datastore.core.g) {
                            throw ((androidx.datastore.core.g) mVar).a();
                        }
                        if (!(mVar instanceof androidx.datastore.core.b)) {
                            if (mVar instanceof androidx.datastore.core.n) {
                                throw new IllegalStateException("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                            }
                            throw new NoWhenBranchMatchedException();
                        }
                        Object objC = ((androidx.datastore.core.b) mVar).c();
                        c0385a.f44631b = 1;
                        if (jVar.emit(objC, c0385a) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.n(obj2);
                    }
                    return Unit.f107790a;
                }
            }

            public b(kotlinx.coroutines.flow.i iVar) {
                this.f44628a = iVar;
            }

            @Override // kotlinx.coroutines.flow.i
            @qd.m
            public Object collect(@qd.l kotlinx.coroutines.flow.j jVar, @qd.l Continuation continuation) {
                Object objCollect = this.f44628a.collect(new a(jVar), continuation);
                return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.f107790a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(l<T> lVar, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f44624c = lVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.l
        public final Continuation<Unit> create(@qd.m Object obj, @qd.l Continuation<?> continuation) {
            g gVar = new g(this.f44624c, continuation);
            gVar.f44623b = obj;
            return gVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f44622a;
            if (i10 == 0) {
                ResultKt.n(obj);
                kotlinx.coroutines.flow.j jVar = (kotlinx.coroutines.flow.j) this.f44623b;
                androidx.datastore.core.m mVar = (androidx.datastore.core.m) ((l) this.f44624c).f44608h.getValue();
                if (!(mVar instanceof androidx.datastore.core.b)) {
                    ((l) this.f44624c).f44610j.e(new b.a(mVar));
                }
                b bVar = new b(new y.e(((l) this.f44624c).f44608h, new a(mVar, null)));
                this.f44622a = 1;
                if (kotlinx.coroutines.flow.k.m0(jVar, bVar, this) == coroutineSingletons) {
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
        @qd.m
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@qd.l kotlinx.coroutines.flow.j<? super T> jVar, @qd.m Continuation<? super Unit> continuation) {
            return ((g) create(jVar, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: SingleProcessDataStore.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\n"}, d2 = {"<anonymous>", "Ljava/io/File;", "T"}, k = 3, mv = {1, 5, 1}, xi = 48)
    static final class h extends Lambda implements Function0<File> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ l<T> f44634b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(l<T> lVar) {
            super(0);
            this.f44634b = lVar;
        }

        @Override // kotlin.jvm.functions.Function0
        @qd.l
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final File invoke() {
            File file = (File) ((l) this.f44634b).f44601a.invoke();
            String it = file.getAbsolutePath();
            a aVar = l.f44598k;
            aVar.getClass();
            synchronized (l.f44600m) {
                aVar.getClass();
                if (l.f44599l.contains(it)) {
                    throw new IllegalStateException(("There are multiple DataStores active for the same file: " + file + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
                }
                aVar.getClass();
                Set set = l.f44599l;
                Intrinsics.o(it, "it");
                set.add(it);
            }
            return file;
        }
    }

    /* JADX INFO: compiled from: SingleProcessDataStore.kt */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    @DebugMetadata(c = "androidx.datastore.core.SingleProcessDataStore", f = "SingleProcessDataStore.kt", i = {1, 1}, l = {276, 281, 284}, m = "handleUpdate", n = {"update", "$this$handleUpdate_u24lambda_u2d0"}, s = {"L$0", "L$1"})
    static final class i extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f44635a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f44636b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f44637c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f44638d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ l<T> f44639e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f44640f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(l<T> lVar, Continuation<? super i> continuation) {
            super(continuation);
            this.f44639e = lVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f44638d = obj;
            this.f44640f |= Integer.MIN_VALUE;
            return this.f44639e.t(null, this);
        }
    }

    /* JADX INFO: compiled from: SingleProcessDataStore.kt */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    @DebugMetadata(c = "androidx.datastore.core.SingleProcessDataStore", f = "SingleProcessDataStore.kt", i = {0, 0, 1, 1, 1, 2}, l = {322, 348, 505}, m = "readAndInit", n = {"updateLock", "initData", "updateLock", "initData", "initializationComplete", "$this$withLock_u24default$iv"}, s = {"L$1", "L$2", "L$1", "L$2", "L$3", "L$3"})
    static final class j extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f44641a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f44642b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f44643c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f44644d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f44645e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Object f44646f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        /* synthetic */ Object f44647g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ l<T> f44648h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f44649i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(l<T> lVar, Continuation<? super j> continuation) {
            super(continuation);
            this.f44648h = lVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f44647g = obj;
            this.f44649i |= Integer.MIN_VALUE;
            return this.f44648h.u(this);
        }
    }

    /* JADX INFO: compiled from: SingleProcessDataStore.kt */
    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001JF\u0010\t\u001a\u00028\u000021\u0010\b\u001a-\b\u0001\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0002H\u0096@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, d2 = {"androidx/datastore/core/l$k", "Landroidx/datastore/core/h;", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "t", "Lkotlin/coroutines/Continuation;", "", "transform", "a", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "datastore-core"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class k implements androidx.datastore.core.h<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.sync.a f44650a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Ref.BooleanRef f44651b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef<T> f44652c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ l<T> f44653d;

        /* JADX INFO: compiled from: SingleProcessDataStore.kt */
        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
        @DebugMetadata(c = "androidx.datastore.core.SingleProcessDataStore$readAndInit$api$1", f = "SingleProcessDataStore.kt", i = {0, 0, 1, 2, 2}, l = {503, 337, 339}, m = "updateData", n = {"transform", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv", "newData"}, s = {"L$0", "L$1", "L$0", "L$0", "L$2"})
        static final class a extends ContinuationImpl {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f44654a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Object f44655b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            Object f44656c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            Object f44657d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            Object f44658e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            /* synthetic */ Object f44659f;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            int f44661h;

            a(Continuation<? super a> continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @qd.m
            public final Object invokeSuspend(@qd.l Object obj) {
                this.f44659f = obj;
                this.f44661h |= Integer.MIN_VALUE;
                return k.this.a(null, this);
            }
        }

        k(kotlinx.coroutines.sync.a aVar, Ref.BooleanRef booleanRef, Ref.ObjectRef<T> objectRef, l<T> lVar) {
            this.f44650a = aVar;
            this.f44651b = booleanRef;
            this.f44652c = objectRef;
            this.f44653d = lVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:38:0x00b8 A[Catch: all -> 0x0054, TRY_LEAVE, TryCatch #0 {all -> 0x0054, blocks: (B:21:0x0050, B:36:0x00b0, B:38:0x00b8), top: B:53:0x0050 }] */
        /* JADX WARN: Removed duplicated region for block: B:43:0x00ce  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // androidx.datastore.core.h
        @qd.m
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Object a(@qd.l Function2<? super T, ? super Continuation<? super T>, ? extends Object> function2, @qd.l Continuation<? super T> continuation) throws Throwable {
            a aVar;
            kotlinx.coroutines.sync.a aVar2;
            l lVar;
            Ref.BooleanRef booleanRef;
            Ref.ObjectRef<T> objectRef;
            kotlinx.coroutines.sync.a aVar3;
            kotlinx.coroutines.sync.a aVar4;
            l lVar2;
            T t10;
            Ref.ObjectRef<T> objectRef2;
            if (continuation instanceof a) {
                aVar = (a) continuation;
                int i10 = aVar.f44661h;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    aVar.f44661h = i10 - Integer.MIN_VALUE;
                } else {
                    aVar = new a(continuation);
                }
            }
            Object obj = aVar.f44659f;
            Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = aVar.f44661h;
            try {
                if (i11 == 0) {
                    ResultKt.n(obj);
                    aVar2 = this.f44650a;
                    Ref.BooleanRef booleanRef2 = this.f44651b;
                    Ref.ObjectRef<T> objectRef3 = this.f44652c;
                    lVar = this.f44653d;
                    aVar.f44654a = function2;
                    aVar.f44655b = aVar2;
                    aVar.f44656c = booleanRef2;
                    aVar.f44657d = objectRef3;
                    aVar.f44658e = lVar;
                    aVar.f44661h = 1;
                    if (aVar2.h(null, aVar) != obj2) {
                        booleanRef = booleanRef2;
                        objectRef = objectRef3;
                    }
                    return obj2;
                }
                if (i11 != 1) {
                    if (i11 != 2) {
                        if (i11 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        t10 = (T) aVar.f44656c;
                        objectRef2 = (Ref.ObjectRef) aVar.f44655b;
                        aVar3 = (kotlinx.coroutines.sync.a) aVar.f44654a;
                        try {
                            ResultKt.n(obj);
                            objectRef2.f108336a = t10;
                            objectRef = objectRef2;
                            T t11 = objectRef.f108336a;
                            aVar3.i(null);
                            return t11;
                        } catch (Throwable th) {
                            th = th;
                            aVar3.i(null);
                            throw th;
                        }
                    }
                    l lVar3 = (l) aVar.f44656c;
                    objectRef = (Ref.ObjectRef) aVar.f44655b;
                    aVar4 = (kotlinx.coroutines.sync.a) aVar.f44654a;
                    try {
                        ResultKt.n(obj);
                        lVar2 = lVar3;
                        if (!Intrinsics.g(obj, objectRef.f108336a)) {
                            aVar3 = aVar4;
                            T t112 = objectRef.f108336a;
                            aVar3.i(null);
                            return t112;
                        }
                        aVar.f44654a = aVar4;
                        aVar.f44655b = objectRef;
                        aVar.f44656c = obj;
                        aVar.f44661h = 3;
                        if (lVar2.A(obj, aVar) != obj2) {
                            t10 = (T) obj;
                            objectRef2 = objectRef;
                            aVar3 = aVar4;
                            objectRef2.f108336a = t10;
                            objectRef = objectRef2;
                            T t1122 = objectRef.f108336a;
                            aVar3.i(null);
                            return t1122;
                        }
                        return obj2;
                    } catch (Throwable th2) {
                        th = th2;
                        aVar3 = aVar4;
                        aVar3.i(null);
                        throw th;
                    }
                }
                l lVar4 = (l) aVar.f44658e;
                objectRef = (Ref.ObjectRef) aVar.f44657d;
                booleanRef = (Ref.BooleanRef) aVar.f44656c;
                kotlinx.coroutines.sync.a aVar5 = (kotlinx.coroutines.sync.a) aVar.f44655b;
                Function2<? super T, ? super Continuation<? super T>, ? extends Object> function22 = (Function2) aVar.f44654a;
                ResultKt.n(obj);
                lVar = lVar4;
                function2 = function22;
                aVar2 = aVar5;
                if (booleanRef.f108329a) {
                    throw new IllegalStateException("InitializerApi.updateData should not be called after initialization is complete.");
                }
                T t12 = objectRef.f108336a;
                aVar.f44654a = aVar2;
                aVar.f44655b = objectRef;
                aVar.f44656c = lVar;
                aVar.f44657d = null;
                aVar.f44658e = null;
                aVar.f44661h = 2;
                Object objInvoke = function2.invoke(t12, aVar);
                if (objInvoke != obj2) {
                    aVar4 = aVar2;
                    obj = objInvoke;
                    lVar2 = lVar;
                    if (!Intrinsics.g(obj, objectRef.f108336a)) {
                    }
                }
                return obj2;
            } catch (Throwable th3) {
                th = th3;
                aVar3 = aVar2;
                aVar3.i(null);
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.core.l$l, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SingleProcessDataStore.kt */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    @DebugMetadata(c = "androidx.datastore.core.SingleProcessDataStore", f = "SingleProcessDataStore.kt", i = {0}, l = {302}, m = "readAndInitOrPropagateAndThrowFailure", n = {"this"}, s = {"L$0"})
    static final class C0386l extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f44662a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f44663b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ l<T> f44664c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f44665d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0386l(l<T> lVar, Continuation<? super C0386l> continuation) {
            super(continuation);
            this.f44664c = lVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f44663b = obj;
            this.f44665d |= Integer.MIN_VALUE;
            return this.f44664c.v(this);
        }
    }

    /* JADX INFO: compiled from: SingleProcessDataStore.kt */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    @DebugMetadata(c = "androidx.datastore.core.SingleProcessDataStore", f = "SingleProcessDataStore.kt", i = {0}, l = {311}, m = "readAndInitOrPropagateFailure", n = {"this"}, s = {"L$0"})
    static final class m extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f44666a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f44667b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ l<T> f44668c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f44669d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(l<T> lVar, Continuation<? super m> continuation) {
            super(continuation);
            this.f44668c = lVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f44667b = obj;
            this.f44669d |= Integer.MIN_VALUE;
            return this.f44668c.w(this);
        }
    }

    /* JADX INFO: compiled from: SingleProcessDataStore.kt */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    @DebugMetadata(c = "androidx.datastore.core.SingleProcessDataStore", f = "SingleProcessDataStore.kt", i = {0}, l = {381}, m = "readData", n = {"this"}, s = {"L$0"})
    static final class n extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f44670a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f44671b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f44672c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f44673d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ l<T> f44674e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f44675f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        n(l<T> lVar, Continuation<? super n> continuation) {
            super(continuation);
            this.f44674e = lVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f44673d = obj;
            this.f44675f |= Integer.MIN_VALUE;
            return this.f44674e.x(this);
        }
    }

    /* JADX INFO: compiled from: SingleProcessDataStore.kt */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    @DebugMetadata(c = "androidx.datastore.core.SingleProcessDataStore", f = "SingleProcessDataStore.kt", i = {0, 1, 2, 2}, l = {359, 362, 365}, m = "readDataOrHandleCorruption", n = {"this", "ex", "ex", "newData"}, s = {"L$0", "L$1", "L$0", "L$1"})
    static final class o extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f44676a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f44677b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f44678c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ l<T> f44679d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f44680e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        o(l<T> lVar, Continuation<? super o> continuation) {
            super(continuation);
            this.f44679d = lVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f44678c = obj;
            this.f44680e |= Integer.MIN_VALUE;
            return this.f44679d.y(this);
        }
    }

    /* JADX INFO: compiled from: SingleProcessDataStore.kt */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    @DebugMetadata(c = "androidx.datastore.core.SingleProcessDataStore", f = "SingleProcessDataStore.kt", i = {0, 0, 0}, l = {402, HttpStatus.SC_GONE}, m = "transformAndWrite", n = {"this", "curDataAndHash", "curData"}, s = {"L$0", "L$1", "L$2"})
    static final class p extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f44681a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f44682b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f44683c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f44684d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ l<T> f44685e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f44686f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        p(l<T> lVar, Continuation<? super p> continuation) {
            super(continuation);
            this.f44685e = lVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f44684d = obj;
            this.f44686f |= Integer.MIN_VALUE;
            return this.f44685e.z(null, null, this);
        }
    }

    /* JADX INFO: compiled from: SingleProcessDataStore.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@"}, d2 = {"T", "Lkotlinx/coroutines/r0;", "<anonymous>"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "androidx.datastore.core.SingleProcessDataStore$transformAndWrite$newData$1", f = "SingleProcessDataStore.kt", i = {}, l = {402}, m = "invokeSuspend", n = {}, s = {})
    static final class q extends SuspendLambda implements Function2<r0, Continuation<? super T>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f44687a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<T, Continuation<? super T>, Object> f44688b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ T f44689c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        q(Function2<? super T, ? super Continuation<? super T>, ? extends Object> function2, T t10, Continuation<? super q> continuation) {
            super(2, continuation);
            this.f44688b = function2;
            this.f44689c = t10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.l
        public final Continuation<Unit> create(@qd.m Object obj, @qd.l Continuation<?> continuation) {
            return new q(this.f44688b, this.f44689c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f44687a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                return obj;
            }
            ResultKt.n(obj);
            Function2<T, Continuation<? super T>, Object> function2 = this.f44688b;
            T t10 = this.f44689c;
            this.f44687a = 1;
            Object objInvoke = function2.invoke(t10, this);
            return objInvoke == coroutineSingletons ? coroutineSingletons : objInvoke;
        }

        @Override // kotlin.jvm.functions.Function2
        @qd.m
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@qd.l r0 r0Var, @qd.m Continuation<? super T> continuation) {
            return ((q) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: SingleProcessDataStore.kt */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    @DebugMetadata(c = "androidx.datastore.core.SingleProcessDataStore", f = "SingleProcessDataStore.kt", i = {0, 0, 0}, l = {426}, m = "writeData$datastore_core", n = {"this", "scratchFile", "stream"}, s = {"L$0", "L$1", "L$4"})
    static final class r extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f44690a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f44691b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f44692c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f44693d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f44694e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        /* synthetic */ Object f44695f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ l<T> f44696g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f44697h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        r(l<T> lVar, Continuation<? super r> continuation) {
            super(continuation);
            this.f44696g = lVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f44695f = obj;
            this.f44697h |= Integer.MIN_VALUE;
            return this.f44696g.A(null, this);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public l(Function0 function0, androidx.datastore.core.j jVar, List list, androidx.datastore.core.a aVar, r0 r0Var, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        List list2 = (i10 & 4) != 0 ? EmptyList.f107855a : list;
        androidx.datastore.core.a aVar2 = (i10 & 8) != 0 ? new u1.a() : aVar;
        if ((i10 & 16) != 0) {
            j1 j1Var = j1.f110513a;
            kotlinx.coroutines.scheduling.c cVar = kotlinx.coroutines.scheduling.c.f110636d;
            a0 a0VarC = m3.c(null, 1, null);
            cVar.getClass();
            r0Var = s0.a(CoroutineContext.Element.DefaultImpls.d(cVar, a0VarC));
        }
        this(function0, jVar, list2, aVar2, r0Var);
    }

    private final void p(File file) throws IOException {
        File parentFile = file.getCanonicalFile().getParentFile();
        if (parentFile == null) {
            return;
        }
        parentFile.mkdirs();
        if (!parentFile.isDirectory()) {
            throw new IOException(Intrinsics.C("Unable to create parent directories of ", file));
        }
    }

    private static /* synthetic */ void q() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final File r() {
        return (File) this.f44607g.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object s(b.a<T> aVar, Continuation<? super Unit> continuation) {
        androidx.datastore.core.m<T> value = this.f44608h.getValue();
        if (!(value instanceof androidx.datastore.core.b)) {
            if (value instanceof androidx.datastore.core.i) {
                if (value == aVar.a()) {
                    Object objW = w(continuation);
                    return objW == CoroutineSingletons.COROUTINE_SUSPENDED ? objW : Unit.f107790a;
                }
            } else {
                if (Intrinsics.g(value, androidx.datastore.core.n.f44698a)) {
                    Object objW2 = w(continuation);
                    return objW2 == CoroutineSingletons.COROUTINE_SUSPENDED ? objW2 : Unit.f107790a;
                }
                if (value instanceof androidx.datastore.core.g) {
                    throw new IllegalStateException("Can't read in final state.");
                }
            }
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00b9, code lost:
    
        if (r9 == r1) goto L46;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v10, types: [androidx.datastore.core.l] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r8v0, types: [androidx.datastore.core.l, androidx.datastore.core.l<T>, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v0, types: [androidx.datastore.core.l$b$b, androidx.datastore.core.l$b$b<T>, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15, types: [androidx.datastore.core.l$b$b] */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3, types: [kotlinx.coroutines.x] */
    /* JADX WARN: Type inference failed for: r9v32 */
    /* JADX WARN: Type inference failed for: r9v33 */
    /* JADX WARN: Type inference failed for: r9v34 */
    /* JADX WARN: Type inference failed for: r9v35 */
    /* JADX WARN: Type inference failed for: r9v36 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object t(b.C0384b<T> c0384b, Continuation<? super Unit> continuation) {
        i iVar;
        ?? r92;
        x xVarB;
        androidx.datastore.core.m<T> value;
        ?? r22;
        Object objZ;
        ?? r93;
        x xVar;
        if (continuation instanceof i) {
            iVar = (i) continuation;
            int i10 = iVar.f44640f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                iVar.f44640f = i10 - Integer.MIN_VALUE;
            } else {
                iVar = new i(this, continuation);
            }
        }
        Object objA = iVar.f44638d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = iVar.f44640f;
        boolean z10 = true;
        try {
        } catch (Throwable th) {
            th = th;
        }
        if (i11 != 0) {
            if (i11 == 1) {
                xVar = (x) iVar.f44635a;
            } else if (i11 == 2) {
                x xVar2 = (x) iVar.f44637c;
                l lVar = (l) iVar.f44636b;
                b.C0384b c0384b2 = (b.C0384b) iVar.f44635a;
                ResultKt.n(objA);
                xVarB = xVar2;
                r22 = lVar;
                r93 = (b.C0384b<T>) c0384b2;
            } else {
                if (i11 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                xVar = (b.C0384b<T>) ((x) iVar.f44635a);
            }
            ResultKt.n(objA);
            c0384b = xVar;
            Result.b(objA);
            r92 = c0384b;
            z.d(r92, objA);
            return Unit.f107790a;
        }
        ResultKt.n(objA);
        xVarB = c0384b.b();
        try {
            Result.Companion companion = Result.f107742b;
            value = this.f44608h.getValue();
        } catch (Throwable th2) {
            th = th2;
            c0384b = xVarB;
            Result.Companion companion2 = Result.f107742b;
            objA = ResultKt.a(th);
            r92 = c0384b;
        }
        if (value instanceof androidx.datastore.core.b) {
            Function2 function2D = c0384b.d();
            CoroutineContext coroutineContextC = c0384b.c();
            iVar.f44635a = xVarB;
            iVar.f44640f = 1;
            objZ = z(function2D, coroutineContextC, iVar);
            if (objZ == coroutineSingletons) {
            }
            x xVar3 = xVarB;
            objA = objZ;
            c0384b = xVar3;
            Result.b(objA);
            r92 = c0384b;
            z.d(r92, objA);
            return Unit.f107790a;
        }
        if (!(value instanceof androidx.datastore.core.i)) {
            z10 = value instanceof androidx.datastore.core.n;
        }
        if (!z10) {
            if (value instanceof androidx.datastore.core.g) {
                throw ((androidx.datastore.core.g) value).a();
            }
            throw new NoWhenBranchMatchedException();
        }
        if (value != c0384b.a()) {
            throw ((androidx.datastore.core.i) value).a();
        }
        iVar.f44635a = c0384b;
        iVar.f44636b = this;
        iVar.f44637c = xVarB;
        iVar.f44640f = 2;
        if (v(iVar) != coroutineSingletons) {
            r22 = this;
            r93 = c0384b;
        }
        return coroutineSingletons;
        Function2 function2D2 = r93.d();
        CoroutineContext coroutineContextC2 = r93.c();
        iVar.f44635a = xVarB;
        iVar.f44636b = null;
        iVar.f44637c = null;
        iVar.f44640f = 3;
        objZ = r22.z(function2D2, coroutineContextC2, iVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [androidx.datastore.core.l, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7, types: [androidx.datastore.core.l] */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [androidx.datastore.core.l] */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r13v0, types: [androidx.datastore.core.l, androidx.datastore.core.l<T>, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Continuation<? super Unit> continuation) {
        j jVar;
        kotlinx.coroutines.sync.a aVarB;
        Ref.ObjectRef objectRef;
        ?? r10;
        Ref.ObjectRef objectRef2;
        ?? r12;
        Ref.ObjectRef objectRef3;
        k kVar;
        Iterator<T> it;
        kotlinx.coroutines.sync.a aVar;
        Ref.BooleanRef booleanRef;
        Ref.BooleanRef booleanRef2;
        j jVar2;
        ?? r02;
        Ref.ObjectRef objectRef4;
        kotlinx.coroutines.sync.a aVar2;
        ?? r03;
        if (continuation instanceof j) {
            jVar = (j) continuation;
            int i10 = jVar.f44649i;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                jVar.f44649i = i10 - Integer.MIN_VALUE;
            } else {
                jVar = new j(this, continuation);
            }
        }
        T t10 = (T) jVar.f44647g;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = jVar.f44649i;
        if (i11 == 0) {
            ResultKt.n(t10);
            if (!(Intrinsics.g(this.f44608h.getValue(), androidx.datastore.core.n.f44698a) || (this.f44608h.getValue() instanceof androidx.datastore.core.i))) {
                throw new IllegalStateException("Check failed.");
            }
            aVarB = kotlinx.coroutines.sync.g.b(false, 1, null);
            objectRef = new Ref.ObjectRef();
            jVar.f44641a = this;
            jVar.f44642b = aVarB;
            jVar.f44643c = objectRef;
            jVar.f44644d = objectRef;
            jVar.f44649i = 1;
            t10 = (T) y(jVar);
            if (t10 != coroutineSingletons) {
                r10 = this;
                objectRef2 = objectRef;
            }
            return coroutineSingletons;
        }
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                aVar2 = (kotlinx.coroutines.sync.a) jVar.f44644d;
                booleanRef2 = (Ref.BooleanRef) jVar.f44643c;
                objectRef4 = (Ref.ObjectRef) jVar.f44642b;
                l lVar = (l) jVar.f44641a;
                ResultKt.n(t10);
                r03 = lVar;
                try {
                    booleanRef2.f108329a = true;
                    Unit unit = Unit.f107790a;
                    aVar2.i(null);
                    i0<androidx.datastore.core.m<T>> i0Var = r03.f44608h;
                    T t11 = objectRef4.f108336a;
                    i0Var.setValue(new androidx.datastore.core.b(t11, t11 != null ? t11.hashCode() : 0));
                    return unit;
                } catch (Throwable th) {
                    aVar2.i(null);
                    throw th;
                }
            }
            it = (Iterator) jVar.f44646f;
            kVar = (k) jVar.f44645e;
            booleanRef = (Ref.BooleanRef) jVar.f44644d;
            objectRef3 = (Ref.ObjectRef) jVar.f44643c;
            aVar = (kotlinx.coroutines.sync.a) jVar.f44642b;
            l lVar2 = (l) jVar.f44641a;
            ResultKt.n(t10);
            r12 = lVar2;
            while (it.hasNext()) {
                Function2 function2 = (Function2) it.next();
                jVar.f44641a = r12;
                jVar.f44642b = aVar;
                jVar.f44643c = objectRef3;
                jVar.f44644d = booleanRef;
                jVar.f44645e = kVar;
                jVar.f44646f = it;
                jVar.f44649i = 2;
                if (function2.invoke(kVar, jVar) == coroutineSingletons) {
                    break;
                }
            }
            jVar2 = jVar;
            booleanRef2 = booleanRef;
            objectRef2 = objectRef3;
            aVarB = aVar;
            r02 = r12;
            r02.f44609i = null;
            jVar2.f44641a = r02;
            jVar2.f44642b = objectRef2;
            jVar2.f44643c = booleanRef2;
            jVar2.f44644d = aVarB;
            jVar2.f44645e = null;
            jVar2.f44646f = null;
            jVar2.f44649i = 3;
            if (aVarB.h(null, jVar2) != coroutineSingletons) {
                objectRef4 = objectRef2;
                aVar2 = aVarB;
                r03 = r02;
                booleanRef2.f108329a = true;
                Unit unit2 = Unit.f107790a;
                aVar2.i(null);
                i0<androidx.datastore.core.m<T>> i0Var2 = r03.f44608h;
                T t112 = objectRef4.f108336a;
                i0Var2.setValue(new androidx.datastore.core.b(t112, t112 != null ? t112.hashCode() : 0));
                return unit2;
            }
            return coroutineSingletons;
        }
        objectRef = (Ref.ObjectRef) jVar.f44644d;
        objectRef2 = (Ref.ObjectRef) jVar.f44643c;
        aVarB = (kotlinx.coroutines.sync.a) jVar.f44642b;
        l lVar3 = (l) jVar.f44641a;
        ResultKt.n(t10);
        r10 = lVar3;
        objectRef.f108336a = t10;
        Ref.BooleanRef booleanRef3 = new Ref.BooleanRef();
        k kVar2 = new k(aVarB, booleanRef3, objectRef2, r10);
        List<? extends Function2<? super androidx.datastore.core.h<T>, ? super Continuation<? super Unit>, ? extends Object>> list = r10.f44609i;
        if (list == null) {
            booleanRef2 = booleanRef3;
            jVar2 = jVar;
            r02 = r10;
            r02.f44609i = null;
            jVar2.f44641a = r02;
            jVar2.f44642b = objectRef2;
            jVar2.f44643c = booleanRef2;
            jVar2.f44644d = aVarB;
            jVar2.f44645e = null;
            jVar2.f44646f = null;
            jVar2.f44649i = 3;
            if (aVarB.h(null, jVar2) != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        r12 = r10;
        objectRef3 = objectRef2;
        kVar = kVar2;
        it = list.iterator();
        aVar = aVarB;
        booleanRef = booleanRef3;
        while (it.hasNext()) {
        }
        jVar2 = jVar;
        booleanRef2 = booleanRef;
        objectRef2 = objectRef3;
        aVarB = aVar;
        r02 = r12;
        r02.f44609i = null;
        jVar2.f44641a = r02;
        jVar2.f44642b = objectRef2;
        jVar2.f44643c = booleanRef2;
        jVar2.f44644d = aVarB;
        jVar2.f44645e = null;
        jVar2.f44646f = null;
        jVar2.f44649i = 3;
        if (aVarB.h(null, jVar2) != coroutineSingletons) {
        }
        return coroutineSingletons;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object v(Continuation<? super Unit> continuation) throws Throwable {
        C0386l c0386l;
        l lVar;
        if (continuation instanceof C0386l) {
            c0386l = (C0386l) continuation;
            int i10 = c0386l.f44665d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c0386l.f44665d = i10 - Integer.MIN_VALUE;
            } else {
                c0386l = new C0386l(this, continuation);
            }
        }
        Object obj = c0386l.f44663b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = c0386l.f44665d;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            lVar = (l) c0386l.f44662a;
            try {
                ResultKt.n(obj);
                return Unit.f107790a;
            } catch (Throwable th) {
                th = th;
                lVar.f44608h.setValue(new androidx.datastore.core.i(th));
                throw th;
            }
        }
        ResultKt.n(obj);
        try {
            c0386l.f44662a = this;
            c0386l.f44665d = 1;
            if (u(c0386l) == coroutineSingletons) {
                return coroutineSingletons;
            }
            return Unit.f107790a;
        } catch (Throwable th2) {
            th = th2;
            lVar = this;
            lVar.f44608h.setValue(new androidx.datastore.core.i(th));
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object w(Continuation<? super Unit> continuation) {
        m mVar;
        l lVar;
        if (continuation instanceof m) {
            mVar = (m) continuation;
            int i10 = mVar.f44669d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                mVar.f44669d = i10 - Integer.MIN_VALUE;
            } else {
                mVar = new m(this, continuation);
            }
        }
        Object obj = mVar.f44667b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = mVar.f44669d;
        if (i11 == 0) {
            ResultKt.n(obj);
            try {
                mVar.f44666a = this;
                mVar.f44669d = 1;
                if (u(mVar) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } catch (Throwable th) {
                th = th;
                lVar = this;
                lVar.f44608h.setValue(new androidx.datastore.core.i(th));
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            lVar = (l) mVar.f44666a;
            try {
                ResultKt.n(obj);
            } catch (Throwable th2) {
                th = th2;
                lVar.f44608h.setValue(new androidx.datastore.core.i(th));
            }
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r0v11, types: [androidx.datastore.core.l] */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v2, types: [androidx.datastore.core.l$n, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [androidx.datastore.core.l] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.io.FileInputStream, java.io.InputStream, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r6v9, types: [androidx.datastore.core.j, androidx.datastore.core.j<T>] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object x(Continuation<? super T> continuation) throws FileNotFoundException {
        ?? nVar;
        ?? fileInputStream;
        Throwable th;
        ?? r22;
        if (continuation instanceof n) {
            n nVar2 = (n) continuation;
            int i10 = nVar2.f44675f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                nVar2.f44675f = i10 - Integer.MIN_VALUE;
                nVar = nVar2;
            } else {
                nVar = new n(this, continuation);
            }
        }
        Object objQ = nVar.f44673d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = nVar.f44675f;
        try {
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                th = (Throwable) nVar.f44672c;
                fileInputStream = (Closeable) nVar.f44671b;
                nVar = (l) nVar.f44670a;
                try {
                    ResultKt.n(objQ);
                    r22 = fileInputStream;
                    return objQ;
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        throw th;
                    } finally {
                        CloseableKt.a(fileInputStream, th);
                    }
                }
            }
            ResultKt.n(objQ);
            try {
                fileInputStream = new FileInputStream(r());
                try {
                    androidx.datastore.core.j<T> jVar = this.f44602b;
                    nVar.f44670a = this;
                    nVar.f44671b = fileInputStream;
                    nVar.f44672c = null;
                    nVar.f44675f = 1;
                    objQ = jVar.Q(fileInputStream, nVar);
                    if (objQ == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    th = null;
                    r22 = fileInputStream;
                    return objQ;
                } catch (Throwable th3) {
                    th = th3;
                    nVar = this;
                    throw th;
                }
            } catch (FileNotFoundException e10) {
                e = e10;
                nVar = this;
                if (nVar.r().exists()) {
                    throw e;
                }
                return nVar.f44602b.O();
            }
        } catch (FileNotFoundException e11) {
            e = e11;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0083 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0084 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [androidx.datastore.core.l, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v6, types: [androidx.datastore.core.l] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [androidx.datastore.core.l] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r7v0, types: [androidx.datastore.core.l, androidx.datastore.core.l<T>, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object y(Continuation<? super T> continuation) throws CorruptionException, FileNotFoundException {
        o oVar;
        ?? r22;
        Object objA;
        CorruptionException corruptionException;
        ?? r42;
        CorruptionException corruptionException2;
        if (continuation instanceof o) {
            oVar = (o) continuation;
            int i10 = oVar.f44680e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                oVar.f44680e = i10 - Integer.MIN_VALUE;
            } else {
                oVar = new o(this, continuation);
            }
        }
        Object obj = oVar.f44678c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = oVar.f44680e;
        if (i11 == 0) {
            ResultKt.n(obj);
            try {
                oVar.f44676a = this;
                oVar.f44680e = 1;
                Object objX = x(oVar);
                if (objX != coroutineSingletons) {
                    return objX;
                }
            } catch (CorruptionException e10) {
                e = e10;
                r22 = this;
                androidx.datastore.core.a<T> aVar = r22.f44603c;
                oVar.f44676a = r22;
                oVar.f44677b = e;
                oVar.f44680e = 2;
                objA = aVar.a(e, oVar);
                if (objA != coroutineSingletons) {
                }
            }
        } else {
            if (i11 != 1) {
                if (i11 != 2) {
                    if (i11 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Object obj2 = oVar.f44677b;
                    corruptionException2 = (CorruptionException) oVar.f44676a;
                    try {
                        ResultKt.n(obj);
                        return obj2;
                    } catch (IOException e11) {
                        e = e11;
                        ExceptionsKt.a(corruptionException2, e);
                        throw corruptionException2;
                    }
                }
                corruptionException = (CorruptionException) oVar.f44677b;
                l lVar = (l) oVar.f44676a;
                ResultKt.n(obj);
                r42 = lVar;
                try {
                    oVar.f44676a = corruptionException;
                    oVar.f44677b = obj;
                    oVar.f44680e = 3;
                    return r42.A(obj, oVar) != coroutineSingletons ? coroutineSingletons : obj;
                } catch (IOException e12) {
                    e = e12;
                    corruptionException2 = corruptionException;
                    ExceptionsKt.a(corruptionException2, e);
                    throw corruptionException2;
                }
            }
            r22 = (l) oVar.f44676a;
            try {
                ResultKt.n(obj);
                return obj;
            } catch (CorruptionException e13) {
                e = e13;
            }
        }
        androidx.datastore.core.a<T> aVar2 = r22.f44603c;
        oVar.f44676a = r22;
        oVar.f44677b = e;
        oVar.f44680e = 2;
        objA = aVar2.a(e, oVar);
        if (objA != coroutineSingletons) {
            ?? r62 = r22;
            corruptionException = e;
            obj = objA;
            r42 = r62;
            oVar.f44676a = corruptionException;
            oVar.f44677b = obj;
            oVar.f44680e = 3;
            if (r42.A(obj, oVar) != coroutineSingletons) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object z(Function2<? super T, ? super Continuation<? super T>, ? extends Object> function2, CoroutineContext coroutineContext, Continuation<? super T> continuation) {
        p pVar;
        androidx.datastore.core.b bVar;
        Object obj;
        l lVar;
        Object obj2;
        l lVar2;
        if (continuation instanceof p) {
            pVar = (p) continuation;
            int i10 = pVar.f44686f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                pVar.f44686f = i10 - Integer.MIN_VALUE;
            } else {
                pVar = new p(this, continuation);
            }
        }
        Object obj3 = pVar.f44684d;
        Object obj4 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = pVar.f44686f;
        if (i11 == 0) {
            ResultKt.n(obj3);
            androidx.datastore.core.b bVar2 = (androidx.datastore.core.b) this.f44608h.getValue();
            bVar2.a();
            Object objC = bVar2.c();
            q qVar = new q(function2, objC, null);
            pVar.f44681a = this;
            pVar.f44682b = bVar2;
            pVar.f44683c = objC;
            pVar.f44686f = 1;
            Object objH = kotlinx.coroutines.i.h(coroutineContext, qVar, pVar);
            if (objH != obj4) {
                bVar = bVar2;
                obj3 = objH;
                obj = objC;
                lVar = this;
            }
            return obj4;
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            obj2 = pVar.f44682b;
            l lVar3 = (l) pVar.f44681a;
            ResultKt.n(obj3);
            lVar2 = lVar3;
            lVar2.f44608h.setValue(new androidx.datastore.core.b(obj2, obj2 == null ? obj2.hashCode() : 0));
            return obj2;
        }
        obj = pVar.f44683c;
        bVar = (androidx.datastore.core.b) pVar.f44682b;
        l lVar4 = (l) pVar.f44681a;
        ResultKt.n(obj3);
        lVar = lVar4;
        bVar.a();
        if (Intrinsics.g(obj, obj3)) {
            return obj;
        }
        pVar.f44681a = lVar;
        pVar.f44682b = obj3;
        pVar.f44683c = null;
        pVar.f44686f = 2;
        if (lVar.A(obj3, pVar) != obj4) {
            obj2 = obj3;
            lVar2 = lVar;
            lVar2.f44608h.setValue(new androidx.datastore.core.b(obj2, obj2 == null ? obj2.hashCode() : 0));
            return obj2;
        }
        return obj4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r10v5, types: [java.io.File, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v9, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.io.FileOutputStream, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v9, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.io.File, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v9, types: [java.io.FileOutputStream] */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A(T t10, @qd.l Continuation<? super Unit> continuation) throws IOException {
        r rVar;
        ?? file;
        ?? fileOutputStream;
        l<T> lVar;
        ?? r92;
        Throwable th;
        if (continuation instanceof r) {
            rVar = (r) continuation;
            int i10 = rVar.f44697h;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                rVar.f44697h = i10 - Integer.MIN_VALUE;
            } else {
                rVar = new r(this, continuation);
            }
        }
        Object obj = rVar.f44695f;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = rVar.f44697h;
        ?? r42 = 1;
        try {
            if (i11 == 0) {
                ResultKt.n(obj);
                p(r());
                file = new File(Intrinsics.C(r().getAbsolutePath(), this.f44606f));
                try {
                    fileOutputStream = new FileOutputStream((File) file);
                    try {
                        androidx.datastore.core.j<T> jVar = this.f44602b;
                        c cVar = new c(fileOutputStream);
                        rVar.f44690a = this;
                        rVar.f44691b = file;
                        rVar.f44692c = fileOutputStream;
                        rVar.f44693d = null;
                        rVar.f44694e = fileOutputStream;
                        rVar.f44697h = 1;
                        if (jVar.P(t10, cVar, rVar) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        lVar = this;
                        r42 = file;
                        r92 = fileOutputStream;
                        th = null;
                        fileOutputStream = fileOutputStream;
                    } catch (Throwable th2) {
                        th = th2;
                        r42 = file;
                        throw th;
                    }
                } catch (IOException e10) {
                    e = e10;
                    if (file.exists()) {
                        file.delete();
                    }
                    throw e;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                FileOutputStream fileOutputStream2 = (FileOutputStream) rVar.f44694e;
                th = (Throwable) rVar.f44693d;
                fileOutputStream = (Closeable) rVar.f44692c;
                r42 = (File) rVar.f44691b;
                lVar = (l) rVar.f44690a;
                try {
                    ResultKt.n(obj);
                    fileOutputStream = fileOutputStream;
                    r42 = r42;
                    r92 = fileOutputStream2;
                } catch (Throwable th3) {
                    th = th3;
                    try {
                        throw th;
                    } catch (Throwable th4) {
                        CloseableKt.a(fileOutputStream, th);
                        throw th4;
                    }
                }
            }
            r92.getFD().sync();
            Unit unit = Unit.f107790a;
            CloseableKt.a(fileOutputStream, th);
            if (r42.renameTo(lVar.r())) {
                return unit;
            }
            throw new IOException("Unable to rename " + r42 + ".This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");
        } catch (IOException e11) {
            e = e11;
            file = r42;
        }
    }

    @Override // androidx.datastore.core.e
    @qd.m
    public Object a(@qd.l Function2<? super T, ? super Continuation<? super T>, ? extends Object> function2, @qd.l Continuation<? super T> continuation) {
        x xVarC = z.c(null, 1, null);
        this.f44610j.e(new b.C0384b(function2, xVarC, this.f44608h.getValue(), continuation.getContext()));
        return xVarC.f(continuation);
    }

    @Override // androidx.datastore.core.e
    @qd.l
    public kotlinx.coroutines.flow.i<T> getData() {
        return this.f44605e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public l(@qd.l Function0<? extends File> produceFile, @qd.l androidx.datastore.core.j<T> serializer, @qd.l List<? extends Function2<? super androidx.datastore.core.h<T>, ? super Continuation<? super Unit>, ? extends Object>> initTasksList, @qd.l androidx.datastore.core.a<T> corruptionHandler, @qd.l r0 scope) {
        Intrinsics.p(produceFile, "produceFile");
        Intrinsics.p(serializer, "serializer");
        Intrinsics.p(initTasksList, "initTasksList");
        Intrinsics.p(corruptionHandler, "corruptionHandler");
        Intrinsics.p(scope, "scope");
        this.f44601a = produceFile;
        this.f44602b = serializer;
        this.f44603c = corruptionHandler;
        this.f44604d = scope;
        this.f44605e = kotlinx.coroutines.flow.k.I0(new g(this, null));
        this.f44606f = ".tmp";
        this.f44607g = LazyKt.c(new h(this));
        this.f44608h = z0.a(androidx.datastore.core.n.f44698a);
        this.f44609i = CollectionsKt.a6(initTasksList);
        this.f44610j = new androidx.datastore.core.k<>(scope, new d(this), e.f44618b, new f(this, null));
    }
}