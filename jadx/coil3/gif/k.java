package coil3.gif;

import android.graphics.Bitmap;
import android.graphics.Movie;
import androidx.activity.c1;
import coil3.decode.k;
import coil3.decode.u;
import coil3.request.p;
import coil3.t;
import coil3.x;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.j2;

/* JADX INFO: compiled from: GifDecoder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0001\u000bB!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nH\u0096@¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcoil3/gif/k;", "Lcoil3/decode/k;", "Lcoil3/decode/u;", "source", "Lcoil3/request/p;", "options", "", "enforceMinimumFrameDelay", "<init>", "(Lcoil3/decode/u;Lcoil3/request/p;Z)V", "Lcoil3/decode/i;", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcoil3/decode/u;", "b", "Lcoil3/request/p;", "c", "Z", "coil-gif_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGifDecoder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GifDecoder.kt\ncoil3/gif/GifDecoder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,84:1\n1#2:85\n*E\n"})
public final class k implements coil3.decode.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final u f69094a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final p f69095b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f69096c;

    /* JADX INFO: compiled from: GifDecoder.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcoil3/gif/k$a;", "Lcoil3/decode/k$a;", "", "enforceMinimumFrameDelay", "<init>", "(Z)V", "Lcoil3/fetch/o;", "result", "Lcoil3/request/p;", "options", "Lcoil3/t;", "imageLoader", "Lcoil3/decode/k;", "a", "(Lcoil3/fetch/o;Lcoil3/request/p;Lcoil3/t;)Lcoil3/decode/k;", "Z", "b", "()Z", "coil-gif_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements k.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f69097a;

        public a() {
            this(false, 1, null);
        }

        @Override // coil3.decode.k.a
        @qd.m
        public coil3.decode.k a(@qd.l coil3.fetch.o oVar, @qd.l p pVar, @qd.l t tVar) {
            if (i.c(coil3.decode.j.f68918a, oVar.c().source())) {
                return new k(oVar.c(), pVar, this.f69097a);
            }
            return null;
        }

        public final boolean b() {
            return this.f69097a;
        }

        public a(boolean z10) {
            this.f69097a = z10;
        }

        public /* synthetic */ a(boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? true : z10);
        }
    }

    public k(@qd.l u uVar, @qd.l p pVar, boolean z10) {
        this.f69094a = uVar;
        this.f69095b = pVar;
        this.f69096c = z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final coil3.decode.i c(k kVar) throws Exception {
        u uVarA = coil3.gif.internal.b.a(kVar.f69094a, kVar.f69096c);
        try {
            Movie movieDecodeStream = Movie.decodeStream(uVarA.source().r0());
            c1.a(uVarA);
            if (movieDecodeStream == null || movieDecodeStream.width() <= 0 || movieDecodeStream.height() <= 0) {
                throw new IllegalStateException("Failed to decode GIF.");
            }
            m mVar = new m(movieDecodeStream, (movieDecodeStream.isOpaque() && coil3.request.k.D(kVar.f69095b)) ? Bitmap.Config.RGB_565 : coil3.util.b.e(coil3.request.k.F(kVar.f69095b)) ? Bitmap.Config.ARGB_8888 : coil3.request.k.F(kVar.f69095b), kVar.f69095b.k());
            mVar.k(l.l(kVar.f69095b));
            Function0<Unit> function0J = l.j(kVar.f69095b);
            Function0<Unit> function0G = l.g(kVar.f69095b);
            if (function0J != null || function0G != null) {
                mVar.c(coil3.gif.internal.e.c(function0J, function0G));
            }
            mVar.j(l.d(kVar.f69095b));
            return new coil3.decode.i(x.e(mVar), false);
        } finally {
        }
    }

    @Override // coil3.decode.k
    @qd.m
    public Object a(@qd.l Continuation<? super coil3.decode.i> continuation) {
        return j2.c(null, new Function0() { // from class: coil3.gif.j
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return k.c(this.f69093a);
            }
        }, continuation, 1, null);
    }

    public /* synthetic */ k(u uVar, p pVar, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(uVar, pVar, (i10 & 4) != 0 ? true : z10);
    }
}