package androidx.documentfile.provider;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.DocumentsContract;
import androidx.activity.c1;
import androidx.annotation.q0;
import androidx.annotation.x0;
import java.util.ArrayList;

/* JADX INFO: compiled from: TreeDocumentFile.java */
/* JADX INFO: loaded from: classes2.dex */
@x0(21)
class e extends a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Context f45313c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Uri f45314d;

    e(@q0 a aVar, Context context, Uri uri) {
        super(aVar);
        this.f45313c = context;
        this.f45314d = uri;
    }

    private static void w(@q0 AutoCloseable autoCloseable) {
        if (autoCloseable != null) {
            try {
                c1.a(autoCloseable);
            } catch (RuntimeException e10) {
                throw e10;
            } catch (Exception unused) {
            }
        }
    }

    @q0
    private static Uri x(Context context, Uri uri, String str, String str2) {
        try {
            return DocumentsContract.createDocument(context.getContentResolver(), uri, str, str2);
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // androidx.documentfile.provider.a
    public boolean a() {
        return b.a(this.f45313c, this.f45314d);
    }

    @Override // androidx.documentfile.provider.a
    public boolean b() {
        return b.b(this.f45313c, this.f45314d);
    }

    @Override // androidx.documentfile.provider.a
    @q0
    public a c(String str) {
        Uri uriX = x(this.f45313c, this.f45314d, "vnd.android.document/directory", str);
        if (uriX != null) {
            return new e(this, this.f45313c, uriX);
        }
        return null;
    }

    @Override // androidx.documentfile.provider.a
    @q0
    public a d(String str, String str2) {
        Uri uriX = x(this.f45313c, this.f45314d, str, str2);
        if (uriX != null) {
            return new e(this, this.f45313c, uriX);
        }
        return null;
    }

    @Override // androidx.documentfile.provider.a
    public boolean e() {
        try {
            return DocumentsContract.deleteDocument(this.f45313c.getContentResolver(), this.f45314d);
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // androidx.documentfile.provider.a
    public boolean f() {
        return b.d(this.f45313c, this.f45314d);
    }

    @Override // androidx.documentfile.provider.a
    @q0
    public String k() {
        return b.f(this.f45313c, this.f45314d);
    }

    @Override // androidx.documentfile.provider.a
    @q0
    public String m() {
        return b.h(this.f45313c, this.f45314d);
    }

    @Override // androidx.documentfile.provider.a
    public Uri n() {
        return this.f45314d;
    }

    @Override // androidx.documentfile.provider.a
    public boolean o() {
        return b.i(this.f45313c, this.f45314d);
    }

    @Override // androidx.documentfile.provider.a
    public boolean q() {
        return b.j(this.f45313c, this.f45314d);
    }

    @Override // androidx.documentfile.provider.a
    public boolean r() {
        return b.k(this.f45313c, this.f45314d);
    }

    @Override // androidx.documentfile.provider.a
    public long s() {
        return b.l(this.f45313c, this.f45314d);
    }

    @Override // androidx.documentfile.provider.a
    public long t() {
        return b.m(this.f45313c, this.f45314d);
    }

    @Override // androidx.documentfile.provider.a
    public a[] u() {
        ContentResolver contentResolver = this.f45313c.getContentResolver();
        Uri uri = this.f45314d;
        Uri uriBuildChildDocumentsUriUsingTree = DocumentsContract.buildChildDocumentsUriUsingTree(uri, DocumentsContract.getDocumentId(uri));
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = contentResolver.query(uriBuildChildDocumentsUriUsingTree, new String[]{"document_id"}, null, null, null);
                while (cursorQuery.moveToNext()) {
                    arrayList.add(DocumentsContract.buildDocumentUriUsingTree(this.f45314d, cursorQuery.getString(0)));
                }
            } catch (Exception e10) {
                e10.toString();
            }
            Uri[] uriArr = (Uri[]) arrayList.toArray(new Uri[arrayList.size()]);
            a[] aVarArr = new a[uriArr.length];
            for (int i10 = 0; i10 < uriArr.length; i10++) {
                aVarArr[i10] = new e(this, this.f45313c, uriArr[i10]);
            }
            return aVarArr;
        } finally {
            w(cursorQuery);
        }
    }

    @Override // androidx.documentfile.provider.a
    public boolean v(String str) {
        try {
            Uri uriRenameDocument = DocumentsContract.renameDocument(this.f45313c.getContentResolver(), this.f45314d, str);
            if (uriRenameDocument != null) {
                this.f45314d = uriRenameDocument;
                return true;
            }
        } catch (Exception unused) {
        }
        return false;
    }
}