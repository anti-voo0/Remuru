package androidx.compose.foundation.style;

import androidx.collection.n2;
import androidx.compose.runtime.internal.y0;
import androidx.compose.runtime.s0;
import androidx.compose.ui.graphics.j3;
import androidx.compose.ui.graphics.j5;
import androidx.compose.ui.graphics.l5;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.graphics.y3;
import androidx.compose.ui.graphics.z3;
import androidx.compose.ui.layout.e1;
import androidx.compose.ui.layout.g1;
import androidx.compose.ui.layout.h1;
import androidx.compose.ui.layout.t2;
import androidx.compose.ui.node.r2;
import androidx.compose.ui.node.s1;
import androidx.compose.ui.node.s2;
import androidx.compose.ui.node.t1;
import androidx.compose.ui.text.v4;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.m2;
import kotlinx.coroutines.r0;

/* JADX INFO: compiled from: StyleModifier.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000¬\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\bB\u0019\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0011J\u0013\u0010\u0014\u001a\u00020\u0013*\u00020\u000fH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u0013*\u00020\u000fH\u0002¢\u0006\u0004\b\u0016\u0010\u0015J\u0013\u0010\u0019\u001a\u00020\u0018*\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ#\u0010!\u001a\u00020 *\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b!\u0010\"J+\u0010'\u001a\u00020\u0018*\u00020\u001b2\u0006\u0010$\u001a\u00020#2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b'\u0010(J+\u0010)\u001a\u00020\u0018*\u00020\u001b2\u0006\u0010$\u001a\u00020#2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b)\u0010(J\u000f\u0010*\u001a\u00020\u0018H\u0002¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u0018H\u0002¢\u0006\u0004\b,\u0010+J!\u0010/\u001a\u00020\u000f2\u0006\u0010-\u001a\u00020#2\b\b\u0002\u0010.\u001a\u00020\u000fH\u0000¢\u0006\u0004\b/\u00100J#\u00107\u001a\u000206*\u0002012\u0006\u00103\u001a\u0002022\u0006\u00105\u001a\u000204H\u0016¢\u0006\u0004\b7\u00108J\u0013\u00109\u001a\u00020\u0018*\u00020\u001bH\u0016¢\u0006\u0004\b9\u0010:J\u001d\u0010=\u001a\u00020\u00182\u0006\u0010<\u001a\u00020;2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b=\u0010>J\u0019\u0010@\u001a\u00020\u0018*\u00020\u001b2\u0006\u0010?\u001a\u00020\u000f¢\u0006\u0004\b@\u0010AJ\u001d\u0010B\u001a\u00020\u00182\u0006\u0010<\u001a\u00020;2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\bB\u0010>J\u0019\u0010C\u001a\u00020\u0018*\u00020\u001b2\u0006\u0010?\u001a\u00020\u000f¢\u0006\u0004\bC\u0010AJo\u0010Q\u001a\u00020\u0018*\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010D\u001a\u00020\u00132\u0006\u0010E\u001a\u00020\u00132\u0006\u0010F\u001a\u00020\u00132\u0006\u0010H\u001a\u00020G2\b\u0010J\u001a\u0004\u0018\u00010I2\u0006\u0010K\u001a\u00020G2\b\u0010L\u001a\u0004\u0018\u00010I2\u0006\u0010M\u001a\u00020G2\b\u0010N\u001a\u0004\u0018\u00010I2\u0006\u0010P\u001a\u00020O¢\u0006\u0004\bQ\u0010RJ\u0017\u0010T\u001a\u00020\u00182\b\b\u0002\u0010S\u001a\u00020\u0013¢\u0006\u0004\bT\u0010UJ\u000f\u0010V\u001a\u00020\u0018H\u0016¢\u0006\u0004\bV\u0010+J\r\u0010W\u001a\u00020\u0018¢\u0006\u0004\bW\u0010+J\u001f\u0010\\\u001a\u00020Z2\u0006\u0010Y\u001a\u00020X2\u0006\u0010[\u001a\u00020ZH\u0016¢\u0006\u0004\b\\\u0010]J\u0019\u0010^\u001a\u0004\u0018\u00010\u000f2\u0006\u0010-\u001a\u00020#H\u0000¢\u0006\u0004\b^\u0010_J\u0011\u0010`\u001a\u0004\u0018\u00010\u000fH\u0000¢\u0006\u0004\b`\u0010\u0011J\u0017\u0010a\u001a\u00020\u00182\u0006\u0010\f\u001a\u00020\u000fH\u0000¢\u0006\u0004\ba\u0010bJ\u000f\u0010c\u001a\u00020\u0018H\u0016¢\u0006\u0004\bc\u0010+R$\u0010k\u001a\u0004\u0018\u00010d8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\be\u0010f\u001a\u0004\bg\u0010h\"\u0004\bi\u0010jR*\u0010\f\u001a\u00020\u000b2\u0006\u0010l\u001a\u00020\u000b8\u0000@@X\u0080\u000e¢\u0006\u0012\n\u0004\bm\u0010n\u001a\u0004\bo\u0010p\"\u0004\bq\u0010rR\u0016\u0010u\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010tR\u0018\u0010w\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010tR$\u0010\u007f\u001a\u0004\u0018\u00010x8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\by\u0010z\u001a\u0004\b{\u0010|\"\u0004\b}\u0010~R\u001c\u0010\u0083\u0001\u001a\u0005\u0018\u00010\u0080\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R#\u0010\u0087\u0001\u001a\f\u0012\u0005\u0012\u00030\u0080\u0001\u0018\u00010\u0084\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001R\u0018\u0010\u008b\u0001\u001a\u00030\u0088\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001R\u0019\u0010\u008e\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u008d\u0001R\u001c\u0010\u0092\u0001\u001a\u0005\u0018\u00010\u008f\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u0091\u0001R>\u0010\u009b\u0001\u001a\u0017\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0093\u0001¢\u0006\u0003\b\u0094\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u0095\u0001\u0010\u0096\u0001\u001a\u0006\b\u0097\u0001\u0010\u0098\u0001\"\u0006\b\u0099\u0001\u0010\u009a\u0001R\u0019\u0010\u009e\u0001\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009c\u0001\u0010\u009d\u0001R\u001c\u0010¢\u0001\u001a\u0005\u0018\u00010\u009f\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b \u0001\u0010¡\u0001R\u001b\u0010¥\u0001\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b£\u0001\u0010¤\u0001R\u001b\u0010¨\u0001\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¦\u0001\u0010§\u0001R$\u0010¬\u0001\u001a\r\u0012\u0006\u0012\u0004\u0018\u00010%\u0018\u00010©\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bª\u0001\u0010«\u0001R%\u0010°\u0001\u001a\u000e\u0012\u0007\u0012\u0005\u0018\u00010\u00ad\u0001\u0018\u00010©\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b®\u0001\u0010¯\u0001R$\u0010²\u0001\u001a\r\u0012\u0006\u0012\u0004\u0018\u00010%\u0018\u00010©\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b±\u0001\u0010«\u0001R%\u0010¶\u0001\u001a\u000e\u0012\u0007\u0012\u0005\u0018\u00010³\u0001\u0018\u00010©\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b´\u0001\u0010µ\u0001R,\u0010¾\u0001\u001a\u0005\u0018\u00010·\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¸\u0001\u0010¹\u0001\u001a\u0006\bº\u0001\u0010»\u0001\"\u0006\b¼\u0001\u0010½\u0001R2\u0010Æ\u0001\u001a\u000b\u0012\u0004\u0012\u00020\u0000\u0018\u00010¿\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\bÀ\u0001\u0010Á\u0001\u001a\u0006\bÂ\u0001\u0010Ã\u0001\"\u0006\bÄ\u0001\u0010Å\u0001R\u001a\u0010È\u0001\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bÇ\u0001\u0010tR\u0019\u0010Ê\u0001\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÉ\u0001\u0010É\u0001R\u0016\u0010Ì\u0001\u001a\u00020\u000f8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bË\u0001\u0010\u0011R\u0017\u0010Ï\u0001\u001a\u00020\u00138VX\u0096\u0004¢\u0006\b\u001a\u0006\bÍ\u0001\u0010Î\u0001R'\u0010Ò\u0001\u001a\u00020d2\u0006\u0010l\u001a\u00020d8@@@X\u0080\u000e¢\u0006\u000e\u001a\u0005\bÐ\u0001\u0010h\"\u0005\bÑ\u0001\u0010jR)\u0010×\u0001\u001a\u00020\t2\u0006\u0010l\u001a\u00020\t8@@@X\u0080\u000e¢\u0006\u0010\u001a\u0006\bÓ\u0001\u0010Ô\u0001\"\u0006\bÕ\u0001\u0010Ö\u0001R*\u0010Ù\u0001\u001a\u0015\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00180\u0093\u0001¢\u0006\u0003\b\u0094\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\bØ\u0001\u0010\u0098\u0001R\u0017\u0010Ü\u0001\u001a\u00020;8VX\u0096\u0004¢\u0006\b\u001a\u0006\bÚ\u0001\u0010Û\u0001R)\u0010à\u0001\u001a\u00028\u0000\"\u0005\b\u0000\u0010Ý\u0001*\t\u0012\u0004\u0012\u00028\u00000Þ\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\bÝ\u0001\u0010ß\u0001¨\u0006á\u0001"}, d2 = {"Landroidx/compose/foundation/style/z;", "Landroidx/compose/ui/node/m;", "Landroidx/compose/ui/node/g0;", "Landroidx/compose/ui/node/t;", "Landroidx/compose/ui/node/r2;", "Landroidx/compose/ui/node/h;", "Landroidx/compose/ui/node/s1;", "Landroidx/compose/runtime/s0;", "Landroidx/compose/foundation/text/modifiers/m0;", "Landroidx/compose/foundation/style/c0;", "styleState", "Landroidx/compose/foundation/style/k;", "style", "<init>", "(Landroidx/compose/foundation/style/c0;Landroidx/compose/foundation/style/k;)V", "Landroidx/compose/foundation/style/h;", "zc", "()Landroidx/compose/foundation/style/h;", "Ac", "", "qd", "(Landroidx/compose/foundation/style/h;)Z", "pd", "Landroidx/compose/ui/graphics/j3;", "", "sd", "(Landroidx/compose/ui/graphics/j3;)V", "Landroidx/compose/ui/graphics/drawscope/c;", "Lo0/n;", "size", "Landroidx/compose/ui/graphics/j5;", "shape", "Landroidx/compose/ui/graphics/y3;", "Qc", "(Landroidx/compose/ui/graphics/drawscope/c;JLandroidx/compose/ui/graphics/j5;)Landroidx/compose/ui/graphics/y3;", "", "index", "Landroidx/compose/ui/graphics/shadow/l;", "shadow", "Gc", "(Landroidx/compose/ui/graphics/drawscope/c;ILandroidx/compose/ui/graphics/j5;Landroidx/compose/ui/graphics/shadow/l;)V", "Bc", "Vc", "()V", "Uc", "flags", "base", "Zc", "(ILandroidx/compose/foundation/style/h;)Landroidx/compose/foundation/style/h;", "Landroidx/compose/ui/layout/h1;", "Landroidx/compose/ui/layout/e1;", "measurable", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "i", "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;", "S", "(Landroidx/compose/ui/graphics/drawscope/c;)V", "", "shadowOrArray", "Yc", "(Ljava/lang/Object;Landroidx/compose/ui/graphics/j5;)V", "resolved", "Hc", "(Landroidx/compose/ui/graphics/drawscope/c;Landroidx/compose/foundation/style/h;)V", "Xc", "Cc", "hasBackground", "hasBorder", "hasForeground", "Landroidx/compose/ui/graphics/h2;", "bgColor", "Landroidx/compose/ui/graphics/x1;", "bgBrush", "borderColor", "borderBrush", "foregroundColor", "foregroundBrush", "", "borderWidth", "Dc", "(Landroidx/compose/ui/graphics/drawscope/c;Landroidx/compose/ui/graphics/j5;ZZZJLandroidx/compose/ui/graphics/x1;JLandroidx/compose/ui/graphics/x1;JLandroidx/compose/ui/graphics/x1;F)V", "initial", "dd", "(Z)V", "X7", "rd", "Landroidx/compose/foundation/text/modifiers/u;", "phase", "Landroidx/compose/ui/text/v4;", "fallback", "j6", "(ILandroidx/compose/ui/text/v4;)Landroidx/compose/ui/text/v4;", "bd", "(I)Landroidx/compose/foundation/style/h;", "Lc", "gd", "(Landroidx/compose/foundation/style/h;)V", "Qb", "Landroidx/compose/foundation/style/q;", "s", "Landroidx/compose/foundation/style/q;", "Nc", "()Landroidx/compose/foundation/style/q;", "kd", "(Landroidx/compose/foundation/style/q;)V", "innerNodeField", "value", "t", "Landroidx/compose/foundation/style/k;", "Tc", "()Landroidx/compose/foundation/style/k;", "od", "(Landroidx/compose/foundation/style/k;)V", "u", "Landroidx/compose/foundation/style/h;", "_resolved", "v", "_bufferOrNull", "Landroidx/compose/foundation/style/l;", "w", "Landroidx/compose/foundation/style/l;", "Jc", "()Landroidx/compose/foundation/style/l;", "id", "(Landroidx/compose/foundation/style/l;)V", "animations", "Landroidx/compose/ui/graphics/layer/c;", "x", "Landroidx/compose/ui/graphics/layer/c;", "borderLayer", "Lkotlin/Function0;", "y", "Lkotlin/jvm/functions/Function0;", "borderLayerProvider", "Lu/f;", "z", "Lu/f;", "borderLogic", "A", "Landroidx/compose/foundation/style/c0;", "_state", "Landroidx/compose/foundation/interaction/h;", "B", "Landroidx/compose/foundation/interaction/h;", "currentInteractionSource", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "C", "Lkotlin/jvm/functions/Function1;", "Oc", "()Lkotlin/jvm/functions/Function1;", "ld", "(Lkotlin/jvm/functions/Function1;)V", "layerBlock", "D", "J", "lastSize", "Landroidx/compose/ui/unit/x;", "E", "Landroidx/compose/ui/unit/x;", "lastLayoutDirection", "F", "Landroidx/compose/ui/graphics/j5;", "lastShape", "G", "Landroidx/compose/ui/graphics/y3;", "lastOutline", "", "H", "[Landroidx/compose/ui/graphics/shadow/l;", "lastInnerShadow", "Landroidx/compose/ui/graphics/shadow/h;", "I", "[Landroidx/compose/ui/graphics/shadow/h;", "cachedInnerShadowPainters", "L", "lastDropShadow", "Landroidx/compose/ui/graphics/shadow/e;", "M", "[Landroidx/compose/ui/graphics/shadow/e;", "cachedDropShadowPainters", "Lkotlinx/coroutines/m2;", "Q", "Lkotlinx/coroutines/m2;", "Rc", "()Lkotlinx/coroutines/m2;", "md", "(Lkotlinx/coroutines/m2;)V", "sourceJob", "Landroidx/collection/n2;", "X", "Landroidx/collection/n2;", "Ic", "()Landroidx/collection/n2;", "hd", "(Landroidx/collection/n2;)V", "ancestorNodes", "Y", "cachedInheritedStyle", "Z", "inheritedStyleDirty", "Kc", "bufferNonNull", "Ib", "()Z", "shouldAutoInvalidate", "Mc", "jd", "innerNode", "Sc", "()Landroidx/compose/foundation/style/c0;", "nd", "(Landroidx/compose/foundation/style/c0;)V", "state", "Pc", "layerBlockNonNull", "v6", "()Ljava/lang/Object;", "traverseKey", "T", "Landroidx/compose/runtime/r0;", "(Landroidx/compose/runtime/r0;)Ljava/lang/Object;", "currentValue", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nStyleModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StyleModifier.kt\nandroidx/compose/foundation/style/StyleOuterNode\n+ 2 StyleModifier.kt\nandroidx/compose/foundation/style/StyleModifierKt\n+ 3 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 4 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 5 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 7 ObjectList.kt\nandroidx/collection/ObjectListKt\n+ 8 ObjectList.kt\nandroidx/collection/ObjectList\n*L\n1#1,994:1\n934#2:995\n934#2:996\n934#2:997\n934#2:998\n940#2,4:1002\n940#2,4:1008\n937#2:1013\n937#2:1015\n937#2:1017\n937#2:1019\n929#2:1021\n929#2:1023\n929#2:1035\n929#2:1036\n929#2:1038\n929#2:1050\n929#2,4:1051\n929#2,4:1055\n27#3:999\n27#3:1000\n27#3:1014\n27#3:1016\n27#3:1018\n27#3:1020\n27#3:1022\n27#3:1024\n27#3:1037\n27#3:1039\n27#3:1069\n27#3:1070\n27#3:1071\n27#3:1072\n105#4:1001\n105#4:1006\n105#4:1007\n105#4:1012\n101#4,10:1025\n101#4,10:1040\n635#5:1059\n635#5:1060\n1#6:1061\n1516#7:1062\n1516#7:1073\n301#8,6:1063\n*S KotlinDebug\n*F\n+ 1 StyleModifier.kt\nandroidx/compose/foundation/style/StyleOuterNode\n*L\n321#1:995\n322#1:996\n323#1:997\n324#1:998\n330#1:1002,4\n332#1:1008,4\n334#1:1013\n335#1:1015\n336#1:1017\n337#1:1019\n339#1:1021\n343#1:1023\n350#1:1035\n354#1:1036\n358#1:1038\n365#1:1050\n394#1:1051,4\n398#1:1055,4\n326#1:999\n327#1:1000\n334#1:1014\n335#1:1016\n336#1:1018\n337#1:1020\n340#1:1022\n346#1:1024\n355#1:1037\n361#1:1039\n374#1:1069\n376#1:1070\n380#1:1071\n382#1:1072\n329#1:1001\n330#1:1006\n331#1:1007\n332#1:1012\n347#1:1025,10\n362#1:1040,10\n458#1:1059\n459#1:1060\n750#1:1062\n766#1:1073\n780#1:1063,6\n*E\n"})
public final class z extends androidx.compose.ui.node.m implements androidx.compose.ui.node.g0, androidx.compose.ui.node.t, r2, androidx.compose.ui.node.h, s1, s0, androidx.compose.foundation.text.modifiers.m0 {

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public static final int f13030p0 = 8;

    @qd.l
    private c0 A;

    @qd.m
    private androidx.compose.foundation.interaction.h B;

    @qd.m
    private Function1<? super j3, Unit> C;
    private long D;

    @qd.m
    private androidx.compose.ui.unit.x E;

    @qd.m
    private j5 F;

    @qd.m
    private y3 G;

    @qd.m
    private androidx.compose.ui.graphics.shadow.l[] H;

    @qd.m
    private androidx.compose.ui.graphics.shadow.h[] I;

    @qd.m
    private androidx.compose.ui.graphics.shadow.l[] L;

    @qd.m
    private androidx.compose.ui.graphics.shadow.e[] M;

    @qd.m
    private m2 Q;

    @qd.m
    private n2<z> X;

    @qd.m
    private h Y;
    private boolean Z;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.m
    private q f13031s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.l
    private k f13032t;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @qd.m
    private h f13034v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @qd.m
    private l f13035w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.graphics.layer.c f13036x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @qd.m
    private Function0<androidx.compose.ui.graphics.layer.c> f13037y;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @qd.l
    private h f13033u = new h();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @qd.l
    private final u.f f13038z = new u.f();

    /* JADX INFO: compiled from: StyleModifier.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.style.StyleOuterNode$updateInteractionSources$1", f = "StyleModifier.kt", i = {}, l = {715}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f13039a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.interaction.h f13041c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(androidx.compose.foundation.interaction.h hVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f13041c = hVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return z.this.new a(this.f13041c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f13039a;
            if (i10 == 0) {
                ResultKt.n(obj);
                c0 c0Var = z.this.A;
                androidx.compose.foundation.interaction.h hVar = this.f13041c;
                this.f13039a = 1;
                if (c0Var.j(hVar, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(r0 r0Var, Continuation<? super Unit> continuation) {
            return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public z(@qd.m c0 c0Var, @qd.l k kVar) {
        this.f13032t = kVar;
        this.A = c0Var == null ? new e(null) : c0Var;
        o0.n.f114514b.getClass();
        this.D = o0.n.f114516d;
    }

    private final h Ac() {
        return ad(this, 8, null, 2, null);
    }

    private final void Bc(androidx.compose.ui.graphics.drawscope.c cVar, int i10, j5 j5Var, androidx.compose.ui.graphics.shadow.l lVar) {
        androidx.compose.ui.graphics.shadow.l[] lVarArr = this.L;
        androidx.compose.ui.graphics.shadow.l lVar2 = lVarArr != null ? (androidx.compose.ui.graphics.shadow.l) ArraysKt.hf(lVarArr, i10) : null;
        androidx.compose.ui.graphics.shadow.e[] eVarArr = this.M;
        androidx.compose.ui.graphics.shadow.e eVarC = eVarArr != null ? (androidx.compose.ui.graphics.shadow.e) ArraysKt.hf(eVarArr, i10) : null;
        if (!Intrinsics.g(lVar2, lVar) || eVarC == null) {
            eVarC = androidx.compose.ui.node.k.A(this).q0().a().c(j5Var, lVar);
        }
        androidx.compose.ui.graphics.shadow.e eVar = eVarC;
        androidx.compose.ui.graphics.shadow.l[] lVarArr2 = this.L;
        if (lVarArr2 != null) {
            lVarArr2[i10] = lVar;
        }
        androidx.compose.ui.graphics.shadow.e[] eVarArr2 = this.M;
        if (eVarArr2 != null) {
            eVarArr2[i10] = eVar;
        }
        androidx.compose.ui.graphics.painter.e.h(eVar, cVar, cVar.e(), 0.0f, null, 6, null);
    }

    private static final float Ec(float f10) {
        return f10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.graphics.layer.c Fc(z zVar) {
        androidx.compose.ui.graphics.layer.c cVar = zVar.f13036x;
        if (cVar != null) {
            return cVar;
        }
        androidx.compose.ui.graphics.layer.c cVarB = androidx.compose.ui.node.k.A(zVar).q0().b();
        zVar.f13036x = cVarB;
        return cVarB;
    }

    private final void Gc(androidx.compose.ui.graphics.drawscope.c cVar, int i10, j5 j5Var, androidx.compose.ui.graphics.shadow.l lVar) {
        androidx.compose.ui.graphics.shadow.l[] lVarArr = this.H;
        androidx.compose.ui.graphics.shadow.l lVar2 = lVarArr != null ? (androidx.compose.ui.graphics.shadow.l) ArraysKt.hf(lVarArr, i10) : null;
        androidx.compose.ui.graphics.shadow.h[] hVarArr = this.I;
        androidx.compose.ui.graphics.shadow.h hVarE = hVarArr != null ? (androidx.compose.ui.graphics.shadow.h) ArraysKt.hf(hVarArr, i10) : null;
        if (!Intrinsics.g(lVar2, lVar) || hVarE == null) {
            hVarE = androidx.compose.ui.node.k.A(this).q0().a().e(j5Var, lVar);
        }
        androidx.compose.ui.graphics.shadow.h hVar = hVarE;
        androidx.compose.ui.graphics.shadow.l[] lVarArr2 = this.H;
        if (lVarArr2 != null) {
            lVarArr2[i10] = lVar;
        }
        androidx.compose.ui.graphics.shadow.h[] hVarArr2 = this.I;
        if (hVarArr2 != null) {
            hVarArr2[i10] = hVar;
        }
        androidx.compose.ui.graphics.painter.e.h(hVar, cVar, cVar.e(), 0.0f, null, 6, null);
    }

    private final h Kc() {
        if (this.f13034v == null) {
            this.f13034v = new h();
        }
        h hVar = this.f13034v;
        Intrinsics.m(hVar);
        return hVar;
    }

    private final y3 Qc(androidx.compose.ui.graphics.drawscope.c cVar, long j10, j5 j5Var) {
        y3 y3VarA;
        if (o0.n.k(this.D, j10) && this.E == cVar.getLayoutDirection() && Intrinsics.g(this.F, j5Var)) {
            y3VarA = this.G;
            Intrinsics.m(y3VarA);
        } else {
            y3VarA = j5Var.a(j10, cVar.getLayoutDirection(), cVar);
        }
        this.G = y3VarA;
        this.D = j10;
        this.E = cVar.getLayoutDirection();
        return y3VarA;
    }

    private final void Uc() {
        this.Z = true;
        androidx.compose.ui.node.k.m(this);
    }

    private final void Vc() {
        this.Z = true;
        androidx.compose.ui.node.k.n(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Wc(z zVar, long j10, t2 t2Var, float f10, float f11, float f12, float f13, t2.a aVar) {
        h hVarAc = zVar.Ac();
        int iP = zVar.qd(hVarAc) ? (androidx.compose.ui.unit.c.p(j10) - t2Var.w1()) - Math.round(f10) : Math.round(f11);
        int iO = zVar.pd(hVarAc) ? (androidx.compose.ui.unit.c.o(j10) - t2Var.t1()) - Math.round(f12) : Math.round(f13);
        if ((hVarAc.f12902d & 4) != 0) {
            t2.a.F0(aVar, t2Var, iP, iO, 0.0f, zVar.Pc(), 4, null);
        } else {
            t2.a.P(aVar, t2Var, iP, iO, 0.0f, 4, null);
        }
        return Unit.f107790a;
    }

    public static /* synthetic */ h ad(z zVar, int i10, h hVar, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            hVar = zVar.f13033u;
        }
        return zVar.Zc(i10, hVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [T, androidx.collection.n2, androidx.collection.n2<androidx.compose.foundation.style.z>] */
    private static final boolean cd(Ref.ObjectRef objectRef, z zVar, r2 r2Var) {
        l lVar;
        if (!(r2Var instanceof z)) {
            return true;
        }
        z zVar2 = (z) r2Var;
        if ((zVar2.f13033u.f12902d & 96) != 0 || ((lVar = zVar2.f13035w) != null && lVar.h())) {
            n2 n2Var = (n2) objectRef.f108336a;
            n2 n2Var2 = n2Var;
            if (n2Var == null) {
                ?? n2Var3 = new n2(0, 1, null);
                objectRef.f108336a = n2Var3;
                zVar.X = n2Var3;
                n2Var2 = n2Var3;
            }
            n2Var2.a0(r2Var);
        }
        return true;
    }

    public static /* synthetic */ void ed(z zVar, boolean z10, int i10, Object obj) throws Throwable {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        zVar.dd(z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit fd(h hVar, z zVar, androidx.compose.ui.unit.e eVar, h hVar2, Ref.IntRef intRef, boolean z10) {
        hVar.C3(zVar.f13032t, zVar, eVar, false);
        zVar.f13033u = hVar;
        zVar.f13034v = hVar2;
        l lVar = zVar.f13035w;
        intRef.f108334a = lVar != null ? lVar.i(zVar, eVar, !z10) : 0;
        return Unit.f107790a;
    }

    private final boolean pd(h hVar) {
        return !Float.isNaN(hVar.w0()) && Float.isNaN(hVar.F2());
    }

    private final boolean qd(h hVar) {
        return !Float.isNaN(hVar.R1()) && Float.isNaN(hVar.A1());
    }

    public static /* synthetic */ boolean rc(Ref.ObjectRef objectRef, z zVar, r2 r2Var) {
        cd(objectRef, zVar, r2Var);
        return true;
    }

    public static Unit sc(z zVar, j3 j3Var) {
        zVar.sd(j3Var);
        return Unit.f107790a;
    }

    private final void sd(j3 j3Var) {
        h hVarZc = zc();
        j3Var.setAlpha(hVarZc.c0());
        j3Var.A(hVarZc.g2());
        j3Var.D(hVarZc.j2());
        j3Var.F(hVarZc.b3());
        j3Var.n(hVarZc.g3());
        j3Var.r(hVarZc.S1());
        j3Var.s(hVarZc.V1());
        j3Var.t(hVarZc.c2());
        j3Var.D2(hVarZc.L2());
        j3Var.Q(hVarZc.y0());
        j3Var.Y4(hVarZc.k2());
    }

    public static float wc(float f10) {
        return f10;
    }

    private static final Unit xc(z zVar, j3 j3Var) {
        zVar.sd(j3Var);
        return Unit.f107790a;
    }

    private final h zc() {
        return ad(this, 4, null, 2, null);
    }

    public final void Cc(@qd.l androidx.compose.ui.graphics.drawscope.c cVar, @qd.l h hVar) {
        Object objP0 = hVar.P0();
        if (objP0 == null) {
            return;
        }
        j5 j5VarK2 = hVar.k2();
        Xc(objP0, j5VarK2);
        if (!(objP0 instanceof Object[])) {
            if (objP0 instanceof androidx.compose.ui.graphics.shadow.l) {
                Bc(cVar, 0, j5VarK2, (androidx.compose.ui.graphics.shadow.l) objP0);
                return;
            }
            return;
        }
        Object[] objArr = (Object[]) objP0;
        int length = objArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            Object obj = objArr[i10];
            if (obj instanceof androidx.compose.ui.graphics.shadow.l) {
                Bc(cVar, i10, j5VarK2, (androidx.compose.ui.graphics.shadow.l) obj);
            }
        }
    }

    public final void Dc(@qd.l androidx.compose.ui.graphics.drawscope.c cVar, @qd.l j5 j5Var, boolean z10, boolean z11, boolean z12, long j10, @qd.m x1 x1Var, long j11, @qd.m x1 x1Var2, long j12, @qd.m x1 x1Var3, final float f10) {
        y3 y3VarQc = Qc(cVar, cVar.e(), j5Var);
        if (z10) {
            if (x1Var != null) {
                z3.d(cVar, y3VarQc, x1Var, 0.0f, null, null, 0, 60, null);
            } else {
                z3.f(cVar, y3VarQc, j10, 0.0f, null, null, 0, 60, null);
            }
        }
        cVar.d6();
        if (z12) {
            if (x1Var3 != null) {
                z3.d(cVar, y3VarQc, x1Var3, 0.0f, null, null, 0, 60, null);
            } else {
                z3.f(cVar, y3VarQc, j12, 0.0f, null, null, 0, 60, null);
            }
        }
        if (z11) {
            x1 l5Var = x1Var2 == null ? new l5(j11, null) : x1Var2;
            u.f fVar = this.f13038z;
            Function0 function0 = new Function0() { // from class: androidx.compose.foundation.style.t
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Float.valueOf(f10);
                }
            };
            Function0<androidx.compose.ui.graphics.layer.c> function02 = this.f13037y;
            if (function02 == null) {
                function02 = new Function0() { // from class: androidx.compose.foundation.style.u
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return z.Fc(this.f13013a);
                    }
                };
                this.f13037y = function02;
                Unit unit = Unit.f107790a;
            }
            u.f.o(fVar, cVar, function0, l5Var, function02, y3VarQc, 0L, 32, null);
        }
    }

    public final void Hc(@qd.l androidx.compose.ui.graphics.drawscope.c cVar, @qd.l h hVar) {
        Object objW1 = hVar.w1();
        if (objW1 == null) {
            return;
        }
        j5 j5VarK2 = hVar.k2();
        Yc(objW1, j5VarK2);
        if (!(objW1 instanceof Object[])) {
            if (objW1 instanceof androidx.compose.ui.graphics.shadow.l) {
                Gc(cVar, 0, j5VarK2, (androidx.compose.ui.graphics.shadow.l) objW1);
                return;
            }
            return;
        }
        Object[] objArr = (Object[]) objW1;
        int length = objArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            Object obj = objArr[i10];
            if (obj instanceof androidx.compose.ui.graphics.shadow.l) {
                Gc(cVar, i10, j5VarK2, (androidx.compose.ui.graphics.shadow.l) obj);
            }
        }
    }

    @Override // androidx.compose.ui.g0.d
    public boolean Ib() {
        return false;
    }

    @qd.m
    public final n2<z> Ic() {
        return this.X;
    }

    @qd.m
    public final l Jc() {
        return this.f13035w;
    }

    @qd.m
    public final h Lc() {
        if (this.Z) {
            return null;
        }
        return this.Y;
    }

    @qd.l
    public final q Mc() {
        q qVar = this.f13031s;
        if (qVar != null) {
            return qVar;
        }
        throw new IllegalStateException("StyleOuterNode with no corresponding StyleInnerNode");
    }

    @qd.m
    public final q Nc() {
        return this.f13031s;
    }

    @qd.m
    public final Function1<j3, Unit> Oc() {
        return this.C;
    }

    @qd.l
    public final Function1<j3, Unit> Pc() {
        Function1 function1 = this.C;
        if (function1 != null) {
            return function1;
        }
        Function1<j3, Unit> function12 = new Function1() { // from class: androidx.compose.foundation.style.x
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return z.sc(this.f13027a, (j3) obj);
            }
        };
        this.C = function12;
        return function12;
    }

    @Override // androidx.compose.ui.g0.d
    public void Qb() {
        androidx.compose.ui.graphics.layer.c cVar = this.f13036x;
        if (cVar != null) {
            androidx.compose.ui.node.k.A(this).q0().c(cVar);
            this.f13036x = null;
        }
        this.f13037y = null;
    }

    @qd.m
    public final m2 Rc() {
        return this.Q;
    }

    @Override // androidx.compose.ui.node.t
    public void S(@qd.l androidx.compose.ui.graphics.drawscope.c cVar) {
        j5 j5Var;
        boolean z10;
        j5 j5Var2;
        boolean z11;
        h hVarAd = ad(this, 2, null, 2, null);
        long jH0 = hVarAd.h0();
        x1 x1VarE0 = hVarAd.e0();
        long jQ1 = hVarAd.q1();
        x1 x1VarP1 = hVarAd.p1();
        long jR0 = hVarAd.r0();
        x1 x1VarQ0 = hVarAd.q0();
        float fT0 = hVarAd.t0();
        float f10 = fT0 / 2.0f;
        j5 j5VarK2 = hVarAd.k2();
        if (f10 > 0.0f) {
            j5Var = j5VarK2;
            z10 = true;
        } else {
            j5Var = j5VarK2;
            z10 = false;
        }
        if (jH0 == 16 && x1VarE0 == null) {
            j5Var2 = j5Var;
            z11 = false;
        } else {
            j5Var2 = j5Var;
            z11 = true;
        }
        boolean z12 = (jQ1 == 16 && x1VarP1 == null) ? false : true;
        Cc(cVar, hVarAd);
        j5 j5Var3 = j5Var2;
        Dc(cVar, j5Var3, z11, z10, z12, jH0, x1VarE0, jR0, x1VarQ0, jQ1, x1VarP1, fT0);
        Hc(cVar, hVarAd);
        this.F = j5Var3;
    }

    @qd.l
    public final c0 Sc() {
        return this.A;
    }

    @Override // androidx.compose.runtime.s0
    public <T> T T(@qd.l androidx.compose.runtime.r0<T> r0Var) {
        return (T) androidx.compose.ui.node.i.a(this, r0Var);
    }

    @qd.l
    public final k Tc() {
        return this.f13032t;
    }

    @Override // androidx.compose.ui.node.s1
    public void X7() throws Throwable {
        ed(this, false, 1, null);
    }

    public final void Xc(@qd.l Object obj, @qd.l j5 j5Var) {
        androidx.compose.ui.graphics.shadow.e[] eVarArr;
        androidx.compose.ui.graphics.shadow.l[] lVarArr = this.L;
        androidx.compose.ui.graphics.shadow.e[] eVarArr2 = this.M;
        int length = obj instanceof Object[] ? ((Object[]) obj).length : 1;
        int i10 = 0;
        if (lVarArr == null || !Intrinsics.g(this.F, j5Var)) {
            androidx.compose.ui.graphics.shadow.l[] lVarArr2 = new androidx.compose.ui.graphics.shadow.l[length];
            for (int i11 = 0; i11 < length; i11++) {
                lVarArr2[i11] = null;
            }
            this.L = lVarArr2;
            androidx.compose.ui.graphics.shadow.e[] eVarArr3 = new androidx.compose.ui.graphics.shadow.e[length];
            while (i10 < length) {
                eVarArr3[i10] = null;
                i10++;
            }
            this.M = eVarArr3;
            return;
        }
        if (lVarArr.length != length) {
            Object[] objArrCopyOf = Arrays.copyOf(lVarArr, length);
            Intrinsics.o(objArrCopyOf, "copyOf(...)");
            this.L = (androidx.compose.ui.graphics.shadow.l[]) objArrCopyOf;
            if (eVarArr2 != null) {
                Object[] objArrCopyOf2 = Arrays.copyOf(eVarArr2, length);
                Intrinsics.o(objArrCopyOf2, "copyOf(...)");
                eVarArr = (androidx.compose.ui.graphics.shadow.e[]) objArrCopyOf2;
            } else {
                androidx.compose.ui.graphics.shadow.e[] eVarArr4 = new androidx.compose.ui.graphics.shadow.e[length];
                while (i10 < length) {
                    eVarArr4[i10] = null;
                    i10++;
                }
                eVarArr = eVarArr4;
            }
            this.M = eVarArr;
        }
    }

    public final void Yc(@qd.l Object obj, @qd.l j5 j5Var) {
        androidx.compose.ui.graphics.shadow.h[] hVarArr;
        androidx.compose.ui.graphics.shadow.l[] lVarArr = this.H;
        androidx.compose.ui.graphics.shadow.h[] hVarArr2 = this.I;
        int length = obj instanceof Object[] ? ((Object[]) obj).length : 1;
        int i10 = 0;
        if (lVarArr == null || !Intrinsics.g(this.F, j5Var)) {
            androidx.compose.ui.graphics.shadow.l[] lVarArr2 = new androidx.compose.ui.graphics.shadow.l[length];
            for (int i11 = 0; i11 < length; i11++) {
                lVarArr2[i11] = null;
            }
            this.H = lVarArr2;
            androidx.compose.ui.graphics.shadow.h[] hVarArr3 = new androidx.compose.ui.graphics.shadow.h[length];
            while (i10 < length) {
                hVarArr3[i10] = null;
                i10++;
            }
            this.I = hVarArr3;
            return;
        }
        if (lVarArr.length != length) {
            Object[] objArrCopyOf = Arrays.copyOf(lVarArr, length);
            Intrinsics.o(objArrCopyOf, "copyOf(...)");
            this.H = (androidx.compose.ui.graphics.shadow.l[]) objArrCopyOf;
            if (hVarArr2 != null) {
                Object[] objArrCopyOf2 = Arrays.copyOf(hVarArr2, length);
                Intrinsics.o(objArrCopyOf2, "copyOf(...)");
                hVarArr = (androidx.compose.ui.graphics.shadow.h[]) objArrCopyOf2;
            } else {
                androidx.compose.ui.graphics.shadow.h[] hVarArr4 = new androidx.compose.ui.graphics.shadow.h[length];
                while (i10 < length) {
                    hVarArr4[i10] = null;
                    i10++;
                }
                hVarArr = hVarArr4;
            }
            this.I = hVarArr;
        }
    }

    @qd.l
    public final h Zc(int i10, @qd.l h hVar) {
        l lVar = this.f13035w;
        return (lVar == null || !lVar.h()) ? hVar : lVar.m(androidx.compose.ui.node.k.z(this).a(), hVar, this, i10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x007d  */
    /* JADX WARN: Type inference failed for: r2v0, types: [T, androidx.collection.n2<androidx.compose.foundation.style.z>] */
    /* JADX WARN: Type inference failed for: r2v7, types: [T, androidx.collection.n2, androidx.collection.n2<androidx.compose.foundation.style.z>] */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final h bd(int i10) {
        z zVar;
        z zVar2;
        l lVar;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.f108336a = this.X;
        if ((this.f13033u.f12902d & 96) != 0 || ((lVar = this.f13035w) != null && lVar.h())) {
            n2 n2Var = (n2) objectRef.f108336a;
            n2 n2Var2 = n2Var;
            if (n2Var == null) {
                ?? n2Var3 = new n2(0, 1, null);
                objectRef.f108336a = n2Var3;
                this.X = n2Var3;
                n2Var2 = n2Var3;
            }
            n2Var2.a0(this);
        }
        s2.c(this, "StyleOuterNode", new Function1() { // from class: androidx.compose.foundation.style.y
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                z.rc(objectRef, this, (r2) obj);
                return Boolean.TRUE;
            }
        });
        h hVarLc = Lc();
        int i11 = hVarLc != null ? -1 : -2;
        l lVar2 = this.f13035w;
        boolean zH = lVar2 != null ? lVar2.h() : false;
        int i12 = this.f13033u.f12902d & 96;
        n2 n2Var4 = (n2) objectRef.f108336a;
        if (n2Var4 != null) {
            Object[] objArr = n2Var4.f6297a;
            int i13 = n2Var4.f6298b;
            for (int i14 = 0; i14 < i13; i14++) {
                z zVar3 = (z) objArr[i14];
                h hVarLc2 = zVar3.Lc();
                if (zH) {
                    zH = true;
                } else {
                    l lVar3 = zVar3.f13035w;
                    if (!(lVar3 != null ? lVar3.h() : false)) {
                        zH = false;
                    }
                }
                i12 |= zVar3.f13033u.f12902d & 96;
                if (hVarLc2 == null) {
                    hVarLc = null;
                    i11 = -2;
                } else if (hVarLc == null) {
                    i11 = i14;
                    hVarLc = hVarLc2;
                }
            }
        }
        if (i12 == 0) {
            return null;
        }
        if (hVarLc != null && i11 < 0 && !zH) {
            return hVarLc;
        }
        T t10 = objectRef.f108336a;
        if (t10 != 0 && i11 < -1) {
            i11 = ((n2) t10).f6298b - 1;
        }
        while (-2 < i11) {
            if (i11 < 0) {
                zVar2 = this;
            } else {
                n2 n2Var5 = (n2) objectRef.f108336a;
                if (n2Var5 == null) {
                    i11--;
                } else {
                    zVar2 = (z) n2Var5.y(i11);
                }
            }
            h hVar = zVar2.Y;
            if (hVar == null) {
                hVar = new h();
            }
            if (hVarLc != null) {
                hVarLc.P(hVar);
            }
            hVar.i(zVar2.f13033u);
            zVar2.gd(hVar);
            hVarLc = hVar;
            i11--;
        }
        if (!zH) {
            return hVarLc;
        }
        h hVar2 = new h();
        if (hVarLc != null) {
            hVarLc.P(hVar2);
        }
        n2 n2Var6 = (n2) objectRef.f108336a;
        int i15 = n2Var6 != null ? n2Var6.f6298b : 0;
        androidx.compose.ui.unit.e eVarA = androidx.compose.ui.node.k.z(this).a();
        for (int i16 = i15 - 1; -2 < i16; i16--) {
            if (i16 < 0) {
                zVar = this;
            } else {
                n2 n2Var7 = (n2) objectRef.f108336a;
                if (n2Var7 != null) {
                    zVar = (z) n2Var7.y(i16);
                }
            }
            l lVar4 = zVar.f13035w;
            if (lVar4 != null) {
                lVar4.b(hVar2, eVarA, zVar, i10);
            }
        }
        return hVar2;
    }

    public final void dd(final boolean z10) throws Throwable {
        if (Lb()) {
            final h hVar = z10 ? null : this.f13033u;
            final h hVarKc = z10 ? this.f13033u : Kc();
            final androidx.compose.ui.unit.e eVarA = androidx.compose.ui.node.k.z(this).a();
            hVarKc.w();
            l lVar = this.f13035w;
            if (lVar != null) {
                lVar.j();
            }
            final Ref.IntRef intRef = new Ref.IntRef();
            t1.a(this, new Function0() { // from class: androidx.compose.foundation.style.w
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return z.fd(hVarKc, this, eVarA, hVar, intRef, z10);
                }
            });
            int iY = intRef.f108334a | (hVar != null ? hVar.Y(hVarKc, -1) : hVarKc.f12902d);
            if (!Intrinsics.g(this.A.b(), this.B)) {
                rd();
            }
            if (z10) {
                return;
            }
            if ((iY & 1) != 0) {
                androidx.compose.ui.node.k.z(Mc()).f1();
            }
            if ((iY & 8) != 0) {
                androidx.compose.ui.node.k.z(this).f1();
            }
            if ((iY & 2) != 0) {
                androidx.compose.ui.node.k.u(Mc(), 2).f7();
            }
            if ((iY & 4) != 0) {
                androidx.compose.ui.node.j0.f(this, Pc());
            }
            if ((iY & 32) != 0) {
                Vc();
            }
            if ((iY & 64) != 0) {
                Uc();
            }
        }
    }

    public final void gd(@qd.l h hVar) {
        this.Z = false;
        this.Y = hVar;
    }

    public final void hd(@qd.m n2<z> n2Var) {
        this.X = n2Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x011d  */
    @Override // androidx.compose.ui.node.g0
    @qd.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public g1 i(@qd.l h1 h1Var, @qd.l e1 e1Var, final long j10) {
        h hVarAc = Ac();
        float fY0 = hVarAc.Y0();
        float fA1 = hVarAc.A1();
        if (!Float.isNaN(fA1)) {
            fY0 += fA1;
        }
        final float f10 = fY0;
        float fU0 = hVarAc.U0();
        float fR1 = hVarAc.R1();
        if (!Float.isNaN(fR1)) {
            fU0 += fR1;
        }
        final float f11 = fU0;
        float fZ0 = hVarAc.Z0();
        float fF2 = hVarAc.F2();
        if (!Float.isNaN(fF2)) {
            fZ0 += fF2;
        }
        final float f12 = fZ0;
        float fQ0 = hVarAc.Q0();
        float fW0 = hVarAc.w0();
        if (!Float.isNaN(fW0)) {
            fQ0 += fW0;
        }
        final float f13 = fQ0;
        int iRound = Math.round(f10 + f11);
        int iRound2 = Math.round(f12 + f13);
        int iR = androidx.compose.ui.unit.c.r(j10) - iRound;
        if (iR < 0) {
            iR = 0;
        }
        int iP = androidx.compose.ui.unit.c.p(j10);
        if (iP != Integer.MAX_VALUE && (iP = iP + iRound) < 0) {
            iP = 0;
        }
        int iQ = androidx.compose.ui.unit.c.q(j10) - iRound2;
        if (iQ < 0) {
            iQ = 0;
        }
        int iO = androidx.compose.ui.unit.c.o(j10);
        int iRound3 = (iO == Integer.MAX_VALUE || (iO = iO + iRound2) >= 0) ? iO : 0;
        float fP1 = hVarAc.P1();
        if (!Float.isNaN(fP1)) {
            iR = Math.round(fP1);
        }
        float fL1 = hVarAc.L1();
        if (!Float.isNaN(fL1)) {
            iP = Math.round(fL1);
        }
        float fN1 = hVarAc.N1();
        if (!Float.isNaN(fN1)) {
            iQ = Math.round(fN1);
        }
        float fJ1 = hVarAc.J1();
        if (!Float.isNaN(fJ1)) {
            iRound3 = Math.round(fJ1);
        }
        if (!Float.isNaN(hVarAc.k3())) {
            iR = Math.round(hVarAc.k3());
        } else {
            if (Float.isNaN(hVarAc.m3()) || !androidx.compose.ui.unit.c.j(j10)) {
                if (!Float.isNaN(hVarAc.A1()) && !Float.isNaN(hVarAc.R1())) {
                    iR = iP;
                }
                if (Float.isNaN(hVarAc.t1())) {
                    iQ = Math.round(hVarAc.t1());
                } else {
                    if (Float.isNaN(hVarAc.u1()) || !androidx.compose.ui.unit.c.i(j10)) {
                        if (!Float.isNaN(hVarAc.F2()) && !Float.isNaN(hVarAc.w0())) {
                            iQ = iRound3;
                        }
                        final t2 t2VarZ0 = e1Var.Z0(androidx.compose.ui.unit.d.a(iR, iP, iQ, iRound3));
                        return h1.h8(h1Var, t2VarZ0.w1() + iRound, t2VarZ0.t1() + iRound2, null, new Function1() { // from class: androidx.compose.foundation.style.v
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return z.Wc(this.f13014a, j10, t2VarZ0, f11, f10, f13, f12, (t2.a) obj);
                            }
                        }, 4, null);
                    }
                    int iRound4 = Math.round(hVarAc.u1() * iRound3);
                    if (iRound4 >= iQ) {
                        iQ = iRound4;
                    }
                    if (iQ > iRound3) {
                        iQ = iRound3;
                    }
                }
                iRound3 = iQ;
                final t2 t2VarZ02 = e1Var.Z0(androidx.compose.ui.unit.d.a(iR, iP, iQ, iRound3));
                return h1.h8(h1Var, t2VarZ02.w1() + iRound, t2VarZ02.t1() + iRound2, null, new Function1() { // from class: androidx.compose.foundation.style.v
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return z.Wc(this.f13014a, j10, t2VarZ02, f11, f10, f13, f12, (t2.a) obj);
                    }
                }, 4, null);
            }
            int iRound5 = Math.round(hVarAc.m3() * iP);
            if (iRound5 >= iR) {
                iR = iRound5;
            }
            if (iR > iP) {
                iR = iP;
            }
        }
        iP = iR;
        if (Float.isNaN(hVarAc.t1())) {
        }
        iRound3 = iQ;
        final t2 t2VarZ022 = e1Var.Z0(androidx.compose.ui.unit.d.a(iR, iP, iQ, iRound3));
        return h1.h8(h1Var, t2VarZ022.w1() + iRound, t2VarZ022.t1() + iRound2, null, new Function1() { // from class: androidx.compose.foundation.style.v
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return z.Wc(this.f13014a, j10, t2VarZ022, f11, f10, f13, f12, (t2.a) obj);
            }
        }, 4, null);
    }

    public final void id(@qd.m l lVar) {
        this.f13035w = lVar;
    }

    @Override // androidx.compose.foundation.text.modifiers.m0
    @qd.l
    public v4 j6(int i10, @qd.l v4 v4Var) {
        h hVarBd = bd(s.o(i10));
        return hVarBd != null ? hVarBd.f7(v4Var) : v4Var;
    }

    public final void jd(@qd.l q qVar) {
        this.f13031s = qVar;
    }

    public final void kd(@qd.m q qVar) {
        this.f13031s = qVar;
    }

    public final void ld(@qd.m Function1<? super j3, Unit> function1) {
        this.C = function1;
    }

    public final void md(@qd.m m2 m2Var) {
        this.Q = m2Var;
    }

    public final void nd(@qd.l c0 c0Var) throws Throwable {
        if (Intrinsics.g(this.A, c0Var)) {
            return;
        }
        this.A = c0Var;
        ed(this, false, 1, null);
        androidx.compose.ui.node.k.u(Mc(), 2).f7();
    }

    public final void od(@qd.l k kVar) throws Throwable {
        this.f13032t = kVar;
        ed(this, false, 1, null);
    }

    public final void rd() {
        m2 m2Var = this.Q;
        if (m2Var != null) {
            m2.a.b(m2Var, null, 1, null);
        }
        androidx.compose.foundation.interaction.h hVarB = this.A.b();
        this.B = hVarB;
        if (hVarB != null) {
            this.Q = kotlinx.coroutines.k.f(Bb(), null, null, new a(hVarB, null), 3, null);
        }
    }

    @Override // androidx.compose.ui.node.r2
    @qd.l
    public Object v6() {
        return "StyleOuterNode";
    }
}