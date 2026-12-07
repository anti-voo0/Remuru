package kotlin.ranges;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.collection.n3;
import androidx.compose.runtime.snapshots.p0;
import java.util.NoSuchElementException;
import kotlin.Deprecated;
import kotlin.DeprecatedSinceKotlin;
import kotlin.ExperimentalStdlibApi;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.WasExperimental;
import kotlin.internal.InlineOnly;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import kotlin.random.RandomKt;
import kotlin.ranges.CharProgression;
import kotlin.ranges.IntProgression;
import kotlin.ranges.LongProgression;
import qd.l;
import qd.m;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: _Ranges.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0083\u0001\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\f\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0005\n\u0002\b\u0004\n\u0002\u0010\n\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0003\bª\u0001\n\u0002\u0010\u000f\n\u0002\b%\n\u0002\u0018\u0002\n\u0002\b\n\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\n\u001a\u00020\t*\u00020\bH\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u0015\u0010\f\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\f\u0010\r\u001a\u0015\u0010\u000e\u001a\u0004\u0018\u00010\u0005*\u00020\u0004H\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0015\u0010\u0010\u001a\u0004\u0018\u00010\t*\u00020\bH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0013\u0010\u0012\u001a\u00020\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0012\u0010\u0003\u001a\u0013\u0010\u0013\u001a\u00020\u0005*\u00020\u0004H\u0007¢\u0006\u0004\b\u0013\u0010\u0007\u001a\u0013\u0010\u0014\u001a\u00020\t*\u00020\bH\u0007¢\u0006\u0004\b\u0014\u0010\u000b\u001a\u0015\u0010\u0015\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0015\u0010\r\u001a\u0015\u0010\u0016\u001a\u0004\u0018\u00010\u0005*\u00020\u0004H\u0007¢\u0006\u0004\b\u0016\u0010\u000f\u001a\u0015\u0010\u0017\u001a\u0004\u0018\u00010\t*\u00020\bH\u0007¢\u0006\u0004\b\u0017\u0010\u0011\u001a\u0014\u0010\u0019\u001a\u00020\u0001*\u00020\u0018H\u0087\b¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0014\u0010\u001c\u001a\u00020\u0005*\u00020\u001bH\u0087\b¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0014\u0010\u001f\u001a\u00020\t*\u00020\u001eH\u0087\b¢\u0006\u0004\b\u001f\u0010 \u001a\u001b\u0010#\u001a\u00020\u0001*\u00020\u00182\u0006\u0010\"\u001a\u00020!H\u0007¢\u0006\u0004\b#\u0010$\u001a\u001b\u0010%\u001a\u00020\u0005*\u00020\u001b2\u0006\u0010\"\u001a\u00020!H\u0007¢\u0006\u0004\b%\u0010&\u001a\u001b\u0010'\u001a\u00020\t*\u00020\u001e2\u0006\u0010\"\u001a\u00020!H\u0007¢\u0006\u0004\b'\u0010(\u001a\u0016\u0010)\u001a\u0004\u0018\u00010\u0001*\u00020\u0018H\u0087\b¢\u0006\u0004\b)\u0010*\u001a\u0016\u0010+\u001a\u0004\u0018\u00010\u0005*\u00020\u001bH\u0087\b¢\u0006\u0004\b+\u0010,\u001a\u0016\u0010-\u001a\u0004\u0018\u00010\t*\u00020\u001eH\u0087\b¢\u0006\u0004\b-\u0010.\u001a\u001d\u0010/\u001a\u0004\u0018\u00010\u0001*\u00020\u00182\u0006\u0010\"\u001a\u00020!H\u0007¢\u0006\u0004\b/\u00100\u001a\u001d\u00101\u001a\u0004\u0018\u00010\u0005*\u00020\u001b2\u0006\u0010\"\u001a\u00020!H\u0007¢\u0006\u0004\b1\u00102\u001a\u001d\u00103\u001a\u0004\u0018\u00010\t*\u00020\u001e2\u0006\u0010\"\u001a\u00020!H\u0007¢\u0006\u0004\b3\u00104\u001a\u001e\u00107\u001a\u000206*\u00020\u00182\b\u00105\u001a\u0004\u0018\u00010\u0001H\u0087\n¢\u0006\u0004\b7\u00108\u001a\u001e\u00109\u001a\u000206*\u00020\u001b2\b\u00105\u001a\u0004\u0018\u00010\u0005H\u0087\n¢\u0006\u0004\b9\u0010:\u001a\u001e\u0010;\u001a\u000206*\u00020\u001e2\b\u00105\u001a\u0004\u0018\u00010\tH\u0087\n¢\u0006\u0004\b;\u0010<\u001a\"\u0010@\u001a\u000206*\b\u0012\u0004\u0012\u00020\u00010=2\u0006\u0010?\u001a\u00020>H\u0087\u0002¢\u0006\u0004\b@\u0010A\u001a\"\u0010B\u001a\u000206*\b\u0012\u0004\u0012\u00020\u00050=2\u0006\u0010?\u001a\u00020>H\u0087\u0002¢\u0006\u0004\bB\u0010A\u001a\"\u0010D\u001a\u000206*\b\u0012\u0004\u0012\u00020C0=2\u0006\u0010?\u001a\u00020>H\u0087\u0002¢\u0006\u0004\bD\u0010A\u001a\"\u0010F\u001a\u000206*\b\u0012\u0004\u0012\u00020E0=2\u0006\u0010?\u001a\u00020>H\u0087\u0002¢\u0006\u0004\bF\u0010A\u001a\"\u0010H\u001a\u000206*\b\u0012\u0004\u0012\u00020G0=2\u0006\u0010?\u001a\u00020>H\u0087\u0002¢\u0006\u0004\bH\u0010A\u001a\"\u0010J\u001a\u000206*\b\u0012\u0004\u0012\u00020\u00010I2\u0006\u0010?\u001a\u00020>H\u0087\u0002¢\u0006\u0004\bJ\u0010K\u001a\"\u0010L\u001a\u000206*\b\u0012\u0004\u0012\u00020\u00050I2\u0006\u0010?\u001a\u00020>H\u0087\u0002¢\u0006\u0004\bL\u0010K\u001a\"\u0010M\u001a\u000206*\b\u0012\u0004\u0012\u00020C0I2\u0006\u0010?\u001a\u00020>H\u0087\u0002¢\u0006\u0004\bM\u0010K\u001a\u001c\u0010N\u001a\u000206*\u00020\u00182\u0006\u0010?\u001a\u00020>H\u0087\n¢\u0006\u0004\bN\u0010O\u001a\u001c\u0010P\u001a\u000206*\u00020\u001b2\u0006\u0010?\u001a\u00020>H\u0087\n¢\u0006\u0004\bP\u0010Q\u001a\"\u0010R\u001a\u000206*\b\u0012\u0004\u0012\u00020\u00010=2\u0006\u0010?\u001a\u00020EH\u0087\u0002¢\u0006\u0004\bR\u0010S\u001a\"\u0010T\u001a\u000206*\b\u0012\u0004\u0012\u00020\u00050=2\u0006\u0010?\u001a\u00020EH\u0087\u0002¢\u0006\u0004\bT\u0010S\u001a\"\u0010U\u001a\u000206*\b\u0012\u0004\u0012\u00020>0=2\u0006\u0010?\u001a\u00020EH\u0087\u0002¢\u0006\u0004\bU\u0010S\u001a\"\u0010V\u001a\u000206*\b\u0012\u0004\u0012\u00020C0=2\u0006\u0010?\u001a\u00020EH\u0087\u0002¢\u0006\u0004\bV\u0010S\u001a\"\u0010W\u001a\u000206*\b\u0012\u0004\u0012\u00020G0=2\u0006\u0010?\u001a\u00020EH\u0087\u0002¢\u0006\u0004\bW\u0010S\u001a\"\u0010X\u001a\u000206*\b\u0012\u0004\u0012\u00020\u00010=2\u0006\u0010?\u001a\u00020GH\u0087\u0002¢\u0006\u0004\bX\u0010Y\u001a\"\u0010Z\u001a\u000206*\b\u0012\u0004\u0012\u00020\u00050=2\u0006\u0010?\u001a\u00020GH\u0087\u0002¢\u0006\u0004\bZ\u0010Y\u001a\"\u0010[\u001a\u000206*\b\u0012\u0004\u0012\u00020>0=2\u0006\u0010?\u001a\u00020GH\u0087\u0002¢\u0006\u0004\b[\u0010Y\u001a\"\u0010\\\u001a\u000206*\b\u0012\u0004\u0012\u00020C0=2\u0006\u0010?\u001a\u00020GH\u0087\u0002¢\u0006\u0004\b\\\u0010Y\u001a\"\u0010]\u001a\u000206*\b\u0012\u0004\u0012\u00020E0=2\u0006\u0010?\u001a\u00020GH\u0087\u0002¢\u0006\u0004\b]\u0010Y\u001a\"\u0010^\u001a\u000206*\b\u0012\u0004\u0012\u00020E0I2\u0006\u0010?\u001a\u00020GH\u0087\u0002¢\u0006\u0004\b^\u0010_\u001a\"\u0010`\u001a\u000206*\b\u0012\u0004\u0012\u00020\u00050=2\u0006\u0010?\u001a\u00020\u0001H\u0087\u0002¢\u0006\u0004\b`\u0010a\u001a\"\u0010b\u001a\u000206*\b\u0012\u0004\u0012\u00020>0=2\u0006\u0010?\u001a\u00020\u0001H\u0087\u0002¢\u0006\u0004\bb\u0010a\u001a\"\u0010c\u001a\u000206*\b\u0012\u0004\u0012\u00020C0=2\u0006\u0010?\u001a\u00020\u0001H\u0087\u0002¢\u0006\u0004\bc\u0010a\u001a\"\u0010d\u001a\u000206*\b\u0012\u0004\u0012\u00020E0=2\u0006\u0010?\u001a\u00020\u0001H\u0087\u0002¢\u0006\u0004\bd\u0010a\u001a\"\u0010e\u001a\u000206*\b\u0012\u0004\u0012\u00020G0=2\u0006\u0010?\u001a\u00020\u0001H\u0087\u0002¢\u0006\u0004\be\u0010a\u001a\"\u0010f\u001a\u000206*\b\u0012\u0004\u0012\u00020\u00050I2\u0006\u0010?\u001a\u00020\u0001H\u0087\u0002¢\u0006\u0004\bf\u0010g\u001a\"\u0010h\u001a\u000206*\b\u0012\u0004\u0012\u00020>0I2\u0006\u0010?\u001a\u00020\u0001H\u0087\u0002¢\u0006\u0004\bh\u0010g\u001a\"\u0010i\u001a\u000206*\b\u0012\u0004\u0012\u00020C0I2\u0006\u0010?\u001a\u00020\u0001H\u0087\u0002¢\u0006\u0004\bi\u0010g\u001a\u001c\u0010j\u001a\u000206*\u00020\u001b2\u0006\u0010?\u001a\u00020\u0001H\u0087\n¢\u0006\u0004\bj\u0010k\u001a\"\u0010l\u001a\u000206*\b\u0012\u0004\u0012\u00020\u00010=2\u0006\u0010?\u001a\u00020\u0005H\u0087\u0002¢\u0006\u0004\bl\u0010m\u001a\"\u0010n\u001a\u000206*\b\u0012\u0004\u0012\u00020>0=2\u0006\u0010?\u001a\u00020\u0005H\u0087\u0002¢\u0006\u0004\bn\u0010m\u001a\"\u0010o\u001a\u000206*\b\u0012\u0004\u0012\u00020C0=2\u0006\u0010?\u001a\u00020\u0005H\u0087\u0002¢\u0006\u0004\bo\u0010m\u001a\"\u0010p\u001a\u000206*\b\u0012\u0004\u0012\u00020E0=2\u0006\u0010?\u001a\u00020\u0005H\u0087\u0002¢\u0006\u0004\bp\u0010m\u001a\"\u0010q\u001a\u000206*\b\u0012\u0004\u0012\u00020G0=2\u0006\u0010?\u001a\u00020\u0005H\u0087\u0002¢\u0006\u0004\bq\u0010m\u001a\"\u0010r\u001a\u000206*\b\u0012\u0004\u0012\u00020\u00010I2\u0006\u0010?\u001a\u00020\u0005H\u0087\u0002¢\u0006\u0004\br\u0010s\u001a\"\u0010t\u001a\u000206*\b\u0012\u0004\u0012\u00020>0I2\u0006\u0010?\u001a\u00020\u0005H\u0087\u0002¢\u0006\u0004\bt\u0010s\u001a\"\u0010u\u001a\u000206*\b\u0012\u0004\u0012\u00020C0I2\u0006\u0010?\u001a\u00020\u0005H\u0087\u0002¢\u0006\u0004\bu\u0010s\u001a\u001c\u0010v\u001a\u000206*\u00020\u00182\u0006\u0010?\u001a\u00020\u0005H\u0087\n¢\u0006\u0004\bv\u0010w\u001a\"\u0010x\u001a\u000206*\b\u0012\u0004\u0012\u00020\u00010=2\u0006\u0010?\u001a\u00020CH\u0087\u0002¢\u0006\u0004\bx\u0010y\u001a\"\u0010z\u001a\u000206*\b\u0012\u0004\u0012\u00020\u00050=2\u0006\u0010?\u001a\u00020CH\u0087\u0002¢\u0006\u0004\bz\u0010y\u001a\"\u0010{\u001a\u000206*\b\u0012\u0004\u0012\u00020>0=2\u0006\u0010?\u001a\u00020CH\u0087\u0002¢\u0006\u0004\b{\u0010y\u001a\"\u0010|\u001a\u000206*\b\u0012\u0004\u0012\u00020E0=2\u0006\u0010?\u001a\u00020CH\u0087\u0002¢\u0006\u0004\b|\u0010y\u001a\"\u0010}\u001a\u000206*\b\u0012\u0004\u0012\u00020G0=2\u0006\u0010?\u001a\u00020CH\u0087\u0002¢\u0006\u0004\b}\u0010y\u001a\"\u0010~\u001a\u000206*\b\u0012\u0004\u0012\u00020\u00010I2\u0006\u0010?\u001a\u00020CH\u0087\u0002¢\u0006\u0004\b~\u0010\u007f\u001a$\u0010\u0080\u0001\u001a\u000206*\b\u0012\u0004\u0012\u00020\u00050I2\u0006\u0010?\u001a\u00020CH\u0087\u0002¢\u0006\u0005\b\u0080\u0001\u0010\u007f\u001a$\u0010\u0081\u0001\u001a\u000206*\b\u0012\u0004\u0012\u00020>0I2\u0006\u0010?\u001a\u00020CH\u0087\u0002¢\u0006\u0005\b\u0081\u0001\u0010\u007f\u001a\u001f\u0010\u0082\u0001\u001a\u000206*\u00020\u00182\u0006\u0010?\u001a\u00020CH\u0087\n¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001\u001a\u001f\u0010\u0084\u0001\u001a\u000206*\u00020\u001b2\u0006\u0010?\u001a\u00020CH\u0087\n¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001\u001a \u0010\u0087\u0001\u001a\u00020\u0000*\u00020\u00012\u0007\u0010\u0086\u0001\u001a\u00020>H\u0086\u0004¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001\u001a \u0010\u0089\u0001\u001a\u00020\u0004*\u00020\u00052\u0007\u0010\u0086\u0001\u001a\u00020>H\u0086\u0004¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001\u001a \u0010\u008b\u0001\u001a\u00020\u0000*\u00020>2\u0007\u0010\u0086\u0001\u001a\u00020>H\u0086\u0004¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001\u001a \u0010\u008d\u0001\u001a\u00020\u0000*\u00020C2\u0007\u0010\u0086\u0001\u001a\u00020>H\u0086\u0004¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001\u001a \u0010\u008f\u0001\u001a\u00020\b*\u00020\t2\u0007\u0010\u0086\u0001\u001a\u00020\tH\u0086\u0004¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001\u001a \u0010\u0091\u0001\u001a\u00020\u0000*\u00020\u00012\u0007\u0010\u0086\u0001\u001a\u00020\u0001H\u0086\u0004¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001\u001a \u0010\u0093\u0001\u001a\u00020\u0004*\u00020\u00052\u0007\u0010\u0086\u0001\u001a\u00020\u0001H\u0086\u0004¢\u0006\u0006\b\u0093\u0001\u0010\u0094\u0001\u001a \u0010\u0095\u0001\u001a\u00020\u0000*\u00020>2\u0007\u0010\u0086\u0001\u001a\u00020\u0001H\u0086\u0004¢\u0006\u0006\b\u0095\u0001\u0010\u0096\u0001\u001a \u0010\u0097\u0001\u001a\u00020\u0000*\u00020C2\u0007\u0010\u0086\u0001\u001a\u00020\u0001H\u0086\u0004¢\u0006\u0006\b\u0097\u0001\u0010\u0098\u0001\u001a \u0010\u0099\u0001\u001a\u00020\u0004*\u00020\u00012\u0007\u0010\u0086\u0001\u001a\u00020\u0005H\u0086\u0004¢\u0006\u0006\b\u0099\u0001\u0010\u009a\u0001\u001a \u0010\u009b\u0001\u001a\u00020\u0004*\u00020\u00052\u0007\u0010\u0086\u0001\u001a\u00020\u0005H\u0086\u0004¢\u0006\u0006\b\u009b\u0001\u0010\u009c\u0001\u001a \u0010\u009d\u0001\u001a\u00020\u0004*\u00020>2\u0007\u0010\u0086\u0001\u001a\u00020\u0005H\u0086\u0004¢\u0006\u0006\b\u009d\u0001\u0010\u009e\u0001\u001a \u0010\u009f\u0001\u001a\u00020\u0004*\u00020C2\u0007\u0010\u0086\u0001\u001a\u00020\u0005H\u0086\u0004¢\u0006\u0006\b\u009f\u0001\u0010 \u0001\u001a \u0010¡\u0001\u001a\u00020\u0000*\u00020\u00012\u0007\u0010\u0086\u0001\u001a\u00020CH\u0086\u0004¢\u0006\u0006\b¡\u0001\u0010¢\u0001\u001a \u0010£\u0001\u001a\u00020\u0004*\u00020\u00052\u0007\u0010\u0086\u0001\u001a\u00020CH\u0086\u0004¢\u0006\u0006\b£\u0001\u0010¤\u0001\u001a \u0010¥\u0001\u001a\u00020\u0000*\u00020>2\u0007\u0010\u0086\u0001\u001a\u00020CH\u0086\u0004¢\u0006\u0006\b¥\u0001\u0010¦\u0001\u001a \u0010§\u0001\u001a\u00020\u0000*\u00020C2\u0007\u0010\u0086\u0001\u001a\u00020CH\u0086\u0004¢\u0006\u0006\b§\u0001\u0010¨\u0001\u001a\u0014\u0010©\u0001\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0006\b©\u0001\u0010ª\u0001\u001a\u0014\u0010«\u0001\u001a\u00020\u0004*\u00020\u0004¢\u0006\u0006\b«\u0001\u0010¬\u0001\u001a\u0014\u0010\u00ad\u0001\u001a\u00020\b*\u00020\b¢\u0006\u0006\b\u00ad\u0001\u0010®\u0001\u001a \u0010°\u0001\u001a\u00020\u0000*\u00020\u00002\u0007\u0010¯\u0001\u001a\u00020\u0001H\u0086\u0004¢\u0006\u0006\b°\u0001\u0010±\u0001\u001a \u0010²\u0001\u001a\u00020\u0004*\u00020\u00042\u0007\u0010¯\u0001\u001a\u00020\u0005H\u0086\u0004¢\u0006\u0006\b²\u0001\u0010³\u0001\u001a \u0010´\u0001\u001a\u00020\b*\u00020\b2\u0007\u0010¯\u0001\u001a\u00020\u0001H\u0086\u0004¢\u0006\u0006\b´\u0001\u0010µ\u0001\u001a\u0018\u0010¶\u0001\u001a\u0004\u0018\u00010>*\u00020\u0001H\u0000¢\u0006\u0006\b¶\u0001\u0010·\u0001\u001a\u0018\u0010¸\u0001\u001a\u0004\u0018\u00010>*\u00020\u0005H\u0000¢\u0006\u0006\b¸\u0001\u0010¹\u0001\u001a\u0018\u0010º\u0001\u001a\u0004\u0018\u00010>*\u00020CH\u0000¢\u0006\u0006\bº\u0001\u0010»\u0001\u001a\u0018\u0010¼\u0001\u001a\u0004\u0018\u00010>*\u00020EH\u0000¢\u0006\u0006\b¼\u0001\u0010½\u0001\u001a\u0018\u0010¾\u0001\u001a\u0004\u0018\u00010>*\u00020GH\u0000¢\u0006\u0006\b¾\u0001\u0010¿\u0001\u001a\u0018\u0010À\u0001\u001a\u0004\u0018\u00010\u0001*\u00020\u0005H\u0000¢\u0006\u0006\bÀ\u0001\u0010Á\u0001\u001a\u0018\u0010Â\u0001\u001a\u0004\u0018\u00010\u0001*\u00020EH\u0000¢\u0006\u0006\bÂ\u0001\u0010Ã\u0001\u001a\u0018\u0010Ä\u0001\u001a\u0004\u0018\u00010\u0001*\u00020GH\u0000¢\u0006\u0006\bÄ\u0001\u0010Å\u0001\u001a\u0018\u0010Æ\u0001\u001a\u0004\u0018\u00010\u0005*\u00020EH\u0000¢\u0006\u0006\bÆ\u0001\u0010Ç\u0001\u001a\u0018\u0010È\u0001\u001a\u0004\u0018\u00010\u0005*\u00020GH\u0000¢\u0006\u0006\bÈ\u0001\u0010É\u0001\u001a\u0018\u0010Ê\u0001\u001a\u0004\u0018\u00010C*\u00020\u0001H\u0000¢\u0006\u0006\bÊ\u0001\u0010Ë\u0001\u001a\u0018\u0010Ì\u0001\u001a\u0004\u0018\u00010C*\u00020\u0005H\u0000¢\u0006\u0006\bÌ\u0001\u0010Í\u0001\u001a\u0018\u0010Î\u0001\u001a\u0004\u0018\u00010C*\u00020EH\u0000¢\u0006\u0006\bÎ\u0001\u0010Ï\u0001\u001a\u0018\u0010Ð\u0001\u001a\u0004\u0018\u00010C*\u00020GH\u0000¢\u0006\u0006\bÐ\u0001\u0010Ñ\u0001\u001a \u0010Ò\u0001\u001a\u00020\u0018*\u00020\u00012\u0007\u0010\u0086\u0001\u001a\u00020>H\u0086\u0004¢\u0006\u0006\bÒ\u0001\u0010Ó\u0001\u001a \u0010Ô\u0001\u001a\u00020\u001b*\u00020\u00052\u0007\u0010\u0086\u0001\u001a\u00020>H\u0086\u0004¢\u0006\u0006\bÔ\u0001\u0010Õ\u0001\u001a \u0010Ö\u0001\u001a\u00020\u0018*\u00020>2\u0007\u0010\u0086\u0001\u001a\u00020>H\u0086\u0004¢\u0006\u0006\bÖ\u0001\u0010×\u0001\u001a \u0010Ø\u0001\u001a\u00020\u0018*\u00020C2\u0007\u0010\u0086\u0001\u001a\u00020>H\u0086\u0004¢\u0006\u0006\bØ\u0001\u0010Ù\u0001\u001a \u0010Ú\u0001\u001a\u00020\u001e*\u00020\t2\u0007\u0010\u0086\u0001\u001a\u00020\tH\u0086\u0004¢\u0006\u0006\bÚ\u0001\u0010Û\u0001\u001a \u0010Ü\u0001\u001a\u00020\u0018*\u00020\u00012\u0007\u0010\u0086\u0001\u001a\u00020\u0001H\u0086\u0004¢\u0006\u0006\bÜ\u0001\u0010Ý\u0001\u001a \u0010Þ\u0001\u001a\u00020\u001b*\u00020\u00052\u0007\u0010\u0086\u0001\u001a\u00020\u0001H\u0086\u0004¢\u0006\u0006\bÞ\u0001\u0010ß\u0001\u001a \u0010à\u0001\u001a\u00020\u0018*\u00020>2\u0007\u0010\u0086\u0001\u001a\u00020\u0001H\u0086\u0004¢\u0006\u0006\bà\u0001\u0010á\u0001\u001a \u0010â\u0001\u001a\u00020\u0018*\u00020C2\u0007\u0010\u0086\u0001\u001a\u00020\u0001H\u0086\u0004¢\u0006\u0006\bâ\u0001\u0010ã\u0001\u001a \u0010ä\u0001\u001a\u00020\u001b*\u00020\u00012\u0007\u0010\u0086\u0001\u001a\u00020\u0005H\u0086\u0004¢\u0006\u0006\bä\u0001\u0010å\u0001\u001a \u0010æ\u0001\u001a\u00020\u001b*\u00020\u00052\u0007\u0010\u0086\u0001\u001a\u00020\u0005H\u0086\u0004¢\u0006\u0006\bæ\u0001\u0010ç\u0001\u001a \u0010è\u0001\u001a\u00020\u001b*\u00020>2\u0007\u0010\u0086\u0001\u001a\u00020\u0005H\u0086\u0004¢\u0006\u0006\bè\u0001\u0010é\u0001\u001a \u0010ê\u0001\u001a\u00020\u001b*\u00020C2\u0007\u0010\u0086\u0001\u001a\u00020\u0005H\u0086\u0004¢\u0006\u0006\bê\u0001\u0010ë\u0001\u001a \u0010ì\u0001\u001a\u00020\u0018*\u00020\u00012\u0007\u0010\u0086\u0001\u001a\u00020CH\u0086\u0004¢\u0006\u0006\bì\u0001\u0010í\u0001\u001a \u0010î\u0001\u001a\u00020\u001b*\u00020\u00052\u0007\u0010\u0086\u0001\u001a\u00020CH\u0086\u0004¢\u0006\u0006\bî\u0001\u0010ï\u0001\u001a \u0010ð\u0001\u001a\u00020\u0018*\u00020>2\u0007\u0010\u0086\u0001\u001a\u00020CH\u0086\u0004¢\u0006\u0006\bð\u0001\u0010ñ\u0001\u001a \u0010ò\u0001\u001a\u00020\u0018*\u00020C2\u0007\u0010\u0086\u0001\u001a\u00020CH\u0086\u0004¢\u0006\u0006\bò\u0001\u0010ó\u0001\u001a.\u0010ö\u0001\u001a\u00028\u0000\"\u000f\b\u0000\u00107*\t\u0012\u0004\u0012\u00028\u00000ô\u0001*\u00028\u00002\u0007\u0010õ\u0001\u001a\u00028\u0000¢\u0006\u0006\bö\u0001\u0010÷\u0001\u001a\u001d\u0010ø\u0001\u001a\u00020>*\u00020>2\u0007\u0010õ\u0001\u001a\u00020>¢\u0006\u0006\bø\u0001\u0010ù\u0001\u001a\u001d\u0010ú\u0001\u001a\u00020C*\u00020C2\u0007\u0010õ\u0001\u001a\u00020C¢\u0006\u0006\bú\u0001\u0010û\u0001\u001a\u001d\u0010ü\u0001\u001a\u00020\u0001*\u00020\u00012\u0007\u0010õ\u0001\u001a\u00020\u0001¢\u0006\u0006\bü\u0001\u0010ý\u0001\u001a\u001d\u0010þ\u0001\u001a\u00020\u0005*\u00020\u00052\u0007\u0010õ\u0001\u001a\u00020\u0005¢\u0006\u0006\bþ\u0001\u0010ÿ\u0001\u001a\u001d\u0010\u0080\u0002\u001a\u00020G*\u00020G2\u0007\u0010õ\u0001\u001a\u00020G¢\u0006\u0006\b\u0080\u0002\u0010\u0081\u0002\u001a\u001d\u0010\u0082\u0002\u001a\u00020E*\u00020E2\u0007\u0010õ\u0001\u001a\u00020E¢\u0006\u0006\b\u0082\u0002\u0010\u0083\u0002\u001a.\u0010\u0085\u0002\u001a\u00028\u0000\"\u000f\b\u0000\u00107*\t\u0012\u0004\u0012\u00028\u00000ô\u0001*\u00028\u00002\u0007\u0010\u0084\u0002\u001a\u00028\u0000¢\u0006\u0006\b\u0085\u0002\u0010÷\u0001\u001a\u001d\u0010\u0086\u0002\u001a\u00020>*\u00020>2\u0007\u0010\u0084\u0002\u001a\u00020>¢\u0006\u0006\b\u0086\u0002\u0010ù\u0001\u001a\u001d\u0010\u0087\u0002\u001a\u00020C*\u00020C2\u0007\u0010\u0084\u0002\u001a\u00020C¢\u0006\u0006\b\u0087\u0002\u0010û\u0001\u001a\u001d\u0010\u0088\u0002\u001a\u00020\u0001*\u00020\u00012\u0007\u0010\u0084\u0002\u001a\u00020\u0001¢\u0006\u0006\b\u0088\u0002\u0010ý\u0001\u001a\u001d\u0010\u0089\u0002\u001a\u00020\u0005*\u00020\u00052\u0007\u0010\u0084\u0002\u001a\u00020\u0005¢\u0006\u0006\b\u0089\u0002\u0010ÿ\u0001\u001a\u001d\u0010\u008a\u0002\u001a\u00020G*\u00020G2\u0007\u0010\u0084\u0002\u001a\u00020G¢\u0006\u0006\b\u008a\u0002\u0010\u0081\u0002\u001a\u001d\u0010\u008b\u0002\u001a\u00020E*\u00020E2\u0007\u0010\u0084\u0002\u001a\u00020E¢\u0006\u0006\b\u008b\u0002\u0010\u0083\u0002\u001a;\u0010\u008c\u0002\u001a\u00028\u0000\"\u000f\b\u0000\u00107*\t\u0012\u0004\u0012\u00028\u00000ô\u0001*\u00028\u00002\t\u0010õ\u0001\u001a\u0004\u0018\u00018\u00002\t\u0010\u0084\u0002\u001a\u0004\u0018\u00018\u0000¢\u0006\u0006\b\u008c\u0002\u0010\u008d\u0002\u001a&\u0010\u008e\u0002\u001a\u00020>*\u00020>2\u0007\u0010õ\u0001\u001a\u00020>2\u0007\u0010\u0084\u0002\u001a\u00020>¢\u0006\u0006\b\u008e\u0002\u0010\u008f\u0002\u001a&\u0010\u0090\u0002\u001a\u00020C*\u00020C2\u0007\u0010õ\u0001\u001a\u00020C2\u0007\u0010\u0084\u0002\u001a\u00020C¢\u0006\u0006\b\u0090\u0002\u0010\u0091\u0002\u001a&\u0010\u0092\u0002\u001a\u00020\u0001*\u00020\u00012\u0007\u0010õ\u0001\u001a\u00020\u00012\u0007\u0010\u0084\u0002\u001a\u00020\u0001¢\u0006\u0006\b\u0092\u0002\u0010\u0093\u0002\u001a&\u0010\u0094\u0002\u001a\u00020\u0005*\u00020\u00052\u0007\u0010õ\u0001\u001a\u00020\u00052\u0007\u0010\u0084\u0002\u001a\u00020\u0005¢\u0006\u0006\b\u0094\u0002\u0010\u0095\u0002\u001a&\u0010\u0096\u0002\u001a\u00020G*\u00020G2\u0007\u0010õ\u0001\u001a\u00020G2\u0007\u0010\u0084\u0002\u001a\u00020G¢\u0006\u0006\b\u0096\u0002\u0010\u0097\u0002\u001a&\u0010\u0098\u0002\u001a\u00020E*\u00020E2\u0007\u0010õ\u0001\u001a\u00020E2\u0007\u0010\u0084\u0002\u001a\u00020E¢\u0006\u0006\b\u0098\u0002\u0010\u0099\u0002\u001a7\u0010\u009c\u0002\u001a\u00028\u0000\"\u000f\b\u0000\u00107*\t\u0012\u0004\u0012\u00028\u00000ô\u0001*\u00028\u00002\u000e\u0010\u009b\u0002\u001a\t\u0012\u0004\u0012\u00028\u00000\u009a\u0002H\u0007¢\u0006\u0006\b\u009c\u0002\u0010\u009d\u0002\u001a4\u0010\u009e\u0002\u001a\u00028\u0000\"\u000f\b\u0000\u00107*\t\u0012\u0004\u0012\u00028\u00000ô\u0001*\u00028\u00002\r\u0010\u009b\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000=¢\u0006\u0006\b\u009e\u0002\u0010\u009f\u0002\u001a#\u0010 \u0002\u001a\u00020\u0001*\u00020\u00012\r\u0010\u009b\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010=¢\u0006\u0006\b \u0002\u0010¡\u0002\u001a#\u0010¢\u0002\u001a\u00020\u0005*\u00020\u00052\r\u0010\u009b\u0002\u001a\b\u0012\u0004\u0012\u00020\u00050=¢\u0006\u0006\b¢\u0002\u0010£\u0002¨\u0006¤\u0002"}, d2 = {"Lkotlin/ranges/IntProgression;", "", "x0", "(Lkotlin/ranges/IntProgression;)I", "Lkotlin/ranges/LongProgression;", "", "y0", "(Lkotlin/ranges/LongProgression;)J", "Lkotlin/ranges/CharProgression;", "", "w0", "(Lkotlin/ranges/CharProgression;)C", "A0", "(Lkotlin/ranges/IntProgression;)Ljava/lang/Integer;", "B0", "(Lkotlin/ranges/LongProgression;)Ljava/lang/Long;", "z0", "(Lkotlin/ranges/CharProgression;)Ljava/lang/Character;", "Q0", "R0", "P0", "T0", "U0", "S0", "Lkotlin/ranges/IntRange;", "f1", "(Lkotlin/ranges/IntRange;)I", "Lkotlin/ranges/LongRange;", "h1", "(Lkotlin/ranges/LongRange;)J", "Lkotlin/ranges/CharRange;", "d1", "(Lkotlin/ranges/CharRange;)C", "Lkotlin/random/Random;", "random", "g1", "(Lkotlin/ranges/IntRange;Lkotlin/random/Random;)I", "i1", "(Lkotlin/ranges/LongRange;Lkotlin/random/Random;)J", "e1", "(Lkotlin/ranges/CharRange;Lkotlin/random/Random;)C", "l1", "(Lkotlin/ranges/IntRange;)Ljava/lang/Integer;", "n1", "(Lkotlin/ranges/LongRange;)Ljava/lang/Long;", "j1", "(Lkotlin/ranges/CharRange;)Ljava/lang/Character;", "m1", "(Lkotlin/ranges/IntRange;Lkotlin/random/Random;)Ljava/lang/Integer;", "o1", "(Lkotlin/ranges/LongRange;Lkotlin/random/Random;)Ljava/lang/Long;", "k1", "(Lkotlin/ranges/CharRange;Lkotlin/random/Random;)Ljava/lang/Character;", "element", "", "T", "(Lkotlin/ranges/IntRange;Ljava/lang/Integer;)Z", "X", "(Lkotlin/ranges/LongRange;Ljava/lang/Long;)Z", "Q", "(Lkotlin/ranges/CharRange;Ljava/lang/Character;)Z", "Lkotlin/ranges/ClosedRange;", "", "value", "H0", "(Lkotlin/ranges/ClosedRange;B)Z", "V0", "", "s1", "", "Z", "", "C0", "Lkotlin/ranges/OpenEndRange;", "M0", "(Lkotlin/ranges/OpenEndRange;B)Z", "a1", "x1", "R", "(Lkotlin/ranges/IntRange;B)Z", "V", "(Lkotlin/ranges/LongRange;B)Z", "I0", "(Lkotlin/ranges/ClosedRange;D)Z", "W0", "j", "t1", "D0", "J0", "(Lkotlin/ranges/ClosedRange;F)Z", "X0", "k", "u1", "a0", "e0", "(Lkotlin/ranges/OpenEndRange;F)Z", "Y0", "(Lkotlin/ranges/ClosedRange;I)Z", "l", "v1", "b0", "E0", "b1", "(Lkotlin/ranges/OpenEndRange;I)Z", "o", "y1", "W", "(Lkotlin/ranges/LongRange;I)Z", "K0", "(Lkotlin/ranges/ClosedRange;J)Z", "m", "w1", "c0", "F0", "N0", "(Lkotlin/ranges/OpenEndRange;J)Z", "p", "z1", "S", "(Lkotlin/ranges/IntRange;J)Z", "L0", "(Lkotlin/ranges/ClosedRange;S)Z", "Z0", "n", "d0", "G0", "O0", "(Lkotlin/ranges/OpenEndRange;S)Z", "c1", "q", "U", "(Lkotlin/ranges/IntRange;S)Z", "Y", "(Lkotlin/ranges/LongRange;S)Z", "to", "j0", "(IB)Lkotlin/ranges/IntProgression;", "r0", "(JB)Lkotlin/ranges/LongProgression;", "g0", "(BB)Lkotlin/ranges/IntProgression;", "m0", "(SB)Lkotlin/ranges/IntProgression;", "f0", "(CC)Lkotlin/ranges/CharProgression;", "k0", "(II)Lkotlin/ranges/IntProgression;", "s0", "(JI)Lkotlin/ranges/LongProgression;", "h0", "(BI)Lkotlin/ranges/IntProgression;", "n0", "(SI)Lkotlin/ranges/IntProgression;", "q0", "(IJ)Lkotlin/ranges/LongProgression;", "t0", "(JJ)Lkotlin/ranges/LongProgression;", "p0", "(BJ)Lkotlin/ranges/LongProgression;", "v0", "(SJ)Lkotlin/ranges/LongProgression;", "l0", "(IS)Lkotlin/ranges/IntProgression;", "u0", "(JS)Lkotlin/ranges/LongProgression;", "i0", "(BS)Lkotlin/ranges/IntProgression;", "o0", "(SS)Lkotlin/ranges/IntProgression;", "q1", "(Lkotlin/ranges/IntProgression;)Lkotlin/ranges/IntProgression;", "r1", "(Lkotlin/ranges/LongProgression;)Lkotlin/ranges/LongProgression;", "p1", "(Lkotlin/ranges/CharProgression;)Lkotlin/ranges/CharProgression;", "step", "B1", "(Lkotlin/ranges/IntProgression;I)Lkotlin/ranges/IntProgression;", "C1", "(Lkotlin/ranges/LongProgression;J)Lkotlin/ranges/LongProgression;", "A1", "(Lkotlin/ranges/CharProgression;I)Lkotlin/ranges/CharProgression;", "F1", "(I)Ljava/lang/Byte;", "G1", "(J)Ljava/lang/Byte;", "H1", "(S)Ljava/lang/Byte;", "D1", "(D)Ljava/lang/Byte;", "E1", "(F)Ljava/lang/Byte;", "K1", "(J)Ljava/lang/Integer;", "I1", "(D)Ljava/lang/Integer;", "J1", "(F)Ljava/lang/Integer;", "L1", "(D)Ljava/lang/Long;", "M1", "(F)Ljava/lang/Long;", "P1", "(I)Ljava/lang/Short;", "Q1", "(J)Ljava/lang/Short;", "N1", "(D)Ljava/lang/Short;", "O1", "(F)Ljava/lang/Short;", "V1", "(IB)Lkotlin/ranges/IntRange;", "d2", "(JB)Lkotlin/ranges/LongRange;", "S1", "(BB)Lkotlin/ranges/IntRange;", "Y1", "(SB)Lkotlin/ranges/IntRange;", "R1", "(CC)Lkotlin/ranges/CharRange;", "W1", "(II)Lkotlin/ranges/IntRange;", "e2", "(JI)Lkotlin/ranges/LongRange;", "T1", "(BI)Lkotlin/ranges/IntRange;", "Z1", "(SI)Lkotlin/ranges/IntRange;", "c2", "(IJ)Lkotlin/ranges/LongRange;", "f2", "(JJ)Lkotlin/ranges/LongRange;", "b2", "(BJ)Lkotlin/ranges/LongRange;", "h2", "(SJ)Lkotlin/ranges/LongRange;", "X1", "(IS)Lkotlin/ranges/IntRange;", "g2", "(JS)Lkotlin/ranges/LongRange;", "U1", "(BS)Lkotlin/ranges/IntRange;", "a2", "(SS)Lkotlin/ranges/IntRange;", "", "minimumValue", "w", "(Ljava/lang/Comparable;Ljava/lang/Comparable;)Ljava/lang/Comparable;", "r", "(BB)B", "x", "(SS)S", "u", "(II)I", "v", "(JJ)J", "t", "(FF)F", "s", "(DD)D", "maximumValue", "D", "y", "E", "B", "C", "A", "z", "M", "(Ljava/lang/Comparable;Ljava/lang/Comparable;Ljava/lang/Comparable;)Ljava/lang/Comparable;", "F", "(BBB)B", "P", "(SSS)S", "I", "(III)I", "K", "(JJJ)J", "H", "(FFF)F", "G", "(DDD)D", "Lkotlin/ranges/ClosedFloatingPointRange;", "range", "N", "(Ljava/lang/Comparable;Lkotlin/ranges/ClosedFloatingPointRange;)Ljava/lang/Comparable;", "O", "(Ljava/lang/Comparable;Lkotlin/ranges/ClosedRange;)Ljava/lang/Comparable;", "J", "(ILkotlin/ranges/ClosedRange;)I", "L", "(JLkotlin/ranges/ClosedRange;)J", "kotlin-stdlib"}, k = 5, mv = {2, 2, 0}, xi = 49, xs = "kotlin/ranges/RangesKt")
@SourceDebugExtension({"SMAP\n_Ranges.kt\nKotlin\n*S Kotlin\n*F\n+ 1 _Ranges.kt\nkotlin/ranges/RangesKt___RangesKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1572:1\n1#2:1573\n*E\n"})
public class h extends g {
    public static float A(float f10, float f11) {
        return f10 > f11 ? f11 : f10;
    }

    @m
    @SinceKotlin(version = "1.7")
    public static final Integer A0(@l IntProgression intProgression) {
        Intrinsics.p(intProgression, "<this>");
        if (intProgression.isEmpty()) {
            return null;
        }
        return Integer.valueOf(intProgression.j());
    }

    @l
    public static final CharProgression A1(@l CharProgression charProgression, int i10) {
        Intrinsics.p(charProgression, "<this>");
        g.a(i10 > 0, Integer.valueOf(i10));
        CharProgression.Companion companion = CharProgression.f108422d;
        char cJ = charProgression.j();
        char cL = charProgression.l();
        if (charProgression.m() <= 0) {
            i10 = -i10;
        }
        companion.getClass();
        return new CharProgression(cJ, cL, i10);
    }

    public static int B(int i10, int i11) {
        return i10 > i11 ? i11 : i10;
    }

    @m
    @SinceKotlin(version = "1.7")
    public static final Long B0(@l LongProgression longProgression) {
        Intrinsics.p(longProgression, "<this>");
        if (longProgression.isEmpty()) {
            return null;
        }
        return Long.valueOf(longProgression.j());
    }

    @l
    public static IntProgression B1(@l IntProgression intProgression, int i10) {
        Intrinsics.p(intProgression, "<this>");
        g.a(i10 > 0, Integer.valueOf(i10));
        IntProgression.Companion companion = IntProgression.f108432d;
        int iJ = intProgression.j();
        int iL = intProgression.l();
        if (intProgression.m() <= 0) {
            i10 = -i10;
        }
        companion.getClass();
        return new IntProgression(iJ, iL, i10);
    }

    public static long C(long j10, long j11) {
        return j10 > j11 ? j11 : j10;
    }

    @Deprecated(message = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    @DeprecatedSinceKotlin(errorSince = "1.4", hiddenSince = "1.5", warningSince = "1.3")
    @JvmName(name = "floatRangeContains")
    public static final /* synthetic */ boolean C0(ClosedRange closedRange, byte b10) {
        Intrinsics.p(closedRange, "<this>");
        return closedRange.b(Float.valueOf(b10));
    }

    @l
    public static final LongProgression C1(@l LongProgression longProgression, long j10) {
        Intrinsics.p(longProgression, "<this>");
        g.a(j10 > 0, Long.valueOf(j10));
        LongProgression.Companion companion = LongProgression.f108442d;
        long j11 = longProgression.j();
        long jL = longProgression.l();
        if (longProgression.m() <= 0) {
            j10 = -j10;
        }
        long j12 = j10;
        companion.getClass();
        return new LongProgression(j11, jL, j12);
    }

    @l
    public static <T extends Comparable<? super T>> T D(@l T t10, @l T maximumValue) {
        Intrinsics.p(t10, "<this>");
        Intrinsics.p(maximumValue, "maximumValue");
        return t10.compareTo(maximumValue) > 0 ? maximumValue : t10;
    }

    @JvmName(name = "floatRangeContains")
    public static final boolean D0(@l ClosedRange<Float> closedRange, double d10) {
        Intrinsics.p(closedRange, "<this>");
        return closedRange.b(Float.valueOf((float) d10));
    }

    @m
    public static final Byte D1(double d10) {
        if (-128.0d > d10 || d10 > 127.0d) {
            return null;
        }
        return Byte.valueOf((byte) d10);
    }

    public static final short E(short s10, short s11) {
        return s10 > s11 ? s11 : s10;
    }

    @Deprecated(message = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    @DeprecatedSinceKotlin(errorSince = "1.4", hiddenSince = "1.5", warningSince = "1.3")
    @JvmName(name = "floatRangeContains")
    public static final /* synthetic */ boolean E0(ClosedRange closedRange, int i10) {
        Intrinsics.p(closedRange, "<this>");
        return closedRange.b(Float.valueOf(i10));
    }

    @m
    public static final Byte E1(float f10) {
        if (-128.0f > f10 || f10 > 127.0f) {
            return null;
        }
        return Byte.valueOf((byte) f10);
    }

    public static final byte F(byte b10, byte b11, byte b12) {
        if (b11 <= b12) {
            return b10 < b11 ? b11 : b10 > b12 ? b12 : b10;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + ((int) b12) + " is less than minimum " + ((int) b11) + org.apache.commons.io.j.f116242a);
    }

    @Deprecated(message = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    @DeprecatedSinceKotlin(errorSince = "1.4", hiddenSince = "1.5", warningSince = "1.3")
    @JvmName(name = "floatRangeContains")
    public static final /* synthetic */ boolean F0(ClosedRange closedRange, long j10) {
        Intrinsics.p(closedRange, "<this>");
        return closedRange.b(Float.valueOf(j10));
    }

    @m
    public static final Byte F1(int i10) {
        if (-128 > i10 || i10 >= 128) {
            return null;
        }
        return Byte.valueOf((byte) i10);
    }

    public static double G(double d10, double d11, double d12) {
        if (d11 <= d12) {
            return d10 < d11 ? d11 : d10 > d12 ? d12 : d10;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + d12 + " is less than minimum " + d11 + org.apache.commons.io.j.f116242a);
    }

    @Deprecated(message = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    @DeprecatedSinceKotlin(errorSince = "1.4", hiddenSince = "1.5", warningSince = "1.3")
    @JvmName(name = "floatRangeContains")
    public static final /* synthetic */ boolean G0(ClosedRange closedRange, short s10) {
        Intrinsics.p(closedRange, "<this>");
        return closedRange.b(Float.valueOf(s10));
    }

    @m
    public static final Byte G1(long j10) {
        if (-128 > j10 || j10 >= 128) {
            return null;
        }
        return Byte.valueOf((byte) j10);
    }

    public static float H(float f10, float f11, float f12) {
        if (f11 <= f12) {
            return f10 < f11 ? f11 : f10 > f12 ? f12 : f10;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + f12 + " is less than minimum " + f11 + org.apache.commons.io.j.f116242a);
    }

    @JvmName(name = "intRangeContains")
    public static final boolean H0(@l ClosedRange<Integer> closedRange, byte b10) {
        Intrinsics.p(closedRange, "<this>");
        return closedRange.b(Integer.valueOf(b10));
    }

    @m
    public static final Byte H1(short s10) {
        if (-128 > s10 || s10 >= 128) {
            return null;
        }
        return Byte.valueOf((byte) s10);
    }

    public static int I(int i10, int i11, int i12) {
        if (i11 <= i12) {
            return i10 < i11 ? i11 : i10 > i12 ? i12 : i10;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i12 + " is less than minimum " + i11 + org.apache.commons.io.j.f116242a);
    }

    @Deprecated(message = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    @DeprecatedSinceKotlin(errorSince = "1.4", hiddenSince = "1.5", warningSince = "1.3")
    @JvmName(name = "intRangeContains")
    public static final /* synthetic */ boolean I0(ClosedRange closedRange, double d10) {
        Intrinsics.p(closedRange, "<this>");
        Integer numI1 = I1(d10);
        if (numI1 != null) {
            return closedRange.b(numI1);
        }
        return false;
    }

    @m
    public static final Integer I1(double d10) {
        if (-2.147483648E9d > d10 || d10 > 2.147483647E9d) {
            return null;
        }
        return Integer.valueOf((int) d10);
    }

    public static int J(int i10, @l ClosedRange<Integer> range) {
        Intrinsics.p(range, "range");
        if (range instanceof ClosedFloatingPointRange) {
            return ((Number) N(Integer.valueOf(i10), (ClosedFloatingPointRange) range)).intValue();
        }
        if (!range.isEmpty()) {
            return i10 < ((Number) range.B()).intValue() ? ((Number) range.B()).intValue() : i10 > ((Number) range.e()).intValue() ? ((Number) range.e()).intValue() : i10;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: " + range + org.apache.commons.io.j.f116242a);
    }

    @Deprecated(message = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    @DeprecatedSinceKotlin(errorSince = "1.4", hiddenSince = "1.5", warningSince = "1.3")
    @JvmName(name = "intRangeContains")
    public static final /* synthetic */ boolean J0(ClosedRange closedRange, float f10) {
        Intrinsics.p(closedRange, "<this>");
        Integer numJ1 = J1(f10);
        if (numJ1 != null) {
            return closedRange.b(numJ1);
        }
        return false;
    }

    @m
    public static final Integer J1(float f10) {
        if (-2.1474836E9f > f10 || f10 > 2.1474836E9f) {
            return null;
        }
        return Integer.valueOf((int) f10);
    }

    public static long K(long j10, long j11, long j12) {
        if (j11 <= j12) {
            return j10 < j11 ? j11 : j10 > j12 ? j12 : j10;
        }
        throw new IllegalArgumentException(androidx.activity.l.a(p0.a("Cannot coerce value to an empty range: maximum ", j12, " is less than minimum "), j11, org.apache.commons.io.j.f116242a));
    }

    @JvmName(name = "intRangeContains")
    public static final boolean K0(@l ClosedRange<Integer> closedRange, long j10) {
        Intrinsics.p(closedRange, "<this>");
        Integer numK1 = K1(j10);
        if (numK1 != null) {
            return closedRange.b(numK1);
        }
        return false;
    }

    @m
    public static final Integer K1(long j10) {
        if (n3.f6108h > j10 || j10 >= 2147483648L) {
            return null;
        }
        return Integer.valueOf((int) j10);
    }

    public static long L(long j10, @l ClosedRange<Long> range) {
        Intrinsics.p(range, "range");
        if (range instanceof ClosedFloatingPointRange) {
            return ((Number) N(Long.valueOf(j10), (ClosedFloatingPointRange) range)).longValue();
        }
        if (!range.isEmpty()) {
            return j10 < ((Number) range.B()).longValue() ? ((Number) range.B()).longValue() : j10 > ((Number) range.e()).longValue() ? ((Number) range.e()).longValue() : j10;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: " + range + org.apache.commons.io.j.f116242a);
    }

    @JvmName(name = "intRangeContains")
    public static final boolean L0(@l ClosedRange<Integer> closedRange, short s10) {
        Intrinsics.p(closedRange, "<this>");
        return closedRange.b(Integer.valueOf(s10));
    }

    @m
    public static final Long L1(double d10) {
        if (-9.223372036854776E18d > d10 || d10 > 9.223372036854776E18d) {
            return null;
        }
        return Long.valueOf((long) d10);
    }

    @l
    public static <T extends Comparable<? super T>> T M(@l T t10, @m T t11, @m T t12) {
        Intrinsics.p(t10, "<this>");
        if (t11 == null || t12 == null) {
            if (t11 != null && t10.compareTo(t11) < 0) {
                return t11;
            }
            if (t12 != null && t10.compareTo(t12) > 0) {
                return t12;
            }
        } else {
            if (t11.compareTo(t12) > 0) {
                throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + t12 + " is less than minimum " + t11 + org.apache.commons.io.j.f116242a);
            }
            if (t10.compareTo(t11) < 0) {
                return t11;
            }
            if (t10.compareTo(t12) > 0) {
                return t12;
            }
        }
        return t10;
    }

    @SinceKotlin(version = "1.9")
    @WasExperimental(markerClass = {ExperimentalStdlibApi.class})
    @JvmName(name = "intRangeContains")
    public static final boolean M0(@l OpenEndRange<Integer> openEndRange, byte b10) {
        Intrinsics.p(openEndRange, "<this>");
        return openEndRange.b(Integer.valueOf(b10));
    }

    @m
    public static final Long M1(float f10) {
        if (-9.223372E18f > f10 || f10 > 9.223372E18f) {
            return null;
        }
        return Long.valueOf((long) f10);
    }

    @SinceKotlin(version = "1.1")
    @l
    public static <T extends Comparable<? super T>> T N(@l T t10, @l ClosedFloatingPointRange<T> range) {
        Intrinsics.p(t10, "<this>");
        Intrinsics.p(range, "range");
        if (!range.isEmpty()) {
            return (!range.c(t10, range.B()) || range.c(range.B(), t10)) ? (!range.c(range.e(), t10) || range.c(t10, range.e())) ? t10 : range.e() : range.B();
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: " + range + org.apache.commons.io.j.f116242a);
    }

    @SinceKotlin(version = "1.9")
    @WasExperimental(markerClass = {ExperimentalStdlibApi.class})
    @JvmName(name = "intRangeContains")
    public static final boolean N0(@l OpenEndRange<Integer> openEndRange, long j10) {
        Intrinsics.p(openEndRange, "<this>");
        Integer numK1 = K1(j10);
        if (numK1 != null) {
            return openEndRange.b(numK1);
        }
        return false;
    }

    @m
    public static final Short N1(double d10) {
        if (-32768.0d > d10 || d10 > 32767.0d) {
            return null;
        }
        return Short.valueOf((short) d10);
    }

    @l
    public static final <T extends Comparable<? super T>> T O(@l T t10, @l ClosedRange<T> range) {
        Intrinsics.p(t10, "<this>");
        Intrinsics.p(range, "range");
        if (range instanceof ClosedFloatingPointRange) {
            return (T) N(t10, (ClosedFloatingPointRange) range);
        }
        if (!range.isEmpty()) {
            return t10.compareTo(range.B()) < 0 ? (T) range.B() : t10.compareTo(range.e()) > 0 ? (T) range.e() : t10;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: " + range + org.apache.commons.io.j.f116242a);
    }

    @SinceKotlin(version = "1.9")
    @WasExperimental(markerClass = {ExperimentalStdlibApi.class})
    @JvmName(name = "intRangeContains")
    public static final boolean O0(@l OpenEndRange<Integer> openEndRange, short s10) {
        Intrinsics.p(openEndRange, "<this>");
        return openEndRange.b(Integer.valueOf(s10));
    }

    @m
    public static final Short O1(float f10) {
        if (-32768.0f > f10 || f10 > 32767.0f) {
            return null;
        }
        return Short.valueOf((short) f10);
    }

    public static final short P(short s10, short s11, short s12) {
        if (s11 <= s12) {
            return s10 < s11 ? s11 : s10 > s12 ? s12 : s10;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + ((int) s12) + " is less than minimum " + ((int) s11) + org.apache.commons.io.j.f116242a);
    }

    @SinceKotlin(version = "1.7")
    public static final char P0(@l CharProgression charProgression) {
        Intrinsics.p(charProgression, "<this>");
        if (!charProgression.isEmpty()) {
            return charProgression.l();
        }
        throw new NoSuchElementException("Progression " + charProgression + " is empty.");
    }

    @m
    public static final Short P1(int i10) {
        if (-32768 > i10 || i10 >= 32768) {
            return null;
        }
        return Short.valueOf((short) i10);
    }

    @SinceKotlin(version = "1.3")
    @InlineOnly
    private static final boolean Q(CharRange charRange, Character ch) {
        Intrinsics.p(charRange, "<this>");
        return ch != null && charRange.q(ch.charValue());
    }

    @SinceKotlin(version = "1.7")
    public static final int Q0(@l IntProgression intProgression) {
        Intrinsics.p(intProgression, "<this>");
        if (!intProgression.isEmpty()) {
            return intProgression.l();
        }
        throw new NoSuchElementException("Progression " + intProgression + " is empty.");
    }

    @m
    public static final Short Q1(long j10) {
        if (-32768 > j10 || j10 >= PlaybackStateCompat.ACTION_PREPARE_FROM_MEDIA_ID) {
            return null;
        }
        return Short.valueOf((short) j10);
    }

    @InlineOnly
    private static final boolean R(IntRange intRange, byte b10) {
        Intrinsics.p(intRange, "<this>");
        return H0(intRange, b10);
    }

    @SinceKotlin(version = "1.7")
    public static final long R0(@l LongProgression longProgression) {
        Intrinsics.p(longProgression, "<this>");
        if (!longProgression.isEmpty()) {
            return longProgression.l();
        }
        throw new NoSuchElementException("Progression " + longProgression + " is empty.");
    }

    @l
    public static final CharRange R1(char c10, char c11) {
        if (Intrinsics.t(c11, 0) > 0) {
            return new CharRange(c10, (char) (c11 - 1), 1);
        }
        CharRange.f108430e.getClass();
        return CharRange.f108431f;
    }

    @InlineOnly
    private static final boolean S(IntRange intRange, long j10) {
        Intrinsics.p(intRange, "<this>");
        return K0(intRange, j10);
    }

    @m
    @SinceKotlin(version = "1.7")
    public static final Character S0(@l CharProgression charProgression) {
        Intrinsics.p(charProgression, "<this>");
        if (charProgression.isEmpty()) {
            return null;
        }
        return Character.valueOf(charProgression.l());
    }

    @l
    public static final IntRange S1(byte b10, byte b11) {
        return new IntRange(b10, b11 - 1, 1);
    }

    @SinceKotlin(version = "1.3")
    @InlineOnly
    private static final boolean T(IntRange intRange, Integer num) {
        Intrinsics.p(intRange, "<this>");
        return num != null && intRange.q(num.intValue());
    }

    @m
    @SinceKotlin(version = "1.7")
    public static final Integer T0(@l IntProgression intProgression) {
        Intrinsics.p(intProgression, "<this>");
        if (intProgression.isEmpty()) {
            return null;
        }
        return Integer.valueOf(intProgression.l());
    }

    @l
    public static final IntRange T1(byte b10, int i10) {
        if (i10 > Integer.MIN_VALUE) {
            return new IntRange(b10, i10 - 1, 1);
        }
        IntRange.f108440e.getClass();
        return IntRange.f108441f;
    }

    @InlineOnly
    private static final boolean U(IntRange intRange, short s10) {
        Intrinsics.p(intRange, "<this>");
        return L0(intRange, s10);
    }

    @m
    @SinceKotlin(version = "1.7")
    public static final Long U0(@l LongProgression longProgression) {
        Intrinsics.p(longProgression, "<this>");
        if (longProgression.isEmpty()) {
            return null;
        }
        return Long.valueOf(longProgression.l());
    }

    @l
    public static final IntRange U1(byte b10, short s10) {
        return new IntRange(b10, s10 - 1, 1);
    }

    @InlineOnly
    private static final boolean V(LongRange longRange, byte b10) {
        Intrinsics.p(longRange, "<this>");
        return V0(longRange, b10);
    }

    @JvmName(name = "longRangeContains")
    public static final boolean V0(@l ClosedRange<Long> closedRange, byte b10) {
        Intrinsics.p(closedRange, "<this>");
        return closedRange.b(Long.valueOf(b10));
    }

    @l
    public static final IntRange V1(int i10, byte b10) {
        return new IntRange(i10, b10 - 1, 1);
    }

    @InlineOnly
    private static final boolean W(LongRange longRange, int i10) {
        Intrinsics.p(longRange, "<this>");
        return Y0(longRange, i10);
    }

    @Deprecated(message = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    @DeprecatedSinceKotlin(errorSince = "1.4", hiddenSince = "1.5", warningSince = "1.3")
    @JvmName(name = "longRangeContains")
    public static final /* synthetic */ boolean W0(ClosedRange closedRange, double d10) {
        Intrinsics.p(closedRange, "<this>");
        Long lL1 = L1(d10);
        if (lL1 != null) {
            return closedRange.b(lL1);
        }
        return false;
    }

    @l
    public static IntRange W1(int i10, int i11) {
        if (i11 > Integer.MIN_VALUE) {
            return new IntRange(i10, i11 - 1, 1);
        }
        IntRange.f108440e.getClass();
        return IntRange.f108441f;
    }

    @SinceKotlin(version = "1.3")
    @InlineOnly
    private static final boolean X(LongRange longRange, Long l10) {
        Intrinsics.p(longRange, "<this>");
        return l10 != null && longRange.q(l10.longValue());
    }

    @Deprecated(message = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    @DeprecatedSinceKotlin(errorSince = "1.4", hiddenSince = "1.5", warningSince = "1.3")
    @JvmName(name = "longRangeContains")
    public static final /* synthetic */ boolean X0(ClosedRange closedRange, float f10) {
        Intrinsics.p(closedRange, "<this>");
        Long lM1 = M1(f10);
        if (lM1 != null) {
            return closedRange.b(lM1);
        }
        return false;
    }

    @l
    public static final IntRange X1(int i10, short s10) {
        return new IntRange(i10, s10 - 1, 1);
    }

    @InlineOnly
    private static final boolean Y(LongRange longRange, short s10) {
        Intrinsics.p(longRange, "<this>");
        return Z0(longRange, s10);
    }

    @JvmName(name = "longRangeContains")
    public static final boolean Y0(@l ClosedRange<Long> closedRange, int i10) {
        Intrinsics.p(closedRange, "<this>");
        return closedRange.b(Long.valueOf(i10));
    }

    @l
    public static final IntRange Y1(short s10, byte b10) {
        return new IntRange(s10, b10 - 1, 1);
    }

    @Deprecated(message = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    @DeprecatedSinceKotlin(errorSince = "1.4", hiddenSince = "1.5", warningSince = "1.3")
    @JvmName(name = "doubleRangeContains")
    public static final /* synthetic */ boolean Z(ClosedRange closedRange, byte b10) {
        Intrinsics.p(closedRange, "<this>");
        return closedRange.b(Double.valueOf(b10));
    }

    @JvmName(name = "longRangeContains")
    public static final boolean Z0(@l ClosedRange<Long> closedRange, short s10) {
        Intrinsics.p(closedRange, "<this>");
        return closedRange.b(Long.valueOf(s10));
    }

    @l
    public static final IntRange Z1(short s10, int i10) {
        if (i10 > Integer.MIN_VALUE) {
            return new IntRange(s10, i10 - 1, 1);
        }
        IntRange.f108440e.getClass();
        return IntRange.f108441f;
    }

    @JvmName(name = "doubleRangeContains")
    public static final boolean a0(@l ClosedRange<Double> closedRange, float f10) {
        Intrinsics.p(closedRange, "<this>");
        return closedRange.b(Double.valueOf(f10));
    }

    @SinceKotlin(version = "1.9")
    @WasExperimental(markerClass = {ExperimentalStdlibApi.class})
    @JvmName(name = "longRangeContains")
    public static final boolean a1(@l OpenEndRange<Long> openEndRange, byte b10) {
        Intrinsics.p(openEndRange, "<this>");
        return openEndRange.b(Long.valueOf(b10));
    }

    @l
    public static final IntRange a2(short s10, short s11) {
        return new IntRange(s10, s11 - 1, 1);
    }

    @Deprecated(message = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    @DeprecatedSinceKotlin(errorSince = "1.4", hiddenSince = "1.5", warningSince = "1.3")
    @JvmName(name = "doubleRangeContains")
    public static final /* synthetic */ boolean b0(ClosedRange closedRange, int i10) {
        Intrinsics.p(closedRange, "<this>");
        return closedRange.b(Double.valueOf(i10));
    }

    @SinceKotlin(version = "1.9")
    @WasExperimental(markerClass = {ExperimentalStdlibApi.class})
    @JvmName(name = "longRangeContains")
    public static final boolean b1(@l OpenEndRange<Long> openEndRange, int i10) {
        Intrinsics.p(openEndRange, "<this>");
        return openEndRange.b(Long.valueOf(i10));
    }

    @l
    public static final LongRange b2(byte b10, long j10) {
        if (j10 > Long.MIN_VALUE) {
            return new LongRange(b10, j10 - 1);
        }
        LongRange.f108450e.getClass();
        return LongRange.f108451f;
    }

    @Deprecated(message = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    @DeprecatedSinceKotlin(errorSince = "1.4", hiddenSince = "1.5", warningSince = "1.3")
    @JvmName(name = "doubleRangeContains")
    public static final /* synthetic */ boolean c0(ClosedRange closedRange, long j10) {
        Intrinsics.p(closedRange, "<this>");
        return closedRange.b(Double.valueOf(j10));
    }

    @SinceKotlin(version = "1.9")
    @WasExperimental(markerClass = {ExperimentalStdlibApi.class})
    @JvmName(name = "longRangeContains")
    public static final boolean c1(@l OpenEndRange<Long> openEndRange, short s10) {
        Intrinsics.p(openEndRange, "<this>");
        return openEndRange.b(Long.valueOf(s10));
    }

    @l
    public static final LongRange c2(int i10, long j10) {
        if (j10 > Long.MIN_VALUE) {
            return new LongRange(i10, j10 - 1);
        }
        LongRange.f108450e.getClass();
        return LongRange.f108451f;
    }

    @Deprecated(message = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    @DeprecatedSinceKotlin(errorSince = "1.4", hiddenSince = "1.5", warningSince = "1.3")
    @JvmName(name = "doubleRangeContains")
    public static final /* synthetic */ boolean d0(ClosedRange closedRange, short s10) {
        Intrinsics.p(closedRange, "<this>");
        return closedRange.b(Double.valueOf(s10));
    }

    @SinceKotlin(version = "1.3")
    @InlineOnly
    private static final char d1(CharRange charRange) {
        Intrinsics.p(charRange, "<this>");
        return e1(charRange, Random.f108403a);
    }

    @l
    public static final LongRange d2(long j10, byte b10) {
        return new LongRange(j10, ((long) b10) - 1);
    }

    @SinceKotlin(version = "1.9")
    @WasExperimental(markerClass = {ExperimentalStdlibApi.class})
    @JvmName(name = "doubleRangeContains")
    public static final boolean e0(@l OpenEndRange<Double> openEndRange, float f10) {
        Intrinsics.p(openEndRange, "<this>");
        return openEndRange.b(Double.valueOf(f10));
    }

    @SinceKotlin(version = "1.3")
    public static final char e1(@l CharRange charRange, @l Random random) {
        Intrinsics.p(charRange, "<this>");
        Intrinsics.p(random, "random");
        try {
            return (char) random.n(charRange.j(), charRange.l() + 1);
        } catch (IllegalArgumentException e10) {
            throw new NoSuchElementException(e10.getMessage());
        }
    }

    @l
    public static final LongRange e2(long j10, int i10) {
        return new LongRange(j10, ((long) i10) - 1);
    }

    @l
    public static final CharProgression f0(char c10, char c11) {
        CharProgression.f108422d.getClass();
        return new CharProgression(c10, c11, -1);
    }

    @SinceKotlin(version = "1.3")
    @InlineOnly
    private static final int f1(IntRange intRange) {
        Intrinsics.p(intRange, "<this>");
        return g1(intRange, Random.f108403a);
    }

    @l
    public static LongRange f2(long j10, long j11) {
        if (j11 > Long.MIN_VALUE) {
            return new LongRange(j10, j11 - 1);
        }
        LongRange.f108450e.getClass();
        return LongRange.f108451f;
    }

    @l
    public static final IntProgression g0(byte b10, byte b11) {
        IntProgression.f108432d.getClass();
        return new IntProgression(b10, b11, -1);
    }

    @SinceKotlin(version = "1.3")
    public static int g1(@l IntRange intRange, @l Random random) {
        Intrinsics.p(intRange, "<this>");
        Intrinsics.p(random, "random");
        try {
            return RandomKt.h(random, intRange);
        } catch (IllegalArgumentException e10) {
            throw new NoSuchElementException(e10.getMessage());
        }
    }

    @l
    public static final LongRange g2(long j10, short s10) {
        return new LongRange(j10, ((long) s10) - 1);
    }

    @l
    public static final IntProgression h0(byte b10, int i10) {
        IntProgression.f108432d.getClass();
        return new IntProgression(b10, i10, -1);
    }

    @SinceKotlin(version = "1.3")
    @InlineOnly
    private static final long h1(LongRange longRange) {
        Intrinsics.p(longRange, "<this>");
        return i1(longRange, Random.f108403a);
    }

    @l
    public static final LongRange h2(short s10, long j10) {
        if (j10 > Long.MIN_VALUE) {
            return new LongRange(s10, j10 - 1);
        }
        LongRange.f108450e.getClass();
        return LongRange.f108451f;
    }

    @l
    public static final IntProgression i0(byte b10, short s10) {
        IntProgression.f108432d.getClass();
        return new IntProgression(b10, s10, -1);
    }

    @SinceKotlin(version = "1.3")
    public static final long i1(@l LongRange longRange, @l Random random) {
        Intrinsics.p(longRange, "<this>");
        Intrinsics.p(random, "random");
        try {
            return RandomKt.i(random, longRange);
        } catch (IllegalArgumentException e10) {
            throw new NoSuchElementException(e10.getMessage());
        }
    }

    @Deprecated(message = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    @DeprecatedSinceKotlin(errorSince = "1.4", hiddenSince = "1.5", warningSince = "1.3")
    @JvmName(name = "byteRangeContains")
    public static final /* synthetic */ boolean j(ClosedRange closedRange, double d10) {
        Intrinsics.p(closedRange, "<this>");
        Byte bD1 = D1(d10);
        if (bD1 != null) {
            return closedRange.b(bD1);
        }
        return false;
    }

    @l
    public static final IntProgression j0(int i10, byte b10) {
        IntProgression.f108432d.getClass();
        return new IntProgression(i10, b10, -1);
    }

    @SinceKotlin(version = "1.4")
    @InlineOnly
    private static final Character j1(CharRange charRange) {
        Intrinsics.p(charRange, "<this>");
        return k1(charRange, Random.f108403a);
    }

    @Deprecated(message = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    @DeprecatedSinceKotlin(errorSince = "1.4", hiddenSince = "1.5", warningSince = "1.3")
    @JvmName(name = "byteRangeContains")
    public static final /* synthetic */ boolean k(ClosedRange closedRange, float f10) {
        Intrinsics.p(closedRange, "<this>");
        Byte bE1 = E1(f10);
        if (bE1 != null) {
            return closedRange.b(bE1);
        }
        return false;
    }

    @l
    public static IntProgression k0(int i10, int i11) {
        IntProgression.f108432d.getClass();
        return new IntProgression(i10, i11, -1);
    }

    @m
    @SinceKotlin(version = "1.4")
    public static final Character k1(@l CharRange charRange, @l Random random) {
        Intrinsics.p(charRange, "<this>");
        Intrinsics.p(random, "random");
        if (charRange.isEmpty()) {
            return null;
        }
        return Character.valueOf((char) random.n(charRange.j(), charRange.l() + 1));
    }

    @JvmName(name = "byteRangeContains")
    public static final boolean l(@l ClosedRange<Byte> closedRange, int i10) {
        Intrinsics.p(closedRange, "<this>");
        Byte bF1 = F1(i10);
        if (bF1 != null) {
            return closedRange.b(bF1);
        }
        return false;
    }

    @l
    public static final IntProgression l0(int i10, short s10) {
        IntProgression.f108432d.getClass();
        return new IntProgression(i10, s10, -1);
    }

    @SinceKotlin(version = "1.4")
    @InlineOnly
    private static final Integer l1(IntRange intRange) {
        Intrinsics.p(intRange, "<this>");
        return m1(intRange, Random.f108403a);
    }

    @JvmName(name = "byteRangeContains")
    public static final boolean m(@l ClosedRange<Byte> closedRange, long j10) {
        Intrinsics.p(closedRange, "<this>");
        Byte bG1 = G1(j10);
        if (bG1 != null) {
            return closedRange.b(bG1);
        }
        return false;
    }

    @l
    public static final IntProgression m0(short s10, byte b10) {
        IntProgression.f108432d.getClass();
        return new IntProgression(s10, b10, -1);
    }

    @m
    @SinceKotlin(version = "1.4")
    public static final Integer m1(@l IntRange intRange, @l Random random) {
        Intrinsics.p(intRange, "<this>");
        Intrinsics.p(random, "random");
        if (intRange.isEmpty()) {
            return null;
        }
        return Integer.valueOf(RandomKt.h(random, intRange));
    }

    @JvmName(name = "byteRangeContains")
    public static final boolean n(@l ClosedRange<Byte> closedRange, short s10) {
        Intrinsics.p(closedRange, "<this>");
        Byte bH1 = H1(s10);
        if (bH1 != null) {
            return closedRange.b(bH1);
        }
        return false;
    }

    @l
    public static final IntProgression n0(short s10, int i10) {
        IntProgression.f108432d.getClass();
        return new IntProgression(s10, i10, -1);
    }

    @SinceKotlin(version = "1.4")
    @InlineOnly
    private static final Long n1(LongRange longRange) {
        Intrinsics.p(longRange, "<this>");
        return o1(longRange, Random.f108403a);
    }

    @SinceKotlin(version = "1.9")
    @WasExperimental(markerClass = {ExperimentalStdlibApi.class})
    @JvmName(name = "byteRangeContains")
    public static final boolean o(@l OpenEndRange<Byte> openEndRange, int i10) {
        Intrinsics.p(openEndRange, "<this>");
        Byte bF1 = F1(i10);
        if (bF1 != null) {
            return openEndRange.b(bF1);
        }
        return false;
    }

    @l
    public static final IntProgression o0(short s10, short s11) {
        IntProgression.f108432d.getClass();
        return new IntProgression(s10, s11, -1);
    }

    @m
    @SinceKotlin(version = "1.4")
    public static final Long o1(@l LongRange longRange, @l Random random) {
        Intrinsics.p(longRange, "<this>");
        Intrinsics.p(random, "random");
        if (longRange.isEmpty()) {
            return null;
        }
        return Long.valueOf(RandomKt.i(random, longRange));
    }

    @SinceKotlin(version = "1.9")
    @WasExperimental(markerClass = {ExperimentalStdlibApi.class})
    @JvmName(name = "byteRangeContains")
    public static final boolean p(@l OpenEndRange<Byte> openEndRange, long j10) {
        Intrinsics.p(openEndRange, "<this>");
        Byte bG1 = G1(j10);
        if (bG1 != null) {
            return openEndRange.b(bG1);
        }
        return false;
    }

    @l
    public static final LongProgression p0(byte b10, long j10) {
        LongProgression.f108442d.getClass();
        return new LongProgression(b10, j10, -1L);
    }

    @l
    public static final CharProgression p1(@l CharProgression charProgression) {
        Intrinsics.p(charProgression, "<this>");
        CharProgression.Companion companion = CharProgression.f108422d;
        char cL = charProgression.l();
        char cJ = charProgression.j();
        int i10 = -charProgression.m();
        companion.getClass();
        return new CharProgression(cL, cJ, i10);
    }

    @SinceKotlin(version = "1.9")
    @WasExperimental(markerClass = {ExperimentalStdlibApi.class})
    @JvmName(name = "byteRangeContains")
    public static final boolean q(@l OpenEndRange<Byte> openEndRange, short s10) {
        Intrinsics.p(openEndRange, "<this>");
        Byte bH1 = H1(s10);
        if (bH1 != null) {
            return openEndRange.b(bH1);
        }
        return false;
    }

    @l
    public static final LongProgression q0(int i10, long j10) {
        LongProgression.f108442d.getClass();
        return new LongProgression(i10, j10, -1L);
    }

    @l
    public static IntProgression q1(@l IntProgression intProgression) {
        Intrinsics.p(intProgression, "<this>");
        IntProgression.Companion companion = IntProgression.f108432d;
        int iL = intProgression.l();
        int iJ = intProgression.j();
        int i10 = -intProgression.m();
        companion.getClass();
        return new IntProgression(iL, iJ, i10);
    }

    public static final byte r(byte b10, byte b11) {
        return b10 < b11 ? b11 : b10;
    }

    @l
    public static final LongProgression r0(long j10, byte b10) {
        LongProgression.f108442d.getClass();
        return new LongProgression(j10, b10, -1L);
    }

    @l
    public static final LongProgression r1(@l LongProgression longProgression) {
        Intrinsics.p(longProgression, "<this>");
        LongProgression.Companion companion = LongProgression.f108442d;
        long jL = longProgression.l();
        long j10 = longProgression.j();
        long j11 = -longProgression.m();
        companion.getClass();
        return new LongProgression(jL, j10, j11);
    }

    public static double s(double d10, double d11) {
        return d10 < d11 ? d11 : d10;
    }

    @l
    public static final LongProgression s0(long j10, int i10) {
        LongProgression.f108442d.getClass();
        return new LongProgression(j10, i10, -1L);
    }

    @JvmName(name = "shortRangeContains")
    public static final boolean s1(@l ClosedRange<Short> closedRange, byte b10) {
        Intrinsics.p(closedRange, "<this>");
        return closedRange.b(Short.valueOf(b10));
    }

    public static float t(float f10, float f11) {
        return f10 < f11 ? f11 : f10;
    }

    @l
    public static final LongProgression t0(long j10, long j11) {
        LongProgression.f108442d.getClass();
        return new LongProgression(j10, j11, -1L);
    }

    @Deprecated(message = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    @DeprecatedSinceKotlin(errorSince = "1.4", hiddenSince = "1.5", warningSince = "1.3")
    @JvmName(name = "shortRangeContains")
    public static final /* synthetic */ boolean t1(ClosedRange closedRange, double d10) {
        Intrinsics.p(closedRange, "<this>");
        Short shN1 = N1(d10);
        if (shN1 != null) {
            return closedRange.b(shN1);
        }
        return false;
    }

    public static int u(int i10, int i11) {
        return i10 < i11 ? i11 : i10;
    }

    @l
    public static final LongProgression u0(long j10, short s10) {
        LongProgression.f108442d.getClass();
        return new LongProgression(j10, s10, -1L);
    }

    @Deprecated(message = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    @DeprecatedSinceKotlin(errorSince = "1.4", hiddenSince = "1.5", warningSince = "1.3")
    @JvmName(name = "shortRangeContains")
    public static final /* synthetic */ boolean u1(ClosedRange closedRange, float f10) {
        Intrinsics.p(closedRange, "<this>");
        Short shO1 = O1(f10);
        if (shO1 != null) {
            return closedRange.b(shO1);
        }
        return false;
    }

    public static long v(long j10, long j11) {
        return j10 < j11 ? j11 : j10;
    }

    @l
    public static final LongProgression v0(short s10, long j10) {
        LongProgression.f108442d.getClass();
        return new LongProgression(s10, j10, -1L);
    }

    @JvmName(name = "shortRangeContains")
    public static final boolean v1(@l ClosedRange<Short> closedRange, int i10) {
        Intrinsics.p(closedRange, "<this>");
        Short shP1 = P1(i10);
        if (shP1 != null) {
            return closedRange.b(shP1);
        }
        return false;
    }

    @l
    public static <T extends Comparable<? super T>> T w(@l T t10, @l T minimumValue) {
        Intrinsics.p(t10, "<this>");
        Intrinsics.p(minimumValue, "minimumValue");
        return t10.compareTo(minimumValue) < 0 ? minimumValue : t10;
    }

    @SinceKotlin(version = "1.7")
    public static final char w0(@l CharProgression charProgression) {
        Intrinsics.p(charProgression, "<this>");
        if (!charProgression.isEmpty()) {
            return charProgression.j();
        }
        throw new NoSuchElementException("Progression " + charProgression + " is empty.");
    }

    @JvmName(name = "shortRangeContains")
    public static final boolean w1(@l ClosedRange<Short> closedRange, long j10) {
        Intrinsics.p(closedRange, "<this>");
        Short shQ1 = Q1(j10);
        if (shQ1 != null) {
            return closedRange.b(shQ1);
        }
        return false;
    }

    public static final short x(short s10, short s11) {
        return s10 < s11 ? s11 : s10;
    }

    @SinceKotlin(version = "1.7")
    public static final int x0(@l IntProgression intProgression) {
        Intrinsics.p(intProgression, "<this>");
        if (!intProgression.isEmpty()) {
            return intProgression.j();
        }
        throw new NoSuchElementException("Progression " + intProgression + " is empty.");
    }

    @SinceKotlin(version = "1.9")
    @WasExperimental(markerClass = {ExperimentalStdlibApi.class})
    @JvmName(name = "shortRangeContains")
    public static final boolean x1(@l OpenEndRange<Short> openEndRange, byte b10) {
        Intrinsics.p(openEndRange, "<this>");
        return openEndRange.b(Short.valueOf(b10));
    }

    public static final byte y(byte b10, byte b11) {
        return b10 > b11 ? b11 : b10;
    }

    @SinceKotlin(version = "1.7")
    public static final long y0(@l LongProgression longProgression) {
        Intrinsics.p(longProgression, "<this>");
        if (!longProgression.isEmpty()) {
            return longProgression.j();
        }
        throw new NoSuchElementException("Progression " + longProgression + " is empty.");
    }

    @SinceKotlin(version = "1.9")
    @WasExperimental(markerClass = {ExperimentalStdlibApi.class})
    @JvmName(name = "shortRangeContains")
    public static final boolean y1(@l OpenEndRange<Short> openEndRange, int i10) {
        Intrinsics.p(openEndRange, "<this>");
        Short shP1 = P1(i10);
        if (shP1 != null) {
            return openEndRange.b(shP1);
        }
        return false;
    }

    public static double z(double d10, double d11) {
        return d10 > d11 ? d11 : d10;
    }

    @m
    @SinceKotlin(version = "1.7")
    public static final Character z0(@l CharProgression charProgression) {
        Intrinsics.p(charProgression, "<this>");
        if (charProgression.isEmpty()) {
            return null;
        }
        return Character.valueOf(charProgression.j());
    }

    @SinceKotlin(version = "1.9")
    @WasExperimental(markerClass = {ExperimentalStdlibApi.class})
    @JvmName(name = "shortRangeContains")
    public static final boolean z1(@l OpenEndRange<Short> openEndRange, long j10) {
        Intrinsics.p(openEndRange, "<this>");
        Short shQ1 = Q1(j10);
        if (shQ1 != null) {
            return openEndRange.b(shQ1);
        }
        return false;
    }
}