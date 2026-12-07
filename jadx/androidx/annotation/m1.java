package androidx.annotation;

import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.MustBeDocumented;

/* JADX INFO: compiled from: VisibleForTesting.kt */
/* JADX INFO: loaded from: classes.dex */
@MustBeDocumented
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\u0010\b\n\u0002\b\u0007\b\u0087\u0002\u0018\u0000 \u00072\u00020\u0001:\u0001\bB\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0006¨\u0006\t"}, d2 = {"Landroidx/annotation/m1;", "", "", "otherwise", "<init>", "(I)V", "()I", "h", "a", "annotation"}, k = 1, mv = {1, 9, 0}, xi = 48)
@Documented
@Retention(RetentionPolicy.CLASS)
@kotlin.annotation.Retention(AnnotationRetention.BINARY)
public @interface m1 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    public static final a f1516h = a.f1521a;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f1517i = 2;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f1518j = 3;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f1519k = 4;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f1520l = 5;

    /* JADX INFO: compiled from: VisibleForTesting.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0014\u0010\r\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u0006¨\u0006\u000e"}, d2 = {"Landroidx/annotation/m1$a;", "", "<init>", "()V", "", "b", "I", "PRIVATE", "c", "PACKAGE_PRIVATE", "d", "PROTECTED", "e", "NONE", "annotation"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f1521a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final int f1522b = 2;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f1523c = 3;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final int f1524d = 4;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f1525e = 5;

        private a() {
        }
    }

    int otherwise() default 2;
}