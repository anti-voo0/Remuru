package androidx.media3.datasource.cache;

import android.database.sqlite.SQLiteDatabase;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class j {
    public static void a(StringBuilder sb2, String str, String str2, SQLiteDatabase sQLiteDatabase) {
        sb2.append(str);
        sb2.append(str2);
        sQLiteDatabase.execSQL(sb2.toString());
    }
}