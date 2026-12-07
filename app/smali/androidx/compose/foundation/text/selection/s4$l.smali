.class public final Landroidx/compose/foundation/text/selection/s4$l;
.super Ljava/lang/Object;
.source "TextFieldSelectionManager.kt"

# interfaces
.implements Landroidx/compose/foundation/text/r6;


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
        "\u00001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0002\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u000f\u0010\t\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\t\u0010\u0004J\u001f\u0010\r\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000c\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0005H\u0016\u00a2\u0006\u0004\u0008\u0010\u0010\u0008J\u000f\u0010\u0011\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0011\u0010\u0004J\u000f\u0010\u0012\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0012\u0010\u0004R\u0016\u0010\u0015\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0007\u0010\u0014R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0010\u0010\u0017R\u0016\u0010\u001a\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\r\u0010\u0019\u00a8\u0006\u001b"
    }
    d2 = {
        "androidx/compose/foundation/text/selection/s4$l",
        "Landroidx/compose/foundation/text/r6;",
        "",
        "e",
        "()V",
        "Lo0/g;",
        "point",
        "a",
        "(J)V",
        "d",
        "startPoint",
        "Landroidx/compose/foundation/text/selection/c1;",
        "selectionAdjustment",
        "c",
        "(JLandroidx/compose/foundation/text/selection/c1;)V",
        "delta",
        "b",
        "onStop",
        "onCancel",
        "",
        "Z",
        "isLongPressSelectionOnly",
        "Landroidx/compose/ui/text/t4;",
        "Landroidx/compose/ui/text/t4;",
        "runningSelection",
        "Landroidx/compose/foundation/text/selection/c1;",
        "selectionAdjustmentMode",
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

.field private c:Landroidx/compose/foundation/text/selection/c1;

.field final synthetic d:Landroidx/compose/foundation/text/selection/s4;


# direct methods
.method constructor <init>(Landroidx/compose/foundation/text/selection/s4;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/selection/s4$l;->d:Landroidx/compose/foundation/text/selection/s4;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    const/4 p1, 0x1

    .line 7
    iput-boolean p1, p0, Landroidx/compose/foundation/text/selection/s4$l;->a:Z

    .line 9
    sget-object p1, Landroidx/compose/foundation/text/selection/c1;->a:Landroidx/compose/foundation/text/selection/c1$a;

    .line 11
    invoke-virtual {p1}, Landroidx/compose/foundation/text/selection/c1$a;->m()Landroidx/compose/foundation/text/selection/c1;

    .line 14
    move-result-object p1

    .line 15
    iput-object p1, p0, Landroidx/compose/foundation/text/selection/s4$l;->c:Landroidx/compose/foundation/text/selection/c1;

    .line 17
    return-void
.end method

.method private final e()V
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4$l;->d:Landroidx/compose/foundation/text/selection/s4;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, v1}, Landroidx/compose/foundation/text/selection/s4;->q(Landroidx/compose/foundation/text/selection/s4;Landroidx/compose/foundation/text/m4;)V

    .line 7
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4$l;->d:Landroidx/compose/foundation/text/selection/s4;

    .line 9
    invoke-static {v0, v1}, Landroidx/compose/foundation/text/selection/s4;->m(Landroidx/compose/foundation/text/selection/s4;Lo0/g;)V

    .line 12
    sget-object v0, Landroidx/compose/foundation/text/selection/c1;->a:Landroidx/compose/foundation/text/selection/c1$a;

    .line 14
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/c1$a;->m()Landroidx/compose/foundation/text/selection/c1;

    .line 17
    move-result-object v0

    .line 18
    iput-object v0, p0, Landroidx/compose/foundation/text/selection/s4$l;->c:Landroidx/compose/foundation/text/selection/c1;

    .line 20
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4$l;->d:Landroidx/compose/foundation/text/selection/s4;

    .line 22
    const/4 v2, 0x1

    .line 23
    invoke-static {v0, v2}, Landroidx/compose/foundation/text/selection/s4;->t(Landroidx/compose/foundation/text/selection/s4;Z)V

    .line 26
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4$l;->b:Landroidx/compose/ui/text/t4;

    .line 28
    if-eqz v0, :cond_0

    .line 30
    invoke-virtual {v0}, Landroidx/compose/ui/text/t4;->r()J

    .line 33
    move-result-wide v3

    .line 34
    :goto_0
    invoke-static {v3, v4}, Landroidx/compose/ui/text/t4;->h(J)Z

    .line 37
    move-result v0

    .line 38
    goto :goto_1

    .line 39
    :cond_0
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4$l;->d:Landroidx/compose/foundation/text/selection/s4;

    .line 41
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/s4;->v0()Landroidx/compose/ui/text/input/y0;

    .line 44
    move-result-object v0

    .line 45
    invoke-virtual {v0}, Landroidx/compose/ui/text/input/y0;->l()J

    .line 48
    move-result-wide v3

    .line 49
    goto :goto_0

    .line 50
    :goto_1
    iget-object v3, p0, Landroidx/compose/foundation/text/selection/s4$l;->d:Landroidx/compose/foundation/text/selection/s4;

    .line 52
    if-eqz v0, :cond_1

    .line 54
    sget-object v4, Landroidx/compose/foundation/text/n4;->Cursor:Landroidx/compose/foundation/text/n4;

    .line 56
    goto :goto_2

    .line 57
    :cond_1
    sget-object v4, Landroidx/compose/foundation/text/n4;->Selection:Landroidx/compose/foundation/text/n4;

    .line 59
    :goto_2
    invoke-static {v3, v4}, Landroidx/compose/foundation/text/selection/s4;->r(Landroidx/compose/foundation/text/selection/s4;Landroidx/compose/foundation/text/n4;)V

    .line 62
    iget-object v3, p0, Landroidx/compose/foundation/text/selection/s4$l;->d:Landroidx/compose/foundation/text/selection/s4;

    .line 64
    invoke-virtual {v3}, Landroidx/compose/foundation/text/selection/s4;->l0()Landroidx/compose/foundation/text/s5;

    .line 67
    move-result-object v3

    .line 68
    const/4 v4, 0x0

    .line 69
    if-eqz v3, :cond_3

    .line 71
    if-nez v0, :cond_2

    .line 73
    iget-object v5, p0, Landroidx/compose/foundation/text/selection/s4$l;->d:Landroidx/compose/foundation/text/selection/s4;

    .line 75
    invoke-static {v5, v2}, Landroidx/compose/foundation/text/selection/f5;->s(Landroidx/compose/foundation/text/selection/s4;Z)Z

    .line 78
    move-result v5

    .line 79
    if-eqz v5, :cond_2

    .line 81
    move v5, v2

    .line 82
    goto :goto_3

    .line 83
    :cond_2
    move v5, v4

    .line 84
    :goto_3
    invoke-virtual {v3, v5}, Landroidx/compose/foundation/text/s5;->Y(Z)V

    .line 87
    :cond_3
    iget-object v3, p0, Landroidx/compose/foundation/text/selection/s4$l;->d:Landroidx/compose/foundation/text/selection/s4;

    .line 89
    invoke-virtual {v3}, Landroidx/compose/foundation/text/selection/s4;->l0()Landroidx/compose/foundation/text/s5;

    .line 92
    move-result-object v3

    .line 93
    if-eqz v3, :cond_5

    .line 95
    if-nez v0, :cond_4

    .line 97
    iget-object v5, p0, Landroidx/compose/foundation/text/selection/s4$l;->d:Landroidx/compose/foundation/text/selection/s4;

    .line 99
    invoke-static {v5, v4}, Landroidx/compose/foundation/text/selection/f5;->s(Landroidx/compose/foundation/text/selection/s4;Z)Z

    .line 102
    move-result v5

    .line 103
    if-eqz v5, :cond_4

    .line 105
    move v5, v2

    .line 106
    goto :goto_4

    .line 107
    :cond_4
    move v5, v4

    .line 108
    :goto_4
    invoke-virtual {v3, v5}, Landroidx/compose/foundation/text/s5;->X(Z)V

    .line 111
    :cond_5
    iget-object v3, p0, Landroidx/compose/foundation/text/selection/s4$l;->d:Landroidx/compose/foundation/text/selection/s4;

    .line 113
    invoke-virtual {v3}, Landroidx/compose/foundation/text/selection/s4;->l0()Landroidx/compose/foundation/text/s5;

    .line 116
    move-result-object v3

    .line 117
    if-eqz v3, :cond_7

    .line 119
    if-eqz v0, :cond_6

    .line 121
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4$l;->d:Landroidx/compose/foundation/text/selection/s4;

    .line 123
    invoke-static {v0, v2}, Landroidx/compose/foundation/text/selection/f5;->s(Landroidx/compose/foundation/text/selection/s4;Z)Z

    .line 126
    move-result v0

    .line 127
    if-eqz v0, :cond_6

    .line 129
    goto :goto_5

    .line 130
    :cond_6
    move v2, v4

    .line 131
    :goto_5
    invoke-virtual {v3, v2}, Landroidx/compose/foundation/text/s5;->V(Z)V

    .line 134
    :cond_7
    iget-boolean v0, p0, Landroidx/compose/foundation/text/selection/s4$l;->a:Z

    .line 136
    if-eqz v0, :cond_8

    .line 138
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4$l;->d:Landroidx/compose/foundation/text/selection/s4;

    .line 140
    invoke-static {v0}, Landroidx/compose/foundation/text/selection/s4;->h(Landroidx/compose/foundation/text/selection/s4;)Landroidx/compose/ui/text/t4;

    .line 143
    move-result-object v2

    .line 144
    invoke-static {v0, v2}, Landroidx/compose/foundation/text/selection/s4;->l(Landroidx/compose/foundation/text/selection/s4;Landroidx/compose/ui/text/t4;)V

    .line 147
    :cond_8
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4$l;->d:Landroidx/compose/foundation/text/selection/s4;

    .line 149
    invoke-static {v0, v1}, Landroidx/compose/foundation/text/selection/s4;->o(Landroidx/compose/foundation/text/selection/s4;Landroidx/compose/ui/text/t4;)V

    .line 152
    return-void
.end method


# virtual methods
.method public a(J)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public b(J)V
    .locals 10

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4$l;->d:Landroidx/compose/foundation/text/selection/s4;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/s4;->Y()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_6

    .line 9
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4$l;->d:Landroidx/compose/foundation/text/selection/s4;

    .line 11
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/s4;->v0()Landroidx/compose/ui/text/input/y0;

    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Landroidx/compose/ui/text/input/y0;->m()Ljava/lang/String;

    .line 18
    move-result-object v0

    .line 19
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_0

    .line 25
    return-void

    .line 26
    :cond_0
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4$l;->d:Landroidx/compose/foundation/text/selection/s4;

    .line 28
    invoke-static {v0}, Landroidx/compose/foundation/text/selection/s4;->i(Landroidx/compose/foundation/text/selection/s4;)J

    .line 31
    move-result-wide v1

    .line 32
    invoke-static {v1, v2, p1, p2}, Lo0/g;->w(JJ)J

    .line 35
    move-result-wide p1

    .line 36
    invoke-static {v0, p1, p2}, Landroidx/compose/foundation/text/selection/s4;->p(Landroidx/compose/foundation/text/selection/s4;J)V

    .line 39
    iget-object p1, p0, Landroidx/compose/foundation/text/selection/s4$l;->d:Landroidx/compose/foundation/text/selection/s4;

    .line 41
    invoke-virtual {p1}, Landroidx/compose/foundation/text/selection/s4;->l0()Landroidx/compose/foundation/text/s5;

    .line 44
    move-result-object p1

    .line 45
    const/4 p2, 0x0

    .line 46
    if-eqz p1, :cond_5

    .line 48
    invoke-virtual {p1}, Landroidx/compose/foundation/text/s5;->n()Landroidx/compose/foundation/text/r8;

    .line 51
    move-result-object v0

    .line 52
    if-eqz v0, :cond_5

    .line 54
    iget-object p1, p0, Landroidx/compose/foundation/text/selection/s4$l;->d:Landroidx/compose/foundation/text/selection/s4;

    .line 56
    invoke-static {p1}, Landroidx/compose/foundation/text/selection/s4;->g(Landroidx/compose/foundation/text/selection/s4;)J

    .line 59
    move-result-wide v1

    .line 60
    invoke-static {p1}, Landroidx/compose/foundation/text/selection/s4;->i(Landroidx/compose/foundation/text/selection/s4;)J

    .line 63
    move-result-wide v3

    .line 64
    invoke-static {v1, v2, v3, v4}, Lo0/g;->w(JJ)J

    .line 67
    move-result-wide v1

    .line 68
    invoke-static {v1, v2}, Lo0/g;->d(J)Lo0/g;

    .line 71
    move-result-object v1

    .line 72
    invoke-static {p1, v1}, Landroidx/compose/foundation/text/selection/s4;->m(Landroidx/compose/foundation/text/selection/s4;Lo0/g;)V

    .line 75
    invoke-static {p1}, Landroidx/compose/foundation/text/selection/s4;->h(Landroidx/compose/foundation/text/selection/s4;)Landroidx/compose/ui/text/t4;

    .line 78
    move-result-object v1

    .line 79
    if-nez v1, :cond_2

    .line 81
    invoke-virtual {p1}, Landroidx/compose/foundation/text/selection/s4;->U()Lo0/g;

    .line 84
    move-result-object v1

    .line 85
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 88
    invoke-virtual {v1}, Lo0/g;->B()J

    .line 91
    move-result-wide v1

    .line 92
    invoke-virtual {v0, v1, v2}, Landroidx/compose/foundation/text/r8;->j(J)Z

    .line 95
    move-result v1

    .line 96
    if-nez v1, :cond_2

    .line 98
    invoke-virtual {p1}, Landroidx/compose/foundation/text/selection/s4;->h0()Landroidx/compose/ui/text/input/m0;

    .line 101
    move-result-object v6

    .line 102
    invoke-static {p1}, Landroidx/compose/foundation/text/selection/s4;->g(Landroidx/compose/foundation/text/selection/s4;)J

    .line 105
    move-result-wide v1

    .line 106
    const/4 v4, 0x2

    .line 107
    const/4 v5, 0x0

    .line 108
    const/4 v3, 0x0

    .line 109
    invoke-static/range {v0 .. v5}, Landroidx/compose/foundation/text/r8;->h(Landroidx/compose/foundation/text/r8;JZILjava/lang/Object;)I

    .line 112
    move-result v1

    .line 113
    invoke-interface {v6, v1}, Landroidx/compose/ui/text/input/m0;->a(I)I

    .line 116
    move-result v6

    .line 117
    invoke-virtual {p1}, Landroidx/compose/foundation/text/selection/s4;->h0()Landroidx/compose/ui/text/input/m0;

    .line 120
    move-result-object v7

    .line 121
    invoke-virtual {p1}, Landroidx/compose/foundation/text/selection/s4;->U()Lo0/g;

    .line 124
    move-result-object v1

    .line 125
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 128
    invoke-virtual {v1}, Lo0/g;->B()J

    .line 131
    move-result-wide v1

    .line 132
    invoke-static/range {v0 .. v5}, Landroidx/compose/foundation/text/r8;->h(Landroidx/compose/foundation/text/r8;JZILjava/lang/Object;)I

    .line 135
    move-result v0

    .line 136
    invoke-interface {v7, v0}, Landroidx/compose/ui/text/input/m0;->a(I)I

    .line 139
    move-result v0

    .line 140
    if-ne v6, v0, :cond_1

    .line 142
    sget-object v0, Landroidx/compose/foundation/text/selection/c1;->a:Landroidx/compose/foundation/text/selection/c1$a;

    .line 144
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/c1$a;->m()Landroidx/compose/foundation/text/selection/c1;

    .line 147
    move-result-object v0

    .line 148
    :goto_0
    move-object v7, v0

    .line 149
    goto :goto_1

    .line 150
    :cond_1
    sget-object v0, Landroidx/compose/foundation/text/selection/c1;->a:Landroidx/compose/foundation/text/selection/c1$a;

    .line 152
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/c1$a;->o()Landroidx/compose/foundation/text/selection/c1;

    .line 155
    move-result-object v0

    .line 156
    goto :goto_0

    .line 157
    :goto_1
    invoke-virtual {p1}, Landroidx/compose/foundation/text/selection/s4;->v0()Landroidx/compose/ui/text/input/y0;

    .line 160
    move-result-object v2

    .line 161
    invoke-virtual {p1}, Landroidx/compose/foundation/text/selection/s4;->U()Lo0/g;

    .line 164
    move-result-object v0

    .line 165
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 168
    invoke-virtual {v0}, Lo0/g;->B()J

    .line 171
    move-result-wide v3

    .line 172
    sget-object v0, Lq0/b;->b:Lq0/b$a;

    .line 174
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 177
    sget-object v0, Lq0/d;->a:Lq0/d;

    .line 179
    invoke-virtual {v0}, Lq0/d;->j()I

    .line 182
    move-result v0

    .line 183
    invoke-static {v0}, Lq0/b;->a(I)Lq0/b;

    .line 186
    move-result-object v9

    .line 187
    const/4 v5, 0x0

    .line 188
    const/4 v6, 0x0

    .line 189
    const/4 v8, 0x1

    .line 190
    move-object v1, p1

    .line 191
    invoke-static/range {v1 .. v9}, Landroidx/compose/foundation/text/selection/s4;->u(Landroidx/compose/foundation/text/selection/s4;Landroidx/compose/ui/text/input/y0;JZZLandroidx/compose/foundation/text/selection/c1;ZLq0/b;)J

    .line 194
    move-result-wide v2

    .line 195
    goto :goto_3

    .line 196
    :cond_2
    move-object v1, p1

    .line 197
    invoke-static {v1}, Landroidx/compose/foundation/text/selection/s4;->h(Landroidx/compose/foundation/text/selection/s4;)Landroidx/compose/ui/text/t4;

    .line 200
    move-result-object p1

    .line 201
    if-eqz p1, :cond_3

    .line 203
    invoke-virtual {p1}, Landroidx/compose/ui/text/t4;->r()J

    .line 206
    move-result-wide v2

    .line 207
    const/16 p1, 0x20

    .line 209
    shr-long/2addr v2, p1

    .line 210
    long-to-int p1, v2

    .line 211
    goto :goto_2

    .line 212
    :cond_3
    invoke-static {v1}, Landroidx/compose/foundation/text/selection/s4;->g(Landroidx/compose/foundation/text/selection/s4;)J

    .line 215
    move-result-wide v2

    .line 216
    invoke-virtual {v0, v2, v3, p2}, Landroidx/compose/foundation/text/r8;->g(JZ)I

    .line 219
    move-result p1

    .line 220
    :goto_2
    invoke-virtual {v1}, Landroidx/compose/foundation/text/selection/s4;->U()Lo0/g;

    .line 223
    move-result-object v2

    .line 224
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 227
    invoke-virtual {v2}, Lo0/g;->B()J

    .line 230
    move-result-wide v2

    .line 231
    invoke-virtual {v0, v2, v3, p2}, Landroidx/compose/foundation/text/r8;->g(JZ)I

    .line 234
    move-result v0

    .line 235
    invoke-static {v1}, Landroidx/compose/foundation/text/selection/s4;->h(Landroidx/compose/foundation/text/selection/s4;)Landroidx/compose/ui/text/t4;

    .line 238
    move-result-object v2

    .line 239
    if-nez v2, :cond_4

    .line 241
    if-ne p1, v0, :cond_4

    .line 243
    goto :goto_4

    .line 244
    :cond_4
    invoke-virtual {v1}, Landroidx/compose/foundation/text/selection/s4;->v0()Landroidx/compose/ui/text/input/y0;

    .line 247
    move-result-object v2

    .line 248
    invoke-virtual {v1}, Landroidx/compose/foundation/text/selection/s4;->U()Lo0/g;

    .line 251
    move-result-object p1

    .line 252
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 255
    invoke-virtual {p1}, Lo0/g;->B()J

    .line 258
    move-result-wide v3

    .line 259
    iget-object v7, p0, Landroidx/compose/foundation/text/selection/s4$l;->c:Landroidx/compose/foundation/text/selection/c1;

    .line 261
    sget-object p1, Lq0/b;->b:Lq0/b$a;

    .line 263
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 266
    sget-object p1, Lq0/d;->a:Lq0/d;

    .line 268
    invoke-virtual {p1}, Lq0/d;->j()I

    .line 271
    move-result p1

    .line 272
    invoke-static {p1}, Lq0/b;->a(I)Lq0/b;

    .line 275
    move-result-object v9

    .line 276
    const/4 v5, 0x0

    .line 277
    const/4 v6, 0x0

    .line 278
    const/4 v8, 0x1

    .line 279
    invoke-static/range {v1 .. v9}, Landroidx/compose/foundation/text/selection/s4;->u(Landroidx/compose/foundation/text/selection/s4;Landroidx/compose/ui/text/input/y0;JZZLandroidx/compose/foundation/text/selection/c1;ZLq0/b;)J

    .line 282
    move-result-wide v2

    .line 283
    :goto_3
    invoke-static {v2, v3}, Landroidx/compose/ui/text/t4;->b(J)Landroidx/compose/ui/text/t4;

    .line 286
    move-result-object p1

    .line 287
    iput-object p1, p0, Landroidx/compose/foundation/text/selection/s4$l;->b:Landroidx/compose/ui/text/t4;

    .line 289
    invoke-static {v1}, Landroidx/compose/foundation/text/selection/s4;->h(Landroidx/compose/foundation/text/selection/s4;)Landroidx/compose/ui/text/t4;

    .line 292
    move-result-object p1

    .line 293
    invoke-static {v2, v3, p1}, Landroidx/compose/ui/text/t4;->f(JLjava/lang/Object;)Z

    .line 296
    move-result p1

    .line 297
    if-nez p1, :cond_5

    .line 299
    iput-boolean p2, p0, Landroidx/compose/foundation/text/selection/s4$l;->a:Z

    .line 301
    :cond_5
    iget-object p1, p0, Landroidx/compose/foundation/text/selection/s4$l;->d:Landroidx/compose/foundation/text/selection/s4;

    .line 303
    invoke-static {p1, p2}, Landroidx/compose/foundation/text/selection/s4;->t(Landroidx/compose/foundation/text/selection/s4;Z)V

    .line 306
    :cond_6
    :goto_4
    return-void
.end method

.method public c(JLandroidx/compose/foundation/text/selection/c1;)V
    .locals 11

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4$l;->d:Landroidx/compose/foundation/text/selection/s4;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/s4;->Y()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_5

    .line 9
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4$l;->d:Landroidx/compose/foundation/text/selection/s4;

    .line 11
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/s4;->W()Landroidx/compose/foundation/text/m4;

    .line 14
    move-result-object v0

    .line 15
    if-eqz v0, :cond_0

    .line 17
    goto/16 :goto_1

    .line 19
    :cond_0
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4$l;->d:Landroidx/compose/foundation/text/selection/s4;

    .line 21
    sget-object v1, Landroidx/compose/foundation/text/m4;->SelectionEnd:Landroidx/compose/foundation/text/m4;

    .line 23
    invoke-static {v0, v1}, Landroidx/compose/foundation/text/selection/s4;->q(Landroidx/compose/foundation/text/selection/s4;Landroidx/compose/foundation/text/m4;)V

    .line 26
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4$l;->d:Landroidx/compose/foundation/text/selection/s4;

    .line 28
    const/4 v1, -0x1

    .line 29
    invoke-static {v0, v1}, Landroidx/compose/foundation/text/selection/s4;->s(Landroidx/compose/foundation/text/selection/s4;I)V

    .line 32
    const/4 v0, 0x1

    .line 33
    iput-boolean v0, p0, Landroidx/compose/foundation/text/selection/s4$l;->a:Z

    .line 35
    iput-object p3, p0, Landroidx/compose/foundation/text/selection/s4$l;->c:Landroidx/compose/foundation/text/selection/c1;

    .line 37
    iget-object p3, p0, Landroidx/compose/foundation/text/selection/s4$l;->d:Landroidx/compose/foundation/text/selection/s4;

    .line 39
    invoke-virtual {p3}, Landroidx/compose/foundation/text/selection/s4;->y0()V

    .line 42
    iget-object p3, p0, Landroidx/compose/foundation/text/selection/s4$l;->d:Landroidx/compose/foundation/text/selection/s4;

    .line 44
    invoke-virtual {p3}, Landroidx/compose/foundation/text/selection/s4;->l0()Landroidx/compose/foundation/text/s5;

    .line 47
    move-result-object p3

    .line 48
    const/4 v1, 0x0

    .line 49
    if-eqz p3, :cond_2

    .line 51
    invoke-virtual {p3}, Landroidx/compose/foundation/text/s5;->n()Landroidx/compose/foundation/text/r8;

    .line 54
    move-result-object p3

    .line 55
    if-eqz p3, :cond_2

    .line 57
    invoke-virtual {p3, p1, p2}, Landroidx/compose/foundation/text/r8;->j(J)Z

    .line 60
    move-result p3

    .line 61
    if-ne p3, v0, :cond_2

    .line 63
    iget-object p3, p0, Landroidx/compose/foundation/text/selection/s4$l;->d:Landroidx/compose/foundation/text/selection/s4;

    .line 65
    invoke-virtual {p3}, Landroidx/compose/foundation/text/selection/s4;->v0()Landroidx/compose/ui/text/input/y0;

    .line 68
    move-result-object p3

    .line 69
    invoke-virtual {p3}, Landroidx/compose/ui/text/input/y0;->m()Ljava/lang/String;

    .line 72
    move-result-object p3

    .line 73
    invoke-interface {p3}, Ljava/lang/CharSequence;->length()I

    .line 76
    move-result p3

    .line 77
    if-nez p3, :cond_1

    .line 79
    return-void

    .line 80
    :cond_1
    iget-object p3, p0, Landroidx/compose/foundation/text/selection/s4$l;->d:Landroidx/compose/foundation/text/selection/s4;

    .line 82
    invoke-virtual {p3, v1}, Landroidx/compose/foundation/text/selection/s4;->M(Z)V

    .line 85
    iget-object v2, p0, Landroidx/compose/foundation/text/selection/s4$l;->d:Landroidx/compose/foundation/text/selection/s4;

    .line 87
    invoke-virtual {v2}, Landroidx/compose/foundation/text/selection/s4;->v0()Landroidx/compose/ui/text/input/y0;

    .line 90
    move-result-object v3

    .line 91
    sget-object p3, Landroidx/compose/ui/text/t4;->b:Landroidx/compose/ui/text/t4$a;

    .line 93
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 96
    invoke-static {}, Landroidx/compose/ui/text/t4;->a()J

    .line 99
    move-result-wide v5

    .line 100
    const/4 v8, 0x5

    .line 101
    const/4 v9, 0x0

    .line 102
    const/4 v4, 0x0

    .line 103
    const/4 v7, 0x0

    .line 104
    invoke-static/range {v3 .. v9}, Landroidx/compose/ui/text/input/y0;->h(Landroidx/compose/ui/text/input/y0;Landroidx/compose/ui/text/f;JLandroidx/compose/ui/text/t4;ILjava/lang/Object;)Landroidx/compose/ui/text/input/y0;

    .line 107
    move-result-object v3

    .line 108
    iget-object v8, p0, Landroidx/compose/foundation/text/selection/s4$l;->c:Landroidx/compose/foundation/text/selection/c1;

    .line 110
    sget-object p3, Lq0/b;->b:Lq0/b$a;

    .line 112
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 115
    sget-object p3, Lq0/d;->a:Lq0/d;

    .line 117
    invoke-virtual {p3}, Lq0/d;->f()I

    .line 120
    move-result p3

    .line 121
    invoke-static {p3}, Lq0/b;->a(I)Lq0/b;

    .line 124
    move-result-object v10

    .line 125
    const/4 v6, 0x1

    .line 126
    const/4 v7, 0x0

    .line 127
    const/4 v9, 0x1

    .line 128
    move-wide v4, p1

    .line 129
    invoke-static/range {v2 .. v10}, Landroidx/compose/foundation/text/selection/s4;->u(Landroidx/compose/foundation/text/selection/s4;Landroidx/compose/ui/text/input/y0;JZZLandroidx/compose/foundation/text/selection/c1;ZLq0/b;)J

    .line 132
    move-result-wide p1

    .line 133
    move-wide v3, v4

    .line 134
    iget-object p3, p0, Landroidx/compose/foundation/text/selection/s4$l;->d:Landroidx/compose/foundation/text/selection/s4;

    .line 136
    invoke-static {p1, p2}, Landroidx/compose/ui/text/t4;->b(J)Landroidx/compose/ui/text/t4;

    .line 139
    move-result-object v0

    .line 140
    invoke-static {p3, v0}, Landroidx/compose/foundation/text/selection/s4;->o(Landroidx/compose/foundation/text/selection/s4;Landroidx/compose/ui/text/t4;)V

    .line 143
    invoke-static {p1, p2}, Landroidx/compose/ui/text/t4;->b(J)Landroidx/compose/ui/text/t4;

    .line 146
    move-result-object p1

    .line 147
    iput-object p1, p0, Landroidx/compose/foundation/text/selection/s4$l;->b:Landroidx/compose/ui/text/t4;

    .line 149
    goto :goto_0

    .line 150
    :cond_2
    move-wide v3, p1

    .line 151
    iget-object p1, p0, Landroidx/compose/foundation/text/selection/s4$l;->d:Landroidx/compose/foundation/text/selection/s4;

    .line 153
    invoke-virtual {p1}, Landroidx/compose/foundation/text/selection/s4;->l0()Landroidx/compose/foundation/text/s5;

    .line 156
    move-result-object p1

    .line 157
    if-eqz p1, :cond_4

    .line 159
    invoke-virtual {p1}, Landroidx/compose/foundation/text/s5;->n()Landroidx/compose/foundation/text/r8;

    .line 162
    move-result-object v2

    .line 163
    if-eqz v2, :cond_4

    .line 165
    iget-object p1, p0, Landroidx/compose/foundation/text/selection/s4$l;->d:Landroidx/compose/foundation/text/selection/s4;

    .line 167
    const/4 v6, 0x2

    .line 168
    const/4 v7, 0x0

    .line 169
    const/4 v5, 0x0

    .line 170
    invoke-static/range {v2 .. v7}, Landroidx/compose/foundation/text/r8;->h(Landroidx/compose/foundation/text/r8;JZILjava/lang/Object;)I

    .line 173
    move-result p2

    .line 174
    invoke-virtual {p1}, Landroidx/compose/foundation/text/selection/s4;->h0()Landroidx/compose/ui/text/input/m0;

    .line 177
    move-result-object p3

    .line 178
    invoke-interface {p3, p2}, Landroidx/compose/ui/text/input/m0;->a(I)I

    .line 181
    move-result p2

    .line 182
    invoke-virtual {p1}, Landroidx/compose/foundation/text/selection/s4;->v0()Landroidx/compose/ui/text/input/y0;

    .line 185
    move-result-object p3

    .line 186
    invoke-virtual {p3}, Landroidx/compose/ui/text/input/y0;->j()Landroidx/compose/ui/text/f;

    .line 189
    move-result-object p3

    .line 190
    invoke-static {p2, p2}, Landroidx/compose/ui/text/u4;->b(II)J

    .line 193
    move-result-wide v5

    .line 194
    invoke-static {p1, p3, v5, v6}, Landroidx/compose/foundation/text/selection/s4;->d(Landroidx/compose/foundation/text/selection/s4;Landroidx/compose/ui/text/f;J)Landroidx/compose/ui/text/input/y0;

    .line 197
    move-result-object p2

    .line 198
    invoke-virtual {p1, v1}, Landroidx/compose/foundation/text/selection/s4;->M(Z)V

    .line 201
    invoke-virtual {p1}, Landroidx/compose/foundation/text/selection/s4;->c0()Lq0/a;

    .line 204
    move-result-object p3

    .line 205
    if-eqz p3, :cond_3

    .line 207
    sget-object v0, Lq0/b;->b:Lq0/b$a;

    .line 209
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 212
    sget-object v0, Lq0/d;->a:Lq0/d;

    .line 214
    invoke-virtual {v0}, Lq0/d;->f()I

    .line 217
    move-result v0

    .line 218
    invoke-interface {p3, v0}, Lq0/a;->a(I)V

    .line 221
    :cond_3
    invoke-virtual {p1}, Landroidx/compose/foundation/text/selection/s4;->i0()Lkotlin/jvm/functions/Function1;

    .line 224
    move-result-object p3

    .line 225
    invoke-interface {p3, p2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 228
    invoke-virtual {p2}, Landroidx/compose/ui/text/input/y0;->l()J

    .line 231
    move-result-wide p2

    .line 232
    invoke-static {p2, p3}, Landroidx/compose/ui/text/t4;->b(J)Landroidx/compose/ui/text/t4;

    .line 235
    move-result-object p2

    .line 236
    invoke-virtual {p1, p2}, Landroidx/compose/foundation/text/selection/s4;->V0(Landroidx/compose/ui/text/t4;)V

    .line 239
    :cond_4
    iput-boolean v1, p0, Landroidx/compose/foundation/text/selection/s4$l;->a:Z

    .line 241
    :goto_0
    iget-object p1, p0, Landroidx/compose/foundation/text/selection/s4$l;->d:Landroidx/compose/foundation/text/selection/s4;

    .line 243
    sget-object p2, Landroidx/compose/foundation/text/n4;->None:Landroidx/compose/foundation/text/n4;

    .line 245
    invoke-static {p1, p2}, Landroidx/compose/foundation/text/selection/s4;->r(Landroidx/compose/foundation/text/selection/s4;Landroidx/compose/foundation/text/n4;)V

    .line 248
    iget-object p1, p0, Landroidx/compose/foundation/text/selection/s4$l;->d:Landroidx/compose/foundation/text/selection/s4;

    .line 250
    invoke-static {p1, v3, v4}, Landroidx/compose/foundation/text/selection/s4;->n(Landroidx/compose/foundation/text/selection/s4;J)V

    .line 253
    iget-object p1, p0, Landroidx/compose/foundation/text/selection/s4$l;->d:Landroidx/compose/foundation/text/selection/s4;

    .line 255
    invoke-static {p1}, Landroidx/compose/foundation/text/selection/s4;->g(Landroidx/compose/foundation/text/selection/s4;)J

    .line 258
    move-result-wide p2

    .line 259
    invoke-static {p2, p3}, Lo0/g;->d(J)Lo0/g;

    .line 262
    move-result-object p2

    .line 263
    invoke-static {p1, p2}, Landroidx/compose/foundation/text/selection/s4;->m(Landroidx/compose/foundation/text/selection/s4;Lo0/g;)V

    .line 266
    iget-object p1, p0, Landroidx/compose/foundation/text/selection/s4$l;->d:Landroidx/compose/foundation/text/selection/s4;

    .line 268
    sget-object p2, Lo0/g;->b:Lo0/g$a;

    .line 270
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 273
    invoke-static {}, Lo0/g;->c()J

    .line 276
    move-result-wide p2

    .line 277
    invoke-static {p1, p2, p3}, Landroidx/compose/foundation/text/selection/s4;->p(Landroidx/compose/foundation/text/selection/s4;J)V

    .line 280
    :cond_5
    :goto_1
    return-void
.end method

.method public d()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public onCancel()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/text/selection/s4$l;->e()V

    .line 4
    return-void
.end method

.method public onStop()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/text/selection/s4$l;->e()V

    .line 4
    return-void
.end method
