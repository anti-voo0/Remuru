package okio.internal;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.camera.camera2.internal.o3;
import androidx.camera.camera2.internal.u;
import androidx.collection.n3;
import androidx.compose.runtime.snapshots.p0;
import androidx.media3.common.z;
import androidx.media3.exoplayer.audio.z1;
import androidx.media3.exoplayer.g4;
import androidx.media3.extractor.ts.c0;
import java.io.EOFException;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.Typography;
import okio.a1;
import okio.c1;
import okio.h1;
import okio.j1;
import okio.l;
import okio.q0;
import okio.x0;
import okio.y0;
import okio.z0;

/* JADX INFO: compiled from: Buffer.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0018\u001a7\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u001b\u0010\u000f\u001a\u00020\u000e*\u00020\u000b2\u0006\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001aA\u0010\u0015\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0011*\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\f2\u001a\u0010\u0014\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00028\u00000\u0013H\u0080\bø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a%\u0010\u001a\u001a\u00020\u0002*\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u0019\u001a\u00020\bH\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a,\u0010\u001f\u001a\u00020\u000b*\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\fH\u0080\b¢\u0006\u0004\b\u001f\u0010 \u001a\u0014\u0010!\u001a\u00020\f*\u00020\u000bH\u0080\b¢\u0006\u0004\b!\u0010\"\u001a\u0014\u0010$\u001a\u00020#*\u00020\u000bH\u0080\b¢\u0006\u0004\b$\u0010%\u001a\u0014\u0010'\u001a\u00020&*\u00020\u000bH\u0080\b¢\u0006\u0004\b'\u0010(\u001a\u0014\u0010)\u001a\u00020\u0002*\u00020\u000bH\u0080\b¢\u0006\u0004\b)\u0010*\u001a\u0014\u0010+\u001a\u00020\f*\u00020\u000bH\u0080\b¢\u0006\u0004\b+\u0010\"\u001a\u001c\u0010-\u001a\u00020#*\u00020\u000b2\u0006\u0010,\u001a\u00020\fH\u0080\b¢\u0006\u0004\b-\u0010.\u001a\u0014\u00100\u001a\u00020/*\u00020\u000bH\u0080\b¢\u0006\u0004\b0\u00101\u001a\u001c\u00102\u001a\u00020/*\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\fH\u0080\b¢\u0006\u0004\b2\u00103\u001a0\u00106\u001a\u00020\u000b*\u00020\u000b2\u0006\u00105\u001a\u0002042\b\b\u0002\u0010\u001d\u001a\u00020\u00022\b\b\u0002\u0010\u001e\u001a\u00020\u0002H\u0080\b¢\u0006\u0004\b6\u00107\u001a\u001c\u00109\u001a\u00020\u000b*\u00020\u000b2\u0006\u00108\u001a\u00020\fH\u0080\b¢\u0006\u0004\b9\u0010:\u001a\u001c\u0010;\u001a\u00020\u000b*\u00020\u000b2\u0006\u00108\u001a\u00020\fH\u0080\b¢\u0006\u0004\b;\u0010:\u001a\u001c\u0010=\u001a\u00020\u0000*\u00020\u000b2\u0006\u0010<\u001a\u00020\u0002H\u0080\b¢\u0006\u0004\b=\u0010>\u001a\u001c\u0010\u0011\u001a\u00020\u000b*\u00020\u000b2\u0006\u0010?\u001a\u00020\u0004H\u0080\b¢\u0006\u0004\b\u0011\u0010@\u001a,\u0010A\u001a\u00020\u000b*\u00020\u000b2\u0006\u0010?\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u0002H\u0080\b¢\u0006\u0004\bA\u0010B\u001a\u0014\u0010C\u001a\u00020\u0004*\u00020\u000bH\u0080\b¢\u0006\u0004\bC\u0010D\u001a\u001c\u00108\u001a\u00020\u0004*\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\fH\u0080\b¢\u0006\u0004\b8\u0010E\u001a\u001c\u0010G\u001a\u00020\u0002*\u00020\u000b2\u0006\u0010F\u001a\u00020\u0004H\u0080\b¢\u0006\u0004\bG\u0010H\u001a\u001c\u0010I\u001a\u00020/*\u00020\u000b2\u0006\u0010F\u001a\u00020\u0004H\u0080\b¢\u0006\u0004\bI\u0010J\u001a,\u0010K\u001a\u00020\u0002*\u00020\u000b2\u0006\u0010F\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u0002H\u0080\b¢\u0006\u0004\bK\u0010L\u001a\u0014\u0010M\u001a\u00020\f*\u00020\u000bH\u0080\b¢\u0006\u0004\bM\u0010\"\u001a\u0014\u0010N\u001a\u00020\f*\u00020\u000bH\u0080\b¢\u0006\u0004\bN\u0010\"\u001a\u0014\u0010O\u001a\u000204*\u00020\u000bH\u0080\b¢\u0006\u0004\bO\u0010P\u001a\u001c\u0010Q\u001a\u000204*\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\fH\u0080\b¢\u0006\u0004\bQ\u0010R\u001a\u001c\u0010S\u001a\u00020\u0002*\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u0017H\u0080\b¢\u0006\u0004\bS\u0010T\u001a$\u0010U\u001a\u00020/*\u00020\u000b2\u0006\u0010F\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\fH\u0080\b¢\u0006\u0004\bU\u0010V\u001a\u001c\u0010X\u001a\u00020\f*\u00020\u000b2\u0006\u0010F\u001a\u00020WH\u0080\b¢\u0006\u0004\bX\u0010Y\u001a\u001c\u0010Z\u001a\u00020\u000e*\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\fH\u0080\b¢\u0006\u0004\bZ\u0010\u0010\u001a\u0016\u0010[\u001a\u0004\u0018\u00010\u000e*\u00020\u000bH\u0080\b¢\u0006\u0004\b[\u0010\\\u001a\u001c\u0010^\u001a\u00020\u000e*\u00020\u000b2\u0006\u0010]\u001a\u00020\fH\u0080\b¢\u0006\u0004\b^\u0010\u0010\u001a\u0014\u0010_\u001a\u00020\u0002*\u00020\u000bH\u0080\b¢\u0006\u0004\b_\u0010*\u001a,\u0010c\u001a\u00020\u000b*\u00020\u000b2\u0006\u0010`\u001a\u00020\u000e2\u0006\u0010a\u001a\u00020\u00022\u0006\u0010b\u001a\u00020\u0002H\u0080\b¢\u0006\u0004\bc\u0010d\u001a\u001c\u0010f\u001a\u00020\u000b*\u00020\u000b2\u0006\u0010e\u001a\u00020\u0002H\u0080\b¢\u0006\u0004\bf\u0010g\u001a\u001c\u0010i\u001a\u00020\f*\u00020\u000b2\u0006\u0010?\u001a\u00020hH\u0080\b¢\u0006\u0004\bi\u0010j\u001a$\u0010k\u001a\u00020\u000b*\u00020\u000b2\u0006\u0010?\u001a\u00020h2\u0006\u0010\u001e\u001a\u00020\fH\u0080\b¢\u0006\u0004\bk\u0010l\u001a\u001c\u0010n\u001a\u00020\u000b*\u00020\u000b2\u0006\u0010m\u001a\u00020\u0002H\u0080\b¢\u0006\u0004\bn\u0010g\u001a\u001c\u0010p\u001a\u00020\u000b*\u00020\u000b2\u0006\u0010o\u001a\u00020\u0002H\u0080\b¢\u0006\u0004\bp\u0010g\u001a\u001c\u0010r\u001a\u00020\u000b*\u00020\u000b2\u0006\u0010q\u001a\u00020\u0002H\u0080\b¢\u0006\u0004\br\u0010g\u001a\u001c\u0010s\u001a\u00020\u000b*\u00020\u000b2\u0006\u00108\u001a\u00020\fH\u0080\b¢\u0006\u0004\bs\u0010:\u001a$\u0010t\u001a\u00020/*\u00020\u000b2\u0006\u0010?\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\fH\u0080\b¢\u0006\u0004\bt\u0010V\u001a$\u0010u\u001a\u00020\f*\u00020\u000b2\u0006\u0010F\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\fH\u0080\b¢\u0006\u0004\bu\u0010v\u001a,\u0010x\u001a\u00020\f*\u00020\u000b2\u0006\u0010m\u001a\u00020#2\u0006\u0010\u0012\u001a\u00020\f2\u0006\u0010w\u001a\u00020\fH\u0080\b¢\u0006\u0004\bx\u0010y\u001a$\u0010z\u001a\u00020\f*\u00020\u000b2\u0006\u0010\u0005\u001a\u0002042\u0006\u0010\u0012\u001a\u00020\fH\u0080\b¢\u0006\u0004\bz\u0010{\u001a$\u0010}\u001a\u00020\f*\u00020\u000b2\u0006\u0010|\u001a\u0002042\u0006\u0010\u0012\u001a\u00020\fH\u0080\b¢\u0006\u0004\b}\u0010{\u001a4\u0010~\u001a\u00020\b*\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\f2\u0006\u0010\u0005\u001a\u0002042\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u0002H\u0080\b¢\u0006\u0004\b~\u0010\u007f\u001a#\u0010\u0082\u0001\u001a\u00020\b*\u00020\u000b2\n\u0010\u0081\u0001\u001a\u0005\u0018\u00010\u0080\u0001H\u0080\b¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001\u001a\u0014\u0010q\u001a\u00020\u0002*\u00020\u000bH\u0080\b¢\u0006\u0004\bq\u0010*\u001a\u0017\u0010\u0084\u0001\u001a\u00020\u000b*\u00020\u000bH\u0080\b¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001\u001a\u0016\u0010\u0086\u0001\u001a\u000204*\u00020\u000bH\u0080\b¢\u0006\u0005\b\u0086\u0001\u0010P\u001a\u001f\u0010\u0087\u0001\u001a\u000204*\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u0002H\u0080\b¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001\u001a!\u0010\u008b\u0001\u001a\u00030\u0089\u0001*\u00020\u000b2\b\u0010\u008a\u0001\u001a\u00030\u0089\u0001H\u0000¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001\u001a\u001f\u0010o\u001a\u00030\u0089\u0001*\u00020\u000b2\b\u0010\u008a\u0001\u001a\u00030\u0089\u0001H\u0000¢\u0006\u0005\bo\u0010\u008c\u0001\u001a\u0018\u0010\u008d\u0001\u001a\u00020\u0002*\u00030\u0089\u0001H\u0080\b¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001\u001a \u0010\u008f\u0001\u001a\u00020\u0002*\u00030\u0089\u00012\u0006\u0010\u001d\u001a\u00020\fH\u0080\b¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001\u001a!\u0010\u0092\u0001\u001a\u00020\f*\u00030\u0089\u00012\u0007\u0010\u0091\u0001\u001a\u00020\fH\u0080\b¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001\u001a!\u0010\u0095\u0001\u001a\u00020\f*\u00030\u0089\u00012\u0007\u0010\u0094\u0001\u001a\u00020\u0002H\u0080\b¢\u0006\u0006\b\u0095\u0001\u0010\u0096\u0001\u001a\u0016\u0010m\u001a\u00020/*\u00030\u0089\u0001H\u0080\b¢\u0006\u0005\bm\u0010\u0097\u0001\"&\u0010\u009d\u0001\u001a\u00020\u00048\u0000X\u0081\u0004¢\u0006\u0017\n\u0005\b0\u0010\u0098\u0001\u0012\u0006\b\u009b\u0001\u0010\u009c\u0001\u001a\u0006\b\u0099\u0001\u0010\u009a\u0001\"\u0015\u0010\u009e\u0001\u001a\u00020\u00028\u0000X\u0080T¢\u0006\u0006\n\u0004\bm\u0010[\"\u0015\u0010\u009f\u0001\u001a\u00020\f8\u0000X\u0080T¢\u0006\u0006\n\u0004\b!\u0010^\"\u0016\u0010 \u0001\u001a\u00020\f8\u0000X\u0080T¢\u0006\u0007\n\u0005\b\u0084\u0001\u0010^\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006¡\u0001"}, d2 = {"Lokio/x0;", "segment", "", "segmentPos", "", "bytes", "bytesOffset", "bytesLimit", "", "i0", "(Lokio/x0;I[BII)Z", "Lokio/l;", "", "newline", "", "j0", "(Lokio/l;J)Ljava/lang/String;", "T", "fromIndex", "Lkotlin/Function2;", "lambda", "k0", "(Lokio/l;JLkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "Lokio/q0;", "options", "selectTruncated", "l0", "(Lokio/l;Lokio/q0;Z)I", "out", "offset", "byteCount", "e", "(Lokio/l;Lokio/l;JJ)Lokio/l;", "c", "(Lokio/l;)J", "", "t", "(Lokio/l;)B", "", "E", "(Lokio/l;)S", "C", "(Lokio/l;)I", "D", "pos", "h", "(Lokio/l;J)B", "", "a", "(Lokio/l;)V", "N", "(Lokio/l;J)V", "Lokio/o;", "byteString", "R", "(Lokio/l;Lokio/o;II)Lokio/l;", "v", "Z", "(Lokio/l;J)Lokio/l;", "a0", "minimumCapacity", "Q", "(Lokio/l;I)Lokio/x0;", "source", "(Lokio/l;[B)Lokio/l;", "U", "(Lokio/l;[BII)Lokio/l;", "u", "(Lokio/l;)[B", "(Lokio/l;J)[B", "sink", "o", "(Lokio/l;[B)I", "A", "(Lokio/l;[B)V", "p", "(Lokio/l;[BII)I", "y", "B", "w", "(Lokio/l;)Lokio/o;", "x", "(Lokio/l;J)Lokio/o;", "M", "(Lokio/l;Lokio/q0;)I", "z", "(Lokio/l;Lokio/l;J)V", "Lokio/a1;", "r", "(Lokio/l;Lokio/a1;)J", "G", "I", "(Lokio/l;)Ljava/lang/String;", "limit", "J", "H", "string", "beginIndex", "endIndex", "e0", "(Lokio/l;Ljava/lang/String;II)Lokio/l;", "codePoint", "f0", "(Lokio/l;I)Lokio/l;", "Lokio/c1;", "X", "(Lokio/l;Lokio/c1;)J", "S", "(Lokio/l;Lokio/c1;J)Lokio/l;", "b", "Y", "s", "d0", "i", "b0", "c0", "V", "q", "(Lokio/l;Lokio/l;J)J", "toIndex", "j", "(Lokio/l;BJJ)J", "k", "(Lokio/l;Lokio/o;J)J", "targetBytes", "l", "n", "(Lokio/l;JLokio/o;II)Z", "", "other", "f", "(Lokio/l;Ljava/lang/Object;)Z", "d", "(Lokio/l;)Lokio/l;", "O", "P", "(Lokio/l;I)Lokio/o;", "Lokio/l$a;", "unsafeCursor", "F", "(Lokio/l;Lokio/l$a;)Lokio/l$a;", "m", "(Lokio/l$a;)I", "L", "(Lokio/l$a;J)I", "newSize", "K", "(Lokio/l$a;J)J", "minByteCount", "g", "(Lokio/l$a;I)J", "(Lokio/l$a;)V", "[B", "g0", "()[B", "h0", "()V", "HEX_DIGIT_BYTES", "SEGMENTING_THRESHOLD", "OVERFLOW_ZONE", "OVERFLOW_DIGIT_START", "okio"}, k = 2, mv = {1, 9, 0}, xi = 48)
@JvmName(name = "-Buffer")
@SourceDebugExtension({"SMAP\nBuffer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Buffer.kt\nokio/internal/-Buffer\n+ 2 Util.kt\nokio/-SegmentedByteString\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1730:1\n112#1,20:1753\n112#1,20:1786\n112#1:1806\n114#1,18:1808\n112#1,20:1826\n74#2:1731\n74#2:1732\n74#2:1733\n74#2:1734\n74#2:1735\n74#2:1736\n74#2:1737\n74#2:1738\n74#2:1739\n74#2:1740\n74#2:1741\n74#2:1742\n83#2:1743\n83#2:1744\n77#2:1745\n77#2:1746\n77#2:1747\n77#2:1748\n77#2:1749\n77#2:1750\n77#2:1751\n77#2:1752\n86#2:1773\n89#2:1775\n74#2:1776\n74#2:1777\n74#2:1778\n74#2:1779\n74#2:1780\n74#2:1781\n74#2:1782\n74#2:1783\n74#2:1784\n74#2:1785\n89#2:1807\n86#2:1846\n1#3:1774\n*S KotlinDebug\n*F\n+ 1 Buffer.kt\nokio/internal/-Buffer\n*L\n415#1:1753,20\n1292#1:1786,20\n1323#1:1806\n1323#1:1808,18\n1357#1:1826,20\n178#1:1731\n202#1:1732\n321#1:1733\n326#1:1734\n349#1:1735\n350#1:1736\n351#1:1737\n352#1:1738\n358#1:1739\n359#1:1740\n360#1:1741\n361#1:1742\n385#1:1743\n386#1:1744\n392#1:1745\n393#1:1746\n394#1:1747\n395#1:1748\n396#1:1749\n397#1:1750\n398#1:1751\n399#1:1752\n427#1:1773\n888#1:1775\n906#1:1776\n908#1:1777\n912#1:1778\n914#1:1779\n918#1:1780\n920#1:1781\n924#1:1782\n926#1:1783\n946#1:1784\n949#1:1785\n1336#1:1807\n1676#1:1846\n*E\n"})
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final byte[] f115780a = j1.a("0123456789abcdef");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f115781b = 4096;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f115782c = -922337203685477580L;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long f115783d = -7;

    public static final void A(@qd.l okio.l lVar, @qd.l byte[] sink) throws EOFException {
        Intrinsics.p(lVar, "<this>");
        Intrinsics.p(sink, "sink");
        int i10 = 0;
        while (i10 < sink.length) {
            int i11 = lVar.read(sink, i10, sink.length - i10);
            if (i11 == -1) {
                throw new EOFException();
            }
            i10 += i11;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0094 A[EDGE_INSN: B:43:0x0094->B:37:0x0094 BREAK  A[LOOP:0: B:5:0x0012->B:45:?], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final long B(@qd.l okio.l lVar) throws EOFException {
        int i10;
        Intrinsics.p(lVar, "<this>");
        if (lVar.size() == 0) {
            throw new EOFException();
        }
        int i11 = 0;
        boolean z10 = false;
        long j10 = 0;
        do {
            x0 x0Var = lVar.f115892a;
            Intrinsics.m(x0Var);
            byte[] bArr = x0Var.f115987a;
            int i12 = x0Var.f115988b;
            int i13 = x0Var.f115989c;
            while (i12 < i13) {
                byte b10 = bArr[i12];
                if (b10 >= 48 && b10 <= 57) {
                    i10 = b10 - 48;
                } else if (b10 >= 97 && b10 <= 102) {
                    i10 = b10 - 87;
                } else if (b10 >= 65 && b10 <= 70) {
                    i10 = b10 - 55;
                } else {
                    if (i11 == 0) {
                        throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x".concat(okio.i.u(b10)));
                    }
                    z10 = true;
                    if (i12 != i13) {
                        lVar.f115892a = x0Var.b();
                        y0.d(x0Var);
                    } else {
                        x0Var.f115988b = i12;
                    }
                    if (!z10) {
                        break;
                    }
                }
                if (((-1152921504606846976L) & j10) != 0) {
                    okio.l lVar2 = new okio.l();
                    lVar2.t0(j10);
                    lVar2.p0(b10);
                    throw new NumberFormatException("Number too large: ".concat(lVar2.r2()));
                }
                j10 = (j10 << 4) | ((long) i10);
                i12++;
                i11++;
            }
            if (i12 != i13) {
            }
            if (!z10) {
            }
        } while (lVar.f115892a != null);
        lVar.a0(lVar.size() - ((long) i11));
        return j10;
    }

    public static final int C(@qd.l okio.l lVar) throws EOFException {
        Intrinsics.p(lVar, "<this>");
        if (lVar.size() < 4) {
            throw new EOFException();
        }
        x0 x0Var = lVar.f115892a;
        Intrinsics.m(x0Var);
        int i10 = x0Var.f115988b;
        int i11 = x0Var.f115989c;
        if (i11 - i10 < 4) {
            return (lVar.readByte() & 255) | ((lVar.readByte() & 255) << 24) | ((lVar.readByte() & 255) << 16) | ((lVar.readByte() & 255) << 8);
        }
        byte[] bArr = x0Var.f115987a;
        int i12 = i10 + 3;
        int i13 = ((bArr[i10 + 1] & 255) << 16) | ((bArr[i10] & 255) << 24) | ((bArr[i10 + 2] & 255) << 8);
        int i14 = i10 + 4;
        int i15 = (bArr[i12] & 255) | i13;
        lVar.a0(lVar.size() - 4);
        if (i14 != i11) {
            x0Var.f115988b = i14;
            return i15;
        }
        lVar.f115892a = x0Var.b();
        y0.d(x0Var);
        return i15;
    }

    public static final long D(@qd.l okio.l lVar) throws EOFException {
        Intrinsics.p(lVar, "<this>");
        if (lVar.size() < 8) {
            throw new EOFException();
        }
        x0 x0Var = lVar.f115892a;
        Intrinsics.m(x0Var);
        int i10 = x0Var.f115988b;
        int i11 = x0Var.f115989c;
        if (i11 - i10 < 8) {
            return ((((long) lVar.readInt()) & 4294967295L) << 32) | (4294967295L & ((long) lVar.readInt()));
        }
        byte[] bArr = x0Var.f115987a;
        int i12 = i10 + 7;
        long j10 = ((((long) bArr[i10]) & 255) << 56) | ((((long) bArr[i10 + 1]) & 255) << 48) | ((((long) bArr[i10 + 2]) & 255) << 40) | ((((long) bArr[i10 + 3]) & 255) << 32) | ((((long) bArr[i10 + 4]) & 255) << 24) | ((((long) bArr[i10 + 5]) & 255) << 16) | ((((long) bArr[i10 + 6]) & 255) << 8);
        int i13 = i10 + 8;
        long j11 = j10 | (((long) bArr[i12]) & 255);
        lVar.a0(lVar.size() - 8);
        if (i13 != i11) {
            x0Var.f115988b = i13;
            return j11;
        }
        lVar.f115892a = x0Var.b();
        y0.d(x0Var);
        return j11;
    }

    public static final short E(@qd.l okio.l lVar) throws EOFException {
        Intrinsics.p(lVar, "<this>");
        if (lVar.size() < 2) {
            throw new EOFException();
        }
        x0 x0Var = lVar.f115892a;
        Intrinsics.m(x0Var);
        int i10 = x0Var.f115988b;
        int i11 = x0Var.f115989c;
        if (i11 - i10 < 2) {
            return (short) ((lVar.readByte() & 255) | ((lVar.readByte() & 255) << 8));
        }
        byte[] bArr = x0Var.f115987a;
        int i12 = i10 + 1;
        int i13 = (bArr[i10] & 255) << 8;
        int i14 = i10 + 2;
        int i15 = (bArr[i12] & 255) | i13;
        lVar.a0(lVar.size() - 2);
        if (i14 == i11) {
            lVar.f115892a = x0Var.b();
            y0.d(x0Var);
        } else {
            x0Var.f115988b = i14;
        }
        return (short) i15;
    }

    @qd.l
    public static final l.a F(@qd.l okio.l lVar, @qd.l l.a unsafeCursor) {
        Intrinsics.p(lVar, "<this>");
        Intrinsics.p(unsafeCursor, "unsafeCursor");
        l.a aVarN = okio.i.n(unsafeCursor);
        if (aVarN.f115894a != null) {
            throw new IllegalStateException("already attached to a buffer");
        }
        aVarN.f115894a = lVar;
        aVarN.f115895b = false;
        return aVarN;
    }

    @qd.l
    public static final String G(@qd.l okio.l lVar, long j10) throws EOFException {
        Intrinsics.p(lVar, "<this>");
        if (j10 < 0 || j10 > n3.f6103c) {
            throw new IllegalArgumentException(u.a("byteCount: ", j10).toString());
        }
        if (lVar.size() < j10) {
            throw new EOFException();
        }
        if (j10 == 0) {
            return "";
        }
        x0 x0Var = lVar.f115892a;
        Intrinsics.m(x0Var);
        int i10 = x0Var.f115988b;
        if (((long) i10) + j10 > x0Var.f115989c) {
            return n.c(lVar.y3(j10), 0, 0, 3, null);
        }
        int i11 = (int) j10;
        String strB = n.b(x0Var.f115987a, i10, i10 + i11);
        x0Var.f115988b += i11;
        lVar.a0(lVar.size() - j10);
        if (x0Var.f115988b == x0Var.f115989c) {
            lVar.f115892a = x0Var.b();
            y0.d(x0Var);
        }
        return strB;
    }

    public static final int H(@qd.l okio.l lVar) throws EOFException {
        int i10;
        int i11;
        int i12;
        Intrinsics.p(lVar, "<this>");
        if (lVar.size() == 0) {
            throw new EOFException();
        }
        byte bY = lVar.y(0L);
        if ((bY & 128) == 0) {
            i10 = bY & 127;
            i12 = 0;
            i11 = 1;
        } else if ((bY & 224) == 192) {
            i10 = bY & com.google.common.base.c.I;
            i11 = 2;
            i12 = 128;
        } else if ((bY & 240) == 224) {
            i10 = bY & com.google.common.base.c.f81826q;
            i11 = 3;
            i12 = 2048;
        } else {
            if ((bY & 248) != 240) {
                lVar.skip(1L);
                return h1.f115766c;
            }
            i10 = bY & 7;
            i11 = 4;
            i12 = 65536;
        }
        long j10 = i11;
        if (lVar.size() < j10) {
            StringBuilder sbA = o3.a("size < ", i11, ": ");
            sbA.append(lVar.size());
            sbA.append(" (to read code point prefixed 0x");
            sbA.append(okio.i.u(bY));
            sbA.append(')');
            throw new EOFException(sbA.toString());
        }
        for (int i13 = 1; i13 < i11; i13++) {
            long j11 = i13;
            byte bY2 = lVar.y(j11);
            if ((bY2 & 192) != 128) {
                lVar.skip(j11);
                return h1.f115766c;
            }
            i10 = (i10 << 6) | (bY2 & h1.f115764a);
        }
        lVar.skip(j10);
        return i10 > 1114111 ? h1.f115766c : ((55296 > i10 || i10 >= 57344) && i10 >= i12) ? i10 : h1.f115766c;
    }

    @qd.m
    public static final String I(@qd.l okio.l lVar) {
        Intrinsics.p(lVar, "<this>");
        long jT1 = lVar.t1((byte) 10);
        if (jT1 != -1) {
            return j0(lVar, jT1);
        }
        if (lVar.size() != 0) {
            return lVar.t2(lVar.size(), Charsets.f108688b);
        }
        return null;
    }

    @qd.l
    public static final String J(@qd.l okio.l lVar, long j10) throws EOFException {
        Intrinsics.p(lVar, "<this>");
        if (j10 < 0) {
            throw new IllegalArgumentException(u.a("limit < 0: ", j10).toString());
        }
        long j11 = j10 != Long.MAX_VALUE ? j10 + 1 : Long.MAX_VALUE;
        long jU2 = lVar.U2((byte) 10, 0L, j11);
        if (jU2 != -1) {
            return j0(lVar, jU2);
        }
        if (j11 < lVar.size() && lVar.y(j11 - 1) == 13 && lVar.y(j11) == 10) {
            return j0(lVar, j11);
        }
        okio.l lVar2 = new okio.l();
        lVar.o(lVar2, 0L, Math.min(32, lVar.size()));
        throw new EOFException("\\n not found: limit=" + Math.min(lVar.size(), j10) + " content=" + lVar2.j2().u() + Typography.F);
    }

    public static final long K(@qd.l l.a aVar, long j10) {
        Intrinsics.p(aVar, "<this>");
        okio.l lVar = aVar.f115894a;
        if (lVar == null) {
            throw new IllegalStateException("not attached to a buffer");
        }
        if (!aVar.f115895b) {
            throw new IllegalStateException("resizeBuffer() only permitted for read/write buffers");
        }
        long size = lVar.size();
        if (j10 <= size) {
            if (j10 < 0) {
                throw new IllegalArgumentException(u.a("newSize < 0: ", j10).toString());
            }
            long j11 = size - j10;
            while (true) {
                if (j11 <= 0) {
                    break;
                }
                x0 x0Var = lVar.f115892a;
                Intrinsics.m(x0Var);
                x0 x0Var2 = x0Var.f115993g;
                Intrinsics.m(x0Var2);
                int i10 = x0Var2.f115989c;
                long j12 = i10 - x0Var2.f115988b;
                if (j12 > j11) {
                    x0Var2.f115989c = i10 - ((int) j11);
                    break;
                }
                lVar.f115892a = x0Var2.b();
                y0.d(x0Var2);
                j11 -= j12;
            }
            aVar.f(null);
            aVar.f115897d = j10;
            aVar.f115898e = null;
            aVar.f115899f = -1;
            aVar.f115900g = -1;
        } else if (j10 > size) {
            long j13 = j10 - size;
            boolean z10 = true;
            while (j13 > 0) {
                x0 x0VarG0 = lVar.g0(1);
                int iMin = (int) Math.min(j13, 8192 - x0VarG0.f115989c);
                x0VarG0.f115989c += iMin;
                j13 -= (long) iMin;
                if (z10) {
                    aVar.f(x0VarG0);
                    aVar.f115897d = size;
                    aVar.f115898e = x0VarG0.f115987a;
                    int i11 = x0VarG0.f115989c;
                    aVar.f115899f = i11 - iMin;
                    aVar.f115900g = i11;
                    z10 = false;
                }
            }
        }
        lVar.a0(j10);
        return size;
    }

    public static final int L(@qd.l l.a aVar, long j10) {
        x0 x0VarB;
        Intrinsics.p(aVar, "<this>");
        okio.l lVar = aVar.f115894a;
        if (lVar == null) {
            throw new IllegalStateException("not attached to a buffer");
        }
        if (j10 < -1 || j10 > lVar.size()) {
            StringBuilder sbA = p0.a("offset=", j10, " > size=");
            sbA.append(lVar.size());
            throw new ArrayIndexOutOfBoundsException(sbA.toString());
        }
        if (j10 == -1 || j10 == lVar.size()) {
            aVar.f(null);
            aVar.f115897d = j10;
            aVar.f115898e = null;
            aVar.f115899f = -1;
            aVar.f115900g = -1;
            return -1;
        }
        long size = lVar.size();
        x0 x0VarB2 = lVar.f115892a;
        long j11 = 0;
        if (aVar.b() != null) {
            long j12 = aVar.f115897d;
            int i10 = aVar.f115899f;
            x0 x0VarB3 = aVar.b();
            Intrinsics.m(x0VarB3);
            long j13 = j12 - ((long) (i10 - x0VarB3.f115988b));
            if (j13 > j10) {
                x0VarB = x0VarB2;
                x0VarB2 = aVar.b();
                size = j13;
            } else {
                x0VarB = aVar.b();
                j11 = j13;
            }
        } else {
            x0VarB = x0VarB2;
        }
        if (size - j10 > j10 - j11) {
            while (true) {
                Intrinsics.m(x0VarB);
                int i11 = x0VarB.f115989c;
                int i12 = x0VarB.f115988b;
                if (j10 < ((long) (i11 - i12)) + j11) {
                    break;
                }
                j11 += (long) (i11 - i12);
                x0VarB = x0VarB.f115992f;
            }
        } else {
            while (size > j10) {
                Intrinsics.m(x0VarB2);
                x0VarB2 = x0VarB2.f115993g;
                Intrinsics.m(x0VarB2);
                size -= (long) (x0VarB2.f115989c - x0VarB2.f115988b);
            }
            j11 = size;
            x0VarB = x0VarB2;
        }
        if (aVar.f115895b) {
            Intrinsics.m(x0VarB);
            if (x0VarB.f115990d) {
                x0 x0VarF = x0VarB.f();
                if (lVar.f115892a == x0VarB) {
                    lVar.f115892a = x0VarF;
                }
                x0VarB.c(x0VarF);
                x0 x0Var = x0VarF.f115993g;
                Intrinsics.m(x0Var);
                x0Var.b();
                x0VarB = x0VarF;
            }
        }
        aVar.f(x0VarB);
        aVar.f115897d = j10;
        Intrinsics.m(x0VarB);
        aVar.f115898e = x0VarB.f115987a;
        int i13 = x0VarB.f115988b + ((int) (j10 - j11));
        aVar.f115899f = i13;
        int i14 = x0VarB.f115989c;
        aVar.f115900g = i14;
        return i14 - i13;
    }

    public static final int M(@qd.l okio.l lVar, @qd.l q0 options) throws EOFException {
        Intrinsics.p(lVar, "<this>");
        Intrinsics.p(options, "options");
        int iM0 = m0(lVar, options, false, 2, null);
        if (iM0 == -1) {
            return -1;
        }
        lVar.skip(options.l()[iM0].s());
        return iM0;
    }

    public static final void N(@qd.l okio.l lVar, long j10) throws EOFException {
        Intrinsics.p(lVar, "<this>");
        while (j10 > 0) {
            x0 x0Var = lVar.f115892a;
            if (x0Var == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(j10, x0Var.f115989c - x0Var.f115988b);
            long j11 = iMin;
            lVar.a0(lVar.size() - j11);
            j10 -= j11;
            int i10 = x0Var.f115988b + iMin;
            x0Var.f115988b = i10;
            if (i10 == x0Var.f115989c) {
                lVar.f115892a = x0Var.b();
                y0.d(x0Var);
            }
        }
    }

    @qd.l
    public static final okio.o O(@qd.l okio.l lVar) {
        Intrinsics.p(lVar, "<this>");
        if (lVar.size() <= n3.f6103c) {
            return lVar.f0((int) lVar.size());
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + lVar.size()).toString());
    }

    @qd.l
    public static final okio.o P(@qd.l okio.l lVar, int i10) {
        Intrinsics.p(lVar, "<this>");
        if (i10 == 0) {
            return okio.o.f115906f;
        }
        okio.i.e(lVar.size(), 0L, i10);
        x0 x0Var = lVar.f115892a;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (i12 < i10) {
            Intrinsics.m(x0Var);
            int i14 = x0Var.f115989c;
            int i15 = x0Var.f115988b;
            if (i14 == i15) {
                throw new AssertionError("s.limit == s.pos");
            }
            i12 += i14 - i15;
            i13++;
            x0Var = x0Var.f115992f;
        }
        byte[][] bArr = new byte[i13][];
        int[] iArr = new int[i13 * 2];
        x0 x0Var2 = lVar.f115892a;
        int i16 = 0;
        while (i11 < i10) {
            Intrinsics.m(x0Var2);
            bArr[i16] = x0Var2.f115987a;
            i11 += x0Var2.f115989c - x0Var2.f115988b;
            iArr[i16] = Math.min(i11, i10);
            iArr[i16 + i13] = x0Var2.f115988b;
            x0Var2.f115990d = true;
            i16++;
            x0Var2 = x0Var2.f115992f;
        }
        return new z0(bArr, iArr);
    }

    @qd.l
    public static final x0 Q(@qd.l okio.l lVar, int i10) {
        Intrinsics.p(lVar, "<this>");
        if (i10 < 1 || i10 > 8192) {
            throw new IllegalArgumentException("unexpected capacity");
        }
        x0 x0Var = lVar.f115892a;
        if (x0Var == null) {
            x0 x0VarE = y0.e();
            lVar.f115892a = x0VarE;
            x0VarE.f115993g = x0VarE;
            x0VarE.f115992f = x0VarE;
            return x0VarE;
        }
        Intrinsics.m(x0Var);
        x0 x0Var2 = x0Var.f115993g;
        Intrinsics.m(x0Var2);
        if (x0Var2.f115989c + i10 <= 8192 && x0Var2.f115991e) {
            return x0Var2;
        }
        x0 x0VarE2 = y0.e();
        x0Var2.c(x0VarE2);
        return x0VarE2;
    }

    @qd.l
    public static final okio.l R(@qd.l okio.l lVar, @qd.l okio.o byteString, int i10, int i11) {
        Intrinsics.p(lVar, "<this>");
        Intrinsics.p(byteString, "byteString");
        byteString.u0(lVar, i10, i11);
        return lVar;
    }

    @qd.l
    public static final okio.l S(@qd.l okio.l lVar, @qd.l c1 source, long j10) throws IOException {
        Intrinsics.p(lVar, "<this>");
        Intrinsics.p(source, "source");
        while (j10 > 0) {
            long jD4 = source.D4(lVar, j10);
            if (jD4 == -1) {
                throw new EOFException();
            }
            j10 -= jD4;
        }
        return lVar;
    }

    @qd.l
    public static final okio.l T(@qd.l okio.l lVar, @qd.l byte[] source) {
        Intrinsics.p(lVar, "<this>");
        Intrinsics.p(source, "source");
        lVar.o0(source, 0, source.length);
        return lVar;
    }

    @qd.l
    public static final okio.l U(@qd.l okio.l lVar, @qd.l byte[] source, int i10, int i11) {
        Intrinsics.p(lVar, "<this>");
        Intrinsics.p(source, "source");
        long j10 = i11;
        okio.i.e(source.length, i10, j10);
        int i12 = i11 + i10;
        while (i10 < i12) {
            x0 x0VarG0 = lVar.g0(1);
            int iMin = Math.min(i12 - i10, 8192 - x0VarG0.f115989c);
            int i13 = i10 + iMin;
            ArraysKt.v0(source, x0VarG0.f115987a, x0VarG0.f115989c, i10, i13);
            x0VarG0.f115989c += iMin;
            i10 = i13;
        }
        lVar.a0(lVar.size() + j10);
        return lVar;
    }

    public static final void V(@qd.l okio.l lVar, @qd.l okio.l source, long j10) {
        x0 x0Var;
        Intrinsics.p(lVar, "<this>");
        Intrinsics.p(source, "source");
        if (source == lVar) {
            throw new IllegalArgumentException("source == this");
        }
        okio.i.e(source.size(), 0L, j10);
        while (j10 > 0) {
            x0 x0Var2 = source.f115892a;
            Intrinsics.m(x0Var2);
            int i10 = x0Var2.f115989c;
            Intrinsics.m(source.f115892a);
            if (j10 < i10 - r1.f115988b) {
                x0 x0Var3 = lVar.f115892a;
                if (x0Var3 != null) {
                    Intrinsics.m(x0Var3);
                    x0Var = x0Var3.f115993g;
                } else {
                    x0Var = null;
                }
                if (x0Var != null && x0Var.f115991e) {
                    if ((((long) x0Var.f115989c) + j10) - ((long) (x0Var.f115990d ? 0 : x0Var.f115988b)) <= PlaybackStateCompat.ACTION_PLAY_FROM_URI) {
                        x0 x0Var4 = source.f115892a;
                        Intrinsics.m(x0Var4);
                        x0Var4.g(x0Var, (int) j10);
                        source.a0(source.size() - j10);
                        lVar.a0(lVar.size() + j10);
                        return;
                    }
                }
                x0 x0Var5 = source.f115892a;
                Intrinsics.m(x0Var5);
                source.f115892a = x0Var5.e((int) j10);
            }
            x0 x0Var6 = source.f115892a;
            Intrinsics.m(x0Var6);
            long j11 = x0Var6.f115989c - x0Var6.f115988b;
            source.f115892a = x0Var6.b();
            x0 x0Var7 = lVar.f115892a;
            if (x0Var7 == null) {
                lVar.f115892a = x0Var6;
                x0Var6.f115993g = x0Var6;
                x0Var6.f115992f = x0Var6;
            } else {
                Intrinsics.m(x0Var7);
                x0 x0Var8 = x0Var7.f115993g;
                Intrinsics.m(x0Var8);
                x0Var8.c(x0Var6);
                x0Var6.a();
            }
            source.a0(source.size() - j11);
            lVar.a0(lVar.size() + j11);
            j10 -= j11;
        }
    }

    public static okio.l W(okio.l lVar, okio.o byteString, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = byteString.s();
        }
        Intrinsics.p(lVar, "<this>");
        Intrinsics.p(byteString, "byteString");
        byteString.u0(lVar, i10, i11);
        return lVar;
    }

    public static final long X(@qd.l okio.l lVar, @qd.l c1 source) throws IOException {
        Intrinsics.p(lVar, "<this>");
        Intrinsics.p(source, "source");
        long j10 = 0;
        while (true) {
            long jD4 = source.D4(lVar, PlaybackStateCompat.ACTION_PLAY_FROM_URI);
            if (jD4 == -1) {
                return j10;
            }
            j10 += jD4;
        }
    }

    @qd.l
    public static final okio.l Y(@qd.l okio.l lVar, int i10) {
        Intrinsics.p(lVar, "<this>");
        x0 x0VarG0 = lVar.g0(1);
        byte[] bArr = x0VarG0.f115987a;
        int i11 = x0VarG0.f115989c;
        x0VarG0.f115989c = i11 + 1;
        bArr[i11] = (byte) i10;
        lVar.a0(lVar.size() + 1);
        return lVar;
    }

    @qd.l
    public static final okio.l Z(@qd.l okio.l lVar, long j10) {
        boolean z10;
        Intrinsics.p(lVar, "<this>");
        if (j10 == 0) {
            lVar.p0(48);
            return lVar;
        }
        int i10 = 1;
        if (j10 < 0) {
            j10 = -j10;
            if (j10 < 0) {
                lVar.h1("-9223372036854775808");
                return lVar;
            }
            z10 = true;
        } else {
            z10 = false;
        }
        if (j10 >= 100000000) {
            i10 = j10 < g4.f51941s ? j10 < okhttp3.internal.connection.f.f115025w ? j10 < z.f49248k ? 9 : 10 : j10 < 100000000000L ? 11 : 12 : j10 < 1000000000000000L ? j10 < 10000000000000L ? 13 : j10 < 100000000000000L ? 14 : 15 : j10 < 100000000000000000L ? j10 < 10000000000000000L ? 16 : 17 : j10 < 1000000000000000000L ? 18 : 19;
        } else if (j10 >= 10000) {
            i10 = j10 < 1000000 ? j10 < z1.f51198z ? 5 : 6 : j10 < 10000000 ? 7 : 8;
        } else if (j10 >= 100) {
            i10 = j10 < 1000 ? 3 : 4;
        } else if (j10 >= 10) {
            i10 = 2;
        }
        if (z10) {
            i10++;
        }
        x0 x0VarG0 = lVar.g0(i10);
        byte[] bArr = x0VarG0.f115987a;
        int i11 = x0VarG0.f115989c + i10;
        while (j10 != 0) {
            long j11 = 10;
            i11--;
            bArr[i11] = f115780a[(int) (j10 % j11)];
            j10 /= j11;
        }
        if (z10) {
            bArr[i11 - 1] = 45;
        }
        x0VarG0.f115989c += i10;
        lVar.a0(lVar.size() + ((long) i10));
        return lVar;
    }

    public static final void a(@qd.l okio.l lVar) throws EOFException {
        Intrinsics.p(lVar, "<this>");
        lVar.skip(lVar.size());
    }

    @qd.l
    public static final okio.l a0(@qd.l okio.l lVar, long j10) {
        Intrinsics.p(lVar, "<this>");
        if (j10 == 0) {
            lVar.p0(48);
            return lVar;
        }
        long j11 = (j10 >>> 1) | j10;
        long j12 = j11 | (j11 >>> 2);
        long j13 = j12 | (j12 >>> 4);
        long j14 = j13 | (j13 >>> 8);
        long j15 = j14 | (j14 >>> 16);
        long j16 = j15 | (j15 >>> 32);
        long j17 = j16 - ((j16 >>> 1) & 6148914691236517205L);
        long j18 = ((j17 >>> 2) & 3689348814741910323L) + (j17 & 3689348814741910323L);
        long j19 = ((j18 >>> 4) + j18) & 1085102592571150095L;
        long j20 = j19 + (j19 >>> 8);
        long j21 = j20 + (j20 >>> 16);
        int i10 = (int) ((((j21 & 63) + ((j21 >>> 32) & 63)) + ((long) 3)) / ((long) 4));
        x0 x0VarG0 = lVar.g0(i10);
        byte[] bArr = x0VarG0.f115987a;
        int i11 = x0VarG0.f115989c;
        for (int i12 = (i11 + i10) - 1; i12 >= i11; i12--) {
            bArr[i12] = f115780a[(int) (15 & j10)];
            j10 >>>= 4;
        }
        x0VarG0.f115989c += i10;
        lVar.a0(lVar.size() + ((long) i10));
        return lVar;
    }

    public static final void b(@qd.l l.a aVar) {
        Intrinsics.p(aVar, "<this>");
        if (aVar.f115894a == null) {
            throw new IllegalStateException("not attached to a buffer");
        }
        aVar.f115894a = null;
        aVar.f(null);
        aVar.f115897d = -1L;
        aVar.f115898e = null;
        aVar.f115899f = -1;
        aVar.f115900g = -1;
    }

    @qd.l
    public static final okio.l b0(@qd.l okio.l lVar, int i10) {
        Intrinsics.p(lVar, "<this>");
        x0 x0VarG0 = lVar.g0(4);
        byte[] bArr = x0VarG0.f115987a;
        int i11 = x0VarG0.f115989c;
        bArr[i11] = (byte) ((i10 >>> 24) & 255);
        bArr[i11 + 1] = (byte) ((i10 >>> 16) & 255);
        bArr[i11 + 2] = (byte) ((i10 >>> 8) & 255);
        bArr[i11 + 3] = (byte) (i10 & 255);
        x0VarG0.f115989c = i11 + 4;
        lVar.a0(lVar.size() + 4);
        return lVar;
    }

    public static final long c(@qd.l okio.l lVar) {
        Intrinsics.p(lVar, "<this>");
        long size = lVar.size();
        if (size == 0) {
            return 0L;
        }
        x0 x0Var = lVar.f115892a;
        Intrinsics.m(x0Var);
        x0 x0Var2 = x0Var.f115993g;
        Intrinsics.m(x0Var2);
        int i10 = x0Var2.f115989c;
        return (i10 >= 8192 || !x0Var2.f115991e) ? size : size - ((long) (i10 - x0Var2.f115988b));
    }

    @qd.l
    public static final okio.l c0(@qd.l okio.l lVar, long j10) {
        Intrinsics.p(lVar, "<this>");
        x0 x0VarG0 = lVar.g0(8);
        byte[] bArr = x0VarG0.f115987a;
        int i10 = x0VarG0.f115989c;
        bArr[i10] = (byte) ((j10 >>> 56) & 255);
        bArr[i10 + 1] = (byte) ((j10 >>> 48) & 255);
        bArr[i10 + 2] = (byte) ((j10 >>> 40) & 255);
        bArr[i10 + 3] = (byte) ((j10 >>> 32) & 255);
        bArr[i10 + 4] = (byte) ((j10 >>> 24) & 255);
        bArr[i10 + 5] = (byte) ((j10 >>> 16) & 255);
        bArr[i10 + 6] = (byte) ((j10 >>> 8) & 255);
        bArr[i10 + 7] = (byte) (j10 & 255);
        x0VarG0.f115989c = i10 + 8;
        lVar.a0(lVar.size() + 8);
        return lVar;
    }

    @qd.l
    public static final okio.l d(@qd.l okio.l lVar) {
        Intrinsics.p(lVar, "<this>");
        okio.l lVar2 = new okio.l();
        if (lVar.size() == 0) {
            return lVar2;
        }
        x0 x0Var = lVar.f115892a;
        Intrinsics.m(x0Var);
        x0 x0VarD = x0Var.d();
        lVar2.f115892a = x0VarD;
        x0VarD.f115993g = x0VarD;
        x0VarD.f115992f = x0VarD;
        for (x0 x0Var2 = x0Var.f115992f; x0Var2 != x0Var; x0Var2 = x0Var2.f115992f) {
            x0 x0Var3 = x0VarD.f115993g;
            Intrinsics.m(x0Var3);
            Intrinsics.m(x0Var2);
            x0Var3.c(x0Var2.d());
        }
        lVar2.a0(lVar.size());
        return lVar2;
    }

    @qd.l
    public static final okio.l d0(@qd.l okio.l lVar, int i10) {
        Intrinsics.p(lVar, "<this>");
        x0 x0VarG0 = lVar.g0(2);
        byte[] bArr = x0VarG0.f115987a;
        int i11 = x0VarG0.f115989c;
        bArr[i11] = (byte) ((i10 >>> 8) & 255);
        bArr[i11 + 1] = (byte) (i10 & 255);
        x0VarG0.f115989c = i11 + 2;
        lVar.a0(lVar.size() + 2);
        return lVar;
    }

    @qd.l
    public static final okio.l e(@qd.l okio.l lVar, @qd.l okio.l out, long j10, long j11) {
        Intrinsics.p(lVar, "<this>");
        Intrinsics.p(out, "out");
        long j12 = j10;
        okio.i.e(lVar.size(), j12, j11);
        if (j11 != 0) {
            out.a0(out.size() + j11);
            x0 x0Var = lVar.f115892a;
            while (true) {
                Intrinsics.m(x0Var);
                int i10 = x0Var.f115989c;
                int i11 = x0Var.f115988b;
                if (j12 < i10 - i11) {
                    break;
                }
                j12 -= (long) (i10 - i11);
                x0Var = x0Var.f115992f;
            }
            x0 x0Var2 = x0Var;
            long j13 = j11;
            while (j13 > 0) {
                Intrinsics.m(x0Var2);
                x0 x0VarD = x0Var2.d();
                int i12 = x0VarD.f115988b + ((int) j12);
                x0VarD.f115988b = i12;
                x0VarD.f115989c = Math.min(i12 + ((int) j13), x0VarD.f115989c);
                x0 x0Var3 = out.f115892a;
                if (x0Var3 == null) {
                    x0VarD.f115993g = x0VarD;
                    x0VarD.f115992f = x0VarD;
                    out.f115892a = x0VarD;
                } else {
                    Intrinsics.m(x0Var3);
                    x0 x0Var4 = x0Var3.f115993g;
                    Intrinsics.m(x0Var4);
                    x0Var4.c(x0VarD);
                }
                j13 -= (long) (x0VarD.f115989c - x0VarD.f115988b);
                x0Var2 = x0Var2.f115992f;
                j12 = 0;
            }
        }
        return lVar;
    }

    @qd.l
    public static final okio.l e0(@qd.l okio.l lVar, @qd.l String string, int i10, int i11) {
        char cCharAt;
        Intrinsics.p(lVar, "<this>");
        Intrinsics.p(string, "string");
        if (i10 < 0) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("beginIndex < 0: ", i10).toString());
        }
        if (i11 < i10) {
            throw new IllegalArgumentException(androidx.compose.foundation.text.input.j.a("endIndex < beginIndex: ", i11, " < ", i10).toString());
        }
        if (i11 > string.length()) {
            StringBuilder sbA = o3.a("endIndex > string.length: ", i11, " > ");
            sbA.append(string.length());
            throw new IllegalArgumentException(sbA.toString().toString());
        }
        while (i10 < i11) {
            char cCharAt2 = string.charAt(i10);
            if (cCharAt2 < 128) {
                x0 x0VarG0 = lVar.g0(1);
                byte[] bArr = x0VarG0.f115987a;
                int i12 = x0VarG0.f115989c - i10;
                int iMin = Math.min(i11, 8192 - i12);
                int i13 = i10 + 1;
                bArr[i10 + i12] = (byte) cCharAt2;
                while (true) {
                    i10 = i13;
                    if (i10 >= iMin || (cCharAt = string.charAt(i10)) >= 128) {
                        break;
                    }
                    i13 = i10 + 1;
                    bArr[i10 + i12] = (byte) cCharAt;
                }
                int i14 = x0VarG0.f115989c;
                int i15 = (i12 + i10) - i14;
                x0VarG0.f115989c = i14 + i15;
                lVar.a0(lVar.size() + ((long) i15));
            } else {
                if (cCharAt2 < 2048) {
                    x0 x0VarG02 = lVar.g0(2);
                    byte[] bArr2 = x0VarG02.f115987a;
                    int i16 = x0VarG02.f115989c;
                    bArr2[i16] = (byte) ((cCharAt2 >> 6) | 192);
                    bArr2[i16 + 1] = (byte) ((cCharAt2 & '?') | 128);
                    x0VarG02.f115989c = i16 + 2;
                    lVar.a0(lVar.size() + 2);
                } else if (cCharAt2 < 55296 || cCharAt2 > 57343) {
                    x0 x0VarG03 = lVar.g0(3);
                    byte[] bArr3 = x0VarG03.f115987a;
                    int i17 = x0VarG03.f115989c;
                    bArr3[i17] = (byte) ((cCharAt2 >> '\f') | 224);
                    bArr3[i17 + 1] = (byte) ((63 & (cCharAt2 >> 6)) | 128);
                    bArr3[i17 + 2] = (byte) ((cCharAt2 & '?') | 128);
                    x0VarG03.f115989c = i17 + 3;
                    lVar.a0(lVar.size() + 3);
                } else {
                    int i18 = i10 + 1;
                    char cCharAt3 = i18 < i11 ? string.charAt(i18) : (char) 0;
                    if (cCharAt2 > 56319 || 56320 > cCharAt3 || cCharAt3 >= 57344) {
                        lVar.p0(63);
                        i10 = i18;
                    } else {
                        int i19 = (((cCharAt2 & 1023) << 10) | (cCharAt3 & 1023)) + 65536;
                        x0 x0VarG04 = lVar.g0(4);
                        byte[] bArr4 = x0VarG04.f115987a;
                        int i20 = x0VarG04.f115989c;
                        bArr4[i20] = (byte) ((i19 >> 18) | c0.A);
                        bArr4[i20 + 1] = (byte) (((i19 >> 12) & 63) | 128);
                        bArr4[i20 + 2] = (byte) (((i19 >> 6) & 63) | 128);
                        bArr4[i20 + 3] = (byte) ((i19 & 63) | 128);
                        x0VarG04.f115989c = i20 + 4;
                        lVar.a0(lVar.size() + 4);
                        i10 += 2;
                    }
                }
                i10++;
            }
        }
        return lVar;
    }

    public static final boolean f(@qd.l okio.l lVar, @qd.m Object obj) {
        Intrinsics.p(lVar, "<this>");
        if (lVar == obj) {
            return true;
        }
        if (!(obj instanceof okio.l)) {
            return false;
        }
        okio.l lVar2 = (okio.l) obj;
        if (lVar.size() != lVar2.size()) {
            return false;
        }
        if (lVar.size() == 0) {
            return true;
        }
        x0 x0Var = lVar.f115892a;
        Intrinsics.m(x0Var);
        x0 x0Var2 = lVar2.f115892a;
        Intrinsics.m(x0Var2);
        int i10 = x0Var.f115988b;
        int i11 = x0Var2.f115988b;
        long j10 = 0;
        while (j10 < lVar.size()) {
            long jMin = Math.min(x0Var.f115989c - i10, x0Var2.f115989c - i11);
            long j11 = 0;
            while (j11 < jMin) {
                int i12 = i10 + 1;
                int i13 = i11 + 1;
                if (x0Var.f115987a[i10] != x0Var2.f115987a[i11]) {
                    return false;
                }
                j11++;
                i10 = i12;
                i11 = i13;
            }
            if (i10 == x0Var.f115989c) {
                x0Var = x0Var.f115992f;
                Intrinsics.m(x0Var);
                i10 = x0Var.f115988b;
            }
            if (i11 == x0Var2.f115989c) {
                x0Var2 = x0Var2.f115992f;
                Intrinsics.m(x0Var2);
                i11 = x0Var2.f115988b;
            }
            j10 += jMin;
        }
        return true;
    }

    @qd.l
    public static final okio.l f0(@qd.l okio.l lVar, int i10) {
        Intrinsics.p(lVar, "<this>");
        if (i10 < 128) {
            lVar.p0(i10);
            return lVar;
        }
        if (i10 < 2048) {
            x0 x0VarG0 = lVar.g0(2);
            byte[] bArr = x0VarG0.f115987a;
            int i11 = x0VarG0.f115989c;
            bArr[i11] = (byte) ((i10 >> 6) | 192);
            bArr[i11 + 1] = (byte) ((i10 & 63) | 128);
            x0VarG0.f115989c = i11 + 2;
            lVar.a0(lVar.size() + 2);
            return lVar;
        }
        if (55296 <= i10 && i10 < 57344) {
            lVar.p0(63);
            return lVar;
        }
        if (i10 < 65536) {
            x0 x0VarG02 = lVar.g0(3);
            byte[] bArr2 = x0VarG02.f115987a;
            int i12 = x0VarG02.f115989c;
            bArr2[i12] = (byte) ((i10 >> 12) | 224);
            bArr2[i12 + 1] = (byte) (((i10 >> 6) & 63) | 128);
            bArr2[i12 + 2] = (byte) ((i10 & 63) | 128);
            x0VarG02.f115989c = i12 + 3;
            lVar.a0(lVar.size() + 3);
            return lVar;
        }
        if (i10 > 1114111) {
            throw new IllegalArgumentException("Unexpected code point: 0x".concat(okio.i.v(i10)));
        }
        x0 x0VarG03 = lVar.g0(4);
        byte[] bArr3 = x0VarG03.f115987a;
        int i13 = x0VarG03.f115989c;
        bArr3[i13] = (byte) ((i10 >> 18) | c0.A);
        bArr3[i13 + 1] = (byte) (((i10 >> 12) & 63) | 128);
        bArr3[i13 + 2] = (byte) (((i10 >> 6) & 63) | 128);
        bArr3[i13 + 3] = (byte) ((i10 & 63) | 128);
        x0VarG03.f115989c = i13 + 4;
        lVar.a0(lVar.size() + 4);
        return lVar;
    }

    public static final long g(@qd.l l.a aVar, int i10) {
        Intrinsics.p(aVar, "<this>");
        if (i10 <= 0) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("minByteCount <= 0: ", i10).toString());
        }
        if (i10 > 8192) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("minByteCount > Segment.SIZE: ", i10).toString());
        }
        okio.l lVar = aVar.f115894a;
        if (lVar == null) {
            throw new IllegalStateException("not attached to a buffer");
        }
        if (!aVar.f115895b) {
            throw new IllegalStateException("expandBuffer() only permitted for read/write buffers");
        }
        long size = lVar.size();
        x0 x0VarG0 = lVar.g0(i10);
        int i11 = 8192 - x0VarG0.f115989c;
        x0VarG0.f115989c = 8192;
        long j10 = i11;
        lVar.a0(size + j10);
        aVar.f(x0VarG0);
        aVar.f115897d = size;
        aVar.f115898e = x0VarG0.f115987a;
        aVar.f115899f = 8192 - i11;
        aVar.f115900g = 8192;
        return j10;
    }

    @qd.l
    public static final byte[] g0() {
        return f115780a;
    }

    public static final byte h(@qd.l okio.l lVar, long j10) {
        Intrinsics.p(lVar, "<this>");
        okio.i.e(lVar.size(), j10, 1L);
        x0 x0Var = lVar.f115892a;
        if (x0Var == null) {
            Intrinsics.m(null);
            throw null;
        }
        if (lVar.size() - j10 < j10) {
            long size = lVar.size();
            while (size > j10) {
                x0Var = x0Var.f115993g;
                Intrinsics.m(x0Var);
                size -= (long) (x0Var.f115989c - x0Var.f115988b);
            }
            return x0Var.f115987a[(int) ((((long) x0Var.f115988b) + j10) - size)];
        }
        long j11 = 0;
        while (true) {
            int i10 = x0Var.f115989c;
            int i11 = x0Var.f115988b;
            long j12 = ((long) (i10 - i11)) + j11;
            if (j12 > j10) {
                return x0Var.f115987a[(int) ((((long) i11) + j10) - j11)];
            }
            x0Var = x0Var.f115992f;
            Intrinsics.m(x0Var);
            j11 = j12;
        }
    }

    public static /* synthetic */ void h0() {
    }

    public static final int i(@qd.l okio.l lVar) {
        Intrinsics.p(lVar, "<this>");
        x0 x0Var = lVar.f115892a;
        if (x0Var == null) {
            return 0;
        }
        int i10 = 1;
        do {
            int i11 = x0Var.f115989c;
            for (int i12 = x0Var.f115988b; i12 < i11; i12++) {
                i10 = (i10 * 31) + x0Var.f115987a[i12];
            }
            x0Var = x0Var.f115992f;
            Intrinsics.m(x0Var);
        } while (x0Var != lVar.f115892a);
        return i10;
    }

    public static final boolean i0(@qd.l x0 segment, int i10, @qd.l byte[] bytes, int i11, int i12) {
        Intrinsics.p(segment, "segment");
        Intrinsics.p(bytes, "bytes");
        int i13 = segment.f115989c;
        byte[] bArr = segment.f115987a;
        while (i11 < i12) {
            if (i10 == i13) {
                segment = segment.f115992f;
                Intrinsics.m(segment);
                byte[] bArr2 = segment.f115987a;
                bArr = bArr2;
                i10 = segment.f115988b;
                i13 = segment.f115989c;
            }
            if (bArr[i10] != bytes[i11]) {
                return false;
            }
            i10++;
            i11++;
        }
        return true;
    }

    public static final long j(@qd.l okio.l lVar, byte b10, long j10, long j11) {
        x0 x0Var;
        int i10;
        Intrinsics.p(lVar, "<this>");
        long size = 0;
        if (0 > j10 || j10 > j11) {
            throw new IllegalArgumentException(("size=" + lVar.size() + " fromIndex=" + j10 + " toIndex=" + j11).toString());
        }
        if (j11 > lVar.size()) {
            j11 = lVar.size();
        }
        if (j10 == j11 || (x0Var = lVar.f115892a) == null) {
            return -1L;
        }
        if (lVar.size() - j10 < j10) {
            size = lVar.size();
            while (size > j10) {
                x0Var = x0Var.f115993g;
                Intrinsics.m(x0Var);
                size -= (long) (x0Var.f115989c - x0Var.f115988b);
            }
            while (size < j11) {
                byte[] bArr = x0Var.f115987a;
                int iMin = (int) Math.min(x0Var.f115989c, (((long) x0Var.f115988b) + j11) - size);
                i10 = (int) ((((long) x0Var.f115988b) + j10) - size);
                while (i10 < iMin) {
                    if (bArr[i10] != b10) {
                        i10++;
                    }
                }
                size += (long) (x0Var.f115989c - x0Var.f115988b);
                x0Var = x0Var.f115992f;
                Intrinsics.m(x0Var);
                j10 = size;
            }
            return -1L;
        }
        while (true) {
            long j12 = ((long) (x0Var.f115989c - x0Var.f115988b)) + size;
            if (j12 > j10) {
                break;
            }
            x0Var = x0Var.f115992f;
            Intrinsics.m(x0Var);
            size = j12;
        }
        while (size < j11) {
            byte[] bArr2 = x0Var.f115987a;
            int iMin2 = (int) Math.min(x0Var.f115989c, (((long) x0Var.f115988b) + j11) - size);
            i10 = (int) ((((long) x0Var.f115988b) + j10) - size);
            while (i10 < iMin2) {
                if (bArr2[i10] != b10) {
                    i10++;
                }
            }
            size += (long) (x0Var.f115989c - x0Var.f115988b);
            x0Var = x0Var.f115992f;
            Intrinsics.m(x0Var);
            j10 = size;
        }
        return -1L;
        return ((long) (i10 - x0Var.f115988b)) + size;
    }

    @qd.l
    public static final String j0(@qd.l okio.l lVar, long j10) throws EOFException {
        Intrinsics.p(lVar, "<this>");
        if (j10 > 0) {
            long j11 = j10 - 1;
            if (lVar.y(j11) == 13) {
                String strT2 = lVar.t2(j11, Charsets.f108688b);
                lVar.skip(2L);
                return strT2;
            }
        }
        String strT22 = lVar.t2(j10, Charsets.f108688b);
        lVar.skip(1L);
        return strT22;
    }

    public static final long k(@qd.l okio.l lVar, @qd.l okio.o bytes, long j10) {
        int i10;
        long j11 = j10;
        Intrinsics.p(lVar, "<this>");
        Intrinsics.p(bytes, "bytes");
        if (bytes.s() <= 0) {
            throw new IllegalArgumentException("bytes is empty");
        }
        long size = 0;
        if (j11 < 0) {
            throw new IllegalArgumentException(u.a("fromIndex < 0: ", j11).toString());
        }
        x0 x0Var = lVar.f115892a;
        if (x0Var == null) {
            return -1L;
        }
        if (lVar.size() - j11 < j11) {
            size = lVar.size();
            while (size > j11) {
                x0Var = x0Var.f115993g;
                Intrinsics.m(x0Var);
                size -= (long) (x0Var.f115989c - x0Var.f115988b);
            }
            byte[] bArrF = bytes.F();
            byte b10 = bArrF[0];
            int iS = bytes.s();
            long size2 = (lVar.size() - ((long) iS)) + 1;
            while (size < size2) {
                byte[] bArr = x0Var.f115987a;
                int iMin = (int) Math.min(x0Var.f115989c, (((long) x0Var.f115988b) + size2) - size);
                i10 = (int) ((((long) x0Var.f115988b) + j11) - size);
                while (i10 < iMin) {
                    if (bArr[i10] != b10 || !i0(x0Var, i10 + 1, bArrF, 1, iS)) {
                        i10++;
                    }
                }
                size += (long) (x0Var.f115989c - x0Var.f115988b);
                x0Var = x0Var.f115992f;
                Intrinsics.m(x0Var);
                j11 = size;
            }
            return -1L;
        }
        while (true) {
            long j12 = ((long) (x0Var.f115989c - x0Var.f115988b)) + size;
            if (j12 > j11) {
                break;
            }
            x0Var = x0Var.f115992f;
            Intrinsics.m(x0Var);
            size = j12;
        }
        byte[] bArrF2 = bytes.F();
        byte b11 = bArrF2[0];
        int iS2 = bytes.s();
        long size3 = (lVar.size() - ((long) iS2)) + 1;
        while (size < size3) {
            byte[] bArr2 = x0Var.f115987a;
            long j13 = size3;
            int iMin2 = (int) Math.min(x0Var.f115989c, (((long) x0Var.f115988b) + size3) - size);
            i10 = (int) ((((long) x0Var.f115988b) + j11) - size);
            while (i10 < iMin2) {
                if (bArr2[i10] == b11 && i0(x0Var, i10 + 1, bArrF2, 1, iS2)) {
                }
                i10++;
            }
            size += (long) (x0Var.f115989c - x0Var.f115988b);
            x0Var = x0Var.f115992f;
            Intrinsics.m(x0Var);
            size3 = j13;
            j11 = size;
        }
        return -1L;
        return ((long) (i10 - x0Var.f115988b)) + size;
    }

    public static final <T> T k0(@qd.l okio.l lVar, long j10, @qd.l Function2<? super x0, ? super Long, ? extends T> lambda) {
        Intrinsics.p(lVar, "<this>");
        Intrinsics.p(lambda, "lambda");
        x0 x0Var = lVar.f115892a;
        if (x0Var == null) {
            return lambda.invoke(null, -1L);
        }
        if (lVar.size() - j10 < j10) {
            long size = lVar.size();
            while (size > j10) {
                x0Var = x0Var.f115993g;
                Intrinsics.m(x0Var);
                size -= (long) (x0Var.f115989c - x0Var.f115988b);
            }
            return lambda.invoke(x0Var, Long.valueOf(size));
        }
        long j11 = 0;
        while (true) {
            long j12 = ((long) (x0Var.f115989c - x0Var.f115988b)) + j11;
            if (j12 > j10) {
                return lambda.invoke(x0Var, Long.valueOf(j11));
            }
            x0Var = x0Var.f115992f;
            Intrinsics.m(x0Var);
            j11 = j12;
        }
    }

    public static final long l(@qd.l okio.l lVar, @qd.l okio.o targetBytes, long j10) {
        int i10;
        int i11;
        Intrinsics.p(lVar, "<this>");
        Intrinsics.p(targetBytes, "targetBytes");
        long size = 0;
        if (j10 < 0) {
            throw new IllegalArgumentException(u.a("fromIndex < 0: ", j10).toString());
        }
        x0 x0Var = lVar.f115892a;
        if (x0Var == null) {
            return -1L;
        }
        if (lVar.size() - j10 < j10) {
            size = lVar.size();
            while (size > j10) {
                x0Var = x0Var.f115993g;
                Intrinsics.m(x0Var);
                size -= (long) (x0Var.f115989c - x0Var.f115988b);
            }
            if (targetBytes.s() == 2) {
                byte bG = targetBytes.G(0);
                byte bG2 = targetBytes.G(1);
                while (size < lVar.size()) {
                    byte[] bArr = x0Var.f115987a;
                    i10 = (int) ((((long) x0Var.f115988b) + j10) - size);
                    int i12 = x0Var.f115989c;
                    while (i10 < i12) {
                        byte b10 = bArr[i10];
                        if (b10 == bG || b10 == bG2) {
                            i11 = x0Var.f115988b;
                        } else {
                            i10++;
                        }
                    }
                    size += (long) (x0Var.f115989c - x0Var.f115988b);
                    x0Var = x0Var.f115992f;
                    Intrinsics.m(x0Var);
                    j10 = size;
                }
            } else {
                byte[] bArrF = targetBytes.F();
                while (size < lVar.size()) {
                    byte[] bArr2 = x0Var.f115987a;
                    i10 = (int) ((((long) x0Var.f115988b) + j10) - size);
                    int i13 = x0Var.f115989c;
                    while (i10 < i13) {
                        byte b11 = bArr2[i10];
                        for (byte b12 : bArrF) {
                            if (b11 == b12) {
                                i11 = x0Var.f115988b;
                            }
                        }
                        i10++;
                    }
                    size += (long) (x0Var.f115989c - x0Var.f115988b);
                    x0Var = x0Var.f115992f;
                    Intrinsics.m(x0Var);
                    j10 = size;
                }
            }
            return -1L;
        }
        while (true) {
            long j11 = ((long) (x0Var.f115989c - x0Var.f115988b)) + size;
            if (j11 > j10) {
                break;
            }
            x0Var = x0Var.f115992f;
            Intrinsics.m(x0Var);
            size = j11;
        }
        if (targetBytes.s() == 2) {
            byte bG3 = targetBytes.G(0);
            byte bG4 = targetBytes.G(1);
            while (size < lVar.size()) {
                byte[] bArr3 = x0Var.f115987a;
                i10 = (int) ((((long) x0Var.f115988b) + j10) - size);
                int i14 = x0Var.f115989c;
                while (i10 < i14) {
                    byte b13 = bArr3[i10];
                    if (b13 == bG3 || b13 == bG4) {
                        i11 = x0Var.f115988b;
                    } else {
                        i10++;
                    }
                }
                size += (long) (x0Var.f115989c - x0Var.f115988b);
                x0Var = x0Var.f115992f;
                Intrinsics.m(x0Var);
                j10 = size;
            }
        } else {
            byte[] bArrF2 = targetBytes.F();
            while (size < lVar.size()) {
                byte[] bArr4 = x0Var.f115987a;
                i10 = (int) ((((long) x0Var.f115988b) + j10) - size);
                int i15 = x0Var.f115989c;
                while (i10 < i15) {
                    byte b14 = bArr4[i10];
                    for (byte b15 : bArrF2) {
                        if (b14 == b15) {
                            i11 = x0Var.f115988b;
                        }
                    }
                    i10++;
                }
                size += (long) (x0Var.f115989c - x0Var.f115988b);
                x0Var = x0Var.f115992f;
                Intrinsics.m(x0Var);
                j10 = size;
            }
        }
        return -1L;
        return ((long) (i10 - i11)) + size;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0064, code lost:
    
        if (r19 == false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0066, code lost:
    
        return -2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0087, code lost:
    
        return r10;
     */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00a5 A[LOOP:0: B:8:0x0026->B:46:0x00a5, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00a4 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final int l0(@qd.l okio.l lVar, @qd.l q0 options, boolean z10) {
        int i10;
        int i11;
        x0 x0Var;
        int i12;
        int i13;
        Intrinsics.p(lVar, "<this>");
        Intrinsics.p(options, "options");
        x0 x0Var2 = lVar.f115892a;
        if (x0Var2 != null) {
            byte[] bArr = x0Var2.f115987a;
            int i14 = x0Var2.f115988b;
            int i15 = x0Var2.f115989c;
            int[] iArrM = options.m();
            x0 x0Var3 = x0Var2;
            int i16 = -1;
            int i17 = 0;
            loop0: while (true) {
                int i18 = i17 + 1;
                int i19 = iArrM[i17];
                int i20 = i17 + 2;
                int i21 = iArrM[i18];
                if (i21 != -1) {
                    i16 = i21;
                }
                if (x0Var3 == null) {
                    break;
                }
                if (i19 >= 0) {
                    i10 = i14 + 1;
                    int i22 = bArr[i14] & 255;
                    int i23 = i20 + i19;
                    while (i20 != i23) {
                        if (i22 == iArrM[i20]) {
                            i11 = iArrM[i20 + i19];
                            if (i10 == i15) {
                                x0Var3 = x0Var3.f115992f;
                                Intrinsics.m(x0Var3);
                                i10 = x0Var3.f115988b;
                                bArr = x0Var3.f115987a;
                                i15 = x0Var3.f115989c;
                                if (x0Var3 == x0Var2) {
                                    x0Var3 = null;
                                }
                            }
                            if (i11 < 0) {
                            }
                        } else {
                            i20++;
                        }
                    }
                    break loop0;
                }
                int i24 = (i19 * (-1)) + i20;
                while (true) {
                    int i25 = i14 + 1;
                    int i26 = i20 + 1;
                    if ((bArr[i14] & 255) != iArrM[i20]) {
                        break loop0;
                    }
                    boolean z11 = i26 == i24;
                    if (i25 == i15) {
                        Intrinsics.m(x0Var3);
                        x0 x0Var4 = x0Var3.f115992f;
                        Intrinsics.m(x0Var4);
                        i13 = x0Var4.f115988b;
                        byte[] bArr2 = x0Var4.f115987a;
                        i12 = x0Var4.f115989c;
                        if (x0Var4 != x0Var2) {
                            x0Var = x0Var4;
                            bArr = bArr2;
                        } else {
                            if (!z11) {
                                break loop0;
                            }
                            bArr = bArr2;
                            x0Var = null;
                        }
                    } else {
                        x0Var = x0Var3;
                        i12 = i15;
                        i13 = i25;
                    }
                    if (z11) {
                        i11 = iArrM[i26];
                        i10 = i13;
                        i15 = i12;
                        x0Var3 = x0Var;
                        break;
                    }
                    i14 = i13;
                    i15 = i12;
                    x0Var3 = x0Var;
                    i20 = i26;
                }
                if (i11 < 0) {
                    return i11;
                }
                i17 = -i11;
                i14 = i10;
            }
        } else {
            return z10 ? -2 : -1;
        }
    }

    public static final int m(@qd.l l.a aVar) {
        Intrinsics.p(aVar, "<this>");
        long j10 = aVar.f115897d;
        okio.l lVar = aVar.f115894a;
        Intrinsics.m(lVar);
        if (j10 == lVar.size()) {
            throw new IllegalStateException("no more bytes");
        }
        long j11 = aVar.f115897d;
        return aVar.e(j11 == -1 ? 0L : j11 + ((long) (aVar.f115900g - aVar.f115899f)));
    }

    public static /* synthetic */ int m0(okio.l lVar, q0 q0Var, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return l0(lVar, q0Var, z10);
    }

    public static final boolean n(@qd.l okio.l lVar, long j10, @qd.l okio.o bytes, int i10, int i11) {
        Intrinsics.p(lVar, "<this>");
        Intrinsics.p(bytes, "bytes");
        if (j10 < 0 || i10 < 0 || i11 < 0 || lVar.size() - j10 < i11 || bytes.s() - i10 < i11) {
            return false;
        }
        for (int i12 = 0; i12 < i11; i12++) {
            if (lVar.y(((long) i12) + j10) != bytes.G(i10 + i12)) {
                return false;
            }
        }
        return true;
    }

    public static final int o(@qd.l okio.l lVar, @qd.l byte[] sink) {
        Intrinsics.p(lVar, "<this>");
        Intrinsics.p(sink, "sink");
        return lVar.read(sink, 0, sink.length);
    }

    public static final int p(@qd.l okio.l lVar, @qd.l byte[] sink, int i10, int i11) {
        Intrinsics.p(lVar, "<this>");
        Intrinsics.p(sink, "sink");
        okio.i.e(sink.length, i10, i11);
        x0 x0Var = lVar.f115892a;
        if (x0Var == null) {
            return -1;
        }
        int iMin = Math.min(i11, x0Var.f115989c - x0Var.f115988b);
        byte[] bArr = x0Var.f115987a;
        int i12 = x0Var.f115988b;
        ArraysKt.v0(bArr, sink, i10, i12, i12 + iMin);
        x0Var.f115988b += iMin;
        lVar.a0(lVar.size() - ((long) iMin));
        if (x0Var.f115988b == x0Var.f115989c) {
            lVar.f115892a = x0Var.b();
            y0.d(x0Var);
        }
        return iMin;
    }

    public static final long q(@qd.l okio.l lVar, @qd.l okio.l sink, long j10) {
        Intrinsics.p(lVar, "<this>");
        Intrinsics.p(sink, "sink");
        if (j10 < 0) {
            throw new IllegalArgumentException(u.a("byteCount < 0: ", j10).toString());
        }
        if (lVar.size() == 0) {
            return -1L;
        }
        if (j10 > lVar.size()) {
            j10 = lVar.size();
        }
        sink.m3(lVar, j10);
        return j10;
    }

    public static final long r(@qd.l okio.l lVar, @qd.l a1 sink) throws IOException {
        Intrinsics.p(lVar, "<this>");
        Intrinsics.p(sink, "sink");
        long size = lVar.size();
        if (size > 0) {
            sink.m3(lVar, size);
        }
        return size;
    }

    @qd.l
    public static final l.a s(@qd.l okio.l lVar, @qd.l l.a unsafeCursor) {
        Intrinsics.p(lVar, "<this>");
        Intrinsics.p(unsafeCursor, "unsafeCursor");
        l.a aVarN = okio.i.n(unsafeCursor);
        if (aVarN.f115894a != null) {
            throw new IllegalStateException("already attached to a buffer");
        }
        aVarN.f115894a = lVar;
        aVarN.f115895b = true;
        return aVarN;
    }

    public static final byte t(@qd.l okio.l lVar) throws EOFException {
        Intrinsics.p(lVar, "<this>");
        if (lVar.size() == 0) {
            throw new EOFException();
        }
        x0 x0Var = lVar.f115892a;
        Intrinsics.m(x0Var);
        int i10 = x0Var.f115988b;
        int i11 = x0Var.f115989c;
        int i12 = i10 + 1;
        byte b10 = x0Var.f115987a[i10];
        lVar.a0(lVar.size() - 1);
        if (i12 != i11) {
            x0Var.f115988b = i12;
            return b10;
        }
        lVar.f115892a = x0Var.b();
        y0.d(x0Var);
        return b10;
    }

    @qd.l
    public static final byte[] u(@qd.l okio.l lVar) {
        Intrinsics.p(lVar, "<this>");
        return lVar.y3(lVar.size());
    }

    @qd.l
    public static final byte[] v(@qd.l okio.l lVar, long j10) throws EOFException {
        Intrinsics.p(lVar, "<this>");
        if (j10 < 0 || j10 > n3.f6103c) {
            throw new IllegalArgumentException(u.a("byteCount: ", j10).toString());
        }
        if (lVar.size() < j10) {
            throw new EOFException();
        }
        byte[] bArr = new byte[(int) j10];
        lVar.readFully(bArr);
        return bArr;
    }

    @qd.l
    public static final okio.o w(@qd.l okio.l lVar) {
        Intrinsics.p(lVar, "<this>");
        return lVar.C1(lVar.size());
    }

    @qd.l
    public static final okio.o x(@qd.l okio.l lVar, long j10) throws EOFException {
        Intrinsics.p(lVar, "<this>");
        if (j10 < 0 || j10 > n3.f6103c) {
            throw new IllegalArgumentException(u.a("byteCount: ", j10).toString());
        }
        if (lVar.size() < j10) {
            throw new EOFException();
        }
        if (j10 < PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM) {
            return new okio.o(lVar.y3(j10));
        }
        okio.o oVarF0 = lVar.f0((int) j10);
        lVar.skip(j10);
        return oVarF0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x004a, code lost:
    
        r0 = new okio.l();
        r0.q0(r8);
        r0.p0(r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0055, code lost:
    
        if (r2 != false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0057, code lost:
    
        r0.readByte();
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0069, code lost:
    
        throw new java.lang.NumberFormatException("Number too large: ".concat(r0.r2()));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final long y(@qd.l okio.l lVar) throws EOFException {
        long j10;
        Intrinsics.p(lVar, "<this>");
        long j11 = 0;
        if (lVar.size() == 0) {
            throw new EOFException();
        }
        int i10 = 0;
        boolean z10 = false;
        long j12 = 0;
        long j13 = -7;
        boolean z11 = false;
        loop0: while (true) {
            x0 x0Var = lVar.f115892a;
            Intrinsics.m(x0Var);
            byte[] bArr = x0Var.f115987a;
            int i11 = x0Var.f115988b;
            int i12 = x0Var.f115989c;
            while (i11 < i12) {
                byte b10 = bArr[i11];
                if (b10 >= 48 && b10 <= 57) {
                    int i13 = 48 - b10;
                    if (j12 < f115782c) {
                        break loop0;
                    }
                    j10 = j11;
                    if (j12 == f115782c && i13 < j13) {
                        break loop0;
                    }
                    j12 = (j12 * 10) + ((long) i13);
                } else {
                    j10 = j11;
                    if (b10 != 45 || i10 != 0) {
                        z11 = true;
                        break;
                    }
                    j13--;
                    z10 = true;
                }
                i11++;
                i10++;
                j11 = j10;
            }
            j10 = j11;
            if (i11 == i12) {
                lVar.f115892a = x0Var.b();
                y0.d(x0Var);
            } else {
                x0Var.f115988b = i11;
            }
            if (z11 || lVar.f115892a == null) {
                break;
            }
            j11 = j10;
        }
        lVar.a0(lVar.size() - ((long) i10));
        if (i10 >= (z10 ? 2 : 1)) {
            return z10 ? j12 : -j12;
        }
        if (lVar.size() == j10) {
            throw new EOFException();
        }
        StringBuilder sbA = androidx.camera.core.processing.util.e.a(z10 ? "Expected a digit" : "Expected a digit or '-'", " but was 0x");
        sbA.append(okio.i.u(lVar.y(j10)));
        throw new NumberFormatException(sbA.toString());
    }

    public static final void z(@qd.l okio.l lVar, @qd.l okio.l sink, long j10) throws EOFException {
        Intrinsics.p(lVar, "<this>");
        Intrinsics.p(sink, "sink");
        if (lVar.size() >= j10) {
            sink.m3(lVar, j10);
        } else {
            sink.m3(lVar, lVar.size());
            throw new EOFException();
        }
    }
}