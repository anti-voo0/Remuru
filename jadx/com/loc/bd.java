package com.loc;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

/* JADX INFO: compiled from: DB.java */
/* JADX INFO: loaded from: classes5.dex */
public final class bd extends SQLiteOpenHelper {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f91636b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f91637c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private az f91638a;

    public bd(Context context, String str, az azVar) {
        super(context, str, (SQLiteDatabase.CursorFactory) null, 1);
        this.f91638a = azVar;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        this.f91638a.a(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
    }
}