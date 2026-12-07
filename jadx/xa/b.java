package xa;

import android.annotation.TargetApi;
import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.media.MediaPlayer;
import android.net.Uri;
import android.provider.MediaStore;
import com.sand.common.Jsonable;
import com.sand.common.Jsoner;
import com.sand.common.SandDateFormator;
import java.io.File;
import java.util.ArrayList;

/* JADX INFO: compiled from: SDVideoList.java */
/* JADX INFO: loaded from: classes7.dex */
public class b extends Jsonable {
    public String dir;
    public int inc;
    public ArrayList<xa.a> list = new ArrayList<>();
    public int offset;
    public int order;
    public int pcount;

    /* JADX INFO: compiled from: SDVideoList.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final int f119711a = 1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final int f119712b = 2;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f119713c = 3;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final int f119714d = 4;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f119715e = 2;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int f119716f = 1;

        @TargetApi(10)
        private static b a(Context context, String str, String[] strArr, String str2, int i10, int i11) {
            int i12;
            Cursor cursor;
            b bVar = new b();
            Cursor cursorQuery = context.getContentResolver().query(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, new String[]{"_id", "_data", "title", "_size", "date_added", "duration"}, str, strArr, str2);
            if (cursorQuery != null) {
                if (cursorQuery.moveToFirst() && cursorQuery.move(i11)) {
                    int columnIndex = cursorQuery.getColumnIndex("_id");
                    int columnIndex2 = cursorQuery.getColumnIndex("_data");
                    int columnIndex3 = cursorQuery.getColumnIndex("title");
                    int columnIndex4 = cursorQuery.getColumnIndex("_size");
                    int columnIndex5 = cursorQuery.getColumnIndex("date_added");
                    int columnIndex6 = cursorQuery.getColumnIndex("duration");
                    SandDateFormator sandDateFormator = SandDateFormator.getInstance(context);
                    int i13 = 0;
                    while (true) {
                        xa.a aVar = new xa.a();
                        aVar.f119710id = cursorQuery.getLong(columnIndex);
                        aVar.size = cursorQuery.getLong(columnIndex4);
                        aVar.date_add = cursorQuery.getLong(columnIndex5) * 1000;
                        aVar.duration = cursorQuery.getInt(columnIndex6);
                        aVar.name = cursorQuery.getString(columnIndex3);
                        aVar.path = cursorQuery.getString(columnIndex2);
                        if (new File(aVar.path).exists()) {
                            cursor = cursorQuery;
                            aVar.df = sandDateFormator.format(aVar.date_add);
                            if (aVar.duration == 0) {
                                try {
                                    MediaPlayer mediaPlayer = new MediaPlayer();
                                    mediaPlayer.setDataSource(aVar.path);
                                    mediaPlayer.prepare();
                                    aVar.duration = mediaPlayer.getDuration();
                                    mediaPlayer.release();
                                } catch (Exception unused) {
                                    aVar.duration = 0;
                                }
                                aVar.orientation = "0";
                                bVar.list.add(aVar);
                                i13++;
                            } else {
                                aVar.orientation = "0";
                                bVar.list.add(aVar);
                                i13++;
                            }
                        } else {
                            ContentResolver contentResolver = context.getContentResolver();
                            Uri uri = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                            StringBuilder sb2 = new StringBuilder("_id=");
                            cursor = cursorQuery;
                            sb2.append(aVar.f119710id);
                            contentResolver.delete(uri, sb2.toString(), null);
                        }
                        if (!cursor.moveToNext() || i13 >= i10) {
                            break;
                        }
                        cursorQuery = cursor;
                    }
                    i12 = i13;
                } else {
                    cursor = cursorQuery;
                    i12 = 0;
                }
                cursor.close();
            } else {
                i12 = 0;
            }
            bVar.offset = i11;
            bVar.pcount = i12;
            return bVar;
        }

        public static b b(Context context, int i10, int i11, int i12, int i13) {
            b bVarA = a(context, "_data like '%/DCIM/%' and _size > 0", null, d(i12, i13), i11, i10);
            bVarA.dir = wa.a.g();
            bVarA.order = i12;
            bVarA.inc = i13;
            return bVarA;
        }

        public static b c(Context context, int i10, int i11, int i12, int i13) {
            b bVarA = a(context, "_data not like '%/DCIM/%' and _size > 0", null, d(i12, i13), i11, i10);
            bVarA.dir = wa.a.h();
            bVarA.order = i12;
            bVarA.inc = i13;
            return bVarA;
        }

        private static String d(int i10, int i11) {
            return (i10 != 2 ? i10 != 3 ? i10 != 4 ? "title COLLATE LOCALIZED " : "date_added" : "duration" : "_size").concat(i11 == 2 ? " desc " : " asc ");
        }
    }

    public String toJson() {
        return Jsoner.getInstance().toJson(this);
    }
}