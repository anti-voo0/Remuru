.class public interface abstract Landroidx/compose/ui/graphics/drawscope/f;
.super Ljava/lang/Object;
.source "DrawScope.kt"

# interfaces
.implements Landroidx/compose/ui/unit/e;


# annotations
.annotation runtime Landroidx/compose/ui/graphics/drawscope/h;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/ui/graphics/drawscope/f$a;,
        Landroidx/compose/ui/graphics/drawscope/f$b;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nDrawScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScope\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 5 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 7 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n*L\n1#1,1008:1\n30#2:1009\n30#2:1011\n80#3:1010\n80#3:1012\n60#3:1014\n70#3:1018\n53#3,3:1021\n57#4:1013\n61#4:1017\n23#5:1015\n65#6:1016\n69#6:1019\n33#7:1020\n*S KotlinDebug\n*F\n+ 1 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScope\n*L\n521#1:1009\n558#1:1011\n521#1:1010\n558#1:1012\n920#1:1014\n920#1:1018\n920#1:1021,3\n920#1:1013\n920#1:1017\n920#1:1015\n920#1:1016\n920#1:1019\n920#1:1020\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00b8\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u000f\n\u0002\u0010\u000b\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008g\u0018\u0000 j2\u00020\u0001:\u0001kJ\u001b\u0010\u0005\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0002\u00a2\u0006\u0004\u0008\u0005\u0010\u0006Jg\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0008\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u000c\u001a\u00020\u000b2\u0008\u0008\u0002\u0010\u000e\u001a\u00020\r2\n\u0008\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0008\u0008\u0003\u0010\u0011\u001a\u00020\u000b2\n\u0008\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0008\u0008\u0002\u0010\u0015\u001a\u00020\u0014H&\u00a2\u0006\u0004\u0008\u0017\u0010\u0018Jg\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u000c\u001a\u00020\u000b2\u0008\u0008\u0002\u0010\u000e\u001a\u00020\r2\n\u0008\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0008\u0008\u0003\u0010\u0011\u001a\u00020\u000b2\n\u0008\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0008\u0008\u0002\u0010\u0015\u001a\u00020\u0014H&\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJU\u0010!\u001a\u00020\u00162\u0006\u0010\u0008\u001a\u00020\u00072\u0008\u0008\u0002\u0010\u001d\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u001e\u001a\u00020\u00022\u0008\u0008\u0003\u0010\u0011\u001a\u00020\u000b2\u0008\u0008\u0002\u0010 \u001a\u00020\u001f2\n\u0008\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0008\u0008\u0002\u0010\u0015\u001a\u00020\u0014H&\u00a2\u0006\u0004\u0008!\u0010\"JU\u0010#\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u00192\u0008\u0008\u0002\u0010\u001d\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u001e\u001a\u00020\u00022\u0008\u0008\u0003\u0010\u0011\u001a\u00020\u000b2\u0008\u0008\u0002\u0010 \u001a\u00020\u001f2\n\u0008\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0008\u0008\u0002\u0010\u0015\u001a\u00020\u0014H&\u00a2\u0006\u0004\u0008#\u0010$JK\u0010\'\u001a\u00020\u00162\u0006\u0010&\u001a\u00020%2\u0008\u0008\u0002\u0010\u001d\u001a\u00020\u00032\u0008\u0008\u0003\u0010\u0011\u001a\u00020\u000b2\u0008\u0008\u0002\u0010 \u001a\u00020\u001f2\n\u0008\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0008\u0008\u0002\u0010\u0015\u001a\u00020\u0014H&\u00a2\u0006\u0004\u0008\'\u0010(Ji\u0010/\u001a\u00020\u00162\u0006\u0010&\u001a\u00020%2\u0008\u0008\u0002\u0010*\u001a\u00020)2\u0008\u0008\u0002\u0010,\u001a\u00020+2\u0008\u0008\u0002\u0010-\u001a\u00020)2\u0008\u0008\u0002\u0010.\u001a\u00020+2\u0008\u0008\u0003\u0010\u0011\u001a\u00020\u000b2\u0008\u0008\u0002\u0010 \u001a\u00020\u001f2\n\u0008\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0008\u0008\u0002\u0010\u0015\u001a\u00020\u0014H\'\u00a2\u0006\u0004\u0008/\u00100Js\u00103\u001a\u00020\u00162\u0006\u0010&\u001a\u00020%2\u0008\u0008\u0002\u0010*\u001a\u00020)2\u0008\u0008\u0002\u0010,\u001a\u00020+2\u0008\u0008\u0002\u0010-\u001a\u00020)2\u0008\u0008\u0002\u0010.\u001a\u00020+2\u0008\u0008\u0003\u0010\u0011\u001a\u00020\u000b2\u0008\u0008\u0002\u0010 \u001a\u00020\u001f2\n\u0008\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0008\u0008\u0002\u0010\u0015\u001a\u00020\u00142\u0008\u0008\u0002\u00102\u001a\u000201H\u0016\u00a2\u0006\u0004\u00083\u00104J_\u00107\u001a\u00020\u00162\u0006\u0010\u0008\u001a\u00020\u00072\u0008\u0008\u0002\u0010\u001d\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u001e\u001a\u00020\u00022\u0008\u0008\u0002\u00106\u001a\u0002052\u0008\u0008\u0003\u0010\u0011\u001a\u00020\u000b2\u0008\u0008\u0002\u0010 \u001a\u00020\u001f2\n\u0008\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0008\u0008\u0002\u0010\u0015\u001a\u00020\u0014H&\u00a2\u0006\u0004\u00087\u00108J_\u00109\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u00192\u0008\u0008\u0002\u0010\u001d\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u001e\u001a\u00020\u00022\u0008\u0008\u0002\u00106\u001a\u0002052\u0008\u0008\u0002\u0010 \u001a\u00020\u001f2\u0008\u0008\u0003\u0010\u0011\u001a\u00020\u000b2\n\u0008\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0008\u0008\u0002\u0010\u0015\u001a\u00020\u0014H&\u00a2\u0006\u0004\u00089\u0010:JU\u0010=\u001a\u00020\u00162\u0006\u0010\u0008\u001a\u00020\u00072\u0008\u0008\u0002\u0010;\u001a\u00020\u000b2\u0008\u0008\u0002\u0010<\u001a\u00020\u00032\u0008\u0008\u0003\u0010\u0011\u001a\u00020\u000b2\u0008\u0008\u0002\u0010 \u001a\u00020\u001f2\n\u0008\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0008\u0008\u0002\u0010\u0015\u001a\u00020\u0014H&\u00a2\u0006\u0004\u0008=\u0010>JU\u0010?\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u00192\u0008\u0008\u0002\u0010;\u001a\u00020\u000b2\u0008\u0008\u0002\u0010<\u001a\u00020\u00032\u0008\u0008\u0003\u0010\u0011\u001a\u00020\u000b2\u0008\u0008\u0002\u0010 \u001a\u00020\u001f2\n\u0008\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0008\u0008\u0002\u0010\u0015\u001a\u00020\u0014H&\u00a2\u0006\u0004\u0008?\u0010@JU\u0010A\u001a\u00020\u00162\u0006\u0010\u0008\u001a\u00020\u00072\u0008\u0008\u0002\u0010\u001d\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u001e\u001a\u00020\u00022\u0008\u0008\u0003\u0010\u0011\u001a\u00020\u000b2\u0008\u0008\u0002\u0010 \u001a\u00020\u001f2\n\u0008\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0008\u0008\u0002\u0010\u0015\u001a\u00020\u0014H&\u00a2\u0006\u0004\u0008A\u0010\"JU\u0010B\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u00192\u0008\u0008\u0002\u0010\u001d\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u001e\u001a\u00020\u00022\u0008\u0008\u0003\u0010\u0011\u001a\u00020\u000b2\u0008\u0008\u0002\u0010 \u001a\u00020\u001f2\n\u0008\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0008\u0008\u0002\u0010\u0015\u001a\u00020\u0014H&\u00a2\u0006\u0004\u0008B\u0010$Jm\u0010G\u001a\u00020\u00162\u0006\u0010\u0008\u001a\u00020\u00072\u0006\u0010C\u001a\u00020\u000b2\u0006\u0010D\u001a\u00020\u000b2\u0006\u0010F\u001a\u00020E2\u0008\u0008\u0002\u0010\u001d\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u001e\u001a\u00020\u00022\u0008\u0008\u0003\u0010\u0011\u001a\u00020\u000b2\u0008\u0008\u0002\u0010 \u001a\u00020\u001f2\n\u0008\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0008\u0008\u0002\u0010\u0015\u001a\u00020\u0014H&\u00a2\u0006\u0004\u0008G\u0010HJm\u0010I\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010C\u001a\u00020\u000b2\u0006\u0010D\u001a\u00020\u000b2\u0006\u0010F\u001a\u00020E2\u0008\u0008\u0002\u0010\u001d\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u001e\u001a\u00020\u00022\u0008\u0008\u0003\u0010\u0011\u001a\u00020\u000b2\u0008\u0008\u0002\u0010 \u001a\u00020\u001f2\n\u0008\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0008\u0008\u0002\u0010\u0015\u001a\u00020\u0014H&\u00a2\u0006\u0004\u0008I\u0010JJI\u0010M\u001a\u00020\u00162\u0006\u0010L\u001a\u00020K2\u0006\u0010\u001a\u001a\u00020\u00192\u0008\u0008\u0003\u0010\u0011\u001a\u00020\u000b2\u0008\u0008\u0002\u0010 \u001a\u00020\u001f2\n\u0008\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0008\u0008\u0002\u0010\u0015\u001a\u00020\u0014H&\u00a2\u0006\u0004\u0008M\u0010NJI\u0010O\u001a\u00020\u00162\u0006\u0010L\u001a\u00020K2\u0006\u0010\u0008\u001a\u00020\u00072\u0008\u0008\u0003\u0010\u0011\u001a\u00020\u000b2\u0008\u0008\u0002\u0010 \u001a\u00020\u001f2\n\u0008\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0008\u0008\u0002\u0010\u0015\u001a\u00020\u0014H&\u00a2\u0006\u0004\u0008O\u0010PJm\u0010U\u001a\u00020\u00162\u000c\u0010R\u001a\u0008\u0012\u0004\u0012\u00020\u00030Q2\u0006\u0010T\u001a\u00020S2\u0006\u0010\u001a\u001a\u00020\u00192\u0008\u0008\u0002\u0010\u000c\u001a\u00020\u000b2\u0008\u0008\u0002\u0010\u000e\u001a\u00020\r2\n\u0008\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0008\u0008\u0003\u0010\u0011\u001a\u00020\u000b2\n\u0008\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0008\u0008\u0002\u0010\u0015\u001a\u00020\u0014H&\u00a2\u0006\u0004\u0008U\u0010VJm\u0010W\u001a\u00020\u00162\u000c\u0010R\u001a\u0008\u0012\u0004\u0012\u00020\u00030Q2\u0006\u0010T\u001a\u00020S2\u0006\u0010\u0008\u001a\u00020\u00072\u0008\u0008\u0002\u0010\u000c\u001a\u00020\u000b2\u0008\u0008\u0002\u0010\u000e\u001a\u00020\r2\n\u0008\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0008\u0008\u0003\u0010\u0011\u001a\u00020\u000b2\n\u0008\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0008\u0008\u0002\u0010\u0015\u001a\u00020\u0014H&\u00a2\u0006\u0004\u0008W\u0010XJ6\u0010]\u001a\u00020\u0016*\u00020Y2\u0008\u0008\u0002\u0010\u001e\u001a\u00020+2\u0017\u0010\\\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00160Z\u00a2\u0006\u0002\u0008[H\u0016\u00a2\u0006\u0004\u0008]\u0010^R\u0014\u0010b\u001a\u00020_8&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008`\u0010aR\u0014\u0010<\u001a\u00020\u00038VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008c\u0010dR\u0014\u0010\u001e\u001a\u00020\u00028VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008e\u0010dR\u0014\u0010i\u001a\u00020f8&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008g\u0010h\u00f8\u0001\u0000\u0082\u0002\u0006\n\u0004\u0008!0\u0001\u00a8\u0006l\u00c0\u0006\u0003"
    }
    d2 = {
        "Landroidx/compose/ui/graphics/drawscope/f;",
        "Landroidx/compose/ui/unit/e;",
        "Lo0/n;",
        "Lo0/g;",
        "offset",
        "ea",
        "(JJ)J",
        "Landroidx/compose/ui/graphics/x1;",
        "brush",
        "start",
        "end",
        "",
        "strokeWidth",
        "Landroidx/compose/ui/graphics/n5;",
        "cap",
        "Landroidx/compose/ui/graphics/e4;",
        "pathEffect",
        "alpha",
        "Landroidx/compose/ui/graphics/i2;",
        "colorFilter",
        "Landroidx/compose/ui/graphics/n1;",
        "blendMode",
        "",
        "Fa",
        "(Landroidx/compose/ui/graphics/x1;JJFILandroidx/compose/ui/graphics/e4;FLandroidx/compose/ui/graphics/i2;I)V",
        "Landroidx/compose/ui/graphics/h2;",
        "color",
        "P3",
        "(JJJFILandroidx/compose/ui/graphics/e4;FLandroidx/compose/ui/graphics/i2;I)V",
        "topLeft",
        "size",
        "Landroidx/compose/ui/graphics/drawscope/i;",
        "style",
        "J3",
        "(Landroidx/compose/ui/graphics/x1;JJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V",
        "r9",
        "(JJJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V",
        "Landroidx/compose/ui/graphics/l3;",
        "image",
        "x3",
        "(Landroidx/compose/ui/graphics/l3;JFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V",
        "Landroidx/compose/ui/unit/r;",
        "srcOffset",
        "Landroidx/compose/ui/unit/v;",
        "srcSize",
        "dstOffset",
        "dstSize",
        "R8",
        "(Landroidx/compose/ui/graphics/l3;JJJJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V",
        "Landroidx/compose/ui/graphics/c3;",
        "filterQuality",
        "Ua",
        "(Landroidx/compose/ui/graphics/l3;JJJJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;II)V",
        "Lo0/a;",
        "cornerRadius",
        "fa",
        "(Landroidx/compose/ui/graphics/x1;JJJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V",
        "p8",
        "(JJJJLandroidx/compose/ui/graphics/drawscope/i;FLandroidx/compose/ui/graphics/i2;I)V",
        "radius",
        "center",
        "Ta",
        "(Landroidx/compose/ui/graphics/x1;FJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V",
        "h4",
        "(JFJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V",
        "ra",
        "k4",
        "startAngle",
        "sweepAngle",
        "",
        "useCenter",
        "Q3",
        "(Landroidx/compose/ui/graphics/x1;FFZJJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V",
        "u4",
        "(JFFZJJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V",
        "Landroidx/compose/ui/graphics/d4;",
        "path",
        "T3",
        "(Landroidx/compose/ui/graphics/d4;JFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V",
        "h2",
        "(Landroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/x1;FLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V",
        "",
        "points",
        "Landroidx/compose/ui/graphics/s4;",
        "pointMode",
        "ya",
        "(Ljava/util/List;IJFILandroidx/compose/ui/graphics/e4;FLandroidx/compose/ui/graphics/i2;I)V",
        "K1",
        "(Ljava/util/List;ILandroidx/compose/ui/graphics/x1;FILandroidx/compose/ui/graphics/e4;FLandroidx/compose/ui/graphics/i2;I)V",
        "Landroidx/compose/ui/graphics/layer/c;",
        "Lkotlin/Function1;",
        "Lkotlin/ExtensionFunctionType;",
        "block",
        "M4",
        "(Landroidx/compose/ui/graphics/layer/c;JLkotlin/jvm/functions/Function1;)V",
        "Landroidx/compose/ui/graphics/drawscope/d;",
        "j5",
        "()Landroidx/compose/ui/graphics/drawscope/d;",
        "drawContext",
        "d0",
        "()J",
        "e",
        "Landroidx/compose/ui/unit/x;",
        "getLayoutDirection",
        "()Landroidx/compose/ui/unit/x;",
        "layoutDirection",
        "R",
        "a",
        "ui-graphics"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nDrawScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScope\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 5 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 7 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n*L\n1#1,1008:1\n30#2:1009\n30#2:1011\n80#3:1010\n80#3:1012\n60#3:1014\n70#3:1018\n53#3,3:1021\n57#4:1013\n61#4:1017\n23#5:1015\n65#6:1016\n69#6:1019\n33#7:1020\n*S KotlinDebug\n*F\n+ 1 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScope\n*L\n521#1:1009\n558#1:1011\n521#1:1010\n558#1:1012\n920#1:1014\n920#1:1018\n920#1:1021,3\n920#1:1013\n920#1:1017\n920#1:1015\n920#1:1016\n920#1:1019\n920#1:1020\n*E\n"
    }
.end annotation


# static fields
.field public static final R:Landroidx/compose/ui/graphics/drawscope/f$a;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/graphics/drawscope/f$a;->a:Landroidx/compose/ui/graphics/drawscope/f$a;

    .line 3
    sput-object v0, Landroidx/compose/ui/graphics/drawscope/f;->R:Landroidx/compose/ui/graphics/drawscope/f$a;

    .line 5
    return-void
.end method

.method public static synthetic A4(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/graphics/x1;FJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;IILjava/lang/Object;)V
    .locals 7

    .prologue
    .line 1
    if-nez p10, :cond_6

    .line 3
    and-int/lit8 v0, p9, 0x2

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-interface {p0}, Landroidx/compose/ui/graphics/drawscope/f;->e()J

    .line 10
    move-result-wide v0

    .line 11
    invoke-static {v0, v1}, Lo0/n;->q(J)F

    .line 14
    move-result v0

    .line 15
    const/high16 v1, 0x40000000    # 2.0f

    .line 17
    div-float/2addr v0, v1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move v0, p2

    .line 20
    :goto_0
    and-int/lit8 v1, p9, 0x4

    .line 22
    if-eqz v1, :cond_1

    .line 24
    invoke-interface {p0}, Landroidx/compose/ui/graphics/drawscope/f;->d0()J

    .line 27
    move-result-wide v1

    .line 28
    goto :goto_1

    .line 29
    :cond_1
    move-wide v1, p3

    .line 30
    :goto_1
    and-int/lit8 v3, p9, 0x8

    .line 32
    if-eqz v3, :cond_2

    .line 34
    const/high16 v3, 0x3f800000    # 1.0f

    .line 36
    goto :goto_2

    .line 37
    :cond_2
    move v3, p5

    .line 38
    :goto_2
    and-int/lit8 v4, p9, 0x10

    .line 40
    if-eqz v4, :cond_3

    .line 42
    sget-object v4, Landroidx/compose/ui/graphics/drawscope/m;->b:Landroidx/compose/ui/graphics/drawscope/m;

    .line 44
    goto :goto_3

    .line 45
    :cond_3
    move-object v4, p6

    .line 46
    :goto_3
    and-int/lit8 v5, p9, 0x20

    .line 48
    if-eqz v5, :cond_4

    .line 50
    const/4 v5, 0x0

    .line 51
    goto :goto_4

    .line 52
    :cond_4
    move-object v5, p7

    .line 53
    :goto_4
    and-int/lit8 v6, p9, 0x40

    .line 55
    if-eqz v6, :cond_5

    .line 57
    sget-object v6, Landroidx/compose/ui/graphics/drawscope/f;->R:Landroidx/compose/ui/graphics/drawscope/f$a;

    .line 59
    invoke-virtual {v6}, Landroidx/compose/ui/graphics/drawscope/f$a;->a()I

    .line 62
    move-result v6

    .line 63
    move/from16 p10, v6

    .line 65
    :goto_5
    move-object p2, p0

    .line 66
    move-object p3, p1

    .line 67
    move p4, v0

    .line 68
    move-wide p5, v1

    .line 69
    move p7, v3

    .line 70
    move-object p8, v4

    .line 71
    move-object/from16 p9, v5

    .line 73
    goto :goto_6

    .line 74
    :cond_5
    move/from16 p10, p8

    .line 76
    goto :goto_5

    .line 77
    :goto_6
    invoke-interface/range {p2 .. p10}, Landroidx/compose/ui/graphics/drawscope/f;->Ta(Landroidx/compose/ui/graphics/x1;FJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V

    .line 80
    return-void

    .line 81
    :cond_6
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 83
    const-string v1, "Super calls with default arguments not supported in this target, function: drawCircle-V9BoPsw"

    .line 85
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 88
    throw v0
.end method

.method public static B3(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/graphics/l3;JFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;IILjava/lang/Object;)V
    .locals 6

    .prologue
    .line 1
    if-nez p9, :cond_5

    .line 3
    and-int/lit8 v0, p8, 0x2

    .line 5
    if-eqz v0, :cond_0

    .line 7
    sget-object v0, Lo0/g;->b:Lo0/g$a;

    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    invoke-static {}, Lo0/g;->c()J

    .line 15
    move-result-wide v0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move-wide v0, p2

    .line 18
    :goto_0
    and-int/lit8 v2, p8, 0x4

    .line 20
    if-eqz v2, :cond_1

    .line 22
    const/high16 v2, 0x3f800000    # 1.0f

    .line 24
    goto :goto_1

    .line 25
    :cond_1
    move v2, p4

    .line 26
    :goto_1
    and-int/lit8 v3, p8, 0x8

    .line 28
    if-eqz v3, :cond_2

    .line 30
    sget-object v3, Landroidx/compose/ui/graphics/drawscope/m;->b:Landroidx/compose/ui/graphics/drawscope/m;

    .line 32
    goto :goto_2

    .line 33
    :cond_2
    move-object v3, p5

    .line 34
    :goto_2
    and-int/lit8 v4, p8, 0x10

    .line 36
    if-eqz v4, :cond_3

    .line 38
    const/4 v4, 0x0

    .line 39
    goto :goto_3

    .line 40
    :cond_3
    move-object v4, p6

    .line 41
    :goto_3
    and-int/lit8 v5, p8, 0x20

    .line 43
    if-eqz v5, :cond_4

    .line 45
    sget-object v5, Landroidx/compose/ui/graphics/drawscope/f;->R:Landroidx/compose/ui/graphics/drawscope/f$a;

    .line 47
    invoke-virtual {v5}, Landroidx/compose/ui/graphics/drawscope/f$a;->a()I

    .line 50
    move-result v5

    .line 51
    move p9, v5

    .line 52
    :goto_4
    move-object p2, p0

    .line 53
    move-object p3, p1

    .line 54
    move-wide p4, v0

    .line 55
    move p6, v2

    .line 56
    move-object p7, v3

    .line 57
    move-object p8, v4

    .line 58
    goto :goto_5

    .line 59
    :cond_4
    move p9, p7

    .line 60
    goto :goto_4

    .line 61
    :goto_5
    invoke-interface/range {p2 .. p9}, Landroidx/compose/ui/graphics/drawscope/f;->x3(Landroidx/compose/ui/graphics/l3;JFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V

    .line 64
    return-void

    .line 65
    :cond_5
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 67
    const-string v1, "Super calls with default arguments not supported in this target, function: drawImage-gbVJVH8"

    .line 69
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 72
    throw v0
.end method

.method public static synthetic C9(Landroidx/compose/ui/graphics/drawscope/f;J)J
    .locals 0

    .prologue
    .line 1
    invoke-super {p0, p1, p2}, Landroidx/compose/ui/unit/e;->E5(J)J

    .line 4
    move-result-wide p0

    .line 5
    return-wide p0
.end method

.method public static synthetic E2(Landroidx/compose/ui/graphics/drawscope/f;F)I
    .locals 0

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic G5(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/graphics/layer/c;JLkotlin/jvm/functions/Function1;ILjava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    if-nez p6, :cond_1

    .line 3
    and-int/lit8 p5, p5, 0x1

    .line 5
    if-eqz p5, :cond_0

    .line 7
    invoke-interface {p0}, Landroidx/compose/ui/graphics/drawscope/f;->e()J

    .line 10
    move-result-wide p2

    .line 11
    invoke-static {p2, p3}, Landroidx/compose/ui/unit/w;->g(J)J

    .line 14
    move-result-wide p2

    .line 15
    :cond_0
    invoke-interface {p0, p1, p2, p3, p4}, Landroidx/compose/ui/graphics/drawscope/f;->M4(Landroidx/compose/ui/graphics/layer/c;JLkotlin/jvm/functions/Function1;)V

    .line 18
    return-void

    .line 19
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 21
    const-string p1, "Super calls with default arguments not supported in this target, function: record-JVtK1S4"

    .line 23
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 26
    throw p0
.end method

.method public static synthetic H2(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/unit/l;)Lo0/j;
    .locals 0

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/compose/ui/unit/e;->U4(Landroidx/compose/ui/unit/l;)Lo0/j;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static J0(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/graphics/l3;JJJJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;IIILjava/lang/Object;)V
    .locals 13

    .prologue
    .line 1
    move/from16 v0, p15

    .line 3
    if-nez p16, :cond_9

    .line 5
    and-int/lit8 v1, v0, 0x2

    .line 7
    if-eqz v1, :cond_0

    .line 9
    sget-object v1, Landroidx/compose/ui/unit/r;->b:Landroidx/compose/ui/unit/r$a;

    .line 11
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    invoke-static {}, Landroidx/compose/ui/unit/r;->b()J

    .line 17
    move-result-wide v1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move-wide v1, p2

    .line 20
    :goto_0
    and-int/lit8 v3, v0, 0x4

    .line 22
    if-eqz v3, :cond_1

    .line 24
    invoke-interface {p1}, Landroidx/compose/ui/graphics/l3;->getWidth()I

    .line 27
    move-result v3

    .line 28
    invoke-interface {p1}, Landroidx/compose/ui/graphics/l3;->getHeight()I

    .line 31
    move-result v4

    .line 32
    int-to-long v5, v3

    .line 33
    const/16 v3, 0x20

    .line 35
    shl-long/2addr v5, v3

    .line 36
    int-to-long v3, v4

    .line 37
    const-wide v7, 0xffffffffL

    .line 42
    and-long/2addr v3, v7

    .line 43
    or-long/2addr v3, v5

    .line 44
    goto :goto_1

    .line 45
    :cond_1
    move-wide/from16 v3, p4

    .line 47
    :goto_1
    and-int/lit8 v5, v0, 0x8

    .line 49
    if-eqz v5, :cond_2

    .line 51
    sget-object v5, Landroidx/compose/ui/unit/r;->b:Landroidx/compose/ui/unit/r$a;

    .line 53
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 56
    invoke-static {}, Landroidx/compose/ui/unit/r;->b()J

    .line 59
    move-result-wide v5

    .line 60
    goto :goto_2

    .line 61
    :cond_2
    move-wide/from16 v5, p6

    .line 63
    :goto_2
    and-int/lit8 v7, v0, 0x10

    .line 65
    if-eqz v7, :cond_3

    .line 67
    move-wide v7, v3

    .line 68
    goto :goto_3

    .line 69
    :cond_3
    move-wide/from16 v7, p8

    .line 71
    :goto_3
    and-int/lit8 v9, v0, 0x20

    .line 73
    if-eqz v9, :cond_4

    .line 75
    const/high16 v9, 0x3f800000    # 1.0f

    .line 77
    goto :goto_4

    .line 78
    :cond_4
    move/from16 v9, p10

    .line 80
    :goto_4
    and-int/lit8 v10, v0, 0x40

    .line 82
    if-eqz v10, :cond_5

    .line 84
    sget-object v10, Landroidx/compose/ui/graphics/drawscope/m;->b:Landroidx/compose/ui/graphics/drawscope/m;

    .line 86
    goto :goto_5

    .line 87
    :cond_5
    move-object/from16 v10, p11

    .line 89
    :goto_5
    and-int/lit16 v11, v0, 0x80

    .line 91
    if-eqz v11, :cond_6

    .line 93
    const/4 v11, 0x0

    .line 94
    goto :goto_6

    .line 95
    :cond_6
    move-object/from16 v11, p12

    .line 97
    :goto_6
    and-int/lit16 v12, v0, 0x100

    .line 99
    if-eqz v12, :cond_7

    .line 101
    sget-object v12, Landroidx/compose/ui/graphics/drawscope/f;->R:Landroidx/compose/ui/graphics/drawscope/f$a;

    .line 103
    invoke-virtual {v12}, Landroidx/compose/ui/graphics/drawscope/f$a;->a()I

    .line 106
    move-result v12

    .line 107
    goto :goto_7

    .line 108
    :cond_7
    move/from16 v12, p13

    .line 110
    :goto_7
    and-int/lit16 v0, v0, 0x200

    .line 112
    if-eqz v0, :cond_8

    .line 114
    sget-object v0, Landroidx/compose/ui/graphics/drawscope/f;->R:Landroidx/compose/ui/graphics/drawscope/f$a;

    .line 116
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/drawscope/f$a;->b()I

    .line 119
    move-result v0

    .line 120
    move/from16 p16, v0

    .line 122
    :goto_8
    move-object p2, p0

    .line 123
    move-object/from16 p3, p1

    .line 125
    move-wide/from16 p4, v1

    .line 127
    move-wide/from16 p6, v3

    .line 129
    move-wide/from16 p8, v5

    .line 131
    move-wide/from16 p10, v7

    .line 133
    move/from16 p12, v9

    .line 135
    move-object/from16 p13, v10

    .line 137
    move-object/from16 p14, v11

    .line 139
    move/from16 p15, v12

    .line 141
    goto :goto_9

    .line 142
    :cond_8
    move/from16 p16, p14

    .line 144
    goto :goto_8

    .line 145
    :goto_9
    invoke-interface/range {p2 .. p16}, Landroidx/compose/ui/graphics/drawscope/f;->Ua(Landroidx/compose/ui/graphics/l3;JJJJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;II)V

    .line 148
    return-void

    .line 149
    :cond_9
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 151
    const-string p1, "Super calls with default arguments not supported in this target, function: drawImage-AZ2fEMs"

    .line 153
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 156
    throw p0
.end method

.method public static K2(Landroidx/compose/ui/graphics/drawscope/f;JFFZJJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;IILjava/lang/Object;)V
    .locals 17

    .prologue
    .line 1
    move/from16 v0, p14

    .line 3
    if-nez p15, :cond_6

    .line 5
    and-int/lit8 v1, v0, 0x10

    .line 7
    if-eqz v1, :cond_0

    .line 9
    sget-object v1, Lo0/g;->b:Lo0/g$a;

    .line 11
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    invoke-static {}, Lo0/g;->c()J

    .line 17
    move-result-wide v1

    .line 18
    move-wide v9, v1

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    move-wide/from16 v9, p6

    .line 22
    :goto_0
    and-int/lit8 v1, v0, 0x20

    .line 24
    if-eqz v1, :cond_1

    .line 26
    invoke-interface/range {p0 .. p0}, Landroidx/compose/ui/graphics/drawscope/f;->e()J

    .line 29
    move-result-wide v1

    .line 30
    move-object/from16 v3, p0

    .line 32
    invoke-direct {v3, v1, v2, v9, v10}, Landroidx/compose/ui/graphics/drawscope/f;->ea(JJ)J

    .line 35
    move-result-wide v1

    .line 36
    move-wide v11, v1

    .line 37
    goto :goto_1

    .line 38
    :cond_1
    move-object/from16 v3, p0

    .line 40
    move-wide/from16 v11, p8

    .line 42
    :goto_1
    and-int/lit8 v1, v0, 0x40

    .line 44
    if-eqz v1, :cond_2

    .line 46
    const/high16 v1, 0x3f800000    # 1.0f

    .line 48
    move v13, v1

    .line 49
    goto :goto_2

    .line 50
    :cond_2
    move/from16 v13, p10

    .line 52
    :goto_2
    and-int/lit16 v1, v0, 0x80

    .line 54
    if-eqz v1, :cond_3

    .line 56
    sget-object v1, Landroidx/compose/ui/graphics/drawscope/m;->b:Landroidx/compose/ui/graphics/drawscope/m;

    .line 58
    move-object v14, v1

    .line 59
    goto :goto_3

    .line 60
    :cond_3
    move-object/from16 v14, p11

    .line 62
    :goto_3
    and-int/lit16 v1, v0, 0x100

    .line 64
    if-eqz v1, :cond_4

    .line 66
    const/4 v1, 0x0

    .line 67
    move-object v15, v1

    .line 68
    goto :goto_4

    .line 69
    :cond_4
    move-object/from16 v15, p12

    .line 71
    :goto_4
    and-int/lit16 v0, v0, 0x200

    .line 73
    if-eqz v0, :cond_5

    .line 75
    sget-object v0, Landroidx/compose/ui/graphics/drawscope/f;->R:Landroidx/compose/ui/graphics/drawscope/f$a;

    .line 77
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/drawscope/f$a;->a()I

    .line 80
    move-result v0

    .line 81
    move/from16 v16, v0

    .line 83
    :goto_5
    move-wide/from16 v4, p1

    .line 85
    move/from16 v6, p3

    .line 87
    move/from16 v7, p4

    .line 89
    move/from16 v8, p5

    .line 91
    goto :goto_6

    .line 92
    :cond_5
    move/from16 v16, p13

    .line 94
    goto :goto_5

    .line 95
    :goto_6
    invoke-interface/range {v3 .. v16}, Landroidx/compose/ui/graphics/drawscope/f;->u4(JFFZJJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V

    .line 98
    return-void

    .line 99
    :cond_6
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 101
    const-string v1, "Super calls with default arguments not supported in this target, function: drawArc-yD3GUKo"

    .line 103
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 106
    throw v0
.end method

.method public static synthetic K3(Landroidx/compose/ui/graphics/drawscope/f;J)J
    .locals 0

    .prologue
    .line 1
    invoke-super {p0, p1, p2}, Landroidx/compose/ui/unit/e;->O0(J)J

    .line 4
    move-result-wide p0

    .line 5
    return-wide p0
.end method

.method public static synthetic L7(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/graphics/l3;JJJJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;II)V
    .locals 0

    .prologue
    .line 1
    invoke-super/range {p0 .. p14}, Landroidx/compose/ui/graphics/drawscope/f;->Ua(Landroidx/compose/ui/graphics/l3;JJJJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;II)V

    .line 4
    return-void
.end method

.method public static synthetic P2(Landroidx/compose/ui/graphics/drawscope/f;)J
    .locals 2

    .prologue
    .line 1
    invoke-super {p0}, Landroidx/compose/ui/graphics/drawscope/f;->e()J

    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method

.method public static P4(Landroidx/compose/ui/graphics/drawscope/f;Ljava/util/List;IJFILandroidx/compose/ui/graphics/e4;FLandroidx/compose/ui/graphics/i2;IILjava/lang/Object;)V
    .locals 13

    .prologue
    .line 1
    move/from16 v0, p11

    .line 3
    if-nez p12, :cond_6

    .line 5
    and-int/lit8 v1, v0, 0x8

    .line 7
    if-eqz v1, :cond_0

    .line 9
    const/4 v1, 0x0

    .line 10
    move v7, v1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    move/from16 v7, p5

    .line 14
    :goto_0
    and-int/lit8 v1, v0, 0x10

    .line 16
    if-eqz v1, :cond_1

    .line 18
    sget-object v1, Landroidx/compose/ui/graphics/n5;->b:Landroidx/compose/ui/graphics/n5$a;

    .line 20
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    invoke-static {}, Landroidx/compose/ui/graphics/n5;->a()I

    .line 26
    move-result v1

    .line 27
    move v8, v1

    .line 28
    goto :goto_1

    .line 29
    :cond_1
    move/from16 v8, p6

    .line 31
    :goto_1
    and-int/lit8 v1, v0, 0x20

    .line 33
    const/4 v2, 0x0

    .line 34
    if-eqz v1, :cond_2

    .line 36
    move-object v9, v2

    .line 37
    goto :goto_2

    .line 38
    :cond_2
    move-object/from16 v9, p7

    .line 40
    :goto_2
    and-int/lit8 v1, v0, 0x40

    .line 42
    if-eqz v1, :cond_3

    .line 44
    const/high16 v1, 0x3f800000    # 1.0f

    .line 46
    move v10, v1

    .line 47
    goto :goto_3

    .line 48
    :cond_3
    move/from16 v10, p8

    .line 50
    :goto_3
    and-int/lit16 v1, v0, 0x80

    .line 52
    if-eqz v1, :cond_4

    .line 54
    move-object v11, v2

    .line 55
    goto :goto_4

    .line 56
    :cond_4
    move-object/from16 v11, p9

    .line 58
    :goto_4
    and-int/lit16 v0, v0, 0x100

    .line 60
    if-eqz v0, :cond_5

    .line 62
    sget-object v0, Landroidx/compose/ui/graphics/drawscope/f;->R:Landroidx/compose/ui/graphics/drawscope/f$a;

    .line 64
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/drawscope/f$a;->a()I

    .line 67
    move-result v0

    .line 68
    move v12, v0

    .line 69
    :goto_5
    move-object v2, p0

    .line 70
    move-object v3, p1

    .line 71
    move v4, p2

    .line 72
    move-wide/from16 v5, p3

    .line 74
    goto :goto_6

    .line 75
    :cond_5
    move/from16 v12, p10

    .line 77
    goto :goto_5

    .line 78
    :goto_6
    invoke-interface/range {v2 .. v12}, Landroidx/compose/ui/graphics/drawscope/f;->ya(Ljava/util/List;IJFILandroidx/compose/ui/graphics/e4;FLandroidx/compose/ui/graphics/i2;I)V

    .line 81
    return-void

    .line 82
    :cond_6
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 84
    const-string p1, "Super calls with default arguments not supported in this target, function: drawPoints-F8ZwMP8"

    .line 86
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 89
    throw p0
.end method

.method public static synthetic Q4(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/x1;FLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;IILjava/lang/Object;)V
    .locals 7

    .prologue
    .line 1
    if-nez p8, :cond_4

    .line 3
    and-int/lit8 p8, p7, 0x4

    .line 5
    if-eqz p8, :cond_0

    .line 7
    const/high16 p3, 0x3f800000    # 1.0f

    .line 9
    :cond_0
    move v3, p3

    .line 10
    and-int/lit8 p3, p7, 0x8

    .line 12
    if-eqz p3, :cond_1

    .line 14
    sget-object p4, Landroidx/compose/ui/graphics/drawscope/m;->b:Landroidx/compose/ui/graphics/drawscope/m;

    .line 16
    :cond_1
    move-object v4, p4

    .line 17
    and-int/lit8 p3, p7, 0x10

    .line 19
    if-eqz p3, :cond_2

    .line 21
    const/4 p5, 0x0

    .line 22
    :cond_2
    move-object v5, p5

    .line 23
    and-int/lit8 p3, p7, 0x20

    .line 25
    if-eqz p3, :cond_3

    .line 27
    sget-object p3, Landroidx/compose/ui/graphics/drawscope/f;->R:Landroidx/compose/ui/graphics/drawscope/f$a;

    .line 29
    invoke-virtual {p3}, Landroidx/compose/ui/graphics/drawscope/f$a;->a()I

    .line 32
    move-result p6

    .line 33
    :cond_3
    move-object v0, p0

    .line 34
    move-object v1, p1

    .line 35
    move-object v2, p2

    .line 36
    move v6, p6

    .line 37
    invoke-interface/range {v0 .. v6}, Landroidx/compose/ui/graphics/drawscope/f;->h2(Landroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/x1;FLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V

    .line 40
    return-void

    .line 41
    :cond_4
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 43
    const-string p1, "Super calls with default arguments not supported in this target, function: drawPath-GBMwjPU"

    .line 45
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 48
    throw p0
.end method

.method public static synthetic R0(Landroidx/compose/ui/graphics/drawscope/f;J)F
    .locals 0

    .prologue
    .line 1
    invoke-super {p0, p1, p2}, Landroidx/compose/ui/unit/o;->H(J)F

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic S5(Landroidx/compose/ui/graphics/drawscope/f;F)J
    .locals 0

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/compose/ui/unit/o;->i0(F)J

    .line 4
    move-result-wide p0

    .line 5
    return-wide p0
.end method

.method public static synthetic T5(Landroidx/compose/ui/graphics/drawscope/f;J)F
    .locals 0

    .prologue
    .line 1
    invoke-super {p0, p1, p2}, Landroidx/compose/ui/unit/e;->s8(J)F

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic V2(Landroidx/compose/ui/graphics/drawscope/f;)J
    .locals 2

    .prologue
    .line 1
    invoke-super {p0}, Landroidx/compose/ui/graphics/drawscope/f;->d0()J

    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method

.method public static synthetic X5(Landroidx/compose/ui/graphics/drawscope/f;JFJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;IILjava/lang/Object;)V
    .locals 10

    .prologue
    .line 1
    if-nez p11, :cond_6

    .line 3
    and-int/lit8 v0, p10, 0x2

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-interface {p0}, Landroidx/compose/ui/graphics/drawscope/f;->e()J

    .line 10
    move-result-wide v0

    .line 11
    invoke-static {v0, v1}, Lo0/n;->q(J)F

    .line 14
    move-result p3

    .line 15
    const/high16 v0, 0x40000000    # 2.0f

    .line 17
    div-float/2addr p3, v0

    .line 18
    :cond_0
    move v3, p3

    .line 19
    and-int/lit8 p3, p10, 0x4

    .line 21
    if-eqz p3, :cond_1

    .line 23
    invoke-interface {p0}, Landroidx/compose/ui/graphics/drawscope/f;->d0()J

    .line 26
    move-result-wide v0

    .line 27
    move-wide v4, v0

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    move-wide v4, p4

    .line 30
    :goto_0
    and-int/lit8 p3, p10, 0x8

    .line 32
    if-eqz p3, :cond_2

    .line 34
    const/high16 p3, 0x3f800000    # 1.0f

    .line 36
    move v6, p3

    .line 37
    goto :goto_1

    .line 38
    :cond_2
    move/from16 v6, p6

    .line 40
    :goto_1
    and-int/lit8 p3, p10, 0x10

    .line 42
    if-eqz p3, :cond_3

    .line 44
    sget-object p3, Landroidx/compose/ui/graphics/drawscope/m;->b:Landroidx/compose/ui/graphics/drawscope/m;

    .line 46
    move-object v7, p3

    .line 47
    goto :goto_2

    .line 48
    :cond_3
    move-object/from16 v7, p7

    .line 50
    :goto_2
    and-int/lit8 p3, p10, 0x20

    .line 52
    if-eqz p3, :cond_4

    .line 54
    const/4 p3, 0x0

    .line 55
    move-object v8, p3

    .line 56
    goto :goto_3

    .line 57
    :cond_4
    move-object/from16 v8, p8

    .line 59
    :goto_3
    and-int/lit8 p3, p10, 0x40

    .line 61
    if-eqz p3, :cond_5

    .line 63
    sget-object p3, Landroidx/compose/ui/graphics/drawscope/f;->R:Landroidx/compose/ui/graphics/drawscope/f$a;

    .line 65
    invoke-virtual {p3}, Landroidx/compose/ui/graphics/drawscope/f$a;->a()I

    .line 68
    move-result p3

    .line 69
    move v9, p3

    .line 70
    :goto_4
    move-object v0, p0

    .line 71
    move-wide v1, p1

    .line 72
    goto :goto_5

    .line 73
    :cond_5
    move/from16 v9, p9

    .line 75
    goto :goto_4

    .line 76
    :goto_5
    invoke-interface/range {v0 .. v9}, Landroidx/compose/ui/graphics/drawscope/f;->h4(JFJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V

    .line 79
    return-void

    .line 80
    :cond_6
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 82
    const-string p1, "Super calls with default arguments not supported in this target, function: drawCircle-VaOC9Bg"

    .line 84
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 87
    throw p0
.end method

.method public static Y2(Landroidx/compose/ui/graphics/drawscope/f;JJJFILandroidx/compose/ui/graphics/e4;FLandroidx/compose/ui/graphics/i2;IILjava/lang/Object;)V
    .locals 15

    .prologue
    .line 1
    move/from16 v0, p13

    .line 3
    if-nez p14, :cond_6

    .line 5
    and-int/lit8 v1, v0, 0x8

    .line 7
    if-eqz v1, :cond_0

    .line 9
    const/4 v1, 0x0

    .line 10
    move v9, v1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    move/from16 v9, p7

    .line 14
    :goto_0
    and-int/lit8 v1, v0, 0x10

    .line 16
    if-eqz v1, :cond_1

    .line 18
    sget-object v1, Landroidx/compose/ui/graphics/drawscope/n;->g:Landroidx/compose/ui/graphics/drawscope/n$a;

    .line 20
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    invoke-static {}, Landroidx/compose/ui/graphics/drawscope/n;->a()I

    .line 26
    move-result v1

    .line 27
    move v10, v1

    .line 28
    goto :goto_1

    .line 29
    :cond_1
    move/from16 v10, p8

    .line 31
    :goto_1
    and-int/lit8 v1, v0, 0x20

    .line 33
    const/4 v2, 0x0

    .line 34
    if-eqz v1, :cond_2

    .line 36
    move-object v11, v2

    .line 37
    goto :goto_2

    .line 38
    :cond_2
    move-object/from16 v11, p9

    .line 40
    :goto_2
    and-int/lit8 v1, v0, 0x40

    .line 42
    if-eqz v1, :cond_3

    .line 44
    const/high16 v1, 0x3f800000    # 1.0f

    .line 46
    move v12, v1

    .line 47
    goto :goto_3

    .line 48
    :cond_3
    move/from16 v12, p10

    .line 50
    :goto_3
    and-int/lit16 v1, v0, 0x80

    .line 52
    if-eqz v1, :cond_4

    .line 54
    move-object v13, v2

    .line 55
    goto :goto_4

    .line 56
    :cond_4
    move-object/from16 v13, p11

    .line 58
    :goto_4
    and-int/lit16 v0, v0, 0x100

    .line 60
    if-eqz v0, :cond_5

    .line 62
    sget-object v0, Landroidx/compose/ui/graphics/drawscope/f;->R:Landroidx/compose/ui/graphics/drawscope/f$a;

    .line 64
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/drawscope/f$a;->a()I

    .line 67
    move-result v0

    .line 68
    move v14, v0

    .line 69
    :goto_5
    move-object v2, p0

    .line 70
    move-wide/from16 v3, p1

    .line 72
    move-wide/from16 v5, p3

    .line 74
    move-wide/from16 v7, p5

    .line 76
    goto :goto_6

    .line 77
    :cond_5
    move/from16 v14, p12

    .line 79
    goto :goto_5

    .line 80
    :goto_6
    invoke-interface/range {v2 .. v14}, Landroidx/compose/ui/graphics/drawscope/f;->P3(JJJFILandroidx/compose/ui/graphics/e4;FLandroidx/compose/ui/graphics/i2;I)V

    .line 83
    return-void

    .line 84
    :cond_6
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 86
    const-string v0, "Super calls with default arguments not supported in this target, function: drawLine-NGM6Ib0"

    .line 88
    invoke-direct {p0, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 91
    throw p0
.end method

.method public static synthetic a8(Landroidx/compose/ui/graphics/drawscope/f;I)J
    .locals 0

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/compose/ui/unit/e;->F1(I)J

    .line 4
    move-result-wide p0

    .line 5
    return-wide p0
.end method

.method public static d4(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/graphics/x1;JJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;IILjava/lang/Object;)V
    .locals 8

    .prologue
    .line 1
    if-nez p11, :cond_6

    .line 3
    and-int/lit8 v0, p10, 0x2

    .line 5
    if-eqz v0, :cond_0

    .line 7
    sget-object v0, Lo0/g;->b:Lo0/g$a;

    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    invoke-static {}, Lo0/g;->c()J

    .line 15
    move-result-wide v0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move-wide v0, p2

    .line 18
    :goto_0
    and-int/lit8 v2, p10, 0x4

    .line 20
    if-eqz v2, :cond_1

    .line 22
    invoke-interface {p0}, Landroidx/compose/ui/graphics/drawscope/f;->e()J

    .line 25
    move-result-wide v2

    .line 26
    invoke-direct {p0, v2, v3, v0, v1}, Landroidx/compose/ui/graphics/drawscope/f;->ea(JJ)J

    .line 29
    move-result-wide v2

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    move-wide v2, p4

    .line 32
    :goto_1
    and-int/lit8 v4, p10, 0x8

    .line 34
    if-eqz v4, :cond_2

    .line 36
    const/high16 v4, 0x3f800000    # 1.0f

    .line 38
    goto :goto_2

    .line 39
    :cond_2
    move v4, p6

    .line 40
    :goto_2
    and-int/lit8 v5, p10, 0x10

    .line 42
    if-eqz v5, :cond_3

    .line 44
    sget-object v5, Landroidx/compose/ui/graphics/drawscope/m;->b:Landroidx/compose/ui/graphics/drawscope/m;

    .line 46
    goto :goto_3

    .line 47
    :cond_3
    move-object v5, p7

    .line 48
    :goto_3
    and-int/lit8 v6, p10, 0x20

    .line 50
    if-eqz v6, :cond_4

    .line 52
    const/4 v6, 0x0

    .line 53
    goto :goto_4

    .line 54
    :cond_4
    move-object/from16 v6, p8

    .line 56
    :goto_4
    and-int/lit8 v7, p10, 0x40

    .line 58
    if-eqz v7, :cond_5

    .line 60
    sget-object v7, Landroidx/compose/ui/graphics/drawscope/f;->R:Landroidx/compose/ui/graphics/drawscope/f$a;

    .line 62
    invoke-virtual {v7}, Landroidx/compose/ui/graphics/drawscope/f$a;->a()I

    .line 65
    move-result v7

    .line 66
    move/from16 p11, v7

    .line 68
    :goto_5
    move-object p2, p0

    .line 69
    move-object p3, p1

    .line 70
    move-wide p4, v0

    .line 71
    move-wide p6, v2

    .line 72
    move/from16 p8, v4

    .line 74
    move-object/from16 p9, v5

    .line 76
    move-object/from16 p10, v6

    .line 78
    goto :goto_6

    .line 79
    :cond_5
    move/from16 p11, p9

    .line 81
    goto :goto_5

    .line 82
    :goto_6
    invoke-interface/range {p2 .. p11}, Landroidx/compose/ui/graphics/drawscope/f;->J3(Landroidx/compose/ui/graphics/x1;JJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V

    .line 85
    return-void

    .line 86
    :cond_6
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 88
    const-string v1, "Super calls with default arguments not supported in this target, function: drawRect-AsUm42w"

    .line 90
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 93
    throw v0
.end method

.method public static synthetic d7(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/graphics/layer/c;JLkotlin/jvm/functions/Function1;)V
    .locals 0

    .prologue
    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Landroidx/compose/ui/graphics/drawscope/f;->M4(Landroidx/compose/ui/graphics/layer/c;JLkotlin/jvm/functions/Function1;)V

    .line 4
    return-void
.end method

.method public static synthetic d8(Landroidx/compose/ui/graphics/drawscope/f;F)J
    .locals 0

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/compose/ui/unit/e;->I1(F)J

    .line 4
    move-result-wide p0

    .line 5
    return-wide p0
.end method

.method public static e5(Landroidx/compose/ui/graphics/drawscope/f;JJJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;IILjava/lang/Object;)V
    .locals 13

    .prologue
    .line 1
    if-nez p12, :cond_6

    .line 3
    and-int/lit8 v0, p11, 0x2

    .line 5
    if-eqz v0, :cond_0

    .line 7
    sget-object v0, Lo0/g;->b:Lo0/g$a;

    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    invoke-static {}, Lo0/g;->c()J

    .line 15
    move-result-wide v0

    .line 16
    move-wide v5, v0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    move-wide/from16 v5, p3

    .line 20
    :goto_0
    and-int/lit8 v0, p11, 0x4

    .line 22
    if-eqz v0, :cond_1

    .line 24
    invoke-interface {p0}, Landroidx/compose/ui/graphics/drawscope/f;->e()J

    .line 27
    move-result-wide v0

    .line 28
    invoke-direct {p0, v0, v1, v5, v6}, Landroidx/compose/ui/graphics/drawscope/f;->ea(JJ)J

    .line 31
    move-result-wide v0

    .line 32
    move-wide v7, v0

    .line 33
    goto :goto_1

    .line 34
    :cond_1
    move-wide/from16 v7, p5

    .line 36
    :goto_1
    and-int/lit8 v0, p11, 0x8

    .line 38
    if-eqz v0, :cond_2

    .line 40
    const/high16 v0, 0x3f800000    # 1.0f

    .line 42
    move v9, v0

    .line 43
    goto :goto_2

    .line 44
    :cond_2
    move/from16 v9, p7

    .line 46
    :goto_2
    and-int/lit8 v0, p11, 0x10

    .line 48
    if-eqz v0, :cond_3

    .line 50
    sget-object v0, Landroidx/compose/ui/graphics/drawscope/m;->b:Landroidx/compose/ui/graphics/drawscope/m;

    .line 52
    move-object v10, v0

    .line 53
    goto :goto_3

    .line 54
    :cond_3
    move-object/from16 v10, p8

    .line 56
    :goto_3
    and-int/lit8 v0, p11, 0x20

    .line 58
    if-eqz v0, :cond_4

    .line 60
    const/4 v0, 0x0

    .line 61
    move-object v11, v0

    .line 62
    goto :goto_4

    .line 63
    :cond_4
    move-object/from16 v11, p9

    .line 65
    :goto_4
    and-int/lit8 v0, p11, 0x40

    .line 67
    if-eqz v0, :cond_5

    .line 69
    sget-object v0, Landroidx/compose/ui/graphics/drawscope/f;->R:Landroidx/compose/ui/graphics/drawscope/f$a;

    .line 71
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/drawscope/f$a;->a()I

    .line 74
    move-result v0

    .line 75
    move v12, v0

    .line 76
    :goto_5
    move-object v2, p0

    .line 77
    move-wide v3, p1

    .line 78
    goto :goto_6

    .line 79
    :cond_5
    move/from16 v12, p10

    .line 81
    goto :goto_5

    .line 82
    :goto_6
    invoke-interface/range {v2 .. v12}, Landroidx/compose/ui/graphics/drawscope/f;->r9(JJJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V

    .line 85
    return-void

    .line 86
    :cond_6
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 88
    const-string p1, "Super calls with default arguments not supported in this target, function: drawRect-n-J9OG0"

    .line 90
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 93
    throw p0
.end method

.method private ea(JJ)J
    .locals 6

    .prologue
    .line 1
    const/16 v0, 0x20

    .line 3
    shr-long v1, p1, v0

    .line 5
    long-to-int v1, v1

    .line 6
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 9
    move-result v1

    .line 10
    shr-long v2, p3, v0

    .line 12
    long-to-int v2, v2

    .line 13
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 16
    move-result v2

    .line 17
    sub-float/2addr v1, v2

    .line 18
    const-wide v2, 0xffffffffL

    .line 23
    and-long/2addr p1, v2

    .line 24
    long-to-int p1, p1

    .line 25
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 28
    move-result p1

    .line 29
    and-long p2, p3, v2

    .line 31
    long-to-int p2, p2

    .line 32
    invoke-static {p2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 35
    move-result p2

    .line 36
    sub-float/2addr p1, p2

    .line 37
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 40
    move-result p2

    .line 41
    int-to-long p2, p2

    .line 42
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 45
    move-result p1

    .line 46
    int-to-long v4, p1

    .line 47
    shl-long p1, p2, v0

    .line 49
    and-long p3, v4, v2

    .line 51
    or-long/2addr p1, p3

    .line 52
    return-wide p1
.end method

.method public static h3(Landroidx/compose/ui/graphics/drawscope/f;F)F
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/ui/unit/e;->a()F

    .line 4
    move-result p0

    .line 5
    div-float/2addr p1, p0

    .line 6
    return p1
.end method

.method public static hb(Landroidx/compose/ui/graphics/drawscope/f;JJJJLandroidx/compose/ui/graphics/drawscope/i;FLandroidx/compose/ui/graphics/i2;IILjava/lang/Object;)V
    .locals 16

    .prologue
    .line 1
    move/from16 v0, p13

    .line 3
    if-nez p14, :cond_7

    .line 5
    and-int/lit8 v1, v0, 0x2

    .line 7
    if-eqz v1, :cond_0

    .line 9
    sget-object v1, Lo0/g;->b:Lo0/g$a;

    .line 11
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    invoke-static {}, Lo0/g;->c()J

    .line 17
    move-result-wide v1

    .line 18
    move-wide v6, v1

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    move-wide/from16 v6, p3

    .line 22
    :goto_0
    and-int/lit8 v1, v0, 0x4

    .line 24
    if-eqz v1, :cond_1

    .line 26
    invoke-interface/range {p0 .. p0}, Landroidx/compose/ui/graphics/drawscope/f;->e()J

    .line 29
    move-result-wide v1

    .line 30
    move-object/from16 v3, p0

    .line 32
    invoke-direct {v3, v1, v2, v6, v7}, Landroidx/compose/ui/graphics/drawscope/f;->ea(JJ)J

    .line 35
    move-result-wide v1

    .line 36
    move-wide v8, v1

    .line 37
    goto :goto_1

    .line 38
    :cond_1
    move-object/from16 v3, p0

    .line 40
    move-wide/from16 v8, p5

    .line 42
    :goto_1
    and-int/lit8 v1, v0, 0x8

    .line 44
    if-eqz v1, :cond_2

    .line 46
    sget-object v1, Lo0/a;->b:Lo0/a$a;

    .line 48
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 51
    invoke-static {}, Lo0/a;->a()J

    .line 54
    move-result-wide v1

    .line 55
    move-wide v10, v1

    .line 56
    goto :goto_2

    .line 57
    :cond_2
    move-wide/from16 v10, p7

    .line 59
    :goto_2
    and-int/lit8 v1, v0, 0x10

    .line 61
    if-eqz v1, :cond_3

    .line 63
    sget-object v1, Landroidx/compose/ui/graphics/drawscope/m;->b:Landroidx/compose/ui/graphics/drawscope/m;

    .line 65
    move-object v12, v1

    .line 66
    goto :goto_3

    .line 67
    :cond_3
    move-object/from16 v12, p9

    .line 69
    :goto_3
    and-int/lit8 v1, v0, 0x20

    .line 71
    if-eqz v1, :cond_4

    .line 73
    const/high16 v1, 0x3f800000    # 1.0f

    .line 75
    move v13, v1

    .line 76
    goto :goto_4

    .line 77
    :cond_4
    move/from16 v13, p10

    .line 79
    :goto_4
    and-int/lit8 v1, v0, 0x40

    .line 81
    if-eqz v1, :cond_5

    .line 83
    const/4 v1, 0x0

    .line 84
    move-object v14, v1

    .line 85
    goto :goto_5

    .line 86
    :cond_5
    move-object/from16 v14, p11

    .line 88
    :goto_5
    and-int/lit16 v0, v0, 0x80

    .line 90
    if-eqz v0, :cond_6

    .line 92
    sget-object v0, Landroidx/compose/ui/graphics/drawscope/f;->R:Landroidx/compose/ui/graphics/drawscope/f$a;

    .line 94
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/drawscope/f$a;->a()I

    .line 97
    move-result v0

    .line 98
    move v15, v0

    .line 99
    :goto_6
    move-wide/from16 v4, p1

    .line 101
    goto :goto_7

    .line 102
    :cond_6
    move/from16 v15, p12

    .line 104
    goto :goto_6

    .line 105
    :goto_7
    invoke-interface/range {v3 .. v15}, Landroidx/compose/ui/graphics/drawscope/f;->p8(JJJJLandroidx/compose/ui/graphics/drawscope/i;FLandroidx/compose/ui/graphics/i2;I)V

    .line 108
    return-void

    .line 109
    :cond_7
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 111
    const-string v1, "Super calls with default arguments not supported in this target, function: drawRoundRect-u-Aw5IA"

    .line 113
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 116
    throw v0
.end method

.method public static ib(Landroidx/compose/ui/graphics/drawscope/f;Ljava/util/List;ILandroidx/compose/ui/graphics/x1;FILandroidx/compose/ui/graphics/e4;FLandroidx/compose/ui/graphics/i2;IILjava/lang/Object;)V
    .locals 12

    .prologue
    .line 1
    move/from16 v0, p10

    .line 3
    if-nez p11, :cond_6

    .line 5
    and-int/lit8 v1, v0, 0x8

    .line 7
    if-eqz v1, :cond_0

    .line 9
    const/4 v1, 0x0

    .line 10
    move v6, v1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    move/from16 v6, p4

    .line 14
    :goto_0
    and-int/lit8 v1, v0, 0x10

    .line 16
    if-eqz v1, :cond_1

    .line 18
    sget-object v1, Landroidx/compose/ui/graphics/n5;->b:Landroidx/compose/ui/graphics/n5$a;

    .line 20
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    invoke-static {}, Landroidx/compose/ui/graphics/n5;->a()I

    .line 26
    move-result v1

    .line 27
    move v7, v1

    .line 28
    goto :goto_1

    .line 29
    :cond_1
    move/from16 v7, p5

    .line 31
    :goto_1
    and-int/lit8 v1, v0, 0x20

    .line 33
    const/4 v2, 0x0

    .line 34
    if-eqz v1, :cond_2

    .line 36
    move-object v8, v2

    .line 37
    goto :goto_2

    .line 38
    :cond_2
    move-object/from16 v8, p6

    .line 40
    :goto_2
    and-int/lit8 v1, v0, 0x40

    .line 42
    if-eqz v1, :cond_3

    .line 44
    const/high16 v1, 0x3f800000    # 1.0f

    .line 46
    move v9, v1

    .line 47
    goto :goto_3

    .line 48
    :cond_3
    move/from16 v9, p7

    .line 50
    :goto_3
    and-int/lit16 v1, v0, 0x80

    .line 52
    if-eqz v1, :cond_4

    .line 54
    move-object v10, v2

    .line 55
    goto :goto_4

    .line 56
    :cond_4
    move-object/from16 v10, p8

    .line 58
    :goto_4
    and-int/lit16 v0, v0, 0x100

    .line 60
    if-eqz v0, :cond_5

    .line 62
    sget-object v0, Landroidx/compose/ui/graphics/drawscope/f;->R:Landroidx/compose/ui/graphics/drawscope/f$a;

    .line 64
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/drawscope/f$a;->a()I

    .line 67
    move-result v0

    .line 68
    move v11, v0

    .line 69
    :goto_5
    move-object v2, p0

    .line 70
    move-object v3, p1

    .line 71
    move v4, p2

    .line 72
    move-object v5, p3

    .line 73
    goto :goto_6

    .line 74
    :cond_5
    move/from16 v11, p9

    .line 76
    goto :goto_5

    .line 77
    :goto_6
    invoke-interface/range {v2 .. v11}, Landroidx/compose/ui/graphics/drawscope/f;->K1(Ljava/util/List;ILandroidx/compose/ui/graphics/x1;FILandroidx/compose/ui/graphics/e4;FLandroidx/compose/ui/graphics/i2;I)V

    .line 80
    return-void

    .line 81
    :cond_6
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 83
    const-string p1, "Super calls with default arguments not supported in this target, function: drawPoints-Gsft0Ws"

    .line 85
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 88
    throw p0
.end method

.method public static j4(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/graphics/l3;JJJJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;IILjava/lang/Object;)V
    .locals 12

    .prologue
    .line 1
    move/from16 v0, p14

    .line 3
    if-nez p15, :cond_8

    .line 5
    and-int/lit8 v1, v0, 0x2

    .line 7
    if-eqz v1, :cond_0

    .line 9
    sget-object v1, Landroidx/compose/ui/unit/r;->b:Landroidx/compose/ui/unit/r$a;

    .line 11
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    invoke-static {}, Landroidx/compose/ui/unit/r;->b()J

    .line 17
    move-result-wide v1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move-wide v1, p2

    .line 20
    :goto_0
    and-int/lit8 v3, v0, 0x4

    .line 22
    if-eqz v3, :cond_1

    .line 24
    invoke-interface {p1}, Landroidx/compose/ui/graphics/l3;->getWidth()I

    .line 27
    move-result v3

    .line 28
    invoke-interface {p1}, Landroidx/compose/ui/graphics/l3;->getHeight()I

    .line 31
    move-result v4

    .line 32
    int-to-long v5, v3

    .line 33
    const/16 v3, 0x20

    .line 35
    shl-long/2addr v5, v3

    .line 36
    int-to-long v3, v4

    .line 37
    const-wide v7, 0xffffffffL

    .line 42
    and-long/2addr v3, v7

    .line 43
    or-long/2addr v3, v5

    .line 44
    goto :goto_1

    .line 45
    :cond_1
    move-wide/from16 v3, p4

    .line 47
    :goto_1
    and-int/lit8 v5, v0, 0x8

    .line 49
    if-eqz v5, :cond_2

    .line 51
    sget-object v5, Landroidx/compose/ui/unit/r;->b:Landroidx/compose/ui/unit/r$a;

    .line 53
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 56
    invoke-static {}, Landroidx/compose/ui/unit/r;->b()J

    .line 59
    move-result-wide v5

    .line 60
    goto :goto_2

    .line 61
    :cond_2
    move-wide/from16 v5, p6

    .line 63
    :goto_2
    and-int/lit8 v7, v0, 0x10

    .line 65
    if-eqz v7, :cond_3

    .line 67
    move-wide v7, v3

    .line 68
    goto :goto_3

    .line 69
    :cond_3
    move-wide/from16 v7, p8

    .line 71
    :goto_3
    and-int/lit8 v9, v0, 0x20

    .line 73
    if-eqz v9, :cond_4

    .line 75
    const/high16 v9, 0x3f800000    # 1.0f

    .line 77
    goto :goto_4

    .line 78
    :cond_4
    move/from16 v9, p10

    .line 80
    :goto_4
    and-int/lit8 v10, v0, 0x40

    .line 82
    if-eqz v10, :cond_5

    .line 84
    sget-object v10, Landroidx/compose/ui/graphics/drawscope/m;->b:Landroidx/compose/ui/graphics/drawscope/m;

    .line 86
    goto :goto_5

    .line 87
    :cond_5
    move-object/from16 v10, p11

    .line 89
    :goto_5
    and-int/lit16 v11, v0, 0x80

    .line 91
    if-eqz v11, :cond_6

    .line 93
    const/4 v11, 0x0

    .line 94
    goto :goto_6

    .line 95
    :cond_6
    move-object/from16 v11, p12

    .line 97
    :goto_6
    and-int/lit16 v0, v0, 0x100

    .line 99
    if-eqz v0, :cond_7

    .line 101
    sget-object v0, Landroidx/compose/ui/graphics/drawscope/f;->R:Landroidx/compose/ui/graphics/drawscope/f$a;

    .line 103
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/drawscope/f$a;->a()I

    .line 106
    move-result v0

    .line 107
    move/from16 p15, v0

    .line 109
    :goto_7
    move-object p2, p0

    .line 110
    move-object p3, p1

    .line 111
    move-wide/from16 p4, v1

    .line 113
    move-wide/from16 p6, v3

    .line 115
    move-wide/from16 p8, v5

    .line 117
    move-wide/from16 p10, v7

    .line 119
    move/from16 p12, v9

    .line 121
    move-object/from16 p13, v10

    .line 123
    move-object/from16 p14, v11

    .line 125
    goto :goto_8

    .line 126
    :cond_7
    move/from16 p15, p13

    .line 128
    goto :goto_7

    .line 129
    :goto_8
    invoke-interface/range {p2 .. p15}, Landroidx/compose/ui/graphics/drawscope/f;->R8(Landroidx/compose/ui/graphics/l3;JJJJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V

    .line 132
    return-void

    .line 133
    :cond_8
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 135
    const-string v1, "Super calls with default arguments not supported in this target, function: drawImage-9jGpkUE"

    .line 137
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 140
    throw v0
.end method

.method public static k8(Landroidx/compose/ui/graphics/drawscope/f;JJJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;IILjava/lang/Object;)V
    .locals 13

    .prologue
    .line 1
    if-nez p12, :cond_6

    .line 3
    and-int/lit8 v0, p11, 0x2

    .line 5
    if-eqz v0, :cond_0

    .line 7
    sget-object v0, Lo0/g;->b:Lo0/g$a;

    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    invoke-static {}, Lo0/g;->c()J

    .line 15
    move-result-wide v0

    .line 16
    move-wide v5, v0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    move-wide/from16 v5, p3

    .line 20
    :goto_0
    and-int/lit8 v0, p11, 0x4

    .line 22
    if-eqz v0, :cond_1

    .line 24
    invoke-interface {p0}, Landroidx/compose/ui/graphics/drawscope/f;->e()J

    .line 27
    move-result-wide v0

    .line 28
    invoke-direct {p0, v0, v1, v5, v6}, Landroidx/compose/ui/graphics/drawscope/f;->ea(JJ)J

    .line 31
    move-result-wide v0

    .line 32
    move-wide v7, v0

    .line 33
    goto :goto_1

    .line 34
    :cond_1
    move-wide/from16 v7, p5

    .line 36
    :goto_1
    and-int/lit8 v0, p11, 0x8

    .line 38
    if-eqz v0, :cond_2

    .line 40
    const/high16 v0, 0x3f800000    # 1.0f

    .line 42
    move v9, v0

    .line 43
    goto :goto_2

    .line 44
    :cond_2
    move/from16 v9, p7

    .line 46
    :goto_2
    and-int/lit8 v0, p11, 0x10

    .line 48
    if-eqz v0, :cond_3

    .line 50
    sget-object v0, Landroidx/compose/ui/graphics/drawscope/m;->b:Landroidx/compose/ui/graphics/drawscope/m;

    .line 52
    move-object v10, v0

    .line 53
    goto :goto_3

    .line 54
    :cond_3
    move-object/from16 v10, p8

    .line 56
    :goto_3
    and-int/lit8 v0, p11, 0x20

    .line 58
    if-eqz v0, :cond_4

    .line 60
    const/4 v0, 0x0

    .line 61
    move-object v11, v0

    .line 62
    goto :goto_4

    .line 63
    :cond_4
    move-object/from16 v11, p9

    .line 65
    :goto_4
    and-int/lit8 v0, p11, 0x40

    .line 67
    if-eqz v0, :cond_5

    .line 69
    sget-object v0, Landroidx/compose/ui/graphics/drawscope/f;->R:Landroidx/compose/ui/graphics/drawscope/f$a;

    .line 71
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/drawscope/f$a;->a()I

    .line 74
    move-result v0

    .line 75
    move v12, v0

    .line 76
    :goto_5
    move-object v2, p0

    .line 77
    move-wide v3, p1

    .line 78
    goto :goto_6

    .line 79
    :cond_5
    move/from16 v12, p10

    .line 81
    goto :goto_5

    .line 82
    :goto_6
    invoke-interface/range {v2 .. v12}, Landroidx/compose/ui/graphics/drawscope/f;->k4(JJJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V

    .line 85
    return-void

    .line 86
    :cond_6
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 88
    const-string p1, "Super calls with default arguments not supported in this target, function: drawOval-n-J9OG0"

    .line 90
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 93
    throw p0
.end method

.method public static synthetic ka(Landroidx/compose/ui/graphics/drawscope/f;J)I
    .locals 0

    .prologue
    .line 1
    invoke-super {p0, p1, p2}, Landroidx/compose/ui/unit/e;->Ha(J)I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static lb(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/graphics/x1;JJJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;IILjava/lang/Object;)V
    .locals 10

    .prologue
    .line 1
    move/from16 v0, p12

    .line 3
    if-nez p13, :cond_7

    .line 5
    and-int/lit8 v1, v0, 0x2

    .line 7
    if-eqz v1, :cond_0

    .line 9
    sget-object v1, Lo0/g;->b:Lo0/g$a;

    .line 11
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    invoke-static {}, Lo0/g;->c()J

    .line 17
    move-result-wide v1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move-wide v1, p2

    .line 20
    :goto_0
    and-int/lit8 v3, v0, 0x4

    .line 22
    if-eqz v3, :cond_1

    .line 24
    invoke-interface {p0}, Landroidx/compose/ui/graphics/drawscope/f;->e()J

    .line 27
    move-result-wide v3

    .line 28
    invoke-direct {p0, v3, v4, v1, v2}, Landroidx/compose/ui/graphics/drawscope/f;->ea(JJ)J

    .line 31
    move-result-wide v3

    .line 32
    goto :goto_1

    .line 33
    :cond_1
    move-wide v3, p4

    .line 34
    :goto_1
    and-int/lit8 v5, v0, 0x8

    .line 36
    if-eqz v5, :cond_2

    .line 38
    sget-object v5, Lo0/a;->b:Lo0/a$a;

    .line 40
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 43
    invoke-static {}, Lo0/a;->a()J

    .line 46
    move-result-wide v5

    .line 47
    goto :goto_2

    .line 48
    :cond_2
    move-wide/from16 v5, p6

    .line 50
    :goto_2
    and-int/lit8 v7, v0, 0x10

    .line 52
    if-eqz v7, :cond_3

    .line 54
    const/high16 v7, 0x3f800000    # 1.0f

    .line 56
    goto :goto_3

    .line 57
    :cond_3
    move/from16 v7, p8

    .line 59
    :goto_3
    and-int/lit8 v8, v0, 0x20

    .line 61
    if-eqz v8, :cond_4

    .line 63
    sget-object v8, Landroidx/compose/ui/graphics/drawscope/m;->b:Landroidx/compose/ui/graphics/drawscope/m;

    .line 65
    goto :goto_4

    .line 66
    :cond_4
    move-object/from16 v8, p9

    .line 68
    :goto_4
    and-int/lit8 v9, v0, 0x40

    .line 70
    if-eqz v9, :cond_5

    .line 72
    const/4 v9, 0x0

    .line 73
    goto :goto_5

    .line 74
    :cond_5
    move-object/from16 v9, p10

    .line 76
    :goto_5
    and-int/lit16 v0, v0, 0x80

    .line 78
    if-eqz v0, :cond_6

    .line 80
    sget-object v0, Landroidx/compose/ui/graphics/drawscope/f;->R:Landroidx/compose/ui/graphics/drawscope/f$a;

    .line 82
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/drawscope/f$a;->a()I

    .line 85
    move-result v0

    .line 86
    move/from16 p13, v0

    .line 88
    :goto_6
    move-object p2, p0

    .line 89
    move-object p3, p1

    .line 90
    move-wide p4, v1

    .line 91
    move-wide/from16 p6, v3

    .line 93
    move-wide/from16 p8, v5

    .line 95
    move/from16 p10, v7

    .line 97
    move-object/from16 p11, v8

    .line 99
    move-object/from16 p12, v9

    .line 101
    goto :goto_7

    .line 102
    :cond_6
    move/from16 p13, p11

    .line 104
    goto :goto_6

    .line 105
    :goto_7
    invoke-interface/range {p2 .. p13}, Landroidx/compose/ui/graphics/drawscope/f;->fa(Landroidx/compose/ui/graphics/x1;JJJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V

    .line 108
    return-void

    .line 109
    :cond_7
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 111
    const-string v1, "Super calls with default arguments not supported in this target, function: drawRoundRect-ZuiqVtQ"

    .line 113
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 116
    throw v0
.end method

.method public static synthetic m2(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/graphics/d4;JFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;IILjava/lang/Object;)V
    .locals 8

    .prologue
    .line 1
    if-nez p9, :cond_4

    .line 3
    and-int/lit8 v0, p8, 0x4

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const/high16 p4, 0x3f800000    # 1.0f

    .line 9
    :cond_0
    move v4, p4

    .line 10
    and-int/lit8 p4, p8, 0x8

    .line 12
    if-eqz p4, :cond_1

    .line 14
    sget-object p5, Landroidx/compose/ui/graphics/drawscope/m;->b:Landroidx/compose/ui/graphics/drawscope/m;

    .line 16
    :cond_1
    move-object v5, p5

    .line 17
    and-int/lit8 p4, p8, 0x10

    .line 19
    if-eqz p4, :cond_2

    .line 21
    const/4 p6, 0x0

    .line 22
    :cond_2
    move-object v6, p6

    .line 23
    and-int/lit8 p4, p8, 0x20

    .line 25
    if-eqz p4, :cond_3

    .line 27
    sget-object p4, Landroidx/compose/ui/graphics/drawscope/f;->R:Landroidx/compose/ui/graphics/drawscope/f$a;

    .line 29
    invoke-virtual {p4}, Landroidx/compose/ui/graphics/drawscope/f$a;->a()I

    .line 32
    move-result p4

    .line 33
    move v7, p4

    .line 34
    :goto_0
    move-object v0, p0

    .line 35
    move-object v1, p1

    .line 36
    move-wide v2, p2

    .line 37
    goto :goto_1

    .line 38
    :cond_3
    move v7, p7

    .line 39
    goto :goto_0

    .line 40
    :goto_1
    invoke-interface/range {v0 .. v7}, Landroidx/compose/ui/graphics/drawscope/f;->T3(Landroidx/compose/ui/graphics/d4;JFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V

    .line 43
    return-void

    .line 44
    :cond_4
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 46
    const-string p1, "Super calls with default arguments not supported in this target, function: drawPath-LG529CI"

    .line 48
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 51
    throw p0
.end method

.method public static n1(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/graphics/x1;JJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;IILjava/lang/Object;)V
    .locals 8

    .prologue
    .line 1
    if-nez p11, :cond_6

    .line 3
    and-int/lit8 v0, p10, 0x2

    .line 5
    if-eqz v0, :cond_0

    .line 7
    sget-object v0, Lo0/g;->b:Lo0/g$a;

    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    invoke-static {}, Lo0/g;->c()J

    .line 15
    move-result-wide v0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move-wide v0, p2

    .line 18
    :goto_0
    and-int/lit8 v2, p10, 0x4

    .line 20
    if-eqz v2, :cond_1

    .line 22
    invoke-interface {p0}, Landroidx/compose/ui/graphics/drawscope/f;->e()J

    .line 25
    move-result-wide v2

    .line 26
    invoke-direct {p0, v2, v3, v0, v1}, Landroidx/compose/ui/graphics/drawscope/f;->ea(JJ)J

    .line 29
    move-result-wide v2

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    move-wide v2, p4

    .line 32
    :goto_1
    and-int/lit8 v4, p10, 0x8

    .line 34
    if-eqz v4, :cond_2

    .line 36
    const/high16 v4, 0x3f800000    # 1.0f

    .line 38
    goto :goto_2

    .line 39
    :cond_2
    move v4, p6

    .line 40
    :goto_2
    and-int/lit8 v5, p10, 0x10

    .line 42
    if-eqz v5, :cond_3

    .line 44
    sget-object v5, Landroidx/compose/ui/graphics/drawscope/m;->b:Landroidx/compose/ui/graphics/drawscope/m;

    .line 46
    goto :goto_3

    .line 47
    :cond_3
    move-object v5, p7

    .line 48
    :goto_3
    and-int/lit8 v6, p10, 0x20

    .line 50
    if-eqz v6, :cond_4

    .line 52
    const/4 v6, 0x0

    .line 53
    goto :goto_4

    .line 54
    :cond_4
    move-object/from16 v6, p8

    .line 56
    :goto_4
    and-int/lit8 v7, p10, 0x40

    .line 58
    if-eqz v7, :cond_5

    .line 60
    sget-object v7, Landroidx/compose/ui/graphics/drawscope/f;->R:Landroidx/compose/ui/graphics/drawscope/f$a;

    .line 62
    invoke-virtual {v7}, Landroidx/compose/ui/graphics/drawscope/f$a;->a()I

    .line 65
    move-result v7

    .line 66
    move/from16 p11, v7

    .line 68
    :goto_5
    move-object p2, p0

    .line 69
    move-object p3, p1

    .line 70
    move-wide p4, v0

    .line 71
    move-wide p6, v2

    .line 72
    move/from16 p8, v4

    .line 74
    move-object/from16 p9, v5

    .line 76
    move-object/from16 p10, v6

    .line 78
    goto :goto_6

    .line 79
    :cond_5
    move/from16 p11, p9

    .line 81
    goto :goto_5

    .line 82
    :goto_6
    invoke-interface/range {p2 .. p11}, Landroidx/compose/ui/graphics/drawscope/f;->ra(Landroidx/compose/ui/graphics/x1;JJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V

    .line 85
    return-void

    .line 86
    :cond_6
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 88
    const-string v1, "Super calls with default arguments not supported in this target, function: drawOval-AsUm42w"

    .line 90
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 93
    throw v0
.end method

.method public static nb(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/graphics/x1;JJFILandroidx/compose/ui/graphics/e4;FLandroidx/compose/ui/graphics/i2;IILjava/lang/Object;)V
    .locals 14

    .prologue
    .line 1
    move/from16 v0, p12

    .line 3
    if-nez p13, :cond_6

    .line 5
    and-int/lit8 v1, v0, 0x8

    .line 7
    if-eqz v1, :cond_0

    .line 9
    const/4 v1, 0x0

    .line 10
    move v8, v1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    move/from16 v8, p6

    .line 14
    :goto_0
    and-int/lit8 v1, v0, 0x10

    .line 16
    if-eqz v1, :cond_1

    .line 18
    sget-object v1, Landroidx/compose/ui/graphics/drawscope/n;->g:Landroidx/compose/ui/graphics/drawscope/n$a;

    .line 20
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    invoke-static {}, Landroidx/compose/ui/graphics/drawscope/n;->a()I

    .line 26
    move-result v1

    .line 27
    move v9, v1

    .line 28
    goto :goto_1

    .line 29
    :cond_1
    move/from16 v9, p7

    .line 31
    :goto_1
    and-int/lit8 v1, v0, 0x20

    .line 33
    const/4 v2, 0x0

    .line 34
    if-eqz v1, :cond_2

    .line 36
    move-object v10, v2

    .line 37
    goto :goto_2

    .line 38
    :cond_2
    move-object/from16 v10, p8

    .line 40
    :goto_2
    and-int/lit8 v1, v0, 0x40

    .line 42
    if-eqz v1, :cond_3

    .line 44
    const/high16 v1, 0x3f800000    # 1.0f

    .line 46
    move v11, v1

    .line 47
    goto :goto_3

    .line 48
    :cond_3
    move/from16 v11, p9

    .line 50
    :goto_3
    and-int/lit16 v1, v0, 0x80

    .line 52
    if-eqz v1, :cond_4

    .line 54
    move-object v12, v2

    .line 55
    goto :goto_4

    .line 56
    :cond_4
    move-object/from16 v12, p10

    .line 58
    :goto_4
    and-int/lit16 v0, v0, 0x100

    .line 60
    if-eqz v0, :cond_5

    .line 62
    sget-object v0, Landroidx/compose/ui/graphics/drawscope/f;->R:Landroidx/compose/ui/graphics/drawscope/f$a;

    .line 64
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/drawscope/f$a;->a()I

    .line 67
    move-result v0

    .line 68
    move v13, v0

    .line 69
    :goto_5
    move-object v2, p0

    .line 70
    move-object v3, p1

    .line 71
    move-wide/from16 v4, p2

    .line 73
    move-wide/from16 v6, p4

    .line 75
    goto :goto_6

    .line 76
    :cond_5
    move/from16 v13, p11

    .line 78
    goto :goto_5

    .line 79
    :goto_6
    invoke-interface/range {v2 .. v13}, Landroidx/compose/ui/graphics/drawscope/f;->Fa(Landroidx/compose/ui/graphics/x1;JJFILandroidx/compose/ui/graphics/e4;FLandroidx/compose/ui/graphics/i2;I)V

    .line 82
    return-void

    .line 83
    :cond_6
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 85
    const-string p1, "Super calls with default arguments not supported in this target, function: drawLine-1RTmtNc"

    .line 87
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 90
    throw p0
.end method

.method public static synthetic t3(Landroidx/compose/ui/graphics/drawscope/f;I)F
    .locals 0

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/compose/ui/unit/e;->I4(I)F

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static x4(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/graphics/x1;FFZJJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;IILjava/lang/Object;)V
    .locals 16

    .prologue
    .line 1
    move/from16 v0, p13

    .line 3
    if-nez p14, :cond_6

    .line 5
    and-int/lit8 v1, v0, 0x10

    .line 7
    if-eqz v1, :cond_0

    .line 9
    sget-object v1, Lo0/g;->b:Lo0/g$a;

    .line 11
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    invoke-static {}, Lo0/g;->c()J

    .line 17
    move-result-wide v1

    .line 18
    move-wide v8, v1

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    move-wide/from16 v8, p5

    .line 22
    :goto_0
    and-int/lit8 v1, v0, 0x20

    .line 24
    if-eqz v1, :cond_1

    .line 26
    invoke-interface/range {p0 .. p0}, Landroidx/compose/ui/graphics/drawscope/f;->e()J

    .line 29
    move-result-wide v1

    .line 30
    move-object/from16 v3, p0

    .line 32
    invoke-direct {v3, v1, v2, v8, v9}, Landroidx/compose/ui/graphics/drawscope/f;->ea(JJ)J

    .line 35
    move-result-wide v1

    .line 36
    move-wide v10, v1

    .line 37
    goto :goto_1

    .line 38
    :cond_1
    move-object/from16 v3, p0

    .line 40
    move-wide/from16 v10, p7

    .line 42
    :goto_1
    and-int/lit8 v1, v0, 0x40

    .line 44
    if-eqz v1, :cond_2

    .line 46
    const/high16 v1, 0x3f800000    # 1.0f

    .line 48
    move v12, v1

    .line 49
    goto :goto_2

    .line 50
    :cond_2
    move/from16 v12, p9

    .line 52
    :goto_2
    and-int/lit16 v1, v0, 0x80

    .line 54
    if-eqz v1, :cond_3

    .line 56
    sget-object v1, Landroidx/compose/ui/graphics/drawscope/m;->b:Landroidx/compose/ui/graphics/drawscope/m;

    .line 58
    move-object v13, v1

    .line 59
    goto :goto_3

    .line 60
    :cond_3
    move-object/from16 v13, p10

    .line 62
    :goto_3
    and-int/lit16 v1, v0, 0x100

    .line 64
    if-eqz v1, :cond_4

    .line 66
    const/4 v1, 0x0

    .line 67
    move-object v14, v1

    .line 68
    goto :goto_4

    .line 69
    :cond_4
    move-object/from16 v14, p11

    .line 71
    :goto_4
    and-int/lit16 v0, v0, 0x200

    .line 73
    if-eqz v0, :cond_5

    .line 75
    sget-object v0, Landroidx/compose/ui/graphics/drawscope/f;->R:Landroidx/compose/ui/graphics/drawscope/f$a;

    .line 77
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/drawscope/f$a;->a()I

    .line 80
    move-result v0

    .line 81
    move v15, v0

    .line 82
    :goto_5
    move-object/from16 v4, p1

    .line 84
    move/from16 v5, p2

    .line 86
    move/from16 v6, p3

    .line 88
    move/from16 v7, p4

    .line 90
    goto :goto_6

    .line 91
    :cond_5
    move/from16 v15, p12

    .line 93
    goto :goto_5

    .line 94
    :goto_6
    invoke-interface/range {v3 .. v15}, Landroidx/compose/ui/graphics/drawscope/f;->Q3(Landroidx/compose/ui/graphics/x1;FFZJJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V

    .line 97
    return-void

    .line 98
    :cond_6
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 100
    const-string v1, "Super calls with default arguments not supported in this target, function: drawArc-illE91I"

    .line 102
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 105
    throw v0
.end method

.method public static z6(Landroidx/compose/ui/graphics/drawscope/f;F)F
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/ui/unit/e;->a()F

    .line 4
    move-result p0

    .line 5
    mul-float/2addr p0, p1

    .line 6
    return p0
.end method


# virtual methods
.method public abstract Fa(Landroidx/compose/ui/graphics/x1;JJFILandroidx/compose/ui/graphics/e4;FLandroidx/compose/ui/graphics/i2;I)V
    .param p1    # Landroidx/compose/ui/graphics/x1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p8    # Landroidx/compose/ui/graphics/e4;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p9    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            to = 1.0
        .end annotation
    .end param
    .param p10    # Landroidx/compose/ui/graphics/i2;
        .annotation build Lqd/m;
        .end annotation
    .end param
.end method

.method public abstract J3(Landroidx/compose/ui/graphics/x1;JJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V
    .param p1    # Landroidx/compose/ui/graphics/x1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p6    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            to = 1.0
        .end annotation
    .end param
    .param p7    # Landroidx/compose/ui/graphics/drawscope/i;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p8    # Landroidx/compose/ui/graphics/i2;
        .annotation build Lqd/m;
        .end annotation
    .end param
.end method

.method public abstract K1(Ljava/util/List;ILandroidx/compose/ui/graphics/x1;FILandroidx/compose/ui/graphics/e4;FLandroidx/compose/ui/graphics/i2;I)V
    .param p1    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/ui/graphics/x1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/ui/graphics/e4;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p7    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            to = 1.0
        .end annotation
    .end param
    .param p8    # Landroidx/compose/ui/graphics/i2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lo0/g;",
            ">;I",
            "Landroidx/compose/ui/graphics/x1;",
            "FI",
            "Landroidx/compose/ui/graphics/e4;",
            "F",
            "Landroidx/compose/ui/graphics/i2;",
            "I)V"
        }
    .end annotation
.end method

.method public M4(Landroidx/compose/ui/graphics/layer/c;JLkotlin/jvm/functions/Function1;)V
    .locals 6
    .param p1    # Landroidx/compose/ui/graphics/layer/c;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/graphics/layer/c;",
            "J",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/graphics/drawscope/f;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/ui/graphics/drawscope/f;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 4
    move-result-object v2

    .line 5
    new-instance v5, Landroidx/compose/ui/graphics/drawscope/f$c;

    .line 7
    invoke-direct {v5, p0, p4}, Landroidx/compose/ui/graphics/drawscope/f$c;-><init>(Landroidx/compose/ui/graphics/drawscope/f;Lkotlin/jvm/functions/Function1;)V

    .line 10
    move-object v1, p0

    .line 11
    move-object v0, p1

    .line 12
    move-wide v3, p2

    .line 13
    invoke-virtual/range {v0 .. v5}, Landroidx/compose/ui/graphics/layer/c;->P(Landroidx/compose/ui/unit/e;Landroidx/compose/ui/unit/x;JLkotlin/jvm/functions/Function1;)V

    .line 16
    return-void
.end method

.method public abstract P3(JJJFILandroidx/compose/ui/graphics/e4;FLandroidx/compose/ui/graphics/i2;I)V
    .param p9    # Landroidx/compose/ui/graphics/e4;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p10    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            to = 1.0
        .end annotation
    .end param
    .param p11    # Landroidx/compose/ui/graphics/i2;
        .annotation build Lqd/m;
        .end annotation
    .end param
.end method

.method public abstract Q3(Landroidx/compose/ui/graphics/x1;FFZJJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V
    .param p1    # Landroidx/compose/ui/graphics/x1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p9    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            to = 1.0
        .end annotation
    .end param
    .param p10    # Landroidx/compose/ui/graphics/drawscope/i;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p11    # Landroidx/compose/ui/graphics/i2;
        .annotation build Lqd/m;
        .end annotation
    .end param
.end method

.method public abstract synthetic R8(Landroidx/compose/ui/graphics/l3;JJJJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V
    .param p10    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            to = 1.0
        .end annotation
    .end param
    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
        message = "Prefer usage of drawImage that consumes an optional FilterQuality parameter"
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "drawImage(image, srcOffset, srcSize, dstOffset, dstSize, alpha, style, colorFilter, blendMode, FilterQuality.Low)"
            imports = {
                "androidx.compose.ui.graphics.drawscope",
                "androidx.compose.ui.graphics.FilterQuality"
            }
        .end subannotation
    .end annotation
.end method

.method public abstract T3(Landroidx/compose/ui/graphics/d4;JFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V
    .param p1    # Landroidx/compose/ui/graphics/d4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            to = 1.0
        .end annotation
    .end param
    .param p5    # Landroidx/compose/ui/graphics/drawscope/i;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/ui/graphics/i2;
        .annotation build Lqd/m;
        .end annotation
    .end param
.end method

.method public abstract Ta(Landroidx/compose/ui/graphics/x1;FJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V
    .param p1    # Landroidx/compose/ui/graphics/x1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            to = 1.0
        .end annotation
    .end param
    .param p6    # Landroidx/compose/ui/graphics/drawscope/i;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p7    # Landroidx/compose/ui/graphics/i2;
        .annotation build Lqd/m;
        .end annotation
    .end param
.end method

.method public Ua(Landroidx/compose/ui/graphics/l3;JJJJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;II)V
    .locals 17
    .param p1    # Landroidx/compose/ui/graphics/l3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p10    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            to = 1.0
        .end annotation
    .end param
    .param p11    # Landroidx/compose/ui/graphics/drawscope/i;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p12    # Landroidx/compose/ui/graphics/i2;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    const/16 v15, 0x200

    .line 3
    const/16 v16, 0x0

    .line 5
    const/4 v14, 0x0

    .line 6
    move-object/from16 v0, p0

    .line 8
    move-object/from16 v1, p1

    .line 10
    move-wide/from16 v2, p2

    .line 12
    move-wide/from16 v4, p4

    .line 14
    move-wide/from16 v6, p6

    .line 16
    move-wide/from16 v8, p8

    .line 18
    move/from16 v10, p10

    .line 20
    move-object/from16 v11, p11

    .line 22
    move-object/from16 v12, p12

    .line 24
    move/from16 v13, p13

    .line 26
    invoke-static/range {v0 .. v16}, Landroidx/compose/ui/graphics/drawscope/f;->J0(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/graphics/l3;JJJJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;IIILjava/lang/Object;)V

    .line 29
    return-void
.end method

.method public d0()J
    .locals 2

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Landroidx/compose/ui/graphics/drawscope/d;->e()J

    .line 8
    move-result-wide v0

    .line 9
    invoke-static {v0, v1}, Lo0/o;->b(J)J

    .line 12
    move-result-wide v0

    .line 13
    return-wide v0
.end method

.method public e()J
    .locals 2

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Landroidx/compose/ui/graphics/drawscope/d;->e()J

    .line 8
    move-result-wide v0

    .line 9
    return-wide v0
.end method

.method public abstract fa(Landroidx/compose/ui/graphics/x1;JJJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V
    .param p1    # Landroidx/compose/ui/graphics/x1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p8    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            to = 1.0
        .end annotation
    .end param
    .param p9    # Landroidx/compose/ui/graphics/drawscope/i;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p10    # Landroidx/compose/ui/graphics/i2;
        .annotation build Lqd/m;
        .end annotation
    .end param
.end method

.method public abstract getLayoutDirection()Landroidx/compose/ui/unit/x;
    .annotation build Lqd/l;
    .end annotation
.end method

.method public abstract h2(Landroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/x1;FLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V
    .param p1    # Landroidx/compose/ui/graphics/d4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/graphics/x1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            to = 1.0
        .end annotation
    .end param
    .param p4    # Landroidx/compose/ui/graphics/drawscope/i;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/ui/graphics/i2;
        .annotation build Lqd/m;
        .end annotation
    .end param
.end method

.method public abstract h4(JFJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V
    .param p6    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            to = 1.0
        .end annotation
    .end param
    .param p7    # Landroidx/compose/ui/graphics/drawscope/i;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p8    # Landroidx/compose/ui/graphics/i2;
        .annotation build Lqd/m;
        .end annotation
    .end param
.end method

.method public abstract j5()Landroidx/compose/ui/graphics/drawscope/d;
    .annotation build Lqd/l;
    .end annotation
.end method

.method public abstract k4(JJJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V
    .param p7    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            to = 1.0
        .end annotation
    .end param
    .param p8    # Landroidx/compose/ui/graphics/drawscope/i;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p9    # Landroidx/compose/ui/graphics/i2;
        .annotation build Lqd/m;
        .end annotation
    .end param
.end method

.method public abstract p8(JJJJLandroidx/compose/ui/graphics/drawscope/i;FLandroidx/compose/ui/graphics/i2;I)V
    .param p9    # Landroidx/compose/ui/graphics/drawscope/i;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p10    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            to = 1.0
        .end annotation
    .end param
    .param p11    # Landroidx/compose/ui/graphics/i2;
        .annotation build Lqd/m;
        .end annotation
    .end param
.end method

.method public abstract r9(JJJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V
    .param p7    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            to = 1.0
        .end annotation
    .end param
    .param p8    # Landroidx/compose/ui/graphics/drawscope/i;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p9    # Landroidx/compose/ui/graphics/i2;
        .annotation build Lqd/m;
        .end annotation
    .end param
.end method

.method public abstract ra(Landroidx/compose/ui/graphics/x1;JJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V
    .param p1    # Landroidx/compose/ui/graphics/x1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p6    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            to = 1.0
        .end annotation
    .end param
    .param p7    # Landroidx/compose/ui/graphics/drawscope/i;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p8    # Landroidx/compose/ui/graphics/i2;
        .annotation build Lqd/m;
        .end annotation
    .end param
.end method

.method public abstract u4(JFFZJJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V
    .param p10    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            to = 1.0
        .end annotation
    .end param
    .param p11    # Landroidx/compose/ui/graphics/drawscope/i;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p12    # Landroidx/compose/ui/graphics/i2;
        .annotation build Lqd/m;
        .end annotation
    .end param
.end method

.method public abstract x3(Landroidx/compose/ui/graphics/l3;JFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V
    .param p1    # Landroidx/compose/ui/graphics/l3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            to = 1.0
        .end annotation
    .end param
    .param p5    # Landroidx/compose/ui/graphics/drawscope/i;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/ui/graphics/i2;
        .annotation build Lqd/m;
        .end annotation
    .end param
.end method

.method public abstract ya(Ljava/util/List;IJFILandroidx/compose/ui/graphics/e4;FLandroidx/compose/ui/graphics/i2;I)V
    .param p1    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p7    # Landroidx/compose/ui/graphics/e4;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p8    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            to = 1.0
        .end annotation
    .end param
    .param p9    # Landroidx/compose/ui/graphics/i2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lo0/g;",
            ">;IJFI",
            "Landroidx/compose/ui/graphics/e4;",
            "F",
            "Landroidx/compose/ui/graphics/i2;",
            "I)V"
        }
    .end annotation
.end method
