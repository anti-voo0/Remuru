.class public final Landroidx/compose/animation/w;
.super Landroidx/compose/ui/g0$d;
.source "AnimateBoundsModifier.kt"

# interfaces
.implements Landroidx/compose/ui/layout/f;
.implements Landroidx/compose/ui/node/h;
.implements Landroidx/compose/ui/node/t;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nAnimateBoundsModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimateBoundsModifier.kt\nandroidx/compose/animation/BoundsAnimationModifierNode\n+ 2 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,555:1\n141#2:556\n61#3:557\n54#3:558\n63#3:560\n59#3:561\n85#4:559\n90#4:562\n127#5:563\n127#5:564\n*S KotlinDebug\n*F\n+ 1 AnimateBoundsModifier.kt\nandroidx/compose/animation/BoundsAnimationModifierNode\n*L\n277#1:556\n293#1:557\n293#1:558\n293#1:560\n293#1:561\n293#1:559\n293#1:562\n344#1:563\n358#1:564\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u001c\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0008\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004BW\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u00126\u0010\u0010\u001a2\u0012\u0013\u0012\u00110\n\u00a2\u0006\u000c\u0008\u000b\u0012\u0008\u0008\u000c\u0012\u0004\u0008\u0008(\r\u0012\u0013\u0012\u00110\u000e\u00a2\u0006\u000c\u0008\u000b\u0012\u0008\u0008\u000c\u0012\u0004\u0008\u0008(\u000f\u0012\u0004\u0012\u00020\u000e0\t\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0002\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0017H\u0016\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u001b\u0010\"\u001a\u00020\u0011*\u00020\u001f2\u0006\u0010!\u001a\u00020 H\u0016\u00a2\u0006\u0004\u0008\"\u0010#J#\u0010(\u001a\u00020\'*\u00020$2\u0006\u0010&\u001a\u00020%2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008(\u0010)J\u0013\u0010+\u001a\u00020\u0017*\u00020*H\u0016\u00a2\u0006\u0004\u0008+\u0010,R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008-\u0010.\u001a\u0004\u0008/\u00100\"\u0004\u00081\u00102R\"\u0010\u0008\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u00083\u00104\u001a\u0004\u00085\u00106\"\u0004\u00087\u00108RR\u0010\u0010\u001a2\u0012\u0013\u0012\u00110\n\u00a2\u0006\u000c\u0008\u000b\u0012\u0008\u0008\u000c\u0012\u0004\u0008\u0008(\r\u0012\u0013\u0012\u00110\u000e\u00a2\u0006\u000c\u0008\u000b\u0012\u0008\u0008\u000c\u0012\u0004\u0008\u0008(\u000f\u0012\u0004\u0012\u00020\u000e0\t8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u00089\u0010:\u001a\u0004\u0008;\u0010<\"\u0004\u0008=\u0010>R\"\u0010\u0012\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008?\u0010@\u001a\u0004\u0008A\u0010B\"\u0004\u0008C\u0010DR\u0016\u0010F\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008E\u0010@R\u0014\u0010J\u001a\u00020G8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008H\u0010IR\u0018\u0010N\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008L\u0010MR$\u0010T\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008O\u0010P\u001a\u0004\u0008Q\u0010R\"\u0004\u0008S\u0010\u0019R$\u0010\\\u001a\u0004\u0018\u00010U8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008V\u0010W\u001a\u0004\u0008X\u0010Y\"\u0004\u0008Z\u0010[R$\u0010d\u001a\u0004\u0018\u00010]8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008^\u0010_\u001a\u0004\u0008`\u0010a\"\u0004\u0008b\u0010c\u00a8\u0006e"
    }
    d2 = {
        "Landroidx/compose/animation/w;",
        "Landroidx/compose/ui/layout/f;",
        "Landroidx/compose/ui/g0$d;",
        "Landroidx/compose/ui/node/h;",
        "Landroidx/compose/ui/node/t;",
        "Landroidx/compose/ui/layout/b1;",
        "lookaheadScope",
        "Landroidx/compose/animation/y;",
        "boundsTransform",
        "Lkotlin/Function2;",
        "Landroidx/compose/ui/unit/v;",
        "Lkotlin/ParameterName;",
        "name",
        "animatedSize",
        "Landroidx/compose/ui/unit/c;",
        "constraints",
        "onChooseMeasureConstraints",
        "",
        "animateMotionFrameOfReference",
        "<init>",
        "(Landroidx/compose/ui/layout/b1;Landroidx/compose/animation/y;Lkotlin/jvm/functions/Function2;Z)V",
        "Landroidx/compose/ui/text/font/y$b;",
        "fontFamilyResolver",
        "",
        "vc",
        "(Landroidx/compose/ui/text/font/y$b;)V",
        "lookaheadSize",
        "T8",
        "(J)Z",
        "Pb",
        "()V",
        "Landroidx/compose/ui/layout/t2$a;",
        "Landroidx/compose/ui/layout/j0;",
        "lookaheadCoordinates",
        "ub",
        "(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/j0;)Z",
        "Landroidx/compose/ui/layout/h;",
        "Landroidx/compose/ui/layout/e1;",
        "measurable",
        "Landroidx/compose/ui/layout/g1;",
        "b3",
        "(Landroidx/compose/ui/layout/h;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;",
        "Landroidx/compose/ui/graphics/drawscope/c;",
        "S",
        "(Landroidx/compose/ui/graphics/drawscope/c;)V",
        "p",
        "Landroidx/compose/ui/layout/b1;",
        "mc",
        "()Landroidx/compose/ui/layout/b1;",
        "tc",
        "(Landroidx/compose/ui/layout/b1;)V",
        "q",
        "Landroidx/compose/animation/y;",
        "ic",
        "()Landroidx/compose/animation/y;",
        "pc",
        "(Landroidx/compose/animation/y;)V",
        "r",
        "Lkotlin/jvm/functions/Function2;",
        "nc",
        "()Lkotlin/jvm/functions/Function2;",
        "uc",
        "(Lkotlin/jvm/functions/Function2;)V",
        "s",
        "Z",
        "hc",
        "()Z",
        "oc",
        "(Z)V",
        "t",
        "directManipulationParentsDirty",
        "Landroidx/compose/animation/z;",
        "u",
        "Landroidx/compose/animation/z;",
        "boundsAnimation",
        "Landroidx/compose/ui/text/o4;",
        "v",
        "Landroidx/compose/ui/text/o4;",
        "textMeasurer",
        "w",
        "Landroidx/compose/ui/text/font/y$b;",
        "lc",
        "()Landroidx/compose/ui/text/font/y$b;",
        "sc",
        "currentResolver",
        "Landroidx/compose/ui/unit/e;",
        "x",
        "Landroidx/compose/ui/unit/e;",
        "jc",
        "()Landroidx/compose/ui/unit/e;",
        "qc",
        "(Landroidx/compose/ui/unit/e;)V",
        "currentDensity",
        "Landroidx/compose/ui/unit/x;",
        "y",
        "Landroidx/compose/ui/unit/x;",
        "kc",
        "()Landroidx/compose/ui/unit/x;",
        "rc",
        "(Landroidx/compose/ui/unit/x;)V",
        "currentLayoutDirection",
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
        "SMAP\nAnimateBoundsModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimateBoundsModifier.kt\nandroidx/compose/animation/BoundsAnimationModifierNode\n+ 2 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,555:1\n141#2:556\n61#3:557\n54#3:558\n63#3:560\n59#3:561\n85#4:559\n90#4:562\n127#5:563\n127#5:564\n*S KotlinDebug\n*F\n+ 1 AnimateBoundsModifier.kt\nandroidx/compose/animation/BoundsAnimationModifierNode\n*L\n277#1:556\n293#1:557\n293#1:558\n293#1:560\n293#1:561\n293#1:559\n293#1:562\n344#1:563\n358#1:564\n*E\n"
    }
.end annotation


# static fields
.field public static final z:I = 0x8


# instance fields
.field private p:Landroidx/compose/ui/layout/b1;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private q:Landroidx/compose/animation/y;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private r:Lkotlin/jvm/functions/Function2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/ui/unit/v;",
            "-",
            "Landroidx/compose/ui/unit/c;",
            "Landroidx/compose/ui/unit/c;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private s:Z

.field private t:Z

.field private final u:Landroidx/compose/animation/z;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private v:Landroidx/compose/ui/text/o4;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private w:Landroidx/compose/ui/text/font/y$b;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private x:Landroidx/compose/ui/unit/e;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private y:Landroidx/compose/ui/unit/x;
    .annotation build Lqd/m;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(Landroidx/compose/ui/layout/b1;Landroidx/compose/animation/y;Lkotlin/jvm/functions/Function2;Z)V
    .locals 0
    .param p1    # Landroidx/compose/ui/layout/b1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/animation/y;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/layout/b1;",
            "Landroidx/compose/animation/y;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/ui/unit/v;",
            "-",
            "Landroidx/compose/ui/unit/c;",
            "Landroidx/compose/ui/unit/c;",
            ">;Z)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/g0$d;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/animation/w;->p:Landroidx/compose/ui/layout/b1;

    .line 6
    iput-object p2, p0, Landroidx/compose/animation/w;->q:Landroidx/compose/animation/y;

    .line 8
    iput-object p3, p0, Landroidx/compose/animation/w;->r:Lkotlin/jvm/functions/Function2;

    .line 10
    iput-boolean p4, p0, Landroidx/compose/animation/w;->s:Z

    .line 12
    const/4 p1, 0x1

    .line 13
    iput-boolean p1, p0, Landroidx/compose/animation/w;->t:Z

    .line 15
    new-instance p1, Landroidx/compose/animation/z;

    .line 17
    invoke-direct {p1}, Landroidx/compose/animation/z;-><init>()V

    .line 20
    iput-object p1, p0, Landroidx/compose/animation/w;->u:Landroidx/compose/animation/z;

    .line 22
    return-void
.end method

.method public static final synthetic gc(Landroidx/compose/animation/w;)Landroidx/compose/animation/z;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/animation/w;->u:Landroidx/compose/animation/z;

    .line 3
    return-object p0
.end method

.method private final vc(Landroidx/compose/ui/text/font/y$b;)V
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/w;->v:Landroidx/compose/ui/text/o4;

    .line 3
    if-eqz v0, :cond_1

    .line 5
    iget-object v0, p0, Landroidx/compose/animation/w;->w:Landroidx/compose/ui/text/font/y$b;

    .line 7
    invoke-static {v0, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    return-void

    .line 15
    :cond_1
    :goto_0
    new-instance v1, Landroidx/compose/ui/text/o4;

    .line 17
    iget-object v3, p0, Landroidx/compose/animation/w;->x:Landroidx/compose/ui/unit/e;

    .line 19
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 22
    iget-object v4, p0, Landroidx/compose/animation/w;->y:Landroidx/compose/ui/unit/x;

    .line 24
    invoke-static {v4}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 27
    const/16 v6, 0x8

    .line 29
    const/4 v7, 0x0

    .line 30
    const/4 v5, 0x0

    .line 31
    move-object v2, p1

    .line 32
    invoke-direct/range {v1 .. v7}, Landroidx/compose/ui/text/o4;-><init>(Landroidx/compose/ui/text/font/y$b;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/unit/x;IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 35
    iput-object v1, p0, Landroidx/compose/animation/w;->v:Landroidx/compose/ui/text/o4;

    .line 37
    iput-object v2, p0, Landroidx/compose/animation/w;->w:Landroidx/compose/ui/text/font/y$b;

    .line 39
    return-void
.end method


# virtual methods
.method public Pb()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/compose/animation/w;->t:Z

    .line 4
    return-void
.end method

.method public S(Landroidx/compose/ui/graphics/drawscope/c;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/graphics/drawscope/c;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/c;->d6()V

    .line 4
    return-void
.end method

.method public T8(J)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/w;->u:Landroidx/compose/animation/z;

    .line 3
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/w;->h(J)J

    .line 6
    move-result-wide p1

    .line 7
    invoke-virtual {v0, p1, p2}, Landroidx/compose/animation/z;->p(J)V

    .line 10
    iget-object p1, p0, Landroidx/compose/animation/w;->u:Landroidx/compose/animation/z;

    .line 12
    invoke-virtual {p1}, Landroidx/compose/animation/z;->i()Z

    .line 15
    move-result p1

    .line 16
    xor-int/lit8 p1, p1, 0x1

    .line 18
    return p1
.end method

.method public b3(Landroidx/compose/ui/layout/h;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;
    .locals 9
    .param p1    # Landroidx/compose/ui/layout/h;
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
    iget-object v0, p0, Landroidx/compose/animation/w;->u:Landroidx/compose/animation/z;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/animation/z;->d()J

    .line 6
    move-result-wide v0

    .line 7
    const-wide v2, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 12
    cmp-long v0, v0, v2

    .line 14
    if-nez v0, :cond_0

    .line 16
    invoke-interface {p1}, Landroidx/compose/ui/layout/c;->i3()J

    .line 19
    move-result-wide v0

    .line 20
    invoke-static {v0, v1}, Landroidx/compose/ui/unit/w;->h(J)J

    .line 23
    move-result-wide v0

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    iget-object v0, p0, Landroidx/compose/animation/w;->u:Landroidx/compose/animation/z;

    .line 27
    invoke-virtual {v0}, Landroidx/compose/animation/z;->d()J

    .line 30
    move-result-wide v0

    .line 31
    :goto_0
    iget-object v2, p0, Landroidx/compose/animation/w;->u:Landroidx/compose/animation/z;

    .line 33
    invoke-virtual {v2}, Landroidx/compose/animation/z;->h()Lo0/j;

    .line 36
    move-result-object v2

    .line 37
    if-eqz v2, :cond_1

    .line 39
    invoke-virtual {v2}, Lo0/j;->z()J

    .line 42
    move-result-wide v0

    .line 43
    :cond_1
    invoke-static {v0, v1}, Landroidx/compose/ui/unit/w;->d(J)J

    .line 46
    move-result-wide v0

    .line 47
    iget-object v2, p0, Landroidx/compose/animation/w;->r:Lkotlin/jvm/functions/Function2;

    .line 49
    invoke-static {v0, v1}, Landroidx/compose/ui/unit/v;->b(J)Landroidx/compose/ui/unit/v;

    .line 52
    move-result-object v3

    .line 53
    invoke-static {p3, p4}, Landroidx/compose/ui/unit/c;->a(J)Landroidx/compose/ui/unit/c;

    .line 56
    move-result-object p3

    .line 57
    invoke-interface {v2, v3, p3}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 60
    move-result-object p3

    .line 61
    check-cast p3, Landroidx/compose/ui/unit/c;

    .line 63
    invoke-virtual {p3}, Landroidx/compose/ui/unit/c;->x()J

    .line 66
    move-result-wide p3

    .line 67
    invoke-interface {p2, p3, p4}, Landroidx/compose/ui/layout/e1;->Z0(J)Landroidx/compose/ui/layout/t2;

    .line 70
    move-result-object p2

    .line 71
    invoke-static {p3, p4, v0, v1}, Landroidx/compose/ui/unit/d;->f(JJ)J

    .line 74
    move-result-wide p3

    .line 75
    const/16 v0, 0x20

    .line 77
    shr-long v0, p3, v0

    .line 79
    long-to-int v3, v0

    .line 80
    const-wide v0, 0xffffffffL

    .line 85
    and-long/2addr p3, v0

    .line 86
    long-to-int v4, p3

    .line 87
    new-instance v6, Landroidx/compose/animation/w$a;

    .line 89
    invoke-direct {v6, p0, p2}, Landroidx/compose/animation/w$a;-><init>(Landroidx/compose/animation/w;Landroidx/compose/ui/layout/t2;)V

    .line 92
    const/4 v8, 0x0

    .line 93
    const/4 v5, 0x0

    .line 94
    const/4 v7, 0x4

    .line 95
    move-object v2, p1

    .line 96
    invoke-static/range {v2 .. v8}, Landroidx/compose/ui/layout/h1;->h8(Landroidx/compose/ui/layout/h1;IILjava/util/Map;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/layout/g1;

    .line 99
    move-result-object p1

    .line 100
    return-object p1
.end method

.method public final hc()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/animation/w;->s:Z

    .line 3
    return v0
.end method

.method public final ic()Landroidx/compose/animation/y;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/w;->q:Landroidx/compose/animation/y;

    .line 3
    return-object v0
.end method

.method public final jc()Landroidx/compose/ui/unit/e;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/w;->x:Landroidx/compose/ui/unit/e;

    .line 3
    return-object v0
.end method

.method public final kc()Landroidx/compose/ui/unit/x;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/w;->y:Landroidx/compose/ui/unit/x;

    .line 3
    return-object v0
.end method

.method public final lc()Landroidx/compose/ui/text/font/y$b;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/w;->w:Landroidx/compose/ui/text/font/y$b;

    .line 3
    return-object v0
.end method

.method public final mc()Landroidx/compose/ui/layout/b1;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/w;->p:Landroidx/compose/ui/layout/b1;

    .line 3
    return-object v0
.end method

.method public final nc()Lkotlin/jvm/functions/Function2;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function2<",
            "Landroidx/compose/ui/unit/v;",
            "Landroidx/compose/ui/unit/c;",
            "Landroidx/compose/ui/unit/c;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/w;->r:Lkotlin/jvm/functions/Function2;

    .line 3
    return-object v0
.end method

.method public final oc(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/animation/w;->s:Z

    .line 3
    return-void
.end method

.method public final pc(Landroidx/compose/animation/y;)V
    .locals 0
    .param p1    # Landroidx/compose/animation/y;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/animation/w;->q:Landroidx/compose/animation/y;

    .line 3
    return-void
.end method

.method public final qc(Landroidx/compose/ui/unit/e;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/unit/e;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/animation/w;->x:Landroidx/compose/ui/unit/e;

    .line 3
    return-void
.end method

.method public final rc(Landroidx/compose/ui/unit/x;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/unit/x;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/animation/w;->y:Landroidx/compose/ui/unit/x;

    .line 3
    return-void
.end method

.method public final sc(Landroidx/compose/ui/text/font/y$b;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/text/font/y$b;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/animation/w;->w:Landroidx/compose/ui/text/font/y$b;

    .line 3
    return-void
.end method

.method public final tc(Landroidx/compose/ui/layout/b1;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/layout/b1;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/animation/w;->p:Landroidx/compose/ui/layout/b1;

    .line 3
    return-void
.end method

.method public ub(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/j0;)Z
    .locals 7
    .param p1    # Landroidx/compose/ui/layout/t2$a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/layout/j0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/w;->u:Landroidx/compose/animation/z;

    .line 3
    iget-object v1, p0, Landroidx/compose/animation/w;->p:Landroidx/compose/ui/layout/b1;

    .line 5
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Bb()Lkotlinx/coroutines/r0;

    .line 8
    move-result-object v3

    .line 9
    iget-boolean v4, p0, Landroidx/compose/animation/w;->t:Z

    .line 11
    iget-boolean v5, p0, Landroidx/compose/animation/w;->s:Z

    .line 13
    iget-object v6, p0, Landroidx/compose/animation/w;->q:Landroidx/compose/animation/y;

    .line 15
    move-object v2, p1

    .line 16
    invoke-virtual/range {v0 .. v6}, Landroidx/compose/animation/z;->o(Landroidx/compose/ui/layout/b1;Landroidx/compose/ui/layout/t2$a;Lkotlinx/coroutines/r0;ZZLandroidx/compose/animation/y;)V

    .line 19
    iget-boolean p1, p0, Landroidx/compose/animation/w;->s:Z

    .line 21
    iput-boolean p1, p0, Landroidx/compose/animation/w;->t:Z

    .line 23
    iget-object p1, p0, Landroidx/compose/animation/w;->u:Landroidx/compose/animation/z;

    .line 25
    invoke-virtual {p1}, Landroidx/compose/animation/z;->i()Z

    .line 28
    move-result p1

    .line 29
    xor-int/lit8 p1, p1, 0x1

    .line 31
    return p1
.end method

.method public final uc(Lkotlin/jvm/functions/Function2;)V
    .locals 0
    .param p1    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/ui/unit/v;",
            "-",
            "Landroidx/compose/ui/unit/c;",
            "Landroidx/compose/ui/unit/c;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/animation/w;->r:Lkotlin/jvm/functions/Function2;

    .line 3
    return-void
.end method
