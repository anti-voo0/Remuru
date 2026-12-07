package androidx.cursoradapter.widget;

import android.content.Context;
import android.database.Cursor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: ResourceCursorAdapter.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class c extends a {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f44490l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f44491m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private LayoutInflater f44492n;

    @Deprecated
    public c(Context context, int i10, Cursor cursor) {
        super(context, cursor);
        this.f44491m = i10;
        this.f44490l = i10;
        this.f44492n = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    @Override // androidx.cursoradapter.widget.a
    public View i(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.f44492n.inflate(this.f44491m, viewGroup, false);
    }

    @Override // androidx.cursoradapter.widget.a
    public View j(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.f44492n.inflate(this.f44490l, viewGroup, false);
    }

    public void n(int i10) {
        this.f44491m = i10;
    }

    public void o(int i10) {
        this.f44490l = i10;
    }

    @Deprecated
    public c(Context context, int i10, Cursor cursor, boolean z10) {
        super(context, cursor, z10);
        this.f44491m = i10;
        this.f44490l = i10;
        this.f44492n = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    public c(Context context, int i10, Cursor cursor, int i11) {
        super(context, cursor, i11);
        this.f44491m = i10;
        this.f44490l = i10;
        this.f44492n = (LayoutInflater) context.getSystemService("layout_inflater");
    }
}