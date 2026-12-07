package androidx.compose.ui.graphics.drawscope;

import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.graphics.a4;
import androidx.compose.ui.graphics.c4;
import androidx.compose.ui.graphics.d4;
import androidx.compose.ui.graphics.drawscope.b;
import androidx.compose.ui.graphics.e4;
import androidx.compose.ui.graphics.h2;
import androidx.compose.ui.graphics.i2;
import androidx.compose.ui.graphics.l3;
import androidx.compose.ui.graphics.o5;
import androidx.compose.ui.graphics.t0;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.graphics.z1;
import androidx.compose.ui.unit.x;
import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.PublishedApi;
import kotlin.ReplaceWith;
import kotlin.ULong;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: CanvasDrawScope.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000Ü\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001:\u0001xB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJG\u0010\u0017\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000e\u001a\u00020\b2\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018JE\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u000e\u001a\u00020\b2\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJg\u0010%\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!2\b\u0010$\u001a\u0004\u0018\u00010#2\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b%\u0010&Ji\u0010'\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!2\b\u0010$\u001a\u0004\u0018\u00010#2\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b'\u0010(J\u001b\u0010)\u001a\u00020\u0019*\u00020\u00192\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b)\u0010*J]\u0010/\u001a\u00020.2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020+2\u0006\u0010\u001d\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u001f2\b\u0010$\u001a\u0004\u0018\u00010#2\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b/\u00100J]\u00101\u001a\u00020.2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020+2\u0006\u0010\u001d\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u001f2\b\u0010$\u001a\u0004\u0018\u00010#2\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b1\u00102JK\u00106\u001a\u00020.2\u0006\u0010\r\u001a\u00020\f2\u0006\u00103\u001a\u00020+2\u0006\u00105\u001a\u0002042\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b6\u00107JK\u00108\u001a\u00020.2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u00103\u001a\u00020+2\u0006\u00105\u001a\u0002042\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b8\u00109JC\u0010<\u001a\u00020.2\u0006\u0010;\u001a\u00020:2\u0006\u00103\u001a\u00020+2\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b<\u0010=J[\u0010D\u001a\u00020.2\u0006\u0010;\u001a\u00020:2\u0006\u0010?\u001a\u00020>2\u0006\u0010A\u001a\u00020@2\u0006\u0010B\u001a\u00020>2\u0006\u0010C\u001a\u00020@2\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0017¢\u0006\u0004\bD\u0010EJc\u0010F\u001a\u00020.2\u0006\u0010;\u001a\u00020:2\u0006\u0010?\u001a\u00020>2\u0006\u0010A\u001a\u00020@2\u0006\u0010B\u001a\u00020>2\u0006\u0010C\u001a\u00020@2\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\bF\u0010GJS\u0010J\u001a\u00020.2\u0006\u0010\r\u001a\u00020\f2\u0006\u00103\u001a\u00020+2\u0006\u00105\u001a\u0002042\u0006\u0010I\u001a\u00020H2\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\bJ\u0010KJS\u0010L\u001a\u00020.2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u00103\u001a\u00020+2\u0006\u00105\u001a\u0002042\u0006\u0010I\u001a\u00020H2\u0006\u0010\u000e\u001a\u00020\b2\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\bL\u0010MJK\u0010P\u001a\u00020.2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010N\u001a\u00020\u000f2\u0006\u0010O\u001a\u00020+2\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\bP\u0010QJK\u0010R\u001a\u00020.2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010N\u001a\u00020\u000f2\u0006\u0010O\u001a\u00020+2\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\bR\u0010SJK\u0010T\u001a\u00020.2\u0006\u0010\r\u001a\u00020\f2\u0006\u00103\u001a\u00020+2\u0006\u00105\u001a\u0002042\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\bT\u00107JK\u0010U\u001a\u00020.2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u00103\u001a\u00020+2\u0006\u00105\u001a\u0002042\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\bU\u00109Jc\u0010Z\u001a\u00020.2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010V\u001a\u00020\u000f2\u0006\u0010W\u001a\u00020\u000f2\u0006\u0010Y\u001a\u00020X2\u0006\u00103\u001a\u00020+2\u0006\u00105\u001a\u0002042\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\bZ\u0010[Jc\u0010\\\u001a\u00020.2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010V\u001a\u00020\u000f2\u0006\u0010W\u001a\u00020\u000f2\u0006\u0010Y\u001a\u00020X2\u0006\u00103\u001a\u00020+2\u0006\u00105\u001a\u0002042\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\\\u0010]JC\u0010`\u001a\u00020.2\u0006\u0010_\u001a\u00020^2\u0006\u0010\u001a\u001a\u00020\u00192\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b`\u0010aJC\u0010b\u001a\u00020.2\u0006\u0010_\u001a\u00020^2\u0006\u0010\r\u001a\u00020\f2\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\bb\u0010cJc\u0010h\u001a\u00020.2\f\u0010e\u001a\b\u0012\u0004\u0012\u00020+0d2\u0006\u0010g\u001a\u00020f2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u001f2\b\u0010$\u001a\u0004\u0018\u00010#2\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\bh\u0010iJc\u0010j\u001a\u00020.2\f\u0010e\u001a\b\u0012\u0004\u0012\u00020+0d2\u0006\u0010g\u001a\u00020f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u001f2\b\u0010$\u001a\u0004\u0018\u00010#2\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\bj\u0010kJI\u0010u\u001a\u00020.2\u0006\u0010m\u001a\u00020l2\u0006\u0010o\u001a\u00020n2\u0006\u0010q\u001a\u00020p2\u0006\u00105\u001a\u0002042\u0017\u0010t\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020.0r¢\u0006\u0002\bsH\u0086\b¢\u0006\u0004\bu\u0010vR \u0010}\u001a\u00020w8\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\bx\u0010y\u0012\u0004\b|\u0010\u0003\u001a\u0004\bz\u0010{R\u001e\u0010\u0083\u0001\u001a\u00020~8\u0016X\u0096\u0004¢\u0006\u000f\n\u0005\b\u007f\u0010\u0080\u0001\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001R\u001b\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001R\u001b\u0010\u0088\u0001\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0085\u0001R\u0016\u0010o\u001a\u00020n8VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001R\u0015\u0010m\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bx\u0010\u008b\u0001R\u0017\u0010\u008d\u0001\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u008c\u0001\u0010\u008b\u0001¨\u0006\u008e\u0001"}, d2 = {"Landroidx/compose/ui/graphics/drawscope/a;", "Landroidx/compose/ui/graphics/drawscope/f;", "<init>", "()V", "Landroidx/compose/ui/graphics/a4;", "Y", "()Landroidx/compose/ui/graphics/a4;", "Z", "Landroidx/compose/ui/graphics/drawscope/i;", "drawStyle", "b0", "(Landroidx/compose/ui/graphics/drawscope/i;)Landroidx/compose/ui/graphics/a4;", "Landroidx/compose/ui/graphics/x1;", "brush", "style", "", "alpha", "Landroidx/compose/ui/graphics/i2;", "colorFilter", "Landroidx/compose/ui/graphics/n1;", "blendMode", "Landroidx/compose/ui/graphics/c3;", "filterQuality", "w", "(Landroidx/compose/ui/graphics/x1;Landroidx/compose/ui/graphics/drawscope/i;FLandroidx/compose/ui/graphics/i2;II)Landroidx/compose/ui/graphics/a4;", "Landroidx/compose/ui/graphics/h2;", "color", "i", "(JLandroidx/compose/ui/graphics/drawscope/i;FLandroidx/compose/ui/graphics/i2;II)Landroidx/compose/ui/graphics/a4;", "strokeWidth", "miter", "Landroidx/compose/ui/graphics/n5;", "cap", "Landroidx/compose/ui/graphics/o5;", "join", "Landroidx/compose/ui/graphics/e4;", "pathEffect", "G", "(JFFIILandroidx/compose/ui/graphics/e4;FLandroidx/compose/ui/graphics/i2;II)Landroidx/compose/ui/graphics/a4;", "M", "(Landroidx/compose/ui/graphics/x1;FFIILandroidx/compose/ui/graphics/e4;FLandroidx/compose/ui/graphics/i2;II)Landroidx/compose/ui/graphics/a4;", "W", "(JF)J", "Lo0/g;", "start", "end", "", "Fa", "(Landroidx/compose/ui/graphics/x1;JJFILandroidx/compose/ui/graphics/e4;FLandroidx/compose/ui/graphics/i2;I)V", "P3", "(JJJFILandroidx/compose/ui/graphics/e4;FLandroidx/compose/ui/graphics/i2;I)V", "topLeft", "Lo0/n;", "size", "J3", "(Landroidx/compose/ui/graphics/x1;JJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V", "r9", "(JJJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V", "Landroidx/compose/ui/graphics/l3;", "image", "x3", "(Landroidx/compose/ui/graphics/l3;JFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V", "Landroidx/compose/ui/unit/r;", "srcOffset", "Landroidx/compose/ui/unit/v;", "srcSize", "dstOffset", "dstSize", "R8", "(Landroidx/compose/ui/graphics/l3;JJJJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V", "Ua", "(Landroidx/compose/ui/graphics/l3;JJJJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;II)V", "Lo0/a;", "cornerRadius", "fa", "(Landroidx/compose/ui/graphics/x1;JJJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V", "p8", "(JJJJLandroidx/compose/ui/graphics/drawscope/i;FLandroidx/compose/ui/graphics/i2;I)V", "radius", "center", "Ta", "(Landroidx/compose/ui/graphics/x1;FJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V", "h4", "(JFJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V", "ra", "k4", "startAngle", "sweepAngle", "", "useCenter", "Q3", "(Landroidx/compose/ui/graphics/x1;FFZJJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V", "u4", "(JFFZJJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V", "Landroidx/compose/ui/graphics/d4;", "path", "T3", "(Landroidx/compose/ui/graphics/d4;JFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V", "h2", "(Landroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/x1;FLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V", "", "points", "Landroidx/compose/ui/graphics/s4;", "pointMode", "ya", "(Ljava/util/List;IJFILandroidx/compose/ui/graphics/e4;FLandroidx/compose/ui/graphics/i2;I)V", "K1", "(Ljava/util/List;ILandroidx/compose/ui/graphics/x1;FILandroidx/compose/ui/graphics/e4;FLandroidx/compose/ui/graphics/i2;I)V", "Landroidx/compose/ui/unit/e;", "density", "Landroidx/compose/ui/unit/x;", "layoutDirection", "Landroidx/compose/ui/graphics/z1;", "canvas", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "block", "P", "(Landroidx/compose/ui/unit/e;Landroidx/compose/ui/unit/x;Landroidx/compose/ui/graphics/z1;JLkotlin/jvm/functions/Function1;)V", "Landroidx/compose/ui/graphics/drawscope/a$a;", "a", "Landroidx/compose/ui/graphics/drawscope/a$a;", "S", "()Landroidx/compose/ui/graphics/drawscope/a$a;", "T", "drawParams", "Landroidx/compose/ui/graphics/drawscope/d;", "b", "Landroidx/compose/ui/graphics/drawscope/d;", "j5", "()Landroidx/compose/ui/graphics/drawscope/d;", "drawContext", "c", "Landroidx/compose/ui/graphics/a4;", "fillPaint", "d", "strokePaint", "getLayoutDirection", "()Landroidx/compose/ui/unit/x;", "()F", "s0", "fontScale", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 1)
@SourceDebugExtension({"SMAP\nCanvasDrawScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CanvasDrawScope.kt\nandroidx/compose/ui/graphics/drawscope/CanvasDrawScope\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 6 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadius\n+ 7 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,776:1\n65#2:777\n69#2:780\n65#2:783\n69#2:787\n65#2:791\n69#2:794\n65#2:797\n69#2:801\n65#2:805\n69#2:808\n65#2:811\n69#2:815\n65#2:825\n69#2:828\n65#2:831\n69#2:835\n65#2:845\n69#2:848\n65#2:851\n69#2:855\n65#2:859\n69#2:862\n65#2:865\n69#2:869\n65#2:873\n69#2:876\n65#2:879\n69#2:883\n65#2:887\n69#2:890\n65#2:893\n69#2:897\n60#3:778\n70#3:781\n60#3:784\n70#3:788\n60#3:792\n70#3:795\n60#3:798\n70#3:802\n60#3:806\n70#3:809\n60#3:812\n70#3:816\n60#3:820\n70#3:823\n60#3:826\n70#3:829\n60#3:832\n70#3:836\n60#3:840\n70#3:843\n60#3:846\n70#3:849\n60#3:852\n70#3:856\n60#3:860\n70#3:863\n60#3:866\n70#3:870\n60#3:874\n70#3:877\n60#3:880\n70#3:884\n60#3:888\n70#3:891\n60#3:894\n70#3:898\n23#4:779\n23#4:782\n23#4:785\n23#4:789\n23#4:793\n23#4:796\n23#4:799\n23#4:803\n23#4:807\n23#4:810\n23#4:813\n23#4:817\n23#4:821\n23#4:824\n23#4:827\n23#4:830\n23#4:833\n23#4:837\n23#4:841\n23#4:844\n23#4:847\n23#4:850\n23#4:853\n23#4:857\n23#4:861\n23#4:864\n23#4:867\n23#4:871\n23#4:875\n23#4:878\n23#4:881\n23#4:885\n23#4:889\n23#4:892\n23#4:895\n23#4:899\n57#5:786\n61#5:790\n57#5:800\n61#5:804\n57#5:814\n61#5:818\n57#5:834\n61#5:838\n57#5:854\n61#5:858\n57#5:868\n61#5:872\n57#5:882\n61#5:886\n57#5:896\n61#5:900\n48#6:819\n53#6:822\n48#6:839\n53#6:842\n1#7:901\n*S KotlinDebug\n*F\n+ 1 CanvasDrawScope.kt\nandroidx/compose/ui/graphics/drawscope/CanvasDrawScope\n*L\n177#1:777\n178#1:780\n179#1:783\n180#1:787\n195#1:791\n196#1:794\n197#1:797\n198#1:801\n283#1:805\n284#1:808\n285#1:811\n286#1:815\n304#1:825\n305#1:828\n306#1:831\n307#1:835\n356#1:845\n357#1:848\n358#1:851\n359#1:855\n374#1:859\n375#1:862\n376#1:865\n377#1:869\n395#1:873\n396#1:876\n397#1:879\n398#1:883\n419#1:887\n420#1:890\n421#1:893\n422#1:897\n177#1:778\n178#1:781\n179#1:784\n180#1:788\n195#1:792\n196#1:795\n197#1:798\n198#1:802\n283#1:806\n284#1:809\n285#1:812\n286#1:816\n287#1:820\n288#1:823\n304#1:826\n305#1:829\n306#1:832\n307#1:836\n308#1:840\n309#1:843\n356#1:846\n357#1:849\n358#1:852\n359#1:856\n374#1:860\n375#1:863\n376#1:866\n377#1:870\n395#1:874\n396#1:877\n397#1:880\n398#1:884\n419#1:888\n420#1:891\n421#1:894\n422#1:898\n177#1:779\n178#1:782\n179#1:785\n180#1:789\n195#1:793\n196#1:796\n197#1:799\n198#1:803\n283#1:807\n284#1:810\n285#1:813\n286#1:817\n287#1:821\n288#1:824\n304#1:827\n305#1:830\n306#1:833\n307#1:837\n308#1:841\n309#1:844\n356#1:847\n357#1:850\n358#1:853\n359#1:857\n374#1:861\n375#1:864\n376#1:867\n377#1:871\n395#1:875\n396#1:878\n397#1:881\n398#1:885\n419#1:889\n420#1:892\n421#1:895\n422#1:899\n179#1:786\n180#1:790\n197#1:800\n198#1:804\n285#1:814\n286#1:818\n306#1:834\n307#1:838\n358#1:854\n359#1:858\n376#1:868\n377#1:872\n397#1:882\n398#1:886\n421#1:896\n422#1:900\n287#1:819\n288#1:822\n308#1:839\n309#1:842\n*E\n"})
public final class a implements f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f32391e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final C0233a f32392a = new C0233a(null, null, null, 0, 15, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final d f32393b = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private a4 f32394c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private a4 f32395d;

    /* JADX INFO: renamed from: androidx.compose.ui.graphics.drawscope.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CanvasDrawScope.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0081\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J8\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010 \u001a\u0004\b!\u0010\r\"\u0004\b\"\u0010#R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010$\u001a\u0004\b%\u0010\u000f\"\u0004\b&\u0010'R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010(\u001a\u0004\b)\u0010\u0011\"\u0004\b*\u0010+R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010,\u001a\u0004\b-\u0010\u0013\"\u0004\b.\u0010/¨\u00060"}, d2 = {"Landroidx/compose/ui/graphics/drawscope/a$a;", "", "Landroidx/compose/ui/unit/e;", "density", "Landroidx/compose/ui/unit/x;", "layoutDirection", "Landroidx/compose/ui/graphics/z1;", "canvas", "Lo0/n;", "size", "<init>", "(Landroidx/compose/ui/unit/e;Landroidx/compose/ui/unit/x;Landroidx/compose/ui/graphics/z1;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "a", "()Landroidx/compose/ui/unit/e;", "b", "()Landroidx/compose/ui/unit/x;", "c", "()Landroidx/compose/ui/graphics/z1;", "d", "()J", "e", "(Landroidx/compose/ui/unit/e;Landroidx/compose/ui/unit/x;Landroidx/compose/ui/graphics/z1;J)Landroidx/compose/ui/graphics/drawscope/a$a;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/ui/unit/e;", "h", "l", "(Landroidx/compose/ui/unit/e;)V", "Landroidx/compose/ui/unit/x;", "i", "m", "(Landroidx/compose/ui/unit/x;)V", "Landroidx/compose/ui/graphics/z1;", "g", "k", "(Landroidx/compose/ui/graphics/z1;)V", "J", "j", "n", "(J)V", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 0)
    @PublishedApi
    public static final class C0233a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f32396e = 8;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private androidx.compose.ui.unit.e f32397a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private x f32398b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        private z1 f32399c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f32400d;

        public /* synthetic */ C0233a(androidx.compose.ui.unit.e eVar, x xVar, z1 z1Var, long j10, DefaultConstructorMarker defaultConstructorMarker) {
            this(eVar, xVar, z1Var, j10);
        }

        public static C0233a f(C0233a c0233a, androidx.compose.ui.unit.e eVar, x xVar, z1 z1Var, long j10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                eVar = c0233a.f32397a;
            }
            if ((i10 & 2) != 0) {
                xVar = c0233a.f32398b;
            }
            if ((i10 & 4) != 0) {
                z1Var = c0233a.f32399c;
            }
            if ((i10 & 8) != 0) {
                j10 = c0233a.f32400d;
            }
            long j11 = j10;
            c0233a.getClass();
            z1 z1Var2 = z1Var;
            return new C0233a(eVar, xVar, z1Var2, j11);
        }

        @qd.l
        public final androidx.compose.ui.unit.e a() {
            return this.f32397a;
        }

        @qd.l
        public final x b() {
            return this.f32398b;
        }

        @qd.l
        public final z1 c() {
            return this.f32399c;
        }

        public final long d() {
            return this.f32400d;
        }

        @qd.l
        public final C0233a e(@qd.l androidx.compose.ui.unit.e eVar, @qd.l x xVar, @qd.l z1 z1Var, long j10) {
            return new C0233a(eVar, xVar, z1Var, j10);
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0233a)) {
                return false;
            }
            C0233a c0233a = (C0233a) obj;
            return Intrinsics.g(this.f32397a, c0233a.f32397a) && this.f32398b == c0233a.f32398b && Intrinsics.g(this.f32399c, c0233a.f32399c) && o0.n.k(this.f32400d, c0233a.f32400d);
        }

        @qd.l
        public final z1 g() {
            return this.f32399c;
        }

        @qd.l
        public final androidx.compose.ui.unit.e h() {
            return this.f32397a;
        }

        public int hashCode() {
            return Long.hashCode(this.f32400d) + ((this.f32399c.hashCode() + ((this.f32398b.hashCode() + (this.f32397a.hashCode() * 31)) * 31)) * 31);
        }

        @qd.l
        public final x i() {
            return this.f32398b;
        }

        public final long j() {
            return this.f32400d;
        }

        public final void k(@qd.l z1 z1Var) {
            this.f32399c = z1Var;
        }

        public final void l(@qd.l androidx.compose.ui.unit.e eVar) {
            this.f32397a = eVar;
        }

        public final void m(@qd.l x xVar) {
            this.f32398b = xVar;
        }

        public final void n(long j10) {
            this.f32400d = j10;
        }

        @qd.l
        public String toString() {
            return "DrawParams(density=" + this.f32397a + ", layoutDirection=" + this.f32398b + ", canvas=" + this.f32399c + ", size=" + ((Object) o0.n.x(this.f32400d)) + ')';
        }

        private C0233a(androidx.compose.ui.unit.e eVar, x xVar, z1 z1Var, long j10) {
            this.f32397a = eVar;
            this.f32398b = xVar;
            this.f32399c = z1Var;
            this.f32400d = j10;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public C0233a(androidx.compose.ui.unit.e eVar, x xVar, z1 z1Var, long j10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            eVar = (i10 & 1) != 0 ? e.a() : eVar;
            xVar = (i10 & 2) != 0 ? x.Ltr : xVar;
            z1Var = (i10 & 4) != 0 ? l.f32412a : z1Var;
            if ((i10 & 8) != 0) {
                o0.n.f114514b.getClass();
                j10 = o0.n.f114515c;
            }
            this(eVar, xVar, z1Var, j10);
        }
    }

    /* JADX INFO: compiled from: CanvasDrawScope.kt */
    @Metadata(d1 = {"\u00009\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R$\u0010\u000f\u001a\u0004\u0018\u00010\b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00108V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R$\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u0011\u001a\u00020\u00178V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR$\u0010\"\u001a\u00020\u001d2\u0006\u0010\u0011\u001a\u00020\u001d8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R$\u0010'\u001a\u00020#2\u0006\u0010\u0011\u001a\u00020#8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0003\u0010$\"\u0004\b%\u0010&¨\u0006("}, d2 = {"androidx/compose/ui/graphics/drawscope/a$b", "Landroidx/compose/ui/graphics/drawscope/d;", "Landroidx/compose/ui/graphics/drawscope/j;", "a", "Landroidx/compose/ui/graphics/drawscope/j;", "j", "()Landroidx/compose/ui/graphics/drawscope/j;", "transform", "Landroidx/compose/ui/graphics/layer/c;", "b", "Landroidx/compose/ui/graphics/layer/c;", "i", "()Landroidx/compose/ui/graphics/layer/c;", "k", "(Landroidx/compose/ui/graphics/layer/c;)V", "graphicsLayer", "Landroidx/compose/ui/graphics/z1;", "value", "g", "()Landroidx/compose/ui/graphics/z1;", "l", "(Landroidx/compose/ui/graphics/z1;)V", "canvas", "Lo0/n;", "e", "()J", "h", "(J)V", "size", "Landroidx/compose/ui/unit/x;", "getLayoutDirection", "()Landroidx/compose/ui/unit/x;", "d", "(Landroidx/compose/ui/unit/x;)V", "layoutDirection", "Landroidx/compose/ui/unit/e;", "()Landroidx/compose/ui/unit/e;", "f", "(Landroidx/compose/ui/unit/e;)V", "density", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final j f32401a = new b.a(this);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private androidx.compose.ui.graphics.layer.c f32402b;

        b() {
        }

        @Override // androidx.compose.ui.graphics.drawscope.d
        public androidx.compose.ui.unit.e a() {
            return a.this.S().h();
        }

        @Override // androidx.compose.ui.graphics.drawscope.d
        public void d(x xVar) {
            a.this.S().m(xVar);
        }

        @Override // androidx.compose.ui.graphics.drawscope.d
        public long e() {
            return a.this.S().j();
        }

        @Override // androidx.compose.ui.graphics.drawscope.d
        public void f(androidx.compose.ui.unit.e eVar) {
            a.this.S().l(eVar);
        }

        @Override // androidx.compose.ui.graphics.drawscope.d
        public z1 g() {
            return a.this.S().g();
        }

        @Override // androidx.compose.ui.graphics.drawscope.d
        public x getLayoutDirection() {
            return a.this.S().i();
        }

        @Override // androidx.compose.ui.graphics.drawscope.d
        public void h(long j10) {
            a.this.S().n(j10);
        }

        @Override // androidx.compose.ui.graphics.drawscope.d
        public androidx.compose.ui.graphics.layer.c i() {
            return this.f32402b;
        }

        @Override // androidx.compose.ui.graphics.drawscope.d
        public j j() {
            return this.f32401a;
        }

        @Override // androidx.compose.ui.graphics.drawscope.d
        public void k(androidx.compose.ui.graphics.layer.c cVar) {
            this.f32402b = cVar;
        }

        @Override // androidx.compose.ui.graphics.drawscope.d
        public void l(z1 z1Var) {
            a.this.S().k(z1Var);
        }
    }

    private final a4 G(long j10, float f10, float f11, int i10, int i11, e4 e4Var, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f12, i2 i2Var, int i12, int i13) {
        a4 a4VarZ = Z();
        long jW = W(j10, f12);
        if (!h2.y(a4VarZ.l(), jW)) {
            a4VarZ.R(jW);
        }
        if (a4VarZ.n() != null) {
            a4VarZ.u(null);
        }
        if (!Intrinsics.g(a4VarZ.g(), i2Var)) {
            a4VarZ.k(i2Var);
        }
        if (a4VarZ.h() != i12) {
            a4VarZ.f(i12);
        }
        if (a4VarZ.getStrokeWidth() != f10) {
            a4VarZ.setStrokeWidth(f10);
        }
        if (a4VarZ.j() != f11) {
            a4VarZ.o(f11);
        }
        if (a4VarZ.d() != i10) {
            a4VarZ.b(i10);
        }
        if (a4VarZ.i() != i11) {
            a4VarZ.e(i11);
        }
        if (!Intrinsics.g(a4VarZ.t(), e4Var)) {
            a4VarZ.s(e4Var);
        }
        if (a4VarZ.v() == i13) {
            return a4VarZ;
        }
        a4VarZ.c(i13);
        return a4VarZ;
    }

    static /* synthetic */ a4 L(a aVar, long j10, float f10, float f11, int i10, int i11, e4 e4Var, float f12, i2 i2Var, int i12, int i13, int i14, Object obj) {
        return aVar.G(j10, f10, f11, i10, i11, e4Var, f12, i2Var, i12, (i14 & 512) != 0 ? f.R.b() : i13);
    }

    private final a4 M(x1 x1Var, float f10, float f11, int i10, int i11, e4 e4Var, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f12, i2 i2Var, int i12, int i13) {
        a4 a4VarZ = Z();
        if (x1Var != null) {
            x1Var.a(e(), a4VarZ, f12);
        } else if (a4VarZ.getAlpha() != f12) {
            a4VarZ.setAlpha(f12);
        }
        if (!Intrinsics.g(a4VarZ.g(), i2Var)) {
            a4VarZ.k(i2Var);
        }
        if (a4VarZ.h() != i12) {
            a4VarZ.f(i12);
        }
        if (a4VarZ.getStrokeWidth() != f10) {
            a4VarZ.setStrokeWidth(f10);
        }
        if (a4VarZ.j() != f11) {
            a4VarZ.o(f11);
        }
        if (a4VarZ.d() != i10) {
            a4VarZ.b(i10);
        }
        if (a4VarZ.i() != i11) {
            a4VarZ.e(i11);
        }
        if (!Intrinsics.g(a4VarZ.t(), e4Var)) {
            a4VarZ.s(e4Var);
        }
        if (a4VarZ.v() == i13) {
            return a4VarZ;
        }
        a4VarZ.c(i13);
        return a4VarZ;
    }

    static /* synthetic */ a4 O(a aVar, x1 x1Var, float f10, float f11, int i10, int i11, e4 e4Var, float f12, i2 i2Var, int i12, int i13, int i14, Object obj) {
        return aVar.M(x1Var, f10, f11, i10, i11, e4Var, f12, i2Var, i12, (i14 & 512) != 0 ? f.R.b() : i13);
    }

    @PublishedApi
    public static /* synthetic */ void T() {
    }

    private final long W(long j10, float f10) {
        return f10 == 1.0f ? j10 : h2.w(j10, h2.A(j10) * f10, 0.0f, 0.0f, 0.0f, 14, null);
    }

    private final a4 Y() {
        a4 a4Var = this.f32394c;
        if (a4Var != null) {
            return a4Var;
        }
        t0 t0Var = new t0();
        c4.f32229b.getClass();
        t0Var.q(c4.f32230c);
        this.f32394c = t0Var;
        return t0Var;
    }

    private final a4 Z() {
        a4 a4Var = this.f32395d;
        if (a4Var != null) {
            return a4Var;
        }
        t0 t0Var = new t0();
        c4.f32229b.getClass();
        t0Var.q(c4.f32231d);
        this.f32395d = t0Var;
        return t0Var;
    }

    private final a4 b0(i iVar) {
        if (Intrinsics.g(iVar, m.f32414b)) {
            return Y();
        }
        if (!(iVar instanceof n)) {
            throw new NoWhenBranchMatchedException();
        }
        a4 a4VarZ = Z();
        n nVar = (n) iVar;
        if (a4VarZ.getStrokeWidth() != nVar.g()) {
            a4VarZ.setStrokeWidth(nVar.g());
        }
        if (a4VarZ.d() != nVar.c()) {
            a4VarZ.b(nVar.c());
        }
        if (a4VarZ.j() != nVar.e()) {
            a4VarZ.o(nVar.e());
        }
        if (a4VarZ.i() != nVar.d()) {
            a4VarZ.e(nVar.d());
        }
        if (!Intrinsics.g(a4VarZ.t(), nVar.f())) {
            a4VarZ.s(nVar.f());
        }
        return a4VarZ;
    }

    private final a4 i(long j10, i iVar, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f10, i2 i2Var, int i10, int i11) {
        a4 a4VarB0 = b0(iVar);
        long jW = W(j10, f10);
        if (!h2.y(a4VarB0.l(), jW)) {
            a4VarB0.R(jW);
        }
        if (a4VarB0.n() != null) {
            a4VarB0.u(null);
        }
        if (!Intrinsics.g(a4VarB0.g(), i2Var)) {
            a4VarB0.k(i2Var);
        }
        if (a4VarB0.h() != i10) {
            a4VarB0.f(i10);
        }
        if (a4VarB0.v() == i11) {
            return a4VarB0;
        }
        a4VarB0.c(i11);
        return a4VarB0;
    }

    static /* synthetic */ a4 o(a aVar, long j10, i iVar, float f10, i2 i2Var, int i10, int i11, int i12, Object obj) {
        return aVar.i(j10, iVar, f10, i2Var, i10, (i12 & 32) != 0 ? f.R.b() : i11);
    }

    private final a4 w(x1 x1Var, i iVar, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f10, i2 i2Var, int i10, int i11) {
        a4 a4VarB0 = b0(iVar);
        if (x1Var != null) {
            x1Var.a(e(), a4VarB0, f10);
        } else {
            if (a4VarB0.n() != null) {
                a4VarB0.u(null);
            }
            long jL = a4VarB0.l();
            h2.f32494b.getClass();
            if (!ULong.o(jL, h2.f32495c)) {
                a4VarB0.R(h2.f32495c);
            }
            if (a4VarB0.getAlpha() != f10) {
                a4VarB0.setAlpha(f10);
            }
        }
        if (!Intrinsics.g(a4VarB0.g(), i2Var)) {
            a4VarB0.k(i2Var);
        }
        if (a4VarB0.h() != i10) {
            a4VarB0.f(i10);
        }
        if (a4VarB0.v() == i11) {
            return a4VarB0;
        }
        a4VarB0.c(i11);
        return a4VarB0;
    }

    static /* synthetic */ a4 z(a aVar, x1 x1Var, i iVar, float f10, i2 i2Var, int i10, int i11, int i12, Object obj) {
        if ((i12 & 32) != 0) {
            i11 = f.R.b();
        }
        return aVar.w(x1Var, iVar, f10, i2Var, i10, i11);
    }

    @Override // androidx.compose.ui.graphics.drawscope.f
    public void Fa(@qd.l x1 x1Var, long j10, long j11, float f10, int i10, @qd.m e4 e4Var, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f11, @qd.m i2 i2Var, int i11) {
        z1 z1VarG = this.f32392a.g();
        o5.f32819b.getClass();
        z1VarG.D(j10, j11, O(this, x1Var, f10, 4.0f, i10, o5.f32820c, e4Var, f11, i2Var, i11, 0, 512, null));
    }

    @Override // androidx.compose.ui.graphics.drawscope.f
    public void J3(@qd.l x1 x1Var, long j10, long j11, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f10, @qd.l i iVar, @qd.m i2 i2Var, int i10) {
        int i11 = (int) (j10 >> 32);
        int i12 = (int) (j10 & 4294967295L);
        this.f32392a.g().t(Float.intBitsToFloat(i11), Float.intBitsToFloat(i12), Float.intBitsToFloat((int) (j11 >> 32)) + Float.intBitsToFloat(i11), Float.intBitsToFloat((int) (j11 & 4294967295L)) + Float.intBitsToFloat(i12), z(this, x1Var, iVar, f10, i2Var, i10, 0, 32, null));
    }

    @Override // androidx.compose.ui.graphics.drawscope.f
    public void K1(@qd.l List<o0.g> list, int i10, @qd.l x1 x1Var, float f10, int i11, @qd.m e4 e4Var, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f11, @qd.m i2 i2Var, int i12) {
        z1 z1VarG = this.f32392a.g();
        o5.f32819b.getClass();
        z1VarG.g(i10, list, O(this, x1Var, f10, 4.0f, i11, o5.f32820c, e4Var, f11, i2Var, i12, 0, 512, null));
    }

    public final void P(@qd.l androidx.compose.ui.unit.e eVar, @qd.l x xVar, @qd.l z1 z1Var, long j10, @qd.l Function1<? super f, Unit> function1) {
        C0233a c0233a = this.f32392a;
        androidx.compose.ui.unit.e eVarA = c0233a.a();
        x xVarB = c0233a.b();
        z1 z1VarC = c0233a.c();
        long jD = c0233a.d();
        C0233a c0233a2 = this.f32392a;
        c0233a2.l(eVar);
        c0233a2.m(xVar);
        c0233a2.k(z1Var);
        c0233a2.n(j10);
        z1Var.I();
        function1.invoke(this);
        z1Var.x();
        C0233a c0233a3 = this.f32392a;
        c0233a3.l(eVarA);
        c0233a3.m(xVarB);
        c0233a3.k(z1VarC);
        c0233a3.n(jD);
    }

    @Override // androidx.compose.ui.graphics.drawscope.f
    public void P3(long j10, long j11, long j12, float f10, int i10, @qd.m e4 e4Var, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f11, @qd.m i2 i2Var, int i11) {
        z1 z1VarG = this.f32392a.g();
        o5.f32819b.getClass();
        z1VarG.D(j11, j12, L(this, j10, f10, 4.0f, i10, o5.f32820c, e4Var, f11, i2Var, i11, 0, 512, null));
    }

    @Override // androidx.compose.ui.graphics.drawscope.f
    public void Q3(@qd.l x1 x1Var, float f10, float f11, boolean z10, long j10, long j11, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f12, @qd.l i iVar, @qd.m i2 i2Var, int i10) {
        int i11 = (int) (j10 >> 32);
        int i12 = (int) (j10 & 4294967295L);
        this.f32392a.g().n(Float.intBitsToFloat(i11), Float.intBitsToFloat(i12), Float.intBitsToFloat((int) (j11 >> 32)) + Float.intBitsToFloat(i11), Float.intBitsToFloat((int) (j11 & 4294967295L)) + Float.intBitsToFloat(i12), f10, f11, z10, z(this, x1Var, iVar, f12, i2Var, i10, 0, 32, null));
    }

    @Override // androidx.compose.ui.graphics.drawscope.f
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Prefer usage of drawImage that consumes an optional FilterQuality parameter", replaceWith = @ReplaceWith(expression = "drawImage(image, srcOffset, srcSize, dstOffset, dstSize, alpha, style, colorFilter, blendMode, FilterQuality.Low)", imports = {"androidx.compose.ui.graphics.drawscope", "androidx.compose.ui.graphics.FilterQuality"}))
    public /* synthetic */ void R8(l3 l3Var, long j10, long j11, long j12, long j13, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f10, i iVar, i2 i2Var, int i10) {
        this.f32392a.g().h(l3Var, j10, j11, j12, j13, z(this, null, iVar, f10, i2Var, i10, 0, 32, null));
    }

    @qd.l
    public final C0233a S() {
        return this.f32392a;
    }

    @Override // androidx.compose.ui.graphics.drawscope.f
    public void T3(@qd.l d4 d4Var, long j10, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f10, @qd.l i iVar, @qd.m i2 i2Var, int i10) {
        this.f32392a.g().K(d4Var, o(this, j10, iVar, f10, i2Var, i10, 0, 32, null));
    }

    @Override // androidx.compose.ui.graphics.drawscope.f
    public void Ta(@qd.l x1 x1Var, float f10, long j10, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f11, @qd.l i iVar, @qd.m i2 i2Var, int i10) {
        this.f32392a.g().M(j10, f10, z(this, x1Var, iVar, f11, i2Var, i10, 0, 32, null));
    }

    @Override // androidx.compose.ui.graphics.drawscope.f
    public void Ua(@qd.l l3 l3Var, long j10, long j11, long j12, long j13, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f10, @qd.l i iVar, @qd.m i2 i2Var, int i10, int i11) {
        this.f32392a.g().h(l3Var, j10, j11, j12, j13, w(null, iVar, f10, i2Var, i10, i11));
    }

    @Override // androidx.compose.ui.unit.e
    public float a() {
        return this.f32392a.h().a();
    }

    @Override // androidx.compose.ui.graphics.drawscope.f
    public void fa(@qd.l x1 x1Var, long j10, long j11, long j12, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f10, @qd.l i iVar, @qd.m i2 i2Var, int i10) {
        int i11 = (int) (j10 >> 32);
        int i12 = (int) (j10 & 4294967295L);
        this.f32392a.g().P(Float.intBitsToFloat(i11), Float.intBitsToFloat(i12), Float.intBitsToFloat((int) (j11 >> 32)) + Float.intBitsToFloat(i11), Float.intBitsToFloat((int) (j11 & 4294967295L)) + Float.intBitsToFloat(i12), Float.intBitsToFloat((int) (j12 >> 32)), Float.intBitsToFloat((int) (j12 & 4294967295L)), z(this, x1Var, iVar, f10, i2Var, i10, 0, 32, null));
    }

    @Override // androidx.compose.ui.graphics.drawscope.f
    @qd.l
    public x getLayoutDirection() {
        return this.f32392a.i();
    }

    @Override // androidx.compose.ui.graphics.drawscope.f
    public void h2(@qd.l d4 d4Var, @qd.l x1 x1Var, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f10, @qd.l i iVar, @qd.m i2 i2Var, int i10) {
        this.f32392a.g().K(d4Var, z(this, x1Var, iVar, f10, i2Var, i10, 0, 32, null));
    }

    @Override // androidx.compose.ui.graphics.drawscope.f
    public void h4(long j10, float f10, long j11, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f11, @qd.l i iVar, @qd.m i2 i2Var, int i10) {
        this.f32392a.g().M(j11, f10, o(this, j10, iVar, f11, i2Var, i10, 0, 32, null));
    }

    @Override // androidx.compose.ui.graphics.drawscope.f
    @qd.l
    public d j5() {
        return this.f32393b;
    }

    @Override // androidx.compose.ui.graphics.drawscope.f
    public void k4(long j10, long j11, long j12, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f10, @qd.l i iVar, @qd.m i2 i2Var, int i10) {
        int i11 = (int) (j11 >> 32);
        int i12 = (int) (j11 & 4294967295L);
        this.f32392a.g().u(Float.intBitsToFloat(i11), Float.intBitsToFloat(i12), Float.intBitsToFloat((int) (j12 >> 32)) + Float.intBitsToFloat(i11), Float.intBitsToFloat((int) (j12 & 4294967295L)) + Float.intBitsToFloat(i12), o(this, j10, iVar, f10, i2Var, i10, 0, 32, null));
    }

    @Override // androidx.compose.ui.graphics.drawscope.f
    public void p8(long j10, long j11, long j12, long j13, @qd.l i iVar, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f10, @qd.m i2 i2Var, int i10) {
        int i11 = (int) (j11 >> 32);
        int i12 = (int) (j11 & 4294967295L);
        this.f32392a.g().P(Float.intBitsToFloat(i11), Float.intBitsToFloat(i12), Float.intBitsToFloat((int) (j12 >> 32)) + Float.intBitsToFloat(i11), Float.intBitsToFloat((int) (j12 & 4294967295L)) + Float.intBitsToFloat(i12), Float.intBitsToFloat((int) (j13 >> 32)), Float.intBitsToFloat((int) (j13 & 4294967295L)), o(this, j10, iVar, f10, i2Var, i10, 0, 32, null));
    }

    @Override // androidx.compose.ui.graphics.drawscope.f
    public void r9(long j10, long j11, long j12, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f10, @qd.l i iVar, @qd.m i2 i2Var, int i10) {
        int i11 = (int) (j11 >> 32);
        int i12 = (int) (j11 & 4294967295L);
        this.f32392a.g().t(Float.intBitsToFloat(i11), Float.intBitsToFloat(i12), Float.intBitsToFloat((int) (j12 >> 32)) + Float.intBitsToFloat(i11), Float.intBitsToFloat((int) (j12 & 4294967295L)) + Float.intBitsToFloat(i12), o(this, j10, iVar, f10, i2Var, i10, 0, 32, null));
    }

    @Override // androidx.compose.ui.graphics.drawscope.f
    public void ra(@qd.l x1 x1Var, long j10, long j11, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f10, @qd.l i iVar, @qd.m i2 i2Var, int i10) {
        int i11 = (int) (j10 >> 32);
        int i12 = (int) (j10 & 4294967295L);
        this.f32392a.g().u(Float.intBitsToFloat(i11), Float.intBitsToFloat(i12), Float.intBitsToFloat((int) (j11 >> 32)) + Float.intBitsToFloat(i11), Float.intBitsToFloat((int) (j11 & 4294967295L)) + Float.intBitsToFloat(i12), z(this, x1Var, iVar, f10, i2Var, i10, 0, 32, null));
    }

    @Override // androidx.compose.ui.unit.o
    public float s0() {
        return this.f32392a.h().s0();
    }

    @Override // androidx.compose.ui.graphics.drawscope.f
    public void u4(long j10, float f10, float f11, boolean z10, long j11, long j12, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f12, @qd.l i iVar, @qd.m i2 i2Var, int i10) {
        int i11 = (int) (j11 >> 32);
        int i12 = (int) (j11 & 4294967295L);
        this.f32392a.g().n(Float.intBitsToFloat(i11), Float.intBitsToFloat(i12), Float.intBitsToFloat((int) (j12 >> 32)) + Float.intBitsToFloat(i11), Float.intBitsToFloat((int) (j12 & 4294967295L)) + Float.intBitsToFloat(i12), f10, f11, z10, o(this, j10, iVar, f12, i2Var, i10, 0, 32, null));
    }

    @Override // androidx.compose.ui.graphics.drawscope.f
    public void x3(@qd.l l3 l3Var, long j10, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f10, @qd.l i iVar, @qd.m i2 i2Var, int i10) {
        this.f32392a.g().w(l3Var, j10, z(this, null, iVar, f10, i2Var, i10, 0, 32, null));
    }

    @Override // androidx.compose.ui.graphics.drawscope.f
    public void ya(@qd.l List<o0.g> list, int i10, long j10, float f10, int i11, @qd.m e4 e4Var, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f11, @qd.m i2 i2Var, int i12) {
        z1 z1VarG = this.f32392a.g();
        o5.f32819b.getClass();
        z1VarG.g(i10, list, L(this, j10, f10, 4.0f, i11, o5.f32820c, e4Var, f11, i2Var, i12, 0, 512, null));
    }
}