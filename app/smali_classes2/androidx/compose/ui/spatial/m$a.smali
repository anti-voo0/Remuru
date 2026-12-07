.class public final Landroidx/compose/ui/spatial/m$a;
.super Ljava/lang/Object;
.source "ThrottledCallbacks.kt"

# interfaces
.implements Landroidx/compose/ui/node/j$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/compose/ui/spatial/m;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\t\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0011\n\u0002\u0018\u0002\n\u0002\u0008\u0011\u0008\u0086\u0004\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u0012\u0012\u0010\u000c\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J7\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\u0008\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u00a2\u0006\u0004\u0008\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000f\u0010\u001a\u001a\u0004\u0008\u001b\u0010\u001cR\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0018\u0010\u001d\u001a\u0004\u0008\u001e\u0010\u001fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008 \u0010\u001d\u001a\u0004\u0008!\u0010\u001fR\u0017\u0010\u0008\u001a\u00020\u00078\u0006\u00a2\u0006\u000c\n\u0004\u0008\"\u0010#\u001a\u0004\u0008$\u0010%R#\u0010\u000c\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t8\u0006\u00a2\u0006\u000c\n\u0004\u0008!\u0010&\u001a\u0004\u0008\"\u0010\'R(\u0010.\u001a\u0008\u0018\u00010\u0000R\u00020(8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u001b\u0010)\u001a\u0004\u0008*\u0010+\"\u0004\u0008,\u0010-R\"\u0010\u0011\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008/\u0010\u001d\u001a\u0004\u00080\u0010\u001f\"\u0004\u00081\u00102R\"\u0010\u0012\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u00083\u0010\u001d\u001a\u0004\u0008 \u0010\u001f\"\u0004\u00084\u00102R\"\u00106\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008*\u0010\u001d\u001a\u0004\u0008/\u0010\u001f\"\u0004\u00085\u00102R\"\u00108\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008$\u0010\u001d\u001a\u0004\u00083\u0010\u001f\"\u0004\u00087\u00102\u00a8\u00069"
    }
    d2 = {
        "Landroidx/compose/ui/spatial/m$a;",
        "Landroidx/compose/ui/node/j$a;",
        "",
        "id",
        "",
        "throttleMillis",
        "debounceMillis",
        "Landroidx/compose/ui/node/j;",
        "node",
        "Lkotlin/Function1;",
        "Landroidx/compose/ui/spatial/l;",
        "",
        "callback",
        "<init>",
        "(Landroidx/compose/ui/spatial/m;IJJLandroidx/compose/ui/node/j;Lkotlin/jvm/functions/Function1;)V",
        "a",
        "()V",
        "topLeft",
        "bottomRight",
        "Landroidx/compose/ui/unit/r;",
        "windowOffset",
        "screenOffset",
        "Landroidx/compose/ui/graphics/v3;",
        "viewToWindowMatrix",
        "b",
        "(JJJJ[F)V",
        "I",
        "f",
        "()I",
        "J",
        "k",
        "()J",
        "c",
        "e",
        "d",
        "Landroidx/compose/ui/node/j;",
        "j",
        "()Landroidx/compose/ui/node/j;",
        "Lkotlin/jvm/functions/Function1;",
        "()Lkotlin/jvm/functions/Function1;",
        "Landroidx/compose/ui/spatial/m;",
        "Landroidx/compose/ui/spatial/m$a;",
        "i",
        "()Landroidx/compose/ui/spatial/m$a;",
        "p",
        "(Landroidx/compose/ui/spatial/m$a;)V",
        "next",
        "g",
        "l",
        "q",
        "(J)V",
        "h",
        "m",
        "n",
        "lastInvokeMillis",
        "o",
        "lastUninvokedFireMillis",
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


# instance fields
.field private final a:I

.field private final b:J

.field private final c:J

.field private final d:Landroidx/compose/ui/node/j;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final e:Lkotlin/jvm/functions/Function1;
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

.field private f:Landroidx/compose/ui/spatial/m$a;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private g:J

.field private h:J

.field private i:J

.field private j:J

.field final synthetic k:Landroidx/compose/ui/spatial/m;


# direct methods
.method public constructor <init>(Landroidx/compose/ui/spatial/m;IJJLandroidx/compose/ui/node/j;Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .param p5    # J
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p7    # Landroidx/compose/ui/node/j;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(IJJ",
            "Landroidx/compose/ui/node/j;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/spatial/l;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/spatial/m$a;->k:Landroidx/compose/ui/spatial/m;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    iput p2, p0, Landroidx/compose/ui/spatial/m$a;->a:I

    .line 8
    iput-wide p3, p0, Landroidx/compose/ui/spatial/m$a;->b:J

    .line 10
    iput-wide p5, p0, Landroidx/compose/ui/spatial/m$a;->c:J

    .line 12
    iput-object p7, p0, Landroidx/compose/ui/spatial/m$a;->d:Landroidx/compose/ui/node/j;

    .line 14
    iput-object p8, p0, Landroidx/compose/ui/spatial/m$a;->e:Lkotlin/jvm/functions/Function1;

    .line 16
    const-wide/high16 p1, -0x8000000000000000L

    .line 18
    iput-wide p1, p0, Landroidx/compose/ui/spatial/m$a;->i:J

    .line 20
    const-wide/16 p1, -0x1

    .line 22
    iput-wide p1, p0, Landroidx/compose/ui/spatial/m$a;->j:J

    .line 24
    return-void
.end method


# virtual methods
.method public a()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/spatial/m$a;->k:Landroidx/compose/ui/spatial/m;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/spatial/m;->m()Landroidx/collection/a2;

    .line 6
    move-result-object v1

    .line 7
    iget v2, p0, Landroidx/compose/ui/spatial/m$a;->a:I

    .line 9
    invoke-static {v0, v1, v2, p0}, Landroidx/compose/ui/spatial/m;->a(Landroidx/compose/ui/spatial/m;Landroidx/collection/a2;ILandroidx/compose/ui/spatial/m$a;)Z

    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 15
    iget-object v0, p0, Landroidx/compose/ui/spatial/m$a;->k:Landroidx/compose/ui/spatial/m;

    .line 17
    invoke-static {v0, p0}, Landroidx/compose/ui/spatial/m;->b(Landroidx/compose/ui/spatial/m;Landroidx/compose/ui/spatial/m$a;)Z

    .line 20
    :cond_0
    return-void
.end method

.method public final b(JJJJ[F)V
    .locals 12
    .param p9    # [F
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/spatial/m$a;->d:Landroidx/compose/ui/node/j;

    .line 3
    iget-object v1, p0, Landroidx/compose/ui/spatial/m$a;->k:Landroidx/compose/ui/spatial/m;

    .line 5
    invoke-virtual {v1}, Landroidx/compose/ui/spatial/m;->q()J

    .line 8
    move-result-wide v9

    .line 9
    move-wide v1, p1

    .line 10
    move-wide v3, p3

    .line 11
    move-wide/from16 v5, p5

    .line 13
    move-wide/from16 v7, p7

    .line 15
    move-object/from16 v11, p9

    .line 17
    invoke-static/range {v0 .. v11}, Landroidx/compose/ui/spatial/n;->a(Landroidx/compose/ui/node/j;JJJJJ[F)Landroidx/compose/ui/spatial/l;

    .line 20
    move-result-object p1

    .line 21
    if-nez p1, :cond_0

    .line 23
    return-void

    .line 24
    :cond_0
    iget-object p2, p0, Landroidx/compose/ui/spatial/m$a;->e:Lkotlin/jvm/functions/Function1;

    .line 26
    invoke-interface {p2, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    return-void
.end method

.method public final c()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/spatial/m$a;->h:J

    .line 3
    return-wide v0
.end method

.method public final d()Lkotlin/jvm/functions/Function1;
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
    iget-object v0, p0, Landroidx/compose/ui/spatial/m$a;->e:Lkotlin/jvm/functions/Function1;

    .line 3
    return-object v0
.end method

.method public final e()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/spatial/m$a;->c:J

    .line 3
    return-wide v0
.end method

.method public final f()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/spatial/m$a;->a:I

    .line 3
    return v0
.end method

.method public final g()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/spatial/m$a;->i:J

    .line 3
    return-wide v0
.end method

.method public final h()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/spatial/m$a;->j:J

    .line 3
    return-wide v0
.end method

.method public final i()Landroidx/compose/ui/spatial/m$a;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/spatial/m$a;->f:Landroidx/compose/ui/spatial/m$a;

    .line 3
    return-object v0
.end method

.method public final j()Landroidx/compose/ui/node/j;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/spatial/m$a;->d:Landroidx/compose/ui/node/j;

    .line 3
    return-object v0
.end method

.method public final k()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/spatial/m$a;->b:J

    .line 3
    return-wide v0
.end method

.method public final l()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/spatial/m$a;->g:J

    .line 3
    return-wide v0
.end method

.method public final m(J)V
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/compose/ui/spatial/m$a;->h:J

    .line 3
    return-void
.end method

.method public final n(J)V
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/compose/ui/spatial/m$a;->i:J

    .line 3
    return-void
.end method

.method public final o(J)V
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/compose/ui/spatial/m$a;->j:J

    .line 3
    return-void
.end method

.method public final p(Landroidx/compose/ui/spatial/m$a;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/spatial/m$a;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/spatial/m$a;->f:Landroidx/compose/ui/spatial/m$a;

    .line 3
    return-void
.end method

.method public final q(J)V
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/compose/ui/spatial/m$a;->g:J

    .line 3
    return-void
.end method
