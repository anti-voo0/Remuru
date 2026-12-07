package xa;

import com.google.gson.Gson;
import com.sand.common.Jsonable;
import com.sand.common.Jsoner;
import java.util.ArrayList;

/* JADX INFO: compiled from: VideoParams.java */
/* JADX INFO: loaded from: classes7.dex */
public class g extends Jsonable {
    public static final int MODE_SELECTED = 1;
    public static final int MODE_UNSELECTED = 0;
    public static final int WHICH_CAMERA = 1;
    public static final int WHICH_OTHER = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f119737m = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ArrayList<Long> f119736l = new ArrayList<>();
    public int wh = -1;

    public static g fromJson(String str) {
        return (g) new Gson().fromJson(str, g.class);
    }

    public String getIdListString() {
        ArrayList<Long> arrayList = this.f119736l;
        if (arrayList == null) {
            return null;
        }
        if (arrayList.isEmpty()) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        ArrayList<Long> arrayList2 = this.f119736l;
        int size = arrayList2.size();
        int i10 = 0;
        while (i10 < size) {
            Long l10 = arrayList2.get(i10);
            i10++;
            stringBuffer.append(l10);
            stringBuffer.append(",");
        }
        if (stringBuffer.lastIndexOf(",") == stringBuffer.length() - 1) {
            stringBuffer.deleteCharAt(stringBuffer.length() - 1);
        }
        return stringBuffer.toString();
    }

    public String toJson() {
        return Jsoner.getInstance().toJson(this);
    }
}