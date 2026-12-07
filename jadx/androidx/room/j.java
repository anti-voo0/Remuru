package androidx.room;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;

/* JADX INFO: compiled from: ColumnInfo.kt */
/* JADX INFO: loaded from: classes3.dex */
@Target({ElementType.FIELD, ElementType.METHOD})
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\u0002\u0018\u0000 \u000f2\u00020\u0001:\u0003\u0010\u0011\u0012B9\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\u0006\u001a\u0004\b\u0003\u0010\fR\u0011\u0010\u0005\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\u0005\u0010\rR\u0011\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u000eR\u0011\u0010\b\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\b\u0010\rR\u0011\u0010\t\u001a\u00020\u00028\u0006¢\u0006\u0006\u001a\u0004\b\t\u0010\f¨\u0006\u0013"}, d2 = {"Landroidx/room/j;", "", "", "name", "", "typeAffinity", "", "index", "collate", "defaultValue", "<init>", "(Ljava/lang/String;IZILjava/lang/String;)V", "()Ljava/lang/String;", "()I", "()Z", "m", "c", "a", "b", "room-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
@kotlin.annotation.Target(allowedTargets = {AnnotationTarget.FIELD, AnnotationTarget.FUNCTION})
@Retention(RetentionPolicy.CLASS)
@kotlin.annotation.Retention(AnnotationRetention.BINARY)
public @interface j {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f62350o = 1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f62351p = 2;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f62352q = 3;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f62353r = 4;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f62354s = 5;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f62355t = 1;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f62356u = 2;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f62357v = 3;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int f62358w = 4;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int f62359x = 5;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int f62360y = 6;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @qd.l
    public static final String f62361z = "[value-unspecified]";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.l
    public static final String f62349n = "[field-name]";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    public static final b f62348m = b.f62362a;

    /* JADX INFO: compiled from: ColumnInfo.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\b\u0003\b\u0087\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/room/j$a;", "", "<init>", "()V", "room-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Retention(RetentionPolicy.CLASS)
    @kotlin.annotation.Retention(AnnotationRetention.BINARY)
    public @interface a {
    }

    /* JADX INFO: compiled from: ColumnInfo.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u001a\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\r\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\nR\u0014\u0010\u000f\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\nR\u0014\u0010\u0011\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\nR\u0014\u0010\u0013\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\nR\u0014\u0010\u0015\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\nR\u0014\u0010\u0017\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0016\u0010\nR\u0014\u0010\u0019\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0018\u0010\nR\u0014\u0010\u001b\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001a\u0010\nR\u0014\u0010\u001d\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001c\u0010\nR\u0014\u0010\u001f\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001e\u0010\nR\u0014\u0010!\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b \u0010\u0006¨\u0006\""}, d2 = {"Landroidx/room/j$b;", "", "<init>", "()V", "", "b", "Ljava/lang/String;", "INHERIT_FIELD_NAME", "", "c", "I", "UNDEFINED", "d", "TEXT", "e", "INTEGER", "f", "REAL", "g", "BLOB", "h", "UNSPECIFIED", "i", "BINARY", "j", "NOCASE", "k", "RTRIM", "l", "LOCALIZED", "m", "UNICODE", "n", "VALUE_UNSPECIFIED", "room-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f62364c = 1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final int f62365d = 2;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f62366e = 3;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int f62367f = 4;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final int f62368g = 5;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final int f62369h = 1;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final int f62370i = 2;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final int f62371j = 3;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final int f62372k = 4;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final int f62373l = 5;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static final int f62374m = 6;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        public static final String f62363b = "[field-name]";

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        @qd.l
        public static final String f62375n = "[value-unspecified]";

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ b f62362a = new b();

        private b() {
        }
    }

    /* JADX INFO: compiled from: ColumnInfo.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\b\u0003\b\u0087\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/room/j$c;", "", "<init>", "()V", "room-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Retention(RetentionPolicy.CLASS)
    @kotlin.annotation.Retention(AnnotationRetention.BINARY)
    public @interface c {
    }

    @a
    int collate() default 1;

    String defaultValue() default "[value-unspecified]";

    boolean index() default false;

    String name() default "[field-name]";

    @c
    int typeAffinity() default 1;
}