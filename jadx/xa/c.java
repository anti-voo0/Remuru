package xa;

import android.content.Context;
import android.database.Cursor;
import android.provider.MediaStore;
import com.sand.common.Jsonable;
import com.sand.common.Jsoner;
import com.sand.common.SandDateFormator;
import java.util.ArrayList;

/* JADX INFO: compiled from: SDVideoSearch.java */
/* JADX INFO: loaded from: classes7.dex */
public class c extends Jsonable {
    public String dir;
    public int inc;
    public ArrayList<xa.a> list = new ArrayList<>();
    public int offset;
    public int order;
    public int pcount;

    /* JADX INFO: compiled from: SDVideoSearch.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final int f119717a = 1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final int f119718b = 2;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f119719c = 3;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final int f119720d = 4;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f119721e = 2;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int f119722f = 1;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final int f119723g = 1;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final int f119724h = 2;

        public static c a(Context context, String str, int i10, int i11, int i12, int i13, int i14) {
            c cVar = new c();
            Cursor cursorQuery = context.getContentResolver().query(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, new String[]{"_id", "_data", "title", "_size", "date_added", "duration"}, (i10 == 1 ? "_data like '%/DCIM/%'" : "_data not like '%/DCIM/%' ") + " and title like '%" + str + "%' ", null, b(i13, i14));
            int i15 = 0;
            if (cursorQuery != null) {
                if (cursorQuery.moveToFirst() && cursorQuery.move(i11)) {
                    int columnIndex = cursorQuery.getColumnIndex("_id");
                    int columnIndex2 = cursorQuery.getColumnIndex("_data");
                    int columnIndex3 = cursorQuery.getColumnIndex("title");
                    int columnIndex4 = cursorQuery.getColumnIndex("_size");
                    int columnIndex5 = cursorQuery.getColumnIndex("date_added");
                    int columnIndex6 = cursorQuery.getColumnIndex("duration");
                    SandDateFormator sandDateFormator = SandDateFormator.getInstance(context);
                    do {
                        xa.a aVar = new xa.a();
                        aVar.f119710id = cursorQuery.getLong(columnIndex);
                        aVar.size = cursorQuery.getLong(columnIndex4);
                        aVar.date_add = cursorQuery.getLong(columnIndex5) * 1000;
                        aVar.duration = cursorQuery.getInt(columnIndex6);
                        aVar.name = cursorQuery.getString(columnIndex3);
                        aVar.path = cursorQuery.getString(columnIndex2);
                        aVar.df = sandDateFormator.format(aVar.date_add);
                        cVar.list.add(aVar);
                        i15++;
                        if (!cursorQuery.moveToNext()) {
                            break;
                        }
                    } while (i15 < i12);
                }
                cursorQuery.close();
            }
            cVar.offset = i11;
            cVar.pcount = i15;
            cVar.order = i13;
            cVar.inc = i14;
            return cVar;
        }

        private static String b(int i10, int i11) {
            return (i10 != 2 ? i10 != 3 ? i10 != 4 ? "title COLLATE LOCALIZED " : "date_added" : "duration" : "_size").concat(i11 == 2 ? " desc " : " asc ");
        }
    }

    public String toJson() {
        return Jsoner.getInstance().toJson(this);
    }
}