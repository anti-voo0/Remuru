package gc;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.collection.n3;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.reflect.Field;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketAddress;
import java.net.SocketTimeoutException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import okhttp3.b0;
import okhttp3.e0;
import okhttp3.f0;
import okhttp3.g0;
import okhttp3.r;
import okhttp3.u;
import okhttp3.v;
import okio.a1;
import okio.c1;
import okio.n;
import okio.o;
import okio.q0;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: Util.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000È\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\f\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0003\n\u0002\u0010\n\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u001a%\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\r\u001a;\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u000e*\b\u0012\u0004\u0012\u00020\u00070\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u000e2\u000e\u0010\u0011\u001a\n\u0012\u0006\b\u0000\u0012\u00020\u00070\u0010¢\u0006\u0004\b\u0012\u0010\u0013\u001a7\u0010\u0014\u001a\u00020\t*\b\u0012\u0004\u0012\u00020\u00070\u000e2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000e2\u000e\u0010\u0011\u001a\n\u0012\u0006\b\u0000\u0012\u00020\u00070\u0010¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u001b\u0010\u0018\u001a\u00020\u0007*\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\t¢\u0006\u0004\b\u0018\u0010\u0019\u001a-\u0010\u001c\u001a\u00020\u001b*\b\u0012\u0004\u0012\u00020\u00070\u000e2\u0006\u0010\u001a\u001a\u00020\u00072\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0010¢\u0006\u0004\b\u001c\u0010\u001d\u001a%\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00070\u000e*\b\u0012\u0004\u0012\u00020\u00070\u000e2\u0006\u0010\u001a\u001a\u00020\u0007¢\u0006\u0004\b\u001e\u0010\u001f\u001a%\u0010\"\u001a\u00020\u001b*\u00020\u00072\b\b\u0002\u0010 \u001a\u00020\u001b2\b\b\u0002\u0010!\u001a\u00020\u001b¢\u0006\u0004\b\"\u0010#\u001a%\u0010$\u001a\u00020\u001b*\u00020\u00072\b\b\u0002\u0010 \u001a\u00020\u001b2\b\b\u0002\u0010!\u001a\u00020\u001b¢\u0006\u0004\b$\u0010#\u001a%\u0010%\u001a\u00020\u0007*\u00020\u00072\b\b\u0002\u0010 \u001a\u00020\u001b2\b\b\u0002\u0010!\u001a\u00020\u001b¢\u0006\u0004\b%\u0010&\u001a-\u0010(\u001a\u00020\u001b*\u00020\u00072\u0006\u0010'\u001a\u00020\u00072\b\b\u0002\u0010 \u001a\u00020\u001b2\b\b\u0002\u0010!\u001a\u00020\u001b¢\u0006\u0004\b(\u0010)\u001a-\u0010,\u001a\u00020\u001b*\u00020\u00072\u0006\u0010+\u001a\u00020*2\b\b\u0002\u0010 \u001a\u00020\u001b2\b\b\u0002\u0010!\u001a\u00020\u001b¢\u0006\u0004\b,\u0010-\u001a\u0011\u0010.\u001a\u00020\u001b*\u00020\u0007¢\u0006\u0004\b.\u0010/\u001a\u0011\u00100\u001a\u00020\t*\u00020\u0007¢\u0006\u0004\b0\u00101\u001a\u0015\u00102\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b2\u00101\u001a)\u00106\u001a\u00020\u00072\u0006\u00103\u001a\u00020\u00072\u0012\u00105\u001a\n\u0012\u0006\b\u0001\u0012\u0002040\u000e\"\u000204¢\u0006\u0004\b6\u00107\u001a\u0019\u0010;\u001a\u000209*\u0002082\u0006\u0010:\u001a\u000209¢\u0006\u0004\b;\u0010<\u001a'\u0010@\u001a\u00020\u001b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010=\u001a\u00020\u00002\b\u0010?\u001a\u0004\u0018\u00010>¢\u0006\u0004\b@\u0010A\u001a\u0011\u0010B\u001a\u00020\u001b*\u00020*¢\u0006\u0004\bB\u0010C\u001a\u0017\u0010G\u001a\u00020F*\b\u0012\u0004\u0012\u00020E0D¢\u0006\u0004\bG\u0010H\u001a\u0017\u0010I\u001a\b\u0012\u0004\u0012\u00020E0D*\u00020F¢\u0006\u0004\bI\u0010J\u001a\u0019\u0010K\u001a\u00020\t*\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u0016¢\u0006\u0004\bK\u0010L\u001a\u0011\u0010O\u001a\u00020N*\u00020M¢\u0006\u0004\bO\u0010P\u001a\u001c\u0010S\u001a\u00020\u001b*\u00020Q2\u0006\u0010R\u001a\u00020\u001bH\u0086\u0004¢\u0006\u0004\bS\u0010T\u001a\u001c\u0010V\u001a\u00020\u001b*\u00020U2\u0006\u0010R\u001a\u00020\u001bH\u0086\u0004¢\u0006\u0004\bV\u0010W\u001a\u001c\u0010X\u001a\u00020\u0000*\u00020\u001b2\u0006\u0010R\u001a\u00020\u0000H\u0086\u0004¢\u0006\u0004\bX\u0010Y\u001a\u0019\u0010\\\u001a\u00020\u0004*\u00020Z2\u0006\u0010[\u001a\u00020\u001b¢\u0006\u0004\b\\\u0010]\u001a\u0011\u0010^\u001a\u00020\u001b*\u000208¢\u0006\u0004\b^\u0010_\u001a!\u0010b\u001a\u00020\t*\u00020`2\u0006\u0010=\u001a\u00020\u001b2\u0006\u0010a\u001a\u00020>¢\u0006\u0004\bb\u0010c\u001a!\u0010e\u001a\u00020\t*\u00020`2\u0006\u0010d\u001a\u00020\u001b2\u0006\u0010a\u001a\u00020>¢\u0006\u0004\be\u0010c\u001a\u0011\u0010g\u001a\u00020\u0007*\u00020f¢\u0006\u0004\bg\u0010h\u001a\u0019\u0010j\u001a\u00020\t*\u00020f2\u0006\u0010i\u001a\u000208¢\u0006\u0004\bj\u0010k\u001a!\u0010n\u001a\u00020\u00042\f\u0010m\u001a\b\u0012\u0004\u0012\u00020\u00040lH\u0086\bø\u0001\u0000¢\u0006\u0004\bn\u0010o\u001a)\u0010p\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\f\u0010m\u001a\b\u0012\u0004\u0012\u00020\u00040lH\u0086\bø\u0001\u0000¢\u0006\u0004\bp\u0010q\u001a\u0019\u0010t\u001a\u00020\u001b*\u00020r2\u0006\u0010s\u001a\u00020Q¢\u0006\u0004\bt\u0010u\u001a\u001b\u0010v\u001a\u00020\u001b*\u00020\u00072\b\b\u0002\u0010 \u001a\u00020\u001b¢\u0006\u0004\bv\u0010w\u001a\u0011\u0010y\u001a\u00020\u0000*\u00020x¢\u0006\u0004\by\u0010z\u001a\u0019\u0010|\u001a\u00020\u0000*\u00020\u00072\u0006\u0010{\u001a\u00020\u0000¢\u0006\u0004\b|\u0010}\u001a\u001b\u0010~\u001a\u00020\u001b*\u0004\u0018\u00010\u00072\u0006\u0010{\u001a\u00020\u001b¢\u0006\u0004\b~\u0010w\u001a$\u0010\u007f\u001a\b\u0012\u0004\u0012\u00028\u00000D\"\u0004\b\u0000\u0010;*\b\u0012\u0004\u0012\u00028\u00000D¢\u0006\u0005\b\u007f\u0010\u0080\u0001\u001a3\u0010\u0082\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000D\"\u0004\b\u0000\u0010;2\u0013\u0010\u0081\u0001\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u000e\"\u00028\u0000H\u0007¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001\u001a;\u0010\u0086\u0001\u001a\u000f\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0085\u0001\"\u0005\b\u0000\u0010\u0084\u0001\"\u0004\b\u0001\u0010^*\u000f\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0085\u0001¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001\u001a\u0015\u0010\u0089\u0001\u001a\u00020\u0004*\u00030\u0088\u0001¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001\u001a\u0014\u0010\u008b\u0001\u001a\u00020\u0004*\u00020f¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001\u001a\u0015\u0010\u008e\u0001\u001a\u00020\u0004*\u00030\u008d\u0001¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001\u001a\u001f\u0010\u0093\u0001\u001a\u00020\t*\u00030\u0090\u00012\b\u0010\u0092\u0001\u001a\u00030\u0091\u0001¢\u0006\u0006\b\u0093\u0001\u0010\u0094\u0001\u001a\u0014\u0010\u0095\u0001\u001a\u00020\u0007*\u00020\u0000¢\u0006\u0006\b\u0095\u0001\u0010\u0096\u0001\u001a\u0014\u0010\u0097\u0001\u001a\u00020\u0007*\u00020\u001b¢\u0006\u0006\b\u0097\u0001\u0010\u0098\u0001\u001a\u0017\u0010\u0099\u0001\u001a\u00020\u0004*\u000204H\u0086\b¢\u0006\u0006\b\u0099\u0001\u0010\u009a\u0001\u001a\u0017\u0010\u009b\u0001\u001a\u00020\u0004*\u000204H\u0086\b¢\u0006\u0006\b\u009b\u0001\u0010\u009a\u0001\u001a\u0017\u0010\u009c\u0001\u001a\u00020\u0004*\u000204H\u0086\b¢\u0006\u0006\b\u009c\u0001\u0010\u009a\u0001\u001a:\u0010¡\u0001\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010;2\u0007\u0010\u009d\u0001\u001a\u0002042\u000e\u0010\u009f\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000\u009e\u00012\u0007\u0010 \u0001\u001a\u00020\u0007¢\u0006\u0006\b¡\u0001\u0010¢\u0001\u001a,\u0010¥\u0001\u001a\u00020\u0004\"\u0004\b\u0000\u0010.*\t\u0012\u0004\u0012\u00028\u00000£\u00012\u0007\u0010¤\u0001\u001a\u00028\u0000H\u0000¢\u0006\u0006\b¥\u0001\u0010¦\u0001\u001a\u0017\u0010§\u0001\u001a\u00020\u0004*\u000204H\u0080\b¢\u0006\u0006\b§\u0001\u0010\u009a\u0001\u001a\u0017\u0010¨\u0001\u001a\u00020\u0004*\u000204H\u0080\b¢\u0006\u0006\b¨\u0001\u0010\u009a\u0001\u001a0\u0010\u00ad\u0001\u001a\u00030¬\u0001*\b0©\u0001j\u0003`ª\u00012\u0013\u0010«\u0001\u001a\u000e\u0012\n\u0012\b0©\u0001j\u0003`ª\u00010D¢\u0006\u0006\b\u00ad\u0001\u0010®\u0001\u001aI\u0010³\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000D\"\u0004\b\u0000\u0010;*\t\u0012\u0004\u0012\u00028\u00000¯\u00012\u001a\u0010²\u0001\u001a\u0015\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\t0°\u0001¢\u0006\u0003\b±\u0001H\u0086\bø\u0001\u0000¢\u0006\u0006\b³\u0001\u0010´\u0001\"\u0018\u0010¸\u0001\u001a\u00030µ\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0006\b¶\u0001\u0010·\u0001\"\u0016\u0010º\u0001\u001a\u00020F8\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\bs\u0010¹\u0001\"\u0018\u0010½\u0001\u001a\u00030»\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0006\b¥\u0001\u0010¼\u0001\"\u0017\u0010À\u0001\u001a\u00030¾\u00018\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\bS\u0010¿\u0001\"\u0017\u0010Ã\u0001\u001a\u00030Á\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bV\u0010Â\u0001\"\u0017\u0010Æ\u0001\u001a\u00030Ä\u00018\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\bX\u0010Å\u0001\"\u0017\u0010É\u0001\u001a\u00030Ç\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bO\u0010È\u0001\"\u0017\u0010Ì\u0001\u001a\u00020\t8\u0000X\u0081\u0004¢\u0006\b\n\u0006\bÊ\u0001\u0010Ë\u0001\"\u0017\u0010Î\u0001\u001a\u00020\u00078\u0000X\u0081\u0004¢\u0006\b\n\u0006\b¨\u0001\u0010Í\u0001\"\u0017\u0010Ï\u0001\u001a\u00020\u00078\u0006X\u0086T¢\u0006\b\n\u0006\b§\u0001\u0010Í\u0001\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006Ð\u0001"}, d2 = {"", "arrayLength", "offset", "count", "", "n", "(JJJ)V", "", "name", "", "daemon", "Ljava/util/concurrent/ThreadFactory;", "Y", "(Ljava/lang/String;Z)Ljava/util/concurrent/ThreadFactory;", "", "other", "Ljava/util/Comparator;", "comparator", "L", "([Ljava/lang/String;[Ljava/lang/String;Ljava/util/Comparator;)[Ljava/lang/String;", "z", "([Ljava/lang/String;[Ljava/lang/String;Ljava/util/Comparator;)Z", "Lokhttp3/v;", "includeDefaultPort", "f0", "(Lokhttp3/v;Z)Ljava/lang/String;", "value", "", "D", "([Ljava/lang/String;Ljava/lang/String;Ljava/util/Comparator;)I", "r", "([Ljava/lang/String;Ljava/lang/String;)[Ljava/lang/String;", "startIndex", "endIndex", "F", "(Ljava/lang/String;II)I", "H", "l0", "(Ljava/lang/String;II)Ljava/lang/String;", "delimiters", "t", "(Ljava/lang/String;Ljava/lang/String;II)I", "", "delimiter", "s", "(Ljava/lang/String;CII)I", "E", "(Ljava/lang/String;)I", "k", "(Ljava/lang/String;)Z", "O", "format", "", "args", "y", "(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;", "Lokio/n;", "Ljava/nio/charset/Charset;", "default", "T", "(Lokio/n;Ljava/nio/charset/Charset;)Ljava/nio/charset/Charset;", "duration", "Ljava/util/concurrent/TimeUnit;", "unit", "m", "(Ljava/lang/String;JLjava/util/concurrent/TimeUnit;)I", "R", "(C)I", "", "Lokhttp3/internal/http2/b;", "Lokhttp3/u;", "c0", "(Ljava/util/List;)Lokhttp3/u;", "b0", "(Lokhttp3/u;)Ljava/util/List;", "l", "(Lokhttp3/v;Lokhttp3/v;)Z", "Lokhttp3/r;", "Lokhttp3/r$c;", "g", "(Lokhttp3/r;)Lokhttp3/r$c;", "", "mask", "d", "(BI)I", "", "e", "(SI)I", "f", "(IJ)J", "Lokio/m;", "medium", "p0", "(Lokio/m;I)V", "V", "(Lokio/n;)I", "Lokio/c1;", "timeUnit", "X", "(Lokio/c1;ILjava/util/concurrent/TimeUnit;)Z", "timeout", "w", "Ljava/net/Socket;", "S", "(Ljava/net/Socket;)Ljava/lang/String;", "source", "N", "(Ljava/net/Socket;Lokio/n;)Z", "Lkotlin/Function0;", "block", "B", "(Lkotlin/jvm/functions/Function0;)V", "a0", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "Lokio/l;", "b", "W", "(Lokio/l;B)I", "J", "(Ljava/lang/String;I)I", "Lokhttp3/f0;", "A", "(Lokhttp3/f0;)J", "defaultValue", "j0", "(Ljava/lang/String;J)J", "k0", "h0", "(Ljava/util/List;)Ljava/util/List;", "elements", "C", "([Ljava/lang/Object;)Ljava/util/List;", "K", "", "i0", "(Ljava/util/Map;)Ljava/util/Map;", "Ljava/io/Closeable;", "o", "(Ljava/io/Closeable;)V", "q", "(Ljava/net/Socket;)V", "Ljava/net/ServerSocket;", "p", "(Ljava/net/ServerSocket;)V", "Lokhttp3/internal/io/a;", "Ljava/io/File;", "file", "M", "(Lokhttp3/internal/io/a;Ljava/io/File;)Z", "e0", "(J)Ljava/lang/String;", "d0", "(I)Ljava/lang/String;", "n0", "(Ljava/lang/Object;)V", "P", "Q", "instance", "Ljava/lang/Class;", "fieldType", "fieldName", "U", "(Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Object;", "", "element", "c", "(Ljava/util/List;Ljava/lang/Object;)V", "j", "i", "Ljava/lang/Exception;", "Lkotlin/Exception;", "suppressed", "", "o0", "(Ljava/lang/Exception;Ljava/util/List;)Ljava/lang/Throwable;", "", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "predicate", "x", "(Ljava/lang/Iterable;Lkotlin/jvm/functions/Function1;)Ljava/util/List;", "", "a", "[B", "EMPTY_BYTE_ARRAY", "Lokhttp3/u;", "EMPTY_HEADERS", "Lokhttp3/g0;", "Lokhttp3/g0;", "EMPTY_RESPONSE", "Lokhttp3/e0;", "Lokhttp3/e0;", "EMPTY_REQUEST", "Lokio/q0;", "Lokio/q0;", "UNICODE_BOMS", "Ljava/util/TimeZone;", "Ljava/util/TimeZone;", "UTC", "Lkotlin/text/Regex;", "Lkotlin/text/Regex;", "VERIFY_AS_IP_ADDRESS", "h", "Z", "assertionsEnabled", "Ljava/lang/String;", "okHttpName", "userAgent", "okhttp"}, k = 2, mv = {1, 8, 0}, xi = 48)
@JvmName(name = "Util")
@SourceDebugExtension({"SMAP\nUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Util.kt\nokhttp3/internal/Util\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,636:1\n37#2,2:637\n1627#3,6:639\n1#4:645\n1549#5:646\n1620#5,3:647\n*S KotlinDebug\n*F\n+ 1 Util.kt\nokhttp3/internal/Util\n*L\n127#1:637,2\n167#1:639,6\n300#1:646\n300#1:647,3\n*E\n"})
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    @JvmField
    public static final byte[] f98154a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    @JvmField
    public static final g0 f98156c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @l
    @JvmField
    public static final e0 f98157d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @l
    private static final q0 f98158e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @l
    @JvmField
    public static final TimeZone f98159f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @l
    private static final Regex f98160g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @JvmField
    public static final boolean f98161h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @l
    @JvmField
    public static final String f98162i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @l
    public static final String f98163j = "okhttp/4.12.0";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    @JvmField
    public static final u f98155b = u.f115627b.j(new String[0]);

    static {
        byte[] bArr = new byte[0];
        f98154a = bArr;
        f98156c = g0.b.l(g0.f114754b, bArr, null, 1, null);
        f98157d = e0.a.r(e0.f114707a, bArr, null, 0, 0, 7, null);
        q0.a aVar = q0.f115920e;
        o.a aVar2 = o.f115904d;
        f98158e = aVar.d(aVar2.i("efbbbf"), aVar2.i("feff"), aVar2.i("fffe"), aVar2.i("0000ffff"), aVar2.i("ffff0000"));
        TimeZone timeZone = TimeZone.getTimeZone("GMT");
        Intrinsics.m(timeZone);
        f98159f = timeZone;
        f98160g = new Regex("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");
        f98161h = false;
        f98162i = StringsKt.D4(StringsKt.x4(b0.class.getName(), "okhttp3."), "Client");
    }

    public static final long A(@l f0 f0Var) {
        Intrinsics.p(f0Var, "<this>");
        String strE = f0Var.L().e("Content-Length");
        if (strE != null) {
            return j0(strE, -1L);
        }
        return -1L;
    }

    public static final void B(@l Function0<Unit> block) {
        Intrinsics.p(block, "block");
        try {
            block.invoke();
        } catch (IOException unused) {
        }
    }

    @SafeVarargs
    @l
    public static final <T> List<T> C(@l T... elements) {
        Intrinsics.p(elements, "elements");
        Object[] objArr = (Object[]) elements.clone();
        List<T> listUnmodifiableList = Collections.unmodifiableList(CollectionsKt.Q(Arrays.copyOf(objArr, objArr.length)));
        Intrinsics.o(listUnmodifiableList, "unmodifiableList(listOf(*elements.clone()))");
        return listUnmodifiableList;
    }

    public static final int D(@l String[] strArr, @l String value, @l Comparator<String> comparator) {
        Intrinsics.p(strArr, "<this>");
        Intrinsics.p(value, "value");
        Intrinsics.p(comparator, "comparator");
        int length = strArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (comparator.compare(strArr[i10], value) == 0) {
                return i10;
            }
        }
        return -1;
    }

    public static final int E(@l String str) {
        Intrinsics.p(str, "<this>");
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = str.charAt(i10);
            if (Intrinsics.t(cCharAt, 31) <= 0 || Intrinsics.t(cCharAt, 127) >= 0) {
                return i10;
            }
        }
        return -1;
    }

    public static final int F(@l String str, int i10, int i11) {
        Intrinsics.p(str, "<this>");
        while (i10 < i11) {
            char cCharAt = str.charAt(i10);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                return i10;
            }
            i10++;
        }
        return i11;
    }

    public static /* synthetic */ int G(String str, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = str.length();
        }
        return F(str, i10, i11);
    }

    public static final int H(@l String str, int i10, int i11) {
        Intrinsics.p(str, "<this>");
        int i12 = i11 - 1;
        if (i10 <= i12) {
            while (true) {
                char cCharAt = str.charAt(i12);
                if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                    return i12 + 1;
                }
                if (i12 == i10) {
                    break;
                }
                i12--;
            }
        }
        return i10;
    }

    public static /* synthetic */ int I(String str, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = str.length();
        }
        return H(str, i10, i11);
    }

    public static final int J(@l String str, int i10) {
        Intrinsics.p(str, "<this>");
        int length = str.length();
        while (i10 < length) {
            char cCharAt = str.charAt(i10);
            if (cCharAt != ' ' && cCharAt != '\t') {
                return i10;
            }
            i10++;
        }
        return str.length();
    }

    public static /* synthetic */ int K(String str, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        return J(str, i10);
    }

    @l
    public static final String[] L(@l String[] strArr, @l String[] other, @l Comparator<? super String> comparator) {
        Intrinsics.p(strArr, "<this>");
        Intrinsics.p(other, "other");
        Intrinsics.p(comparator, "comparator");
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            int length = other.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    break;
                }
                if (comparator.compare(str, other[i10]) == 0) {
                    arrayList.add(str);
                    break;
                }
                i10++;
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    public static final boolean M(@l okhttp3.internal.io.a aVar, @l File file) throws IOException {
        Intrinsics.p(aVar, "<this>");
        Intrinsics.p(file, "file");
        a1 a1VarH = aVar.h(file);
        try {
            try {
                aVar.c(file);
                a1VarH.close();
                return true;
            } catch (IOException unused) {
                Unit unit = Unit.f107790a;
                a1VarH.close();
                aVar.c(file);
                return false;
            }
        } finally {
        }
    }

    public static final boolean N(@l Socket socket, @l n source) {
        Intrinsics.p(socket, "<this>");
        Intrinsics.p(source, "source");
        try {
            int soTimeout = socket.getSoTimeout();
            try {
                socket.setSoTimeout(1);
                return !source.c4();
            } finally {
                socket.setSoTimeout(soTimeout);
            }
        } catch (SocketTimeoutException unused) {
            return true;
        } catch (IOException unused2) {
            return false;
        }
    }

    public static final boolean O(@l String name) {
        Intrinsics.p(name, "name");
        return StringsKt.c2(name, "Authorization", true) || StringsKt.c2(name, "Cookie", true) || StringsKt.c2(name, "Proxy-Authorization", true) || StringsKt.c2(name, "Set-Cookie", true);
    }

    public static final void P(@l Object obj) {
        Intrinsics.p(obj, "<this>");
        obj.notify();
    }

    public static final void Q(@l Object obj) {
        Intrinsics.p(obj, "<this>");
        obj.notifyAll();
    }

    public static final int R(char c10) {
        if ('0' <= c10 && c10 < ':') {
            return c10 - '0';
        }
        if ('a' <= c10 && c10 < 'g') {
            return c10 - 'W';
        }
        if ('A' > c10 || c10 >= 'G') {
            return -1;
        }
        return c10 - '7';
    }

    @l
    public static final String S(@l Socket socket) {
        Intrinsics.p(socket, "<this>");
        SocketAddress remoteSocketAddress = socket.getRemoteSocketAddress();
        if (!(remoteSocketAddress instanceof InetSocketAddress)) {
            return remoteSocketAddress.toString();
        }
        String hostName = ((InetSocketAddress) remoteSocketAddress).getHostName();
        Intrinsics.o(hostName, "address.hostName");
        return hostName;
    }

    @l
    public static final Charset T(@l n nVar, @l Charset charset) throws IOException {
        Intrinsics.p(nVar, "<this>");
        Intrinsics.p(charset, "default");
        int iN4 = nVar.N4(f98158e);
        if (iN4 == -1) {
            return charset;
        }
        if (iN4 == 0) {
            Charset UTF_8 = StandardCharsets.UTF_8;
            Intrinsics.o(UTF_8, "UTF_8");
            return UTF_8;
        }
        if (iN4 == 1) {
            Charset UTF_16BE = StandardCharsets.UTF_16BE;
            Intrinsics.o(UTF_16BE, "UTF_16BE");
            return UTF_16BE;
        }
        if (iN4 == 2) {
            Charset UTF_16LE = StandardCharsets.UTF_16LE;
            Intrinsics.o(UTF_16LE, "UTF_16LE");
            return UTF_16LE;
        }
        if (iN4 == 3) {
            return Charsets.f108687a.b();
        }
        if (iN4 == 4) {
            return Charsets.f108687a.c();
        }
        throw new AssertionError();
    }

    @m
    public static final <T> T U(@l Object instance, @l Class<T> fieldType, @l String fieldName) {
        T tCast;
        Object objU;
        Intrinsics.p(instance, "instance");
        Intrinsics.p(fieldType, "fieldType");
        Intrinsics.p(fieldName, "fieldName");
        Class<?> superclass = instance.getClass();
        while (true) {
            tCast = null;
            if (superclass.equals(Object.class)) {
                if (fieldName.equals("delegate") || (objU = U(instance, Object.class, "delegate")) == null) {
                    return null;
                }
                return (T) U(objU, fieldType, fieldName);
            }
            try {
                Field declaredField = superclass.getDeclaredField(fieldName);
                declaredField.setAccessible(true);
                Object obj = declaredField.get(instance);
                if (!fieldType.isInstance(obj)) {
                    break;
                }
                tCast = fieldType.cast(obj);
                break;
            } catch (NoSuchFieldException unused) {
                superclass = superclass.getSuperclass();
                Intrinsics.o(superclass, "c.superclass");
            }
        }
        return tCast;
    }

    public static final int V(@l n nVar) throws IOException {
        Intrinsics.p(nVar, "<this>");
        return (nVar.readByte() & 255) | ((nVar.readByte() & 255) << 16) | ((nVar.readByte() & 255) << 8);
    }

    public static final int W(@l okio.l lVar, byte b10) throws EOFException {
        Intrinsics.p(lVar, "<this>");
        int i10 = 0;
        while (!lVar.c4() && lVar.y(0L) == b10) {
            i10++;
            lVar.readByte();
        }
        return i10;
    }

    public static final boolean X(@l c1 c1Var, int i10, @l TimeUnit timeUnit) throws IOException {
        Intrinsics.p(c1Var, "<this>");
        Intrinsics.p(timeUnit, "timeUnit");
        long jNanoTime = System.nanoTime();
        long jF = c1Var.I().h() ? c1Var.I().f() - jNanoTime : Long.MAX_VALUE;
        c1Var.I().g(Math.min(jF, timeUnit.toNanos(i10)) + jNanoTime);
        try {
            okio.l lVar = new okio.l();
            while (c1Var.D4(lVar, PlaybackStateCompat.ACTION_PLAY_FROM_URI) != -1) {
                lVar.c();
            }
            if (jF == Long.MAX_VALUE) {
                c1Var.I().c();
                return true;
            }
            c1Var.I().g(jNanoTime + jF);
            return true;
        } catch (InterruptedIOException unused) {
            if (jF == Long.MAX_VALUE) {
                c1Var.I().c();
                return false;
            }
            c1Var.I().g(jNanoTime + jF);
            return false;
        } catch (Throwable th) {
            if (jF == Long.MAX_VALUE) {
                c1Var.I().c();
            } else {
                c1Var.I().g(jNanoTime + jF);
            }
            throw th;
        }
    }

    @l
    public static final ThreadFactory Y(@l final String name, final boolean z10) {
        Intrinsics.p(name, "name");
        return new ThreadFactory() { // from class: gc.e
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return f.Z(name, z10, runnable);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Thread Z(String name, boolean z10, Runnable runnable) {
        Intrinsics.p(name, "$name");
        Thread thread = new Thread(runnable, name);
        thread.setDaemon(z10);
        return thread;
    }

    public static /* synthetic */ r a(r rVar, okhttp3.e eVar) {
        h(rVar, eVar);
        return rVar;
    }

    public static final void a0(@l String name, @l Function0<Unit> block) {
        Intrinsics.p(name, "name");
        Intrinsics.p(block, "block");
        Thread threadCurrentThread = Thread.currentThread();
        String name2 = threadCurrentThread.getName();
        threadCurrentThread.setName(name);
        try {
            block.invoke();
        } finally {
            threadCurrentThread.setName(name2);
        }
    }

    @l
    public static final List<okhttp3.internal.http2.b> b0(@l u uVar) {
        Intrinsics.p(uVar, "<this>");
        IntRange intRangeW1 = RangesKt.W1(0, uVar.size());
        ArrayList arrayList = new ArrayList(CollectionsKt.d0(intRangeW1, 10));
        Iterator<Integer> it = intRangeW1.iterator();
        while (it.hasNext()) {
            int iB = ((IntIterator) it).b();
            arrayList.add(new okhttp3.internal.http2.b(uVar.l(iB), uVar.s(iB)));
        }
        return arrayList;
    }

    public static final <E> void c(@l List<E> list, E e10) {
        Intrinsics.p(list, "<this>");
        if (list.contains(e10)) {
            return;
        }
        list.add(e10);
    }

    @l
    public static final u c0(@l List<okhttp3.internal.http2.b> list) {
        Intrinsics.p(list, "<this>");
        u.a aVar = new u.a();
        for (okhttp3.internal.http2.b bVar : list) {
            aVar.g(bVar.f115155a.s0(), bVar.f115156b.s0());
        }
        return aVar.i();
    }

    public static final int d(byte b10, int i10) {
        return b10 & i10;
    }

    @l
    public static final String d0(int i10) {
        String hexString = Integer.toHexString(i10);
        Intrinsics.o(hexString, "toHexString(this)");
        return hexString;
    }

    public static final int e(short s10, int i10) {
        return s10 & i10;
    }

    @l
    public static final String e0(long j10) {
        String hexString = Long.toHexString(j10);
        Intrinsics.o(hexString, "toHexString(this)");
        return hexString;
    }

    public static final long f(int i10, long j10) {
        return ((long) i10) & j10;
    }

    @l
    public static final String f0(@l v vVar, boolean z10) {
        String strF;
        Intrinsics.p(vVar, "<this>");
        if (StringsKt.n3(vVar.F(), ":", false, 2, null)) {
            strF = "[" + vVar.F() + ']';
        } else {
            strF = vVar.F();
        }
        if (!z10 && vVar.N() == v.f115630k.g(vVar.X())) {
            return strF;
        }
        return strF + ':' + vVar.N();
    }

    @l
    public static final r.c g(@l final r rVar) {
        Intrinsics.p(rVar, "<this>");
        return new r.c() { // from class: gc.d
            @Override // okhttp3.r.c
            public final r a(okhttp3.e eVar) {
                r rVar2 = rVar;
                f.a(rVar2, eVar);
                return rVar2;
            }
        };
    }

    public static /* synthetic */ String g0(v vVar, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return f0(vVar, z10);
    }

    private static final r h(r this_asFactory, okhttp3.e it) {
        Intrinsics.p(this_asFactory, "$this_asFactory");
        Intrinsics.p(it, "it");
        return this_asFactory;
    }

    @l
    public static final <T> List<T> h0(@l List<? extends T> list) {
        Intrinsics.p(list, "<this>");
        List<T> listUnmodifiableList = Collections.unmodifiableList(CollectionsKt.d6(list));
        Intrinsics.o(listUnmodifiableList, "unmodifiableList(toMutableList())");
        return listUnmodifiableList;
    }

    public static final void i(@l Object obj) {
        Intrinsics.p(obj, "<this>");
        if (f98161h && Thread.holdsLock(obj)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + obj);
        }
    }

    @l
    public static final <K, V> Map<K, V> i0(@l Map<K, ? extends V> map) {
        Intrinsics.p(map, "<this>");
        if (map.isEmpty()) {
            return MapsKt.z();
        }
        Map<K, V> mapUnmodifiableMap = Collections.unmodifiableMap(new LinkedHashMap(map));
        Intrinsics.o(mapUnmodifiableMap, "{\n    Collections.unmodi…(LinkedHashMap(this))\n  }");
        return mapUnmodifiableMap;
    }

    public static final void j(@l Object obj) {
        Intrinsics.p(obj, "<this>");
        if (!f98161h || Thread.holdsLock(obj)) {
            return;
        }
        throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + obj);
    }

    public static final long j0(@l String str, long j10) {
        Intrinsics.p(str, "<this>");
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return j10;
        }
    }

    public static final boolean k(@l String str) {
        Intrinsics.p(str, "<this>");
        return f98160g.m(str);
    }

    public static final int k0(@m String str, int i10) {
        if (str != null) {
            try {
                long j10 = Long.parseLong(str);
                if (j10 > n3.f6103c) {
                    return Integer.MAX_VALUE;
                }
                if (j10 < 0) {
                    return 0;
                }
                return (int) j10;
            } catch (NumberFormatException unused) {
            }
        }
        return i10;
    }

    public static final boolean l(@l v vVar, @l v other) {
        Intrinsics.p(vVar, "<this>");
        Intrinsics.p(other, "other");
        return Intrinsics.g(vVar.F(), other.F()) && vVar.N() == other.N() && Intrinsics.g(vVar.X(), other.X());
    }

    @l
    public static final String l0(@l String str, int i10, int i11) {
        Intrinsics.p(str, "<this>");
        int iF = F(str, i10, i11);
        String strSubstring = str.substring(iF, H(str, iF, i11));
        Intrinsics.o(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public static final int m(@l String name, long j10, @m TimeUnit timeUnit) {
        Intrinsics.p(name, "name");
        if (j10 < 0) {
            throw new IllegalStateException(name.concat(" < 0").toString());
        }
        if (timeUnit == null) {
            throw new IllegalStateException("unit == null");
        }
        long millis = timeUnit.toMillis(j10);
        if (millis > n3.f6103c) {
            throw new IllegalArgumentException(name.concat(" too large.").toString());
        }
        if (millis != 0 || j10 <= 0) {
            return (int) millis;
        }
        throw new IllegalArgumentException(name.concat(" too small.").toString());
    }

    public static /* synthetic */ String m0(String str, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = str.length();
        }
        return l0(str, i10, i11);
    }

    public static final void n(long j10, long j11, long j12) {
        if ((j11 | j12) < 0 || j11 > j10 || j10 - j11 < j12) {
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    public static final void n0(@l Object obj) throws InterruptedException {
        Intrinsics.p(obj, "<this>");
        obj.wait();
    }

    public static final void o(@l Closeable closeable) {
        Intrinsics.p(closeable, "<this>");
        try {
            closeable.close();
        } catch (RuntimeException e10) {
            throw e10;
        } catch (Exception unused) {
        }
    }

    @l
    public static final Throwable o0(@l Exception exc, @l List<? extends Exception> suppressed) {
        Intrinsics.p(exc, "<this>");
        Intrinsics.p(suppressed, "suppressed");
        Iterator<? extends Exception> it = suppressed.iterator();
        while (it.hasNext()) {
            ExceptionsKt.a(exc, it.next());
        }
        return exc;
    }

    public static final void p(@l ServerSocket serverSocket) {
        Intrinsics.p(serverSocket, "<this>");
        try {
            serverSocket.close();
        } catch (RuntimeException e10) {
            throw e10;
        } catch (Exception unused) {
        }
    }

    public static final void p0(@l okio.m mVar, int i10) throws IOException {
        Intrinsics.p(mVar, "<this>");
        mVar.writeByte((i10 >>> 16) & 255);
        mVar.writeByte((i10 >>> 8) & 255);
        mVar.writeByte(i10 & 255);
    }

    public static final void q(@l Socket socket) {
        Intrinsics.p(socket, "<this>");
        try {
            socket.close();
        } catch (AssertionError e10) {
            throw e10;
        } catch (RuntimeException e11) {
            if (!Intrinsics.g(e11.getMessage(), "bio == null")) {
                throw e11;
            }
        } catch (Exception unused) {
        }
    }

    @l
    public static final String[] r(@l String[] strArr, @l String value) {
        Intrinsics.p(strArr, "<this>");
        Intrinsics.p(value, "value");
        Object[] objArrCopyOf = Arrays.copyOf(strArr, strArr.length + 1);
        Intrinsics.o(objArrCopyOf, "copyOf(this, newSize)");
        String[] strArr2 = (String[]) objArrCopyOf;
        strArr2[ArraysKt.Oe(strArr2)] = value;
        return strArr2;
    }

    public static final int s(@l String str, char c10, int i10, int i11) {
        Intrinsics.p(str, "<this>");
        while (i10 < i11) {
            if (str.charAt(i10) == c10) {
                return i10;
            }
            i10++;
        }
        return i11;
    }

    public static final int t(@l String str, @l String delimiters, int i10, int i11) {
        Intrinsics.p(str, "<this>");
        Intrinsics.p(delimiters, "delimiters");
        while (i10 < i11) {
            if (StringsKt.m3(delimiters, str.charAt(i10), false, 2, null)) {
                return i10;
            }
            i10++;
        }
        return i11;
    }

    public static /* synthetic */ int u(String str, char c10, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = str.length();
        }
        return s(str, c10, i10, i11);
    }

    public static /* synthetic */ int v(String str, String str2, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = str.length();
        }
        return t(str, str2, i10, i11);
    }

    public static final boolean w(@l c1 c1Var, int i10, @l TimeUnit timeUnit) {
        Intrinsics.p(c1Var, "<this>");
        Intrinsics.p(timeUnit, "timeUnit");
        try {
            return X(c1Var, i10, timeUnit);
        } catch (IOException unused) {
            return false;
        }
    }

    @l
    public static final <T> List<T> x(@l Iterable<? extends T> iterable, @l Function1<? super T, Boolean> predicate) {
        Intrinsics.p(iterable, "<this>");
        Intrinsics.p(predicate, "predicate");
        ArrayList arrayList = EmptyList.f107855a;
        for (T t10 : iterable) {
            if (predicate.invoke(t10).booleanValue()) {
                if (arrayList.isEmpty()) {
                    arrayList = new ArrayList();
                }
                TypeIntrinsics.g(arrayList).add(t10);
            }
        }
        return arrayList;
    }

    @l
    public static final String y(@l String format, @l Object... args) {
        Intrinsics.p(format, "format");
        Intrinsics.p(args, "args");
        StringCompanionObject stringCompanionObject = StringCompanionObject.f108349a;
        Locale locale = Locale.US;
        Object[] objArrCopyOf = Arrays.copyOf(args, args.length);
        return String.format(locale, format, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
    }

    public static final boolean z(@l String[] strArr, @m String[] strArr2, @l Comparator<? super String> comparator) {
        Intrinsics.p(strArr, "<this>");
        Intrinsics.p(comparator, "comparator");
        if (strArr.length != 0 && strArr2 != null && strArr2.length != 0) {
            for (String str : strArr) {
                Iterator itA = ArrayIteratorKt.a(strArr2);
                while (itA.hasNext()) {
                    if (comparator.compare(str, (String) itA.next()) == 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}