package net.time4j.format.expert;

import androidx.compose.material3.ob;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: ZoneLabels.java */
/* JADX INFO: loaded from: classes7.dex */
class l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f113714a;

    /* JADX INFO: compiled from: ZoneLabels.java */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final char f113715a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final b f113716b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final b f113717c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final b f113718d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final List<net.time4j.tz.k> f113719e;

        /* JADX INFO: Access modifiers changed from: private */
        public b j(net.time4j.tz.k kVar) {
            ArrayList arrayList = new ArrayList();
            List<net.time4j.tz.k> list = this.f113719e;
            if (list != null) {
                arrayList.addAll(list);
            }
            arrayList.add(kVar);
            return new b(this.f113715a, this.f113716b, this.f113717c, this.f113718d, arrayList);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public b k(b bVar) {
            return new b(this.f113715a, bVar, this.f113717c, this.f113718d, this.f113719e);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public b l(b bVar) {
            return new b(this.f113715a, this.f113716b, bVar, this.f113718d, this.f113719e);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public b m(b bVar) {
            return new b(this.f113715a, this.f113716b, this.f113717c, bVar, this.f113719e);
        }

        private b(char c10) {
            this(c10, null, null, null, null);
        }

        private b(char c10, b bVar, b bVar2, b bVar3, List<net.time4j.tz.k> list) {
            this.f113715a = c10;
            this.f113716b = bVar;
            this.f113717c = bVar2;
            this.f113718d = bVar3;
            this.f113719e = list;
        }
    }

    l0(b bVar) {
        this.f113714a = bVar;
    }

    private void a(b bVar, StringBuilder sb2, List<String> list) {
        if (bVar == null) {
            return;
        }
        a(bVar.f113716b, sb2, list);
        if (bVar.f113719e != null) {
            list.add(sb2.toString() + bVar.f113715a);
        }
        b bVar2 = bVar.f113717c;
        sb2.append(bVar.f113715a);
        a(bVar2, sb2, list);
        sb2.deleteCharAt(sb2.length() - 1);
        a(bVar.f113718d, sb2, list);
    }

    private static b c(b bVar, String str, int i10) {
        if (bVar == null) {
            return null;
        }
        char cCharAt = str.charAt(i10);
        return cCharAt < bVar.f113715a ? c(bVar.f113716b, str, i10) : cCharAt > bVar.f113715a ? c(bVar.f113718d, str, i10) : i10 < str.length() + (-1) ? c(bVar.f113717c, str, i10 + 1) : bVar;
    }

    static b d(b bVar, String str, net.time4j.tz.k kVar) {
        if (str.isEmpty()) {
            throw new IllegalArgumentException("Empty key cannot be inserted.");
        }
        if (kVar != null) {
            return e(bVar, str, kVar, 0);
        }
        throw new NullPointerException("Missing timezone id.");
    }

    private static b e(b bVar, String str, net.time4j.tz.k kVar, int i10) {
        char cCharAt = str.charAt(i10);
        if (bVar == null) {
            bVar = new b(cCharAt);
        }
        return cCharAt < bVar.f113715a ? bVar.k(e(bVar.f113716b, str, kVar, i10)) : cCharAt > bVar.f113715a ? bVar.m(e(bVar.f113718d, str, kVar, i10)) : i10 < str.length() + (-1) ? bVar.l(e(bVar.f113717c, str, kVar, i10 + 1)) : bVar.j(kVar);
    }

    List<net.time4j.tz.k> b(String str) {
        if (str.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        b bVarC = c(this.f113714a, str, 0);
        return bVarC == null ? Collections.EMPTY_LIST : Collections.unmodifiableList(bVarC.f113719e);
    }

    String f(CharSequence charSequence, int i10) {
        b bVar = this.f113714a;
        int length = charSequence.length();
        int i11 = i10;
        int i12 = i11;
        while (bVar != null && i11 < length) {
            char cCharAt = charSequence.charAt(i11);
            if (cCharAt < bVar.f113715a) {
                bVar = bVar.f113716b;
            } else if (cCharAt > bVar.f113715a) {
                bVar = bVar.f113718d;
            } else {
                i11++;
                if (bVar.f113719e != null) {
                    i12 = i11;
                }
                bVar = bVar.f113717c;
            }
        }
        return i10 >= i12 ? "" : charSequence.subSequence(i10, i12).toString();
    }

    public String toString() {
        ArrayList arrayList = new ArrayList();
        a(this.f113714a, new StringBuilder(), arrayList);
        StringBuilder sbA = ob.a("count=");
        sbA.append(arrayList.size());
        sbA.append(",labels={");
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            String str = (String) obj;
            sbA.append(str);
            sbA.append("=>");
            sbA.append(b(str));
            sbA.append(',');
        }
        sbA.deleteCharAt(sbA.length() - 1).append('}');
        return sbA.toString();
    }
}