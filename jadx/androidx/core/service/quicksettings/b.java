package androidx.core.service.quicksettings;

import android.app.PendingIntent;
import android.content.Intent;
import android.os.Build;
import android.service.quicksettings.TileService;
import androidx.annotation.c1;
import androidx.annotation.x0;

/* JADX INFO: compiled from: TileServiceCompat.java */
/* JADX INFO: loaded from: classes2.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static c f43387a;

    /* JADX INFO: compiled from: TileServiceCompat.java */
    @x0(24)
    private static class a {
        private a() {
        }

        static void a(TileService tileService, Intent intent) {
            tileService.startActivityAndCollapse(intent);
        }
    }

    /* JADX INFO: renamed from: androidx.core.service.quicksettings.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: TileServiceCompat.java */
    @x0(34)
    private static class C0353b {
        private C0353b() {
        }

        static void a(TileService tileService, PendingIntent pendingIntent) {
            tileService.startActivityAndCollapse(pendingIntent);
        }
    }

    /* JADX INFO: compiled from: TileServiceCompat.java */
    interface c {
        void a(Intent intent);

        void b(PendingIntent pendingIntent);
    }

    private b() {
    }

    @c1({c1.a.LIBRARY})
    public static void a() {
        f43387a = null;
    }

    @c1({c1.a.LIBRARY})
    public static void b(c cVar) {
        f43387a = cVar;
    }

    public static void c(TileService tileService, androidx.core.service.quicksettings.a aVar) {
        if (Build.VERSION.SDK_INT >= 34) {
            c cVar = f43387a;
            if (cVar != null) {
                cVar.b(aVar.f());
                return;
            } else {
                C0353b.a(tileService, aVar.f());
                return;
            }
        }
        c cVar2 = f43387a;
        if (cVar2 != null) {
            cVar2.a(aVar.d());
        } else {
            tileService.startActivityAndCollapse(aVar.d());
        }
    }
}