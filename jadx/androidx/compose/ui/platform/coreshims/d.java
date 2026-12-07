package androidx.compose.ui.platform.coreshims;

import android.os.Build;
import android.view.View;
import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureSession;
import androidx.annotation.c1;
import androidx.annotation.x0;
import androidx.compose.ui.contentcapture.o;

/* JADX INFO: compiled from: ViewCompatShims.java */
/* JADX INFO: loaded from: classes2.dex */
@c1({c1.a.LIBRARY})
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f35213a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f35214b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f35215c = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f35216d = 4;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f35217e = 8;

    /* JADX INFO: compiled from: ViewCompatShims.java */
    @x0(26)
    static class a {
        private a() {
        }

        public static AutofillId a(View view) {
            return view.getAutofillId();
        }
    }

    /* JADX INFO: compiled from: ViewCompatShims.java */
    @x0(29)
    private static class b {
        private b() {
        }

        static ContentCaptureSession a(View view) {
            return view.getContentCaptureSession();
        }
    }

    /* JADX INFO: compiled from: ViewCompatShims.java */
    @x0(30)
    private static class c {
        private c() {
        }

        static void a(View view, int i10) {
            view.setImportantForContentCapture(i10);
        }
    }

    private d() {
    }

    public static androidx.compose.ui.platform.coreshims.a a(View view) {
        return androidx.compose.ui.platform.coreshims.a.b(view.getAutofillId());
    }

    public static o b(View view) {
        ContentCaptureSession contentCaptureSessionA;
        if (Build.VERSION.SDK_INT < 29 || (contentCaptureSessionA = b.a(view)) == null) {
            return null;
        }
        return androidx.compose.ui.platform.coreshims.c.i(contentCaptureSessionA, view);
    }

    public static void c(View view, int i10) {
        if (Build.VERSION.SDK_INT >= 30) {
            c.a(view, i10);
        }
    }
}