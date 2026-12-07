package xa;

import android.content.Context;
import android.database.Cursor;
import android.provider.MediaStore;
import com.sand.common.Jsonable;
import com.sand.common.Jsoner;

/* JADX INFO: compiled from: SDVideoSummary.java */
/* JADX INFO: loaded from: classes7.dex */
public class d extends Jsonable {
    public int in_camera;
    public long in_camera_size;
    public int in_others;
    public long in_others_size;

    /* JADX INFO: compiled from: SDVideoSummary.java */
    public static class a {
        public static d a(Context context) {
            d dVar = new d();
            long[] jArrC = c(context, "_data not like '%/DCIM/%'");
            dVar.in_others = (int) jArrC[0];
            dVar.in_others_size = jArrC[1];
            long[] jArrC2 = c(context, "_data like '%/DCIM/%'");
            dVar.in_camera = (int) jArrC2[0];
            dVar.in_camera_size = jArrC2[1];
            return dVar;
        }

        private static int b(Context context, String str) {
            Cursor cursorQuery = context.getContentResolver().query(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, new String[]{"_id"}, str, null, null);
            if (cursorQuery != null) {
                count = cursorQuery.moveToFirst() ? cursorQuery.getCount() : 0;
                cursorQuery.close();
            }
            return count;
        }

        private static long[] c(Context context, String str) {
            int count;
            Cursor cursorQuery = context.getContentResolver().query(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, new String[]{"_id", "_size"}, str, null, null);
            long j10 = 0;
            if (cursorQuery == null || !cursorQuery.moveToFirst()) {
                count = 0;
            } else {
                count = cursorQuery.getCount();
                do {
                    j10 += cursorQuery.getLong(cursorQuery.getColumnIndex("_size"));
                } while (cursorQuery.moveToNext());
                cursorQuery.close();
            }
            return new long[]{count, j10};
        }
    }

    public String toJson() {
        return Jsoner.getInstance().toJson(this);
    }
}