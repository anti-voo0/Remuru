package okio;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ByteString.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0005\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\u0000\n\u0002\b\u0015\b\u0016\u0018\u0000 \u00172\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0001hB\u0011\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0017\u0010\u0012J\r\u0010\u0018\u001a\u00020\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0000¢\u0006\u0004\b\u001a\u0010\u0019J\r\u0010\u001b\u001a\u00020\u0000¢\u0006\u0004\b\u001b\u0010\u0019J\r\u0010\u001c\u001a\u00020\u0000¢\u0006\u0004\b\u001c\u0010\u0019J\u0017\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u0010H\u0010¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\u00002\u0006\u0010 \u001a\u00020\u0000H\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020\u00002\u0006\u0010 \u001a\u00020\u0000H\u0016¢\u0006\u0004\b#\u0010\"J\u0017\u0010$\u001a\u00020\u00002\u0006\u0010 \u001a\u00020\u0000H\u0016¢\u0006\u0004\b$\u0010\"J\u001f\u0010%\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u0000H\u0010¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0010H\u0016¢\u0006\u0004\b'\u0010\u0012J\u000f\u0010(\u001a\u00020\u0010H\u0016¢\u0006\u0004\b(\u0010\u0012J\u000f\u0010)\u001a\u00020\u0000H\u0016¢\u0006\u0004\b)\u0010\u0019J\u000f\u0010*\u001a\u00020\u0000H\u0016¢\u0006\u0004\b*\u0010\u0019J#\u0010.\u001a\u00020\u00002\b\b\u0002\u0010,\u001a\u00020+2\b\b\u0002\u0010-\u001a\u00020+H\u0017¢\u0006\u0004\b.\u0010/J\u0017\u00102\u001a\u0002012\u0006\u00100\u001a\u00020+H\u0010¢\u0006\u0004\b2\u00103J\u0018\u00105\u001a\u0002012\u0006\u00104\u001a\u00020+H\u0087\u0002¢\u0006\u0004\b5\u00103J\u000f\u00106\u001a\u00020+H\u0010¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\u0003H\u0016¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020\u0003H\u0010¢\u0006\u0004\b:\u00109J\u000f\u0010<\u001a\u00020;H\u0016¢\u0006\u0004\b<\u0010=J\u0017\u0010?\u001a\u00020\t2\u0006\u0010\r\u001a\u00020>H\u0016¢\u0006\u0004\b?\u0010@J'\u0010E\u001a\u00020\t2\u0006\u0010B\u001a\u00020A2\u0006\u0010C\u001a\u00020+2\u0006\u0010D\u001a\u00020+H\u0010¢\u0006\u0004\bE\u0010FJ/\u0010J\u001a\u00020I2\u0006\u0010C\u001a\u00020+2\u0006\u0010G\u001a\u00020\u00002\u0006\u0010H\u001a\u00020+2\u0006\u0010D\u001a\u00020+H\u0016¢\u0006\u0004\bJ\u0010KJ/\u0010L\u001a\u00020I2\u0006\u0010C\u001a\u00020+2\u0006\u0010G\u001a\u00020\u00032\u0006\u0010H\u001a\u00020+2\u0006\u0010D\u001a\u00020+H\u0016¢\u0006\u0004\bL\u0010MJ3\u0010P\u001a\u00020\t2\b\b\u0002\u0010C\u001a\u00020+2\u0006\u0010N\u001a\u00020\u00032\b\b\u0002\u0010O\u001a\u00020+2\u0006\u0010D\u001a\u00020+H\u0016¢\u0006\u0004\bP\u0010QJ\u0015\u0010S\u001a\u00020I2\u0006\u0010R\u001a\u00020\u0000¢\u0006\u0004\bS\u0010TJ\u0015\u0010U\u001a\u00020I2\u0006\u0010R\u001a\u00020\u0003¢\u0006\u0004\bU\u0010VJ\u0015\u0010X\u001a\u00020I2\u0006\u0010W\u001a\u00020\u0000¢\u0006\u0004\bX\u0010TJ\u0015\u0010Y\u001a\u00020I2\u0006\u0010W\u001a\u00020\u0003¢\u0006\u0004\bY\u0010VJ!\u0010[\u001a\u00020+2\u0006\u0010G\u001a\u00020\u00002\b\b\u0002\u0010Z\u001a\u00020+H\u0007¢\u0006\u0004\b[\u0010\\J!\u0010]\u001a\u00020+2\u0006\u0010G\u001a\u00020\u00032\b\b\u0002\u0010Z\u001a\u00020+H\u0017¢\u0006\u0004\b]\u0010^J!\u0010_\u001a\u00020+2\u0006\u0010G\u001a\u00020\u00002\b\b\u0002\u0010Z\u001a\u00020+H\u0007¢\u0006\u0004\b_\u0010\\J!\u0010`\u001a\u00020+2\u0006\u0010G\u001a\u00020\u00032\b\b\u0002\u0010Z\u001a\u00020+H\u0017¢\u0006\u0004\b`\u0010^J\u001a\u0010b\u001a\u00020I2\b\u0010G\u001a\u0004\u0018\u00010aH\u0096\u0002¢\u0006\u0004\bb\u0010cJ\u000f\u0010d\u001a\u00020+H\u0016¢\u0006\u0004\bd\u00107J\u0018\u0010e\u001a\u00020+2\u0006\u0010G\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\be\u0010fJ\u000f\u0010g\u001a\u00020\u0010H\u0016¢\u0006\u0004\bg\u0010\u0012J\u0017\u0010h\u001a\u0002012\u0006\u00104\u001a\u00020+H\u0007¢\u0006\u0004\bh\u00103J\u000f\u0010i\u001a\u00020+H\u0007¢\u0006\u0004\bi\u00107R\u001a\u0010\u0004\u001a\u00020\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\bh\u0010j\u001a\u0004\bk\u00109R\"\u0010d\u001a\u00020+8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bi\u0010_\u001a\u0004\bl\u00107\"\u0004\bm\u0010nR$\u0010s\u001a\u0004\u0018\u00010\u00108\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b<\u0010o\u001a\u0004\bp\u0010\u0012\"\u0004\bq\u0010rR\u0011\u0010u\u001a\u00020+8G¢\u0006\u0006\u001a\u0004\bt\u00107¨\u0006v"}, d2 = {"Lokio/o;", "Ljava/io/Serializable;", "", "", "data", "<init>", "([B)V", "Ljava/io/ObjectInputStream;", "in", "", "U", "(Ljava/io/ObjectInputStream;)V", "Ljava/io/ObjectOutputStream;", "out", "v0", "(Ljava/io/ObjectOutputStream;)V", "", "s0", "()Ljava/lang/String;", "Ljava/nio/charset/Charset;", "charset", "f0", "(Ljava/nio/charset/Charset;)Ljava/lang/String;", "d", "N", "()Lokio/o;", "X", "Y", "Z", "algorithm", "k", "(Ljava/lang/String;)Lokio/o;", "key", "w", "(Lokio/o;)Lokio/o;", "x", "y", "v", "(Ljava/lang/String;Lokio/o;)Lokio/o;", "e", "u", "k0", "q0", "", "beginIndex", "endIndex", "i0", "(II)Lokio/o;", "pos", "", "G", "(I)B", "index", "p", "s", "()I", "r0", "()[B", "F", "Ljava/nio/ByteBuffer;", "c", "()Ljava/nio/ByteBuffer;", "Ljava/io/OutputStream;", "t0", "(Ljava/io/OutputStream;)V", "Lokio/l;", "buffer", "offset", "byteCount", "u0", "(Lokio/l;II)V", "other", "otherOffset", "", "R", "(ILokio/o;II)Z", "S", "(I[BII)Z", "target", "targetOffset", "g", "(I[BII)V", "prefix", "c0", "(Lokio/o;)Z", "d0", "([B)Z", "suffix", "n", "o", "fromIndex", "A", "(Lokio/o;I)I", "C", "([BI)I", "I", "K", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "f", "(Lokio/o;)I", "toString", "a", "b", "[B", "q", "r", "V", "(I)V", "Ljava/lang/String;", "t", "W", "(Ljava/lang/String;)V", "utf8", "b0", "size", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nByteString.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ByteString.kt\nokio/ByteString\n+ 2 ByteString.kt\nokio/internal/-ByteString\n+ 3 Util.kt\nokio/-SegmentedByteString\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,364:1\n43#2,7:365\n53#2:372\n56#2:373\n64#2,4:374\n68#2:379\n70#2:381\n76#2,23:382\n104#2,23:405\n131#2,2:428\n133#2,9:431\n145#2:440\n148#2:441\n151#2:442\n154#2:443\n162#2:444\n172#2,3:445\n171#2:448\n185#2,2:449\n190#2:451\n194#2:452\n198#2:453\n202#2:454\n206#2,7:455\n219#2:462\n223#2,8:463\n235#2,4:471\n244#2,5:475\n253#2,6:480\n259#2,9:487\n322#2,8:496\n131#2,2:504\n133#2,9:507\n333#2,9:516\n68#3:378\n74#3:380\n74#3:486\n1#4:430\n1#4:506\n*S KotlinDebug\n*F\n+ 1 ByteString.kt\nokio/ByteString\n*L\n66#1:365,7\n71#1:372\n108#1:373\n110#1:374,4\n110#1:379\n110#1:381\n112#1:382,23\n114#1:405,23\n118#1:428,2\n118#1:431,9\n120#1:440\n129#1:441\n131#1:442\n133#1:443\n152#1:444\n159#1:445,3\n159#1:448\n166#1:449,2\n168#1:451\n170#1:452\n172#1:453\n174#1:454\n180#1:455,7\n183#1:462\n186#1:463,8\n188#1:471,4\n190#1:475,5\n192#1:480,6\n192#1:487,9\n194#1:496,8\n194#1:504,2\n194#1:507,9\n194#1:516,9\n110#1:378\n110#1:380\n192#1:486\n118#1:430\n194#1:506\n*E\n"})
public class o implements Serializable, Comparable<o> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final long f115905e = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final byte[] f115907a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient int f115908b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private transient String f115909c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    public static final a f115904d = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final o f115906f = new o(new byte[0]);

    /* JADX INFO: compiled from: ByteString.kt */
    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\u0010\u0005\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u00072\n\u0010\u0006\u001a\u00020\u0004\"\u00020\u0005H\u0007¢\u0006\u0004\b\b\u0010\tJ'\u0010\r\u001a\u00020\u0007*\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\nH\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u0010\u001a\u00020\u0007*\u00020\u000fH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0013\u0010\u0013\u001a\u00020\u0007*\u00020\u0012H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0017\u001a\u00020\u0007*\u00020\u00122\b\b\u0002\u0010\u0016\u001a\u00020\u0015H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u0019\u001a\u0004\u0018\u00010\u0007*\u00020\u0012H\u0007¢\u0006\u0004\b\u0019\u0010\u0014J\u0013\u0010\u001a\u001a\u00020\u0007*\u00020\u0012H\u0007¢\u0006\u0004\b\u001a\u0010\u0014J\u001b\u0010\u001c\u001a\u00020\u0007*\u00020\u001b2\u0006\u0010\f\u001a\u00020\nH\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u001e\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u001f\u0010\u0014J\u0017\u0010 \u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u0012H\u0007¢\u0006\u0004\b \u0010\u0014J\u001f\u0010!\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0015H\u0007¢\u0006\u0004\b!\u0010\u0018J\u0017\u0010\"\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\"\u0010\u0014J\u0017\u0010$\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\u000fH\u0007¢\u0006\u0004\b$\u0010\u0011J'\u0010&\u001a\u00020\u00072\u0006\u0010%\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0007¢\u0006\u0004\b&\u0010\u000eJ\u001f\u0010(\u001a\u00020\u00072\u0006\u0010'\u001a\u00020\u001b2\u0006\u0010\f\u001a\u00020\nH\u0007¢\u0006\u0004\b(\u0010\u001dR\u0014\u0010)\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010,\u001a\u00020+8\u0002X\u0082T¢\u0006\u0006\n\u0004\b,\u0010-¨\u0006."}, d2 = {"Lokio/o$a;", "", "<init>", "()V", "", "", "data", "Lokio/o;", "n", "([B)Lokio/o;", "", "offset", "byteCount", "o", "([BII)Lokio/o;", "Ljava/nio/ByteBuffer;", "m", "(Ljava/nio/ByteBuffer;)Lokio/o;", "", "l", "(Ljava/lang/String;)Lokio/o;", "Ljava/nio/charset/Charset;", "charset", "j", "(Ljava/lang/String;Ljava/nio/charset/Charset;)Lokio/o;", "h", "i", "Ljava/io/InputStream;", "q", "(Ljava/io/InputStream;I)Lokio/o;", "string", "a", "b", "c", "d", "buffer", "e", "array", "f", "inputstream", "g", "EMPTY", "Lokio/o;", "", "serialVersionUID", "J", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nByteString.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ByteString.kt\nokio/ByteString$Companion\n+ 2 ByteString.kt\nokio/internal/-ByteString\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,364:1\n271#2:365\n275#2,3:366\n282#2,3:369\n289#2,2:372\n295#2:374\n297#2,7:376\n1#3:375\n1#3:383\n*S KotlinDebug\n*F\n+ 1 ByteString.kt\nokio/ByteString$Companion\n*L\n234#1:365\n239#1:366,3\n251#1:369,3\n259#1:372,2\n262#1:374\n262#1:376,7\n262#1:375\n*E\n"})
    public static final class a {
        private a() {
        }

        public static /* synthetic */ o k(a aVar, String str, Charset charset, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                charset = Charsets.f108688b;
            }
            return aVar.j(str, charset);
        }

        public static /* synthetic */ o p(a aVar, byte[] bArr, int i10, int i11, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                i10 = 0;
            }
            if ((i12 & 2) != 0) {
                i11 = i.f();
            }
            return aVar.o(bArr, i10, i11);
        }

        @Deprecated(level = DeprecationLevel.ERROR, message = "moved to extension function", replaceWith = @ReplaceWith(expression = "string.decodeBase64()", imports = {"okio.ByteString.Companion.decodeBase64"}))
        @qd.m
        @JvmName(name = "-deprecated_decodeBase64")
        public final o a(@qd.l String string) {
            Intrinsics.p(string, "string");
            return h(string);
        }

        @Deprecated(level = DeprecationLevel.ERROR, message = "moved to extension function", replaceWith = @ReplaceWith(expression = "string.decodeHex()", imports = {"okio.ByteString.Companion.decodeHex"}))
        @qd.l
        @JvmName(name = "-deprecated_decodeHex")
        public final o b(@qd.l String string) {
            Intrinsics.p(string, "string");
            return i(string);
        }

        @Deprecated(level = DeprecationLevel.ERROR, message = "moved to extension function", replaceWith = @ReplaceWith(expression = "string.encode(charset)", imports = {"okio.ByteString.Companion.encode"}))
        @qd.l
        @JvmName(name = "-deprecated_encodeString")
        public final o c(@qd.l String string, @qd.l Charset charset) {
            Intrinsics.p(string, "string");
            Intrinsics.p(charset, "charset");
            return j(string, charset);
        }

        @Deprecated(level = DeprecationLevel.ERROR, message = "moved to extension function", replaceWith = @ReplaceWith(expression = "string.encodeUtf8()", imports = {"okio.ByteString.Companion.encodeUtf8"}))
        @qd.l
        @JvmName(name = "-deprecated_encodeUtf8")
        public final o d(@qd.l String string) {
            Intrinsics.p(string, "string");
            return l(string);
        }

        @Deprecated(level = DeprecationLevel.ERROR, message = "moved to extension function", replaceWith = @ReplaceWith(expression = "buffer.toByteString()", imports = {"okio.ByteString.Companion.toByteString"}))
        @qd.l
        @JvmName(name = "-deprecated_of")
        public final o e(@qd.l ByteBuffer buffer) {
            Intrinsics.p(buffer, "buffer");
            return m(buffer);
        }

        @Deprecated(level = DeprecationLevel.ERROR, message = "moved to extension function", replaceWith = @ReplaceWith(expression = "array.toByteString(offset, byteCount)", imports = {"okio.ByteString.Companion.toByteString"}))
        @qd.l
        @JvmName(name = "-deprecated_of")
        public final o f(@qd.l byte[] array, int i10, int i11) {
            Intrinsics.p(array, "array");
            return o(array, i10, i11);
        }

        @Deprecated(level = DeprecationLevel.ERROR, message = "moved to extension function", replaceWith = @ReplaceWith(expression = "inputstream.readByteString(byteCount)", imports = {"okio.ByteString.Companion.readByteString"}))
        @qd.l
        @JvmName(name = "-deprecated_read")
        public final o g(@qd.l InputStream inputstream, int i10) {
            Intrinsics.p(inputstream, "inputstream");
            return q(inputstream, i10);
        }

        @JvmStatic
        @qd.m
        public final o h(@qd.l String str) {
            Intrinsics.p(str, "<this>");
            byte[] bArrA = okio.a.a(str);
            if (bArrA != null) {
                return new o(bArrA);
            }
            return null;
        }

        @JvmStatic
        @qd.l
        public final o i(@qd.l String str) {
            Intrinsics.p(str, "<this>");
            if (str.length() % 2 != 0) {
                throw new IllegalArgumentException("Unexpected hex string: ".concat(str).toString());
            }
            int length = str.length() / 2;
            byte[] bArr = new byte[length];
            for (int i10 = 0; i10 < length; i10++) {
                int i11 = i10 * 2;
                bArr[i10] = (byte) (okio.internal.c.I(str.charAt(i11 + 1)) + (okio.internal.c.I(str.charAt(i11)) << 4));
            }
            return new o(bArr);
        }

        @JvmStatic
        @qd.l
        @JvmName(name = "encodeString")
        public final o j(@qd.l String str, @qd.l Charset charset) {
            Intrinsics.p(str, "<this>");
            Intrinsics.p(charset, "charset");
            byte[] bytes = str.getBytes(charset);
            Intrinsics.o(bytes, "getBytes(...)");
            return new o(bytes);
        }

        @JvmStatic
        @qd.l
        public final o l(@qd.l String str) {
            Intrinsics.p(str, "<this>");
            o oVar = new o(j1.a(str));
            oVar.W(str);
            return oVar;
        }

        @JvmStatic
        @qd.l
        @JvmName(name = "of")
        public final o m(@qd.l ByteBuffer byteBuffer) {
            Intrinsics.p(byteBuffer, "<this>");
            byte[] bArr = new byte[byteBuffer.remaining()];
            byteBuffer.get(bArr);
            return new o(bArr);
        }

        @JvmStatic
        @qd.l
        public final o n(@qd.l byte... data) {
            Intrinsics.p(data, "data");
            byte[] bArrCopyOf = Arrays.copyOf(data, data.length);
            Intrinsics.o(bArrCopyOf, "copyOf(...)");
            return new o(bArrCopyOf);
        }

        @JvmStatic
        @qd.l
        @JvmName(name = "of")
        public final o o(@qd.l byte[] bArr, int i10, int i11) {
            Intrinsics.p(bArr, "<this>");
            int iM = i.m(bArr, i11);
            i.e(bArr.length, i10, iM);
            return new o(ArraysKt.f1(bArr, i10, iM + i10));
        }

        @JvmStatic
        @qd.l
        @JvmName(name = "read")
        public final o q(@qd.l InputStream inputStream, int i10) throws IOException {
            Intrinsics.p(inputStream, "<this>");
            if (i10 < 0) {
                throw new IllegalArgumentException(android.support.v4.media.a.a("byteCount < 0: ", i10).toString());
            }
            byte[] bArr = new byte[i10];
            int i11 = 0;
            while (i11 < i10) {
                int i12 = inputStream.read(bArr, i11, i10 - i11);
                if (i12 == -1) {
                    throw new EOFException();
                }
                i11 += i12;
            }
            return new o(bArr);
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public o(@qd.l byte[] data) {
        Intrinsics.p(data, "data");
        this.f115907a = data;
    }

    public static /* synthetic */ int D(o oVar, o oVar2, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: indexOf");
        }
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        return oVar.A(oVar2, i10);
    }

    public static /* synthetic */ int E(o oVar, byte[] bArr, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: indexOf");
        }
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        return oVar.C(bArr, i10);
    }

    public static /* synthetic */ int L(o oVar, o oVar2, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: lastIndexOf");
        }
        if ((i11 & 2) != 0) {
            i10 = i.f();
        }
        return oVar.I(oVar2, i10);
    }

    public static /* synthetic */ int M(o oVar, byte[] bArr, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: lastIndexOf");
        }
        if ((i11 & 2) != 0) {
            i10 = i.f();
        }
        return oVar.K(bArr, i10);
    }

    @JvmStatic
    @qd.l
    @JvmName(name = "of")
    public static final o O(@qd.l ByteBuffer byteBuffer) {
        return f115904d.m(byteBuffer);
    }

    @JvmStatic
    @qd.l
    public static final o P(@qd.l byte... bArr) {
        return f115904d.n(bArr);
    }

    @JvmStatic
    @qd.l
    @JvmName(name = "of")
    public static final o Q(@qd.l byte[] bArr, int i10, int i11) {
        return f115904d.o(bArr, i10, i11);
    }

    @JvmStatic
    @qd.l
    @JvmName(name = "read")
    public static final o T(@qd.l InputStream inputStream, int i10) throws IOException {
        return f115904d.q(inputStream, i10);
    }

    private final void U(ObjectInputStream objectInputStream) throws IllegalAccessException, NoSuchFieldException, IOException {
        o oVarQ = f115904d.q(objectInputStream, objectInputStream.readInt());
        Field declaredField = o.class.getDeclaredField("a");
        declaredField.setAccessible(true);
        declaredField.set(this, oVarQ.f115907a);
    }

    public static /* synthetic */ void h(o oVar, int i10, byte[] bArr, int i11, int i12, int i13, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copyInto");
        }
        if ((i13 & 1) != 0) {
            i10 = 0;
        }
        if ((i13 & 4) != 0) {
            i11 = 0;
        }
        oVar.g(i10, bArr, i11, i12);
    }

    @JvmStatic
    @qd.m
    public static final o i(@qd.l String str) {
        return f115904d.h(str);
    }

    @JvmStatic
    @qd.l
    public static final o j(@qd.l String str) {
        return f115904d.i(str);
    }

    public static /* synthetic */ o j0(o oVar, int i10, int i11, int i12, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: substring");
        }
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = i.f();
        }
        return oVar.i0(i10, i11);
    }

    @JvmStatic
    @qd.l
    @JvmName(name = "encodeString")
    public static final o l(@qd.l String str, @qd.l Charset charset) {
        return f115904d.j(str, charset);
    }

    @JvmStatic
    @qd.l
    public static final o m(@qd.l String str) {
        return f115904d.l(str);
    }

    private final void v0(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeInt(this.f115907a.length);
        objectOutputStream.write(this.f115907a);
    }

    @JvmOverloads
    public final int A(@qd.l o other, int i10) {
        Intrinsics.p(other, "other");
        return C(other.F(), i10);
    }

    @JvmOverloads
    public final int B(@qd.l byte[] other) {
        Intrinsics.p(other, "other");
        return E(this, other, 0, 2, null);
    }

    @JvmOverloads
    public int C(@qd.l byte[] other, int i10) {
        Intrinsics.p(other, "other");
        int length = this.f115907a.length - other.length;
        int iMax = Math.max(i10, 0);
        if (iMax > length) {
            return -1;
        }
        while (!i.d(this.f115907a, iMax, other, 0, other.length)) {
            if (iMax == length) {
                return -1;
            }
            iMax++;
        }
        return iMax;
    }

    @qd.l
    public byte[] F() {
        return this.f115907a;
    }

    public byte G(int i10) {
        return this.f115907a[i10];
    }

    @JvmOverloads
    public final int H(@qd.l o other) {
        Intrinsics.p(other, "other");
        return L(this, other, 0, 2, null);
    }

    @JvmOverloads
    public final int I(@qd.l o other, int i10) {
        Intrinsics.p(other, "other");
        return K(other.F(), i10);
    }

    @JvmOverloads
    public final int J(@qd.l byte[] other) {
        Intrinsics.p(other, "other");
        return M(this, other, 0, 2, null);
    }

    @JvmOverloads
    public int K(@qd.l byte[] other, int i10) {
        Intrinsics.p(other, "other");
        for (int iMin = Math.min(i.l(this, i10), this.f115907a.length - other.length); -1 < iMin; iMin--) {
            if (i.d(this.f115907a, iMin, other, 0, other.length)) {
                return iMin;
            }
        }
        return -1;
    }

    @qd.l
    public final o N() {
        return k("MD5");
    }

    public boolean R(int i10, @qd.l o other, int i11, int i12) {
        Intrinsics.p(other, "other");
        return other.S(i11, this.f115907a, i10, i12);
    }

    public boolean S(int i10, @qd.l byte[] other, int i11, int i12) {
        Intrinsics.p(other, "other");
        if (i10 < 0) {
            return false;
        }
        byte[] bArr = this.f115907a;
        return i10 <= bArr.length - i12 && i11 >= 0 && i11 <= other.length - i12 && i.d(bArr, i10, other, i11, i12);
    }

    public final void V(int i10) {
        this.f115908b = i10;
    }

    public final void W(@qd.m String str) {
        this.f115909c = str;
    }

    @qd.l
    public final o X() {
        return k("SHA-1");
    }

    @qd.l
    public final o Y() {
        return k("SHA-256");
    }

    @qd.l
    public final o Z() {
        return k("SHA-512");
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to operator function", replaceWith = @ReplaceWith(expression = "this[index]", imports = {}))
    @JvmName(name = "-deprecated_getByte")
    public final byte a(int i10) {
        return G(i10);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "size", imports = {}))
    @JvmName(name = "-deprecated_size")
    public final int b() {
        return s();
    }

    @JvmName(name = "size")
    public final int b0() {
        return s();
    }

    @qd.l
    public ByteBuffer c() {
        ByteBuffer byteBufferAsReadOnlyBuffer = ByteBuffer.wrap(this.f115907a).asReadOnlyBuffer();
        Intrinsics.o(byteBufferAsReadOnlyBuffer, "asReadOnlyBuffer(...)");
        return byteBufferAsReadOnlyBuffer;
    }

    public final boolean c0(@qd.l o prefix) {
        Intrinsics.p(prefix, "prefix");
        return R(0, prefix, 0, prefix.s());
    }

    @qd.l
    public String d() {
        return okio.a.c(this.f115907a, null, 1, null);
    }

    public final boolean d0(@qd.l byte[] prefix) {
        Intrinsics.p(prefix, "prefix");
        return S(0, prefix, 0, prefix.length);
    }

    @qd.l
    public String e() {
        return okio.a.b(this.f115907a, okio.a.f());
    }

    public boolean equals(@qd.m Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof o) {
            o oVar = (o) obj;
            int iS = oVar.s();
            byte[] bArr = this.f115907a;
            if (iS == bArr.length && oVar.S(0, bArr, 0, bArr.length)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public int compareTo(@qd.l o other) {
        Intrinsics.p(other, "other");
        int iS = s();
        int iS2 = other.s();
        int iMin = Math.min(iS, iS2);
        for (int i10 = 0; i10 < iMin; i10++) {
            int iG = G(i10) & 255;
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

    @qd.l
    public String f0(@qd.l Charset charset) {
        Intrinsics.p(charset, "charset");
        return new String(this.f115907a, charset);
    }

    public void g(int i10, @qd.l byte[] target, int i11, int i12) {
        Intrinsics.p(target, "target");
        ArraysKt.v0(this.f115907a, target, i11, i10, i12 + i10);
    }

    @JvmOverloads
    @qd.l
    public final o g0() {
        return j0(this, 0, 0, 3, null);
    }

    @JvmOverloads
    @qd.l
    public final o h0(int i10) {
        return j0(this, i10, 0, 2, null);
    }

    public int hashCode() {
        int i10 = this.f115908b;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = Arrays.hashCode(this.f115907a);
        this.f115908b = iHashCode;
        return iHashCode;
    }

    @JvmOverloads
    @qd.l
    public o i0(int i10, int i11) {
        int iL = i.l(this, i11);
        if (i10 < 0) {
            throw new IllegalArgumentException("beginIndex < 0");
        }
        byte[] bArr = this.f115907a;
        if (iL > bArr.length) {
            throw new IllegalArgumentException(androidx.collection.j0.a(new StringBuilder("endIndex > length("), this.f115907a.length, ')').toString());
        }
        if (iL - i10 >= 0) {
            return (i10 == 0 && iL == bArr.length) ? this : new o(ArraysKt.f1(bArr, i10, iL));
        }
        throw new IllegalArgumentException("endIndex < beginIndex");
    }

    @qd.l
    public o k(@qd.l String algorithm) throws NoSuchAlgorithmException {
        Intrinsics.p(algorithm, "algorithm");
        MessageDigest messageDigest = MessageDigest.getInstance(algorithm);
        messageDigest.update(this.f115907a, 0, s());
        byte[] bArrDigest = messageDigest.digest();
        Intrinsics.m(bArrDigest);
        return new o(bArrDigest);
    }

    @qd.l
    public o k0() {
        int i10 = 0;
        while (true) {
            byte[] bArr = this.f115907a;
            if (i10 >= bArr.length) {
                return this;
            }
            byte b10 = bArr[i10];
            if (b10 >= 65 && b10 <= 90) {
                byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
                Intrinsics.o(bArrCopyOf, "copyOf(...)");
                bArrCopyOf[i10] = (byte) (b10 + 32);
                for (int i11 = i10 + 1; i11 < bArrCopyOf.length; i11++) {
                    byte b11 = bArrCopyOf[i11];
                    if (b11 >= 65 && b11 <= 90) {
                        bArrCopyOf[i11] = (byte) (b11 + 32);
                    }
                }
                return new o(bArrCopyOf);
            }
            i10++;
        }
    }

    public final boolean n(@qd.l o suffix) {
        Intrinsics.p(suffix, "suffix");
        return R(s() - suffix.s(), suffix, 0, suffix.s());
    }

    public final boolean o(@qd.l byte[] suffix) {
        Intrinsics.p(suffix, "suffix");
        return S(s() - suffix.length, suffix, 0, suffix.length);
    }

    @JvmName(name = "getByte")
    public final byte p(int i10) {
        return G(i10);
    }

    @qd.l
    public final byte[] q() {
        return this.f115907a;
    }

    @qd.l
    public o q0() {
        int i10 = 0;
        while (true) {
            byte[] bArr = this.f115907a;
            if (i10 >= bArr.length) {
                return this;
            }
            byte b10 = bArr[i10];
            if (b10 >= 97 && b10 <= 122) {
                byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
                Intrinsics.o(bArrCopyOf, "copyOf(...)");
                bArrCopyOf[i10] = (byte) (b10 - 32);
                for (int i11 = i10 + 1; i11 < bArrCopyOf.length; i11++) {
                    byte b11 = bArrCopyOf[i11];
                    if (b11 >= 97 && b11 <= 122) {
                        bArrCopyOf[i11] = (byte) (b11 - 32);
                    }
                }
                return new o(bArrCopyOf);
            }
            i10++;
        }
    }

    public final int r() {
        return this.f115908b;
    }

    @qd.l
    public byte[] r0() {
        byte[] bArr = this.f115907a;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        Intrinsics.o(bArrCopyOf, "copyOf(...)");
        return bArrCopyOf;
    }

    public int s() {
        return this.f115907a.length;
    }

    @qd.l
    public String s0() {
        String str = this.f115909c;
        if (str != null) {
            return str;
        }
        String strC = j1.c(F());
        this.f115909c = strC;
        return strC;
    }

    @qd.m
    public final String t() {
        return this.f115909c;
    }

    public void t0(@qd.l OutputStream out) throws IOException {
        Intrinsics.p(out, "out");
        out.write(this.f115907a);
    }

    @qd.l
    public String toString() {
        byte[] bArr = this.f115907a;
        if (bArr.length == 0) {
            return "[size=0]";
        }
        int iC = okio.internal.c.c(bArr, 64);
        if (iC != -1) {
            String strS0 = s0();
            String strSubstring = strS0.substring(0, iC);
            Intrinsics.o(strSubstring, "substring(...)");
            String strZ2 = StringsKt.z2(StringsKt.z2(StringsKt.z2(strSubstring, "\\", "\\\\", false, 4, null), "\n", "\\n", false, 4, null), "\r", "\\r", false, 4, null);
            if (iC >= strS0.length()) {
                return a0.c.a("[text=", strZ2, ']');
            }
            return "[size=" + this.f115907a.length + " text=" + strZ2 + "…]";
        }
        if (this.f115907a.length <= 64) {
            return "[hex=" + u() + ']';
        }
        StringBuilder sb2 = new StringBuilder("[size=");
        sb2.append(this.f115907a.length);
        sb2.append(" hex=");
        int iL = i.l(this, 64);
        byte[] bArr2 = this.f115907a;
        if (iL > bArr2.length) {
            throw new IllegalArgumentException(androidx.collection.j0.a(new StringBuilder("endIndex > length("), this.f115907a.length, ')').toString());
        }
        if (iL < 0) {
            throw new IllegalArgumentException("endIndex < beginIndex");
        }
        sb2.append((iL == bArr2.length ? this : new o(ArraysKt.f1(bArr2, 0, iL))).u());
        sb2.append("…]");
        return sb2.toString();
    }

    @qd.l
    public String u() {
        byte[] bArr = this.f115907a;
        char[] cArr = new char[bArr.length * 2];
        int i10 = 0;
        for (byte b10 : bArr) {
            int i11 = i10 + 1;
            cArr[i10] = okio.internal.c.J()[(b10 >> 4) & 15];
            i10 += 2;
            cArr[i11] = okio.internal.c.J()[b10 & com.google.common.base.c.f81826q];
        }
        return StringsKt.L1(cArr);
    }

    public void u0(@qd.l l buffer, int i10, int i11) {
        Intrinsics.p(buffer, "buffer");
        okio.internal.c.H(this, buffer, i10, i11);
    }

    @qd.l
    public o v(@qd.l String algorithm, @qd.l o key) throws NoSuchAlgorithmException {
        Intrinsics.p(algorithm, "algorithm");
        Intrinsics.p(key, "key");
        try {
            Mac mac = Mac.getInstance(algorithm);
            mac.init(new SecretKeySpec(key.r0(), algorithm));
            byte[] bArrDoFinal = mac.doFinal(this.f115907a);
            Intrinsics.o(bArrDoFinal, "doFinal(...)");
            return new o(bArrDoFinal);
        } catch (InvalidKeyException e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    @qd.l
    public o w(@qd.l o key) {
        Intrinsics.p(key, "key");
        return v("HmacSHA1", key);
    }

    @qd.l
    public o x(@qd.l o key) {
        Intrinsics.p(key, "key");
        return v("HmacSHA256", key);
    }

    @qd.l
    public o y(@qd.l o key) {
        Intrinsics.p(key, "key");
        return v("HmacSHA512", key);
    }

    @JvmOverloads
    public final int z(@qd.l o other) {
        Intrinsics.p(other, "other");
        return D(this, other, 0, 2, null);
    }
}