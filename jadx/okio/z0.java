package okio;

import androidx.camera.camera2.internal.o3;
import androidx.camera.camera2.internal.y4;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SegmentedByteString.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0005\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u0000\n\u0002\b\f\b\u0000\u0018\u00002\u00020\u0001B\u001f\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u0016\u0010\nJ\u000f\u0010\u0017\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u0017\u0010\nJ\u0017\u0010\u0019\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u0010H\u0010¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u0001H\u0010¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001e\u0010\u0014J\u001f\u0010\"\u001a\u00020\u00012\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001fH\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020%2\u0006\u0010$\u001a\u00020\u001fH\u0010¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u001fH\u0010¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0003H\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b-\u0010.J\u0017\u00102\u001a\u0002012\u0006\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b2\u00103J'\u00108\u001a\u0002012\u0006\u00105\u001a\u0002042\u0006\u00106\u001a\u00020\u001f2\u0006\u00107\u001a\u00020\u001fH\u0010¢\u0006\u0004\b8\u00109J/\u0010=\u001a\u00020<2\u0006\u00106\u001a\u00020\u001f2\u0006\u0010:\u001a\u00020\u00012\u0006\u0010;\u001a\u00020\u001f2\u0006\u00107\u001a\u00020\u001fH\u0016¢\u0006\u0004\b=\u0010>J/\u0010?\u001a\u00020<2\u0006\u00106\u001a\u00020\u001f2\u0006\u0010:\u001a\u00020\u00032\u0006\u0010;\u001a\u00020\u001f2\u0006\u00107\u001a\u00020\u001fH\u0016¢\u0006\u0004\b?\u0010@J/\u0010C\u001a\u0002012\u0006\u00106\u001a\u00020\u001f2\u0006\u0010A\u001a\u00020\u00032\u0006\u0010B\u001a\u00020\u001f2\u0006\u00107\u001a\u00020\u001fH\u0016¢\u0006\u0004\bC\u0010DJ\u001f\u0010F\u001a\u00020\u001f2\u0006\u0010:\u001a\u00020\u00032\u0006\u0010E\u001a\u00020\u001fH\u0016¢\u0006\u0004\bF\u0010GJ\u001f\u0010H\u001a\u00020\u001f2\u0006\u0010:\u001a\u00020\u00032\u0006\u0010E\u001a\u00020\u001fH\u0016¢\u0006\u0004\bH\u0010GJ\u000f\u0010I\u001a\u00020\u0003H\u0010¢\u0006\u0004\bI\u0010+J\u001a\u0010K\u001a\u00020<2\b\u0010:\u001a\u0004\u0018\u00010JH\u0096\u0002¢\u0006\u0004\bK\u0010LJ\u000f\u0010M\u001a\u00020\u001fH\u0016¢\u0006\u0004\bM\u0010)J\u000f\u0010N\u001a\u00020\u0010H\u0016¢\u0006\u0004\bN\u0010\u0014R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\bC\u0010O\u001a\u0004\bP\u0010QR\u001a\u0010\u0006\u001a\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\bR\u0010S\u001a\u0004\bT\u0010U¨\u0006V"}, d2 = {"Lokio/z0;", "Lokio/o;", "", "", "segments", "", "directory", "<init>", "([[B[I)V", "z0", "()Lokio/o;", "Ljava/lang/Object;", "A0", "()Ljava/lang/Object;", "Ljava/nio/charset/Charset;", "charset", "", "f0", "(Ljava/nio/charset/Charset;)Ljava/lang/String;", "d", "()Ljava/lang/String;", "u", "k0", "q0", "algorithm", "k", "(Ljava/lang/String;)Lokio/o;", "key", "v", "(Ljava/lang/String;Lokio/o;)Lokio/o;", "e", "", "beginIndex", "endIndex", "i0", "(II)Lokio/o;", "pos", "", "G", "(I)B", "s", "()I", "r0", "()[B", "Ljava/nio/ByteBuffer;", "c", "()Ljava/nio/ByteBuffer;", "Ljava/io/OutputStream;", "out", "", "t0", "(Ljava/io/OutputStream;)V", "Lokio/l;", "buffer", "offset", "byteCount", "u0", "(Lokio/l;II)V", "other", "otherOffset", "", "R", "(ILokio/o;II)Z", "S", "(I[BII)Z", "target", "targetOffset", "g", "(I[BII)V", "fromIndex", "C", "([BI)I", "K", "F", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "[[B", "y0", "()[[B", "h", "[I", "x0", "()[I", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSegmentedByteString.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SegmentedByteString.kt\nokio/SegmentedByteString\n+ 2 SegmentedByteString.kt\nokio/internal/-SegmentedByteString\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,140:1\n63#2,12:141\n63#2,12:153\n104#2,2:165\n106#2,26:168\n135#2,5:194\n142#2:199\n145#2,3:200\n63#2,8:203\n148#2,8:211\n71#2,4:219\n156#2:223\n63#2,12:224\n160#2:236\n85#2,10:237\n161#2,9:247\n95#2,4:256\n170#2,2:260\n179#2,4:262\n85#2,10:266\n183#2,3:276\n95#2,4:279\n186#2:283\n195#2,8:284\n85#2,10:292\n203#2,3:302\n95#2,4:305\n206#2:309\n215#2,5:310\n85#2,10:315\n220#2,3:325\n95#2,4:328\n223#2:332\n226#2,4:333\n234#2,6:337\n63#2,8:343\n240#2,7:351\n71#2,4:358\n247#2,2:362\n1#3:167\n*S KotlinDebug\n*F\n+ 1 SegmentedByteString.kt\nokio/SegmentedByteString\n*L\n54#1:141,12\n66#1:153,12\n78#1:165,2\n78#1:168,26\n80#1:194,5\n82#1:199\n84#1:200,3\n84#1:203,8\n84#1:211,8\n84#1:219,4\n84#1:223\n90#1:224,12\n96#1:236\n96#1:237,10\n96#1:247,9\n96#1:256,4\n96#1:260,2\n103#1:262,4\n103#1:266,10\n103#1:276,3\n103#1:279,4\n103#1:283\n110#1:284,8\n110#1:292,10\n110#1:302,3\n110#1:305,4\n110#1:309\n117#1:310,5\n117#1:315,10\n117#1:325,3\n117#1:328,4\n117#1:332\n131#1:333,4\n133#1:337,6\n133#1:343,8\n133#1:351,7\n133#1:358,4\n133#1:362,2\n78#1:167\n*E\n"})
public final class z0 extends o {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final transient byte[][] f116001g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final transient int[] f116002h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(@qd.l byte[][] segments, @qd.l int[] directory) {
        super(o.f115906f.q());
        Intrinsics.p(segments, "segments");
        Intrinsics.p(directory, "directory");
        this.f116001g = segments;
        this.f116002h = directory;
    }

    private final Object A0() {
        return z0();
    }

    private final o z0() {
        return new o(r0());
    }

    @Override // okio.o
    public int C(@qd.l byte[] other, int i10) {
        Intrinsics.p(other, "other");
        return z0().C(other, i10);
    }

    @Override // okio.o
    @qd.l
    public byte[] F() {
        return r0();
    }

    @Override // okio.o
    public byte G(int i10) {
        i.e(this.f116002h[this.f116001g.length - 1], i10, 1L);
        int iN = okio.internal.h.n(this, i10);
        int i11 = iN == 0 ? 0 : this.f116002h[iN - 1];
        int[] iArr = this.f116002h;
        byte[][] bArr = this.f116001g;
        return bArr[iN][(i10 - i11) + iArr[bArr.length + iN]];
    }

    @Override // okio.o
    public int K(@qd.l byte[] other, int i10) {
        Intrinsics.p(other, "other");
        return z0().K(other, i10);
    }

    @Override // okio.o
    public boolean R(int i10, @qd.l o other, int i11, int i12) {
        Intrinsics.p(other, "other");
        if (i10 >= 0 && i10 <= s() - i12) {
            int i13 = i12 + i10;
            int iN = okio.internal.h.n(this, i10);
            while (i10 < i13) {
                int i14 = iN == 0 ? 0 : this.f116002h[iN - 1];
                int[] iArr = this.f116002h;
                int i15 = iArr[iN] - i14;
                int i16 = iArr[this.f116001g.length + iN];
                int iMin = Math.min(i13, i15 + i14) - i10;
                if (other.S(i11, this.f116001g[iN], (i10 - i14) + i16, iMin)) {
                    i11 += iMin;
                    i10 += iMin;
                    iN++;
                }
            }
            return true;
        }
        return false;
    }

    @Override // okio.o
    public boolean S(int i10, @qd.l byte[] other, int i11, int i12) {
        Intrinsics.p(other, "other");
        if (i10 < 0 || i10 > s() - i12 || i11 < 0 || i11 > other.length - i12) {
            return false;
        }
        int i13 = i12 + i10;
        int iN = okio.internal.h.n(this, i10);
        while (i10 < i13) {
            int i14 = iN == 0 ? 0 : this.f116002h[iN - 1];
            int[] iArr = this.f116002h;
            int i15 = iArr[iN] - i14;
            int i16 = iArr[this.f116001g.length + iN];
            int iMin = Math.min(i13, i15 + i14) - i10;
            if (!i.d(this.f116001g[iN], (i10 - i14) + i16, other, i11, iMin)) {
                return false;
            }
            i11 += iMin;
            i10 += iMin;
            iN++;
        }
        return true;
    }

    @Override // okio.o
    @qd.l
    public ByteBuffer c() {
        ByteBuffer byteBufferAsReadOnlyBuffer = ByteBuffer.wrap(r0()).asReadOnlyBuffer();
        Intrinsics.o(byteBufferAsReadOnlyBuffer, "asReadOnlyBuffer(...)");
        return byteBufferAsReadOnlyBuffer;
    }

    @Override // okio.o
    @qd.l
    public String d() {
        return z0().d();
    }

    @Override // okio.o
    @qd.l
    public String e() {
        return z0().e();
    }

    @Override // okio.o
    public boolean equals(@qd.m Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof o) {
            o oVar = (o) obj;
            if (oVar.s() == s() && R(0, oVar, 0, s())) {
                return true;
            }
        }
        return false;
    }

    @Override // okio.o
    @qd.l
    public String f0(@qd.l Charset charset) {
        Intrinsics.p(charset, "charset");
        return z0().f0(charset);
    }

    @Override // okio.o
    public void g(int i10, @qd.l byte[] target, int i11, int i12) {
        Intrinsics.p(target, "target");
        long j10 = i12;
        i.e(s(), i10, j10);
        i.e(target.length, i11, j10);
        int i13 = i12 + i10;
        int iN = okio.internal.h.n(this, i10);
        while (i10 < i13) {
            int i14 = iN == 0 ? 0 : this.f116002h[iN - 1];
            int[] iArr = this.f116002h;
            int i15 = iArr[iN] - i14;
            int i16 = iArr[this.f116001g.length + iN];
            int iMin = Math.min(i13, i15 + i14) - i10;
            int i17 = (i10 - i14) + i16;
            ArraysKt.v0(this.f116001g[iN], target, i11, i17, i17 + iMin);
            i11 += iMin;
            i10 += iMin;
            iN++;
        }
    }

    @Override // okio.o
    public int hashCode() {
        int iR = r();
        if (iR != 0) {
            return iR;
        }
        int length = this.f116001g.length;
        int i10 = 0;
        int i11 = 1;
        int i12 = 0;
        while (i10 < length) {
            int[] iArr = this.f116002h;
            int i13 = iArr[length + i10];
            int i14 = iArr[i10];
            byte[] bArr = this.f116001g[i10];
            int i15 = (i14 - i12) + i13;
            while (i13 < i15) {
                i11 = (i11 * 31) + bArr[i13];
                i13++;
            }
            i10++;
            i12 = i14;
        }
        V(i11);
        return i11;
    }

    @Override // okio.o
    @qd.l
    public o i0(int i10, int i11) {
        int iL = i.l(this, i11);
        if (i10 < 0) {
            throw new IllegalArgumentException(y4.a("beginIndex=", i10, " < 0").toString());
        }
        if (iL > s()) {
            StringBuilder sbA = o3.a("endIndex=", iL, " > length(");
            sbA.append(s());
            sbA.append(')');
            throw new IllegalArgumentException(sbA.toString().toString());
        }
        int i12 = iL - i10;
        if (i12 < 0) {
            throw new IllegalArgumentException(androidx.compose.foundation.text.input.j.a("endIndex=", iL, " < beginIndex=", i10).toString());
        }
        if (i10 == 0 && iL == s()) {
            return this;
        }
        if (i10 == iL) {
            return o.f115906f;
        }
        int iN = okio.internal.h.n(this, i10);
        int iN2 = okio.internal.h.n(this, iL - 1);
        byte[][] bArr = (byte[][]) ArraysKt.l1(this.f116001g, iN, iN2 + 1);
        int[] iArr = new int[bArr.length * 2];
        if (iN <= iN2) {
            int i13 = iN;
            int i14 = 0;
            while (true) {
                iArr[i14] = Math.min(this.f116002h[i13] - i10, i12);
                int i15 = i14 + 1;
                iArr[i14 + bArr.length] = this.f116002h[this.f116001g.length + i13];
                if (i13 == iN2) {
                    break;
                }
                i13++;
                i14 = i15;
            }
        }
        int i16 = iN != 0 ? this.f116002h[iN - 1] : 0;
        int length = bArr.length;
        iArr[length] = (i10 - i16) + iArr[length];
        return new z0(bArr, iArr);
    }

    @Override // okio.o
    @qd.l
    public o k(@qd.l String algorithm) throws NoSuchAlgorithmException {
        Intrinsics.p(algorithm, "algorithm");
        MessageDigest messageDigest = MessageDigest.getInstance(algorithm);
        int length = this.f116001g.length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            int[] iArr = this.f116002h;
            int i12 = iArr[length + i10];
            int i13 = iArr[i10];
            messageDigest.update(this.f116001g[i10], i12, i13 - i11);
            i10++;
            i11 = i13;
        }
        byte[] bArrDigest = messageDigest.digest();
        Intrinsics.m(bArrDigest);
        return new o(bArrDigest);
    }

    @Override // okio.o
    @qd.l
    public o k0() {
        return z0().k0();
    }

    @Override // okio.o
    @qd.l
    public o q0() {
        return z0().q0();
    }

    @Override // okio.o
    @qd.l
    public byte[] r0() {
        byte[] bArr = new byte[s()];
        int length = this.f116001g.length;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (i10 < length) {
            int[] iArr = this.f116002h;
            int i13 = iArr[length + i10];
            int i14 = iArr[i10];
            int i15 = i14 - i11;
            ArraysKt.v0(this.f116001g[i10], bArr, i12, i13, i13 + i15);
            i12 += i15;
            i10++;
            i11 = i14;
        }
        return bArr;
    }

    @Override // okio.o
    public int s() {
        return this.f116002h[this.f116001g.length - 1];
    }

    @Override // okio.o
    public void t0(@qd.l OutputStream out) throws IOException {
        Intrinsics.p(out, "out");
        int length = this.f116001g.length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            int[] iArr = this.f116002h;
            int i12 = iArr[length + i10];
            int i13 = iArr[i10];
            out.write(this.f116001g[i10], i12, i13 - i11);
            i10++;
            i11 = i13;
        }
    }

    @Override // okio.o
    @qd.l
    public String toString() {
        return z0().toString();
    }

    @Override // okio.o
    @qd.l
    public String u() {
        return z0().u();
    }

    @Override // okio.o
    public void u0(@qd.l l buffer, int i10, int i11) {
        Intrinsics.p(buffer, "buffer");
        int i12 = i10 + i11;
        int iN = okio.internal.h.n(this, i10);
        while (i10 < i12) {
            int i13 = iN == 0 ? 0 : this.f116002h[iN - 1];
            int[] iArr = this.f116002h;
            int i14 = iArr[iN] - i13;
            int i15 = iArr[this.f116001g.length + iN];
            int iMin = Math.min(i12, i14 + i13) - i10;
            int i16 = (i10 - i13) + i15;
            x0 x0Var = new x0(this.f116001g[iN], i16, i16 + iMin, true, false);
            x0 x0Var2 = buffer.f115892a;
            if (x0Var2 == null) {
                x0Var.f115993g = x0Var;
                x0Var.f115992f = x0Var;
                buffer.f115892a = x0Var;
            } else {
                Intrinsics.m(x0Var2);
                x0 x0Var3 = x0Var2.f115993g;
                Intrinsics.m(x0Var3);
                x0Var3.c(x0Var);
            }
            i10 += iMin;
            iN++;
        }
        buffer.a0(buffer.size() + ((long) i11));
    }

    @Override // okio.o
    @qd.l
    public o v(@qd.l String algorithm, @qd.l o key) throws NoSuchAlgorithmException {
        Intrinsics.p(algorithm, "algorithm");
        Intrinsics.p(key, "key");
        try {
            Mac mac = Mac.getInstance(algorithm);
            mac.init(new SecretKeySpec(key.r0(), algorithm));
            int length = this.f116001g.length;
            int i10 = 0;
            int i11 = 0;
            while (i10 < length) {
                int[] iArr = this.f116002h;
                int i12 = iArr[length + i10];
                int i13 = iArr[i10];
                mac.update(this.f116001g[i10], i12, i13 - i11);
                i10++;
                i11 = i13;
            }
            byte[] bArrDoFinal = mac.doFinal();
            Intrinsics.o(bArrDoFinal, "doFinal(...)");
            return new o(bArrDoFinal);
        } catch (InvalidKeyException e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    @qd.l
    public final int[] x0() {
        return this.f116002h;
    }

    @qd.l
    public final byte[][] y0() {
        return this.f116001g;
    }
}