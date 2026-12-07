package coil3.fetch;

import coil3.decode.v;
import coil3.fetch.j;
import coil3.l0;
import coil3.request.p;
import coil3.t;
import coil3.util.z;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import okio.m0;
import okio.s0;

/* JADX INFO: compiled from: JarFileFetcher.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001:\u0001\tB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcoil3/fetch/m;", "Lcoil3/fetch/j;", "Lcoil3/l0;", "uri", "Lcoil3/request/p;", "options", "<init>", "(Lcoil3/l0;Lcoil3/request/p;)V", "Lcoil3/fetch/i;", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcoil3/l0;", "b", "Lcoil3/request/p;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nJarFileFetcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JarFileFetcher.kt\ncoil3/fetch/JarFileFetcher\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,48:1\n1#2:49\n*E\n"})
public final class m implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final l0 f69038a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final p f69039b;

    /* JADX INFO: compiled from: JarFileFetcher.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcoil3/fetch/m$a;", "Lcoil3/fetch/j$a;", "Lcoil3/l0;", "<init>", "()V", "data", "", "c", "(Lcoil3/l0;)Z", "Lcoil3/request/p;", "options", "Lcoil3/t;", "imageLoader", "Lcoil3/fetch/j;", "b", "(Lcoil3/l0;Lcoil3/request/p;Lcoil3/t;)Lcoil3/fetch/j;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements j.a<l0> {
        private final boolean c(l0 l0Var) {
            return Intrinsics.g(l0Var.e(), "jar:file");
        }

        @Override // coil3.fetch.j.a
        @qd.m
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public j a(@qd.l l0 l0Var, @qd.l p pVar, @qd.l t tVar) {
            if (c(l0Var)) {
                return new m(l0Var, pVar);
            }
            return null;
        }
    }

    public m(@qd.l l0 l0Var, @qd.l p pVar) {
        this.f69038a = l0Var;
        this.f69039b = pVar;
    }

    @Override // coil3.fetch.j
    @qd.m
    public Object a(@qd.l Continuation<? super i> continuation) {
        String strC = this.f69038a.c();
        if (strC == null) {
            strC = "";
        }
        String str = strC;
        int iI3 = StringsKt.I3(str, '!', 0, false, 6, null);
        if (iI3 == -1) {
            throw new IllegalStateException(("Invalid jar:file URI: " + this.f69038a).toString());
        }
        s0.a aVar = s0.f115928b;
        String strSubstring = str.substring(0, iI3);
        Intrinsics.o(strSubstring, "substring(...)");
        s0 s0VarH = s0.a.h(aVar, strSubstring, false, 1, null);
        String strSubstring2 = str.substring(iI3 + 1, str.length());
        Intrinsics.o(strSubstring2, "substring(...)");
        s0 s0VarH2 = s0.a.h(aVar, strSubstring2, false, 1, null);
        return new o(v.d(s0VarH2, m0.m(this.f69039b.g(), s0VarH), null, null, null, 28, null), z.f69671a.a(coil3.util.n.e(s0VarH2)), coil3.decode.h.DISK);
    }
}