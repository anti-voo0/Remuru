package androidx.media3.database;

import android.database.sqlite.SQLiteDatabase;
import androidx.media3.common.util.h1;

/* JADX INFO: compiled from: DatabaseProvider.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public interface a {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final String f49759b0 = "ExoPlayer";

    SQLiteDatabase getReadableDatabase();

    SQLiteDatabase getWritableDatabase();
}