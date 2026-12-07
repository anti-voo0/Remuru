package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExposedDropdownMenu.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087@\u0018\u0000 \u00102\u00020\u0001:\u0001\u000eB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0005J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0011"}, d2 = {"Landroidx/compose/material3/ef;", "", "", "name", "e", "(Ljava/lang/String;)Ljava/lang/String;", "i", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@JvmInline
public final class ef {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final String f21697a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final String f21694c = "PrimaryNotEditable";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final String f21695d = "PrimaryEditable";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private static final String f21696e = "SecondaryEditable";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final a f21693b = new a();

    /* JADX INFO: compiled from: ExposedDropdownMenu.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b¨\u0006\r"}, d2 = {"Landroidx/compose/material3/ef$a;", "", "<init>", "()V", "Landroidx/compose/material3/ef;", "PrimaryNotEditable", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "PrimaryEditable", "a", "SecondaryEditable", "c", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @qd.l
        public final String a() {
            return ef.f21695d;
        }

        @qd.l
        public final String b() {
            return ef.f21694c;
        }

        @qd.l
        public final String c() {
            return ef.f21696e;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    private /* synthetic */ ef(String str) {
        this.f21697a = str;
    }

    public static final /* synthetic */ ef d(String str) {
        return new ef(str);
    }

    private static String e(String str) {
        return str;
    }

    public static boolean f(String str, Object obj) {
        return (obj instanceof ef) && Intrinsics.g(str, ((ef) obj).f21697a);
    }

    public static final boolean g(String str, String str2) {
        return Intrinsics.g(str, str2);
    }

    public static int h(String str) {
        return str.hashCode();
    }

    @qd.l
    public static String i(String str) {
        return str;
    }

    public boolean equals(Object obj) {
        return f(this.f21697a, obj);
    }

    public int hashCode() {
        return this.f21697a.hashCode();
    }

    public final /* synthetic */ String j() {
        return this.f21697a;
    }

    @qd.l
    public String toString() {
        return this.f21697a;
    }
}