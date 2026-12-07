package coil3;

import android.graphics.Bitmap;
import coil3.request.f;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: EventListener.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u0000 72\u00020\u0001:\u0002\u0007:B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u0014J\u001f\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0017\u0010\u0014J!\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J1\u0010#\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b#\u0010$J'\u0010'\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010&\u001a\u00020%2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b'\u0010(J1\u0010*\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010&\u001a\u00020%2\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010\"\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\b*\u0010+J\u001f\u0010-\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020,H\u0016¢\u0006\u0004\b-\u0010.J\u001f\u0010/\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020,H\u0016¢\u0006\u0004\b/\u0010.J\u001f\u00102\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u00101\u001a\u000200H\u0016¢\u0006\u0004\b2\u00103J\u001f\u00104\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u00101\u001a\u000200H\u0016¢\u0006\u0004\b4\u00103J\u0017\u00105\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b5\u0010\bJ\u001f\u00107\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\"\u001a\u000206H\u0016¢\u0006\u0004\b7\u00108J\u001f\u0010:\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\"\u001a\u000209H\u0016¢\u0006\u0004\b:\u0010;¨\u0006<"}, d2 = {"Lcoil3/j;", "Lcoil3/request/f$d;", "<init>", "()V", "Lcoil3/request/f;", "request", "", "c", "(Lcoil3/request/f;)V", "Lcoil3/size/k;", "sizeResolver", "n", "(Lcoil3/request/f;Lcoil3/size/k;)V", "Lcoil3/size/i;", "size", "m", "(Lcoil3/request/f;Lcoil3/size/i;)V", "", "input", "l", "(Lcoil3/request/f;Ljava/lang/Object;)V", "output", "k", "j", "", "i", "(Lcoil3/request/f;Ljava/lang/String;)V", "Lcoil3/fetch/j;", "fetcher", "Lcoil3/request/p;", "options", "h", "(Lcoil3/request/f;Lcoil3/fetch/j;Lcoil3/request/p;)V", "Lcoil3/fetch/i;", "result", "g", "(Lcoil3/request/f;Lcoil3/fetch/j;Lcoil3/request/p;Lcoil3/fetch/i;)V", "Lcoil3/decode/k;", "decoder", "f", "(Lcoil3/request/f;Lcoil3/decode/k;Lcoil3/request/p;)V", "Lcoil3/decode/i;", "e", "(Lcoil3/request/f;Lcoil3/decode/k;Lcoil3/request/p;Lcoil3/decode/i;)V", "Landroid/graphics/Bitmap;", "p", "(Lcoil3/request/f;Landroid/graphics/Bitmap;)V", "o", "Lcoil3/transition/d;", "transition", "r", "(Lcoil3/request/f;Lcoil3/transition/d;)V", "q", "d", "Lcoil3/request/e;", "a", "(Lcoil3/request/f;Lcoil3/request/e;)V", "Lcoil3/request/t;", "b", "(Lcoil3/request/f;Lcoil3/request/t;)V", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class j implements f.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final b f69229a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final j f69230b = new a();

    /* JADX INFO: compiled from: EventListener.kt */
    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"coil3/j$a", "Lcoil3/j;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a extends j {
        a() {
        }
    }

    /* JADX INFO: compiled from: EventListener.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcoil3/j$b;", "", "<init>", "()V", "Lcoil3/j;", "NONE", "Lcoil3/j;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b {
        private b() {
        }

        public b(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: EventListener.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bæ\u0080\u0001\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Lcoil3/j$c;", "", "Lcoil3/request/f;", "request", "Lcoil3/j;", "c", "(Lcoil3/request/f;)Lcoil3/j;", "a", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        public static final a f69231a = a.f69233a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        @JvmField
        public static final c f69232b = new k();

        /* JADX INFO: compiled from: EventListener.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0001¨\u0006\u0007"}, d2 = {"Lcoil3/j$c$a;", "", "<init>", "()V", "Lcoil3/j$c;", "NONE", "Lcoil3/j$c;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            static final /* synthetic */ a f69233a = new a();

            private a() {
            }
        }

        private static j a(coil3.request.f fVar) {
            return j.f69230b;
        }

        static j b(coil3.request.f fVar) {
            return j.f69230b;
        }

        @qd.l
        j c(@qd.l coil3.request.f fVar);
    }

    @Override // coil3.request.f.d
    public void a(@qd.l coil3.request.f fVar, @qd.l coil3.request.e eVar) {
    }

    @Override // coil3.request.f.d
    public void b(@qd.l coil3.request.f fVar, @qd.l coil3.request.t tVar) {
    }

    @Override // coil3.request.f.d
    public void c(@qd.l coil3.request.f fVar) {
    }

    @Override // coil3.request.f.d
    public void d(@qd.l coil3.request.f fVar) {
    }

    public void e(@qd.l coil3.request.f fVar, @qd.l coil3.decode.k kVar, @qd.l coil3.request.p pVar, @qd.m coil3.decode.i iVar) {
    }

    public void f(@qd.l coil3.request.f fVar, @qd.l coil3.decode.k kVar, @qd.l coil3.request.p pVar) {
    }

    public void g(@qd.l coil3.request.f fVar, @qd.l coil3.fetch.j jVar, @qd.l coil3.request.p pVar, @qd.m coil3.fetch.i iVar) {
    }

    public void h(@qd.l coil3.request.f fVar, @qd.l coil3.fetch.j jVar, @qd.l coil3.request.p pVar) {
    }

    public void i(@qd.l coil3.request.f fVar, @qd.m String str) {
    }

    public void j(@qd.l coil3.request.f fVar, @qd.l Object obj) {
    }

    public void k(@qd.l coil3.request.f fVar, @qd.l Object obj) {
    }

    public void l(@qd.l coil3.request.f fVar, @qd.l Object obj) {
    }

    public void m(@qd.l coil3.request.f fVar, @qd.l coil3.size.i iVar) {
    }

    public void n(@qd.l coil3.request.f fVar, @qd.l coil3.size.k kVar) {
    }

    public void o(@qd.l coil3.request.f fVar, @qd.l Bitmap bitmap) {
    }

    public void p(@qd.l coil3.request.f fVar, @qd.l Bitmap bitmap) {
    }

    public void q(@qd.l coil3.request.f fVar, @qd.l coil3.transition.d dVar) {
    }

    public void r(@qd.l coil3.request.f fVar, @qd.l coil3.transition.d dVar) {
    }
}