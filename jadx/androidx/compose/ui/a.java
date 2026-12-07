package androidx.compose.ui;

import androidx.compose.runtime.a9;
import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.e;
import androidx.compose.ui.h;
import kotlin.Metadata;

/* JADX INFO: compiled from: Alignment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\t\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\n\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\bR \u0010\u000e\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000b\u0010\u0006\u0012\u0004\b\r\u0010\u0003\u001a\u0004\b\f\u0010\bR \u0010\u0012\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000f\u0010\u0006\u0012\u0004\b\u0011\u0010\u0003\u001a\u0004\b\u0010\u0010\bR \u0010\u0015\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0010\u0010\u0006\u0012\u0004\b\u0014\u0010\u0003\u001a\u0004\b\u0013\u0010\bR \u0010\u0017\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0011\u0010\u0006\u0012\u0004\b\u0005\u0010\u0003\u001a\u0004\b\u0016\u0010\bR \u0010\u0018\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0013\u0010\u0006\u0012\u0004\b\u000f\u0010\u0003\u001a\u0004\b\u000b\u0010\bR \u0010\u001e\u001a\u00020\u00198\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0014\u0010\u001a\u0012\u0004\b\u001d\u0010\u0003\u001a\u0004\b\u001b\u0010\u001cR \u0010!\u001a\u00020\u00198\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001b\u0010\u001a\u0012\u0004\b \u0010\u0003\u001a\u0004\b\u001f\u0010\u001c¨\u0006\""}, d2 = {"Landroidx/compose/ui/a;", "", "<init>", "()V", "Landroidx/compose/ui/e;", "b", "Landroidx/compose/ui/e;", "m", "()Landroidx/compose/ui/e;", "n", "TopLeft", "c", "o", "p", "TopRight", "d", "e", "f", "CenterLeft", "g", "h", "CenterRight", "a", "BottomLeft", "BottomRight", "Landroidx/compose/ui/e$b;", "Landroidx/compose/ui/e$b;", "i", "()Landroidx/compose/ui/e$b;", "j", "Left", "k", "l", "Right", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 1)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final a f31659a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final e f31660b = new h(-1.0f, -1.0f);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final e f31661c = new h(1.0f, -1.0f);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final e f31662d = new h(-1.0f, 0.0f);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private static final e f31663e = new h(1.0f, 0.0f);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private static final e f31664f = new h(-1.0f, 1.0f);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private static final e f31665g = new h(1.0f, 1.0f);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private static final e.b f31666h = new h.a(-1.0f);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private static final e.b f31667i = new h.a(1.0f);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f31668j = 0;

    private a() {
    }

    @a9
    public static /* synthetic */ void b() {
    }

    @a9
    public static /* synthetic */ void d() {
    }

    @a9
    public static /* synthetic */ void f() {
    }

    @a9
    public static /* synthetic */ void h() {
    }

    @a9
    public static /* synthetic */ void j() {
    }

    @a9
    public static /* synthetic */ void l() {
    }

    @a9
    public static /* synthetic */ void n() {
    }

    @a9
    public static /* synthetic */ void p() {
    }

    @qd.l
    public final e a() {
        return f31664f;
    }

    @qd.l
    public final e c() {
        return f31665g;
    }

    @qd.l
    public final e e() {
        return f31662d;
    }

    @qd.l
    public final e g() {
        return f31663e;
    }

    @qd.l
    public final e.b i() {
        return f31666h;
    }

    @qd.l
    public final e.b k() {
        return f31667i;
    }

    @qd.l
    public final e m() {
        return f31660b;
    }

    @qd.l
    public final e o() {
        return f31661c;
    }
}