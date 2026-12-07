package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: TextFormatEscaper.java */
/* JADX INFO: loaded from: classes2.dex */
final class b4 {

    /* JADX INFO: compiled from: TextFormatEscaper.java */
    static class a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ w f44820a;

        a(w wVar) {
            this.f44820a = wVar;
        }

        @Override // androidx.datastore.preferences.protobuf.b4.c
        public byte a(int i10) {
            return this.f44820a.i(i10);
        }

        @Override // androidx.datastore.preferences.protobuf.b4.c
        public int size() {
            return this.f44820a.size();
        }
    }

    /* JADX INFO: compiled from: TextFormatEscaper.java */
    static class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ byte[] f44821a;

        b(byte[] bArr) {
            this.f44821a = bArr;
        }

        @Override // androidx.datastore.preferences.protobuf.b4.c
        public byte a(int i10) {
            return this.f44821a[i10];
        }

        @Override // androidx.datastore.preferences.protobuf.b4.c
        public int size() {
            return this.f44821a.length;
        }
    }

    /* JADX INFO: compiled from: TextFormatEscaper.java */
    private interface c {
        byte a(int i10);

        int size();
    }

    private b4() {
    }

    static String a(w wVar) {
        return b(new a(wVar));
    }

    static String b(c cVar) {
        StringBuilder sb2 = new StringBuilder(cVar.size());
        for (int i10 = 0; i10 < cVar.size(); i10++) {
            byte bA = cVar.a(i10);
            if (bA == 34) {
                sb2.append("\\\"");
            } else if (bA == 39) {
                sb2.append("\\'");
            } else if (bA != 92) {
                switch (bA) {
                    case 7:
                        sb2.append("\\a");
                        break;
                    case 8:
                        sb2.append("\\b");
                        break;
                    case 9:
                        sb2.append("\\t");
                        break;
                    case 10:
                        sb2.append("\\n");
                        break;
                    case 11:
                        sb2.append("\\v");
                        break;
                    case 12:
                        sb2.append("\\f");
                        break;
                    case 13:
                        sb2.append("\\r");
                        break;
                    default:
                        if (bA < 32 || bA > 126) {
                            sb2.append(org.apache.commons.io.m.f116259c);
                            sb2.append((char) (((bA >>> 6) & 3) + 48));
                            sb2.append((char) (((bA >>> 3) & 7) + 48));
                            sb2.append((char) ((bA & 7) + 48));
                        } else {
                            sb2.append((char) bA);
                        }
                        break;
                }
            } else {
                sb2.append("\\\\");
            }
        }
        return sb2.toString();
    }

    static String c(byte[] bArr) {
        return b(new b(bArr));
    }

    static String d(String str) {
        return str.replace("\\", "\\\\").replace("\"", "\\\"");
    }

    static String e(String str) {
        return a(w.z(str));
    }
}