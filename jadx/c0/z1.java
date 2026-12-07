package c0;

import kotlin.Metadata;
import org.apache.http.HttpStatus;

/* JADX INFO: compiled from: PaletteTokens.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0015\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0003\b¹\u0001\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u0005\u0010\bR\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0006\u001a\u0004\b\f\u0010\bR\u0017\u0010\u0011\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u0017\u0010\u0013\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0006\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0015\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0006\u001a\u0004\b\u0012\u0010\bR\u0017\u0010\u0017\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0006\u001a\u0004\b\u0014\u0010\bR\u0017\u0010\u0019\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0006\u001a\u0004\b\u0016\u0010\bR\u0017\u0010\u001b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0006\u001a\u0004\b\u0018\u0010\bR\u0017\u0010\u001d\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0006\u001a\u0004\b\u001a\u0010\bR\u0017\u0010\u001f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0006\u001a\u0004\b\u001c\u0010\bR\u0017\u0010!\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010\u0006\u001a\u0004\b\u001e\u0010\bR\u0017\u0010#\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010\u0006\u001a\u0004\b \u0010\bR\u0017\u0010%\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b$\u0010\u0006\u001a\u0004\b\"\u0010\bR\u0017\u0010'\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b&\u0010\u0006\u001a\u0004\b$\u0010\bR\u0017\u0010)\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b(\u0010\u0006\u001a\u0004\b&\u0010\bR\u0017\u0010+\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b*\u0010\u0006\u001a\u0004\b(\u0010\bR\u0017\u0010-\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b,\u0010\u0006\u001a\u0004\b*\u0010\bR\u0017\u0010/\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b.\u0010\u0006\u001a\u0004\b,\u0010\bR\u0017\u00101\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b0\u0010\u0006\u001a\u0004\b.\u0010\bR\u0017\u00103\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b2\u0010\u0006\u001a\u0004\b0\u0010\bR\u0017\u00105\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b4\u0010\u0006\u001a\u0004\b2\u0010\bR\u0017\u00107\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b6\u0010\u0006\u001a\u0004\b4\u0010\bR\u0017\u00109\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b8\u0010\u0006\u001a\u0004\b6\u0010\bR\u0017\u0010;\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b:\u0010\u0006\u001a\u0004\b8\u0010\bR\u0017\u0010=\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b<\u0010\u0006\u001a\u0004\b:\u0010\bR\u0017\u0010?\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b>\u0010\u0006\u001a\u0004\b<\u0010\bR\u0017\u0010A\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b@\u0010\u0006\u001a\u0004\b>\u0010\bR\u0017\u0010C\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bB\u0010\u0006\u001a\u0004\b@\u0010\bR\u0017\u0010E\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bD\u0010\u0006\u001a\u0004\bB\u0010\bR\u0017\u0010G\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bF\u0010\u0006\u001a\u0004\bD\u0010\bR\u0017\u0010I\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bH\u0010\u0006\u001a\u0004\bF\u0010\bR\u0017\u0010K\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bJ\u0010\u0006\u001a\u0004\bH\u0010\bR\u0017\u0010L\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0006\u001a\u0004\bJ\u0010\bR\u0017\u0010N\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bM\u0010\u0006\u001a\u0004\b\u0006\u0010\bR\u0017\u0010P\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bO\u0010\u0006\u001a\u0004\bM\u0010\bR\u0017\u0010R\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bQ\u0010\u0006\u001a\u0004\bO\u0010\bR\u0017\u0010T\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bS\u0010\u0006\u001a\u0004\bQ\u0010\bR\u0017\u0010V\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bU\u0010\u0006\u001a\u0004\bS\u0010\bR\u0017\u0010X\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bW\u0010\u0006\u001a\u0004\bU\u0010\bR\u0017\u0010Z\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bY\u0010\u0006\u001a\u0004\bW\u0010\bR\u0017\u0010\\\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b[\u0010\u0006\u001a\u0004\bY\u0010\bR\u0017\u0010^\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b]\u0010\u0006\u001a\u0004\b[\u0010\bR\u0017\u0010`\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b_\u0010\u0006\u001a\u0004\b]\u0010\bR\u0017\u0010b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\ba\u0010\u0006\u001a\u0004\b_\u0010\bR\u0017\u0010d\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bc\u0010\u0006\u001a\u0004\ba\u0010\bR\u0017\u0010f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\be\u0010\u0006\u001a\u0004\bc\u0010\bR\u0017\u0010h\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bg\u0010\u0006\u001a\u0004\be\u0010\bR\u0017\u0010j\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bi\u0010\u0006\u001a\u0004\bg\u0010\bR\u0017\u0010l\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bk\u0010\u0006\u001a\u0004\bi\u0010\bR\u0017\u0010n\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bm\u0010\u0006\u001a\u0004\bk\u0010\bR\u0017\u0010p\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bo\u0010\u0006\u001a\u0004\bm\u0010\bR\u0017\u0010r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bq\u0010\u0006\u001a\u0004\bo\u0010\bR\u0017\u0010t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bs\u0010\u0006\u001a\u0004\bq\u0010\bR\u0017\u0010v\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bu\u0010\u0006\u001a\u0004\bs\u0010\bR\u0017\u0010x\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bw\u0010\u0006\u001a\u0004\bu\u0010\bR\u0017\u0010z\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\by\u0010\u0006\u001a\u0004\bw\u0010\bR\u0017\u0010|\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b{\u0010\u0006\u001a\u0004\by\u0010\bR\u0017\u0010~\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b}\u0010\u0006\u001a\u0004\b{\u0010\bR\u0018\u0010\u0080\u0001\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u007f\u0010\u0006\u001a\u0004\b}\u0010\bR\u0019\u0010\u0082\u0001\u001a\u00020\u00048\u0006¢\u0006\r\n\u0005\b\u0081\u0001\u0010\u0006\u001a\u0004\b\u007f\u0010\bR\u001a\u0010\u0084\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b\u0083\u0001\u0010\u0006\u001a\u0005\b\u0081\u0001\u0010\bR\u001a\u0010\u0086\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b\u0085\u0001\u0010\u0006\u001a\u0005\b\u0083\u0001\u0010\bR\u001a\u0010\u0088\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b\u0087\u0001\u0010\u0006\u001a\u0005\b\u0085\u0001\u0010\bR\u001a\u0010\u008a\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b\u0089\u0001\u0010\u0006\u001a\u0005\b\u0087\u0001\u0010\bR\u001a\u0010\u008c\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b\u008b\u0001\u0010\u0006\u001a\u0005\b\u0089\u0001\u0010\bR\u001a\u0010\u008e\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b\u008d\u0001\u0010\u0006\u001a\u0005\b\u008b\u0001\u0010\bR\u001a\u0010\u0090\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b\u008f\u0001\u0010\u0006\u001a\u0005\b\u008d\u0001\u0010\bR\u001a\u0010\u0092\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b\u0091\u0001\u0010\u0006\u001a\u0005\b\u008f\u0001\u0010\bR\u001a\u0010\u0094\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b\u0093\u0001\u0010\u0006\u001a\u0005\b\u0091\u0001\u0010\bR\u001a\u0010\u0096\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b\u0095\u0001\u0010\u0006\u001a\u0005\b\u0093\u0001\u0010\bR\u001a\u0010\u0098\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b\u0097\u0001\u0010\u0006\u001a\u0005\b\u0095\u0001\u0010\bR\u001a\u0010\u009a\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b\u0099\u0001\u0010\u0006\u001a\u0005\b\u0097\u0001\u0010\bR\u001a\u0010\u009c\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b\u009b\u0001\u0010\u0006\u001a\u0005\b\u0099\u0001\u0010\bR\u001a\u0010\u009e\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b\u009d\u0001\u0010\u0006\u001a\u0005\b\u009b\u0001\u0010\bR\u001a\u0010 \u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b\u009f\u0001\u0010\u0006\u001a\u0005\b\u009d\u0001\u0010\bR\u001a\u0010¢\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b¡\u0001\u0010\u0006\u001a\u0005\b\u009f\u0001\u0010\bR\u001a\u0010¤\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b£\u0001\u0010\u0006\u001a\u0005\b¡\u0001\u0010\bR\u001a\u0010¦\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b¥\u0001\u0010\u0006\u001a\u0005\b£\u0001\u0010\bR\u001a\u0010¨\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b§\u0001\u0010\u0006\u001a\u0005\b¥\u0001\u0010\bR\u001a\u0010ª\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b©\u0001\u0010\u0006\u001a\u0005\b§\u0001\u0010\bR\u001a\u0010¬\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b«\u0001\u0010\u0006\u001a\u0005\b©\u0001\u0010\bR\u001a\u0010®\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b\u00ad\u0001\u0010\u0006\u001a\u0005\b«\u0001\u0010\bR\u001a\u0010°\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b¯\u0001\u0010\u0006\u001a\u0005\b\u00ad\u0001\u0010\bR\u001a\u0010²\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b±\u0001\u0010\u0006\u001a\u0005\b¯\u0001\u0010\bR\u001a\u0010´\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b³\u0001\u0010\u0006\u001a\u0005\b±\u0001\u0010\bR\u001a\u0010¶\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\bµ\u0001\u0010\u0006\u001a\u0005\b³\u0001\u0010\bR\u001a\u0010¸\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b·\u0001\u0010\u0006\u001a\u0005\bµ\u0001\u0010\bR\u001a\u0010º\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b¹\u0001\u0010\u0006\u001a\u0005\b·\u0001\u0010\bR\u001a\u0010¼\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b»\u0001\u0010\u0006\u001a\u0005\b¹\u0001\u0010\b¨\u0006½\u0001"}, d2 = {"Lc0/z1;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/h2;", "b", "J", "a", "()J", "Black", "c", "Error0", "d", "Error10", "e", "Error100", "f", "Error20", "g", "Error30", "h", "Error40", "i", "Error50", "j", "Error60", "k", "Error70", "l", "Error80", "m", "Error90", "n", "Error95", "o", "Error99", "p", "Neutral0", "q", "Neutral10", "r", "Neutral100", "s", "Neutral12", "t", "Neutral17", "u", "Neutral20", "v", "Neutral22", "w", "Neutral24", "x", "Neutral30", "y", "Neutral4", "z", "Neutral40", "A", "Neutral50", "B", "Neutral6", "C", "Neutral60", "D", "Neutral70", "E", "Neutral80", "F", "Neutral87", "G", "Neutral90", "H", "Neutral92", "I", "Neutral94", "Neutral95", "K", "Neutral96", "L", "Neutral98", "M", "Neutral99", "N", "NeutralVariant0", "O", "NeutralVariant10", "P", "NeutralVariant100", "Q", "NeutralVariant20", "R", "NeutralVariant30", "S", "NeutralVariant40", "T", "NeutralVariant50", "U", "NeutralVariant60", "V", "NeutralVariant70", "W", "NeutralVariant80", "X", "NeutralVariant90", "Y", "NeutralVariant95", "Z", "NeutralVariant99", "a0", "Primary0", "b0", "Primary10", "c0", "Primary100", "d0", "Primary20", "e0", "Primary30", "f0", "Primary40", "g0", "Primary50", "h0", "Primary60", "i0", "Primary70", "j0", "Primary80", "k0", "Primary90", "l0", "Primary95", "m0", "Primary99", "n0", "Secondary0", "o0", "Secondary10", "p0", "Secondary100", "q0", "Secondary20", "r0", "Secondary30", "s0", "Secondary40", "t0", "Secondary50", "u0", "Secondary60", "v0", "Secondary70", "w0", "Secondary80", "x0", "Secondary90", "y0", "Secondary95", "z0", "Secondary99", "A0", "Tertiary0", "B0", "Tertiary10", "C0", "Tertiary100", "D0", "Tertiary20", "E0", "Tertiary30", "F0", "Tertiary40", "G0", "Tertiary50", "H0", "Tertiary60", "I0", "Tertiary70", "J0", "Tertiary80", "K0", "Tertiary90", "L0", "Tertiary95", "M0", "Tertiary99", "N0", "White", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class z1 {
    public static final int O0 = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final z1 f68458a = new z1();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f68460b = androidx.compose.ui.graphics.j2.f(0, 0, 0, 0, 8, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f68462c = androidx.compose.ui.graphics.j2.f(0, 0, 0, 0, 8, null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f68464d = androidx.compose.ui.graphics.j2.f(65, 14, 11, 0, 8, null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final long f68466e = androidx.compose.ui.graphics.j2.f(255, 255, 255, 0, 8, null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final long f68468f = androidx.compose.ui.graphics.j2.f(96, 20, 16, 0, 8, null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final long f68470g = androidx.compose.ui.graphics.j2.f(140, 29, 24, 0, 8, null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final long f68472h = androidx.compose.ui.graphics.j2.f(org.objectweb.asm.w.f117706n3, 38, 30, 0, 8, null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final long f68474i = androidx.compose.ui.graphics.j2.f(220, 54, 46, 0, 8, null);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final long f68476j = androidx.compose.ui.graphics.j2.f(228, 105, 98, 0, 8, null);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final long f68478k = androidx.compose.ui.graphics.j2.f(236, org.objectweb.asm.w.G2, org.objectweb.asm.w.C2, 0, 8, null);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final long f68480l = androidx.compose.ui.graphics.j2.f(242, 184, org.objectweb.asm.w.f117716p3, 0, 8, null);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final long f68482m = androidx.compose.ui.graphics.j2.f(249, 222, 220, 0, 8, null);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final long f68484n = androidx.compose.ui.graphics.j2.f(252, 238, 238, 0, 8, null);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final long f68486o = androidx.compose.ui.graphics.j2.f(255, 251, 249, 0, 8, null);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final long f68488p = androidx.compose.ui.graphics.j2.f(0, 0, 0, 0, 8, null);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final long f68490q = androidx.compose.ui.graphics.j2.f(29, 27, 32, 0, 8, null);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final long f68492r = androidx.compose.ui.graphics.j2.f(255, 255, 255, 0, 8, null);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final long f68494s = androidx.compose.ui.graphics.j2.f(33, 31, 38, 0, 8, null);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final long f68496t = androidx.compose.ui.graphics.j2.f(43, 41, 48, 0, 8, null);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final long f68498u = androidx.compose.ui.graphics.j2.f(50, 47, 53, 0, 8, null);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final long f68500v = androidx.compose.ui.graphics.j2.f(54, 52, 59, 0, 8, null);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final long f68502w = androidx.compose.ui.graphics.j2.f(59, 56, 62, 0, 8, null);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final long f68504x = androidx.compose.ui.graphics.j2.f(72, 70, 76, 0, 8, null);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final long f68506y = androidx.compose.ui.graphics.j2.f(15, 13, 19, 0, 8, null);

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final long f68508z = androidx.compose.ui.graphics.j2.f(96, 93, 100, 0, 8, null);
    private static final long A = androidx.compose.ui.graphics.j2.f(org.objectweb.asm.w.f117675h2, org.objectweb.asm.w.f117660e2, 125, 0, 8, null);
    private static final long B = androidx.compose.ui.graphics.j2.f(20, 18, 24, 0, 8, null);
    private static final long C = androidx.compose.ui.graphics.j2.f(org.objectweb.asm.w.H2, org.objectweb.asm.w.D2, 150, 0, 8, null);
    private static final long D = androidx.compose.ui.graphics.j2.f(org.objectweb.asm.w.f117681i3, org.objectweb.asm.w.f117656d3, org.objectweb.asm.w.f117696l3, 0, 8, null);
    private static final long E = androidx.compose.ui.graphics.j2.f(202, org.objectweb.asm.w.E3, HttpStatus.SC_RESET_CONTENT, 0, 8, null);
    private static final long F = androidx.compose.ui.graphics.j2.f(222, 216, 225, 0, 8, null);
    private static final long G = androidx.compose.ui.graphics.j2.f(230, 224, 233, 0, 8, null);
    private static final long H = androidx.compose.ui.graphics.j2.f(236, 230, androidx.media3.extractor.ts.c0.A, 0, 8, null);
    private static final long I = androidx.compose.ui.graphics.j2.f(243, 237, 247, 0, 8, null);
    private static final long J = androidx.compose.ui.graphics.j2.f(245, 239, 247, 0, 8, null);
    private static final long K = androidx.compose.ui.graphics.j2.f(247, 242, 250, 0, 8, null);
    private static final long L = androidx.compose.ui.graphics.j2.f(254, 247, 255, 0, 8, null);
    private static final long M = androidx.compose.ui.graphics.j2.f(255, 251, 255, 0, 8, null);
    private static final long N = androidx.compose.ui.graphics.j2.f(0, 0, 0, 0, 8, null);
    private static final long O = androidx.compose.ui.graphics.j2.f(29, 26, 34, 0, 8, null);
    private static final long P = androidx.compose.ui.graphics.j2.f(255, 255, 255, 0, 8, null);
    private static final long Q = androidx.compose.ui.graphics.j2.f(50, 47, 55, 0, 8, null);
    private static final long R = androidx.compose.ui.graphics.j2.f(73, 69, 79, 0, 8, null);
    private static final long S = androidx.compose.ui.graphics.j2.f(96, 93, 102, 0, 8, null);
    private static final long T = androidx.compose.ui.graphics.j2.f(org.objectweb.asm.w.f117675h2, 116, 126, 0, 8, null);
    private static final long U = androidx.compose.ui.graphics.j2.f(org.objectweb.asm.w.H2, org.objectweb.asm.w.D2, 153, 0, 8, null);
    private static final long V = androidx.compose.ui.graphics.j2.f(org.objectweb.asm.w.f117681i3, org.objectweb.asm.w.f117656d3, org.objectweb.asm.w.f117711o3, 0, 8, null);
    private static final long W = androidx.compose.ui.graphics.j2.f(202, 196, 208, 0, 8, null);
    private static final long X = androidx.compose.ui.graphics.j2.f(231, 224, 236, 0, 8, null);
    private static final long Y = androidx.compose.ui.graphics.j2.f(245, 238, 250, 0, 8, null);
    private static final long Z = androidx.compose.ui.graphics.j2.f(255, 251, 254, 0, 8, null);

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private static final long f68459a0 = androidx.compose.ui.graphics.j2.f(0, 0, 0, 0, 8, null);

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private static final long f68461b0 = androidx.compose.ui.graphics.j2.f(33, 0, 93, 0, 8, null);

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private static final long f68463c0 = androidx.compose.ui.graphics.j2.f(255, 255, 255, 0, 8, null);

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private static final long f68465d0 = androidx.compose.ui.graphics.j2.f(56, 30, org.objectweb.asm.w.f117640a2, 0, 8, null);

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private static final long f68467e0 = androidx.compose.ui.graphics.j2.f(79, 55, 139, 0, 8, null);

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private static final long f68469f0 = androidx.compose.ui.graphics.j2.f(org.objectweb.asm.w.P1, 80, org.objectweb.asm.w.Y2, 0, 8, null);

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private static final long f68471g0 = androidx.compose.ui.graphics.j2.f(127, org.objectweb.asm.w.P1, org.objectweb.asm.w.f117761y3, 0, 8, null);

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private static final long f68473h0 = androidx.compose.ui.graphics.j2.f(org.objectweb.asm.w.O2, 130, 219, 0, 8, null);

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private static final long f68475i0 = androidx.compose.ui.graphics.j2.f(org.objectweb.asm.w.f117721q3, org.objectweb.asm.w.R2, 248, 0, 8, null);

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private static final long f68477j0 = androidx.compose.ui.graphics.j2.f(208, 188, 255, 0, 8, null);

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private static final long f68479k0 = androidx.compose.ui.graphics.j2.f(234, 221, 255, 0, 8, null);

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private static final long f68481l0 = androidx.compose.ui.graphics.j2.f(246, 237, 255, 0, 8, null);

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private static final long f68483m0 = androidx.compose.ui.graphics.j2.f(255, 251, 254, 0, 8, null);

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private static final long f68485n0 = androidx.compose.ui.graphics.j2.f(0, 0, 0, 0, 8, null);

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private static final long f68487o0 = androidx.compose.ui.graphics.j2.f(29, 25, 43, 0, 8, null);

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private static final long f68489p0 = androidx.compose.ui.graphics.j2.f(255, 255, 255, 0, 8, null);

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private static final long f68491q0 = androidx.compose.ui.graphics.j2.f(51, 45, 65, 0, 8, null);

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private static final long f68493r0 = androidx.compose.ui.graphics.j2.f(74, 68, 88, 0, 8, null);

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private static final long f68495s0 = androidx.compose.ui.graphics.j2.f(98, 91, org.objectweb.asm.w.Z1, 0, 8, null);

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private static final long f68497t0 = androidx.compose.ui.graphics.j2.f(122, org.objectweb.asm.w.f117640a2, org.objectweb.asm.w.f117755x2, 0, 8, null);

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private static final long f68499u0 = androidx.compose.ui.graphics.j2.f(org.objectweb.asm.w.J2, org.objectweb.asm.w.B2, org.objectweb.asm.w.Z2, 0, 8, null);

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private static final long f68501v0 = androidx.compose.ui.graphics.j2.f(176, org.objectweb.asm.w.f117646b3, 192, 0, 8, null);

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private static final long f68503w0 = androidx.compose.ui.graphics.j2.f(204, org.objectweb.asm.w.C3, 220, 0, 8, null);

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private static final long f68505x0 = androidx.compose.ui.graphics.j2.f(232, 222, 248, 0, 8, null);

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private static final long f68507y0 = androidx.compose.ui.graphics.j2.f(246, 237, 255, 0, 8, null);

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private static final long f68509z0 = androidx.compose.ui.graphics.j2.f(255, 251, 254, 0, 8, null);
    private static final long A0 = androidx.compose.ui.graphics.j2.f(0, 0, 0, 0, 8, null);
    private static final long B0 = androidx.compose.ui.graphics.j2.f(49, 17, 29, 0, 8, null);
    private static final long C0 = androidx.compose.ui.graphics.j2.f(255, 255, 255, 0, 8, null);
    private static final long D0 = androidx.compose.ui.graphics.j2.f(73, 37, 50, 0, 8, null);
    private static final long E0 = androidx.compose.ui.graphics.j2.f(99, 59, 72, 0, 8, null);
    private static final long F0 = androidx.compose.ui.graphics.j2.f(125, 82, 96, 0, 8, null);
    private static final long G0 = androidx.compose.ui.graphics.j2.f(152, 105, org.objectweb.asm.w.f117665f2, 0, 8, null);
    private static final long H0 = androidx.compose.ui.graphics.j2.f(org.objectweb.asm.w.f117716p3, 131, org.objectweb.asm.w.G2, 0, 8, null);
    private static final long I0 = androidx.compose.ui.graphics.j2.f(210, org.objectweb.asm.w.R2, 172, 0, 8, null);
    private static final long J0 = androidx.compose.ui.graphics.j2.f(239, 184, 200, 0, 8, null);
    private static final long K0 = androidx.compose.ui.graphics.j2.f(255, 216, 228, 0, 8, null);
    private static final long L0 = androidx.compose.ui.graphics.j2.f(255, 236, 241, 0, 8, null);
    private static final long M0 = androidx.compose.ui.graphics.j2.f(255, 251, 250, 0, 8, null);
    private static final long N0 = androidx.compose.ui.graphics.j2.f(255, 255, 255, 0, 8, null);

    private z1() {
    }

    public final long A() {
        return B;
    }

    public final long A0() {
        return B0;
    }

    public final long B() {
        return C;
    }

    public final long B0() {
        return C0;
    }

    public final long C() {
        return D;
    }

    public final long C0() {
        return D0;
    }

    public final long D() {
        return E;
    }

    public final long D0() {
        return E0;
    }

    public final long E() {
        return F;
    }

    public final long E0() {
        return F0;
    }

    public final long F() {
        return G;
    }

    public final long F0() {
        return G0;
    }

    public final long G() {
        return H;
    }

    public final long G0() {
        return H0;
    }

    public final long H() {
        return I;
    }

    public final long H0() {
        return I0;
    }

    public final long I() {
        return J;
    }

    public final long I0() {
        return J0;
    }

    public final long J() {
        return K;
    }

    public final long J0() {
        return K0;
    }

    public final long K() {
        return L;
    }

    public final long K0() {
        return L0;
    }

    public final long L() {
        return M;
    }

    public final long L0() {
        return M0;
    }

    public final long M() {
        return N;
    }

    public final long M0() {
        return N0;
    }

    public final long N() {
        return O;
    }

    public final long O() {
        return P;
    }

    public final long P() {
        return Q;
    }

    public final long Q() {
        return R;
    }

    public final long R() {
        return S;
    }

    public final long S() {
        return T;
    }

    public final long T() {
        return U;
    }

    public final long U() {
        return V;
    }

    public final long V() {
        return W;
    }

    public final long W() {
        return X;
    }

    public final long X() {
        return Y;
    }

    public final long Y() {
        return Z;
    }

    public final long Z() {
        return f68459a0;
    }

    public final long a() {
        return f68460b;
    }

    public final long a0() {
        return f68461b0;
    }

    public final long b() {
        return f68462c;
    }

    public final long b0() {
        return f68463c0;
    }

    public final long c() {
        return f68464d;
    }

    public final long c0() {
        return f68465d0;
    }

    public final long d() {
        return f68466e;
    }

    public final long d0() {
        return f68467e0;
    }

    public final long e() {
        return f68468f;
    }

    public final long e0() {
        return f68469f0;
    }

    public final long f() {
        return f68470g;
    }

    public final long f0() {
        return f68471g0;
    }

    public final long g() {
        return f68472h;
    }

    public final long g0() {
        return f68473h0;
    }

    public final long h() {
        return f68474i;
    }

    public final long h0() {
        return f68475i0;
    }

    public final long i() {
        return f68476j;
    }

    public final long i0() {
        return f68477j0;
    }

    public final long j() {
        return f68478k;
    }

    public final long j0() {
        return f68479k0;
    }

    public final long k() {
        return f68480l;
    }

    public final long k0() {
        return f68481l0;
    }

    public final long l() {
        return f68482m;
    }

    public final long l0() {
        return f68483m0;
    }

    public final long m() {
        return f68484n;
    }

    public final long m0() {
        return f68485n0;
    }

    public final long n() {
        return f68486o;
    }

    public final long n0() {
        return f68487o0;
    }

    public final long o() {
        return f68488p;
    }

    public final long o0() {
        return f68489p0;
    }

    public final long p() {
        return f68490q;
    }

    public final long p0() {
        return f68491q0;
    }

    public final long q() {
        return f68492r;
    }

    public final long q0() {
        return f68493r0;
    }

    public final long r() {
        return f68494s;
    }

    public final long r0() {
        return f68495s0;
    }

    public final long s() {
        return f68496t;
    }

    public final long s0() {
        return f68497t0;
    }

    public final long t() {
        return f68498u;
    }

    public final long t0() {
        return f68499u0;
    }

    public final long u() {
        return f68500v;
    }

    public final long u0() {
        return f68501v0;
    }

    public final long v() {
        return f68502w;
    }

    public final long v0() {
        return f68503w0;
    }

    public final long w() {
        return f68504x;
    }

    public final long w0() {
        return f68505x0;
    }

    public final long x() {
        return f68506y;
    }

    public final long x0() {
        return f68507y0;
    }

    public final long y() {
        return f68508z;
    }

    public final long y0() {
        return f68509z0;
    }

    public final long z() {
        return A;
    }

    public final long z0() {
        return A0;
    }
}