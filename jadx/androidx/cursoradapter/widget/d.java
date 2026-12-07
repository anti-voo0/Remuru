package androidx.cursoradapter.widget;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.c1;

/* JADX INFO: compiled from: SimpleCursorAdapter.java */
/* JADX INFO: loaded from: classes2.dex */
public class d extends c {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @c1({c1.a.LIBRARY_GROUP})
    protected int[] f44493o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @c1({c1.a.LIBRARY_GROUP})
    protected int[] f44494p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f44495q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private a f44496r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private b f44497s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    String[] f44498t;

    /* JADX INFO: compiled from: SimpleCursorAdapter.java */
    public interface a {
        CharSequence a(Cursor cursor);
    }

    /* JADX INFO: compiled from: SimpleCursorAdapter.java */
    public interface b {
        boolean a(View view, Cursor cursor, int i10);
    }

    @Deprecated
    public d(Context context, int i10, Cursor cursor, String[] strArr, int[] iArr) {
        super(context, i10, cursor);
        this.f44495q = -1;
        this.f44494p = iArr;
        this.f44498t = strArr;
        q(cursor, strArr);
    }

    private void q(Cursor cursor, String[] strArr) {
        if (cursor == null) {
            this.f44493o = null;
            return;
        }
        int length = strArr.length;
        int[] iArr = this.f44493o;
        if (iArr == null || iArr.length != length) {
            this.f44493o = new int[length];
        }
        for (int i10 = 0; i10 < length; i10++) {
            this.f44493o[i10] = cursor.getColumnIndexOrThrow(strArr[i10]);
        }
    }

    @Override // androidx.cursoradapter.widget.a, androidx.cursoradapter.widget.b.a
    public CharSequence a(Cursor cursor) {
        a aVar = this.f44496r;
        if (aVar != null) {
            return aVar.a(cursor);
        }
        int i10 = this.f44495q;
        return i10 > -1 ? cursor.getString(i10) : super.a(cursor);
    }

    @Override // androidx.cursoradapter.widget.a
    public void e(View view, Context context, Cursor cursor) {
        b bVar = this.f44497s;
        int[] iArr = this.f44494p;
        int length = iArr.length;
        int[] iArr2 = this.f44493o;
        for (int i10 = 0; i10 < length; i10++) {
            View viewFindViewById = view.findViewById(iArr[i10]);
            if (viewFindViewById != null) {
                if (bVar != null ? bVar.a(viewFindViewById, cursor, iArr2[i10]) : false) {
                    continue;
                } else {
                    String string = cursor.getString(iArr2[i10]);
                    if (string == null) {
                        string = "";
                    }
                    if (viewFindViewById instanceof TextView) {
                        y((TextView) viewFindViewById, string);
                    } else {
                        if (!(viewFindViewById instanceof ImageView)) {
                            throw new IllegalStateException(viewFindViewById.getClass().getName().concat(" is not a  view that can be bounds by this SimpleCursorAdapter"));
                        }
                        x((ImageView) viewFindViewById, string);
                    }
                }
            }
        }
    }

    @Override // androidx.cursoradapter.widget.a
    public Cursor m(Cursor cursor) {
        q(cursor, this.f44498t);
        return super.m(cursor);
    }

    public void p(Cursor cursor, String[] strArr, int[] iArr) {
        this.f44498t = strArr;
        this.f44494p = iArr;
        q(cursor, strArr);
        super.b(cursor);
    }

    public a r() {
        return this.f44496r;
    }

    public int s() {
        return this.f44495q;
    }

    public b t() {
        return this.f44497s;
    }

    public void u(a aVar) {
        this.f44496r = aVar;
    }

    public void v(int i10) {
        this.f44495q = i10;
    }

    public void w(b bVar) {
        this.f44497s = bVar;
    }

    public void x(ImageView imageView, String str) {
        try {
            imageView.setImageResource(Integer.parseInt(str));
        } catch (NumberFormatException unused) {
            imageView.setImageURI(Uri.parse(str));
        }
    }

    public void y(TextView textView, String str) {
        textView.setText(str);
    }

    public d(Context context, int i10, Cursor cursor, String[] strArr, int[] iArr, int i11) {
        super(context, i10, cursor, i11);
        this.f44495q = -1;
        this.f44494p = iArr;
        this.f44498t = strArr;
        q(cursor, strArr);
    }
}