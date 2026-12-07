.class public final Landroidx/compose/foundation/text/input/internal/undo/e;
.super Ljava/lang/Object;
.source "TextUndoOperation.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nTextUndoOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextUndoOperation.kt\nandroidx/compose/foundation/text/input/internal/undo/TextUndoOperationKt\n+ 2 TextFieldState.kt\nandroidx/compose/foundation/text/input/TextFieldState\n*L\n1#1,171:1\n308#2,11:172\n308#2,11:183\n*S KotlinDebug\n*F\n+ 1 TextUndoOperation.kt\nandroidx/compose/foundation/text/input/internal/undo/TextUndoOperationKt\n*L\n114#1:172,11\n122#1:183,11\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0004\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000\u00a2\u0006\u0004\u0008\u0004\u0010\u0005\u001a\u001b\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000\u00a2\u0006\u0004\u0008\u0006\u0010\u0005\u00a8\u0006\u0007"
    }
    d2 = {
        "Landroidx/compose/foundation/text/input/q;",
        "Landroidx/compose/foundation/text/input/internal/undo/d;",
        "op",
        "",
        "b",
        "(Landroidx/compose/foundation/text/input/q;Landroidx/compose/foundation/text/input/internal/undo/d;)V",
        "a",
        "foundation"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nTextUndoOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextUndoOperation.kt\nandroidx/compose/foundation/text/input/internal/undo/TextUndoOperationKt\n+ 2 TextFieldState.kt\nandroidx/compose/foundation/text/input/TextFieldState\n*L\n1#1,171:1\n308#2,11:172\n308#2,11:183\n*S KotlinDebug\n*F\n+ 1 TextUndoOperation.kt\nandroidx/compose/foundation/text/input/internal/undo/TextUndoOperationKt\n*L\n114#1:172,11\n122#1:183,11\n*E\n"
    }
.end annotation


# direct methods
.method public static final a(Landroidx/compose/foundation/text/input/q;Landroidx/compose/foundation/text/input/internal/undo/d;)V
    .locals 10
    .param p0    # Landroidx/compose/foundation/text/input/q;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/foundation/text/input/internal/undo/d;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/q;->n()Landroidx/compose/foundation/text/input/k;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/k;->l()Landroidx/compose/foundation/text/input/internal/p;

    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/p;->e()V

    .line 12
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/q;->n()Landroidx/compose/foundation/text/input/k;

    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/internal/undo/d;->d()I

    .line 19
    move-result v1

    .line 20
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/internal/undo/d;->d()I

    .line 23
    move-result v2

    .line 24
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/internal/undo/d;->h()Ljava/lang/String;

    .line 27
    move-result-object v3

    .line 28
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 31
    move-result v3

    .line 32
    add-int/2addr v3, v2

    .line 33
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/internal/undo/d;->f()Ljava/lang/String;

    .line 36
    move-result-object v2

    .line 37
    invoke-virtual {v0, v1, v3, v2}, Landroidx/compose/foundation/text/input/k;->C(IILjava/lang/CharSequence;)V

    .line 40
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/internal/undo/d;->e()J

    .line 43
    move-result-wide v1

    .line 44
    const/16 v3, 0x20

    .line 46
    shr-long/2addr v1, v3

    .line 47
    long-to-int v1, v1

    .line 48
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/internal/undo/d;->e()J

    .line 51
    move-result-wide v2

    .line 52
    const-wide v4, 0xffffffffL

    .line 57
    and-long/2addr v2, v4

    .line 58
    long-to-int p1, v2

    .line 59
    invoke-static {v0, v1, p1}, Landroidx/compose/foundation/text/input/l;->i(Landroidx/compose/foundation/text/input/k;II)V

    .line 62
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/q;->n()Landroidx/compose/foundation/text/input/k;

    .line 65
    move-result-object v2

    .line 66
    const/16 v8, 0xf

    .line 68
    const/4 v9, 0x0

    .line 69
    const-wide/16 v3, 0x0

    .line 71
    const/4 v5, 0x0

    .line 72
    const/4 v6, 0x0

    .line 73
    const/4 v7, 0x0

    .line 74
    invoke-static/range {v2 .. v9}, Landroidx/compose/foundation/text/input/k;->R(Landroidx/compose/foundation/text/input/k;JLandroidx/compose/ui/text/t4;Ljava/util/List;Ljava/util/List;ILjava/lang/Object;)Landroidx/compose/foundation/text/input/m;

    .line 77
    move-result-object p1

    .line 78
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/q;->v()Landroidx/compose/foundation/text/input/m;

    .line 81
    move-result-object v0

    .line 82
    const/4 v1, 0x1

    .line 83
    invoke-static {p0, v0, p1, v1}, Landroidx/compose/foundation/text/input/q;->c(Landroidx/compose/foundation/text/input/q;Landroidx/compose/foundation/text/input/m;Landroidx/compose/foundation/text/input/m;Z)V

    .line 86
    return-void
.end method

.method public static final b(Landroidx/compose/foundation/text/input/q;Landroidx/compose/foundation/text/input/internal/undo/d;)V
    .locals 10
    .param p0    # Landroidx/compose/foundation/text/input/q;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/foundation/text/input/internal/undo/d;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/q;->n()Landroidx/compose/foundation/text/input/k;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/k;->l()Landroidx/compose/foundation/text/input/internal/p;

    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/p;->e()V

    .line 12
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/q;->n()Landroidx/compose/foundation/text/input/k;

    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/internal/undo/d;->d()I

    .line 19
    move-result v1

    .line 20
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/internal/undo/d;->d()I

    .line 23
    move-result v2

    .line 24
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/internal/undo/d;->f()Ljava/lang/String;

    .line 27
    move-result-object v3

    .line 28
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 31
    move-result v3

    .line 32
    add-int/2addr v3, v2

    .line 33
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/internal/undo/d;->h()Ljava/lang/String;

    .line 36
    move-result-object v2

    .line 37
    invoke-virtual {v0, v1, v3, v2}, Landroidx/compose/foundation/text/input/k;->C(IILjava/lang/CharSequence;)V

    .line 40
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/internal/undo/d;->g()J

    .line 43
    move-result-wide v1

    .line 44
    const/16 v3, 0x20

    .line 46
    shr-long/2addr v1, v3

    .line 47
    long-to-int v1, v1

    .line 48
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/internal/undo/d;->g()J

    .line 51
    move-result-wide v2

    .line 52
    const-wide v4, 0xffffffffL

    .line 57
    and-long/2addr v2, v4

    .line 58
    long-to-int p1, v2

    .line 59
    invoke-static {v0, v1, p1}, Landroidx/compose/foundation/text/input/l;->i(Landroidx/compose/foundation/text/input/k;II)V

    .line 62
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/q;->n()Landroidx/compose/foundation/text/input/k;

    .line 65
    move-result-object v2

    .line 66
    const/16 v8, 0xf

    .line 68
    const/4 v9, 0x0

    .line 69
    const-wide/16 v3, 0x0

    .line 71
    const/4 v5, 0x0

    .line 72
    const/4 v6, 0x0

    .line 73
    const/4 v7, 0x0

    .line 74
    invoke-static/range {v2 .. v9}, Landroidx/compose/foundation/text/input/k;->R(Landroidx/compose/foundation/text/input/k;JLandroidx/compose/ui/text/t4;Ljava/util/List;Ljava/util/List;ILjava/lang/Object;)Landroidx/compose/foundation/text/input/m;

    .line 77
    move-result-object p1

    .line 78
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/q;->v()Landroidx/compose/foundation/text/input/m;

    .line 81
    move-result-object v0

    .line 82
    const/4 v1, 0x1

    .line 83
    invoke-static {p0, v0, p1, v1}, Landroidx/compose/foundation/text/input/q;->c(Landroidx/compose/foundation/text/input/q;Landroidx/compose/foundation/text/input/m;Landroidx/compose/foundation/text/input/m;Z)V

    .line 86
    return-void
.end method
