package s0;

import androidx.camera.core.impl.r3;
import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.input.pointer.e0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import qd.l;

/* JADX INFO: compiled from: IndirectPointerEvent.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0007\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\u0004\u0012\u0006\u0010\r\u001a\u00020\u0006\u0012\u0006\u0010\u000e\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u001a\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001eR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!R\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010\u0017\u001a\u0004\b#\u0010\u0019R\u0017\u0010\r\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b$\u0010\u0017\u001a\u0004\b\"\u0010\u0019R\u0017\u0010\u000e\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b#\u0010\u001d\u001a\u0004\b$\u0010\u001eR$\u0010'\u001a\u00020\b2\u0006\u0010%\u001a\u00020\b8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001a\u0010\u001d\u001a\u0004\b&\u0010\u001e¨\u0006("}, d2 = {"Ls0/f;", "", "Landroidx/compose/ui/input/pointer/e0;", "id", "", "uptimeMillis", "Lo0/g;", "position", "", "pressed", "", "pressure", "previousUptimeMillis", "previousPosition", "previousPressed", "<init>", "(JJJZFJJZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "a", "()V", "", "toString", "()Ljava/lang/String;", "J", "b", "()J", "i", "c", "d", "Z", "()Z", "e", "F", "()F", "f", "h", "g", "value", "j", "isConsumed", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
public final class f {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f118522j = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f118523a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f118524b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f118525c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f118526d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f118527e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f118528f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f118529g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f118530h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f118531i;

    public /* synthetic */ f(long j10, long j11, long j12, boolean z10, float f10, long j13, long j14, boolean z11, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, j12, z10, f10, j13, j14, z11);
    }

    public final void a() {
        this.f118531i = true;
    }

    public final long b() {
        return this.f118523a;
    }

    public final long c() {
        return this.f118525c;
    }

    public final boolean d() {
        return this.f118526d;
    }

    public final float e() {
        return this.f118527e;
    }

    public final long f() {
        return this.f118529g;
    }

    public final boolean g() {
        return this.f118530h;
    }

    public final long h() {
        return this.f118528f;
    }

    public final long i() {
        return this.f118524b;
    }

    public final boolean j() {
        return this.f118531i;
    }

    @l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("IndirectPointerInputChange(id=");
        sb2.append((Object) e0.g(this.f118523a));
        sb2.append(", uptimeMillis=");
        sb2.append(this.f118524b);
        sb2.append(", position=");
        sb2.append((Object) o0.g.z(this.f118525c));
        sb2.append(", pressed=");
        sb2.append(this.f118526d);
        sb2.append(", pressure=");
        sb2.append(this.f118527e);
        sb2.append(", previousUptimeMillis=");
        sb2.append(this.f118528f);
        sb2.append(", previousPosition=");
        sb2.append((Object) o0.g.z(this.f118529g));
        sb2.append(", previousPressed=");
        sb2.append(this.f118530h);
        sb2.append(", isConsumed=");
        return r3.a(sb2, this.f118531i, ')');
    }

    private f(long j10, long j11, long j12, boolean z10, float f10, long j13, long j14, boolean z11) {
        this.f118523a = j10;
        this.f118524b = j11;
        this.f118525c = j12;
        this.f118526d = z10;
        this.f118527e = f10;
        this.f118528f = j13;
        this.f118529g = j14;
        this.f118530h = z11;
    }
}