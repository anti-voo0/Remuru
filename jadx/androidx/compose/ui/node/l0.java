package androidx.compose.ui.node;

import android.view.View;
import androidx.compose.ui.g0;
import androidx.compose.ui.layout.a3;
import androidx.compose.ui.layout.t2;
import androidx.compose.ui.node.m1;
import androidx.compose.ui.node.z1;
import androidx.compose.ui.platform.l5;
import androidx.compose.ui.viewinterop.AndroidViewHolder;
import java.util.Comparator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LayoutNode.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0086\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0001\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0001\u0018\u0000 Å\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b:\u0007º\u0001±\u0001Y¾\u0001B\u001b\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001e\u001a\u00020\u00142\b\b\u0002\u0010\u001d\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u000fH\u0002¢\u0006\u0004\b#\u0010\u0011J\u0017\u0010&\u001a\u00020\u000f2\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u000fH\u0002¢\u0006\u0004\b(\u0010\u0011J\u000f\u0010)\u001a\u00020\u000fH\u0002¢\u0006\u0004\b)\u0010\u0011J\u000f\u0010*\u001a\u00020\u000fH\u0000¢\u0006\u0004\b*\u0010\u0011J$\u0010-\u001a\u00020\u000f2\u0012\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u000f0+H\u0086\b¢\u0006\u0004\b-\u0010.J*\u00100\u001a\u00020\u000f2\u0018\u0010,\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u000f0/H\u0086\b¢\u0006\u0004\b0\u00101J\u0017\u00104\u001a\n\u0018\u000102j\u0004\u0018\u0001`3H\u0017¢\u0006\u0004\b4\u00105J\u001f\u00107\u001a\u00020\u000f2\u0006\u00106\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0000H\u0000¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\u000fH\u0000¢\u0006\u0004\b9\u0010\u0011J\u001f\u0010;\u001a\u00020\u000f2\u0006\u00106\u001a\u00020\u000b2\u0006\u0010:\u001a\u00020\u000bH\u0000¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\u000fH\u0000¢\u0006\u0004\b=\u0010\u0011J'\u0010@\u001a\u00020\u000f2\u0006\u0010>\u001a\u00020\u000b2\u0006\u0010?\u001a\u00020\u000b2\u0006\u0010:\u001a\u00020\u000bH\u0000¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020\tH\u0016¢\u0006\u0004\bB\u0010CJ\u000f\u0010D\u001a\u00020\u000fH\u0000¢\u0006\u0004\bD\u0010\u0011J\u000f\u0010E\u001a\u00020\u000fH\u0000¢\u0006\u0004\bE\u0010\u0011J\u0017\u0010H\u001a\u00020\u000f2\u0006\u0010G\u001a\u00020FH\u0000¢\u0006\u0004\bH\u0010IJ\u000f\u0010J\u001a\u00020\u000fH\u0000¢\u0006\u0004\bJ\u0010\u0011J\u000f\u0010K\u001a\u00020\u0014H\u0016¢\u0006\u0004\bK\u0010LJ\u0015\u0010N\u001a\u00020\u000b2\u0006\u0010M\u001a\u00020\u000b¢\u0006\u0004\bN\u0010OJ\u0015\u0010Q\u001a\u00020\u000b2\u0006\u0010P\u001a\u00020\u000b¢\u0006\u0004\bQ\u0010OJ\u0015\u0010R\u001a\u00020\u000b2\u0006\u0010M\u001a\u00020\u000b¢\u0006\u0004\bR\u0010OJ\u0015\u0010S\u001a\u00020\u000b2\u0006\u0010P\u001a\u00020\u000b¢\u0006\u0004\bS\u0010OJ\u0015\u0010T\u001a\u00020\u000b2\u0006\u0010M\u001a\u00020\u000b¢\u0006\u0004\bT\u0010OJ\u0015\u0010U\u001a\u00020\u000b2\u0006\u0010P\u001a\u00020\u000b¢\u0006\u0004\bU\u0010OJ\u0015\u0010V\u001a\u00020\u000b2\u0006\u0010M\u001a\u00020\u000b¢\u0006\u0004\bV\u0010OJ\u0015\u0010W\u001a\u00020\u000b2\u0006\u0010P\u001a\u00020\u000b¢\u0006\u0004\bW\u0010OJ\u0015\u0010[\u001a\u00020Z2\u0006\u0010Y\u001a\u00020X¢\u0006\u0004\b[\u0010\\J\u000f\u0010]\u001a\u00020\u000fH\u0000¢\u0006\u0004\b]\u0010\u0011J\u000f\u0010^\u001a\u00020\u000fH\u0000¢\u0006\u0004\b^\u0010\u0011J\u001f\u0010a\u001a\u00020\u000f2\u0006\u0010_\u001a\u00020\u000b2\u0006\u0010`\u001a\u00020\u000bH\u0000¢\u0006\u0004\ba\u0010<J\u000f\u0010b\u001a\u00020\u000fH\u0000¢\u0006\u0004\bb\u0010\u0011J\u000f\u0010c\u001a\u00020\u000fH\u0000¢\u0006\u0004\bc\u0010\u0011J!\u0010h\u001a\u00020\u000f2\u0006\u0010e\u001a\u00020d2\b\u0010g\u001a\u0004\u0018\u00010fH\u0000¢\u0006\u0004\bh\u0010iJ3\u0010q\u001a\u00020\u000f2\u0006\u0010k\u001a\u00020j2\u0006\u0010m\u001a\u00020l2\b\b\u0002\u0010o\u001a\u00020n2\b\b\u0002\u0010p\u001a\u00020\tH\u0000¢\u0006\u0004\bq\u0010rJ3\u0010t\u001a\u00020\u000f2\u0006\u0010k\u001a\u00020j2\u0006\u0010s\u001a\u00020l2\b\b\u0002\u0010o\u001a\u00020n2\b\b\u0002\u0010p\u001a\u00020\tH\u0000¢\u0006\u0004\bt\u0010rJ\u0017\u0010v\u001a\u00020\u000f2\u0006\u0010u\u001a\u00020\u0000H\u0000¢\u0006\u0004\bv\u0010\u0019J-\u0010z\u001a\u00020\u000f2\b\b\u0002\u0010w\u001a\u00020\t2\b\b\u0002\u0010x\u001a\u00020\t2\b\b\u0002\u0010y\u001a\u00020\tH\u0000¢\u0006\u0004\bz\u0010{J-\u0010|\u001a\u00020\u000f2\b\b\u0002\u0010w\u001a\u00020\t2\b\b\u0002\u0010x\u001a\u00020\t2\b\b\u0002\u0010y\u001a\u00020\tH\u0000¢\u0006\u0004\b|\u0010{J\u000f\u0010}\u001a\u00020\u000fH\u0000¢\u0006\u0004\b}\u0010\u0011J\u000f\u0010~\u001a\u00020\u000fH\u0000¢\u0006\u0004\b~\u0010\u0011J\u001b\u0010\u0081\u0001\u001a\u00020\u000f2\u0007\u0010\u0080\u0001\u001a\u00020\u007fH\u0000¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J)\u0010\u0085\u0001\u001a\u00028\u0000\"\u0005\b\u0000\u0010\u0083\u00012\r\u0010,\u001a\t\u0012\u0004\u0012\u00028\u00000\u0084\u0001H\u0080\b¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J\u001c\u0010\u0087\u0001\u001a\u00020\u000f2\b\b\u0002\u0010w\u001a\u00020\tH\u0000¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J\u001c\u0010\u0089\u0001\u001a\u00020\u000f2\b\b\u0002\u0010w\u001a\u00020\tH\u0000¢\u0006\u0006\b\u0089\u0001\u0010\u0088\u0001J\u0011\u0010\u008a\u0001\u001a\u00020\u000fH\u0000¢\u0006\u0005\b\u008a\u0001\u0010\u0011J\u001a\u0010\u008d\u0001\u001a\n\u0012\u0005\u0012\u00030\u008c\u00010\u008b\u0001H\u0016¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001J\u0011\u0010\u008f\u0001\u001a\u00020\u000fH\u0000¢\u0006\u0005\b\u008f\u0001\u0010\u0011J \u0010\u0092\u0001\u001a\u00020\t2\f\b\u0002\u0010\u0091\u0001\u001a\u0005\u0018\u00010\u0090\u0001H\u0000¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001J \u0010\u0094\u0001\u001a\u00020\t2\f\b\u0002\u0010\u0091\u0001\u001a\u0005\u0018\u00010\u0090\u0001H\u0000¢\u0006\u0006\b\u0094\u0001\u0010\u0093\u0001J\u0011\u0010\u0095\u0001\u001a\u00020\u000fH\u0000¢\u0006\u0005\b\u0095\u0001\u0010\u0011J\u0011\u0010\u0096\u0001\u001a\u00020\u000fH\u0000¢\u0006\u0005\b\u0096\u0001\u0010\u0011J\u0011\u0010\u0097\u0001\u001a\u00020\u000fH\u0000¢\u0006\u0005\b\u0097\u0001\u0010\u0011J\u001b\u0010\u0099\u0001\u001a\u00020\u000f2\t\b\u0002\u0010\u0098\u0001\u001a\u00020\t¢\u0006\u0006\b\u0099\u0001\u0010\u0088\u0001J\u000f\u0010\u009a\u0001\u001a\u00020\u000f¢\u0006\u0005\b\u009a\u0001\u0010\u0011J\u001b\u0010\u009b\u0001\u001a\u00020\u000f2\t\b\u0002\u0010\u0098\u0001\u001a\u00020\t¢\u0006\u0006\b\u009b\u0001\u0010\u0088\u0001J\u0011\u0010\u009c\u0001\u001a\u00020\u000fH\u0000¢\u0006\u0005\b\u009c\u0001\u0010\u0011J\u0011\u0010\u009d\u0001\u001a\u00020\u000fH\u0016¢\u0006\u0005\b\u009d\u0001\u0010\u0011J\u0011\u0010\u009e\u0001\u001a\u00020\u000fH\u0016¢\u0006\u0005\b\u009e\u0001\u0010\u0011J'\u0010 \u0001\u001a\u00020\u000f2\u0013\u0010,\u001a\u000f\u0012\u0005\u0012\u00030\u009f\u0001\u0012\u0004\u0012\u00020\u000f0+H\u0080\b¢\u0006\u0005\b \u0001\u0010.J&\u0010¡\u0001\u001a\u00020\u000f2\u0012\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\u007f\u0012\u0004\u0012\u00020\u000f0+H\u0080\b¢\u0006\u0005\b¡\u0001\u0010.J\u0011\u0010¢\u0001\u001a\u00020\u000fH\u0000¢\u0006\u0005\b¢\u0001\u0010\u0011J\u0011\u0010£\u0001\u001a\u00020\u000fH\u0000¢\u0006\u0005\b£\u0001\u0010\u0011J\u0011\u0010¤\u0001\u001a\u00020\u000fH\u0016¢\u0006\u0005\b¤\u0001\u0010\u0011J\u0011\u0010¥\u0001\u001a\u00020\u000fH\u0016¢\u0006\u0005\b¥\u0001\u0010\u0011J\u000f\u0010Y\u001a\u00020\u000fH\u0016¢\u0006\u0004\bY\u0010\u0011R\u0016\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¦\u0001\u0010§\u0001R(\u0010\f\u001a\u00020\u000b8\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\b¨\u0001\u0010\u008a\u0001\u001a\u0006\b§\u0001\u0010©\u0001\"\u0006\bª\u0001\u0010«\u0001R(\u0010¯\u0001\u001a\u00020\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\b¬\u0001\u0010§\u0001\u001a\u0005\b\u00ad\u0001\u0010C\"\u0006\b®\u0001\u0010\u0088\u0001R)\u0010¶\u0001\u001a\u00030°\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\b±\u0001\u0010h\u001a\u0006\b²\u0001\u0010³\u0001\"\u0006\b´\u0001\u0010µ\u0001R'\u0010¹\u0001\u001a\u00020\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0005\bY\u0010§\u0001\u001a\u0005\b·\u0001\u0010C\"\u0006\b¸\u0001\u0010\u0088\u0001R(\u0010½\u0001\u001a\u00020\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\bº\u0001\u0010§\u0001\u001a\u0005\b»\u0001\u0010C\"\u0006\b¼\u0001\u0010\u0088\u0001R(\u0010Á\u0001\u001a\u00020\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\b¾\u0001\u0010§\u0001\u001a\u0005\b¿\u0001\u0010C\"\u0006\bÀ\u0001\u0010\u0088\u0001R)\u0010Ã\u0001\u001a\u00020\u000b8\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\bÂ\u0001\u0010\u008a\u0001\u001a\u0006\bÂ\u0001\u0010©\u0001\"\u0006\b¾\u0001\u0010«\u0001R(\u0010Æ\u0001\u001a\u00020\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\b¥\u0001\u0010§\u0001\u001a\u0005\bÄ\u0001\u0010C\"\u0006\bÅ\u0001\u0010\u0088\u0001R5\u0010Ì\u0001\u001a\u0004\u0018\u00010\u00002\t\u0010Ç\u0001\u001a\u0004\u0018\u00010\u00008\u0000@BX\u0080\u000e¢\u0006\u0017\n\u0006\b\u009d\u0001\u0010È\u0001\u001a\u0006\bÉ\u0001\u0010Ê\u0001\"\u0005\bË\u0001\u0010\u0019R\u0019\u0010Î\u0001\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÍ\u0001\u0010\u008a\u0001R\u001e\u0010Ò\u0001\u001a\t\u0012\u0004\u0012\u00020\u00000Ï\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÐ\u0001\u0010Ñ\u0001R!\u0010Õ\u0001\u001a\u000b\u0012\u0004\u0012\u00020\u0000\u0018\u00010Ó\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b4\u0010Ô\u0001R\u0019\u0010×\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÖ\u0001\u0010§\u0001R\u001b\u0010Ù\u0001\u001a\u0004\u0018\u00010\u00008\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bØ\u0001\u0010È\u0001R-\u0010G\u001a\u0004\u0018\u00010F2\t\u0010Ú\u0001\u001a\u0004\u0018\u00010F8\u0000@BX\u0080\u000e¢\u0006\u0010\n\u0006\bÛ\u0001\u0010Ü\u0001\u001a\u0006\bÝ\u0001\u0010Þ\u0001R3\u0010æ\u0001\u001a\f\u0018\u00010ß\u0001j\u0005\u0018\u0001`à\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b¤\u0001\u0010á\u0001\u001a\u0006\bâ\u0001\u0010ã\u0001\"\u0006\bä\u0001\u0010å\u0001R(\u0010\u001d\u001a\u00020\u000b8\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u009e\u0001\u0010\u008a\u0001\u001a\u0006\bç\u0001\u0010©\u0001\"\u0006\bè\u0001\u0010«\u0001R\u0019\u0010ê\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bé\u0001\u0010§\u0001R(\u0010î\u0001\u001a\u00020\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\bë\u0001\u0010§\u0001\u001a\u0005\bì\u0001\u0010C\"\u0006\bí\u0001\u0010\u0088\u0001R\u001b\u0010ñ\u0001\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bï\u0001\u0010ð\u0001R\u0019\u0010ó\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bò\u0001\u0010§\u0001R\u001e\u0010õ\u0001\u001a\t\u0012\u0004\u0012\u00020\u00000Ó\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bô\u0001\u0010Ô\u0001R\u0018\u0010ö\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b_\u0010§\u0001R3\u0010û\u0001\u001a\u00030÷\u00012\b\u0010Ú\u0001\u001a\u00030÷\u00018\u0016@VX\u0096\u000e¢\u0006\u0017\n\u0005\b`\u0010ø\u0001\u001a\u0006\bé\u0001\u0010ù\u0001\"\u0006\bÍ\u0001\u0010ú\u0001R\u001b\u0010þ\u0001\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bü\u0001\u0010ý\u0001R3\u0010\u0083\u0002\u001a\u00030ÿ\u00012\b\u0010Ú\u0001\u001a\u00030ÿ\u00018\u0016@VX\u0096\u000e¢\u0006\u0017\n\u0005\b&\u0010\u0080\u0002\u001a\u0006\b¦\u0001\u0010\u0081\u0002\"\u0006\bº\u0001\u0010\u0082\u0002R3\u0010\u0089\u0002\u001a\u00030\u0084\u00022\b\u0010Ú\u0001\u001a\u00030\u0084\u00028\u0016@VX\u0096\u000e¢\u0006\u0017\n\u0005\bH\u0010\u0085\u0002\u001a\u0006\b\u0086\u0002\u0010\u0087\u0002\"\u0006\b±\u0001\u0010\u0088\u0002R3\u0010\u008e\u0002\u001a\u00030\u008a\u00022\b\u0010Ú\u0001\u001a\u00030\u008a\u00028\u0016@VX\u0096\u000e¢\u0006\u0017\n\u0005\b\u001b\u0010\u008b\u0002\u001a\u0006\b¬\u0001\u0010\u008c\u0002\"\u0006\bÛ\u0001\u0010\u008d\u0002R4\u0010\u0093\u0002\u001a\u00030\u008f\u00022\b\u0010Ú\u0001\u001a\u00030\u008f\u00028\u0016@VX\u0096\u000e¢\u0006\u0018\n\u0006\b¢\u0001\u0010\u0090\u0002\u001a\u0006\bØ\u0001\u0010\u0091\u0002\"\u0006\bÖ\u0001\u0010\u0092\u0002R)\u0010\u009a\u0002\u001a\u00030\u0094\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\b)\u0010\u0095\u0002\u001a\u0006\b\u0096\u0002\u0010\u0097\u0002\"\u0006\b\u0098\u0002\u0010\u0099\u0002R\u0019\u0010\u009b\u0002\u001a\u00030\u0094\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u001e\u0010\u0095\u0002R/\u0010\u009f\u0002\u001a\u00020\t8\u0000@\u0000X\u0081\u000e¢\u0006\u001e\n\u0006\b\u009c\u0002\u0010§\u0001\u0012\u0005\b\u0083\u0001\u0010\u0011\u001a\u0005\b\u009d\u0002\u0010C\"\u0006\b\u009e\u0002\u0010\u0088\u0001R\u001f\u0010¤\u0002\u001a\u00030 \u00028\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\bJ\u0010¡\u0002\u001a\u0006\b¢\u0002\u0010£\u0002R \u0010©\u0002\u001a\u00030¥\u00028\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u008a\u0001\u0010¦\u0002\u001a\u0006\b§\u0002\u0010¨\u0002R+\u0010°\u0002\u001a\u0005\u0018\u00010ª\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\b-\u0010«\u0002\u001a\u0006\b¬\u0002\u0010\u00ad\u0002\"\u0006\b®\u0002\u0010¯\u0002R\u001a\u0010²\u0002\u001a\u0004\u0018\u00010\u007f8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b0\u0010±\u0002R(\u0010¶\u0002\u001a\u00020\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\b³\u0002\u0010§\u0001\u001a\u0005\b´\u0002\u0010C\"\u0006\bµ\u0002\u0010\u0088\u0001R\u0019\u0010¹\u0002\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b·\u0002\u0010¸\u0002R\u001b\u0010»\u0002\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bº\u0002\u0010¸\u0002R6\u0010À\u0002\u001a\u0010\u0012\u0004\u0012\u00020F\u0012\u0004\u0012\u00020\u000f\u0018\u00010+8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\b§\u0001\u0010¼\u0002\u001a\u0006\b½\u0002\u0010¾\u0002\"\u0005\b¿\u0002\u0010.R6\u0010Ä\u0002\u001a\u0010\u0012\u0004\u0012\u00020F\u0012\u0004\u0012\u00020\u000f\u0018\u00010+8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\bÁ\u0002\u0010¼\u0002\u001a\u0006\bÂ\u0002\u0010¾\u0002\"\u0005\bÃ\u0002\u0010.R(\u0010Ç\u0002\u001a\u00020\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\bÄ\u0001\u0010§\u0001\u001a\u0005\bÅ\u0002\u0010C\"\u0006\bÆ\u0002\u0010\u0088\u0001R1\u0010Ê\u0002\u001a\u00020\u000b2\u0007\u0010Ú\u0001\u001a\u00020\u000b8\u0006@FX\u0086\u000e¢\u0006\u0017\n\u0005\bb\u0010\u008a\u0001\u001a\u0006\bÈ\u0002\u0010©\u0001\"\u0006\bÉ\u0002\u0010«\u0001R)\u0010Ì\u0002\u001a\u00020\t2\u0007\u0010Ú\u0001\u001a\u00020\t8\u0016@RX\u0096\u000e¢\u0006\u000f\n\u0006\bÃ\u0002\u0010§\u0001\u001a\u0005\bË\u0002\u0010CR%\u0010Ð\u0002\u001a\t\u0012\u0004\u0012\u00020\u00000Ó\u00018@X\u0081\u0004¢\u0006\u000f\u0012\u0005\bÏ\u0002\u0010\u0011\u001a\u0006\bÍ\u0002\u0010Î\u0002R\u001a\u0010Ô\u0002\u001a\u0005\u0018\u00010Ñ\u00028BX\u0082\u0004¢\u0006\b\u001a\u0006\bÒ\u0002\u0010Ó\u0002R\u0018\u0010Ø\u0002\u001a\u00030Õ\u00028BX\u0082\u0004¢\u0006\b\u001a\u0006\bÖ\u0002\u0010×\u0002R\u0016\u0010Û\u0002\u001a\u0004\u0018\u00010\t8F¢\u0006\b\u001a\u0006\bÙ\u0002\u0010Ú\u0002R\u001e\u0010Ý\u0002\u001a\t\u0012\u0004\u0012\u00020\u00000\u008b\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\bÜ\u0002\u0010\u008e\u0001R\u001f\u0010à\u0002\u001a\n\u0012\u0005\u0012\u00030Þ\u00020\u008b\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\bß\u0002\u0010\u008e\u0001R\u001f\u0010â\u0002\u001a\n\u0012\u0005\u0012\u00030Þ\u00020\u008b\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\bá\u0002\u0010\u008e\u0001R\u001e\u0010ä\u0002\u001a\t\u0012\u0004\u0012\u00020\u00000Ó\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\bã\u0002\u0010Î\u0002R\u001e\u0010æ\u0002\u001a\t\u0012\u0004\u0012\u00020\u00000\u008b\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\bå\u0002\u0010\u008e\u0001R\u0019\u0010è\u0002\u001a\u0004\u0018\u00010\u00008@X\u0080\u0004¢\u0006\b\u001a\u0006\bç\u0002\u0010Ê\u0001R\u0016\u0010é\u0002\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bü\u0001\u0010CR\u0018\u0010ì\u0002\u001a\u00030ê\u00028@X\u0080\u0004¢\u0006\b\u001a\u0006\bÁ\u0002\u0010ë\u0002R\u001a\u0010ð\u0002\u001a\u0005\u0018\u00010í\u00028@X\u0080\u0004¢\u0006\b\u001a\u0006\bî\u0002\u0010ï\u0002R\u0018\u0010ô\u0002\u001a\u00030ñ\u00028@X\u0080\u0004¢\u0006\b\u001a\u0006\bò\u0002\u0010ó\u0002R\u0018\u0010ö\u0002\u001a\u0004\u0018\u00010\u001a8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bõ\u0002\u0010\u001cR\u0016\u0010ø\u0002\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b÷\u0002\u0010CR\u0016\u0010ú\u0002\u001a\u00020\t8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\bù\u0002\u0010CR\u0016\u0010P\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\b\u001a\u0006\bû\u0002\u0010©\u0001R\u0016\u0010M\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\b\u001a\u0006\bü\u0002\u0010©\u0001R\u0016\u0010ý\u0002\u001a\u00020\t8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b³\u0002\u0010CR\u0018\u0010\u0081\u0003\u001a\u00030þ\u00028@X\u0080\u0004¢\u0006\b\u001a\u0006\bÿ\u0002\u0010\u0080\u0003R\u0016\u0010\u0083\u0003\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0082\u0003\u0010CR\u0013\u0010\u0085\u0003\u001a\u00020\t8F¢\u0006\u0007\u001a\u0005\b\u0084\u0003\u0010CR\u0017\u0010\u0087\u0003\u001a\u00020\u000b8@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u0086\u0003\u0010©\u0001R\u0018\u0010\u0089\u0003\u001a\u00030\u0094\u00028@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u0088\u0003\u0010\u0097\u0002R\u0018\u0010\u008b\u0003\u001a\u00030\u0094\u00028@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u008a\u0003\u0010\u0097\u0002R\u0017\u0010\u008e\u0003\u001a\u00020\u007f8@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u008c\u0003\u0010\u008d\u0003R\u0017\u0010\u0090\u0003\u001a\u00020\u007f8@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u008f\u0003\u0010\u008d\u0003R\u0019\u0010\u0092\u0003\u001a\u0004\u0018\u00010\u007f8@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u0091\u0003\u0010\u008d\u0003R\u0016\u0010\u0094\u0003\u001a\u00020\t8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b\u0093\u0003\u0010CR(\u0010%\u001a\u00020$2\u0007\u0010Ú\u0001\u001a\u00020$8V@VX\u0096\u000e¢\u0006\u000f\u001a\u0006\b¨\u0001\u0010\u0095\u0003\"\u0005\bÐ\u0001\u0010'R\u0018\u0010\u0098\u0003\u001a\u00030\u0096\u00038VX\u0096\u0004¢\u0006\b\u001a\u0006\b·\u0002\u0010\u0097\u0003R\u0016\u0010\u009a\u0003\u001a\u00020\t8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b\u0099\u0003\u0010CR\u0016\u0010\u009c\u0003\u001a\u00020\t8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b\u009b\u0003\u0010CR\u0016\u0010\u009e\u0003\u001a\u00020\t8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b\u009d\u0003\u0010CR\u0016\u0010 \u0003\u001a\u00020\t8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b\u009f\u0003\u0010CR\u0019\u0010¢\u0003\u001a\u0004\u0018\u00010\u00058VX\u0096\u0004¢\u0006\b\u001a\u0006\bº\u0002\u0010¡\u0003R\u001e\u0010¤\u0003\u001a\t\u0012\u0004\u0012\u00020\u00050\u008b\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b£\u0003\u0010\u008e\u0001¨\u0006¥\u0003"}, d2 = {"Landroidx/compose/ui/node/l0;", "Landroidx/compose/runtime/c0;", "Landroidx/compose/ui/layout/a3;", "Landroidx/compose/ui/node/a2;", "Landroidx/compose/ui/layout/q0;", "Landroidx/compose/ui/semantics/u;", "Landroidx/compose/ui/node/g;", "Landroidx/compose/ui/node/b0;", "Landroidx/compose/ui/node/z1$b;", "", "isVirtual", "", "semanticsId", "<init>", "(ZI)V", "", "L1", "()V", "l1", "instance", "", "K", "(Landroidx/compose/ui/node/l0;)Ljava/lang/String;", "child", "G1", "(Landroidx/compose/ui/node/l0;)V", "Landroidx/compose/ui/semantics/s;", "C", "()Landroidx/compose/ui/semantics/s;", "depth", "F", "(I)Ljava/lang/String;", "Landroidx/compose/ui/node/c0;", "G0", "()Landroidx/compose/ui/node/c0;", "I1", "Landroidx/compose/ui/g0;", "modifier", "A", "(Landroidx/compose/ui/g0;)V", "b2", "E", "x2", "Lkotlin/Function1;", "block", "L", "(Lkotlin/jvm/functions/Function1;)V", "Lkotlin/Function2;", "M", "(Lkotlin/jvm/functions/Function2;)V", "Landroid/view/View;", "Landroidx/compose/ui/viewinterop/InteropView;", "m", "()Landroid/view/View;", "index", "Z0", "(ILandroidx/compose/ui/node/l0;)V", "J1", "count", "P1", "(II)V", "O1", "from", "to", "F1", "(III)V", "z0", "()Z", "R1", "i1", "Landroidx/compose/ui/node/z1;", "owner", "B", "(Landroidx/compose/ui/node/z1;)V", "H", "toString", "()Ljava/lang/String;", "height", "E1", "(I)I", "width", "D1", "A1", "z1", "C1", "B1", "y1", "x1", "", "e", "", "d2", "(Ljava/lang/Throwable;)Ljava/lang/Void;", "c1", "h1", "x", "y", "K1", "Q1", "s1", "Landroidx/compose/ui/graphics/z1;", "canvas", "Landroidx/compose/ui/graphics/layer/c;", "graphicsLayer", "J", "(Landroidx/compose/ui/graphics/z1;Landroidx/compose/ui/graphics/layer/c;)V", "Lo0/g;", "pointerPosition", "Landroidx/compose/ui/node/w;", "hitTestResult", "Landroidx/compose/ui/input/pointer/t0;", "pointerType", "isInLayer", "U0", "(JLandroidx/compose/ui/node/w;IZ)V", "hitSemanticsEntities", "W0", "it", "a2", "forceRequest", "scheduleMeasureAndLayout", "invalidateIntrinsics", "Y1", "(ZZZ)V", "U1", "f1", "g1", "Landroidx/compose/ui/node/m1;", "coordinator", "H1", "(Landroidx/compose/ui/node/m1;)V", "T", "Lkotlin/Function0;", "Y0", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "W1", "(Z)V", "S1", "I", "", "Landroidx/compose/ui/layout/l1;", "a0", "()Ljava/util/List;", "d1", "Landroidx/compose/ui/unit/c;", "constraints", "q1", "(Landroidx/compose/ui/unit/c;)Z", "M1", "t1", "w1", "u1", "isRootOfInvalidation", "j1", "e1", "a1", "v1", "j", "r", "Landroidx/compose/ui/node/h0;", "N", "O", "D", "c2", "q", "i", "a", "Z", "b", "()I", "t2", "(I)V", "c", "h0", "i2", "hasPositionalLayerTransformationsInOffsetFromRoot", "Landroidx/compose/ui/unit/r;", "d", "I0", "()J", "q2", "(J)V", "outerToInnerOffset", "J0", "r2", "outerToInnerOffsetDirty", "f", "N0", "s2", "rectInParentDirty", "g", "P", "e2", "addedToRectList", "h", "compositeKeyHash", "p1", "w2", "isVirtualLookaheadRoot", "newRoot", "Landroidx/compose/ui/node/l0;", "t0", "()Landroidx/compose/ui/node/l0;", "m2", "lookaheadRoot", "k", "virtualChildrenCount", "Landroidx/compose/ui/node/i1;", "l", "Landroidx/compose/ui/node/i1;", "_foldedChildren", "Landroidx/compose/runtime/collection/d;", "Landroidx/compose/runtime/collection/d;", "_unfoldedChildren", "n", "unfoldedVirtualChildrenListDirty", "o", "_foldedParent", "value", "p", "Landroidx/compose/ui/node/z1;", "K0", "()Landroidx/compose/ui/node/z1;", "Landroidx/compose/ui/viewinterop/AndroidViewHolder;", "Landroidx/compose/ui/viewinterop/InteropViewFactoryHolder;", "Landroidx/compose/ui/viewinterop/AndroidViewHolder;", "l0", "()Landroidx/compose/ui/viewinterop/AndroidViewHolder;", "k2", "(Landroidx/compose/ui/viewinterop/AndroidViewHolder;)V", "interopViewFactoryHolder", "d0", "g2", "s", "ignoreRemeasureRequests", "t", "o1", "u2", "isSemanticsInvalidated", "u", "Landroidx/compose/ui/semantics/s;", "_semanticsConfiguration", "v", "isCurrentlyCalculatingSemanticsConfiguration", "w", "_zSortedChildren", "zSortedChildrenInvalidated", "Landroidx/compose/ui/layout/f1;", "Landroidx/compose/ui/layout/f1;", "()Landroidx/compose/ui/layout/f1;", "(Landroidx/compose/ui/layout/f1;)V", "measurePolicy", "z", "Landroidx/compose/ui/node/c0;", "intrinsicsPolicy", "Landroidx/compose/ui/unit/e;", "Landroidx/compose/ui/unit/e;", "()Landroidx/compose/ui/unit/e;", "(Landroidx/compose/ui/unit/e;)V", "density", "Landroidx/compose/ui/unit/x;", "Landroidx/compose/ui/unit/x;", "getLayoutDirection", "()Landroidx/compose/ui/unit/x;", "(Landroidx/compose/ui/unit/x;)V", "layoutDirection", "Landroidx/compose/ui/platform/l5;", "Landroidx/compose/ui/platform/l5;", "()Landroidx/compose/ui/platform/l5;", "(Landroidx/compose/ui/platform/l5;)V", "viewConfiguration", "Landroidx/compose/runtime/z0;", "Landroidx/compose/runtime/z0;", "()Landroidx/compose/runtime/z0;", "(Landroidx/compose/runtime/z0;)V", "compositionLocalMap", "Landroidx/compose/ui/node/l0$g;", "Landroidx/compose/ui/node/l0$g;", "m0", "()Landroidx/compose/ui/node/l0$g;", "l2", "(Landroidx/compose/ui/node/l0$g;)V", "intrinsicsUsageByParent", "previousIntrinsicsUsageByParent", "G", "S", "f2", "canMultiMeasure", "Landroidx/compose/ui/node/k1;", "Landroidx/compose/ui/node/k1;", "D0", "()Landroidx/compose/ui/node/k1;", "nodes", "Landroidx/compose/ui/node/q0;", "Landroidx/compose/ui/node/q0;", "n0", "()Landroidx/compose/ui/node/q0;", "layoutDelegate", "Landroidx/compose/ui/layout/x0;", "Landroidx/compose/ui/layout/x0;", "O0", "()Landroidx/compose/ui/layout/x0;", "v2", "(Landroidx/compose/ui/layout/x0;)V", "subcompositionsState", "Landroidx/compose/ui/node/m1;", "_innerLayerCoordinator", "Q", "k0", "j2", "innerLayerCoordinatorIsDirty", "X", "Landroidx/compose/ui/g0;", "_modifier", "Y", "pendingModifier", "Lkotlin/jvm/functions/Function1;", "E0", "()Lkotlin/jvm/functions/Function1;", "o2", "onAttach", "p0", "F0", "p2", "onDetach", "C0", "n2", "needsOnGloballyPositionedDispatch", "f0", "h2", "globallyPositionedObservers", "c0", "isDeactivated", "R0", "()Landroidx/compose/runtime/collection/d;", "S0", "zSortedChildren", "Landroidx/compose/runtime/tooling/l;", "P0", "()Landroidx/compose/runtime/tooling/l;", "traceContext", "", "Q0", "()F", "zIndex", "n1", "()Ljava/lang/Boolean;", "isPlacedInLookahead", "e0", "foldedChildren", "Landroidx/compose/ui/layout/e1;", "V", "childMeasurables", "U", "childLookaheadMeasurables", "T0", "_children", "W", "children", "L0", "parent", "isAttached", "Landroidx/compose/ui/node/l0$e;", "()Landroidx/compose/ui/node/l0$e;", "layoutState", "Landroidx/compose/ui/node/x0;", "s0", "()Landroidx/compose/ui/node/x0;", "lookaheadPassDelegate", "Landroidx/compose/ui/node/b1;", "v0", "()Landroidx/compose/ui/node/b1;", "measurePassDelegate", "x0", "semanticsConfiguration", "E3", "isValidOwnerScope", "g0", "hasFixedInnerContentConstraints", "getWidth", "getHeight", "alignmentLinesRequired", "Landroidx/compose/ui/node/n0;", "u0", "()Landroidx/compose/ui/node/n0;", "mDrawScope", "b0", "isPlaced", "m1", "isPlacedByParent", "M0", "placeOrder", "A0", "measuredByParent", "B0", "measuredByParentInLookahead", "i0", "()Landroidx/compose/ui/node/m1;", "innerCoordinator", "H0", "outerCoordinator", "j0", "innerLayerCoordinator", "R", "applyingModifierOnAttach", "()Landroidx/compose/ui/g0;", "Landroidx/compose/ui/layout/j0;", "()Landroidx/compose/ui/layout/j0;", "coordinates", "w0", "measurePending", "o0", "layoutPending", "r0", "lookaheadMeasurePending", "q0", "lookaheadLayoutPending", "()Landroidx/compose/ui/semantics/u;", "parentInfo", "y0", "childrenInfo", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nLayoutNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LayoutNode.kt\nandroidx/compose/ui/node/LayoutNode\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 MutableVectorWithMutationTracking.kt\nandroidx/compose/ui/node/MutableVectorWithMutationTracking\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 6 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 7 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 8 OwnerSnapshotObserver.kt\nandroidx/compose/ui/node/OwnerSnapshotObserver\n+ 9 NodeChain.kt\nandroidx/compose/ui/node/NodeChain\n+ 10 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 11 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 12 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n+ 13 LayoutNode.kt\nandroidx/compose/ui/node/LayoutNodeKt\n+ 14 NodeCoordinator.kt\nandroidx/compose/ui/node/NodeCoordinator\n*L\n1#1,1611:1\n1387#1,7:1618\n1387#1,7:1707\n1227#1,2:1714\n1229#1,2:1725\n213#1:1729\n213#1:1915\n1377#1,7:2000\n213#1:2234\n213#1:2243\n213#1:2252\n1387#1,7:2266\n1107#2:1612\n1085#2,2:1613\n1107#2:1615\n1085#2,2:1616\n1107#2:1626\n1085#2,2:1627\n1107#2:1789\n1085#2,2:1790\n1107#2:1858\n1085#2,2:1859\n1107#2:1970\n1085#2,2:1971\n1107#2:2046\n1085#2,2:2047\n1107#2:2131\n1085#2,2:2132\n1107#2:2203\n1085#2,2:2204\n48#3:1625\n46#3:1630\n50#3:1664\n30#3:1666\n50#3:1667\n46#3:1669\n46#3:1692\n46#3:1716\n1#4:1629\n424#5,5:1631\n144#5:1636\n429#5,3:1637\n424#5,8:1640\n436#5,8:1648\n472#5:1665\n472#5:1668\n424#5,8:1670\n424#5,8:1693\n424#5,8:1717\n144#5:1728\n424#5,8:1730\n424#5,8:1916\n424#5,8:2076\n424#5,8:2084\n424#5,8:2161\n424#5,8:2235\n424#5,8:2244\n424#5,8:2253\n57#6,4:1656\n103#6,4:1660\n57#6,4:1683\n57#6,4:1687\n78#6,5:1702\n78#6,5:1888\n103#6,4:1893\n103#6,4:1897\n57#6,4:1911\n103#6,4:2261\n91#7:1678\n115#7:1691\n91#7:1701\n91#7:1727\n95#7:1750\n139#7:1819\n95#7:1901\n119#7:1902\n95#7:1903\n119#7:1904\n115#7:1905\n111#7:1924\n111#7:1943\n83#7:2007\n83#7:2092\n163#7:2169\n91#7:2265\n125#8:1679\n138#8,2:1680\n126#8:1682\n654#9,6:1738\n654#9,6:1744\n633#9,6:1751\n654#9,3:1757\n639#9,2:1760\n642#9,2:1812\n657#9,3:1814\n644#9:1817\n634#9:1818\n633#9,6:1820\n654#9,3:1826\n639#9,2:1829\n642#9,2:1881\n657#9,3:1883\n644#9:1886\n634#9:1887\n633#9,6:1925\n654#9,3:1931\n639#9,2:1934\n642#9,2:1993\n657#9,3:1995\n644#9:1998\n634#9:1999\n633#9,6:2008\n654#9,3:2014\n639#9,2:2017\n642#9,2:2069\n657#9,3:2071\n644#9:2074\n634#9:2075\n633#9,6:2093\n654#9,3:2099\n639#9,2:2102\n642#9,2:2154\n657#9,3:2156\n644#9:2159\n634#9:2160\n573#10:1762\n586#10,12:1763\n602#10,2:1776\n604#10,8:1781\n612#10,9:1792\n621#10,8:1804\n573#10:1831\n586#10,12:1832\n602#10,2:1845\n604#10,8:1850\n612#10,9:1861\n621#10,8:1873\n573#10:1936\n586#10,6:1937\n592#10,3:1944\n589#10,9:1947\n602#10,2:1957\n604#10,8:1962\n612#10,9:1973\n621#10,8:1985\n573#10:2019\n586#10,12:2020\n602#10,2:2033\n604#10,8:2038\n612#10,9:2049\n621#10,8:2061\n573#10:2104\n586#10,12:2105\n602#10,2:2118\n604#10,8:2123\n612#10,9:2134\n621#10,8:2146\n573#10:2176\n586#10,12:2177\n602#10,2:2190\n604#10,8:2195\n612#10,9:2206\n621#10,8:2218\n247#11:1775\n247#11:1844\n247#11:1956\n247#11:2032\n247#11:2117\n247#11:2189\n240#12,3:1778\n243#12,3:1801\n240#12,3:1847\n243#12,3:1870\n240#12,3:1959\n243#12,3:1982\n240#12,3:2035\n243#12,3:2058\n240#12,3:2120\n243#12,3:2143\n240#12,3:2192\n243#12,3:2215\n1591#13,5:1906\n125#14:2170\n114#14,5:2171\n119#14,8:2226\n*S KotlinDebug\n*F\n+ 1 LayoutNode.kt\nandroidx/compose/ui/node/LayoutNode\n*L\n126#1:1618,7\n582#1:1707,7\n586#1:1714,2\n586#1:1725,2\n664#1:1729\n1203#1:1915\n1266#1:2000,7\n1409#1:2234\n1430#1:2243\n1442#1:2252\n1505#1:2266,7\n145#1:1612\n145#1:1613,2\n613#1:1615\n613#1:1616,2\n159#1:1626\n159#1:1627,2\n766#1:1789\n766#1:1790,2\n776#1:1858\n776#1:1859,2\n1253#1:1970\n1253#1:1971,2\n1335#1:2046\n1335#1:2047,2\n1349#1:2131\n1349#1:2132,2\n1372#1:2203\n1372#1:2204,2\n149#1:1625\n161#1:1630\n348#1:1664\n358#1:1666\n359#1:1667\n384#1:1669\n544#1:1692\n586#1:1716\n161#1:1631,5\n163#1:1636\n161#1:1637,3\n213#1:1640,8\n216#1:1648,8\n348#1:1665\n359#1:1668\n384#1:1670,8\n544#1:1693,8\n586#1:1717,8\n628#1:1728\n664#1:1730,8\n1203#1:1916,8\n1337#1:2076,8\n1342#1:2084,8\n1350#1:2161,8\n1409#1:2235,8\n1430#1:2244,8\n1442#1:2253,8\n297#1:1656,4\n344#1:1660,4\n498#1:1683,4\n501#1:1687,4\n570#1:1702,5\n906#1:1888,5\n938#1:1893,4\n941#1:1897,4\n1140#1:1911,4\n1460#1:2261,4\n463#1:1678\n536#1:1691\n556#1:1701\n601#1:1727\n766#1:1750\n776#1:1819\n953#1:1901\n954#1:1902\n957#1:1903\n958#1:1904\n960#1:1905\n1253#1:1924\n1254#1:1943\n1335#1:2007\n1349#1:2092\n1372#1:2169\n1478#1:2265\n475#1:1679\n475#1:1680,2\n475#1:1682\n746#1:1738,6\n757#1:1744,6\n766#1:1751,6\n766#1:1757,3\n766#1:1760,2\n766#1:1812,2\n766#1:1814,3\n766#1:1817\n766#1:1818\n776#1:1820,6\n776#1:1826,3\n776#1:1829,2\n776#1:1881,2\n776#1:1883,3\n776#1:1886\n776#1:1887\n1253#1:1925,6\n1253#1:1931,3\n1253#1:1934,2\n1253#1:1993,2\n1253#1:1995,3\n1253#1:1998\n1253#1:1999\n1335#1:2008,6\n1335#1:2014,3\n1335#1:2017,2\n1335#1:2069,2\n1335#1:2071,3\n1335#1:2074\n1335#1:2075\n1349#1:2093,6\n1349#1:2099,3\n1349#1:2102,2\n1349#1:2154,2\n1349#1:2156,3\n1349#1:2159\n1349#1:2160\n766#1:1762\n766#1:1763,12\n766#1:1776,2\n766#1:1781,8\n766#1:1792,9\n766#1:1804,8\n776#1:1831\n776#1:1832,12\n776#1:1845,2\n776#1:1850,8\n776#1:1861,9\n776#1:1873,8\n1253#1:1936\n1253#1:1937,6\n1253#1:1944,3\n1253#1:1947,9\n1253#1:1957,2\n1253#1:1962,8\n1253#1:1973,9\n1253#1:1985,8\n1335#1:2019\n1335#1:2020,12\n1335#1:2033,2\n1335#1:2038,8\n1335#1:2049,9\n1335#1:2061,8\n1349#1:2104\n1349#1:2105,12\n1349#1:2118,2\n1349#1:2123,8\n1349#1:2134,9\n1349#1:2146,8\n1372#1:2176\n1372#1:2177,12\n1372#1:2190,2\n1372#1:2195,8\n1372#1:2206,9\n1372#1:2218,8\n766#1:1775\n776#1:1844\n1253#1:1956\n1335#1:2032\n1349#1:2117\n1372#1:2189\n766#1:1778,3\n766#1:1801,3\n776#1:1847,3\n776#1:1870,3\n1253#1:1959,3\n1253#1:1982,3\n1335#1:2035,3\n1335#1:2058,3\n1349#1:2120,3\n1349#1:2143,3\n1372#1:2192,3\n1372#1:2215,3\n1043#1:1906,5\n1372#1:2170\n1372#1:2171,5\n1372#1:2226,8\n*E\n"})
public final class l0 implements androidx.compose.runtime.c0, a3, a2, androidx.compose.ui.layout.q0, androidx.compose.ui.semantics.u, androidx.compose.ui.node.g, b0, z1.b {

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    public static final int f34639x2 = 8;

    /* JADX INFO: renamed from: z2, reason: collision with root package name */
    public static final int f34641z2 = Integer.MAX_VALUE;

    @qd.l
    private androidx.compose.ui.unit.e A;

    @qd.l
    private androidx.compose.ui.unit.x B;

    @qd.l
    private l5 C;

    @qd.l
    private androidx.compose.runtime.z0 D;

    @qd.l
    private g E;

    @qd.l
    private g F;
    private boolean G;

    @qd.l
    private final k1 H;

    @qd.l
    private final q0 I;

    @qd.m
    private androidx.compose.ui.layout.x0 L;

    @qd.m
    private m1 M;
    private boolean Q;
    private int Q1;

    @qd.l
    private androidx.compose.ui.g0 X;

    @qd.m
    private androidx.compose.ui.g0 Y;

    @qd.m
    private Function1<? super z1, Unit> Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f34642a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f34643b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f34644c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f34645d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f34646e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f34647f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f34648g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f34649h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f34650i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.m
    private l0 f34651j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f34652k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private final i1<l0> f34653l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.m
    private androidx.compose.runtime.collection.d<l0> f34654m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f34655n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.m
    private l0 f34656o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.m
    private z1 f34657p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    @qd.m
    private Function1<? super z1, Unit> f34658p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private boolean f34659p1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    private boolean f34660p2;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.m
    private AndroidViewHolder f34661q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f34662r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f34663s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f34664t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.semantics.s f34665u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f34666v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.collection.d<l0> f34667w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f34668x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @qd.l
    private androidx.compose.ui.layout.f1 f34669y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @qd.m
    private c0 f34670z;

    /* JADX INFO: renamed from: w2, reason: collision with root package name */
    @qd.l
    public static final d f34638w2 = new d();

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    @qd.l
    private static final f f34640y2 = new c();

    @qd.l
    private static final Function0<l0> A2 = a.f34671b;

    @qd.l
    private static final l5 B2 = new b();

    @qd.l
    private static final Comparator<l0> C2 = new k0();

    /* JADX INFO: compiled from: LayoutNode.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/node/l0;", "d", "()Landroidx/compose/ui/node/l0;"}, k = 3, mv = {2, 1, 0})
    static final class a extends Lambda implements Function0<l0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f34671b = new a(0);

        a() {
            super(0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final l0 invoke() {
            return new l0(false, 0 == true ? 1 : 0, 3, null);
        }
    }

    /* JADX INFO: compiled from: LayoutNode.kt */
    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0004R\u0014\u0010\r\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0004¨\u0006\u0011"}, d2 = {"androidx/compose/ui/node/l0$b", "Landroidx/compose/ui/platform/l5;", "", "j", "()J", "longPressTimeoutMillis", "i", "doubleTapTimeoutMillis", "a", "doubleTapMinTimeMillis", "", "g", "()F", "touchSlop", "Landroidx/compose/ui/unit/m;", "l", "minimumTouchTargetSize", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements l5 {
        b() {
        }

        @Override // androidx.compose.ui.platform.l5
        public long a() {
            return 40L;
        }

        @Override // androidx.compose.ui.platform.l5
        public float g() {
            return 16.0f;
        }

        @Override // androidx.compose.ui.platform.l5
        public long i() {
            return 300L;
        }

        @Override // androidx.compose.ui.platform.l5
        public long j() {
            return 400L;
        }

        @Override // androidx.compose.ui.platform.l5
        public long l() {
            androidx.compose.ui.unit.m.f37250b.getClass();
            return androidx.compose.ui.unit.m.f37251c;
        }
    }

    /* JADX INFO: compiled from: LayoutNode.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J)\u0010\t\u001a\u00020\b*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"androidx/compose/ui/node/l0$c", "Landroidx/compose/ui/node/l0$f;", "Landroidx/compose/ui/layout/h1;", "", "Landroidx/compose/ui/layout/e1;", "measurables", "Landroidx/compose/ui/unit/c;", "constraints", "", "j", "(Landroidx/compose/ui/layout/h1;Ljava/util/List;J)Ljava/lang/Void;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c extends f {
        c() {
            super("Undefined intrinsics block and it is required");
        }

        @Override // androidx.compose.ui.layout.f1
        public /* bridge */ /* synthetic */ androidx.compose.ui.layout.g1 a(androidx.compose.ui.layout.h1 h1Var, List list, long j10) {
            j(h1Var, list, j10);
            throw null;
        }

        public Void j(androidx.compose.ui.layout.h1 h1Var, List<? extends androidx.compose.ui.layout.e1> list, long j10) {
            throw new IllegalStateException("Undefined measure and it is required");
        }
    }

    /* JADX INFO: compiled from: LayoutNode.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080T¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\u0007\u0010\u0003R \u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u000f\u001a\u00020\u000e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R*\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\t0\u0013j\b\u0012\u0004\u0012\u00020\t`\u00148\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Landroidx/compose/ui/node/l0$d;", "", "<init>", "()V", "", "NotPlacedPlaceOrder", "I", "c", "Lkotlin/Function0;", "Landroidx/compose/ui/node/l0;", "Constructor", "Lkotlin/jvm/functions/Function0;", "a", "()Lkotlin/jvm/functions/Function0;", "Landroidx/compose/ui/platform/l5;", "DummyViewConfiguration", "Landroidx/compose/ui/platform/l5;", "b", "()Landroidx/compose/ui/platform/l5;", "Ljava/util/Comparator;", "Lkotlin/Comparator;", "ZComparator", "Ljava/util/Comparator;", "d", "()Ljava/util/Comparator;", "Landroidx/compose/ui/node/l0$f;", "ErrorMeasurePolicy", "Landroidx/compose/ui/node/l0$f;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d {
        private d() {
        }

        public static /* synthetic */ void c() {
        }

        @qd.l
        public final Function0<l0> a() {
            return l0.A2;
        }

        @qd.l
        public final l5 b() {
            return l0.B2;
        }

        @qd.l
        public final Comparator<l0> d() {
            return l0.C2;
        }

        public d(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: LayoutNode.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Landroidx/compose/ui/node/l0$e;", "", "<init>", "(Ljava/lang/String;I)V", "Measuring", "LookaheadMeasuring", "LayingOut", "LookaheadLayingOut", "Idle", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class e {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ e[] $VALUES;
        public static final e Measuring = new e("Measuring", 0);
        public static final e LookaheadMeasuring = new e("LookaheadMeasuring", 1);
        public static final e LayingOut = new e("LayingOut", 2);
        public static final e LookaheadLayingOut = new e("LookaheadLayingOut", 3);
        public static final e Idle = new e("Idle", 4);

        static {
            e[] eVarArrA = a();
            $VALUES = eVarArrA;
            $ENTRIES = EnumEntriesKt.c(eVarArrA);
        }

        private e(String str, int i10) {
        }

        private static final /* synthetic */ e[] a() {
            return new e[]{Measuring, LookaheadMeasuring, LayingOut, LookaheadLayingOut, Idle};
        }

        @qd.l
        public static EnumEntries<e> b() {
            return $ENTRIES;
        }

        public static e valueOf(String str) {
            return (e) Enum.valueOf(e.class, str);
        }

        public static e[] values() {
            return (e[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: LayoutNode.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0001\n\u0002\b\t\b!\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\r\u001a\u00020\f*\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u0010\u001a\u00020\f*\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u000f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ)\u0010\u0011\u001a\u00020\f*\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\u000eJ)\u0010\u0012\u001a\u00020\f*\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u000f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0012\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Landroidx/compose/ui/node/l0$f;", "Landroidx/compose/ui/layout/f1;", "", "error", "<init>", "(Ljava/lang/String;)V", "Landroidx/compose/ui/layout/b0;", "", "Landroidx/compose/ui/layout/a0;", "measurables", "", "height", "", "i", "(Landroidx/compose/ui/layout/b0;Ljava/util/List;I)Ljava/lang/Void;", "width", "h", "g", "f", "a", "Ljava/lang/String;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @androidx.compose.runtime.internal.y0(parameters = 1)
    public static abstract class f implements androidx.compose.ui.layout.f1 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final int f34672b = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final String f34673a;

        public f(@qd.l String str) {
            this.f34673a = str;
        }

        @Override // androidx.compose.ui.layout.f1
        public /* bridge */ /* synthetic */ int b(androidx.compose.ui.layout.b0 b0Var, List list, int i10) {
            h(b0Var, list, i10);
            throw null;
        }

        @Override // androidx.compose.ui.layout.f1
        public /* bridge */ /* synthetic */ int c(androidx.compose.ui.layout.b0 b0Var, List list, int i10) {
            i(b0Var, list, i10);
            throw null;
        }

        @Override // androidx.compose.ui.layout.f1
        public /* bridge */ /* synthetic */ int d(androidx.compose.ui.layout.b0 b0Var, List list, int i10) {
            f(b0Var, list, i10);
            throw null;
        }

        @Override // androidx.compose.ui.layout.f1
        public /* bridge */ /* synthetic */ int e(androidx.compose.ui.layout.b0 b0Var, List list, int i10) {
            g(b0Var, list, i10);
            throw null;
        }

        @qd.l
        public Void f(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l List<? extends androidx.compose.ui.layout.a0> list, int i10) {
            throw new IllegalStateException(this.f34673a.toString());
        }

        @qd.l
        public Void g(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l List<? extends androidx.compose.ui.layout.a0> list, int i10) {
            throw new IllegalStateException(this.f34673a.toString());
        }

        @qd.l
        public Void h(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l List<? extends androidx.compose.ui.layout.a0> list, int i10) {
            throw new IllegalStateException(this.f34673a.toString());
        }

        @qd.l
        public Void i(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l List<? extends androidx.compose.ui.layout.a0> list, int i10) {
            throw new IllegalStateException(this.f34673a.toString());
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: LayoutNode.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/ui/node/l0$g;", "", "<init>", "(Ljava/lang/String;I)V", "InMeasureBlock", "InLayoutBlock", "NotUsed", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class g {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ g[] $VALUES;
        public static final g InMeasureBlock = new g("InMeasureBlock", 0);
        public static final g InLayoutBlock = new g("InLayoutBlock", 1);
        public static final g NotUsed = new g("NotUsed", 2);

        static {
            g[] gVarArrA = a();
            $VALUES = gVarArrA;
            $ENTRIES = EnumEntriesKt.c(gVarArrA);
        }

        private g(String str, int i10) {
        }

        private static final /* synthetic */ g[] a() {
            return new g[]{InMeasureBlock, InLayoutBlock, NotUsed};
        }

        @qd.l
        public static EnumEntries<g> b() {
            return $ENTRIES;
        }

        public static g valueOf(String str) {
            return (g) Enum.valueOf(g.class, str);
        }

        public static g[] values() {
            return (g[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: LayoutNode.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f34674a;

        static {
            int[] iArr = new int[e.values().length];
            try {
                iArr[e.Idle.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f34674a = iArr;
        }
    }

    /* JADX INFO: compiled from: LayoutNode.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()V"}, k = 3, mv = {2, 1, 0})
    static final class i extends Lambda implements Function0<Unit> {
        i() {
            super(0);
        }

        public final void d() {
            l0.this.n0().C();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            d();
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: LayoutNode.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()V"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nLayoutNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LayoutNode.kt\nandroidx/compose/ui/node/LayoutNode$calculateSemanticsConfiguration$1\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 3 NodeChain.kt\nandroidx/compose/ui/node/NodeChain\n+ 4 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 7 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n+ 8 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n*L\n1#1,1611:1\n91#2:1612\n670#3,16:1613\n686#3,3:1686\n573#4:1629\n586#4,6:1630\n592#4,3:1637\n589#4,9:1640\n602#4,2:1650\n604#4,8:1655\n612#4,9:1666\n621#4,8:1678\n1#5:1636\n247#6:1649\n240#7,3:1652\n243#7,3:1675\n1107#8:1663\n1085#8,2:1664\n*S KotlinDebug\n*F\n+ 1 LayoutNode.kt\nandroidx/compose/ui/node/LayoutNode$calculateSemanticsConfiguration$1\n*L\n476#1:1612\n476#1:1613,16\n476#1:1686,3\n476#1:1629\n476#1:1630,6\n476#1:1637,3\n476#1:1640,9\n476#1:1650,2\n476#1:1655,8\n476#1:1666,9\n476#1:1678,8\n476#1:1649\n476#1:1652,3\n476#1:1675,3\n476#1:1663\n476#1:1664,2\n*E\n"})
    static final class j extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef<androidx.compose.ui.semantics.s> f34677c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(Ref.ObjectRef<androidx.compose.ui.semantics.s> objectRef) {
            super(0);
            this.f34677c = objectRef;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v6 */
        /* JADX WARN: Type inference failed for: r5v7, types: [T, androidx.compose.ui.semantics.s] */
        public final void d() {
            k1 k1VarD0 = l0.this.D0();
            Ref.ObjectRef<androidx.compose.ui.semantics.s> objectRef = this.f34677c;
            if ((k1.c(k1VarD0) & 8) != 0) {
                for (g0.d dVarQ = k1VarD0.q(); dVarQ != null; dVarQ = dVarQ.Hb()) {
                    if ((dVarQ.Eb() & 8) != 0) {
                        g0.d dVarS = dVarQ;
                        androidx.compose.runtime.collection.d dVar = null;
                        while (dVarS != 0) {
                            if (dVarS instanceof k2) {
                                k2 k2Var = (k2) dVarS;
                                if (k2Var.n7()) {
                                    ?? sVar = new androidx.compose.ui.semantics.s();
                                    objectRef.f108336a = sVar;
                                    sVar.x(true);
                                }
                                if (k2Var.W5()) {
                                    objectRef.f108336a.z(true);
                                }
                                k2Var.w0(objectRef.f108336a);
                            } else if ((dVarS.Eb() & 8) != 0 && (dVarS instanceof m)) {
                                g0.d dVarJc = ((m) dVarS).jc();
                                int i10 = 0;
                                dVarS = dVarS;
                                while (dVarJc != null) {
                                    if ((dVarJc.Eb() & 8) != 0) {
                                        i10++;
                                        if (i10 == 1) {
                                            dVarS = dVarJc;
                                        } else {
                                            if (dVar == null) {
                                                dVar = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
                                            }
                                            if (dVarS != 0) {
                                                dVar.add(dVarS);
                                                dVarS = 0;
                                            }
                                            dVar.add(dVarJc);
                                        }
                                    }
                                    dVarJc = dVarJc.zb();
                                    dVarS = dVarS;
                                }
                                if (i10 == 1) {
                                }
                            }
                            dVarS = k.s(dVar);
                        }
                    }
                }
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            d();
            return Unit.f107790a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public l0() {
        this(false, 0 == true ? 1 : 0, 3, null);
    }

    private final void A(androidx.compose.ui.g0 g0Var) {
        boolean zS = this.H.s(16);
        boolean zS2 = this.H.s(1024);
        this.X = g0Var;
        this.H.Q(g0Var);
        boolean zS3 = this.H.s(16);
        boolean zS4 = this.H.s(1024);
        this.I.Z();
        if (this.f34651j == null && this.H.s(512)) {
            m2(this);
        }
        if (zS == zS3 && zS2 == zS4) {
            return;
        }
        p0.c(this).m0().C(this, zS4, zS3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [T, androidx.compose.ui.semantics.s] */
    private final androidx.compose.ui.semantics.s C() throws Throwable {
        this.f34666v = true;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.f108336a = new androidx.compose.ui.semantics.s();
        b2 b2VarB = p0.c(this).B();
        j jVar = new j(objectRef);
        b2VarB.f34526a.m(this, b2VarB.f34529d, jVar);
        this.f34666v = false;
        return (androidx.compose.ui.semantics.s) objectRef.f108336a;
    }

    private final void E() {
        this.F = this.E;
        this.E = g.NotUsed;
        androidx.compose.runtime.collection.d<l0> dVarT0 = T0();
        l0[] l0VarArr = dVarT0.f29587a;
        int iJ = dVarT0.J();
        for (int i10 = 0; i10 < iJ; i10++) {
            l0 l0Var = l0VarArr[i10];
            if (l0Var.E == g.InLayoutBlock) {
                l0Var.E();
            }
        }
    }

    private final String F(int i10) {
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < i10; i11++) {
            sb2.append("  ");
        }
        sb2.append("|-");
        sb2.append(toString());
        sb2.append('\n');
        androidx.compose.runtime.collection.d<l0> dVarT0 = T0();
        l0[] l0VarArr = dVarT0.f29587a;
        int iJ = dVarT0.J();
        for (int i12 = 0; i12 < iJ; i12++) {
            sb2.append(l0VarArr[i12].F(i10 + 1));
        }
        String string = sb2.toString();
        if (i10 != 0) {
            return string;
        }
        String strSubstring = string.substring(0, string.length() - 1);
        Intrinsics.o(strSubstring, "substring(...)");
        return strSubstring;
    }

    static /* synthetic */ String G(l0 l0Var, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        return l0Var.F(i10);
    }

    private final c0 G0() {
        c0 c0Var = this.f34670z;
        if (c0Var != null) {
            return c0Var;
        }
        c0 c0Var2 = new c0(this, this.f34669y);
        this.f34670z = c0Var2;
        return c0Var2;
    }

    private final void G1(l0 l0Var) throws Throwable {
        if (l0Var.I.c() > 0) {
            this.I.L(r0.c() - 1);
        }
        if (this.f34657p != null) {
            l0Var.H();
        }
        l0Var.f34656o = null;
        if (l0Var.Q1 > 0) {
            h2(this.Q1 - 1);
        }
        l0Var.H.p().e9(null);
        if (l0Var.f34642a) {
            this.f34652k--;
            androidx.compose.runtime.collection.d<l0> dVarH = l0Var.f34653l.h();
            l0[] l0VarArr = dVarH.f29587a;
            int iJ = dVarH.J();
            for (int i10 = 0; i10 < iJ; i10++) {
                l0VarArr[i10].H.p().e9(null);
            }
        }
        l1();
        J1();
    }

    private final void I1() {
        f1();
        l0 l0VarL0 = L0();
        if (l0VarL0 != null) {
            l0VarL0.c1();
        } else {
            z1 z1Var = this.f34657p;
            if (z1Var != null) {
                z1Var.r();
            }
        }
        d1();
    }

    private final String K(l0 l0Var) {
        StringBuilder sb2 = new StringBuilder("Cannot insert ");
        sb2.append(l0Var);
        sb2.append(" because it already has a parent or an owner. This tree: ");
        sb2.append(G(this, 0, 1, null));
        sb2.append(" Other tree: ");
        l0 l0Var2 = l0Var.f34656o;
        sb2.append(l0Var2 != null ? G(l0Var2, 0, 1, null) : null);
        return sb2.toString();
    }

    private final void L1() {
        if (this.f34655n) {
            this.f34655n = false;
            androidx.compose.runtime.collection.d<l0> dVar = this.f34654m;
            if (dVar == null) {
                dVar = new androidx.compose.runtime.collection.d<>(new l0[16], 0);
                this.f34654m = dVar;
            }
            dVar.clear();
            androidx.compose.runtime.collection.d<l0> dVarH = this.f34653l.h();
            l0[] l0VarArr = dVarH.f29587a;
            int iJ = dVarH.J();
            for (int i10 = 0; i10 < iJ; i10++) {
                l0 l0Var = l0VarArr[i10];
                if (l0Var.f34642a) {
                    dVar.b(dVar.J(), l0Var.T0());
                } else {
                    dVar.add(l0Var);
                }
            }
            this.I.C();
        }
    }

    public static /* synthetic */ boolean N1(l0 l0Var, androidx.compose.ui.unit.c cVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            cVar = l0Var.I.j();
        }
        return l0Var.M1(cVar);
    }

    private final androidx.compose.runtime.tooling.l P0() {
        return (androidx.compose.runtime.tooling.l) this.D.a(androidx.compose.runtime.tooling.p.c());
    }

    private final float Q0() {
        return this.I.v().H3();
    }

    @PublishedApi
    public static /* synthetic */ void S0() {
    }

    @Deprecated(message = "Temporary API to support ConstraintLayout prototyping.")
    public static /* synthetic */ void T() {
    }

    public static /* synthetic */ void T1(l0 l0Var, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        l0Var.S1(z10);
    }

    public static void V0(l0 l0Var, long j10, w wVar, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            androidx.compose.ui.input.pointer.t0.f33964b.getClass();
            i10 = androidx.compose.ui.input.pointer.t0.f33965c;
        }
        int i12 = i10;
        if ((i11 & 8) != 0) {
            z10 = true;
        }
        l0Var.U0(j10, wVar, i12, z10);
    }

    public static /* synthetic */ void V1(l0 l0Var, boolean z10, boolean z11, boolean z12, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        if ((i10 & 2) != 0) {
            z11 = true;
        }
        if ((i10 & 4) != 0) {
            z12 = true;
        }
        l0Var.U1(z10, z11, z12);
    }

    public static void X0(l0 l0Var, long j10, w wVar, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            androidx.compose.ui.input.pointer.t0.f33964b.getClass();
            i10 = androidx.compose.ui.input.pointer.t0.f33966d;
        }
        int i12 = i10;
        if ((i11 & 8) != 0) {
            z10 = true;
        }
        l0Var.W0(j10, wVar, i12, z10);
    }

    public static /* synthetic */ void X1(l0 l0Var, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        l0Var.W1(z10);
    }

    public static /* synthetic */ void Z1(l0 l0Var, boolean z10, boolean z11, boolean z12, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        if ((i10 & 2) != 0) {
            z11 = true;
        }
        if ((i10 & 4) != 0) {
            z12 = true;
        }
        l0Var.Y1(z10, z11, z12);
    }

    public static /* synthetic */ void b1(l0 l0Var, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        l0Var.a1(z10);
    }

    private final void b2() {
        this.H.F();
    }

    public static /* synthetic */ void k1(l0 l0Var, boolean z10, int i10, Object obj) throws Throwable {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        l0Var.j1(z10);
    }

    private final void l1() {
        l0 l0Var;
        if (this.f34652k > 0) {
            this.f34655n = true;
        }
        if (!this.f34642a || (l0Var = this.f34656o) == null) {
            return;
        }
        l0Var.l1();
    }

    private final void m2(l0 l0Var) {
        if (Intrinsics.g(l0Var, this.f34651j)) {
            return;
        }
        this.f34651j = l0Var;
        if (l0Var != null) {
            this.I.a();
            m1 m1VarV6 = this.H.m().v6();
            for (m1 m1VarP = this.H.p(); !Intrinsics.g(m1VarP, m1VarV6) && m1VarP != null; m1VarP = m1VarP.v6()) {
                m1VarP.c5();
            }
        } else {
            this.I.I();
        }
        f1();
    }

    public static /* synthetic */ boolean r1(l0 l0Var, androidx.compose.ui.unit.c cVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            cVar = l0Var.I.k();
        }
        return l0Var.q1(cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int u(l0 l0Var, l0 l0Var2) {
        return l0Var.Q0() == l0Var2.Q0() ? Intrinsics.t(l0Var.M0(), l0Var2.M0()) : Float.compare(l0Var.Q0(), l0Var2.Q0());
    }

    @qd.l
    public final g A0() {
        return this.I.v().p3();
    }

    public final int A1(int i10) {
        return G0().f(i10);
    }

    public final void B(@qd.l z1 z1Var) throws Throwable {
        l0 l0Var;
        if (!(this.f34657p == null)) {
            u0.a.i("Cannot attach " + this + " as it already is attached.  Tree: " + G(this, 0, 1, null));
        }
        l0 l0Var2 = this.f34656o;
        if (l0Var2 != null && !Intrinsics.g(l0Var2.f34657p, z1Var)) {
            StringBuilder sb2 = new StringBuilder("Attaching to a different owner(");
            sb2.append(z1Var);
            sb2.append(") than the parent's owner(");
            l0 l0VarL0 = L0();
            sb2.append(l0VarL0 != null ? l0VarL0.f34657p : null);
            sb2.append("). This tree: ");
            sb2.append(G(this, 0, 1, null));
            sb2.append(" Parent tree: ");
            l0 l0Var3 = this.f34656o;
            sb2.append(l0Var3 != null ? G(l0Var3, 0, 1, null) : null);
            u0.a.i(sb2.toString());
        }
        l0 l0VarL02 = L0();
        if (l0VarL02 == null) {
            this.I.v().b5(true);
            z1Var.m0().r(this);
            x0 x0VarU = this.I.u();
            if (x0VarU != null) {
                x0VarU.e4();
            }
        }
        this.H.p().e9(l0VarL02 != null ? l0VarL02.H.m() : null);
        this.f34657p = z1Var;
        this.f34662r = (l0VarL02 != null ? l0VarL02.f34662r : -1) + 1;
        androidx.compose.ui.g0 g0Var = this.Y;
        if (g0Var != null) {
            A(g0Var);
        }
        this.Y = null;
        z1Var.r0(this);
        if (this.f34650i) {
            m2(this);
        } else {
            l0 l0Var4 = this.f34656o;
            if (l0Var4 == null || (l0Var = l0Var4.f34651j) == null) {
                l0Var = this.f34651j;
            }
            m2(l0Var);
            if (this.f34651j == null && this.H.s(512)) {
                m2(this);
            }
        }
        if (!this.f34660p2) {
            this.H.A();
        }
        androidx.compose.runtime.collection.d<l0> dVarH = this.f34653l.h();
        l0[] l0VarArr = dVarH.f29587a;
        int iJ = dVarH.J();
        for (int i10 = 0; i10 < iJ; i10++) {
            l0VarArr[i10].B(z1Var);
        }
        if (!this.f34660p2) {
            this.H.G();
        }
        f1();
        if (l0VarL02 != null) {
            l0VarL02.f1();
        }
        Function1<? super z1, Unit> function1 = this.Z;
        if (function1 != null) {
            function1.invoke(z1Var);
        }
        this.I.Z();
        if (!this.f34660p2 && this.H.s(8)) {
            i1();
        }
        z1Var.o0(this);
    }

    @qd.l
    public final g B0() {
        g gVarM3;
        x0 x0VarU = this.I.u();
        return (x0VarU == null || (gVarM3 = x0VarU.m3()) == null) ? g.NotUsed : gVarM3;
    }

    public final int B1(int i10) {
        return G0().g(i10);
    }

    public final boolean C0() {
        return this.f34659p1;
    }

    public final int C1(int i10) {
        return G0().h(i10);
    }

    public final void D() {
        this.F = this.E;
        this.E = g.NotUsed;
        androidx.compose.runtime.collection.d<l0> dVarT0 = T0();
        l0[] l0VarArr = dVarT0.f29587a;
        int iJ = dVarT0.J();
        for (int i10 = 0; i10 < iJ; i10++) {
            l0 l0Var = l0VarArr[i10];
            if (l0Var.E != g.NotUsed) {
                l0Var.D();
            }
        }
    }

    @qd.l
    public final k1 D0() {
        return this.H;
    }

    public final int D1(int i10) {
        return G0().i(i10);
    }

    @qd.m
    public final Function1<z1, Unit> E0() {
        return this.Z;
    }

    public final int E1(int i10) {
        return G0().j(i10);
    }

    @Override // androidx.compose.ui.node.a2
    public boolean E3() {
        return z();
    }

    @qd.m
    public final Function1<z1, Unit> F0() {
        return this.f34658p0;
    }

    public final void F1(int i10, int i11, int i12) {
        if (i10 == i11) {
            return;
        }
        for (int i13 = 0; i13 < i12; i13++) {
            this.f34653l.a(i10 > i11 ? i11 + i13 : (i11 + i12) - 2, this.f34653l.i(i10 > i11 ? i10 + i13 : i10));
        }
        J1();
        l1();
        f1();
    }

    public final void H() throws Throwable {
        z1 z1Var = this.f34657p;
        if (z1Var == null) {
            StringBuilder sb2 = new StringBuilder("Cannot detach node that is already detached!  Tree: ");
            l0 l0VarL0 = L0();
            sb2.append(l0VarL0 != null ? G(l0VarL0, 0, 1, null) : null);
            u0.a.j(sb2.toString());
            throw new KotlinNothingValueException();
        }
        l0 l0VarL02 = L0();
        if (l0VarL02 != null) {
            l0VarL02.c1();
            l0VarL02.f1();
            b1 b1VarV = this.I.v();
            g gVar = g.NotUsed;
            b1VarV.Z4(gVar);
            x0 x0VarU = this.I.u();
            if (x0VarU != null) {
                x0VarU.L4(gVar);
            }
        }
        this.I.K();
        m1 m1VarV6 = this.H.m().v6();
        for (m1 m1VarP = this.H.p(); !Intrinsics.g(m1VarP, m1VarV6) && m1VarP != null; m1VarP = m1VarP.v6()) {
            m1VarP.u7();
        }
        Function1<? super z1, Unit> function1 = this.f34658p0;
        if (function1 != null) {
            function1.invoke(z1Var);
        }
        this.H.H();
        this.f34663s = true;
        androidx.compose.runtime.collection.d<l0> dVarH = this.f34653l.h();
        l0[] l0VarArr = dVarH.f29587a;
        int iJ = dVarH.J();
        for (int i10 = 0; i10 < iJ; i10++) {
            l0VarArr[i10].H();
        }
        Unit unit = Unit.f107790a;
        this.f34663s = false;
        this.H.B();
        z1Var.C0(this);
        z1Var.m0().v(this);
        this.f34657p = null;
        m2(null);
        this.f34662r = 0;
        this.I.v().r4();
        x0 x0VarU2 = this.I.u();
        if (x0VarU2 != null) {
            x0VarU2.p4();
        }
        if (this.H.s(8)) {
            androidx.compose.ui.semantics.s sVar = this.f34665u;
            this.f34665u = null;
            this.f34664t = false;
            z1Var.b().f(this, sVar);
            z1Var.M0();
        }
    }

    @qd.l
    public final m1 H0() {
        return this.H.p();
    }

    public final void H1(@qd.l m1 m1Var) {
        z1 z1Var = this.f34657p;
        androidx.compose.ui.spatial.j jVarM0 = z1Var != null ? z1Var.m0() : null;
        boolean z10 = this.I.n() != e.Idle || this.I.w() || this.I.m();
        if (this.f34648g && jVarM0 != null) {
            if (m1Var == this.H.p()) {
                this.f34647f = true;
                if (!z10) {
                    jVarM0.r(this);
                }
            } else {
                this.f34646e = true;
                androidx.compose.runtime.collection.d<l0> dVarT0 = T0();
                l0[] l0VarArr = dVarT0.f29587a;
                int iJ = dVarT0.J();
                for (int i10 = 0; i10 < iJ; i10++) {
                    l0 l0Var = l0VarArr[i10];
                    l0Var.f34647f = true;
                    if (!z10) {
                        jVarM0.r(l0Var);
                    }
                }
                jVarM0.n(this);
            }
        }
        this.I.v().G4();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v6 */
    public final void I() {
        if (this.I.n() != e.Idle || this.I.m() || this.I.w() || this.f34660p2 || !b0()) {
            return;
        }
        k1 k1Var = this.H;
        if ((k1.c(k1Var) & 256) != 0) {
            for (g0.d dVarL = k1Var.l(); dVarL != null; dVarL = dVarL.zb()) {
                if ((dVarL.Eb() & 256) != 0) {
                    g0.d dVarS = dVarL;
                    androidx.compose.runtime.collection.d dVar = null;
                    while (dVarS != 0) {
                        if (dVarS instanceof v) {
                            v vVar = (v) dVarS;
                            vVar.t0(k.u(vVar, 256));
                        } else if ((dVarS.Eb() & 256) != 0 && (dVarS instanceof m)) {
                            g0.d dVarJc = ((m) dVarS).jc();
                            int i10 = 0;
                            dVarS = dVarS;
                            while (dVarJc != null) {
                                if ((dVarJc.Eb() & 256) != 0) {
                                    i10++;
                                    if (i10 == 1) {
                                        dVarS = dVarJc;
                                    } else {
                                        if (dVar == null) {
                                            dVar = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
                                        }
                                        if (dVarS != 0) {
                                            dVar.add(dVarS);
                                            dVarS = 0;
                                        }
                                        dVar.add(dVarJc);
                                    }
                                }
                                dVarJc = dVarJc.zb();
                                dVarS = dVarS;
                            }
                            if (i10 == 1) {
                            }
                        }
                        dVarS = k.s(dVar);
                    }
                }
                if ((dVarL.yb() & 256) == 0) {
                    return;
                }
            }
        }
    }

    public final long I0() {
        return this.f34645d;
    }

    public final void J(@qd.l androidx.compose.ui.graphics.z1 z1Var, @qd.m androidx.compose.ui.graphics.layer.c cVar) throws Throwable {
        try {
            this.H.p().N4(z1Var, cVar);
            Unit unit = Unit.f107790a;
        } catch (Throwable th) {
            d2(th);
            throw null;
        }
    }

    public final boolean J0() {
        return this.f34646e;
    }

    public final void J1() {
        if (!this.f34642a) {
            this.f34668x = true;
            return;
        }
        l0 l0VarL0 = L0();
        if (l0VarL0 != null) {
            l0VarL0.J1();
        }
    }

    @qd.m
    public final z1 K0() {
        return this.f34657p;
    }

    public final void K1(int i10, int i11) {
        t2.a aVarK0;
        y yVarM;
        if (this.E == g.NotUsed) {
            E();
        }
        l0 l0VarL0 = L0();
        if (l0VarL0 == null || (yVarM = l0VarL0.H.m()) == null || (aVarK0 = yVarM.F2()) == null) {
            aVarK0 = p0.c(this).k0();
        }
        t2.a.e0(aVarK0, this.I.v(), i10, i11, 0.0f, 4, null);
    }

    public final void L(@qd.l Function1<? super l0, Unit> function1) {
        androidx.compose.runtime.collection.d<l0> dVarT0 = T0();
        l0[] l0VarArr = dVarT0.f29587a;
        int iJ = dVarT0.J();
        for (int i10 = 0; i10 < iJ; i10++) {
            function1.invoke(l0VarArr[i10]);
        }
    }

    @qd.m
    public final l0 L0() {
        l0 l0Var = this.f34656o;
        while (l0Var != null && l0Var.f34642a) {
            l0Var = l0Var.f34656o;
        }
        return l0Var;
    }

    public final void M(@qd.l Function2<? super Integer, ? super l0, Unit> function2) {
        androidx.compose.runtime.collection.d<l0> dVarT0 = T0();
        l0[] l0VarArr = dVarT0.f29587a;
        int iJ = dVarT0.J();
        for (int i10 = 0; i10 < iJ; i10++) {
            function2.invoke(Integer.valueOf(i10), l0VarArr[i10]);
        }
    }

    public final int M0() {
        return this.I.v().e0();
    }

    public final boolean M1(@qd.m androidx.compose.ui.unit.c cVar) {
        if (cVar == null) {
            return false;
        }
        if (this.E == g.NotUsed) {
            D();
        }
        return this.I.v().E4(cVar.x());
    }

    public final void N(@qd.l Function1<? super h0, Unit> function1) {
        m1 m1VarP = this.H.p();
        y yVarM = this.H.m();
        while (m1VarP != yVarM) {
            Intrinsics.n(m1VarP, "null cannot be cast to non-null type androidx.compose.ui.node.LayoutModifierNodeCoordinator");
            h0 h0Var = (h0) m1VarP;
            function1.invoke(h0Var);
            m1VarP = h0Var.v6();
        }
    }

    public final boolean N0() {
        return this.f34647f;
    }

    public final void O(@qd.l Function1<? super m1, Unit> function1) {
        m1 m1VarV6 = this.H.m().v6();
        for (m1 m1VarP = this.H.p(); !Intrinsics.g(m1VarP, m1VarV6) && m1VarP != null; m1VarP = m1VarP.v6()) {
            function1.invoke(m1VarP);
        }
    }

    @qd.m
    public final androidx.compose.ui.layout.x0 O0() {
        return this.L;
    }

    public final void O1() throws Throwable {
        int iJ = this.f34653l.h().J();
        while (true) {
            iJ--;
            if (-1 >= iJ) {
                this.f34653l.c();
                return;
            }
            G1(this.f34653l.h().f29587a[iJ]);
        }
    }

    public final boolean P() {
        return this.f34648g;
    }

    public final void P1(int i10, int i11) throws Throwable {
        if (!(i11 >= 0)) {
            u0.a.g("count (" + i11 + ") must be greater than 0");
        }
        int i12 = (i11 + i10) - 1;
        if (i10 > i12) {
            return;
        }
        while (true) {
            G1(this.f34653l.h().f29587a[i12]);
            this.f34653l.i(i12);
            if (i12 == i10) {
                return;
            } else {
                i12--;
            }
        }
    }

    public final boolean Q() {
        androidx.compose.ui.node.b bVarO;
        androidx.compose.ui.node.a aVarW;
        q0 q0Var = this.I;
        return ((b1) q0Var.b()).w().l() || !((bVarO = q0Var.o()) == null || (aVarW = ((x0) bVarO).w()) == null || !aVarW.l());
    }

    public final void Q1() {
        if (this.E == g.NotUsed) {
            E();
        }
        this.I.v().F4();
    }

    public final boolean R() {
        return this.Y != null;
    }

    @qd.l
    public final androidx.compose.runtime.collection.d<l0> R0() {
        if (this.f34668x) {
            this.f34667w.clear();
            androidx.compose.runtime.collection.d<l0> dVar = this.f34667w;
            dVar.b(dVar.J(), T0());
            this.f34667w.m0(C2);
            this.f34668x = false;
        }
        return this.f34667w;
    }

    public final void R1() {
        if (this.f34666v) {
            return;
        }
        p0.c(this).u(this);
    }

    public final boolean S() {
        return this.G;
    }

    public final void S1(boolean z10) {
        z1 z1Var;
        if (this.f34642a || (z1Var = this.f34657p) == null) {
            return;
        }
        z1Var.a0(this, true, z10);
    }

    @qd.l
    public final androidx.compose.runtime.collection.d<l0> T0() {
        x2();
        if (this.f34652k == 0) {
            return this.f34653l.h();
        }
        androidx.compose.runtime.collection.d<l0> dVar = this.f34654m;
        Intrinsics.m(dVar);
        return dVar;
    }

    @qd.l
    public final List<androidx.compose.ui.layout.e1> U() {
        x0 x0VarU = this.I.u();
        Intrinsics.m(x0VarU);
        return x0VarU.l2();
    }

    public final void U0(long j10, @qd.l w wVar, int i10, boolean z10) {
        long jK5 = m1.k5(this.H.p(), j10, false, 2, null);
        m1 m1VarP = this.H.p();
        m1.f34686w2.getClass();
        m1VarP.c7(m1.F2, jK5, wVar, i10, z10);
    }

    public final void U1(boolean z10, boolean z11, boolean z12) {
        if (this.f34651j == null) {
            u0.a.i("Lookahead measure cannot be requested on a node that is not a part of the LookaheadScope");
        }
        z1 z1Var = this.f34657p;
        if (z1Var == null || this.f34663s || this.f34642a) {
            return;
        }
        z1Var.N(this, true, z10, z11);
        if (z12) {
            x0 x0VarU = this.I.u();
            Intrinsics.m(x0VarU);
            x0VarU.w3(z10);
        }
    }

    @qd.l
    public final List<androidx.compose.ui.layout.e1> V() {
        return this.I.v().y2();
    }

    @qd.l
    public final List<l0> W() {
        return T0().i();
    }

    public final void W0(long j10, @qd.l w wVar, int i10, boolean z10) {
        long jK5 = m1.k5(this.H.p(), j10, false, 2, null);
        m1 m1VarP = this.H.p();
        m1.f34686w2.getClass();
        m1.f fVar = m1.G2;
        androidx.compose.ui.input.pointer.t0.f33964b.getClass();
        m1VarP.c7(fVar, jK5, wVar, androidx.compose.ui.input.pointer.t0.f33966d, z10);
    }

    public final void W1(boolean z10) {
        z1 z1Var;
        if (this.f34642a || (z1Var = this.f34657p) == null) {
            return;
        }
        z1.c0(z1Var, this, false, z10, 2, null);
    }

    @Override // androidx.compose.ui.layout.q0
    @qd.l
    public androidx.compose.ui.layout.j0 X() {
        return this.H.m();
    }

    @Override // androidx.compose.ui.layout.q0
    public androidx.compose.ui.layout.q0 Y() {
        return L0();
    }

    public final <T> T Y0(@qd.l Function0<? extends T> function0) {
        this.f34663s = true;
        T tInvoke = function0.invoke();
        this.f34663s = false;
        return tInvoke;
    }

    public final void Y1(boolean z10, boolean z11, boolean z12) {
        z1 z1Var;
        if (this.f34663s || this.f34642a || (z1Var = this.f34657p) == null) {
            return;
        }
        z1.P0(z1Var, this, false, z10, z11, 2, null);
        if (z12) {
            this.I.v().L3(z10);
        }
    }

    @Override // androidx.compose.ui.layout.q0
    public int Z() {
        return this.f34643b;
    }

    public final void Z0(int i10, @qd.l l0 l0Var) throws Throwable {
        if (!(l0Var.f34656o == null || l0Var.f34657p == null)) {
            u0.a.i(K(l0Var));
        }
        l0Var.f34656o = this;
        this.f34653l.a(i10, l0Var);
        J1();
        if (l0Var.f34642a) {
            this.f34652k++;
        }
        l1();
        z1 z1Var = this.f34657p;
        if (z1Var != null) {
            l0Var.B(z1Var);
        }
        if (l0Var.I.c() > 0) {
            q0 q0Var = this.I;
            q0Var.L(q0Var.c() + 1);
        }
        if (l0Var.Q1 > 0) {
            h2(this.Q1 + 1);
        }
    }

    @Override // androidx.compose.ui.layout.q0, androidx.compose.ui.node.g
    @qd.l
    public androidx.compose.ui.unit.e a() {
        return this.A;
    }

    @Override // androidx.compose.ui.layout.q0
    @qd.l
    public List<androidx.compose.ui.layout.l1> a0() {
        return this.H.o();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10 */
    public final void a1(boolean z10) {
        if (z10) {
            l0 l0VarL0 = L0();
            if (l0VarL0 != null) {
                l0VarL0.c1();
            } else {
                z1 z1Var = this.f34657p;
                if (z1Var != null) {
                    z1Var.r();
                }
            }
        }
        k1 k1Var = this.H;
        if ((k1.c(k1Var) & 2) != 0) {
            for (g0.d dVarL = k1Var.l(); dVarL != null; dVarL = dVarL.zb()) {
                if ((dVarL.Eb() & 2) != 0) {
                    g0.d dVarS = dVarL;
                    androidx.compose.runtime.collection.d dVar = null;
                    while (dVarS != 0) {
                        if (dVarS instanceof g0) {
                            y1 y1VarW5 = k.u((g0) dVarS, 2).W5();
                            if (y1VarW5 != null) {
                                y1VarW5.invalidate();
                            }
                        } else if ((dVarS.Eb() & 2) != 0 && (dVarS instanceof m)) {
                            g0.d dVarJc = ((m) dVarS).jc();
                            int i10 = 0;
                            dVarS = dVarS;
                            while (dVarJc != null) {
                                if ((dVarJc.Eb() & 2) != 0) {
                                    i10++;
                                    if (i10 == 1) {
                                        dVarS = dVarJc;
                                    } else {
                                        if (dVar == null) {
                                            dVar = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
                                        }
                                        if (dVarS != 0) {
                                            dVar.add(dVarS);
                                            dVarS = 0;
                                        }
                                        dVar.add(dVarJc);
                                    }
                                }
                                dVarJc = dVarJc.zb();
                                dVarS = dVarS;
                            }
                            if (i10 == 1) {
                            }
                        }
                        dVarS = k.s(dVar);
                    }
                }
                if ((dVarL.yb() & 2) == 0) {
                    break;
                }
            }
        }
        androidx.compose.runtime.collection.d<l0> dVarT0 = T0();
        l0[] l0VarArr = dVarT0.f29587a;
        int iJ = dVarT0.J();
        for (int i11 = 0; i11 < iJ; i11++) {
            l0VarArr[i11].a1(false);
        }
    }

    public final void a2(@qd.l l0 l0Var) {
        if (h.f34674a[l0Var.I.n().ordinal()] != 1) {
            throw new IllegalStateException("Unexpected state " + l0Var.I.n());
        }
        if (l0Var.I.t()) {
            V1(l0Var, true, false, false, 6, null);
            return;
        }
        if (l0Var.I.r()) {
            l0Var.S1(true);
        }
        if (l0Var.I.w()) {
            Z1(l0Var, true, false, false, 6, null);
        } else if (l0Var.I.m()) {
            l0Var.W1(true);
        }
    }

    @Override // androidx.compose.ui.node.g
    @qd.l
    public androidx.compose.ui.g0 b() {
        return this.X;
    }

    @Override // androidx.compose.ui.layout.q0
    public boolean b0() {
        return this.I.v().X3();
    }

    @Override // androidx.compose.ui.layout.q0, androidx.compose.ui.node.g
    @qd.l
    public l5 c() {
        return this.C;
    }

    @Override // androidx.compose.ui.layout.q0
    public boolean c0() {
        return this.f34660p2;
    }

    public final void c1() {
        m1 m1VarJ0 = j0();
        if (m1VarJ0 != null) {
            m1VarJ0.f7();
            return;
        }
        l0 l0VarL0 = L0();
        if (l0VarL0 != null) {
            l0VarL0.c1();
            return;
        }
        z1 z1Var = this.f34657p;
        if (z1Var != null) {
            z1Var.r();
        }
    }

    public final void c2() {
        androidx.compose.runtime.collection.d<l0> dVarT0 = T0();
        l0[] l0VarArr = dVarT0.f29587a;
        int iJ = dVarT0.J();
        for (int i10 = 0; i10 < iJ; i10++) {
            l0 l0Var = l0VarArr[i10];
            g gVar = l0Var.F;
            l0Var.E = gVar;
            if (gVar != g.NotUsed) {
                l0Var.c2();
            }
        }
    }

    @Override // androidx.compose.ui.node.g
    public void d(@qd.l androidx.compose.ui.unit.x xVar) {
        if (this.B != xVar) {
            this.B = xVar;
            I1();
            for (g0.d dVarL = this.H.l(); dVarL != null; dVarL = dVarL.zb()) {
                dVarL.u7();
            }
        }
    }

    public final int d0() {
        return this.f34662r;
    }

    public final void d1() {
        m1 m1VarP = this.H.p();
        y yVarM = this.H.m();
        while (m1VarP != yVarM) {
            Intrinsics.n(m1VarP, "null cannot be cast to non-null type androidx.compose.ui.node.LayoutModifierNodeCoordinator");
            h0 h0Var = (h0) m1VarP;
            y1 y1VarW5 = h0Var.W5();
            if (y1VarW5 != null) {
                y1VarW5.invalidate();
            }
            m1VarP = h0Var.v6();
        }
        y1 y1VarW52 = this.H.m().W5();
        if (y1VarW52 != null) {
            y1VarW52.invalidate();
        }
    }

    @qd.l
    public final Void d2(@qd.l Throwable th) throws Throwable {
        androidx.compose.runtime.tooling.l lVarP0 = P0();
        if (lVarP0 == null) {
            throw th;
        }
        lVarP0.j(th, this);
        throw th;
    }

    @Override // androidx.compose.runtime.c0
    public void e() throws Throwable {
        AndroidViewHolder androidViewHolder = this.f34661q;
        if (androidViewHolder != null) {
            androidViewHolder.e();
        }
        androidx.compose.ui.layout.x0 x0Var = this.L;
        if (x0Var != null) {
            x0Var.e();
        }
        m1 m1VarV6 = this.H.m().v6();
        for (m1 m1VarP = this.H.p(); !Intrinsics.g(m1VarP, m1VarV6) && m1VarP != null; m1VarP = m1VarP.v6()) {
            m1VarP.X7();
        }
    }

    @qd.l
    public final List<l0> e0() {
        return this.f34653l.h().i();
    }

    public final void e1() {
        Z1(this, false, false, false, 7, null);
        androidx.compose.runtime.collection.d<l0> dVarT0 = T0();
        l0[] l0VarArr = dVarT0.f29587a;
        int iJ = dVarT0.J();
        for (int i10 = 0; i10 < iJ; i10++) {
            l0VarArr[i10].e1();
        }
    }

    public final void e2(boolean z10) {
        this.f34648g = z10;
    }

    @Override // androidx.compose.ui.node.g
    public void f(@qd.l androidx.compose.ui.unit.e eVar) {
        if (Intrinsics.g(this.A, eVar)) {
            return;
        }
        this.A = eVar;
        I1();
        for (g0.d dVarL = this.H.l(); dVarL != null; dVarL = dVarL.zb()) {
            dVarL.r0();
        }
    }

    public final int f0() {
        return this.Q1;
    }

    public final void f1() {
        if (this.f34642a) {
            l0 l0VarL0 = L0();
            if (l0VarL0 != null) {
                l0VarL0.f1();
                return;
            }
            return;
        }
        if (this.f34651j != null) {
            V1(this, false, false, false, 7, null);
        } else {
            Z1(this, false, false, false, 7, null);
        }
    }

    public final void f2(boolean z10) {
        this.G = z10;
    }

    @Override // androidx.compose.ui.node.g
    public void g(int i10) {
        this.f34649h = i10;
    }

    public final boolean g0() {
        long jI5 = this.H.m().I5();
        return androidx.compose.ui.unit.c.n(jI5) && androidx.compose.ui.unit.c.l(jI5);
    }

    public final void g1() {
        if (this.Q1 == 0 || this.I.m() || this.I.w() || this.f34659p1) {
            return;
        }
        p0.c(this).l(this);
    }

    public final void g2(int i10) {
        this.f34662r = i10;
    }

    @Override // androidx.compose.ui.layout.q0
    public int getHeight() {
        return this.I.i();
    }

    @Override // androidx.compose.ui.layout.q0, androidx.compose.ui.node.g
    @qd.l
    public androidx.compose.ui.unit.x getLayoutDirection() {
        return this.B;
    }

    @Override // androidx.compose.ui.layout.q0
    public int getWidth() {
        return this.I.A();
    }

    @Override // androidx.compose.ui.node.g
    public int h() {
        return this.f34649h;
    }

    public final boolean h0() {
        return this.f34644c;
    }

    public final void h1() {
        this.I.B();
    }

    public final void h2(int i10) {
        l0 l0VarL0;
        l0 l0VarL02;
        int i11 = this.Q1;
        if (i11 != i10) {
            if (i10 > 0 && i11 == 0 && (l0VarL02 = L0()) != null) {
                l0VarL02.h2(l0VarL02.Q1 + 1);
            }
            if (i10 == 0 && this.Q1 > 0 && (l0VarL0 = L0()) != null) {
                l0VarL0.h2(l0VarL0.Q1 - 1);
            }
            this.Q1 = i10;
        }
    }

    @Override // androidx.compose.runtime.c0
    public void i() {
        AndroidViewHolder androidViewHolder = this.f34661q;
        if (androidViewHolder != null) {
            androidViewHolder.i();
        }
        androidx.compose.ui.layout.x0 x0Var = this.L;
        if (x0Var != null) {
            x0Var.i();
        }
        this.f34660p2 = true;
        b2();
        if (z()) {
            this.f34665u = null;
            this.f34664t = false;
        }
        z1 z1Var = this.f34657p;
        if (z1Var != null) {
            z1Var.O0(this);
        }
    }

    @qd.l
    public final m1 i0() {
        return this.H.m();
    }

    public final void i1() throws Throwable {
        if (this.f34666v) {
            return;
        }
        if (this.H.z() || R()) {
            this.f34664t = true;
            return;
        }
        androidx.compose.ui.semantics.s sVar = this.f34665u;
        this.f34665u = C();
        this.f34664t = false;
        z1 z1VarC = p0.c(this);
        z1VarC.b().f(this, sVar);
        z1VarC.M0();
    }

    public final void i2(boolean z10) {
        this.f34644c = z10;
    }

    @Override // androidx.compose.ui.layout.a3
    public void j() {
        l0 l0Var;
        if (this.f34651j != null) {
            l0Var = this;
            V1(l0Var, false, false, false, 5, null);
        } else {
            Z1(this, false, false, false, 5, null);
            l0Var = this;
        }
        androidx.compose.ui.unit.c cVarJ = l0Var.I.j();
        if (cVarJ != null) {
            z1 z1Var = l0Var.f34657p;
            if (z1Var != null) {
                z1Var.J(this, cVarJ.x());
                return;
            }
            return;
        }
        z1 z1Var2 = l0Var.f34657p;
        if (z1Var2 != null) {
            z1.j(z1Var2, false, 1, null);
        }
    }

    @qd.m
    public final m1 j0() {
        if (this.Q) {
            m1 m1VarM = this.H.m();
            m1 m1VarY6 = this.H.p().y6();
            this.M = null;
            while (true) {
                if (Intrinsics.g(m1VarM, m1VarY6)) {
                    break;
                }
                if ((m1VarM != null ? m1VarM.W5() : null) != null) {
                    this.M = m1VarM;
                    break;
                }
                m1VarM = m1VarM != null ? m1VarM.y6() : null;
            }
            this.Q = false;
        }
        m1 m1Var = this.M;
        if (m1Var == null || m1Var.W5() != null) {
            return m1Var;
        }
        throw androidx.compose.ui.autofill.a.a("layer was not set. This error is usually caused by operating off of the UI thread. Did you call invalidate() instead of postInvalidate()?");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v11 */
    public final void j1(boolean z10) throws Throwable {
        if (z10) {
            l0 l0VarL0 = L0();
            if (l0VarL0 != null) {
                l0VarL0.c1();
            } else {
                z1 z1Var = this.f34657p;
                if (z1Var != null) {
                    z1Var.r();
                }
            }
        }
        i1();
        Z1(this, false, false, false, 7, null);
        k1 k1Var = this.H;
        if ((k1.c(k1Var) & 2) != 0) {
            for (g0.d dVarL = k1Var.l(); dVarL != null; dVarL = dVarL.zb()) {
                if ((dVarL.Eb() & 2) != 0) {
                    g0.d dVarS = dVarL;
                    androidx.compose.runtime.collection.d dVar = null;
                    while (dVarS != 0) {
                        if (dVarS instanceof g0) {
                            y1 y1VarW5 = k.u((g0) dVarS, 2).W5();
                            if (y1VarW5 != null) {
                                y1VarW5.invalidate();
                            }
                        } else if ((dVarS.Eb() & 2) != 0 && (dVarS instanceof m)) {
                            g0.d dVarJc = ((m) dVarS).jc();
                            int i10 = 0;
                            dVarS = dVarS;
                            while (dVarJc != null) {
                                if ((dVarJc.Eb() & 2) != 0) {
                                    i10++;
                                    if (i10 == 1) {
                                        dVarS = dVarJc;
                                    } else {
                                        if (dVar == null) {
                                            dVar = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
                                        }
                                        if (dVarS != 0) {
                                            dVar.add(dVarS);
                                            dVarS = 0;
                                        }
                                        dVar.add(dVarJc);
                                    }
                                }
                                dVarJc = dVarJc.zb();
                                dVarS = dVarS;
                            }
                            if (i10 == 1) {
                            }
                        }
                        dVarS = k.s(dVar);
                    }
                }
                if ((dVarL.yb() & 2) == 0) {
                    break;
                }
            }
        }
        androidx.compose.runtime.collection.d<l0> dVarT0 = T0();
        l0[] l0VarArr = dVarT0.f29587a;
        int iJ = dVarT0.J();
        for (int i11 = 0; i11 < iJ; i11++) {
            l0VarArr[i11].j1(false);
        }
    }

    public final void j2(boolean z10) {
        this.Q = z10;
    }

    @Override // androidx.compose.ui.node.g
    public void k(@qd.l androidx.compose.ui.layout.f1 f1Var) {
        if (Intrinsics.g(this.f34669y, f1Var)) {
            return;
        }
        this.f34669y = f1Var;
        c0 c0Var = this.f34670z;
        if (c0Var != null) {
            c0Var.l(f1Var);
        }
        f1();
    }

    public final boolean k0() {
        return this.Q;
    }

    public final void k2(@qd.m AndroidViewHolder androidViewHolder) {
        this.f34661q = androidViewHolder;
    }

    @Override // androidx.compose.ui.node.g
    public void l(@qd.l androidx.compose.ui.g0 g0Var) throws Throwable {
        if (!(!this.f34642a || this.X == androidx.compose.ui.g0.O)) {
            u0.a.g("Modifiers are not supported on virtual LayoutNodes");
        }
        if (this.f34660p2) {
            u0.a.g("modifier is updated when deactivated");
        }
        if (!z()) {
            this.Y = g0Var;
            return;
        }
        A(g0Var);
        if (this.f34664t) {
            i1();
        }
    }

    @qd.m
    public final AndroidViewHolder l0() {
        return this.f34661q;
    }

    public final void l2(@qd.l g gVar) {
        this.E = gVar;
    }

    @Override // androidx.compose.ui.node.b0
    @qd.m
    @androidx.compose.ui.x
    public View m() {
        AndroidViewHolder androidViewHolder = this.f34661q;
        if (androidViewHolder != null) {
            return androidViewHolder.E();
        }
        return null;
    }

    @qd.l
    public final g m0() {
        return this.E;
    }

    public final boolean m1() {
        return this.I.v().Z3();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v7 */
    @Override // androidx.compose.ui.node.g
    public void n(@qd.l androidx.compose.runtime.z0 z0Var) {
        this.D = z0Var;
        f((androidx.compose.ui.unit.e) z0Var.a(androidx.compose.ui.platform.o1.m()));
        d((androidx.compose.ui.unit.x) z0Var.a(androidx.compose.ui.platform.o1.u()));
        p((l5) z0Var.a(androidx.compose.ui.platform.o1.G()));
        k1 k1Var = this.H;
        if ((k1.c(k1Var) & 32768) != 0) {
            for (g0.d dVarL = k1Var.l(); dVarL != null; dVarL = dVarL.zb()) {
                if ((dVarL.Eb() & 32768) != 0) {
                    g0.d dVarS = dVarL;
                    androidx.compose.runtime.collection.d dVar = null;
                    while (dVarS != 0) {
                        if (dVarS instanceof androidx.compose.ui.node.h) {
                            g0.d dVarZ = ((androidx.compose.ui.node.h) dVarS).z();
                            if (dVarZ.Lb()) {
                                p1.e(dVarZ);
                            } else {
                                dVarZ.dc(true);
                            }
                        } else if ((dVarS.Eb() & 32768) != 0 && (dVarS instanceof m)) {
                            g0.d dVarJc = ((m) dVarS).jc();
                            int i10 = 0;
                            dVarS = dVarS;
                            while (dVarJc != null) {
                                if ((dVarJc.Eb() & 32768) != 0) {
                                    i10++;
                                    if (i10 == 1) {
                                        dVarS = dVarJc;
                                    } else {
                                        if (dVar == null) {
                                            dVar = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
                                        }
                                        if (dVarS != 0) {
                                            dVar.add(dVarS);
                                            dVarS = 0;
                                        }
                                        dVar.add(dVarJc);
                                    }
                                }
                                dVarJc = dVarJc.zb();
                                dVarS = dVarS;
                            }
                            if (i10 == 1) {
                            }
                        }
                        dVarS = k.s(dVar);
                    }
                }
                if ((dVarL.yb() & 32768) == 0) {
                    return;
                }
            }
        }
    }

    @qd.l
    public final q0 n0() {
        return this.I;
    }

    @qd.m
    public final Boolean n1() {
        x0 x0VarU = this.I.u();
        if (x0VarU != null) {
            return Boolean.valueOf(x0VarU.H3());
        }
        return null;
    }

    public final void n2(boolean z10) {
        this.f34659p1 = z10;
    }

    @Override // androidx.compose.ui.node.g
    @qd.l
    public androidx.compose.runtime.z0 o() {
        return this.D;
    }

    public final boolean o0() {
        return this.I.m();
    }

    public final boolean o1() {
        return this.f34664t;
    }

    public final void o2(@qd.m Function1<? super z1, Unit> function1) {
        this.Z = function1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v6 */
    @Override // androidx.compose.ui.node.g
    public void p(@qd.l l5 l5Var) {
        if (Intrinsics.g(this.C, l5Var)) {
            return;
        }
        this.C = l5Var;
        k1 k1Var = this.H;
        if ((k1.c(k1Var) & 16) != 0) {
            for (g0.d dVarL = k1Var.l(); dVarL != null; dVarL = dVarL.zb()) {
                if ((dVarL.Eb() & 16) != 0) {
                    g0.d dVarS = dVarL;
                    androidx.compose.runtime.collection.d dVar = null;
                    while (dVarS != 0) {
                        if (dVarS instanceof f2) {
                            ((f2) dVarS).ab();
                        } else if ((dVarS.Eb() & 16) != 0 && (dVarS instanceof m)) {
                            g0.d dVarJc = ((m) dVarS).jc();
                            int i10 = 0;
                            dVarS = dVarS;
                            while (dVarJc != null) {
                                if ((dVarJc.Eb() & 16) != 0) {
                                    i10++;
                                    if (i10 == 1) {
                                        dVarS = dVarJc;
                                    } else {
                                        if (dVar == null) {
                                            dVar = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
                                        }
                                        if (dVarS != 0) {
                                            dVar.add(dVarS);
                                            dVarS = 0;
                                        }
                                        dVar.add(dVarJc);
                                    }
                                }
                                dVarJc = dVarJc.zb();
                                dVarS = dVarS;
                            }
                            if (i10 == 1) {
                            }
                        }
                        dVarS = k.s(dVar);
                    }
                }
                if ((dVarL.yb() & 16) == 0) {
                    return;
                }
            }
        }
    }

    @qd.l
    public final e p0() {
        return this.I.n();
    }

    public final boolean p1() {
        return this.f34650i;
    }

    public final void p2(@qd.m Function1<? super z1, Unit> function1) {
        this.f34658p0 = function1;
    }

    @Override // androidx.compose.runtime.c0
    public void q() throws Throwable {
        androidx.compose.ui.spatial.j jVarM0;
        androidx.compose.ui.spatial.j jVarM02;
        if (!z()) {
            u0.a.g("onReuse is only expected on attached node");
        }
        AndroidViewHolder androidViewHolder = this.f34661q;
        if (androidViewHolder != null) {
            androidViewHolder.q();
        }
        androidx.compose.ui.layout.x0 x0Var = this.L;
        if (x0Var != null) {
            x0Var.q();
        }
        this.f34666v = false;
        if (this.f34660p2) {
            this.f34660p2 = false;
        } else {
            b2();
        }
        int i10 = this.f34643b;
        z1 z1Var = this.f34657p;
        if (z1Var != null && (jVarM02 = z1Var.m0()) != null) {
            jVarM02.v(this);
        }
        this.f34643b = androidx.compose.ui.semantics.y.d();
        z1 z1Var2 = this.f34657p;
        if (z1Var2 != null) {
            z1Var2.e0(this, i10);
        }
        this.H.A();
        this.H.G();
        if (this.H.s(8)) {
            i1();
        }
        a2(this);
        z1 z1Var3 = this.f34657p;
        if (z1Var3 != null) {
            z1Var3.m(this, i10);
        }
        z1 z1Var4 = this.f34657p;
        if (z1Var4 == null || (jVarM0 = z1Var4.m0()) == null) {
            return;
        }
        jVarM0.r(this);
    }

    public final boolean q0() {
        return this.I.r();
    }

    public final boolean q1(@qd.m androidx.compose.ui.unit.c cVar) {
        if (cVar == null || this.f34651j == null) {
            return false;
        }
        x0 x0VarU = this.I.u();
        Intrinsics.m(x0VarU);
        return x0VarU.v4(cVar.x());
    }

    public final void q2(long j10) {
        this.f34645d = j10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v6 */
    @Override // androidx.compose.ui.node.z1.b
    public void r() {
        y yVarM = this.H.m();
        boolean zJ = p1.j(4194304);
        g0.d dVarQ6 = yVarM.q6();
        if (!zJ && (dVarQ6 = dVarQ6.Hb()) == null) {
            return;
        }
        for (g0.d dVarK6 = yVarM.K6(zJ); dVarK6 != null && (dVarK6.yb() & 4194304) != 0; dVarK6 = dVarK6.zb()) {
            if ((dVarK6.Eb() & 4194304) != 0) {
                g0.d dVarS = dVarK6;
                androidx.compose.runtime.collection.d dVar = null;
                while (dVarS != 0) {
                    if (dVarS instanceof f0) {
                        ((f0) dVarS).G(this.H.m());
                    } else if ((dVarS.Eb() & 4194304) != 0 && (dVarS instanceof m)) {
                        g0.d dVarJc = ((m) dVarS).jc();
                        int i10 = 0;
                        dVarS = dVarS;
                        while (dVarJc != null) {
                            if ((dVarJc.Eb() & 4194304) != 0) {
                                i10++;
                                if (i10 == 1) {
                                    dVarS = dVarJc;
                                } else {
                                    if (dVar == null) {
                                        dVar = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
                                    }
                                    if (dVarS != 0) {
                                        dVar.add(dVarS);
                                        dVarS = 0;
                                    }
                                    dVar.add(dVarJc);
                                }
                            }
                            dVarJc = dVarJc.zb();
                            dVarS = dVarS;
                        }
                        if (i10 == 1) {
                        }
                    }
                    dVarS = k.s(dVar);
                }
            }
            if (dVarK6 == dVarQ6) {
                return;
            }
        }
    }

    public final boolean r0() {
        return this.I.t();
    }

    public final void r2(boolean z10) {
        this.f34646e = z10;
    }

    @Override // androidx.compose.ui.node.g
    @qd.l
    public androidx.compose.ui.layout.f1 s() {
        return this.f34669y;
    }

    @qd.m
    public final x0 s0() {
        return this.I.u();
    }

    public final void s1() {
        if (this.E == g.NotUsed) {
            E();
        }
        x0 x0VarU = this.I.u();
        Intrinsics.m(x0VarU);
        x0VarU.y4();
    }

    public final void s2(boolean z10) {
        this.f34647f = z10;
    }

    @qd.m
    public final l0 t0() {
        return this.f34651j;
    }

    public final void t1() {
        this.I.D();
    }

    public void t2(int i10) {
        this.f34643b = i10;
    }

    @qd.l
    public String toString() {
        return androidx.compose.ui.platform.q2.b(this, null) + " children: " + W().size() + " measurePolicy: " + this.f34669y + " deactivated: " + this.f34660p2;
    }

    @qd.l
    public final n0 u0() {
        return p0.c(this).D0();
    }

    public final void u1() {
        this.I.E();
    }

    public final void u2(boolean z10) {
        this.f34664t = z10;
    }

    @qd.l
    public final b1 v0() {
        return this.I.v();
    }

    public final void v1() {
        this.I.F();
    }

    public final void v2(@qd.m androidx.compose.ui.layout.x0 x0Var) {
        this.L = x0Var;
    }

    public final boolean w0() {
        return this.I.w();
    }

    public final void w1() {
        this.I.G();
    }

    public final void w2(boolean z10) {
        this.f34650i = z10;
    }

    @Override // androidx.compose.ui.semantics.u
    @qd.m
    public androidx.compose.ui.semantics.s x0() {
        if (z() && !this.f34660p2 && this.H.s(8)) {
            return this.f34665u;
        }
        return null;
    }

    public final int x1(int i10) {
        return G0().c(i10);
    }

    public final void x2() {
        if (this.f34652k > 0) {
            L1();
        }
    }

    @Override // androidx.compose.ui.semantics.u
    @qd.l
    public List<androidx.compose.ui.semantics.u> y0() {
        return W();
    }

    public final int y1(int i10) {
        return G0().d(i10);
    }

    @Override // androidx.compose.ui.layout.q0
    public boolean z() {
        return this.f34657p != null;
    }

    @Override // androidx.compose.ui.semantics.u
    public boolean z0() {
        return this.H.p().m7();
    }

    public final int z1(int i10) {
        return G0().e(i10);
    }

    public l0(boolean z10, int i10) {
        this.f34642a = z10;
        this.f34643b = i10;
        androidx.compose.ui.unit.r.f37255b.getClass();
        this.f34645d = androidx.compose.ui.unit.r.f37257d;
        this.f34646e = true;
        this.f34647f = true;
        this.f34653l = new i1<>(new androidx.compose.runtime.collection.d(new l0[16], 0), new i());
        this.f34667w = new androidx.compose.runtime.collection.d<>(new l0[16], 0);
        this.f34668x = true;
        this.f34669y = f34640y2;
        this.A = p0.f34748b;
        this.B = androidx.compose.ui.unit.x.Ltr;
        this.C = B2;
        this.D = androidx.compose.runtime.z0.J.a();
        g gVar = g.NotUsed;
        this.E = gVar;
        this.F = gVar;
        this.H = new k1(this);
        this.I = new q0(this);
        this.Q = true;
        this.X = androidx.compose.ui.g0.O;
    }

    @Override // androidx.compose.ui.layout.q0
    @qd.m
    public androidx.compose.ui.semantics.u Y() {
        return L0();
    }

    public /* synthetic */ l0(boolean z10, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? false : z10, (i11 & 2) != 0 ? androidx.compose.ui.semantics.y.d() : i10);
    }
}