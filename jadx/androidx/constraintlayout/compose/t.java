package androidx.constraintlayout.compose;

import android.annotation.SuppressLint;
import androidx.compose.runtime.a9;
import androidx.constraintlayout.core.parser.CLParsingException;
import androidx.constraintlayout.core.state.b;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ConstraintLayoutBaseScope.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000Ò\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0014\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010!\n\u0002\b\u0011\b'\u0018\u00002\u00020\u0001:\u0004\u0010\u008c\u0001!B\u0013\b\u0000\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\t\b\u0016¢\u0006\u0004\b\u0004\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0006J.\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\u00132\u0017\u0010\u0018\u001a\u0013\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\t0\u0015¢\u0006\u0002\b\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ.\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0014\u001a\u00020\u001b2\u0017\u0010\u0018\u001a\u0013\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\t0\u0015¢\u0006\u0002\b\u0017¢\u0006\u0004\b\u001d\u0010\u001eJ.\u0010!\u001a\u00020 2\u0006\u0010\u0014\u001a\u00020\u001f2\u0017\u0010\u0018\u001a\u0013\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\t0\u0015¢\u0006\u0002\b\u0017¢\u0006\u0004\b!\u0010\"J:\u0010%\u001a\u00020\t2\u0012\u0010$\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001f0#\"\u00020\u001f2\u0017\u0010\u0018\u001a\u0013\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\t0\u0015¢\u0006\u0002\b\u0017¢\u0006\u0004\b%\u0010&J\u0018\u0010*\u001a\u00020)2\u0006\u0010(\u001a\u00020'ø\u0001\u0000¢\u0006\u0004\b*\u0010+J\u0018\u0010,\u001a\u00020)2\u0006\u0010(\u001a\u00020'ø\u0001\u0000¢\u0006\u0004\b,\u0010+J\u0015\u0010/\u001a\u00020)2\u0006\u0010.\u001a\u00020-¢\u0006\u0004\b/\u0010+J\u0015\u00100\u001a\u00020)2\u0006\u0010.\u001a\u00020-¢\u0006\u0004\b0\u0010+J\u0018\u00101\u001a\u00020)2\u0006\u0010(\u001a\u00020'ø\u0001\u0000¢\u0006\u0004\b1\u0010+J\u0018\u00102\u001a\u00020)2\u0006\u0010(\u001a\u00020'ø\u0001\u0000¢\u0006\u0004\b2\u0010+J\u0015\u00103\u001a\u00020)2\u0006\u0010.\u001a\u00020-¢\u0006\u0004\b3\u0010+J\u0015\u00104\u001a\u00020)2\u0006\u0010.\u001a\u00020-¢\u0006\u0004\b4\u0010+J\u0018\u00106\u001a\u0002052\u0006\u0010(\u001a\u00020'ø\u0001\u0000¢\u0006\u0004\b6\u00107J\u0015\u00108\u001a\u0002052\u0006\u0010.\u001a\u00020-¢\u0006\u0004\b8\u00107J\u0018\u00109\u001a\u0002052\u0006\u0010(\u001a\u00020'ø\u0001\u0000¢\u0006\u0004\b9\u00107J\u0015\u0010:\u001a\u0002052\u0006\u0010.\u001a\u00020-¢\u0006\u0004\b:\u00107J.\u0010>\u001a\u00020)2\u0012\u0010<\u001a\n\u0012\u0006\b\u0001\u0012\u00020;0#\"\u00020;2\b\b\u0002\u0010=\u001a\u00020'ø\u0001\u0000¢\u0006\u0004\b>\u0010?J.\u0010@\u001a\u00020)2\u0012\u0010<\u001a\n\u0012\u0006\b\u0001\u0012\u00020;0#\"\u00020;2\b\b\u0002\u0010=\u001a\u00020'ø\u0001\u0000¢\u0006\u0004\b@\u0010?J.\u0010A\u001a\u0002052\u0012\u0010<\u001a\n\u0012\u0006\b\u0001\u0012\u00020;0#\"\u00020;2\b\b\u0002\u0010=\u001a\u00020'ø\u0001\u0000¢\u0006\u0004\bA\u0010BJ.\u0010C\u001a\u00020)2\u0012\u0010<\u001a\n\u0012\u0006\b\u0001\u0012\u00020;0#\"\u00020;2\b\b\u0002\u0010=\u001a\u00020'ø\u0001\u0000¢\u0006\u0004\bC\u0010?J.\u0010D\u001a\u00020)2\u0012\u0010<\u001a\n\u0012\u0006\b\u0001\u0012\u00020;0#\"\u00020;2\b\b\u0002\u0010=\u001a\u00020'ø\u0001\u0000¢\u0006\u0004\bD\u0010?J.\u0010E\u001a\u0002052\u0012\u0010<\u001a\n\u0012\u0006\b\u0001\u0012\u00020;0#\"\u00020;2\b\b\u0002\u0010=\u001a\u00020'ø\u0001\u0000¢\u0006\u0004\bE\u0010BJ \u0001\u0010W\u001a\u00020\u001f2\u0016\u0010<\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010;0#\"\u0004\u0018\u00010;2\b\b\u0002\u0010G\u001a\u00020F2\b\b\u0002\u0010H\u001a\u00020'2\b\b\u0002\u0010I\u001a\u00020'2\b\b\u0002\u0010J\u001a\u00020\u00072\b\b\u0002\u0010K\u001a\u00020'2\b\b\u0002\u0010M\u001a\u00020L2\b\b\u0002\u0010O\u001a\u00020N2\b\b\u0002\u0010Q\u001a\u00020P2\b\b\u0002\u0010R\u001a\u00020-2\b\b\u0002\u0010S\u001a\u00020-2\b\b\u0002\u0010U\u001a\u00020T2\b\b\u0002\u0010V\u001a\u00020Tø\u0001\u0000¢\u0006\u0004\bW\u0010XJª\u0001\u0010[\u001a\u00020\u001f2\u0016\u0010<\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010;0#\"\u0004\u0018\u00010;2\b\b\u0002\u0010G\u001a\u00020F2\b\b\u0002\u0010H\u001a\u00020'2\b\b\u0002\u0010I\u001a\u00020'2\b\b\u0002\u0010J\u001a\u00020\u00072\b\b\u0002\u0010Y\u001a\u00020'2\b\b\u0002\u0010Z\u001a\u00020'2\b\b\u0002\u0010M\u001a\u00020L2\b\b\u0002\u0010O\u001a\u00020N2\b\b\u0002\u0010Q\u001a\u00020P2\b\b\u0002\u0010R\u001a\u00020-2\b\b\u0002\u0010S\u001a\u00020-2\b\b\u0002\u0010U\u001a\u00020T2\b\b\u0002\u0010V\u001a\u00020Tø\u0001\u0000¢\u0006\u0004\b[\u0010\\J¾\u0001\u0010a\u001a\u00020\u001f2\u0016\u0010<\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010;0#\"\u0004\u0018\u00010;2\b\b\u0002\u0010G\u001a\u00020F2\b\b\u0002\u0010H\u001a\u00020'2\b\b\u0002\u0010I\u001a\u00020'2\b\b\u0002\u0010J\u001a\u00020\u00072\b\b\u0002\u0010]\u001a\u00020'2\b\b\u0002\u0010^\u001a\u00020'2\b\b\u0002\u0010_\u001a\u00020'2\b\b\u0002\u0010`\u001a\u00020'2\b\b\u0002\u0010M\u001a\u00020L2\b\b\u0002\u0010O\u001a\u00020N2\b\b\u0002\u0010Q\u001a\u00020P2\b\b\u0002\u0010R\u001a\u00020-2\b\b\u0002\u0010S\u001a\u00020-2\b\b\u0002\u0010U\u001a\u00020T2\b\b\u0002\u0010V\u001a\u00020Tø\u0001\u0000¢\u0006\u0004\ba\u0010bJ:\u0010f\u001a\u00020\u001f2\u0012\u0010<\u001a\n\u0012\u0006\b\u0001\u0012\u00020;0#\"\u00020;2\b\b\u0002\u0010c\u001a\u00020'2\b\b\u0002\u0010e\u001a\u00020dH\u0007ø\u0001\u0000¢\u0006\u0004\bf\u0010gJ:\u0010h\u001a\u00020\u001f2\u0012\u0010<\u001a\n\u0012\u0006\b\u0001\u0012\u00020;0#\"\u00020;2\b\b\u0002\u0010c\u001a\u00020'2\b\b\u0002\u0010e\u001a\u00020dH\u0007ø\u0001\u0000¢\u0006\u0004\bh\u0010gJ\u0094\u0001\u0010v\u001a\u00020\u001f2\u0012\u0010<\u001a\n\u0012\u0006\b\u0001\u0012\u00020;0#\"\u00020;2\b\b\u0001\u0010i\u001a\u00020\u00072\b\b\u0001\u0010j\u001a\u00020\u00072\b\b\u0002\u0010k\u001a\u00020F2\b\b\u0002\u0010l\u001a\u00020'2\b\b\u0002\u0010m\u001a\u00020'2\b\b\u0002\u0010n\u001a\u00020d2\b\b\u0002\u0010o\u001a\u00020d2\u000e\b\u0002\u0010q\u001a\b\u0012\u0004\u0012\u00020p0#2\u000e\b\u0002\u0010s\u001a\b\u0012\u0004\u0012\u00020r0#2\b\b\u0002\u0010u\u001a\u00020tø\u0001\u0000¢\u0006\u0004\bv\u0010wJ+\u0010z\u001a\u00020\u00132\u0012\u0010<\u001a\n\u0012\u0006\b\u0001\u0012\u00020;0#\"\u00020;2\b\b\u0002\u0010y\u001a\u00020x¢\u0006\u0004\bz\u0010{J+\u0010|\u001a\u00020\u001b2\u0012\u0010<\u001a\n\u0012\u0006\b\u0001\u0012\u00020;0#\"\u00020;2\b\b\u0002\u0010y\u001a\u00020x¢\u0006\u0004\b|\u0010}Jx\u0010\u0087\u0001\u001a\u00020;*\u00020;2\b\b\u0002\u0010~\u001a\u00020'2\b\b\u0002\u0010\u007f\u001a\u00020'2\t\b\u0002\u0010\u0080\u0001\u001a\u00020'2\t\b\u0002\u0010\u0081\u0001\u001a\u00020'2\t\b\u0002\u0010\u0082\u0001\u001a\u00020'2\t\b\u0002\u0010\u0083\u0001\u001a\u00020'2\t\b\u0002\u0010\u0084\u0001\u001a\u00020'2\t\b\u0002\u0010\u0085\u0001\u001a\u00020'2\t\b\u0002\u0010\u0086\u0001\u001a\u00020-ø\u0001\u0000¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001JM\u0010\u0089\u0001\u001a\u00020;*\u00020;2\b\b\u0002\u0010~\u001a\u00020'2\t\b\u0002\u0010\u0080\u0001\u001a\u00020'2\t\b\u0002\u0010\u0082\u0001\u001a\u00020'2\t\b\u0002\u0010\u0084\u0001\u001a\u00020'2\t\b\u0002\u0010\u0086\u0001\u001a\u00020-ø\u0001\u0000¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001JM\u0010\u008b\u0001\u001a\u00020;*\u00020;2\b\b\u0002\u0010\u007f\u001a\u00020'2\t\b\u0002\u0010\u0081\u0001\u001a\u00020'2\t\b\u0002\u0010\u0083\u0001\u001a\u00020'2\t\b\u0002\u0010\u0085\u0001\u001a\u00020'2\t\b\u0002\u0010\u0086\u0001\u001a\u00020-ø\u0001\u0000¢\u0006\u0006\b\u008b\u0001\u0010\u008a\u0001J\u0016\u0010\u008c\u0001\u001a\u00020\u0002*\u00020;H\u0000¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001J\u001e\u0010\u008f\u0001\u001a\u00020F2\t\u0010\u008e\u0001\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J\u0011\u0010\u0091\u0001\u001a\u00020\u0007H\u0016¢\u0006\u0005\b\u0091\u0001\u0010\rR8\u0010\u0097\u0001\u001a\u0015\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\t0\u00150\u0092\u00018\u0004X\u0085\u0004¢\u0006\u0016\n\u0005\b\u0010\u0010\u0093\u0001\u0012\u0005\b\u0096\u0001\u0010\u0006\u001a\u0006\b\u0094\u0001\u0010\u0095\u0001R&\u0010\u009c\u0001\u001a\u00020\u00028\u0000X\u0081\u0004¢\u0006\u0017\n\u0006\b\u008c\u0001\u0010\u0098\u0001\u0012\u0005\b\u009b\u0001\u0010\u0006\u001a\u0006\b\u0099\u0001\u0010\u009a\u0001R,\u0010 \u0001\u001a\u00020\u00078\u0000@\u0000X\u0081\u000e¢\u0006\u001b\n\u0004\b!\u00108\u0012\u0005\b\u009f\u0001\u0010\u0006\u001a\u0005\b\u009d\u0001\u0010\r\"\u0005\b\u009e\u0001\u0010\u000bR\u0015\u0010¡\u0001\u001a\u00020\u00078\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0019\u00108R\u0017\u0010¢\u0001\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u00108\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006£\u0001"}, d2 = {"Landroidx/constraintlayout/compose/t;", "", "Landroidx/constraintlayout/core/parser/h;", "extendFrom", "<init>", "(Landroidx/constraintlayout/core/parser/h;)V", "()V", "", "value", "", "d0", "(I)V", "K", "()I", "Landroidx/constraintlayout/compose/x2;", "state", "a", "(Landroidx/constraintlayout/compose/x2;)V", "b0", "Landroidx/constraintlayout/compose/a1;", "ref", "Lkotlin/Function1;", "Landroidx/constraintlayout/compose/b1;", "Lkotlin/ExtensionFunctionType;", "constrainBlock", "d", "(Landroidx/constraintlayout/compose/a1;Lkotlin/jvm/functions/Function1;)Landroidx/constraintlayout/compose/b1;", "Landroidx/constraintlayout/compose/l3;", "Landroidx/constraintlayout/compose/m3;", "e", "(Landroidx/constraintlayout/compose/l3;Lkotlin/jvm/functions/Function1;)Landroidx/constraintlayout/compose/m3;", "Landroidx/constraintlayout/compose/q;", "Landroidx/constraintlayout/compose/p;", "c", "(Landroidx/constraintlayout/compose/q;Lkotlin/jvm/functions/Function1;)Landroidx/constraintlayout/compose/p;", "", "refs", "f", "([Landroidx/constraintlayout/compose/q;Lkotlin/jvm/functions/Function1;)V", "Landroidx/compose/ui/unit/i;", "offset", "Landroidx/constraintlayout/compose/t$c;", "H", "(F)Landroidx/constraintlayout/compose/t$c;", "z", "", "fraction", "G", "y", "F", "B", "E", "A", "Landroidx/constraintlayout/compose/t$b;", "J", "(F)Landroidx/constraintlayout/compose/t$b;", "I", "D", "C", "Landroidx/constraintlayout/compose/p1;", "elements", "margin", "P", "([Landroidx/constraintlayout/compose/p1;F)Landroidx/constraintlayout/compose/t$c;", "g", "R", "([Landroidx/constraintlayout/compose/p1;F)Landroidx/constraintlayout/compose/t$b;", "o", "i", "k", "", "flowVertically", "verticalGap", "horizontalGap", "maxElement", "padding", "Landroidx/constraintlayout/compose/o3;", "wrapMode", "Landroidx/constraintlayout/compose/j3;", "verticalAlign", "Landroidx/constraintlayout/compose/y0;", "horizontalAlign", "horizontalFlowBias", "verticalFlowBias", "Landroidx/constraintlayout/compose/v0;", "verticalStyle", "horizontalStyle", "u", "([Landroidx/constraintlayout/compose/p1;ZFFIFLandroidx/constraintlayout/compose/o3;Landroidx/constraintlayout/compose/j3;Landroidx/constraintlayout/compose/y0;FFLandroidx/constraintlayout/compose/v0;Landroidx/constraintlayout/compose/v0;)Landroidx/constraintlayout/compose/q;", "paddingHorizontal", "paddingVertical", "q", "([Landroidx/constraintlayout/compose/p1;ZFFIFFLandroidx/constraintlayout/compose/o3;Landroidx/constraintlayout/compose/j3;Landroidx/constraintlayout/compose/y0;FFLandroidx/constraintlayout/compose/v0;Landroidx/constraintlayout/compose/v0;)Landroidx/constraintlayout/compose/q;", "paddingLeft", "paddingTop", "paddingRight", "paddingBottom", "s", "([Landroidx/constraintlayout/compose/p1;ZFFIFFFFLandroidx/constraintlayout/compose/o3;Landroidx/constraintlayout/compose/j3;Landroidx/constraintlayout/compose/y0;FFLandroidx/constraintlayout/compose/v0;Landroidx/constraintlayout/compose/v0;)Landroidx/constraintlayout/compose/q;", "spacing", "", "weights", "N", "([Landroidx/constraintlayout/compose/p1;F[F)Landroidx/constraintlayout/compose/q;", "m", "rows", "columns", "isHorizontalArrangement", "verticalSpacing", "horizontalSpacing", "rowWeights", "columnWeights", "Landroidx/constraintlayout/compose/t2;", "skips", "Landroidx/constraintlayout/compose/u2;", "spans", "Landroidx/constraintlayout/compose/w0;", "flags", "w", "([Landroidx/constraintlayout/compose/p1;IIZFF[F[F[Landroidx/constraintlayout/compose/t2;[Landroidx/constraintlayout/compose/u2;I)Landroidx/constraintlayout/compose/q;", "Landroidx/constraintlayout/compose/m;", "chainStyle", "L", "([Landroidx/constraintlayout/compose/p1;Landroidx/constraintlayout/compose/m;)Landroidx/constraintlayout/compose/a1;", "T", "([Landroidx/constraintlayout/compose/p1;Landroidx/constraintlayout/compose/m;)Landroidx/constraintlayout/compose/l3;", "startMargin", "topMargin", "endMargin", "bottomMargin", "startGoneMargin", "topGoneMargin", "endGoneMargin", "bottomGoneMargin", "weight", "e0", "(Landroidx/constraintlayout/compose/p1;FFFFFFFFF)Landroidx/constraintlayout/compose/p1;", "g0", "(Landroidx/constraintlayout/compose/p1;FFFFF)Landroidx/constraintlayout/compose/p1;", "i0", "b", "(Landroidx/constraintlayout/compose/p1;)Landroidx/constraintlayout/core/parser/h;", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "Ljava/util/List;", "Z", "()Ljava/util/List;", "a0", "tasks", "Landroidx/constraintlayout/core/parser/h;", "V", "()Landroidx/constraintlayout/core/parser/h;", "W", "containerObject", "X", "c0", "Y", "helpersHashCode", "HelpersStartId", "helperId", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nConstraintLayoutBaseScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConstraintLayoutBaseScope.kt\nandroidx/constraintlayout/compose/ConstraintLayoutBaseScope\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 ConstraintLayoutBaseScope.kt\nandroidx/constraintlayout/compose/LayoutReference\n*L\n1#1,1456:1\n13579#2,2:1457\n13579#2,2:1459\n13579#2,2:1461\n13579#2,2:1464\n13579#2,2:1466\n13579#2,2:1469\n13579#2,2:1471\n13579#2,2:1474\n13579#2,2:1476\n13579#2,2:1479\n13579#2,2:1481\n13579#2,2:1484\n13579#2,2:1486\n13579#2,2:1496\n13579#2,2:1498\n13579#2,2:1508\n13579#2:1512\n13580#2:1514\n13579#2,2:1515\n13579#2:1517\n13580#2:1519\n13579#2,2:1520\n149#3:1463\n149#3:1468\n149#3:1473\n149#3:1478\n149#3:1483\n149#3:1488\n149#3:1489\n149#3:1490\n149#3:1491\n149#3:1492\n149#3:1493\n149#3:1494\n149#3:1495\n149#3:1500\n149#3:1501\n149#3:1502\n149#3:1503\n149#3:1504\n149#3:1505\n149#3:1506\n149#3:1507\n149#3:1510\n149#3:1511\n149#3:1522\n149#3:1523\n149#3:1524\n149#3:1525\n149#3:1526\n149#3:1527\n149#3:1528\n149#3:1529\n149#3:1530\n149#3:1531\n149#3:1532\n149#3:1533\n149#3:1534\n149#3:1535\n149#3:1536\n149#3:1537\n149#3:1538\n149#3:1539\n149#3:1540\n149#3:1541\n149#3:1542\n149#3:1543\n149#3:1544\n149#3:1545\n1110#4:1513\n1110#4:1518\n*S KotlinDebug\n*F\n+ 1 ConstraintLayoutBaseScope.kt\nandroidx/constraintlayout/compose/ConstraintLayoutBaseScope\n*L\n139#1:1457,2\n333#1:1459,2\n343#1:1461,2\n356#1:1464,2\n366#1:1466,2\n376#1:1469,2\n386#1:1471,2\n396#1:1474,2\n406#1:1476,2\n419#1:1479,2\n429#1:1481,2\n439#1:1484,2\n449#1:1486,2\n612#1:1496,2\n640#1:1498,2\n788#1:1508,2\n837#1:1512\n837#1:1514\n865#1:1515,2\n882#1:1517\n882#1:1519\n910#1:1520,2\n329#1:1463\n351#1:1468\n372#1:1473\n392#1:1478\n414#1:1483\n435#1:1488\n478#1:1489\n479#1:1490\n481#1:1491\n535#1:1492\n536#1:1493\n538#1:1494\n539#1:1495\n595#1:1500\n596#1:1501\n598#1:1502\n599#1:1503\n600#1:1504\n601#1:1505\n661#1:1506\n694#1:1507\n767#1:1510\n768#1:1511\n944#1:1522\n945#1:1523\n946#1:1524\n947#1:1525\n948#1:1526\n949#1:1527\n950#1:1528\n951#1:1529\n1002#1:1530\n1004#1:1531\n1006#1:1532\n1008#1:1533\n994#1:1534\n995#1:1535\n996#1:1536\n997#1:1537\n1043#1:1538\n1045#1:1539\n1047#1:1540\n1049#1:1541\n1036#1:1542\n1037#1:1543\n1038#1:1544\n1039#1:1545\n838#1:1513\n883#1:1518\n*E\n"})
public abstract class t {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f38333f = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final List<Function1<x2, Unit>> f38334a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.constraintlayout.core.parser.h f38335b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f38336c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f38337d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f38338e;

    /* JADX INFO: compiled from: ConstraintLayoutBaseScope.kt */
    @a9
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0001HÀ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ$\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0002\u001a\u00020\u00018\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0017\u001a\u0004\b\u0018\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\t\u0010\u0019\u001a\u0004\b\u001a\u0010\n¨\u0006\u001b"}, d2 = {"Landroidx/constraintlayout/compose/t$a;", "", "id", "Landroidx/constraintlayout/compose/p1;", "reference", "<init>", "(Ljava/lang/Object;Landroidx/constraintlayout/compose/p1;)V", "a", "()Ljava/lang/Object;", "b", "()Landroidx/constraintlayout/compose/p1;", "c", "(Ljava/lang/Object;Landroidx/constraintlayout/compose/p1;)Landroidx/constraintlayout/compose/t$a;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Object;", "e", "Landroidx/constraintlayout/compose/p1;", "f", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f38339c = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final Object f38340a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private final p1 f38341b;

        public a(@qd.l Object obj, @qd.l p1 p1Var) {
            this.f38340a = obj;
            this.f38341b = p1Var;
        }

        public static a d(a aVar, Object obj, p1 p1Var, int i10, Object obj2) {
            if ((i10 & 1) != 0) {
                obj = aVar.f38340a;
            }
            if ((i10 & 2) != 0) {
                p1Var = aVar.f38341b;
            }
            aVar.getClass();
            return new a(obj, p1Var);
        }

        @qd.l
        public final Object a() {
            return this.f38340a;
        }

        @qd.l
        public final p1 b() {
            return this.f38341b;
        }

        @qd.l
        public final a c(@qd.l Object obj, @qd.l p1 p1Var) {
            return new a(obj, p1Var);
        }

        @qd.l
        public final Object e() {
            return this.f38340a;
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.g(this.f38340a, aVar.f38340a) && Intrinsics.g(this.f38341b, aVar.f38341b);
        }

        @qd.l
        public final p1 f() {
            return this.f38341b;
        }

        public int hashCode() {
            return this.f38341b.hashCode() + (this.f38340a.hashCode() * 31);
        }

        @qd.l
        public String toString() {
            return "BaselineAnchor(id=" + this.f38340a + ", reference=" + this.f38341b + ')';
        }
    }

    /* JADX INFO: compiled from: ConstraintLayoutBaseScope.kt */
    @a9
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B!\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0001HÀ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0003HÀ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ.\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0014\u0010\fJ\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0002\u001a\u00020\u00018\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\t\u0010\u0019\u001a\u0004\b\u001a\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001b\u001a\u0004\b\u001c\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\r\u0010\u001d\u001a\u0004\b\u001e\u0010\u000e¨\u0006\u001f"}, d2 = {"Landroidx/constraintlayout/compose/t$b;", "", "id", "", "index", "Landroidx/constraintlayout/compose/p1;", "reference", "<init>", "(Ljava/lang/Object;ILandroidx/constraintlayout/compose/p1;)V", "a", "()Ljava/lang/Object;", "b", "()I", "c", "()Landroidx/constraintlayout/compose/p1;", "d", "(Ljava/lang/Object;ILandroidx/constraintlayout/compose/p1;)Landroidx/constraintlayout/compose/t$b;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Object;", "f", "I", "g", "Landroidx/constraintlayout/compose/p1;", "h", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class b {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final int f38342d = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final Object f38343a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f38344b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        private final p1 f38345c;

        public b(@qd.l Object obj, int i10, @qd.l p1 p1Var) {
            this.f38343a = obj;
            this.f38344b = i10;
            this.f38345c = p1Var;
        }

        public static b e(b bVar, Object obj, int i10, p1 p1Var, int i11, Object obj2) {
            if ((i11 & 1) != 0) {
                obj = bVar.f38343a;
            }
            if ((i11 & 2) != 0) {
                i10 = bVar.f38344b;
            }
            if ((i11 & 4) != 0) {
                p1Var = bVar.f38345c;
            }
            bVar.getClass();
            return new b(obj, i10, p1Var);
        }

        @qd.l
        public final Object a() {
            return this.f38343a;
        }

        public final int b() {
            return this.f38344b;
        }

        @qd.l
        public final p1 c() {
            return this.f38345c;
        }

        @qd.l
        public final b d(@qd.l Object obj, int i10, @qd.l p1 p1Var) {
            return new b(obj, i10, p1Var);
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.g(this.f38343a, bVar.f38343a) && this.f38344b == bVar.f38344b && Intrinsics.g(this.f38345c, bVar.f38345c);
        }

        @qd.l
        public final Object f() {
            return this.f38343a;
        }

        public final int g() {
            return this.f38344b;
        }

        @qd.l
        public final p1 h() {
            return this.f38345c;
        }

        public int hashCode() {
            return this.f38345c.hashCode() + androidx.compose.animation.core.r1.a(this.f38344b, this.f38343a.hashCode() * 31, 31);
        }

        @qd.l
        public String toString() {
            return "HorizontalAnchor(id=" + this.f38343a + ", index=" + this.f38344b + ", reference=" + this.f38345c + ')';
        }
    }

    /* JADX INFO: compiled from: ConstraintLayoutBaseScope.kt */
    @a9
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B!\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0001HÀ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0003HÀ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ.\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0014\u0010\fJ\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0002\u001a\u00020\u00018\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\t\u0010\u0019\u001a\u0004\b\u001a\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001b\u001a\u0004\b\u001c\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\r\u0010\u001d\u001a\u0004\b\u001e\u0010\u000e¨\u0006\u001f"}, d2 = {"Landroidx/constraintlayout/compose/t$c;", "", "id", "", "index", "Landroidx/constraintlayout/compose/p1;", "reference", "<init>", "(Ljava/lang/Object;ILandroidx/constraintlayout/compose/p1;)V", "a", "()Ljava/lang/Object;", "b", "()I", "c", "()Landroidx/constraintlayout/compose/p1;", "d", "(Ljava/lang/Object;ILandroidx/constraintlayout/compose/p1;)Landroidx/constraintlayout/compose/t$c;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Object;", "f", "I", "g", "Landroidx/constraintlayout/compose/p1;", "h", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final int f38346d = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final Object f38347a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f38348b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        private final p1 f38349c;

        public c(@qd.l Object obj, int i10, @qd.l p1 p1Var) {
            this.f38347a = obj;
            this.f38348b = i10;
            this.f38349c = p1Var;
        }

        public static c e(c cVar, Object obj, int i10, p1 p1Var, int i11, Object obj2) {
            if ((i11 & 1) != 0) {
                obj = cVar.f38347a;
            }
            if ((i11 & 2) != 0) {
                i10 = cVar.f38348b;
            }
            if ((i11 & 4) != 0) {
                p1Var = cVar.f38349c;
            }
            cVar.getClass();
            return new c(obj, i10, p1Var);
        }

        @qd.l
        public final Object a() {
            return this.f38347a;
        }

        public final int b() {
            return this.f38348b;
        }

        @qd.l
        public final p1 c() {
            return this.f38349c;
        }

        @qd.l
        public final c d(@qd.l Object obj, int i10, @qd.l p1 p1Var) {
            return new c(obj, i10, p1Var);
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return Intrinsics.g(this.f38347a, cVar.f38347a) && this.f38348b == cVar.f38348b && Intrinsics.g(this.f38349c, cVar.f38349c);
        }

        @qd.l
        public final Object f() {
            return this.f38347a;
        }

        public final int g() {
            return this.f38348b;
        }

        @qd.l
        public final p1 h() {
            return this.f38349c;
        }

        public int hashCode() {
            return this.f38349c.hashCode() + androidx.compose.animation.core.r1.a(this.f38348b, this.f38347a.hashCode() * 31, 31);
        }

        @qd.l
        public String toString() {
            return "VerticalAnchor(id=" + this.f38347a + ", index=" + this.f38348b + ", reference=" + this.f38349c + ')';
        }
    }

    /* JADX INFO: compiled from: ConstraintLayoutBaseScope.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/constraintlayout/compose/t2;", "it", "", "d", "(Ljava/lang/String;)Ljava/lang/CharSequence;"}, k = 3, mv = {1, 8, 0})
    static final class d extends Lambda implements Function1<t2, CharSequence> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final d f38350b = new d(1);

        d() {
            super(1);
        }

        public final CharSequence d(String str) {
            return str;
        }

        @Override // kotlin.jvm.functions.Function1
        public CharSequence invoke(t2 t2Var) {
            return t2Var.j();
        }
    }

    /* JADX INFO: compiled from: ConstraintLayoutBaseScope.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/constraintlayout/compose/u2;", "it", "", "d", "(Ljava/lang/String;)Ljava/lang/CharSequence;"}, k = 3, mv = {1, 8, 0})
    static final class e extends Lambda implements Function1<u2, CharSequence> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final e f38351b = new e(1);

        e() {
            super(1);
        }

        public final CharSequence d(String str) {
            return str;
        }

        @Override // kotlin.jvm.functions.Function1
        public CharSequence invoke(u2 u2Var) {
            return u2Var.j();
        }
    }

    public t(@qd.m androidx.constraintlayout.core.parser.h hVar) {
        this.f38334a = new ArrayList();
        this.f38335b = hVar != null ? hVar.T() : new androidx.constraintlayout.core.parser.h(new char[0]);
        this.f38337d = 1000;
        this.f38338e = 1000;
    }

    private final int K() {
        int i10 = this.f38338e;
        this.f38338e = i10 + 1;
        return i10;
    }

    public static a1 M(t tVar, p1[] p1VarArr, m mVar, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createHorizontalChain");
        }
        if ((i10 & 2) != 0) {
            m.f38141c.getClass();
            mVar = m.f38143e;
        }
        return tVar.L(p1VarArr, mVar);
    }

    public static q O(t tVar, p1[] p1VarArr, float f10, float[] fArr, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createRow-lG28NQ4");
        }
        if ((i10 & 2) != 0) {
            f10 = 0;
        }
        if ((i10 & 4) != 0) {
            fArr = new float[0];
        }
        return tVar.N(p1VarArr, f10, fArr);
    }

    public static c Q(t tVar, p1[] p1VarArr, float f10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createStartBarrier-3ABfNKs");
        }
        if ((i10 & 2) != 0) {
            f10 = 0;
        }
        return tVar.P(p1VarArr, f10);
    }

    public static b S(t tVar, p1[] p1VarArr, float f10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createTopBarrier-3ABfNKs");
        }
        if ((i10 & 2) != 0) {
            f10 = 0;
        }
        return tVar.R(p1VarArr, f10);
    }

    public static l3 U(t tVar, p1[] p1VarArr, m mVar, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createVerticalChain");
        }
        if ((i10 & 2) != 0) {
            m.f38141c.getClass();
            mVar = m.f38143e;
        }
        return tVar.T(p1VarArr, mVar);
    }

    @PublishedApi
    public static /* synthetic */ void W() {
    }

    @PublishedApi
    public static /* synthetic */ void Y() {
    }

    @Deprecated(message = "Tasks is unused, it breaks the immutability promise.")
    protected static /* synthetic */ void a0() {
    }

    private final void d0(int i10) {
        this.f38336c = ((this.f38336c * 1009) + i10) % 1000000007;
    }

    public static p1 f0(t tVar, p1 p1Var, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: withChainParams-ouYQatA");
        }
        tVar.e0(p1Var, (i10 & 1) != 0 ? 0 : f10, (i10 & 2) != 0 ? 0 : f11, (i10 & 4) != 0 ? 0 : f12, (i10 & 8) != 0 ? 0 : f13, (i10 & 16) != 0 ? 0 : f14, (i10 & 32) != 0 ? 0 : f15, (i10 & 64) != 0 ? 0 : f16, (i10 & 128) != 0 ? 0 : f17, (i10 & 256) != 0 ? Float.NaN : f18);
        return p1Var;
    }

    public static c h(t tVar, p1[] p1VarArr, float f10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createAbsoluteLeftBarrier-3ABfNKs");
        }
        if ((i10 & 2) != 0) {
            f10 = 0;
        }
        return tVar.g(p1VarArr, f10);
    }

    public static p1 h0(t tVar, p1 p1Var, float f10, float f11, float f12, float f13, float f14, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: withHorizontalChainParams-YLPp7PM");
        }
        if ((i10 & 1) != 0) {
            f10 = 0;
        }
        float f15 = 0;
        tVar.e0(p1Var, f10, f15, (i10 & 2) != 0 ? 0 : f11, f15, (i10 & 4) != 0 ? 0 : f12, f15, (i10 & 8) != 0 ? 0 : f13, f15, (i10 & 16) != 0 ? Float.NaN : f14);
        return p1Var;
    }

    public static c j(t tVar, p1[] p1VarArr, float f10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createAbsoluteRightBarrier-3ABfNKs");
        }
        if ((i10 & 2) != 0) {
            f10 = 0;
        }
        return tVar.i(p1VarArr, f10);
    }

    public static p1 j0(t tVar, p1 p1Var, float f10, float f11, float f12, float f13, float f14, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: withVerticalChainParams-YLPp7PM");
        }
        if ((i10 & 1) != 0) {
            f10 = 0;
        }
        float f15 = 0;
        tVar.e0(p1Var, f15, f10, f15, (i10 & 2) != 0 ? 0 : f11, f15, (i10 & 4) != 0 ? 0 : f12, f15, (i10 & 8) != 0 ? 0 : f13, (i10 & 16) != 0 ? Float.NaN : f14);
        return p1Var;
    }

    public static b l(t tVar, p1[] p1VarArr, float f10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createBottomBarrier-3ABfNKs");
        }
        if ((i10 & 2) != 0) {
            f10 = 0;
        }
        return tVar.k(p1VarArr, f10);
    }

    public static q n(t tVar, p1[] p1VarArr, float f10, float[] fArr, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createColumn-lG28NQ4");
        }
        if ((i10 & 2) != 0) {
            f10 = 0;
        }
        if ((i10 & 4) != 0) {
            fArr = new float[0];
        }
        return tVar.m(p1VarArr, f10, fArr);
    }

    public static c p(t tVar, p1[] p1VarArr, float f10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createEndBarrier-3ABfNKs");
        }
        if ((i10 & 2) != 0) {
            f10 = 0;
        }
        return tVar.o(p1VarArr, f10);
    }

    public static q r(t tVar, p1[] p1VarArr, boolean z10, float f10, float f11, int i10, float f12, float f13, o3 o3Var, j3 j3Var, y0 y0Var, float f14, float f15, v0 v0Var, v0 v0Var2, int i11, Object obj) {
        o3 o3Var2;
        j3 j3Var2;
        y0 y0Var2;
        v0 v0Var3;
        v0 v0Var4;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createFlow-6oEtc9w");
        }
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        float f16 = (i11 & 4) != 0 ? 0 : f10;
        float f17 = (i11 & 8) != 0 ? 0 : f11;
        int i12 = (i11 & 16) != 0 ? 0 : i10;
        float f18 = (i11 & 32) != 0 ? 0 : f12;
        float f19 = (i11 & 64) != 0 ? 0 : f13;
        if ((i11 & 128) != 0) {
            o3.f38214b.getClass();
            o3Var2 = o3.f38216d;
        } else {
            o3Var2 = o3Var;
        }
        if ((i11 & 256) != 0) {
            j3.f38098b.getClass();
            j3Var2 = j3.f38102f;
        } else {
            j3Var2 = j3Var;
        }
        if ((i11 & 512) != 0) {
            y0.f38506b.getClass();
            y0Var2 = y0.f38510f;
        } else {
            y0Var2 = y0Var;
        }
        float f20 = (i11 & 1024) != 0 ? 0.0f : f14;
        float f21 = (i11 & 2048) == 0 ? f15 : 0.0f;
        if ((i11 & 4096) != 0) {
            v0.f38414b.getClass();
            v0Var3 = v0.f38418f;
        } else {
            v0Var3 = v0Var;
        }
        if ((i11 & 8192) != 0) {
            v0.f38414b.getClass();
            v0Var4 = v0.f38418f;
        } else {
            v0Var4 = v0Var2;
        }
        return tVar.q(p1VarArr, z10, f16, f17, i12, f18, f19, o3Var2, j3Var2, y0Var2, f20, f21, v0Var3, v0Var4);
    }

    public static q t(t tVar, p1[] p1VarArr, boolean z10, float f10, float f11, int i10, float f12, float f13, float f14, float f15, o3 o3Var, j3 j3Var, y0 y0Var, float f16, float f17, v0 v0Var, v0 v0Var2, int i11, Object obj) {
        o3 o3Var2;
        j3 j3Var2;
        y0 y0Var2;
        v0 v0Var3;
        v0 v0Var4;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createFlow-Fgo90cY");
        }
        boolean z11 = (i11 & 2) != 0 ? false : z10;
        float f18 = (i11 & 4) != 0 ? 0 : f10;
        float f19 = (i11 & 8) != 0 ? 0 : f11;
        int i12 = (i11 & 16) != 0 ? 0 : i10;
        float f20 = (i11 & 32) != 0 ? 0 : f12;
        float f21 = (i11 & 64) != 0 ? 0 : f13;
        float f22 = (i11 & 128) != 0 ? 0 : f14;
        float f23 = (i11 & 256) != 0 ? 0 : f15;
        if ((i11 & 512) != 0) {
            o3.f38214b.getClass();
            o3Var2 = o3.f38216d;
        } else {
            o3Var2 = o3Var;
        }
        if ((i11 & 1024) != 0) {
            j3.f38098b.getClass();
            j3Var2 = j3.f38102f;
        } else {
            j3Var2 = j3Var;
        }
        if ((i11 & 2048) != 0) {
            y0.f38506b.getClass();
            y0Var2 = y0.f38510f;
        } else {
            y0Var2 = y0Var;
        }
        float f24 = (i11 & 4096) != 0 ? 0.0f : f16;
        float f25 = (i11 & 8192) == 0 ? f17 : 0.0f;
        if ((i11 & 16384) != 0) {
            v0.f38414b.getClass();
            v0Var3 = v0.f38418f;
        } else {
            v0Var3 = v0Var;
        }
        if ((i11 & 32768) != 0) {
            v0.f38414b.getClass();
            v0Var4 = v0.f38418f;
        } else {
            v0Var4 = v0Var2;
        }
        return tVar.s(p1VarArr, z11, f18, f19, i12, f20, f21, f22, f23, o3Var2, j3Var2, y0Var2, f24, f25, v0Var3, v0Var4);
    }

    public static q v(t tVar, p1[] p1VarArr, boolean z10, float f10, float f11, int i10, float f12, o3 o3Var, j3 j3Var, y0 y0Var, float f13, float f14, v0 v0Var, v0 v0Var2, int i11, Object obj) {
        o3 o3Var2;
        j3 j3Var2;
        y0 y0Var2;
        v0 v0Var3;
        v0 v0Var4;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createFlow-IkjhEj4");
        }
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        if ((i11 & 4) != 0) {
            f10 = 0;
        }
        float f15 = (i11 & 8) != 0 ? 0 : f11;
        int i12 = (i11 & 16) != 0 ? 0 : i10;
        float f16 = (i11 & 32) != 0 ? 0 : f12;
        if ((i11 & 64) != 0) {
            o3.f38214b.getClass();
            o3Var2 = o3.f38216d;
        } else {
            o3Var2 = o3Var;
        }
        if ((i11 & 128) != 0) {
            j3.f38098b.getClass();
            j3Var2 = j3.f38102f;
        } else {
            j3Var2 = j3Var;
        }
        if ((i11 & 256) != 0) {
            y0.f38506b.getClass();
            y0Var2 = y0.f38510f;
        } else {
            y0Var2 = y0Var;
        }
        float f17 = (i11 & 512) != 0 ? 0.0f : f13;
        float f18 = (i11 & 1024) == 0 ? f14 : 0.0f;
        if ((i11 & 2048) != 0) {
            v0.f38414b.getClass();
            v0Var3 = v0.f38418f;
        } else {
            v0Var3 = v0Var;
        }
        if ((i11 & 4096) != 0) {
            v0.f38414b.getClass();
            v0Var4 = v0.f38418f;
        } else {
            v0Var4 = v0Var2;
        }
        return tVar.u(p1VarArr, z10, f10, f15, i12, f16, o3Var2, j3Var2, y0Var2, f17, f18, v0Var3, v0Var4);
    }

    public static q x(t tVar, p1[] p1VarArr, int i10, int i11, boolean z10, float f10, float f11, float[] fArr, float[] fArr2, t2[] t2VarArr, u2[] u2VarArr, int i12, int i13, Object obj) {
        int i14;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createGrid-Hu23Yyw");
        }
        boolean z11 = (i13 & 8) != 0 ? true : z10;
        float f12 = (i13 & 16) != 0 ? 0 : f10;
        float f13 = (i13 & 32) != 0 ? 0 : f11;
        float[] fArr3 = (i13 & 64) != 0 ? new float[0] : fArr;
        float[] fArr4 = (i13 & 128) != 0 ? new float[0] : fArr2;
        t2[] t2VarArr2 = (i13 & 256) != 0 ? new t2[0] : t2VarArr;
        u2[] u2VarArr2 = (i13 & 512) != 0 ? new u2[0] : u2VarArr;
        if ((i13 & 1024) != 0) {
            w0.f38485b.getClass();
            i14 = w0.f38486c;
        } else {
            i14 = i12;
        }
        return tVar.w(p1VarArr, i10, i11, z11, f12, f13, fArr3, fArr4, t2VarArr2, u2VarArr2, i14);
    }

    @qd.l
    public final c A(float f10) {
        return y(1.0f - f10);
    }

    @qd.l
    public final c B(float f10) {
        q1 q1Var = new q1(Integer.valueOf(K()));
        androidx.constraintlayout.core.parser.h hVarB = b(q1Var);
        hVarB.z0("type", "vGuideline");
        hVarB.y0("right", f10);
        d0(6);
        d0(Float.hashCode(f10));
        return new c(q1Var.c(), 0, q1Var);
    }

    @qd.l
    public final b C(float f10) {
        return I(1.0f - f10);
    }

    @qd.l
    public final b D(float f10) {
        q1 q1Var = new q1(Integer.valueOf(K()));
        androidx.constraintlayout.core.parser.h hVarB = b(q1Var);
        hVarB.z0("type", "hGuideline");
        hVarB.y0("end", f10);
        d0(9);
        d0(Float.hashCode(f10));
        return new b(q1Var.c(), 0, q1Var);
    }

    @qd.l
    public final c E(float f10) {
        q1 q1Var = new q1(Integer.valueOf(K()));
        androidx.constraintlayout.core.parser.a aVar = new androidx.constraintlayout.core.parser.a(new char[0]);
        aVar.Q(androidx.constraintlayout.core.parser.j.S("end"));
        aVar.Q(new androidx.constraintlayout.core.parser.g(f10));
        androidx.constraintlayout.core.parser.h hVarB = b(q1Var);
        hVarB.z0("type", "vGuideline");
        hVarB.x0("percent", aVar);
        d0(3);
        d0(Float.hashCode(f10));
        return new c(q1Var.c(), 0, q1Var);
    }

    @qd.l
    public final c F(float f10) {
        q1 q1Var = new q1(Integer.valueOf(K()));
        androidx.constraintlayout.core.parser.h hVarB = b(q1Var);
        hVarB.z0("type", "vGuideline");
        hVarB.y0("end", f10);
        d0(5);
        d0(Float.hashCode(f10));
        return new c(q1Var.c(), 0, q1Var);
    }

    @qd.l
    public final c G(float f10) {
        q1 q1Var = new q1(Integer.valueOf(K()));
        androidx.constraintlayout.core.parser.a aVar = new androidx.constraintlayout.core.parser.a(new char[0]);
        aVar.Q(androidx.constraintlayout.core.parser.j.S("start"));
        aVar.Q(new androidx.constraintlayout.core.parser.g(f10));
        androidx.constraintlayout.core.parser.h hVarB = b(q1Var);
        hVarB.z0("type", "vGuideline");
        hVarB.x0("percent", aVar);
        d0(3);
        d0(Float.hashCode(f10));
        return new c(q1Var.c(), 0, q1Var);
    }

    @qd.l
    public final c H(float f10) {
        q1 q1Var = new q1(Integer.valueOf(K()));
        androidx.constraintlayout.core.parser.h hVarB = b(q1Var);
        hVarB.z0("type", "vGuideline");
        hVarB.y0("start", f10);
        d0(1);
        d0(Float.hashCode(f10));
        return new c(q1Var.c(), 0, q1Var);
    }

    @qd.l
    public final b I(float f10) {
        q1 q1Var = new q1(Integer.valueOf(K()));
        androidx.constraintlayout.core.parser.h hVarB = b(q1Var);
        hVarB.z0("type", "hGuideline");
        hVarB.y0("percent", f10);
        d0(8);
        d0(Float.hashCode(f10));
        return new b(q1Var.c(), 0, q1Var);
    }

    @qd.l
    public final b J(float f10) {
        q1 q1Var = new q1(Integer.valueOf(K()));
        androidx.constraintlayout.core.parser.h hVarB = b(q1Var);
        hVarB.z0("type", "hGuideline");
        hVarB.y0("start", f10);
        d0(7);
        d0(Float.hashCode(f10));
        return new b(q1Var.c(), 0, q1Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [androidx.constraintlayout.core.parser.c, androidx.constraintlayout.core.parser.e] */
    /* JADX WARN: Type inference failed for: r4v6, types: [androidx.constraintlayout.core.parser.c, androidx.constraintlayout.core.parser.h] */
    /* JADX WARN: Type inference failed for: r7v5, types: [androidx.constraintlayout.core.parser.j] */
    /* JADX WARN: Type inference failed for: r7v6, types: [androidx.constraintlayout.core.parser.e] */
    /* JADX WARN: Type inference failed for: r7v7, types: [androidx.constraintlayout.core.parser.c] */
    /* JADX WARN: Type inference failed for: r9v0, types: [androidx.constraintlayout.compose.t] */
    @qd.l
    public final a1 L(@qd.l p1[] p1VarArr, @qd.l m mVar) {
        ?? S;
        a1 a1Var = new a1(Integer.valueOf(K()));
        ?? aVar = new androidx.constraintlayout.core.parser.a(new char[0]);
        for (p1 p1Var : p1VarArr) {
            Object obj = p1Var.f38258b.get(((ClassReference) Reflection.d(l.class)).V());
            if (!(obj instanceof l)) {
                obj = null;
            }
            l lVar = (l) obj;
            if (lVar != null) {
                S = new androidx.constraintlayout.core.parser.a(new char[0]);
                S.Q(androidx.constraintlayout.core.parser.j.S(p1Var.c().toString()));
                S.Q(new androidx.constraintlayout.core.parser.g(lVar.j()));
                S.Q(new androidx.constraintlayout.core.parser.g(lVar.g()));
                S.Q(new androidx.constraintlayout.core.parser.g(lVar.e()));
                S.Q(new androidx.constraintlayout.core.parser.g(lVar.f()));
                S.Q(new androidx.constraintlayout.core.parser.g(lVar.d()));
            } else {
                S = androidx.constraintlayout.core.parser.j.S(p1Var.c().toString());
            }
            aVar.Q(S);
        }
        androidx.constraintlayout.core.parser.a aVar2 = new androidx.constraintlayout.core.parser.a(new char[0]);
        aVar2.Q(androidx.constraintlayout.core.parser.j.S(mVar.e()));
        Float fD = mVar.d();
        aVar2.Q(new androidx.constraintlayout.core.parser.g(fD != null ? fD.floatValue() : 0.5f));
        ?? B = b(a1Var);
        B.z0("type", "hChain");
        B.x0("contains", aVar);
        B.x0("style", aVar2);
        d0(16);
        for (p1 p1Var2 : p1VarArr) {
            d0(p1Var2.hashCode());
        }
        d0(mVar.hashCode());
        return a1Var;
    }

    @qd.l
    @SuppressLint({"Range"})
    public final q N(@qd.l p1[] p1VarArr, float f10, @qd.l float[] fArr) {
        if ((fArr.length == 0) || p1VarArr.length == fArr.length) {
            return x(this, (p1[]) Arrays.copyOf(p1VarArr, p1VarArr.length), 1, 0, false, 0.0f, f10, null, fArr, null, null, 0, 1880, null);
        }
        StringBuilder sb2 = new StringBuilder("Number of weights (");
        sb2.append(fArr.length);
        sb2.append(") should match number of elements (");
        throw new IllegalArgumentException(android.support.v4.media.b.a(sb2, p1VarArr.length, ")."));
    }

    @qd.l
    public final c P(@qd.l p1[] p1VarArr, float f10) {
        q1 q1Var = new q1(Integer.valueOf(K()));
        androidx.constraintlayout.core.parser.a aVar = new androidx.constraintlayout.core.parser.a(new char[0]);
        for (p1 p1Var : p1VarArr) {
            aVar.Q(androidx.constraintlayout.core.parser.j.S(p1Var.c().toString()));
        }
        androidx.constraintlayout.core.parser.h hVarB = b(q1Var);
        hVarB.z0("type", "barrier");
        hVarB.z0("direction", "start");
        hVarB.y0("margin", f10);
        hVarB.x0("contains", aVar);
        d0(10);
        for (p1 p1Var2 : p1VarArr) {
            d0(p1Var2.hashCode());
        }
        d0(Float.hashCode(f10));
        return new c(q1Var.c(), 0, q1Var);
    }

    @qd.l
    public final b R(@qd.l p1[] p1VarArr, float f10) {
        q1 q1Var = new q1(Integer.valueOf(K()));
        androidx.constraintlayout.core.parser.a aVar = new androidx.constraintlayout.core.parser.a(new char[0]);
        for (p1 p1Var : p1VarArr) {
            aVar.Q(androidx.constraintlayout.core.parser.j.S(p1Var.c().toString()));
        }
        androidx.constraintlayout.core.parser.h hVarB = b(q1Var);
        hVarB.z0("type", "barrier");
        hVarB.z0("direction", "top");
        hVarB.y0("margin", f10);
        hVarB.x0("contains", aVar);
        d0(12);
        for (p1 p1Var2 : p1VarArr) {
            d0(p1Var2.hashCode());
        }
        d0(Float.hashCode(f10));
        return new b(q1Var.c(), 0, q1Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [androidx.constraintlayout.core.parser.c, androidx.constraintlayout.core.parser.e] */
    /* JADX WARN: Type inference failed for: r4v6, types: [androidx.constraintlayout.core.parser.c, androidx.constraintlayout.core.parser.h] */
    /* JADX WARN: Type inference failed for: r7v5, types: [androidx.constraintlayout.core.parser.j] */
    /* JADX WARN: Type inference failed for: r7v6, types: [androidx.constraintlayout.core.parser.e] */
    /* JADX WARN: Type inference failed for: r7v7, types: [androidx.constraintlayout.core.parser.c] */
    /* JADX WARN: Type inference failed for: r9v0, types: [androidx.constraintlayout.compose.t] */
    @qd.l
    public final l3 T(@qd.l p1[] p1VarArr, @qd.l m mVar) {
        ?? S;
        l3 l3Var = new l3(Integer.valueOf(K()));
        ?? aVar = new androidx.constraintlayout.core.parser.a(new char[0]);
        for (p1 p1Var : p1VarArr) {
            Object obj = p1Var.f38258b.get(((ClassReference) Reflection.d(l.class)).V());
            if (!(obj instanceof l)) {
                obj = null;
            }
            l lVar = (l) obj;
            if (lVar != null) {
                S = new androidx.constraintlayout.core.parser.a(new char[0]);
                S.Q(androidx.constraintlayout.core.parser.j.S(p1Var.c().toString()));
                S.Q(new androidx.constraintlayout.core.parser.g(lVar.j()));
                S.Q(new androidx.constraintlayout.core.parser.g(lVar.i()));
                S.Q(new androidx.constraintlayout.core.parser.g(lVar.c()));
                S.Q(new androidx.constraintlayout.core.parser.g(lVar.h()));
                S.Q(new androidx.constraintlayout.core.parser.g(lVar.b()));
            } else {
                S = androidx.constraintlayout.core.parser.j.S(p1Var.c().toString());
            }
            aVar.Q(S);
        }
        androidx.constraintlayout.core.parser.a aVar2 = new androidx.constraintlayout.core.parser.a(new char[0]);
        aVar2.Q(androidx.constraintlayout.core.parser.j.S(mVar.e()));
        Float fD = mVar.d();
        aVar2.Q(new androidx.constraintlayout.core.parser.g(fD != null ? fD.floatValue() : 0.5f));
        ?? B = b(l3Var);
        B.z0("type", "vChain");
        B.x0("contains", aVar);
        B.x0("style", aVar2);
        d0(17);
        for (p1 p1Var2 : p1VarArr) {
            d0(p1Var2.hashCode());
        }
        d0(mVar.hashCode());
        return l3Var;
    }

    @qd.l
    public final androidx.constraintlayout.core.parser.h V() {
        return this.f38335b;
    }

    public final int X() {
        return this.f38336c;
    }

    @qd.l
    protected final List<Function1<x2, Unit>> Z() {
        return this.f38334a;
    }

    public final void a(@qd.l x2 x2Var) throws CLParsingException {
        androidx.constraintlayout.core.state.b.D(this.f38335b, x2Var, new b.e());
    }

    @qd.l
    public final androidx.constraintlayout.core.parser.h b(@qd.l p1 p1Var) {
        String string = p1Var.c().toString();
        if (this.f38335b.n0(string) == null) {
            this.f38335b.x0(string, new androidx.constraintlayout.core.parser.h(new char[0]));
        }
        return this.f38335b.m0(string);
    }

    public void b0() {
        this.f38335b.clear();
        this.f38338e = this.f38337d;
        this.f38336c = 0;
    }

    @qd.l
    public final p c(@qd.l q qVar, @qd.l Function1<? super p, Unit> function1) {
        p pVar = new p(qVar.c(), b(qVar));
        function1.invoke(pVar);
        return pVar;
    }

    public final void c0(int i10) {
        this.f38336c = i10;
    }

    @qd.l
    public final b1 d(@qd.l a1 a1Var, @qd.l Function1<? super b1, Unit> function1) {
        b1 b1Var = new b1(a1Var.c(), b(a1Var));
        function1.invoke(b1Var);
        return b1Var;
    }

    @qd.l
    public final m3 e(@qd.l l3 l3Var, @qd.l Function1<? super m3, Unit> function1) {
        m3 m3Var = new m3(l3Var.c(), b(l3Var));
        function1.invoke(m3Var);
        return m3Var;
    }

    @qd.l
    public final p1 e0(@qd.l p1 p1Var, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18) {
        p1Var.d(new l(f10, f11, f12, f13, f14, f15, f16, f17, f18, null));
        return p1Var;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof t) {
            return Intrinsics.g(this.f38335b, ((t) obj).f38335b);
        }
        return false;
    }

    public final void f(@qd.l q[] qVarArr, @qd.l Function1<? super p, Unit> function1) {
        for (q qVar : qVarArr) {
            c(qVar, function1);
        }
    }

    @qd.l
    public final c g(@qd.l p1[] p1VarArr, float f10) {
        q1 q1Var = new q1(Integer.valueOf(K()));
        androidx.constraintlayout.core.parser.a aVar = new androidx.constraintlayout.core.parser.a(new char[0]);
        for (p1 p1Var : p1VarArr) {
            aVar.Q(androidx.constraintlayout.core.parser.j.S(p1Var.c().toString()));
        }
        androidx.constraintlayout.core.parser.h hVarB = b(q1Var);
        hVarB.z0("type", "barrier");
        hVarB.z0("direction", "left");
        hVarB.y0("margin", f10);
        hVarB.x0("contains", aVar);
        d0(11);
        for (p1 p1Var2 : p1VarArr) {
            d0(p1Var2.hashCode());
        }
        d0(Float.hashCode(f10));
        return new c(q1Var.c(), 0, q1Var);
    }

    @qd.l
    public final p1 g0(@qd.l p1 p1Var, float f10, float f11, float f12, float f13, float f14) {
        float f15 = 0;
        e0(p1Var, f10, f15, f11, f15, f12, f15, f13, f15, f14);
        return p1Var;
    }

    public int hashCode() {
        return this.f38335b.hashCode();
    }

    @qd.l
    public final c i(@qd.l p1[] p1VarArr, float f10) {
        q1 q1Var = new q1(Integer.valueOf(K()));
        androidx.constraintlayout.core.parser.a aVar = new androidx.constraintlayout.core.parser.a(new char[0]);
        for (p1 p1Var : p1VarArr) {
            aVar.Q(androidx.constraintlayout.core.parser.j.S(p1Var.c().toString()));
        }
        androidx.constraintlayout.core.parser.h hVarB = b(q1Var);
        hVarB.z0("type", "barrier");
        hVarB.z0("direction", "right");
        hVarB.y0("margin", f10);
        hVarB.x0("contains", aVar);
        d0(14);
        for (p1 p1Var2 : p1VarArr) {
            d0(p1Var2.hashCode());
        }
        d0(Float.hashCode(f10));
        return new c(q1Var.c(), 0, q1Var);
    }

    @qd.l
    public final p1 i0(@qd.l p1 p1Var, float f10, float f11, float f12, float f13, float f14) {
        float f15 = 0;
        e0(p1Var, f15, f10, f15, f11, f15, f12, f15, f13, f14);
        return p1Var;
    }

    @qd.l
    public final b k(@qd.l p1[] p1VarArr, float f10) {
        q1 q1Var = new q1(Integer.valueOf(K()));
        androidx.constraintlayout.core.parser.a aVar = new androidx.constraintlayout.core.parser.a(new char[0]);
        for (p1 p1Var : p1VarArr) {
            aVar.Q(androidx.constraintlayout.core.parser.j.S(p1Var.c().toString()));
        }
        androidx.constraintlayout.core.parser.h hVarB = b(q1Var);
        hVarB.z0("type", "barrier");
        hVarB.z0("direction", "bottom");
        hVarB.y0("margin", f10);
        hVarB.x0("contains", aVar);
        d0(15);
        for (p1 p1Var2 : p1VarArr) {
            d0(p1Var2.hashCode());
        }
        d0(Float.hashCode(f10));
        return new b(q1Var.c(), 0, q1Var);
    }

    @qd.l
    @SuppressLint({"Range"})
    public final q m(@qd.l p1[] p1VarArr, float f10, @qd.l float[] fArr) {
        if ((fArr.length == 0) || p1VarArr.length == fArr.length) {
            return x(this, (p1[]) Arrays.copyOf(p1VarArr, p1VarArr.length), 0, 1, false, f10, 0.0f, fArr, null, null, null, 0, 1960, null);
        }
        StringBuilder sb2 = new StringBuilder("Number of weights (");
        sb2.append(fArr.length);
        sb2.append(") should match number of elements (");
        throw new IllegalArgumentException(android.support.v4.media.b.a(sb2, p1VarArr.length, ")."));
    }

    @qd.l
    public final c o(@qd.l p1[] p1VarArr, float f10) {
        q1 q1Var = new q1(Integer.valueOf(K()));
        androidx.constraintlayout.core.parser.a aVar = new androidx.constraintlayout.core.parser.a(new char[0]);
        for (p1 p1Var : p1VarArr) {
            aVar.Q(androidx.constraintlayout.core.parser.j.S(p1Var.c().toString()));
        }
        androidx.constraintlayout.core.parser.h hVarB = b(q1Var);
        hVarB.z0("type", "barrier");
        hVarB.z0("direction", "end");
        hVarB.y0("margin", f10);
        hVarB.x0("contains", aVar);
        d0(13);
        for (p1 p1Var2 : p1VarArr) {
            d0(p1Var2.hashCode());
        }
        d0(Float.hashCode(f10));
        return new c(q1Var.c(), 0, q1Var);
    }

    @qd.l
    public final q q(@qd.l p1[] p1VarArr, boolean z10, float f10, float f11, int i10, float f12, float f13, @qd.l o3 o3Var, @qd.l j3 j3Var, @qd.l y0 y0Var, float f14, float f15, @qd.l v0 v0Var, @qd.l v0 v0Var2) {
        return s((p1[]) Arrays.copyOf(p1VarArr, p1VarArr.length), z10, f10, f11, i10, f12, f13, f12, f13, o3Var, j3Var, y0Var, f14, f15, v0Var, v0Var2);
    }

    @qd.l
    public final q s(@qd.l p1[] p1VarArr, boolean z10, float f10, float f11, int i10, float f12, float f13, float f14, float f15, @qd.l o3 o3Var, @qd.l j3 j3Var, @qd.l y0 y0Var, float f16, float f17, @qd.l v0 v0Var, @qd.l v0 v0Var2) {
        q qVar = new q(Integer.valueOf(K()));
        androidx.constraintlayout.core.parser.a aVar = new androidx.constraintlayout.core.parser.a(new char[0]);
        for (p1 p1Var : p1VarArr) {
            if (p1Var != null) {
                aVar.Q(androidx.constraintlayout.core.parser.j.S(p1Var.c().toString()));
            }
        }
        androidx.constraintlayout.core.parser.a aVar2 = new androidx.constraintlayout.core.parser.a(new char[0]);
        aVar2.Q(new androidx.constraintlayout.core.parser.g(f12));
        aVar2.Q(new androidx.constraintlayout.core.parser.g(f13));
        aVar2.Q(new androidx.constraintlayout.core.parser.g(f14));
        aVar2.Q(new androidx.constraintlayout.core.parser.g(f15));
        androidx.constraintlayout.core.parser.h hVarB = b(qVar);
        hVarB.x0("contains", aVar);
        hVarB.z0("type", z10 ? "vFlow" : "hFlow");
        hVarB.y0("vGap", f10);
        hVarB.y0("hGap", f11);
        hVarB.y0("maxElement", i10);
        hVarB.x0("padding", aVar2);
        hVarB.z0("wrap", o3Var.d());
        hVarB.z0("vAlign", j3Var.e());
        hVarB.z0("hAlign", y0Var.d());
        hVarB.y0("hFlowBias", f16);
        hVarB.y0("vFlowBias", f17);
        hVarB.z0("vStyle", v0Var.d());
        hVarB.z0("hStyle", v0Var2.d());
        d0(16);
        int length = p1VarArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            p1 p1Var2 = p1VarArr[i11];
            d0(p1Var2 != null ? p1Var2.hashCode() : 0);
        }
        return qVar;
    }

    @qd.l
    public final q u(@qd.l p1[] p1VarArr, boolean z10, float f10, float f11, int i10, float f12, @qd.l o3 o3Var, @qd.l j3 j3Var, @qd.l y0 y0Var, float f13, float f14, @qd.l v0 v0Var, @qd.l v0 v0Var2) {
        return s((p1[]) Arrays.copyOf(p1VarArr, p1VarArr.length), z10, f10, f11, i10, f12, f12, f12, f12, o3Var, j3Var, y0Var, f13, f14, v0Var, v0Var2);
    }

    @qd.l
    public final q w(@qd.l p1[] p1VarArr, @androidx.annotation.g0(from = 1) int i10, @androidx.annotation.g0(from = 1) int i11, boolean z10, float f10, float f11, @qd.l float[] fArr, @qd.l float[] fArr2, @qd.l t2[] t2VarArr, @qd.l u2[] u2VarArr, int i12) {
        if (!(fArr.length == 0) && i10 > 0 && i10 != fArr.length) {
            throw new IllegalArgumentException("Number of weights (" + fArr.length + ") should match number of rows (" + i10 + ").");
        }
        if (fArr2.length != 0 && i11 > 0 && i11 != fArr2.length) {
            throw new IllegalArgumentException("Number of weights (" + fArr2.length + ") should match number of columns (" + i11 + ").");
        }
        q qVar = new q(Integer.valueOf(K()));
        androidx.constraintlayout.core.parser.a aVar = new androidx.constraintlayout.core.parser.a(new char[0]);
        for (p1 p1Var : p1VarArr) {
            aVar.Q(androidx.constraintlayout.core.parser.j.S(p1Var.c().toString()));
        }
        String strAh = fArr.length > 1 ? ArraysKt.Ah(fArr, ",", null, null, 0, null, null, 62, null) : "";
        String strAh2 = fArr2.length > 1 ? ArraysKt.Ah(fArr2, ",", null, null, 0, null, null, 62, null) : "";
        String strDh = t2VarArr.length == 0 ? "" : ArraysKt.Dh(t2VarArr, ",", null, null, 0, null, d.f38350b, 30, null);
        String strDh2 = u2VarArr.length != 0 ? ArraysKt.Dh(u2VarArr, ",", null, null, 0, null, e.f38351b, 30, null) : "";
        androidx.constraintlayout.core.parser.h hVarB = b(qVar);
        hVarB.x0("contains", aVar);
        hVarB.z0("type", "grid");
        hVarB.y0("orientation", z10 ? 0.0f : 1.0f);
        hVarB.y0("rows", i10);
        hVarB.y0("columns", i11);
        hVarB.y0("vGap", f10);
        hVarB.y0("hGap", f11);
        hVarB.z0("rowWeights", strAh);
        hVarB.z0("columnWeights", strAh2);
        hVarB.z0("skips", strDh);
        hVarB.z0("spans", strDh2);
        hVarB.y0("flags", i12);
        return qVar;
    }

    @qd.l
    public final c y(float f10) {
        q1 q1Var = new q1(Integer.valueOf(K()));
        androidx.constraintlayout.core.parser.h hVarB = b(q1Var);
        hVarB.z0("type", "vGuideline");
        hVarB.y0("percent", f10);
        d0(4);
        d0(Float.hashCode(f10));
        return new c(q1Var.c(), 0, q1Var);
    }

    @qd.l
    public final c z(float f10) {
        q1 q1Var = new q1(Integer.valueOf(K()));
        androidx.constraintlayout.core.parser.h hVarB = b(q1Var);
        hVarB.z0("type", "vGuideline");
        hVarB.y0("left", f10);
        d0(2);
        d0(Float.hashCode(f10));
        return new c(q1Var.c(), 0, q1Var);
    }

    public t() {
        this(null);
    }
}