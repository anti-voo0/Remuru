.class public abstract Landroidx/compose/ui/layout/t2$a;
.super Ljava/lang/Object;
.source "Placeable.kt"

# interfaces
.implements Landroidx/compose/ui/unit/e;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x1
.end annotation

.annotation runtime Landroidx/compose/ui/layout/v2;
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/compose/ui/layout/t2;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nPlaceable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Placeable.kt\nandroidx/compose/ui/layout/Placeable$PlacementScope\n+ 2 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,586:1\n435#1,2:587\n469#1,3:589\n438#1,2:592\n440#1,2:596\n469#1,3:598\n444#1:601\n435#1,2:604\n469#1,3:606\n438#1,4:609\n469#1,3:613\n444#1:616\n469#1,3:619\n469#1,3:622\n435#1,2:625\n469#1,3:627\n438#1,2:630\n440#1,2:634\n469#1,3:636\n444#1:639\n435#1,2:642\n469#1,3:644\n438#1,4:647\n469#1,3:651\n444#1:654\n469#1,3:657\n469#1,3:660\n479#1,3:665\n479#1,3:668\n452#1,2:673\n479#1,3:675\n455#1,4:678\n479#1,3:682\n461#1:685\n452#1,2:686\n479#1,3:688\n455#1,2:691\n457#1,2:695\n479#1,3:697\n461#1:700\n469#1,3:701\n469#1,3:706\n479#1,3:709\n479#1,3:714\n32#2:594\n32#2:602\n32#2:617\n32#2:632\n32#2:640\n32#2:655\n32#2:663\n32#2:671\n32#2:693\n32#2:704\n32#2:712\n80#3:595\n80#3:603\n80#3:618\n80#3:633\n80#3:641\n80#3:656\n80#3:664\n80#3:672\n80#3:694\n80#3:705\n80#3:713\n*S KotlinDebug\n*F\n+ 1 Placeable.kt\nandroidx/compose/ui/layout/Placeable$PlacementScope\n*L\n215#1:587,2\n215#1:589,3\n215#1:592,2\n215#1:596,2\n215#1:598,3\n215#1:601\n232#1:604,2\n232#1:606,3\n232#1:609,4\n232#1:613,3\n232#1:616\n246#1:619,3\n259#1:622,3\n281#1:625,2\n281#1:627,3\n281#1:630,2\n281#1:634,2\n281#1:636,3\n281#1:639\n305#1:642,2\n305#1:644,3\n305#1:647,4\n305#1:651,3\n305#1:654\n326#1:657,3\n345#1:660,3\n362#1:665,3\n381#1:668,3\n405#1:673,2\n405#1:675,3\n405#1:678,4\n405#1:682,3\n405#1:685\n427#1:686,2\n427#1:688,3\n427#1:691,2\n427#1:695,2\n427#1:697,3\n427#1:700\n436#1:701,3\n438#1:706,3\n453#1:709,3\n455#1:714,3\n215#1:594\n232#1:602\n246#1:617\n281#1:632\n305#1:640\n326#1:655\n362#1:663\n405#1:671\n427#1:693\n439#1:704\n456#1:712\n215#1:595\n232#1:603\n246#1:618\n281#1:633\n305#1:641\n326#1:656\n362#1:664\n405#1:672\n427#1:694\n439#1:705\n456#1:713\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0008\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u000f\n\u0002\u0010\u000b\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\'\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u001b\u0010\u000b\u001a\u00020\t*\u00020\u00082\u0006\u0010\n\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ#\u0010\u0010\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0008\u0008\u0002\u0010\u000f\u001a\u00020\t\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J+\u0010\u0015\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0008\u0008\u0002\u0010\u000f\u001a\u00020\t\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J+\u0010\u0017\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0008\u0008\u0002\u0010\u000f\u001a\u00020\t\u00a2\u0006\u0004\u0008\u0017\u0010\u0016J#\u0010\u0018\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0008\u0008\u0002\u0010\u000f\u001a\u00020\t\u00a2\u0006\u0004\u0008\u0018\u0010\u0011J>\u0010\u001d\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0008\u0008\u0002\u0010\u000f\u001a\u00020\t2\u0019\u0008\u0002\u0010\u001c\u001a\u0013\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00050\u0019\u00a2\u0006\u0002\u0008\u001b\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJF\u0010\u001f\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0008\u0008\u0002\u0010\u000f\u001a\u00020\t2\u0019\u0008\u0002\u0010\u001c\u001a\u0013\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00050\u0019\u00a2\u0006\u0002\u0008\u001b\u00a2\u0006\u0004\u0008\u001f\u0010 JF\u0010!\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0008\u0008\u0002\u0010\u000f\u001a\u00020\t2\u0019\u0008\u0002\u0010\u001c\u001a\u0013\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00050\u0019\u00a2\u0006\u0002\u0008\u001b\u00a2\u0006\u0004\u0008!\u0010 J>\u0010\"\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0008\u0008\u0002\u0010\u000f\u001a\u00020\t2\u0019\u0008\u0002\u0010\u001c\u001a\u0013\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00050\u0019\u00a2\u0006\u0002\u0008\u001b\u00a2\u0006\u0004\u0008\"\u0010\u001eJ3\u0010%\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010$\u001a\u00020#2\u0008\u0008\u0002\u0010\u000f\u001a\u00020\t\u00a2\u0006\u0004\u0008%\u0010&J+\u0010\'\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010$\u001a\u00020#2\u0008\u0008\u0002\u0010\u000f\u001a\u00020\t\u00a2\u0006\u0004\u0008\'\u0010(J3\u0010)\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010$\u001a\u00020#2\u0008\u0008\u0002\u0010\u000f\u001a\u00020\t\u00a2\u0006\u0004\u0008)\u0010&J+\u0010*\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010$\u001a\u00020#2\u0008\u0008\u0002\u0010\u000f\u001a\u00020\t\u00a2\u0006\u0004\u0008*\u0010(JA\u0010+\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\t2\u001b\u0008\u0008\u0010\u001c\u001a\u0015\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0019\u00a2\u0006\u0002\u0008\u001bH\u0080\u0008\u00a2\u0006\u0004\u0008+\u0010\u001eJ,\u0010,\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010$\u001a\u00020#H\u0080\u0008\u00a2\u0006\u0004\u0008,\u0010-JA\u0010.\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\t2\u001b\u0008\u0008\u0010\u001c\u001a\u0015\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0019\u00a2\u0006\u0002\u0008\u001bH\u0080\u0008\u00a2\u0006\u0004\u0008.\u0010\u001eJ,\u0010/\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010$\u001a\u00020#H\u0080\u0008\u00a2\u0006\u0004\u0008/\u0010-J&\u00101\u001a\u00020\u00052\u0017\u00100\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00050\u0019\u00a2\u0006\u0002\u0008\u001b\u00a2\u0006\u0004\u00081\u00102R\u0016\u00105\u001a\u0002038\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00084\u0010,R\u0014\u00107\u001a\u00020\t8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u00084\u00106R\u0014\u00109\u001a\u00020\t8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u00088\u00106R\u0014\u0010<\u001a\u00020\u00128$X\u00a4\u0004\u00a2\u0006\u0006\u001a\u0004\u0008:\u0010;R\u0014\u0010@\u001a\u00020=8$X\u00a4\u0004\u00a2\u0006\u0006\u001a\u0004\u0008>\u0010?R\u0016\u0010D\u001a\u0004\u0018\u00010A8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008B\u0010C\u00a8\u0006E"
    }
    d2 = {
        "Landroidx/compose/ui/layout/t2$a;",
        "Landroidx/compose/ui/unit/e;",
        "<init>",
        "()V",
        "Landroidx/compose/ui/layout/t2;",
        "",
        "M",
        "(Landroidx/compose/ui/layout/t2;)V",
        "Landroidx/compose/ui/layout/d3;",
        "",
        "defaultValue",
        "z",
        "(Landroidx/compose/ui/layout/d3;F)F",
        "Landroidx/compose/ui/unit/r;",
        "position",
        "zIndex",
        "h0",
        "(Landroidx/compose/ui/layout/t2;JF)V",
        "",
        "x",
        "y",
        "c0",
        "(Landroidx/compose/ui/layout/t2;IIF)V",
        "O",
        "S",
        "Lkotlin/Function1;",
        "Landroidx/compose/ui/graphics/j3;",
        "Lkotlin/ExtensionFunctionType;",
        "layerBlock",
        "w0",
        "(Landroidx/compose/ui/layout/t2;JFLkotlin/jvm/functions/Function1;)V",
        "l0",
        "(Landroidx/compose/ui/layout/t2;IIFLkotlin/jvm/functions/Function1;)V",
        "C0",
        "K0",
        "Landroidx/compose/ui/graphics/layer/c;",
        "layer",
        "E0",
        "(Landroidx/compose/ui/layout/t2;IILandroidx/compose/ui/graphics/layer/c;F)V",
        "L0",
        "(Landroidx/compose/ui/layout/t2;JLandroidx/compose/ui/graphics/layer/c;F)V",
        "q0",
        "x0",
        "b0",
        "Z",
        "(Landroidx/compose/ui/layout/t2;JFLandroidx/compose/ui/graphics/layer/c;)V",
        "Y",
        "W",
        "block",
        "Q0",
        "(Lkotlin/jvm/functions/Function1;)V",
        "",
        "a",
        "motionFrameOfReferencePlacement",
        "()F",
        "density",
        "s0",
        "fontScale",
        "L",
        "()I",
        "parentWidth",
        "Landroidx/compose/ui/unit/x;",
        "G",
        "()Landroidx/compose/ui/unit/x;",
        "parentLayoutDirection",
        "Landroidx/compose/ui/layout/j0;",
        "X",
        "()Landroidx/compose/ui/layout/j0;",
        "coordinates",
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
        "SMAP\nPlaceable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Placeable.kt\nandroidx/compose/ui/layout/Placeable$PlacementScope\n+ 2 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,586:1\n435#1,2:587\n469#1,3:589\n438#1,2:592\n440#1,2:596\n469#1,3:598\n444#1:601\n435#1,2:604\n469#1,3:606\n438#1,4:609\n469#1,3:613\n444#1:616\n469#1,3:619\n469#1,3:622\n435#1,2:625\n469#1,3:627\n438#1,2:630\n440#1,2:634\n469#1,3:636\n444#1:639\n435#1,2:642\n469#1,3:644\n438#1,4:647\n469#1,3:651\n444#1:654\n469#1,3:657\n469#1,3:660\n479#1,3:665\n479#1,3:668\n452#1,2:673\n479#1,3:675\n455#1,4:678\n479#1,3:682\n461#1:685\n452#1,2:686\n479#1,3:688\n455#1,2:691\n457#1,2:695\n479#1,3:697\n461#1:700\n469#1,3:701\n469#1,3:706\n479#1,3:709\n479#1,3:714\n32#2:594\n32#2:602\n32#2:617\n32#2:632\n32#2:640\n32#2:655\n32#2:663\n32#2:671\n32#2:693\n32#2:704\n32#2:712\n80#3:595\n80#3:603\n80#3:618\n80#3:633\n80#3:641\n80#3:656\n80#3:664\n80#3:672\n80#3:694\n80#3:705\n80#3:713\n*S KotlinDebug\n*F\n+ 1 Placeable.kt\nandroidx/compose/ui/layout/Placeable$PlacementScope\n*L\n215#1:587,2\n215#1:589,3\n215#1:592,2\n215#1:596,2\n215#1:598,3\n215#1:601\n232#1:604,2\n232#1:606,3\n232#1:609,4\n232#1:613,3\n232#1:616\n246#1:619,3\n259#1:622,3\n281#1:625,2\n281#1:627,3\n281#1:630,2\n281#1:634,2\n281#1:636,3\n281#1:639\n305#1:642,2\n305#1:644,3\n305#1:647,4\n305#1:651,3\n305#1:654\n326#1:657,3\n345#1:660,3\n362#1:665,3\n381#1:668,3\n405#1:673,2\n405#1:675,3\n405#1:678,4\n405#1:682,3\n405#1:685\n427#1:686,2\n427#1:688,3\n427#1:691,2\n427#1:695,2\n427#1:697,3\n427#1:700\n436#1:701,3\n438#1:706,3\n453#1:709,3\n455#1:714,3\n215#1:594\n232#1:602\n246#1:617\n281#1:632\n305#1:640\n326#1:655\n362#1:663\n405#1:671\n427#1:693\n439#1:704\n456#1:712\n215#1:595\n232#1:603\n246#1:618\n281#1:633\n305#1:641\n326#1:656\n362#1:664\n405#1:672\n427#1:694\n439#1:705\n456#1:713\n*E\n"
    }
.end annotation


# static fields
.field public static final b:I


# instance fields
.field private a:Z


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method public static synthetic F0(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFLkotlin/jvm/functions/Function1;ILjava/lang/Object;)V
    .locals 6

    .prologue
    .line 1
    if-nez p7, :cond_2

    .line 3
    and-int/lit8 p7, p6, 0x4

    .line 5
    if-eqz p7, :cond_0

    .line 7
    const/4 p4, 0x0

    .line 8
    :cond_0
    move v4, p4

    .line 9
    and-int/lit8 p4, p6, 0x8

    .line 11
    if-eqz p4, :cond_1

    .line 13
    invoke-static {}, Landroidx/compose/ui/layout/u2;->d()Lkotlin/jvm/functions/Function1;

    .line 16
    move-result-object p5

    .line 17
    :cond_1
    move-object v0, p0

    .line 18
    move-object v1, p1

    .line 19
    move v2, p2

    .line 20
    move v3, p3

    .line 21
    move-object v5, p5

    .line 22
    invoke-virtual/range {v0 .. v5}, Landroidx/compose/ui/layout/t2$a;->C0(Landroidx/compose/ui/layout/t2;IIFLkotlin/jvm/functions/Function1;)V

    .line 25
    return-void

    .line 26
    :cond_2
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 28
    const-string p1, "Super calls with default arguments not supported in this target, function: placeWithLayer"

    .line 30
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 33
    throw p0
.end method

.method public static synthetic H0(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IILandroidx/compose/ui/graphics/layer/c;FILjava/lang/Object;)V
    .locals 6

    .prologue
    .line 1
    if-nez p7, :cond_1

    .line 3
    and-int/lit8 p6, p6, 0x8

    .line 5
    if-eqz p6, :cond_0

    .line 7
    const/4 p5, 0x0

    .line 8
    :cond_0
    move-object v0, p0

    .line 9
    move-object v1, p1

    .line 10
    move v2, p2

    .line 11
    move v3, p3

    .line 12
    move-object v4, p4

    .line 13
    move v5, p5

    .line 14
    invoke-virtual/range {v0 .. v5}, Landroidx/compose/ui/layout/t2$a;->E0(Landroidx/compose/ui/layout/t2;IILandroidx/compose/ui/graphics/layer/c;F)V

    .line 17
    return-void

    .line 18
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 20
    const-string p1, "Super calls with default arguments not supported in this target, function: placeWithLayer"

    .line 22
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 25
    throw p0
.end method

.method private final M(Landroidx/compose/ui/layout/t2;)V
    .locals 1

    .prologue
    .line 1
    instance-of v0, p1, Landroidx/compose/ui/node/h1;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    check-cast p1, Landroidx/compose/ui/node/h1;

    .line 7
    iget-boolean v0, p0, Landroidx/compose/ui/layout/t2$a;->a:Z

    .line 9
    invoke-interface {p1, v0}, Landroidx/compose/ui/node/h1;->Y(Z)V

    .line 12
    :cond_0
    return-void
.end method

.method public static synthetic M0(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;JFLkotlin/jvm/functions/Function1;ILjava/lang/Object;)V
    .locals 6

    .prologue
    .line 1
    if-nez p7, :cond_2

    .line 3
    and-int/lit8 p7, p6, 0x2

    .line 5
    if-eqz p7, :cond_0

    .line 7
    const/4 p4, 0x0

    .line 8
    :cond_0
    move v4, p4

    .line 9
    and-int/lit8 p4, p6, 0x4

    .line 11
    if-eqz p4, :cond_1

    .line 13
    invoke-static {}, Landroidx/compose/ui/layout/u2;->d()Lkotlin/jvm/functions/Function1;

    .line 16
    move-result-object p5

    .line 17
    :cond_1
    move-object v0, p0

    .line 18
    move-object v1, p1

    .line 19
    move-wide v2, p2

    .line 20
    move-object v5, p5

    .line 21
    invoke-virtual/range {v0 .. v5}, Landroidx/compose/ui/layout/t2$a;->K0(Landroidx/compose/ui/layout/t2;JFLkotlin/jvm/functions/Function1;)V

    .line 24
    return-void

    .line 25
    :cond_2
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 27
    const-string p1, "Super calls with default arguments not supported in this target, function: placeWithLayer-aW-9-wM"

    .line 29
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 32
    throw p0
.end method

.method public static synthetic P(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    if-nez p6, :cond_1

    .line 3
    and-int/lit8 p5, p5, 0x4

    .line 5
    if-eqz p5, :cond_0

    .line 7
    const/4 p4, 0x0

    .line 8
    :cond_0
    invoke-virtual {p0, p1, p2, p3, p4}, Landroidx/compose/ui/layout/t2$a;->O(Landroidx/compose/ui/layout/t2;IIF)V

    .line 11
    return-void

    .line 12
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 14
    const-string p1, "Super calls with default arguments not supported in this target, function: place"

    .line 16
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 19
    throw p0
.end method

.method public static synthetic P0(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;JLandroidx/compose/ui/graphics/layer/c;FILjava/lang/Object;)V
    .locals 6

    .prologue
    .line 1
    if-nez p7, :cond_1

    .line 3
    and-int/lit8 p6, p6, 0x4

    .line 5
    if-eqz p6, :cond_0

    .line 7
    const/4 p5, 0x0

    .line 8
    :cond_0
    move-object v0, p0

    .line 9
    move-object v1, p1

    .line 10
    move-wide v2, p2

    .line 11
    move-object v4, p4

    .line 12
    move v5, p5

    .line 13
    invoke-virtual/range {v0 .. v5}, Landroidx/compose/ui/layout/t2$a;->L0(Landroidx/compose/ui/layout/t2;JLandroidx/compose/ui/graphics/layer/c;F)V

    .line 16
    return-void

    .line 17
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 19
    const-string p1, "Super calls with default arguments not supported in this target, function: placeWithLayer-aW-9-wM"

    .line 21
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 24
    throw p0
.end method

.method public static synthetic T(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;JFILjava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    if-nez p6, :cond_1

    .line 3
    and-int/lit8 p5, p5, 0x2

    .line 5
    if-eqz p5, :cond_0

    .line 7
    const/4 p4, 0x0

    .line 8
    :cond_0
    invoke-virtual {p0, p1, p2, p3, p4}, Landroidx/compose/ui/layout/t2$a;->S(Landroidx/compose/ui/layout/t2;JF)V

    .line 11
    return-void

    .line 12
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 14
    const-string p1, "Super calls with default arguments not supported in this target, function: place-70tqf50"

    .line 16
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 19
    throw p0
.end method

.method public static synthetic e0(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    if-nez p6, :cond_1

    .line 3
    and-int/lit8 p5, p5, 0x4

    .line 5
    if-eqz p5, :cond_0

    .line 7
    const/4 p4, 0x0

    .line 8
    :cond_0
    invoke-virtual {p0, p1, p2, p3, p4}, Landroidx/compose/ui/layout/t2$a;->c0(Landroidx/compose/ui/layout/t2;IIF)V

    .line 11
    return-void

    .line 12
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 14
    const-string p1, "Super calls with default arguments not supported in this target, function: placeRelative"

    .line 16
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 19
    throw p0
.end method

.method public static final synthetic i(Landroidx/compose/ui/layout/t2$a;)Landroidx/compose/ui/unit/x;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/layout/t2$a;->G()Landroidx/compose/ui/unit/x;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic j0(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;JFILjava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    if-nez p6, :cond_1

    .line 3
    and-int/lit8 p5, p5, 0x2

    .line 5
    if-eqz p5, :cond_0

    .line 7
    const/4 p4, 0x0

    .line 8
    :cond_0
    invoke-virtual {p0, p1, p2, p3, p4}, Landroidx/compose/ui/layout/t2$a;->h0(Landroidx/compose/ui/layout/t2;JF)V

    .line 11
    return-void

    .line 12
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 14
    const-string p1, "Super calls with default arguments not supported in this target, function: placeRelative-70tqf50"

    .line 16
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 19
    throw p0
.end method

.method public static final synthetic o(Landroidx/compose/ui/layout/t2$a;)I
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/layout/t2$a;->L()I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic r0(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFLkotlin/jvm/functions/Function1;ILjava/lang/Object;)V
    .locals 6

    .prologue
    .line 1
    if-nez p7, :cond_2

    .line 3
    and-int/lit8 p7, p6, 0x4

    .line 5
    if-eqz p7, :cond_0

    .line 7
    const/4 p4, 0x0

    .line 8
    :cond_0
    move v4, p4

    .line 9
    and-int/lit8 p4, p6, 0x8

    .line 11
    if-eqz p4, :cond_1

    .line 13
    invoke-static {}, Landroidx/compose/ui/layout/u2;->d()Lkotlin/jvm/functions/Function1;

    .line 16
    move-result-object p5

    .line 17
    :cond_1
    move-object v0, p0

    .line 18
    move-object v1, p1

    .line 19
    move v2, p2

    .line 20
    move v3, p3

    .line 21
    move-object v5, p5

    .line 22
    invoke-virtual/range {v0 .. v5}, Landroidx/compose/ui/layout/t2$a;->l0(Landroidx/compose/ui/layout/t2;IIFLkotlin/jvm/functions/Function1;)V

    .line 25
    return-void

    .line 26
    :cond_2
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 28
    const-string p1, "Super calls with default arguments not supported in this target, function: placeRelativeWithLayer"

    .line 30
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 33
    throw p0
.end method

.method public static synthetic t0(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IILandroidx/compose/ui/graphics/layer/c;FILjava/lang/Object;)V
    .locals 6

    .prologue
    .line 1
    if-nez p7, :cond_1

    .line 3
    and-int/lit8 p6, p6, 0x8

    .line 5
    if-eqz p6, :cond_0

    .line 7
    const/4 p5, 0x0

    .line 8
    :cond_0
    move-object v0, p0

    .line 9
    move-object v1, p1

    .line 10
    move v2, p2

    .line 11
    move v3, p3

    .line 12
    move-object v4, p4

    .line 13
    move v5, p5

    .line 14
    invoke-virtual/range {v0 .. v5}, Landroidx/compose/ui/layout/t2$a;->q0(Landroidx/compose/ui/layout/t2;IILandroidx/compose/ui/graphics/layer/c;F)V

    .line 17
    return-void

    .line 18
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 20
    const-string p1, "Super calls with default arguments not supported in this target, function: placeRelativeWithLayer"

    .line 22
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 25
    throw p0
.end method

.method public static final synthetic w(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/ui/layout/t2$a;->M(Landroidx/compose/ui/layout/t2;)V

    .line 4
    return-void
.end method

.method public static synthetic y0(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;JFLkotlin/jvm/functions/Function1;ILjava/lang/Object;)V
    .locals 6

    .prologue
    .line 1
    if-nez p7, :cond_2

    .line 3
    and-int/lit8 p7, p6, 0x2

    .line 5
    if-eqz p7, :cond_0

    .line 7
    const/4 p4, 0x0

    .line 8
    :cond_0
    move v4, p4

    .line 9
    and-int/lit8 p4, p6, 0x4

    .line 11
    if-eqz p4, :cond_1

    .line 13
    invoke-static {}, Landroidx/compose/ui/layout/u2;->d()Lkotlin/jvm/functions/Function1;

    .line 16
    move-result-object p5

    .line 17
    :cond_1
    move-object v0, p0

    .line 18
    move-object v1, p1

    .line 19
    move-wide v2, p2

    .line 20
    move-object v5, p5

    .line 21
    invoke-virtual/range {v0 .. v5}, Landroidx/compose/ui/layout/t2$a;->w0(Landroidx/compose/ui/layout/t2;JFLkotlin/jvm/functions/Function1;)V

    .line 24
    return-void

    .line 25
    :cond_2
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 27
    const-string p1, "Super calls with default arguments not supported in this target, function: placeRelativeWithLayer-aW-9-wM"

    .line 29
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 32
    throw p0
.end method

.method public static synthetic z0(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;JLandroidx/compose/ui/graphics/layer/c;FILjava/lang/Object;)V
    .locals 6

    .prologue
    .line 1
    if-nez p7, :cond_1

    .line 3
    and-int/lit8 p6, p6, 0x4

    .line 5
    if-eqz p6, :cond_0

    .line 7
    const/4 p5, 0x0

    .line 8
    :cond_0
    move-object v0, p0

    .line 9
    move-object v1, p1

    .line 10
    move-wide v2, p2

    .line 11
    move-object v4, p4

    .line 12
    move v5, p5

    .line 13
    invoke-virtual/range {v0 .. v5}, Landroidx/compose/ui/layout/t2$a;->x0(Landroidx/compose/ui/layout/t2;JLandroidx/compose/ui/graphics/layer/c;F)V

    .line 16
    return-void

    .line 17
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 19
    const-string p1, "Super calls with default arguments not supported in this target, function: placeRelativeWithLayer-aW-9-wM"

    .line 21
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 24
    throw p0
.end method


# virtual methods
.method public final C0(Landroidx/compose/ui/layout/t2;IIFLkotlin/jvm/functions/Function1;)V
    .locals 4
    .param p1    # Landroidx/compose/ui/layout/t2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/layout/t2;",
            "IIF",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/graphics/j3;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    int-to-long v0, p2

    .line 2
    const/16 p2, 0x20

    .line 4
    shl-long/2addr v0, p2

    .line 5
    int-to-long p2, p3

    .line 6
    const-wide v2, 0xffffffffL

    .line 11
    and-long/2addr p2, v2

    .line 12
    or-long/2addr p2, v0

    .line 13
    invoke-direct {p0, p1}, Landroidx/compose/ui/layout/t2$a;->M(Landroidx/compose/ui/layout/t2;)V

    .line 16
    invoke-static {p1}, Landroidx/compose/ui/layout/t2;->k1(Landroidx/compose/ui/layout/t2;)J

    .line 19
    move-result-wide v0

    .line 20
    invoke-static {p2, p3, v0, v1}, Landroidx/compose/ui/unit/r;->s(JJ)J

    .line 23
    move-result-wide p2

    .line 24
    invoke-virtual {p1, p2, p3, p4, p5}, Landroidx/compose/ui/layout/t2;->C1(JFLkotlin/jvm/functions/Function1;)V

    .line 27
    return-void
.end method

.method public final E0(Landroidx/compose/ui/layout/t2;IILandroidx/compose/ui/graphics/layer/c;F)V
    .locals 4
    .param p1    # Landroidx/compose/ui/layout/t2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/ui/graphics/layer/c;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    int-to-long v0, p2

    .line 2
    const/16 p2, 0x20

    .line 4
    shl-long/2addr v0, p2

    .line 5
    int-to-long p2, p3

    .line 6
    const-wide v2, 0xffffffffL

    .line 11
    and-long/2addr p2, v2

    .line 12
    or-long/2addr p2, v0

    .line 13
    invoke-direct {p0, p1}, Landroidx/compose/ui/layout/t2$a;->M(Landroidx/compose/ui/layout/t2;)V

    .line 16
    invoke-static {p1}, Landroidx/compose/ui/layout/t2;->k1(Landroidx/compose/ui/layout/t2;)J

    .line 19
    move-result-wide v0

    .line 20
    invoke-static {p2, p3, v0, v1}, Landroidx/compose/ui/unit/r;->s(JJ)J

    .line 23
    move-result-wide p2

    .line 24
    invoke-virtual {p1, p2, p3, p5, p4}, Landroidx/compose/ui/layout/t2;->B1(JFLandroidx/compose/ui/graphics/layer/c;)V

    .line 27
    return-void
.end method

.method protected abstract G()Landroidx/compose/ui/unit/x;
    .annotation build Lqd/l;
    .end annotation
.end method

.method public final K0(Landroidx/compose/ui/layout/t2;JFLkotlin/jvm/functions/Function1;)V
    .locals 2
    .param p1    # Landroidx/compose/ui/layout/t2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/layout/t2;",
            "JF",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/graphics/j3;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/ui/layout/t2$a;->M(Landroidx/compose/ui/layout/t2;)V

    .line 4
    invoke-static {p1}, Landroidx/compose/ui/layout/t2;->k1(Landroidx/compose/ui/layout/t2;)J

    .line 7
    move-result-wide v0

    .line 8
    invoke-static {p2, p3, v0, v1}, Landroidx/compose/ui/unit/r;->s(JJ)J

    .line 11
    move-result-wide p2

    .line 12
    invoke-virtual {p1, p2, p3, p4, p5}, Landroidx/compose/ui/layout/t2;->C1(JFLkotlin/jvm/functions/Function1;)V

    .line 15
    return-void
.end method

.method protected abstract L()I
.end method

.method public final L0(Landroidx/compose/ui/layout/t2;JLandroidx/compose/ui/graphics/layer/c;F)V
    .locals 2
    .param p1    # Landroidx/compose/ui/layout/t2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/ui/graphics/layer/c;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/ui/layout/t2$a;->M(Landroidx/compose/ui/layout/t2;)V

    .line 4
    invoke-static {p1}, Landroidx/compose/ui/layout/t2;->k1(Landroidx/compose/ui/layout/t2;)J

    .line 7
    move-result-wide v0

    .line 8
    invoke-static {p2, p3, v0, v1}, Landroidx/compose/ui/unit/r;->s(JJ)J

    .line 11
    move-result-wide p2

    .line 12
    invoke-virtual {p1, p2, p3, p5, p4}, Landroidx/compose/ui/layout/t2;->B1(JFLandroidx/compose/ui/graphics/layer/c;)V

    .line 15
    return-void
.end method

.method public final O(Landroidx/compose/ui/layout/t2;IIF)V
    .locals 4
    .param p1    # Landroidx/compose/ui/layout/t2;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    int-to-long v0, p2

    .line 2
    const/16 p2, 0x20

    .line 4
    shl-long/2addr v0, p2

    .line 5
    int-to-long p2, p3

    .line 6
    const-wide v2, 0xffffffffL

    .line 11
    and-long/2addr p2, v2

    .line 12
    or-long/2addr p2, v0

    .line 13
    invoke-direct {p0, p1}, Landroidx/compose/ui/layout/t2$a;->M(Landroidx/compose/ui/layout/t2;)V

    .line 16
    invoke-static {p1}, Landroidx/compose/ui/layout/t2;->k1(Landroidx/compose/ui/layout/t2;)J

    .line 19
    move-result-wide v0

    .line 20
    invoke-static {p2, p3, v0, v1}, Landroidx/compose/ui/unit/r;->s(JJ)J

    .line 23
    move-result-wide p2

    .line 24
    const/4 v0, 0x0

    .line 25
    invoke-virtual {p1, p2, p3, p4, v0}, Landroidx/compose/ui/layout/t2;->C1(JFLkotlin/jvm/functions/Function1;)V

    .line 28
    return-void
.end method

.method public final Q0(Lkotlin/jvm/functions/Function1;)V
    .locals 1
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/layout/t2$a;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/compose/ui/layout/t2$a;->a:Z

    .line 4
    invoke-interface {p1, p0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    const/4 p1, 0x0

    .line 8
    iput-boolean p1, p0, Landroidx/compose/ui/layout/t2$a;->a:Z

    .line 10
    return-void
.end method

.method public final S(Landroidx/compose/ui/layout/t2;JF)V
    .locals 2
    .param p1    # Landroidx/compose/ui/layout/t2;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/ui/layout/t2$a;->M(Landroidx/compose/ui/layout/t2;)V

    .line 4
    invoke-static {p1}, Landroidx/compose/ui/layout/t2;->k1(Landroidx/compose/ui/layout/t2;)J

    .line 7
    move-result-wide v0

    .line 8
    invoke-static {p2, p3, v0, v1}, Landroidx/compose/ui/unit/r;->s(JJ)J

    .line 11
    move-result-wide p2

    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p1, p2, p3, p4, v0}, Landroidx/compose/ui/layout/t2;->C1(JFLkotlin/jvm/functions/Function1;)V

    .line 16
    return-void
.end method

.method public final W(Landroidx/compose/ui/layout/t2;JFLandroidx/compose/ui/graphics/layer/c;)V
    .locals 2
    .param p1    # Landroidx/compose/ui/layout/t2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/ui/graphics/layer/c;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/ui/layout/t2$a;->M(Landroidx/compose/ui/layout/t2;)V

    .line 4
    invoke-static {p1}, Landroidx/compose/ui/layout/t2;->k1(Landroidx/compose/ui/layout/t2;)J

    .line 7
    move-result-wide v0

    .line 8
    invoke-static {p2, p3, v0, v1}, Landroidx/compose/ui/unit/r;->s(JJ)J

    .line 11
    move-result-wide p2

    .line 12
    invoke-virtual {p1, p2, p3, p4, p5}, Landroidx/compose/ui/layout/t2;->B1(JFLandroidx/compose/ui/graphics/layer/c;)V

    .line 15
    return-void
.end method

.method public X()Landroidx/compose/ui/layout/j0;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public final Y(Landroidx/compose/ui/layout/t2;JFLkotlin/jvm/functions/Function1;)V
    .locals 2
    .param p1    # Landroidx/compose/ui/layout/t2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/layout/t2;",
            "JF",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/graphics/j3;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/ui/layout/t2$a;->M(Landroidx/compose/ui/layout/t2;)V

    .line 4
    invoke-static {p1}, Landroidx/compose/ui/layout/t2;->k1(Landroidx/compose/ui/layout/t2;)J

    .line 7
    move-result-wide v0

    .line 8
    invoke-static {p2, p3, v0, v1}, Landroidx/compose/ui/unit/r;->s(JJ)J

    .line 11
    move-result-wide p2

    .line 12
    invoke-virtual {p1, p2, p3, p4, p5}, Landroidx/compose/ui/layout/t2;->C1(JFLkotlin/jvm/functions/Function1;)V

    .line 15
    return-void
.end method

.method public final Z(Landroidx/compose/ui/layout/t2;JFLandroidx/compose/ui/graphics/layer/c;)V
    .locals 6
    .param p1    # Landroidx/compose/ui/layout/t2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/ui/graphics/layer/c;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/layout/t2$a;->G()Landroidx/compose/ui/unit/x;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Landroidx/compose/ui/unit/x;->Ltr:Landroidx/compose/ui/unit/x;

    .line 7
    if-eq v0, v1, :cond_1

    .line 9
    invoke-virtual {p0}, Landroidx/compose/ui/layout/t2$a;->L()I

    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/ui/layout/t2$a;->L()I

    .line 19
    move-result v0

    .line 20
    invoke-virtual {p1}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 23
    move-result v1

    .line 24
    sub-int/2addr v0, v1

    .line 25
    const/16 v1, 0x20

    .line 27
    shr-long v2, p2, v1

    .line 29
    long-to-int v2, v2

    .line 30
    sub-int/2addr v0, v2

    .line 31
    const-wide v2, 0xffffffffL

    .line 36
    and-long/2addr p2, v2

    .line 37
    long-to-int p2, p2

    .line 38
    int-to-long v4, v0

    .line 39
    shl-long v0, v4, v1

    .line 41
    int-to-long p2, p2

    .line 42
    and-long/2addr p2, v2

    .line 43
    or-long/2addr p2, v0

    .line 44
    invoke-direct {p0, p1}, Landroidx/compose/ui/layout/t2$a;->M(Landroidx/compose/ui/layout/t2;)V

    .line 47
    invoke-static {p1}, Landroidx/compose/ui/layout/t2;->k1(Landroidx/compose/ui/layout/t2;)J

    .line 50
    move-result-wide v0

    .line 51
    invoke-static {p2, p3, v0, v1}, Landroidx/compose/ui/unit/r;->s(JJ)J

    .line 54
    move-result-wide p2

    .line 55
    invoke-virtual {p1, p2, p3, p4, p5}, Landroidx/compose/ui/layout/t2;->B1(JFLandroidx/compose/ui/graphics/layer/c;)V

    .line 58
    return-void

    .line 59
    :cond_1
    :goto_0
    invoke-direct {p0, p1}, Landroidx/compose/ui/layout/t2$a;->M(Landroidx/compose/ui/layout/t2;)V

    .line 62
    invoke-static {p1}, Landroidx/compose/ui/layout/t2;->k1(Landroidx/compose/ui/layout/t2;)J

    .line 65
    move-result-wide v0

    .line 66
    invoke-static {p2, p3, v0, v1}, Landroidx/compose/ui/unit/r;->s(JJ)J

    .line 69
    move-result-wide p2

    .line 70
    invoke-virtual {p1, p2, p3, p4, p5}, Landroidx/compose/ui/layout/t2;->B1(JFLandroidx/compose/ui/graphics/layer/c;)V

    .line 73
    return-void
.end method

.method public a()F
    .locals 1

    .prologue
    .line 1
    const/high16 v0, 0x3f800000    # 1.0f

    .line 3
    return v0
.end method

.method public final b0(Landroidx/compose/ui/layout/t2;JFLkotlin/jvm/functions/Function1;)V
    .locals 6
    .param p1    # Landroidx/compose/ui/layout/t2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/layout/t2;",
            "JF",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/graphics/j3;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/layout/t2$a;->G()Landroidx/compose/ui/unit/x;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Landroidx/compose/ui/unit/x;->Ltr:Landroidx/compose/ui/unit/x;

    .line 7
    if-eq v0, v1, :cond_1

    .line 9
    invoke-virtual {p0}, Landroidx/compose/ui/layout/t2$a;->L()I

    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/ui/layout/t2$a;->L()I

    .line 19
    move-result v0

    .line 20
    invoke-virtual {p1}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 23
    move-result v1

    .line 24
    sub-int/2addr v0, v1

    .line 25
    const/16 v1, 0x20

    .line 27
    shr-long v2, p2, v1

    .line 29
    long-to-int v2, v2

    .line 30
    sub-int/2addr v0, v2

    .line 31
    const-wide v2, 0xffffffffL

    .line 36
    and-long/2addr p2, v2

    .line 37
    long-to-int p2, p2

    .line 38
    int-to-long v4, v0

    .line 39
    shl-long v0, v4, v1

    .line 41
    int-to-long p2, p2

    .line 42
    and-long/2addr p2, v2

    .line 43
    or-long/2addr p2, v0

    .line 44
    invoke-direct {p0, p1}, Landroidx/compose/ui/layout/t2$a;->M(Landroidx/compose/ui/layout/t2;)V

    .line 47
    invoke-static {p1}, Landroidx/compose/ui/layout/t2;->k1(Landroidx/compose/ui/layout/t2;)J

    .line 50
    move-result-wide v0

    .line 51
    invoke-static {p2, p3, v0, v1}, Landroidx/compose/ui/unit/r;->s(JJ)J

    .line 54
    move-result-wide p2

    .line 55
    invoke-virtual {p1, p2, p3, p4, p5}, Landroidx/compose/ui/layout/t2;->C1(JFLkotlin/jvm/functions/Function1;)V

    .line 58
    return-void

    .line 59
    :cond_1
    :goto_0
    invoke-direct {p0, p1}, Landroidx/compose/ui/layout/t2$a;->M(Landroidx/compose/ui/layout/t2;)V

    .line 62
    invoke-static {p1}, Landroidx/compose/ui/layout/t2;->k1(Landroidx/compose/ui/layout/t2;)J

    .line 65
    move-result-wide v0

    .line 66
    invoke-static {p2, p3, v0, v1}, Landroidx/compose/ui/unit/r;->s(JJ)J

    .line 69
    move-result-wide p2

    .line 70
    invoke-virtual {p1, p2, p3, p4, p5}, Landroidx/compose/ui/layout/t2;->C1(JFLkotlin/jvm/functions/Function1;)V

    .line 73
    return-void
.end method

.method public final c0(Landroidx/compose/ui/layout/t2;IIF)V
    .locals 8
    .param p1    # Landroidx/compose/ui/layout/t2;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    int-to-long v0, p2

    .line 2
    const/16 p2, 0x20

    .line 4
    shl-long/2addr v0, p2

    .line 5
    int-to-long v2, p3

    .line 6
    const-wide v4, 0xffffffffL

    .line 11
    and-long/2addr v2, v4

    .line 12
    or-long/2addr v0, v2

    .line 13
    invoke-virtual {p0}, Landroidx/compose/ui/layout/t2$a;->G()Landroidx/compose/ui/unit/x;

    .line 16
    move-result-object p3

    .line 17
    sget-object v2, Landroidx/compose/ui/unit/x;->Ltr:Landroidx/compose/ui/unit/x;

    .line 19
    const/4 v3, 0x0

    .line 20
    if-eq p3, v2, :cond_1

    .line 22
    invoke-virtual {p0}, Landroidx/compose/ui/layout/t2$a;->L()I

    .line 25
    move-result p3

    .line 26
    if-nez p3, :cond_0

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/ui/layout/t2$a;->L()I

    .line 32
    move-result p3

    .line 33
    invoke-virtual {p1}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 36
    move-result v2

    .line 37
    sub-int/2addr p3, v2

    .line 38
    shr-long v6, v0, p2

    .line 40
    long-to-int v2, v6

    .line 41
    sub-int/2addr p3, v2

    .line 42
    and-long/2addr v0, v4

    .line 43
    long-to-int v0, v0

    .line 44
    int-to-long v1, p3

    .line 45
    shl-long p2, v1, p2

    .line 47
    int-to-long v0, v0

    .line 48
    and-long/2addr v0, v4

    .line 49
    or-long/2addr p2, v0

    .line 50
    invoke-direct {p0, p1}, Landroidx/compose/ui/layout/t2$a;->M(Landroidx/compose/ui/layout/t2;)V

    .line 53
    invoke-static {p1}, Landroidx/compose/ui/layout/t2;->k1(Landroidx/compose/ui/layout/t2;)J

    .line 56
    move-result-wide v0

    .line 57
    invoke-static {p2, p3, v0, v1}, Landroidx/compose/ui/unit/r;->s(JJ)J

    .line 60
    move-result-wide p2

    .line 61
    invoke-virtual {p1, p2, p3, p4, v3}, Landroidx/compose/ui/layout/t2;->C1(JFLkotlin/jvm/functions/Function1;)V

    .line 64
    return-void

    .line 65
    :cond_1
    :goto_0
    invoke-direct {p0, p1}, Landroidx/compose/ui/layout/t2$a;->M(Landroidx/compose/ui/layout/t2;)V

    .line 68
    invoke-static {p1}, Landroidx/compose/ui/layout/t2;->k1(Landroidx/compose/ui/layout/t2;)J

    .line 71
    move-result-wide p2

    .line 72
    invoke-static {v0, v1, p2, p3}, Landroidx/compose/ui/unit/r;->s(JJ)J

    .line 75
    move-result-wide p2

    .line 76
    invoke-virtual {p1, p2, p3, p4, v3}, Landroidx/compose/ui/layout/t2;->C1(JFLkotlin/jvm/functions/Function1;)V

    .line 79
    return-void
.end method

.method public final h0(Landroidx/compose/ui/layout/t2;JF)V
    .locals 7
    .param p1    # Landroidx/compose/ui/layout/t2;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/layout/t2$a;->G()Landroidx/compose/ui/unit/x;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Landroidx/compose/ui/unit/x;->Ltr:Landroidx/compose/ui/unit/x;

    .line 7
    const/4 v2, 0x0

    .line 8
    if-eq v0, v1, :cond_1

    .line 10
    invoke-virtual {p0}, Landroidx/compose/ui/layout/t2$a;->L()I

    .line 13
    move-result v0

    .line 14
    if-nez v0, :cond_0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/ui/layout/t2$a;->L()I

    .line 20
    move-result v0

    .line 21
    invoke-virtual {p1}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 24
    move-result v1

    .line 25
    sub-int/2addr v0, v1

    .line 26
    const/16 v1, 0x20

    .line 28
    shr-long v3, p2, v1

    .line 30
    long-to-int v3, v3

    .line 31
    sub-int/2addr v0, v3

    .line 32
    const-wide v3, 0xffffffffL

    .line 37
    and-long/2addr p2, v3

    .line 38
    long-to-int p2, p2

    .line 39
    int-to-long v5, v0

    .line 40
    shl-long v0, v5, v1

    .line 42
    int-to-long p2, p2

    .line 43
    and-long/2addr p2, v3

    .line 44
    or-long/2addr p2, v0

    .line 45
    invoke-direct {p0, p1}, Landroidx/compose/ui/layout/t2$a;->M(Landroidx/compose/ui/layout/t2;)V

    .line 48
    invoke-static {p1}, Landroidx/compose/ui/layout/t2;->k1(Landroidx/compose/ui/layout/t2;)J

    .line 51
    move-result-wide v0

    .line 52
    invoke-static {p2, p3, v0, v1}, Landroidx/compose/ui/unit/r;->s(JJ)J

    .line 55
    move-result-wide p2

    .line 56
    invoke-virtual {p1, p2, p3, p4, v2}, Landroidx/compose/ui/layout/t2;->C1(JFLkotlin/jvm/functions/Function1;)V

    .line 59
    return-void

    .line 60
    :cond_1
    :goto_0
    invoke-direct {p0, p1}, Landroidx/compose/ui/layout/t2$a;->M(Landroidx/compose/ui/layout/t2;)V

    .line 63
    invoke-static {p1}, Landroidx/compose/ui/layout/t2;->k1(Landroidx/compose/ui/layout/t2;)J

    .line 66
    move-result-wide v0

    .line 67
    invoke-static {p2, p3, v0, v1}, Landroidx/compose/ui/unit/r;->s(JJ)J

    .line 70
    move-result-wide p2

    .line 71
    invoke-virtual {p1, p2, p3, p4, v2}, Landroidx/compose/ui/layout/t2;->C1(JFLkotlin/jvm/functions/Function1;)V

    .line 74
    return-void
.end method

.method public final l0(Landroidx/compose/ui/layout/t2;IIFLkotlin/jvm/functions/Function1;)V
    .locals 6
    .param p1    # Landroidx/compose/ui/layout/t2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/layout/t2;",
            "IIF",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/graphics/j3;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    int-to-long v0, p2

    .line 2
    const/16 p2, 0x20

    .line 4
    shl-long/2addr v0, p2

    .line 5
    int-to-long v2, p3

    .line 6
    const-wide v4, 0xffffffffL

    .line 11
    and-long/2addr v2, v4

    .line 12
    or-long/2addr v0, v2

    .line 13
    invoke-virtual {p0}, Landroidx/compose/ui/layout/t2$a;->G()Landroidx/compose/ui/unit/x;

    .line 16
    move-result-object p3

    .line 17
    sget-object v2, Landroidx/compose/ui/unit/x;->Ltr:Landroidx/compose/ui/unit/x;

    .line 19
    if-eq p3, v2, :cond_1

    .line 21
    invoke-virtual {p0}, Landroidx/compose/ui/layout/t2$a;->L()I

    .line 24
    move-result p3

    .line 25
    if-nez p3, :cond_0

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/ui/layout/t2$a;->L()I

    .line 31
    move-result p3

    .line 32
    invoke-virtual {p1}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 35
    move-result v2

    .line 36
    sub-int/2addr p3, v2

    .line 37
    shr-long v2, v0, p2

    .line 39
    long-to-int v2, v2

    .line 40
    sub-int/2addr p3, v2

    .line 41
    and-long/2addr v0, v4

    .line 42
    long-to-int v0, v0

    .line 43
    int-to-long v1, p3

    .line 44
    shl-long p2, v1, p2

    .line 46
    int-to-long v0, v0

    .line 47
    and-long/2addr v0, v4

    .line 48
    or-long/2addr p2, v0

    .line 49
    invoke-direct {p0, p1}, Landroidx/compose/ui/layout/t2$a;->M(Landroidx/compose/ui/layout/t2;)V

    .line 52
    invoke-static {p1}, Landroidx/compose/ui/layout/t2;->k1(Landroidx/compose/ui/layout/t2;)J

    .line 55
    move-result-wide v0

    .line 56
    invoke-static {p2, p3, v0, v1}, Landroidx/compose/ui/unit/r;->s(JJ)J

    .line 59
    move-result-wide p2

    .line 60
    invoke-virtual {p1, p2, p3, p4, p5}, Landroidx/compose/ui/layout/t2;->C1(JFLkotlin/jvm/functions/Function1;)V

    .line 63
    return-void

    .line 64
    :cond_1
    :goto_0
    invoke-direct {p0, p1}, Landroidx/compose/ui/layout/t2$a;->M(Landroidx/compose/ui/layout/t2;)V

    .line 67
    invoke-static {p1}, Landroidx/compose/ui/layout/t2;->k1(Landroidx/compose/ui/layout/t2;)J

    .line 70
    move-result-wide p2

    .line 71
    invoke-static {v0, v1, p2, p3}, Landroidx/compose/ui/unit/r;->s(JJ)J

    .line 74
    move-result-wide p2

    .line 75
    invoke-virtual {p1, p2, p3, p4, p5}, Landroidx/compose/ui/layout/t2;->C1(JFLkotlin/jvm/functions/Function1;)V

    .line 78
    return-void
.end method

.method public final q0(Landroidx/compose/ui/layout/t2;IILandroidx/compose/ui/graphics/layer/c;F)V
    .locals 6
    .param p1    # Landroidx/compose/ui/layout/t2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/ui/graphics/layer/c;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    int-to-long v0, p2

    .line 2
    const/16 p2, 0x20

    .line 4
    shl-long/2addr v0, p2

    .line 5
    int-to-long v2, p3

    .line 6
    const-wide v4, 0xffffffffL

    .line 11
    and-long/2addr v2, v4

    .line 12
    or-long/2addr v0, v2

    .line 13
    invoke-virtual {p0}, Landroidx/compose/ui/layout/t2$a;->G()Landroidx/compose/ui/unit/x;

    .line 16
    move-result-object p3

    .line 17
    sget-object v2, Landroidx/compose/ui/unit/x;->Ltr:Landroidx/compose/ui/unit/x;

    .line 19
    if-eq p3, v2, :cond_1

    .line 21
    invoke-virtual {p0}, Landroidx/compose/ui/layout/t2$a;->L()I

    .line 24
    move-result p3

    .line 25
    if-nez p3, :cond_0

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/ui/layout/t2$a;->L()I

    .line 31
    move-result p3

    .line 32
    invoke-virtual {p1}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 35
    move-result v2

    .line 36
    sub-int/2addr p3, v2

    .line 37
    shr-long v2, v0, p2

    .line 39
    long-to-int v2, v2

    .line 40
    sub-int/2addr p3, v2

    .line 41
    and-long/2addr v0, v4

    .line 42
    long-to-int v0, v0

    .line 43
    int-to-long v1, p3

    .line 44
    shl-long p2, v1, p2

    .line 46
    int-to-long v0, v0

    .line 47
    and-long/2addr v0, v4

    .line 48
    or-long/2addr p2, v0

    .line 49
    invoke-direct {p0, p1}, Landroidx/compose/ui/layout/t2$a;->M(Landroidx/compose/ui/layout/t2;)V

    .line 52
    invoke-static {p1}, Landroidx/compose/ui/layout/t2;->k1(Landroidx/compose/ui/layout/t2;)J

    .line 55
    move-result-wide v0

    .line 56
    invoke-static {p2, p3, v0, v1}, Landroidx/compose/ui/unit/r;->s(JJ)J

    .line 59
    move-result-wide p2

    .line 60
    invoke-virtual {p1, p2, p3, p5, p4}, Landroidx/compose/ui/layout/t2;->B1(JFLandroidx/compose/ui/graphics/layer/c;)V

    .line 63
    return-void

    .line 64
    :cond_1
    :goto_0
    invoke-direct {p0, p1}, Landroidx/compose/ui/layout/t2$a;->M(Landroidx/compose/ui/layout/t2;)V

    .line 67
    invoke-static {p1}, Landroidx/compose/ui/layout/t2;->k1(Landroidx/compose/ui/layout/t2;)J

    .line 70
    move-result-wide p2

    .line 71
    invoke-static {v0, v1, p2, p3}, Landroidx/compose/ui/unit/r;->s(JJ)J

    .line 74
    move-result-wide p2

    .line 75
    invoke-virtual {p1, p2, p3, p5, p4}, Landroidx/compose/ui/layout/t2;->B1(JFLandroidx/compose/ui/graphics/layer/c;)V

    .line 78
    return-void
.end method

.method public s0()F
    .locals 1

    .prologue
    .line 1
    const/high16 v0, 0x3f800000    # 1.0f

    .line 3
    return v0
.end method

.method public final w0(Landroidx/compose/ui/layout/t2;JFLkotlin/jvm/functions/Function1;)V
    .locals 6
    .param p1    # Landroidx/compose/ui/layout/t2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/layout/t2;",
            "JF",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/graphics/j3;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/layout/t2$a;->G()Landroidx/compose/ui/unit/x;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Landroidx/compose/ui/unit/x;->Ltr:Landroidx/compose/ui/unit/x;

    .line 7
    if-eq v0, v1, :cond_1

    .line 9
    invoke-virtual {p0}, Landroidx/compose/ui/layout/t2$a;->L()I

    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/ui/layout/t2$a;->L()I

    .line 19
    move-result v0

    .line 20
    invoke-virtual {p1}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 23
    move-result v1

    .line 24
    sub-int/2addr v0, v1

    .line 25
    const/16 v1, 0x20

    .line 27
    shr-long v2, p2, v1

    .line 29
    long-to-int v2, v2

    .line 30
    sub-int/2addr v0, v2

    .line 31
    const-wide v2, 0xffffffffL

    .line 36
    and-long/2addr p2, v2

    .line 37
    long-to-int p2, p2

    .line 38
    int-to-long v4, v0

    .line 39
    shl-long v0, v4, v1

    .line 41
    int-to-long p2, p2

    .line 42
    and-long/2addr p2, v2

    .line 43
    or-long/2addr p2, v0

    .line 44
    invoke-direct {p0, p1}, Landroidx/compose/ui/layout/t2$a;->M(Landroidx/compose/ui/layout/t2;)V

    .line 47
    invoke-static {p1}, Landroidx/compose/ui/layout/t2;->k1(Landroidx/compose/ui/layout/t2;)J

    .line 50
    move-result-wide v0

    .line 51
    invoke-static {p2, p3, v0, v1}, Landroidx/compose/ui/unit/r;->s(JJ)J

    .line 54
    move-result-wide p2

    .line 55
    invoke-virtual {p1, p2, p3, p4, p5}, Landroidx/compose/ui/layout/t2;->C1(JFLkotlin/jvm/functions/Function1;)V

    .line 58
    return-void

    .line 59
    :cond_1
    :goto_0
    invoke-direct {p0, p1}, Landroidx/compose/ui/layout/t2$a;->M(Landroidx/compose/ui/layout/t2;)V

    .line 62
    invoke-static {p1}, Landroidx/compose/ui/layout/t2;->k1(Landroidx/compose/ui/layout/t2;)J

    .line 65
    move-result-wide v0

    .line 66
    invoke-static {p2, p3, v0, v1}, Landroidx/compose/ui/unit/r;->s(JJ)J

    .line 69
    move-result-wide p2

    .line 70
    invoke-virtual {p1, p2, p3, p4, p5}, Landroidx/compose/ui/layout/t2;->C1(JFLkotlin/jvm/functions/Function1;)V

    .line 73
    return-void
.end method

.method public final x0(Landroidx/compose/ui/layout/t2;JLandroidx/compose/ui/graphics/layer/c;F)V
    .locals 6
    .param p1    # Landroidx/compose/ui/layout/t2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/ui/graphics/layer/c;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/layout/t2$a;->G()Landroidx/compose/ui/unit/x;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Landroidx/compose/ui/unit/x;->Ltr:Landroidx/compose/ui/unit/x;

    .line 7
    if-eq v0, v1, :cond_1

    .line 9
    invoke-virtual {p0}, Landroidx/compose/ui/layout/t2$a;->L()I

    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/ui/layout/t2$a;->L()I

    .line 19
    move-result v0

    .line 20
    invoke-virtual {p1}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 23
    move-result v1

    .line 24
    sub-int/2addr v0, v1

    .line 25
    const/16 v1, 0x20

    .line 27
    shr-long v2, p2, v1

    .line 29
    long-to-int v2, v2

    .line 30
    sub-int/2addr v0, v2

    .line 31
    const-wide v2, 0xffffffffL

    .line 36
    and-long/2addr p2, v2

    .line 37
    long-to-int p2, p2

    .line 38
    int-to-long v4, v0

    .line 39
    shl-long v0, v4, v1

    .line 41
    int-to-long p2, p2

    .line 42
    and-long/2addr p2, v2

    .line 43
    or-long/2addr p2, v0

    .line 44
    invoke-direct {p0, p1}, Landroidx/compose/ui/layout/t2$a;->M(Landroidx/compose/ui/layout/t2;)V

    .line 47
    invoke-static {p1}, Landroidx/compose/ui/layout/t2;->k1(Landroidx/compose/ui/layout/t2;)J

    .line 50
    move-result-wide v0

    .line 51
    invoke-static {p2, p3, v0, v1}, Landroidx/compose/ui/unit/r;->s(JJ)J

    .line 54
    move-result-wide p2

    .line 55
    invoke-virtual {p1, p2, p3, p5, p4}, Landroidx/compose/ui/layout/t2;->B1(JFLandroidx/compose/ui/graphics/layer/c;)V

    .line 58
    return-void

    .line 59
    :cond_1
    :goto_0
    invoke-direct {p0, p1}, Landroidx/compose/ui/layout/t2$a;->M(Landroidx/compose/ui/layout/t2;)V

    .line 62
    invoke-static {p1}, Landroidx/compose/ui/layout/t2;->k1(Landroidx/compose/ui/layout/t2;)J

    .line 65
    move-result-wide v0

    .line 66
    invoke-static {p2, p3, v0, v1}, Landroidx/compose/ui/unit/r;->s(JJ)J

    .line 69
    move-result-wide p2

    .line 70
    invoke-virtual {p1, p2, p3, p5, p4}, Landroidx/compose/ui/layout/t2;->B1(JFLandroidx/compose/ui/graphics/layer/c;)V

    .line 73
    return-void
.end method

.method public z(Landroidx/compose/ui/layout/d3;F)F
    .locals 0
    .param p1    # Landroidx/compose/ui/layout/d3;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    return p2
.end method
