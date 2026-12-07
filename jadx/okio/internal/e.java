package okio.internal;

import androidx.camera.camera2.internal.q2;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.o;
import okio.s0;

/* JADX INFO: compiled from: Path.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\f\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0010\u0005\n\u0002\b\u001a\u001a\u0016\u0010\u0001\u001a\u0004\u0018\u00010\u0000*\u00020\u0000H\u0080\b¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\u00020\u0000H\u0080\b¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0003*\u00020\u0000H\u0080\b¢\u0006\u0004\b\b\u0010\u0006\u001a\u0013\u0010\n\u001a\u00020\t*\u00020\u0000H\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a\u0014\u0010\r\u001a\u00020\f*\u00020\u0000H\u0080\b¢\u0006\u0004\b\r\u0010\u000e\u001a\u0014\u0010\u000f\u001a\u00020\f*\u00020\u0000H\u0080\b¢\u0006\u0004\b\u000f\u0010\u000e\u001a\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u0010*\u00020\u0000H\u0080\b¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0014\u0010\u0013\u001a\u00020\u0007*\u00020\u0000H\u0080\b¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0014\u0010\u0015\u001a\u00020\u0004*\u00020\u0000H\u0080\b¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0016\u0010\u0017\u001a\u0004\u0018\u00010\u0000*\u00020\u0000H\u0080\b¢\u0006\u0004\b\u0017\u0010\u0002\u001a\u0013\u0010\u0018\u001a\u00020\f*\u00020\u0000H\u0002¢\u0006\u0004\b\u0018\u0010\u000e\u001a\u0014\u0010\u0019\u001a\u00020\f*\u00020\u0000H\u0080\b¢\u0006\u0004\b\u0019\u0010\u000e\u001a$\u0010\u001c\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\fH\u0080\b¢\u0006\u0004\b\u001c\u0010\u001d\u001a$\u0010\u001e\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\fH\u0080\b¢\u0006\u0004\b\u001e\u0010\u001f\u001a$\u0010!\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u001a\u001a\u00020 2\u0006\u0010\u001b\u001a\u00020\fH\u0080\b¢\u0006\u0004\b!\u0010\"\u001a#\u0010#\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\fH\u0000¢\u0006\u0004\b#\u0010$\u001a\u001c\u0010&\u001a\u00020\u0000*\u00020\u00002\u0006\u0010%\u001a\u00020\u0000H\u0080\b¢\u0006\u0004\b&\u0010'\u001a\u0014\u0010(\u001a\u00020\u0000*\u00020\u0000H\u0080\b¢\u0006\u0004\b(\u0010\u0002\u001a\u001c\u0010)\u001a\u00020\t*\u00020\u00002\u0006\u0010%\u001a\u00020\u0000H\u0080\b¢\u0006\u0004\b)\u0010*\u001a\u001e\u0010,\u001a\u00020\f*\u00020\u00002\b\u0010%\u001a\u0004\u0018\u00010+H\u0080\b¢\u0006\u0004\b,\u0010-\u001a\u0014\u0010.\u001a\u00020\t*\u00020\u0000H\u0080\b¢\u0006\u0004\b.\u0010\u000b\u001a\u0014\u0010/\u001a\u00020\u0004*\u00020\u0000H\u0080\b¢\u0006\u0004\b/\u0010\u0016\u001a\u001b\u00100\u001a\u00020\u0000*\u00020\u00042\u0006\u0010\u001b\u001a\u00020\fH\u0000¢\u0006\u0004\b0\u00101\u001a\u001b\u00102\u001a\u00020\u0000*\u00020 2\u0006\u0010\u001b\u001a\u00020\fH\u0000¢\u0006\u0004\b2\u00103\u001a\u0013\u00104\u001a\u00020\u0007*\u00020\u0004H\u0002¢\u0006\u0004\b4\u00105\u001a\u0013\u00107\u001a\u00020\u0007*\u000206H\u0002¢\u0006\u0004\b7\u00108\u001a\u001b\u0010:\u001a\u00020\f*\u00020 2\u0006\u00109\u001a\u00020\u0007H\u0002¢\u0006\u0004\b:\u0010;\"\u001a\u0010@\u001a\u00020\u00078\u0002X\u0083\u0004¢\u0006\f\n\u0004\b<\u0010=\u0012\u0004\b>\u0010?\"\u001a\u0010C\u001a\u00020\u00078\u0002X\u0083\u0004¢\u0006\f\n\u0004\bA\u0010=\u0012\u0004\bB\u0010?\"\u001a\u0010F\u001a\u00020\u00078\u0002X\u0083\u0004¢\u0006\f\n\u0004\bD\u0010=\u0012\u0004\bE\u0010?\"\u001a\u0010I\u001a\u00020\u00078\u0002X\u0083\u0004¢\u0006\f\n\u0004\bG\u0010=\u0012\u0004\bH\u0010?\"\u001a\u0010L\u001a\u00020\u00078\u0002X\u0083\u0004¢\u0006\f\n\u0004\bJ\u0010=\u0012\u0004\bK\u0010?\"\u0018\u0010N\u001a\u00020\t*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bM\u0010\u000b\"\u001a\u00109\u001a\u0004\u0018\u00010\u0007*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bO\u0010\u0014¨\u0006P"}, d2 = {"Lokio/s0;", "y", "(Lokio/s0;)Lokio/s0;", "", "", "z", "(Lokio/s0;)Ljava/util/List;", "Lokio/o;", "A", "", "M", "(Lokio/s0;)I", "", "m", "(Lokio/s0;)Z", "n", "", "D", "(Lokio/s0;)Ljava/lang/Character;", "q", "(Lokio/s0;)Lokio/o;", "p", "(Lokio/s0;)Ljava/lang/String;", "s", "L", "o", "child", "normalize", "u", "(Lokio/s0;Ljava/lang/String;Z)Lokio/s0;", "w", "(Lokio/s0;Lokio/o;Z)Lokio/s0;", "Lokio/l;", "v", "(Lokio/s0;Lokio/l;Z)Lokio/s0;", "x", "(Lokio/s0;Lokio/s0;Z)Lokio/s0;", "other", "t", "(Lokio/s0;Lokio/s0;)Lokio/s0;", "r", "j", "(Lokio/s0;Lokio/s0;)I", "", "k", "(Lokio/s0;Ljava/lang/Object;)Z", "l", "C", "B", "(Ljava/lang/String;Z)Lokio/s0;", "O", "(Lokio/l;Z)Lokio/s0;", "Q", "(Ljava/lang/String;)Lokio/o;", "", "P", "(B)Lokio/o;", "slash", "N", "(Lokio/l;Lokio/o;)Z", "a", "Lokio/o;", "J", "()V", "SLASH", "b", "F", "BACKSLASH", "c", "E", "ANY_SLASH", "d", "G", "DOT", "e", "H", "DOT_DOT", "I", "indexOfLastSlash", "K", "okio"}, k = 2, mv = {1, 9, 0}, xi = 48)
@JvmName(name = "-Path")
@SourceDebugExtension({"SMAP\nPath.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Path.kt\nokio/internal/-Path\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,411:1\n59#1,22:412\n209#1:438\n209#1:439\n1549#2:434\n1620#2,3:435\n*S KotlinDebug\n*F\n+ 1 Path.kt\nokio/internal/-Path\n*L\n53#1:412,22\n199#1:438\n204#1:439\n53#1:434\n53#1:435,3\n*E\n"})
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final okio.o f115805a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final okio.o f115806b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final okio.o f115807c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final okio.o f115808d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private static final okio.o f115809e;

    static {
        o.a aVar = okio.o.f115904d;
        f115805a = aVar.l("/");
        f115806b = aVar.l("\\");
        f115807c = aVar.l("/\\");
        f115808d = aVar.l(".");
        f115809e = aVar.l("..");
    }

    @qd.l
    public static final List<okio.o> A(@qd.l s0 s0Var) {
        Intrinsics.p(s0Var, "<this>");
        ArrayList arrayList = new ArrayList();
        int iM = M(s0Var);
        if (iM == -1) {
            iM = 0;
        } else if (iM < s0Var.h().s() && s0Var.h().G(iM) == 92) {
            iM++;
        }
        int iS = s0Var.h().s();
        int i10 = iM;
        while (iM < iS) {
            if (s0Var.h().G(iM) == 47 || s0Var.h().G(iM) == 92) {
                arrayList.add(s0Var.h().i0(i10, iM));
                i10 = iM + 1;
            }
            iM++;
        }
        if (i10 < s0Var.h().s()) {
            arrayList.add(s0Var.h().i0(i10, s0Var.h().s()));
        }
        return arrayList;
    }

    @qd.l
    public static final s0 B(@qd.l String str, boolean z10) {
        Intrinsics.p(str, "<this>");
        okio.l lVar = new okio.l();
        lVar.h1(str);
        return O(lVar, z10);
    }

    @qd.l
    public static final String C(@qd.l s0 s0Var) {
        Intrinsics.p(s0Var, "<this>");
        return s0Var.h().s0();
    }

    @qd.m
    public static final Character D(@qd.l s0 s0Var) {
        Intrinsics.p(s0Var, "<this>");
        if (okio.o.D(s0Var.h(), f115805a, 0, 2, null) != -1 || s0Var.h().s() < 2 || s0Var.h().G(1) != 58) {
            return null;
        }
        char cG = (char) s0Var.h().G(0);
        if (('a' > cG || cG >= '{') && ('A' > cG || cG >= '[')) {
            return null;
        }
        return Character.valueOf(cG);
    }

    private static /* synthetic */ void E() {
    }

    private static /* synthetic */ void F() {
    }

    private static /* synthetic */ void G() {
    }

    private static /* synthetic */ void H() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int I(s0 s0Var) {
        int iL = okio.o.L(s0Var.h(), f115805a, 0, 2, null);
        return iL != -1 ? iL : okio.o.L(s0Var.h(), f115806b, 0, 2, null);
    }

    private static /* synthetic */ void J() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final okio.o K(s0 s0Var) {
        okio.o oVarH = s0Var.h();
        okio.o oVar = f115805a;
        if (okio.o.D(oVarH, oVar, 0, 2, null) != -1) {
            return oVar;
        }
        okio.o oVarH2 = s0Var.h();
        okio.o oVar2 = f115806b;
        if (okio.o.D(oVarH2, oVar2, 0, 2, null) != -1) {
            return oVar2;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean L(s0 s0Var) {
        return s0Var.h().n(f115809e) && (s0Var.h().s() == 2 || s0Var.h().R(s0Var.h().s() + (-3), f115805a, 0, 1) || s0Var.h().R(s0Var.h().s() + (-3), f115806b, 0, 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int M(s0 s0Var) {
        if (s0Var.h().s() == 0) {
            return -1;
        }
        if (s0Var.h().G(0) == 47) {
            return 1;
        }
        if (s0Var.h().G(0) == 92) {
            if (s0Var.h().s() <= 2 || s0Var.h().G(1) != 92) {
                return 1;
            }
            int iA = s0Var.h().A(f115806b, 2);
            return iA == -1 ? s0Var.h().s() : iA;
        }
        if (s0Var.h().s() > 2 && s0Var.h().G(1) == 58 && s0Var.h().G(2) == 92) {
            char cG = (char) s0Var.h().G(0);
            if ('a' <= cG && cG < '{') {
                return 3;
            }
            if ('A' <= cG && cG < '[') {
                return 3;
            }
        }
        return -1;
    }

    private static final boolean N(okio.l lVar, okio.o oVar) {
        if (!Intrinsics.g(oVar, f115806b) || lVar.size() < 2 || lVar.y(1L) != 58) {
            return false;
        }
        char cY = (char) lVar.y(0L);
        if ('a' > cY || cY >= '{') {
            return 'A' <= cY && cY < '[';
        }
        return true;
    }

    @qd.l
    public static final s0 O(@qd.l okio.l lVar, boolean z10) throws EOFException {
        okio.o oVar;
        okio.o oVarC1;
        Intrinsics.p(lVar, "<this>");
        okio.l lVar2 = new okio.l();
        okio.o oVarP = null;
        int i10 = 0;
        while (true) {
            if (!lVar.Y0(0L, f115805a)) {
                oVar = f115806b;
                if (!lVar.Y0(0L, oVar)) {
                    break;
                }
            }
            byte b10 = lVar.readByte();
            if (oVarP == null) {
                oVarP = P(b10);
            }
            i10++;
        }
        boolean z11 = i10 >= 2 && Intrinsics.g(oVarP, oVar);
        if (z11) {
            Intrinsics.m(oVarP);
            lVar2.k0(oVarP);
            lVar2.k0(oVarP);
        } else if (i10 > 0) {
            Intrinsics.m(oVarP);
            lVar2.k0(oVarP);
        } else {
            long jP0 = lVar.P0(f115807c);
            if (oVarP == null) {
                oVarP = jP0 == -1 ? Q(s0.f115929c) : P(lVar.y(jP0));
            }
            if (N(lVar, oVarP)) {
                if (jP0 == 2) {
                    lVar2.m3(lVar, 3L);
                } else {
                    lVar2.m3(lVar, 2L);
                }
            }
        }
        boolean z12 = lVar2.size() > 0;
        ArrayList arrayList = new ArrayList();
        while (!lVar.c4()) {
            long jP02 = lVar.P0(f115807c);
            if (jP02 == -1) {
                oVarC1 = lVar.j2();
            } else {
                oVarC1 = lVar.C1(jP02);
                lVar.readByte();
            }
            okio.o oVar2 = f115809e;
            if (Intrinsics.g(oVarC1, oVar2)) {
                if (!z12 || !arrayList.isEmpty()) {
                    if (!z10 || (!z12 && (arrayList.isEmpty() || Intrinsics.g(CollectionsKt.u3(arrayList), oVar2)))) {
                        arrayList.add(oVarC1);
                    } else if (!z11 || arrayList.size() != 1) {
                        CollectionsKt.R0(arrayList);
                    }
                }
            } else if (!Intrinsics.g(oVarC1, f115808d) && !Intrinsics.g(oVarC1, okio.o.f115906f)) {
                arrayList.add(oVarC1);
            }
        }
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (i11 > 0) {
                lVar2.k0(oVarP);
            }
            lVar2.k0((okio.o) arrayList.get(i11));
        }
        if (lVar2.size() == 0) {
            lVar2.k0(f115808d);
        }
        return new s0(lVar2.j2());
    }

    private static final okio.o P(byte b10) {
        if (b10 == 47) {
            return f115805a;
        }
        if (b10 == 92) {
            return f115806b;
        }
        throw new IllegalArgumentException(android.support.v4.media.a.a("not a directory separator: ", b10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final okio.o Q(String str) {
        if (Intrinsics.g(str, "/")) {
            return f115805a;
        }
        if (Intrinsics.g(str, "\\")) {
            return f115806b;
        }
        throw new IllegalArgumentException(q2.a("not a directory separator: ", str));
    }

    public static final int j(@qd.l s0 s0Var, @qd.l s0 other) {
        Intrinsics.p(s0Var, "<this>");
        Intrinsics.p(other, "other");
        return s0Var.h().compareTo(other.h());
    }

    public static final boolean k(@qd.l s0 s0Var, @qd.m Object obj) {
        Intrinsics.p(s0Var, "<this>");
        return (obj instanceof s0) && Intrinsics.g(((s0) obj).h(), s0Var.h());
    }

    public static final int l(@qd.l s0 s0Var) {
        Intrinsics.p(s0Var, "<this>");
        return s0Var.h().hashCode();
    }

    public static final boolean m(@qd.l s0 s0Var) {
        Intrinsics.p(s0Var, "<this>");
        return M(s0Var) != -1;
    }

    public static final boolean n(@qd.l s0 s0Var) {
        Intrinsics.p(s0Var, "<this>");
        return M(s0Var) == -1;
    }

    public static final boolean o(@qd.l s0 s0Var) {
        Intrinsics.p(s0Var, "<this>");
        return M(s0Var) == s0Var.h().s();
    }

    @qd.l
    public static final String p(@qd.l s0 s0Var) {
        Intrinsics.p(s0Var, "<this>");
        return s0Var.o().s0();
    }

    @qd.l
    public static final okio.o q(@qd.l s0 s0Var) {
        Intrinsics.p(s0Var, "<this>");
        int I = I(s0Var);
        return I != -1 ? okio.o.j0(s0Var.h(), I + 1, 0, 2, null) : (s0Var.D() == null || s0Var.h().s() != 2) ? s0Var.h() : okio.o.f115906f;
    }

    @qd.l
    public static final s0 r(@qd.l s0 s0Var) {
        Intrinsics.p(s0Var, "<this>");
        s0.a aVar = s0.f115928b;
        String string = s0Var.toString();
        aVar.getClass();
        return B(string, true);
    }

    @qd.m
    public static final s0 s(@qd.l s0 s0Var) {
        Intrinsics.p(s0Var, "<this>");
        okio.o oVarH = s0Var.h();
        okio.o oVar = f115808d;
        if (!Intrinsics.g(oVarH, oVar) && !Intrinsics.g(s0Var.h(), f115805a)) {
            okio.o oVarH2 = s0Var.h();
            okio.o oVar2 = f115806b;
            if (!Intrinsics.g(oVarH2, oVar2) && !L(s0Var)) {
                int I = I(s0Var);
                if (I == 2 && s0Var.D() != null) {
                    if (s0Var.h().s() == 3) {
                        return null;
                    }
                    return new s0(okio.o.j0(s0Var.h(), 0, 3, 1, null));
                }
                if (I == 1 && s0Var.h().c0(oVar2)) {
                    return null;
                }
                if (I != -1 || s0Var.D() == null) {
                    return I == -1 ? new s0(oVar) : I == 0 ? new s0(okio.o.j0(s0Var.h(), 0, 1, 1, null)) : new s0(okio.o.j0(s0Var.h(), 0, I, 1, null));
                }
                if (s0Var.h().s() == 2) {
                    return null;
                }
                return new s0(okio.o.j0(s0Var.h(), 0, 2, 1, null));
            }
        }
        return null;
    }

    @qd.l
    public static final s0 t(@qd.l s0 s0Var, @qd.l s0 other) {
        Intrinsics.p(s0Var, "<this>");
        Intrinsics.p(other, "other");
        if (!Intrinsics.g(s0Var.i(), other.i())) {
            throw new IllegalArgumentException(("Paths of different roots cannot be relative to each other: " + s0Var + " and " + other).toString());
        }
        ArrayList arrayList = (ArrayList) s0Var.k();
        ArrayList arrayList2 = (ArrayList) other.k();
        int iMin = Math.min(arrayList.size(), arrayList2.size());
        int i10 = 0;
        while (i10 < iMin && Intrinsics.g(arrayList.get(i10), arrayList2.get(i10))) {
            i10++;
        }
        if (i10 == iMin && s0Var.h().s() == other.h().s()) {
            return s0.a.h(s0.f115928b, ".", false, 1, null);
        }
        if (arrayList2.subList(i10, arrayList2.size()).indexOf(f115809e) != -1) {
            throw new IllegalArgumentException(("Impossible relative path to resolve: " + s0Var + " and " + other).toString());
        }
        if (Intrinsics.g(other.h(), f115808d)) {
            return s0Var;
        }
        okio.l lVar = new okio.l();
        okio.o oVarK = K(other);
        if (oVarK == null && (oVarK = K(s0Var)) == null) {
            oVarK = Q(s0.f115929c);
        }
        int size = arrayList2.size();
        for (int i11 = i10; i11 < size; i11++) {
            lVar.k0(f115809e);
            lVar.k0(oVarK);
        }
        int size2 = arrayList.size();
        while (i10 < size2) {
            lVar.k0((okio.o) arrayList.get(i10));
            lVar.k0(oVarK);
            i10++;
        }
        return O(lVar, false);
    }

    @qd.l
    public static final s0 u(@qd.l s0 s0Var, @qd.l String child, boolean z10) {
        Intrinsics.p(s0Var, "<this>");
        Intrinsics.p(child, "child");
        okio.l lVar = new okio.l();
        lVar.h1(child);
        return x(s0Var, O(lVar, false), z10);
    }

    @qd.l
    public static final s0 v(@qd.l s0 s0Var, @qd.l okio.l child, boolean z10) {
        Intrinsics.p(s0Var, "<this>");
        Intrinsics.p(child, "child");
        return x(s0Var, O(child, false), z10);
    }

    @qd.l
    public static final s0 w(@qd.l s0 s0Var, @qd.l okio.o child, boolean z10) {
        Intrinsics.p(s0Var, "<this>");
        Intrinsics.p(child, "child");
        okio.l lVar = new okio.l();
        lVar.k0(child);
        return x(s0Var, O(lVar, false), z10);
    }

    @qd.l
    public static final s0 x(@qd.l s0 s0Var, @qd.l s0 child, boolean z10) {
        Intrinsics.p(s0Var, "<this>");
        Intrinsics.p(child, "child");
        if (child.l() || child.D() != null) {
            return child;
        }
        okio.o oVarK = K(s0Var);
        if (oVarK == null && (oVarK = K(child)) == null) {
            oVarK = Q(s0.f115929c);
        }
        okio.l lVar = new okio.l();
        lVar.k0(s0Var.h());
        if (lVar.size() > 0) {
            lVar.k0(oVarK);
        }
        lVar.k0(child.h());
        return O(lVar, z10);
    }

    @qd.m
    public static final s0 y(@qd.l s0 s0Var) {
        Intrinsics.p(s0Var, "<this>");
        int iM = M(s0Var);
        if (iM == -1) {
            return null;
        }
        return new s0(s0Var.h().i0(0, iM));
    }

    @qd.l
    public static final List<String> z(@qd.l s0 s0Var) {
        Intrinsics.p(s0Var, "<this>");
        ArrayList arrayList = new ArrayList();
        int iM = M(s0Var);
        int i10 = 0;
        if (iM == -1) {
            iM = 0;
        } else if (iM < s0Var.h().s() && s0Var.h().G(iM) == 92) {
            iM++;
        }
        int iS = s0Var.h().s();
        int i11 = iM;
        while (iM < iS) {
            if (s0Var.h().G(iM) == 47 || s0Var.h().G(iM) == 92) {
                arrayList.add(s0Var.h().i0(i11, iM));
                i11 = iM + 1;
            }
            iM++;
        }
        if (i11 < s0Var.h().s()) {
            arrayList.add(s0Var.h().i0(i11, s0Var.h().s()));
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.d0(arrayList, 10));
        int size = arrayList.size();
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            arrayList2.add(((okio.o) obj).s0());
        }
        return arrayList2;
    }
}