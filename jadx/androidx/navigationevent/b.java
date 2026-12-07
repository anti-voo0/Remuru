package androidx.navigationevent;

import androidx.annotation.c1;
import androidx.annotation.x;
import androidx.compose.animation.core.r1;
import androidx.compose.animation.v0;
import androidx.compose.runtime.z2;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: NavigationEvent.kt */
/* JADX INFO: loaded from: classes3.dex */
@z2
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0002\u0018\u0015B;\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0003\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048G¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0017\u0010\u0006\u001a\u00020\u00048G¢\u0006\f\n\u0004\b\u0017\u0010\u0019\u001a\u0004\b\u001b\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00048G¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u001c\u0010\u001aR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0015\u0010\u001e¨\u0006 "}, d2 = {"Landroidx/navigationevent/b;", "", "", "swipeEdge", "", "progress", "touchX", "touchY", "", "frameTimeMillis", "<init>", "(IFFFJ)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "I", "c", "b", "F", "()F", "d", "e", "J", "()J", "f", "navigationevent"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    public static final a f59450f = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f59451g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f59452h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f59453i = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f59454a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f59455b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f59456c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f59457d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f59458e;

    /* JADX INFO: compiled from: NavigationEvent.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"Landroidx/navigationevent/b$a;", "", "<init>", "()V", "", "EDGE_LEFT", "I", "EDGE_RIGHT", "EDGE_NONE", "navigationevent"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: renamed from: androidx.navigationevent.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: NavigationEvent.kt */
    @Target({ElementType.TYPE, ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.CONSTRUCTOR, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\b\u0003\b\u0087\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/navigationevent/b$b;", "", "<init>", "()V", "navigationevent"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @kotlin.annotation.Target(allowedTargets = {AnnotationTarget.CLASS, AnnotationTarget.PROPERTY, AnnotationTarget.FIELD, AnnotationTarget.LOCAL_VARIABLE, AnnotationTarget.VALUE_PARAMETER, AnnotationTarget.CONSTRUCTOR, AnnotationTarget.FUNCTION, AnnotationTarget.PROPERTY_GETTER, AnnotationTarget.PROPERTY_SETTER, AnnotationTarget.TYPE})
    @c1({c1.a.LIBRARY})
    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention(AnnotationRetention.SOURCE)
    public @interface InterfaceC0491b {
    }

    @JvmOverloads
    public b() {
        this(0, 0.0f, 0.0f, 0.0f, 0L, 31, null);
    }

    public final long a() {
        return this.f59458e;
    }

    @x(from = 0.0d, to = 1.0d)
    public final float b() {
        return this.f59455b;
    }

    public final int c() {
        return this.f59454a;
    }

    @x(from = 0.0d)
    public final float d() {
        return this.f59456c;
    }

    @x(from = 0.0d)
    public final float e() {
        return this.f59457d;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && b.class == obj.getClass()) {
            b bVar = (b) obj;
            return this.f59456c == bVar.f59456c && this.f59457d == bVar.f59457d && this.f59455b == bVar.f59455b && this.f59454a == bVar.f59454a && this.f59458e == bVar.f59458e;
        }
        return false;
    }

    public int hashCode() {
        return Long.hashCode(this.f59458e) + r1.a(this.f59454a, v0.a(this.f59455b, v0.a(this.f59457d, Float.hashCode(this.f59456c) * 31, 31), 31), 31);
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("NavigationEvent(touchX=");
        sb2.append(this.f59456c);
        sb2.append(", touchY=");
        sb2.append(this.f59457d);
        sb2.append(", progress=");
        sb2.append(this.f59455b);
        sb2.append(", swipeEdge=");
        sb2.append(this.f59454a);
        sb2.append(", frameTimeMillis=");
        return androidx.activity.l.a(sb2, this.f59458e, ')');
    }

    @JvmOverloads
    public b(int i10) {
        this(i10, 0.0f, 0.0f, 0.0f, 0L, 30, null);
    }

    @JvmOverloads
    public b(int i10, @x(from = 0.0d, to = 1.0d) float f10) {
        this(i10, f10, 0.0f, 0.0f, 0L, 28, null);
    }

    @JvmOverloads
    public b(int i10, @x(from = 0.0d, to = 1.0d) float f10, @x(from = 0.0d) float f11) {
        this(i10, f10, f11, 0.0f, 0L, 24, null);
    }

    @JvmOverloads
    public b(int i10, @x(from = 0.0d, to = 1.0d) float f10, @x(from = 0.0d) float f11, @x(from = 0.0d) float f12) {
        this(i10, f10, f11, f12, 0L, 16, null);
    }

    @JvmOverloads
    public b(int i10, @x(from = 0.0d, to = 1.0d) float f10, @x(from = 0.0d) float f11, @x(from = 0.0d) float f12, long j10) {
        this.f59454a = i10;
        this.f59455b = f10;
        this.f59456c = f11;
        this.f59457d = f12;
        this.f59458e = j10;
    }

    public /* synthetic */ b(int i10, float f10, float f11, float f12, long j10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 2 : i10, (i11 & 2) != 0 ? 0.0f : f10, (i11 & 4) != 0 ? 0.0f : f11, (i11 & 8) != 0 ? 0.0f : f12, (i11 & 16) != 0 ? 0L : j10);
    }
}