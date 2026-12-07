package coil3.network.internal;

import androidx.activity.c1;
import androidx.camera.camera2.internal.q2;
import coil3.disk.a;
import coil3.network.n;
import coil3.network.q;
import coil3.network.r;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: utils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0004\u001a\u001b\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0013\u0010\u0007\u001a\u00020\u0006*\u00020\u0005H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0014\u0010\u000b\u001a\u00020\n*\u00020\tH\u0080@¢\u0006\u0004\b\u000b\u0010\f\u001a\u001c\u0010\u000f\u001a\u00020\r*\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0080\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0013\u0010\u0012\u001a\u00020\t*\u00020\u0011H\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0017\u0010\u0016\u001a\u00020\u0006*\u00060\u0014j\u0002`\u0015H\u0000¢\u0006\u0004\b\u0016\u0010\u0017\"\u0014\u0010\u0019\u001a\u00020\u00018\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0018\"\u0014\u0010\u001a\u001a\u00020\u00018\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0018\"\u0014\u0010\u001b\u001a\u00020\u00018\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0018\"\u0014\u0010\u001c\u001a\u00020\u00018\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0018\"\u0014\u0010\u001f\u001a\u00020\u001d8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u000b\u0010\u001e\"\u0014\u0010 \u001a\u00020\u001d8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0012\u0010\u001e¨\u0006!"}, d2 = {"Lcoil3/network/n$a;", "", "line", "b", "(Lcoil3/network/n$a;Ljava/lang/String;)Lcoil3/network/n$a;", "Lcoil3/disk/a$b;", "", "a", "(Lcoil3/disk/a$b;)V", "Lcoil3/network/r;", "Lokio/l;", "e", "(Lcoil3/network/r;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcoil3/network/n;", "other", "d", "(Lcoil3/network/n;Lcoil3/network/n;)Lcoil3/network/n;", "Lcoil3/network/q;", "f", "(Lcoil3/network/q;)Lcoil3/network/r;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "c", "(Ljava/lang/AutoCloseable;)V", "Ljava/lang/String;", "CACHE_CONTROL", "CONTENT_TYPE", "HTTP_METHOD_GET", "MIME_TYPE_TEXT_PLAIN", "", "I", "HTTP_RESPONSE_OK", "HTTP_RESPONSE_NOT_MODIFIED", "coil-network-core_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nutils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 utils.kt\ncoil3/network/internal/UtilsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,92:1\n1#2:93\n*E\n"})
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    public static final String f69306a = "Cache-Control";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    public static final String f69307b = "Content-Type";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    public static final String f69308c = "GET";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @l
    public static final String f69309d = "text/plain";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f69310e = 200;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f69311f = 304;

    /* JADX INFO: compiled from: utils.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "coil3.network.internal.UtilsKt", f = "utils.kt", i = {0}, l = {31}, m = "readBuffer", n = {"buffer"}, s = {"L$1"})
    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f69312a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f69313b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f69314c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f69315d;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @m
        public final Object invokeSuspend(@l Object obj) {
            this.f69314c = obj;
            this.f69315d |= Integer.MIN_VALUE;
            return e.e(null, this);
        }
    }

    public static final void a(@l a.b bVar) {
        try {
            bVar.abort();
        } catch (Exception unused) {
        }
    }

    @l
    public static final n.a b(@l n.a aVar, @l String str) {
        int iI3 = StringsKt.I3(str, ':', 0, false, 6, null);
        if (iI3 == -1) {
            throw new IllegalArgumentException(q2.a("Unexpected header: ", str).toString());
        }
        String strSubstring = str.substring(0, iI3);
        Intrinsics.o(strSubstring, "substring(...)");
        String string = StringsKt.b6(strSubstring).toString();
        String strSubstring2 = str.substring(iI3 + 1);
        Intrinsics.o(strSubstring2, "substring(...)");
        aVar.a(string, strSubstring2);
        return aVar;
    }

    public static final void c(@l AutoCloseable autoCloseable) {
        try {
            c1.a(autoCloseable);
        } catch (RuntimeException e10) {
            throw e10;
        } catch (Exception unused) {
        }
    }

    @l
    public static final n d(@l n nVar, @l n nVar2) {
        nVar.getClass();
        n.a aVar = new n.a(nVar);
        for (Map.Entry<String, List<String>> entry : nVar2.b().entrySet()) {
            aVar.d(entry.getKey(), entry.getValue());
        }
        return aVar.b();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object e(@l r rVar, @l Continuation<? super okio.l> continuation) {
        a aVar;
        AutoCloseable autoCloseable;
        Throwable th;
        AutoCloseable autoCloseable2;
        okio.m mVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f69315d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f69315d = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        }
        Object obj = aVar.f69314c;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = aVar.f69315d;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mVar = (okio.l) aVar.f69313b;
            autoCloseable = (AutoCloseable) aVar.f69312a;
            try {
                ResultKt.n(obj);
                autoCloseable2 = autoCloseable;
                AutoCloseableKt.c(autoCloseable2, null);
                return mVar;
            } catch (Throwable th2) {
                th = th2;
                try {
                    throw th;
                } catch (Throwable th3) {
                    AutoCloseableKt.c(autoCloseable, th);
                    throw th3;
                }
            }
        }
        ResultKt.n(obj);
        try {
            okio.m lVar = new okio.l();
            aVar.f69312a = rVar;
            aVar.f69313b = lVar;
            aVar.f69315d = 1;
            if (rVar.E(lVar, aVar) == obj2) {
                return obj2;
            }
            autoCloseable2 = rVar;
            mVar = lVar;
            AutoCloseableKt.c(autoCloseable2, null);
            return mVar;
        } catch (Throwable th4) {
            autoCloseable = rVar;
            th = th4;
            throw th;
        }
    }

    @l
    public static final r f(@l q qVar) {
        r rVarC = qVar.c();
        if (rVarC != null) {
            return rVarC;
        }
        throw new IllegalStateException("body == null");
    }
}