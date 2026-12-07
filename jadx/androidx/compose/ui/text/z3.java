package androidx.compose.ui.text;

import androidx.compose.runtime.a9;
import androidx.compose.ui.graphics.h5;
import androidx.compose.ui.text.f;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SpanStyle.kt */
/* JADX INFO: loaded from: classes2.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b:\b\u0007\u0018\u00002\u00020\u0001B¿\u0001\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0017\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b!\u0010\"B©\u0001\b\u0017\u0012\b\b\u0002\u0010#\u001a\u00020\u0017\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0017\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b!\u0010$Bµ\u0001\b\u0017\u0012\b\b\u0002\u0010#\u001a\u00020\u0017\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0017\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b!\u0010%BÁ\u0001\b\u0016\u0012\b\b\u0002\u0010#\u001a\u00020\u0017\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0017\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b!\u0010&BË\u0001\b\u0016\u0012\b\u0010(\u001a\u0004\u0018\u00010'\u0012\b\b\u0002\u0010*\u001a\u00020)\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0017\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b!\u0010+J\u001b\u0010-\u001a\u00020\u00002\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b-\u0010.J\u0018\u0010/\u001a\u00020\u00002\u0006\u0010,\u001a\u00020\u0000H\u0087\u0002¢\u0006\u0004\b/\u0010.J¯\u0001\u00100\u001a\u00020\u00002\b\b\u0002\u0010#\u001a\u00020\u00172\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u00042\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u00172\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0007¢\u0006\u0004\b0\u00101J»\u0001\u00102\u001a\u00020\u00002\b\b\u0002\u0010#\u001a\u00020\u00172\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u00042\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u00172\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0007¢\u0006\u0004\b2\u00103JÅ\u0001\u00104\u001a\u00020\u00002\b\b\u0002\u0010#\u001a\u00020\u00172\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u00042\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u00172\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b4\u00105JÏ\u0001\u00106\u001a\u00020\u00002\b\u0010(\u001a\u0004\u0018\u00010'2\b\b\u0002\u0010*\u001a\u00020)2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u00042\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u00172\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b6\u00107J\u001a\u0010:\u001a\u0002092\b\u0010,\u001a\u0004\u0018\u000108H\u0096\u0002¢\u0006\u0004\b:\u0010;J\u0017\u0010<\u001a\u0002092\u0006\u0010,\u001a\u00020\u0000H\u0000¢\u0006\u0004\b<\u0010=J\u0017\u0010>\u001a\u0002092\u0006\u0010,\u001a\u00020\u0000H\u0000¢\u0006\u0004\b>\u0010=J\u000f\u0010@\u001a\u00020?H\u0016¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020?H\u0000¢\u0006\u0004\bB\u0010AJ\u000f\u0010C\u001a\u00020\u000eH\u0016¢\u0006\u0004\bC\u0010DR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b2\u0010E\u001a\u0004\bF\u0010GR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010KR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b4\u0010L\u001a\u0004\bM\u0010NR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010RR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b0\u0010S\u001a\u0004\bT\u0010UR\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\bV\u0010W\u001a\u0004\bX\u0010YR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b6\u0010Z\u001a\u0004\b[\u0010DR\u0017\u0010\u0010\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\\\u0010I\u001a\u0004\b]\u0010KR\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b^\u0010_\u001a\u0004\b`\u0010aR\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\bb\u0010c\u001a\u0004\bd\u0010eR\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b`\u0010f\u001a\u0004\bg\u0010hR\u0017\u0010\u0018\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\bi\u0010I\u001a\u0004\bb\u0010KR\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006¢\u0006\f\n\u0004\bj\u0010k\u001a\u0004\bl\u0010mR\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006¢\u0006\f\n\u0004\bn\u0010o\u001a\u0004\bp\u0010qR\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006¢\u0006\f\n\u0004\bX\u0010r\u001a\u0004\bs\u0010tR\u0019\u0010 \u001a\u0004\u0018\u00010\u001f8\u0006¢\u0006\f\n\u0004\b[\u0010u\u001a\u0004\bn\u0010vR\u0011\u0010#\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\bj\u0010KR\u0013\u0010(\u001a\u0004\u0018\u00010'8F¢\u0006\u0006\u001a\u0004\bi\u0010wR\u0011\u0010*\u001a\u00020)8F¢\u0006\u0006\u001a\u0004\b^\u0010x¨\u0006y"}, d2 = {"Landroidx/compose/ui/text/z3;", "Landroidx/compose/ui/text/f$a;", "Landroidx/compose/ui/text/style/t;", "textForegroundStyle", "Landroidx/compose/ui/unit/a0;", "fontSize", "Landroidx/compose/ui/text/font/v0;", "fontWeight", "Landroidx/compose/ui/text/font/q0;", "fontStyle", "Landroidx/compose/ui/text/font/r0;", "fontSynthesis", "Landroidx/compose/ui/text/font/y;", "fontFamily", "", "fontFeatureSettings", "letterSpacing", "Landroidx/compose/ui/text/style/a;", "baselineShift", "Landroidx/compose/ui/text/style/u;", "textGeometricTransform", "La1/e;", "localeList", "Landroidx/compose/ui/graphics/h2;", "background", "Landroidx/compose/ui/text/style/n;", "textDecoration", "Landroidx/compose/ui/graphics/h5;", "shadow", "Landroidx/compose/ui/text/z0;", "platformStyle", "Landroidx/compose/ui/graphics/drawscope/i;", "drawStyle", "<init>", "(Landroidx/compose/ui/text/style/t;JLandroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/r0;Landroidx/compose/ui/text/font/y;Ljava/lang/String;JLandroidx/compose/ui/text/style/a;Landroidx/compose/ui/text/style/u;La1/e;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/h5;Landroidx/compose/ui/text/z0;Landroidx/compose/ui/graphics/drawscope/i;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "color", "(JJLandroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/r0;Landroidx/compose/ui/text/font/y;Ljava/lang/String;JLandroidx/compose/ui/text/style/a;Landroidx/compose/ui/text/style/u;La1/e;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/h5;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "(JJLandroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/r0;Landroidx/compose/ui/text/font/y;Ljava/lang/String;JLandroidx/compose/ui/text/style/a;Landroidx/compose/ui/text/style/u;La1/e;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/h5;Landroidx/compose/ui/text/z0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "(JJLandroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/r0;Landroidx/compose/ui/text/font/y;Ljava/lang/String;JLandroidx/compose/ui/text/style/a;Landroidx/compose/ui/text/style/u;La1/e;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/h5;Landroidx/compose/ui/text/z0;Landroidx/compose/ui/graphics/drawscope/i;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/graphics/x1;", "brush", "", "alpha", "(Landroidx/compose/ui/graphics/x1;FJLandroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/r0;Landroidx/compose/ui/text/font/y;Ljava/lang/String;JLandroidx/compose/ui/text/style/a;Landroidx/compose/ui/text/style/u;La1/e;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/h5;Landroidx/compose/ui/text/z0;Landroidx/compose/ui/graphics/drawscope/i;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "other", "E", "(Landroidx/compose/ui/text/z3;)Landroidx/compose/ui/text/z3;", "G", "e", "(JJLandroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/r0;Landroidx/compose/ui/text/font/y;Ljava/lang/String;JLandroidx/compose/ui/text/style/a;Landroidx/compose/ui/text/style/u;La1/e;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/h5;)Landroidx/compose/ui/text/z3;", "a", "(JJLandroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/r0;Landroidx/compose/ui/text/font/y;Ljava/lang/String;JLandroidx/compose/ui/text/style/a;Landroidx/compose/ui/text/style/u;La1/e;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/h5;Landroidx/compose/ui/text/z0;)Landroidx/compose/ui/text/z3;", "c", "(JJLandroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/r0;Landroidx/compose/ui/text/font/y;Ljava/lang/String;JLandroidx/compose/ui/text/style/a;Landroidx/compose/ui/text/style/u;La1/e;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/h5;Landroidx/compose/ui/text/z0;Landroidx/compose/ui/graphics/drawscope/i;)Landroidx/compose/ui/text/z3;", "g", "(Landroidx/compose/ui/graphics/x1;FJLandroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/r0;Landroidx/compose/ui/text/font/y;Ljava/lang/String;JLandroidx/compose/ui/text/style/a;Landroidx/compose/ui/text/style/u;La1/e;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/h5;Landroidx/compose/ui/text/z0;Landroidx/compose/ui/graphics/drawscope/i;)Landroidx/compose/ui/text/z3;", "", "", "equals", "(Ljava/lang/Object;)Z", "B", "(Landroidx/compose/ui/text/z3;)Z", "C", "", "hashCode", "()I", "D", "toString", "()Ljava/lang/String;", "Landroidx/compose/ui/text/style/t;", "z", "()Landroidx/compose/ui/text/style/t;", "b", "J", "q", "()J", "Landroidx/compose/ui/text/font/v0;", "t", "()Landroidx/compose/ui/text/font/v0;", "d", "Landroidx/compose/ui/text/font/q0;", "r", "()Landroidx/compose/ui/text/font/q0;", "Landroidx/compose/ui/text/font/r0;", "s", "()Landroidx/compose/ui/text/font/r0;", "f", "Landroidx/compose/ui/text/font/y;", "o", "()Landroidx/compose/ui/text/font/y;", "Ljava/lang/String;", "p", "h", "u", "i", "Landroidx/compose/ui/text/style/a;", "k", "()Landroidx/compose/ui/text/style/a;", "j", "Landroidx/compose/ui/text/style/u;", "A", "()Landroidx/compose/ui/text/style/u;", "La1/e;", "v", "()La1/e;", "l", "m", "Landroidx/compose/ui/text/style/n;", "y", "()Landroidx/compose/ui/text/style/n;", "n", "Landroidx/compose/ui/graphics/h5;", "x", "()Landroidx/compose/ui/graphics/h5;", "Landroidx/compose/ui/text/z0;", "w", "()Landroidx/compose/ui/text/z0;", "Landroidx/compose/ui/graphics/drawscope/i;", "()Landroidx/compose/ui/graphics/drawscope/i;", "()Landroidx/compose/ui/graphics/x1;", "()F", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class z3 implements f.a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f37174q = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.text.style.t f37175a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f37176b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private final androidx.compose.ui.text.font.v0 f37177c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private final androidx.compose.ui.text.font.q0 f37178d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private final androidx.compose.ui.text.font.r0 f37179e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.m
    private final androidx.compose.ui.text.font.y f37180f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.m
    private final String f37181g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final long f37182h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.m
    private final androidx.compose.ui.text.style.a f37183i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.m
    private final androidx.compose.ui.text.style.u f37184j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.m
    private final a1.e f37185k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final long f37186l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.m
    private final androidx.compose.ui.text.style.n f37187m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.m
    private final h5 f37188n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.m
    private final z0 f37189o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.m
    private final androidx.compose.ui.graphics.drawscope.i f37190p;

    public /* synthetic */ z3(long j10, long j11, androidx.compose.ui.text.font.v0 v0Var, androidx.compose.ui.text.font.q0 q0Var, androidx.compose.ui.text.font.r0 r0Var, androidx.compose.ui.text.font.y yVar, String str, long j12, androidx.compose.ui.text.style.a aVar, androidx.compose.ui.text.style.u uVar, a1.e eVar, long j13, androidx.compose.ui.text.style.n nVar, h5 h5Var, z0 z0Var, androidx.compose.ui.graphics.drawscope.i iVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, v0Var, q0Var, r0Var, yVar, str, j12, aVar, uVar, eVar, j13, nVar, h5Var, z0Var, iVar);
    }

    public static /* synthetic */ z3 F(z3 z3Var, z3 z3Var2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z3Var2 = null;
        }
        return z3Var.E(z3Var2);
    }

    public static z3 b(z3 z3Var, long j10, long j11, androidx.compose.ui.text.font.v0 v0Var, androidx.compose.ui.text.font.q0 q0Var, androidx.compose.ui.text.font.r0 r0Var, androidx.compose.ui.text.font.y yVar, String str, long j12, androidx.compose.ui.text.style.a aVar, androidx.compose.ui.text.style.u uVar, a1.e eVar, long j13, androidx.compose.ui.text.style.n nVar, h5 h5Var, z0 z0Var, int i10, Object obj) {
        return z3Var.a((i10 & 1) != 0 ? z3Var.f37175a.l() : j10, (i10 & 2) != 0 ? z3Var.f37176b : j11, (i10 & 4) != 0 ? z3Var.f37177c : v0Var, (i10 & 8) != 0 ? z3Var.f37178d : q0Var, (i10 & 16) != 0 ? z3Var.f37179e : r0Var, (i10 & 32) != 0 ? z3Var.f37180f : yVar, (i10 & 64) != 0 ? z3Var.f37181g : str, (i10 & 128) != 0 ? z3Var.f37182h : j12, (i10 & 256) != 0 ? z3Var.f37183i : aVar, (i10 & 512) != 0 ? z3Var.f37184j : uVar, (i10 & 1024) != 0 ? z3Var.f37185k : eVar, (i10 & 2048) != 0 ? z3Var.f37186l : j13, (i10 & 4096) != 0 ? z3Var.f37187m : nVar, (i10 & 8192) != 0 ? z3Var.f37188n : h5Var, (i10 & 16384) != 0 ? z3Var.f37189o : z0Var);
    }

    public static z3 d(z3 z3Var, long j10, long j11, androidx.compose.ui.text.font.v0 v0Var, androidx.compose.ui.text.font.q0 q0Var, androidx.compose.ui.text.font.r0 r0Var, androidx.compose.ui.text.font.y yVar, String str, long j12, androidx.compose.ui.text.style.a aVar, androidx.compose.ui.text.style.u uVar, a1.e eVar, long j13, androidx.compose.ui.text.style.n nVar, h5 h5Var, z0 z0Var, androidx.compose.ui.graphics.drawscope.i iVar, int i10, Object obj) {
        long jL = (i10 & 1) != 0 ? z3Var.f37175a.l() : j10;
        return z3Var.c(jL, (i10 & 2) != 0 ? z3Var.f37176b : j11, (i10 & 4) != 0 ? z3Var.f37177c : v0Var, (i10 & 8) != 0 ? z3Var.f37178d : q0Var, (i10 & 16) != 0 ? z3Var.f37179e : r0Var, (i10 & 32) != 0 ? z3Var.f37180f : yVar, (i10 & 64) != 0 ? z3Var.f37181g : str, (i10 & 128) != 0 ? z3Var.f37182h : j12, (i10 & 256) != 0 ? z3Var.f37183i : aVar, (i10 & 512) != 0 ? z3Var.f37184j : uVar, (i10 & 1024) != 0 ? z3Var.f37185k : eVar, (i10 & 2048) != 0 ? z3Var.f37186l : j13, (i10 & 4096) != 0 ? z3Var.f37187m : nVar, (i10 & 8192) != 0 ? z3Var.f37188n : h5Var, (i10 & 16384) != 0 ? z3Var.f37189o : z0Var, (i10 & 32768) != 0 ? z3Var.f37190p : iVar);
    }

    public static z3 f(z3 z3Var, long j10, long j11, androidx.compose.ui.text.font.v0 v0Var, androidx.compose.ui.text.font.q0 q0Var, androidx.compose.ui.text.font.r0 r0Var, androidx.compose.ui.text.font.y yVar, String str, long j12, androidx.compose.ui.text.style.a aVar, androidx.compose.ui.text.style.u uVar, a1.e eVar, long j13, androidx.compose.ui.text.style.n nVar, h5 h5Var, int i10, Object obj) {
        return z3Var.e((i10 & 1) != 0 ? z3Var.f37175a.l() : j10, (i10 & 2) != 0 ? z3Var.f37176b : j11, (i10 & 4) != 0 ? z3Var.f37177c : v0Var, (i10 & 8) != 0 ? z3Var.f37178d : q0Var, (i10 & 16) != 0 ? z3Var.f37179e : r0Var, (i10 & 32) != 0 ? z3Var.f37180f : yVar, (i10 & 64) != 0 ? z3Var.f37181g : str, (i10 & 128) != 0 ? z3Var.f37182h : j12, (i10 & 256) != 0 ? z3Var.f37183i : aVar, (i10 & 512) != 0 ? z3Var.f37184j : uVar, (i10 & 1024) != 0 ? z3Var.f37185k : eVar, (i10 & 2048) != 0 ? z3Var.f37186l : j13, (i10 & 4096) != 0 ? z3Var.f37187m : nVar, (i10 & 8192) != 0 ? z3Var.f37188n : h5Var);
    }

    public static z3 h(z3 z3Var, androidx.compose.ui.graphics.x1 x1Var, float f10, long j10, androidx.compose.ui.text.font.v0 v0Var, androidx.compose.ui.text.font.q0 q0Var, androidx.compose.ui.text.font.r0 r0Var, androidx.compose.ui.text.font.y yVar, String str, long j11, androidx.compose.ui.text.style.a aVar, androidx.compose.ui.text.style.u uVar, a1.e eVar, long j12, androidx.compose.ui.text.style.n nVar, h5 h5Var, z0 z0Var, androidx.compose.ui.graphics.drawscope.i iVar, int i10, Object obj) {
        androidx.compose.ui.graphics.drawscope.i iVar2;
        z0 z0Var2;
        long j13;
        long j14;
        androidx.compose.ui.text.style.n nVar2;
        androidx.compose.ui.text.font.v0 v0Var2;
        androidx.compose.ui.text.font.q0 q0Var2;
        androidx.compose.ui.text.font.r0 r0Var2;
        androidx.compose.ui.text.font.y yVar2;
        String str2;
        long j15;
        androidx.compose.ui.text.style.a aVar2;
        androidx.compose.ui.text.style.u uVar2;
        a1.e eVar2;
        h5 h5Var2;
        float alpha = (i10 & 2) != 0 ? z3Var.f37175a.getAlpha() : f10;
        long j16 = (i10 & 4) != 0 ? z3Var.f37176b : j10;
        androidx.compose.ui.text.font.v0 v0Var3 = (i10 & 8) != 0 ? z3Var.f37177c : v0Var;
        androidx.compose.ui.text.font.q0 q0Var3 = (i10 & 16) != 0 ? z3Var.f37178d : q0Var;
        androidx.compose.ui.text.font.r0 r0Var3 = (i10 & 32) != 0 ? z3Var.f37179e : r0Var;
        androidx.compose.ui.text.font.y yVar3 = (i10 & 64) != 0 ? z3Var.f37180f : yVar;
        String str3 = (i10 & 128) != 0 ? z3Var.f37181g : str;
        long j17 = (i10 & 256) != 0 ? z3Var.f37182h : j11;
        androidx.compose.ui.text.style.a aVar3 = (i10 & 512) != 0 ? z3Var.f37183i : aVar;
        androidx.compose.ui.text.style.u uVar3 = (i10 & 1024) != 0 ? z3Var.f37184j : uVar;
        a1.e eVar3 = (i10 & 2048) != 0 ? z3Var.f37185k : eVar;
        float f11 = alpha;
        long j18 = j16;
        long j19 = (i10 & 4096) != 0 ? z3Var.f37186l : j12;
        androidx.compose.ui.text.style.n nVar3 = (i10 & 8192) != 0 ? z3Var.f37187m : nVar;
        h5 h5Var3 = (i10 & 16384) != 0 ? z3Var.f37188n : h5Var;
        z0 z0Var3 = (i10 & 32768) != 0 ? z3Var.f37189o : z0Var;
        if ((i10 & 65536) != 0) {
            z0Var2 = z0Var3;
            iVar2 = z3Var.f37190p;
            j14 = j19;
            nVar2 = nVar3;
            v0Var2 = v0Var3;
            q0Var2 = q0Var3;
            r0Var2 = r0Var3;
            yVar2 = yVar3;
            str2 = str3;
            j15 = j17;
            aVar2 = aVar3;
            uVar2 = uVar3;
            eVar2 = eVar3;
            h5Var2 = h5Var3;
            j13 = j18;
        } else {
            iVar2 = iVar;
            z0Var2 = z0Var3;
            j13 = j18;
            j14 = j19;
            nVar2 = nVar3;
            v0Var2 = v0Var3;
            q0Var2 = q0Var3;
            r0Var2 = r0Var3;
            yVar2 = yVar3;
            str2 = str3;
            j15 = j17;
            aVar2 = aVar3;
            uVar2 = uVar3;
            eVar2 = eVar3;
            h5Var2 = h5Var3;
        }
        return z3Var.g(x1Var, f11, j13, v0Var2, q0Var2, r0Var2, yVar2, str2, j15, aVar2, uVar2, eVar2, j14, nVar2, h5Var2, z0Var2, iVar2);
    }

    @qd.m
    public final androidx.compose.ui.text.style.u A() {
        return this.f37184j;
    }

    public final boolean B(@qd.l z3 z3Var) {
        if (this == z3Var) {
            return true;
        }
        return androidx.compose.ui.unit.a0.j(this.f37176b, z3Var.f37176b) && Intrinsics.g(this.f37177c, z3Var.f37177c) && Intrinsics.g(this.f37178d, z3Var.f37178d) && Intrinsics.g(this.f37179e, z3Var.f37179e) && Intrinsics.g(this.f37180f, z3Var.f37180f) && Intrinsics.g(this.f37181g, z3Var.f37181g) && androidx.compose.ui.unit.a0.j(this.f37182h, z3Var.f37182h) && Intrinsics.g(this.f37183i, z3Var.f37183i) && Intrinsics.g(this.f37184j, z3Var.f37184j) && Intrinsics.g(this.f37185k, z3Var.f37185k) && androidx.compose.ui.graphics.h2.y(this.f37186l, z3Var.f37186l) && Intrinsics.g(this.f37189o, z3Var.f37189o);
    }

    public final boolean C(@qd.l z3 z3Var) {
        return Intrinsics.g(this.f37175a, z3Var.f37175a) && Intrinsics.g(this.f37187m, z3Var.f37187m) && Intrinsics.g(this.f37188n, z3Var.f37188n) && Intrinsics.g(this.f37190p, z3Var.f37190p);
    }

    public final int D() {
        int iO = androidx.compose.ui.unit.a0.o(this.f37176b) * 31;
        androidx.compose.ui.text.font.v0 v0Var = this.f37177c;
        int iHashCode = (iO + (v0Var != null ? v0Var.hashCode() : 0)) * 31;
        androidx.compose.ui.text.font.q0 q0Var = this.f37178d;
        int iHashCode2 = (iHashCode + (q0Var != null ? Integer.hashCode(q0Var.j()) : 0)) * 31;
        androidx.compose.ui.text.font.r0 r0Var = this.f37179e;
        int iHashCode3 = (iHashCode2 + (r0Var != null ? Integer.hashCode(r0Var.n()) : 0)) * 31;
        androidx.compose.ui.text.font.y yVar = this.f37180f;
        int iHashCode4 = (iHashCode3 + (yVar != null ? yVar.hashCode() : 0)) * 31;
        String str = this.f37181g;
        int iA = androidx.compose.foundation.h4.a(this.f37182h, (iHashCode4 + (str != null ? str.hashCode() : 0)) * 31, 31);
        androidx.compose.ui.text.style.a aVar = this.f37183i;
        int iHashCode5 = (iA + (aVar != null ? Float.hashCode(aVar.l()) : 0)) * 31;
        androidx.compose.ui.text.style.u uVar = this.f37184j;
        int iHashCode6 = (iHashCode5 + (uVar != null ? uVar.hashCode() : 0)) * 31;
        a1.e eVar = this.f37185k;
        int iK = (androidx.compose.ui.graphics.h2.K(this.f37186l) + ((iHashCode6 + (eVar != null ? eVar.hashCode() : 0)) * 31)) * 31;
        z0 z0Var = this.f37189o;
        return iK + (z0Var != null ? z0Var.hashCode() : 0);
    }

    @a9
    @qd.l
    public final z3 E(@qd.m z3 z3Var) {
        return z3Var == null ? this : b4.c(this, z3Var.f37175a.l(), z3Var.f37175a.u0(), z3Var.f37175a.getAlpha(), z3Var.f37176b, z3Var.f37177c, z3Var.f37178d, z3Var.f37179e, z3Var.f37180f, z3Var.f37181g, z3Var.f37182h, z3Var.f37183i, z3Var.f37184j, z3Var.f37185k, z3Var.f37186l, z3Var.f37187m, z3Var.f37188n, z3Var.f37189o, z3Var.f37190p);
    }

    @a9
    @qd.l
    public final z3 G(@qd.l z3 z3Var) {
        return E(z3Var);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "SpanStyle copy constructors that do not take new stable parameters like PlatformStyle, DrawStyle are deprecated. Please use the new stable copy constructor.")
    public final z3 a(long j10, long j11, androidx.compose.ui.text.font.v0 v0Var, androidx.compose.ui.text.font.q0 q0Var, androidx.compose.ui.text.font.r0 r0Var, androidx.compose.ui.text.font.y yVar, String str, long j12, androidx.compose.ui.text.style.a aVar, androidx.compose.ui.text.style.u uVar, a1.e eVar, long j13, androidx.compose.ui.text.style.n nVar, h5 h5Var, z0 z0Var) {
        return new z3(androidx.compose.ui.graphics.h2.y(j10, this.f37175a.l()) ? this.f37175a : androidx.compose.ui.text.style.t.f37072a.b(j10), j11, v0Var, q0Var, r0Var, yVar, str, j12, aVar, uVar, eVar, j13, nVar, h5Var, z0Var, (androidx.compose.ui.graphics.drawscope.i) null, 32768, (DefaultConstructorMarker) null);
    }

    @qd.l
    public final z3 c(long j10, long j11, @qd.m androidx.compose.ui.text.font.v0 v0Var, @qd.m androidx.compose.ui.text.font.q0 q0Var, @qd.m androidx.compose.ui.text.font.r0 r0Var, @qd.m androidx.compose.ui.text.font.y yVar, @qd.m String str, long j12, @qd.m androidx.compose.ui.text.style.a aVar, @qd.m androidx.compose.ui.text.style.u uVar, @qd.m a1.e eVar, long j13, @qd.m androidx.compose.ui.text.style.n nVar, @qd.m h5 h5Var, @qd.m z0 z0Var, @qd.m androidx.compose.ui.graphics.drawscope.i iVar) {
        return new z3(androidx.compose.ui.graphics.h2.y(j10, this.f37175a.l()) ? this.f37175a : androidx.compose.ui.text.style.t.f37072a.b(j10), j11, v0Var, q0Var, r0Var, yVar, str, j12, aVar, uVar, eVar, j13, nVar, h5Var, z0Var, iVar);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "SpanStyle copy constructors that do not take new stable parameters like PlatformStyle, DrawStyle are deprecated. Please use the new stable copy constructor.")
    public final z3 e(long j10, long j11, androidx.compose.ui.text.font.v0 v0Var, androidx.compose.ui.text.font.q0 q0Var, androidx.compose.ui.text.font.r0 r0Var, androidx.compose.ui.text.font.y yVar, String str, long j12, androidx.compose.ui.text.style.a aVar, androidx.compose.ui.text.style.u uVar, a1.e eVar, long j13, androidx.compose.ui.text.style.n nVar, h5 h5Var) {
        return new z3(androidx.compose.ui.graphics.h2.y(j10, this.f37175a.l()) ? this.f37175a : androidx.compose.ui.text.style.t.f37072a.b(j10), j11, v0Var, q0Var, r0Var, yVar, str, j12, aVar, uVar, eVar, j13, nVar, h5Var, this.f37189o, this.f37190p);
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z3)) {
            return false;
        }
        z3 z3Var = (z3) obj;
        return B(z3Var) && C(z3Var);
    }

    @qd.l
    public final z3 g(@qd.m androidx.compose.ui.graphics.x1 x1Var, float f10, long j10, @qd.m androidx.compose.ui.text.font.v0 v0Var, @qd.m androidx.compose.ui.text.font.q0 q0Var, @qd.m androidx.compose.ui.text.font.r0 r0Var, @qd.m androidx.compose.ui.text.font.y yVar, @qd.m String str, long j11, @qd.m androidx.compose.ui.text.style.a aVar, @qd.m androidx.compose.ui.text.style.u uVar, @qd.m a1.e eVar, long j12, @qd.m androidx.compose.ui.text.style.n nVar, @qd.m h5 h5Var, @qd.m z0 z0Var, @qd.m androidx.compose.ui.graphics.drawscope.i iVar) {
        return new z3(androidx.compose.ui.text.style.t.f37072a.a(x1Var, f10), j10, v0Var, q0Var, r0Var, yVar, str, j11, aVar, uVar, eVar, j12, nVar, h5Var, z0Var, iVar);
    }

    public int hashCode() {
        int iK = androidx.compose.ui.graphics.h2.K(this.f37175a.l()) * 31;
        androidx.compose.ui.graphics.x1 x1VarU0 = this.f37175a.u0();
        int iO = (androidx.compose.ui.unit.a0.o(this.f37176b) + ((Float.hashCode(this.f37175a.getAlpha()) + ((iK + (x1VarU0 != null ? x1VarU0.hashCode() : 0)) * 31)) * 31)) * 31;
        androidx.compose.ui.text.font.v0 v0Var = this.f37177c;
        int iHashCode = (iO + (v0Var != null ? v0Var.hashCode() : 0)) * 31;
        androidx.compose.ui.text.font.q0 q0Var = this.f37178d;
        int iHashCode2 = (iHashCode + (q0Var != null ? Integer.hashCode(q0Var.j()) : 0)) * 31;
        androidx.compose.ui.text.font.r0 r0Var = this.f37179e;
        int iHashCode3 = (iHashCode2 + (r0Var != null ? Integer.hashCode(r0Var.n()) : 0)) * 31;
        androidx.compose.ui.text.font.y yVar = this.f37180f;
        int iHashCode4 = (iHashCode3 + (yVar != null ? yVar.hashCode() : 0)) * 31;
        String str = this.f37181g;
        int iA = androidx.compose.foundation.h4.a(this.f37182h, (iHashCode4 + (str != null ? str.hashCode() : 0)) * 31, 31);
        androidx.compose.ui.text.style.a aVar = this.f37183i;
        int iHashCode5 = (iA + (aVar != null ? Float.hashCode(aVar.l()) : 0)) * 31;
        androidx.compose.ui.text.style.u uVar = this.f37184j;
        int iHashCode6 = (iHashCode5 + (uVar != null ? uVar.hashCode() : 0)) * 31;
        a1.e eVar = this.f37185k;
        int iA2 = androidx.compose.foundation.h4.a(this.f37186l, (iHashCode6 + (eVar != null ? eVar.hashCode() : 0)) * 31, 31);
        androidx.compose.ui.text.style.n nVar = this.f37187m;
        int iHashCode7 = (iA2 + (nVar != null ? nVar.hashCode() : 0)) * 31;
        h5 h5Var = this.f37188n;
        int iHashCode8 = (iHashCode7 + (h5Var != null ? h5Var.hashCode() : 0)) * 31;
        z0 z0Var = this.f37189o;
        int iHashCode9 = (iHashCode8 + (z0Var != null ? z0Var.hashCode() : 0)) * 31;
        androidx.compose.ui.graphics.drawscope.i iVar = this.f37190p;
        return iHashCode9 + (iVar != null ? iVar.hashCode() : 0);
    }

    public final float i() {
        return this.f37175a.getAlpha();
    }

    public final long j() {
        return this.f37186l;
    }

    @qd.m
    public final androidx.compose.ui.text.style.a k() {
        return this.f37183i;
    }

    @qd.m
    public final androidx.compose.ui.graphics.x1 l() {
        return this.f37175a.u0();
    }

    public final long m() {
        return this.f37175a.l();
    }

    @qd.m
    public final androidx.compose.ui.graphics.drawscope.i n() {
        return this.f37190p;
    }

    @qd.m
    public final androidx.compose.ui.text.font.y o() {
        return this.f37180f;
    }

    @qd.m
    public final String p() {
        return this.f37181g;
    }

    public final long q() {
        return this.f37176b;
    }

    @qd.m
    public final androidx.compose.ui.text.font.q0 r() {
        return this.f37178d;
    }

    @qd.m
    public final androidx.compose.ui.text.font.r0 s() {
        return this.f37179e;
    }

    @qd.m
    public final androidx.compose.ui.text.font.v0 t() {
        return this.f37177c;
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("SpanStyle(color=");
        sb2.append((Object) androidx.compose.ui.graphics.h2.L(this.f37175a.l()));
        sb2.append(", brush=");
        sb2.append(this.f37175a.u0());
        sb2.append(", alpha=");
        sb2.append(this.f37175a.getAlpha());
        sb2.append(", fontSize=");
        sb2.append((Object) androidx.compose.ui.unit.a0.u(this.f37176b));
        sb2.append(", fontWeight=");
        sb2.append(this.f37177c);
        sb2.append(", fontStyle=");
        sb2.append(this.f37178d);
        sb2.append(", fontSynthesis=");
        sb2.append(this.f37179e);
        sb2.append(", fontFamily=");
        sb2.append(this.f37180f);
        sb2.append(", fontFeatureSettings=");
        sb2.append(this.f37181g);
        sb2.append(", letterSpacing=");
        sb2.append((Object) androidx.compose.ui.unit.a0.u(this.f37182h));
        sb2.append(", baselineShift=");
        sb2.append(this.f37183i);
        sb2.append(", textGeometricTransform=");
        sb2.append(this.f37184j);
        sb2.append(", localeList=");
        sb2.append(this.f37185k);
        sb2.append(", background=");
        androidx.compose.animation.c1.a(this.f37186l, sb2, ", textDecoration=");
        sb2.append(this.f37187m);
        sb2.append(", shadow=");
        sb2.append(this.f37188n);
        sb2.append(", platformStyle=");
        sb2.append(this.f37189o);
        sb2.append(", drawStyle=");
        sb2.append(this.f37190p);
        sb2.append(')');
        return sb2.toString();
    }

    public final long u() {
        return this.f37182h;
    }

    @qd.m
    public final a1.e v() {
        return this.f37185k;
    }

    @qd.m
    public final z0 w() {
        return this.f37189o;
    }

    @qd.m
    public final h5 x() {
        return this.f37188n;
    }

    @qd.m
    public final androidx.compose.ui.text.style.n y() {
        return this.f37187m;
    }

    @qd.l
    public final androidx.compose.ui.text.style.t z() {
        return this.f37175a;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "SpanStyle constructors that do not take new stable parameters like PlatformStyle, DrawStyle are deprecated. Please use the new stable constructor.")
    public /* synthetic */ z3(long j10, long j11, androidx.compose.ui.text.font.v0 v0Var, androidx.compose.ui.text.font.q0 q0Var, androidx.compose.ui.text.font.r0 r0Var, androidx.compose.ui.text.font.y yVar, String str, long j12, androidx.compose.ui.text.style.a aVar, androidx.compose.ui.text.style.u uVar, a1.e eVar, long j13, androidx.compose.ui.text.style.n nVar, h5 h5Var, z0 z0Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, v0Var, q0Var, r0Var, yVar, str, j12, aVar, uVar, eVar, j13, nVar, h5Var, z0Var);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "SpanStyle constructors that do not take new stable parameters like PlatformStyle, DrawStyle are deprecated. Please use the new stable constructor.")
    public /* synthetic */ z3(long j10, long j11, androidx.compose.ui.text.font.v0 v0Var, androidx.compose.ui.text.font.q0 q0Var, androidx.compose.ui.text.font.r0 r0Var, androidx.compose.ui.text.font.y yVar, String str, long j12, androidx.compose.ui.text.style.a aVar, androidx.compose.ui.text.style.u uVar, a1.e eVar, long j13, androidx.compose.ui.text.style.n nVar, h5 h5Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, v0Var, q0Var, r0Var, yVar, str, j12, aVar, uVar, eVar, j13, nVar, h5Var);
    }

    public /* synthetic */ z3(androidx.compose.ui.graphics.x1 x1Var, float f10, long j10, androidx.compose.ui.text.font.v0 v0Var, androidx.compose.ui.text.font.q0 q0Var, androidx.compose.ui.text.font.r0 r0Var, androidx.compose.ui.text.font.y yVar, String str, long j11, androidx.compose.ui.text.style.a aVar, androidx.compose.ui.text.style.u uVar, a1.e eVar, long j12, androidx.compose.ui.text.style.n nVar, h5 h5Var, z0 z0Var, androidx.compose.ui.graphics.drawscope.i iVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(x1Var, f10, j10, v0Var, q0Var, r0Var, yVar, str, j11, aVar, uVar, eVar, j12, nVar, h5Var, z0Var, iVar);
    }

    public /* synthetic */ z3(androidx.compose.ui.text.style.t tVar, long j10, androidx.compose.ui.text.font.v0 v0Var, androidx.compose.ui.text.font.q0 q0Var, androidx.compose.ui.text.font.r0 r0Var, androidx.compose.ui.text.font.y yVar, String str, long j11, androidx.compose.ui.text.style.a aVar, androidx.compose.ui.text.style.u uVar, a1.e eVar, long j12, androidx.compose.ui.text.style.n nVar, h5 h5Var, z0 z0Var, androidx.compose.ui.graphics.drawscope.i iVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(tVar, j10, v0Var, q0Var, r0Var, yVar, str, j11, aVar, uVar, eVar, j12, nVar, h5Var, z0Var, iVar);
    }

    private z3(androidx.compose.ui.text.style.t tVar, long j10, androidx.compose.ui.text.font.v0 v0Var, androidx.compose.ui.text.font.q0 q0Var, androidx.compose.ui.text.font.r0 r0Var, androidx.compose.ui.text.font.y yVar, String str, long j11, androidx.compose.ui.text.style.a aVar, androidx.compose.ui.text.style.u uVar, a1.e eVar, long j12, androidx.compose.ui.text.style.n nVar, h5 h5Var, z0 z0Var, androidx.compose.ui.graphics.drawscope.i iVar) {
        this.f37175a = tVar;
        this.f37176b = j10;
        this.f37177c = v0Var;
        this.f37178d = q0Var;
        this.f37179e = r0Var;
        this.f37180f = yVar;
        this.f37181g = str;
        this.f37182h = j11;
        this.f37183i = aVar;
        this.f37184j = uVar;
        this.f37185k = eVar;
        this.f37186l = j12;
        this.f37187m = nVar;
        this.f37188n = h5Var;
        this.f37189o = z0Var;
        this.f37190p = iVar;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public z3(androidx.compose.ui.text.style.t tVar, long j10, androidx.compose.ui.text.font.v0 v0Var, androidx.compose.ui.text.font.q0 q0Var, androidx.compose.ui.text.font.r0 r0Var, androidx.compose.ui.text.font.y yVar, String str, long j11, androidx.compose.ui.text.style.a aVar, androidx.compose.ui.text.style.u uVar, a1.e eVar, long j12, androidx.compose.ui.text.style.n nVar, h5 h5Var, z0 z0Var, androidx.compose.ui.graphics.drawscope.i iVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        long j13;
        long j14;
        long j15;
        if ((i10 & 2) != 0) {
            androidx.compose.ui.unit.a0.f37194b.getClass();
            j13 = androidx.compose.ui.unit.a0.f37196d;
        } else {
            j13 = j10;
        }
        androidx.compose.ui.text.font.v0 v0Var2 = (i10 & 4) != 0 ? null : v0Var;
        androidx.compose.ui.text.font.q0 q0Var2 = (i10 & 8) != 0 ? null : q0Var;
        androidx.compose.ui.text.font.r0 r0Var2 = (i10 & 16) != 0 ? null : r0Var;
        androidx.compose.ui.text.font.y yVar2 = (i10 & 32) != 0 ? null : yVar;
        String str2 = (i10 & 64) != 0 ? null : str;
        if ((i10 & 128) != 0) {
            androidx.compose.ui.unit.a0.f37194b.getClass();
            j14 = androidx.compose.ui.unit.a0.f37196d;
        } else {
            j14 = j11;
        }
        androidx.compose.ui.text.style.a aVar2 = (i10 & 256) != 0 ? null : aVar;
        androidx.compose.ui.text.style.u uVar2 = (i10 & 512) != 0 ? null : uVar;
        a1.e eVar2 = (i10 & 1024) != 0 ? null : eVar;
        if ((i10 & 2048) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j15 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j15 = j12;
        }
        this(tVar, j13, v0Var2, q0Var2, r0Var2, yVar2, str2, j14, aVar2, uVar2, eVar2, j15, (i10 & 4096) != 0 ? null : nVar, (i10 & 8192) != 0 ? null : h5Var, (i10 & 16384) != 0 ? null : z0Var, (i10 & 32768) != 0 ? null : iVar);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public z3(long j10, long j11, androidx.compose.ui.text.font.v0 v0Var, androidx.compose.ui.text.font.q0 q0Var, androidx.compose.ui.text.font.r0 r0Var, androidx.compose.ui.text.font.y yVar, String str, long j12, androidx.compose.ui.text.style.a aVar, androidx.compose.ui.text.style.u uVar, a1.e eVar, long j13, androidx.compose.ui.text.style.n nVar, h5 h5Var, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        long j14;
        long j15;
        long j16;
        long j17;
        if ((i10 & 1) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j14 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j14 = j10;
        }
        if ((i10 & 2) != 0) {
            androidx.compose.ui.unit.a0.f37194b.getClass();
            j15 = androidx.compose.ui.unit.a0.f37196d;
        } else {
            j15 = j11;
        }
        androidx.compose.ui.text.font.v0 v0Var2 = (i10 & 4) != 0 ? null : v0Var;
        androidx.compose.ui.text.font.q0 q0Var2 = (i10 & 8) != 0 ? null : q0Var;
        androidx.compose.ui.text.font.r0 r0Var2 = (i10 & 16) != 0 ? null : r0Var;
        androidx.compose.ui.text.font.y yVar2 = (i10 & 32) != 0 ? null : yVar;
        String str2 = (i10 & 64) != 0 ? null : str;
        if ((i10 & 128) != 0) {
            androidx.compose.ui.unit.a0.f37194b.getClass();
            j16 = androidx.compose.ui.unit.a0.f37196d;
        } else {
            j16 = j12;
        }
        androidx.compose.ui.text.style.a aVar2 = (i10 & 256) != 0 ? null : aVar;
        androidx.compose.ui.text.style.u uVar2 = (i10 & 512) != 0 ? null : uVar;
        a1.e eVar2 = (i10 & 1024) != 0 ? null : eVar;
        if ((i10 & 2048) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j17 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j17 = j13;
        }
        this(j14, j15, v0Var2, q0Var2, r0Var2, yVar2, str2, j16, aVar2, uVar2, eVar2, j17, (i10 & 4096) != 0 ? null : nVar, (i10 & 8192) != 0 ? null : h5Var);
    }

    private z3(long j10, long j11, androidx.compose.ui.text.font.v0 v0Var, androidx.compose.ui.text.font.q0 q0Var, androidx.compose.ui.text.font.r0 r0Var, androidx.compose.ui.text.font.y yVar, String str, long j12, androidx.compose.ui.text.style.a aVar, androidx.compose.ui.text.style.u uVar, a1.e eVar, long j13, androidx.compose.ui.text.style.n nVar, h5 h5Var) {
        this(androidx.compose.ui.text.style.t.f37072a.b(j10), j11, v0Var, q0Var, r0Var, yVar, str, j12, aVar, uVar, eVar, j13, nVar, h5Var, (z0) null, (androidx.compose.ui.graphics.drawscope.i) null, 32768, (DefaultConstructorMarker) null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public z3(long j10, long j11, androidx.compose.ui.text.font.v0 v0Var, androidx.compose.ui.text.font.q0 q0Var, androidx.compose.ui.text.font.r0 r0Var, androidx.compose.ui.text.font.y yVar, String str, long j12, androidx.compose.ui.text.style.a aVar, androidx.compose.ui.text.style.u uVar, a1.e eVar, long j13, androidx.compose.ui.text.style.n nVar, h5 h5Var, z0 z0Var, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        long j14;
        long j15;
        long j16;
        long j17;
        if ((i10 & 1) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j14 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j14 = j10;
        }
        if ((i10 & 2) != 0) {
            androidx.compose.ui.unit.a0.f37194b.getClass();
            j15 = androidx.compose.ui.unit.a0.f37196d;
        } else {
            j15 = j11;
        }
        androidx.compose.ui.text.font.v0 v0Var2 = (i10 & 4) != 0 ? null : v0Var;
        androidx.compose.ui.text.font.q0 q0Var2 = (i10 & 8) != 0 ? null : q0Var;
        androidx.compose.ui.text.font.r0 r0Var2 = (i10 & 16) != 0 ? null : r0Var;
        androidx.compose.ui.text.font.y yVar2 = (i10 & 32) != 0 ? null : yVar;
        String str2 = (i10 & 64) != 0 ? null : str;
        if ((i10 & 128) != 0) {
            androidx.compose.ui.unit.a0.f37194b.getClass();
            j16 = androidx.compose.ui.unit.a0.f37196d;
        } else {
            j16 = j12;
        }
        androidx.compose.ui.text.style.a aVar2 = (i10 & 256) != 0 ? null : aVar;
        androidx.compose.ui.text.style.u uVar2 = (i10 & 512) != 0 ? null : uVar;
        a1.e eVar2 = (i10 & 1024) != 0 ? null : eVar;
        if ((i10 & 2048) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j17 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j17 = j13;
        }
        this(j14, j15, v0Var2, q0Var2, r0Var2, yVar2, str2, j16, aVar2, uVar2, eVar2, j17, (i10 & 4096) != 0 ? null : nVar, (i10 & 8192) != 0 ? null : h5Var, (i10 & 16384) != 0 ? null : z0Var);
    }

    private z3(long j10, long j11, androidx.compose.ui.text.font.v0 v0Var, androidx.compose.ui.text.font.q0 q0Var, androidx.compose.ui.text.font.r0 r0Var, androidx.compose.ui.text.font.y yVar, String str, long j12, androidx.compose.ui.text.style.a aVar, androidx.compose.ui.text.style.u uVar, a1.e eVar, long j13, androidx.compose.ui.text.style.n nVar, h5 h5Var, z0 z0Var) {
        this(androidx.compose.ui.text.style.t.f37072a.b(j10), j11, v0Var, q0Var, r0Var, yVar, str, j12, aVar, uVar, eVar, j13, nVar, h5Var, z0Var, (androidx.compose.ui.graphics.drawscope.i) null, 32768, (DefaultConstructorMarker) null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public z3(long j10, long j11, androidx.compose.ui.text.font.v0 v0Var, androidx.compose.ui.text.font.q0 q0Var, androidx.compose.ui.text.font.r0 r0Var, androidx.compose.ui.text.font.y yVar, String str, long j12, androidx.compose.ui.text.style.a aVar, androidx.compose.ui.text.style.u uVar, a1.e eVar, long j13, androidx.compose.ui.text.style.n nVar, h5 h5Var, z0 z0Var, androidx.compose.ui.graphics.drawscope.i iVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        long j14;
        long j15;
        long j16;
        long j17;
        if ((i10 & 1) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j14 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j14 = j10;
        }
        if ((i10 & 2) != 0) {
            androidx.compose.ui.unit.a0.f37194b.getClass();
            j15 = androidx.compose.ui.unit.a0.f37196d;
        } else {
            j15 = j11;
        }
        androidx.compose.ui.text.font.v0 v0Var2 = (i10 & 4) != 0 ? null : v0Var;
        androidx.compose.ui.text.font.q0 q0Var2 = (i10 & 8) != 0 ? null : q0Var;
        androidx.compose.ui.text.font.r0 r0Var2 = (i10 & 16) != 0 ? null : r0Var;
        androidx.compose.ui.text.font.y yVar2 = (i10 & 32) != 0 ? null : yVar;
        String str2 = (i10 & 64) != 0 ? null : str;
        if ((i10 & 128) != 0) {
            androidx.compose.ui.unit.a0.f37194b.getClass();
            j16 = androidx.compose.ui.unit.a0.f37196d;
        } else {
            j16 = j12;
        }
        androidx.compose.ui.text.style.a aVar2 = (i10 & 256) != 0 ? null : aVar;
        androidx.compose.ui.text.style.u uVar2 = (i10 & 512) != 0 ? null : uVar;
        a1.e eVar2 = (i10 & 1024) != 0 ? null : eVar;
        if ((i10 & 2048) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j17 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j17 = j13;
        }
        this(j14, j15, v0Var2, q0Var2, r0Var2, yVar2, str2, j16, aVar2, uVar2, eVar2, j17, (i10 & 4096) != 0 ? null : nVar, (i10 & 8192) != 0 ? null : h5Var, (i10 & 16384) != 0 ? null : z0Var, (i10 & 32768) != 0 ? null : iVar);
    }

    private z3(long j10, long j11, androidx.compose.ui.text.font.v0 v0Var, androidx.compose.ui.text.font.q0 q0Var, androidx.compose.ui.text.font.r0 r0Var, androidx.compose.ui.text.font.y yVar, String str, long j12, androidx.compose.ui.text.style.a aVar, androidx.compose.ui.text.style.u uVar, a1.e eVar, long j13, androidx.compose.ui.text.style.n nVar, h5 h5Var, z0 z0Var, androidx.compose.ui.graphics.drawscope.i iVar) {
        this(androidx.compose.ui.text.style.t.f37072a.b(j10), j11, v0Var, q0Var, r0Var, yVar, str, j12, aVar, uVar, eVar, j13, nVar, h5Var, z0Var, iVar);
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public z3(androidx.compose.ui.graphics.x1 r20, float r21, long r22, androidx.compose.ui.text.font.v0 r24, androidx.compose.ui.text.font.q0 r25, androidx.compose.ui.text.font.r0 r26, androidx.compose.ui.text.font.y r27, java.lang.String r28, long r29, androidx.compose.ui.text.style.a r31, androidx.compose.ui.text.style.u r32, a1.e r33, long r34, androidx.compose.ui.text.style.n r36, androidx.compose.ui.graphics.h5 r37, androidx.compose.ui.text.z0 r38, androidx.compose.ui.graphics.drawscope.i r39, int r40, kotlin.jvm.internal.DefaultConstructorMarker r41) {
        /*
            Method dump skipped, instruction units count: 234
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.text.z3.<init>(androidx.compose.ui.graphics.x1, float, long, androidx.compose.ui.text.font.v0, androidx.compose.ui.text.font.q0, androidx.compose.ui.text.font.r0, androidx.compose.ui.text.font.y, java.lang.String, long, androidx.compose.ui.text.style.a, androidx.compose.ui.text.style.u, a1.e, long, androidx.compose.ui.text.style.n, androidx.compose.ui.graphics.h5, androidx.compose.ui.text.z0, androidx.compose.ui.graphics.drawscope.i, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    private z3(androidx.compose.ui.graphics.x1 x1Var, float f10, long j10, androidx.compose.ui.text.font.v0 v0Var, androidx.compose.ui.text.font.q0 q0Var, androidx.compose.ui.text.font.r0 r0Var, androidx.compose.ui.text.font.y yVar, String str, long j11, androidx.compose.ui.text.style.a aVar, androidx.compose.ui.text.style.u uVar, a1.e eVar, long j12, androidx.compose.ui.text.style.n nVar, h5 h5Var, z0 z0Var, androidx.compose.ui.graphics.drawscope.i iVar) {
        this(androidx.compose.ui.text.style.t.f37072a.a(x1Var, f10), j10, v0Var, q0Var, r0Var, yVar, str, j11, aVar, uVar, eVar, j12, nVar, h5Var, z0Var, iVar);
    }
}