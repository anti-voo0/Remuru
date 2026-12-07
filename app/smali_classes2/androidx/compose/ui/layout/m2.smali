.class public final Landroidx/compose/ui/layout/m2;
.super Landroidx/compose/ui/g0$d;
.source "OnVisibilityChangedModifier.kt"

# interfaces
.implements Landroidx/compose/ui/node/s1;
.implements Landroidx/compose/ui/node/u2;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\'\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008!\u0008\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B5\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000c0\n\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\'\u0010\u0013\u001a\u00020\u000c2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u0010\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u0017\u0010\u0016J\r\u0010\u0018\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u0018\u0010\u0016J\u000f\u0010\u0019\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008\u0019\u0010\u0016J\r\u0010\u001a\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u001a\u0010\u0016J\u000f\u0010\u001b\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008\u001b\u0010\u0016J\u000f\u0010\u001c\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008\u001c\u0010\u0016J\u000f\u0010\u001d\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008\u001d\u0010\u0016J\u000f\u0010\u001e\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008\u001e\u0010\u0016R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u001f\u0010 \u001a\u0004\u0008!\u0010\"\"\u0004\u0008#\u0010$R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008%\u0010&\u001a\u0004\u0008\'\u0010(\"\u0004\u0008)\u0010*R.\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000c0\n8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008+\u0010,\u001a\u0004\u0008-\u0010.\"\u0004\u0008/\u00100R.\u0010\t\u001a\u0004\u0018\u00010\u00082\u0008\u00101\u001a\u0004\u0018\u00010\u00088\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\u00082\u00103\u001a\u0004\u00084\u00105\"\u0004\u00086\u00107R$\u0010?\u001a\u0004\u0018\u0001088\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u00089\u0010:\u001a\u0004\u0008;\u0010<\"\u0004\u0008=\u0010>R$\u0010G\u001a\u0004\u0018\u00010@8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008A\u0010B\u001a\u0004\u0008C\u0010D\"\u0004\u0008E\u0010FR\"\u0010N\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008H\u0010I\u001a\u0004\u0008J\u0010K\"\u0004\u0008L\u0010MR\"\u0010R\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008O\u0010I\u001a\u0004\u0008P\u0010K\"\u0004\u0008Q\u0010MR$\u0010Y\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008S\u0010T\u001a\u0004\u0008U\u0010V\"\u0004\u0008W\u0010XR$\u0010]\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008Z\u0010T\u001a\u0004\u0008[\u0010V\"\u0004\u0008\\\u0010XR#\u0010`\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u000c0\n8\u0006\u00a2\u0006\u000c\n\u0004\u0008^\u0010,\u001a\u0004\u0008_\u0010.\u00a8\u0006a"
    }
    d2 = {
        "Landroidx/compose/ui/layout/m2;",
        "Landroidx/compose/ui/g0$d;",
        "Landroidx/compose/ui/node/s1;",
        "Landroidx/compose/ui/node/u2;",
        "",
        "minDurationMs",
        "",
        "minFractionVisible",
        "Landroidx/compose/ui/layout/g0;",
        "viewportBounds",
        "Lkotlin/Function1;",
        "",
        "",
        "callback",
        "<init>",
        "(JFLandroidx/compose/ui/layout/g0;Lkotlin/jvm/functions/Function1;)V",
        "Landroidx/compose/ui/spatial/l;",
        "bounds",
        "viewport",
        "gc",
        "(FLandroidx/compose/ui/spatial/l;Landroidx/compose/ui/spatial/l;)V",
        "Ec",
        "()V",
        "ic",
        "hc",
        "Rb",
        "Fc",
        "Pb",
        "Qb",
        "X7",
        "wb",
        "p",
        "J",
        "qc",
        "()J",
        "Bc",
        "(J)V",
        "q",
        "F",
        "rc",
        "()F",
        "Cc",
        "(F)V",
        "r",
        "Lkotlin/jvm/functions/Function1;",
        "jc",
        "()Lkotlin/jvm/functions/Function1;",
        "uc",
        "(Lkotlin/jvm/functions/Function1;)V",
        "value",
        "s",
        "Landroidx/compose/ui/layout/g0;",
        "tc",
        "()Landroidx/compose/ui/layout/g0;",
        "Dc",
        "(Landroidx/compose/ui/layout/g0;)V",
        "Landroidx/compose/ui/node/j$a;",
        "t",
        "Landroidx/compose/ui/node/j$a;",
        "kc",
        "()Landroidx/compose/ui/node/j$a;",
        "vc",
        "(Landroidx/compose/ui/node/j$a;)V",
        "handle",
        "Lkotlinx/coroutines/m2;",
        "u",
        "Lkotlinx/coroutines/m2;",
        "lc",
        "()Lkotlinx/coroutines/m2;",
        "wc",
        "(Lkotlinx/coroutines/m2;)V",
        "job",
        "v",
        "Z",
        "oc",
        "()Z",
        "zc",
        "(Z)V",
        "lastResult",
        "w",
        "nc",
        "yc",
        "lastReportedResult",
        "x",
        "Landroidx/compose/ui/spatial/l;",
        "mc",
        "()Landroidx/compose/ui/spatial/l;",
        "xc",
        "(Landroidx/compose/ui/spatial/l;)V",
        "lastBounds",
        "y",
        "pc",
        "Ac",
        "lastViewport",
        "z",
        "sc",
        "rectChanged",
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


# static fields
.field public static final A:I = 0x8


# instance fields
.field private p:J

.field private q:F

.field private r:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Boolean;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private s:Landroidx/compose/ui/layout/g0;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private t:Landroidx/compose/ui/node/j$a;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private u:Lkotlinx/coroutines/m2;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private v:Z

.field private w:Z

.field private x:Landroidx/compose/ui/spatial/l;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private y:Landroidx/compose/ui/spatial/l;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final z:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Landroidx/compose/ui/spatial/l;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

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

.method public constructor <init>(JFLandroidx/compose/ui/layout/g0;Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .param p4    # Landroidx/compose/ui/layout/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JF",
            "Landroidx/compose/ui/layout/g0;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Boolean;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/g0$d;-><init>()V

    .line 4
    iput-wide p1, p0, Landroidx/compose/ui/layout/m2;->p:J

    .line 6
    iput p3, p0, Landroidx/compose/ui/layout/m2;->q:F

    .line 8
    iput-object p5, p0, Landroidx/compose/ui/layout/m2;->r:Lkotlin/jvm/functions/Function1;

    .line 10
    iput-object p4, p0, Landroidx/compose/ui/layout/m2;->s:Landroidx/compose/ui/layout/g0;

    .line 12
    new-instance p1, Landroidx/compose/ui/layout/m2$b;

    .line 14
    invoke-direct {p1, p0}, Landroidx/compose/ui/layout/m2$b;-><init>(Landroidx/compose/ui/layout/m2;)V

    .line 17
    iput-object p1, p0, Landroidx/compose/ui/layout/m2;->z:Lkotlin/jvm/functions/Function1;

    .line 19
    return-void
.end method


# virtual methods
.method public final Ac(Landroidx/compose/ui/spatial/l;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/spatial/l;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/layout/m2;->y:Landroidx/compose/ui/spatial/l;

    .line 3
    return-void
.end method

.method public final Bc(J)V
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/compose/ui/layout/m2;->p:J

    .line 3
    return-void
.end method

.method public final Cc(F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/ui/layout/m2;->q:F

    .line 3
    return-void
.end method

.method public final Dc(Landroidx/compose/ui/layout/g0;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/layout/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/layout/m2;->s:Landroidx/compose/ui/layout/g0;

    .line 3
    invoke-virtual {p0}, Landroidx/compose/ui/layout/m2;->Fc()V

    .line 6
    return-void
.end method

.method public final Ec()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/m2;->u:Lkotlinx/coroutines/m2;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 6
    const/4 v2, 0x1

    .line 7
    invoke-static {v0, v1, v2, v1}, Lkotlinx/coroutines/m2$a;->b(Lkotlinx/coroutines/m2;Ljava/util/concurrent/CancellationException;ILjava/lang/Object;)V

    .line 10
    :cond_0
    iput-object v1, p0, Landroidx/compose/ui/layout/m2;->u:Lkotlinx/coroutines/m2;

    .line 12
    iget-object v0, p0, Landroidx/compose/ui/layout/m2;->r:Lkotlin/jvm/functions/Function1;

    .line 14
    iget-boolean v1, p0, Landroidx/compose/ui/layout/m2;->v:Z

    .line 16
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 19
    move-result-object v1

    .line 20
    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    iget-boolean v0, p0, Landroidx/compose/ui/layout/m2;->v:Z

    .line 25
    iput-boolean v0, p0, Landroidx/compose/ui/layout/m2;->w:Z

    .line 27
    return-void
.end method

.method public final Fc()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/m2;->s:Landroidx/compose/ui/layout/g0;

    .line 3
    if-nez v0, :cond_1

    .line 5
    iget-object v0, p0, Landroidx/compose/ui/layout/m2;->y:Landroidx/compose/ui/spatial/l;

    .line 7
    if-eqz v0, :cond_0

    .line 9
    const/4 v0, 0x0

    .line 10
    iput-object v0, p0, Landroidx/compose/ui/layout/m2;->y:Landroidx/compose/ui/spatial/l;

    .line 12
    invoke-virtual {p0}, Landroidx/compose/ui/layout/m2;->ic()V

    .line 15
    :cond_0
    return-void

    .line 16
    :cond_1
    new-instance v0, Landroidx/compose/ui/layout/m2$c;

    .line 18
    invoke-direct {v0, p0}, Landroidx/compose/ui/layout/m2$c;-><init>(Landroidx/compose/ui/layout/m2;)V

    .line 21
    invoke-static {p0, v0}, Landroidx/compose/ui/node/t1;->a(Landroidx/compose/ui/g0$d;Lkotlin/jvm/functions/Function0;)V

    .line 24
    return-void
.end method

.method public Pb()V
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/m2;->t:Landroidx/compose/ui/node/j$a;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {v0}, Landroidx/compose/ui/node/j$a;->a()V

    .line 8
    :cond_0
    const-wide/16 v4, 0x0

    .line 10
    iget-object v6, p0, Landroidx/compose/ui/layout/m2;->z:Lkotlin/jvm/functions/Function1;

    .line 12
    const-wide/16 v2, 0x0

    .line 14
    move-object v1, p0

    .line 15
    invoke-static/range {v1 .. v6}, Landroidx/compose/ui/layout/a2;->c(Landroidx/compose/ui/node/j;JJLkotlin/jvm/functions/Function1;)Landroidx/compose/ui/node/j$a;

    .line 18
    move-result-object v0

    .line 19
    iput-object v0, v1, Landroidx/compose/ui/layout/m2;->t:Landroidx/compose/ui/node/j$a;

    .line 21
    invoke-virtual {p0}, Landroidx/compose/ui/layout/m2;->Fc()V

    .line 24
    return-void
.end method

.method public Qb()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/m2;->t:Landroidx/compose/ui/node/j$a;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {v0}, Landroidx/compose/ui/node/j$a;->a()V

    .line 8
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/ui/layout/m2;->hc()V

    .line 11
    return-void
.end method

.method public Rb()V
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/layout/m2;->hc()V

    .line 4
    iget-object v0, p0, Landroidx/compose/ui/layout/m2;->u:Lkotlinx/coroutines/m2;

    .line 6
    const/4 v1, 0x0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    const/4 v2, 0x1

    .line 10
    invoke-static {v0, v1, v2, v1}, Lkotlinx/coroutines/m2$a;->b(Lkotlinx/coroutines/m2;Ljava/util/concurrent/CancellationException;ILjava/lang/Object;)V

    .line 13
    :cond_0
    iput-object v1, p0, Landroidx/compose/ui/layout/m2;->u:Lkotlinx/coroutines/m2;

    .line 15
    const/4 v0, 0x0

    .line 16
    iput-boolean v0, p0, Landroidx/compose/ui/layout/m2;->v:Z

    .line 18
    iput-object v1, p0, Landroidx/compose/ui/layout/m2;->x:Landroidx/compose/ui/spatial/l;

    .line 20
    iput-object v1, p0, Landroidx/compose/ui/layout/m2;->y:Landroidx/compose/ui/spatial/l;

    .line 22
    return-void
.end method

.method public X7()V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/layout/m2;->Fc()V

    .line 4
    return-void
.end method

.method public final gc(FLandroidx/compose/ui/spatial/l;Landroidx/compose/ui/spatial/l;)V
    .locals 7
    .param p2    # Landroidx/compose/ui/spatial/l;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/ui/spatial/l;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p2, p0, Landroidx/compose/ui/layout/m2;->x:Landroidx/compose/ui/spatial/l;

    .line 3
    if-nez p3, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/compose/ui/layout/m2;->s:Landroidx/compose/ui/layout/g0;

    .line 7
    if-eqz v0, :cond_0

    .line 9
    goto :goto_3

    .line 10
    :cond_0
    if-eqz p3, :cond_1

    .line 12
    invoke-virtual {p2, p3}, Landroidx/compose/ui/spatial/l;->b(Landroidx/compose/ui/spatial/l;)F

    .line 15
    move-result p2

    .line 16
    goto :goto_0

    .line 17
    :cond_1
    invoke-virtual {p2}, Landroidx/compose/ui/spatial/l;->d()F

    .line 20
    move-result p2

    .line 21
    :goto_0
    cmpl-float p1, p2, p1

    .line 23
    const/4 p3, 0x1

    .line 24
    if-gtz p1, :cond_3

    .line 26
    const/high16 p1, 0x3f800000    # 1.0f

    .line 28
    cmpg-float p1, p2, p1

    .line 30
    if-nez p1, :cond_2

    .line 32
    goto :goto_1

    .line 33
    :cond_2
    const/4 p1, 0x0

    .line 34
    goto :goto_2

    .line 35
    :cond_3
    :goto_1
    move p1, p3

    .line 36
    :goto_2
    iget-boolean p2, p0, Landroidx/compose/ui/layout/m2;->v:Z

    .line 38
    if-eq p1, p2, :cond_6

    .line 40
    iput-boolean p1, p0, Landroidx/compose/ui/layout/m2;->v:Z

    .line 42
    iget-object p2, p0, Landroidx/compose/ui/layout/m2;->u:Lkotlinx/coroutines/m2;

    .line 44
    const/4 v0, 0x0

    .line 45
    if-eqz p2, :cond_4

    .line 47
    invoke-static {p2, v0, p3, v0}, Lkotlinx/coroutines/m2$a;->b(Lkotlinx/coroutines/m2;Ljava/util/concurrent/CancellationException;ILjava/lang/Object;)V

    .line 50
    :cond_4
    iput-object v0, p0, Landroidx/compose/ui/layout/m2;->u:Lkotlinx/coroutines/m2;

    .line 52
    iget-boolean p2, p0, Landroidx/compose/ui/layout/m2;->w:Z

    .line 54
    if-eq p1, p2, :cond_6

    .line 56
    if-eqz p1, :cond_5

    .line 58
    iget-wide p1, p0, Landroidx/compose/ui/layout/m2;->p:J

    .line 60
    const-wide/16 v1, 0x0

    .line 62
    cmp-long p1, p1, v1

    .line 64
    if-lez p1, :cond_5

    .line 66
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Bb()Lkotlinx/coroutines/r0;

    .line 69
    move-result-object v1

    .line 70
    new-instance v4, Landroidx/compose/ui/layout/m2$a;

    .line 72
    invoke-direct {v4, p0, v0}, Landroidx/compose/ui/layout/m2$a;-><init>(Landroidx/compose/ui/layout/m2;Lkotlin/coroutines/Continuation;)V

    .line 75
    const/4 v5, 0x3

    .line 76
    const/4 v6, 0x0

    .line 77
    const/4 v2, 0x0

    .line 78
    const/4 v3, 0x0

    .line 79
    invoke-static/range {v1 .. v6}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 82
    move-result-object p1

    .line 83
    iput-object p1, p0, Landroidx/compose/ui/layout/m2;->u:Lkotlinx/coroutines/m2;

    .line 85
    return-void

    .line 86
    :cond_5
    invoke-virtual {p0}, Landroidx/compose/ui/layout/m2;->Ec()V

    .line 89
    :cond_6
    :goto_3
    return-void
.end method

.method public final hc()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/m2;->u:Lkotlinx/coroutines/m2;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 6
    const/4 v2, 0x1

    .line 7
    invoke-static {v0, v1, v2, v1}, Lkotlinx/coroutines/m2$a;->b(Lkotlinx/coroutines/m2;Ljava/util/concurrent/CancellationException;ILjava/lang/Object;)V

    .line 10
    :cond_0
    iput-object v1, p0, Landroidx/compose/ui/layout/m2;->u:Lkotlinx/coroutines/m2;

    .line 12
    const/4 v0, 0x0

    .line 13
    iput-boolean v0, p0, Landroidx/compose/ui/layout/m2;->v:Z

    .line 15
    iget-boolean v0, p0, Landroidx/compose/ui/layout/m2;->w:Z

    .line 17
    if-eqz v0, :cond_1

    .line 19
    invoke-virtual {p0}, Landroidx/compose/ui/layout/m2;->Ec()V

    .line 22
    :cond_1
    return-void
.end method

.method public final ic()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/m2;->x:Landroidx/compose/ui/spatial/l;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget v1, p0, Landroidx/compose/ui/layout/m2;->q:F

    .line 7
    iget-object v2, p0, Landroidx/compose/ui/layout/m2;->y:Landroidx/compose/ui/spatial/l;

    .line 9
    invoke-virtual {p0, v1, v0, v2}, Landroidx/compose/ui/layout/m2;->gc(FLandroidx/compose/ui/spatial/l;Landroidx/compose/ui/spatial/l;)V

    .line 12
    :cond_0
    return-void
.end method

.method public final jc()Lkotlin/jvm/functions/Function1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function1<",
            "Ljava/lang/Boolean;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/m2;->r:Lkotlin/jvm/functions/Function1;

    .line 3
    return-object v0
.end method

.method public final kc()Landroidx/compose/ui/node/j$a;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/m2;->t:Landroidx/compose/ui/node/j$a;

    .line 3
    return-object v0
.end method

.method public final lc()Lkotlinx/coroutines/m2;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/m2;->u:Lkotlinx/coroutines/m2;

    .line 3
    return-object v0
.end method

.method public final mc()Landroidx/compose/ui/spatial/l;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/m2;->x:Landroidx/compose/ui/spatial/l;

    .line 3
    return-object v0
.end method

.method public final nc()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/layout/m2;->w:Z

    .line 3
    return v0
.end method

.method public final oc()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/layout/m2;->v:Z

    .line 3
    return v0
.end method

.method public final pc()Landroidx/compose/ui/spatial/l;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/m2;->y:Landroidx/compose/ui/spatial/l;

    .line 3
    return-object v0
.end method

.method public final qc()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/layout/m2;->p:J

    .line 3
    return-wide v0
.end method

.method public final rc()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/layout/m2;->q:F

    .line 3
    return v0
.end method

.method public final sc()Lkotlin/jvm/functions/Function1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function1<",
            "Landroidx/compose/ui/spatial/l;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/m2;->z:Lkotlin/jvm/functions/Function1;

    .line 3
    return-object v0
.end method

.method public final tc()Landroidx/compose/ui/layout/g0;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/m2;->s:Landroidx/compose/ui/layout/g0;

    .line 3
    return-object v0
.end method

.method public final uc(Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Boolean;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/layout/m2;->r:Lkotlin/jvm/functions/Function1;

    .line 3
    return-void
.end method

.method public final vc(Landroidx/compose/ui/node/j$a;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/node/j$a;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/layout/m2;->t:Landroidx/compose/ui/node/j$a;

    .line 3
    return-void
.end method

.method public wb()V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/layout/m2;->hc()V

    .line 4
    return-void
.end method

.method public final wc(Lkotlinx/coroutines/m2;)V
    .locals 0
    .param p1    # Lkotlinx/coroutines/m2;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/layout/m2;->u:Lkotlinx/coroutines/m2;

    .line 3
    return-void
.end method

.method public final xc(Landroidx/compose/ui/spatial/l;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/spatial/l;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/layout/m2;->x:Landroidx/compose/ui/spatial/l;

    .line 3
    return-void
.end method

.method public final yc(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/ui/layout/m2;->w:Z

    .line 3
    return-void
.end method

.method public final zc(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/ui/layout/m2;->v:Z

    .line 3
    return-void
.end method
