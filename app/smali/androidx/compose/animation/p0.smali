.class public abstract Landroidx/compose/animation/p0;
.super Ljava/lang/Object;
.source "EnterExitTransition.kt"


# annotations
.annotation build Landroidx/compose/runtime/z2;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/animation/p0$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0006\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\u00087\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\t\u0008\u0004\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0018\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0000H\u0087\u0002\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u001a\u0010\t\u001a\u00020\u00082\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0001H\u0096\u0002\u00a2\u0006\u0004\u0008\t\u0010\nJ\u000f\u0010\u000c\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00118 X\u00a0\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0012\u0010\u0013\u0082\u0001\u0001\u0016\u00a8\u0006\u0017"
    }
    d2 = {
        "Landroidx/compose/animation/p0;",
        "",
        "<init>",
        "()V",
        "exit",
        "d",
        "(Landroidx/compose/animation/p0;)Landroidx/compose/animation/p0;",
        "other",
        "",
        "equals",
        "(Ljava/lang/Object;)Z",
        "",
        "toString",
        "()Ljava/lang/String;",
        "",
        "hashCode",
        "()I",
        "Landroidx/compose/animation/z2;",
        "c",
        "()Landroidx/compose/animation/z2;",
        "data",
        "a",
        "Landroidx/compose/animation/q0;",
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


# static fields
.field public static final a:Landroidx/compose/animation/p0$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final b:I

.field private static final c:Landroidx/compose/animation/p0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final d:Landroidx/compose/animation/p0;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 11

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/animation/p0$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/animation/p0;->a:Landroidx/compose/animation/p0$a;

    .line 8
    new-instance v0, Landroidx/compose/animation/q0;

    .line 10
    new-instance v1, Landroidx/compose/animation/z2;

    .line 12
    const/16 v9, 0x7f

    .line 14
    const/4 v10, 0x0

    .line 15
    const/4 v2, 0x0

    .line 16
    const/4 v3, 0x0

    .line 17
    const/4 v4, 0x0

    .line 18
    const/4 v5, 0x0

    .line 19
    const/4 v6, 0x0

    .line 20
    const/4 v7, 0x0

    .line 21
    const/4 v8, 0x0

    .line 22
    invoke-direct/range {v1 .. v10}, Landroidx/compose/animation/z2;-><init>(Landroidx/compose/animation/u0;Landroidx/compose/animation/q2;Landroidx/compose/animation/b0;Landroidx/compose/animation/p1;Landroidx/compose/animation/d3;ZLjava/util/Map;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 25
    invoke-direct {v0, v1}, Landroidx/compose/animation/q0;-><init>(Landroidx/compose/animation/z2;)V

    .line 28
    sput-object v0, Landroidx/compose/animation/p0;->c:Landroidx/compose/animation/p0;

    .line 30
    new-instance v0, Landroidx/compose/animation/q0;

    .line 32
    new-instance v1, Landroidx/compose/animation/z2;

    .line 34
    const/16 v9, 0x5f

    .line 36
    const/4 v7, 0x1

    .line 37
    invoke-direct/range {v1 .. v10}, Landroidx/compose/animation/z2;-><init>(Landroidx/compose/animation/u0;Landroidx/compose/animation/q2;Landroidx/compose/animation/b0;Landroidx/compose/animation/p1;Landroidx/compose/animation/d3;ZLjava/util/Map;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 40
    invoke-direct {v0, v1}, Landroidx/compose/animation/q0;-><init>(Landroidx/compose/animation/z2;)V

    .line 43
    sput-object v0, Landroidx/compose/animation/p0;->d:Landroidx/compose/animation/p0;

    .line 45
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/animation/p0;-><init>()V

    return-void
.end method

.method public static final synthetic a()Landroidx/compose/animation/p0;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/animation/p0;->d:Landroidx/compose/animation/p0;

    .line 3
    return-object v0
.end method

.method public static final synthetic b()Landroidx/compose/animation/p0;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/animation/p0;->c:Landroidx/compose/animation/p0;

    .line 3
    return-object v0
.end method


# virtual methods
.method public abstract c()Landroidx/compose/animation/z2;
    .annotation build Lqd/l;
    .end annotation
.end method

.method public final d(Landroidx/compose/animation/p0;)Landroidx/compose/animation/p0;
    .locals 9
    .param p1    # Landroidx/compose/animation/p0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/animation/q0;

    .line 3
    new-instance v1, Landroidx/compose/animation/z2;

    .line 5
    invoke-virtual {p1}, Landroidx/compose/animation/p0;->c()Landroidx/compose/animation/z2;

    .line 8
    move-result-object v2

    .line 9
    invoke-virtual {v2}, Landroidx/compose/animation/z2;->l()Landroidx/compose/animation/u0;

    .line 12
    move-result-object v2

    .line 13
    if-nez v2, :cond_0

    .line 15
    invoke-virtual {p0}, Landroidx/compose/animation/p0;->c()Landroidx/compose/animation/z2;

    .line 18
    move-result-object v2

    .line 19
    invoke-virtual {v2}, Landroidx/compose/animation/z2;->l()Landroidx/compose/animation/u0;

    .line 22
    move-result-object v2

    .line 23
    :cond_0
    invoke-virtual {p1}, Landroidx/compose/animation/p0;->c()Landroidx/compose/animation/z2;

    .line 26
    move-result-object v3

    .line 27
    invoke-virtual {v3}, Landroidx/compose/animation/z2;->o()Landroidx/compose/animation/q2;

    .line 30
    move-result-object v3

    .line 31
    if-nez v3, :cond_1

    .line 33
    invoke-virtual {p0}, Landroidx/compose/animation/p0;->c()Landroidx/compose/animation/z2;

    .line 36
    move-result-object v3

    .line 37
    invoke-virtual {v3}, Landroidx/compose/animation/z2;->o()Landroidx/compose/animation/q2;

    .line 40
    move-result-object v3

    .line 41
    :cond_1
    invoke-virtual {p1}, Landroidx/compose/animation/p0;->c()Landroidx/compose/animation/z2;

    .line 44
    move-result-object v4

    .line 45
    invoke-virtual {v4}, Landroidx/compose/animation/z2;->j()Landroidx/compose/animation/b0;

    .line 48
    move-result-object v4

    .line 49
    if-nez v4, :cond_2

    .line 51
    invoke-virtual {p0}, Landroidx/compose/animation/p0;->c()Landroidx/compose/animation/z2;

    .line 54
    move-result-object v4

    .line 55
    invoke-virtual {v4}, Landroidx/compose/animation/z2;->j()Landroidx/compose/animation/b0;

    .line 58
    move-result-object v4

    .line 59
    :cond_2
    invoke-virtual {p1}, Landroidx/compose/animation/p0;->c()Landroidx/compose/animation/z2;

    .line 62
    move-result-object v5

    .line 63
    invoke-virtual {v5}, Landroidx/compose/animation/z2;->n()Landroidx/compose/animation/p1;

    .line 66
    move-result-object v5

    .line 67
    if-nez v5, :cond_3

    .line 69
    invoke-virtual {p0}, Landroidx/compose/animation/p0;->c()Landroidx/compose/animation/z2;

    .line 72
    move-result-object v5

    .line 73
    invoke-virtual {v5}, Landroidx/compose/animation/z2;->n()Landroidx/compose/animation/p1;

    .line 76
    move-result-object v5

    .line 77
    :cond_3
    invoke-virtual {p1}, Landroidx/compose/animation/p0;->c()Landroidx/compose/animation/z2;

    .line 80
    move-result-object v6

    .line 81
    invoke-virtual {v6}, Landroidx/compose/animation/z2;->p()Landroidx/compose/animation/d3;

    .line 84
    move-result-object v6

    .line 85
    if-nez v6, :cond_4

    .line 87
    invoke-virtual {p0}, Landroidx/compose/animation/p0;->c()Landroidx/compose/animation/z2;

    .line 90
    move-result-object v6

    .line 91
    invoke-virtual {v6}, Landroidx/compose/animation/z2;->p()Landroidx/compose/animation/d3;

    .line 94
    move-result-object v6

    .line 95
    :cond_4
    invoke-virtual {p1}, Landroidx/compose/animation/p0;->c()Landroidx/compose/animation/z2;

    .line 98
    move-result-object v7

    .line 99
    invoke-virtual {v7}, Landroidx/compose/animation/z2;->m()Z

    .line 102
    move-result v7

    .line 103
    if-nez v7, :cond_6

    .line 105
    invoke-virtual {p0}, Landroidx/compose/animation/p0;->c()Landroidx/compose/animation/z2;

    .line 108
    move-result-object v7

    .line 109
    invoke-virtual {v7}, Landroidx/compose/animation/z2;->m()Z

    .line 112
    move-result v7

    .line 113
    if-eqz v7, :cond_5

    .line 115
    goto :goto_0

    .line 116
    :cond_5
    const/4 v7, 0x0

    .line 117
    goto :goto_1

    .line 118
    :cond_6
    :goto_0
    const/4 v7, 0x1

    .line 119
    :goto_1
    invoke-virtual {p0}, Landroidx/compose/animation/p0;->c()Landroidx/compose/animation/z2;

    .line 122
    move-result-object v8

    .line 123
    invoke-virtual {v8}, Landroidx/compose/animation/z2;->k()Ljava/util/Map;

    .line 126
    move-result-object v8

    .line 127
    invoke-virtual {p1}, Landroidx/compose/animation/p0;->c()Landroidx/compose/animation/z2;

    .line 130
    move-result-object p1

    .line 131
    invoke-virtual {p1}, Landroidx/compose/animation/z2;->k()Ljava/util/Map;

    .line 134
    move-result-object p1

    .line 135
    invoke-static {v8, p1}, Lkotlin/collections/MapsKt;->n0(Ljava/util/Map;Ljava/util/Map;)Ljava/util/Map;

    .line 138
    move-result-object v8

    .line 139
    invoke-direct/range {v1 .. v8}, Landroidx/compose/animation/z2;-><init>(Landroidx/compose/animation/u0;Landroidx/compose/animation/q2;Landroidx/compose/animation/b0;Landroidx/compose/animation/p1;Landroidx/compose/animation/d3;ZLjava/util/Map;)V

    .line 142
    invoke-direct {v0, v1}, Landroidx/compose/animation/q0;-><init>(Landroidx/compose/animation/z2;)V

    .line 145
    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 1
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    instance-of v0, p1, Landroidx/compose/animation/p0;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    check-cast p1, Landroidx/compose/animation/p0;

    .line 7
    invoke-virtual {p1}, Landroidx/compose/animation/p0;->c()Landroidx/compose/animation/z2;

    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p0}, Landroidx/compose/animation/p0;->c()Landroidx/compose/animation/z2;

    .line 14
    move-result-object v0

    .line 15
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    move-result p1

    .line 19
    if-eqz p1, :cond_0

    .line 21
    const/4 p1, 0x1

    .line 22
    return p1

    .line 23
    :cond_0
    const/4 p1, 0x0

    .line 24
    return p1
.end method

.method public hashCode()I
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/animation/p0;->c()Landroidx/compose/animation/z2;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/animation/z2;->hashCode()I

    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 4
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/animation/p0;->c:Landroidx/compose/animation/p0;

    .line 3
    invoke-virtual {p0, v0}, Landroidx/compose/animation/p0;->equals(Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    const-string v0, "ExitTransition.None"

    .line 11
    return-object v0

    .line 12
    :cond_0
    sget-object v0, Landroidx/compose/animation/p0;->d:Landroidx/compose/animation/p0;

    .line 14
    invoke-virtual {p0, v0}, Landroidx/compose/animation/p0;->equals(Ljava/lang/Object;)Z

    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_1

    .line 20
    const-string v0, "ExitTransition.KeepUntilTransitionsFinished"

    .line 22
    return-object v0

    .line 23
    :cond_1
    invoke-virtual {p0}, Landroidx/compose/animation/p0;->c()Landroidx/compose/animation/z2;

    .line 26
    move-result-object v0

    .line 27
    new-instance v1, Ljava/lang/StringBuilder;

    .line 29
    const-string v2, "ExitTransition: \nFade - "

    .line 31
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 34
    invoke-virtual {v0}, Landroidx/compose/animation/z2;->l()Landroidx/compose/animation/u0;

    .line 37
    move-result-object v2

    .line 38
    const/4 v3, 0x0

    .line 39
    if-eqz v2, :cond_2

    .line 41
    invoke-virtual {v2}, Landroidx/compose/animation/u0;->toString()Ljava/lang/String;

    .line 44
    move-result-object v2

    .line 45
    goto :goto_0

    .line 46
    :cond_2
    move-object v2, v3

    .line 47
    :goto_0
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    const-string v2, ",\nSlide - "

    .line 52
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    invoke-virtual {v0}, Landroidx/compose/animation/z2;->o()Landroidx/compose/animation/q2;

    .line 58
    move-result-object v2

    .line 59
    if-eqz v2, :cond_3

    .line 61
    invoke-virtual {v2}, Landroidx/compose/animation/q2;->toString()Ljava/lang/String;

    .line 64
    move-result-object v2

    .line 65
    goto :goto_1

    .line 66
    :cond_3
    move-object v2, v3

    .line 67
    :goto_1
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    const-string v2, ",\nShrink - "

    .line 72
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    invoke-virtual {v0}, Landroidx/compose/animation/z2;->j()Landroidx/compose/animation/b0;

    .line 78
    move-result-object v2

    .line 79
    if-eqz v2, :cond_4

    .line 81
    invoke-virtual {v2}, Landroidx/compose/animation/b0;->toString()Ljava/lang/String;

    .line 84
    move-result-object v2

    .line 85
    goto :goto_2

    .line 86
    :cond_4
    move-object v2, v3

    .line 87
    :goto_2
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    const-string v2, ",\nScale - "

    .line 92
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 95
    invoke-virtual {v0}, Landroidx/compose/animation/z2;->n()Landroidx/compose/animation/p1;

    .line 98
    move-result-object v2

    .line 99
    if-eqz v2, :cond_5

    .line 101
    invoke-virtual {v2}, Landroidx/compose/animation/p1;->toString()Ljava/lang/String;

    .line 104
    move-result-object v3

    .line 105
    :cond_5
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 108
    const-string v2, ",\nKeepUntilTransitionsFinished - "

    .line 110
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 113
    invoke-virtual {v0}, Landroidx/compose/animation/z2;->m()Z

    .line 116
    move-result v0

    .line 117
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 120
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 123
    move-result-object v0

    .line 124
    return-object v0
.end method
