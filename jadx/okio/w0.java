package okio;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.CharsKt;
import kotlin.text.Charsets;
import kotlin.text.Typography;

/* JADX INFO: compiled from: RealBufferedSource.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\n\n\u0002\b#\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010!\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b!\u0010\"J)\u0010&\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010$*\u00020#2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000%H\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020(2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b+\u0010,J\u0017\u0010-\u001a\u00020 2\u0006\u0010\t\u001a\u00020(H\u0016¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020(H\u0016¢\u0006\u0004\b/\u00100J'\u0010-\u001a\u00020 2\u0006\u0010\t\u001a\u00020(2\u0006\u00101\u001a\u00020 2\u0006\u0010\u000b\u001a\u00020 H\u0016¢\u0006\u0004\b-\u00102J\u0017\u0010-\u001a\u00020 2\u0006\u0010\t\u001a\u000203H\u0016¢\u0006\u0004\b-\u00104J\u001f\u00105\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b5\u00106J\u0017\u00108\u001a\u00020\n2\u0006\u0010\t\u001a\u000207H\u0016¢\u0006\u0004\b8\u00109J\u000f\u0010;\u001a\u00020:H\u0016¢\u0006\u0004\b;\u0010<J\u0017\u0010=\u001a\u00020:2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b=\u0010>J\u0017\u0010A\u001a\u00020:2\u0006\u0010@\u001a\u00020?H\u0016¢\u0006\u0004\bA\u0010BJ\u001f\u0010C\u001a\u00020:2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010@\u001a\u00020?H\u0016¢\u0006\u0004\bC\u0010DJ\u0011\u0010E\u001a\u0004\u0018\u00010:H\u0016¢\u0006\u0004\bE\u0010<J\u000f\u0010F\u001a\u00020:H\u0016¢\u0006\u0004\bF\u0010<J\u0017\u0010H\u001a\u00020:2\u0006\u0010G\u001a\u00020\nH\u0016¢\u0006\u0004\bH\u0010>J\u000f\u0010I\u001a\u00020 H\u0016¢\u0006\u0004\bI\u0010JJ\u000f\u0010L\u001a\u00020KH\u0016¢\u0006\u0004\bL\u0010MJ\u000f\u0010N\u001a\u00020KH\u0016¢\u0006\u0004\bN\u0010MJ\u000f\u0010O\u001a\u00020 H\u0016¢\u0006\u0004\bO\u0010JJ\u000f\u0010P\u001a\u00020 H\u0016¢\u0006\u0004\bP\u0010JJ\u000f\u0010Q\u001a\u00020\nH\u0016¢\u0006\u0004\bQ\u0010RJ\u000f\u0010S\u001a\u00020\nH\u0016¢\u0006\u0004\bS\u0010RJ\u000f\u0010T\u001a\u00020\nH\u0016¢\u0006\u0004\bT\u0010RJ\u000f\u0010U\u001a\u00020\nH\u0016¢\u0006\u0004\bU\u0010RJ\u0017\u0010V\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\bV\u0010\u0013J\u0017\u0010X\u001a\u00020\n2\u0006\u0010W\u001a\u00020\u0016H\u0016¢\u0006\u0004\bX\u0010YJ\u001f\u0010[\u001a\u00020\n2\u0006\u0010W\u001a\u00020\u00162\u0006\u0010Z\u001a\u00020\nH\u0016¢\u0006\u0004\b[\u0010\\J'\u0010^\u001a\u00020\n2\u0006\u0010W\u001a\u00020\u00162\u0006\u0010Z\u001a\u00020\n2\u0006\u0010]\u001a\u00020\nH\u0016¢\u0006\u0004\b^\u0010_J\u0017\u0010a\u001a\u00020\n2\u0006\u0010`\u001a\u00020\u0019H\u0016¢\u0006\u0004\ba\u0010bJ\u001f\u0010c\u001a\u00020\n2\u0006\u0010`\u001a\u00020\u00192\u0006\u0010Z\u001a\u00020\nH\u0016¢\u0006\u0004\bc\u0010dJ\u0017\u0010f\u001a\u00020\n2\u0006\u0010e\u001a\u00020\u0019H\u0016¢\u0006\u0004\bf\u0010bJ\u001f\u0010g\u001a\u00020\n2\u0006\u0010e\u001a\u00020\u00192\u0006\u0010Z\u001a\u00020\nH\u0016¢\u0006\u0004\bg\u0010dJ\u001f\u0010h\u001a\u00020\u000e2\u0006\u00101\u001a\u00020\n2\u0006\u0010`\u001a\u00020\u0019H\u0016¢\u0006\u0004\bh\u0010iJ/\u0010k\u001a\u00020\u000e2\u0006\u00101\u001a\u00020\n2\u0006\u0010`\u001a\u00020\u00192\u0006\u0010j\u001a\u00020 2\u0006\u0010\u000b\u001a\u00020 H\u0016¢\u0006\u0004\bk\u0010lJ\u000f\u0010m\u001a\u00020\u0001H\u0016¢\u0006\u0004\bm\u0010nJ\u000f\u0010p\u001a\u00020oH\u0016¢\u0006\u0004\bp\u0010qJ\u000f\u0010r\u001a\u00020\u000eH\u0016¢\u0006\u0004\br\u0010\u0010J\u000f\u0010s\u001a\u00020\u0011H\u0016¢\u0006\u0004\bs\u0010tJ\u000f\u0010v\u001a\u00020uH\u0016¢\u0006\u0004\bv\u0010wJ\u000f\u0010x\u001a\u00020:H\u0016¢\u0006\u0004\bx\u0010<R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\by\u0010zR\u0014\u0010|\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bW\u0010{R\u0016\u0010\u007f\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b}\u0010~R\u001c\u0010\u0007\u001a\u00020\u00068Ö\u0002X\u0096\u0004¢\u0006\r\u0012\u0004\by\u0010t\u001a\u0005\b\u0080\u0001\u0010\b¨\u0006\u0081\u0001"}, d2 = {"Lokio/w0;", "Lokio/n;", "Lokio/c1;", "source", "<init>", "(Lokio/c1;)V", "Lokio/l;", "buffer", "()Lokio/l;", "sink", "", "byteCount", "D4", "(Lokio/l;J)J", "", "c4", "()Z", "", "M3", "(J)V", "request", "(J)Z", "", "readByte", "()B", "Lokio/o;", "j2", "()Lokio/o;", "C1", "(J)Lokio/o;", "Lokio/q0;", "options", "", "N4", "(Lokio/q0;)I", "", "T", "Lokio/g1;", "h3", "(Lokio/g1;)Ljava/lang/Object;", "", "L1", "()[B", "y3", "(J)[B", "read", "([B)I", "readFully", "([B)V", "offset", "([BII)I", "Ljava/nio/ByteBuffer;", "(Ljava/nio/ByteBuffer;)I", "T2", "(Lokio/l;J)V", "Lokio/a1;", "x2", "(Lokio/a1;)J", "", "r2", "()Ljava/lang/String;", "v1", "(J)Ljava/lang/String;", "Ljava/nio/charset/Charset;", "charset", "c2", "(Ljava/nio/charset/Charset;)Ljava/lang/String;", "t2", "(JLjava/nio/charset/Charset;)Ljava/lang/String;", "Q0", "v3", "limit", "a3", "f2", "()I", "", "readShort", "()S", "l1", "readInt", "z4", "readLong", "()J", "o1", "h4", "D2", "skip", "b", "t1", "(B)J", "fromIndex", "O0", "(BJ)J", "toIndex", "U2", "(BJJ)J", "bytes", "J0", "(Lokio/o;)J", "y0", "(Lokio/o;J)J", "targetBytes", "P0", "q1", "Y0", "(JLokio/o;)Z", "bytesOffset", "w3", "(JLokio/o;II)Z", "peek", "()Lokio/n;", "Ljava/io/InputStream;", "r0", "()Ljava/io/InputStream;", "isOpen", "close", "()V", "Lokio/f1;", "I", "()Lokio/f1;", "toString", "a", "Lokio/c1;", "Lokio/l;", "bufferField", "c", "Z", "closed", "getBuffer", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRealBufferedSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RealBufferedSource.kt\nokio/RealBufferedSource\n+ 2 RealBufferedSource.kt\nokio/internal/-RealBufferedSource\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 BufferedSource.kt\nokio/internal/-BufferedSource\n+ 5 Util.kt\nokio/-SegmentedByteString\n*L\n1#1,186:1\n62#1:192\n62#1:203\n62#1:210\n62#1:216\n62#1:218\n62#1:222\n62#1:227\n62#1:245\n62#1:249\n62#1:256\n62#1:269\n62#1:278\n62#1:279\n62#1:280\n62#1:286\n62#1:294\n62#1:307\n62#1:311\n62#1:312\n62#1:313\n62#1:314\n62#1:319\n62#1:331\n62#1:347\n62#1:357\n62#1:360\n62#1:363\n62#1:366\n62#1:369\n62#1:372\n62#1:378\n62#1:395\n62#1:415\n62#1:430\n62#1:447\n62#1:460\n62#1:481\n62#1:488\n38#2:187\n39#2,3:189\n42#2,7:193\n52#2:200\n53#2:202\n57#2,2:204\n61#2:206\n62#2,2:208\n64#2,3:211\n70#2,2:214\n75#2:217\n76#2:219\n80#2,2:220\n85#2:223\n87#2,2:225\n89#2,13:228\n108#2:244\n109#2:246\n113#2,2:247\n118#2,6:250\n124#2,9:257\n135#2,3:266\n138#2,6:270\n144#2:277\n148#2,5:281\n153#2,5:287\n160#2,2:292\n162#2,11:295\n176#2:306\n177#2:308\n181#2,2:309\n186#2,4:315\n190#2,6:320\n200#2:326\n201#2,3:328\n204#2,8:332\n212#2,3:341\n219#2,3:344\n222#2,7:348\n232#2,2:355\n237#2,2:358\n242#2,2:361\n247#2,2:364\n252#2,2:367\n257#2,2:370\n262#2,5:373\n267#2,11:379\n281#2,5:390\n286#2,14:396\n303#2,2:410\n305#2,2:413\n307#2,7:416\n316#2,2:423\n318#2,4:426\n322#2,11:431\n336#2,2:442\n339#2,2:445\n341#2,7:448\n352#2,2:455\n355#2,2:458\n357#2,7:461\n373#2:468\n375#2,11:470\n387#2:482\n391#2:483\n395#2,4:484\n399#2:489\n401#2:490\n403#2:491\n1#3:188\n1#3:201\n1#3:207\n1#3:224\n1#3:327\n1#3:412\n1#3:425\n1#3:444\n1#3:457\n1#3:469\n26#4,3:241\n89#5:276\n89#5:340\n*S KotlinDebug\n*F\n+ 1 RealBufferedSource.kt\nokio/RealBufferedSource\n*L\n66#1:192\n67#1:203\n69#1:210\n70#1:216\n71#1:218\n72#1:222\n73#1:227\n75#1:245\n76#1:249\n78#1:256\n80#1:269\n83#1:278\n84#1:279\n88#1:280\n91#1:286\n92#1:294\n93#1:307\n94#1:311\n97#1:312\n98#1:313\n103#1:314\n106#1:319\n108#1:331\n109#1:347\n110#1:357\n111#1:360\n112#1:363\n113#1:366\n114#1:369\n115#1:372\n116#1:378\n117#1:395\n118#1:415\n122#1:430\n125#1:447\n128#1:460\n142#1:481\n182#1:488\n66#1:187\n66#1:189,3\n66#1:193,7\n67#1:200\n67#1:202\n68#1:204,2\n69#1:206\n69#1:208,2\n69#1:211,3\n70#1:214,2\n71#1:217\n71#1:219\n72#1:220,2\n73#1:223\n73#1:225,2\n73#1:228,13\n75#1:244\n75#1:246\n76#1:247,2\n78#1:250,6\n78#1:257,9\n80#1:266,3\n80#1:270,6\n80#1:277\n91#1:281,5\n91#1:287,5\n92#1:292,2\n92#1:295,11\n93#1:306\n93#1:308\n94#1:309,2\n106#1:315,4\n106#1:320,6\n108#1:326\n108#1:328,3\n108#1:332,8\n108#1:341,3\n109#1:344,3\n109#1:348,7\n110#1:355,2\n111#1:358,2\n112#1:361,2\n113#1:364,2\n114#1:367,2\n115#1:370,2\n116#1:373,5\n116#1:379,11\n117#1:390,5\n117#1:396,14\n118#1:410,2\n118#1:413,2\n118#1:416,7\n122#1:423,2\n122#1:426,4\n122#1:431,11\n125#1:442,2\n125#1:445,2\n125#1:448,7\n128#1:455,2\n128#1:458,2\n128#1:461,7\n142#1:468\n142#1:470,11\n142#1:482\n144#1:483\n182#1:484,4\n182#1:489\n183#1:490\n184#1:491\n66#1:188\n67#1:201\n69#1:207\n73#1:224\n108#1:327\n118#1:412\n122#1:425\n125#1:444\n128#1:457\n142#1:469\n74#1:241,3\n80#1:276\n108#1:340\n*E\n"})
public final class w0 implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    @JvmField
    public final c1 f115979a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    @JvmField
    public final l f115980b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @JvmField
    public boolean f115981c;

    public w0(@qd.l c1 source) {
        Intrinsics.p(source, "source");
        this.f115979a = source;
        this.f115980b = new l();
    }

    public static /* synthetic */ void a() {
    }

    @Override // okio.n
    @qd.l
    public o C1(long j10) throws EOFException {
        M3(j10);
        return this.f115980b.C1(j10);
    }

    @Override // okio.n
    public long D2() throws EOFException {
        byte bY;
        M3(1L);
        int i10 = 0;
        while (true) {
            int i11 = i10 + 1;
            if (!request(i11)) {
                break;
            }
            bY = this.f115980b.y(i10);
            if ((bY < 48 || bY > 57) && ((bY < 97 || bY > 102) && (bY < 65 || bY > 70))) {
                break;
            }
            i10 = i11;
        }
        if (i10 == 0) {
            CharsKt.a(16);
            String string = Integer.toString(bY, 16);
            Intrinsics.o(string, "toString(...)");
            throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x".concat(string));
        }
        return this.f115980b.D2();
    }

    @Override // okio.c1
    public long D4(@qd.l l sink, long j10) {
        Intrinsics.p(sink, "sink");
        if (j10 < 0) {
            throw new IllegalArgumentException(androidx.camera.camera2.internal.u.a("byteCount < 0: ", j10).toString());
        }
        if (this.f115981c) {
            throw new IllegalStateException("closed");
        }
        if (this.f115980b.size() == 0) {
            if (j10 == 0) {
                return 0L;
            }
            if (this.f115979a.D4(this.f115980b, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                return -1L;
            }
        }
        return this.f115980b.D4(sink, Math.min(j10, this.f115980b.size()));
    }

    @Override // okio.c1
    @qd.l
    public f1 I() {
        return this.f115979a.I();
    }

    @Override // okio.n
    public long J0(@qd.l o bytes) {
        Intrinsics.p(bytes, "bytes");
        return y0(bytes, 0L);
    }

    @Override // okio.n
    @qd.l
    public byte[] L1() throws IOException {
        this.f115980b.o3(this.f115979a);
        return this.f115980b.L1();
    }

    @Override // okio.n
    public void M3(long j10) throws EOFException {
        if (!request(j10)) {
            throw new EOFException();
        }
    }

    @Override // okio.n
    public int N4(@qd.l q0 options) throws EOFException {
        Intrinsics.p(options, "options");
        if (this.f115981c) {
            throw new IllegalStateException("closed");
        }
        do {
            int iL0 = okio.internal.a.l0(this.f115980b, options, true);
            if (iL0 != -2) {
                if (iL0 == -1) {
                    return -1;
                }
                this.f115980b.skip(options.l()[iL0].s());
                return iL0;
            }
        } while (this.f115979a.D4(this.f115980b, PlaybackStateCompat.ACTION_PLAY_FROM_URI) != -1);
        return -1;
    }

    @Override // okio.n
    public long O0(byte b10, long j10) {
        return U2(b10, j10, Long.MAX_VALUE);
    }

    @Override // okio.n
    public long P0(@qd.l o targetBytes) {
        Intrinsics.p(targetBytes, "targetBytes");
        return q1(targetBytes, 0L);
    }

    @Override // okio.n
    @qd.m
    public String Q0() {
        long jT1 = t1((byte) 10);
        if (jT1 != -1) {
            return okio.internal.a.j0(this.f115980b, jT1);
        }
        if (this.f115980b.size() != 0) {
            return v1(this.f115980b.size());
        }
        return null;
    }

    @Override // okio.n
    public void T2(@qd.l l sink, long j10) throws IOException {
        Intrinsics.p(sink, "sink");
        try {
            M3(j10);
            this.f115980b.T2(sink, j10);
        } catch (EOFException e10) {
            sink.o3(this.f115980b);
            throw e10;
        }
    }

    @Override // okio.n
    public long U2(byte b10, long j10, long j11) {
        if (this.f115981c) {
            throw new IllegalStateException("closed");
        }
        if (0 > j10 || j10 > j11) {
            StringBuilder sbA = androidx.compose.runtime.snapshots.p0.a("fromIndex=", j10, " toIndex=");
            sbA.append(j11);
            throw new IllegalArgumentException(sbA.toString().toString());
        }
        long jMax = j10;
        while (jMax < j11) {
            byte b11 = b10;
            long j12 = j11;
            long jU2 = this.f115980b.U2(b11, jMax, j12);
            if (jU2 != -1) {
                return jU2;
            }
            long size = this.f115980b.size();
            if (size >= j12 || this.f115979a.D4(this.f115980b, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                break;
            }
            jMax = Math.max(jMax, size);
            b10 = b11;
            j11 = j12;
        }
        return -1L;
    }

    @Override // okio.n
    public boolean Y0(long j10, @qd.l o bytes) {
        Intrinsics.p(bytes, "bytes");
        return w3(j10, bytes, 0, bytes.s());
    }

    @Override // okio.n
    @qd.l
    public String a3(long j10) throws EOFException {
        if (j10 < 0) {
            throw new IllegalArgumentException(androidx.camera.camera2.internal.u.a("limit < 0: ", j10).toString());
        }
        long j11 = j10 == Long.MAX_VALUE ? Long.MAX_VALUE : j10 + 1;
        long jU2 = U2((byte) 10, 0L, j11);
        if (jU2 != -1) {
            return okio.internal.a.j0(this.f115980b, jU2);
        }
        if (j11 < Long.MAX_VALUE && request(j11) && this.f115980b.y(j11 - 1) == 13 && request(j11 + 1) && this.f115980b.y(j11) == 10) {
            return okio.internal.a.j0(this.f115980b, j11);
        }
        l lVar = new l();
        l lVar2 = this.f115980b;
        lVar2.o(lVar, 0L, Math.min(32, lVar2.size()));
        throw new EOFException("\\n not found: limit=" + Math.min(this.f115980b.size(), j10) + " content=" + lVar.j2().u() + Typography.F);
    }

    @Override // okio.n, okio.m
    @qd.l
    public l buffer() {
        return this.f115980b;
    }

    @Override // okio.n
    @qd.l
    public String c2(@qd.l Charset charset) throws IOException {
        Intrinsics.p(charset, "charset");
        this.f115980b.o3(this.f115979a);
        return this.f115980b.c2(charset);
    }

    @Override // okio.n
    public boolean c4() {
        if (this.f115981c) {
            throw new IllegalStateException("closed");
        }
        return this.f115980b.c4() && this.f115979a.D4(this.f115980b, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1;
    }

    @Override // okio.c1, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f115981c) {
            return;
        }
        this.f115981c = true;
        this.f115979a.close();
        this.f115980b.c();
    }

    @Override // okio.n
    public int f2() throws EOFException {
        M3(1L);
        byte bY = this.f115980b.y(0L);
        if ((bY & 224) == 192) {
            M3(2L);
        } else if ((bY & 240) == 224) {
            M3(3L);
        } else if ((bY & 248) == 240) {
            M3(4L);
        }
        return this.f115980b.f2();
    }

    @Override // okio.n, okio.m
    @qd.l
    public l getBuffer() {
        return this.f115980b;
    }

    @Override // okio.n
    @qd.m
    public <T> T h3(@qd.l g1<T> options) throws EOFException {
        Intrinsics.p(options, "options");
        int iN4 = N4(options.j());
        if (iN4 == -1) {
            return null;
        }
        return options.get(iN4);
    }

    @Override // okio.n
    public long h4() throws EOFException {
        byte bY;
        M3(1L);
        long j10 = 0;
        while (true) {
            long j11 = j10 + 1;
            if (!request(j11)) {
                break;
            }
            bY = this.f115980b.y(j10);
            if ((bY < 48 || bY > 57) && !(j10 == 0 && bY == 45)) {
                break;
            }
            j10 = j11;
        }
        if (j10 == 0) {
            CharsKt.a(16);
            String string = Integer.toString(bY, 16);
            Intrinsics.o(string, "toString(...)");
            throw new NumberFormatException("Expected a digit or '-' but was 0x".concat(string));
        }
        return this.f115980b.h4();
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.f115981c;
    }

    @Override // okio.n
    @qd.l
    public o j2() throws IOException {
        this.f115980b.o3(this.f115979a);
        return this.f115980b.j2();
    }

    @Override // okio.n
    public short l1() throws EOFException {
        M3(2L);
        return this.f115980b.l1();
    }

    @Override // okio.n
    public long o1() throws EOFException {
        M3(8L);
        return this.f115980b.o1();
    }

    @Override // okio.n
    @qd.l
    public n peek() {
        return o0.c(new t0(this));
    }

    @Override // okio.n
    public long q1(@qd.l o targetBytes, long j10) {
        Intrinsics.p(targetBytes, "targetBytes");
        if (this.f115981c) {
            throw new IllegalStateException("closed");
        }
        while (true) {
            long jQ1 = this.f115980b.q1(targetBytes, j10);
            if (jQ1 != -1) {
                return jQ1;
            }
            long size = this.f115980b.size();
            if (this.f115979a.D4(this.f115980b, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                return -1L;
            }
            j10 = Math.max(j10, size);
        }
    }

    @Override // okio.n
    @qd.l
    public InputStream r0() {
        return new a();
    }

    @Override // okio.n
    @qd.l
    public String r2() throws IOException {
        this.f115980b.o3(this.f115979a);
        return this.f115980b.r2();
    }

    @Override // okio.n
    public int read(@qd.l byte[] sink) {
        Intrinsics.p(sink, "sink");
        return read(sink, 0, sink.length);
    }

    @Override // okio.n
    public byte readByte() throws EOFException {
        M3(1L);
        return this.f115980b.readByte();
    }

    @Override // okio.n
    public void readFully(@qd.l byte[] sink) throws EOFException {
        Intrinsics.p(sink, "sink");
        try {
            M3(sink.length);
            this.f115980b.readFully(sink);
        } catch (EOFException e10) {
            int i10 = 0;
            while (this.f115980b.size() > 0) {
                l lVar = this.f115980b;
                int i11 = lVar.read(sink, i10, (int) lVar.size());
                if (i11 == -1) {
                    throw new AssertionError();
                }
                i10 += i11;
            }
            throw e10;
        }
    }

    @Override // okio.n
    public int readInt() throws EOFException {
        M3(4L);
        return this.f115980b.readInt();
    }

    @Override // okio.n
    public long readLong() throws EOFException {
        M3(8L);
        return this.f115980b.readLong();
    }

    @Override // okio.n
    public short readShort() throws EOFException {
        M3(2L);
        return this.f115980b.readShort();
    }

    @Override // okio.n
    public boolean request(long j10) {
        if (j10 < 0) {
            throw new IllegalArgumentException(androidx.camera.camera2.internal.u.a("byteCount < 0: ", j10).toString());
        }
        if (this.f115981c) {
            throw new IllegalStateException("closed");
        }
        while (this.f115980b.size() < j10) {
            if (this.f115979a.D4(this.f115980b, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                return false;
            }
        }
        return true;
    }

    @Override // okio.n
    public void skip(long j10) throws EOFException {
        if (this.f115981c) {
            throw new IllegalStateException("closed");
        }
        while (j10 > 0) {
            if (this.f115980b.size() == 0 && this.f115979a.D4(this.f115980b, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                throw new EOFException();
            }
            long jMin = Math.min(j10, this.f115980b.size());
            this.f115980b.skip(jMin);
            j10 -= jMin;
        }
    }

    @Override // okio.n
    public long t1(byte b10) {
        return U2(b10, 0L, Long.MAX_VALUE);
    }

    @Override // okio.n
    @qd.l
    public String t2(long j10, @qd.l Charset charset) throws EOFException {
        Intrinsics.p(charset, "charset");
        M3(j10);
        return this.f115980b.t2(j10, charset);
    }

    @qd.l
    public String toString() {
        return "buffer(" + this.f115979a + ')';
    }

    @Override // okio.n
    @qd.l
    public String v1(long j10) throws EOFException {
        M3(j10);
        l lVar = this.f115980b;
        lVar.getClass();
        return lVar.t2(j10, Charsets.f108688b);
    }

    @Override // okio.n
    @qd.l
    public String v3() {
        return a3(Long.MAX_VALUE);
    }

    @Override // okio.n
    public boolean w3(long j10, @qd.l o bytes, int i10, int i11) {
        Intrinsics.p(bytes, "bytes");
        if (this.f115981c) {
            throw new IllegalStateException("closed");
        }
        if (j10 < 0 || i10 < 0 || i11 < 0 || bytes.s() - i10 < i11) {
            return false;
        }
        for (int i12 = 0; i12 < i11; i12++) {
            long j11 = ((long) i12) + j10;
            if (!request(1 + j11) || this.f115980b.y(j11) != bytes.G(i10 + i12)) {
                return false;
            }
        }
        return true;
    }

    @Override // okio.n
    public long x2(@qd.l a1 sink) throws IOException {
        Intrinsics.p(sink, "sink");
        long j10 = 0;
        while (this.f115979a.D4(this.f115980b, PlaybackStateCompat.ACTION_PLAY_FROM_URI) != -1) {
            long jE = this.f115980b.e();
            if (jE > 0) {
                j10 += jE;
                sink.m3(this.f115980b, jE);
            }
        }
        if (this.f115980b.size() <= 0) {
            return j10;
        }
        long size = this.f115980b.size() + j10;
        l lVar = this.f115980b;
        sink.m3(lVar, lVar.size());
        return size;
    }

    @Override // okio.n
    public long y0(@qd.l o bytes, long j10) throws IOException {
        Intrinsics.p(bytes, "bytes");
        if (this.f115981c) {
            throw new IllegalStateException("closed");
        }
        while (true) {
            long jY0 = this.f115980b.y0(bytes, j10);
            if (jY0 != -1) {
                return jY0;
            }
            long size = this.f115980b.size();
            if (this.f115979a.D4(this.f115980b, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                return -1L;
            }
            j10 = Math.max(j10, (size - ((long) bytes.s())) + 1);
        }
    }

    @Override // okio.n
    @qd.l
    public byte[] y3(long j10) throws EOFException {
        M3(j10);
        return this.f115980b.y3(j10);
    }

    @Override // okio.n
    public int z4() throws EOFException {
        M3(4L);
        return this.f115980b.z4();
    }

    @Override // okio.n
    public int read(@qd.l byte[] sink, int i10, int i11) {
        Intrinsics.p(sink, "sink");
        long j10 = i11;
        i.e(sink.length, i10, j10);
        if (this.f115980b.size() == 0) {
            if (i11 == 0) {
                return 0;
            }
            if (this.f115979a.D4(this.f115980b, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                return -1;
            }
        }
        return this.f115980b.read(sink, i10, (int) Math.min(j10, this.f115980b.size()));
    }

    /* JADX INFO: compiled from: RealBufferedSource.kt */
    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J'\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"okio/w0$a", "Ljava/io/InputStream;", "", "read", "()I", "", "data", "offset", "byteCount", "([BII)I", "available", "", "close", "()V", "", "toString", "()Ljava/lang/String;", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nRealBufferedSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RealBufferedSource.kt\nokio/RealBufferedSource$inputStream$1\n+ 2 RealBufferedSource.kt\nokio/RealBufferedSource\n+ 3 Util.kt\nokio/-SegmentedByteString\n*L\n1#1,186:1\n62#2:187\n62#2:188\n62#2:189\n62#2:191\n62#2:192\n62#2:193\n62#2:194\n74#3:190\n86#3:195\n*S KotlinDebug\n*F\n+ 1 RealBufferedSource.kt\nokio/RealBufferedSource$inputStream$1\n*L\n150#1:187\n151#1:188\n154#1:189\n161#1:191\n162#1:192\n166#1:193\n171#1:194\n154#1:190\n171#1:195\n*E\n"})
    public static final class a extends InputStream implements AutoCloseable {
        a() {
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            w0 w0Var = w0.this;
            if (w0Var.f115981c) {
                throw new IOException("closed");
            }
            return (int) Math.min(w0Var.f115980b.size(), Integer.MAX_VALUE);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            w0.this.close();
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            w0 w0Var = w0.this;
            if (w0Var.f115981c) {
                throw new IOException("closed");
            }
            if (w0Var.f115980b.size() == 0) {
                w0 w0Var2 = w0.this;
                if (w0Var2.f115979a.D4(w0Var2.f115980b, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                    return -1;
                }
            }
            return w0.this.f115980b.readByte() & 255;
        }

        @qd.l
        public String toString() {
            return w0.this + ".inputStream()";
        }

        @Override // java.io.InputStream
        public int read(@qd.l byte[] data, int i10, int i11) throws IOException {
            Intrinsics.p(data, "data");
            if (!w0.this.f115981c) {
                i.e(data.length, i10, i11);
                if (w0.this.f115980b.size() == 0) {
                    w0 w0Var = w0.this;
                    if (w0Var.f115979a.D4(w0Var.f115980b, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                        return -1;
                    }
                }
                return w0.this.f115980b.read(data, i10, i11);
            }
            throw new IOException("closed");
        }
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(@qd.l ByteBuffer sink) {
        Intrinsics.p(sink, "sink");
        if (this.f115980b.size() == 0 && this.f115979a.D4(this.f115980b, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
            return -1;
        }
        return this.f115980b.read(sink);
    }
}