.class public final Landroidx/compose/foundation/text/q9;
.super Ljava/lang/Object;
.source "UndoManager.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/foundation/text/q9$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u000b\n\u0002\u0008\u0003\u0008\u0001\u0018\u00002\u00020\u0001:\u0001\u000fB\u0011\u0012\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u001f\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0008\u0008\u0002\u0010\u000c\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u000f\u0010\u0008J\u0015\u0010\u0010\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u0004\u0018\u00010\t\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u0004\u0018\u00010\t\u00a2\u0006\u0004\u0008\u0014\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000f\u0010\u0015\u001a\u0004\u0008\u0016\u0010\u0017R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0016\u0010\u0019R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0010\u0010\u0019R\u0016\u0010\u001c\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0014\u0010\u0015R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0007\u0010\u001dR\u0016\u0010!\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\r\u0010 \u00a8\u0006\""
    }
    d2 = {
        "Landroidx/compose/foundation/text/q9;",
        "",
        "",
        "maxStoredCharacters",
        "<init>",
        "(I)V",
        "",
        "e",
        "()V",
        "Landroidx/compose/ui/text/input/y0;",
        "value",
        "",
        "now",
        "f",
        "(Landroidx/compose/ui/text/input/y0;J)V",
        "a",
        "c",
        "(Landroidx/compose/ui/text/input/y0;)V",
        "h",
        "()Landroidx/compose/ui/text/input/y0;",
        "d",
        "I",
        "b",
        "()I",
        "Landroidx/compose/foundation/text/q9$a;",
        "Landroidx/compose/foundation/text/q9$a;",
        "undoStack",
        "redoStack",
        "storedCharacters",
        "Ljava/lang/Long;",
        "lastSnapshot",
        "",
        "Z",
        "forceNextSnapshot",
        "foundation"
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
.field public static final g:I = 0x8


# instance fields
.field private final a:I

.field private b:Landroidx/compose/foundation/text/q9$a;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private c:Landroidx/compose/foundation/text/q9$a;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private d:I

.field private e:Ljava/lang/Long;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private f:Z


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>()V
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x1

    const/4 v1, 0x0

    const/4 v2, 0x0

    invoke-direct {p0, v2, v0, v1}, Landroidx/compose/foundation/text/q9;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(I)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Landroidx/compose/foundation/text/q9;->a:I

    return-void
.end method

.method public synthetic constructor <init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    and-int/lit8 p2, p2, 0x1

    if-eqz p2, :cond_0

    const p1, 0x186a0

    .line 3
    :cond_0
    invoke-direct {p0, p1}, Landroidx/compose/foundation/text/q9;-><init>(I)V

    return-void
.end method

.method private final e()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/q9;->b:Landroidx/compose/foundation/text/q9$a;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 6
    invoke-virtual {v0}, Landroidx/compose/foundation/text/q9$a;->a()Landroidx/compose/foundation/text/q9$a;

    .line 9
    move-result-object v2

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move-object v2, v1

    .line 12
    :goto_0
    if-nez v2, :cond_1

    .line 14
    goto :goto_3

    .line 15
    :cond_1
    :goto_1
    if-eqz v0, :cond_2

    .line 17
    invoke-virtual {v0}, Landroidx/compose/foundation/text/q9$a;->a()Landroidx/compose/foundation/text/q9$a;

    .line 20
    move-result-object v2

    .line 21
    if-eqz v2, :cond_2

    .line 23
    invoke-virtual {v2}, Landroidx/compose/foundation/text/q9$a;->a()Landroidx/compose/foundation/text/q9$a;

    .line 26
    move-result-object v2

    .line 27
    goto :goto_2

    .line 28
    :cond_2
    move-object v2, v1

    .line 29
    :goto_2
    if-eqz v2, :cond_3

    .line 31
    invoke-virtual {v0}, Landroidx/compose/foundation/text/q9$a;->a()Landroidx/compose/foundation/text/q9$a;

    .line 34
    move-result-object v0

    .line 35
    goto :goto_1

    .line 36
    :cond_3
    if-eqz v0, :cond_4

    .line 38
    invoke-virtual {v0, v1}, Landroidx/compose/foundation/text/q9$a;->c(Landroidx/compose/foundation/text/q9$a;)V

    .line 41
    :cond_4
    :goto_3
    return-void
.end method

.method public static g(Landroidx/compose/foundation/text/q9;Landroidx/compose/ui/text/input/y0;JILjava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p4, p4, 0x2

    .line 3
    if-eqz p4, :cond_0

    .line 5
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 8
    move-result-wide p2

    .line 9
    :cond_0
    invoke-virtual {p0, p1, p2, p3}, Landroidx/compose/foundation/text/q9;->f(Landroidx/compose/ui/text/input/y0;J)V

    .line 12
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/compose/foundation/text/q9;->f:Z

    .line 4
    return-void
.end method

.method public final b()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/text/q9;->a:I

    .line 3
    return v0
.end method

.method public final c(Landroidx/compose/ui/text/input/y0;)V
    .locals 3
    .param p1    # Landroidx/compose/ui/text/input/y0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Landroidx/compose/foundation/text/q9;->f:Z

    .line 4
    iget-object v0, p0, Landroidx/compose/foundation/text/q9;->b:Landroidx/compose/foundation/text/q9$a;

    .line 6
    const/4 v1, 0x0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    invoke-virtual {v0}, Landroidx/compose/foundation/text/q9$a;->b()Landroidx/compose/ui/text/input/y0;

    .line 12
    move-result-object v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    move-object v0, v1

    .line 15
    :goto_0
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_1

    .line 21
    goto :goto_2

    .line 22
    :cond_1
    invoke-virtual {p1}, Landroidx/compose/ui/text/input/y0;->m()Ljava/lang/String;

    .line 25
    move-result-object v0

    .line 26
    iget-object v2, p0, Landroidx/compose/foundation/text/q9;->b:Landroidx/compose/foundation/text/q9$a;

    .line 28
    if-eqz v2, :cond_2

    .line 30
    invoke-virtual {v2}, Landroidx/compose/foundation/text/q9$a;->b()Landroidx/compose/ui/text/input/y0;

    .line 33
    move-result-object v2

    .line 34
    if-eqz v2, :cond_2

    .line 36
    invoke-virtual {v2}, Landroidx/compose/ui/text/input/y0;->m()Ljava/lang/String;

    .line 39
    move-result-object v2

    .line 40
    goto :goto_1

    .line 41
    :cond_2
    move-object v2, v1

    .line 42
    :goto_1
    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 45
    move-result v0

    .line 46
    if-eqz v0, :cond_3

    .line 48
    iget-object v0, p0, Landroidx/compose/foundation/text/q9;->b:Landroidx/compose/foundation/text/q9$a;

    .line 50
    if-eqz v0, :cond_4

    .line 52
    invoke-virtual {v0, p1}, Landroidx/compose/foundation/text/q9$a;->d(Landroidx/compose/ui/text/input/y0;)V

    .line 55
    return-void

    .line 56
    :cond_3
    iget-object v0, p0, Landroidx/compose/foundation/text/q9;->b:Landroidx/compose/foundation/text/q9$a;

    .line 58
    new-instance v2, Landroidx/compose/foundation/text/q9$a;

    .line 60
    invoke-direct {v2, v0, p1}, Landroidx/compose/foundation/text/q9$a;-><init>(Landroidx/compose/foundation/text/q9$a;Landroidx/compose/ui/text/input/y0;)V

    .line 63
    iput-object v2, p0, Landroidx/compose/foundation/text/q9;->b:Landroidx/compose/foundation/text/q9$a;

    .line 65
    iput-object v1, p0, Landroidx/compose/foundation/text/q9;->c:Landroidx/compose/foundation/text/q9$a;

    .line 67
    iget v0, p0, Landroidx/compose/foundation/text/q9;->d:I

    .line 69
    invoke-virtual {p1}, Landroidx/compose/ui/text/input/y0;->m()Ljava/lang/String;

    .line 72
    move-result-object p1

    .line 73
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 76
    move-result p1

    .line 77
    add-int/2addr p1, v0

    .line 78
    iput p1, p0, Landroidx/compose/foundation/text/q9;->d:I

    .line 80
    iget v0, p0, Landroidx/compose/foundation/text/q9;->a:I

    .line 82
    if-le p1, v0, :cond_4

    .line 84
    invoke-direct {p0}, Landroidx/compose/foundation/text/q9;->e()V

    .line 87
    :cond_4
    :goto_2
    return-void
.end method

.method public final d()Landroidx/compose/ui/text/input/y0;
    .locals 4
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/q9;->c:Landroidx/compose/foundation/text/q9$a;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/foundation/text/q9$a;->a()Landroidx/compose/foundation/text/q9$a;

    .line 8
    move-result-object v1

    .line 9
    iput-object v1, p0, Landroidx/compose/foundation/text/q9;->c:Landroidx/compose/foundation/text/q9$a;

    .line 11
    invoke-virtual {v0}, Landroidx/compose/foundation/text/q9$a;->b()Landroidx/compose/ui/text/input/y0;

    .line 14
    move-result-object v1

    .line 15
    iget-object v2, p0, Landroidx/compose/foundation/text/q9;->b:Landroidx/compose/foundation/text/q9$a;

    .line 17
    new-instance v3, Landroidx/compose/foundation/text/q9$a;

    .line 19
    invoke-direct {v3, v2, v1}, Landroidx/compose/foundation/text/q9$a;-><init>(Landroidx/compose/foundation/text/q9$a;Landroidx/compose/ui/text/input/y0;)V

    .line 22
    iput-object v3, p0, Landroidx/compose/foundation/text/q9;->b:Landroidx/compose/foundation/text/q9$a;

    .line 24
    iget v1, p0, Landroidx/compose/foundation/text/q9;->d:I

    .line 26
    invoke-virtual {v0}, Landroidx/compose/foundation/text/q9$a;->b()Landroidx/compose/ui/text/input/y0;

    .line 29
    move-result-object v2

    .line 30
    invoke-virtual {v2}, Landroidx/compose/ui/text/input/y0;->m()Ljava/lang/String;

    .line 33
    move-result-object v2

    .line 34
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 37
    move-result v2

    .line 38
    add-int/2addr v2, v1

    .line 39
    iput v2, p0, Landroidx/compose/foundation/text/q9;->d:I

    .line 41
    invoke-virtual {v0}, Landroidx/compose/foundation/text/q9$a;->b()Landroidx/compose/ui/text/input/y0;

    .line 44
    move-result-object v0

    .line 45
    return-object v0

    .line 46
    :cond_0
    const/4 v0, 0x0

    .line 47
    return-object v0
.end method

.method public final f(Landroidx/compose/ui/text/input/y0;J)V
    .locals 4
    .param p1    # Landroidx/compose/ui/text/input/y0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/text/q9;->f:Z

    .line 3
    if-nez v0, :cond_2

    .line 5
    iget-object v0, p0, Landroidx/compose/foundation/text/q9;->e:Ljava/lang/Long;

    .line 7
    if-eqz v0, :cond_0

    .line 9
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 12
    move-result-wide v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const-wide/16 v0, 0x0

    .line 16
    :goto_0
    invoke-static {}, Landroidx/compose/foundation/text/r9;->a()I

    .line 19
    move-result v2

    .line 20
    int-to-long v2, v2

    .line 21
    add-long/2addr v0, v2

    .line 22
    cmp-long v0, p2, v0

    .line 24
    if-lez v0, :cond_1

    .line 26
    goto :goto_1

    .line 27
    :cond_1
    return-void

    .line 28
    :cond_2
    :goto_1
    invoke-static {p2, p3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 31
    move-result-object p2

    .line 32
    iput-object p2, p0, Landroidx/compose/foundation/text/q9;->e:Ljava/lang/Long;

    .line 34
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/q9;->c(Landroidx/compose/ui/text/input/y0;)V

    .line 37
    return-void
.end method

.method public final h()Landroidx/compose/ui/text/input/y0;
    .locals 4
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/q9;->b:Landroidx/compose/foundation/text/q9$a;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 6
    invoke-virtual {v0}, Landroidx/compose/foundation/text/q9$a;->a()Landroidx/compose/foundation/text/q9$a;

    .line 9
    move-result-object v2

    .line 10
    if-eqz v2, :cond_0

    .line 12
    iput-object v2, p0, Landroidx/compose/foundation/text/q9;->b:Landroidx/compose/foundation/text/q9$a;

    .line 14
    iget v1, p0, Landroidx/compose/foundation/text/q9;->d:I

    .line 16
    invoke-virtual {v0}, Landroidx/compose/foundation/text/q9$a;->b()Landroidx/compose/ui/text/input/y0;

    .line 19
    move-result-object v3

    .line 20
    invoke-virtual {v3}, Landroidx/compose/ui/text/input/y0;->m()Ljava/lang/String;

    .line 23
    move-result-object v3

    .line 24
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 27
    move-result v3

    .line 28
    sub-int/2addr v1, v3

    .line 29
    iput v1, p0, Landroidx/compose/foundation/text/q9;->d:I

    .line 31
    invoke-virtual {v0}, Landroidx/compose/foundation/text/q9$a;->b()Landroidx/compose/ui/text/input/y0;

    .line 34
    move-result-object v0

    .line 35
    iget-object v1, p0, Landroidx/compose/foundation/text/q9;->c:Landroidx/compose/foundation/text/q9$a;

    .line 37
    new-instance v3, Landroidx/compose/foundation/text/q9$a;

    .line 39
    invoke-direct {v3, v1, v0}, Landroidx/compose/foundation/text/q9$a;-><init>(Landroidx/compose/foundation/text/q9$a;Landroidx/compose/ui/text/input/y0;)V

    .line 42
    iput-object v3, p0, Landroidx/compose/foundation/text/q9;->c:Landroidx/compose/foundation/text/q9$a;

    .line 44
    invoke-virtual {v2}, Landroidx/compose/foundation/text/q9$a;->b()Landroidx/compose/ui/text/input/y0;

    .line 47
    move-result-object v0

    .line 48
    return-object v0

    .line 49
    :cond_0
    return-object v1
.end method
