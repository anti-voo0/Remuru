package okio;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.camera.camera2.internal.o3;
import androidx.collection.n3;
import androidx.media3.exoplayer.audio.z1;
import androidx.media3.exoplayer.g4;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.Typography;

/* JADX INFO: compiled from: Buffer.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001a\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\u0005\n\u0002\b\u0005\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0012\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0002Þ\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0000H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0000H\u0016¢\u0006\u0004\b\u001d\u0010\u0019J\u000f\u0010\u001e\u001a\u00020\u0000H\u0016¢\u0006\u0004\b\u001e\u0010\u0019J\u000f\u0010\u001f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0001H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0007H\u0016¢\u0006\u0004\b'\u0010(J+\u0010+\u001a\u00020\u00002\u0006\u0010)\u001a\u00020\u001a2\b\b\u0002\u0010*\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b+\u0010,J'\u0010-\u001a\u00020\u00002\u0006\u0010)\u001a\u00020\u00002\b\b\u0002\u0010*\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b-\u0010.J\u001f\u0010/\u001a\u00020\u00002\u0006\u0010)\u001a\u00020\u00002\b\b\u0002\u0010*\u001a\u00020\t¢\u0006\u0004\b/\u00100J!\u00101\u001a\u00020\u00002\u0006\u0010)\u001a\u00020\u001a2\b\b\u0002\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b1\u00102J\u0015\u00103\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b3\u00104J\u001d\u00105\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b5\u00106J\r\u00107\u001a\u00020\t¢\u0006\u0004\b7\u00108J\u000f\u0010:\u001a\u000209H\u0016¢\u0006\u0004\b:\u0010;J\u0018\u0010=\u001a\u0002092\u0006\u0010<\u001a\u00020\tH\u0087\u0002¢\u0006\u0004\b=\u0010>J\u000f\u0010@\u001a\u00020?H\u0016¢\u0006\u0004\b@\u0010AJ\u000f\u0010C\u001a\u00020BH\u0016¢\u0006\u0004\bC\u0010DJ\u000f\u0010E\u001a\u00020\tH\u0016¢\u0006\u0004\bE\u00108J\u000f\u0010F\u001a\u00020?H\u0016¢\u0006\u0004\bF\u0010AJ\u000f\u0010G\u001a\u00020BH\u0016¢\u0006\u0004\bG\u0010DJ\u000f\u0010H\u001a\u00020\tH\u0016¢\u0006\u0004\bH\u00108J\u000f\u0010I\u001a\u00020\tH\u0016¢\u0006\u0004\bI\u00108J\u000f\u0010J\u001a\u00020\tH\u0016¢\u0006\u0004\bJ\u00108J\u000f\u0010K\u001a\u00020\u0012H\u0016¢\u0006\u0004\bK\u0010LJ\u0017\u0010M\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\bM\u0010NJ\u0017\u0010Q\u001a\u00020B2\u0006\u0010P\u001a\u00020OH\u0016¢\u0006\u0004\bQ\u0010RJ)\u0010U\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u000e*\u00020S2\f\u0010P\u001a\b\u0012\u0004\u0012\u00028\u00000TH\u0016¢\u0006\u0004\bU\u0010VJ\u001f\u0010X\u001a\u00020\r2\u0006\u0010W\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\bX\u0010YJ\u0017\u0010[\u001a\u00020\t2\u0006\u0010W\u001a\u00020ZH\u0016¢\u0006\u0004\b[\u0010\\J\u000f\u0010]\u001a\u00020\u0010H\u0016¢\u0006\u0004\b]\u0010^J\u0017\u0010_\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b_\u0010`J\u0017\u0010c\u001a\u00020\u00102\u0006\u0010b\u001a\u00020aH\u0016¢\u0006\u0004\bc\u0010dJ\u001f\u0010e\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\t2\u0006\u0010b\u001a\u00020aH\u0016¢\u0006\u0004\be\u0010fJ\u0011\u0010g\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\bg\u0010^J\u000f\u0010h\u001a\u00020\u0010H\u0016¢\u0006\u0004\bh\u0010^J\u0017\u0010j\u001a\u00020\u00102\u0006\u0010i\u001a\u00020\tH\u0016¢\u0006\u0004\bj\u0010`J\u000f\u0010k\u001a\u00020BH\u0016¢\u0006\u0004\bk\u0010DJ\u000f\u0010m\u001a\u00020lH\u0016¢\u0006\u0004\bm\u0010nJ\u0017\u0010o\u001a\u00020l2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\bo\u0010pJ\u0017\u0010q\u001a\u00020B2\u0006\u0010W\u001a\u00020lH\u0016¢\u0006\u0004\bq\u0010rJ\u0017\u0010s\u001a\u00020\r2\u0006\u0010W\u001a\u00020lH\u0016¢\u0006\u0004\bs\u0010tJ'\u0010q\u001a\u00020B2\u0006\u0010W\u001a\u00020l2\u0006\u0010*\u001a\u00020B2\u0006\u0010\n\u001a\u00020BH\u0016¢\u0006\u0004\bq\u0010uJ\u0017\u0010q\u001a\u00020B2\u0006\u0010W\u001a\u00020vH\u0016¢\u0006\u0004\bq\u0010wJ\r\u0010x\u001a\u00020\r¢\u0006\u0004\bx\u0010\u0006J\u0017\u0010y\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\by\u0010\"J\u0017\u0010{\u001a\u00020\u00002\u0006\u0010z\u001a\u00020\u0012H\u0016¢\u0006\u0004\b{\u0010|J'\u0010}\u001a\u00020\u00002\u0006\u0010z\u001a\u00020\u00122\u0006\u0010*\u001a\u00020B2\u0006\u0010\n\u001a\u00020BH\u0016¢\u0006\u0004\b}\u0010~J\u001a\u0010\u0080\u0001\u001a\u00020\u00002\u0006\u0010\u007f\u001a\u00020\u0010H\u0016¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J,\u0010\u0084\u0001\u001a\u00020\u00002\u0006\u0010\u007f\u001a\u00020\u00102\u0007\u0010\u0082\u0001\u001a\u00020B2\u0007\u0010\u0083\u0001\u001a\u00020BH\u0016¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J\u001b\u0010\u0087\u0001\u001a\u00020\u00002\u0007\u0010\u0086\u0001\u001a\u00020BH\u0016¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J\"\u0010\u0089\u0001\u001a\u00020\u00002\u0006\u0010\u007f\u001a\u00020\u00102\u0006\u0010b\u001a\u00020aH\u0016¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J4\u0010\u008b\u0001\u001a\u00020\u00002\u0006\u0010\u007f\u001a\u00020\u00102\u0007\u0010\u0082\u0001\u001a\u00020B2\u0007\u0010\u0083\u0001\u001a\u00020B2\u0006\u0010b\u001a\u00020aH\u0016¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001J\u001b\u0010\u008e\u0001\u001a\u00020\u00002\u0007\u0010\u008d\u0001\u001a\u00020lH\u0016¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001J+\u0010\u0090\u0001\u001a\u00020\u00002\u0007\u0010\u008d\u0001\u001a\u00020l2\u0006\u0010*\u001a\u00020B2\u0006\u0010\n\u001a\u00020BH\u0016¢\u0006\u0006\b\u0090\u0001\u0010\u0091\u0001J\u001a\u0010\u0092\u0001\u001a\u00020B2\u0007\u0010\u008d\u0001\u001a\u00020vH\u0016¢\u0006\u0005\b\u0092\u0001\u0010wJ\u001c\u0010\u0094\u0001\u001a\u00020\t2\b\u0010\u008d\u0001\u001a\u00030\u0093\u0001H\u0016¢\u0006\u0006\b\u0094\u0001\u0010\u0095\u0001J$\u0010\u0096\u0001\u001a\u00020\u00002\b\u0010\u008d\u0001\u001a\u00030\u0093\u00012\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0006\b\u0096\u0001\u0010\u0097\u0001J\u001b\u0010\u0099\u0001\u001a\u00020\u00002\u0007\u0010\u0098\u0001\u001a\u00020BH\u0016¢\u0006\u0006\b\u0099\u0001\u0010\u0088\u0001J\u001b\u0010\u009b\u0001\u001a\u00020\u00002\u0007\u0010\u009a\u0001\u001a\u00020BH\u0016¢\u0006\u0006\b\u009b\u0001\u0010\u0088\u0001J\u001b\u0010\u009c\u0001\u001a\u00020\u00002\u0007\u0010\u009a\u0001\u001a\u00020BH\u0016¢\u0006\u0006\b\u009c\u0001\u0010\u0088\u0001J\u001a\u0010\u009d\u0001\u001a\u00020\u00002\u0006\u0010+\u001a\u00020BH\u0016¢\u0006\u0006\b\u009d\u0001\u0010\u0088\u0001J\u001a\u0010\u009e\u0001\u001a\u00020\u00002\u0006\u0010+\u001a\u00020BH\u0016¢\u0006\u0006\b\u009e\u0001\u0010\u0088\u0001J\u001a\u0010\u009f\u0001\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\tH\u0016¢\u0006\u0006\b\u009f\u0001\u0010 \u0001J\u001a\u0010¡\u0001\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\tH\u0016¢\u0006\u0006\b¡\u0001\u0010 \u0001J\u001a\u0010¢\u0001\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\tH\u0016¢\u0006\u0006\b¢\u0001\u0010 \u0001J\u001a\u0010£\u0001\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\tH\u0016¢\u0006\u0006\b£\u0001\u0010 \u0001J\u001c\u0010¦\u0001\u001a\u00030¥\u00012\u0007\u0010¤\u0001\u001a\u00020BH\u0000¢\u0006\u0006\b¦\u0001\u0010§\u0001J\"\u0010¨\u0001\u001a\u00020\r2\u0007\u0010\u008d\u0001\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0005\b¨\u0001\u0010YJ\"\u0010©\u0001\u001a\u00020\t2\u0006\u0010W\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0006\b©\u0001\u0010ª\u0001J\u001b\u0010«\u0001\u001a\u00020\t2\u0007\u0010\u0098\u0001\u001a\u000209H\u0016¢\u0006\u0006\b«\u0001\u0010¬\u0001J$\u0010®\u0001\u001a\u00020\t2\u0007\u0010\u0098\u0001\u001a\u0002092\u0007\u0010\u00ad\u0001\u001a\u00020\tH\u0016¢\u0006\u0006\b®\u0001\u0010¯\u0001J-\u0010±\u0001\u001a\u00020\t2\u0007\u0010\u0098\u0001\u001a\u0002092\u0007\u0010\u00ad\u0001\u001a\u00020\t2\u0007\u0010°\u0001\u001a\u00020\tH\u0016¢\u0006\u0006\b±\u0001\u0010²\u0001J\u001b\u0010´\u0001\u001a\u00020\t2\u0007\u0010³\u0001\u001a\u00020\u0012H\u0016¢\u0006\u0006\b´\u0001\u0010µ\u0001J$\u0010¶\u0001\u001a\u00020\t2\u0007\u0010³\u0001\u001a\u00020\u00122\u0007\u0010\u00ad\u0001\u001a\u00020\tH\u0016¢\u0006\u0006\b¶\u0001\u0010·\u0001J\u001b\u0010¹\u0001\u001a\u00020\t2\u0007\u0010¸\u0001\u001a\u00020\u0012H\u0016¢\u0006\u0006\b¹\u0001\u0010µ\u0001J$\u0010º\u0001\u001a\u00020\t2\u0007\u0010¸\u0001\u001a\u00020\u00122\u0007\u0010\u00ad\u0001\u001a\u00020\tH\u0016¢\u0006\u0006\bº\u0001\u0010·\u0001J#\u0010»\u0001\u001a\u00020\u000b2\u0006\u0010*\u001a\u00020\t2\u0007\u0010³\u0001\u001a\u00020\u0012H\u0016¢\u0006\u0006\b»\u0001\u0010¼\u0001J4\u0010¾\u0001\u001a\u00020\u000b2\u0006\u0010*\u001a\u00020\t2\u0007\u0010³\u0001\u001a\u00020\u00122\u0007\u0010½\u0001\u001a\u00020B2\u0006\u0010\n\u001a\u00020BH\u0016¢\u0006\u0006\b¾\u0001\u0010¿\u0001J\u0011\u0010À\u0001\u001a\u00020\rH\u0016¢\u0006\u0005\bÀ\u0001\u0010\u0006J\u0011\u0010Á\u0001\u001a\u00020\u000bH\u0016¢\u0006\u0005\bÁ\u0001\u0010 J\u0011\u0010Â\u0001\u001a\u00020\rH\u0016¢\u0006\u0005\bÂ\u0001\u0010\u0006J\u0013\u0010Ä\u0001\u001a\u00030Ã\u0001H\u0016¢\u0006\u0006\bÄ\u0001\u0010Å\u0001J\u000f\u0010Æ\u0001\u001a\u00020\u0012¢\u0006\u0005\bÆ\u0001\u0010LJ\u000f\u0010Ç\u0001\u001a\u00020\u0012¢\u0006\u0005\bÇ\u0001\u0010LJ\u000f\u0010È\u0001\u001a\u00020\u0012¢\u0006\u0005\bÈ\u0001\u0010LJ\u000f\u0010É\u0001\u001a\u00020\u0012¢\u0006\u0005\bÉ\u0001\u0010LJ\u0018\u0010Ê\u0001\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0012¢\u0006\u0006\bÊ\u0001\u0010Ë\u0001J\u0018\u0010Ì\u0001\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0012¢\u0006\u0006\bÌ\u0001\u0010Ë\u0001J\u0018\u0010Í\u0001\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0012¢\u0006\u0006\bÍ\u0001\u0010Ë\u0001J\u001e\u0010Ï\u0001\u001a\u00020\u000b2\t\u0010Î\u0001\u001a\u0004\u0018\u00010SH\u0096\u0002¢\u0006\u0006\bÏ\u0001\u0010Ð\u0001J\u0011\u0010Ñ\u0001\u001a\u00020BH\u0016¢\u0006\u0005\bÑ\u0001\u0010DJ\u0011\u0010Ò\u0001\u001a\u00020\u0010H\u0016¢\u0006\u0005\bÒ\u0001\u0010^J\u000f\u0010Ó\u0001\u001a\u00020\u0000¢\u0006\u0005\bÓ\u0001\u0010\u0019J\u0011\u0010Ô\u0001\u001a\u00020\u0000H\u0016¢\u0006\u0005\bÔ\u0001\u0010\u0019J\u000f\u0010Õ\u0001\u001a\u00020\u0012¢\u0006\u0005\bÕ\u0001\u0010LJ\u0018\u0010Ö\u0001\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020B¢\u0006\u0006\bÖ\u0001\u0010×\u0001J\u001f\u0010Ú\u0001\u001a\u00030Ø\u00012\n\b\u0002\u0010Ù\u0001\u001a\u00030Ø\u0001H\u0007¢\u0006\u0006\bÚ\u0001\u0010Û\u0001J\u001f\u0010Ü\u0001\u001a\u00030Ø\u00012\n\b\u0002\u0010Ù\u0001\u001a\u00030Ø\u0001H\u0007¢\u0006\u0006\bÜ\u0001\u0010Û\u0001J\u001a\u0010Þ\u0001\u001a\u0002092\u0007\u0010Ý\u0001\u001a\u00020\tH\u0007¢\u0006\u0005\bÞ\u0001\u0010>J\u0011\u0010\u0098\u0001\u001a\u00020\tH\u0007¢\u0006\u0005\b\u0098\u0001\u00108R\u001c\u0010à\u0001\u001a\u0005\u0018\u00010¥\u00018\u0000@\u0000X\u0081\u000e¢\u0006\b\n\u0006\bÞ\u0001\u0010ß\u0001R0\u0010ã\u0001\u001a\u00020\t2\u0007\u0010á\u0001\u001a\u00020\t8G@@X\u0086\u000e¢\u0006\u0016\n\u0006\b\u0098\u0001\u0010â\u0001\u001a\u0005\bã\u0001\u00108\"\u0005\bä\u0001\u0010\"R\u0015\u0010\u0018\u001a\u00020\u00008VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bå\u0001\u0010\u0019¨\u0006æ\u0001"}, d2 = {"Lokio/l;", "Lokio/n;", "Lokio/m;", "", "Ljava/nio/channels/ByteChannel;", "<init>", "()V", "Ljava/io/InputStream;", "input", "", "byteCount", "", "forever", "", "T", "(Ljava/io/InputStream;JZ)V", "", "algorithm", "Lokio/o;", "u", "(Ljava/lang/String;)Lokio/o;", "key", "A", "(Ljava/lang/String;Lokio/o;)Lokio/o;", "buffer", "()Lokio/l;", "Ljava/io/OutputStream;", "M4", "()Ljava/io/OutputStream;", "x", "v", "c4", "()Z", "M3", "(J)V", "request", "(J)Z", "peek", "()Lokio/n;", "r0", "()Ljava/io/InputStream;", "out", "offset", "i", "(Ljava/io/OutputStream;JJ)Lokio/l;", "o", "(Lokio/l;JJ)Lokio/l;", "k", "(Lokio/l;J)Lokio/l;", "V0", "(Ljava/io/OutputStream;J)Lokio/l;", "Q", "(Ljava/io/InputStream;)Lokio/l;", "R", "(Ljava/io/InputStream;J)Lokio/l;", "e", "()J", "", "readByte", "()B", "pos", "y", "(J)B", "", "readShort", "()S", "", "readInt", "()I", "readLong", "l1", "z4", "o1", "h4", "D2", "j2", "()Lokio/o;", "C1", "(J)Lokio/o;", "Lokio/q0;", "options", "N4", "(Lokio/q0;)I", "", "Lokio/g1;", "h3", "(Lokio/g1;)Ljava/lang/Object;", "sink", "T2", "(Lokio/l;J)V", "Lokio/a1;", "x2", "(Lokio/a1;)J", "r2", "()Ljava/lang/String;", "v1", "(J)Ljava/lang/String;", "Ljava/nio/charset/Charset;", "charset", "c2", "(Ljava/nio/charset/Charset;)Ljava/lang/String;", "t2", "(JLjava/nio/charset/Charset;)Ljava/lang/String;", "Q0", "v3", "limit", "a3", "f2", "", "L1", "()[B", "y3", "(J)[B", "read", "([B)I", "readFully", "([B)V", "([BII)I", "Ljava/nio/ByteBuffer;", "(Ljava/nio/ByteBuffer;)I", "c", "skip", "byteString", "k0", "(Lokio/o;)Lokio/l;", "l0", "(Lokio/o;II)Lokio/l;", "string", "h1", "(Ljava/lang/String;)Lokio/l;", "beginIndex", "endIndex", "m1", "(Ljava/lang/String;II)Lokio/l;", "codePoint", "r1", "(I)Lokio/l;", "S0", "(Ljava/lang/String;Ljava/nio/charset/Charset;)Lokio/l;", "R0", "(Ljava/lang/String;IILjava/nio/charset/Charset;)Lokio/l;", "source", "n0", "([B)Lokio/l;", "o0", "([BII)Lokio/l;", "write", "Lokio/c1;", "o3", "(Lokio/c1;)J", "m0", "(Lokio/c1;J)Lokio/l;", "b", "p0", "s", "M0", "N0", "v0", "w0", "H0", "(J)Lokio/l;", "K0", "q0", "t0", "minimumCapacity", "Lokio/x0;", "g0", "(I)Lokio/x0;", "m3", "D4", "(Lokio/l;J)J", "t1", "(B)J", "fromIndex", "O0", "(BJ)J", "toIndex", "U2", "(BJJ)J", "bytes", "J0", "(Lokio/o;)J", "y0", "(Lokio/o;J)J", "targetBytes", "P0", "q1", "Y0", "(JLokio/o;)Z", "bytesOffset", "w3", "(JLokio/o;II)Z", "flush", "isOpen", "close", "Lokio/f1;", "I", "()Lokio/f1;", "K", "b0", "c0", "d0", "C", "(Lokio/o;)Lokio/o;", "D", "H", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "f", "d", "e0", "f0", "(I)Lokio/o;", "Lokio/l$a;", "unsafeCursor", "W", "(Lokio/l$a;)Lokio/l$a;", "N", "index", "a", "Lokio/x0;", "head", "<set-?>", "J", "size", "a0", "getBuffer", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBuffer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Buffer.kt\nokio/Buffer\n+ 2 Util.kt\nokio/-SegmentedByteString\n+ 3 Buffer.kt\nokio/internal/-Buffer\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 BufferedSource.kt\nokio/internal/-BufferedSource\n*L\n1#1,643:1\n89#2:644\n86#2:677\n86#2:679\n74#2:739\n74#2:765\n83#2:804\n77#2:815\n89#2:1008\n74#2:1023\n86#2:1127\n89#2:1620\n244#3,32:645\n279#3,10:680\n292#3,18:690\n414#3,2:708\n112#3:710\n416#3:711\n114#3,18:712\n313#3,9:730\n322#3,15:740\n340#3,10:755\n350#3,3:766\n348#3,25:769\n376#3,10:794\n386#3:805\n384#3,9:806\n393#3,7:816\n391#3,20:823\n682#3,60:843\n745#3,56:903\n803#3:959\n806#3:960\n807#3,6:962\n817#3,7:968\n827#3,6:978\n835#3,5:984\n867#3,6:989\n877#3:995\n878#3,11:997\n889#3,5:1009\n898#3,9:1014\n908#3,61:1024\n633#3:1085\n636#3:1086\n637#3,5:1088\n644#3:1093\n647#3,7:1094\n656#3,20:1101\n420#3:1121\n423#3,5:1122\n428#3,10:1128\n439#3,7:1138\n444#3,2:1145\n973#3:1147\n974#3,87:1149\n1064#3,48:1236\n603#3:1284\n610#3,21:1285\n1115#3,7:1306\n1125#3,7:1313\n1135#3,4:1320\n1142#3,8:1324\n1153#3,10:1332\n1166#3,14:1342\n449#3,91:1356\n543#3,40:1447\n586#3:1487\n588#3,13:1489\n1183#3:1502\n1234#3:1503\n1235#3,39:1505\n1276#3,2:1544\n1278#3,4:1547\n1285#3,3:1551\n1289#3,4:1555\n112#3:1559\n1293#3,22:1560\n114#3,18:1582\n1319#3,2:1600\n1321#3,3:1603\n112#3:1606\n1324#3,13:1607\n1337#3,13:1621\n114#3,18:1634\n1354#3,2:1652\n1357#3:1655\n112#3:1656\n1358#3,50:1657\n114#3,18:1707\n1417#3,14:1725\n1434#3,32:1739\n1469#3,12:1771\n1484#3,18:1783\n1506#3:1801\n1507#3:1803\n1512#3,34:1804\n1#4:678\n1#4:961\n1#4:996\n1#4:1087\n1#4:1148\n1#4:1488\n1#4:1504\n1#4:1546\n1#4:1554\n1#4:1602\n1#4:1654\n1#4:1802\n26#5,3:975\n*S KotlinDebug\n*F\n+ 1 Buffer.kt\nokio/Buffer\n*L\n167#1:644\n197#1:677\n235#1:679\n261#1:739\n264#1:765\n267#1:804\n267#1:815\n337#1:1008\n340#1:1023\n376#1:1127\n485#1:1620\n181#1:645,32\n252#1:680,10\n255#1:690,18\n258#1:708,2\n258#1:710\n258#1:711\n258#1:712,18\n261#1:730,9\n261#1:740,15\n264#1:755,10\n264#1:766,3\n264#1:769,25\n267#1:794,10\n267#1:805\n267#1:806,9\n267#1:816,7\n267#1:823,20\n279#1:843,60\n282#1:903,56\n284#1:959\n287#1:960\n287#1:962,6\n289#1:968,7\n294#1:978,6\n297#1:984,5\n331#1:989,6\n337#1:995\n337#1:997,11\n337#1:1009,5\n340#1:1014,9\n340#1:1024,61\n342#1:1085\n345#1:1086\n345#1:1088,5\n347#1:1093\n350#1:1094,7\n353#1:1101,20\n373#1:1121\n376#1:1122,5\n376#1:1128,10\n378#1:1138,7\n381#1:1145,2\n386#1:1147\n386#1:1149,87\n389#1:1236,48\n412#1:1284\n418#1:1285,21\n439#1:1306,7\n443#1:1313,7\n445#1:1320,4\n447#1:1324,8\n451#1:1332,10\n455#1:1342,14\n459#1:1356,91\n462#1:1447,40\n465#1:1487\n465#1:1489,13\n467#1:1502\n467#1:1503\n467#1:1505,39\n469#1:1544,2\n469#1:1547,4\n479#1:1551,3\n479#1:1555,4\n479#1:1559\n479#1:1560,22\n479#1:1582,18\n485#1:1600,2\n485#1:1603,3\n485#1:1606\n485#1:1607,13\n485#1:1621,13\n485#1:1634,18\n490#1:1652,2\n490#1:1655\n490#1:1656\n490#1:1657,50\n490#1:1707,18\n500#1:1725,14\n570#1:1739,32\n572#1:1771,12\n580#1:1783,18\n588#1:1801\n588#1:1803\n590#1:1804,34\n287#1:961\n337#1:996\n345#1:1087\n386#1:1148\n465#1:1488\n467#1:1504\n469#1:1546\n479#1:1554\n485#1:1602\n490#1:1654\n588#1:1802\n291#1:975,3\n*E\n"})
public final class l implements n, m, Cloneable, ByteChannel, AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.m
    @JvmField
    public x0 f115892a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f115893b;

    /* JADX INFO: compiled from: Buffer.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0012\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0003R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0014R\u0016\u0010\u0019\u001a\u00020\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R$\u0010\u001f\u001a\u0004\u0018\u00010\u001a8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u0017\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u0016\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\f\u0010 R\u0018\u0010#\u001a\u0004\u0018\u00010!8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\t\u0010\"R\u0016\u0010%\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010$R\u0016\u0010'\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b&\u0010$¨\u0006("}, d2 = {"Lokio/l$a;", "Ljava/io/Closeable;", "<init>", "()V", "", "c", "()I", "", "offset", "e", "(J)I", "newSize", "d", "(J)J", "minByteCount", "a", "(I)J", "", "close", "Lokio/l;", "Lokio/l;", "buffer", "", "b", "Z", "readWrite", "Lokio/x0;", "Lokio/x0;", "()Lokio/x0;", "f", "(Lokio/x0;)V", "segment", "J", "", "[B", "data", "I", "start", "g", "end", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBuffer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Buffer.kt\nokio/Buffer$UnsafeCursor\n+ 2 Buffer.kt\nokio/internal/-Buffer\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Util.kt\nokio/-SegmentedByteString\n*L\n1#1,643:1\n1567#2:644\n1568#2:646\n1572#2:647\n1573#2,68:649\n1644#2:717\n1645#2,32:719\n1677#2,18:752\n1698#2:770\n1699#2,18:772\n1721#2:790\n1723#2,7:792\n1#3:645\n1#3:648\n1#3:718\n1#3:771\n1#3:791\n86#4:751\n*S KotlinDebug\n*F\n+ 1 Buffer.kt\nokio/Buffer$UnsafeCursor\n*L\n630#1:644\n630#1:646\n632#1:647\n632#1:649,68\n634#1:717\n634#1:719,32\n634#1:752,18\n636#1:770\n636#1:772,18\n639#1:790\n639#1:792,7\n630#1:645\n632#1:648\n634#1:718\n636#1:771\n639#1:791\n634#1:751\n*E\n"})
    public static final class a implements Closeable, AutoCloseable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.m
        @JvmField
        public l f115894a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @JvmField
        public boolean f115895b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.m
        private x0 f115896c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.m
        @JvmField
        public byte[] f115898e;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @JvmField
        public long f115897d = -1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @JvmField
        public int f115899f = -1;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @JvmField
        public int f115900g = -1;

        public final long a(int i10) {
            if (i10 <= 0) {
                throw new IllegalArgumentException(android.support.v4.media.a.a("minByteCount <= 0: ", i10).toString());
            }
            if (i10 > 8192) {
                throw new IllegalArgumentException(android.support.v4.media.a.a("minByteCount > Segment.SIZE: ", i10).toString());
            }
            l lVar = this.f115894a;
            if (lVar == null) {
                throw new IllegalStateException("not attached to a buffer");
            }
            if (!this.f115895b) {
                throw new IllegalStateException("expandBuffer() only permitted for read/write buffers");
            }
            long size = lVar.size();
            x0 x0VarG0 = lVar.g0(i10);
            int i11 = 8192 - x0VarG0.f115989c;
            x0VarG0.f115989c = 8192;
            long j10 = i11;
            lVar.a0(size + j10);
            this.f115896c = x0VarG0;
            this.f115897d = size;
            this.f115898e = x0VarG0.f115987a;
            this.f115899f = 8192 - i11;
            this.f115900g = 8192;
            return j10;
        }

        @qd.m
        public final x0 b() {
            return this.f115896c;
        }

        public final int c() {
            long j10 = this.f115897d;
            l lVar = this.f115894a;
            Intrinsics.m(lVar);
            if (j10 == lVar.size()) {
                throw new IllegalStateException("no more bytes");
            }
            long j11 = this.f115897d;
            return e(j11 == -1 ? 0L : j11 + ((long) (this.f115900g - this.f115899f)));
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.f115894a == null) {
                throw new IllegalStateException("not attached to a buffer");
            }
            this.f115894a = null;
            this.f115896c = null;
            this.f115897d = -1L;
            this.f115898e = null;
            this.f115899f = -1;
            this.f115900g = -1;
        }

        public final long d(long j10) {
            l lVar = this.f115894a;
            if (lVar == null) {
                throw new IllegalStateException("not attached to a buffer");
            }
            if (!this.f115895b) {
                throw new IllegalStateException("resizeBuffer() only permitted for read/write buffers");
            }
            long size = lVar.size();
            if (j10 <= size) {
                if (j10 < 0) {
                    throw new IllegalArgumentException(androidx.camera.camera2.internal.u.a("newSize < 0: ", j10).toString());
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
                this.f115896c = null;
                this.f115897d = j10;
                this.f115898e = null;
                this.f115899f = -1;
                this.f115900g = -1;
            } else if (j10 > size) {
                long j13 = j10 - size;
                int i11 = 1;
                boolean z10 = true;
                for (long j14 = 0; j13 > j14; j14 = 0) {
                    x0 x0VarG0 = lVar.g0(i11);
                    int iMin = (int) Math.min(j13, 8192 - x0VarG0.f115989c);
                    int i12 = x0VarG0.f115989c + iMin;
                    x0VarG0.f115989c = i12;
                    j13 -= (long) iMin;
                    if (z10) {
                        this.f115896c = x0VarG0;
                        this.f115897d = size;
                        this.f115898e = x0VarG0.f115987a;
                        this.f115899f = i12 - iMin;
                        this.f115900g = i12;
                        z10 = false;
                    }
                    i11 = 1;
                }
            }
            lVar.a0(j10);
            return size;
        }

        public final int e(long j10) {
            x0 x0Var;
            l lVar = this.f115894a;
            if (lVar == null) {
                throw new IllegalStateException("not attached to a buffer");
            }
            if (j10 < -1 || j10 > lVar.size()) {
                StringBuilder sbA = androidx.compose.runtime.snapshots.p0.a("offset=", j10, " > size=");
                sbA.append(lVar.size());
                throw new ArrayIndexOutOfBoundsException(sbA.toString());
            }
            if (j10 == -1 || j10 == lVar.size()) {
                this.f115896c = null;
                this.f115897d = j10;
                this.f115898e = null;
                this.f115899f = -1;
                this.f115900g = -1;
                return -1;
            }
            long size = lVar.size();
            x0 x0Var2 = lVar.f115892a;
            x0 x0Var3 = this.f115896c;
            long j11 = 0;
            if (x0Var3 != null) {
                long j12 = this.f115897d;
                int i10 = this.f115899f;
                Intrinsics.m(x0Var3);
                long j13 = j12 - ((long) (i10 - x0Var3.f115988b));
                if (j13 > j10) {
                    x0Var = x0Var2;
                    x0Var2 = this.f115896c;
                    size = j13;
                } else {
                    x0Var = this.f115896c;
                    j11 = j13;
                }
            } else {
                x0Var = x0Var2;
            }
            if (size - j10 > j10 - j11) {
                while (true) {
                    Intrinsics.m(x0Var);
                    int i11 = x0Var.f115989c;
                    int i12 = x0Var.f115988b;
                    if (j10 < ((long) (i11 - i12)) + j11) {
                        break;
                    }
                    j11 += (long) (i11 - i12);
                    x0Var = x0Var.f115992f;
                }
            } else {
                while (size > j10) {
                    Intrinsics.m(x0Var2);
                    x0Var2 = x0Var2.f115993g;
                    Intrinsics.m(x0Var2);
                    size -= (long) (x0Var2.f115989c - x0Var2.f115988b);
                }
                j11 = size;
                x0Var = x0Var2;
            }
            if (this.f115895b) {
                Intrinsics.m(x0Var);
                if (x0Var.f115990d) {
                    x0 x0VarF = x0Var.f();
                    if (lVar.f115892a == x0Var) {
                        lVar.f115892a = x0VarF;
                    }
                    x0Var.c(x0VarF);
                    x0 x0Var4 = x0VarF.f115993g;
                    Intrinsics.m(x0Var4);
                    x0Var4.b();
                    x0Var = x0VarF;
                }
            }
            this.f115896c = x0Var;
            this.f115897d = j10;
            Intrinsics.m(x0Var);
            this.f115898e = x0Var.f115987a;
            int i13 = x0Var.f115988b + ((int) (j10 - j11));
            this.f115899f = i13;
            int i14 = x0Var.f115989c;
            this.f115900g = i14;
            return i14 - i13;
        }

        public final void f(@qd.m x0 x0Var) {
            this.f115896c = x0Var;
        }
    }

    /* JADX INFO: compiled from: Buffer.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"okio/l$c", "Ljava/io/OutputStream;", "", "b", "", "write", "(I)V", "", "data", "offset", "byteCount", "([BII)V", "flush", "()V", "close", "", "toString", "()Ljava/lang/String;", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class c extends OutputStream implements AutoCloseable {
        c() {
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() {
        }

        @qd.l
        public String toString() {
            return l.this + ".outputStream()";
        }

        @Override // java.io.OutputStream
        public void write(int i10) {
            l.this.p0(i10);
        }

        @Override // java.io.OutputStream
        public void write(@qd.l byte[] data, int i10, int i11) {
            Intrinsics.p(data, "data");
            l.this.o0(data, i10, i11);
        }
    }

    private final o A(String str, o oVar) throws NoSuchAlgorithmException {
        try {
            Mac mac = Mac.getInstance(str);
            mac.init(new SecretKeySpec(oVar.F(), str));
            x0 x0Var = this.f115892a;
            if (x0Var != null) {
                byte[] bArr = x0Var.f115987a;
                int i10 = x0Var.f115988b;
                mac.update(bArr, i10, x0Var.f115989c - i10);
                x0 x0Var2 = x0Var.f115992f;
                Intrinsics.m(x0Var2);
                while (x0Var2 != x0Var) {
                    byte[] bArr2 = x0Var2.f115987a;
                    int i11 = x0Var2.f115988b;
                    mac.update(bArr2, i11, x0Var2.f115989c - i11);
                    x0Var2 = x0Var2.f115992f;
                    Intrinsics.m(x0Var2);
                }
            }
            byte[] bArrDoFinal = mac.doFinal();
            Intrinsics.o(bArrDoFinal, "doFinal(...)");
            return new o(bArrDoFinal);
        } catch (InvalidKeyException e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    public static /* synthetic */ a P(l lVar, a aVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            aVar = i.g();
        }
        return lVar.N(aVar);
    }

    private final void T(InputStream inputStream, long j10, boolean z10) throws IOException {
        while (true) {
            if (j10 <= 0 && !z10) {
                return;
            }
            x0 x0VarG0 = g0(1);
            int i10 = inputStream.read(x0VarG0.f115987a, x0VarG0.f115989c, (int) Math.min(j10, 8192 - x0VarG0.f115989c));
            if (i10 == -1) {
                if (x0VarG0.f115988b == x0VarG0.f115989c) {
                    this.f115892a = x0VarG0.b();
                    y0.d(x0VarG0);
                }
                if (!z10) {
                    throw new EOFException();
                }
                return;
            }
            x0VarG0.f115989c += i10;
            long j11 = i10;
            this.f115893b += j11;
            j10 -= j11;
        }
    }

    public static /* synthetic */ a Z(l lVar, a aVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            aVar = i.g();
        }
        return lVar.W(aVar);
    }

    public static /* synthetic */ l b1(l lVar, OutputStream outputStream, long j10, int i10, Object obj) throws IOException {
        if ((i10 & 2) != 0) {
            j10 = lVar.f115893b;
        }
        lVar.V0(outputStream, j10);
        return lVar;
    }

    public static /* synthetic */ l p(l lVar, OutputStream outputStream, long j10, long j11, int i10, Object obj) throws IOException {
        if ((i10 & 2) != 0) {
            j10 = 0;
        }
        long j12 = j10;
        if ((i10 & 4) != 0) {
            j11 = lVar.f115893b - j12;
        }
        lVar.i(outputStream, j12, j11);
        return lVar;
    }

    public static /* synthetic */ l r(l lVar, l lVar2, long j10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = 0;
        }
        lVar.k(lVar2, j10);
        return lVar;
    }

    public static /* synthetic */ l t(l lVar, l lVar2, long j10, long j11, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = 0;
        }
        lVar.o(lVar2, j10, j11);
        return lVar;
    }

    private final o u(String str) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance(str);
        x0 x0Var = this.f115892a;
        if (x0Var != null) {
            byte[] bArr = x0Var.f115987a;
            int i10 = x0Var.f115988b;
            messageDigest.update(bArr, i10, x0Var.f115989c - i10);
            x0 x0Var2 = x0Var.f115992f;
            Intrinsics.m(x0Var2);
            while (x0Var2 != x0Var) {
                byte[] bArr2 = x0Var2.f115987a;
                int i11 = x0Var2.f115988b;
                messageDigest.update(bArr2, i11, x0Var2.f115989c - i11);
                x0Var2 = x0Var2.f115992f;
                Intrinsics.m(x0Var2);
            }
        }
        byte[] bArrDigest = messageDigest.digest();
        Intrinsics.o(bArrDigest, "digest(...)");
        return new o(bArrDigest);
    }

    @qd.l
    public final o C(@qd.l o key) {
        Intrinsics.p(key, "key");
        return A("HmacSHA1", key);
    }

    @Override // okio.n
    @qd.l
    public o C1(long j10) throws EOFException {
        if (j10 < 0 || j10 > n3.f6103c) {
            throw new IllegalArgumentException(androidx.camera.camera2.internal.u.a("byteCount: ", j10).toString());
        }
        if (this.f115893b < j10) {
            throw new EOFException();
        }
        if (j10 < PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM) {
            return new o(y3(j10));
        }
        o oVarF0 = f0((int) j10);
        skip(j10);
        return oVarF0;
    }

    @qd.l
    public final o D(@qd.l o key) {
        Intrinsics.p(key, "key");
        return A("HmacSHA256", key);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x008d A[EDGE_INSN: B:43:0x008d->B:37:0x008d BREAK  A[LOOP:0: B:5:0x000b->B:45:?], SYNTHETIC] */
    @Override // okio.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long D2() throws EOFException {
        int i10;
        if (this.f115893b == 0) {
            throw new EOFException();
        }
        int i11 = 0;
        boolean z10 = false;
        long j10 = 0;
        do {
            x0 x0Var = this.f115892a;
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
                        throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x".concat(i.u(b10)));
                    }
                    z10 = true;
                    if (i12 != i13) {
                        this.f115892a = x0Var.b();
                        y0.d(x0Var);
                    } else {
                        x0Var.f115988b = i12;
                    }
                    if (!z10) {
                        break;
                    }
                }
                if (((-1152921504606846976L) & j10) != 0) {
                    l lVar = new l();
                    lVar.t0(j10);
                    lVar.p0(b10);
                    throw new NumberFormatException("Number too large: ".concat(lVar.r2()));
                }
                j10 = (j10 << 4) | ((long) i10);
                i12++;
                i11++;
            }
            if (i12 != i13) {
            }
            if (!z10) {
            }
        } while (this.f115892a != null);
        this.f115893b -= (long) i11;
        return j10;
    }

    @Override // okio.c1
    public long D4(@qd.l l sink, long j10) {
        Intrinsics.p(sink, "sink");
        if (j10 < 0) {
            throw new IllegalArgumentException(androidx.camera.camera2.internal.u.a("byteCount < 0: ", j10).toString());
        }
        long j11 = this.f115893b;
        if (j11 == 0) {
            return -1L;
        }
        if (j10 > j11) {
            j10 = j11;
        }
        sink.m3(this, j10);
        return j10;
    }

    @Override // okio.m
    public /* bridge */ /* synthetic */ m G0(long j10) {
        K0(j10);
        return this;
    }

    @qd.l
    public final o H(@qd.l o key) {
        Intrinsics.p(key, "key");
        return A("HmacSHA512", key);
    }

    @qd.l
    public l H0(long j10) {
        x0 x0VarG0 = g0(8);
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
        this.f115893b += 8;
        return this;
    }

    @Override // okio.m
    public /* bridge */ /* synthetic */ m H1(o oVar, int i10, int i11) {
        l0(oVar, i10, i11);
        return this;
    }

    @Override // okio.c1
    @qd.l
    public f1 I() {
        return f1.f115747f;
    }

    @Override // okio.n
    public long J0(@qd.l o bytes) throws IOException {
        Intrinsics.p(bytes, "bytes");
        return y0(bytes, 0L);
    }

    @qd.l
    public final o K() {
        return u("MD5");
    }

    @qd.l
    public l K0(long j10) {
        H0(i.p(j10));
        return this;
    }

    @JvmOverloads
    @qd.l
    public final a L() {
        return P(this, null, 1, null);
    }

    @Override // okio.n
    @qd.l
    public byte[] L1() {
        return y3(this.f115893b);
    }

    @Override // okio.m
    public m L2() {
        return this;
    }

    @qd.l
    public l M0(int i10) {
        x0 x0VarG0 = g0(2);
        byte[] bArr = x0VarG0.f115987a;
        int i11 = x0VarG0.f115989c;
        bArr[i11] = (byte) ((i10 >>> 8) & 255);
        bArr[i11 + 1] = (byte) (i10 & 255);
        x0VarG0.f115989c = i11 + 2;
        this.f115893b += 2;
        return this;
    }

    @Override // okio.n
    public void M3(long j10) throws EOFException {
        if (this.f115893b < j10) {
            throw new EOFException();
        }
    }

    @Override // okio.m
    @qd.l
    public OutputStream M4() {
        return new c();
    }

    @JvmOverloads
    @qd.l
    public final a N(@qd.l a unsafeCursor) {
        Intrinsics.p(unsafeCursor, "unsafeCursor");
        return okio.internal.a.s(this, unsafeCursor);
    }

    @qd.l
    public l N0(int i10) {
        M0(i.q((short) i10));
        return this;
    }

    @Override // okio.m
    public /* bridge */ /* synthetic */ m N2(int i10) {
        r1(i10);
        return this;
    }

    @Override // okio.n
    public int N4(@qd.l q0 options) throws EOFException {
        Intrinsics.p(options, "options");
        int iM0 = okio.internal.a.m0(this, options, false, 2, null);
        if (iM0 == -1) {
            return -1;
        }
        skip(options.l()[iM0].s());
        return iM0;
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

    @Override // okio.m
    public /* bridge */ /* synthetic */ m P1(int i10) {
        w0(i10);
        return this;
    }

    @qd.l
    public final l Q(@qd.l InputStream input) throws IOException {
        Intrinsics.p(input, "input");
        T(input, Long.MAX_VALUE, true);
        return this;
    }

    @Override // okio.n
    @qd.m
    public String Q0() throws EOFException {
        long jT1 = t1((byte) 10);
        if (jT1 != -1) {
            return okio.internal.a.j0(this, jT1);
        }
        long j10 = this.f115893b;
        if (j10 != 0) {
            return t2(j10, Charsets.f108688b);
        }
        return null;
    }

    @qd.l
    public final l R(@qd.l InputStream input, long j10) throws IOException {
        Intrinsics.p(input, "input");
        if (j10 < 0) {
            throw new IllegalArgumentException(androidx.camera.camera2.internal.u.a("byteCount < 0: ", j10).toString());
        }
        T(input, j10, false);
        return this;
    }

    @qd.l
    public l R0(@qd.l String string, int i10, int i11, @qd.l Charset charset) {
        Intrinsics.p(string, "string");
        Intrinsics.p(charset, "charset");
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
        if (charset.equals(Charsets.f108688b)) {
            m1(string, i10, i11);
            return this;
        }
        String strSubstring = string.substring(i10, i11);
        Intrinsics.o(strSubstring, "substring(...)");
        byte[] bytes = strSubstring.getBytes(charset);
        Intrinsics.o(bytes, "getBytes(...)");
        o0(bytes, 0, bytes.length);
        return this;
    }

    @qd.l
    public l S0(@qd.l String string, @qd.l Charset charset) {
        Intrinsics.p(string, "string");
        Intrinsics.p(charset, "charset");
        R0(string, 0, string.length(), charset);
        return this;
    }

    @Override // okio.n
    public void T2(@qd.l l sink, long j10) throws EOFException {
        Intrinsics.p(sink, "sink");
        long j11 = this.f115893b;
        if (j11 >= j10) {
            sink.m3(this, j10);
        } else {
            sink.m3(this, j11);
            throw new EOFException();
        }
    }

    @JvmOverloads
    @qd.l
    public final l U0(@qd.l OutputStream out) throws IOException {
        Intrinsics.p(out, "out");
        b1(this, out, 0L, 2, null);
        return this;
    }

    @Override // okio.n
    public long U2(byte b10, long j10, long j11) {
        x0 x0Var;
        long j12 = j10;
        long j13 = j11;
        long j14 = 0;
        if (0 > j12 || j12 > j13) {
            StringBuilder sb2 = new StringBuilder("size=");
            sb2.append(this.f115893b);
            androidx.media3.exoplayer.audio.t0.a(sb2, " fromIndex=", j12, " toIndex=");
            sb2.append(j13);
            throw new IllegalArgumentException(sb2.toString().toString());
        }
        long j15 = this.f115893b;
        if (j13 > j15) {
            j13 = j15;
        }
        long j16 = -1;
        if (j12 == j13 || (x0Var = this.f115892a) == null) {
            return -1L;
        }
        if (j15 - j12 < j12) {
            while (j15 > j12) {
                x0Var = x0Var.f115993g;
                Intrinsics.m(x0Var);
                j15 -= (long) (x0Var.f115989c - x0Var.f115988b);
            }
            while (j15 < j13) {
                byte[] bArr = x0Var.f115987a;
                long j17 = j16;
                int iMin = (int) Math.min(x0Var.f115989c, (((long) x0Var.f115988b) + j13) - j15);
                for (int i10 = (int) ((((long) x0Var.f115988b) + j12) - j15); i10 < iMin; i10++) {
                    if (bArr[i10] == b10) {
                        return ((long) (i10 - x0Var.f115988b)) + j15;
                    }
                }
                j15 += (long) (x0Var.f115989c - x0Var.f115988b);
                x0Var = x0Var.f115992f;
                Intrinsics.m(x0Var);
                j16 = j17;
                j12 = j15;
            }
            return j16;
        }
        while (true) {
            long j18 = ((long) (x0Var.f115989c - x0Var.f115988b)) + j14;
            if (j18 > j12) {
                break;
            }
            x0Var = x0Var.f115992f;
            Intrinsics.m(x0Var);
            j14 = j18;
        }
        while (j14 < j13) {
            byte[] bArr2 = x0Var.f115987a;
            int iMin2 = (int) Math.min(x0Var.f115989c, (((long) x0Var.f115988b) + j13) - j14);
            for (int i11 = (int) ((((long) x0Var.f115988b) + j12) - j14); i11 < iMin2; i11++) {
                if (bArr2[i11] == b10) {
                    return ((long) (i11 - x0Var.f115988b)) + j14;
                }
            }
            j14 += (long) (x0Var.f115989c - x0Var.f115988b);
            x0Var = x0Var.f115992f;
            Intrinsics.m(x0Var);
            j12 = j14;
        }
        return -1L;
    }

    @JvmOverloads
    @qd.l
    public final a V() {
        return Z(this, null, 1, null);
    }

    @JvmOverloads
    @qd.l
    public final l V0(@qd.l OutputStream out, long j10) throws IOException {
        Intrinsics.p(out, "out");
        i.e(this.f115893b, 0L, j10);
        x0 x0Var = this.f115892a;
        long j11 = j10;
        while (j11 > 0) {
            Intrinsics.m(x0Var);
            int iMin = (int) Math.min(j11, x0Var.f115989c - x0Var.f115988b);
            out.write(x0Var.f115987a, x0Var.f115988b, iMin);
            int i10 = x0Var.f115988b + iMin;
            x0Var.f115988b = i10;
            long j12 = iMin;
            this.f115893b -= j12;
            j11 -= j12;
            if (i10 == x0Var.f115989c) {
                x0 x0VarB = x0Var.b();
                this.f115892a = x0VarB;
                y0.d(x0Var);
                x0Var = x0VarB;
            }
        }
        return this;
    }

    @JvmOverloads
    @qd.l
    public final a W(@qd.l a unsafeCursor) {
        Intrinsics.p(unsafeCursor, "unsafeCursor");
        return okio.internal.a.F(this, unsafeCursor);
    }

    @Override // okio.m
    public m W2() {
        return this;
    }

    @Override // okio.n
    public boolean Y0(long j10, @qd.l o bytes) {
        Intrinsics.p(bytes, "bytes");
        return w3(j10, bytes, 0, bytes.s());
    }

    @Override // okio.m
    public /* bridge */ /* synthetic */ m Z1(int i10) {
        N0(i10);
        return this;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to operator function", replaceWith = @ReplaceWith(expression = "this[index]", imports = {}))
    @JvmName(name = "-deprecated_getByte")
    public final byte a(long j10) {
        return y(j10);
    }

    public final void a0(long j10) {
        this.f115893b = j10;
    }

    @Override // okio.n
    @qd.l
    public String a3(long j10) throws EOFException {
        if (j10 < 0) {
            throw new IllegalArgumentException(androidx.camera.camera2.internal.u.a("limit < 0: ", j10).toString());
        }
        long j11 = j10 != Long.MAX_VALUE ? j10 + 1 : Long.MAX_VALUE;
        long jU2 = U2((byte) 10, 0L, j11);
        if (jU2 != -1) {
            return okio.internal.a.j0(this, jU2);
        }
        if (j11 < this.f115893b && y(j11 - 1) == 13 && y(j11) == 10) {
            return okio.internal.a.j0(this, j11);
        }
        l lVar = new l();
        o(lVar, 0L, Math.min(32, this.f115893b));
        throw new EOFException("\\n not found: limit=" + Math.min(this.f115893b, j10) + " content=" + lVar.C1(lVar.f115893b).u() + Typography.F);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "size", imports = {}))
    @JvmName(name = "-deprecated_size")
    public final long b() {
        return this.f115893b;
    }

    @qd.l
    public final o b0() {
        return u("SHA-1");
    }

    @Override // okio.n, okio.m
    @qd.l
    public l buffer() {
        return this;
    }

    public final void c() {
        skip(this.f115893b);
    }

    @qd.l
    public final o c0() {
        return u("SHA-256");
    }

    @Override // okio.m
    public /* bridge */ /* synthetic */ m c1(String str, int i10, int i11) {
        m1(str, i10, i11);
        return this;
    }

    @Override // okio.n
    @qd.l
    public String c2(@qd.l Charset charset) {
        Intrinsics.p(charset, "charset");
        return t2(this.f115893b, charset);
    }

    @Override // okio.n
    public boolean c4() {
        return this.f115893b == 0;
    }

    public Object clone() {
        return f();
    }

    @Override // okio.c1, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @qd.l
    public l d() {
        return f();
    }

    @qd.l
    public final o d0() {
        return u("SHA-512");
    }

    public final long e() {
        long j10 = this.f115893b;
        if (j10 == 0) {
            return 0L;
        }
        x0 x0Var = this.f115892a;
        Intrinsics.m(x0Var);
        x0 x0Var2 = x0Var.f115993g;
        Intrinsics.m(x0Var2);
        int i10 = x0Var2.f115989c;
        return (i10 >= 8192 || !x0Var2.f115991e) ? j10 : j10 - ((long) (i10 - x0Var2.f115988b));
    }

    @qd.l
    public final o e0() {
        long j10 = this.f115893b;
        if (j10 <= n3.f6103c) {
            return f0((int) j10);
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + this.f115893b).toString());
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        long j10 = this.f115893b;
        l lVar = (l) obj;
        if (j10 != lVar.f115893b) {
            return false;
        }
        if (j10 == 0) {
            return true;
        }
        x0 x0Var = this.f115892a;
        Intrinsics.m(x0Var);
        x0 x0Var2 = lVar.f115892a;
        Intrinsics.m(x0Var2);
        int i10 = x0Var.f115988b;
        int i11 = x0Var2.f115988b;
        long j11 = 0;
        while (j11 < this.f115893b) {
            long jMin = Math.min(x0Var.f115989c - i10, x0Var2.f115989c - i11);
            long j12 = 0;
            while (j12 < jMin) {
                int i12 = i10 + 1;
                int i13 = i11 + 1;
                if (x0Var.f115987a[i10] != x0Var2.f115987a[i11]) {
                    return false;
                }
                j12++;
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
            j11 += jMin;
        }
        return true;
    }

    @qd.l
    public final l f() {
        l lVar = new l();
        if (this.f115893b == 0) {
            return lVar;
        }
        x0 x0Var = this.f115892a;
        Intrinsics.m(x0Var);
        x0 x0VarD = x0Var.d();
        lVar.f115892a = x0VarD;
        x0VarD.f115993g = x0VarD;
        x0VarD.f115992f = x0VarD;
        for (x0 x0Var2 = x0Var.f115992f; x0Var2 != x0Var; x0Var2 = x0Var2.f115992f) {
            x0 x0Var3 = x0VarD.f115993g;
            Intrinsics.m(x0Var3);
            Intrinsics.m(x0Var2);
            x0Var3.c(x0Var2.d());
        }
        lVar.f115893b = this.f115893b;
        return lVar;
    }

    @qd.l
    public final o f0(int i10) {
        if (i10 == 0) {
            return o.f115906f;
        }
        i.e(this.f115893b, 0L, i10);
        x0 x0Var = this.f115892a;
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
        x0 x0Var2 = this.f115892a;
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

    @Override // okio.n
    public int f2() throws EOFException {
        int i10;
        int i11;
        int i12;
        if (this.f115893b == 0) {
            throw new EOFException();
        }
        byte bY = y(0L);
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
                skip(1L);
                return h1.f115766c;
            }
            i10 = bY & 7;
            i11 = 4;
            i12 = 65536;
        }
        long j10 = i11;
        if (this.f115893b < j10) {
            StringBuilder sbA = o3.a("size < ", i11, ": ");
            sbA.append(this.f115893b);
            sbA.append(" (to read code point prefixed 0x");
            sbA.append(i.u(bY));
            sbA.append(')');
            throw new EOFException(sbA.toString());
        }
        for (int i13 = 1; i13 < i11; i13++) {
            long j11 = i13;
            byte bY2 = y(j11);
            if ((bY2 & 192) != 128) {
                skip(j11);
                return h1.f115766c;
            }
            i10 = (i10 << 6) | (bY2 & h1.f115764a);
        }
        skip(j10);
        return i10 > 1114111 ? h1.f115766c : ((55296 > i10 || i10 >= 57344) && i10 >= i12) ? i10 : h1.f115766c;
    }

    @Override // okio.m, okio.a1, java.io.Flushable
    public void flush() {
    }

    @JvmOverloads
    @qd.l
    public final l g(@qd.l OutputStream out) throws IOException {
        Intrinsics.p(out, "out");
        p(this, out, 0L, 0L, 6, null);
        return this;
    }

    @qd.l
    public final x0 g0(int i10) {
        if (i10 < 1 || i10 > 8192) {
            throw new IllegalArgumentException("unexpected capacity");
        }
        x0 x0Var = this.f115892a;
        if (x0Var == null) {
            x0 x0VarE = y0.e();
            this.f115892a = x0VarE;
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

    @Override // okio.n, okio.m
    @qd.l
    public l getBuffer() {
        return this;
    }

    @JvmOverloads
    @qd.l
    public final l h(@qd.l OutputStream out, long j10) throws IOException {
        Intrinsics.p(out, "out");
        p(this, out, j10, 0L, 4, null);
        return this;
    }

    @qd.l
    public l h1(@qd.l String string) {
        Intrinsics.p(string, "string");
        m1(string, 0, string.length());
        return this;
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

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0043, code lost:
    
        r1 = new okio.l();
        r1.q0(r8);
        r1.p0(r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004e, code lost:
    
        if (r2 != false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0050, code lost:
    
        r1.readByte();
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0062, code lost:
    
        throw new java.lang.NumberFormatException("Number too large: ".concat(r1.r2()));
     */
    @Override // okio.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long h4() throws EOFException {
        long j10;
        long j11 = 0;
        if (this.f115893b == 0) {
            throw new EOFException();
        }
        int i10 = 0;
        boolean z10 = false;
        long j12 = 0;
        long j13 = -7;
        boolean z11 = false;
        loop0: while (true) {
            x0 x0Var = this.f115892a;
            Intrinsics.m(x0Var);
            byte[] bArr = x0Var.f115987a;
            int i11 = x0Var.f115988b;
            int i12 = x0Var.f115989c;
            while (i11 < i12) {
                byte b10 = bArr[i11];
                if (b10 >= 48 && b10 <= 57) {
                    int i13 = 48 - b10;
                    if (j12 < okio.internal.a.f115782c) {
                        break loop0;
                    }
                    j10 = j11;
                    if (j12 == okio.internal.a.f115782c && i13 < j13) {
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
                this.f115892a = x0Var.b();
                y0.d(x0Var);
            } else {
                x0Var.f115988b = i11;
            }
            if (z11 || this.f115892a == null) {
                break;
            }
            j11 = j10;
        }
        long j14 = this.f115893b - ((long) i10);
        this.f115893b = j14;
        if (i10 >= (z10 ? 2 : 1)) {
            return z10 ? j12 : -j12;
        }
        if (j14 == j10) {
            throw new EOFException();
        }
        StringBuilder sbA = androidx.camera.core.processing.util.e.a(z10 ? "Expected a digit" : "Expected a digit or '-'", " but was 0x");
        sbA.append(i.u(y(j10)));
        throw new NumberFormatException(sbA.toString());
    }

    public int hashCode() {
        x0 x0Var = this.f115892a;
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
        } while (x0Var != this.f115892a);
        return i10;
    }

    @JvmOverloads
    @qd.l
    public final l i(@qd.l OutputStream out, long j10, long j11) throws IOException {
        Intrinsics.p(out, "out");
        long j12 = j10;
        i.e(this.f115893b, j12, j11);
        if (j11 != 0) {
            x0 x0Var = this.f115892a;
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
                int i12 = (int) (((long) x0Var2.f115988b) + j12);
                int iMin = (int) Math.min(x0Var2.f115989c - i12, j13);
                out.write(x0Var2.f115987a, i12, iMin);
                j13 -= (long) iMin;
                x0Var2 = x0Var2.f115992f;
                j12 = 0;
            }
        }
        return this;
    }

    @Override // okio.m
    public /* bridge */ /* synthetic */ m i2(long j10) {
        t0(j10);
        return this;
    }

    @Override // okio.m
    public /* bridge */ /* synthetic */ m i3(String str) {
        h1(str);
        return this;
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return true;
    }

    @Override // okio.n
    @qd.l
    public o j2() {
        return C1(this.f115893b);
    }

    @qd.l
    public final l k(@qd.l l out, long j10) {
        Intrinsics.p(out, "out");
        o(out, j10, this.f115893b - j10);
        return this;
    }

    @qd.l
    public l k0(@qd.l o byteString) {
        Intrinsics.p(byteString, "byteString");
        byteString.u0(this, 0, byteString.s());
        return this;
    }

    @qd.l
    public l l0(@qd.l o byteString, int i10, int i11) {
        Intrinsics.p(byteString, "byteString");
        byteString.u0(this, i10, i11);
        return this;
    }

    @Override // okio.n
    public short l1() throws EOFException {
        return i.q(readShort());
    }

    @qd.l
    public l m0(@qd.l c1 source, long j10) throws IOException {
        Intrinsics.p(source, "source");
        while (j10 > 0) {
            long jD4 = source.D4(this, j10);
            if (jD4 == -1) {
                throw new EOFException();
            }
            j10 -= jD4;
        }
        return this;
    }

    @qd.l
    public l m1(@qd.l String string, int i10, int i11) {
        char cCharAt;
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
                x0 x0VarG0 = g0(1);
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
                this.f115893b += (long) i15;
            } else {
                if (cCharAt2 < 2048) {
                    x0 x0VarG02 = g0(2);
                    byte[] bArr2 = x0VarG02.f115987a;
                    int i16 = x0VarG02.f115989c;
                    bArr2[i16] = (byte) ((cCharAt2 >> 6) | 192);
                    bArr2[i16 + 1] = (byte) ((cCharAt2 & '?') | 128);
                    x0VarG02.f115989c = i16 + 2;
                    this.f115893b += 2;
                } else if (cCharAt2 < 55296 || cCharAt2 > 57343) {
                    x0 x0VarG03 = g0(3);
                    byte[] bArr3 = x0VarG03.f115987a;
                    int i17 = x0VarG03.f115989c;
                    bArr3[i17] = (byte) ((cCharAt2 >> '\f') | 224);
                    bArr3[i17 + 1] = (byte) ((63 & (cCharAt2 >> 6)) | 128);
                    bArr3[i17 + 2] = (byte) ((cCharAt2 & '?') | 128);
                    x0VarG03.f115989c = i17 + 3;
                    this.f115893b += 3;
                } else {
                    int i18 = i10 + 1;
                    char cCharAt3 = i18 < i11 ? string.charAt(i18) : (char) 0;
                    if (cCharAt2 > 56319 || 56320 > cCharAt3 || cCharAt3 >= 57344) {
                        p0(63);
                        i10 = i18;
                    } else {
                        int i19 = (((cCharAt2 & 1023) << 10) | (cCharAt3 & 1023)) + 65536;
                        x0 x0VarG04 = g0(4);
                        byte[] bArr4 = x0VarG04.f115987a;
                        int i20 = x0VarG04.f115989c;
                        bArr4[i20] = (byte) ((i19 >> 18) | androidx.media3.extractor.ts.c0.A);
                        bArr4[i20 + 1] = (byte) (((i19 >> 12) & 63) | 128);
                        bArr4[i20 + 2] = (byte) (((i19 >> 6) & 63) | 128);
                        bArr4[i20 + 3] = (byte) ((i19 & 63) | 128);
                        x0VarG04.f115989c = i20 + 4;
                        this.f115893b += 4;
                        i10 += 2;
                    }
                }
                i10++;
            }
        }
        return this;
    }

    @Override // okio.m
    public /* bridge */ /* synthetic */ m m2(c1 c1Var, long j10) throws IOException {
        m0(c1Var, j10);
        return this;
    }

    @Override // okio.a1
    public void m3(@qd.l l source, long j10) {
        x0 x0Var;
        Intrinsics.p(source, "source");
        if (source == this) {
            throw new IllegalArgumentException("source == this");
        }
        i.e(source.f115893b, 0L, j10);
        while (j10 > 0) {
            x0 x0Var2 = source.f115892a;
            Intrinsics.m(x0Var2);
            int i10 = x0Var2.f115989c;
            Intrinsics.m(source.f115892a);
            if (j10 < i10 - r1.f115988b) {
                x0 x0Var3 = this.f115892a;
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
                        source.f115893b -= j10;
                        this.f115893b += j10;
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
            x0 x0Var7 = this.f115892a;
            if (x0Var7 == null) {
                this.f115892a = x0Var6;
                x0Var6.f115993g = x0Var6;
                x0Var6.f115992f = x0Var6;
            } else {
                Intrinsics.m(x0Var7);
                x0 x0Var8 = x0Var7.f115993g;
                Intrinsics.m(x0Var8);
                x0Var8.c(x0Var6);
                x0Var6.a();
            }
            source.f115893b -= j11;
            this.f115893b += j11;
            j10 -= j11;
        }
    }

    @qd.l
    public l n0(@qd.l byte[] source) {
        Intrinsics.p(source, "source");
        o0(source, 0, source.length);
        return this;
    }

    @qd.l
    public final l o(@qd.l l out, long j10, long j11) {
        Intrinsics.p(out, "out");
        long j12 = j10;
        i.e(this.f115893b, j12, j11);
        if (j11 != 0) {
            out.f115893b += j11;
            x0 x0Var = this.f115892a;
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
        return this;
    }

    @qd.l
    public l o0(@qd.l byte[] source, int i10, int i11) {
        Intrinsics.p(source, "source");
        long j10 = i11;
        i.e(source.length, i10, j10);
        int i12 = i11 + i10;
        while (i10 < i12) {
            x0 x0VarG0 = g0(1);
            int iMin = Math.min(i12 - i10, 8192 - x0VarG0.f115989c);
            int i13 = i10 + iMin;
            ArraysKt.v0(source, x0VarG0.f115987a, x0VarG0.f115989c, i10, i13);
            x0VarG0.f115989c += iMin;
            i10 = i13;
        }
        this.f115893b += j10;
        return this;
    }

    @Override // okio.n
    public long o1() throws EOFException {
        return i.p(readLong());
    }

    @Override // okio.m
    public long o3(@qd.l c1 source) throws IOException {
        Intrinsics.p(source, "source");
        long j10 = 0;
        while (true) {
            long jD4 = source.D4(this, PlaybackStateCompat.ACTION_PLAY_FROM_URI);
            if (jD4 == -1) {
                return j10;
            }
            j10 += jD4;
        }
    }

    @qd.l
    public l p0(int i10) {
        x0 x0VarG0 = g0(1);
        byte[] bArr = x0VarG0.f115987a;
        int i11 = x0VarG0.f115989c;
        x0VarG0.f115989c = i11 + 1;
        bArr[i11] = (byte) i10;
        this.f115893b++;
        return this;
    }

    @Override // okio.m
    public /* bridge */ /* synthetic */ m p1(String str, int i10, int i11, Charset charset) {
        R0(str, i10, i11, charset);
        return this;
    }

    @Override // okio.n
    @qd.l
    public n peek() {
        return o0.c(new t0(this));
    }

    @qd.l
    public l q0(long j10) {
        boolean z10;
        if (j10 == 0) {
            p0(48);
            return this;
        }
        int i10 = 1;
        if (j10 < 0) {
            j10 = -j10;
            if (j10 < 0) {
                h1("-9223372036854775808");
                return this;
            }
            z10 = true;
        } else {
            z10 = false;
        }
        if (j10 >= 100000000) {
            i10 = j10 < g4.f51941s ? j10 < okhttp3.internal.connection.f.f115025w ? j10 < androidx.media3.common.z.f49248k ? 9 : 10 : j10 < 100000000000L ? 11 : 12 : j10 < 1000000000000000L ? j10 < 10000000000000L ? 13 : j10 < 100000000000000L ? 14 : 15 : j10 < 100000000000000000L ? j10 < 10000000000000000L ? 16 : 17 : j10 < 1000000000000000000L ? 18 : 19;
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
        x0 x0VarG0 = g0(i10);
        byte[] bArr = x0VarG0.f115987a;
        int i11 = x0VarG0.f115989c + i10;
        while (j10 != 0) {
            long j11 = 10;
            i11--;
            bArr[i11] = okio.internal.a.g0()[(int) (j10 % j11)];
            j10 /= j11;
        }
        if (z10) {
            bArr[i11 - 1] = 45;
        }
        x0VarG0.f115989c += i10;
        this.f115893b += (long) i10;
        return this;
    }

    @Override // okio.n
    public long q1(@qd.l o targetBytes, long j10) {
        Intrinsics.p(targetBytes, "targetBytes");
        long j11 = 0;
        if (j10 < 0) {
            throw new IllegalArgumentException(androidx.camera.camera2.internal.u.a("fromIndex < 0: ", j10).toString());
        }
        x0 x0Var = this.f115892a;
        if (x0Var == null) {
            return -1L;
        }
        long j12 = this.f115893b;
        if (j12 - j10 < j10) {
            while (j12 > j10) {
                x0Var = x0Var.f115993g;
                Intrinsics.m(x0Var);
                j12 -= (long) (x0Var.f115989c - x0Var.f115988b);
            }
            if (targetBytes.s() == 2) {
                byte bG = targetBytes.G(0);
                byte bG2 = targetBytes.G(1);
                while (j12 < this.f115893b) {
                    byte[] bArr = x0Var.f115987a;
                    int i10 = x0Var.f115989c;
                    for (int i11 = (int) ((((long) x0Var.f115988b) + j10) - j12); i11 < i10; i11++) {
                        byte b10 = bArr[i11];
                        if (b10 == bG || b10 == bG2) {
                            return ((long) (i11 - x0Var.f115988b)) + j12;
                        }
                    }
                    j12 += (long) (x0Var.f115989c - x0Var.f115988b);
                    x0Var = x0Var.f115992f;
                    Intrinsics.m(x0Var);
                    j10 = j12;
                }
            } else {
                byte[] bArrF = targetBytes.F();
                while (j12 < this.f115893b) {
                    byte[] bArr2 = x0Var.f115987a;
                    int i12 = x0Var.f115989c;
                    for (int i13 = (int) ((((long) x0Var.f115988b) + j10) - j12); i13 < i12; i13++) {
                        byte b11 = bArr2[i13];
                        for (byte b12 : bArrF) {
                            if (b11 == b12) {
                                return ((long) (i13 - x0Var.f115988b)) + j12;
                            }
                        }
                    }
                    j12 += (long) (x0Var.f115989c - x0Var.f115988b);
                    x0Var = x0Var.f115992f;
                    Intrinsics.m(x0Var);
                    j10 = j12;
                }
            }
            return -1L;
        }
        while (true) {
            long j13 = ((long) (x0Var.f115989c - x0Var.f115988b)) + j11;
            if (j13 > j10) {
                break;
            }
            x0Var = x0Var.f115992f;
            Intrinsics.m(x0Var);
            j11 = j13;
        }
        if (targetBytes.s() == 2) {
            byte bG3 = targetBytes.G(0);
            byte bG4 = targetBytes.G(1);
            while (j11 < this.f115893b) {
                byte[] bArr3 = x0Var.f115987a;
                int i14 = x0Var.f115989c;
                for (int i15 = (int) ((((long) x0Var.f115988b) + j10) - j11); i15 < i14; i15++) {
                    byte b13 = bArr3[i15];
                    if (b13 == bG3 || b13 == bG4) {
                        return ((long) (i15 - x0Var.f115988b)) + j11;
                    }
                }
                j11 += (long) (x0Var.f115989c - x0Var.f115988b);
                x0Var = x0Var.f115992f;
                Intrinsics.m(x0Var);
                j10 = j11;
            }
        } else {
            byte[] bArrF2 = targetBytes.F();
            while (j11 < this.f115893b) {
                byte[] bArr4 = x0Var.f115987a;
                int i16 = x0Var.f115989c;
                for (int i17 = (int) ((((long) x0Var.f115988b) + j10) - j11); i17 < i16; i17++) {
                    byte b14 = bArr4[i17];
                    for (byte b15 : bArrF2) {
                        if (b14 == b15) {
                            return ((long) (i17 - x0Var.f115988b)) + j11;
                        }
                    }
                }
                j11 += (long) (x0Var.f115989c - x0Var.f115988b);
                x0Var = x0Var.f115992f;
                Intrinsics.m(x0Var);
                j10 = j11;
            }
        }
        return -1L;
    }

    @Override // okio.n
    @qd.l
    public InputStream r0() {
        return new b();
    }

    @qd.l
    public l r1(int i10) {
        if (i10 < 128) {
            p0(i10);
            return this;
        }
        if (i10 < 2048) {
            x0 x0VarG0 = g0(2);
            byte[] bArr = x0VarG0.f115987a;
            int i11 = x0VarG0.f115989c;
            bArr[i11] = (byte) ((i10 >> 6) | 192);
            bArr[i11 + 1] = (byte) ((i10 & 63) | 128);
            x0VarG0.f115989c = i11 + 2;
            this.f115893b += 2;
            return this;
        }
        if (55296 <= i10 && i10 < 57344) {
            p0(63);
            return this;
        }
        if (i10 < 65536) {
            x0 x0VarG02 = g0(3);
            byte[] bArr2 = x0VarG02.f115987a;
            int i12 = x0VarG02.f115989c;
            bArr2[i12] = (byte) ((i10 >> 12) | 224);
            bArr2[i12 + 1] = (byte) (((i10 >> 6) & 63) | 128);
            bArr2[i12 + 2] = (byte) ((i10 & 63) | 128);
            x0VarG02.f115989c = i12 + 3;
            this.f115893b += 3;
            return this;
        }
        if (i10 > 1114111) {
            throw new IllegalArgumentException("Unexpected code point: 0x".concat(i.v(i10)));
        }
        x0 x0VarG03 = g0(4);
        byte[] bArr3 = x0VarG03.f115987a;
        int i13 = x0VarG03.f115989c;
        bArr3[i13] = (byte) ((i10 >> 18) | androidx.media3.extractor.ts.c0.A);
        bArr3[i13 + 1] = (byte) (((i10 >> 12) & 63) | 128);
        bArr3[i13 + 2] = (byte) (((i10 >> 6) & 63) | 128);
        bArr3[i13 + 3] = (byte) ((i10 & 63) | 128);
        x0VarG03.f115989c = i13 + 4;
        this.f115893b += 4;
        return this;
    }

    @Override // okio.n
    @qd.l
    public String r2() {
        return t2(this.f115893b, Charsets.f108688b);
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(@qd.l ByteBuffer sink) throws IOException {
        Intrinsics.p(sink, "sink");
        x0 x0Var = this.f115892a;
        if (x0Var == null) {
            return -1;
        }
        int iMin = Math.min(sink.remaining(), x0Var.f115989c - x0Var.f115988b);
        sink.put(x0Var.f115987a, x0Var.f115988b, iMin);
        int i10 = x0Var.f115988b + iMin;
        x0Var.f115988b = i10;
        this.f115893b -= (long) iMin;
        if (i10 == x0Var.f115989c) {
            this.f115892a = x0Var.b();
            y0.d(x0Var);
        }
        return iMin;
    }

    @Override // okio.n
    public byte readByte() throws EOFException {
        if (this.f115893b == 0) {
            throw new EOFException();
        }
        x0 x0Var = this.f115892a;
        Intrinsics.m(x0Var);
        int i10 = x0Var.f115988b;
        int i11 = x0Var.f115989c;
        int i12 = i10 + 1;
        byte b10 = x0Var.f115987a[i10];
        this.f115893b--;
        if (i12 != i11) {
            x0Var.f115988b = i12;
            return b10;
        }
        this.f115892a = x0Var.b();
        y0.d(x0Var);
        return b10;
    }

    @Override // okio.n
    public void readFully(@qd.l byte[] sink) throws EOFException {
        Intrinsics.p(sink, "sink");
        int i10 = 0;
        while (i10 < sink.length) {
            int i11 = read(sink, i10, sink.length - i10);
            if (i11 == -1) {
                throw new EOFException();
            }
            i10 += i11;
        }
    }

    @Override // okio.n
    public int readInt() throws EOFException {
        if (this.f115893b < 4) {
            throw new EOFException();
        }
        x0 x0Var = this.f115892a;
        Intrinsics.m(x0Var);
        int i10 = x0Var.f115988b;
        int i11 = x0Var.f115989c;
        if (i11 - i10 < 4) {
            return ((readByte() & 255) << 24) | ((readByte() & 255) << 16) | ((readByte() & 255) << 8) | (readByte() & 255);
        }
        byte[] bArr = x0Var.f115987a;
        int i12 = i10 + 3;
        int i13 = ((bArr[i10 + 1] & 255) << 16) | ((bArr[i10] & 255) << 24) | ((bArr[i10 + 2] & 255) << 8);
        int i14 = i10 + 4;
        int i15 = (bArr[i12] & 255) | i13;
        this.f115893b -= 4;
        if (i14 != i11) {
            x0Var.f115988b = i14;
            return i15;
        }
        this.f115892a = x0Var.b();
        y0.d(x0Var);
        return i15;
    }

    @Override // okio.n
    public long readLong() throws EOFException {
        if (this.f115893b < 8) {
            throw new EOFException();
        }
        x0 x0Var = this.f115892a;
        Intrinsics.m(x0Var);
        int i10 = x0Var.f115988b;
        int i11 = x0Var.f115989c;
        if (i11 - i10 < 8) {
            return ((((long) readInt()) & 4294967295L) << 32) | (4294967295L & ((long) readInt()));
        }
        byte[] bArr = x0Var.f115987a;
        int i12 = i10 + 7;
        long j10 = ((((long) bArr[i10]) & 255) << 56) | ((((long) bArr[i10 + 1]) & 255) << 48) | ((((long) bArr[i10 + 2]) & 255) << 40) | ((((long) bArr[i10 + 3]) & 255) << 32) | ((((long) bArr[i10 + 4]) & 255) << 24) | ((((long) bArr[i10 + 5]) & 255) << 16) | ((((long) bArr[i10 + 6]) & 255) << 8);
        int i13 = i10 + 8;
        long j11 = j10 | (((long) bArr[i12]) & 255);
        this.f115893b -= 8;
        if (i13 != i11) {
            x0Var.f115988b = i13;
            return j11;
        }
        this.f115892a = x0Var.b();
        y0.d(x0Var);
        return j11;
    }

    @Override // okio.n
    public short readShort() throws EOFException {
        if (this.f115893b < 2) {
            throw new EOFException();
        }
        x0 x0Var = this.f115892a;
        Intrinsics.m(x0Var);
        int i10 = x0Var.f115988b;
        int i11 = x0Var.f115989c;
        if (i11 - i10 < 2) {
            return (short) (((readByte() & 255) << 8) | (readByte() & 255));
        }
        byte[] bArr = x0Var.f115987a;
        int i12 = i10 + 1;
        int i13 = (bArr[i10] & 255) << 8;
        int i14 = i10 + 2;
        int i15 = (bArr[i12] & 255) | i13;
        this.f115893b -= 2;
        if (i14 == i11) {
            this.f115892a = x0Var.b();
            y0.d(x0Var);
        } else {
            x0Var.f115988b = i14;
        }
        return (short) i15;
    }

    @Override // okio.n
    public boolean request(long j10) {
        return this.f115893b >= j10;
    }

    @Override // okio.m
    public /* bridge */ /* synthetic */ m s1(long j10) {
        q0(j10);
        return this;
    }

    @Override // okio.m
    public /* bridge */ /* synthetic */ m s4(String str, Charset charset) {
        S0(str, charset);
        return this;
    }

    @JvmName(name = "size")
    public final long size() {
        return this.f115893b;
    }

    @Override // okio.n
    public void skip(long j10) throws EOFException {
        while (j10 > 0) {
            x0 x0Var = this.f115892a;
            if (x0Var == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(j10, x0Var.f115989c - x0Var.f115988b);
            long j11 = iMin;
            this.f115893b -= j11;
            j10 -= j11;
            int i10 = x0Var.f115988b + iMin;
            x0Var.f115988b = i10;
            if (i10 == x0Var.f115989c) {
                this.f115892a = x0Var.b();
                y0.d(x0Var);
            }
        }
    }

    @qd.l
    public l t0(long j10) {
        if (j10 == 0) {
            p0(48);
            return this;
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
        x0 x0VarG0 = g0(i10);
        byte[] bArr = x0VarG0.f115987a;
        int i11 = x0VarG0.f115989c;
        for (int i12 = (i11 + i10) - 1; i12 >= i11; i12--) {
            bArr[i12] = okio.internal.a.g0()[(int) (15 & j10)];
            j10 >>>= 4;
        }
        x0VarG0.f115989c += i10;
        this.f115893b += (long) i10;
        return this;
    }

    @Override // okio.n
    public long t1(byte b10) {
        return U2(b10, 0L, Long.MAX_VALUE);
    }

    @Override // okio.n
    @qd.l
    public String t2(long j10, @qd.l Charset charset) throws EOFException {
        Intrinsics.p(charset, "charset");
        if (j10 < 0 || j10 > n3.f6103c) {
            throw new IllegalArgumentException(androidx.camera.camera2.internal.u.a("byteCount: ", j10).toString());
        }
        if (this.f115893b < j10) {
            throw new EOFException();
        }
        if (j10 == 0) {
            return "";
        }
        x0 x0Var = this.f115892a;
        Intrinsics.m(x0Var);
        int i10 = x0Var.f115988b;
        if (((long) i10) + j10 > x0Var.f115989c) {
            return new String(y3(j10), charset);
        }
        int i11 = (int) j10;
        String str = new String(x0Var.f115987a, i10, i11, charset);
        int i12 = x0Var.f115988b + i11;
        x0Var.f115988b = i12;
        this.f115893b -= j10;
        if (i12 == x0Var.f115989c) {
            this.f115892a = x0Var.b();
            y0.d(x0Var);
        }
        return str;
    }

    @qd.l
    public String toString() {
        return e0().toString();
    }

    @qd.l
    public l v() {
        return this;
    }

    @qd.l
    public l v0(int i10) {
        x0 x0VarG0 = g0(4);
        byte[] bArr = x0VarG0.f115987a;
        int i11 = x0VarG0.f115989c;
        bArr[i11] = (byte) ((i10 >>> 24) & 255);
        bArr[i11 + 1] = (byte) ((i10 >>> 16) & 255);
        bArr[i11 + 2] = (byte) ((i10 >>> 8) & 255);
        bArr[i11 + 3] = (byte) (i10 & 255);
        x0VarG0.f115989c = i11 + 4;
        this.f115893b += 4;
        return this;
    }

    @Override // okio.n
    @qd.l
    public String v1(long j10) throws EOFException {
        return t2(j10, Charsets.f108688b);
    }

    @Override // okio.m
    public /* bridge */ /* synthetic */ m v2(o oVar) {
        k0(oVar);
        return this;
    }

    @Override // okio.n
    @qd.l
    public String v3() throws EOFException {
        return a3(Long.MAX_VALUE);
    }

    @qd.l
    public l w0(int i10) {
        v0(i.o(i10));
        return this;
    }

    @Override // okio.n
    public boolean w3(long j10, @qd.l o bytes, int i10, int i11) {
        Intrinsics.p(bytes, "bytes");
        if (j10 < 0 || i10 < 0 || i11 < 0 || this.f115893b - j10 < i11 || bytes.s() - i10 < i11) {
            return false;
        }
        for (int i12 = 0; i12 < i11; i12++) {
            if (y(((long) i12) + j10) != bytes.G(i10 + i12)) {
                return false;
            }
        }
        return true;
    }

    @Override // okio.m
    public /* bridge */ /* synthetic */ m write(byte[] bArr) {
        n0(bArr);
        return this;
    }

    @Override // okio.m
    public /* bridge */ /* synthetic */ m writeByte(int i10) {
        p0(i10);
        return this;
    }

    @Override // okio.m
    public /* bridge */ /* synthetic */ m writeInt(int i10) {
        v0(i10);
        return this;
    }

    @Override // okio.m
    public /* bridge */ /* synthetic */ m writeLong(long j10) {
        H0(j10);
        return this;
    }

    @Override // okio.m
    public /* bridge */ /* synthetic */ m writeShort(int i10) {
        M0(i10);
        return this;
    }

    @qd.l
    public l x() {
        return this;
    }

    @Override // okio.n
    public long x2(@qd.l a1 sink) throws IOException {
        Intrinsics.p(sink, "sink");
        long j10 = this.f115893b;
        if (j10 > 0) {
            sink.m3(this, j10);
        }
        return j10;
    }

    @JvmName(name = "getByte")
    public final byte y(long j10) {
        i.e(this.f115893b, j10, 1L);
        x0 x0Var = this.f115892a;
        if (x0Var == null) {
            Intrinsics.m(null);
            throw null;
        }
        long j11 = this.f115893b;
        if (j11 - j10 < j10) {
            while (j11 > j10) {
                x0Var = x0Var.f115993g;
                Intrinsics.m(x0Var);
                j11 -= (long) (x0Var.f115989c - x0Var.f115988b);
            }
            return x0Var.f115987a[(int) ((((long) x0Var.f115988b) + j10) - j11)];
        }
        long j12 = 0;
        while (true) {
            int i10 = x0Var.f115989c;
            int i11 = x0Var.f115988b;
            long j13 = ((long) (i10 - i11)) + j12;
            if (j13 > j10) {
                return x0Var.f115987a[(int) ((((long) i11) + j10) - j12)];
            }
            x0Var = x0Var.f115992f;
            Intrinsics.m(x0Var);
            j12 = j13;
        }
    }

    @Override // okio.n
    public long y0(@qd.l o bytes, long j10) throws IOException {
        long j11 = j10;
        Intrinsics.p(bytes, "bytes");
        if (bytes.s() <= 0) {
            throw new IllegalArgumentException("bytes is empty");
        }
        long j12 = 0;
        if (j11 < 0) {
            throw new IllegalArgumentException(androidx.camera.camera2.internal.u.a("fromIndex < 0: ", j11).toString());
        }
        x0 x0Var = this.f115892a;
        if (x0Var == null) {
            return -1L;
        }
        long j13 = this.f115893b;
        if (j13 - j11 < j11) {
            while (j13 > j11) {
                x0Var = x0Var.f115993g;
                Intrinsics.m(x0Var);
                j13 -= (long) (x0Var.f115989c - x0Var.f115988b);
            }
            byte[] bArrF = bytes.F();
            byte b10 = bArrF[0];
            int iS = bytes.s();
            long j14 = (this.f115893b - ((long) iS)) + 1;
            while (j13 < j14) {
                byte[] bArr = x0Var.f115987a;
                long j15 = j11;
                int iMin = (int) Math.min(x0Var.f115989c, (((long) x0Var.f115988b) + j14) - j13);
                for (int i10 = (int) ((((long) x0Var.f115988b) + j15) - j13); i10 < iMin; i10++) {
                    if (bArr[i10] == b10 && okio.internal.a.i0(x0Var, i10 + 1, bArrF, 1, iS)) {
                        return ((long) (i10 - x0Var.f115988b)) + j13;
                    }
                }
                j13 += (long) (x0Var.f115989c - x0Var.f115988b);
                x0Var = x0Var.f115992f;
                Intrinsics.m(x0Var);
                j11 = j13;
            }
            return -1L;
        }
        while (true) {
            long j16 = ((long) (x0Var.f115989c - x0Var.f115988b)) + j12;
            if (j16 > j11) {
                break;
            }
            x0Var = x0Var.f115992f;
            Intrinsics.m(x0Var);
            j12 = j16;
        }
        byte[] bArrF2 = bytes.F();
        byte b11 = bArrF2[0];
        int iS2 = bytes.s();
        long j17 = (this.f115893b - ((long) iS2)) + 1;
        while (j12 < j17) {
            byte[] bArr2 = x0Var.f115987a;
            int iMin2 = (int) Math.min(x0Var.f115989c, (((long) x0Var.f115988b) + j17) - j12);
            for (int i11 = (int) ((((long) x0Var.f115988b) + j11) - j12); i11 < iMin2; i11++) {
                if (bArr2[i11] == b11 && okio.internal.a.i0(x0Var, i11 + 1, bArrF2, 1, iS2)) {
                    return ((long) (i11 - x0Var.f115988b)) + j12;
                }
            }
            j12 += (long) (x0Var.f115989c - x0Var.f115988b);
            x0Var = x0Var.f115992f;
            Intrinsics.m(x0Var);
            j11 = j12;
        }
        return -1L;
    }

    @Override // okio.n
    @qd.l
    public byte[] y3(long j10) throws EOFException {
        if (j10 < 0 || j10 > n3.f6103c) {
            throw new IllegalArgumentException(androidx.camera.camera2.internal.u.a("byteCount: ", j10).toString());
        }
        if (this.f115893b < j10) {
            throw new EOFException();
        }
        byte[] bArr = new byte[(int) j10];
        readFully(bArr);
        return bArr;
    }

    @Override // okio.n
    public int z4() throws EOFException {
        return i.o(readInt());
    }

    /* JADX INFO: compiled from: Buffer.kt */
    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J'\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"okio/l$b", "Ljava/io/InputStream;", "", "read", "()I", "", "sink", "offset", "byteCount", "([BII)I", "available", "", "close", "()V", "", "toString", "()Ljava/lang/String;", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBuffer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Buffer.kt\nokio/Buffer$inputStream$1\n+ 2 Util.kt\nokio/-SegmentedByteString\n*L\n1#1,643:1\n74#2:644\n86#2:645\n*S KotlinDebug\n*F\n+ 1 Buffer.kt\nokio/Buffer$inputStream$1\n*L\n126#1:644\n136#1:645\n*E\n"})
    public static final class b extends InputStream implements AutoCloseable {
        b() {
        }

        @Override // java.io.InputStream
        public int available() {
            return (int) Math.min(l.this.size(), Integer.MAX_VALUE);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.InputStream
        public int read() {
            if (l.this.size() > 0) {
                return l.this.readByte() & 255;
            }
            return -1;
        }

        @qd.l
        public String toString() {
            return l.this + ".inputStream()";
        }

        @Override // java.io.InputStream
        public int read(@qd.l byte[] sink, int i10, int i11) {
            Intrinsics.p(sink, "sink");
            return l.this.read(sink, i10, i11);
        }
    }

    @Override // okio.m
    public /* bridge */ /* synthetic */ m write(byte[] bArr, int i10, int i11) {
        o0(bArr, i10, i11);
        return this;
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(@qd.l ByteBuffer source) throws IOException {
        Intrinsics.p(source, "source");
        int iRemaining = source.remaining();
        int i10 = iRemaining;
        while (i10 > 0) {
            x0 x0VarG0 = g0(1);
            int iMin = Math.min(i10, 8192 - x0VarG0.f115989c);
            source.get(x0VarG0.f115987a, x0VarG0.f115989c, iMin);
            i10 -= iMin;
            x0VarG0.f115989c += iMin;
        }
        this.f115893b += (long) iRemaining;
        return iRemaining;
    }

    @Override // okio.n
    public int read(@qd.l byte[] sink) {
        Intrinsics.p(sink, "sink");
        return read(sink, 0, sink.length);
    }

    @Override // okio.n
    public int read(@qd.l byte[] sink, int i10, int i11) {
        Intrinsics.p(sink, "sink");
        i.e(sink.length, i10, i11);
        x0 x0Var = this.f115892a;
        if (x0Var == null) {
            return -1;
        }
        int iMin = Math.min(i11, x0Var.f115989c - x0Var.f115988b);
        byte[] bArr = x0Var.f115987a;
        int i12 = x0Var.f115988b;
        ArraysKt.v0(bArr, sink, i10, i12, i12 + iMin);
        int i13 = x0Var.f115988b + iMin;
        x0Var.f115988b = i13;
        this.f115893b -= (long) iMin;
        if (i13 == x0Var.f115989c) {
            this.f115892a = x0Var.b();
            y0.d(x0Var);
        }
        return iMin;
    }
}