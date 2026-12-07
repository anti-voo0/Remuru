package androidx.compose.ui.text;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import android.text.Spanned;
import android.text.TextUtils;
import androidx.compose.ui.graphics.h5;
import androidx.compose.ui.text.f;
import androidx.compose.ui.text.font.y;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AndroidParagraph.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u008c\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0014\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0001\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bBk\b\u0016\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0014\u0010\u0013\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00120\u00110\u0010\u0012\u0012\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00110\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\n\u0010\u001aJ\u001b\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c*\u00020\u001bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010$\u001a\u00020#*\u00020 2\n\u0010\"\u001a\u0006\u0012\u0002\b\u00030!H\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010)\u001a\u00020(2\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b)\u0010*J[\u00105\u001a\u00020\u001b2\u0006\u0010+\u001a\u00020\u00042\u0006\u0010,\u001a\u00020\u00042\b\u0010.\u001a\u0004\u0018\u00010-2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010/\u001a\u00020\u00042\u0006\u00100\u001a\u00020\u00042\u0006\u00101\u001a\u00020\u00042\u0006\u00102\u001a\u00020\u00042\b\b\u0002\u00104\u001a\u000203H\u0002¢\u0006\u0004\b5\u00106J\u0017\u00109\u001a\u00020\u00042\u0006\u00108\u001a\u000207H\u0016¢\u0006\u0004\b9\u0010:J\u0017\u0010=\u001a\u00020\u00042\u0006\u0010<\u001a\u00020;H\u0016¢\u0006\u0004\b=\u0010>J'\u0010F\u001a\u00020E2\u0006\u0010@\u001a\u00020?2\u0006\u0010B\u001a\u00020A2\u0006\u0010D\u001a\u00020CH\u0016¢\u0006\u0004\bF\u0010GJ\u0017\u0010I\u001a\u00020?2\u0006\u0010H\u001a\u00020\u0004H\u0016¢\u0006\u0004\bI\u0010JJ)\u0010O\u001a\u00020(2\u0006\u0010K\u001a\u00020E2\u0006\u0010M\u001a\u00020L2\b\b\u0001\u0010N\u001a\u00020\u0004H\u0016¢\u0006\u0004\bO\u0010PJ\u001f\u0010T\u001a\u00020S2\u0006\u0010Q\u001a\u00020\u00042\u0006\u0010R\u001a\u00020\u0004H\u0016¢\u0006\u0004\bT\u0010UJ\u0017\u0010V\u001a\u00020?2\u0006\u0010H\u001a\u00020\u0004H\u0016¢\u0006\u0004\bV\u0010JJ\u0017\u0010W\u001a\u00020E2\u0006\u0010H\u001a\u00020\u0004H\u0016¢\u0006\u0004\bW\u0010XJ\u0017\u0010Z\u001a\u0002072\u0006\u0010Y\u001a\u00020\u0004H\u0016¢\u0006\u0004\bZ\u0010[J\u0017\u0010\\\u001a\u0002072\u0006\u0010Y\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\\\u0010[J\u0017\u0010]\u001a\u0002072\u0006\u0010Y\u001a\u00020\u0004H\u0016¢\u0006\u0004\b]\u0010[J\u0017\u0010^\u001a\u0002072\u0006\u0010Y\u001a\u00020\u0004H\u0000¢\u0006\u0004\b^\u0010[J\u0017\u0010_\u001a\u0002072\u0006\u0010Y\u001a\u00020\u0004H\u0016¢\u0006\u0004\b_\u0010[J\u0017\u0010`\u001a\u0002072\u0006\u0010Y\u001a\u00020\u0004H\u0000¢\u0006\u0004\b`\u0010[J\u0017\u0010a\u001a\u0002072\u0006\u0010Y\u001a\u00020\u0004H\u0016¢\u0006\u0004\ba\u0010[J\u0017\u0010b\u001a\u0002072\u0006\u0010Y\u001a\u00020\u0004H\u0016¢\u0006\u0004\bb\u0010[J\u0017\u0010c\u001a\u0002072\u0006\u0010Y\u001a\u00020\u0004H\u0016¢\u0006\u0004\bc\u0010[J\u0017\u0010d\u001a\u00020\u00042\u0006\u0010Y\u001a\u00020\u0004H\u0016¢\u0006\u0004\bd\u0010eJ\u001f\u0010g\u001a\u00020\u00042\u0006\u0010Y\u001a\u00020\u00042\u0006\u0010f\u001a\u00020#H\u0016¢\u0006\u0004\bg\u0010hJ\u0017\u0010i\u001a\u00020#2\u0006\u0010Y\u001a\u00020\u0004H\u0016¢\u0006\u0004\bi\u0010jJ\u0017\u0010k\u001a\u00020\u00042\u0006\u0010Y\u001a\u00020\u0004H\u0000¢\u0006\u0004\bk\u0010eJ\u0017\u0010l\u001a\u00020\u00042\u0006\u0010Y\u001a\u00020\u0004H\u0000¢\u0006\u0004\bl\u0010eJ\u0017\u0010m\u001a\u00020\u00042\u0006\u0010H\u001a\u00020\u0004H\u0016¢\u0006\u0004\bm\u0010eJ\u001f\u0010o\u001a\u0002072\u0006\u0010H\u001a\u00020\u00042\u0006\u0010n\u001a\u00020#H\u0016¢\u0006\u0004\bo\u0010pJ\u0017\u0010r\u001a\u00020q2\u0006\u0010H\u001a\u00020\u0004H\u0016¢\u0006\u0004\br\u0010sJ\u0017\u0010t\u001a\u00020q2\u0006\u0010H\u001a\u00020\u0004H\u0016¢\u0006\u0004\bt\u0010sJ3\u0010{\u001a\u00020(2\u0006\u0010'\u001a\u00020&2\u0006\u0010v\u001a\u00020u2\b\u0010x\u001a\u0004\u0018\u00010w2\b\u0010z\u001a\u0004\u0018\u00010yH\u0016¢\u0006\u0004\b{\u0010|JI\u0010\u0081\u0001\u001a\u00020(2\u0006\u0010'\u001a\u00020&2\u0006\u0010v\u001a\u00020u2\b\u0010x\u001a\u0004\u0018\u00010w2\b\u0010z\u001a\u0004\u0018\u00010y2\b\u0010~\u001a\u0004\u0018\u00010}2\u0007\u0010\u0080\u0001\u001a\u00020\u007fH\u0016¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001JT\u0010\u0086\u0001\u001a\u00020(2\u0006\u0010'\u001a\u00020&2\b\u0010\u0084\u0001\u001a\u00030\u0083\u00012\u0007\u0010\u0085\u0001\u001a\u0002072\b\u0010x\u001a\u0004\u0018\u00010w2\b\u0010z\u001a\u0004\u0018\u00010y2\b\u0010~\u001a\u0004\u0018\u00010}2\u0007\u0010\u0080\u0001\u001a\u00020\u007fH\u0016¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\u000f\n\u0005\bb\u0010\u0088\u0001\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001R\u001a\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\u000f\n\u0005\b\u008b\u0001\u0010c\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001R\u0019\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\u000e\n\u0004\bZ\u0010c\u001a\u0006\b\u008e\u0001\u0010\u008d\u0001R\u0019\u0010\t\u001a\u00020\b8\u0006¢\u0006\u000e\n\u0004\b\\\u0010{\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001R\u0017\u0010\u0093\u0001\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0092\u0001R%\u00104\u001a\u0002038\u0000X\u0081\u0004¢\u0006\u0017\n\u0005\bI\u0010\u0094\u0001\u0012\u0006\b\u0097\u0001\u0010\u0098\u0001\u001a\u0006\b\u0095\u0001\u0010\u0096\u0001R&\u0010\u009c\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010?0\u00108\u0016X\u0096\u0004¢\u0006\u000f\n\u0005\br\u0010\u0099\u0001\u001a\u0006\b\u009a\u0001\u0010\u009b\u0001R \u0010¡\u0001\u001a\u00030\u009d\u00018@X\u0081\u0004¢\u0006\u0010\u0012\u0006\b \u0001\u0010\u0098\u0001\u001a\u0006\b\u009e\u0001\u0010\u009f\u0001R \u0010¦\u0001\u001a\u00030¢\u00018@X\u0081\u0004¢\u0006\u0010\u0012\u0006\b¥\u0001\u0010\u0098\u0001\u001a\u0006\b£\u0001\u0010¤\u0001R\u0017\u0010©\u0001\u001a\u0002078VX\u0096\u0004¢\u0006\b\u001a\u0006\b§\u0001\u0010¨\u0001R\u0017\u0010«\u0001\u001a\u0002078VX\u0096\u0004¢\u0006\b\u001a\u0006\bª\u0001\u0010¨\u0001R\u0017\u0010¬\u0001\u001a\u0002078VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0091\u0001\u0010¨\u0001R\u0017\u0010\u00ad\u0001\u001a\u0002078VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u008b\u0001\u0010¨\u0001R\u0017\u0010¯\u0001\u001a\u0002078VX\u0096\u0004¢\u0006\b\u001a\u0006\b®\u0001\u0010¨\u0001R\u0017\u0010±\u0001\u001a\u0002078VX\u0096\u0004¢\u0006\b\u001a\u0006\b°\u0001\u0010¨\u0001R\u0017\u0010´\u0001\u001a\u00020#8VX\u0096\u0004¢\u0006\b\u001a\u0006\b²\u0001\u0010³\u0001R\u0017\u0010¶\u0001\u001a\u00020\u00048VX\u0096\u0004¢\u0006\b\u001a\u0006\bµ\u0001\u0010\u008d\u0001¨\u0006·\u0001"}, d2 = {"Landroidx/compose/ui/text/c;", "Landroidx/compose/ui/text/o0;", "Landroidx/compose/ui/text/platform/h;", "paragraphIntrinsics", "", "maxLines", "Landroidx/compose/ui/text/style/z;", "overflow", "Landroidx/compose/ui/unit/c;", "constraints", "<init>", "(Landroidx/compose/ui/text/platform/h;IIJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "text", "Landroidx/compose/ui/text/v4;", "style", "", "Landroidx/compose/ui/text/f$e;", "Landroidx/compose/ui/text/f$a;", "annotations", "Landroidx/compose/ui/text/w0;", "placeholders", "Landroidx/compose/ui/text/font/y$b;", "fontFamilyResolver", "Landroidx/compose/ui/unit/e;", "density", "(Ljava/lang/String;Landroidx/compose/ui/text/v4;Ljava/util/List;Ljava/util/List;IIJLandroidx/compose/ui/text/font/y$b;Landroidx/compose/ui/unit/e;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/text/android/n1;", "", "Lc1/g;", "Y", "(Landroidx/compose/ui/text/android/n1;)[Lc1/g;", "Landroid/text/Spanned;", "Ljava/lang/Class;", "clazz", "", "d0", "(Landroid/text/Spanned;Ljava/lang/Class;)Z", "Landroidx/compose/ui/graphics/z1;", "canvas", "", "e0", "(Landroidx/compose/ui/graphics/z1;)V", "alignment", "justificationMode", "Landroid/text/TextUtils$TruncateAt;", "ellipsize", "hyphens", "breakStrategy", "lineBreakStyle", "lineBreakWordStyle", "", "charSequence", "L", "(IILandroid/text/TextUtils$TruncateAt;IIIIILjava/lang/CharSequence;)Landroidx/compose/ui/text/android/n1;", "", "vertical", "o", "(F)I", "Lo0/g;", "position", "k", "(J)I", "Lo0/j;", "rect", "Landroidx/compose/ui/text/f4;", "granularity", "Landroidx/compose/ui/text/j4;", "inclusionStrategy", "Landroidx/compose/ui/text/t4;", "u", "(Lo0/j;ILandroidx/compose/ui/text/j4;)J", "offset", "f", "(I)Lo0/j;", "range", "", "array", "arrayStart", "p", "(J[FI)V", "start", "end", "Landroidx/compose/ui/graphics/d4;", "A", "(II)Landroidx/compose/ui/graphics/d4;", "v", "i", "(I)J", "lineIndex", "c", "(I)F", "d", "h", "Q", "n", "R", "q", "a", "I", "l", "(I)I", "visibleEnd", "m", "(IZ)I", "x", "(I)Z", "T", "S", "F", "usePrimaryDirection", "B", "(IZ)F", "Landroidx/compose/ui/text/style/k;", "g", "(I)Landroidx/compose/ui/text/style/k;", "G", "Landroidx/compose/ui/graphics/h2;", "color", "Landroidx/compose/ui/graphics/h5;", "shadow", "Landroidx/compose/ui/text/style/n;", "textDecoration", "J", "(Landroidx/compose/ui/graphics/z1;JLandroidx/compose/ui/graphics/h5;Landroidx/compose/ui/text/style/n;)V", "Landroidx/compose/ui/graphics/drawscope/i;", "drawStyle", "Landroidx/compose/ui/graphics/n1;", "blendMode", "w", "(Landroidx/compose/ui/graphics/z1;JLandroidx/compose/ui/graphics/h5;Landroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/drawscope/i;I)V", "Landroidx/compose/ui/graphics/x1;", "brush", "alpha", "D", "(Landroidx/compose/ui/graphics/z1;Landroidx/compose/ui/graphics/x1;FLandroidx/compose/ui/graphics/h5;Landroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/drawscope/i;I)V", "Landroidx/compose/ui/text/platform/h;", "W", "()Landroidx/compose/ui/text/platform/h;", "b", "U", "()I", "V", "P", "()J", "e", "Landroidx/compose/ui/text/android/n1;", "layout", "Ljava/lang/CharSequence;", "N", "()Ljava/lang/CharSequence;", "O", "()V", "Ljava/util/List;", "H", "()Ljava/util/List;", "placeholderRects", "Ljava/util/Locale;", "Z", "()Ljava/util/Locale;", "a0", "textLocale", "Landroidx/compose/ui/text/platform/o;", "b0", "()Landroidx/compose/ui/text/platform/o;", "c0", "textPaint", "getWidth", "()F", "width", "getHeight", "height", "maxIntrinsicWidth", "minIntrinsicWidth", "j", "firstBaseline", "E", "lastBaseline", "z", "()Z", "didExceedMaxLines", "y", "lineCount", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nAndroidParagraph.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidParagraph.android.kt\nandroidx/compose/ui/text/AndroidParagraph\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/text/internal/InlineClassHelperKt\n+ 3 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 6 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 7 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 8 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,725:1\n118#2,4:726\n118#2,4:730\n118#2,4:752\n118#2,4:757\n118#2,4:761\n33#3:734\n33#3:738\n33#3:765\n53#4,3:735\n53#4,3:739\n70#4:747\n60#4:750\n53#4,3:766\n11228#5:742\n11563#5,3:743\n69#6:746\n65#6:749\n23#7:748\n23#7:751\n1#8:756\n*S KotlinDebug\n*F\n+ 1 AndroidParagraph.android.kt\nandroidx/compose/ui/text/AndroidParagraph\n*L\n140#1:726,4\n144#1:730,4\n404#1:752,4\n445#1:757,4\n455#1:761,4\n256#1:734\n260#1:738\n584#1:765\n256#1:735,3\n260#1:739,3\n376#1:747\n377#1:750\n584#1:766,3\n300#1:742\n300#1:743,3\n376#1:746\n377#1:749\n376#1:748\n377#1:751\n*E\n"})
public final class c implements o0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f36311h = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.text.platform.h f36312a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f36313b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f36314c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f36315d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.text.android.n1 f36316e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final CharSequence f36317f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final List<o0.j> f36318g;

    public /* synthetic */ c(androidx.compose.ui.text.platform.h hVar, int i10, int i11, long j10, DefaultConstructorMarker defaultConstructorMarker) {
        this(hVar, i10, i11, j10);
    }

    private final androidx.compose.ui.text.android.n1 L(int i10, int i11, TextUtils.TruncateAt truncateAt, int i12, int i13, int i14, int i15, int i16, CharSequence charSequence) {
        return new androidx.compose.ui.text.android.n1(charSequence, getWidth(), this.f36312a.o(), i10, truncateAt, this.f36312a.n(), 1.0f, 0.0f, androidx.compose.ui.text.platform.f.b(this.f36312a.l()), true, i12, i14, i15, i16, i13, i11, null, null, this.f36312a.j(), 196736, null);
    }

    static /* synthetic */ androidx.compose.ui.text.android.n1 M(c cVar, int i10, int i11, TextUtils.TruncateAt truncateAt, int i12, int i13, int i14, int i15, int i16, CharSequence charSequence, int i17, Object obj) {
        return cVar.L(i10, i11, truncateAt, i12, i13, i14, i15, i16, (i17 & 256) != 0 ? cVar.f36317f : charSequence);
    }

    @androidx.annotation.m1
    public static /* synthetic */ void O() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean X(j4 j4Var, RectF rectF, RectF rectF2) {
        return j4Var.a(androidx.compose.ui.graphics.v4.f(rectF), androidx.compose.ui.graphics.v4.f(rectF2));
    }

    private final c1.g[] Y(androidx.compose.ui.text.android.n1 n1Var) {
        if (!(n1Var.P() instanceof Spanned)) {
            return null;
        }
        CharSequence charSequenceP = n1Var.P();
        Intrinsics.n(charSequenceP, "null cannot be cast to non-null type android.text.Spanned");
        if (!d0((Spanned) charSequenceP, c1.g.class)) {
            return null;
        }
        CharSequence charSequenceP2 = n1Var.P();
        Intrinsics.n(charSequenceP2, "null cannot be cast to non-null type android.text.Spanned");
        return (c1.g[]) ((Spanned) charSequenceP2).getSpans(0, n1Var.P().length(), c1.g.class);
    }

    @androidx.annotation.m1
    public static /* synthetic */ void a0() {
    }

    @androidx.annotation.m1
    public static /* synthetic */ void c0() {
    }

    private final boolean d0(Spanned spanned, Class<?> cls) {
        return spanned.nextSpanTransition(-1, spanned.length(), cls) != spanned.length();
    }

    private final void e0(androidx.compose.ui.graphics.z1 z1Var) {
        Canvas canvasE = androidx.compose.ui.graphics.h0.e(z1Var);
        if (this.f36316e.f()) {
            canvasE.save();
            canvasE.clipRect(0.0f, 0.0f, getWidth(), getHeight());
        }
        this.f36316e.X(canvasE);
        if (this.f36316e.f()) {
            canvasE.restore();
        }
    }

    @Override // androidx.compose.ui.text.o0
    @qd.l
    public androidx.compose.ui.graphics.d4 A(int i10, int i11) {
        if (!(i10 >= 0 && i10 <= i11 && i11 <= this.f36317f.length())) {
            StringBuilder sbA = androidx.camera.camera2.internal.i1.a("start(", i10, ") or end(", i11, ") is out of range [0..");
            sbA.append(this.f36317f.length());
            sbA.append("], or start > end!");
            z0.a.e(sbA.toString());
        }
        Path path = new Path();
        this.f36316e.O(i10, i11, path);
        return new androidx.compose.ui.graphics.v0(path);
    }

    @Override // androidx.compose.ui.text.o0
    public float B(int i10, boolean z10) {
        return z10 ? androidx.compose.ui.text.android.n1.K(this.f36316e, i10, false, 2, null) : androidx.compose.ui.text.android.n1.N(this.f36316e, i10, false, 2, null);
    }

    @Override // androidx.compose.ui.text.o0
    public void D(@qd.l androidx.compose.ui.graphics.z1 z1Var, @qd.l androidx.compose.ui.graphics.x1 x1Var, float f10, @qd.m h5 h5Var, @qd.m androidx.compose.ui.text.style.n nVar, @qd.m androidx.compose.ui.graphics.drawscope.i iVar, int i10) {
        int iC = this.f36312a.o().c();
        androidx.compose.ui.text.platform.o oVarO = this.f36312a.o();
        float width = getWidth();
        oVarO.n(x1Var, (((long) Float.floatToRawIntBits(getHeight())) & 4294967295L) | (Float.floatToRawIntBits(width) << 32), f10);
        oVarO.u(h5Var);
        oVarO.w(nVar);
        oVarO.s(iVar);
        oVarO.l(i10);
        e0(z1Var);
        this.f36312a.o().l(iC);
    }

    @Override // androidx.compose.ui.text.o0
    public float E() {
        return this.f36316e.p(this.f36316e.r() - 1);
    }

    @Override // androidx.compose.ui.text.o0
    public int F(int i10) {
        return this.f36316e.w(i10);
    }

    @Override // androidx.compose.ui.text.o0
    @qd.l
    public androidx.compose.ui.text.style.k G(int i10) {
        return this.f36316e.W(i10) ? androidx.compose.ui.text.style.k.Rtl : androidx.compose.ui.text.style.k.Ltr;
    }

    @Override // androidx.compose.ui.text.o0
    @qd.l
    public List<o0.j> H() {
        return this.f36318g;
    }

    @Override // androidx.compose.ui.text.o0
    public float I(int i10) {
        return this.f36316e.E(i10);
    }

    @Override // androidx.compose.ui.text.o0
    public void J(@qd.l androidx.compose.ui.graphics.z1 z1Var, long j10, @qd.m h5 h5Var, @qd.m androidx.compose.ui.text.style.n nVar) {
        androidx.compose.ui.text.platform.o oVarO = this.f36312a.o();
        oVarO.r(j10);
        oVarO.u(h5Var);
        oVarO.w(nVar);
        e0(z1Var);
    }

    @qd.l
    public final CharSequence N() {
        return this.f36317f;
    }

    public final long P() {
        return this.f36315d;
    }

    public final float Q(int i10) {
        return this.f36316e.o(i10);
    }

    public final float R(int i10) {
        return this.f36316e.s(i10);
    }

    public final int S(int i10) {
        return this.f36316e.t(i10);
    }

    public final int T(int i10) {
        return this.f36316e.u(i10);
    }

    public final int U() {
        return this.f36313b;
    }

    public final int V() {
        return this.f36314c;
    }

    @qd.l
    public final androidx.compose.ui.text.platform.h W() {
        return this.f36312a;
    }

    @qd.l
    public final Locale Z() {
        return this.f36312a.o().getTextLocale();
    }

    @Override // androidx.compose.ui.text.o0
    public float a(int i10) {
        return this.f36316e.y(i10);
    }

    @Override // androidx.compose.ui.text.o0
    public float b() {
        return this.f36312a.b();
    }

    @qd.l
    public final androidx.compose.ui.text.platform.o b0() {
        return this.f36312a.o();
    }

    @Override // androidx.compose.ui.text.o0
    public float c(int i10) {
        return this.f36316e.z(i10);
    }

    @Override // androidx.compose.ui.text.o0
    public float d(int i10) {
        return this.f36316e.A(i10);
    }

    @Override // androidx.compose.ui.text.o0
    public float e() {
        return this.f36312a.e();
    }

    @Override // androidx.compose.ui.text.o0
    @qd.l
    public o0.j f(int i10) {
        boolean z10 = false;
        if (i10 >= 0 && i10 < this.f36317f.length()) {
            z10 = true;
        }
        if (!z10) {
            StringBuilder sbA = androidx.camera.camera2.internal.o3.a("offset(", i10, ") is out of bounds [0,");
            sbA.append(this.f36317f.length());
            sbA.append(')');
            z0.a.e(sbA.toString());
        }
        RectF rectFE = this.f36316e.e(i10);
        return new o0.j(rectFE.left, rectFE.top, rectFE.right, rectFE.bottom);
    }

    @Override // androidx.compose.ui.text.o0
    @qd.l
    public androidx.compose.ui.text.style.k g(int i10) {
        return this.f36316e.I(this.f36316e.w(i10)) == 1 ? androidx.compose.ui.text.style.k.Ltr : androidx.compose.ui.text.style.k.Rtl;
    }

    @Override // androidx.compose.ui.text.o0
    public float getHeight() {
        return this.f36316e.h();
    }

    @Override // androidx.compose.ui.text.o0
    public float getWidth() {
        return androidx.compose.ui.unit.c.p(this.f36315d);
    }

    @Override // androidx.compose.ui.text.o0
    public float h(int i10) {
        return this.f36316e.C(i10);
    }

    @Override // androidx.compose.ui.text.o0
    public long i(int i10) {
        androidx.compose.ui.text.android.selection.i iVarT = this.f36316e.T();
        return u4.b(androidx.compose.ui.text.android.selection.h.b(iVarT, i10), androidx.compose.ui.text.android.selection.h.a(iVarT, i10));
    }

    @Override // androidx.compose.ui.text.o0
    public float j() {
        return this.f36316e.p(0);
    }

    @Override // androidx.compose.ui.text.o0
    public int k(long j10) {
        return this.f36316e.H(this.f36316e.x((int) Float.intBitsToFloat((int) (4294967295L & j10))), Float.intBitsToFloat((int) (j10 >> 32)));
    }

    @Override // androidx.compose.ui.text.o0
    public int l(int i10) {
        return this.f36316e.B(i10);
    }

    @Override // androidx.compose.ui.text.o0
    public int m(int i10, boolean z10) {
        return z10 ? this.f36316e.D(i10) : this.f36316e.v(i10);
    }

    @Override // androidx.compose.ui.text.o0
    public float n(int i10) {
        return this.f36316e.p(i10);
    }

    @Override // androidx.compose.ui.text.o0
    public int o(float f10) {
        return this.f36316e.x((int) f10);
    }

    @Override // androidx.compose.ui.text.o0
    public void p(long j10, @qd.l float[] fArr, @androidx.annotation.g0(from = 0) int i10) {
        this.f36316e.a(t4.l(j10), t4.k(j10), fArr, i10);
    }

    @Override // androidx.compose.ui.text.o0
    public float q(int i10) {
        return this.f36316e.q(i10);
    }

    @Override // androidx.compose.ui.text.o0
    public long u(@qd.l o0.j jVar, int i10, @qd.l final j4 j4Var) {
        int[] iArrL = this.f36316e.L(androidx.compose.ui.graphics.v4.c(jVar), d.r(i10), new Function2() { // from class: androidx.compose.ui.text.b
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(c.X(j4Var, (RectF) obj, (RectF) obj2));
            }
        });
        if (iArrL != null) {
            return u4.b(iArrL[0], iArrL[1]);
        }
        t4.f37106b.getClass();
        return t4.f37107c;
    }

    @Override // androidx.compose.ui.text.o0
    @qd.l
    public o0.j v(int i10) {
        if (!(i10 >= 0 && i10 <= this.f36317f.length())) {
            StringBuilder sbA = androidx.camera.camera2.internal.o3.a("offset(", i10, ") is out of bounds [0,");
            sbA.append(this.f36317f.length());
            sbA.append(']');
            z0.a.e(sbA.toString());
        }
        float fK = androidx.compose.ui.text.android.n1.K(this.f36316e, i10, false, 2, null);
        int iW = this.f36316e.w(i10);
        return new o0.j(fK, this.f36316e.C(iW), fK, this.f36316e.q(iW));
    }

    @Override // androidx.compose.ui.text.o0
    public void w(@qd.l androidx.compose.ui.graphics.z1 z1Var, long j10, @qd.m h5 h5Var, @qd.m androidx.compose.ui.text.style.n nVar, @qd.m androidx.compose.ui.graphics.drawscope.i iVar, int i10) {
        int iC = this.f36312a.o().c();
        androidx.compose.ui.text.platform.o oVarO = this.f36312a.o();
        oVarO.r(j10);
        oVarO.u(h5Var);
        oVarO.w(nVar);
        oVarO.s(iVar);
        oVarO.l(i10);
        e0(z1Var);
        this.f36312a.o().l(iC);
    }

    @Override // androidx.compose.ui.text.o0
    public boolean x(int i10) {
        return this.f36316e.V(i10);
    }

    @Override // androidx.compose.ui.text.o0
    public int y() {
        return this.f36316e.r();
    }

    @Override // androidx.compose.ui.text.o0
    public boolean z() {
        return this.f36316e.f();
    }

    public /* synthetic */ c(String str, v4 v4Var, List list, List list2, int i10, int i11, long j10, y.b bVar, androidx.compose.ui.unit.e eVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, v4Var, list, list2, i10, i11, j10, bVar, eVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0278 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private c(androidx.compose.ui.text.platform.h hVar, int i10, int i11, long j10) {
        CharSequence charSequenceG;
        TextUtils.TruncateAt truncateAt;
        int i12;
        c cVar;
        List<o0.j> list;
        int i13;
        o0.j jVar;
        float fM;
        int iD;
        float fJ;
        int iD2;
        float fP;
        int iB;
        float fC;
        float fB;
        float fP2;
        this.f36312a = hVar;
        this.f36313b = i10;
        this.f36314c = i11;
        this.f36315d = j10;
        if (androidx.compose.ui.unit.c.q(j10) != 0 || androidx.compose.ui.unit.c.r(j10) != 0) {
            z0.a.e("Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead.");
        }
        if (i10 < 1) {
            z0.a.e("maxLines should be greater than 0");
        }
        v4 v4VarL = hVar.l();
        androidx.compose.ui.text.style.z.f37097b.getClass();
        if (d.l(v4VarL, i11 == androidx.compose.ui.text.style.z.f37099d)) {
            charSequenceG = d.j(hVar.g());
        } else {
            charSequenceG = hVar.g();
        }
        this.f36317f = charSequenceG;
        int iM = d.m(v4VarL.R());
        int iR = v4VarL.R();
        androidx.compose.ui.text.style.l.f37047b.getClass();
        int i14 = iR == androidx.compose.ui.text.style.l.f37051f ? 1 : 0;
        int iO = d.o(v4VarL.L().m());
        int iN = d.n(androidx.compose.ui.text.style.g.l(v4VarL.H()));
        int iP = d.p(androidx.compose.ui.text.style.i.g(v4VarL.H()));
        int iQ = d.q(androidx.compose.ui.text.style.i.h(v4VarL.H()));
        if (i11 != androidx.compose.ui.text.style.z.f37099d) {
            if (i11 == androidx.compose.ui.text.style.z.f37102g) {
                truncateAt = TextUtils.TruncateAt.MIDDLE;
            } else {
                truncateAt = i11 == androidx.compose.ui.text.style.z.f37101f ? TextUtils.TruncateAt.START : null;
            }
        } else {
            truncateAt = TextUtils.TruncateAt.END;
        }
        CharSequence charSequence = charSequenceG;
        TextUtils.TruncateAt truncateAt2 = truncateAt;
        int i15 = 2;
        androidx.compose.ui.text.android.n1 n1VarM = M(this, iM, i14, truncateAt2, i10, iO, iN, iP, iQ, null, 256, null);
        if (Build.VERSION.SDK_INT >= 35 || hVar.o().getLetterSpacing() == 0.0f || (!(i11 == androidx.compose.ui.text.style.z.f37101f || i11 == androidx.compose.ui.text.style.z.f37102g) || n1VarM.t(0) <= 0)) {
            i12 = i10;
        } else {
            int iU = n1VarM.u(0);
            i12 = i10;
            n1VarM = L(iM, i14, truncateAt2, i12, iO, iN, iP, iQ, TextUtils.concat(charSequence.subSequence(0, iU), "…", charSequence.subSequence(n1VarM.t(0) + iU, charSequence.length())));
        }
        if (i11 == androidx.compose.ui.text.style.z.f37099d && n1VarM.h() > androidx.compose.ui.unit.c.o(j10) && i12 > 1) {
            int iK = d.k(n1VarM, androidx.compose.ui.unit.c.o(j10));
            if (iK < 0 || iK == i12) {
                cVar = this;
            } else {
                int i16 = iK < 1 ? 1 : iK;
                cVar = this;
                n1VarM = M(cVar, iM, i14, truncateAt2, i16, iO, iN, iP, iQ, null, 256, null);
            }
            cVar.f36316e = n1VarM;
        } else {
            cVar = this;
            cVar.f36316e = n1VarM;
        }
        hVar.o().n(v4VarL.s(), (((long) Float.floatToRawIntBits(cVar.getHeight())) & 4294967295L) | (((long) Float.floatToRawIntBits(cVar.getWidth())) << 32), v4VarL.p());
        c1.g[] gVarArrY = cVar.Y(cVar.f36316e);
        if (gVarArrY != null) {
            for (c1.g gVar : gVarArrY) {
                gVar.e((((long) Float.floatToRawIntBits(cVar.getHeight())) & 4294967295L) | (((long) Float.floatToRawIntBits(cVar.getWidth())) << 32));
            }
        }
        CharSequence charSequence2 = cVar.f36317f;
        if (!(charSequence2 instanceof Spanned)) {
            list = EmptyList.f107855a;
        } else {
            Spanned spanned = (Spanned) charSequence2;
            Object[] spans = spanned.getSpans(0, charSequence2.length(), y0.j.class);
            ArrayList arrayList = new ArrayList(spans.length);
            int length = spans.length;
            int i17 = 0;
            while (i17 < length) {
                y0.j jVar2 = (y0.j) spans[i17];
                int spanStart = spanned.getSpanStart(jVar2);
                int spanEnd = spanned.getSpanEnd(jVar2);
                int iW = cVar.f36316e.w(spanStart);
                boolean z10 = iW >= cVar.f36313b;
                boolean z11 = cVar.f36316e.t(iW) > 0 && spanEnd > cVar.f36316e.u(iW) + cVar.f36316e.B(iW);
                boolean z12 = spanEnd > cVar.f36316e.v(iW);
                if (z11 || z12 || z10) {
                    i13 = i15;
                    jVar = null;
                } else {
                    boolean z13 = cVar.f36316e.I(iW) == 1;
                    boolean zW = cVar.f36316e.W(spanStart);
                    if (z13 && !zW) {
                        fM = cVar.f36316e.J(spanStart, false);
                        iD = jVar2.d();
                    } else {
                        if (z13 && zW) {
                            fJ = cVar.f36316e.M(spanStart, false);
                            iD2 = jVar2.d();
                        } else if (zW) {
                            fJ = cVar.f36316e.J(spanStart, false);
                            iD2 = jVar2.d();
                        } else {
                            fM = cVar.f36316e.M(spanStart, false);
                            iD = jVar2.d();
                        }
                        fM = fJ - iD2;
                        androidx.compose.ui.text.android.n1 n1Var = cVar.f36316e;
                        switch (jVar2.c()) {
                            case 0:
                                i13 = i15;
                                fP = n1Var.p(iW);
                                iB = jVar2.b();
                                fC = fP - iB;
                                jVar = new o0.j(fM, fC, fJ, jVar2.b() + fC);
                                break;
                            case 1:
                                i13 = i15;
                                fC = n1Var.C(iW);
                                jVar = new o0.j(fM, fC, fJ, jVar2.b() + fC);
                                break;
                            case 2:
                                i13 = i15;
                                fP = n1Var.q(iW);
                                iB = jVar2.b();
                                fC = fP - iB;
                                jVar = new o0.j(fM, fC, fJ, jVar2.b() + fC);
                                break;
                            case 3:
                                i13 = i15;
                                fC = ((n1Var.q(iW) + n1Var.C(iW)) - jVar2.b()) / i13;
                                jVar = new o0.j(fM, fC, fJ, jVar2.b() + fC);
                                break;
                            case 4:
                                fB = jVar2.a().ascent;
                                fP2 = n1Var.p(iW);
                                fC = fP2 + fB;
                                i13 = i15;
                                jVar = new o0.j(fM, fC, fJ, jVar2.b() + fC);
                                break;
                            case 5:
                                fC = (n1Var.p(iW) + jVar2.a().descent) - jVar2.b();
                                i13 = i15;
                                jVar = new o0.j(fM, fC, fJ, jVar2.b() + fC);
                                break;
                            case 6:
                                Paint.FontMetricsInt fontMetricsIntA = jVar2.a();
                                fB = ((fontMetricsIntA.ascent + fontMetricsIntA.descent) - jVar2.b()) / 2;
                                fP2 = n1Var.p(iW);
                                fC = fP2 + fB;
                                i13 = i15;
                                jVar = new o0.j(fM, fC, fJ, jVar2.b() + fC);
                                break;
                            default:
                                throw new IllegalStateException("unexpected verticalAlignment");
                        }
                    }
                    fJ = iD + fM;
                    androidx.compose.ui.text.android.n1 n1Var2 = cVar.f36316e;
                    switch (jVar2.c()) {
                    }
                }
                arrayList.add(jVar);
                i17++;
                i15 = i13;
            }
            list = arrayList;
        }
        cVar.f36318g = list;
    }

    private c(String str, v4 v4Var, List<? extends f.e<? extends f.a>> list, List<f.e<w0>> list2, int i10, int i11, long j10, y.b bVar, androidx.compose.ui.unit.e eVar) {
        this(new androidx.compose.ui.text.platform.h(str, v4Var, list, list2, bVar, eVar), i10, i11, j10);
    }
}