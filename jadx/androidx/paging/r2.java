package androidx.paging;

import androidx.annotation.c1;
import androidx.paging.o1;
import androidx.paging.w3;
import java.lang.ref.WeakReference;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ReplaceWith;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: PagedList.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\n\b'\u0018\u0000 z*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0006PHLTDXBA\b\u0000\u0012\u0010\u0010\u0005\u001a\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010H\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J)\u0010\u001b\u001a\u00020\u00192\u0018\u0010\u001a\u001a\u0014\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u0016H'¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u0013H'¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0019H&¢\u0006\u0004\b \u0010!J\u001f\u0010$\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020\u00172\u0006\u0010#\u001a\u00020\u0018H\u0017¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0019H\u0016¢\u0006\u0004\b&\u0010!J\u0019\u0010)\u001a\u00020\u00192\b\u0010(\u001a\u0004\u0018\u00010'H\u0007¢\u0006\u0004\b)\u0010*J\u001f\u0010-\u001a\u00020\u00192\u0006\u0010+\u001a\u00020\u00172\u0006\u0010,\u001a\u00020\u0018H\u0000¢\u0006\u0004\b-\u0010%J\u001a\u0010.\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u001d\u001a\u00020\u0013H\u0096\u0002¢\u0006\u0004\b.\u0010/J\u0015\u00100\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u0013¢\u0006\u0004\b0\u0010\u001fJ\u0013\u00102\u001a\b\u0012\u0004\u0012\u00028\u000001¢\u0006\u0004\b2\u00103J'\u00105\u001a\u00020\u00192\u0018\u00104\u001a\u0014\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u0016¢\u0006\u0004\b5\u0010\u001cJ'\u00106\u001a\u00020\u00192\u0018\u00104\u001a\u0014\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u0016¢\u0006\u0004\b6\u0010\u001cJ'\u00109\u001a\u00020\u00192\u000e\u00107\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001012\u0006\u0010\u001a\u001a\u000208H\u0007¢\u0006\u0004\b9\u0010:J\u0015\u0010;\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u000208¢\u0006\u0004\b;\u0010<J\u0015\u0010=\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u000208¢\u0006\u0004\b=\u0010<J\u001f\u0010@\u001a\u00020\u00192\u0006\u0010>\u001a\u00020\u00132\u0006\u0010?\u001a\u00020\u0013H\u0000¢\u0006\u0004\b@\u0010AJ\u001f\u0010B\u001a\u00020\u00192\u0006\u0010>\u001a\u00020\u00132\u0006\u0010?\u001a\u00020\u0013H\u0007¢\u0006\u0004\bB\u0010AJ\u001f\u0010C\u001a\u00020\u00192\u0006\u0010>\u001a\u00020\u00132\u0006\u0010?\u001a\u00020\u0013H\u0007¢\u0006\u0004\bC\u0010AR$\u0010\u0005\u001a\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00028\u00000\u00048\u0017X\u0096\u0004¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR\u001a\u0010\u0007\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010KR\u001a\u0010\t\u001a\u00020\b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010OR \u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010SR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\bT\u0010U\u001a\u0004\bV\u0010WR$\u0010(\u001a\u0004\u0018\u00010'8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010*R\u001a\u0010_\u001a\u00020\u00138\u0000X\u0080\u0004¢\u0006\f\n\u0004\b]\u0010-\u001a\u0004\b^\u0010\u0015R \u0010d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002080a0`8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010cR2\u0010f\u001a \u0012\u001c\u0012\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u00160a0`8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010cR$\u0010k\u001a\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00028\u00000g8FX\u0087\u0004¢\u0006\f\u0012\u0004\bj\u0010!\u001a\u0004\bh\u0010iR\u0014\u0010m\u001a\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bl\u0010\u0015R\u0016\u0010p\u001a\u0004\u0018\u00010\u00018&X¦\u0004¢\u0006\u0006\u001a\u0004\bn\u0010oR\u0014\u0010t\u001a\u00020q8&X¦\u0004¢\u0006\u0006\u001a\u0004\br\u0010sR\u0011\u0010u\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0015R\u0014\u0010w\u001a\u00020q8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bv\u0010sR\u0011\u0010y\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\bx\u0010\u0015¨\u0006{"}, d2 = {"Landroidx/paging/r2;", "", "T", "Ljava/util/AbstractList;", "Landroidx/paging/w3;", "pagingSource", "Lkotlinx/coroutines/r0;", "coroutineScope", "Lkotlinx/coroutines/m0;", "notifyDispatcher", "Landroidx/paging/a3;", "storage", "Landroidx/paging/r2$e;", "config", "<init>", "(Landroidx/paging/w3;Lkotlinx/coroutines/r0;Lkotlinx/coroutines/m0;Landroidx/paging/a3;Landroidx/paging/r2$e;)V", "Landroidx/paging/a4;", "Y", "()Landroidx/paging/a4;", "", "l0", "()I", "Lkotlin/Function2;", "Landroidx/paging/r1;", "Landroidx/paging/o1;", "", "callback", "G", "(Lkotlin/jvm/functions/Function2;)V", "index", "n0", "(I)V", "F", "()V", "loadType", "loadState", "y0", "(Landroidx/paging/r1;Landroidx/paging/o1;)V", "x0", "Ljava/lang/Runnable;", "refreshRetryCallback", "A0", "(Ljava/lang/Runnable;)V", "type", "state", "I", "get", "(I)Ljava/lang/Object;", "m0", "", "B0", "()Ljava/util/List;", "listener", "z", "v0", "previousSnapshot", "Landroidx/paging/r2$c;", "w", "(Ljava/util/List;Landroidx/paging/r2$c;)V", "t", "(Landroidx/paging/r2$c;)V", "s0", "position", "count", "p0", "(II)V", "o0", "q0", "a", "Landroidx/paging/w3;", "X", "()Landroidx/paging/w3;", "b", "Lkotlinx/coroutines/r0;", "M", "()Lkotlinx/coroutines/r0;", "c", "Lkotlinx/coroutines/m0;", "U", "()Lkotlinx/coroutines/m0;", "d", "Landroidx/paging/a3;", "h0", "()Landroidx/paging/a3;", "e", "Landroidx/paging/r2$e;", "J", "()Landroidx/paging/r2$e;", "f", "Ljava/lang/Runnable;", "c0", "()Ljava/lang/Runnable;", "z0", "g", "e0", "requiredRemainder", "", "Ljava/lang/ref/WeakReference;", "h", "Ljava/util/List;", "callbacks", "i", "loadStateListeners", "Landroidx/paging/d0;", "O", "()Landroidx/paging/d0;", "Q", "dataSource", "f0", "size", "S", "()Ljava/lang/Object;", "lastKey", "", "i0", "()Z", "isDetached", "loadedCount", "j0", "isImmutable", "a0", "positionOffset", "j", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Deprecated(message = "PagedList is deprecated and has been replaced by PagingData")
@SourceDebugExtension({"SMAP\nPagedList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagedList.kt\nandroidx/paging/PagedList\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1235:1\n1869#2,2:1236\n1869#2,2:1238\n1869#2,2:1240\n*S KotlinDebug\n*F\n+ 1 PagedList.kt\nandroidx/paging/PagedList\n*L\n1180#1:1236,2\n1186#1:1238,2\n1192#1:1240,2\n*E\n"})
public abstract class r2<T> extends AbstractList<T> {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    public static final d f60650j = new d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final w3<?, T> f60651a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.r0 f60652b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.m0 f60653c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final a3<T> f60654d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final e f60655e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.m
    private Runnable f60656f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f60657g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final List<WeakReference<c>> f60658h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final List<WeakReference<Function2<r1, o1, Unit>>> f60659i;

    /* JADX INFO: compiled from: PagedList.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\b'\u0018\u0000*\b\b\u0001\u0010\u0002*\u00020\u00012\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u000b\u0010\t¨\u0006\f"}, d2 = {"Landroidx/paging/r2$a;", "", "T", "<init>", "()V", "", "c", "itemAtFront", "b", "(Ljava/lang/Object;)V", "itemAtEnd", "a", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @androidx.annotation.l0
    public static abstract class a<T> {
        public void a(@qd.l T itemAtEnd) {
            Intrinsics.p(itemAtEnd, "itemAtEnd");
        }

        public void b(@qd.l T itemAtFront) {
            Intrinsics.p(itemAtFront, "itemAtFront");
        }

        public void c() {
        }
    }

    /* JADX INFO: compiled from: PagedList.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H&¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\n\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H&¢\u0006\u0004\b\n\u0010\tJ\u001f\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H&¢\u0006\u0004\b\u000b\u0010\t¨\u0006\f"}, d2 = {"Landroidx/paging/r2$c;", "", "<init>", "()V", "", "position", "count", "", "a", "(II)V", "b", "c", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class c {
        public abstract void a(int i10, int i11);

        public abstract void b(int i10, int i11);

        public abstract void c(int i10, int i11);
    }

    /* JADX INFO: compiled from: PagedList.kt */
    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u008d\u0001\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00020\u0014\"\b\b\u0001\u0010\u0004*\u00020\u0001\"\b\b\u0002\u0010\u0005*\u00020\u00012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00062\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00028\u0002\u0018\u00010\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0013\u001a\u0004\u0018\u00018\u0001H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u001aH\u0000¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Landroidx/paging/r2$d;", "", "<init>", "()V", "K", "T", "Landroidx/paging/w3;", "pagingSource", "Landroidx/paging/w3$b$c;", "initialPage", "Lkotlinx/coroutines/r0;", "coroutineScope", "Lkotlinx/coroutines/m0;", "notifyDispatcher", "fetchDispatcher", "Landroidx/paging/r2$a;", "boundaryCallback", "Landroidx/paging/r2$e;", "config", "key", "Landroidx/paging/r2;", "a", "(Landroidx/paging/w3;Landroidx/paging/w3$b$c;Lkotlinx/coroutines/r0;Lkotlinx/coroutines/m0;Lkotlinx/coroutines/m0;Landroidx/paging/r2$a;Landroidx/paging/r2$e;Ljava/lang/Object;)Landroidx/paging/r2;", "", "currentSize", "snapshotSize", "Landroidx/paging/r2$c;", "callback", "", "b", "(IILandroidx/paging/r2$c;)V", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d {

        /* JADX INFO: Add missing generic type declarations: [K] */
        /* JADX INFO: compiled from: PagedList.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000*\u00020\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "K", "T", "Lkotlinx/coroutines/r0;", "Landroidx/paging/w3$b$c;", "<anonymous>", "(Lkotlinx/coroutines/r0;)Landroidx/paging/w3$b$c;"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.paging.PagedList$Companion$create$resolvedInitialPage$1", f = "PagedList.kt", i = {}, l = {org.objectweb.asm.w.f117676h3}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class a<K> extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super w3.b.c<K, T>>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f60669a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ w3<K, T> f60670b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ w3.a.d<K> f60671c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(w3<K, T> w3Var, w3.a.d<K> dVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f60670b = w3Var;
                this.f60671c = dVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f60670b, this.f60671c, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f60669a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    w3<K, T> w3Var = this.f60670b;
                    w3.a.d<K> dVar = this.f60671c;
                    this.f60669a = 1;
                    obj = w3Var.j(dVar, this);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                }
                w3.b bVar = (w3.b) obj;
                if (bVar instanceof w3.b.c) {
                    return (w3.b.c) bVar;
                }
                if (bVar instanceof w3.b.a) {
                    throw ((w3.b.a) bVar).i();
                }
                if (bVar instanceof w3.b.C0541b) {
                    throw new IllegalStateException("Failed to create PagedList. The provided PagingSource returned LoadResult.Invalid, but a LoadResult.Page was expected. To use a PagingSource which supports invalidation, use a PagedList builder that accepts a factory method for PagingSource or DataSource.Factory, such as LivePagedList.");
                }
                throw new NoWhenBranchMatchedException();
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super w3.b.c<K, T>> continuation) {
                return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        private d() {
        }

        @JvmStatic
        @qd.l
        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        public final <K, T> r2<T> a(@qd.l w3<K, T> pagingSource, @qd.m w3.b.c<K, T> cVar, @qd.l kotlinx.coroutines.r0 coroutineScope, @qd.l kotlinx.coroutines.m0 notifyDispatcher, @qd.l kotlinx.coroutines.m0 fetchDispatcher, @qd.m a<T> aVar, @qd.l e config, @qd.m K k10) {
            K k11;
            Intrinsics.p(pagingSource, "pagingSource");
            Intrinsics.p(coroutineScope, "coroutineScope");
            Intrinsics.p(notifyDispatcher, "notifyDispatcher");
            Intrinsics.p(fetchDispatcher, "fetchDispatcher");
            Intrinsics.p(config, "config");
            if (cVar == null) {
                k11 = k10;
                cVar = (w3.b.c) kotlinx.coroutines.j.b(null, new a(pagingSource, new w3.a.d(k11, config.f60677d, config.f60676c), null), 1, null);
            } else {
                k11 = k10;
            }
            return new x(pagingSource, coroutineScope, notifyDispatcher, fetchDispatcher, aVar, config, cVar, k11);
        }

        public final void b(int i10, int i11, @qd.l c callback) {
            Intrinsics.p(callback, "callback");
            if (i11 < i10) {
                if (i11 > 0) {
                    callback.a(0, i11);
                }
                int i12 = i10 - i11;
                if (i12 > 0) {
                    callback.b(i11, i12);
                    return;
                }
                return;
            }
            if (i10 > 0) {
                callback.a(0, i10);
            }
            int i13 = i11 - i10;
            if (i13 != 0) {
                callback.c(i10, i13);
            }
        }

        public d(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: PagedList.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\u0018\u0000 \u00122\u00020\u0001:\u0002\u000b\rB1\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\r\u0010\fR\u0014\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\fR\u0014\u0010\b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\f¨\u0006\u0013"}, d2 = {"Landroidx/paging/r2$e;", "", "", "pageSize", "prefetchDistance", "", "enablePlaceholders", "initialLoadSizeHint", "maxSize", "<init>", "(IIZII)V", "a", "I", "b", "c", "Z", "d", "e", "f", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class e {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @qd.l
        public static final b f60672f = new b();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final int f60673g = Integer.MAX_VALUE;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @JvmField
        public final int f60674a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @JvmField
        public final int f60675b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @JvmField
        public final boolean f60676c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @JvmField
        public final int f60677d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @JvmField
        public final int f60678e;

        /* JADX INFO: compiled from: PagedList.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \t2\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00002\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00002\b\b\u0001\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\u0007J\u0015\u0010\f\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00002\b\b\u0001\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0007J\u0017\u0010\u0011\u001a\u00020\u00002\b\b\u0001\u0010\u0010\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0007J\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0015R\u0016\u0010\b\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u0015R\u0016\u0010\u000e\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0015R\u0016\u0010\u000b\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0016R\u0016\u0010\u0010\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0015¨\u0006\u0017"}, d2 = {"Landroidx/paging/r2$e$a;", "", "<init>", "()V", "", "pageSize", "e", "(I)Landroidx/paging/r2$e$a;", "prefetchDistance", "f", "", "enablePlaceholders", "b", "(Z)Landroidx/paging/r2$e$a;", "initialLoadSizeHint", "c", "maxSize", "d", "Landroidx/paging/r2$e;", "a", "()Landroidx/paging/r2$e;", "I", "Z", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nPagedList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagedList.kt\nandroidx/paging/PagedList$Config$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1235:1\n1#2:1236\n*E\n"})
        public static final class a {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            @qd.l
            public static final C0530a f60679f = new C0530a();

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public static final int f60680g = 3;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private int f60681a = -1;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private int f60682b = -1;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private int f60683c = -1;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private boolean f60684d = true;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private int f60685e = Integer.MAX_VALUE;

            /* JADX INFO: renamed from: androidx.paging.r2$e$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: PagedList.kt */
            @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/paging/r2$e$a$a;", "", "<init>", "()V", "", "DEFAULT_INITIAL_PAGE_MULTIPLIER", "I", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
            public static final class C0530a {
                private C0530a() {
                }

                public C0530a(DefaultConstructorMarker defaultConstructorMarker) {
                }
            }

            @qd.l
            public final e a() {
                if (this.f60682b < 0) {
                    this.f60682b = this.f60681a;
                }
                if (this.f60683c < 0) {
                    this.f60683c = this.f60681a * 3;
                }
                boolean z10 = this.f60684d;
                if (!z10 && this.f60682b == 0) {
                    throw new IllegalArgumentException("Placeholders and prefetch are the only ways to trigger loading of more data in the PagedList, so either placeholders must be enabled, or prefetch distance must be > 0.");
                }
                int i10 = this.f60685e;
                if (i10 != Integer.MAX_VALUE) {
                    if (i10 < (this.f60682b * 2) + this.f60681a) {
                        throw new IllegalArgumentException("Maximum size must be at least pageSize + 2*prefetchDist, pageSize=" + this.f60681a + ", prefetchDist=" + this.f60682b + ", maxSize=" + this.f60685e);
                    }
                }
                return new e(this.f60681a, this.f60682b, z10, this.f60683c, i10);
            }

            @qd.l
            public final a b(boolean z10) {
                this.f60684d = z10;
                return this;
            }

            @qd.l
            public final a c(@androidx.annotation.g0(from = 1) int i10) {
                this.f60683c = i10;
                return this;
            }

            @qd.l
            public final a d(@androidx.annotation.g0(from = 2) int i10) {
                this.f60685e = i10;
                return this;
            }

            @qd.l
            public final a e(@androidx.annotation.g0(from = 1) int i10) {
                if (i10 < 1) {
                    throw new IllegalArgumentException("Page size must be a positive number");
                }
                this.f60681a = i10;
                return this;
            }

            @qd.l
            public final a f(@androidx.annotation.g0(from = 0) int i10) {
                this.f60682b = i10;
                return this;
            }
        }

        /* JADX INFO: compiled from: PagedList.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\u0007\u0010\u0003¨\u0006\b"}, d2 = {"Landroidx/paging/r2$e$b;", "", "<init>", "()V", "", "MAX_SIZE_UNBOUNDED", "I", "a", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class b {
            private b() {
            }

            public static /* synthetic */ void a() {
            }

            public b(DefaultConstructorMarker defaultConstructorMarker) {
            }
        }

        public e(int i10, int i11, boolean z10, int i12, int i13) {
            this.f60674a = i10;
            this.f60675b = i11;
            this.f60676c = z10;
            this.f60677d = i12;
            this.f60678e = i13;
        }
    }

    /* JADX INFO: compiled from: PagedList.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H'¢\u0006\u0004\b\u000b\u0010\nJ'\u0010\u000e\u001a\u00020\b2\u0018\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0\f¢\u0006\u0004\b\u000e\u0010\u000fR\"\u0010\u0015\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0019\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0010\u001a\u0004\b\u0017\u0010\u0012\"\u0004\b\u0018\u0010\u0014R\"\u0010\u001b\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0010\u001a\u0004\b\u0016\u0010\u0012\"\u0004\b\u001a\u0010\u0014¨\u0006\u001c"}, d2 = {"Landroidx/paging/r2$f;", "", "<init>", "()V", "Landroidx/paging/r1;", "type", "Landroidx/paging/o1;", "state", "", "i", "(Landroidx/paging/r1;Landroidx/paging/o1;)V", "e", "Lkotlin/Function2;", "callback", "a", "(Lkotlin/jvm/functions/Function2;)V", "Landroidx/paging/o1;", "c", "()Landroidx/paging/o1;", "g", "(Landroidx/paging/o1;)V", "refreshState", "b", "d", "h", "startState", "f", "endState", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public static abstract class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private o1 f60686a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private o1 f60687b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        private o1 f60688c;

        /* JADX INFO: compiled from: PagedList.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f60689a;

            static {
                int[] iArr = new int[r1.values().length];
                try {
                    iArr[r1.REFRESH.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[r1.PREPEND.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[r1.APPEND.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f60689a = iArr;
            }
        }

        public f() {
            o1.c.a aVar = o1.c.f60530b;
            aVar.getClass();
            this.f60686a = o1.c.f60532d;
            aVar.getClass();
            this.f60687b = o1.c.f60532d;
            aVar.getClass();
            this.f60688c = o1.c.f60532d;
        }

        public final void a(@qd.l Function2<? super r1, ? super o1, Unit> callback) {
            Intrinsics.p(callback, "callback");
            callback.invoke(r1.REFRESH, this.f60686a);
            callback.invoke(r1.PREPEND, this.f60687b);
            callback.invoke(r1.APPEND, this.f60688c);
        }

        @qd.l
        public final o1 b() {
            return this.f60688c;
        }

        @qd.l
        public final o1 c() {
            return this.f60686a;
        }

        @qd.l
        public final o1 d() {
            return this.f60687b;
        }

        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        public abstract void e(@qd.l r1 r1Var, @qd.l o1 o1Var);

        public final void f(@qd.l o1 o1Var) {
            Intrinsics.p(o1Var, "<set-?>");
            this.f60688c = o1Var;
        }

        public final void g(@qd.l o1 o1Var) {
            Intrinsics.p(o1Var, "<set-?>");
            this.f60686a = o1Var;
        }

        public final void h(@qd.l o1 o1Var) {
            Intrinsics.p(o1Var, "<set-?>");
            this.f60687b = o1Var;
        }

        public final void i(@qd.l r1 type, @qd.l o1 state) {
            Intrinsics.p(type, "type");
            Intrinsics.p(state, "state");
            int i10 = a.f60689a[type.ordinal()];
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    if (Intrinsics.g(this.f60688c, state)) {
                        return;
                    } else {
                        this.f60688c = state;
                    }
                } else if (Intrinsics.g(this.f60687b, state)) {
                    return;
                } else {
                    this.f60687b = state;
                }
            } else if (Intrinsics.g(this.f60686a, state)) {
                return;
            } else {
                this.f60686a = state;
            }
            e(type, state);
        }
    }

    /* JADX INFO: compiled from: PagedList.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.paging.PagedList$dispatchStateChangeAsync$1", f = "PagedList.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nPagedList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagedList.kt\nandroidx/paging/PagedList$dispatchStateChangeAsync$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1235:1\n1869#2,2:1236\n*S KotlinDebug\n*F\n+ 1 PagedList.kt\nandroidx/paging/PagedList$dispatchStateChangeAsync$1\n*L\n1048#1:1236,2\n*E\n"})
    static final class g extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f60690a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ r2<T> f60691b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ r1 f60692c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ o1 f60693d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(r2<T> r2Var, r1 r1Var, o1 o1Var, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f60691b = r2Var;
            this.f60692c = r1Var;
            this.f60693d = o1Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean n(WeakReference weakReference) {
            return weakReference.get() == null;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(this.f60691b, this.f60692c, this.f60693d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f60690a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            CollectionsKt.N0(((r2) this.f60691b).f60659i, new s2());
            List list = ((r2) this.f60691b).f60659i;
            r1 r1Var = this.f60692c;
            o1 o1Var = this.f60693d;
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                Function2 function2 = (Function2) ((WeakReference) it.next()).get();
                if (function2 != null) {
                    function2.invoke(r1Var, o1Var);
                }
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((g) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public r2(@qd.l w3<?, T> pagingSource, @qd.l kotlinx.coroutines.r0 coroutineScope, @qd.l kotlinx.coroutines.m0 notifyDispatcher, @qd.l a3<T> storage, @qd.l e config) {
        Intrinsics.p(pagingSource, "pagingSource");
        Intrinsics.p(coroutineScope, "coroutineScope");
        Intrinsics.p(notifyDispatcher, "notifyDispatcher");
        Intrinsics.p(storage, "storage");
        Intrinsics.p(config, "config");
        this.f60651a = pagingSource;
        this.f60652b = coroutineScope;
        this.f60653c = notifyDispatcher;
        this.f60654d = storage;
        this.f60655e = config;
        this.f60657g = (config.f60675b * 2) + config.f60674a;
        this.f60658h = new ArrayList();
        this.f60659i = new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean B(WeakReference it) {
        Intrinsics.p(it, "it");
        return it.get() == null;
    }

    @JvmStatic
    @qd.l
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public static final <K, T> r2<T> E(@qd.l w3<K, T> w3Var, @qd.m w3.b.c<K, T> cVar, @qd.l kotlinx.coroutines.r0 r0Var, @qd.l kotlinx.coroutines.m0 m0Var, @qd.l kotlinx.coroutines.m0 m0Var2, @qd.m a<T> aVar, @qd.l e eVar, @qd.m K k10) {
        return f60650j.a(w3Var, cVar, r0Var, m0Var, m0Var2, aVar, eVar, k10);
    }

    @Deprecated(message = "DataSource is deprecated and has been replaced by PagingSource. PagedList offers indirect ways of controlling fetch ('loadAround()', 'retry()') so that you should not need to access the DataSource/PagingSource.")
    public static /* synthetic */ void Q() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean u0(c cVar, WeakReference it) {
        Intrinsics.p(it, "it");
        return it.get() == null || it.get() == cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean w0(Function2 function2, WeakReference it) {
        Intrinsics.p(it, "it");
        return it.get() == null || it.get() == function2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean x(WeakReference it) {
        Intrinsics.p(it, "it");
        return it.get() == null;
    }

    @androidx.annotation.c1({c1.a.LIBRARY})
    public final void A0(@qd.m Runnable runnable) {
        this.f60656f = runnable;
    }

    @qd.l
    public final List<T> B0() {
        return j0() ? this : new e5(this);
    }

    public abstract void F();

    @androidx.annotation.c1({c1.a.LIBRARY})
    public abstract void G(@qd.l Function2<? super r1, ? super o1, Unit> function2);

    public final void I(@qd.l r1 type, @qd.l o1 state) {
        Intrinsics.p(type, "type");
        Intrinsics.p(state, "state");
        kotlinx.coroutines.k.f(this.f60652b, this.f60653c, null, new g(this, type, state, null), 2, null);
    }

    @qd.l
    public final e J() {
        return this.f60655e;
    }

    @qd.l
    public final kotlinx.coroutines.r0 M() {
        return this.f60652b;
    }

    @qd.l
    public final d0<?, T> O() {
        w3<?, T> w3VarX = X();
        if (w3VarX instanceof i1) {
            d0<?, T> d0VarO = ((i1) w3VarX).o();
            Intrinsics.n(d0VarO, "null cannot be cast to non-null type androidx.paging.DataSource<*, T of androidx.paging.PagedList>");
            return d0VarO;
        }
        throw new IllegalStateException("Attempt to access dataSource on a PagedList that was instantiated with a " + w3VarX.getClass().getSimpleName() + " instead of a DataSource");
    }

    @qd.m
    public abstract Object S();

    public final int T() {
        return this.f60654d.b();
    }

    @qd.l
    public final kotlinx.coroutines.m0 U() {
        return this.f60653c;
    }

    @qd.l
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public w3<?, T> X() {
        return this.f60651a;
    }

    @qd.l
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public final a4<T> Y() {
        return this.f60654d;
    }

    public final int a0() {
        return this.f60654d.t();
    }

    @qd.m
    public final Runnable c0() {
        return this.f60656f;
    }

    public final int e0() {
        return this.f60657g;
    }

    public int f0() {
        return this.f60654d.m();
    }

    @Override // java.util.AbstractList, java.util.List
    @qd.m
    public T get(int i10) {
        return this.f60654d.get(i10);
    }

    @qd.l
    public final a3<T> h0() {
        return this.f60654d;
    }

    public abstract boolean i0();

    public boolean j0() {
        return i0();
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public final int l0() {
        return this.f60654d.o();
    }

    public final void m0(int i10) {
        if (i10 < 0 || i10 >= f0()) {
            StringBuilder sbA = androidx.camera.camera2.internal.o3.a("Index: ", i10, ", Size: ");
            sbA.append(f0());
            throw new IndexOutOfBoundsException(sbA.toString());
        }
        this.f60654d.O(i10);
        n0(i10);
    }

    @androidx.annotation.c1({c1.a.LIBRARY})
    public abstract void n0(int i10);

    @androidx.annotation.c1({c1.a.LIBRARY})
    public final void o0(int i10, int i11) {
        if (i11 == 0) {
            return;
        }
        Iterator<T> it = CollectionsKt.c5(this.f60658h).iterator();
        while (it.hasNext()) {
            c cVar = (c) ((WeakReference) it.next()).get();
            if (cVar != null) {
                cVar.a(i10, i11);
            }
        }
    }

    public final void p0(int i10, int i11) {
        if (i11 == 0) {
            return;
        }
        Iterator<T> it = CollectionsKt.c5(this.f60658h).iterator();
        while (it.hasNext()) {
            c cVar = (c) ((WeakReference) it.next()).get();
            if (cVar != null) {
                cVar.b(i10, i11);
            }
        }
    }

    @androidx.annotation.c1({c1.a.LIBRARY})
    public final void q0(int i10, int i11) {
        if (i11 == 0) {
            return;
        }
        Iterator<T> it = CollectionsKt.c5(this.f60658h).iterator();
        while (it.hasNext()) {
            c cVar = (c) ((WeakReference) it.next()).get();
            if (cVar != null) {
                cVar.c(i10, i11);
            }
        }
    }

    public /* bridge */ Object r0(int i10) {
        return super.remove(i10);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ T remove(int i10) {
        return (T) r0(i10);
    }

    public final void s0(@qd.l final c callback) {
        Intrinsics.p(callback, "callback");
        CollectionsKt.N0(this.f60658h, new Function1() { // from class: androidx.paging.p2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(r2.u0(callback, (WeakReference) obj));
            }
        });
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return f0();
    }

    public final void t(@qd.l c callback) {
        Intrinsics.p(callback, "callback");
        CollectionsKt.N0(this.f60658h, new q2());
        this.f60658h.add(new WeakReference<>(callback));
    }

    public final void v0(@qd.l final Function2<? super r1, ? super o1, Unit> listener) {
        Intrinsics.p(listener, "listener");
        CollectionsKt.N0(this.f60659i, new Function1() { // from class: androidx.paging.o2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(r2.w0(listener, (WeakReference) obj));
            }
        });
    }

    @Deprecated(message = "Dispatching a diff since snapshot created is behavior that can be instead tracked by attaching a Callback to the PagedList that is mutating, and tracking changes since calling PagedList.snapshot().")
    public final void w(@qd.m List<? extends T> list, @qd.l c callback) {
        Intrinsics.p(callback, "callback");
        if (list != null && list != this) {
            f60650j.b(f0(), list.size(), callback);
        }
        t(callback);
    }

    public void x0() {
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public void y0(@qd.l r1 loadType, @qd.l o1 loadState) {
        Intrinsics.p(loadType, "loadType");
        Intrinsics.p(loadState, "loadState");
    }

    public final void z(@qd.l Function2<? super r1, ? super o1, Unit> listener) {
        Intrinsics.p(listener, "listener");
        CollectionsKt.N0(this.f60659i, new n2());
        this.f60659i.add(new WeakReference<>(listener));
        G(listener);
    }

    public final void z0(@qd.m Runnable runnable) {
        this.f60656f = runnable;
    }

    /* JADX INFO: compiled from: PagedList.kt */
    @Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000*\b\b\u0001\u0010\u0002*\u00020\u0001*\b\b\u0002\u0010\u0003*\u00020\u00012\u00020\u0001B%\b\u0016\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB%\b\u0016\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\b\u0010\fB9\b\u0016\u0012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\r\u0012\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u000f\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\u0011B9\b\u0016\u0012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\r\u0012\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u000f\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\b\u0010\u0012J!\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ#\u0010 \u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u0017H\u0007¢\u0006\u0004\b \u0010\u001aJ!\u0010\"\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00002\u0006\u0010!\u001a\u00020\u001b¢\u0006\u0004\b\"\u0010\u001eJ)\u0010%\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00002\u000e\u0010$\u001a\n\u0012\u0004\u0012\u00028\u0002\u0018\u00010#¢\u0006\u0004\b%\u0010&J#\u0010(\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00002\b\u0010'\u001a\u0004\u0018\u00018\u0001¢\u0006\u0004\b(\u0010)J\u0013\u0010+\u001a\b\u0012\u0004\u0012\u00028\u00020*¢\u0006\u0004\b+\u0010,R\"\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0018\u00010\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010-R$\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\"\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0018\u00010\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u00100R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u00101R\u001c\u0010\u0014\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\b\"\u00102\u0012\u0004\b.\u00103R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u00104R\u0018\u0010!\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u00104R\u001e\u0010$\u001a\n\u0012\u0004\u0012\u00028\u0002\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u00105R\u0018\u0010'\u001a\u0004\u0018\u00018\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u00106¨\u00067"}, d2 = {"Landroidx/paging/r2$b;", "", "Key", "Value", "Landroidx/paging/d0;", "dataSource", "Landroidx/paging/r2$e;", "config", "<init>", "(Landroidx/paging/d0;Landroidx/paging/r2$e;)V", "", "pageSize", "(Landroidx/paging/d0;I)V", "Landroidx/paging/w3;", "pagingSource", "Landroidx/paging/w3$b$c;", "initialPage", "(Landroidx/paging/w3;Landroidx/paging/w3$b$c;Landroidx/paging/r2$e;)V", "(Landroidx/paging/w3;Landroidx/paging/w3$b$c;I)V", "Lkotlinx/coroutines/r0;", "coroutineScope", "d", "(Lkotlinx/coroutines/r0;)Landroidx/paging/r2$b;", "Ljava/util/concurrent/Executor;", "notifyExecutor", "i", "(Ljava/util/concurrent/Executor;)Landroidx/paging/r2$b;", "Lkotlinx/coroutines/m0;", "notifyDispatcher", "h", "(Lkotlinx/coroutines/m0;)Landroidx/paging/r2$b;", "fetchExecutor", "f", "fetchDispatcher", "e", "Landroidx/paging/r2$a;", "boundaryCallback", "c", "(Landroidx/paging/r2$a;)Landroidx/paging/r2$b;", "initialKey", "g", "(Ljava/lang/Object;)Landroidx/paging/r2$b;", "Landroidx/paging/r2;", "a", "()Landroidx/paging/r2;", "Landroidx/paging/w3;", "b", "Landroidx/paging/d0;", "Landroidx/paging/w3$b$c;", "Landroidx/paging/r2$e;", "Lkotlinx/coroutines/r0;", "()V", "Lkotlinx/coroutines/m0;", "Landroidx/paging/r2$a;", "Ljava/lang/Object;", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated(message = "PagedList is deprecated and has been replaced by PagingData, which no longer supports constructing snapshots of loaded data manually.", replaceWith = @ReplaceWith(expression = "Pager.flow", imports = {"androidx.paging.Pager"}))
    @SourceDebugExtension({"SMAP\nPagedList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagedList.kt\nandroidx/paging/PagedList$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1235:1\n1#2:1236\n*E\n"})
    public static final class b<Key, Value> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.m
        private final w3<Key, Value> f60660a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.m
        private d0<Key, Value> f60661b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.m
        private final w3.b.c<Key, Value> f60662c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        private final e f60663d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        private kotlinx.coroutines.r0 f60664e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @qd.m
        private kotlinx.coroutines.m0 f60665f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @qd.m
        private kotlinx.coroutines.m0 f60666g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @qd.m
        private a<Value> f60667h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @qd.m
        private Key f60668i;

        public b(@qd.l d0<Key, Value> dataSource, @qd.l e config) {
            Intrinsics.p(dataSource, "dataSource");
            Intrinsics.p(config, "config");
            this.f60664e = kotlinx.coroutines.d2.f109322a;
            this.f60660a = null;
            this.f60661b = dataSource;
            this.f60662c = null;
            this.f60663d = config;
        }

        private static /* synthetic */ void b() {
        }

        @qd.l
        public final r2<Value> a() {
            kotlinx.coroutines.m0 m0VarC = this.f60666g;
            if (m0VarC == null) {
                m0VarC = kotlinx.coroutines.j1.c();
            }
            kotlinx.coroutines.m0 m0Var = m0VarC;
            w3<Key, Value> i1Var = this.f60660a;
            if (i1Var == null) {
                d0<Key, Value> d0Var = this.f60661b;
                i1Var = d0Var != null ? new i1(m0Var, d0Var) : null;
            }
            w3<Key, Value> w3Var = i1Var;
            if (w3Var instanceof i1) {
                ((i1) w3Var).a(this.f60663d.f60674a);
            }
            if (w3Var == null) {
                throw new IllegalStateException("PagedList cannot be built without a PagingSource or DataSource");
            }
            d dVar = r2.f60650j;
            w3.b.c<Key, Value> cVar = this.f60662c;
            kotlinx.coroutines.r0 r0Var = this.f60664e;
            kotlinx.coroutines.m0 m0VarU0 = this.f60665f;
            if (m0VarU0 == null) {
                m0VarU0 = kotlinx.coroutines.j1.e().U0();
            }
            return dVar.a(w3Var, cVar, r0Var, m0VarU0, m0Var, this.f60667h, this.f60663d, this.f60668i);
        }

        @qd.l
        public final b<Key, Value> c(@qd.m a<Value> aVar) {
            this.f60667h = aVar;
            return this;
        }

        @qd.l
        public final b<Key, Value> d(@qd.l kotlinx.coroutines.r0 coroutineScope) {
            Intrinsics.p(coroutineScope, "coroutineScope");
            this.f60664e = coroutineScope;
            return this;
        }

        @qd.l
        public final b<Key, Value> e(@qd.l kotlinx.coroutines.m0 fetchDispatcher) {
            Intrinsics.p(fetchDispatcher, "fetchDispatcher");
            this.f60666g = fetchDispatcher;
            return this;
        }

        @Deprecated(message = "Passing an executor will cause it get wrapped as a CoroutineDispatcher, consider passing a CoroutineDispatcher directly", replaceWith = @ReplaceWith(expression = "setFetchDispatcher(fetchExecutor.asCoroutineDispatcher())", imports = {"kotlinx.coroutines.asCoroutineDispatcher"}))
        @qd.l
        public final b<Key, Value> f(@qd.l Executor fetchExecutor) {
            Intrinsics.p(fetchExecutor, "fetchExecutor");
            this.f60666g = kotlinx.coroutines.z1.c(fetchExecutor);
            return this;
        }

        @qd.l
        public final b<Key, Value> g(@qd.m Key key) {
            this.f60668i = key;
            return this;
        }

        @qd.l
        public final b<Key, Value> h(@qd.l kotlinx.coroutines.m0 notifyDispatcher) {
            Intrinsics.p(notifyDispatcher, "notifyDispatcher");
            this.f60665f = notifyDispatcher;
            return this;
        }

        @Deprecated(message = "Passing an executor will cause it get wrapped as a CoroutineDispatcher, consider passing a CoroutineDispatcher directly", replaceWith = @ReplaceWith(expression = "setNotifyDispatcher(fetchExecutor.asCoroutineDispatcher())", imports = {"kotlinx.coroutines.asCoroutineDispatcher"}))
        @qd.l
        public final b<Key, Value> i(@qd.l Executor notifyExecutor) {
            Intrinsics.p(notifyExecutor, "notifyExecutor");
            this.f60665f = kotlinx.coroutines.z1.c(notifyExecutor);
            return this;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public b(@qd.l d0<Key, Value> dataSource, int i10) {
            this(dataSource, y2.b(i10, 0, false, 0, 0, 30, null));
            Intrinsics.p(dataSource, "dataSource");
        }

        public b(@qd.l w3<Key, Value> pagingSource, @qd.l w3.b.c<Key, Value> initialPage, @qd.l e config) {
            Intrinsics.p(pagingSource, "pagingSource");
            Intrinsics.p(initialPage, "initialPage");
            Intrinsics.p(config, "config");
            this.f60664e = kotlinx.coroutines.d2.f109322a;
            this.f60660a = pagingSource;
            this.f60661b = null;
            this.f60662c = initialPage;
            this.f60663d = config;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public b(@qd.l w3<Key, Value> pagingSource, @qd.l w3.b.c<Key, Value> initialPage, int i10) {
            this(pagingSource, initialPage, y2.b(i10, 0, false, 0, 0, 30, null));
            Intrinsics.p(pagingSource, "pagingSource");
            Intrinsics.p(initialPage, "initialPage");
        }
    }
}