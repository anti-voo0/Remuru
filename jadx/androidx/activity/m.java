package androidx.activity;

import android.os.Build;
import android.window.BackEvent;
import androidx.annotation.c1;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BackEventCompat.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u000e\u0018\u0000 \u00122\u00020\u0001:\u0002\u001d\u0019B5\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bB\u0011\b\u0017\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\n\u0010\u000eB\u0011\b\u0016\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\n\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u000f¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001e\u0010\u001cR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b\u001d\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010 \u001a\u0004\b\u001f\u0010!R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\"\u001a\u0004\b\u0019\u0010#¨\u0006$"}, d2 = {"Landroidx/activity/m;", "", "", "touchX", "touchY", "progress", "", "swipeEdge", "", "frameTimeMillis", "<init>", "(FFFIJ)V", "Landroid/window/BackEvent;", "backEvent", "(Landroid/window/BackEvent;)V", "Landroidx/navigationevent/b;", "navigationEvent", "(Landroidx/navigationevent/b;)V", "f", "()Landroid/window/BackEvent;", "g", "()Landroidx/navigationevent/b;", "", "toString", "()Ljava/lang/String;", "a", "F", "d", "()F", "b", "e", "c", "I", "()I", "J", "()J", "activity"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class m {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    public static final a f1396f = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f1397g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f1398h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f1399i = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f1400a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f1401b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f1402c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f1403d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f1404e;

    /* JADX INFO: compiled from: BackEventCompat.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"Landroidx/activity/m$a;", "", "<init>", "()V", "", "EDGE_LEFT", "I", "EDGE_RIGHT", "EDGE_NONE", "activity"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: BackEventCompat.kt */
    @Target({ElementType.TYPE_USE})
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\b\u0003\b\u0087\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/activity/m$b;", "", "<init>", "()V", "activity"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @kotlin.annotation.Target(allowedTargets = {AnnotationTarget.TYPE})
    @androidx.annotation.c1({c1.a.LIBRARY})
    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention(AnnotationRetention.SOURCE)
    public @interface b {
    }

    @JvmOverloads
    @androidx.annotation.m1
    public m(float f10, float f11, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f12, int i10) {
        this(f10, f11, f12, i10, 0L, 16, null);
    }

    public final long a() {
        return this.f1404e;
    }

    public final float b() {
        return this.f1402c;
    }

    public final int c() {
        return this.f1403d;
    }

    public final float d() {
        return this.f1400a;
    }

    public final float e() {
        return this.f1401b;
    }

    @qd.l
    @androidx.annotation.x0(34)
    public final BackEvent f() {
        if (Build.VERSION.SDK_INT >= 36) {
            k.a();
            return i.a(this.f1400a, this.f1401b, this.f1402c, this.f1403d, this.f1404e);
        }
        k.a();
        return j.a(this.f1400a, this.f1401b, this.f1402c, this.f1403d);
    }

    @qd.l
    public final androidx.navigationevent.b g() {
        float f10 = this.f1400a;
        float f11 = this.f1401b;
        return new androidx.navigationevent.b(this.f1403d, this.f1402c, f10, f11, this.f1404e);
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("BackEventCompat(touchX=");
        sb2.append(this.f1400a);
        sb2.append(", touchY=");
        sb2.append(this.f1401b);
        sb2.append(", progress=");
        sb2.append(this.f1402c);
        sb2.append(", swipeEdge=");
        sb2.append(this.f1403d);
        sb2.append(", frameTimeMillis=");
        return l.a(sb2, this.f1404e, ')');
    }

    @JvmOverloads
    @androidx.annotation.m1
    public m(float f10, float f11, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f12, int i10, long j10) {
        this.f1400a = f10;
        this.f1401b = f11;
        this.f1402c = f12;
        this.f1403d = i10;
        this.f1404e = j10;
    }

    public /* synthetic */ m(float f10, float f11, float f12, int i10, long j10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, f11, f12, i10, (i11 & 16) != 0 ? 0L : j10);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @androidx.annotation.x0(34)
    public m(@qd.l BackEvent backEvent) {
        this(backEvent.getTouchX(), backEvent.getTouchY(), backEvent.getProgress(), backEvent.getSwipeEdge(), Build.VERSION.SDK_INT >= 36 ? backEvent.getFrameTimeMillis() : 0L);
        Intrinsics.p(backEvent, "backEvent");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public m(@qd.l androidx.navigationevent.b navigationEvent) {
        this(navigationEvent.d(), navigationEvent.e(), navigationEvent.b(), navigationEvent.c(), navigationEvent.a());
        Intrinsics.p(navigationEvent, "navigationEvent");
    }
}