package androidx.media3.extractor.metadata.id3;

import androidx.annotation.q0;
import androidx.compose.foundation.text.modifiers.k0;
import androidx.media3.common.f1;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import com.google.common.base.j0;
import com.google.common.collect.k6;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: TextInformationFrame.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class n extends i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @q0
    public final String f55690b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Deprecated
    public final String f55691c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k6<String> f55692d;

    public n(String str, @q0 String str2, List<String> list) {
        super(str);
        j0.d(!list.isEmpty());
        this.f55690b = str2;
        k6<String> k6VarZ = k6.z(list);
        this.f55692d = k6VarZ;
        this.f55691c = k6VarZ.get(0);
    }

    private static List<Integer> d(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            if (str.length() >= 10) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(8, 10))));
                return arrayList;
            }
            if (str.length() >= 7) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
                return arrayList;
            }
            if (str.length() >= 4) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
            }
            return arrayList;
        } catch (NumberFormatException unused) {
            return new ArrayList();
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // androidx.media3.common.g1.a
    public void c(f1.b bVar) {
        String str = this.f55675a;
        str.getClass();
        byte b10 = -1;
        switch (str.hashCode()) {
            case 82815:
                if (str.equals("TAL")) {
                    b10 = 0;
                }
                break;
            case 82878:
                if (str.equals("TCM")) {
                    b10 = 1;
                }
                break;
            case 82897:
                if (str.equals("TDA")) {
                    b10 = 2;
                }
                break;
            case 83253:
                if (str.equals("TP1")) {
                    b10 = 3;
                }
                break;
            case 83254:
                if (str.equals("TP2")) {
                    b10 = 4;
                }
                break;
            case 83255:
                if (str.equals("TP3")) {
                    b10 = 5;
                }
                break;
            case 83341:
                if (str.equals("TRK")) {
                    b10 = 6;
                }
                break;
            case 83378:
                if (str.equals("TT2")) {
                    b10 = 7;
                }
                break;
            case 83536:
                if (str.equals("TXT")) {
                    b10 = 8;
                }
                break;
            case 83552:
                if (str.equals("TYE")) {
                    b10 = 9;
                }
                break;
            case 2567331:
                if (str.equals("TALB")) {
                    b10 = 10;
                }
                break;
            case 2569357:
                if (str.equals("TCOM")) {
                    b10 = com.google.common.base.c.f81822m;
                }
                break;
            case 2569358:
                if (str.equals("TCON")) {
                    b10 = com.google.common.base.c.f81823n;
                }
                break;
            case 2569891:
                if (str.equals("TDAT")) {
                    b10 = 13;
                }
                break;
            case 2570401:
                if (str.equals("TDRC")) {
                    b10 = com.google.common.base.c.f81825p;
                }
                break;
            case 2570410:
                if (str.equals("TDRL")) {
                    b10 = com.google.common.base.c.f81826q;
                }
                break;
            case 2571565:
                if (str.equals("TEXT")) {
                    b10 = com.google.common.base.c.f81827r;
                }
                break;
            case 2575251:
                if (str.equals("TIT2")) {
                    b10 = 17;
                }
                break;
            case 2581512:
                if (str.equals("TPE1")) {
                    b10 = com.google.common.base.c.f81830u;
                }
                break;
            case 2581513:
                if (str.equals("TPE2")) {
                    b10 = 19;
                }
                break;
            case 2581514:
                if (str.equals("TPE3")) {
                    b10 = com.google.common.base.c.f81833x;
                }
                break;
            case 2583398:
                if (str.equals("TRCK")) {
                    b10 = com.google.common.base.c.f81834y;
                }
                break;
            case 2590194:
                if (str.equals("TYER")) {
                    b10 = com.google.common.base.c.f81835z;
                }
                break;
        }
        try {
            switch (b10) {
                case 0:
                case 10:
                    bVar.R(this.f55692d.get(0));
                    break;
                case 1:
                case 11:
                    bVar.Y(this.f55692d.get(0));
                    break;
                case 2:
                case 13:
                    String str2 = this.f55692d.get(0);
                    int i10 = Integer.parseInt(str2.substring(2, 4));
                    int i11 = Integer.parseInt(str2.substring(0, 2));
                    bVar.m0(Integer.valueOf(i10));
                    bVar.l0(Integer.valueOf(i11));
                    break;
                case 3:
                case 18:
                    bVar.S(this.f55692d.get(0));
                    break;
                case 4:
                case 19:
                    bVar.Q(this.f55692d.get(0));
                    break;
                case 5:
                case 20:
                    bVar.Z(this.f55692d.get(0));
                    break;
                case 6:
                case 21:
                    String[] strArrZ2 = r1.z2(this.f55692d.get(0), "/");
                    int i12 = Integer.parseInt(strArrZ2[0]);
                    Integer numValueOf = strArrZ2.length > 1 ? Integer.valueOf(Integer.parseInt(strArrZ2[1])) : null;
                    bVar.x0(Integer.valueOf(i12));
                    bVar.w0(numValueOf);
                    break;
                case 7:
                case 17:
                    bVar.u0(this.f55692d.get(0));
                    break;
                case 8:
                case 16:
                    bVar.z0(this.f55692d.get(0));
                    break;
                case 9:
                case 22:
                    bVar.n0(Integer.valueOf(Integer.parseInt(this.f55692d.get(0))));
                    break;
                case 12:
                    Integer numH = com.google.common.primitives.l.H(this.f55692d.get(0), 10);
                    if (numH != null) {
                        String strA = j.a(numH.intValue());
                        if (strA != null) {
                            bVar.g0(strA);
                        }
                    } else {
                        bVar.g0(this.f55692d.get(0));
                    }
                    break;
                case 14:
                    ArrayList arrayList = (ArrayList) d(this.f55692d.get(0));
                    int size = arrayList.size();
                    if (size != 1) {
                        if (size != 2) {
                            if (size == 3) {
                                bVar.l0((Integer) arrayList.get(2));
                            }
                        }
                        bVar.m0((Integer) arrayList.get(1));
                    }
                    bVar.n0((Integer) arrayList.get(0));
                    break;
                case 15:
                    ArrayList arrayList2 = (ArrayList) d(this.f55692d.get(0));
                    int size2 = arrayList2.size();
                    if (size2 != 1) {
                        if (size2 != 2) {
                            if (size2 == 3) {
                                bVar.o0((Integer) arrayList2.get(2));
                            }
                        }
                        bVar.p0((Integer) arrayList2.get(1));
                    }
                    bVar.q0((Integer) arrayList2.get(0));
                    break;
            }
        } catch (NumberFormatException | StringIndexOutOfBoundsException unused) {
        }
    }

    public boolean equals(@q0 Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && n.class == obj.getClass()) {
            n nVar = (n) obj;
            if (Objects.equals(this.f55675a, nVar.f55675a) && Objects.equals(this.f55690b, nVar.f55690b) && this.f55692d.equals(nVar.f55692d)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iA = k0.a(this.f55675a, 527, 31);
        String str = this.f55690b;
        return this.f55692d.hashCode() + ((iA + (str != null ? str.hashCode() : 0)) * 31);
    }

    @Override // androidx.media3.extractor.metadata.id3.i
    public String toString() {
        return this.f55675a + ": description=" + this.f55690b + ": values=" + this.f55692d;
    }

    @y5.l(imports = {"com.google.common.collect.ImmutableList"}, replacement = "this(id, description, ImmutableList.of(value))")
    @Deprecated
    public n(String str, @q0 String str2, String str3) {
        this(str, str2, k6.J(str3));
    }
}