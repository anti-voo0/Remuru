package androidx.loader.content;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.core.os.OperationCanceledException;
import androidx.core.os.f;
import androidx.loader.content.c;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Arrays;

/* JADX INFO: compiled from: CursorLoader.java */
/* JADX INFO: loaded from: classes2.dex */
public class b extends a<Cursor> {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final c<Cursor>.a f47073r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    Uri f47074s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    String[] f47075t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    String f47076u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    String[] f47077v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    String f47078w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    Cursor f47079x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    f f47080y;

    public b(@o0 Context context) {
        super(context);
        this.f47073r = new c.a();
    }

    @Override // androidx.loader.content.a
    public void D() {
        synchronized (this) {
            try {
                f fVar = this.f47080y;
                if (fVar != null) {
                    fVar.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.loader.content.c
    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public void f(Cursor cursor) {
        if (l()) {
            if (cursor != null) {
                cursor.close();
                return;
            }
            return;
        }
        Cursor cursor2 = this.f47079x;
        this.f47079x = cursor;
        if (m()) {
            super.f(cursor);
        }
        if (cursor2 == null || cursor2 == cursor || cursor2.isClosed()) {
            return;
        }
        cursor2.close();
    }

    @q0
    public String[] O() {
        return this.f47075t;
    }

    @q0
    public String P() {
        return this.f47076u;
    }

    @q0
    public String[] Q() {
        return this.f47077v;
    }

    @q0
    public String R() {
        return this.f47078w;
    }

    @o0
    public Uri S() {
        return this.f47074s;
    }

    @Override // androidx.loader.content.a
    /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
    public Cursor I() {
        synchronized (this) {
            if (H()) {
                throw new OperationCanceledException();
            }
            this.f47080y = new f();
        }
        try {
            Cursor cursorB = androidx.core.content.b.b(i().getContentResolver(), this.f47074s, this.f47075t, this.f47076u, this.f47077v, this.f47078w, this.f47080y);
            if (cursorB != null) {
                try {
                    cursorB.getCount();
                    cursorB.registerContentObserver(this.f47073r);
                } catch (RuntimeException e10) {
                    cursorB.close();
                    throw e10;
                }
            }
            synchronized (this) {
                this.f47080y = null;
            }
            return cursorB;
        } catch (Throwable th) {
            synchronized (this) {
                this.f47080y = null;
                throw th;
            }
        }
    }

    @Override // androidx.loader.content.a
    /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
    public void J(Cursor cursor) {
        if (cursor == null || cursor.isClosed()) {
            return;
        }
        cursor.close();
    }

    public void V(@q0 String[] strArr) {
        this.f47075t = strArr;
    }

    public void W(@q0 String str) {
        this.f47076u = str;
    }

    public void X(@q0 String[] strArr) {
        this.f47077v = strArr;
    }

    public void Y(@q0 String str) {
        this.f47078w = str;
    }

    public void Z(@o0 Uri uri) {
        this.f47074s = uri;
    }

    @Override // androidx.loader.content.a, androidx.loader.content.c
    @Deprecated
    public void g(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.g(str, fileDescriptor, printWriter, strArr);
        printWriter.print(str);
        printWriter.print("mUri=");
        printWriter.println(this.f47074s);
        printWriter.print(str);
        printWriter.print("mProjection=");
        printWriter.println(Arrays.toString(this.f47075t));
        printWriter.print(str);
        printWriter.print("mSelection=");
        printWriter.println(this.f47076u);
        printWriter.print(str);
        printWriter.print("mSelectionArgs=");
        printWriter.println(Arrays.toString(this.f47077v));
        printWriter.print(str);
        printWriter.print("mSortOrder=");
        printWriter.println(this.f47078w);
        printWriter.print(str);
        printWriter.print("mCursor=");
        printWriter.println(this.f47079x);
        printWriter.print(str);
        printWriter.print("mContentChanged=");
        printWriter.println(this.f47088h);
    }

    @Override // androidx.loader.content.c
    protected void r() {
        t();
        Cursor cursor = this.f47079x;
        if (cursor != null && !cursor.isClosed()) {
            this.f47079x.close();
        }
        this.f47079x = null;
    }

    @Override // androidx.loader.content.c
    protected void s() {
        Cursor cursor = this.f47079x;
        if (cursor != null) {
            f(cursor);
        }
        if (A() || this.f47079x == null) {
            h();
        }
    }

    @Override // androidx.loader.content.c
    protected void t() {
        b();
    }

    public b(@o0 Context context, @o0 Uri uri, @q0 String[] strArr, @q0 String str, @q0 String[] strArr2, @q0 String str2) {
        super(context);
        this.f47073r = new c.a();
        this.f47074s = uri;
        this.f47075t = strArr;
        this.f47076u = str;
        this.f47077v = strArr2;
        this.f47078w = str2;
    }
}