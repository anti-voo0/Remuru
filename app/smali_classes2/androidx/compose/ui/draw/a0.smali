.class final Landroidx/compose/ui/draw/a0;
.super Landroidx/compose/ui/g0$d;
.source "PainterModifier.kt"

# interfaces
.implements Landroidx/compose/ui/node/g0;
.implements Landroidx/compose/ui/node/t;


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nPainterModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PainterModifier.kt\nandroidx/compose/ui/draw/PainterNode\n+ 2 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 3 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 7 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 8 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 9 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n*L\n1#1,364:1\n136#2:365\n33#2:378\n33#2:401\n33#2:431\n57#3:366\n57#3:369\n61#3:372\n61#3:375\n57#3:382\n61#3:385\n57#3:387\n61#3:394\n57#3:405\n61#3:412\n57#3:419\n57#3:422\n61#3:425\n61#3:428\n57#3:435\n61#3:438\n57#3:440\n61#3:447\n57#3:451\n61#3:458\n57#3:469\n61#3:473\n60#4:367\n60#4:370\n70#4:373\n70#4:376\n53#4,3:379\n60#4:383\n70#4:386\n60#4:388\n70#4:395\n53#4,3:402\n60#4:406\n70#4:413\n60#4:420\n60#4:423\n70#4:426\n70#4:429\n53#4,3:432\n60#4:436\n70#4:439\n60#4:441\n70#4:448\n80#4:450\n60#4:452\n70#4:459\n80#4:461\n60#4:470\n70#4:474\n23#5:368\n23#5:371\n23#5:374\n23#5:377\n23#5:384\n23#5,5:389\n23#5,5:396\n23#5,5:407\n23#5,5:414\n23#5:421\n23#5:424\n23#5:427\n23#5:430\n23#5:437\n23#5,5:442\n23#5,5:453\n23#5:471\n23#5:475\n30#6:449\n30#6:460\n120#7,3:462\n124#7,3:466\n1#8:465\n139#9:472\n139#9:476\n*S KotlinDebug\n*F\n+ 1 PainterModifier.kt\nandroidx/compose/ui/draw/PainterNode\n*L\n162#1:365\n245#1:378\n289#1:401\n318#1:431\n233#1:366\n235#1:369\n240#1:372\n242#1:375\n246#1:382\n246#1:385\n272#1:387\n279#1:394\n297#1:405\n298#1:412\n306#1:419\n308#1:422\n313#1:425\n315#1:428\n323#1:435\n323#1:438\n331#1:440\n331#1:447\n332#1:451\n332#1:458\n351#1:469\n354#1:473\n233#1:367\n235#1:370\n240#1:373\n242#1:376\n245#1:379,3\n246#1:383\n246#1:386\n272#1:388\n279#1:395\n289#1:402,3\n297#1:406\n298#1:413\n306#1:420\n308#1:423\n313#1:426\n315#1:429\n318#1:432,3\n323#1:436\n323#1:439\n331#1:441\n331#1:448\n331#1:450\n332#1:452\n332#1:459\n332#1:461\n351#1:470\n354#1:474\n233#1:368\n235#1:371\n240#1:374\n242#1:377\n246#1:384\n272#1:389,5\n279#1:396,5\n297#1:407,5\n298#1:414,5\n306#1:421\n308#1:424\n313#1:427\n315#1:430\n323#1:437\n331#1:442,5\n332#1:453,5\n351#1:471\n354#1:475\n331#1:449\n332#1:460\n343#1:462,3\n343#1:466,3\n351#1:472\n354#1:476\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008+\u0008\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003BA\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0008\u0008\u0002\u0010\t\u001a\u00020\u0008\u0012\u0008\u0008\u0002\u0010\u000b\u001a\u00020\n\u0012\u0008\u0008\u0002\u0010\r\u001a\u00020\u000c\u0012\n\u0008\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0002\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0016H\u0002\u00a2\u0006\u0004\u0008\u0018\u0010\u0015J\u0013\u0010\u0019\u001a\u00020\u0006*\u00020\u0012H\u0002\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u0006*\u00020\u0012H\u0002\u00a2\u0006\u0004\u0008\u001b\u0010\u001aJ#\u0010 \u001a\u00020\u001f*\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016\u00a2\u0006\u0004\u0008 \u0010!J#\u0010&\u001a\u00020$*\u00020\"2\u0006\u0010\u001e\u001a\u00020#2\u0006\u0010%\u001a\u00020$H\u0016\u00a2\u0006\u0004\u0008&\u0010\'J#\u0010(\u001a\u00020$*\u00020\"2\u0006\u0010\u001e\u001a\u00020#2\u0006\u0010%\u001a\u00020$H\u0016\u00a2\u0006\u0004\u0008(\u0010\'J#\u0010*\u001a\u00020$*\u00020\"2\u0006\u0010\u001e\u001a\u00020#2\u0006\u0010)\u001a\u00020$H\u0016\u00a2\u0006\u0004\u0008*\u0010\'J#\u0010+\u001a\u00020$*\u00020\"2\u0006\u0010\u001e\u001a\u00020#2\u0006\u0010)\u001a\u00020$H\u0016\u00a2\u0006\u0004\u0008+\u0010\'J\u0013\u0010.\u001a\u00020-*\u00020,H\u0016\u00a2\u0006\u0004\u0008.\u0010/J\u000f\u00101\u001a\u000200H\u0016\u00a2\u0006\u0004\u00081\u00102R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u00083\u00104\u001a\u0004\u00085\u00106\"\u0004\u00087\u00108R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u00089\u0010:\u001a\u0004\u0008;\u0010<\"\u0004\u0008=\u0010>R\"\u0010\t\u001a\u00020\u00088\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008?\u0010@\u001a\u0004\u0008A\u0010B\"\u0004\u0008C\u0010DR\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008E\u0010F\u001a\u0004\u0008G\u0010H\"\u0004\u0008I\u0010JR\"\u0010\r\u001a\u00020\u000c8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008K\u0010L\u001a\u0004\u0008M\u0010N\"\u0004\u0008O\u0010PR$\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008Q\u0010R\u001a\u0004\u0008S\u0010T\"\u0004\u0008U\u0010VR\u0014\u0010X\u001a\u00020\u00068BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008W\u0010<R\u0014\u0010Z\u001a\u00020\u00068VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008Y\u0010<\u00a8\u0006["
    }
    d2 = {
        "Landroidx/compose/ui/draw/a0;",
        "Landroidx/compose/ui/node/g0;",
        "Landroidx/compose/ui/g0$d;",
        "Landroidx/compose/ui/node/t;",
        "Landroidx/compose/ui/graphics/painter/e;",
        "painter",
        "",
        "sizeToIntrinsics",
        "Landroidx/compose/ui/e;",
        "alignment",
        "Landroidx/compose/ui/layout/n;",
        "contentScale",
        "",
        "alpha",
        "Landroidx/compose/ui/graphics/i2;",
        "colorFilter",
        "<init>",
        "(Landroidx/compose/ui/graphics/painter/e;ZLandroidx/compose/ui/e;Landroidx/compose/ui/layout/n;FLandroidx/compose/ui/graphics/i2;)V",
        "Lo0/n;",
        "dstSize",
        "gc",
        "(J)J",
        "Landroidx/compose/ui/unit/c;",
        "constraints",
        "oc",
        "nc",
        "(J)Z",
        "mc",
        "Landroidx/compose/ui/layout/h1;",
        "Landroidx/compose/ui/layout/e1;",
        "measurable",
        "Landroidx/compose/ui/layout/g1;",
        "i",
        "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;",
        "Landroidx/compose/ui/layout/b0;",
        "Landroidx/compose/ui/layout/a0;",
        "",
        "height",
        "Y",
        "(Landroidx/compose/ui/layout/b0;Landroidx/compose/ui/layout/a0;I)I",
        "b0",
        "width",
        "q0",
        "j0",
        "Landroidx/compose/ui/graphics/drawscope/c;",
        "",
        "S",
        "(Landroidx/compose/ui/graphics/drawscope/c;)V",
        "",
        "toString",
        "()Ljava/lang/String;",
        "p",
        "Landroidx/compose/ui/graphics/painter/e;",
        "jc",
        "()Landroidx/compose/ui/graphics/painter/e;",
        "rc",
        "(Landroidx/compose/ui/graphics/painter/e;)V",
        "q",
        "Z",
        "kc",
        "()Z",
        "sc",
        "(Z)V",
        "r",
        "Landroidx/compose/ui/e;",
        "hc",
        "()Landroidx/compose/ui/e;",
        "pc",
        "(Landroidx/compose/ui/e;)V",
        "s",
        "Landroidx/compose/ui/layout/n;",
        "ic",
        "()Landroidx/compose/ui/layout/n;",
        "qc",
        "(Landroidx/compose/ui/layout/n;)V",
        "t",
        "F",
        "getAlpha",
        "()F",
        "setAlpha",
        "(F)V",
        "u",
        "Landroidx/compose/ui/graphics/i2;",
        "g",
        "()Landroidx/compose/ui/graphics/i2;",
        "k",
        "(Landroidx/compose/ui/graphics/i2;)V",
        "lc",
        "useIntrinsicSize",
        "Ib",
        "shouldAutoInvalidate",
        "ui"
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
        "SMAP\nPainterModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PainterModifier.kt\nandroidx/compose/ui/draw/PainterNode\n+ 2 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 3 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 7 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 8 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 9 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n*L\n1#1,364:1\n136#2:365\n33#2:378\n33#2:401\n33#2:431\n57#3:366\n57#3:369\n61#3:372\n61#3:375\n57#3:382\n61#3:385\n57#3:387\n61#3:394\n57#3:405\n61#3:412\n57#3:419\n57#3:422\n61#3:425\n61#3:428\n57#3:435\n61#3:438\n57#3:440\n61#3:447\n57#3:451\n61#3:458\n57#3:469\n61#3:473\n60#4:367\n60#4:370\n70#4:373\n70#4:376\n53#4,3:379\n60#4:383\n70#4:386\n60#4:388\n70#4:395\n53#4,3:402\n60#4:406\n70#4:413\n60#4:420\n60#4:423\n70#4:426\n70#4:429\n53#4,3:432\n60#4:436\n70#4:439\n60#4:441\n70#4:448\n80#4:450\n60#4:452\n70#4:459\n80#4:461\n60#4:470\n70#4:474\n23#5:368\n23#5:371\n23#5:374\n23#5:377\n23#5:384\n23#5,5:389\n23#5,5:396\n23#5,5:407\n23#5,5:414\n23#5:421\n23#5:424\n23#5:427\n23#5:430\n23#5:437\n23#5,5:442\n23#5,5:453\n23#5:471\n23#5:475\n30#6:449\n30#6:460\n120#7,3:462\n124#7,3:466\n1#8:465\n139#9:472\n139#9:476\n*S KotlinDebug\n*F\n+ 1 PainterModifier.kt\nandroidx/compose/ui/draw/PainterNode\n*L\n162#1:365\n245#1:378\n289#1:401\n318#1:431\n233#1:366\n235#1:369\n240#1:372\n242#1:375\n246#1:382\n246#1:385\n272#1:387\n279#1:394\n297#1:405\n298#1:412\n306#1:419\n308#1:422\n313#1:425\n315#1:428\n323#1:435\n323#1:438\n331#1:440\n331#1:447\n332#1:451\n332#1:458\n351#1:469\n354#1:473\n233#1:367\n235#1:370\n240#1:373\n242#1:376\n245#1:379,3\n246#1:383\n246#1:386\n272#1:388\n279#1:395\n289#1:402,3\n297#1:406\n298#1:413\n306#1:420\n308#1:423\n313#1:426\n315#1:429\n318#1:432,3\n323#1:436\n323#1:439\n331#1:441\n331#1:448\n331#1:450\n332#1:452\n332#1:459\n332#1:461\n351#1:470\n354#1:474\n233#1:368\n235#1:371\n240#1:374\n242#1:377\n246#1:384\n272#1:389,5\n279#1:396,5\n297#1:407,5\n298#1:414,5\n306#1:421\n308#1:424\n313#1:427\n315#1:430\n323#1:437\n331#1:442,5\n332#1:453,5\n351#1:471\n354#1:475\n331#1:449\n332#1:460\n343#1:462,3\n343#1:466,3\n351#1:472\n354#1:476\n*E\n"
    }
.end annotation


# instance fields
.field private p:Landroidx/compose/ui/graphics/painter/e;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private q:Z

.field private r:Landroidx/compose/ui/e;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private s:Landroidx/compose/ui/layout/n;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private t:F

.field private u:Landroidx/compose/ui/graphics/i2;
    .annotation build Lqd/m;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/compose/ui/graphics/painter/e;ZLandroidx/compose/ui/e;Landroidx/compose/ui/layout/n;FLandroidx/compose/ui/graphics/i2;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/graphics/painter/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/ui/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/ui/layout/n;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/ui/graphics/i2;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/g0$d;-><init>()V

    .line 2
    iput-object p1, p0, Landroidx/compose/ui/draw/a0;->p:Landroidx/compose/ui/graphics/painter/e;

    .line 3
    iput-boolean p2, p0, Landroidx/compose/ui/draw/a0;->q:Z

    .line 4
    iput-object p3, p0, Landroidx/compose/ui/draw/a0;->r:Landroidx/compose/ui/e;

    .line 5
    iput-object p4, p0, Landroidx/compose/ui/draw/a0;->s:Landroidx/compose/ui/layout/n;

    .line 6
    iput p5, p0, Landroidx/compose/ui/draw/a0;->t:F

    .line 7
    iput-object p6, p0, Landroidx/compose/ui/draw/a0;->u:Landroidx/compose/ui/graphics/i2;

    return-void
.end method

.method public synthetic constructor <init>(Landroidx/compose/ui/graphics/painter/e;ZLandroidx/compose/ui/e;Landroidx/compose/ui/layout/n;FLandroidx/compose/ui/graphics/i2;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 7

    .prologue
    and-int/lit8 p8, p7, 0x4

    if-eqz p8, :cond_0

    .line 8
    sget-object p3, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    invoke-virtual {p3}, Landroidx/compose/ui/e$a;->i()Landroidx/compose/ui/e;

    move-result-object p3

    :cond_0
    move-object v3, p3

    and-int/lit8 p3, p7, 0x8

    if-eqz p3, :cond_1

    .line 9
    sget-object p3, Landroidx/compose/ui/layout/n;->a:Landroidx/compose/ui/layout/n$a;

    invoke-virtual {p3}, Landroidx/compose/ui/layout/n$a;->k()Landroidx/compose/ui/layout/n;

    move-result-object p4

    :cond_1
    move-object v4, p4

    and-int/lit8 p3, p7, 0x10

    if-eqz p3, :cond_2

    const/high16 p5, 0x3f800000    # 1.0f

    :cond_2
    move v5, p5

    and-int/lit8 p3, p7, 0x20

    if-eqz p3, :cond_3

    const/4 p6, 0x0

    :cond_3
    move-object v0, p0

    move-object v1, p1

    move v2, p2

    move-object v6, p6

    .line 10
    invoke-direct/range {v0 .. v6}, Landroidx/compose/ui/draw/a0;-><init>(Landroidx/compose/ui/graphics/painter/e;ZLandroidx/compose/ui/e;Landroidx/compose/ui/layout/n;FLandroidx/compose/ui/graphics/i2;)V

    return-void
.end method

.method private final gc(J)J
    .locals 9

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/draw/a0;->lc()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    return-wide p1

    .line 8
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/draw/a0;->p:Landroidx/compose/ui/graphics/painter/e;

    .line 10
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/painter/e;->i()J

    .line 13
    move-result-wide v0

    .line 14
    invoke-direct {p0, v0, v1}, Landroidx/compose/ui/draw/a0;->nc(J)Z

    .line 17
    move-result v0

    .line 18
    const/16 v1, 0x20

    .line 20
    if-nez v0, :cond_1

    .line 22
    shr-long v2, p1, v1

    .line 24
    long-to-int v0, v2

    .line 25
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 28
    move-result v0

    .line 29
    goto :goto_0

    .line 30
    :cond_1
    iget-object v0, p0, Landroidx/compose/ui/draw/a0;->p:Landroidx/compose/ui/graphics/painter/e;

    .line 32
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/painter/e;->i()J

    .line 35
    move-result-wide v2

    .line 36
    shr-long/2addr v2, v1

    .line 37
    long-to-int v0, v2

    .line 38
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 41
    move-result v0

    .line 42
    :goto_0
    iget-object v2, p0, Landroidx/compose/ui/draw/a0;->p:Landroidx/compose/ui/graphics/painter/e;

    .line 44
    invoke-virtual {v2}, Landroidx/compose/ui/graphics/painter/e;->i()J

    .line 47
    move-result-wide v2

    .line 48
    invoke-direct {p0, v2, v3}, Landroidx/compose/ui/draw/a0;->mc(J)Z

    .line 51
    move-result v2

    .line 52
    const-wide v3, 0xffffffffL

    .line 57
    if-nez v2, :cond_2

    .line 59
    and-long v5, p1, v3

    .line 61
    long-to-int v2, v5

    .line 62
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 65
    move-result v2

    .line 66
    goto :goto_1

    .line 67
    :cond_2
    iget-object v2, p0, Landroidx/compose/ui/draw/a0;->p:Landroidx/compose/ui/graphics/painter/e;

    .line 69
    invoke-virtual {v2}, Landroidx/compose/ui/graphics/painter/e;->i()J

    .line 72
    move-result-wide v5

    .line 73
    and-long/2addr v5, v3

    .line 74
    long-to-int v2, v5

    .line 75
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 78
    move-result v2

    .line 79
    :goto_1
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 82
    move-result v0

    .line 83
    int-to-long v5, v0

    .line 84
    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 87
    move-result v0

    .line 88
    int-to-long v7, v0

    .line 89
    shl-long/2addr v5, v1

    .line 90
    and-long/2addr v7, v3

    .line 91
    or-long/2addr v5, v7

    .line 92
    shr-long v0, p1, v1

    .line 94
    long-to-int v0, v0

    .line 95
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 98
    move-result v0

    .line 99
    const/4 v1, 0x0

    .line 100
    cmpg-float v0, v0, v1

    .line 102
    if-nez v0, :cond_3

    .line 104
    goto :goto_2

    .line 105
    :cond_3
    and-long v2, p1, v3

    .line 107
    long-to-int v0, v2

    .line 108
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 111
    move-result v0

    .line 112
    cmpg-float v0, v0, v1

    .line 114
    if-nez v0, :cond_4

    .line 116
    :goto_2
    sget-object p1, Lo0/n;->b:Lo0/n$a;

    .line 118
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 121
    invoke-static {}, Lo0/n;->b()J

    .line 124
    move-result-wide p1

    .line 125
    return-wide p1

    .line 126
    :cond_4
    iget-object v0, p0, Landroidx/compose/ui/draw/a0;->s:Landroidx/compose/ui/layout/n;

    .line 128
    invoke-interface {v0, v5, v6, p1, p2}, Landroidx/compose/ui/layout/n;->a(JJ)J

    .line 131
    move-result-wide p1

    .line 132
    invoke-static {v5, v6, p1, p2}, Landroidx/compose/ui/layout/i3;->i(JJ)J

    .line 135
    move-result-wide p1

    .line 136
    return-wide p1
.end method

.method private final lc()Z
    .locals 4

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/draw/a0;->q:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/compose/ui/draw/a0;->p:Landroidx/compose/ui/graphics/painter/e;

    .line 7
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/painter/e;->i()J

    .line 10
    move-result-wide v0

    .line 11
    const-wide v2, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 16
    cmp-long v0, v0, v2

    .line 18
    if-eqz v0, :cond_0

    .line 20
    const/4 v0, 0x1

    .line 21
    return v0

    .line 22
    :cond_0
    const/4 v0, 0x0

    .line 23
    return v0
.end method

.method private final mc(J)Z
    .locals 2

    .prologue
    .line 1
    sget-object v0, Lo0/n;->b:Lo0/n$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Lo0/n;->a()J

    .line 9
    move-result-wide v0

    .line 10
    invoke-static {p1, p2, v0, v1}, Lo0/n;->k(JJ)Z

    .line 13
    move-result v0

    .line 14
    if-nez v0, :cond_0

    .line 16
    const-wide v0, 0xffffffffL

    .line 21
    and-long/2addr p1, v0

    .line 22
    long-to-int p1, p1

    .line 23
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 26
    move-result p1

    .line 27
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 30
    move-result p1

    .line 31
    const p2, 0x7fffffff

    .line 34
    and-int/2addr p1, p2

    .line 35
    const/high16 p2, 0x7f800000    # Float.POSITIVE_INFINITY

    .line 37
    if-ge p1, p2, :cond_0

    .line 39
    const/4 p1, 0x1

    .line 40
    return p1

    .line 41
    :cond_0
    const/4 p1, 0x0

    .line 42
    return p1
.end method

.method private final nc(J)Z
    .locals 2

    .prologue
    .line 1
    sget-object v0, Lo0/n;->b:Lo0/n$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Lo0/n;->a()J

    .line 9
    move-result-wide v0

    .line 10
    invoke-static {p1, p2, v0, v1}, Lo0/n;->k(JJ)Z

    .line 13
    move-result v0

    .line 14
    if-nez v0, :cond_0

    .line 16
    const/16 v0, 0x20

    .line 18
    shr-long/2addr p1, v0

    .line 19
    long-to-int p1, p1

    .line 20
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 23
    move-result p1

    .line 24
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 27
    move-result p1

    .line 28
    const p2, 0x7fffffff

    .line 31
    and-int/2addr p1, p2

    .line 32
    const/high16 p2, 0x7f800000    # Float.POSITIVE_INFINITY

    .line 34
    if-ge p1, p2, :cond_0

    .line 36
    const/4 p1, 0x1

    .line 37
    return p1

    .line 38
    :cond_0
    const/4 p1, 0x0

    .line 39
    return p1
.end method

.method private final oc(J)J
    .locals 11

    .prologue
    .line 1
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/c;->j(J)Z

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x1

    .line 7
    if-eqz v0, :cond_0

    .line 9
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/c;->i(J)Z

    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 15
    move v0, v2

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move v0, v1

    .line 18
    :goto_0
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/c;->n(J)Z

    .line 21
    move-result v3

    .line 22
    if-eqz v3, :cond_1

    .line 24
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/c;->l(J)Z

    .line 27
    move-result v3

    .line 28
    if-eqz v3, :cond_1

    .line 30
    move v1, v2

    .line 31
    :cond_1
    invoke-direct {p0}, Landroidx/compose/ui/draw/a0;->lc()Z

    .line 34
    move-result v2

    .line 35
    if-nez v2, :cond_2

    .line 37
    if-nez v0, :cond_3

    .line 39
    :cond_2
    if-eqz v1, :cond_4

    .line 41
    :cond_3
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/c;->p(J)I

    .line 44
    move-result v5

    .line 45
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/c;->o(J)I

    .line 48
    move-result v7

    .line 49
    const/16 v9, 0xa

    .line 51
    const/4 v10, 0x0

    .line 52
    const/4 v6, 0x0

    .line 53
    const/4 v8, 0x0

    .line 54
    move-wide v3, p1

    .line 55
    invoke-static/range {v3 .. v10}, Landroidx/compose/ui/unit/c;->d(JIIIIILjava/lang/Object;)J

    .line 58
    move-result-wide p1

    .line 59
    return-wide p1

    .line 60
    :cond_4
    move-wide v0, p1

    .line 61
    iget-object p1, p0, Landroidx/compose/ui/draw/a0;->p:Landroidx/compose/ui/graphics/painter/e;

    .line 63
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/painter/e;->i()J

    .line 66
    move-result-wide p1

    .line 67
    invoke-direct {p0, p1, p2}, Landroidx/compose/ui/draw/a0;->nc(J)Z

    .line 70
    move-result v2

    .line 71
    const/16 v3, 0x20

    .line 73
    if-eqz v2, :cond_5

    .line 75
    shr-long v4, p1, v3

    .line 77
    long-to-int v2, v4

    .line 78
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 81
    move-result v2

    .line 82
    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    .line 85
    move-result v2

    .line 86
    goto :goto_1

    .line 87
    :cond_5
    invoke-static {v0, v1}, Landroidx/compose/ui/unit/c;->r(J)I

    .line 90
    move-result v2

    .line 91
    :goto_1
    invoke-direct {p0, p1, p2}, Landroidx/compose/ui/draw/a0;->mc(J)Z

    .line 94
    move-result v4

    .line 95
    const-wide v5, 0xffffffffL

    .line 100
    if-eqz v4, :cond_6

    .line 102
    and-long/2addr p1, v5

    .line 103
    long-to-int p1, p1

    .line 104
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 107
    move-result p1

    .line 108
    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    .line 111
    move-result p1

    .line 112
    goto :goto_2

    .line 113
    :cond_6
    invoke-static {v0, v1}, Landroidx/compose/ui/unit/c;->q(J)I

    .line 116
    move-result p1

    .line 117
    :goto_2
    invoke-static {v0, v1, v2}, Landroidx/compose/ui/unit/d;->i(JI)I

    .line 120
    move-result p2

    .line 121
    invoke-static {v0, v1, p1}, Landroidx/compose/ui/unit/d;->h(JI)I

    .line 124
    move-result p1

    .line 125
    int-to-float p2, p2

    .line 126
    int-to-float p1, p1

    .line 127
    invoke-static {p2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 130
    move-result p2

    .line 131
    int-to-long v7, p2

    .line 132
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 135
    move-result p1

    .line 136
    int-to-long p1, p1

    .line 137
    shl-long/2addr v7, v3

    .line 138
    and-long/2addr p1, v5

    .line 139
    or-long/2addr p1, v7

    .line 140
    invoke-direct {p0, p1, p2}, Landroidx/compose/ui/draw/a0;->gc(J)J

    .line 143
    move-result-wide p1

    .line 144
    shr-long v2, p1, v3

    .line 146
    long-to-int v2, v2

    .line 147
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 150
    move-result v2

    .line 151
    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    .line 154
    move-result v2

    .line 155
    invoke-static {v0, v1, v2}, Landroidx/compose/ui/unit/d;->i(JI)I

    .line 158
    move-result v2

    .line 159
    and-long/2addr p1, v5

    .line 160
    long-to-int p1, p1

    .line 161
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 164
    move-result p1

    .line 165
    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    .line 168
    move-result p1

    .line 169
    invoke-static {v0, v1, p1}, Landroidx/compose/ui/unit/d;->h(JI)I

    .line 172
    move-result v4

    .line 173
    const/16 v6, 0xa

    .line 175
    const/4 v7, 0x0

    .line 176
    const/4 v3, 0x0

    .line 177
    const/4 v5, 0x0

    .line 178
    invoke-static/range {v0 .. v7}, Landroidx/compose/ui/unit/c;->d(JIIIIILjava/lang/Object;)J

    .line 181
    move-result-wide p1

    .line 182
    return-wide p1
.end method


# virtual methods
.method public Ib()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public S(Landroidx/compose/ui/graphics/drawscope/c;)V
    .locals 18
    .param p1    # Landroidx/compose/ui/graphics/drawscope/c;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    iget-object v0, v1, Landroidx/compose/ui/draw/a0;->p:Landroidx/compose/ui/graphics/painter/e;

    .line 5
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/painter/e;->i()J

    .line 8
    move-result-wide v2

    .line 9
    invoke-direct {v1, v2, v3}, Landroidx/compose/ui/draw/a0;->nc(J)Z

    .line 12
    move-result v0

    .line 13
    const/16 v4, 0x20

    .line 15
    if-eqz v0, :cond_0

    .line 17
    shr-long v5, v2, v4

    .line 19
    long-to-int v0, v5

    .line 20
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 23
    move-result v0

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    invoke-interface/range {p1 .. p1}, Landroidx/compose/ui/graphics/drawscope/f;->e()J

    .line 28
    move-result-wide v5

    .line 29
    shr-long/2addr v5, v4

    .line 30
    long-to-int v0, v5

    .line 31
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 34
    move-result v0

    .line 35
    :goto_0
    invoke-direct {v1, v2, v3}, Landroidx/compose/ui/draw/a0;->mc(J)Z

    .line 38
    move-result v5

    .line 39
    const-wide v6, 0xffffffffL

    .line 44
    if-eqz v5, :cond_1

    .line 46
    and-long/2addr v2, v6

    .line 47
    long-to-int v2, v2

    .line 48
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 51
    move-result v2

    .line 52
    goto :goto_1

    .line 53
    :cond_1
    invoke-interface/range {p1 .. p1}, Landroidx/compose/ui/graphics/drawscope/f;->e()J

    .line 56
    move-result-wide v2

    .line 57
    and-long/2addr v2, v6

    .line 58
    long-to-int v2, v2

    .line 59
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 62
    move-result v2

    .line 63
    :goto_1
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 66
    move-result v0

    .line 67
    int-to-long v8, v0

    .line 68
    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 71
    move-result v0

    .line 72
    int-to-long v2, v0

    .line 73
    shl-long/2addr v8, v4

    .line 74
    and-long/2addr v2, v6

    .line 75
    or-long/2addr v2, v8

    .line 76
    invoke-interface/range {p1 .. p1}, Landroidx/compose/ui/graphics/drawscope/f;->e()J

    .line 79
    move-result-wide v8

    .line 80
    shr-long/2addr v8, v4

    .line 81
    long-to-int v0, v8

    .line 82
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 85
    move-result v0

    .line 86
    const/4 v5, 0x0

    .line 87
    cmpg-float v0, v0, v5

    .line 89
    if-nez v0, :cond_2

    .line 91
    goto :goto_2

    .line 92
    :cond_2
    invoke-interface/range {p1 .. p1}, Landroidx/compose/ui/graphics/drawscope/f;->e()J

    .line 95
    move-result-wide v8

    .line 96
    and-long/2addr v8, v6

    .line 97
    long-to-int v0, v8

    .line 98
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 101
    move-result v0

    .line 102
    cmpg-float v0, v0, v5

    .line 104
    if-nez v0, :cond_3

    .line 106
    :goto_2
    sget-object v0, Lo0/n;->b:Lo0/n$a;

    .line 108
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 111
    invoke-static {}, Lo0/n;->b()J

    .line 114
    move-result-wide v2

    .line 115
    :goto_3
    move-wide v10, v2

    .line 116
    goto :goto_4

    .line 117
    :cond_3
    iget-object v0, v1, Landroidx/compose/ui/draw/a0;->s:Landroidx/compose/ui/layout/n;

    .line 119
    invoke-interface/range {p1 .. p1}, Landroidx/compose/ui/graphics/drawscope/f;->e()J

    .line 122
    move-result-wide v8

    .line 123
    invoke-interface {v0, v2, v3, v8, v9}, Landroidx/compose/ui/layout/n;->a(JJ)J

    .line 126
    move-result-wide v8

    .line 127
    invoke-static {v2, v3, v8, v9}, Landroidx/compose/ui/layout/i3;->i(JJ)J

    .line 130
    move-result-wide v2

    .line 131
    goto :goto_3

    .line 132
    :goto_4
    iget-object v12, v1, Landroidx/compose/ui/draw/a0;->r:Landroidx/compose/ui/e;

    .line 134
    shr-long v2, v10, v4

    .line 136
    long-to-int v0, v2

    .line 137
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 140
    move-result v0

    .line 141
    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    .line 144
    move-result v0

    .line 145
    and-long v2, v10, v6

    .line 147
    long-to-int v2, v2

    .line 148
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 151
    move-result v2

    .line 152
    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    .line 155
    move-result v2

    .line 156
    int-to-long v8, v0

    .line 157
    shl-long/2addr v8, v4

    .line 158
    int-to-long v2, v2

    .line 159
    and-long/2addr v2, v6

    .line 160
    or-long v13, v8, v2

    .line 162
    invoke-interface/range {p1 .. p1}, Landroidx/compose/ui/graphics/drawscope/f;->e()J

    .line 165
    move-result-wide v2

    .line 166
    shr-long/2addr v2, v4

    .line 167
    long-to-int v0, v2

    .line 168
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 171
    move-result v0

    .line 172
    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    .line 175
    move-result v0

    .line 176
    invoke-interface/range {p1 .. p1}, Landroidx/compose/ui/graphics/drawscope/f;->e()J

    .line 179
    move-result-wide v2

    .line 180
    and-long/2addr v2, v6

    .line 181
    long-to-int v2, v2

    .line 182
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 185
    move-result v2

    .line 186
    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    .line 189
    move-result v2

    .line 190
    int-to-long v8, v0

    .line 191
    shl-long/2addr v8, v4

    .line 192
    int-to-long v2, v2

    .line 193
    and-long/2addr v2, v6

    .line 194
    or-long v15, v8, v2

    .line 196
    invoke-interface/range {p1 .. p1}, Landroidx/compose/ui/graphics/drawscope/f;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 199
    move-result-object v17

    .line 200
    invoke-interface/range {v12 .. v17}, Landroidx/compose/ui/e;->a(JJLandroidx/compose/ui/unit/x;)J

    .line 203
    move-result-wide v2

    .line 204
    shr-long v4, v2, v4

    .line 206
    long-to-int v0, v4

    .line 207
    int-to-float v4, v0

    .line 208
    and-long/2addr v2, v6

    .line 209
    long-to-int v0, v2

    .line 210
    int-to-float v2, v0

    .line 211
    invoke-interface/range {p1 .. p1}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 214
    move-result-object v0

    .line 215
    invoke-interface {v0}, Landroidx/compose/ui/graphics/drawscope/d;->j()Landroidx/compose/ui/graphics/drawscope/j;

    .line 218
    move-result-object v0

    .line 219
    invoke-interface {v0, v4, v2}, Landroidx/compose/ui/graphics/drawscope/j;->c(FF)V

    .line 222
    :try_start_0
    iget-object v8, v1, Landroidx/compose/ui/draw/a0;->p:Landroidx/compose/ui/graphics/painter/e;

    .line 224
    iget v12, v1, Landroidx/compose/ui/draw/a0;->t:F

    .line 226
    iget-object v13, v1, Landroidx/compose/ui/draw/a0;->u:Landroidx/compose/ui/graphics/i2;

    .line 228
    move-object/from16 v9, p1

    .line 230
    invoke-virtual/range {v8 .. v13}, Landroidx/compose/ui/graphics/painter/e;->g(Landroidx/compose/ui/graphics/drawscope/f;JFLandroidx/compose/ui/graphics/i2;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 233
    invoke-interface/range {p1 .. p1}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 236
    move-result-object v0

    .line 237
    invoke-interface {v0}, Landroidx/compose/ui/graphics/drawscope/d;->j()Landroidx/compose/ui/graphics/drawscope/j;

    .line 240
    move-result-object v0

    .line 241
    neg-float v3, v4

    .line 242
    neg-float v2, v2

    .line 243
    invoke-interface {v0, v3, v2}, Landroidx/compose/ui/graphics/drawscope/j;->c(FF)V

    .line 246
    invoke-interface/range {p1 .. p1}, Landroidx/compose/ui/graphics/drawscope/c;->d6()V

    .line 249
    return-void

    .line 250
    :catchall_0
    move-exception v0

    .line 251
    invoke-interface/range {p1 .. p1}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 254
    move-result-object v3

    .line 255
    invoke-interface {v3}, Landroidx/compose/ui/graphics/drawscope/d;->j()Landroidx/compose/ui/graphics/drawscope/j;

    .line 258
    move-result-object v3

    .line 259
    neg-float v4, v4

    .line 260
    neg-float v2, v2

    .line 261
    invoke-interface {v3, v4, v2}, Landroidx/compose/ui/graphics/drawscope/j;->c(FF)V

    .line 264
    throw v0
.end method

.method public Y(Landroidx/compose/ui/layout/b0;Landroidx/compose/ui/layout/a0;I)I
    .locals 6
    .param p1    # Landroidx/compose/ui/layout/b0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/layout/a0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/draw/a0;->lc()Z

    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 7
    const/4 v4, 0x7

    .line 8
    const/4 v5, 0x0

    .line 9
    const/4 v0, 0x0

    .line 10
    const/4 v1, 0x0

    .line 11
    const/4 v2, 0x0

    .line 12
    move v3, p3

    .line 13
    invoke-static/range {v0 .. v5}, Landroidx/compose/ui/unit/d;->b(IIIIILjava/lang/Object;)J

    .line 16
    move-result-wide v0

    .line 17
    invoke-direct {p0, v0, v1}, Landroidx/compose/ui/draw/a0;->oc(J)J

    .line 20
    move-result-wide v0

    .line 21
    invoke-interface {p2, v3}, Landroidx/compose/ui/layout/a0;->U0(I)I

    .line 24
    move-result p1

    .line 25
    invoke-static {v0, v1}, Landroidx/compose/ui/unit/c;->r(J)I

    .line 28
    move-result p2

    .line 29
    invoke-static {p2, p1}, Ljava/lang/Math;->max(II)I

    .line 32
    move-result p1

    .line 33
    return p1

    .line 34
    :cond_0
    move v3, p3

    .line 35
    invoke-interface {p2, v3}, Landroidx/compose/ui/layout/a0;->U0(I)I

    .line 38
    move-result p1

    .line 39
    return p1
.end method

.method public b0(Landroidx/compose/ui/layout/b0;Landroidx/compose/ui/layout/a0;I)I
    .locals 6
    .param p1    # Landroidx/compose/ui/layout/b0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/layout/a0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/draw/a0;->lc()Z

    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 7
    const/4 v4, 0x7

    .line 8
    const/4 v5, 0x0

    .line 9
    const/4 v0, 0x0

    .line 10
    const/4 v1, 0x0

    .line 11
    const/4 v2, 0x0

    .line 12
    move v3, p3

    .line 13
    invoke-static/range {v0 .. v5}, Landroidx/compose/ui/unit/d;->b(IIIIILjava/lang/Object;)J

    .line 16
    move-result-wide v0

    .line 17
    invoke-direct {p0, v0, v1}, Landroidx/compose/ui/draw/a0;->oc(J)J

    .line 20
    move-result-wide v0

    .line 21
    invoke-interface {p2, v3}, Landroidx/compose/ui/layout/a0;->Y0(I)I

    .line 24
    move-result p1

    .line 25
    invoke-static {v0, v1}, Landroidx/compose/ui/unit/c;->r(J)I

    .line 28
    move-result p2

    .line 29
    invoke-static {p2, p1}, Ljava/lang/Math;->max(II)I

    .line 32
    move-result p1

    .line 33
    return p1

    .line 34
    :cond_0
    move v3, p3

    .line 35
    invoke-interface {p2, v3}, Landroidx/compose/ui/layout/a0;->Y0(I)I

    .line 38
    move-result p1

    .line 39
    return p1
.end method

.method public final g()Landroidx/compose/ui/graphics/i2;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/draw/a0;->u:Landroidx/compose/ui/graphics/i2;

    .line 3
    return-object v0
.end method

.method public final getAlpha()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/draw/a0;->t:F

    .line 3
    return v0
.end method

.method public final hc()Landroidx/compose/ui/e;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/draw/a0;->r:Landroidx/compose/ui/e;

    .line 3
    return-object v0
.end method

.method public i(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;
    .locals 7
    .param p1    # Landroidx/compose/ui/layout/h1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/layout/e1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p3, p4}, Landroidx/compose/ui/draw/a0;->oc(J)J

    .line 4
    move-result-wide p3

    .line 5
    invoke-interface {p2, p3, p4}, Landroidx/compose/ui/layout/e1;->Z0(J)Landroidx/compose/ui/layout/t2;

    .line 8
    move-result-object p2

    .line 9
    invoke-virtual {p2}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 12
    move-result v1

    .line 13
    invoke-virtual {p2}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 16
    move-result v2

    .line 17
    new-instance v4, Landroidx/compose/ui/draw/a0$a;

    .line 19
    invoke-direct {v4, p2}, Landroidx/compose/ui/draw/a0$a;-><init>(Landroidx/compose/ui/layout/t2;)V

    .line 22
    const/4 v6, 0x0

    .line 23
    const/4 v3, 0x0

    .line 24
    const/4 v5, 0x4

    .line 25
    move-object v0, p1

    .line 26
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/layout/h1;->h8(Landroidx/compose/ui/layout/h1;IILjava/util/Map;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/layout/g1;

    .line 29
    move-result-object p1

    .line 30
    return-object p1
.end method

.method public final ic()Landroidx/compose/ui/layout/n;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/draw/a0;->s:Landroidx/compose/ui/layout/n;

    .line 3
    return-object v0
.end method

.method public j0(Landroidx/compose/ui/layout/b0;Landroidx/compose/ui/layout/a0;I)I
    .locals 6
    .param p1    # Landroidx/compose/ui/layout/b0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/layout/a0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/draw/a0;->lc()Z

    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 7
    const/16 v4, 0xd

    .line 9
    const/4 v5, 0x0

    .line 10
    const/4 v0, 0x0

    .line 11
    const/4 v2, 0x0

    .line 12
    const/4 v3, 0x0

    .line 13
    move v1, p3

    .line 14
    invoke-static/range {v0 .. v5}, Landroidx/compose/ui/unit/d;->b(IIIIILjava/lang/Object;)J

    .line 17
    move-result-wide v2

    .line 18
    invoke-direct {p0, v2, v3}, Landroidx/compose/ui/draw/a0;->oc(J)J

    .line 21
    move-result-wide v2

    .line 22
    invoke-interface {p2, v1}, Landroidx/compose/ui/layout/a0;->r0(I)I

    .line 25
    move-result p1

    .line 26
    invoke-static {v2, v3}, Landroidx/compose/ui/unit/c;->q(J)I

    .line 29
    move-result p2

    .line 30
    invoke-static {p2, p1}, Ljava/lang/Math;->max(II)I

    .line 33
    move-result p1

    .line 34
    return p1

    .line 35
    :cond_0
    move v1, p3

    .line 36
    invoke-interface {p2, v1}, Landroidx/compose/ui/layout/a0;->r0(I)I

    .line 39
    move-result p1

    .line 40
    return p1
.end method

.method public final jc()Landroidx/compose/ui/graphics/painter/e;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/draw/a0;->p:Landroidx/compose/ui/graphics/painter/e;

    .line 3
    return-object v0
.end method

.method public final k(Landroidx/compose/ui/graphics/i2;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/graphics/i2;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/draw/a0;->u:Landroidx/compose/ui/graphics/i2;

    .line 3
    return-void
.end method

.method public final kc()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/draw/a0;->q:Z

    .line 3
    return v0
.end method

.method public final pc(Landroidx/compose/ui/e;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/e;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/draw/a0;->r:Landroidx/compose/ui/e;

    .line 3
    return-void
.end method

.method public q0(Landroidx/compose/ui/layout/b0;Landroidx/compose/ui/layout/a0;I)I
    .locals 6
    .param p1    # Landroidx/compose/ui/layout/b0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/layout/a0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/draw/a0;->lc()Z

    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 7
    const/16 v4, 0xd

    .line 9
    const/4 v5, 0x0

    .line 10
    const/4 v0, 0x0

    .line 11
    const/4 v2, 0x0

    .line 12
    const/4 v3, 0x0

    .line 13
    move v1, p3

    .line 14
    invoke-static/range {v0 .. v5}, Landroidx/compose/ui/unit/d;->b(IIIIILjava/lang/Object;)J

    .line 17
    move-result-wide v2

    .line 18
    invoke-direct {p0, v2, v3}, Landroidx/compose/ui/draw/a0;->oc(J)J

    .line 21
    move-result-wide v2

    .line 22
    invoke-interface {p2, v1}, Landroidx/compose/ui/layout/a0;->K0(I)I

    .line 25
    move-result p1

    .line 26
    invoke-static {v2, v3}, Landroidx/compose/ui/unit/c;->q(J)I

    .line 29
    move-result p2

    .line 30
    invoke-static {p2, p1}, Ljava/lang/Math;->max(II)I

    .line 33
    move-result p1

    .line 34
    return p1

    .line 35
    :cond_0
    move v1, p3

    .line 36
    invoke-interface {p2, v1}, Landroidx/compose/ui/layout/a0;->K0(I)I

    .line 39
    move-result p1

    .line 40
    return p1
.end method

.method public final qc(Landroidx/compose/ui/layout/n;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/layout/n;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/draw/a0;->s:Landroidx/compose/ui/layout/n;

    .line 3
    return-void
.end method

.method public final rc(Landroidx/compose/ui/graphics/painter/e;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/graphics/painter/e;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/draw/a0;->p:Landroidx/compose/ui/graphics/painter/e;

    .line 3
    return-void
.end method

.method public final sc(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/ui/draw/a0;->q:Z

    .line 3
    return-void
.end method

.method public final setAlpha(F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/ui/draw/a0;->t:F

    .line 3
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 2
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, "PainterModifier(painter="

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    iget-object v1, p0, Landroidx/compose/ui/draw/a0;->p:Landroidx/compose/ui/graphics/painter/e;

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 13
    const-string v1, ", sizeToIntrinsics="

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    iget-boolean v1, p0, Landroidx/compose/ui/draw/a0;->q:Z

    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 23
    const-string v1, ", alignment="

    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    iget-object v1, p0, Landroidx/compose/ui/draw/a0;->r:Landroidx/compose/ui/e;

    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 33
    const-string v1, ", alpha="

    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    iget v1, p0, Landroidx/compose/ui/draw/a0;->t:F

    .line 40
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 43
    const-string v1, ", colorFilter="

    .line 45
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    iget-object v1, p0, Landroidx/compose/ui/draw/a0;->u:Landroidx/compose/ui/graphics/i2;

    .line 50
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 53
    const/16 v1, 0x29

    .line 55
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 58
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 61
    move-result-object v0

    .line 62
    return-object v0
.end method
