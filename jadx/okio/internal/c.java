package okio.internal;

import androidx.collection.j0;
import androidx.compose.runtime.tooling.f0;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import okio.j1;

/* JADX INFO: compiled from: ByteString.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0005\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\f\n\u0002\b\u0006\n\u0002\u0010\u0019\n\u0002\b\b\u001a\u0014\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0080\b¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0014\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\u0080\b¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0014\u0010\u0005\u001a\u00020\u0001*\u00020\u0000H\u0080\b¢\u0006\u0004\b\u0005\u0010\u0003\u001a\u0014\u0010\u0006\u001a\u00020\u0001*\u00020\u0000H\u0080\b¢\u0006\u0004\b\u0006\u0010\u0003\u001a\u0014\u0010\u0007\u001a\u00020\u0000*\u00020\u0000H\u0080\b¢\u0006\u0004\b\u0007\u0010\b\u001a\u0014\u0010\t\u001a\u00020\u0000*\u00020\u0000H\u0080\b¢\u0006\u0004\b\t\u0010\b\u001a$\u0010\r\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0080\b¢\u0006\u0004\b\r\u0010\u000e\u001a\u001c\u0010\u0011\u001a\u00020\u0010*\u00020\u00002\u0006\u0010\u000f\u001a\u00020\nH\u0080\b¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0014\u0010\u0013\u001a\u00020\n*\u00020\u0000H\u0080\b¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0014\u0010\u0016\u001a\u00020\u0015*\u00020\u0000H\u0080\b¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0014\u0010\u0018\u001a\u00020\u0015*\u00020\u0000H\u0080\b¢\u0006\u0004\b\u0018\u0010\u0017\u001a4\u0010\u001e\u001a\u00020\u001d*\u00020\u00002\u0006\u0010\u0019\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\nH\u0080\b¢\u0006\u0004\b\u001e\u0010\u001f\u001a4\u0010 \u001a\u00020\u001d*\u00020\u00002\u0006\u0010\u0019\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\nH\u0080\b¢\u0006\u0004\b \u0010!\u001a4\u0010%\u001a\u00020$*\u00020\u00002\u0006\u0010\u0019\u001a\u00020\n2\u0006\u0010\"\u001a\u00020\u00152\u0006\u0010#\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\nH\u0080\b¢\u0006\u0004\b%\u0010&\u001a\u001c\u0010(\u001a\u00020\u001d*\u00020\u00002\u0006\u0010'\u001a\u00020\u0000H\u0080\b¢\u0006\u0004\b(\u0010)\u001a\u001c\u0010*\u001a\u00020\u001d*\u00020\u00002\u0006\u0010'\u001a\u00020\u0015H\u0080\b¢\u0006\u0004\b*\u0010+\u001a\u001c\u0010-\u001a\u00020\u001d*\u00020\u00002\u0006\u0010,\u001a\u00020\u0000H\u0080\b¢\u0006\u0004\b-\u0010)\u001a\u001c\u0010.\u001a\u00020\u001d*\u00020\u00002\u0006\u0010,\u001a\u00020\u0015H\u0080\b¢\u0006\u0004\b.\u0010+\u001a$\u00100\u001a\u00020\n*\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u00152\u0006\u0010/\u001a\u00020\nH\u0080\b¢\u0006\u0004\b0\u00101\u001a$\u00102\u001a\u00020\n*\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u00002\u0006\u0010/\u001a\u00020\nH\u0080\b¢\u0006\u0004\b2\u00103\u001a$\u00104\u001a\u00020\n*\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u00152\u0006\u0010/\u001a\u00020\nH\u0080\b¢\u0006\u0004\b4\u00101\u001a\u001e\u00106\u001a\u00020\u001d*\u00020\u00002\b\u0010\u001a\u001a\u0004\u0018\u000105H\u0080\b¢\u0006\u0004\b6\u00107\u001a\u0014\u00108\u001a\u00020\n*\u00020\u0000H\u0080\b¢\u0006\u0004\b8\u0010\u0014\u001a\u001c\u00109\u001a\u00020\n*\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u0000H\u0080\b¢\u0006\u0004\b9\u0010:\u001a\u0018\u0010<\u001a\u00020\u00002\u0006\u0010;\u001a\u00020\u0015H\u0080\b¢\u0006\u0004\b<\u0010=\u001a$\u0010>\u001a\u00020\u0000*\u00020\u00152\u0006\u0010\u0019\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\nH\u0080\b¢\u0006\u0004\b>\u0010?\u001a\u0014\u0010@\u001a\u00020\u0000*\u00020\u0001H\u0080\b¢\u0006\u0004\b@\u0010A\u001a\u0016\u0010B\u001a\u0004\u0018\u00010\u0000*\u00020\u0001H\u0080\b¢\u0006\u0004\bB\u0010A\u001a\u0014\u0010C\u001a\u00020\u0000*\u00020\u0001H\u0080\b¢\u0006\u0004\bC\u0010A\u001a+\u0010F\u001a\u00020$*\u00020\u00002\u0006\u0010E\u001a\u00020D2\u0006\u0010\u0019\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\nH\u0000¢\u0006\u0004\bF\u0010G\u001a\u0017\u0010J\u001a\u00020\n2\u0006\u0010I\u001a\u00020HH\u0002¢\u0006\u0004\bJ\u0010K\u001a\u0014\u0010L\u001a\u00020\u0001*\u00020\u0000H\u0080\b¢\u0006\u0004\bL\u0010\u0003\u001a\u001f\u0010I\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u00152\u0006\u0010M\u001a\u00020\nH\u0002¢\u0006\u0004\bI\u0010N\" \u0010V\u001a\u00020O8\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\bP\u0010Q\u0012\u0004\bT\u0010U\u001a\u0004\bR\u0010S¨\u0006W"}, d2 = {"Lokio/o;", "", "G", "(Lokio/o;)Ljava/lang/String;", "d", "e", "q", "B", "(Lokio/o;)Lokio/o;", "C", "", "beginIndex", "endIndex", "A", "(Lokio/o;II)Lokio/o;", "pos", "", "n", "(Lokio/o;I)B", "o", "(Lokio/o;)I", "", "D", "(Lokio/o;)[B", "s", "offset", "other", "otherOffset", "byteCount", "", "w", "(Lokio/o;ILokio/o;II)Z", "x", "(Lokio/o;I[BII)Z", "target", "targetOffset", "", "g", "(Lokio/o;I[BII)V", "prefix", "y", "(Lokio/o;Lokio/o;)Z", "z", "(Lokio/o;[B)Z", "suffix", "k", "l", "fromIndex", "r", "(Lokio/o;[BI)I", "t", "(Lokio/o;Lokio/o;I)I", "u", "", "m", "(Lokio/o;Ljava/lang/Object;)Z", "p", "f", "(Lokio/o;Lokio/o;)I", "data", "v", "([B)Lokio/o;", "E", "([BII)Lokio/o;", "j", "(Ljava/lang/String;)Lokio/o;", "h", "i", "Lokio/l;", "buffer", "H", "(Lokio/o;Lokio/l;II)V", "", "c", "I", "(C)I", "F", "codePointCount", "([BI)I", "", "a", "[C", "J", "()[C", "K", "()V", "HEX_DIGIT_CHARS", "okio"}, k = 2, mv = {1, 9, 0}, xi = 48)
@JvmName(name = "-ByteString")
@SourceDebugExtension({"SMAP\nByteString.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ByteString.kt\nokio/internal/-ByteString\n+ 2 Util.kt\nokio/-SegmentedByteString\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Utf8.kt\nokio/Utf8\n*L\n1#1,363:1\n131#1,2:369\n133#1,9:372\n68#2:364\n74#2:365\n74#2:367\n74#2:368\n68#2:396\n74#2:408\n1#3:366\n1#3:371\n212#4,7:381\n122#4:388\n219#4,5:389\n122#4:394\n226#4:395\n228#4:397\n397#4,2:398\n122#4:400\n400#4,6:401\n127#4:407\n406#4:409\n122#4:410\n407#4,13:411\n122#4:424\n422#4:425\n122#4:426\n425#4:427\n230#4,3:428\n440#4,3:431\n122#4:434\n443#4:435\n127#4:436\n446#4,10:437\n127#4:447\n456#4:448\n122#4:449\n457#4,4:450\n127#4:454\n461#4:455\n122#4:456\n462#4,14:457\n122#4:471\n477#4,2:472\n122#4:474\n481#4:475\n122#4:476\n484#4:477\n234#4,3:478\n500#4,3:481\n122#4:484\n503#4:485\n127#4:486\n506#4,2:487\n127#4:489\n510#4,10:490\n127#4:500\n520#4:501\n122#4:502\n521#4,4:503\n127#4:507\n525#4:508\n122#4:509\n526#4,4:510\n127#4:514\n530#4:515\n122#4:516\n531#4,15:517\n122#4:532\n547#4,2:533\n122#4:535\n550#4,2:536\n122#4:538\n554#4:539\n122#4:540\n557#4:541\n241#4:542\n122#4:543\n242#4,5:544\n*S KotlinDebug\n*F\n+ 1 ByteString.kt\nokio/internal/-ByteString\n*L\n329#1:369,2\n329#1:372,9\n67#1:364\n68#1:365\n258#1:367\n259#1:368\n348#1:396\n348#1:408\n329#1:371\n348#1:381,7\n353#1:388\n348#1:389,5\n353#1:394\n348#1:395\n348#1:397\n348#1:398,2\n353#1:400\n348#1:401,6\n348#1:407\n348#1:409\n353#1:410\n348#1:411,13\n353#1:424\n348#1:425\n353#1:426\n348#1:427\n348#1:428,3\n348#1:431,3\n353#1:434\n348#1:435\n348#1:436\n348#1:437,10\n348#1:447\n348#1:448\n353#1:449\n348#1:450,4\n348#1:454\n348#1:455\n353#1:456\n348#1:457,14\n353#1:471\n348#1:472,2\n353#1:474\n348#1:475\n353#1:476\n348#1:477\n348#1:478,3\n348#1:481,3\n353#1:484\n348#1:485\n348#1:486\n348#1:487,2\n348#1:489\n348#1:490,10\n348#1:500\n348#1:501\n353#1:502\n348#1:503,4\n348#1:507\n348#1:508\n353#1:509\n348#1:510,4\n348#1:514\n348#1:515\n353#1:516\n348#1:517,15\n353#1:532\n348#1:533,2\n353#1:535\n348#1:536,2\n353#1:538\n348#1:539\n353#1:540\n348#1:541\n348#1:542\n353#1:543\n348#1:544,5\n*E\n"})
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final char[] f115784a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    @qd.l
    public static final okio.o A(@qd.l okio.o oVar, int i10, int i11) {
        Intrinsics.p(oVar, "<this>");
        int iL = okio.i.l(oVar, i11);
        if (i10 < 0) {
            throw new IllegalArgumentException("beginIndex < 0");
        }
        if (iL > oVar.q().length) {
            throw new IllegalArgumentException(j0.a(new StringBuilder("endIndex > length("), oVar.q().length, ')').toString());
        }
        if (iL - i10 >= 0) {
            return (i10 == 0 && iL == oVar.q().length) ? oVar : new okio.o(ArraysKt.f1(oVar.q(), i10, iL));
        }
        throw new IllegalArgumentException("endIndex < beginIndex");
    }

    @qd.l
    public static final okio.o B(@qd.l okio.o oVar) {
        Intrinsics.p(oVar, "<this>");
        for (int i10 = 0; i10 < oVar.q().length; i10++) {
            byte b10 = oVar.q()[i10];
            if (b10 >= 65 && b10 <= 90) {
                byte[] bArrQ = oVar.q();
                byte[] bArrCopyOf = Arrays.copyOf(bArrQ, bArrQ.length);
                Intrinsics.o(bArrCopyOf, "copyOf(...)");
                bArrCopyOf[i10] = (byte) (b10 + 32);
                for (int i11 = i10 + 1; i11 < bArrCopyOf.length; i11++) {
                    byte b11 = bArrCopyOf[i11];
                    if (b11 >= 65 && b11 <= 90) {
                        bArrCopyOf[i11] = (byte) (b11 + 32);
                    }
                }
                return new okio.o(bArrCopyOf);
            }
        }
        return oVar;
    }

    @qd.l
    public static final okio.o C(@qd.l okio.o oVar) {
        Intrinsics.p(oVar, "<this>");
        for (int i10 = 0; i10 < oVar.q().length; i10++) {
            byte b10 = oVar.q()[i10];
            if (b10 >= 97 && b10 <= 122) {
                byte[] bArrQ = oVar.q();
                byte[] bArrCopyOf = Arrays.copyOf(bArrQ, bArrQ.length);
                Intrinsics.o(bArrCopyOf, "copyOf(...)");
                bArrCopyOf[i10] = (byte) (b10 - 32);
                for (int i11 = i10 + 1; i11 < bArrCopyOf.length; i11++) {
                    byte b11 = bArrCopyOf[i11];
                    if (b11 >= 97 && b11 <= 122) {
                        bArrCopyOf[i11] = (byte) (b11 - 32);
                    }
                }
                return new okio.o(bArrCopyOf);
            }
        }
        return oVar;
    }

    @qd.l
    public static final byte[] D(@qd.l okio.o oVar) {
        Intrinsics.p(oVar, "<this>");
        byte[] bArrQ = oVar.q();
        byte[] bArrCopyOf = Arrays.copyOf(bArrQ, bArrQ.length);
        Intrinsics.o(bArrCopyOf, "copyOf(...)");
        return bArrCopyOf;
    }

    @qd.l
    public static final okio.o E(@qd.l byte[] bArr, int i10, int i11) {
        Intrinsics.p(bArr, "<this>");
        int iM = okio.i.m(bArr, i11);
        okio.i.e(bArr.length, i10, iM);
        return new okio.o(ArraysKt.f1(bArr, i10, iM + i10));
    }

    @qd.l
    public static final String F(@qd.l okio.o oVar) {
        okio.o oVar2 = oVar;
        Intrinsics.p(oVar2, "<this>");
        if (oVar2.q().length == 0) {
            return "[size=0]";
        }
        int iC = c(oVar2.q(), 64);
        if (iC != -1) {
            String strS0 = oVar2.s0();
            String strSubstring = strS0.substring(0, iC);
            Intrinsics.o(strSubstring, "substring(...)");
            String strZ2 = StringsKt.z2(StringsKt.z2(StringsKt.z2(strSubstring, "\\", "\\\\", false, 4, null), "\n", "\\n", false, 4, null), "\r", "\\r", false, 4, null);
            if (iC >= strS0.length()) {
                return a0.c.a("[text=", strZ2, ']');
            }
            return "[size=" + oVar2.q().length + " text=" + strZ2 + "…]";
        }
        if (oVar2.q().length <= 64) {
            return "[hex=" + oVar2.u() + ']';
        }
        StringBuilder sb2 = new StringBuilder("[size=");
        sb2.append(oVar2.q().length);
        sb2.append(" hex=");
        int iL = okio.i.l(oVar2, 64);
        if (iL > oVar2.q().length) {
            throw new IllegalArgumentException(j0.a(new StringBuilder("endIndex > length("), oVar2.q().length, ')').toString());
        }
        if (iL < 0) {
            throw new IllegalArgumentException("endIndex < beginIndex");
        }
        if (iL != oVar2.q().length) {
            oVar2 = new okio.o(ArraysKt.f1(oVar2.q(), 0, iL));
        }
        sb2.append(oVar2.u());
        sb2.append("…]");
        return sb2.toString();
    }

    @qd.l
    public static final String G(@qd.l okio.o oVar) {
        Intrinsics.p(oVar, "<this>");
        String strT = oVar.t();
        if (strT != null) {
            return strT;
        }
        String strC = j1.c(oVar.F());
        oVar.W(strC);
        return strC;
    }

    public static final void H(@qd.l okio.o oVar, @qd.l okio.l buffer, int i10, int i11) {
        Intrinsics.p(oVar, "<this>");
        Intrinsics.p(buffer, "buffer");
        buffer.o0(oVar.q(), i10, i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int I(char c10) {
        if ('0' <= c10 && c10 < ':') {
            return c10 - '0';
        }
        if ('a' <= c10 && c10 < 'g') {
            return c10 - 'W';
        }
        if ('A' > c10 || c10 >= 'G') {
            throw new IllegalArgumentException(f0.a("Unexpected hex digit: ", c10));
        }
        return c10 - '7';
    }

    @qd.l
    public static final char[] J() {
        return f115784a;
    }

    public static /* synthetic */ void K() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x010c, code lost:
    
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0035, code lost:
    
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x01ac, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x005d, code lost:
    
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x009d, code lost:
    
        return -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final int c(byte[] bArr, int i10) {
        byte b10;
        int i11;
        int length = bArr.length;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        loop0: while (true) {
            if (i12 >= length) {
                break;
            }
            byte b11 = bArr[i12];
            if (b11 >= 0) {
                int i15 = i14 + 1;
                if (i14 != i10) {
                    if ((b11 != 10 && b11 != 13 && ((b11 >= 0 && b11 < 32) || (127 <= b11 && b11 < 160))) || b11 == 65533) {
                        break;
                    }
                    i13 += b11 < 65536 ? 1 : 2;
                    i12++;
                    while (true) {
                        i14 = i15;
                        if (i12 < length && (b10 = bArr[i12]) >= 0) {
                            i12++;
                            i15 = i14 + 1;
                            if (i14 != i10) {
                                if ((b10 != 10 && b10 != 13 && ((b10 >= 0 && b10 < 32) || (127 <= b10 && b10 < 160))) || b10 == 65533) {
                                    break loop0;
                                }
                                i13 += b10 < 65536 ? 1 : 2;
                            } else {
                                return i13;
                            }
                        } else {
                            break;
                        }
                    }
                } else {
                    break;
                }
            } else if ((b11 >> 5) == -2) {
                int i16 = i12 + 1;
                if (length <= i16) {
                    if (i14 == i10) {
                        break;
                    }
                    return -1;
                }
                byte b12 = bArr[i16];
                if ((b12 & 192) != 128) {
                    if (i14 == i10) {
                        break;
                    }
                    return -1;
                }
                int i17 = (b11 << 6) ^ (b12 ^ 3968);
                if (i17 >= 128) {
                    int i18 = i14 + 1;
                    if (i14 != i10) {
                        if ((i17 != 10 && i17 != 13 && ((i17 >= 0 && i17 < 32) || (127 <= i17 && i17 < 160))) || i17 == 65533) {
                            break;
                        }
                        i13 += i17 < 65536 ? 1 : 2;
                        Unit unit = Unit.f107790a;
                        i12 += 2;
                        i14 = i18;
                    } else {
                        break;
                    }
                } else {
                    if (i14 == i10) {
                        break;
                    }
                    return -1;
                }
            } else if ((b11 >> 4) == -2) {
                int i19 = i12 + 2;
                if (length <= i19) {
                    if (i14 == i10) {
                        break;
                    }
                    return -1;
                }
                byte b13 = bArr[i12 + 1];
                if ((b13 & 192) != 128) {
                    if (i14 == i10) {
                        break;
                    }
                    return -1;
                }
                byte b14 = bArr[i19];
                if ((b14 & 192) != 128) {
                    if (i14 == i10) {
                        break;
                    }
                    return -1;
                }
                int i20 = (b11 << com.google.common.base.c.f81823n) ^ ((b14 ^ (-123008)) ^ (b13 << 6));
                if (i20 < 2048) {
                    if (i14 == i10) {
                        break;
                    }
                    return -1;
                }
                if (55296 <= i20 && i20 < 57344) {
                    if (i14 == i10) {
                        break;
                    }
                    return -1;
                }
                i11 = i14 + 1;
                if (i14 != i10) {
                    if ((i20 != 10 && i20 != 13 && ((i20 >= 0 && i20 < 32) || (127 <= i20 && i20 < 160))) || i20 == 65533) {
                        break;
                    }
                    i13 += i20 < 65536 ? 1 : 2;
                    Unit unit2 = Unit.f107790a;
                    i12 += 3;
                    i14 = i11;
                } else {
                    break;
                }
            } else {
                if ((b11 >> 3) != -2) {
                    if (i14 == i10) {
                        break;
                    }
                    return -1;
                }
                int i21 = i12 + 3;
                if (length <= i21) {
                    if (i14 == i10) {
                        break;
                    }
                    return -1;
                }
                byte b15 = bArr[i12 + 1];
                if ((b15 & 192) != 128) {
                    if (i14 == i10) {
                        break;
                    }
                    return -1;
                }
                byte b16 = bArr[i12 + 2];
                if ((b16 & 192) != 128) {
                    if (i14 == i10) {
                        break;
                    }
                    return -1;
                }
                byte b17 = bArr[i21];
                if ((b17 & 192) != 128) {
                    if (i14 == i10) {
                        break;
                    }
                    return -1;
                }
                int i22 = (b11 << com.google.common.base.c.f81830u) ^ (((b17 ^ 3678080) ^ (b16 << 6)) ^ (b15 << com.google.common.base.c.f81823n));
                if (i22 > 1114111) {
                    if (i14 == i10) {
                        break;
                    }
                    return -1;
                }
                if (55296 <= i22 && i22 < 57344) {
                    if (i14 == i10) {
                        break;
                    }
                    return -1;
                }
                if (i22 >= 65536) {
                    i11 = i14 + 1;
                    if (i14 != i10) {
                        if ((i22 != 10 && i22 != 13 && ((i22 >= 0 && i22 < 32) || (127 <= i22 && i22 < 160))) || i22 == 65533) {
                            break;
                        }
                        i13 += i22 < 65536 ? 1 : 2;
                        Unit unit3 = Unit.f107790a;
                        i12 += 4;
                        i14 = i11;
                    } else {
                        break;
                    }
                } else {
                    if (i14 == i10) {
                        break;
                    }
                    return -1;
                }
            }
        }
        return -1;
    }

    @qd.l
    public static final String d(@qd.l okio.o oVar) {
        Intrinsics.p(oVar, "<this>");
        return okio.a.c(oVar.q(), null, 1, null);
    }

    @qd.l
    public static final String e(@qd.l okio.o oVar) {
        Intrinsics.p(oVar, "<this>");
        return okio.a.b(oVar.q(), okio.a.f());
    }

    public static final int f(@qd.l okio.o oVar, @qd.l okio.o other) {
        Intrinsics.p(oVar, "<this>");
        Intrinsics.p(other, "other");
        int iS = oVar.s();
        int iS2 = other.s();
        int iMin = Math.min(iS, iS2);
        for (int i10 = 0; i10 < iMin; i10++) {
            int iG = oVar.G(i10) & 255;
            int iG2 = other.G(i10) & 255;
            if (iG != iG2) {
                return iG < iG2 ? -1 : 1;
            }
        }
        if (iS == iS2) {
            return 0;
        }
        return iS < iS2 ? -1 : 1;
    }

    public static final void g(@qd.l okio.o oVar, int i10, @qd.l byte[] target, int i11, int i12) {
        Intrinsics.p(oVar, "<this>");
        Intrinsics.p(target, "target");
        ArraysKt.v0(oVar.q(), target, i11, i10, i12 + i10);
    }

    @qd.m
    public static final okio.o h(@qd.l String str) {
        Intrinsics.p(str, "<this>");
        byte[] bArrA = okio.a.a(str);
        if (bArrA != null) {
            return new okio.o(bArrA);
        }
        return null;
    }

    @qd.l
    public static final okio.o i(@qd.l String str) {
        Intrinsics.p(str, "<this>");
        if (str.length() % 2 != 0) {
            throw new IllegalArgumentException("Unexpected hex string: ".concat(str).toString());
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i10 = 0; i10 < length; i10++) {
            int i11 = i10 * 2;
            bArr[i10] = (byte) ((I(str.charAt(i11)) << 4) + I(str.charAt(i11 + 1)));
        }
        return new okio.o(bArr);
    }

    @qd.l
    public static final okio.o j(@qd.l String str) {
        Intrinsics.p(str, "<this>");
        okio.o oVar = new okio.o(j1.a(str));
        oVar.W(str);
        return oVar;
    }

    public static final boolean k(@qd.l okio.o oVar, @qd.l okio.o suffix) {
        Intrinsics.p(oVar, "<this>");
        Intrinsics.p(suffix, "suffix");
        return oVar.R(oVar.s() - suffix.s(), suffix, 0, suffix.s());
    }

    public static final boolean l(@qd.l okio.o oVar, @qd.l byte[] suffix) {
        Intrinsics.p(oVar, "<this>");
        Intrinsics.p(suffix, "suffix");
        return oVar.S(oVar.s() - suffix.length, suffix, 0, suffix.length);
    }

    public static final boolean m(@qd.l okio.o oVar, @qd.m Object obj) {
        Intrinsics.p(oVar, "<this>");
        if (obj == oVar) {
            return true;
        }
        if (obj instanceof okio.o) {
            okio.o oVar2 = (okio.o) obj;
            if (oVar2.s() == oVar.q().length && oVar2.S(0, oVar.q(), 0, oVar.q().length)) {
                return true;
            }
        }
        return false;
    }

    public static final byte n(@qd.l okio.o oVar, int i10) {
        Intrinsics.p(oVar, "<this>");
        return oVar.q()[i10];
    }

    public static final int o(@qd.l okio.o oVar) {
        Intrinsics.p(oVar, "<this>");
        return oVar.q().length;
    }

    public static final int p(@qd.l okio.o oVar) {
        Intrinsics.p(oVar, "<this>");
        int iR = oVar.r();
        if (iR != 0) {
            return iR;
        }
        int iHashCode = Arrays.hashCode(oVar.q());
        oVar.V(iHashCode);
        return iHashCode;
    }

    @qd.l
    public static final String q(@qd.l okio.o oVar) {
        Intrinsics.p(oVar, "<this>");
        char[] cArr = new char[oVar.q().length * 2];
        int i10 = 0;
        for (byte b10 : oVar.q()) {
            int i11 = i10 + 1;
            char[] cArr2 = f115784a;
            cArr[i10] = cArr2[(b10 >> 4) & 15];
            i10 += 2;
            cArr[i11] = cArr2[b10 & com.google.common.base.c.f81826q];
        }
        return StringsKt.L1(cArr);
    }

    public static final int r(@qd.l okio.o oVar, @qd.l byte[] other, int i10) {
        Intrinsics.p(oVar, "<this>");
        Intrinsics.p(other, "other");
        int length = oVar.q().length - other.length;
        int iMax = Math.max(i10, 0);
        if (iMax > length) {
            return -1;
        }
        while (!okio.i.d(oVar.q(), iMax, other, 0, other.length)) {
            if (iMax == length) {
                return -1;
            }
            iMax++;
        }
        return iMax;
    }

    @qd.l
    public static final byte[] s(@qd.l okio.o oVar) {
        Intrinsics.p(oVar, "<this>");
        return oVar.q();
    }

    public static final int t(@qd.l okio.o oVar, @qd.l okio.o other, int i10) {
        Intrinsics.p(oVar, "<this>");
        Intrinsics.p(other, "other");
        return oVar.K(other.F(), i10);
    }

    public static final int u(@qd.l okio.o oVar, @qd.l byte[] other, int i10) {
        Intrinsics.p(oVar, "<this>");
        Intrinsics.p(other, "other");
        for (int iMin = Math.min(okio.i.l(oVar, i10), oVar.q().length - other.length); -1 < iMin; iMin--) {
            if (okio.i.d(oVar.q(), iMin, other, 0, other.length)) {
                return iMin;
            }
        }
        return -1;
    }

    @qd.l
    public static final okio.o v(@qd.l byte[] data) {
        Intrinsics.p(data, "data");
        byte[] bArrCopyOf = Arrays.copyOf(data, data.length);
        Intrinsics.o(bArrCopyOf, "copyOf(...)");
        return new okio.o(bArrCopyOf);
    }

    public static final boolean w(@qd.l okio.o oVar, int i10, @qd.l okio.o other, int i11, int i12) {
        Intrinsics.p(oVar, "<this>");
        Intrinsics.p(other, "other");
        return other.S(i11, oVar.q(), i10, i12);
    }

    public static final boolean x(@qd.l okio.o oVar, int i10, @qd.l byte[] other, int i11, int i12) {
        Intrinsics.p(oVar, "<this>");
        Intrinsics.p(other, "other");
        return i10 >= 0 && i10 <= oVar.q().length - i12 && i11 >= 0 && i11 <= other.length - i12 && okio.i.d(oVar.q(), i10, other, i11, i12);
    }

    public static final boolean y(@qd.l okio.o oVar, @qd.l okio.o prefix) {
        Intrinsics.p(oVar, "<this>");
        Intrinsics.p(prefix, "prefix");
        return oVar.R(0, prefix, 0, prefix.s());
    }

    public static final boolean z(@qd.l okio.o oVar, @qd.l byte[] prefix) {
        Intrinsics.p(oVar, "<this>");
        Intrinsics.p(prefix, "prefix");
        return oVar.S(0, prefix, 0, prefix.length);
    }
}