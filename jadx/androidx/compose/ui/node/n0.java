package androidx.compose.ui.node;

import androidx.compose.runtime.a9;
import androidx.compose.ui.g0;
import androidx.compose.ui.graphics.d4;
import androidx.compose.ui.graphics.e4;
import androidx.compose.ui.graphics.l3;
import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LayoutNodeDrawScope.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u008a\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ4\u0010\u0010\u001a\u00020\u0007*\u00020\n2\u0006\u0010\f\u001a\u00020\u000b2\u0017\u0010\u000f\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00070\r¢\u0006\u0002\b\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0016\u001a\u00020\u0007*\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0016\u0010\u0017J9\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u0015\u001a\u0004\u0018\u00010\nH\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ9\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\nH\u0000¢\u0006\u0004\b\u001f\u0010 J^\u00101\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020#2\u0006\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u00020(2\b\u0010+\u001a\u0004\u0018\u00010*2\b\b\u0001\u0010,\u001a\u00020&2\b\u0010.\u001a\u0004\u0018\u00010-2\u0006\u00100\u001a\u00020/H\u0096\u0001¢\u0006\u0004\b1\u00102J^\u00105\u001a\u00020\u00072\u0006\u00104\u001a\u0002032\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020#2\u0006\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u00020(2\b\u0010+\u001a\u0004\u0018\u00010*2\b\b\u0001\u0010,\u001a\u00020&2\b\u0010.\u001a\u0004\u0018\u00010-2\u0006\u00100\u001a\u00020/H\u0096\u0001¢\u0006\u0004\b5\u00106JL\u0010:\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020!2\u0006\u00107\u001a\u00020#2\u0006\u0010\f\u001a\u00020\u00182\b\b\u0001\u0010,\u001a\u00020&2\u0006\u00109\u001a\u0002082\b\u0010.\u001a\u0004\u0018\u00010-2\u0006\u00100\u001a\u00020/H\u0096\u0001¢\u0006\u0004\b:\u0010;JL\u0010<\u001a\u00020\u00072\u0006\u00104\u001a\u0002032\u0006\u00107\u001a\u00020#2\u0006\u0010\f\u001a\u00020\u00182\b\b\u0001\u0010,\u001a\u00020&2\u0006\u00109\u001a\u0002082\b\u0010.\u001a\u0004\u0018\u00010-2\u0006\u00100\u001a\u00020/H\u0096\u0001¢\u0006\u0004\b<\u0010=JD\u0010@\u001a\u00020\u00072\u0006\u0010?\u001a\u00020>2\u0006\u00107\u001a\u00020#2\b\b\u0001\u0010,\u001a\u00020&2\u0006\u00109\u001a\u0002082\b\u0010.\u001a\u0004\u0018\u00010-2\u0006\u00100\u001a\u00020/H\u0096\u0001¢\u0006\u0004\b@\u0010AJ\\\u0010G\u001a\u00020\u00072\u0006\u0010?\u001a\u00020>2\u0006\u0010C\u001a\u00020B2\u0006\u0010D\u001a\u00020\u000b2\u0006\u0010E\u001a\u00020B2\u0006\u0010F\u001a\u00020\u000b2\b\b\u0001\u0010,\u001a\u00020&2\u0006\u00109\u001a\u0002082\b\u0010.\u001a\u0004\u0018\u00010-2\u0006\u00100\u001a\u00020/H\u0097\u0001¢\u0006\u0004\bG\u0010HJd\u0010K\u001a\u00020\u00072\u0006\u0010?\u001a\u00020>2\u0006\u0010C\u001a\u00020B2\u0006\u0010D\u001a\u00020\u000b2\u0006\u0010E\u001a\u00020B2\u0006\u0010F\u001a\u00020\u000b2\b\b\u0001\u0010,\u001a\u00020&2\u0006\u00109\u001a\u0002082\b\u0010.\u001a\u0004\u0018\u00010-2\u0006\u00100\u001a\u00020/2\u0006\u0010J\u001a\u00020IH\u0096\u0001¢\u0006\u0004\bK\u0010LJT\u0010O\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020!2\u0006\u00107\u001a\u00020#2\u0006\u0010\f\u001a\u00020\u00182\u0006\u0010N\u001a\u00020M2\b\b\u0001\u0010,\u001a\u00020&2\u0006\u00109\u001a\u0002082\b\u0010.\u001a\u0004\u0018\u00010-2\u0006\u00100\u001a\u00020/H\u0096\u0001¢\u0006\u0004\bO\u0010PJT\u0010Q\u001a\u00020\u00072\u0006\u00104\u001a\u0002032\u0006\u00107\u001a\u00020#2\u0006\u0010\f\u001a\u00020\u00182\u0006\u0010N\u001a\u00020M2\u0006\u00109\u001a\u0002082\b\b\u0001\u0010,\u001a\u00020&2\b\u0010.\u001a\u0004\u0018\u00010-2\u0006\u00100\u001a\u00020/H\u0096\u0001¢\u0006\u0004\bQ\u0010RJL\u0010U\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020!2\u0006\u0010S\u001a\u00020&2\u0006\u0010T\u001a\u00020#2\b\b\u0001\u0010,\u001a\u00020&2\u0006\u00109\u001a\u0002082\b\u0010.\u001a\u0004\u0018\u00010-2\u0006\u00100\u001a\u00020/H\u0096\u0001¢\u0006\u0004\bU\u0010VJL\u0010W\u001a\u00020\u00072\u0006\u00104\u001a\u0002032\u0006\u0010S\u001a\u00020&2\u0006\u0010T\u001a\u00020#2\b\b\u0001\u0010,\u001a\u00020&2\u0006\u00109\u001a\u0002082\b\u0010.\u001a\u0004\u0018\u00010-2\u0006\u00100\u001a\u00020/H\u0096\u0001¢\u0006\u0004\bW\u0010XJL\u0010Y\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020!2\u0006\u00107\u001a\u00020#2\u0006\u0010\f\u001a\u00020\u00182\b\b\u0001\u0010,\u001a\u00020&2\u0006\u00109\u001a\u0002082\b\u0010.\u001a\u0004\u0018\u00010-2\u0006\u00100\u001a\u00020/H\u0096\u0001¢\u0006\u0004\bY\u0010;JL\u0010Z\u001a\u00020\u00072\u0006\u00104\u001a\u0002032\u0006\u00107\u001a\u00020#2\u0006\u0010\f\u001a\u00020\u00182\b\b\u0001\u0010,\u001a\u00020&2\u0006\u00109\u001a\u0002082\b\u0010.\u001a\u0004\u0018\u00010-2\u0006\u00100\u001a\u00020/H\u0096\u0001¢\u0006\u0004\bZ\u0010=Jd\u0010_\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020!2\u0006\u0010[\u001a\u00020&2\u0006\u0010\\\u001a\u00020&2\u0006\u0010^\u001a\u00020]2\u0006\u00107\u001a\u00020#2\u0006\u0010\f\u001a\u00020\u00182\b\b\u0001\u0010,\u001a\u00020&2\u0006\u00109\u001a\u0002082\b\u0010.\u001a\u0004\u0018\u00010-2\u0006\u00100\u001a\u00020/H\u0096\u0001¢\u0006\u0004\b_\u0010`Jd\u0010a\u001a\u00020\u00072\u0006\u00104\u001a\u0002032\u0006\u0010[\u001a\u00020&2\u0006\u0010\\\u001a\u00020&2\u0006\u0010^\u001a\u00020]2\u0006\u00107\u001a\u00020#2\u0006\u0010\f\u001a\u00020\u00182\b\b\u0001\u0010,\u001a\u00020&2\u0006\u00109\u001a\u0002082\b\u0010.\u001a\u0004\u0018\u00010-2\u0006\u00100\u001a\u00020/H\u0096\u0001¢\u0006\u0004\ba\u0010bJD\u0010e\u001a\u00020\u00072\u0006\u0010d\u001a\u00020c2\u0006\u00104\u001a\u0002032\b\b\u0001\u0010,\u001a\u00020&2\u0006\u00109\u001a\u0002082\b\u0010.\u001a\u0004\u0018\u00010-2\u0006\u00100\u001a\u00020/H\u0096\u0001¢\u0006\u0004\be\u0010fJD\u0010g\u001a\u00020\u00072\u0006\u0010d\u001a\u00020c2\u0006\u0010\"\u001a\u00020!2\b\b\u0001\u0010,\u001a\u00020&2\u0006\u00109\u001a\u0002082\b\u0010.\u001a\u0004\u0018\u00010-2\u0006\u00100\u001a\u00020/H\u0096\u0001¢\u0006\u0004\bg\u0010hJd\u0010m\u001a\u00020\u00072\f\u0010j\u001a\b\u0012\u0004\u0012\u00020#0i2\u0006\u0010l\u001a\u00020k2\u0006\u00104\u001a\u0002032\u0006\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u00020(2\b\u0010+\u001a\u0004\u0018\u00010*2\b\b\u0001\u0010,\u001a\u00020&2\b\u0010.\u001a\u0004\u0018\u00010-2\u0006\u00100\u001a\u00020/H\u0096\u0001¢\u0006\u0004\bm\u0010nJd\u0010o\u001a\u00020\u00072\f\u0010j\u001a\b\u0012\u0004\u0012\u00020#0i2\u0006\u0010l\u001a\u00020k2\u0006\u0010\"\u001a\u00020!2\u0006\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u00020(2\b\u0010+\u001a\u0004\u0018\u00010*2\b\b\u0001\u0010,\u001a\u00020&2\b\u0010.\u001a\u0004\u0018\u00010-2\u0006\u00100\u001a\u00020/H\u0096\u0001¢\u0006\u0004\bo\u0010pJ\u0014\u0010r\u001a\u00020&*\u00020qH\u0097\u0001¢\u0006\u0004\br\u0010sJ\u0014\u0010u\u001a\u00020&*\u00020tH\u0097\u0001¢\u0006\u0004\bu\u0010vJ\u0014\u0010x\u001a\u00020w*\u00020qH\u0097\u0001¢\u0006\u0004\bx\u0010yJ\u0014\u0010z\u001a\u00020w*\u00020tH\u0097\u0001¢\u0006\u0004\bz\u0010{J\u0014\u0010|\u001a\u00020q*\u00020wH\u0097\u0001¢\u0006\u0004\b|\u0010}J\u0014\u0010~\u001a\u00020q*\u00020&H\u0097\u0001¢\u0006\u0004\b~\u0010sJ\u0014\u0010\u007f\u001a\u00020q*\u00020tH\u0097\u0001¢\u0006\u0004\b\u007f\u0010vJ\u0017\u0010\u0080\u0001\u001a\u00020t*\u00020wH\u0097\u0001¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J\u0017\u0010\u0082\u0001\u001a\u00020t*\u00020&H\u0097\u0001¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J\u0017\u0010\u0084\u0001\u001a\u00020t*\u00020qH\u0097\u0001¢\u0006\u0006\b\u0084\u0001\u0010\u0083\u0001J\u0019\u0010\u0087\u0001\u001a\u00030\u0086\u0001*\u00030\u0085\u0001H\u0097\u0001¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J\u0018\u0010\u008a\u0001\u001a\u00020\u0018*\u00030\u0089\u0001H\u0097\u0001¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J\u0018\u0010\u008c\u0001\u001a\u00030\u0089\u0001*\u00020\u0018H\u0097\u0001¢\u0006\u0006\b\u008c\u0001\u0010\u008b\u0001R\u001b\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\u0010\n\u0006\b\u008d\u0001\u0010\u008e\u0001\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001R\u001a\u0010\u001c\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0092\u0001R\u0018\u0010\u0096\u0001\u001a\u00030\u0093\u00018\u0016X\u0096\u0005¢\u0006\b\u001a\u0006\b\u0094\u0001\u0010\u0095\u0001R\u0016\u0010T\u001a\u00020#8VX\u0096\u0005¢\u0006\b\u001a\u0006\b\u0097\u0001\u0010\u0098\u0001R\u0016\u0010\f\u001a\u00020\u00188VX\u0096\u0005¢\u0006\b\u001a\u0006\b\u0099\u0001\u0010\u0098\u0001R\u0018\u0010\u009d\u0001\u001a\u00030\u009a\u00018\u0016X\u0096\u0005¢\u0006\b\u001a\u0006\b\u009b\u0001\u0010\u009c\u0001R\u0017\u0010\u009f\u0001\u001a\u00020&8\u0016X\u0097\u0005¢\u0006\b\u001a\u0006\b\u008d\u0001\u0010\u009e\u0001R\u0017\u0010¡\u0001\u001a\u00020&8\u0016X\u0097\u0005¢\u0006\b\u001a\u0006\b \u0001\u0010\u009e\u0001¨\u0006¢\u0001"}, d2 = {"Landroidx/compose/ui/node/n0;", "Landroidx/compose/ui/graphics/drawscope/f;", "Landroidx/compose/ui/graphics/drawscope/c;", "Landroidx/compose/ui/graphics/drawscope/a;", "canvasDrawScope", "<init>", "(Landroidx/compose/ui/graphics/drawscope/a;)V", "", "d6", "()V", "Landroidx/compose/ui/graphics/layer/c;", "Landroidx/compose/ui/unit/v;", "size", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "block", "M4", "(Landroidx/compose/ui/graphics/layer/c;JLkotlin/jvm/functions/Function1;)V", "Landroidx/compose/ui/node/t;", "Landroidx/compose/ui/graphics/z1;", "canvas", "layer", "L", "(Landroidx/compose/ui/node/t;Landroidx/compose/ui/graphics/z1;Landroidx/compose/ui/graphics/layer/c;)V", "Lo0/n;", "Landroidx/compose/ui/node/m1;", "coordinator", "Landroidx/compose/ui/g0$d;", "drawNode", "w", "(Landroidx/compose/ui/graphics/z1;JLandroidx/compose/ui/node/m1;Landroidx/compose/ui/g0$d;Landroidx/compose/ui/graphics/layer/c;)V", "z", "(Landroidx/compose/ui/graphics/z1;JLandroidx/compose/ui/node/m1;Landroidx/compose/ui/node/t;Landroidx/compose/ui/graphics/layer/c;)V", "Landroidx/compose/ui/graphics/x1;", "brush", "Lo0/g;", "start", "end", "", "strokeWidth", "Landroidx/compose/ui/graphics/n5;", "cap", "Landroidx/compose/ui/graphics/e4;", "pathEffect", "alpha", "Landroidx/compose/ui/graphics/i2;", "colorFilter", "Landroidx/compose/ui/graphics/n1;", "blendMode", "Fa", "(Landroidx/compose/ui/graphics/x1;JJFILandroidx/compose/ui/graphics/e4;FLandroidx/compose/ui/graphics/i2;I)V", "Landroidx/compose/ui/graphics/h2;", "color", "P3", "(JJJFILandroidx/compose/ui/graphics/e4;FLandroidx/compose/ui/graphics/i2;I)V", "topLeft", "Landroidx/compose/ui/graphics/drawscope/i;", "style", "J3", "(Landroidx/compose/ui/graphics/x1;JJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V", "r9", "(JJJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V", "Landroidx/compose/ui/graphics/l3;", "image", "x3", "(Landroidx/compose/ui/graphics/l3;JFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V", "Landroidx/compose/ui/unit/r;", "srcOffset", "srcSize", "dstOffset", "dstSize", "R8", "(Landroidx/compose/ui/graphics/l3;JJJJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V", "Landroidx/compose/ui/graphics/c3;", "filterQuality", "Ua", "(Landroidx/compose/ui/graphics/l3;JJJJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;II)V", "Lo0/a;", "cornerRadius", "fa", "(Landroidx/compose/ui/graphics/x1;JJJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V", "p8", "(JJJJLandroidx/compose/ui/graphics/drawscope/i;FLandroidx/compose/ui/graphics/i2;I)V", "radius", "center", "Ta", "(Landroidx/compose/ui/graphics/x1;FJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V", "h4", "(JFJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V", "ra", "k4", "startAngle", "sweepAngle", "", "useCenter", "Q3", "(Landroidx/compose/ui/graphics/x1;FFZJJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V", "u4", "(JFFZJJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V", "Landroidx/compose/ui/graphics/d4;", "path", "T3", "(Landroidx/compose/ui/graphics/d4;JFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V", "h2", "(Landroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/x1;FLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V", "", "points", "Landroidx/compose/ui/graphics/s4;", "pointMode", "ya", "(Ljava/util/List;IJFILandroidx/compose/ui/graphics/e4;FLandroidx/compose/ui/graphics/i2;I)V", "K1", "(Ljava/util/List;ILandroidx/compose/ui/graphics/x1;FILandroidx/compose/ui/graphics/e4;FLandroidx/compose/ui/graphics/i2;I)V", "Landroidx/compose/ui/unit/i;", "va", "(F)F", "Landroidx/compose/ui/unit/a0;", "s8", "(J)F", "", "f8", "(F)I", "Ha", "(J)I", "I4", "(I)F", "K4", "H", "F1", "(I)J", "I1", "(F)J", "i0", "Landroidx/compose/ui/unit/l;", "Lo0/j;", "U4", "(Landroidx/compose/ui/unit/l;)Lo0/j;", "Landroidx/compose/ui/unit/m;", "E5", "(J)J", "O0", "a", "Landroidx/compose/ui/graphics/drawscope/a;", "G", "()Landroidx/compose/ui/graphics/drawscope/a;", "b", "Landroidx/compose/ui/node/t;", "Landroidx/compose/ui/graphics/drawscope/d;", "j5", "()Landroidx/compose/ui/graphics/drawscope/d;", "drawContext", "d0", "()J", "e", "Landroidx/compose/ui/unit/x;", "getLayoutDirection", "()Landroidx/compose/ui/unit/x;", "layoutDirection", "()F", "density", "s0", "fontScale", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nLayoutNodeDrawScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LayoutNodeDrawScope.kt\nandroidx/compose/ui/node/LayoutNodeDrawScope\n+ 2 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 4 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 5 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 6 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 7 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n+ 8 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 9 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,153:1\n233#2:154\n305#2,15:264\n321#2,10:280\n78#3,5:155\n87#4:160\n87#4:211\n87#4:212\n87#4:213\n573#5:161\n586#5,12:162\n602#5,2:175\n604#5,8:180\n612#5,9:191\n621#5,8:203\n573#5:214\n586#5,12:215\n602#5,2:228\n604#5,8:233\n612#5,9:244\n621#5,8:256\n247#6:174\n247#6:227\n240#7,3:177\n243#7,3:200\n240#7,3:230\n243#7,3:253\n1107#8:188\n1085#8,2:189\n1107#8:241\n1085#8,2:242\n1#9:279\n*S KotlinDebug\n*F\n+ 1 LayoutNodeDrawScope.kt\nandroidx/compose/ui/node/LayoutNodeDrawScope\n*L\n47#1:154\n131#1:264,15\n131#1:280,10\n49#1:155,5\n64#1:160\n71#1:211\n106#1:212\n119#1:213\n64#1:161\n64#1:162,12\n64#1:175,2\n64#1:180,8\n64#1:191,9\n64#1:203,8\n119#1:214\n119#1:215,12\n119#1:228,2\n119#1:233,8\n119#1:244,9\n119#1:256,8\n64#1:174\n119#1:227\n64#1:177,3\n64#1:200,3\n119#1:230,3\n119#1:253,3\n64#1:188\n64#1:189,2\n119#1:241\n119#1:242,2\n*E\n"})
public final class n0 implements androidx.compose.ui.graphics.drawscope.f, androidx.compose.ui.graphics.drawscope.c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f34731c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.graphics.drawscope.a f34732a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private t f34733b;

    /* JADX INFO: compiled from: LayoutNodeDrawScope.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/graphics/drawscope/f;", "", "d", "(Landroidx/compose/ui/graphics/drawscope/f;)V"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nLayoutNodeDrawScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LayoutNodeDrawScope.kt\nandroidx/compose/ui/node/LayoutNodeDrawScope$record$1\n+ 2 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n*L\n1#1,153:1\n305#2,26:154\n*S KotlinDebug\n*F\n+ 1 LayoutNodeDrawScope.kt\nandroidx/compose/ui/node/LayoutNodeDrawScope$record$1\n*L\n88#1:154,26\n*E\n"})
    static final class a extends Lambda implements Function1<androidx.compose.ui.graphics.drawscope.f, Unit> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ t f34735c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function1<androidx.compose.ui.graphics.drawscope.f, Unit> f34736d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(t tVar, Function1<? super androidx.compose.ui.graphics.drawscope.f, Unit> function1) {
            super(1);
            this.f34735c = tVar;
            this.f34736d = function1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v0, types: [androidx.compose.ui.node.t] */
        /* JADX WARN: Type inference failed for: r2v1 */
        /* JADX WARN: Type inference failed for: r2v2, types: [androidx.compose.ui.node.t] */
        /* JADX WARN: Type inference failed for: r2v3 */
        /* JADX WARN: Type inference failed for: r2v4, types: [androidx.compose.ui.graphics.drawscope.d] */
        /* JADX WARN: Type inference failed for: r2v5 */
        public final void d(androidx.compose.ui.graphics.drawscope.f fVar) throws Throwable {
            n0 n0Var;
            androidx.compose.ui.unit.e eVarA;
            androidx.compose.ui.unit.x layoutDirection;
            androidx.compose.ui.graphics.z1 z1VarG;
            long jE;
            androidx.compose.ui.graphics.layer.c cVarI;
            Function1<androidx.compose.ui.graphics.drawscope.f, Unit> function1;
            androidx.compose.ui.unit.e eVarA2;
            androidx.compose.ui.unit.x layoutDirection2;
            androidx.compose.ui.graphics.z1 z1VarG2;
            long jE2;
            androidx.compose.ui.graphics.layer.c cVarI2;
            ?? J5 = n0.this.f34733b;
            n0.this.f34733b = this.f34735c;
            try {
                n0Var = n0.this;
                eVarA = fVar.j5().a();
                layoutDirection = fVar.j5().getLayoutDirection();
                z1VarG = fVar.j5().g();
                jE = fVar.j5().e();
                cVarI = fVar.j5().i();
                function1 = this.f34736d;
                eVarA2 = n0Var.j5().a();
                layoutDirection2 = n0Var.j5().getLayoutDirection();
                z1VarG2 = n0Var.j5().g();
                jE2 = n0Var.j5().e();
                cVarI2 = n0Var.j5().i();
            } catch (Throwable th) {
                th = th;
                n0.this.f34733b = J5;
                throw th;
            }
            try {
                J5 = n0Var.j5();
                J5.f(eVarA);
                J5.d(layoutDirection);
                J5.l(z1VarG);
                J5.h(jE);
                J5.k(cVarI);
                z1VarG.I();
                try {
                    function1.invoke(n0Var);
                    z1VarG.x();
                    androidx.compose.ui.graphics.drawscope.d dVarJ5 = n0Var.j5();
                    dVarJ5.f(eVarA2);
                    dVarJ5.d(layoutDirection2);
                    dVarJ5.l(z1VarG2);
                    dVarJ5.h(jE2);
                    dVarJ5.k(cVarI2);
                    n0.this.f34733b = J5;
                } finally {
                }
            } catch (Throwable th2) {
                th = th2;
                J5 = J5;
                n0.this.f34733b = J5;
                throw th;
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.graphics.drawscope.f fVar) throws Throwable {
            d(fVar);
            return Unit.f107790a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public n0() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // androidx.compose.ui.unit.e
    @a9
    public long E5(long j10) {
        return this.f34732a.E5(j10);
    }

    @Override // androidx.compose.ui.unit.e
    @a9
    public long F1(int i10) {
        return this.f34732a.F1(i10);
    }

    @Override // androidx.compose.ui.graphics.drawscope.f
    public void Fa(@qd.l androidx.compose.ui.graphics.x1 x1Var, long j10, long j11, float f10, int i10, @qd.m e4 e4Var, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f11, @qd.m androidx.compose.ui.graphics.i2 i2Var, int i11) {
        this.f34732a.Fa(x1Var, j10, j11, f10, i10, e4Var, f11, i2Var, i11);
    }

    @qd.l
    public final androidx.compose.ui.graphics.drawscope.a G() {
        return this.f34732a;
    }

    @Override // androidx.compose.ui.unit.o
    @a9
    public float H(long j10) {
        return this.f34732a.H(j10);
    }

    @Override // androidx.compose.ui.unit.e
    @a9
    public int Ha(long j10) {
        return this.f34732a.Ha(j10);
    }

    @Override // androidx.compose.ui.unit.e
    @a9
    public long I1(float f10) {
        return this.f34732a.I1(f10);
    }

    @Override // androidx.compose.ui.unit.e
    @a9
    public float I4(int i10) {
        return this.f34732a.I4(i10);
    }

    @Override // androidx.compose.ui.graphics.drawscope.f
    public void J3(@qd.l androidx.compose.ui.graphics.x1 x1Var, long j10, long j11, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f10, @qd.l androidx.compose.ui.graphics.drawscope.i iVar, @qd.m androidx.compose.ui.graphics.i2 i2Var, int i10) {
        this.f34732a.J3(x1Var, j10, j11, f10, iVar, i2Var, i10);
    }

    @Override // androidx.compose.ui.graphics.drawscope.f
    public void K1(@qd.l List<o0.g> list, int i10, @qd.l androidx.compose.ui.graphics.x1 x1Var, float f10, int i11, @qd.m e4 e4Var, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f11, @qd.m androidx.compose.ui.graphics.i2 i2Var, int i12) {
        this.f34732a.K1(list, i10, x1Var, f10, i11, e4Var, f11, i2Var, i12);
    }

    @Override // androidx.compose.ui.unit.e
    @a9
    public float K4(float f10) {
        return f10 / this.f34732a.a();
    }

    public final void L(@qd.l t tVar, @qd.l androidx.compose.ui.graphics.z1 z1Var, @qd.m androidx.compose.ui.graphics.layer.c cVar) {
        m1 m1VarU = k.u(tVar, 4);
        m1VarU.C5().u0().z(z1Var, androidx.compose.ui.unit.w.h(m1VarU.b()), m1VarU, tVar, cVar);
    }

    @Override // androidx.compose.ui.graphics.drawscope.f
    public void M4(@qd.l androidx.compose.ui.graphics.layer.c cVar, long j10, @qd.l Function1<? super androidx.compose.ui.graphics.drawscope.f, Unit> function1) {
        cVar.P(this, this.f34732a.getLayoutDirection(), j10, new a(this.f34733b, function1));
    }

    @Override // androidx.compose.ui.unit.e
    @a9
    public long O0(long j10) {
        return this.f34732a.O0(j10);
    }

    @Override // androidx.compose.ui.graphics.drawscope.f
    public void P3(long j10, long j11, long j12, float f10, int i10, @qd.m e4 e4Var, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f11, @qd.m androidx.compose.ui.graphics.i2 i2Var, int i11) {
        this.f34732a.P3(j10, j11, j12, f10, i10, e4Var, f11, i2Var, i11);
    }

    @Override // androidx.compose.ui.graphics.drawscope.f
    public void Q3(@qd.l androidx.compose.ui.graphics.x1 x1Var, float f10, float f11, boolean z10, long j10, long j11, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f12, @qd.l androidx.compose.ui.graphics.drawscope.i iVar, @qd.m androidx.compose.ui.graphics.i2 i2Var, int i10) {
        this.f34732a.Q3(x1Var, f10, f11, z10, j10, j11, f12, iVar, i2Var, i10);
    }

    @Override // androidx.compose.ui.graphics.drawscope.f
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Prefer usage of drawImage that consumes an optional FilterQuality parameter", replaceWith = @ReplaceWith(expression = "drawImage(image, srcOffset, srcSize, dstOffset, dstSize, alpha, style, colorFilter, blendMode, FilterQuality.Low)", imports = {"androidx.compose.ui.graphics.drawscope", "androidx.compose.ui.graphics.FilterQuality"}))
    public /* synthetic */ void R8(l3 l3Var, long j10, long j11, long j12, long j13, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f10, androidx.compose.ui.graphics.drawscope.i iVar, androidx.compose.ui.graphics.i2 i2Var, int i10) {
        this.f34732a.R8(l3Var, j10, j11, j12, j13, f10, iVar, i2Var, i10);
    }

    @Override // androidx.compose.ui.graphics.drawscope.f
    public void T3(@qd.l d4 d4Var, long j10, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f10, @qd.l androidx.compose.ui.graphics.drawscope.i iVar, @qd.m androidx.compose.ui.graphics.i2 i2Var, int i10) {
        this.f34732a.T3(d4Var, j10, f10, iVar, i2Var, i10);
    }

    @Override // androidx.compose.ui.graphics.drawscope.f
    public void Ta(@qd.l androidx.compose.ui.graphics.x1 x1Var, float f10, long j10, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f11, @qd.l androidx.compose.ui.graphics.drawscope.i iVar, @qd.m androidx.compose.ui.graphics.i2 i2Var, int i10) {
        this.f34732a.Ta(x1Var, f10, j10, f11, iVar, i2Var, i10);
    }

    @Override // androidx.compose.ui.unit.e
    @a9
    @qd.l
    public o0.j U4(@qd.l androidx.compose.ui.unit.l lVar) {
        return this.f34732a.U4(lVar);
    }

    @Override // androidx.compose.ui.graphics.drawscope.f
    public void Ua(@qd.l l3 l3Var, long j10, long j11, long j12, long j13, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f10, @qd.l androidx.compose.ui.graphics.drawscope.i iVar, @qd.m androidx.compose.ui.graphics.i2 i2Var, int i10, int i11) {
        this.f34732a.Ua(l3Var, j10, j11, j12, j13, f10, iVar, i2Var, i10, i11);
    }

    @Override // androidx.compose.ui.unit.e
    public float a() {
        return this.f34732a.a();
    }

    @Override // androidx.compose.ui.graphics.drawscope.f
    public long d0() {
        return this.f34732a.d0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [androidx.compose.ui.g0$d] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v4, types: [androidx.compose.ui.g0$d] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [androidx.compose.ui.g0$d] */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [androidx.compose.runtime.collection.d] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [androidx.compose.runtime.collection.d] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v7 */
    @Override // androidx.compose.ui.graphics.drawscope.c
    public void d6() {
        androidx.compose.ui.graphics.z1 z1VarG = this.f34732a.j5().g();
        t tVar = this.f34733b;
        if (tVar == null) {
            throw androidx.compose.ui.autofill.a.a("Attempting to drawContent for a `null` node. This usually means that a call to ContentDrawScope#drawContent() has been captured inside a lambda, and is being invoked outside of the draw pass. Capturing the scope this way is unsupported - if you are trying to record drawContent with graphicsLayer.record(), make sure you are using the GraphicsLayer#record function within DrawScope, instead of the member function on GraphicsLayer.");
        }
        ?? B = o0.b(tVar);
        if (B == 0) {
            m1 m1VarU = k.u(tVar, 4);
            if (m1VarU.q6() == tVar.z()) {
                m1VarU = m1VarU.v6();
                Intrinsics.m(m1VarU);
            }
            m1VarU.j8(z1VarG, this.f34732a.j5().i());
            return;
        }
        ?? dVar = 0;
        while (B != 0) {
            if (B instanceof t) {
                L((t) B, z1VarG, this.f34732a.j5().i());
            } else if ((B.Eb() & 4) != 0 && (B instanceof m)) {
                g0.d dVarJc = ((m) B).jc();
                int i10 = 0;
                B = B;
                dVar = dVar;
                while (dVarJc != null) {
                    if ((dVarJc.Eb() & 4) != 0) {
                        i10++;
                        dVar = dVar;
                        if (i10 == 1) {
                            B = dVarJc;
                        } else {
                            if (dVar == 0) {
                                dVar = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
                            }
                            if (B != 0) {
                                dVar.add(B);
                                B = 0;
                            }
                            dVar.add(dVarJc);
                        }
                    }
                    dVarJc = dVarJc.zb();
                    B = B;
                    dVar = dVar;
                }
                if (i10 == 1) {
                }
            }
            B = k.b(dVar);
        }
    }

    @Override // androidx.compose.ui.graphics.drawscope.f
    public long e() {
        return this.f34732a.e();
    }

    @Override // androidx.compose.ui.unit.e
    @a9
    public int f8(float f10) {
        return this.f34732a.f8(f10);
    }

    @Override // androidx.compose.ui.graphics.drawscope.f
    public void fa(@qd.l androidx.compose.ui.graphics.x1 x1Var, long j10, long j11, long j12, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f10, @qd.l androidx.compose.ui.graphics.drawscope.i iVar, @qd.m androidx.compose.ui.graphics.i2 i2Var, int i10) {
        this.f34732a.fa(x1Var, j10, j11, j12, f10, iVar, i2Var, i10);
    }

    @Override // androidx.compose.ui.graphics.drawscope.f
    @qd.l
    public androidx.compose.ui.unit.x getLayoutDirection() {
        return this.f34732a.getLayoutDirection();
    }

    @Override // androidx.compose.ui.graphics.drawscope.f
    public void h2(@qd.l d4 d4Var, @qd.l androidx.compose.ui.graphics.x1 x1Var, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f10, @qd.l androidx.compose.ui.graphics.drawscope.i iVar, @qd.m androidx.compose.ui.graphics.i2 i2Var, int i10) {
        this.f34732a.h2(d4Var, x1Var, f10, iVar, i2Var, i10);
    }

    @Override // androidx.compose.ui.graphics.drawscope.f
    public void h4(long j10, float f10, long j11, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f11, @qd.l androidx.compose.ui.graphics.drawscope.i iVar, @qd.m androidx.compose.ui.graphics.i2 i2Var, int i10) {
        this.f34732a.h4(j10, f10, j11, f11, iVar, i2Var, i10);
    }

    @Override // androidx.compose.ui.unit.o
    @a9
    public long i0(float f10) {
        return this.f34732a.i0(f10);
    }

    @Override // androidx.compose.ui.graphics.drawscope.f
    @qd.l
    public androidx.compose.ui.graphics.drawscope.d j5() {
        return this.f34732a.j5();
    }

    @Override // androidx.compose.ui.graphics.drawscope.f
    public void k4(long j10, long j11, long j12, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f10, @qd.l androidx.compose.ui.graphics.drawscope.i iVar, @qd.m androidx.compose.ui.graphics.i2 i2Var, int i10) {
        this.f34732a.k4(j10, j11, j12, f10, iVar, i2Var, i10);
    }

    @Override // androidx.compose.ui.graphics.drawscope.f
    public void p8(long j10, long j11, long j12, long j13, @qd.l androidx.compose.ui.graphics.drawscope.i iVar, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f10, @qd.m androidx.compose.ui.graphics.i2 i2Var, int i10) {
        this.f34732a.p8(j10, j11, j12, j13, iVar, f10, i2Var, i10);
    }

    @Override // androidx.compose.ui.graphics.drawscope.f
    public void r9(long j10, long j11, long j12, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f10, @qd.l androidx.compose.ui.graphics.drawscope.i iVar, @qd.m androidx.compose.ui.graphics.i2 i2Var, int i10) {
        this.f34732a.r9(j10, j11, j12, f10, iVar, i2Var, i10);
    }

    @Override // androidx.compose.ui.graphics.drawscope.f
    public void ra(@qd.l androidx.compose.ui.graphics.x1 x1Var, long j10, long j11, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f10, @qd.l androidx.compose.ui.graphics.drawscope.i iVar, @qd.m androidx.compose.ui.graphics.i2 i2Var, int i10) {
        this.f34732a.ra(x1Var, j10, j11, f10, iVar, i2Var, i10);
    }

    @Override // androidx.compose.ui.unit.o
    public float s0() {
        return this.f34732a.s0();
    }

    @Override // androidx.compose.ui.unit.e
    @a9
    public float s8(long j10) {
        return this.f34732a.s8(j10);
    }

    @Override // androidx.compose.ui.graphics.drawscope.f
    public void u4(long j10, float f10, float f11, boolean z10, long j11, long j12, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f12, @qd.l androidx.compose.ui.graphics.drawscope.i iVar, @qd.m androidx.compose.ui.graphics.i2 i2Var, int i10) {
        this.f34732a.u4(j10, f10, f11, z10, j11, j12, f12, iVar, i2Var, i10);
    }

    @Override // androidx.compose.ui.unit.e
    @a9
    public float va(float f10) {
        return this.f34732a.a() * f10;
    }

    public final void w(@qd.l androidx.compose.ui.graphics.z1 z1Var, long j10, @qd.l m1 m1Var, @qd.l g0.d dVar, @qd.m androidx.compose.ui.graphics.layer.c cVar) {
        g0.d dVarB = dVar;
        androidx.compose.runtime.collection.d dVar2 = null;
        while (dVarB != null) {
            if (dVarB instanceof t) {
                z(z1Var, j10, m1Var, (t) dVarB, cVar);
            } else if ((dVarB.Eb() & 4) != 0 && (dVarB instanceof m)) {
                int i10 = 0;
                for (g0.d dVarJc = ((m) dVarB).jc(); dVarJc != null; dVarJc = dVarJc.zb()) {
                    if ((dVarJc.Eb() & 4) != 0) {
                        i10++;
                        if (i10 == 1) {
                            dVarB = dVarJc;
                        } else {
                            if (dVar2 == null) {
                                dVar2 = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
                            }
                            if (dVarB != null) {
                                dVar2.add(dVarB);
                                dVarB = null;
                            }
                            dVar2.add(dVarJc);
                        }
                    }
                }
                if (i10 == 1) {
                }
            }
            dVarB = k.b(dVar2);
        }
    }

    @Override // androidx.compose.ui.graphics.drawscope.f
    public void x3(@qd.l l3 l3Var, long j10, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f10, @qd.l androidx.compose.ui.graphics.drawscope.i iVar, @qd.m androidx.compose.ui.graphics.i2 i2Var, int i10) {
        this.f34732a.x3(l3Var, j10, f10, iVar, i2Var, i10);
    }

    @Override // androidx.compose.ui.graphics.drawscope.f
    public void ya(@qd.l List<o0.g> list, int i10, long j10, float f10, int i11, @qd.m e4 e4Var, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f11, @qd.m androidx.compose.ui.graphics.i2 i2Var, int i12) {
        this.f34732a.ya(list, i10, j10, f10, i11, e4Var, f11, i2Var, i12);
    }

    public final void z(@qd.l androidx.compose.ui.graphics.z1 z1Var, long j10, @qd.l m1 m1Var, @qd.l t tVar, @qd.m androidx.compose.ui.graphics.layer.c cVar) {
        t tVar2 = this.f34733b;
        this.f34733b = tVar;
        androidx.compose.ui.graphics.drawscope.a aVar = this.f34732a;
        androidx.compose.ui.unit.x layoutDirection = m1Var.getLayoutDirection();
        androidx.compose.ui.unit.e eVarA = aVar.j5().a();
        androidx.compose.ui.unit.x layoutDirection2 = aVar.j5().getLayoutDirection();
        androidx.compose.ui.graphics.z1 z1VarG = aVar.j5().g();
        long jE = aVar.j5().e();
        androidx.compose.ui.graphics.layer.c cVarI = aVar.j5().i();
        androidx.compose.ui.graphics.drawscope.d dVarJ5 = aVar.j5();
        dVarJ5.f(m1Var);
        dVarJ5.d(layoutDirection);
        dVarJ5.l(z1Var);
        dVarJ5.h(j10);
        dVarJ5.k(cVar);
        z1Var.I();
        try {
            tVar.S(this);
            z1Var.x();
            androidx.compose.ui.graphics.drawscope.d dVarJ52 = aVar.j5();
            dVarJ52.f(eVarA);
            dVarJ52.d(layoutDirection2);
            dVarJ52.l(z1VarG);
            dVarJ52.h(jE);
            dVarJ52.k(cVarI);
            this.f34733b = tVar2;
        } catch (Throwable th) {
            z1Var.x();
            androidx.compose.ui.graphics.drawscope.d dVarJ53 = aVar.j5();
            dVarJ53.f(eVarA);
            dVarJ53.d(layoutDirection2);
            dVarJ53.l(z1VarG);
            dVarJ53.h(jE);
            dVarJ53.k(cVarI);
            throw th;
        }
    }

    public n0(@qd.l androidx.compose.ui.graphics.drawscope.a aVar) {
        this.f34732a = aVar;
    }

    public /* synthetic */ n0(androidx.compose.ui.graphics.drawscope.a aVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? new androidx.compose.ui.graphics.drawscope.a() : aVar);
    }
}