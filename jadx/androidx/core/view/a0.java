package androidx.core.view;

import android.app.Activity;
import android.view.DragAndDropPermissions;
import android.view.DragEvent;
import androidx.annotation.c1;

/* JADX INFO: compiled from: DragAndDropPermissionsCompat.java */
/* JADX INFO: loaded from: classes2.dex */
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final DragAndDropPermissions f43699a;

    /* JADX INFO: compiled from: DragAndDropPermissionsCompat.java */
    @androidx.annotation.x0(24)
    static class a {
        private a() {
        }

        static void a(DragAndDropPermissions dragAndDropPermissions) {
            dragAndDropPermissions.release();
        }

        static DragAndDropPermissions b(Activity activity, DragEvent dragEvent) {
            return activity.requestDragAndDropPermissions(dragEvent);
        }
    }

    private a0(DragAndDropPermissions dragAndDropPermissions) {
        this.f43699a = dragAndDropPermissions;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public static a0 b(Activity activity, DragEvent dragEvent) {
        DragAndDropPermissions dragAndDropPermissionsRequestDragAndDropPermissions = activity.requestDragAndDropPermissions(dragEvent);
        if (dragAndDropPermissionsRequestDragAndDropPermissions != null) {
            return new a0(dragAndDropPermissionsRequestDragAndDropPermissions);
        }
        return null;
    }

    public void a() {
        this.f43699a.release();
    }
}