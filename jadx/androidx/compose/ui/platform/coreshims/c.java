package androidx.compose.ui.platform.coreshims;

import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureSession;
import androidx.annotation.c1;
import androidx.annotation.x0;
import androidx.compose.ui.contentcapture.o;
import java.util.List;

/* JADX INFO: compiled from: ContentCaptureSessionCompat.java */
/* JADX INFO: loaded from: classes2.dex */
@c1({c1.a.LIBRARY})
public class c implements o {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f35209c = "TREAT_AS_VIEW_TREE_APPEARING";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f35210d = "TREAT_AS_VIEW_TREE_APPEARED";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f35211a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final View f35212b;

    /* JADX INFO: compiled from: ContentCaptureSessionCompat.java */
    @x0(23)
    private static class a {
        private a() {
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

        static void e(ContentCaptureSession contentCaptureSession, AutofillId autofillId) {
            contentCaptureSession.notifyViewDisappeared(autofillId);
        }

        public static void f(ContentCaptureSession contentCaptureSession, AutofillId autofillId, CharSequence charSequence) {
            contentCaptureSession.notifyViewTextChanged(autofillId, charSequence);
        }

        static void g(ContentCaptureSession contentCaptureSession, AutofillId autofillId, long[] jArr) {
            contentCaptureSession.notifyViewsDisappeared(autofillId, jArr);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.platform.coreshims.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ContentCaptureSessionCompat.java */
    @x0(34)
    private static class C0264c {
        private C0264c() {
        }

        static void a(ContentCaptureSession contentCaptureSession, List<ViewStructure> list) {
            contentCaptureSession.notifyViewsAppeared(list);
        }
    }

    @x0(29)
    private c(ContentCaptureSession contentCaptureSession, View view) {
        this.f35211a = contentCaptureSession;
        this.f35212b = view;
    }

    @x0(29)
    public static c i(ContentCaptureSession contentCaptureSession, View view) {
        return new c(contentCaptureSession, view);
    }

    @Override // androidx.compose.ui.contentcapture.o
    public AutofillId a(long j10) {
        if (Build.VERSION.SDK_INT >= 29) {
            return b.a(androidx.compose.ui.platform.coreshims.b.a(this.f35211a), d.a(this.f35212b).a(), j10);
        }
        return null;
    }

    @Override // androidx.compose.ui.contentcapture.o
    public void b(AutofillId autofillId, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 29) {
            b.f(androidx.compose.ui.platform.coreshims.b.a(this.f35211a), autofillId, charSequence);
        }
    }

    @Override // androidx.compose.ui.contentcapture.o
    public void c(List<ViewStructure> list) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 34) {
            C0264c.a(androidx.compose.ui.platform.coreshims.b.a(this.f35211a), list);
            return;
        }
        if (i10 >= 29) {
            ViewStructure viewStructureB = b.b(androidx.compose.ui.platform.coreshims.b.a(this.f35211a), this.f35212b);
            viewStructureB.getExtras().putBoolean("TREAT_AS_VIEW_TREE_APPEARING", true);
            b.d(androidx.compose.ui.platform.coreshims.b.a(this.f35211a), viewStructureB);
            for (int i11 = 0; i11 < list.size(); i11++) {
                b.d(androidx.compose.ui.platform.coreshims.b.a(this.f35211a), list.get(i11));
            }
            ViewStructure viewStructureB2 = b.b(androidx.compose.ui.platform.coreshims.b.a(this.f35211a), this.f35212b);
            viewStructureB2.getExtras().putBoolean("TREAT_AS_VIEW_TREE_APPEARED", true);
            b.d(androidx.compose.ui.platform.coreshims.b.a(this.f35211a), viewStructureB2);
        }
    }

    @Override // androidx.compose.ui.contentcapture.o
    public e d(AutofillId autofillId, long j10) {
        if (Build.VERSION.SDK_INT >= 29) {
            return e.i(b.c(androidx.compose.ui.platform.coreshims.b.a(this.f35211a), autofillId, j10));
        }
        return null;
    }

    @Override // androidx.compose.ui.contentcapture.o
    public void e(AutofillId autofillId) {
        if (Build.VERSION.SDK_INT >= 29) {
            b.e(androidx.compose.ui.platform.coreshims.b.a(this.f35211a), autofillId);
        }
    }

    @Override // androidx.compose.ui.contentcapture.o
    public void f(ViewStructure viewStructure) {
        if (Build.VERSION.SDK_INT >= 29) {
            b.d(androidx.compose.ui.platform.coreshims.b.a(this.f35211a), viewStructure);
        }
    }

    @Override // androidx.compose.ui.contentcapture.o
    public void flush() {
        if (Build.VERSION.SDK_INT >= 29) {
            b.g(androidx.compose.ui.platform.coreshims.b.a(this.f35211a), d.a(this.f35212b).a(), new long[]{Long.MIN_VALUE});
        }
    }

    @Override // androidx.compose.ui.contentcapture.o
    public void g(long[] jArr) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 34) {
            b.g(androidx.compose.ui.platform.coreshims.b.a(this.f35211a), d.a(this.f35212b).a(), jArr);
            return;
        }
        if (i10 >= 29) {
            ViewStructure viewStructureB = b.b(androidx.compose.ui.platform.coreshims.b.a(this.f35211a), this.f35212b);
            viewStructureB.getExtras().putBoolean("TREAT_AS_VIEW_TREE_APPEARING", true);
            b.d(androidx.compose.ui.platform.coreshims.b.a(this.f35211a), viewStructureB);
            b.g(androidx.compose.ui.platform.coreshims.b.a(this.f35211a), d.a(this.f35212b).a(), jArr);
            ViewStructure viewStructureB2 = b.b(androidx.compose.ui.platform.coreshims.b.a(this.f35211a), this.f35212b);
            viewStructureB2.getExtras().putBoolean("TREAT_AS_VIEW_TREE_APPEARED", true);
            b.d(androidx.compose.ui.platform.coreshims.b.a(this.f35211a), viewStructureB2);
        }
    }

    @x0(29)
    public ContentCaptureSession h() {
        return androidx.compose.ui.platform.coreshims.b.a(this.f35211a);
    }
}