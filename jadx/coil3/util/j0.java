package coil3.util;

import androidx.activity.c1;
import coil3.decode.k;
import coil3.fetch.j;
import coil3.h;
import coil3.intercept.c;
import coil3.request.NullRequestDataException;
import java.io.Closeable;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;

/* JADX INFO: compiled from: utils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0017\u0010\u0003\u001a\u00020\u0002*\u00060\u0000j\u0002`\u0001H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0007\u001a\u00020\u0002*\u00060\u0005j\u0002`\u0006H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a1\u0010\u000e\u001a\u00020\t*\u00020\t2\u001c\u0010\r\u001a\u0018\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b\u0012\b\u0012\u0006\u0012\u0002\b\u00030\f\u0018\u00010\nH\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u001d\u0010\u0012\u001a\u00020\t*\u00020\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0013\u0010\u0016\u001a\u00020\u0015*\u00020\u0014H\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0017\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u0018H\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u001f\u0010!\u001a\u00020 2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0000¢\u0006\u0004\b!\u0010\"\"(\u0010)\u001a\u0010\u0012\u0004\u0012\u00020\u001c\u0012\u0006\u0012\u0004\u0018\u00010$0#8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0014\u0010-\u001a\u00020*8\u0000X\u0080T¢\u0006\u0006\n\u0004\b+\u0010,\"\u0014\u0010.\u001a\u00020*8\u0000X\u0080T¢\u0006\u0006\n\u0004\b!\u0010,\"\u0014\u0010/\u001a\u00020*8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0012\u0010,\"\u0014\u00100\u001a\u00020*8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u000e\u0010,\"\u0014\u00102\u001a\u00020*8\u0000X\u0080T¢\u0006\u0006\n\u0004\b1\u0010,\"\u0014\u00104\u001a\u00020*8\u0000X\u0080T¢\u0006\u0006\n\u0004\b3\u0010,\"\u0018\u00108\u001a\u00020**\u0002058@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b6\u00107\"\u0018\u0010<\u001a\u00020\u0015*\u0002098@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b:\u0010;\"\u0018\u0010@\u001a\u00020=*\u0002098@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b>\u0010?\"\u0018\u0010D\u001a\u00020A*\u0002098@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bB\u0010C¨\u0006E"}, d2 = {"Ljava/io/Closeable;", "Lokio/Closeable;", "", "h", "(Ljava/io/Closeable;)V", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "i", "(Ljava/lang/AutoCloseable;)V", "Lcoil3/h$a;", "Lkotlin/Pair;", "Lcoil3/fetch/j$a;", "Lkotlin/reflect/KClass;", "pair", "e", "(Lcoil3/h$a;Lkotlin/Pair;)Lcoil3/h$a;", "Lcoil3/decode/k$a;", "factory", "d", "(Lcoil3/h$a;Lcoil3/decode/k$a;)Lcoil3/h$a;", "", "", "o", "(I)Z", "Lcoil3/l0;", "uri", "n", "(Lcoil3/l0;)Z", "Lcoil3/request/f;", "request", "", "throwable", "Lcoil3/request/e;", "c", "(Lcoil3/request/f;Ljava/lang/Throwable;)Lcoil3/request/e;", "Lkotlin/Function1;", "Lcoil3/n;", "a", "Lkotlin/jvm/functions/Function1;", "j", "()Lkotlin/jvm/functions/Function1;", "EMPTY_IMAGE_FACTORY", "", "b", "Ljava/lang/String;", "MIME_TYPE_JPEG", "MIME_TYPE_WEBP", "MIME_TYPE_HEIC", "MIME_TYPE_HEIF", "f", "MIME_TYPE_XML", "g", "SCHEME_FILE", "Lcoil3/decode/h;", "k", "(Lcoil3/decode/h;)Ljava/lang/String;", "emoji", "Lcoil3/intercept/c$a;", "p", "(Lcoil3/intercept/c$a;)Z", "isPlaceholderCached", "Lcoil3/j;", "l", "(Lcoil3/intercept/c$a;)Lcoil3/j;", "eventListener", "Lcoil3/size/k;", "m", "(Lcoil3/intercept/c$a;)Lcoil3/size/k;", "sizeResolver", "coil-core_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nutils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 utils.kt\ncoil3/util/UtilsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,102:1\n1#2:103\n*E\n"})
public final class j0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final String f69632b = "image/jpeg";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    public static final String f69633c = "image/webp";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    public static final String f69634d = "image/heic";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    public static final String f69635e = "image/heif";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    public static final String f69636f = "text/xml";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    public static final String f69637g = "file";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final Function1<coil3.request.f, coil3.n> f69631a = a.f69638a;

    /* JADX INFO: compiled from: utils.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f69638a = new a();

        a() {
        }

        public final Void d(coil3.request.f fVar) {
            return null;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return null;
        }
    }

    /* JADX INFO: compiled from: utils.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f69639a;

        static {
            int[] iArr = new int[coil3.decode.h.values().length];
            try {
                iArr[coil3.decode.h.MEMORY_CACHE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[coil3.decode.h.MEMORY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[coil3.decode.h.DISK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[coil3.decode.h.NETWORK.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f69639a = iArr;
        }
    }

    public static List a(Pair pair) {
        return CollectionsKt.l(pair);
    }

    public static List b(k.a aVar) {
        return CollectionsKt.l(aVar);
    }

    @qd.l
    public static final coil3.request.e c(@qd.l coil3.request.f fVar, @qd.l Throwable th) {
        coil3.n nVarA;
        if (!(th instanceof NullRequestDataException) || (nVarA = fVar.b()) == null) {
            nVarA = fVar.a();
        }
        return new coil3.request.e(nVarA, fVar, th);
    }

    @qd.l
    public static final h.a d(@qd.l h.a aVar, @qd.m final k.a aVar2) {
        if (aVar2 != null) {
            aVar.v().add(0, new Function0() { // from class: coil3.util.i0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return j0.b(aVar2);
                }
            });
        }
        return aVar;
    }

    @qd.l
    public static final h.a e(@qd.l h.a aVar, @qd.m final Pair<? extends j.a<?>, ? extends KClass<?>> pair) {
        if (pair != null) {
            aVar.w().add(0, new Function0() { // from class: coil3.util.h0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return j0.a(pair);
                }
            });
        }
        return aVar;
    }

    private static final List f(Pair pair) {
        return CollectionsKt.l(pair);
    }

    private static final List g(k.a aVar) {
        return CollectionsKt.l(aVar);
    }

    public static final void h(@qd.l Closeable closeable) {
        try {
            closeable.close();
        } catch (RuntimeException e10) {
            throw e10;
        } catch (Exception unused) {
        }
    }

    public static final void i(@qd.l AutoCloseable autoCloseable) {
        try {
            c1.a(autoCloseable);
        } catch (RuntimeException e10) {
            throw e10;
        } catch (Exception unused) {
        }
    }

    @qd.l
    public static final Function1<coil3.request.f, coil3.n> j() {
        return f69631a;
    }

    @qd.l
    public static final String k(@qd.l coil3.decode.h hVar) {
        int i10 = b.f69639a[hVar.ordinal()];
        if (i10 == 1 || i10 == 2) {
            return "🧠";
        }
        if (i10 == 3) {
            return "💾";
        }
        if (i10 == 4) {
            return "☁️";
        }
        throw new NoWhenBranchMatchedException();
    }

    @qd.l
    public static final coil3.j l(@qd.l c.a aVar) {
        return aVar instanceof coil3.intercept.d ? ((coil3.intercept.d) aVar).g() : coil3.j.f69230b;
    }

    @qd.l
    public static final coil3.size.k m(@qd.l c.a aVar) {
        return aVar instanceof coil3.intercept.d ? ((coil3.intercept.d) aVar).k() : aVar.getRequest().A();
    }

    public static final boolean n(@qd.l coil3.l0 l0Var) {
        return ((l0Var.e() != null && !Intrinsics.g(l0Var.e(), "file")) || l0Var.c() == null || k0.j(l0Var)) ? false : true;
    }

    public static final boolean o(int i10) {
        return i10 == Integer.MIN_VALUE || i10 == Integer.MAX_VALUE;
    }

    public static final boolean p(@qd.l c.a aVar) {
        return (aVar instanceof coil3.intercept.d) && ((coil3.intercept.d) aVar).l();
    }
}