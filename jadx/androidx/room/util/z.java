package androidx.room.util;

import androidx.annotation.c1;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ViewInfo.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@c1({c1.a.LIBRARY_GROUP_PREFIX})
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u0010B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011¨\u0006\u0014"}, d2 = {"Landroidx/room/util/z;", "", "", "name", "sql", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "a", "Ljava/lang/String;", "b", "c", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class z {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    public static final a f62964c = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    @JvmField
    public final String f62965a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    @JvmField
    public final String f62966b;

    /* JADX INFO: compiled from: ViewInfo.android.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/room/util/z$a;", "", "<init>", "()V", "Lv3/d;", "database", "", "viewName", "Landroidx/room/util/z;", "b", "(Lv3/d;Ljava/lang/String;)Landroidx/room/util/z;", "Lu3/c;", "connection", "a", "(Lu3/c;Ljava/lang/String;)Landroidx/room/util/z;", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @JvmStatic
        @qd.l
        public final z a(@qd.l u3.c connection, @qd.l String viewName) {
            Intrinsics.p(connection, "connection");
            Intrinsics.p(viewName, "viewName");
            return u.k(connection, viewName);
        }

        @Deprecated(message = "No longer used by generated code.")
        @JvmStatic
        @qd.l
        public final z b(@qd.l v3.d database, @qd.l String viewName) {
            Intrinsics.p(database, "database");
            Intrinsics.p(viewName, "viewName");
            return a(new androidx.sqlite.driver.d(database), viewName);
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public z(@qd.l String name, @qd.m String str) {
        Intrinsics.p(name, "name");
        this.f62965a = name;
        this.f62966b = str;
    }

    @JvmStatic
    @qd.l
    public static final z a(@qd.l u3.c cVar, @qd.l String str) {
        return f62964c.a(cVar, str);
    }

    @Deprecated(message = "No longer used by generated code.")
    @JvmStatic
    @qd.l
    public static final z b(@qd.l v3.d dVar, @qd.l String str) {
        return f62964c.b(dVar, str);
    }

    public boolean equals(@qd.m Object obj) {
        return a0.a(this, obj);
    }

    public int hashCode() {
        return a0.b(this);
    }

    @qd.l
    public String toString() {
        return a0.c(this);
    }
}