package androidx.navigationevent;

import androidx.annotation.c1;
import androidx.collection.j0;
import androidx.compose.runtime.z2;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NavigationEventTransitionState.kt */
/* JADX INFO: loaded from: classes3.dex */
@z2
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \u00042\u00020\u0001:\u0004\u0005\u0006\u0007\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\b\t¨\u0006\n"}, d2 = {"Landroidx/navigationevent/j;", "", "<init>", "()V", "a", "c", "d", "b", "Landroidx/navigationevent/j$c;", "Landroidx/navigationevent/j$d;", "navigationevent"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final a f59566a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f59567b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f59568c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f59569d = -1;

    /* JADX INFO: compiled from: NavigationEventTransitionState.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"Landroidx/navigationevent/j$a;", "", "<init>", "()V", "", "TRANSITIONING_UNKNOWN", "I", "TRANSITIONING_FORWARD", "TRANSITIONING_BACK", "navigationevent"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: NavigationEventTransitionState.kt */
    @Target({ElementType.METHOD, ElementType.PARAMETER})
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\b\u0003\b\u0087\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/navigationevent/j$b;", "", "<init>", "()V", "navigationevent"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @kotlin.annotation.Target(allowedTargets = {AnnotationTarget.PROPERTY, AnnotationTarget.VALUE_PARAMETER, AnnotationTarget.PROPERTY_GETTER, AnnotationTarget.PROPERTY_SETTER})
    @c1({c1.a.LIBRARY})
    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention(AnnotationRetention.SOURCE)
    public @interface b {
    }

    /* JADX INFO: compiled from: NavigationEventTransitionState.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/navigationevent/j$c;", "Landroidx/navigationevent/j;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "navigationevent"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class c extends j {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        public static final c f59570e = new c(null);

        private c() {
            super(null);
        }

        @qd.l
        public String toString() {
            return "Idle()";
        }
    }

    /* JADX INFO: compiled from: NavigationEventTransitionState.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u000e¨\u0006\u0019"}, d2 = {"Landroidx/navigationevent/j$d;", "Landroidx/navigationevent/j;", "Landroidx/navigationevent/b;", "latestEvent", "", "direction", "<init>", "(Landroidx/navigationevent/b;I)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "e", "Landroidx/navigationevent/b;", "b", "()Landroidx/navigationevent/b;", "f", "I", "a", "navigationevent"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class d extends j {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        private final androidx.navigationevent.b f59571e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f59572f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(@qd.l androidx.navigationevent.b latestEvent, int i10) {
            super(null);
            Intrinsics.p(latestEvent, "latestEvent");
            this.f59571e = latestEvent;
            this.f59572f = i10;
        }

        public final int a() {
            return this.f59572f;
        }

        @qd.l
        public final androidx.navigationevent.b b() {
            return this.f59571e;
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || d.class != obj.getClass()) {
                return false;
            }
            d dVar = (d) obj;
            return this.f59572f == dVar.f59572f && Intrinsics.g(this.f59571e, dVar.f59571e);
        }

        public int hashCode() {
            return this.f59571e.hashCode() + (this.f59572f * 31);
        }

        @qd.l
        public String toString() {
            StringBuilder sb2 = new StringBuilder("InProgress(latestEvent=");
            sb2.append(this.f59571e);
            sb2.append(", direction=");
            return j0.a(sb2, this.f59572f, ')');
        }
    }

    public /* synthetic */ j(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private j() {
    }
}