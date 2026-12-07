package androidx.cursoradapter.widget;

import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.FilterQueryProvider;
import android.widget.Filterable;
import androidx.annotation.c1;
import androidx.cursoradapter.widget.b;

/* JADX INFO: compiled from: CursorAdapter.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a extends BaseAdapter implements Filterable, b.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Deprecated
    public static final int f44476j = 1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f44477k = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @c1({c1.a.LIBRARY_GROUP})
    protected boolean f44478a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @c1({c1.a.LIBRARY_GROUP})
    protected boolean f44479b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @c1({c1.a.LIBRARY_GROUP})
    protected Cursor f44480c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @c1({c1.a.LIBRARY_GROUP})
    protected Context f44481d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @c1({c1.a.LIBRARY_GROUP})
    protected int f44482e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @c1({c1.a.LIBRARY_GROUP})
    protected C0377a f44483f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @c1({c1.a.LIBRARY_GROUP})
    protected DataSetObserver f44484g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @c1({c1.a.LIBRARY_GROUP})
    protected androidx.cursoradapter.widget.b f44485h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @c1({c1.a.LIBRARY_GROUP})
    protected FilterQueryProvider f44486i;

    /* JADX INFO: renamed from: androidx.cursoradapter.widget.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CursorAdapter.java */
    private class C0377a extends ContentObserver {
        C0377a() {
            super(new Handler());
        }

        @Override // android.database.ContentObserver
        public boolean deliverSelfNotifications() {
            return true;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z10) {
            a.this.k();
        }
    }

    /* JADX INFO: compiled from: CursorAdapter.java */
    private class b extends DataSetObserver {
        b() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            a aVar = a.this;
            aVar.f44478a = true;
            aVar.notifyDataSetChanged();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            a aVar = a.this;
            aVar.f44478a = false;
            aVar.notifyDataSetInvalidated();
        }
    }

    @Deprecated
    public a(Context context, Cursor cursor) {
        g(context, cursor, 1);
    }

    public CharSequence a(Cursor cursor) {
        return cursor == null ? "" : cursor.toString();
    }

    public void b(Cursor cursor) {
        Cursor cursorM = m(cursor);
        if (cursorM != null) {
            cursorM.close();
        }
    }

    @Override // androidx.cursoradapter.widget.b.a
    public Cursor c() {
        return this.f44480c;
    }

    public Cursor d(CharSequence charSequence) {
        FilterQueryProvider filterQueryProvider = this.f44486i;
        return filterQueryProvider != null ? filterQueryProvider.runQuery(charSequence) : this.f44480c;
    }

    public abstract void e(View view, Context context, Cursor cursor);

    public FilterQueryProvider f() {
        return this.f44486i;
    }

    void g(Context context, Cursor cursor, int i10) {
        if ((i10 & 1) == 1) {
            i10 |= 2;
            this.f44479b = true;
        } else {
            this.f44479b = false;
        }
        boolean z10 = cursor != null;
        this.f44480c = cursor;
        this.f44478a = z10;
        this.f44481d = context;
        this.f44482e = z10 ? cursor.getColumnIndexOrThrow("_id") : -1;
        if ((i10 & 2) == 2) {
            this.f44483f = new C0377a();
            this.f44484g = new b();
        } else {
            this.f44483f = null;
            this.f44484g = null;
        }
        if (z10) {
            C0377a c0377a = this.f44483f;
            if (c0377a != null) {
                cursor.registerContentObserver(c0377a);
            }
            DataSetObserver dataSetObserver = this.f44484g;
            if (dataSetObserver != null) {
                cursor.registerDataSetObserver(dataSetObserver);
            }
        }
    }

    @Override // android.widget.Adapter
    public int getCount() {
        Cursor cursor;
        if (!this.f44478a || (cursor = this.f44480c) == null) {
            return 0;
        }
        return cursor.getCount();
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i10, View view, ViewGroup viewGroup) {
        if (!this.f44478a) {
            return null;
        }
        this.f44480c.moveToPosition(i10);
        if (view == null) {
            view = i(this.f44481d, this.f44480c, viewGroup);
        }
        e(view, this.f44481d, this.f44480c);
        return view;
    }

    @Override // android.widget.Filterable
    public Filter getFilter() {
        if (this.f44485h == null) {
            this.f44485h = new androidx.cursoradapter.widget.b(this);
        }
        return this.f44485h;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i10) {
        Cursor cursor;
        if (!this.f44478a || (cursor = this.f44480c) == null) {
            return null;
        }
        cursor.moveToPosition(i10);
        return this.f44480c;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i10) {
        Cursor cursor;
        if (this.f44478a && (cursor = this.f44480c) != null && cursor.moveToPosition(i10)) {
            return this.f44480c.getLong(this.f44482e);
        }
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i10, View view, ViewGroup viewGroup) {
        if (!this.f44478a) {
            throw new IllegalStateException("this should only be called when the cursor is valid");
        }
        if (!this.f44480c.moveToPosition(i10)) {
            throw new IllegalStateException(android.support.v4.media.a.a("couldn't move cursor to position ", i10));
        }
        if (view == null) {
            view = j(this.f44481d, this.f44480c, viewGroup);
        }
        e(view, this.f44481d, this.f44480c);
        return view;
    }

    @Deprecated
    protected void h(Context context, Cursor cursor, boolean z10) {
        g(context, cursor, z10 ? 1 : 2);
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return true;
    }

    public View i(Context context, Cursor cursor, ViewGroup viewGroup) {
        return j(context, cursor, viewGroup);
    }

    public abstract View j(Context context, Cursor cursor, ViewGroup viewGroup);

    protected void k() {
        Cursor cursor;
        if (!this.f44479b || (cursor = this.f44480c) == null || cursor.isClosed()) {
            return;
        }
        this.f44478a = this.f44480c.requery();
    }

    public void l(FilterQueryProvider filterQueryProvider) {
        this.f44486i = filterQueryProvider;
    }

    public Cursor m(Cursor cursor) {
        Cursor cursor2 = this.f44480c;
        if (cursor == cursor2) {
            return null;
        }
        if (cursor2 != null) {
            C0377a c0377a = this.f44483f;
            if (c0377a != null) {
                cursor2.unregisterContentObserver(c0377a);
            }
            DataSetObserver dataSetObserver = this.f44484g;
            if (dataSetObserver != null) {
                cursor2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.f44480c = cursor;
        if (cursor == null) {
            this.f44482e = -1;
            this.f44478a = false;
            notifyDataSetInvalidated();
            return cursor2;
        }
        C0377a c0377a2 = this.f44483f;
        if (c0377a2 != null) {
            cursor.registerContentObserver(c0377a2);
        }
        DataSetObserver dataSetObserver2 = this.f44484g;
        if (dataSetObserver2 != null) {
            cursor.registerDataSetObserver(dataSetObserver2);
        }
        this.f44482e = cursor.getColumnIndexOrThrow("_id");
        this.f44478a = true;
        notifyDataSetChanged();
        return cursor2;
    }

    public a(Context context, Cursor cursor, boolean z10) {
        g(context, cursor, z10 ? 1 : 2);
    }

    public a(Context context, Cursor cursor, int i10) {
        g(context, cursor, i10);
    }
}