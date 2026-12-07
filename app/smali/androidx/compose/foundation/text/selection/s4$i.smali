.class public final Landroidx/compose/foundation/text/selection/s4$i;
.super Ljava/lang/Object;
.source "TextFieldSelectionManager.kt"

# interfaces
.implements Landroidx/compose/foundation/text/selection/v;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/text/selection/s4;-><init>(Landroidx/compose/foundation/text/q9;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000=\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u000f*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u0017\u0010\u0008\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0008\u0010\u0006J\'\u0010\r\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000c\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u001f\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J-\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016\u00a2\u0006\u0004\u0008\u0019\u0010\u001aR\"\u0010 \u001a\u00020\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u000f\u0010\u001b\u001a\u0004\u0008\u001c\u0010\u001d\"\u0004\u0008\u001e\u0010\u001fR$\u0010&\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\r\u0010!\u001a\u0004\u0008\"\u0010#\"\u0004\u0008$\u0010%\u00a8\u0006\'"
    }
    d2 = {
        "androidx/compose/foundation/text/selection/s4$i",
        "Landroidx/compose/foundation/text/selection/v;",
        "Lo0/g;",
        "downPosition",
        "",
        "e",
        "(J)Z",
        "dragPosition",
        "d",
        "Landroidx/compose/foundation/text/selection/c1;",
        "adjustment",
        "",
        "clickCount",
        "b",
        "(JLandroidx/compose/foundation/text/selection/c1;I)Z",
        "a",
        "(JLandroidx/compose/foundation/text/selection/c1;)Z",
        "Landroidx/compose/ui/text/input/y0;",
        "value",
        "currentPosition",
        "isStartOfSelection",
        "Landroidx/compose/ui/text/t4;",
        "j",
        "(Landroidx/compose/ui/text/input/y0;JZLandroidx/compose/foundation/text/selection/c1;)J",
        "",
        "c",
        "()V",
        "Z",
        "g",
        "()Z",
        "h",
        "(Z)V",
        "isDoubleOrTripleClickSelectionOnly",
        "Landroidx/compose/ui/text/t4;",
        "f",
        "()Landroidx/compose/ui/text/t4;",
        "i",
        "(Landroidx/compose/ui/text/t4;)V",
        "initialSelection",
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


# instance fields
.field private a:Z

.field private b:Landroidx/compose/ui/text/t4;

.field final synthetic c:Landroidx/compose/foundation/text/selection/s4;


# direct methods
.method constructor <init>(Landroidx/compose/foundation/text/selection/s4;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/selection/s4$i;->c:Landroidx/compose/foundation/text/selection/s4;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    const/4 p1, 0x1

    .line 7
    iput-boolean p1, p0, Landroidx/compose/foundation/text/selection/s4$i;->a:Z

    .line 9
    return-void
.end method


# virtual methods
.method public a(JLandroidx/compose/foundation/text/selection/c1;)Z
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4$i;->c:Landroidx/compose/foundation/text/selection/s4;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/s4;->Y()Z

    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz v0, :cond_2

    .line 10
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4$i;->c:Landroidx/compose/foundation/text/selection/s4;

    .line 12
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/s4;->v0()Landroidx/compose/ui/text/input/y0;

    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0}, Landroidx/compose/ui/text/input/y0;->m()Ljava/lang/String;

    .line 19
    move-result-object v0

    .line 20
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 23
    move-result v0

    .line 24
    if-nez v0, :cond_0

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4$i;->c:Landroidx/compose/foundation/text/selection/s4;

    .line 29
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/s4;->l0()Landroidx/compose/foundation/text/s5;

    .line 32
    move-result-object v0

    .line 33
    if-eqz v0, :cond_2

    .line 35
    invoke-virtual {v0}, Landroidx/compose/foundation/text/s5;->n()Landroidx/compose/foundation/text/r8;

    .line 38
    move-result-object v0

    .line 39
    if-nez v0, :cond_1

    .line 41
    goto :goto_0

    .line 42
    :cond_1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4$i;->c:Landroidx/compose/foundation/text/selection/s4;

    .line 44
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/s4;->v0()Landroidx/compose/ui/text/input/y0;

    .line 47
    move-result-object v2

    .line 48
    const/4 v5, 0x0

    .line 49
    move-object v1, p0

    .line 50
    move-wide v3, p1

    .line 51
    move-object v6, p3

    .line 52
    invoke-virtual/range {v1 .. v6}, Landroidx/compose/foundation/text/selection/s4$i;->j(Landroidx/compose/ui/text/input/y0;JZLandroidx/compose/foundation/text/selection/c1;)J

    .line 55
    const/4 p1, 0x1

    .line 56
    return p1

    .line 57
    :cond_2
    :goto_0
    return v1
.end method

.method public b(JLandroidx/compose/foundation/text/selection/c1;I)Z
    .locals 10

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4$i;->c:Landroidx/compose/foundation/text/selection/s4;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/s4;->Y()Z

    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz v0, :cond_0

    .line 10
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4$i;->c:Landroidx/compose/foundation/text/selection/s4;

    .line 12
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/s4;->v0()Landroidx/compose/ui/text/input/y0;

    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0}, Landroidx/compose/ui/text/input/y0;->m()Ljava/lang/String;

    .line 19
    move-result-object v0

    .line 20
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 23
    move-result v0

    .line 24
    if-nez v0, :cond_1

    .line 26
    :cond_0
    move-object v4, p0

    .line 27
    goto :goto_0

    .line 28
    :cond_1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4$i;->c:Landroidx/compose/foundation/text/selection/s4;

    .line 30
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/s4;->l0()Landroidx/compose/foundation/text/s5;

    .line 33
    move-result-object v0

    .line 34
    if-eqz v0, :cond_2

    .line 36
    invoke-virtual {v0}, Landroidx/compose/foundation/text/s5;->n()Landroidx/compose/foundation/text/r8;

    .line 39
    move-result-object v0

    .line 40
    if-nez v0, :cond_3

    .line 42
    :cond_2
    move-object v4, p0

    .line 43
    goto :goto_0

    .line 44
    :cond_3
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4$i;->c:Landroidx/compose/foundation/text/selection/s4;

    .line 46
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/s4;->Z()Landroidx/compose/ui/focus/k0;

    .line 49
    move-result-object v0

    .line 50
    const/4 v2, 0x0

    .line 51
    const/4 v3, 0x1

    .line 52
    if-eqz v0, :cond_4

    .line 54
    invoke-static {v0, v1, v3, v2}, Landroidx/compose/ui/focus/k0;->j(Landroidx/compose/ui/focus/k0;IILjava/lang/Object;)Z

    .line 57
    :cond_4
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4$i;->c:Landroidx/compose/foundation/text/selection/s4;

    .line 59
    invoke-static {v0, p1, p2}, Landroidx/compose/foundation/text/selection/s4;->n(Landroidx/compose/foundation/text/selection/s4;J)V

    .line 62
    iget-object p1, p0, Landroidx/compose/foundation/text/selection/s4$i;->c:Landroidx/compose/foundation/text/selection/s4;

    .line 64
    const/4 p2, -0x1

    .line 65
    invoke-static {p1, p2}, Landroidx/compose/foundation/text/selection/s4;->s(Landroidx/compose/foundation/text/selection/s4;I)V

    .line 68
    iget-object p1, p0, Landroidx/compose/foundation/text/selection/s4$i;->c:Landroidx/compose/foundation/text/selection/s4;

    .line 70
    invoke-static {p1, v1, v3, v2}, Landroidx/compose/foundation/text/selection/s4;->N(Landroidx/compose/foundation/text/selection/s4;ZILjava/lang/Object;)V

    .line 73
    iget-object p1, p0, Landroidx/compose/foundation/text/selection/s4$i;->c:Landroidx/compose/foundation/text/selection/s4;

    .line 75
    invoke-virtual {p1}, Landroidx/compose/foundation/text/selection/s4;->v0()Landroidx/compose/ui/text/input/y0;

    .line 78
    move-result-object v5

    .line 79
    iget-object p1, p0, Landroidx/compose/foundation/text/selection/s4$i;->c:Landroidx/compose/foundation/text/selection/s4;

    .line 81
    invoke-static {p1}, Landroidx/compose/foundation/text/selection/s4;->g(Landroidx/compose/foundation/text/selection/s4;)J

    .line 84
    move-result-wide v6

    .line 85
    const/4 v8, 0x1

    .line 86
    move-object v4, p0

    .line 87
    move-object v9, p3

    .line 88
    invoke-virtual/range {v4 .. v9}, Landroidx/compose/foundation/text/selection/s4$i;->j(Landroidx/compose/ui/text/input/y0;JZLandroidx/compose/foundation/text/selection/c1;)J

    .line 91
    move-result-wide p1

    .line 92
    const/4 p3, 0x2

    .line 93
    if-lt p4, p3, :cond_5

    .line 95
    iput-boolean v3, v4, Landroidx/compose/foundation/text/selection/s4$i;->a:Z

    .line 97
    invoke-static {p1, p2}, Landroidx/compose/ui/text/t4;->b(J)Landroidx/compose/ui/text/t4;

    .line 100
    move-result-object p1

    .line 101
    iput-object p1, v4, Landroidx/compose/foundation/text/selection/s4$i;->b:Landroidx/compose/ui/text/t4;

    .line 103
    :cond_5
    return v3

    .line 104
    :goto_0
    return v1
.end method

.method public c()V
    .locals 2

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/text/selection/s4$i;->a:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4$i;->c:Landroidx/compose/foundation/text/selection/s4;

    .line 7
    iget-object v1, p0, Landroidx/compose/foundation/text/selection/s4$i;->b:Landroidx/compose/ui/text/t4;

    .line 9
    invoke-static {v0, v1}, Landroidx/compose/foundation/text/selection/s4;->l(Landroidx/compose/foundation/text/selection/s4;Landroidx/compose/ui/text/t4;)V

    .line 12
    :cond_0
    return-void
.end method

.method public d(J)Z
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4$i;->c:Landroidx/compose/foundation/text/selection/s4;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/s4;->Y()Z

    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz v0, :cond_2

    .line 10
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4$i;->c:Landroidx/compose/foundation/text/selection/s4;

    .line 12
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/s4;->v0()Landroidx/compose/ui/text/input/y0;

    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0}, Landroidx/compose/ui/text/input/y0;->m()Ljava/lang/String;

    .line 19
    move-result-object v0

    .line 20
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 23
    move-result v0

    .line 24
    if-nez v0, :cond_0

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4$i;->c:Landroidx/compose/foundation/text/selection/s4;

    .line 29
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/s4;->l0()Landroidx/compose/foundation/text/s5;

    .line 32
    move-result-object v0

    .line 33
    if-eqz v0, :cond_2

    .line 35
    invoke-virtual {v0}, Landroidx/compose/foundation/text/s5;->n()Landroidx/compose/foundation/text/r8;

    .line 38
    move-result-object v0

    .line 39
    if-nez v0, :cond_1

    .line 41
    goto :goto_0

    .line 42
    :cond_1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4$i;->c:Landroidx/compose/foundation/text/selection/s4;

    .line 44
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/s4;->v0()Landroidx/compose/ui/text/input/y0;

    .line 47
    move-result-object v2

    .line 48
    sget-object v0, Landroidx/compose/foundation/text/selection/c1;->a:Landroidx/compose/foundation/text/selection/c1$a;

    .line 50
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/c1$a;->m()Landroidx/compose/foundation/text/selection/c1;

    .line 53
    move-result-object v6

    .line 54
    const/4 v5, 0x0

    .line 55
    move-object v1, p0

    .line 56
    move-wide v3, p1

    .line 57
    invoke-virtual/range {v1 .. v6}, Landroidx/compose/foundation/text/selection/s4$i;->j(Landroidx/compose/ui/text/input/y0;JZLandroidx/compose/foundation/text/selection/c1;)J

    .line 60
    const/4 p1, 0x1

    .line 61
    return p1

    .line 62
    :cond_2
    :goto_0
    return v1
.end method

.method public e(J)Z
    .locals 9

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4$i;->c:Landroidx/compose/foundation/text/selection/s4;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/s4;->l0()Landroidx/compose/foundation/text/s5;

    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz v0, :cond_3

    .line 10
    invoke-virtual {v0}, Landroidx/compose/foundation/text/s5;->n()Landroidx/compose/foundation/text/r8;

    .line 13
    move-result-object v0

    .line 14
    if-nez v0, :cond_0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4$i;->c:Landroidx/compose/foundation/text/selection/s4;

    .line 19
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/s4;->Y()Z

    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_1

    .line 25
    return v1

    .line 26
    :cond_1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4$i;->c:Landroidx/compose/foundation/text/selection/s4;

    .line 28
    const/4 v2, -0x1

    .line 29
    invoke-static {v0, v2}, Landroidx/compose/foundation/text/selection/s4;->s(Landroidx/compose/foundation/text/selection/s4;I)V

    .line 32
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4$i;->c:Landroidx/compose/foundation/text/selection/s4;

    .line 34
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/s4;->Z()Landroidx/compose/ui/focus/k0;

    .line 37
    move-result-object v0

    .line 38
    const/4 v2, 0x1

    .line 39
    if-eqz v0, :cond_2

    .line 41
    const/4 v3, 0x0

    .line 42
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/ui/focus/k0;->j(Landroidx/compose/ui/focus/k0;IILjava/lang/Object;)Z

    .line 45
    :cond_2
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4$i;->c:Landroidx/compose/foundation/text/selection/s4;

    .line 47
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/s4;->v0()Landroidx/compose/ui/text/input/y0;

    .line 50
    move-result-object v4

    .line 51
    sget-object v0, Landroidx/compose/foundation/text/selection/c1;->a:Landroidx/compose/foundation/text/selection/c1$a;

    .line 53
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/c1$a;->m()Landroidx/compose/foundation/text/selection/c1;

    .line 56
    move-result-object v8

    .line 57
    const/4 v7, 0x0

    .line 58
    move-object v3, p0

    .line 59
    move-wide v5, p1

    .line 60
    invoke-virtual/range {v3 .. v8}, Landroidx/compose/foundation/text/selection/s4$i;->j(Landroidx/compose/ui/text/input/y0;JZLandroidx/compose/foundation/text/selection/c1;)J

    .line 63
    return v2

    .line 64
    :cond_3
    :goto_0
    return v1
.end method

.method public final f()Landroidx/compose/ui/text/t4;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4$i;->b:Landroidx/compose/ui/text/t4;

    .line 3
    return-object v0
.end method

.method public final g()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/text/selection/s4$i;->a:Z

    .line 3
    return v0
.end method

.method public final h(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/foundation/text/selection/s4$i;->a:Z

    .line 3
    return-void
.end method

.method public final i(Landroidx/compose/ui/text/t4;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/selection/s4$i;->b:Landroidx/compose/ui/text/t4;

    .line 3
    return-void
.end method

.method public final j(Landroidx/compose/ui/text/input/y0;JZLandroidx/compose/foundation/text/selection/c1;)J
    .locals 9

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4$i;->c:Landroidx/compose/foundation/text/selection/s4;

    .line 3
    const/4 v7, 0x0

    .line 4
    const/4 v8, 0x0

    .line 5
    const/4 v5, 0x0

    .line 6
    move-object v1, p1

    .line 7
    move-wide v2, p2

    .line 8
    move v4, p4

    .line 9
    move-object v6, p5

    .line 10
    invoke-static/range {v0 .. v8}, Landroidx/compose/foundation/text/selection/s4;->u(Landroidx/compose/foundation/text/selection/s4;Landroidx/compose/ui/text/input/y0;JZZLandroidx/compose/foundation/text/selection/c1;ZLq0/b;)J

    .line 13
    move-result-wide p1

    .line 14
    iget-object p3, p0, Landroidx/compose/foundation/text/selection/s4$i;->b:Landroidx/compose/ui/text/t4;

    .line 16
    invoke-static {p1, p2, p3}, Landroidx/compose/ui/text/t4;->f(JLjava/lang/Object;)Z

    .line 19
    move-result p3

    .line 20
    if-nez p3, :cond_0

    .line 22
    const/4 p3, 0x0

    .line 23
    iput-boolean p3, p0, Landroidx/compose/foundation/text/selection/s4$i;->a:Z

    .line 25
    :cond_0
    iget-object p3, p0, Landroidx/compose/foundation/text/selection/s4$i;->c:Landroidx/compose/foundation/text/selection/s4;

    .line 27
    invoke-static {p1, p2}, Landroidx/compose/ui/text/t4;->h(J)Z

    .line 30
    move-result p4

    .line 31
    if-eqz p4, :cond_1

    .line 33
    sget-object p4, Landroidx/compose/foundation/text/n4;->Cursor:Landroidx/compose/foundation/text/n4;

    .line 35
    goto :goto_0

    .line 36
    :cond_1
    sget-object p4, Landroidx/compose/foundation/text/n4;->Selection:Landroidx/compose/foundation/text/n4;

    .line 38
    :goto_0
    invoke-static {p3, p4}, Landroidx/compose/foundation/text/selection/s4;->r(Landroidx/compose/foundation/text/selection/s4;Landroidx/compose/foundation/text/n4;)V

    .line 41
    return-wide p1
.end method
