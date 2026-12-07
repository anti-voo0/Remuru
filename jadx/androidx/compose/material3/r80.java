package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: TonalPalette.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0011\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0003\b²\u0001\b\u0001\u0018\u00002\u00020\u0001B¿\u0005\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u0002\u0012\u0006\u0010\u0011\u001a\u00020\u0002\u0012\u0006\u0010\u0012\u001a\u00020\u0002\u0012\u0006\u0010\u0013\u001a\u00020\u0002\u0012\u0006\u0010\u0014\u001a\u00020\u0002\u0012\u0006\u0010\u0015\u001a\u00020\u0002\u0012\u0006\u0010\u0016\u001a\u00020\u0002\u0012\u0006\u0010\u0017\u001a\u00020\u0002\u0012\u0006\u0010\u0018\u001a\u00020\u0002\u0012\u0006\u0010\u0019\u001a\u00020\u0002\u0012\u0006\u0010\u001a\u001a\u00020\u0002\u0012\u0006\u0010\u001b\u001a\u00020\u0002\u0012\u0006\u0010\u001c\u001a\u00020\u0002\u0012\u0006\u0010\u001d\u001a\u00020\u0002\u0012\u0006\u0010\u001e\u001a\u00020\u0002\u0012\u0006\u0010\u001f\u001a\u00020\u0002\u0012\u0006\u0010 \u001a\u00020\u0002\u0012\u0006\u0010!\u001a\u00020\u0002\u0012\u0006\u0010\"\u001a\u00020\u0002\u0012\u0006\u0010#\u001a\u00020\u0002\u0012\u0006\u0010$\u001a\u00020\u0002\u0012\u0006\u0010%\u001a\u00020\u0002\u0012\u0006\u0010&\u001a\u00020\u0002\u0012\u0006\u0010'\u001a\u00020\u0002\u0012\u0006\u0010(\u001a\u00020\u0002\u0012\u0006\u0010)\u001a\u00020\u0002\u0012\u0006\u0010*\u001a\u00020\u0002\u0012\u0006\u0010+\u001a\u00020\u0002\u0012\u0006\u0010,\u001a\u00020\u0002\u0012\u0006\u0010-\u001a\u00020\u0002\u0012\u0006\u0010.\u001a\u00020\u0002\u0012\u0006\u0010/\u001a\u00020\u0002\u0012\u0006\u00100\u001a\u00020\u0002\u0012\u0006\u00101\u001a\u00020\u0002\u0012\u0006\u00102\u001a\u00020\u0002\u0012\u0006\u00103\u001a\u00020\u0002\u0012\u0006\u00104\u001a\u00020\u0002\u0012\u0006\u00105\u001a\u00020\u0002\u0012\u0006\u00106\u001a\u00020\u0002\u0012\u0006\u00107\u001a\u00020\u0002\u0012\u0006\u00108\u001a\u00020\u0002\u0012\u0006\u00109\u001a\u00020\u0002\u0012\u0006\u0010:\u001a\u00020\u0002\u0012\u0006\u0010;\u001a\u00020\u0002\u0012\u0006\u0010<\u001a\u00020\u0002\u0012\u0006\u0010=\u001a\u00020\u0002\u0012\u0006\u0010>\u001a\u00020\u0002\u0012\u0006\u0010?\u001a\u00020\u0002\u0012\u0006\u0010@\u001a\u00020\u0002\u0012\u0006\u0010A\u001a\u00020\u0002\u0012\u0006\u0010B\u001a\u00020\u0002\u0012\u0006\u0010C\u001a\u00020\u0002\u0012\u0006\u0010D\u001a\u00020\u0002\u0012\u0006\u0010E\u001a\u00020\u0002\u0012\u0006\u0010F\u001a\u00020\u0002\u0012\u0006\u0010G\u001a\u00020\u0002\u0012\u0006\u0010H\u001a\u00020\u0002\u0012\u0006\u0010I\u001a\u00020\u0002\u0012\u0006\u0010J\u001a\u00020\u0002\u0012\u0006\u0010K\u001a\u00020\u0002\u0012\u0006\u0010L\u001a\u00020\u0002\u0012\u0006\u0010M\u001a\u00020\u0002\u0012\u0006\u0010N\u001a\u00020\u0002\u0012\u0006\u0010O\u001a\u00020\u0002\u0012\u0006\u0010P\u001a\u00020\u0002\u0012\u0006\u0010Q\u001a\u00020\u0002\u0012\u0006\u0010R\u001a\u00020\u0002\u0012\u0006\u0010S\u001a\u00020\u0002\u0012\u0006\u0010T\u001a\u00020\u0002\u0012\u0006\u0010U\u001a\u00020\u0002\u0012\u0006\u0010V\u001a\u00020\u0002\u0012\u0006\u0010W\u001a\u00020\u0002\u0012\u0006\u0010X\u001a\u00020\u0002\u0012\u0006\u0010Y\u001a\u00020\u0002¢\u0006\u0004\bZ\u0010[R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b`\u0010]\u001a\u0004\ba\u0010_R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b^\u0010]\u001a\u0004\bb\u0010_R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bc\u0010]\u001a\u0004\bd\u0010_R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\be\u0010]\u001a\u0004\bf\u0010_R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bg\u0010]\u001a\u0004\bh\u0010_R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bi\u0010]\u001a\u0004\bj\u0010_R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bk\u0010]\u001a\u0004\bl\u0010_R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bm\u0010]\u001a\u0004\bn\u0010_R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bo\u0010]\u001a\u0004\bp\u0010_R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bq\u0010]\u001a\u0004\br\u0010_R\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bs\u0010]\u001a\u0004\bt\u0010_R\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bu\u0010]\u001a\u0004\bs\u0010_R\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bt\u0010]\u001a\u0004\bq\u0010_R\u0017\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\br\u0010]\u001a\u0004\bm\u0010_R\u0017\u0010\u0012\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bp\u0010]\u001a\u0004\bk\u0010_R\u0017\u0010\u0013\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bn\u0010]\u001a\u0004\bi\u0010_R\u0017\u0010\u0014\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bl\u0010]\u001a\u0004\bg\u0010_R\u0017\u0010\u0015\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bj\u0010]\u001a\u0004\be\u0010_R\u0017\u0010\u0016\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bh\u0010]\u001a\u0004\bc\u0010_R\u0017\u0010\u0017\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bf\u0010]\u001a\u0004\b`\u0010_R\u0017\u0010\u0018\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bd\u0010]\u001a\u0004\bu\u0010_R\u0017\u0010\u0019\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bb\u0010]\u001a\u0004\bo\u0010_R\u0017\u0010\u001a\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\ba\u0010]\u001a\u0004\b\\\u0010_R\u0017\u0010\u001b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bv\u0010]\u001a\u0004\bw\u0010_R\u0017\u0010\u001c\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bx\u0010]\u001a\u0004\by\u0010_R\u0017\u0010\u001d\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bw\u0010]\u001a\u0004\bz\u0010_R\u0017\u0010\u001e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b{\u0010]\u001a\u0004\b|\u0010_R\u0017\u0010\u001f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b}\u0010]\u001a\u0004\b~\u0010_R\u0018\u0010 \u001a\u00020\u00028\u0006¢\u0006\r\n\u0004\b\u007f\u0010]\u001a\u0005\b\u0080\u0001\u0010_R\u0019\u0010!\u001a\u00020\u00028\u0006¢\u0006\u000e\n\u0005\b\u0081\u0001\u0010]\u001a\u0005\b\u0082\u0001\u0010_R\u0019\u0010\"\u001a\u00020\u00028\u0006¢\u0006\u000e\n\u0005\b\u0083\u0001\u0010]\u001a\u0005\b\u0084\u0001\u0010_R\u0019\u0010#\u001a\u00020\u00028\u0006¢\u0006\u000e\n\u0005\b\u0085\u0001\u0010]\u001a\u0005\b\u0086\u0001\u0010_R\u0019\u0010$\u001a\u00020\u00028\u0006¢\u0006\u000e\n\u0005\b\u0087\u0001\u0010]\u001a\u0005\b\u0088\u0001\u0010_R\u0019\u0010%\u001a\u00020\u00028\u0006¢\u0006\u000e\n\u0005\b\u0089\u0001\u0010]\u001a\u0005\b\u008a\u0001\u0010_R\u0018\u0010&\u001a\u00020\u00028\u0006¢\u0006\r\n\u0004\b]\u0010]\u001a\u0005\b\u008b\u0001\u0010_R\u0018\u0010'\u001a\u00020\u00028\u0006¢\u0006\r\n\u0005\b\u008c\u0001\u0010]\u001a\u0004\b]\u0010_R\u0019\u0010(\u001a\u00020\u00028\u0006¢\u0006\u000e\n\u0005\b\u008b\u0001\u0010]\u001a\u0005\b\u0089\u0001\u0010_R\u0019\u0010)\u001a\u00020\u00028\u0006¢\u0006\u000e\n\u0005\b\u008a\u0001\u0010]\u001a\u0005\b\u0085\u0001\u0010_R\u0019\u0010*\u001a\u00020\u00028\u0006¢\u0006\u000e\n\u0005\b\u0088\u0001\u0010]\u001a\u0005\b\u0083\u0001\u0010_R\u0019\u0010+\u001a\u00020\u00028\u0006¢\u0006\u000e\n\u0005\b\u0086\u0001\u0010]\u001a\u0005\b\u0081\u0001\u0010_R\u0018\u0010,\u001a\u00020\u00028\u0006¢\u0006\r\n\u0005\b\u0084\u0001\u0010]\u001a\u0004\b\u007f\u0010_R\u0018\u0010-\u001a\u00020\u00028\u0006¢\u0006\r\n\u0005\b\u0082\u0001\u0010]\u001a\u0004\b}\u0010_R\u0018\u0010.\u001a\u00020\u00028\u0006¢\u0006\r\n\u0005\b\u0080\u0001\u0010]\u001a\u0004\b{\u0010_R\u0017\u0010/\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b~\u0010]\u001a\u0004\bx\u0010_R\u0018\u00100\u001a\u00020\u00028\u0006¢\u0006\r\n\u0004\b|\u0010]\u001a\u0005\b\u008c\u0001\u0010_R\u0018\u00101\u001a\u00020\u00028\u0006¢\u0006\r\n\u0004\bz\u0010]\u001a\u0005\b\u0087\u0001\u0010_R\u0017\u00102\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\by\u0010]\u001a\u0004\bv\u0010_R\u0019\u00103\u001a\u00020\u00028\u0006¢\u0006\u000e\n\u0005\b\u008d\u0001\u0010]\u001a\u0005\b\u008e\u0001\u0010_R\u0019\u00104\u001a\u00020\u00028\u0006¢\u0006\u000e\n\u0005\b\u008f\u0001\u0010]\u001a\u0005\b\u0090\u0001\u0010_R\u0019\u00105\u001a\u00020\u00028\u0006¢\u0006\u000e\n\u0005\b\u008e\u0001\u0010]\u001a\u0005\b\u0091\u0001\u0010_R\u0019\u00106\u001a\u00020\u00028\u0006¢\u0006\u000e\n\u0005\b\u0092\u0001\u0010]\u001a\u0005\b\u0093\u0001\u0010_R\u0019\u00107\u001a\u00020\u00028\u0006¢\u0006\u000e\n\u0005\b\u0094\u0001\u0010]\u001a\u0005\b\u0095\u0001\u0010_R\u0019\u00108\u001a\u00020\u00028\u0006¢\u0006\u000e\n\u0005\b\u0096\u0001\u0010]\u001a\u0005\b\u0097\u0001\u0010_R\u0019\u00109\u001a\u00020\u00028\u0006¢\u0006\u000e\n\u0005\b\u0098\u0001\u0010]\u001a\u0005\b\u0099\u0001\u0010_R\u0019\u0010:\u001a\u00020\u00028\u0006¢\u0006\u000e\n\u0005\b\u0099\u0001\u0010]\u001a\u0005\b\u0098\u0001\u0010_R\u0019\u0010;\u001a\u00020\u00028\u0006¢\u0006\u000e\n\u0005\b\u0097\u0001\u0010]\u001a\u0005\b\u0096\u0001\u0010_R\u0019\u0010<\u001a\u00020\u00028\u0006¢\u0006\u000e\n\u0005\b\u0095\u0001\u0010]\u001a\u0005\b\u0094\u0001\u0010_R\u0019\u0010=\u001a\u00020\u00028\u0006¢\u0006\u000e\n\u0005\b\u0093\u0001\u0010]\u001a\u0005\b\u0092\u0001\u0010_R\u0019\u0010>\u001a\u00020\u00028\u0006¢\u0006\u000e\n\u0005\b\u0091\u0001\u0010]\u001a\u0005\b\u008f\u0001\u0010_R\u0019\u0010?\u001a\u00020\u00028\u0006¢\u0006\u000e\n\u0005\b\u0090\u0001\u0010]\u001a\u0005\b\u008d\u0001\u0010_R\u0019\u0010@\u001a\u00020\u00028\u0006¢\u0006\u000e\n\u0005\b\u009a\u0001\u0010]\u001a\u0005\b\u009b\u0001\u0010_R\u0019\u0010A\u001a\u00020\u00028\u0006¢\u0006\u000e\n\u0005\b\u009c\u0001\u0010]\u001a\u0005\b\u009d\u0001\u0010_R\u0019\u0010B\u001a\u00020\u00028\u0006¢\u0006\u000e\n\u0005\b\u009b\u0001\u0010]\u001a\u0005\b\u009e\u0001\u0010_R\u0019\u0010C\u001a\u00020\u00028\u0006¢\u0006\u000e\n\u0005\b\u009f\u0001\u0010]\u001a\u0005\b \u0001\u0010_R\u0019\u0010D\u001a\u00020\u00028\u0006¢\u0006\u000e\n\u0005\b¡\u0001\u0010]\u001a\u0005\b¢\u0001\u0010_R\u0019\u0010E\u001a\u00020\u00028\u0006¢\u0006\u000e\n\u0005\b£\u0001\u0010]\u001a\u0005\b¤\u0001\u0010_R\u0019\u0010F\u001a\u00020\u00028\u0006¢\u0006\u000e\n\u0005\b¥\u0001\u0010]\u001a\u0005\b¦\u0001\u0010_R\u0019\u0010G\u001a\u00020\u00028\u0006¢\u0006\u000e\n\u0005\b¦\u0001\u0010]\u001a\u0005\b¥\u0001\u0010_R\u0019\u0010H\u001a\u00020\u00028\u0006¢\u0006\u000e\n\u0005\b¤\u0001\u0010]\u001a\u0005\b£\u0001\u0010_R\u0019\u0010I\u001a\u00020\u00028\u0006¢\u0006\u000e\n\u0005\b¢\u0001\u0010]\u001a\u0005\b¡\u0001\u0010_R\u0019\u0010J\u001a\u00020\u00028\u0006¢\u0006\u000e\n\u0005\b \u0001\u0010]\u001a\u0005\b\u009f\u0001\u0010_R\u0019\u0010K\u001a\u00020\u00028\u0006¢\u0006\u000e\n\u0005\b\u009e\u0001\u0010]\u001a\u0005\b\u009c\u0001\u0010_R\u0019\u0010L\u001a\u00020\u00028\u0006¢\u0006\u000e\n\u0005\b\u009d\u0001\u0010]\u001a\u0005\b\u009a\u0001\u0010_R\u0019\u0010M\u001a\u00020\u00028\u0006¢\u0006\u000e\n\u0005\b§\u0001\u0010]\u001a\u0005\b¨\u0001\u0010_R\u0019\u0010N\u001a\u00020\u00028\u0006¢\u0006\u000e\n\u0005\b©\u0001\u0010]\u001a\u0005\bª\u0001\u0010_R\u0019\u0010O\u001a\u00020\u00028\u0006¢\u0006\u000e\n\u0005\b¨\u0001\u0010]\u001a\u0005\b«\u0001\u0010_R\u0019\u0010P\u001a\u00020\u00028\u0006¢\u0006\u000e\n\u0005\b¬\u0001\u0010]\u001a\u0005\b\u00ad\u0001\u0010_R\u0019\u0010Q\u001a\u00020\u00028\u0006¢\u0006\u000e\n\u0005\b®\u0001\u0010]\u001a\u0005\b¯\u0001\u0010_R\u0019\u0010R\u001a\u00020\u00028\u0006¢\u0006\u000e\n\u0005\b°\u0001\u0010]\u001a\u0005\b±\u0001\u0010_R\u0019\u0010S\u001a\u00020\u00028\u0006¢\u0006\u000e\n\u0005\b²\u0001\u0010]\u001a\u0005\b³\u0001\u0010_R\u0019\u0010T\u001a\u00020\u00028\u0006¢\u0006\u000e\n\u0005\b³\u0001\u0010]\u001a\u0005\b²\u0001\u0010_R\u0019\u0010U\u001a\u00020\u00028\u0006¢\u0006\u000e\n\u0005\b±\u0001\u0010]\u001a\u0005\b°\u0001\u0010_R\u0019\u0010V\u001a\u00020\u00028\u0006¢\u0006\u000e\n\u0005\b¯\u0001\u0010]\u001a\u0005\b®\u0001\u0010_R\u0019\u0010W\u001a\u00020\u00028\u0006¢\u0006\u000e\n\u0005\b\u00ad\u0001\u0010]\u001a\u0005\b¬\u0001\u0010_R\u0019\u0010X\u001a\u00020\u00028\u0006¢\u0006\u000e\n\u0005\b«\u0001\u0010]\u001a\u0005\b©\u0001\u0010_R\u0019\u0010Y\u001a\u00020\u00028\u0006¢\u0006\u000e\n\u0005\bª\u0001\u0010]\u001a\u0005\b§\u0001\u0010_¨\u0006´\u0001"}, d2 = {"Landroidx/compose/material3/r80;", "", "Landroidx/compose/ui/graphics/h2;", "neutral100", "neutral99", "neutral98", "neutral96", "neutral95", "neutral94", "neutral92", "neutral90", "neutral87", "neutral80", "neutral70", "neutral60", "neutral50", "neutral40", "neutral30", "neutral24", "neutral22", "neutral20", "neutral17", "neutral12", "neutral10", "neutral6", "neutral4", "neutral0", "neutralVariant100", "neutralVariant99", "neutralVariant98", "neutralVariant96", "neutralVariant95", "neutralVariant94", "neutralVariant92", "neutralVariant90", "neutralVariant87", "neutralVariant80", "neutralVariant70", "neutralVariant60", "neutralVariant50", "neutralVariant40", "neutralVariant30", "neutralVariant24", "neutralVariant22", "neutralVariant20", "neutralVariant17", "neutralVariant12", "neutralVariant10", "neutralVariant6", "neutralVariant4", "neutralVariant0", "primary100", "primary99", "primary95", "primary90", "primary80", "primary70", "primary60", "primary50", "primary40", "primary30", "primary20", "primary10", "primary0", "secondary100", "secondary99", "secondary95", "secondary90", "secondary80", "secondary70", "secondary60", "secondary50", "secondary40", "secondary30", "secondary20", "secondary10", "secondary0", "tertiary100", "tertiary99", "tertiary95", "tertiary90", "tertiary80", "tertiary70", "tertiary60", "tertiary50", "tertiary40", "tertiary30", "tertiary20", "tertiary10", "tertiary0", "<init>", "(JJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "a", "J", "c", "()J", "b", "x", "w", "d", "v", "e", "u", "f", "t", "g", "s", "h", "r", "i", "q", "j", "p", "k", "o", "l", "n", "m", "y", "A", "z", "V", "U", "B", "T", "C", "S", "D", "R", "E", "Q", "F", "P", "G", "O", "H", "N", "I", "M", "L", "K", "W", "Y", "X", "i0", "h0", "Z", "g0", "a0", "f0", "b0", "e0", "c0", "d0", "j0", "l0", "k0", "v0", "u0", "m0", "t0", "n0", "s0", "o0", "r0", "p0", "q0", "w0", "y0", "x0", "I0", "H0", "z0", "G0", "A0", "F0", "B0", "E0", "C0", "D0", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class r80 {
    public static final int J0 = 0;
    private final long A;
    private final long A0;
    private final long B;
    private final long B0;
    private final long C;
    private final long C0;
    private final long D;
    private final long D0;
    private final long E;
    private final long E0;
    private final long F;
    private final long F0;
    private final long G;
    private final long G0;
    private final long H;
    private final long H0;
    private final long I;
    private final long I0;
    private final long J;
    private final long K;
    private final long L;
    private final long M;
    private final long N;
    private final long O;
    private final long P;
    private final long Q;
    private final long R;
    private final long S;
    private final long T;
    private final long U;
    private final long V;
    private final long W;
    private final long X;
    private final long Y;
    private final long Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f26675a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private final long f26676a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f26677b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private final long f26678b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f26679c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private final long f26680c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f26681d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private final long f26682d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f26683e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private final long f26684e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f26685f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final long f26686f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f26687g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final long f26688g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final long f26689h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private final long f26690h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final long f26691i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private final long f26692i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final long f26693j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private final long f26694j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final long f26695k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private final long f26696k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final long f26697l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private final long f26698l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final long f26699m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private final long f26700m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final long f26701n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private final long f26702n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final long f26703o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private final long f26704o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final long f26705p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private final long f26706p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final long f26707q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private final long f26708q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final long f26709r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private final long f26710r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final long f26711s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private final long f26712s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final long f26713t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private final long f26714t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final long f26715u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private final long f26716u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final long f26717v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private final long f26718v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final long f26719w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private final long f26720w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final long f26721x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private final long f26722x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final long f26723y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private final long f26724y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final long f26725z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private final long f26726z0;

    public /* synthetic */ r80(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, long j39, long j40, long j41, long j42, long j43, long j44, long j45, long j46, long j47, long j48, long j49, long j50, long j51, long j52, long j53, long j54, long j55, long j56, long j57, long j58, long j59, long j60, long j61, long j62, long j63, long j64, long j65, long j66, long j67, long j68, long j69, long j70, long j71, long j72, long j73, long j74, long j75, long j76, long j77, long j78, long j79, long j80, long j81, long j82, long j83, long j84, long j85, long j86, long j87, long j88, long j89, long j90, long j91, long j92, long j93, long j94, long j95, long j96, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, j12, j13, j14, j15, j16, j17, j18, j19, j20, j21, j22, j23, j24, j25, j26, j27, j28, j29, j30, j31, j32, j33, j34, j35, j36, j37, j38, j39, j40, j41, j42, j43, j44, j45, j46, j47, j48, j49, j50, j51, j52, j53, j54, j55, j56, j57, j58, j59, j60, j61, j62, j63, j64, j65, j66, j67, j68, j69, j70, j71, j72, j73, j74, j75, j76, j77, j78, j79, j80, j81, j82, j83, j84, j85, j86, j87, j88, j89, j90, j91, j92, j93, j94, j95, j96);
    }

    public final long A() {
        return this.f26723y;
    }

    public final long A0() {
        return this.F0;
    }

    public final long B() {
        return this.R;
    }

    public final long B0() {
        return this.E0;
    }

    public final long C() {
        return this.Q;
    }

    public final long C0() {
        return this.D0;
    }

    public final long D() {
        return this.P;
    }

    public final long D0() {
        return this.C0;
    }

    public final long E() {
        return this.O;
    }

    public final long E0() {
        return this.B0;
    }

    public final long F() {
        return this.N;
    }

    public final long F0() {
        return this.A0;
    }

    public final long G() {
        return this.M;
    }

    public final long G0() {
        return this.f26726z0;
    }

    public final long H() {
        return this.U;
    }

    public final long H0() {
        return this.f26724y0;
    }

    public final long I() {
        return this.L;
    }

    public final long I0() {
        return this.f26722x0;
    }

    public final long J() {
        return this.K;
    }

    public final long K() {
        return this.T;
    }

    public final long L() {
        return this.J;
    }

    public final long M() {
        return this.I;
    }

    public final long N() {
        return this.H;
    }

    public final long O() {
        return this.G;
    }

    public final long P() {
        return this.F;
    }

    public final long Q() {
        return this.E;
    }

    public final long R() {
        return this.D;
    }

    public final long S() {
        return this.C;
    }

    public final long T() {
        return this.B;
    }

    public final long U() {
        return this.A;
    }

    public final long V() {
        return this.f26725z;
    }

    public final long W() {
        return this.f26692i0;
    }

    public final long X() {
        return this.f26690h0;
    }

    public final long Y() {
        return this.W;
    }

    public final long Z() {
        return this.f26688g0;
    }

    public final long a() {
        return this.f26721x;
    }

    public final long a0() {
        return this.f26686f0;
    }

    public final long b() {
        return this.f26715u;
    }

    public final long b0() {
        return this.f26684e0;
    }

    public final long c() {
        return this.f26675a;
    }

    public final long c0() {
        return this.f26682d0;
    }

    public final long d() {
        return this.f26713t;
    }

    public final long d0() {
        return this.f26680c0;
    }

    public final long e() {
        return this.f26711s;
    }

    public final long e0() {
        return this.f26678b0;
    }

    public final long f() {
        return this.f26709r;
    }

    public final long f0() {
        return this.f26676a0;
    }

    public final long g() {
        return this.f26707q;
    }

    public final long g0() {
        return this.Z;
    }

    public final long h() {
        return this.f26705p;
    }

    public final long h0() {
        return this.Y;
    }

    public final long i() {
        return this.f26703o;
    }

    public final long i0() {
        return this.X;
    }

    public final long j() {
        return this.f26719w;
    }

    public final long j0() {
        return this.f26718v0;
    }

    public final long k() {
        return this.f26701n;
    }

    public final long k0() {
        return this.f26716u0;
    }

    public final long l() {
        return this.f26699m;
    }

    public final long l0() {
        return this.f26694j0;
    }

    public final long m() {
        return this.f26717v;
    }

    public final long m0() {
        return this.f26714t0;
    }

    public final long n() {
        return this.f26697l;
    }

    public final long n0() {
        return this.f26712s0;
    }

    public final long o() {
        return this.f26695k;
    }

    public final long o0() {
        return this.f26710r0;
    }

    public final long p() {
        return this.f26693j;
    }

    public final long p0() {
        return this.f26708q0;
    }

    public final long q() {
        return this.f26691i;
    }

    public final long q0() {
        return this.f26706p0;
    }

    public final long r() {
        return this.f26689h;
    }

    public final long r0() {
        return this.f26704o0;
    }

    public final long s() {
        return this.f26687g;
    }

    public final long s0() {
        return this.f26702n0;
    }

    public final long t() {
        return this.f26685f;
    }

    public final long t0() {
        return this.f26700m0;
    }

    public final long u() {
        return this.f26683e;
    }

    public final long u0() {
        return this.f26698l0;
    }

    public final long v() {
        return this.f26681d;
    }

    public final long v0() {
        return this.f26696k0;
    }

    public final long w() {
        return this.f26679c;
    }

    public final long w0() {
        return this.I0;
    }

    public final long x() {
        return this.f26677b;
    }

    public final long x0() {
        return this.H0;
    }

    public final long y() {
        return this.V;
    }

    public final long y0() {
        return this.f26720w0;
    }

    public final long z() {
        return this.S;
    }

    public final long z0() {
        return this.G0;
    }

    private r80(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, long j39, long j40, long j41, long j42, long j43, long j44, long j45, long j46, long j47, long j48, long j49, long j50, long j51, long j52, long j53, long j54, long j55, long j56, long j57, long j58, long j59, long j60, long j61, long j62, long j63, long j64, long j65, long j66, long j67, long j68, long j69, long j70, long j71, long j72, long j73, long j74, long j75, long j76, long j77, long j78, long j79, long j80, long j81, long j82, long j83, long j84, long j85, long j86, long j87, long j88, long j89, long j90, long j91, long j92, long j93, long j94, long j95, long j96) {
        this.f26675a = j10;
        this.f26677b = j11;
        this.f26679c = j12;
        this.f26681d = j13;
        this.f26683e = j14;
        this.f26685f = j15;
        this.f26687g = j16;
        this.f26689h = j17;
        this.f26691i = j18;
        this.f26693j = j19;
        this.f26695k = j20;
        this.f26697l = j21;
        this.f26699m = j22;
        this.f26701n = j23;
        this.f26703o = j24;
        this.f26705p = j25;
        this.f26707q = j26;
        this.f26709r = j27;
        this.f26711s = j28;
        this.f26713t = j29;
        this.f26715u = j30;
        this.f26717v = j31;
        this.f26719w = j32;
        this.f26721x = j33;
        this.f26723y = j34;
        this.f26725z = j35;
        this.A = j36;
        this.B = j37;
        this.C = j38;
        this.D = j39;
        this.E = j40;
        this.F = j41;
        this.G = j42;
        this.H = j43;
        this.I = j44;
        this.J = j45;
        this.K = j46;
        this.L = j47;
        this.M = j48;
        this.N = j49;
        this.O = j50;
        this.P = j51;
        this.Q = j52;
        this.R = j53;
        this.S = j54;
        this.T = j55;
        this.U = j56;
        this.V = j57;
        this.W = j58;
        this.X = j59;
        this.Y = j60;
        this.Z = j61;
        this.f26676a0 = j62;
        this.f26678b0 = j63;
        this.f26680c0 = j64;
        this.f26682d0 = j65;
        this.f26684e0 = j66;
        this.f26686f0 = j67;
        this.f26688g0 = j68;
        this.f26690h0 = j69;
        this.f26692i0 = j70;
        this.f26694j0 = j71;
        this.f26696k0 = j72;
        this.f26698l0 = j73;
        this.f26700m0 = j74;
        this.f26702n0 = j75;
        this.f26704o0 = j76;
        this.f26706p0 = j77;
        this.f26708q0 = j78;
        this.f26710r0 = j79;
        this.f26712s0 = j80;
        this.f26714t0 = j81;
        this.f26716u0 = j82;
        this.f26718v0 = j83;
        this.f26720w0 = j84;
        this.f26722x0 = j85;
        this.f26724y0 = j86;
        this.f26726z0 = j87;
        this.A0 = j88;
        this.B0 = j89;
        this.C0 = j90;
        this.D0 = j91;
        this.E0 = j92;
        this.F0 = j93;
        this.G0 = j94;
        this.H0 = j95;
        this.I0 = j96;
    }
}