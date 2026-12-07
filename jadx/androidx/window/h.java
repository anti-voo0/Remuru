package androidx.window;

import androidx.annotation.c1;
import androidx.annotation.g0;
import androidx.camera.camera2.internal.o3;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import qd.l;

/* JADX INFO: compiled from: WindowSdkExtensions.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b&\u0018\u0000 \u00122\u00020\u0001:\u0001\rB\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0011\u001a\u00020\u00048WX\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, d2 = {"Landroidx/window/h;", "", "<init>", "()V", "", "version", "", "e", "(I)V", "Lkotlin/ranges/IntRange;", "range", "f", "(Lkotlin/ranges/IntRange;)V", "a", "I", "c", "()I", "extensionVersion", "b", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    public static final a f64717b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    private static i f64718c = androidx.window.a.f64131a;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f64719a = androidx.window.core.h.f64296a.a();

    /* JADX INFO: compiled from: WindowSdkExtensions.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0007¢\u0006\u0004\b\f\u0010\u0003R\u0016\u0010\r\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/window/h$a;", "", "<init>", "()V", "Landroidx/window/h;", "a", "()Landroidx/window/h;", "Landroidx/window/i;", "overridingDecorator", "", "b", "(Landroidx/window/i;)V", "c", "decorator", "Landroidx/window/i;", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: androidx.window.h$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: WindowSdkExtensions.kt */
        @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"androidx/window/h$a$a", "Landroidx/window/h;", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class C0634a extends h {
            C0634a() {
            }
        }

        private a() {
        }

        @JvmStatic
        @l
        public final h a() {
            return h.f64718c.a(new C0634a());
        }

        @c1({c1.a.LIBRARY_GROUP})
        public final void b(@l i overridingDecorator) {
            Intrinsics.p(overridingDecorator, "overridingDecorator");
            h.f64718c = overridingDecorator;
        }

        @c1({c1.a.LIBRARY_GROUP})
        public final void c() {
            h.f64718c = androidx.window.a.f64131a;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    @c1({c1.a.LIBRARY_GROUP})
    public h() {
    }

    @JvmStatic
    @l
    public static final h d() {
        return f64717b.a();
    }

    @g0(from = 0)
    public int c() {
        return this.f64719a;
    }

    public final void e(@g0(from = 1) int i10) {
        if (c() >= i10) {
            return;
        }
        StringBuilder sbA = o3.a("This API requires extension version ", i10, ", but the device is on ");
        sbA.append(c());
        throw new UnsupportedOperationException(sbA.toString());
    }

    public final void f(@l IntRange range) {
        Intrinsics.p(range, "range");
        int iJ = range.j();
        int iL = range.l();
        int iC = c();
        if (iJ > iC || iC > iL) {
            throw new UnsupportedOperationException("This API requires extension version " + range + ", but the device is on " + c());
        }
    }
}