package androidx.compose.foundation.style;

import androidx.compose.runtime.s0;
import androidx.compose.ui.graphics.j5;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.text.font.v0;
import androidx.compose.ui.text.v4;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: StyleScope.kt */
/* JADX INFO: loaded from: classes.dex */
@c
@Metadata(d1 = {"\u0000ò\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\bw\u0018\u00002\u00020\u00012\u00020\u0002J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\b\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\b\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\t\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\n\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u000b\u0010\u0007J\u0017\u0010\f\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\f\u0010\u0007J\u0017\u0010\r\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\r\u0010\u0007J/\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0003H&¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0003H&¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u0018\u0010\u0007J\u0017\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u0019\u0010\u0007J\u0017\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u001a\u0010\u0007J\u0017\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u001b\u0010\u0007J\u0017\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u001c\u0010\u0007J\u0017\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u001d\u0010\u0007J\u0017\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u001e\u0010\u0007J/\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0003H&¢\u0006\u0004\b\u001f\u0010\u0013J\u001f\u0010 \u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0003H&¢\u0006\u0004\b \u0010\u0017J\u0017\u0010!\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b!\u0010\u0007J\u0017\u0010#\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\"H&¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020%H&¢\u0006\u0004\b&\u0010'J\u001f\u0010*\u001a\u00020\u00052\u0006\u0010(\u001a\u00020\u00032\u0006\u0010)\u001a\u00020\"H&¢\u0006\u0004\b*\u0010+J\u001f\u0010-\u001a\u00020\u00052\u0006\u0010(\u001a\u00020\u00032\u0006\u0010,\u001a\u00020%H&¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b/\u0010\u0007J\u0017\u00100\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b0\u0010\u0007J\u001f\u00102\u001a\u00020\u00052\u0006\u0010(\u001a\u00020\u00032\u0006\u00101\u001a\u00020\u0003H&¢\u0006\u0004\b2\u0010\u0017J\u0017\u00103\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b3\u0010\u0007J\u0017\u00105\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u000204H&¢\u0006\u0004\b5\u0010$J\u0019\u00108\u001a\u00020\u00052\b\b\u0001\u00107\u001a\u000206H&¢\u0006\u0004\b8\u0010\u0007J\u0019\u00109\u001a\u00020\u00052\b\b\u0001\u00107\u001a\u000206H&¢\u0006\u0004\b9\u0010\u0007J\u0017\u0010:\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b:\u0010\u0007J\u0017\u0010;\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b;\u0010\u0007J\u0017\u0010<\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b<\u0010\u0007J\u0017\u0010=\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b=\u0010\u0007J\u0017\u0010>\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b>\u0010\u0007J\u0017\u0010?\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b?\u0010\u0007J\u0017\u0010A\u001a\u00020\u00052\u0006\u0010@\u001a\u000204H&¢\u0006\u0004\bA\u0010$J\u001f\u0010B\u001a\u00020\u00052\u0006\u0010(\u001a\u00020\u00032\u0006\u00101\u001a\u00020\u0003H&¢\u0006\u0004\bB\u0010\u0017J\u0017\u0010C\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\bC\u0010\u0007J\u0017\u0010D\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\bD\u0010\u0007J\u0017\u0010E\u001a\u00020\u00052\u0006\u0010@\u001a\u000204H&¢\u0006\u0004\bE\u0010$J\u001f\u0010F\u001a\u00020\u00052\u0006\u0010(\u001a\u00020\u00032\u0006\u00101\u001a\u00020\u0003H&¢\u0006\u0004\bF\u0010\u0017J\u0019\u0010G\u001a\u00020\u00052\b\b\u0001\u0010\u0004\u001a\u000206H&¢\u0006\u0004\bG\u0010\u0007J\u0019\u0010H\u001a\u00020\u00052\b\b\u0001\u0010\u0004\u001a\u000206H&¢\u0006\u0004\bH\u0010\u0007J\u0019\u0010I\u001a\u00020\u00052\b\b\u0001\u0010\u0004\u001a\u000206H&¢\u0006\u0004\bI\u0010\u0007J\u0019\u0010J\u001a\u00020\u00052\b\b\u0001\u0010\u0004\u001a\u000206H&¢\u0006\u0004\bJ\u0010\u0007J\u0019\u0010K\u001a\u00020\u00052\b\b\u0001\u0010\u0004\u001a\u000206H&¢\u0006\u0004\bK\u0010\u0007J\u0019\u0010L\u001a\u00020\u00052\b\b\u0001\u0010\u0004\u001a\u000206H&¢\u0006\u0004\bL\u0010\u0007J#\u0010O\u001a\u00020\u00052\b\b\u0001\u0010M\u001a\u0002062\b\b\u0001\u0010N\u001a\u000206H&¢\u0006\u0004\bO\u0010\u0017J\u0017\u0010R\u001a\u00020\u00052\u0006\u0010Q\u001a\u00020PH&¢\u0006\u0004\bR\u0010$J\u0017\u0010S\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u000206H&¢\u0006\u0004\bS\u0010\u0007J\u0017\u0010T\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u000206H&¢\u0006\u0004\bT\u0010\u0007J\u0017\u0010U\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u000206H&¢\u0006\u0004\bU\u0010\u0007J\u0017\u0010W\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020VH&¢\u0006\u0004\bW\u0010$J\u0019\u0010Y\u001a\u00020\u00052\b\b\u0002\u0010\u0004\u001a\u00020XH&¢\u0006\u0004\bY\u0010ZJ\u0019\u0010[\u001a\u00020\u00052\b\b\u0001\u0010\u0004\u001a\u000206H&¢\u0006\u0004\b[\u0010\u0007J\u0017\u0010\\\u001a\u00020\u00052\u0006\u0010)\u001a\u00020\"H&¢\u0006\u0004\b\\\u0010$J\u0017\u0010]\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020%H&¢\u0006\u0004\b]\u0010'J\u0017\u0010^\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\"H&¢\u0006\u0004\b^\u0010$J\u0017\u0010_\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020%H&¢\u0006\u0004\b_\u0010'J\u0017\u0010a\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020`H&¢\u0006\u0004\ba\u0010bJ\u0017\u0010d\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020cH&¢\u0006\u0004\bd\u0010eJ#\u0010g\u001a\u00020\u00052\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020c0f\"\u00020cH&¢\u0006\u0004\bg\u0010hJ\u0017\u0010i\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020cH&¢\u0006\u0004\bi\u0010eJ#\u0010j\u001a\u00020\u00052\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020c0f\"\u00020cH&¢\u0006\u0004\bj\u0010hJ\u0017\u0010l\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020kH&¢\u0006\u0004\bl\u0010mJ%\u0010p\u001a\u00020\u00052\f\u0010o\u001a\b\u0012\u0004\u0012\u0002060n2\u0006\u0010\u0004\u001a\u00020kH&¢\u0006\u0004\bp\u0010qJ3\u0010t\u001a\u00020\u00052\f\u0010r\u001a\b\u0012\u0004\u0012\u0002060n2\f\u0010s\u001a\b\u0012\u0004\u0012\u0002060n2\u0006\u0010\u0004\u001a\u00020kH&¢\u0006\u0004\bt\u0010uJ\u0017\u0010w\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020vH&¢\u0006\u0004\bw\u0010xJ\u0017\u0010y\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\"H&¢\u0006\u0004\by\u0010$J\u0017\u0010z\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020%H&¢\u0006\u0004\bz\u0010'J\u0017\u0010|\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020{H&¢\u0006\u0004\b|\u0010}J\u0018\u0010\u007f\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020~H&¢\u0006\u0005\b\u007f\u0010\u0080\u0001J\u001b\u0010\u0082\u0001\u001a\u00020\u00052\u0007\u0010\u0004\u001a\u00030\u0081\u0001H&¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J\u001a\u0010\u0085\u0001\u001a\u00020\u00052\u0007\u0010\u0004\u001a\u00030\u0084\u0001H&¢\u0006\u0005\b\u0085\u0001\u0010$J\u001a\u0010\u0086\u0001\u001a\u00020\u00052\u0007\u0010\u0004\u001a\u00030\u0084\u0001H&¢\u0006\u0005\b\u0086\u0001\u0010$J\u001a\u0010\u0087\u0001\u001a\u00020\u00052\u0007\u0010\u0004\u001a\u00030\u0084\u0001H&¢\u0006\u0005\b\u0087\u0001\u0010$J\u001a\u0010\u0089\u0001\u001a\u00020\u00052\u0007\u0010\u0004\u001a\u00030\u0088\u0001H&¢\u0006\u0005\b\u0089\u0001\u0010\u0007J\u001b\u0010\u008b\u0001\u001a\u00020\u00052\u0007\u0010\u0004\u001a\u00030\u008a\u0001H&¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001J\u001b\u0010\u008e\u0001\u001a\u00020\u00052\u0007\u0010\u0004\u001a\u00030\u008d\u0001H&¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001J\u001b\u0010\u0091\u0001\u001a\u00020\u00052\u0007\u0010\u0004\u001a\u00030\u0090\u0001H&¢\u0006\u0006\b\u0091\u0001\u0010\u008f\u0001J\u001b\u0010\u0093\u0001\u001a\u00020\u00052\u0007\u0010\u0004\u001a\u00030\u0092\u0001H&¢\u0006\u0006\b\u0093\u0001\u0010\u008f\u0001J\u001b\u0010\u0095\u0001\u001a\u00020\u00052\u0007\u0010\u0004\u001a\u00030\u0094\u0001H&¢\u0006\u0006\b\u0095\u0001\u0010\u008f\u0001J\u001b\u0010\u0097\u0001\u001a\u00020\u00052\u0007\u0010\u0004\u001a\u00030\u0096\u0001H&¢\u0006\u0006\b\u0097\u0001\u0010\u008f\u0001J\u001b\u0010\u0099\u0001\u001a\u00020\u00052\u0007\u0010\u0004\u001a\u00030\u0098\u0001H&¢\u0006\u0006\b\u0099\u0001\u0010\u008f\u0001Jy\u0010£\u0001\u001a\u00020\u0005\"\u0005\b\u0000\u0010\u009a\u00012\u000e\u0010\u009c\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000\u009b\u00012\u0006\u0010\u0004\u001a\u00020k2F\u0010¢\u0001\u001aA\u0012\u001d\u0012\u001b\u0012\u0004\u0012\u00028\u00000\u009b\u0001¢\u0006\u000f\b\u009e\u0001\u0012\n\b\u009f\u0001\u0012\u0005\b\b(\u009c\u0001\u0012\u0017\u0012\u00150 \u0001¢\u0006\u000f\b\u009e\u0001\u0012\n\b\u009f\u0001\u0012\u0005\b\b(¡\u0001\u0012\u0004\u0012\u00020X0\u009d\u0001H&¢\u0006\u0006\b£\u0001\u0010¤\u0001R\u0018\u0010¡\u0001\u001a\u00030 \u00018&X¦\u0004¢\u0006\b\u001a\u0006\b¥\u0001\u0010¦\u0001\u0082\u0001\u0002§\u0001ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006¨\u0001À\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/style/a0;", "Landroidx/compose/runtime/s0;", "Landroidx/compose/ui/unit/e;", "Landroidx/compose/ui/unit/i;", "value", "", "p2", "(F)V", "l7", "l3", "Ja", "Y8", "K9", "M6", "start", "top", "end", "bottom", "A9", "(FFFF)V", "horizontal", "vertical", "i5", "(FF)V", "r6", "g8", "P5", "y5", "R4", "D7", "a2", "T4", "V3", "j1", "Landroidx/compose/ui/graphics/h2;", "mb", "(J)V", "Landroidx/compose/ui/graphics/x1;", "D9", "(Landroidx/compose/ui/graphics/x1;)V", "width", "color", "u8", "(FJ)V", "brush", "b6", "(FLandroidx/compose/ui/graphics/x1;)V", "T1", "E6", "height", "f2", "S8", "Landroidx/compose/ui/unit/m;", "B0", "", "fraction", "S3", "O5", "w5", "M3", "c1", "o8", "W2", "W0", "size", "S7", "p9", "N0", "n9", "o5", "I3", "e6", "I2", "v2", "H6", "m4", "t5", "x", "y", "N8", "Lo0/g;", "offset", "g1", "R3", "r3", "R2", "Landroidx/compose/ui/graphics/s5;", "H4", "", "h6", "(Z)V", "m8", "Y1", "a5", "F7", "S6", "Landroidx/compose/ui/graphics/j5;", "D1", "(Landroidx/compose/ui/graphics/j5;)V", "Landroidx/compose/ui/graphics/shadow/l;", "A0", "(Landroidx/compose/ui/graphics/shadow/l;)V", "", "r7", "([Landroidx/compose/ui/graphics/shadow/l;)V", "c6", "r2", "Landroidx/compose/foundation/style/k;", "Ia", "(Landroidx/compose/foundation/style/k;)V", "Landroidx/compose/animation/core/n;", "spec", "j3", "(Landroidx/compose/animation/core/n;Landroidx/compose/foundation/style/k;)V", "toSpec", "fromSpec", "X8", "(Landroidx/compose/animation/core/n;Landroidx/compose/animation/core/n;Landroidx/compose/foundation/style/k;)V", "Landroidx/compose/ui/text/v4;", "I0", "(Landroidx/compose/ui/text/v4;)V", "Y3", "N6", "Landroidx/compose/ui/text/style/n;", "l1", "(Landroidx/compose/ui/text/style/n;)V", "Landroidx/compose/ui/text/font/y;", "I7", "(Landroidx/compose/ui/text/font/y;)V", "Landroidx/compose/ui/text/style/w;", "L6", "(Landroidx/compose/ui/text/style/w;)V", "Landroidx/compose/ui/unit/a0;", "s1", "o9", "y1", "Landroidx/compose/ui/text/style/a;", "j7", "Landroidx/compose/ui/text/font/v0;", "N7", "(Landroidx/compose/ui/text/font/v0;)V", "Landroidx/compose/ui/text/font/q0;", "E9", "(I)V", "Landroidx/compose/ui/text/style/l;", "M1", "Landroidx/compose/ui/text/style/o;", "p5", "Landroidx/compose/ui/text/style/g;", "x6", "Landroidx/compose/ui/text/style/e;", "u5", "Landroidx/compose/ui/text/font/r0;", "D6", "T", "Landroidx/compose/foundation/style/d0;", "key", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "Landroidx/compose/foundation/style/c0;", "state", "active", "x5", "(Landroidx/compose/foundation/style/d0;Landroidx/compose/foundation/style/k;Lkotlin/jvm/functions/Function2;)V", "getState", "()Landroidx/compose/foundation/style/c0;", "Landroidx/compose/foundation/style/h;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface a0 extends s0, androidx.compose.ui.unit.e {
    static /* synthetic */ void D3(a0 a0Var, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: clip");
        }
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        a0Var.h6(z10);
    }

    void A0(@qd.l androidx.compose.ui.graphics.shadow.l lVar);

    void A9(float f10, float f11, float f12, float f13);

    void B0(long j10);

    void D1(@qd.l j5 j5Var);

    void D6(int i10);

    void D7(float f10);

    void D9(@qd.l x1 x1Var);

    void E6(float f10);

    void E9(int i10);

    void F7(long j10);

    void H4(long j10);

    void H6(@androidx.annotation.x(from = 0.0d) float f10);

    void I0(@qd.l v4 v4Var);

    void I2(@androidx.annotation.x(from = 0.0d) float f10);

    void I3(float f10, float f11);

    void I7(@qd.l androidx.compose.ui.text.font.y yVar);

    void Ia(@qd.l k kVar);

    void Ja(float f10);

    void K9(float f10);

    void L6(@qd.l androidx.compose.ui.text.style.w wVar);

    void M1(int i10);

    void M3(float f10);

    void M6(float f10);

    void N0(float f10);

    void N6(@qd.l x1 x1Var);

    void N7(@qd.l v0 v0Var);

    void N8(@androidx.annotation.x(from = 0.0d) float f10, @androidx.annotation.x(from = 0.0d) float f11);

    void O5(@androidx.annotation.x(from = 0.0d, to = 1.0d) float f10);

    void P5(float f10);

    void R2(float f10);

    void R3(float f10);

    void R4(float f10);

    void S3(@androidx.annotation.x(from = 0.0d, to = 1.0d) float f10);

    void S6(@qd.l x1 x1Var);

    void S7(long j10);

    void S8(float f10);

    void T1(float f10);

    void T4(float f10, float f11, float f12, float f13);

    void V3(float f10, float f11);

    void W0(float f10);

    void W2(float f10);

    void X8(@qd.l androidx.compose.animation.core.n<Float> nVar, @qd.l androidx.compose.animation.core.n<Float> nVar2, @qd.l k kVar);

    void Y1(long j10);

    void Y3(long j10);

    void Y8(float f10);

    void a2(float f10);

    void a5(@qd.l x1 x1Var);

    void b6(float f10, @qd.l x1 x1Var);

    void c1(float f10);

    void c6(@qd.l androidx.compose.ui.graphics.shadow.l lVar);

    void e6(@androidx.annotation.x(from = 0.0d, to = 1.0d) float f10);

    void f2(float f10, float f11);

    void g1(long j10);

    void g8(float f10);

    @qd.l
    c0 getState();

    void h6(boolean z10);

    void i5(float f10, float f11);

    void j1(float f10);

    void j3(@qd.l androidx.compose.animation.core.n<Float> nVar, @qd.l k kVar);

    void j7(float f10);

    void l1(@qd.l androidx.compose.ui.text.style.n nVar);

    void l3(float f10);

    void l7(float f10);

    void m4(@androidx.annotation.x(from = 0.0d) float f10);

    void m8(@androidx.annotation.x(from = 0.0d) float f10);

    void mb(long j10);

    void n9(float f10);

    void o5(long j10);

    void o8(float f10);

    void o9(long j10);

    void p2(float f10);

    void p5(int i10);

    void p9(float f10, float f11);

    void r2(@qd.l androidx.compose.ui.graphics.shadow.l... lVarArr);

    void r3(float f10);

    void r6(float f10);

    void r7(@qd.l androidx.compose.ui.graphics.shadow.l... lVarArr);

    void s1(long j10);

    void t5(@androidx.annotation.x(from = 0.0d) float f10);

    void u5(int i10);

    void u8(float f10, long j10);

    void v2(@androidx.annotation.x(from = 0.0d) float f10);

    void w5(float f10);

    <T> void x5(@qd.l d0<T> d0Var, @qd.l k kVar, @qd.l Function2<? super d0<T>, ? super c0, Boolean> function2);

    void x6(int i10);

    void y1(long j10);

    void y5(float f10);
}