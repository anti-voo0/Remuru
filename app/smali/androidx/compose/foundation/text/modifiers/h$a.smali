.class final Landroidx/compose/foundation/text/modifiers/h$a;
.super Ljava/lang/Object;
.source "MultiParagraphLayoutCache.kt"

# interfaces
.implements Landroidx/compose/foundation/text/modifiers/d0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/compose/foundation/text/modifiers/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "a"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0007\n\u0002\u0008\r\u0008\u0082\u0004\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0013\u0010\u000e\u001a\u00020\r*\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\u000e\u0010\u000fR(\u0010\u0015\u001a\u0004\u0018\u00010\n2\u0008\u0010\u0010\u001a\u0004\u0018\u00010\n8\u0006@BX\u0086\u000e\u00a2\u0006\u000c\n\u0004\u0008\u0011\u0010\u0012\u001a\u0004\u0008\u0013\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\r8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0011\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\r8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0018\u0010\u0016\u00a8\u0006\u001a"
    }
    d2 = {
        "Landroidx/compose/foundation/text/modifiers/h$a;",
        "Landroidx/compose/foundation/text/modifiers/d0;",
        "<init>",
        "(Landroidx/compose/foundation/text/modifiers/h;)V",
        "Landroidx/compose/ui/unit/c;",
        "constraints",
        "Landroidx/compose/ui/text/f;",
        "text",
        "Landroidx/compose/ui/unit/a0;",
        "fontSize",
        "Landroidx/compose/ui/text/m4;",
        "R7",
        "(JLandroidx/compose/ui/text/f;J)Landroidx/compose/ui/text/m4;",
        "",
        "s8",
        "(J)F",
        "value",
        "a",
        "Landroidx/compose/ui/text/m4;",
        "i",
        "()Landroidx/compose/ui/text/m4;",
        "lastLayoutResult",
        "()F",
        "density",
        "s0",
        "fontScale",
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
.field private a:Landroidx/compose/ui/text/m4;
    .annotation build Lqd/m;
    .end annotation
.end field

.field final synthetic b:Landroidx/compose/foundation/text/modifiers/h;


# direct methods
.method public constructor <init>(Landroidx/compose/foundation/text/modifiers/h;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/modifiers/h$a;->b:Landroidx/compose/foundation/text/modifiers/h;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public R7(JLandroidx/compose/ui/text/f;J)Landroidx/compose/ui/text/m4;
    .locals 36
    .param p3    # Landroidx/compose/ui/text/f;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-object v1, v0, Landroidx/compose/foundation/text/modifiers/h$a;->b:Landroidx/compose/foundation/text/modifiers/h;

    .line 5
    invoke-static {v1}, Landroidx/compose/foundation/text/modifiers/h;->c(Landroidx/compose/foundation/text/modifiers/h;)Landroidx/compose/ui/text/v4;

    .line 8
    move-result-object v1

    .line 9
    invoke-static/range {p4 .. p5}, Landroidx/compose/ui/unit/a0;->p(J)Z

    .line 12
    move-result v2

    .line 13
    if-eqz v2, :cond_0

    .line 15
    iget-object v2, v0, Landroidx/compose/foundation/text/modifiers/h$a;->b:Landroidx/compose/foundation/text/modifiers/h;

    .line 17
    invoke-static {v2}, Landroidx/compose/foundation/text/modifiers/h;->c(Landroidx/compose/foundation/text/modifiers/h;)Landroidx/compose/ui/text/v4;

    .line 20
    move-result-object v2

    .line 21
    invoke-virtual {v2}, Landroidx/compose/ui/text/v4;->x()J

    .line 24
    move-result-wide v2

    .line 25
    move-wide/from16 v4, p4

    .line 27
    invoke-static {v2, v3, v4, v5}, Landroidx/compose/foundation/text/modifiers/i;->a(JJ)J

    .line 30
    move-result-wide v2

    .line 31
    move-wide v7, v2

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    move-wide/from16 v4, p4

    .line 35
    move-wide v7, v4

    .line 36
    :goto_0
    iget-object v2, v0, Landroidx/compose/foundation/text/modifiers/h$a;->b:Landroidx/compose/foundation/text/modifiers/h;

    .line 38
    invoke-static {v2}, Landroidx/compose/foundation/text/modifiers/h;->c(Landroidx/compose/foundation/text/modifiers/h;)Landroidx/compose/ui/text/v4;

    .line 41
    move-result-object v2

    .line 42
    invoke-virtual {v2}, Landroidx/compose/ui/text/v4;->x()J

    .line 45
    move-result-wide v2

    .line 46
    invoke-static {v7, v8, v2, v3}, Landroidx/compose/ui/unit/a0;->j(JJ)Z

    .line 49
    move-result v2

    .line 50
    if-nez v2, :cond_1

    .line 52
    iget-object v2, v0, Landroidx/compose/foundation/text/modifiers/h$a;->b:Landroidx/compose/foundation/text/modifiers/h;

    .line 54
    invoke-static {v2}, Landroidx/compose/foundation/text/modifiers/h;->c(Landroidx/compose/foundation/text/modifiers/h;)Landroidx/compose/ui/text/v4;

    .line 57
    move-result-object v4

    .line 58
    const v34, 0xfffffd

    .line 61
    const/16 v35, 0x0

    .line 63
    const-wide/16 v5, 0x0

    .line 65
    const/4 v9, 0x0

    .line 66
    const/4 v10, 0x0

    .line 67
    const/4 v11, 0x0

    .line 68
    const/4 v12, 0x0

    .line 69
    const/4 v13, 0x0

    .line 70
    const-wide/16 v14, 0x0

    .line 72
    const/16 v16, 0x0

    .line 74
    const/16 v17, 0x0

    .line 76
    const/16 v18, 0x0

    .line 78
    const-wide/16 v19, 0x0

    .line 80
    const/16 v21, 0x0

    .line 82
    const/16 v22, 0x0

    .line 84
    const/16 v23, 0x0

    .line 86
    const/16 v24, 0x0

    .line 88
    const/16 v25, 0x0

    .line 90
    const-wide/16 v26, 0x0

    .line 92
    const/16 v28, 0x0

    .line 94
    const/16 v29, 0x0

    .line 96
    const/16 v30, 0x0

    .line 98
    const/16 v31, 0x0

    .line 100
    const/16 v32, 0x0

    .line 102
    const/16 v33, 0x0

    .line 104
    invoke-static/range {v4 .. v35}, Landroidx/compose/ui/text/v4;->m(Landroidx/compose/ui/text/v4;JJLandroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/r0;Landroidx/compose/ui/text/font/y;Ljava/lang/String;JLandroidx/compose/ui/text/style/a;Landroidx/compose/ui/text/style/u;La1/e;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/h5;Landroidx/compose/ui/graphics/drawscope/i;IIJLandroidx/compose/ui/text/style/w;Landroidx/compose/ui/text/b1;Landroidx/compose/ui/text/style/j;IILandroidx/compose/ui/text/style/y;ILjava/lang/Object;)Landroidx/compose/ui/text/v4;

    .line 107
    move-result-object v3

    .line 108
    invoke-static {v2, v3}, Landroidx/compose/foundation/text/modifiers/h;->e(Landroidx/compose/foundation/text/modifiers/h;Landroidx/compose/ui/text/v4;)V

    .line 111
    :cond_1
    iget-object v2, v0, Landroidx/compose/foundation/text/modifiers/h$a;->b:Landroidx/compose/foundation/text/modifiers/h;

    .line 113
    invoke-static {v2}, Landroidx/compose/foundation/text/modifiers/h;->b(Landroidx/compose/foundation/text/modifiers/h;)I

    .line 116
    move-result v2

    .line 117
    const/4 v3, 0x1

    .line 118
    if-le v2, v3, :cond_2

    .line 120
    iget-object v2, v0, Landroidx/compose/foundation/text/modifiers/h$a;->b:Landroidx/compose/foundation/text/modifiers/h;

    .line 122
    invoke-static {v2}, Landroidx/compose/foundation/text/modifiers/h;->a(Landroidx/compose/foundation/text/modifiers/h;)Landroidx/compose/ui/unit/x;

    .line 125
    move-result-object v3

    .line 126
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 129
    move-wide/from16 v4, p1

    .line 131
    invoke-static {v2, v4, v5, v3}, Landroidx/compose/foundation/text/modifiers/h;->g(Landroidx/compose/foundation/text/modifiers/h;JLandroidx/compose/ui/unit/x;)J

    .line 134
    move-result-wide v2

    .line 135
    goto :goto_1

    .line 136
    :cond_2
    move-wide/from16 v4, p1

    .line 138
    move-wide v2, v4

    .line 139
    :goto_1
    iget-object v4, v0, Landroidx/compose/foundation/text/modifiers/h$a;->b:Landroidx/compose/foundation/text/modifiers/h;

    .line 141
    invoke-static {v4}, Landroidx/compose/foundation/text/modifiers/h;->a(Landroidx/compose/foundation/text/modifiers/h;)Landroidx/compose/ui/unit/x;

    .line 144
    move-result-object v5

    .line 145
    invoke-static {v5}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 148
    invoke-static {v4, v2, v3, v5}, Landroidx/compose/foundation/text/modifiers/h;->d(Landroidx/compose/foundation/text/modifiers/h;JLandroidx/compose/ui/unit/x;)Landroidx/compose/ui/text/g0;

    .line 151
    move-result-object v4

    .line 152
    iget-object v5, v0, Landroidx/compose/foundation/text/modifiers/h$a;->b:Landroidx/compose/foundation/text/modifiers/h;

    .line 154
    invoke-static {v5}, Landroidx/compose/foundation/text/modifiers/h;->a(Landroidx/compose/foundation/text/modifiers/h;)Landroidx/compose/ui/unit/x;

    .line 157
    move-result-object v6

    .line 158
    invoke-static {v6}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 161
    invoke-static {v5, v6, v2, v3, v4}, Landroidx/compose/foundation/text/modifiers/h;->f(Landroidx/compose/foundation/text/modifiers/h;Landroidx/compose/ui/unit/x;JLandroidx/compose/ui/text/g0;)Landroidx/compose/ui/text/m4;

    .line 164
    move-result-object v2

    .line 165
    iput-object v2, v0, Landroidx/compose/foundation/text/modifiers/h$a;->a:Landroidx/compose/ui/text/m4;

    .line 167
    iget-object v3, v0, Landroidx/compose/foundation/text/modifiers/h$a;->b:Landroidx/compose/foundation/text/modifiers/h;

    .line 169
    invoke-static {v3, v1}, Landroidx/compose/foundation/text/modifiers/h;->e(Landroidx/compose/foundation/text/modifiers/h;Landroidx/compose/ui/text/v4;)V

    .line 172
    return-object v2
.end method

.method public a()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/modifiers/h$a;->b:Landroidx/compose/foundation/text/modifiers/h;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/text/modifiers/h;->h()Landroidx/compose/ui/unit/e;

    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 10
    invoke-interface {v0}, Landroidx/compose/ui/unit/e;->a()F

    .line 13
    move-result v0

    .line 14
    return v0
.end method

.method public final i()Landroidx/compose/ui/text/m4;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/modifiers/h$a;->a:Landroidx/compose/ui/text/m4;

    .line 3
    return-object v0
.end method

.method public s0()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/modifiers/h$a;->b:Landroidx/compose/foundation/text/modifiers/h;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/text/modifiers/h;->h()Landroidx/compose/ui/unit/e;

    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 10
    invoke-interface {v0}, Landroidx/compose/ui/unit/o;->s0()F

    .line 13
    move-result v0

    .line 14
    return v0
.end method

.method public s8(J)F
    .locals 4

    .prologue
    .line 1
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/a0;->p(J)Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_2

    .line 7
    iget-object v0, p0, Landroidx/compose/foundation/text/modifiers/h$a;->b:Landroidx/compose/foundation/text/modifiers/h;

    .line 9
    invoke-static {v0}, Landroidx/compose/foundation/text/modifiers/h;->c(Landroidx/compose/foundation/text/modifiers/h;)Landroidx/compose/ui/text/v4;

    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Landroidx/compose/ui/text/v4;->x()J

    .line 16
    move-result-wide v0

    .line 17
    invoke-static {v0, v1}, Landroidx/compose/ui/unit/a0;->p(J)Z

    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_1

    .line 23
    iget-object v0, p0, Landroidx/compose/foundation/text/modifiers/h$a;->b:Landroidx/compose/foundation/text/modifiers/h;

    .line 25
    invoke-static {v0}, Landroidx/compose/foundation/text/modifiers/h;->c(Landroidx/compose/foundation/text/modifiers/h;)Landroidx/compose/ui/text/v4;

    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0}, Landroidx/compose/ui/text/v4;->x()J

    .line 32
    move-result-wide v0

    .line 33
    sget-object v2, Landroidx/compose/ui/unit/a0;->b:Landroidx/compose/ui/unit/a0$a;

    .line 35
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 38
    invoke-static {}, Landroidx/compose/ui/unit/a0;->b()J

    .line 41
    move-result-wide v2

    .line 42
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/ui/unit/a0;->j(JJ)Z

    .line 45
    move-result v0

    .line 46
    if-nez v0, :cond_0

    .line 48
    iget-object v0, p0, Landroidx/compose/foundation/text/modifiers/h$a;->b:Landroidx/compose/foundation/text/modifiers/h;

    .line 50
    invoke-static {v0}, Landroidx/compose/foundation/text/modifiers/h;->c(Landroidx/compose/foundation/text/modifiers/h;)Landroidx/compose/ui/text/v4;

    .line 53
    move-result-object v0

    .line 54
    invoke-virtual {v0}, Landroidx/compose/ui/text/v4;->x()J

    .line 57
    move-result-wide v0

    .line 58
    invoke-virtual {p0, v0, v1}, Landroidx/compose/foundation/text/modifiers/h$a;->s8(J)F

    .line 61
    move-result v0

    .line 62
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/a0;->n(J)F

    .line 65
    move-result p1

    .line 66
    mul-float/2addr p1, v0

    .line 67
    return p1

    .line 68
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 70
    const-string p2, "InternalAutoSize -> toPx(): Cannot convert Em to Px when style.fontSize is not set. Please specify a font size."

    .line 72
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 75
    throw p1

    .line 76
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 78
    const-string p2, "InternalAutoSize -> toPx(): Cannot convert Em to Px when style.fontSize is Em\nDeclare the composable\'s style.fontSize with Sp units instead."

    .line 80
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 83
    throw p1

    .line 84
    :cond_2
    invoke-interface {p0, p1, p2}, Landroidx/compose/ui/unit/o;->H(J)F

    .line 87
    move-result p1

    .line 88
    invoke-virtual {p0}, Landroidx/compose/foundation/text/modifiers/h$a;->a()F

    .line 91
    move-result p2

    .line 92
    mul-float/2addr p2, p1

    .line 93
    return p2
.end method
