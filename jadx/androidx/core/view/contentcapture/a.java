package androidx.core.view.contentcapture;

import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureSession;
import androidx.annotation.x0;
import androidx.core.view.p2;
import androidx.core.view.y1;
import java.util.List;

/* JADX INFO: compiled from: ContentCaptureSessionCompat.java */
/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f43867c = "TREAT_AS_VIEW_TREE_APPEARING";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f43868d = "TREAT_AS_VIEW_TREE_APPEARED";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f43869a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final View f43870b;

    /* JADX INFO: renamed from: androidx.core.view.contentcapture.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ContentCaptureSessionCompat.java */
    @x0(23)
    private static class C0369a {
        private C0369a() {
        }

        static Bundle a(ViewStructure viewStructure) {
            return viewStructure.getExtras();
        }
    }

    /* JADX INFO: compiled from: ContentCaptureSessionCompat.java */
    @x0(29)
    private static class b {
        private b() {
        }

        static AutofillId a(ContentCaptureSession contentCaptureSession, AutofillId autofillId, long j10) {
            return contentCaptureSession.newAutofillId(autofillId, j10);
        }

        static ViewStructure b(ContentCaptureSession contentCaptureSession, View view) {
            return contentCaptureSession.newViewStructure(view);
        }

        static ViewStructure c(ContentCaptureSession contentCaptureSession, AutofillId autofillId, long j10) {
            return contentCaptureSession.newVirtualViewStructure(autofillId, j10);
        }

        static void d(ContentCaptureSession contentCaptureSession, ViewStructure viewStructure) {
            contentCaptureSession.notifyViewAppeared(viewStructure);
        }

        public static void e(ContentCaptureSession contentCaptureSession, AutofillId autofillId, CharSequence charSequence) {
            contentCaptureSession.notifyViewTextChanged(autofillId, charSequence);
        }

        static void f(ContentCaptureSession contentCaptureSession, AutofillId autofillId, long[] jArr) {
            contentCaptureSession.notifyViewsDisappeared(autofillId, jArr);
        }
    }

    /* JADX INFO: compiled from: ContentCaptureSessionCompat.java */
    @x0(34)
    private static class c {
        private c() {
        }

        static void a(ContentCaptureSession contentCaptureSession, List<ViewStructure> list) {
            contentCaptureSession.notifyViewsAppeared(list);
        }
    }

    @x0(29)
    private a(ContentCaptureSession contentCaptureSession, View view) {
        this.f43869a = contentCaptureSession;
        this.f43870b = view;
    }

    @x0(29)
    public static a g(ContentCaptureSession contentCaptureSession, View view) {
        return new a(contentCaptureSession, view);
    }

    public AutofillId a(long j10) {
        if (Build.VERSION.SDK_INT >= 29) {
            return b.a(androidx.compose.ui.platform.coreshims.b.a(this.f43869a), y1.O(this.f43870b).a(), j10);
        }
        return null;
    }

    public p2 b(AutofillId autofillId, long j10) {
        if (Build.VERSION.SDK_INT >= 29) {
            return p2.f(b.c(androidx.compose.ui.platform.coreshims.b.a(this.f43869a), autofillId, j10));
        }
        return null;
    }

    public void c(AutofillId autofillId, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 29) {
            b.e(androidx.compose.ui.platform.coreshims.b.a(this.f43869a), autofillId, charSequence);
        }
    }

    public void d(List<ViewStructure> list) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 34) {
            c.a(androidx.compose.ui.platform.coreshims.b.a(this.f43869a), list);
            return;
        }
        if (i10 >= 29) {
            ViewStructure viewStructureB = b.b(androidx.compose.ui.platform.coreshims.b.a(this.f43869a), this.f43870b);
            viewStructureB.getExtras().putBoolean("TREAT_AS_VIEW_TREE_APPEARING", true);
            b.d(androidx.compose.ui.platform.coreshims.b.a(this.f43869a), viewStructureB);
            for (int i11 = 0; i11 < list.size(); i11++) {
                b.d(androidx.compose.ui.platform.coreshims.b.a(this.f43869a), list.get(i11));
            }
            ViewStructure viewStructureB2 = b.b(androidx.compose.ui.platform.coreshims.b.a(this.f43869a), this.f43870b);
            viewStructureB2.getExtras().putBoolean("TREAT_AS_VIEW_TREE_APPEARED", true);
            b.d(androidx.compose.ui.platform.coreshims.b.a(this.f43869a), viewStructureB2);
        }
    }

    public void e(long[] jArr) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 34) {
            b.f(androidx.compose.ui.platform.coreshims.b.a(this.f43869a), y1.O(this.f43870b).a(), jArr);
            return;
        }
        if (i10 >= 29) {
            ViewStructure viewStructureB = b.b(androidx.compose.ui.platform.coreshims.b.a(this.f43869a), this.f43870b);
            viewStructureB.getExtras().putBoolean("TREAT_AS_VIEW_TREE_APPEARING", true);
            b.d(androidx.compose.ui.platform.coreshims.b.a(this.f43869a), viewStructureB);
            b.f(androidx.compose.ui.platform.coreshims.b.a(this.f43869a), y1.O(this.f43870b).a(), jArr);
            ViewStructure viewStructureB2 = b.b(androidx.compose.ui.platform.coreshims.b.a(this.f43869a), this.f43870b);
            viewStructureB2.getExtras().putBoolean("TREAT_AS_VIEW_TREE_APPEARED", true);
            b.d(androidx.compose.ui.platform.coreshims.b.a(this.f43869a), viewStructureB2);
        }
    }

    @x0(29)
    public ContentCaptureSession f() {
        return androidx.compose.ui.platform.coreshims.b.a(this.f43869a);
    }
}