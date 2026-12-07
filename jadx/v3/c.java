package v3;

import android.app.ActivityManager;
import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.CancellationSignal;
import androidx.annotation.c1;
import androidx.annotation.x0;
import java.io.File;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: compiled from: SupportSQLiteCompat.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@c1({c1.a.LIBRARY_GROUP_PREFIX})
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\t"}, d2 = {"Lv3/c;", "", "<init>", "()V", "a", "b", "c", "d", "e", "sqlite"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class c {

    /* JADX INFO: compiled from: SupportSQLiteCompat.android.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lv3/c$a;", "", "<init>", "()V", "Landroid/os/CancellationSignal;", "cancellationSignal", "", "a", "(Landroid/os/CancellationSignal;)V", "b", "()Landroid/os/CancellationSignal;", "sqlite"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated(message = "Kept for ABI compatibility reasons due to b/402796648 even though minSdk is greater than 16.")
    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @l
        public static final a f119212a = new a();

        private a() {
        }

        @JvmStatic
        @c1({c1.a.LIBRARY_GROUP_PREFIX})
        public static final void a(@l CancellationSignal cancellationSignal) {
            Intrinsics.p(cancellationSignal, "cancellationSignal");
            cancellationSignal.cancel();
        }

        @JvmStatic
        @l
        @c1({c1.a.LIBRARY_GROUP_PREFIX})
        public static final CancellationSignal b() {
            return new CancellationSignal();
        }
    }

    /* JADX INFO: compiled from: SupportSQLiteCompat.android.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lv3/c$b;", "", "<init>", "()V", "Landroid/database/Cursor;", "cursor", "Landroid/net/Uri;", "a", "(Landroid/database/Cursor;)Landroid/net/Uri;", "Landroid/app/ActivityManager;", "activityManager", "", "b", "(Landroid/app/ActivityManager;)Z", "sqlite"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated(message = "Kept for ABI compatibility reasons due to b/402796648 even though minSdk is greater than 19.")
    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @l
        public static final b f119213a = new b();

        private b() {
        }

        @JvmStatic
        @l
        @c1({c1.a.LIBRARY_GROUP_PREFIX})
        public static final Uri a(@l Cursor cursor) {
            Intrinsics.p(cursor, "cursor");
            Uri notificationUri = cursor.getNotificationUri();
            Intrinsics.o(notificationUri, "getNotificationUri(...)");
            return notificationUri;
        }

        @JvmStatic
        @c1({c1.a.LIBRARY_GROUP_PREFIX})
        public static final boolean b(@l ActivityManager activityManager) {
            Intrinsics.p(activityManager, "activityManager");
            return activityManager.isLowRamDevice();
        }
    }

    /* JADX INFO: renamed from: v3.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SupportSQLiteCompat.android.kt */
    @c1({c1.a.LIBRARY_GROUP})
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lv3/c$c;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Ljava/io/File;", "a", "(Landroid/content/Context;)Ljava/io/File;", "sqlite"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class C1325c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @l
        public static final C1325c f119214a = new C1325c();

        private C1325c() {
        }

        @JvmStatic
        @l
        @c1({c1.a.LIBRARY_GROUP})
        public static final File a(@l Context context) {
            Intrinsics.p(context, "context");
            File noBackupFilesDir = context.getNoBackupFilesDir();
            Intrinsics.o(noBackupFilesDir, "getNoBackupFilesDir(...)");
            return noBackupFilesDir;
        }
    }

    /* JADX INFO: compiled from: SupportSQLiteCompat.android.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lv3/c$d;", "", "<init>", "()V", "Landroid/database/Cursor;", "cursor", "Landroid/os/Bundle;", "extras", "", "a", "(Landroid/database/Cursor;Landroid/os/Bundle;)V", "sqlite"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @c1({c1.a.LIBRARY_GROUP})
    @x0(23)
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @l
        public static final d f119215a = new d();

        private d() {
        }

        @JvmStatic
        @c1({c1.a.LIBRARY_GROUP})
        public static final void a(@l Cursor cursor, @l Bundle extras) {
            Intrinsics.p(cursor, "cursor");
            Intrinsics.p(extras, "extras");
            cursor.setExtras(extras);
        }
    }

    /* JADX INFO: compiled from: SupportSQLiteCompat.android.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\bH\u0007¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lv3/c$e;", "", "<init>", "()V", "Landroid/database/Cursor;", "cursor", "Landroid/content/ContentResolver;", "cr", "", "Landroid/net/Uri;", "uris", "", "b", "(Landroid/database/Cursor;Landroid/content/ContentResolver;Ljava/util/List;)V", "a", "(Landroid/database/Cursor;)Ljava/util/List;", "sqlite"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @c1({c1.a.LIBRARY_GROUP})
    @x0(29)
    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @l
        public static final e f119216a = new e();

        private e() {
        }

        @JvmStatic
        @l
        @c1({c1.a.LIBRARY_GROUP})
        public static final List<Uri> a(@l Cursor cursor) {
            Intrinsics.p(cursor, "cursor");
            List<Uri> notificationUris = cursor.getNotificationUris();
            Intrinsics.m(notificationUris);
            return notificationUris;
        }

        @JvmStatic
        @c1({c1.a.LIBRARY_GROUP})
        public static final void b(@l Cursor cursor, @l ContentResolver cr, @l List<? extends Uri> uris) {
            Intrinsics.p(cursor, "cursor");
            Intrinsics.p(cr, "cr");
            Intrinsics.p(uris, "uris");
            cursor.setNotificationUris(cr, uris);
        }
    }

    private c() {
    }
}