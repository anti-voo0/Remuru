package androidx.media3.database;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import androidx.media3.common.util.h1;

/* JADX INFO: compiled from: DefaultDatabaseProvider.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class b implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SQLiteOpenHelper f49760a;

    public b(SQLiteOpenHelper sQLiteOpenHelper) {
        this.f49760a = sQLiteOpenHelper;
    }

    @Override // androidx.media3.database.a
    public SQLiteDatabase getReadableDatabase() {
        return this.f49760a.getReadableDatabase();
    }

    @Override // androidx.media3.database.a
    public SQLiteDatabase getWritableDatabase() {
        return this.f49760a.getWritableDatabase();
    }
}