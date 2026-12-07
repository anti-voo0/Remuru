package androidx.camera.core.internal;

import androidx.annotation.b0;
import androidx.camera.core.j2;
import androidx.camera.core.u1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScreenFlashWrapper.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000 \u00062\u00020\u0001:\u0001\rB\u0013\b\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0007J\u001f\u0010\r\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u0007J\u000f\u0010\u0010\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u0005¢\u0006\u0004\b\u0012\u0010\u0007R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u001b\u001a\u00020\u00188\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u001c¨\u0006\u001e"}, d2 = {"Landroidx/camera/core/internal/j;", "Landroidx/camera/core/u1$o;", "screenFlash", "<init>", "(Landroidx/camera/core/u1$o;)V", "", "e", "()V", "d", "", "expirationTimeMillis", "Landroidx/camera/core/u1$p;", "screenFlashListener", "a", "(JLandroidx/camera/core/u1$p;)V", "clear", "h", "()Landroidx/camera/core/u1$o;", "f", "Landroidx/camera/core/u1$o;", "Ljava/lang/Object;", "b", "Ljava/lang/Object;", "lock", "", "c", "Z", "isClearScreenFlashPending", "Landroidx/camera/core/u1$p;", "pendingListener", "camera-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class j implements u1.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.m
    private final u1.o f5047a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Object f5048b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @b0("lock")
    private boolean f5049c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    @b0("lock")
    private u1.p f5050d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private static final String f5046f = "ScreenFlashWrapper";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    public static final a f5045e = new a();

    /* JADX INFO: compiled from: ScreenFlashWrapper.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Landroidx/camera/core/internal/j$a;", "", "<init>", "()V", "Landroidx/camera/core/u1$o;", "screenFlash", "Landroidx/camera/core/internal/j;", "a", "(Landroidx/camera/core/u1$o;)Landroidx/camera/core/internal/j;", "", "TAG", "Ljava/lang/String;", "camera-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @JvmStatic
        @qd.l
        public final j a(@qd.m u1.o oVar) {
            return new j(oVar, null);
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public /* synthetic */ j(u1.o oVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(oVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(j this$0) {
        Intrinsics.p(this$0, "this$0");
        synchronized (this$0.f5048b) {
            try {
                if (this$0.f5050d == null) {
                    j2.q("ScreenFlashWrapper", "apply: pendingListener is null!");
                }
                this$0.e();
                Unit unit = Unit.f107790a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void d() {
        Unit unit;
        synchronized (this.f5048b) {
            try {
                if (this.f5049c) {
                    u1.o oVar = this.f5047a;
                    if (oVar != null) {
                        oVar.clear();
                        unit = Unit.f107790a;
                    } else {
                        unit = null;
                    }
                    if (unit == null) {
                        j2.c("ScreenFlashWrapper", "completePendingScreenFlashClear: screenFlash is null!");
                    }
                } else {
                    j2.q("ScreenFlashWrapper", "completePendingScreenFlashClear: none pending!");
                }
                this.f5049c = false;
                Unit unit2 = Unit.f107790a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void e() {
        synchronized (this.f5048b) {
            try {
                u1.p pVar = this.f5050d;
                if (pVar != null) {
                    pVar.a();
                }
                this.f5050d = null;
                Unit unit = Unit.f107790a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @JvmStatic
    @qd.l
    public static final j g(@qd.m u1.o oVar) {
        return f5045e.a(oVar);
    }

    @Override // androidx.camera.core.u1.o
    public void a(long j10, @qd.l u1.p screenFlashListener) {
        Unit unit;
        Intrinsics.p(screenFlashListener, "screenFlashListener");
        synchronized (this.f5048b) {
            this.f5049c = true;
            this.f5050d = screenFlashListener;
            unit = Unit.f107790a;
        }
        u1.o oVar = this.f5047a;
        if (oVar != null) {
            oVar.a(j10, new u1.p() { // from class: androidx.camera.core.internal.i
                @Override // androidx.camera.core.u1.p
                public final void a() {
                    j.c(this.f5044a);
                }
            });
        } else {
            unit = null;
        }
        if (unit == null) {
            j2.c("ScreenFlashWrapper", "apply: screenFlash is null!");
            e();
        }
    }

    @Override // androidx.camera.core.u1.o
    public void clear() {
        d();
    }

    public final void f() {
        e();
        d();
    }

    @qd.m
    public final u1.o h() {
        return this.f5047a;
    }

    private j(u1.o oVar) {
        this.f5047a = oVar;
        this.f5048b = new Object();
    }
}