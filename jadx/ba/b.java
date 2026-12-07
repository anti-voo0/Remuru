package ba;

import android.text.TextUtils;
import com.sand.common.BuildKey;
import com.sand.common.CreateKey;
import com.sand.common.GenerateKey;
import com.sand.common.Key;
import com.sand.common.KeyInterFace;
import com.sand.common.MakeKey;
import com.sand.common.SandPrivateCryptoHelper;
import java.util.ArrayList;

/* JADX INFO: compiled from: KeyGenerate.java */
/* JADX INFO: loaded from: classes6.dex */
public class b implements KeyInterFace {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static String f66611c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static String f66612d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ArrayList<Key> f66613a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ArrayList<Key> f66614b;

    public b() {
        ArrayList<Key> arrayList = new ArrayList<>();
        this.f66613a = arrayList;
        arrayList.add(new CreateKey());
        this.f66613a.add(new GenerateKey());
        this.f66613a.add(new BuildKey());
        this.f66613a.add(new MakeKey());
        ArrayList<Key> arrayList2 = new ArrayList<>();
        this.f66614b = arrayList2;
        arrayList2.add(new CreateKey());
        this.f66614b.add(new GenerateKey());
        this.f66614b.add(new BuildKey());
        this.f66614b.add(new MakeKey());
    }

    public void buildBizKey() throws Exception {
        StringBuilder sb2 = new StringBuilder();
        ArrayList<Key> arrayList = this.f66614b;
        int size = arrayList.size();
        int i10 = 0;
        int i11 = 0;
        while (i11 < size) {
            Key key = arrayList.get(i11);
            i11++;
            sb2.append(key.getBizKey());
            if (i10 < 3) {
                sb2.append(" ");
            }
            i10++;
        }
        f66612d = SandPrivateCryptoHelper.checksum(sb2.toString());
    }

    public void buildKey() throws Exception {
        StringBuilder sb2 = new StringBuilder();
        ArrayList<Key> arrayList = this.f66613a;
        int size = arrayList.size();
        int i10 = 0;
        int i11 = 0;
        while (i11 < size) {
            Key key = arrayList.get(i11);
            i11++;
            sb2.append(key.getKey());
            if (i10 < 3) {
                sb2.append(" ");
            }
            i10++;
        }
        f66611c = SandPrivateCryptoHelper.checksum(sb2.toString());
    }

    public String getBizKey() throws Exception {
        if (TextUtils.isEmpty(f66612d)) {
            buildBizKey();
        }
        return f66612d;
    }

    public String getKey() throws Exception {
        if (TextUtils.isEmpty(f66611c)) {
            buildKey();
        }
        return f66611c;
    }
}