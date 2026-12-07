.class public final Landroidx/compose/animation/x1;
.super Ljava/lang/Object;
.source "SharedElementEntry.kt"

# interfaces
.implements Landroidx/compose/animation/a1;
.implements Landroidx/compose/runtime/f7;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSharedElementEntry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedElementEntry.kt\nandroidx/compose/animation/SharedElementEntry\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 SnapshotFloatState.kt\nandroidx/compose/runtime/PrimitiveSnapshotStateKt__SnapshotFloatStateKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 6 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 7 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 8 SharedTransitionStateMachine.kt\nandroidx/compose/animation/SharedTransitionStateMachineKt\n+ 9 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n*L\n1#1,145:1\n85#2:146\n117#2,2:147\n85#2:152\n117#2,2:153\n85#2:155\n117#2,2:156\n85#2:158\n117#2,2:159\n85#2:161\n117#2,2:162\n85#2:164\n117#2,2:165\n85#2:167\n117#2,2:168\n85#2:170\n117#2,2:171\n85#2:217\n117#2,2:218\n80#3:149\n113#3,2:150\n1#4:173\n71#5:174\n65#5:175\n73#5:178\n69#5:179\n60#6:176\n70#6:180\n22#7:177\n33#8,4:181\n221#9,5:185\n249#9,9:190\n120#9,7:199\n259#9,4:206\n120#9,7:210\n*S KotlinDebug\n*F\n+ 1 SharedElementEntry.kt\nandroidx/compose/animation/SharedElementEntry\n*L\n44#1:146\n44#1:147,2\n47#1:152\n47#1:153,2\n48#1:155\n48#1:156,2\n49#1:158\n49#1:159,2\n50#1:161\n50#1:162,2\n51#1:164\n51#1:165,2\n52#1:167\n52#1:168,2\n53#1:170\n53#1:171,2\n101#1:217\n101#1:218,2\n45#1:149\n45#1:150,2\n80#1:174\n80#1:175\n80#1:178\n80#1:179\n80#1:176\n80#1:180\n80#1:177\n81#1:181,4\n86#1:185,5\n86#1:190,9\n86#1:199,7\n86#1:206,4\n87#1:210,7\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008.\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u000f\u0008\u0001\u0018\u00002\u00020\u00012\u00020\u0002BG\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000c\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\t\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u0014\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u001aH\u0016\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u001aH\u0016\u00a2\u0006\u0004\u0008\u001f\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001aH\u0016\u00a2\u0006\u0004\u0008 \u0010\u001eR+\u0010(\u001a\u00020\t2\u0006\u0010!\u001a\u00020\t8F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008\"\u0010#\u001a\u0004\u0008$\u0010%\"\u0004\u0008&\u0010\'R+\u0010\u0011\u001a\u00020\u00102\u0006\u0010!\u001a\u00020\u00108V@VX\u0096\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008\u001b\u0010)\u001a\u0004\u0008*\u0010+\"\u0004\u0008,\u0010-R+\u0010\r\u001a\u00020\t2\u0006\u0010!\u001a\u00020\t8F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008\u0016\u0010#\u001a\u0004\u0008.\u0010%\"\u0004\u0008/\u0010\'R+\u0010\u0004\u001a\u00020\u00032\u0006\u0010!\u001a\u00020\u00038F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u00080\u0010#\u001a\u0004\u00081\u00102\"\u0004\u00083\u00104R+\u0010\u0006\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u00058F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u00085\u0010#\u001a\u0004\u00080\u00106\"\u0004\u00087\u00108R+\u0010\u0008\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u00078F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u00089\u0010#\u001a\u0004\u0008:\u0010;\"\u0004\u0008<\u0010=R+\u0010\n\u001a\u00020\t2\u0006\u0010!\u001a\u00020\t8F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008>\u0010#\u001a\u0004\u0008?\u0010%\"\u0004\u0008@\u0010\'R+\u0010\u000c\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u000b8F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008A\u0010#\u001a\u0004\u0008A\u0010B\"\u0004\u0008C\u0010DR+\u0010\u000f\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\u000e8F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008:\u0010#\u001a\u0004\u0008E\u0010F\"\u0004\u0008G\u0010HR$\u0010N\u001a\u0004\u0018\u00010I8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008\u001d\u0010J\u001a\u0004\u00089\u0010K\"\u0004\u0008L\u0010MR$\u0010S\u001a\u0004\u0018\u00010\u00008\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008.\u0010O\u001a\u0004\u0008\"\u0010P\"\u0004\u0008Q\u0010RR$\u0010Y\u001a\u0004\u0018\u00010T8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008?\u0010U\u001a\u0004\u00085\u0010V\"\u0004\u0008W\u0010XR/\u0010^\u001a\u0004\u0018\u00010Z2\u0008\u0010!\u001a\u0004\u0018\u00010Z8F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u00081\u0010#\u001a\u0004\u0008>\u0010[\"\u0004\u0008\\\u0010]R\u0014\u0010`\u001a\u00020\t8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008_\u0010%R\u0011\u0010b\u001a\u00020\t8F\u00a2\u0006\u0006\u001a\u0004\u0008a\u0010%R\u0011\u0010d\u001a\u00020\t8F\u00a2\u0006\u0006\u001a\u0004\u0008c\u0010%R\u0014\u0010f\u001a\u00020\t8@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008e\u0010%R\u0011\u0010h\u001a\u00020\t8F\u00a2\u0006\u0006\u001a\u0004\u0008g\u0010%\u00a8\u0006i"
    }
    d2 = {
        "Landroidx/compose/animation/x1;",
        "Landroidx/compose/animation/a1;",
        "Landroidx/compose/runtime/f7;",
        "Landroidx/compose/animation/w1;",
        "sharedElement",
        "Landroidx/compose/animation/t;",
        "boundsAnimation",
        "Landroidx/compose/animation/b2$b;",
        "placeholderSize",
        "",
        "renderOnlyWhenVisible",
        "Landroidx/compose/animation/b2$a;",
        "overlayClip",
        "renderInOverlayDuringTransition",
        "Landroidx/compose/animation/b2$e;",
        "userState",
        "",
        "zIndex",
        "<init>",
        "(Landroidx/compose/animation/w1;Landroidx/compose/animation/t;Landroidx/compose/animation/b2$b;ZLandroidx/compose/animation/b2$a;ZLandroidx/compose/animation/b2$e;F)V",
        "Lo0/j;",
        "previousTargetBoundsBeforeLosingTarget",
        "c",
        "(Lo0/j;)Lo0/j;",
        "Landroidx/compose/ui/graphics/drawscope/f;",
        "drawScope",
        "",
        "b",
        "(Landroidx/compose/ui/graphics/drawscope/f;)V",
        "j",
        "()V",
        "w",
        "q",
        "<set-?>",
        "a",
        "Landroidx/compose/runtime/e5;",
        "t",
        "()Z",
        "v",
        "(Z)V",
        "isAttached",
        "Landroidx/compose/runtime/b5;",
        "getZIndex",
        "()F",
        "I",
        "(F)V",
        "k",
        "E",
        "d",
        "m",
        "()Landroidx/compose/animation/w1;",
        "G",
        "(Landroidx/compose/animation/w1;)V",
        "e",
        "()Landroidx/compose/animation/t;",
        "x",
        "(Landroidx/compose/animation/t;)V",
        "f",
        "i",
        "()Landroidx/compose/animation/b2$b;",
        "D",
        "(Landroidx/compose/animation/b2$b;)V",
        "g",
        "l",
        "F",
        "h",
        "()Landroidx/compose/animation/b2$a;",
        "B",
        "(Landroidx/compose/animation/b2$a;)V",
        "s",
        "()Landroidx/compose/animation/b2$e;",
        "H",
        "(Landroidx/compose/animation/b2$e;)V",
        "Landroidx/compose/ui/graphics/d4;",
        "Landroidx/compose/ui/graphics/d4;",
        "()Landroidx/compose/ui/graphics/d4;",
        "z",
        "(Landroidx/compose/ui/graphics/d4;)V",
        "clipPathInOverlay",
        "Landroidx/compose/animation/x1;",
        "()Landroidx/compose/animation/x1;",
        "C",
        "(Landroidx/compose/animation/x1;)V",
        "parentState",
        "Landroidx/compose/animation/x;",
        "Landroidx/compose/animation/x;",
        "()Landroidx/compose/animation/x;",
        "y",
        "(Landroidx/compose/animation/x;)V",
        "boundsProvider",
        "Landroidx/compose/ui/graphics/layer/c;",
        "()Landroidx/compose/ui/graphics/layer/c;",
        "A",
        "(Landroidx/compose/ui/graphics/layer/c;)V",
        "layer",
        "n",
        "shouldRenderAtAll",
        "u",
        "isEnabled",
        "r",
        "target",
        "o",
        "shouldRenderInOverlay",
        "p",
        "shouldRenderInPlace",
        "animation"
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
        "SMAP\nSharedElementEntry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedElementEntry.kt\nandroidx/compose/animation/SharedElementEntry\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 SnapshotFloatState.kt\nandroidx/compose/runtime/PrimitiveSnapshotStateKt__SnapshotFloatStateKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 6 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 7 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 8 SharedTransitionStateMachine.kt\nandroidx/compose/animation/SharedTransitionStateMachineKt\n+ 9 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n*L\n1#1,145:1\n85#2:146\n117#2,2:147\n85#2:152\n117#2,2:153\n85#2:155\n117#2,2:156\n85#2:158\n117#2,2:159\n85#2:161\n117#2,2:162\n85#2:164\n117#2,2:165\n85#2:167\n117#2,2:168\n85#2:170\n117#2,2:171\n85#2:217\n117#2,2:218\n80#3:149\n113#3,2:150\n1#4:173\n71#5:174\n65#5:175\n73#5:178\n69#5:179\n60#6:176\n70#6:180\n22#7:177\n33#8,4:181\n221#9,5:185\n249#9,9:190\n120#9,7:199\n259#9,4:206\n120#9,7:210\n*S KotlinDebug\n*F\n+ 1 SharedElementEntry.kt\nandroidx/compose/animation/SharedElementEntry\n*L\n44#1:146\n44#1:147,2\n47#1:152\n47#1:153,2\n48#1:155\n48#1:156,2\n49#1:158\n49#1:159,2\n50#1:161\n50#1:162,2\n51#1:164\n51#1:165,2\n52#1:167\n52#1:168,2\n53#1:170\n53#1:171,2\n101#1:217\n101#1:218,2\n45#1:149\n45#1:150,2\n80#1:174\n80#1:175\n80#1:178\n80#1:179\n80#1:176\n80#1:180\n80#1:177\n81#1:181,4\n86#1:185,5\n86#1:190,9\n86#1:199,7\n86#1:206,4\n87#1:210,7\n*E\n"
    }
.end annotation


# static fields
.field public static final n:I = 0x8


# instance fields
.field private final a:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroidx/compose/runtime/b5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final e:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final f:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final g:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final h:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final i:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private j:Landroidx/compose/ui/graphics/d4;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private k:Landroidx/compose/animation/x1;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private l:Landroidx/compose/animation/x;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final m:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(Landroidx/compose/animation/w1;Landroidx/compose/animation/t;Landroidx/compose/animation/b2$b;ZLandroidx/compose/animation/b2$a;ZLandroidx/compose/animation/b2$e;F)V
    .locals 3
    .param p1    # Landroidx/compose/animation/w1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/animation/t;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/animation/b2$b;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/animation/b2$a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p7    # Landroidx/compose/animation/b2$e;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 6
    const/4 v1, 0x0

    .line 7
    const/4 v2, 0x2

    .line 8
    invoke-static {v0, v1, v2, v1}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    .line 11
    move-result-object v0

    .line 12
    iput-object v0, p0, Landroidx/compose/animation/x1;->a:Landroidx/compose/runtime/e5;

    .line 14
    invoke-static {p8}, Landroidx/compose/runtime/a6;->b(F)Landroidx/compose/runtime/b5;

    .line 17
    move-result-object p8

    .line 18
    iput-object p8, p0, Landroidx/compose/animation/x1;->b:Landroidx/compose/runtime/b5;

    .line 20
    invoke-static {p6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 23
    move-result-object p6

    .line 24
    invoke-static {p6, v1, v2, v1}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    .line 27
    move-result-object p6

    .line 28
    iput-object p6, p0, Landroidx/compose/animation/x1;->c:Landroidx/compose/runtime/e5;

    .line 30
    invoke-static {p1, v1, v2, v1}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    .line 33
    move-result-object p1

    .line 34
    iput-object p1, p0, Landroidx/compose/animation/x1;->d:Landroidx/compose/runtime/e5;

    .line 36
    invoke-static {p2, v1, v2, v1}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    .line 39
    move-result-object p1

    .line 40
    iput-object p1, p0, Landroidx/compose/animation/x1;->e:Landroidx/compose/runtime/e5;

    .line 42
    invoke-static {p3, v1, v2, v1}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    .line 45
    move-result-object p1

    .line 46
    iput-object p1, p0, Landroidx/compose/animation/x1;->f:Landroidx/compose/runtime/e5;

    .line 48
    invoke-static {p4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 51
    move-result-object p1

    .line 52
    invoke-static {p1, v1, v2, v1}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    .line 55
    move-result-object p1

    .line 56
    iput-object p1, p0, Landroidx/compose/animation/x1;->g:Landroidx/compose/runtime/e5;

    .line 58
    invoke-static {p5, v1, v2, v1}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    .line 61
    move-result-object p1

    .line 62
    iput-object p1, p0, Landroidx/compose/animation/x1;->h:Landroidx/compose/runtime/e5;

    .line 64
    invoke-static {p7, v1, v2, v1}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    .line 67
    move-result-object p1

    .line 68
    iput-object p1, p0, Landroidx/compose/animation/x1;->i:Landroidx/compose/runtime/e5;

    .line 70
    invoke-static {v1, v1, v2, v1}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    .line 73
    move-result-object p1

    .line 74
    iput-object p1, p0, Landroidx/compose/animation/x1;->m:Landroidx/compose/runtime/e5;

    .line 76
    return-void
.end method

.method private final n()Z
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/animation/x1;->d()Landroidx/compose/animation/t;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/animation/t;->h()Z

    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_2

    .line 11
    invoke-virtual {p0}, Landroidx/compose/animation/x1;->m()Landroidx/compose/animation/w1;

    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Landroidx/compose/animation/w1;->m()Landroidx/compose/animation/g2$a;

    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Landroidx/compose/animation/g2$a;->d()Z

    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_0

    .line 25
    invoke-virtual {p0}, Landroidx/compose/animation/x1;->m()Landroidx/compose/animation/w1;

    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0}, Landroidx/compose/animation/w1;->m()Landroidx/compose/animation/g2$a;

    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v0}, Landroidx/compose/animation/g2$a;->b()Z

    .line 36
    move-result v0

    .line 37
    if-eqz v0, :cond_2

    .line 39
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/animation/x1;->l()Z

    .line 42
    move-result v0

    .line 43
    if-nez v0, :cond_1

    .line 45
    goto :goto_0

    .line 46
    :cond_1
    const/4 v0, 0x0

    .line 47
    return v0

    .line 48
    :cond_2
    :goto_0
    const/4 v0, 0x1

    .line 49
    return v0
.end method


# virtual methods
.method public final A(Landroidx/compose/ui/graphics/layer/c;)V
    .locals 1
    .param p1    # Landroidx/compose/ui/graphics/layer/c;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/x1;->m:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 6
    return-void
.end method

.method public final B(Landroidx/compose/animation/b2$a;)V
    .locals 1
    .param p1    # Landroidx/compose/animation/b2$a;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/x1;->h:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 6
    return-void
.end method

.method public C(Landroidx/compose/animation/x1;)V
    .locals 0
    .param p1    # Landroidx/compose/animation/x1;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/animation/x1;->k:Landroidx/compose/animation/x1;

    .line 3
    return-void
.end method

.method public final D(Landroidx/compose/animation/b2$b;)V
    .locals 1
    .param p1    # Landroidx/compose/animation/b2$b;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/x1;->f:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 6
    return-void
.end method

.method public final E(Z)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/x1;->c:Landroidx/compose/runtime/e5;

    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 10
    return-void
.end method

.method public final F(Z)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/x1;->g:Landroidx/compose/runtime/e5;

    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 10
    return-void
.end method

.method public final G(Landroidx/compose/animation/w1;)V
    .locals 1
    .param p1    # Landroidx/compose/animation/w1;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/x1;->d:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 6
    return-void
.end method

.method public final H(Landroidx/compose/animation/b2$e;)V
    .locals 1
    .param p1    # Landroidx/compose/animation/b2$e;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/x1;->i:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 6
    return-void
.end method

.method public I(F)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/x1;->b:Landroidx/compose/runtime/b5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/b5;->A(F)V

    .line 6
    return-void
.end method

.method public a()Landroidx/compose/animation/x1;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/x1;->k:Landroidx/compose/animation/x1;

    .line 3
    return-object v0
.end method

.method public b(Landroidx/compose/ui/graphics/drawscope/f;)V
    .locals 9
    .param p1    # Landroidx/compose/ui/graphics/drawscope/f;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/animation/x1;->g()Landroidx/compose/ui/graphics/layer/c;

    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    goto/16 :goto_1

    .line 9
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/animation/x1;->m()Landroidx/compose/animation/w1;

    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1}, Landroidx/compose/animation/w1;->m()Landroidx/compose/animation/g2$a;

    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v1}, Landroidx/compose/animation/g2$a;->c()Lo0/j;

    .line 20
    move-result-object v1

    .line 21
    if-nez v1, :cond_1

    .line 23
    goto/16 :goto_1

    .line 25
    :cond_1
    invoke-virtual {p0}, Landroidx/compose/animation/x1;->o()Z

    .line 28
    move-result v2

    .line 29
    if-eqz v2, :cond_3

    .line 31
    invoke-virtual {v1}, Lo0/j;->E()J

    .line 34
    move-result-wide v1

    .line 35
    const/16 v3, 0x20

    .line 37
    shr-long v3, v1, v3

    .line 39
    long-to-int v3, v3

    .line 40
    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 43
    move-result v3

    .line 44
    const-wide v4, 0xffffffffL

    .line 49
    and-long/2addr v1, v4

    .line 50
    long-to-int v1, v1

    .line 51
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 54
    move-result v1

    .line 55
    iget-object v2, p0, Landroidx/compose/animation/x1;->j:Landroidx/compose/ui/graphics/d4;

    .line 57
    if-eqz v2, :cond_2

    .line 59
    sget-object v4, Landroidx/compose/ui/graphics/g2;->b:Landroidx/compose/ui/graphics/g2$a;

    .line 61
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 64
    invoke-static {}, Landroidx/compose/ui/graphics/g2;->b()I

    .line 67
    move-result v4

    .line 68
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 71
    move-result-object v5

    .line 72
    invoke-interface {v5}, Landroidx/compose/ui/graphics/drawscope/d;->e()J

    .line 75
    move-result-wide v6

    .line 76
    invoke-interface {v5}, Landroidx/compose/ui/graphics/drawscope/d;->g()Landroidx/compose/ui/graphics/z1;

    .line 79
    move-result-object v8

    .line 80
    invoke-interface {v8}, Landroidx/compose/ui/graphics/z1;->I()V

    .line 83
    :try_start_0
    invoke-interface {v5}, Landroidx/compose/ui/graphics/drawscope/d;->j()Landroidx/compose/ui/graphics/drawscope/j;

    .line 86
    move-result-object v8

    .line 87
    invoke-interface {v8, v2, v4}, Landroidx/compose/ui/graphics/drawscope/j;->d(Landroidx/compose/ui/graphics/d4;I)V

    .line 90
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 93
    move-result-object v2

    .line 94
    invoke-interface {v2}, Landroidx/compose/ui/graphics/drawscope/d;->j()Landroidx/compose/ui/graphics/drawscope/j;

    .line 97
    move-result-object v2

    .line 98
    invoke-interface {v2, v3, v1}, Landroidx/compose/ui/graphics/drawscope/j;->c(FF)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 101
    :try_start_1
    invoke-static {p1, v0}, Landroidx/compose/ui/graphics/layer/e;->a(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/graphics/layer/c;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 104
    :try_start_2
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 107
    move-result-object p1

    .line 108
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/d;->j()Landroidx/compose/ui/graphics/drawscope/j;

    .line 111
    move-result-object p1

    .line 112
    neg-float v0, v3

    .line 113
    neg-float v1, v1

    .line 114
    invoke-interface {p1, v0, v1}, Landroidx/compose/ui/graphics/drawscope/j;->c(FF)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 117
    invoke-static {v5, v6, v7}, Landroidx/compose/animation/f1;->a(Landroidx/compose/ui/graphics/drawscope/d;J)V

    .line 120
    return-void

    .line 121
    :catchall_0
    move-exception p1

    .line 122
    goto :goto_0

    .line 123
    :catchall_1
    move-exception v0

    .line 124
    :try_start_3
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 127
    move-result-object p1

    .line 128
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/d;->j()Landroidx/compose/ui/graphics/drawscope/j;

    .line 131
    move-result-object p1

    .line 132
    neg-float v2, v3

    .line 133
    neg-float v1, v1

    .line 134
    invoke-interface {p1, v2, v1}, Landroidx/compose/ui/graphics/drawscope/j;->c(FF)V

    .line 137
    throw v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 138
    :goto_0
    invoke-static {v5, v6, v7}, Landroidx/compose/animation/f1;->a(Landroidx/compose/ui/graphics/drawscope/d;J)V

    .line 141
    throw p1

    .line 142
    :cond_2
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 145
    move-result-object v2

    .line 146
    invoke-interface {v2}, Landroidx/compose/ui/graphics/drawscope/d;->j()Landroidx/compose/ui/graphics/drawscope/j;

    .line 149
    move-result-object v2

    .line 150
    invoke-interface {v2, v3, v1}, Landroidx/compose/ui/graphics/drawscope/j;->c(FF)V

    .line 153
    :try_start_4
    invoke-static {p1, v0}, Landroidx/compose/ui/graphics/layer/e;->a(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/graphics/layer/c;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 156
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 159
    move-result-object p1

    .line 160
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/d;->j()Landroidx/compose/ui/graphics/drawscope/j;

    .line 163
    move-result-object p1

    .line 164
    neg-float v0, v3

    .line 165
    neg-float v1, v1

    .line 166
    invoke-interface {p1, v0, v1}, Landroidx/compose/ui/graphics/drawscope/j;->c(FF)V

    .line 169
    return-void

    .line 170
    :catchall_2
    move-exception v0

    .line 171
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 174
    move-result-object p1

    .line 175
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/d;->j()Landroidx/compose/ui/graphics/drawscope/j;

    .line 178
    move-result-object p1

    .line 179
    neg-float v2, v3

    .line 180
    neg-float v1, v1

    .line 181
    invoke-interface {p1, v2, v1}, Landroidx/compose/ui/graphics/drawscope/j;->c(FF)V

    .line 184
    throw v0

    .line 185
    :cond_3
    :goto_1
    return-void
.end method

.method public final c(Lo0/j;)Lo0/j;
    .locals 2
    .param p1    # Lo0/j;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/animation/x1;->s()Landroidx/compose/animation/b2$e;

    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Landroidx/compose/animation/b2$e;->b()Landroidx/compose/animation/b2$d;

    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p0}, Landroidx/compose/animation/x1;->s()Landroidx/compose/animation/b2$e;

    .line 12
    invoke-virtual {p0}, Landroidx/compose/animation/x1;->m()Landroidx/compose/animation/w1;

    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0}, Landroidx/compose/animation/w1;->l()Landroidx/compose/animation/c2;

    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {v0}, Landroidx/compose/animation/c2;->k()Landroidx/compose/ui/layout/j0;

    .line 23
    move-result-object v0

    .line 24
    invoke-interface {v0}, Landroidx/compose/ui/layout/j0;->b()J

    .line 27
    move-result-wide v0

    .line 28
    invoke-static {v0, v1}, Landroidx/compose/ui/unit/w;->h(J)J

    .line 31
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 34
    const/4 p1, 0x0

    .line 35
    return-object p1
.end method

.method public final d()Landroidx/compose/animation/t;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/x1;->e:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/compose/animation/t;

    .line 9
    return-object v0
.end method

.method public final e()Landroidx/compose/animation/x;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/x1;->l:Landroidx/compose/animation/x;

    .line 3
    return-object v0
.end method

.method public final f()Landroidx/compose/ui/graphics/d4;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/x1;->j:Landroidx/compose/ui/graphics/d4;

    .line 3
    return-object v0
.end method

.method public final g()Landroidx/compose/ui/graphics/layer/c;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/x1;->m:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/compose/ui/graphics/layer/c;

    .line 9
    return-object v0
.end method

.method public getZIndex()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/x1;->b:Landroidx/compose/runtime/b5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d2;->d()F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final h()Landroidx/compose/animation/b2$a;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/x1;->h:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/compose/animation/b2$a;

    .line 9
    return-object v0
.end method

.method public final i()Landroidx/compose/animation/b2$b;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/x1;->f:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/compose/animation/b2$b;

    .line 9
    return-object v0
.end method

.method public j()V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/animation/x1;->m()Landroidx/compose/animation/w1;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/animation/w1;->l()Landroidx/compose/animation/c2;

    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0, p0}, Landroidx/compose/animation/c2;->s(Landroidx/compose/animation/x1;)V

    .line 12
    invoke-virtual {p0}, Landroidx/compose/animation/x1;->m()Landroidx/compose/animation/w1;

    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0}, Landroidx/compose/animation/w1;->p()V

    .line 19
    return-void
.end method

.method public final k()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/x1;->c:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/Boolean;

    .line 9
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method public final l()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/x1;->g:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/Boolean;

    .line 9
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method public final m()Landroidx/compose/animation/w1;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/x1;->d:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/compose/animation/w1;

    .line 9
    return-object v0
.end method

.method public final o()Z
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/animation/x1;->n()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-virtual {p0}, Landroidx/compose/animation/x1;->m()Landroidx/compose/animation/w1;

    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Landroidx/compose/animation/w1;->f()Z

    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 17
    invoke-virtual {p0}, Landroidx/compose/animation/x1;->u()Z

    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_0

    .line 23
    invoke-virtual {p0}, Landroidx/compose/animation/x1;->k()Z

    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_0

    .line 29
    invoke-virtual {p0}, Landroidx/compose/animation/x1;->m()Landroidx/compose/animation/w1;

    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v0}, Landroidx/compose/animation/w1;->l()Landroidx/compose/animation/c2;

    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {v0}, Landroidx/compose/animation/c2;->o()Z

    .line 40
    move-result v0

    .line 41
    if-eqz v0, :cond_0

    .line 43
    const/4 v0, 0x1

    .line 44
    return v0

    .line 45
    :cond_0
    const/4 v0, 0x0

    .line 46
    return v0
.end method

.method public final p()Z
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/animation/x1;->m()Landroidx/compose/animation/w1;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/animation/w1;->f()Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_1

    .line 11
    invoke-virtual {p0}, Landroidx/compose/animation/x1;->o()Z

    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 17
    invoke-direct {p0}, Landroidx/compose/animation/x1;->n()Z

    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_0

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 v0, 0x0

    .line 25
    return v0

    .line 26
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 27
    return v0
.end method

.method public q()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public final r()Z
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/animation/x1;->d()Landroidx/compose/animation/t;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/animation/t;->h()Z

    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public final s()Landroidx/compose/animation/b2$e;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/x1;->i:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/compose/animation/b2$e;

    .line 9
    return-object v0
.end method

.method public final t()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/x1;->a:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/Boolean;

    .line 9
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method public final u()Z
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/animation/x1;->s()Landroidx/compose/animation/b2$e;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Landroidx/compose/animation/x1;->t()Z

    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 11
    invoke-virtual {v0}, Landroidx/compose/animation/b2$e;->h()Z

    .line 14
    const/4 v0, 0x1

    .line 15
    return v0

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    return v0
.end method

.method public final v(Z)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/x1;->a:Landroidx/compose/runtime/e5;

    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 10
    return-void
.end method

.method public w()V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/animation/x1;->m()Landroidx/compose/animation/w1;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/animation/w1;->l()Landroidx/compose/animation/c2;

    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0, p0}, Landroidx/compose/animation/c2;->t(Landroidx/compose/animation/x1;)V

    .line 12
    invoke-virtual {p0}, Landroidx/compose/animation/x1;->m()Landroidx/compose/animation/w1;

    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0}, Landroidx/compose/animation/w1;->p()V

    .line 19
    return-void
.end method

.method public final x(Landroidx/compose/animation/t;)V
    .locals 1
    .param p1    # Landroidx/compose/animation/t;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/x1;->e:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 6
    return-void
.end method

.method public final y(Landroidx/compose/animation/x;)V
    .locals 0
    .param p1    # Landroidx/compose/animation/x;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/animation/x1;->l:Landroidx/compose/animation/x;

    .line 3
    return-void
.end method

.method public final z(Landroidx/compose/ui/graphics/d4;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/graphics/d4;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/animation/x1;->j:Landroidx/compose/ui/graphics/d4;

    .line 3
    return-void
.end method
