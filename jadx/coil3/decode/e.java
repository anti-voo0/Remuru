package coil3.decode;

import android.graphics.Canvas;
import coil3.decode.k;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: BlackholeDecoder.kt */
/* JADX INFO: loaded from: classes3.dex */
@j4.b
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\bB\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007H\u0096@¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\n¨\u0006\u000b"}, d2 = {"Lcoil3/decode/e;", "Lcoil3/decode/k;", "Lkotlin/Function0;", "Lcoil3/n;", "imageFactory", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "Lcoil3/decode/i;", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/jvm/functions/Function0;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class e implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Function0<coil3.n> f68909a;

    /* JADX INFO: compiled from: BlackholeDecoder.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0017\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcoil3/decode/e$a;", "Lcoil3/decode/k$a;", "Lkotlin/Function0;", "Lcoil3/n;", "imageFactory", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "Lcoil3/fetch/o;", "result", "Lcoil3/request/p;", "options", "Lcoil3/t;", "imageLoader", "Lcoil3/decode/e;", "d", "(Lcoil3/fetch/o;Lcoil3/request/p;Lcoil3/t;)Lcoil3/decode/e;", "a", "Lkotlin/jvm/functions/Function0;", "b", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements k.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        public static final b f68910b = new b();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        @JvmField
        public static final coil3.n f68911c = new C0689a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final Function0<coil3.n> f68912a;

        /* JADX INFO: renamed from: coil3.decode.e$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: BlackholeDecoder.kt */
        @Metadata(d1 = {"\u00003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001b\u0010\u0006\u001a\u00020\u00052\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u000b\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000f\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u000eR\u0014\u0010\u0015\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"coil3/decode/e$a$a", "Lcoil3/n;", "Landroid/graphics/Canvas;", "Lcoil3/Canvas;", "canvas", "", "draw", "(Landroid/graphics/Canvas;)V", "", "m", "()J", "size", "", "getWidth", "()I", "width", "getHeight", "height", "", "a", "()Z", "shareable", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class C0689a implements coil3.n {
            C0689a() {
            }

            @Override // coil3.n
            public boolean a() {
                return true;
            }

            @Override // coil3.n
            public void draw(Canvas canvas) {
            }

            @Override // coil3.n
            public int getHeight() {
                return -1;
            }

            @Override // coil3.n
            public int getWidth() {
                return -1;
            }

            @Override // coil3.n
            public long m() {
                return 0L;
            }
        }

        /* JADX INFO: compiled from: BlackholeDecoder.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcoil3/decode/e$a$b;", "", "<init>", "()V", "Lcoil3/n;", "EMPTY_IMAGE", "Lcoil3/n;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class b {
            private b() {
            }

            public b(DefaultConstructorMarker defaultConstructorMarker) {
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public static coil3.n b() {
            return f68911c;
        }

        private static final coil3.n c() {
            return f68911c;
        }

        @Override // coil3.decode.k.a
        @qd.l
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public e a(@qd.l coil3.fetch.o oVar, @qd.l coil3.request.p pVar, @qd.l coil3.t tVar) {
            return new e(this.f68912a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(@qd.l Function0<? extends coil3.n> function0) {
            this.f68912a = function0;
        }

        public /* synthetic */ a(Function0 function0, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? new d() : function0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public e(@qd.l Function0<? extends coil3.n> function0) {
        this.f68909a = function0;
    }

    @Override // coil3.decode.k
    @qd.m
    public Object a(@qd.l Continuation<? super i> continuation) {
        return new i(this.f68909a.invoke(), false);
    }
}