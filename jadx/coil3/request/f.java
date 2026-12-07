package coil3.request;

import android.content.Context;
import coil3.decode.k;
import coil3.fetch.j;
import coil3.l;
import coil3.memory.e;
import coil3.util.j0;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.reflect.KClass;
import kotlinx.coroutines.j1;

/* JADX INFO: compiled from: ImageRequest.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\bC\u0018\u00002\u00020\u0001:\u0004?<76Bµ\u0002\b\u0002\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0001\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u001c\u0010\u0014\u001a\u0018\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0013\u0018\u00010\u0011\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u0019\u001a\u00020\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0017\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\u0006\u0010\u001d\u001a\u00020\u001b\u0012\u0006\u0010\u001e\u001a\u00020\u001b\u0012\b\u0010 \u001a\u0004\u0018\u00010\u001f\u0012\u0014\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\"0!\u0012\u0014\u0010$\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\"0!\u0012\u0014\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\"0!\u0012\u0006\u0010'\u001a\u00020&\u0012\u0006\u0010)\u001a\u00020(\u0012\u0006\u0010+\u001a\u00020*\u0012\u0006\u0010-\u001a\u00020,\u0012\u0006\u0010/\u001a\u00020.\u0012\u0006\u00101\u001a\u000200¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b6\u00105J\u000f\u00107\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b7\u00105J\u001d\u00109\u001a\u0002082\f\b\u0002\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H\u0007¢\u0006\u0004\b9\u0010:R\u001b\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0006¢\u0006\f\n\u0004\b6\u0010;\u001a\u0004\b<\u0010=R\u0017\u0010\u0005\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b7\u0010>\u001a\u0004\b?\u0010@R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b<\u0010A\u001a\u0004\bB\u0010CR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b?\u0010D\u001a\u0004\bE\u0010FR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010JR#\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\f8\u0006¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bM\u0010NR\u0019\u0010\u000e\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\bO\u0010H\u001a\u0004\bP\u0010JR\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010TR-\u0010\u0014\u001a\u0018\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0013\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\bP\u0010U\u001a\u0004\bV\u0010WR\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\bX\u0010Y\u001a\u0004\bK\u0010ZR\u0017\u0010\u0018\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^R\u0017\u0010\u0019\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b_\u0010\\\u001a\u0004\b`\u0010^R\u0017\u0010\u001a\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\ba\u0010\\\u001a\u0004\bG\u0010^R\u0017\u0010\u001c\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\b`\u0010b\u001a\u0004\bc\u0010dR\u0017\u0010\u001d\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\bV\u0010b\u001a\u0004\bX\u0010dR\u0017\u0010\u001e\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\bS\u0010b\u001a\u0004\be\u0010dR\u0019\u0010 \u001a\u0004\u0018\u00010\u001f8\u0006¢\u0006\f\n\u0004\b]\u0010f\u001a\u0004\bg\u0010hR%\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\"0!8\u0006¢\u0006\f\n\u0004\bE\u0010i\u001a\u0004\bj\u0010kR%\u0010$\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\"0!8\u0006¢\u0006\f\n\u0004\bI\u0010i\u001a\u0004\b[\u0010kR%\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\"0!8\u0006¢\u0006\f\n\u0004\bM\u0010i\u001a\u0004\ba\u0010kR\u0017\u0010'\u001a\u00020&8\u0006¢\u0006\f\n\u0004\bc\u0010l\u001a\u0004\bm\u0010nR\u0017\u0010)\u001a\u00020(8\u0006¢\u0006\f\n\u0004\be\u0010o\u001a\u0004\bp\u0010qR\u0017\u0010+\u001a\u00020*8\u0006¢\u0006\f\n\u0004\bj\u0010r\u001a\u0004\bs\u0010tR\u0017\u0010-\u001a\u00020,8\u0006¢\u0006\f\n\u0004\bg\u0010u\u001a\u0004\b_\u0010vR\u0017\u0010/\u001a\u00020.8\u0006¢\u0006\f\n\u0004\bs\u0010w\u001a\u0004\bQ\u0010xR\u0017\u00101\u001a\u0002008\u0006¢\u0006\f\n\u0004\bp\u0010y\u001a\u0004\bO\u0010z¨\u0006{"}, d2 = {"Lcoil3/request/f;", "", "Landroid/content/Context;", "Lcoil3/PlatformContext;", "context", "data", "Lcoil3/target/c;", "target", "Lcoil3/request/f$d;", "listener", "", "memoryCacheKey", "", "memoryCacheKeyExtras", "diskCacheKey", "Lokio/v;", "fileSystem", "Lkotlin/Pair;", "Lcoil3/fetch/j$a;", "Lkotlin/reflect/KClass;", "fetcherFactory", "Lcoil3/decode/k$a;", "decoderFactory", "Lkotlin/coroutines/CoroutineContext;", "interceptorCoroutineContext", "fetcherCoroutineContext", "decoderCoroutineContext", "Lcoil3/request/c;", "memoryCachePolicy", "diskCachePolicy", "networkCachePolicy", "Lcoil3/memory/e$b;", "placeholderMemoryCacheKey", "Lkotlin/Function1;", "Lcoil3/n;", "placeholderFactory", "errorFactory", "fallbackFactory", "Lcoil3/size/k;", "sizeResolver", "Lcoil3/size/f;", "scale", "Lcoil3/size/c;", "precision", "Lcoil3/l;", "extras", "Lcoil3/request/f$c;", "defined", "Lcoil3/request/f$b;", "defaults", "<init>", "(Landroid/content/Context;Ljava/lang/Object;Lcoil3/target/c;Lcoil3/request/f$d;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Lokio/v;Lkotlin/Pair;Lcoil3/decode/k$a;Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/CoroutineContext;Lcoil3/request/c;Lcoil3/request/c;Lcoil3/request/c;Lcoil3/memory/e$b;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lcoil3/size/k;Lcoil3/size/f;Lcoil3/size/c;Lcoil3/l;Lcoil3/request/f$c;Lcoil3/request/f$b;)V", "F", "()Lcoil3/n;", "a", "b", "Lcoil3/request/f$a;", "D", "(Landroid/content/Context;)Lcoil3/request/f$a;", "Landroid/content/Context;", "c", "()Landroid/content/Context;", "Ljava/lang/Object;", "d", "()Ljava/lang/Object;", "Lcoil3/target/c;", "B", "()Lcoil3/target/c;", "Lcoil3/request/f$d;", "r", "()Lcoil3/request/f$d;", "e", "Ljava/lang/String;", "s", "()Ljava/lang/String;", "f", "Ljava/util/Map;", "t", "()Ljava/util/Map;", "g", "i", "h", "Lokio/v;", "p", "()Lokio/v;", "Lkotlin/Pair;", "o", "()Lkotlin/Pair;", "j", "Lcoil3/decode/k$a;", "()Lcoil3/decode/k$a;", "k", "Lkotlin/coroutines/CoroutineContext;", "q", "()Lkotlin/coroutines/CoroutineContext;", "l", "n", "m", "Lcoil3/request/c;", "u", "()Lcoil3/request/c;", "v", "Lcoil3/memory/e$b;", "x", "()Lcoil3/memory/e$b;", "Lkotlin/jvm/functions/Function1;", "w", "()Lkotlin/jvm/functions/Function1;", "Lcoil3/size/k;", "A", "()Lcoil3/size/k;", "Lcoil3/size/f;", "z", "()Lcoil3/size/f;", "Lcoil3/size/c;", "y", "()Lcoil3/size/c;", "Lcoil3/l;", "()Lcoil3/l;", "Lcoil3/request/f$c;", "()Lcoil3/request/f$c;", "Lcoil3/request/f$b;", "()Lcoil3/request/f$b;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Context f69406a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Object f69407b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private final coil3.target.c f69408c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private final d f69409d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private final String f69410e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final Map<String, String> f69411f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.m
    private final String f69412g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final okio.v f69413h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.m
    private final Pair<j.a<?>, KClass<?>> f69414i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.m
    private final k.a f69415j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private final CoroutineContext f69416k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private final CoroutineContext f69417l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    private final CoroutineContext f69418m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.l
    private final coil3.request.c f69419n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.l
    private final coil3.request.c f69420o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private final coil3.request.c f69421p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.m
    private final e.b f69422q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.l
    private final Function1<f, coil3.n> f69423r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.l
    private final Function1<f, coil3.n> f69424s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.l
    private final Function1<f, coil3.n> f69425t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @qd.l
    private final coil3.size.k f69426u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @qd.l
    private final coil3.size.f f69427v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @qd.l
    private final coil3.size.c f69428w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @qd.l
    private final coil3.l f69429x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @qd.l
    private final c f69430y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @qd.l
    private final b f69431z;

    /* JADX INFO: compiled from: ImageRequest.kt */
    @Metadata(d1 = {"\u0000ô\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\b\u0016\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u001f\b\u0017\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\b\u0002\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003¢\u0006\u0004\b\u0005\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0083\u0001\u0010\u0018\u001a\u00020\u00002%\b\u0006\u0010\u0013\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00120\r2%\b\u0006\u0010\u0015\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u00120\r2#\b\u0006\u0010\u0017\u001a\u001d\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u00120\rH\u0086\b¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00002\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u00002\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\u00002\b\u0010\u001f\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b#\u0010$J!\u0010'\u001a\u00020\u00002\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\"0%¢\u0006\u0004\b'\u0010(J\u001f\u0010*\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020\"2\b\u0010)\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020\u00002\b\u0010\u001f\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b,\u0010$J\u0015\u0010/\u001a\u00020\u00002\u0006\u0010.\u001a\u00020-¢\u0006\u0004\b/\u00100JÎ\u0001\u00105\u001a\u00020\u00002#\b\u0006\u0010\u0013\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\u00120\r2#\b\u0006\u00101\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\u00120\r28\b\u0006\u0010\u0015\u001a2\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\b\u0012\u0013\u0012\u001103¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u00120228\b\u0006\u0010\u0017\u001a2\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\b\u0012\u0013\u0012\u001104¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u001202H\u0086\b¢\u0006\u0004\b5\u00106J\u0017\u00109\u001a\u00020\u00002\b\u00108\u001a\u0004\u0018\u000107¢\u0006\u0004\b9\u0010:J\u0015\u0010<\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020;¢\u0006\u0004\b<\u0010=J\u0015\u0010>\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020;¢\u0006\u0004\b>\u0010=J\u0015\u0010?\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020;¢\u0006\u0004\b?\u0010=J\u0015\u0010@\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020;¢\u0006\u0004\b@\u0010=J\u0015\u0010C\u001a\u00020\u00002\u0006\u0010B\u001a\u00020A¢\u0006\u0004\bC\u0010DJ\u001d\u0010G\u001a\u00020\u00002\u0006\u0010E\u001a\u00020A2\u0006\u0010F\u001a\u00020A¢\u0006\u0004\bG\u0010HJ\u001d\u0010J\u001a\u00020\u00002\u0006\u0010E\u001a\u00020I2\u0006\u0010F\u001a\u00020I¢\u0006\u0004\bJ\u0010KJ\u0015\u0010M\u001a\u00020\u00002\u0006\u0010B\u001a\u00020L¢\u0006\u0004\bM\u0010NJ\u0015\u0010Q\u001a\u00020\u00002\u0006\u0010P\u001a\u00020O¢\u0006\u0004\bQ\u0010RJ\u0015\u0010U\u001a\u00020\u00002\u0006\u0010T\u001a\u00020S¢\u0006\u0004\bU\u0010VJ\u0015\u0010Y\u001a\u00020\u00002\u0006\u0010X\u001a\u00020W¢\u0006\u0004\bY\u0010ZJ*\u0010]\u001a\u00020\u0000\"\n\b\u0000\u0010\u001c\u0018\u0001*\u00020\u00012\f\u0010\\\u001a\b\u0012\u0004\u0012\u00028\u00000[H\u0086\b¢\u0006\u0004\b]\u0010^J3\u0010a\u001a\u00020\u0000\"\b\b\u0000\u0010\u001c*\u00020\u00012\f\u0010\\\u001a\b\u0012\u0004\u0012\u00028\u00000[2\f\u0010`\u001a\b\u0012\u0004\u0012\u00028\u00000_¢\u0006\u0004\ba\u0010bJ\u0015\u0010d\u001a\u00020\u00002\u0006\u0010\\\u001a\u00020c¢\u0006\u0004\bd\u0010eJ\u0015\u0010h\u001a\u00020\u00002\u0006\u0010g\u001a\u00020f¢\u0006\u0004\bh\u0010iJ\u0015\u0010j\u001a\u00020\u00002\u0006\u0010g\u001a\u00020f¢\u0006\u0004\bj\u0010iJ\u0015\u0010k\u001a\u00020\u00002\u0006\u0010g\u001a\u00020f¢\u0006\u0004\bk\u0010iJ\u0017\u0010l\u001a\u00020\u00002\b\u0010\u001f\u001a\u0004\u0018\u00010\"¢\u0006\u0004\bl\u0010$J\u0017\u0010m\u001a\u00020\u00002\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\bm\u0010!J\u0017\u0010o\u001a\u00020\u00002\b\u0010n\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\bo\u0010pJ#\u0010q\u001a\u00020\u00002\u0014\u0010\\\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\r¢\u0006\u0004\bq\u0010rJ\u0017\u0010s\u001a\u00020\u00002\b\u0010n\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\bs\u0010pJ#\u0010t\u001a\u00020\u00002\u0014\u0010\\\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\r¢\u0006\u0004\bt\u0010rJ\u0017\u0010u\u001a\u00020\u00002\b\u0010n\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\bu\u0010pJ#\u0010v\u001a\u00020\u00002\u0014\u0010\\\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\r¢\u0006\u0004\bv\u0010rJ\u0015\u0010y\u001a\u00020\u00002\u0006\u0010x\u001a\u00020w¢\u0006\u0004\by\u0010zJ\r\u0010{\u001a\u00020\u0007¢\u0006\u0004\b{\u0010|R\u0018\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b}\u0010~R\u0017\u0010x\u001a\u00020w8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001R\u001a\u0010\n\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b{\u0010\u0083\u0001R\u0019\u00108\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b<\u0010\u0084\u0001R\u001a\u0010\u0086\u0001\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u000b\u0010\u0085\u0001R\u0019\u0010\u0089\u0001\u001a\u00030\u0087\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b@\u0010\u0088\u0001R\u0018\u0010\u008a\u0001\u001a\u00020\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bd\u0010\u0082\u0001R\u001a\u0010\u008b\u0001\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\by\u0010\u0085\u0001R\u0019\u0010.\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b,\u0010\u008c\u0001R/\u0010\u008f\u0001\u001a\u0019\u0012\b\u0012\u0006\u0012\u0002\b\u00030[\u0012\b\u0012\u0006\u0012\u0002\b\u00030_\u0018\u00010\u008d\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bj\u0010\u008e\u0001R\u001a\u0010\u0091\u0001\u001a\u0004\u0018\u00010c8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bs\u0010\u0090\u0001R\u001a\u0010\u0093\u0001\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bt\u0010\u0092\u0001R\u001b\u0010\u0095\u0001\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u0092\u0001R\u001a\u0010\u0096\u0001\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bu\u0010\u0092\u0001R\u001a\u0010\u0098\u0001\u001a\u0004\u0018\u00010f8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bv\u0010\u0097\u0001R\u001b\u0010\u009a\u0001\u001a\u0004\u0018\u00010f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0099\u0001\u0010\u0097\u0001R\u001a\u0010\u009b\u0001\u001a\u0004\u0018\u00010f8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b?\u0010\u0097\u0001R\u001a\u0010\u009d\u0001\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b]\u0010\u009c\u0001R(\u0010\u009f\u0001\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\ba\u0010\u009e\u0001R(\u0010 \u0001\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b/\u0010\u009e\u0001R)\u0010¢\u0001\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¡\u0001\u0010\u009e\u0001R\u001b\u0010¥\u0001\u001a\u0004\u0018\u00010O8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b£\u0001\u0010¤\u0001R\u0019\u0010T\u001a\u0004\u0018\u00010S8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b>\u0010¦\u0001R\u0019\u0010X\u001a\u0004\u0018\u00010W8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b9\u0010§\u0001R\u0018\u0010¨\u0001\u001a\u00020\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b5\u0010\u0082\u0001R$\u0010«\u0001\u001a\u000f\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\"0©\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\b£\u0001\u0010ª\u0001R\u0014\u0010&\u001a\u00030¬\u00018F¢\u0006\b\u001a\u0006\b¡\u0001\u0010\u00ad\u0001¨\u0006®\u0001"}, d2 = {"Lcoil3/request/f$a;", "", "Landroid/content/Context;", "Lcoil3/PlatformContext;", "context", "<init>", "(Landroid/content/Context;)V", "Lcoil3/request/f;", "request", "(Lcoil3/request/f;Landroid/content/Context;)V", "data", "f", "(Ljava/lang/Object;)Lcoil3/request/f$a;", "Lkotlin/Function1;", "Lcoil3/n;", "Lkotlin/ParameterName;", "name", "placeholder", "", "onStart", "error", "onError", "result", "onSuccess", "U", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lcoil3/request/f$a;", "Lcoil3/target/c;", "target", "T", "(Lcoil3/target/c;)Lcoil3/request/f$a;", "Lcoil3/memory/e$b;", "key", "B", "(Lcoil3/memory/e$b;)Lcoil3/request/f$a;", "", "C", "(Ljava/lang/String;)Lcoil3/request/f$a;", "", "extras", "E", "(Ljava/util/Map;)Lcoil3/request/f$a;", "value", "D", "(Ljava/lang/String;Ljava/lang/String;)Lcoil3/request/f$a;", "j", "Lokio/v;", "fileSystem", "u", "(Lokio/v;)Lcoil3/request/f$a;", "onCancel", "Lkotlin/Function2;", "Lcoil3/request/e;", "Lcoil3/request/t;", "z", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)Lcoil3/request/f$a;", "Lcoil3/request/f$d;", "listener", "y", "(Lcoil3/request/f$d;)Lcoil3/request/f$a;", "Lkotlin/coroutines/CoroutineContext;", "e", "(Lkotlin/coroutines/CoroutineContext;)Lcoil3/request/f$a;", "x", "r", "g", "", "size", "O", "(I)Lcoil3/request/f$a;", "width", "height", "P", "(II)Lcoil3/request/f$a;", "Lcoil3/size/a;", "Q", "(Lcoil3/size/a;Lcoil3/size/a;)Lcoil3/request/f$a;", "Lcoil3/size/i;", "R", "(Lcoil3/size/i;)Lcoil3/request/f$a;", "Lcoil3/size/k;", "resolver", "S", "(Lcoil3/size/k;)Lcoil3/request/f$a;", "Lcoil3/size/f;", "scale", "N", "(Lcoil3/size/f;)Lcoil3/request/f$a;", "Lcoil3/size/c;", "precision", "M", "(Lcoil3/size/c;)Lcoil3/request/f$a;", "Lcoil3/fetch/j$a;", "factory", "s", "(Lcoil3/fetch/j$a;)Lcoil3/request/f$a;", "Lkotlin/reflect/KClass;", "type", "t", "(Lcoil3/fetch/j$a;Lkotlin/reflect/KClass;)Lcoil3/request/f$a;", "Lcoil3/decode/k$a;", "h", "(Lcoil3/decode/k$a;)Lcoil3/request/f$a;", "Lcoil3/request/c;", "policy", "F", "(Lcoil3/request/c;)Lcoil3/request/f$a;", "k", "G", "L", "K", "image", "H", "(Lcoil3/n;)Lcoil3/request/f$a;", "I", "(Lkotlin/jvm/functions/Function1;)Lcoil3/request/f$a;", "l", "m", "o", "p", "Lcoil3/request/f$b;", "defaults", "i", "(Lcoil3/request/f$b;)Lcoil3/request/f$a;", "d", "()Lcoil3/request/f;", "a", "Landroid/content/Context;", "b", "Lcoil3/request/f$b;", "c", "Ljava/lang/Object;", "Lcoil3/target/c;", "Lcoil3/request/f$d;", "Ljava/lang/String;", "memoryCacheKey", "", "Z", "memoryCacheKeyExtrasAreMutable", "lazyMemoryCacheKeyExtras", "diskCacheKey", "Lokio/v;", "Lkotlin/Pair;", "Lkotlin/Pair;", "fetcherFactory", "Lcoil3/decode/k$a;", "decoderFactory", "Lkotlin/coroutines/CoroutineContext;", "interceptorCoroutineContext", "n", "fetcherCoroutineContext", "decoderCoroutineContext", "Lcoil3/request/c;", "memoryCachePolicy", "q", "diskCachePolicy", "networkCachePolicy", "Lcoil3/memory/e$b;", "placeholderMemoryCacheKey", "Lkotlin/jvm/functions/Function1;", "placeholderFactory", "errorFactory", "v", "fallbackFactory", "w", "Lcoil3/size/k;", "sizeResolver", "Lcoil3/size/f;", "Lcoil3/size/c;", "lazyExtras", "", "()Ljava/util/Map;", "memoryCacheKeyExtras", "Lcoil3/l$a;", "()Lcoil3/l$a;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nImageRequest.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageRequest.kt\ncoil3/request/ImageRequest$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,716:1\n1#2:717\n*E\n"})
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final Context f69432a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private b f69433b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.m
        private Object f69434c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.m
        private coil3.target.c f69435d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.m
        private d f69436e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @qd.m
        private String f69437f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f69438g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @qd.l
        private Object f69439h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @qd.m
        private String f69440i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @qd.m
        private okio.v f69441j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        @qd.m
        private Pair<? extends j.a<?>, ? extends KClass<?>> f69442k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        @qd.m
        private k.a f69443l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        @qd.m
        private CoroutineContext f69444m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        @qd.m
        private CoroutineContext f69445n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        @qd.m
        private CoroutineContext f69446o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        @qd.m
        private coil3.request.c f69447p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        @qd.m
        private coil3.request.c f69448q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        @qd.m
        private coil3.request.c f69449r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        @qd.m
        private e.b f69450s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        @qd.m
        private Function1<? super f, ? extends coil3.n> f69451t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        @qd.m
        private Function1<? super f, ? extends coil3.n> f69452u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        @qd.m
        private Function1<? super f, ? extends coil3.n> f69453v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        @qd.m
        private coil3.size.k f69454w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        @qd.m
        private coil3.size.f f69455x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        @qd.m
        private coil3.size.c f69456y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        @qd.l
        private Object f69457z;

        /* JADX INFO: renamed from: coil3.request.f$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ImageRequest.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
        public static final class C0698a implements Function1<f, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final C0698a f69458a = new C0698a();

            public final void d(f fVar) {
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(f fVar) {
                return Unit.f107790a;
            }
        }

        /* JADX INFO: compiled from: ImageRequest.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
        public static final class b implements Function1<f, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final b f69459a = new b();

            public final void d(f fVar) {
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(f fVar) {
                return Unit.f107790a;
            }
        }

        /* JADX INFO: compiled from: ImageRequest.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
        public static final class c implements Function2<f, coil3.request.e, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final c f69460a = new c();

            public final void d(f fVar, coil3.request.e eVar) {
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(f fVar, coil3.request.e eVar) {
                return Unit.f107790a;
            }
        }

        /* JADX INFO: compiled from: ImageRequest.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
        public static final class d implements Function2<f, t, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final d f69461a = new d();

            public final void d(f fVar, t tVar) {
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(f fVar, t tVar) {
                return Unit.f107790a;
            }
        }

        /* JADX INFO: compiled from: ImageRequest.kt */
        @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\r\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"coil3/request/f$a$e", "Lcoil3/request/f$d;", "Lcoil3/request/f;", "request", "", "c", "(Lcoil3/request/f;)V", "d", "Lcoil3/request/e;", "result", "a", "(Lcoil3/request/f;Lcoil3/request/e;)V", "Lcoil3/request/t;", "b", "(Lcoil3/request/f;Lcoil3/request/t;)V", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 176)
        public static final class e implements d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Function1<f, Unit> f69462a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Function1<f, Unit> f69463b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Function2<f, coil3.request.e, Unit> f69464c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Function2<f, t, Unit> f69465d;

            /* JADX WARN: Multi-variable type inference failed */
            public e(Function1<? super f, Unit> function1, Function1<? super f, Unit> function12, Function2<? super f, ? super coil3.request.e, Unit> function2, Function2<? super f, ? super t, Unit> function22) {
                this.f69462a = function1;
                this.f69463b = function12;
                this.f69464c = function2;
                this.f69465d = function22;
            }

            @Override // coil3.request.f.d
            public void a(f fVar, coil3.request.e eVar) {
                this.f69464c.invoke(fVar, eVar);
            }

            @Override // coil3.request.f.d
            public void b(f fVar, t tVar) {
                this.f69465d.invoke(fVar, tVar);
            }

            @Override // coil3.request.f.d
            public void c(f fVar) {
                this.f69462a.invoke(fVar);
            }

            @Override // coil3.request.f.d
            public void d(f fVar) {
                this.f69463b.invoke(fVar);
            }
        }

        /* JADX INFO: renamed from: coil3.request.f$a$f, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ImageRequest.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
        public static final class C0699f implements Function1<coil3.n, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final C0699f f69466a = new C0699f();

            public final void d(coil3.n nVar) {
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(coil3.n nVar) {
                return Unit.f107790a;
            }
        }

        /* JADX INFO: compiled from: ImageRequest.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
        public static final class g implements Function1<coil3.n, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final g f69467a = new g();

            public final void d(coil3.n nVar) {
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(coil3.n nVar) {
                return Unit.f107790a;
            }
        }

        /* JADX INFO: compiled from: ImageRequest.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
        public static final class h implements Function1<coil3.n, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final h f69468a = new h();

            public final void d(coil3.n nVar) {
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(coil3.n nVar) {
                return Unit.f107790a;
            }
        }

        /* JADX INFO: compiled from: ImageRequest.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u0006¨\u0006\u000b"}, d2 = {"coil3/request/f$a$i", "Lcoil3/target/c;", "Lcoil3/n;", "placeholder", "", "a", "(Lcoil3/n;)V", "error", "d", "result", "c", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 176)
        public static final class i implements coil3.target.c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Function1<coil3.n, Unit> f69469a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Function1<coil3.n, Unit> f69470b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Function1<coil3.n, Unit> f69471c;

            /* JADX WARN: Multi-variable type inference failed */
            public i(Function1<? super coil3.n, Unit> function1, Function1<? super coil3.n, Unit> function12, Function1<? super coil3.n, Unit> function13) {
                this.f69469a = function1;
                this.f69470b = function12;
                this.f69471c = function13;
            }

            @Override // coil3.target.c
            public void a(coil3.n nVar) {
                this.f69469a.invoke(nVar);
            }

            @Override // coil3.target.c
            public void c(coil3.n nVar) {
                this.f69471c.invoke(nVar);
            }

            @Override // coil3.target.c
            public void d(coil3.n nVar) {
                this.f69470b.invoke(nVar);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @JvmOverloads
        public a(@qd.l f fVar) {
            this(fVar, null, 2, 0 == true ? 1 : 0);
        }

        public static a A(a aVar, Function1 function1, Function1 function12, Function2 function2, Function2 function22, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                function1 = C0698a.f69458a;
            }
            if ((i10 & 2) != 0) {
                function12 = b.f69459a;
            }
            if ((i10 & 4) != 0) {
                function2 = c.f69460a;
            }
            if ((i10 & 8) != 0) {
                function22 = d.f69461a;
            }
            aVar.f69436e = new e(function1, function12, function2, function22);
            return aVar;
        }

        private static final coil3.n J(coil3.n nVar, f fVar) {
            return nVar;
        }

        public static a V(a aVar, Function1 function1, Function1 function12, Function1 function13, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                function1 = C0699f.f69466a;
            }
            if ((i10 & 2) != 0) {
                function12 = g.f69467a;
            }
            if ((i10 & 4) != 0) {
                function13 = h.f69468a;
            }
            aVar.f69435d = new i(function1, function12, function13);
            return aVar;
        }

        public static coil3.n a(coil3.n nVar, f fVar) {
            return nVar;
        }

        public static coil3.n b(coil3.n nVar, f fVar) {
            return nVar;
        }

        public static coil3.n c(coil3.n nVar, f fVar) {
            return nVar;
        }

        private static final coil3.n n(coil3.n nVar, f fVar) {
            return nVar;
        }

        private static final coil3.n q(coil3.n nVar, f fVar) {
            return nVar;
        }

        private final Map<String, String> w() {
            Object objJ0 = this.f69439h;
            if (!Intrinsics.g(objJ0, Boolean.valueOf(this.f69438g))) {
                if (!(objJ0 instanceof Map)) {
                    throw new AssertionError();
                }
                objJ0 = MapsKt.J0((Map) objJ0);
                this.f69439h = objJ0;
                this.f69438g = true;
            }
            Intrinsics.n(objJ0, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.String>");
            return TypeIntrinsics.k(objJ0);
        }

        @qd.l
        public final a B(@qd.m e.b bVar) {
            this.f69437f = bVar != null ? bVar.d() : null;
            Map<String, String> mapC = bVar != null ? bVar.c() : null;
            if (mapC == null) {
                mapC = MapsKt.z();
            }
            this.f69439h = MapsKt.J0(mapC);
            this.f69438g = true;
            return this;
        }

        @qd.l
        public final a C(@qd.m String str) {
            this.f69437f = str;
            return this;
        }

        @qd.l
        public final a D(@qd.l String str, @qd.m String str2) {
            if (str2 != null) {
                w().put(str, str2);
                return this;
            }
            w().remove(str);
            return this;
        }

        @qd.l
        public final a E(@qd.l Map<String, String> map) {
            this.f69439h = MapsKt.J0(map);
            this.f69438g = true;
            return this;
        }

        @qd.l
        public final a F(@qd.l coil3.request.c cVar) {
            this.f69447p = cVar;
            return this;
        }

        @qd.l
        public final a G(@qd.l coil3.request.c cVar) {
            this.f69449r = cVar;
            return this;
        }

        @qd.l
        public final a H(@qd.m coil3.n nVar) {
            this.f69451t = new coil3.r(nVar);
            return this;
        }

        @qd.l
        public final a I(@qd.l Function1<? super f, ? extends coil3.n> function1) {
            this.f69451t = function1;
            return this;
        }

        @qd.l
        public final a K(@qd.m e.b bVar) {
            this.f69450s = bVar;
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @qd.l
        public final a L(@qd.m String str) {
            e.b bVar = null;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            if (str != null) {
                bVar = new e.b(str, objArr2 == true ? 1 : 0, 2, objArr == true ? 1 : 0);
            }
            this.f69450s = bVar;
            return this;
        }

        @qd.l
        public final a M(@qd.l coil3.size.c cVar) {
            this.f69456y = cVar;
            return this;
        }

        @qd.l
        public final a N(@qd.l coil3.size.f fVar) {
            this.f69455x = fVar;
            return this;
        }

        @qd.l
        public final a O(int i10) {
            R(coil3.size.j.a(i10, i10));
            return this;
        }

        @qd.l
        public final a P(int i10, int i11) {
            R(coil3.size.j.a(i10, i11));
            return this;
        }

        @qd.l
        public final a Q(@qd.l coil3.size.a aVar, @qd.l coil3.size.a aVar2) {
            R(new coil3.size.i(aVar, aVar2));
            return this;
        }

        @qd.l
        public final a R(@qd.l coil3.size.i iVar) {
            this.f69454w = new coil3.size.d(iVar);
            return this;
        }

        @qd.l
        public final a S(@qd.l coil3.size.k kVar) {
            this.f69454w = kVar;
            return this;
        }

        @qd.l
        public final a T(@qd.m coil3.target.c cVar) {
            this.f69435d = cVar;
            return this;
        }

        @qd.l
        public final a U(@qd.l Function1<? super coil3.n, Unit> function1, @qd.l Function1<? super coil3.n, Unit> function12, @qd.l Function1<? super coil3.n, Unit> function13) {
            this.f69435d = new i(function1, function12, function13);
            return this;
        }

        @qd.l
        public final f d() {
            Map mapD;
            coil3.l lVarA;
            Context context = this.f69432a;
            Object obj = this.f69434c;
            if (obj == null) {
                obj = n.f69518a;
            }
            Object obj2 = obj;
            coil3.target.c cVar = this.f69435d;
            d dVar = this.f69436e;
            String str = this.f69437f;
            Object obj3 = this.f69439h;
            if (Intrinsics.g(obj3, Boolean.valueOf(this.f69438g))) {
                Intrinsics.n(obj3, "null cannot be cast to non-null type kotlin.collections.MutableMap<*, *>");
                mapD = coil3.util.e.d(TypeIntrinsics.k(obj3));
            } else {
                if (!(obj3 instanceof Map)) {
                    throw new AssertionError();
                }
                mapD = (Map) obj3;
            }
            Map map = mapD;
            Intrinsics.n(map, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
            String str2 = this.f69440i;
            okio.v vVarI = this.f69441j;
            if (vVarI == null) {
                vVarI = this.f69433b.i();
            }
            okio.v vVar = vVarI;
            Pair<? extends j.a<?>, ? extends KClass<?>> pair = this.f69442k;
            k.a aVar = this.f69443l;
            coil3.request.c cVarK = this.f69447p;
            if (cVarK == null) {
                cVarK = this.f69433b.k();
            }
            coil3.request.c cVar2 = cVarK;
            coil3.request.c cVarD = this.f69448q;
            if (cVarD == null) {
                cVarD = this.f69433b.d();
            }
            coil3.request.c cVar3 = cVarD;
            coil3.request.c cVarL = this.f69449r;
            if (cVarL == null) {
                cVarL = this.f69433b.l();
            }
            coil3.request.c cVar4 = cVarL;
            CoroutineContext coroutineContextJ = this.f69444m;
            if (coroutineContextJ == null) {
                coroutineContextJ = this.f69433b.j();
            }
            CoroutineContext coroutineContext = coroutineContextJ;
            CoroutineContext coroutineContextH = this.f69445n;
            if (coroutineContextH == null) {
                coroutineContextH = this.f69433b.h();
            }
            CoroutineContext coroutineContext2 = coroutineContextH;
            CoroutineContext coroutineContextC = this.f69446o;
            if (coroutineContextC == null) {
                coroutineContextC = this.f69433b.c();
            }
            CoroutineContext coroutineContext3 = coroutineContextC;
            e.b bVar = this.f69450s;
            Function1 function1M = this.f69451t;
            if (function1M == null) {
                function1M = this.f69433b.m();
            }
            Function1 function1 = function1M;
            Function1 function1E = this.f69452u;
            if (function1E == null) {
                function1E = this.f69433b.e();
            }
            Function1 function12 = function1E;
            Function1 function1G = this.f69453v;
            if (function1G == null) {
                function1G = this.f69433b.g();
            }
            Function1 function13 = function1G;
            coil3.size.k kVarP = this.f69454w;
            if (kVarP == null) {
                kVarP = this.f69433b.p();
            }
            coil3.size.k kVar = kVarP;
            coil3.size.f fVarO = this.f69455x;
            if (fVarO == null) {
                fVarO = this.f69433b.o();
            }
            coil3.size.f fVar = fVarO;
            coil3.size.c cVarN = this.f69456y;
            if (cVarN == null) {
                cVarN = this.f69433b.n();
            }
            coil3.size.c cVar5 = cVarN;
            Object obj4 = this.f69457z;
            if (obj4 instanceof l.a) {
                lVarA = ((l.a) obj4).a();
            } else {
                if (!(obj4 instanceof coil3.l)) {
                    throw new AssertionError();
                }
                lVarA = (coil3.l) obj4;
            }
            return new f(context, obj2, cVar, dVar, str, map, str2, vVar, pair, aVar, coroutineContext, coroutineContext2, coroutineContext3, cVar2, cVar3, cVar4, bVar, function1, function12, function13, kVar, fVar, cVar5, lVarA, new c(this.f69441j, this.f69444m, this.f69445n, this.f69446o, this.f69447p, this.f69448q, this.f69449r, this.f69451t, this.f69452u, this.f69453v, this.f69454w, this.f69455x, this.f69456y), this.f69433b, null);
        }

        @qd.l
        public final a e(@qd.l CoroutineContext coroutineContext) {
            this.f69444m = coroutineContext;
            this.f69445n = coroutineContext;
            this.f69446o = coroutineContext;
            return this;
        }

        @qd.l
        public final a f(@qd.m Object obj) {
            this.f69434c = obj;
            return this;
        }

        @qd.l
        public final a g(@qd.l CoroutineContext coroutineContext) {
            this.f69446o = coroutineContext;
            return this;
        }

        @qd.l
        public final a h(@qd.l k.a aVar) {
            this.f69443l = aVar;
            return this;
        }

        @qd.l
        public final a i(@qd.l b bVar) {
            this.f69433b = bVar;
            return this;
        }

        @qd.l
        public final a j(@qd.m String str) {
            this.f69440i = str;
            return this;
        }

        @qd.l
        public final a k(@qd.l coil3.request.c cVar) {
            this.f69448q = cVar;
            return this;
        }

        @qd.l
        public final a l(@qd.m coil3.n nVar) {
            this.f69452u = new coil3.r(nVar);
            return this;
        }

        @qd.l
        public final a m(@qd.l Function1<? super f, ? extends coil3.n> function1) {
            this.f69452u = function1;
            return this;
        }

        @qd.l
        public final a o(@qd.m coil3.n nVar) {
            this.f69453v = new coil3.r(nVar);
            return this;
        }

        @qd.l
        public final a p(@qd.l Function1<? super f, ? extends coil3.n> function1) {
            this.f69453v = function1;
            return this;
        }

        @qd.l
        public final a r(@qd.l CoroutineContext coroutineContext) {
            this.f69445n = coroutineContext;
            return this;
        }

        public final <T> a s(j.a<T> aVar) {
            Intrinsics.P();
            throw null;
        }

        @qd.l
        public final <T> a t(@qd.l j.a<T> aVar, @qd.l KClass<T> kClass) {
            this.f69442k = new Pair<>(aVar, kClass);
            return this;
        }

        @qd.l
        public final a u(@qd.l okio.v vVar) {
            this.f69441j = vVar;
            return this;
        }

        @qd.l
        public final l.a v() {
            Object obj = this.f69457z;
            if (obj instanceof l.a) {
                return (l.a) obj;
            }
            if (!(obj instanceof coil3.l)) {
                throw new AssertionError();
            }
            coil3.l lVar = (coil3.l) obj;
            lVar.getClass();
            l.a aVar = new l.a(lVar);
            this.f69457z = aVar;
            return aVar;
        }

        @qd.l
        public final a x(@qd.l CoroutineContext coroutineContext) {
            this.f69444m = coroutineContext;
            return this;
        }

        @qd.l
        public final a y(@qd.m d dVar) {
            this.f69436e = dVar;
            return this;
        }

        @qd.l
        public final a z(@qd.l Function1<? super f, Unit> function1, @qd.l Function1<? super f, Unit> function12, @qd.l Function2<? super f, ? super coil3.request.e, Unit> function2, @qd.l Function2<? super f, ? super t, Unit> function22) {
            this.f69436e = new e(function1, function12, function2, function22);
            return this;
        }

        public a(@qd.l Context context) {
            this.f69432a = context;
            this.f69433b = b.f69473p;
            this.f69434c = null;
            this.f69435d = null;
            this.f69436e = null;
            this.f69437f = null;
            this.f69439h = MapsKt.z();
            this.f69440i = null;
            this.f69441j = null;
            this.f69442k = null;
            this.f69443l = null;
            this.f69444m = null;
            this.f69445n = null;
            this.f69446o = null;
            this.f69447p = null;
            this.f69448q = null;
            this.f69449r = null;
            this.f69450s = null;
            this.f69451t = j0.j();
            this.f69452u = j0.j();
            this.f69453v = j0.j();
            this.f69454w = null;
            this.f69455x = null;
            this.f69456y = null;
            this.f69457z = coil3.l.f69236c;
        }

        @JvmOverloads
        public a(@qd.l f fVar, @qd.l Context context) {
            this.f69432a = context;
            this.f69433b = fVar.g();
            this.f69434c = fVar.d();
            this.f69435d = fVar.B();
            this.f69436e = fVar.r();
            this.f69437f = fVar.s();
            this.f69439h = fVar.t();
            this.f69440i = fVar.i();
            this.f69441j = fVar.h().h();
            this.f69442k = fVar.o();
            this.f69443l = fVar.f();
            this.f69444m = fVar.h().i();
            this.f69445n = fVar.h().g();
            this.f69446o = fVar.h().c();
            this.f69447p = fVar.h().j();
            this.f69448q = fVar.h().d();
            this.f69449r = fVar.h().k();
            this.f69450s = fVar.x();
            this.f69451t = fVar.h().l();
            this.f69452u = fVar.h().e();
            this.f69453v = fVar.h().f();
            this.f69454w = fVar.h().o();
            this.f69455x = fVar.h().n();
            this.f69456y = fVar.h().m();
            this.f69457z = fVar.l();
        }

        public /* synthetic */ a(f fVar, Context context, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(fVar, (i10 & 2) != 0 ? fVar.c() : context);
        }
    }

    /* JADX INFO: compiled from: ImageRequest.kt */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b%\u0018\u0000 62\u00020\u0001:\u0001\u001cB½\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\b\u0012\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\f\u0012\u0016\b\u0002\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\f\u0012\u0016\b\u0002\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\f\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0016\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ¯\u0001\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\b2\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\f2\u0016\b\u0002\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\f2\u0016\b\u0002\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\f2\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b%\u0010\"\u001a\u0004\b&\u0010$R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b'\u0010\"\u001a\u0004\b%\u0010$R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b,\u0010)\u001a\u0004\b'\u0010+R\u0017\u0010\u000b\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b-\u0010)\u001a\u0004\b.\u0010+R%\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\f8\u0006¢\u0006\f\n\u0004\b&\u0010/\u001a\u0004\b0\u00101R%\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\f8\u0006¢\u0006\f\n\u0004\b\u001f\u0010/\u001a\u0004\b(\u00101R%\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\f8\u0006¢\u0006\f\n\u0004\b#\u0010/\u001a\u0004\b-\u00101R\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b*\u00102\u001a\u0004\b3\u00104R\u0017\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b.\u00105\u001a\u0004\b6\u00107R\u0017\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b0\u00108\u001a\u0004\b9\u0010:R\u0017\u0010\u0019\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b9\u0010;\u001a\u0004\b,\u0010<¨\u0006="}, d2 = {"Lcoil3/request/f$b;", "", "Lokio/v;", "fileSystem", "Lkotlin/coroutines/CoroutineContext;", "interceptorCoroutineContext", "fetcherCoroutineContext", "decoderCoroutineContext", "Lcoil3/request/c;", "memoryCachePolicy", "diskCachePolicy", "networkCachePolicy", "Lkotlin/Function1;", "Lcoil3/request/f;", "Lcoil3/n;", "placeholderFactory", "errorFactory", "fallbackFactory", "Lcoil3/size/k;", "sizeResolver", "Lcoil3/size/f;", "scale", "Lcoil3/size/c;", "precision", "Lcoil3/l;", "extras", "<init>", "(Lokio/v;Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/CoroutineContext;Lcoil3/request/c;Lcoil3/request/c;Lcoil3/request/c;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lcoil3/size/k;Lcoil3/size/f;Lcoil3/size/c;Lcoil3/l;)V", "a", "(Lokio/v;Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/CoroutineContext;Lcoil3/request/c;Lcoil3/request/c;Lcoil3/request/c;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lcoil3/size/c;Lcoil3/l;)Lcoil3/request/f$b;", "Lokio/v;", "i", "()Lokio/v;", "b", "Lkotlin/coroutines/CoroutineContext;", "j", "()Lkotlin/coroutines/CoroutineContext;", "c", "h", "d", "e", "Lcoil3/request/c;", "k", "()Lcoil3/request/c;", "f", "g", "l", "Lkotlin/jvm/functions/Function1;", "m", "()Lkotlin/jvm/functions/Function1;", "Lcoil3/size/k;", "p", "()Lcoil3/size/k;", "Lcoil3/size/f;", "o", "()Lcoil3/size/f;", "Lcoil3/size/c;", "n", "()Lcoil3/size/c;", "Lcoil3/l;", "()Lcoil3/l;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        @qd.l
        public static final a f69472o = new a();

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        @qd.l
        @JvmField
        public static final b f69473p = new b(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final okio.v f69474a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private final CoroutineContext f69475b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        private final CoroutineContext f69476c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        private final CoroutineContext f69477d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        private final coil3.request.c f69478e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @qd.l
        private final coil3.request.c f69479f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @qd.l
        private final coil3.request.c f69480g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @qd.l
        private final Function1<f, coil3.n> f69481h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @qd.l
        private final Function1<f, coil3.n> f69482i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @qd.l
        private final Function1<f, coil3.n> f69483j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        @qd.l
        private final coil3.size.k f69484k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        @qd.l
        private final coil3.size.f f69485l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        @qd.l
        private final coil3.size.c f69486m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        @qd.l
        private final coil3.l f69487n;

        /* JADX INFO: compiled from: ImageRequest.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcoil3/request/f$b$a;", "", "<init>", "()V", "Lcoil3/request/f$b;", "DEFAULT", "Lcoil3/request/f$b;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class a {
            private a() {
            }

            public a(DefaultConstructorMarker defaultConstructorMarker) {
            }
        }

        public b() {
            this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ b b(b bVar, okio.v vVar, CoroutineContext coroutineContext, CoroutineContext coroutineContext2, CoroutineContext coroutineContext3, coil3.request.c cVar, coil3.request.c cVar2, coil3.request.c cVar3, Function1 function1, Function1 function12, Function1 function13, coil3.size.c cVar4, coil3.l lVar, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                vVar = bVar.f69474a;
            }
            if ((i10 & 2) != 0) {
                coroutineContext = bVar.f69475b;
            }
            if ((i10 & 4) != 0) {
                coroutineContext2 = bVar.f69476c;
            }
            if ((i10 & 8) != 0) {
                coroutineContext3 = bVar.f69477d;
            }
            if ((i10 & 16) != 0) {
                cVar = bVar.f69478e;
            }
            if ((i10 & 32) != 0) {
                cVar2 = bVar.f69479f;
            }
            if ((i10 & 64) != 0) {
                cVar3 = bVar.f69480g;
            }
            if ((i10 & 128) != 0) {
                function1 = bVar.f69481h;
            }
            if ((i10 & 256) != 0) {
                function12 = bVar.f69482i;
            }
            if ((i10 & 512) != 0) {
                function13 = bVar.f69483j;
            }
            if ((i10 & 1024) != 0) {
                cVar4 = bVar.f69486m;
            }
            if ((i10 & 2048) != 0) {
                lVar = bVar.f69487n;
            }
            coil3.size.c cVar5 = cVar4;
            coil3.l lVar2 = lVar;
            Function1 function14 = function12;
            Function1 function15 = function13;
            coil3.request.c cVar6 = cVar3;
            Function1 function16 = function1;
            coil3.request.c cVar7 = cVar;
            coil3.request.c cVar8 = cVar2;
            return bVar.a(vVar, coroutineContext, coroutineContext2, coroutineContext3, cVar7, cVar8, cVar6, function16, function14, function15, cVar5, lVar2);
        }

        @qd.l
        public final b a(@qd.l okio.v vVar, @qd.l CoroutineContext coroutineContext, @qd.l CoroutineContext coroutineContext2, @qd.l CoroutineContext coroutineContext3, @qd.l coil3.request.c cVar, @qd.l coil3.request.c cVar2, @qd.l coil3.request.c cVar3, @qd.l Function1<? super f, ? extends coil3.n> function1, @qd.l Function1<? super f, ? extends coil3.n> function12, @qd.l Function1<? super f, ? extends coil3.n> function13, @qd.l coil3.size.c cVar4, @qd.l coil3.l lVar) {
            return new b(vVar, coroutineContext, coroutineContext2, coroutineContext3, cVar, cVar2, cVar3, function1, function12, function13, null, null, cVar4, lVar, 3072, null);
        }

        @qd.l
        public final CoroutineContext c() {
            return this.f69477d;
        }

        @qd.l
        public final coil3.request.c d() {
            return this.f69479f;
        }

        @qd.l
        public final Function1<f, coil3.n> e() {
            return this.f69482i;
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.g(this.f69474a, bVar.f69474a) && Intrinsics.g(this.f69475b, bVar.f69475b) && Intrinsics.g(this.f69476c, bVar.f69476c) && Intrinsics.g(this.f69477d, bVar.f69477d) && this.f69478e == bVar.f69478e && this.f69479f == bVar.f69479f && this.f69480g == bVar.f69480g && Intrinsics.g(this.f69481h, bVar.f69481h) && Intrinsics.g(this.f69482i, bVar.f69482i) && Intrinsics.g(this.f69483j, bVar.f69483j) && Intrinsics.g(this.f69484k, bVar.f69484k) && this.f69485l == bVar.f69485l && this.f69486m == bVar.f69486m && Intrinsics.g(this.f69487n, bVar.f69487n);
        }

        @qd.l
        public final coil3.l f() {
            return this.f69487n;
        }

        @qd.l
        public final Function1<f, coil3.n> g() {
            return this.f69483j;
        }

        @qd.l
        public final CoroutineContext h() {
            return this.f69476c;
        }

        public int hashCode() {
            return this.f69487n.hashCode() + ((this.f69486m.hashCode() + ((this.f69485l.hashCode() + ((this.f69484k.hashCode() + ((this.f69483j.hashCode() + ((this.f69482i.hashCode() + ((this.f69481h.hashCode() + ((this.f69480g.hashCode() + ((this.f69479f.hashCode() + ((this.f69478e.hashCode() + ((this.f69477d.hashCode() + ((this.f69476c.hashCode() + ((this.f69475b.hashCode() + (this.f69474a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
        }

        @qd.l
        public final okio.v i() {
            return this.f69474a;
        }

        @qd.l
        public final CoroutineContext j() {
            return this.f69475b;
        }

        @qd.l
        public final coil3.request.c k() {
            return this.f69478e;
        }

        @qd.l
        public final coil3.request.c l() {
            return this.f69480g;
        }

        @qd.l
        public final Function1<f, coil3.n> m() {
            return this.f69481h;
        }

        @qd.l
        public final coil3.size.c n() {
            return this.f69486m;
        }

        @qd.l
        public final coil3.size.f o() {
            return this.f69485l;
        }

        @qd.l
        public final coil3.size.k p() {
            return this.f69484k;
        }

        @qd.l
        public String toString() {
            return "Defaults(fileSystem=" + this.f69474a + ", interceptorCoroutineContext=" + this.f69475b + ", fetcherCoroutineContext=" + this.f69476c + ", decoderCoroutineContext=" + this.f69477d + ", memoryCachePolicy=" + this.f69478e + ", diskCachePolicy=" + this.f69479f + ", networkCachePolicy=" + this.f69480g + ", placeholderFactory=" + this.f69481h + ", errorFactory=" + this.f69482i + ", fallbackFactory=" + this.f69483j + ", sizeResolver=" + this.f69484k + ", scale=" + this.f69485l + ", precision=" + this.f69486m + ", extras=" + this.f69487n + ')';
        }

        public b(okio.v vVar, CoroutineContext coroutineContext, CoroutineContext coroutineContext2, CoroutineContext coroutineContext3, coil3.request.c cVar, coil3.request.c cVar2, coil3.request.c cVar3, Function1 function1, Function1 function12, Function1 function13, coil3.size.k kVar, coil3.size.f fVar, coil3.size.c cVar4, coil3.l lVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? okio.v.f115970b : vVar, (i10 & 2) != 0 ? EmptyCoroutineContext.f108033a : coroutineContext, (i10 & 4) != 0 ? j1.c() : coroutineContext2, (i10 & 8) != 0 ? j1.c() : coroutineContext3, (i10 & 16) != 0 ? coil3.request.c.ENABLED : cVar, (i10 & 32) != 0 ? coil3.request.c.ENABLED : cVar2, (i10 & 64) != 0 ? coil3.request.c.ENABLED : cVar3, (i10 & 128) != 0 ? j0.j() : function1, (i10 & 256) != 0 ? j0.j() : function12, (i10 & 512) != 0 ? j0.j() : function13, (i10 & 1024) != 0 ? coil3.size.k.f69567h1 : kVar, (i10 & 2048) != 0 ? coil3.size.f.FIT : fVar, (i10 & 4096) != 0 ? coil3.size.c.EXACT : cVar4, (i10 & 8192) != 0 ? coil3.l.f69236c : lVar);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b(@qd.l okio.v vVar, @qd.l CoroutineContext coroutineContext, @qd.l CoroutineContext coroutineContext2, @qd.l CoroutineContext coroutineContext3, @qd.l coil3.request.c cVar, @qd.l coil3.request.c cVar2, @qd.l coil3.request.c cVar3, @qd.l Function1<? super f, ? extends coil3.n> function1, @qd.l Function1<? super f, ? extends coil3.n> function12, @qd.l Function1<? super f, ? extends coil3.n> function13, @qd.l coil3.size.k kVar, @qd.l coil3.size.f fVar, @qd.l coil3.size.c cVar4, @qd.l coil3.l lVar) {
            this.f69474a = vVar;
            this.f69475b = coroutineContext;
            this.f69476c = coroutineContext2;
            this.f69477d = coroutineContext3;
            this.f69478e = cVar;
            this.f69479f = cVar2;
            this.f69480g = cVar3;
            this.f69481h = function1;
            this.f69482i = function12;
            this.f69483j = function13;
            this.f69484k = kVar;
            this.f69485l = fVar;
            this.f69486m = cVar4;
            this.f69487n = lVar;
        }
    }

    /* JADX INFO: compiled from: ImageRequest.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\"\u0018\u00002\u00020\u0001B³\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\u0016\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\f\u0012\u0016\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\f\u0012\u0016\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\f\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019JÓ\u0001\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b2\u0018\b\u0002\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\f2\u0018\b\u0002\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\f2\u0018\b\u0002\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b#\u0010 \u001a\u0004\b$\u0010\"R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b%\u0010 \u001a\u0004\b#\u0010\"R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0019\u0010\n\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b*\u0010'\u001a\u0004\b%\u0010)R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b$\u0010'\u001a\u0004\b+\u0010)R'\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u001d\u0010,\u001a\u0004\b-\u0010.R'\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b!\u0010,\u001a\u0004\b&\u0010.R'\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b(\u0010,\u001a\u0004\b*\u0010.R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b+\u0010/\u001a\u0004\b0\u00101R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\b-\u00102\u001a\u0004\b3\u00104R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b5\u00107¨\u00068"}, d2 = {"Lcoil3/request/f$c;", "", "Lokio/v;", "fileSystem", "Lkotlin/coroutines/CoroutineContext;", "interceptorCoroutineContext", "fetcherCoroutineContext", "decoderCoroutineContext", "Lcoil3/request/c;", "memoryCachePolicy", "diskCachePolicy", "networkCachePolicy", "Lkotlin/Function1;", "Lcoil3/request/f;", "Lcoil3/n;", "placeholderFactory", "errorFactory", "fallbackFactory", "Lcoil3/size/k;", "sizeResolver", "Lcoil3/size/f;", "scale", "Lcoil3/size/c;", "precision", "<init>", "(Lokio/v;Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/CoroutineContext;Lcoil3/request/c;Lcoil3/request/c;Lcoil3/request/c;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lcoil3/size/k;Lcoil3/size/f;Lcoil3/size/c;)V", "a", "(Lokio/v;Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/CoroutineContext;Lcoil3/request/c;Lcoil3/request/c;Lcoil3/request/c;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lcoil3/size/k;Lcoil3/size/f;Lcoil3/size/c;)Lcoil3/request/f$c;", "Lokio/v;", "h", "()Lokio/v;", "b", "Lkotlin/coroutines/CoroutineContext;", "i", "()Lkotlin/coroutines/CoroutineContext;", "c", "g", "d", "e", "Lcoil3/request/c;", "j", "()Lcoil3/request/c;", "f", "k", "Lkotlin/jvm/functions/Function1;", "l", "()Lkotlin/jvm/functions/Function1;", "Lcoil3/size/k;", "o", "()Lcoil3/size/k;", "Lcoil3/size/f;", "n", "()Lcoil3/size/f;", "m", "Lcoil3/size/c;", "()Lcoil3/size/c;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.m
        private final okio.v f69488a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.m
        private final CoroutineContext f69489b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.m
        private final CoroutineContext f69490c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.m
        private final CoroutineContext f69491d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.m
        private final coil3.request.c f69492e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @qd.m
        private final coil3.request.c f69493f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @qd.m
        private final coil3.request.c f69494g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @qd.m
        private final Function1<f, coil3.n> f69495h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @qd.m
        private final Function1<f, coil3.n> f69496i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @qd.m
        private final Function1<f, coil3.n> f69497j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        @qd.m
        private final coil3.size.k f69498k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        @qd.m
        private final coil3.size.f f69499l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        @qd.m
        private final coil3.size.c f69500m;

        /* JADX WARN: Multi-variable type inference failed */
        public c(@qd.m okio.v vVar, @qd.m CoroutineContext coroutineContext, @qd.m CoroutineContext coroutineContext2, @qd.m CoroutineContext coroutineContext3, @qd.m coil3.request.c cVar, @qd.m coil3.request.c cVar2, @qd.m coil3.request.c cVar3, @qd.m Function1<? super f, ? extends coil3.n> function1, @qd.m Function1<? super f, ? extends coil3.n> function12, @qd.m Function1<? super f, ? extends coil3.n> function13, @qd.m coil3.size.k kVar, @qd.m coil3.size.f fVar, @qd.m coil3.size.c cVar4) {
            this.f69488a = vVar;
            this.f69489b = coroutineContext;
            this.f69490c = coroutineContext2;
            this.f69491d = coroutineContext3;
            this.f69492e = cVar;
            this.f69493f = cVar2;
            this.f69494g = cVar3;
            this.f69495h = function1;
            this.f69496i = function12;
            this.f69497j = function13;
            this.f69498k = kVar;
            this.f69499l = fVar;
            this.f69500m = cVar4;
        }

        public static c b(c cVar, okio.v vVar, CoroutineContext coroutineContext, CoroutineContext coroutineContext2, CoroutineContext coroutineContext3, coil3.request.c cVar2, coil3.request.c cVar3, coil3.request.c cVar4, Function1 function1, Function1 function12, Function1 function13, coil3.size.k kVar, coil3.size.f fVar, coil3.size.c cVar5, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                vVar = cVar.f69488a;
            }
            CoroutineContext coroutineContext4 = (i10 & 2) != 0 ? cVar.f69489b : coroutineContext;
            CoroutineContext coroutineContext5 = (i10 & 4) != 0 ? cVar.f69490c : coroutineContext2;
            CoroutineContext coroutineContext6 = (i10 & 8) != 0 ? cVar.f69491d : coroutineContext3;
            coil3.request.c cVar6 = (i10 & 16) != 0 ? cVar.f69492e : cVar2;
            coil3.request.c cVar7 = (i10 & 32) != 0 ? cVar.f69493f : cVar3;
            coil3.request.c cVar8 = (i10 & 64) != 0 ? cVar.f69494g : cVar4;
            Function1 function14 = (i10 & 128) != 0 ? cVar.f69495h : function1;
            Function1 function15 = (i10 & 256) != 0 ? cVar.f69496i : function12;
            Function1 function16 = (i10 & 512) != 0 ? cVar.f69497j : function13;
            coil3.size.k kVar2 = (i10 & 1024) != 0 ? cVar.f69498k : kVar;
            coil3.size.f fVar2 = (i10 & 2048) != 0 ? cVar.f69499l : fVar;
            coil3.size.c cVar9 = (i10 & 4096) != 0 ? cVar.f69500m : cVar5;
            cVar.getClass();
            return new c(vVar, coroutineContext4, coroutineContext5, coroutineContext6, cVar6, cVar7, cVar8, function14, function15, function16, kVar2, fVar2, cVar9);
        }

        @qd.l
        public final c a(@qd.m okio.v vVar, @qd.m CoroutineContext coroutineContext, @qd.m CoroutineContext coroutineContext2, @qd.m CoroutineContext coroutineContext3, @qd.m coil3.request.c cVar, @qd.m coil3.request.c cVar2, @qd.m coil3.request.c cVar3, @qd.m Function1<? super f, ? extends coil3.n> function1, @qd.m Function1<? super f, ? extends coil3.n> function12, @qd.m Function1<? super f, ? extends coil3.n> function13, @qd.m coil3.size.k kVar, @qd.m coil3.size.f fVar, @qd.m coil3.size.c cVar4) {
            return new c(vVar, coroutineContext, coroutineContext2, coroutineContext3, cVar, cVar2, cVar3, function1, function12, function13, kVar, fVar, cVar4);
        }

        @qd.m
        public final CoroutineContext c() {
            return this.f69491d;
        }

        @qd.m
        public final coil3.request.c d() {
            return this.f69493f;
        }

        @qd.m
        public final Function1<f, coil3.n> e() {
            return this.f69496i;
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return Intrinsics.g(this.f69488a, cVar.f69488a) && Intrinsics.g(this.f69489b, cVar.f69489b) && Intrinsics.g(this.f69490c, cVar.f69490c) && Intrinsics.g(this.f69491d, cVar.f69491d) && this.f69492e == cVar.f69492e && this.f69493f == cVar.f69493f && this.f69494g == cVar.f69494g && Intrinsics.g(this.f69495h, cVar.f69495h) && Intrinsics.g(this.f69496i, cVar.f69496i) && Intrinsics.g(this.f69497j, cVar.f69497j) && Intrinsics.g(this.f69498k, cVar.f69498k) && this.f69499l == cVar.f69499l && this.f69500m == cVar.f69500m;
        }

        @qd.m
        public final Function1<f, coil3.n> f() {
            return this.f69497j;
        }

        @qd.m
        public final CoroutineContext g() {
            return this.f69490c;
        }

        @qd.m
        public final okio.v h() {
            return this.f69488a;
        }

        public int hashCode() {
            okio.v vVar = this.f69488a;
            int iHashCode = (vVar == null ? 0 : vVar.hashCode()) * 31;
            CoroutineContext coroutineContext = this.f69489b;
            int iHashCode2 = (iHashCode + (coroutineContext == null ? 0 : coroutineContext.hashCode())) * 31;
            CoroutineContext coroutineContext2 = this.f69490c;
            int iHashCode3 = (iHashCode2 + (coroutineContext2 == null ? 0 : coroutineContext2.hashCode())) * 31;
            CoroutineContext coroutineContext3 = this.f69491d;
            int iHashCode4 = (iHashCode3 + (coroutineContext3 == null ? 0 : coroutineContext3.hashCode())) * 31;
            coil3.request.c cVar = this.f69492e;
            int iHashCode5 = (iHashCode4 + (cVar == null ? 0 : cVar.hashCode())) * 31;
            coil3.request.c cVar2 = this.f69493f;
            int iHashCode6 = (iHashCode5 + (cVar2 == null ? 0 : cVar2.hashCode())) * 31;
            coil3.request.c cVar3 = this.f69494g;
            int iHashCode7 = (iHashCode6 + (cVar3 == null ? 0 : cVar3.hashCode())) * 31;
            Function1<f, coil3.n> function1 = this.f69495h;
            int iHashCode8 = (iHashCode7 + (function1 == null ? 0 : function1.hashCode())) * 31;
            Function1<f, coil3.n> function12 = this.f69496i;
            int iHashCode9 = (iHashCode8 + (function12 == null ? 0 : function12.hashCode())) * 31;
            Function1<f, coil3.n> function13 = this.f69497j;
            int iHashCode10 = (iHashCode9 + (function13 == null ? 0 : function13.hashCode())) * 31;
            coil3.size.k kVar = this.f69498k;
            int iHashCode11 = (iHashCode10 + (kVar == null ? 0 : kVar.hashCode())) * 31;
            coil3.size.f fVar = this.f69499l;
            int iHashCode12 = (iHashCode11 + (fVar == null ? 0 : fVar.hashCode())) * 31;
            coil3.size.c cVar4 = this.f69500m;
            return iHashCode12 + (cVar4 != null ? cVar4.hashCode() : 0);
        }

        @qd.m
        public final CoroutineContext i() {
            return this.f69489b;
        }

        @qd.m
        public final coil3.request.c j() {
            return this.f69492e;
        }

        @qd.m
        public final coil3.request.c k() {
            return this.f69494g;
        }

        @qd.m
        public final Function1<f, coil3.n> l() {
            return this.f69495h;
        }

        @qd.m
        public final coil3.size.c m() {
            return this.f69500m;
        }

        @qd.m
        public final coil3.size.f n() {
            return this.f69499l;
        }

        @qd.m
        public final coil3.size.k o() {
            return this.f69498k;
        }

        @qd.l
        public String toString() {
            return "Defined(fileSystem=" + this.f69488a + ", interceptorCoroutineContext=" + this.f69489b + ", fetcherCoroutineContext=" + this.f69490c + ", decoderCoroutineContext=" + this.f69491d + ", memoryCachePolicy=" + this.f69492e + ", diskCachePolicy=" + this.f69493f + ", networkCachePolicy=" + this.f69494g + ", placeholderFactory=" + this.f69495h + ", errorFactory=" + this.f69496i + ", fallbackFactory=" + this.f69497j + ", sizeResolver=" + this.f69498k + ", scale=" + this.f69499l + ", precision=" + this.f69500m + ')';
        }
    }

    /* JADX INFO: compiled from: ImageRequest.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\r\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000fÀ\u0006\u0001"}, d2 = {"Lcoil3/request/f$d;", "", "Lcoil3/request/f;", "request", "", "c", "(Lcoil3/request/f;)V", "d", "Lcoil3/request/e;", "result", "a", "(Lcoil3/request/f;Lcoil3/request/e;)V", "Lcoil3/request/t;", "b", "(Lcoil3/request/f;Lcoil3/request/t;)V", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface d {
        default void a(@qd.l f fVar, @qd.l e eVar) {
        }

        default void b(@qd.l f fVar, @qd.l t tVar) {
        }

        default void c(@qd.l f fVar) {
        }

        default void d(@qd.l f fVar) {
        }
    }

    public /* synthetic */ f(Context context, Object obj, coil3.target.c cVar, d dVar, String str, Map map, String str2, okio.v vVar, Pair pair, k.a aVar, CoroutineContext coroutineContext, CoroutineContext coroutineContext2, CoroutineContext coroutineContext3, coil3.request.c cVar2, coil3.request.c cVar3, coil3.request.c cVar4, e.b bVar, Function1 function1, Function1 function12, Function1 function13, coil3.size.k kVar, coil3.size.f fVar, coil3.size.c cVar5, coil3.l lVar, c cVar6, b bVar2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, obj, cVar, dVar, str, map, str2, vVar, pair, aVar, coroutineContext, coroutineContext2, coroutineContext3, cVar2, cVar3, cVar4, bVar, function1, function12, function13, kVar, fVar, cVar5, lVar, cVar6, bVar2);
    }

    public static a E(f fVar, Context context, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            context = fVar.f69406a;
        }
        fVar.getClass();
        return new a(fVar, context);
    }

    @qd.l
    public final coil3.size.k A() {
        return this.f69426u;
    }

    @qd.m
    public final coil3.target.c B() {
        return this.f69408c;
    }

    @JvmOverloads
    @qd.l
    public final a C() {
        return E(this, null, 1, null);
    }

    @JvmOverloads
    @qd.l
    public final a D(@qd.l Context context) {
        return new a(this, context);
    }

    @qd.m
    public final coil3.n F() {
        coil3.n nVarInvoke = this.f69423r.invoke(this);
        return nVarInvoke == null ? this.f69431z.m().invoke(this) : nVarInvoke;
    }

    @qd.m
    public final coil3.n a() {
        coil3.n nVarInvoke = this.f69424s.invoke(this);
        return nVarInvoke == null ? this.f69431z.e().invoke(this) : nVarInvoke;
    }

    @qd.m
    public final coil3.n b() {
        coil3.n nVarInvoke = this.f69425t.invoke(this);
        return nVarInvoke == null ? this.f69431z.g().invoke(this) : nVarInvoke;
    }

    @qd.l
    public final Context c() {
        return this.f69406a;
    }

    @qd.l
    public final Object d() {
        return this.f69407b;
    }

    @qd.l
    public final CoroutineContext e() {
        return this.f69418m;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.g(this.f69406a, fVar.f69406a) && Intrinsics.g(this.f69407b, fVar.f69407b) && Intrinsics.g(this.f69408c, fVar.f69408c) && Intrinsics.g(this.f69409d, fVar.f69409d) && Intrinsics.g(this.f69410e, fVar.f69410e) && Intrinsics.g(this.f69411f, fVar.f69411f) && Intrinsics.g(this.f69412g, fVar.f69412g) && Intrinsics.g(this.f69413h, fVar.f69413h) && Intrinsics.g(this.f69414i, fVar.f69414i) && Intrinsics.g(this.f69415j, fVar.f69415j) && Intrinsics.g(this.f69416k, fVar.f69416k) && Intrinsics.g(this.f69417l, fVar.f69417l) && Intrinsics.g(this.f69418m, fVar.f69418m) && this.f69419n == fVar.f69419n && this.f69420o == fVar.f69420o && this.f69421p == fVar.f69421p && Intrinsics.g(this.f69422q, fVar.f69422q) && Intrinsics.g(this.f69423r, fVar.f69423r) && Intrinsics.g(this.f69424s, fVar.f69424s) && Intrinsics.g(this.f69425t, fVar.f69425t) && Intrinsics.g(this.f69426u, fVar.f69426u) && this.f69427v == fVar.f69427v && this.f69428w == fVar.f69428w && Intrinsics.g(this.f69429x, fVar.f69429x) && Intrinsics.g(this.f69430y, fVar.f69430y) && Intrinsics.g(this.f69431z, fVar.f69431z);
    }

    @qd.m
    public final k.a f() {
        return this.f69415j;
    }

    @qd.l
    public final b g() {
        return this.f69431z;
    }

    @qd.l
    public final c h() {
        return this.f69430y;
    }

    public int hashCode() {
        int iHashCode = (this.f69407b.hashCode() + (this.f69406a.hashCode() * 31)) * 31;
        coil3.target.c cVar = this.f69408c;
        int iHashCode2 = (iHashCode + (cVar == null ? 0 : cVar.hashCode())) * 31;
        d dVar = this.f69409d;
        int iHashCode3 = (iHashCode2 + (dVar == null ? 0 : dVar.hashCode())) * 31;
        String str = this.f69410e;
        int iHashCode4 = (this.f69411f.hashCode() + ((iHashCode3 + (str == null ? 0 : str.hashCode())) * 31)) * 31;
        String str2 = this.f69412g;
        int iHashCode5 = (this.f69413h.hashCode() + ((iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31;
        Pair<j.a<?>, KClass<?>> pair = this.f69414i;
        int iHashCode6 = (iHashCode5 + (pair == null ? 0 : pair.hashCode())) * 31;
        k.a aVar = this.f69415j;
        int iHashCode7 = (this.f69421p.hashCode() + ((this.f69420o.hashCode() + ((this.f69419n.hashCode() + ((this.f69418m.hashCode() + ((this.f69417l.hashCode() + ((this.f69416k.hashCode() + ((iHashCode6 + (aVar == null ? 0 : aVar.hashCode())) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31;
        e.b bVar = this.f69422q;
        return this.f69431z.hashCode() + ((this.f69430y.hashCode() + ((this.f69429x.hashCode() + ((this.f69428w.hashCode() + ((this.f69427v.hashCode() + ((this.f69426u.hashCode() + ((this.f69425t.hashCode() + ((this.f69424s.hashCode() + ((this.f69423r.hashCode() + ((iHashCode7 + (bVar != null ? bVar.hashCode() : 0)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    @qd.m
    public final String i() {
        return this.f69412g;
    }

    @qd.l
    public final coil3.request.c j() {
        return this.f69420o;
    }

    @qd.l
    public final Function1<f, coil3.n> k() {
        return this.f69424s;
    }

    @qd.l
    public final coil3.l l() {
        return this.f69429x;
    }

    @qd.l
    public final Function1<f, coil3.n> m() {
        return this.f69425t;
    }

    @qd.l
    public final CoroutineContext n() {
        return this.f69417l;
    }

    @qd.m
    public final Pair<j.a<?>, KClass<?>> o() {
        return this.f69414i;
    }

    @qd.l
    public final okio.v p() {
        return this.f69413h;
    }

    @qd.l
    public final CoroutineContext q() {
        return this.f69416k;
    }

    @qd.m
    public final d r() {
        return this.f69409d;
    }

    @qd.m
    public final String s() {
        return this.f69410e;
    }

    @qd.l
    public final Map<String, String> t() {
        return this.f69411f;
    }

    @qd.l
    public String toString() {
        return "ImageRequest(context=" + this.f69406a + ", data=" + this.f69407b + ", target=" + this.f69408c + ", listener=" + this.f69409d + ", memoryCacheKey=" + this.f69410e + ", memoryCacheKeyExtras=" + this.f69411f + ", diskCacheKey=" + this.f69412g + ", fileSystem=" + this.f69413h + ", fetcherFactory=" + this.f69414i + ", decoderFactory=" + this.f69415j + ", interceptorCoroutineContext=" + this.f69416k + ", fetcherCoroutineContext=" + this.f69417l + ", decoderCoroutineContext=" + this.f69418m + ", memoryCachePolicy=" + this.f69419n + ", diskCachePolicy=" + this.f69420o + ", networkCachePolicy=" + this.f69421p + ", placeholderMemoryCacheKey=" + this.f69422q + ", placeholderFactory=" + this.f69423r + ", errorFactory=" + this.f69424s + ", fallbackFactory=" + this.f69425t + ", sizeResolver=" + this.f69426u + ", scale=" + this.f69427v + ", precision=" + this.f69428w + ", extras=" + this.f69429x + ", defined=" + this.f69430y + ", defaults=" + this.f69431z + ')';
    }

    @qd.l
    public final coil3.request.c u() {
        return this.f69419n;
    }

    @qd.l
    public final coil3.request.c v() {
        return this.f69421p;
    }

    @qd.l
    public final Function1<f, coil3.n> w() {
        return this.f69423r;
    }

    @qd.m
    public final e.b x() {
        return this.f69422q;
    }

    @qd.l
    public final coil3.size.c y() {
        return this.f69428w;
    }

    @qd.l
    public final coil3.size.f z() {
        return this.f69427v;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private f(Context context, Object obj, coil3.target.c cVar, d dVar, String str, Map<String, String> map, String str2, okio.v vVar, Pair<? extends j.a<?>, ? extends KClass<?>> pair, k.a aVar, CoroutineContext coroutineContext, CoroutineContext coroutineContext2, CoroutineContext coroutineContext3, coil3.request.c cVar2, coil3.request.c cVar3, coil3.request.c cVar4, e.b bVar, Function1<? super f, ? extends coil3.n> function1, Function1<? super f, ? extends coil3.n> function12, Function1<? super f, ? extends coil3.n> function13, coil3.size.k kVar, coil3.size.f fVar, coil3.size.c cVar5, coil3.l lVar, c cVar6, b bVar2) {
        this.f69406a = context;
        this.f69407b = obj;
        this.f69408c = cVar;
        this.f69409d = dVar;
        this.f69410e = str;
        this.f69411f = map;
        this.f69412g = str2;
        this.f69413h = vVar;
        this.f69414i = pair;
        this.f69415j = aVar;
        this.f69416k = coroutineContext;
        this.f69417l = coroutineContext2;
        this.f69418m = coroutineContext3;
        this.f69419n = cVar2;
        this.f69420o = cVar3;
        this.f69421p = cVar4;
        this.f69422q = bVar;
        this.f69423r = function1;
        this.f69424s = function12;
        this.f69425t = function13;
        this.f69426u = kVar;
        this.f69427v = fVar;
        this.f69428w = cVar5;
        this.f69429x = lVar;
        this.f69430y = cVar6;
        this.f69431z = bVar2;
    }
}