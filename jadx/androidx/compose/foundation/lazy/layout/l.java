package androidx.compose.foundation.lazy.layout;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: CacheWindowLogic.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\b\u0001\u0018\u0000 \r2\u00020\u0001:\u0001\nB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR\"\u0010\u0002\u001a\u00020\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\f\"\u0004\b\r\u0010\u000eR\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Landroidx/compose/foundation/lazy/layout/l;", "", "key", "", "mainAxisSize", "<init>", "(Ljava/lang/Object;I)V", "", "toString", "()Ljava/lang/String;", "a", "Ljava/lang/Object;", "()Ljava/lang/Object;", "c", "(Ljava/lang/Object;)V", "b", "I", "()I", "d", "(I)V", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class l {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    public static final a f11550c = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f11551d = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private Object f11552a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f11553b;

    /* JADX INFO: compiled from: CacheWindowLogic.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/foundation/lazy/layout/l$a;", "", "<init>", "()V", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public l(@qd.l Object obj, int i10) {
        this.f11552a = obj;
        this.f11553b = i10;
    }

    @qd.l
    public final Object a() {
        return this.f11552a;
    }

    public final int b() {
        return this.f11553b;
    }

    public final void c(@qd.l Object obj) {
        this.f11552a = obj;
    }

    public final void d(int i10) {
        this.f11553b = i10;
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("CachedItem(key=");
        sb2.append(this.f11552a);
        sb2.append(", mainAxisSize=");
        return androidx.collection.j0.a(sb2, this.f11553b, ')');
    }
}