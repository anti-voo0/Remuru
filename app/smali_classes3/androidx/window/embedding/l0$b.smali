.class public final Landroidx/window/embedding/l0$b;
.super Ljava/lang/Object;
.source "EmbeddingBounds.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/window/embedding/l0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\n\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J#\u0010\u0008\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0002\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\'\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u000c\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0001\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0000\u00a2\u0006\u0004\u0008\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\n8\u0006X\u0087\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\n8\u0006X\u0087\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0017\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\n8\u0006X\u0087\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0018\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\n8\u0006X\u0087\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0019\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\n8\u0006X\u0087\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001a\u0010\u0016\u00a8\u0006\u001b"
    }
    d2 = {
        "Landroidx/window/embedding/l0$b;",
        "",
        "<init>",
        "()V",
        "Landroidx/window/core/c;",
        "",
        "dx",
        "dy",
        "a",
        "(Landroidx/window/core/c;II)Landroidx/window/core/c;",
        "Landroidx/window/embedding/l0;",
        "embeddingBounds",
        "parentContainerBounds",
        "Landroidx/window/layout/v;",
        "windowLayoutInfo",
        "b",
        "(Landroidx/window/embedding/l0;Landroidx/window/core/c;Landroidx/window/layout/v;)Landroidx/window/core/c;",
        "Landroidx/window/embedding/k1;",
        "parentContainerInfo",
        "c",
        "(Landroidx/window/embedding/l0;Landroidx/window/embedding/k1;)Landroidx/window/core/c;",
        "BOUNDS_EXPANDED",
        "Landroidx/window/embedding/l0;",
        "BOUNDS_HINGE_TOP",
        "BOUNDS_HINGE_LEFT",
        "BOUNDS_HINGE_BOTTOM",
        "BOUNDS_HINGE_RIGHT",
        "window_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private final a(Landroidx/window/core/c;II)Landroidx/window/core/c;
    .locals 4

    .prologue
    .line 1
    new-instance v0, Landroidx/window/core/c;

    .line 3
    invoke-virtual {p1}, Landroidx/window/core/c;->d()I

    .line 6
    move-result v1

    .line 7
    add-int/2addr v1, p2

    .line 8
    invoke-virtual {p1}, Landroidx/window/core/c;->f()I

    .line 11
    move-result v2

    .line 12
    add-int/2addr v2, p3

    .line 13
    invoke-virtual {p1}, Landroidx/window/core/c;->e()I

    .line 16
    move-result v3

    .line 17
    add-int/2addr v3, p2

    .line 18
    invoke-virtual {p1}, Landroidx/window/core/c;->b()I

    .line 21
    move-result p1

    .line 22
    add-int/2addr p1, p3

    .line 23
    invoke-direct {v0, v1, v2, v3, p1}, Landroidx/window/core/c;-><init>(IIII)V

    .line 26
    return-object v0
.end method


# virtual methods
.method public final b(Landroidx/window/embedding/l0;Landroidx/window/core/c;Landroidx/window/layout/v;)Landroidx/window/core/c;
    .locals 6
    .param p1    # Landroidx/window/embedding/l0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/window/core/c;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/window/layout/v;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "embeddingBounds"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "parentContainerBounds"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const-string v0, "windowLayoutInfo"

    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    invoke-virtual {p1}, Landroidx/window/embedding/l0;->e()Landroidx/window/embedding/l0$c;

    .line 19
    move-result-object v0

    .line 20
    sget-object v1, Landroidx/window/embedding/l0$c;->c:Landroidx/window/embedding/l0$c;

    .line 22
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_0

    .line 28
    invoke-virtual {p1}, Landroidx/window/embedding/l0;->b()Landroidx/window/embedding/l0$c;

    .line 31
    move-result-object v0

    .line 32
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 35
    move-result v0

    .line 36
    if-eqz v0, :cond_0

    .line 38
    sget-object p1, Landroidx/window/core/c;->e:Landroidx/window/core/c$a;

    .line 40
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 43
    invoke-static {}, Landroidx/window/core/c;->a()Landroidx/window/core/c;

    .line 46
    move-result-object p1

    .line 47
    return-object p1

    .line 48
    :cond_0
    invoke-virtual {p1, p3}, Landroidx/window/embedding/l0;->j(Landroidx/window/layout/v;)Z

    .line 51
    move-result v0

    .line 52
    const/high16 v1, 0x3f000000    # 0.5f

    .line 54
    if-eqz v0, :cond_1

    .line 56
    sget-object v0, Landroidx/window/embedding/l0$c;->b:Landroidx/window/embedding/l0$c$b;

    .line 58
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 61
    new-instance v0, Landroidx/window/embedding/l0$c$d;

    .line 63
    invoke-direct {v0, v1}, Landroidx/window/embedding/l0$c$d;-><init>(F)V

    .line 66
    goto :goto_0

    .line 67
    :cond_1
    invoke-virtual {p1}, Landroidx/window/embedding/l0;->e()Landroidx/window/embedding/l0$c;

    .line 70
    move-result-object v0

    .line 71
    :goto_0
    invoke-virtual {p1, p3}, Landroidx/window/embedding/l0;->i(Landroidx/window/layout/v;)Z

    .line 74
    move-result v2

    .line 75
    if-eqz v2, :cond_2

    .line 77
    sget-object v2, Landroidx/window/embedding/l0$c;->b:Landroidx/window/embedding/l0$c$b;

    .line 79
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 82
    new-instance v2, Landroidx/window/embedding/l0$c$d;

    .line 84
    invoke-direct {v2, v1}, Landroidx/window/embedding/l0$c$d;-><init>(F)V

    .line 87
    goto :goto_1

    .line 88
    :cond_2
    invoke-virtual {p1}, Landroidx/window/embedding/l0;->b()Landroidx/window/embedding/l0$c;

    .line 91
    move-result-object v2

    .line 92
    :goto_1
    new-instance v1, Landroidx/window/embedding/l0;

    .line 94
    invoke-virtual {p1}, Landroidx/window/embedding/l0;->a()Landroidx/window/embedding/l0$a;

    .line 97
    move-result-object v3

    .line 98
    invoke-direct {v1, v3, v0, v2}, Landroidx/window/embedding/l0;-><init>(Landroidx/window/embedding/l0$a;Landroidx/window/embedding/l0$c;Landroidx/window/embedding/l0$c;)V

    .line 101
    invoke-virtual {v1, p2, p3}, Landroidx/window/embedding/l0;->f(Landroidx/window/core/c;Landroidx/window/layout/v;)I

    .line 104
    move-result v0

    .line 105
    invoke-virtual {v1, p2, p3}, Landroidx/window/embedding/l0;->c(Landroidx/window/core/c;Landroidx/window/layout/v;)I

    .line 108
    move-result p3

    .line 109
    invoke-virtual {p2}, Landroidx/window/core/c;->g()I

    .line 112
    move-result v1

    .line 113
    invoke-virtual {p2}, Landroidx/window/core/c;->c()I

    .line 116
    move-result p2

    .line 117
    if-ne v0, v1, :cond_3

    .line 119
    if-ne p3, p2, :cond_3

    .line 121
    sget-object p1, Landroidx/window/core/c;->e:Landroidx/window/core/c$a;

    .line 123
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 126
    invoke-static {}, Landroidx/window/core/c;->a()Landroidx/window/core/c;

    .line 129
    move-result-object p1

    .line 130
    return-object p1

    .line 131
    :cond_3
    new-instance v2, Landroidx/window/core/c;

    .line 133
    const/4 v3, 0x0

    .line 134
    invoke-direct {v2, v3, v3, v0, p3}, Landroidx/window/core/c;-><init>(IIII)V

    .line 137
    invoke-virtual {p1}, Landroidx/window/embedding/l0;->a()Landroidx/window/embedding/l0$a;

    .line 140
    move-result-object v4

    .line 141
    sget-object v5, Landroidx/window/embedding/l0$a;->d:Landroidx/window/embedding/l0$a;

    .line 143
    invoke-static {v4, v5}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 146
    move-result v5

    .line 147
    if-eqz v5, :cond_4

    .line 149
    sget-object p1, Landroidx/window/embedding/l0;->d:Landroidx/window/embedding/l0$b;

    .line 151
    sub-int/2addr v1, v0

    .line 152
    div-int/lit8 v1, v1, 0x2

    .line 154
    invoke-direct {p1, v2, v1, v3}, Landroidx/window/embedding/l0$b;->a(Landroidx/window/core/c;II)Landroidx/window/core/c;

    .line 157
    move-result-object p1

    .line 158
    return-object p1

    .line 159
    :cond_4
    sget-object v5, Landroidx/window/embedding/l0$a;->c:Landroidx/window/embedding/l0$a;

    .line 161
    invoke-static {v4, v5}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 164
    move-result v5

    .line 165
    if-eqz v5, :cond_5

    .line 167
    sget-object p1, Landroidx/window/embedding/l0;->d:Landroidx/window/embedding/l0$b;

    .line 169
    sub-int/2addr p2, p3

    .line 170
    div-int/lit8 p2, p2, 0x2

    .line 172
    invoke-direct {p1, v2, v3, p2}, Landroidx/window/embedding/l0$b;->a(Landroidx/window/core/c;II)Landroidx/window/core/c;

    .line 175
    move-result-object p1

    .line 176
    return-object p1

    .line 177
    :cond_5
    sget-object v3, Landroidx/window/embedding/l0$a;->f:Landroidx/window/embedding/l0$a;

    .line 179
    invoke-static {v4, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 182
    move-result v3

    .line 183
    if-eqz v3, :cond_6

    .line 185
    sget-object p1, Landroidx/window/embedding/l0;->d:Landroidx/window/embedding/l0$b;

    .line 187
    sub-int/2addr v1, v0

    .line 188
    div-int/lit8 v1, v1, 0x2

    .line 190
    sub-int/2addr p2, p3

    .line 191
    invoke-direct {p1, v2, v1, p2}, Landroidx/window/embedding/l0$b;->a(Landroidx/window/core/c;II)Landroidx/window/core/c;

    .line 194
    move-result-object p1

    .line 195
    return-object p1

    .line 196
    :cond_6
    sget-object v3, Landroidx/window/embedding/l0$a;->e:Landroidx/window/embedding/l0$a;

    .line 198
    invoke-static {v4, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 201
    move-result v3

    .line 202
    if-eqz v3, :cond_7

    .line 204
    sget-object p1, Landroidx/window/embedding/l0;->d:Landroidx/window/embedding/l0$b;

    .line 206
    sub-int/2addr v1, v0

    .line 207
    sub-int/2addr p2, p3

    .line 208
    div-int/lit8 p2, p2, 0x2

    .line 210
    invoke-direct {p1, v2, v1, p2}, Landroidx/window/embedding/l0$b;->a(Landroidx/window/core/c;II)Landroidx/window/core/c;

    .line 213
    move-result-object p1

    .line 214
    return-object p1

    .line 215
    :cond_7
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 217
    new-instance p3, Ljava/lang/StringBuilder;

    .line 219
    const-string v0, "Unknown alignment: "

    .line 221
    invoke-direct {p3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 224
    invoke-virtual {p1}, Landroidx/window/embedding/l0;->a()Landroidx/window/embedding/l0$a;

    .line 227
    move-result-object p1

    .line 228
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 231
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 234
    move-result-object p1

    .line 235
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 238
    throw p2
.end method

.method public final c(Landroidx/window/embedding/l0;Landroidx/window/embedding/k1;)Landroidx/window/core/c;
    .locals 1
    .param p1    # Landroidx/window/embedding/l0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/window/embedding/k1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "embeddingBounds"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "parentContainerInfo"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    invoke-virtual {p2}, Landroidx/window/embedding/k1;->i()Landroidx/window/core/c;

    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {p2}, Landroidx/window/embedding/k1;->j()Landroidx/window/layout/v;

    .line 18
    move-result-object p2

    .line 19
    invoke-virtual {p0, p1, v0, p2}, Landroidx/window/embedding/l0$b;->b(Landroidx/window/embedding/l0;Landroidx/window/core/c;Landroidx/window/layout/v;)Landroidx/window/core/c;

    .line 22
    move-result-object p1

    .line 23
    return-object p1
.end method
