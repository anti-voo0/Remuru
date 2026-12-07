package xa;

import android.content.Context;
import android.database.Cursor;
import android.provider.MediaStore;
import com.sand.common.Jsonable;
import com.sand.common.Jsoner;

/* JADX INFO: compiled from: SDVideo.java */
/* JADX INFO: loaded from: classes7.dex */
public class a extends Jsonable {
    public long date_add;
    public String df;
    public int duration;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    public long f119710id;
    public String name;
    public String orientation;
    public String path;
    public long size;

    public static a createById(Context context, long j10) {
        Cursor cursorQuery = context.getContentResolver().query(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, new String[]{"_id", "title", "date_added", "duration", "_size", "_data"}, "_id=?", new String[]{com.google.common.io.g.a(j10, "")}, null);
        a aVar = null;
        if (cursorQuery != null) {
            if (cursorQuery.moveToFirst()) {
                aVar = new a();
                aVar.f119710id = cursorQuery.getLong(0);
                aVar.name = cursorQuery.getString(1);
                aVar.date_add = cursorQuery.getLong(2);
                aVar.duration = cursorQuery.getInt(3);
                aVar.size = cursorQuery.getLong(4);
                aVar.path = cursorQuery.getString(5);
            }
            cursorQuery.close();
        }
        return aVar;
    }

    public static a createByPath(Context context, String str) {
        Cursor cursorQuery = context.getContentResolver().query(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, new String[]{"_id", "title", "date_added", "duration", "_size", "_data"}, "_data=? or _data=?", new String[]{str, str.startsWith("/mnt") ? str.substring(4) : "/mnt".concat(str)}, null);
        a aVar = null;
        if (cursorQuery != null) {
            if (cursorQuery.moveToFirst()) {
                aVar = new a();
                aVar.f119710id = cursorQuery.getLong(0);
                aVar.name = cursorQuery.getString(1);
                aVar.date_add = cursorQuery.getLong(2) * 1000;
                aVar.duration = cursorQuery.getInt(3);
                aVar.size = cursorQuery.getLong(4);
                aVar.path = cursorQuery.getString(5);
            }
            cursorQuery.close();
        }
        return aVar;
    }

    public String toJson() {
        return Jsoner.getInstance().toJson(this);
    }
}