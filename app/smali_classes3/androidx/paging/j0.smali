.class public final Landroidx/paging/j0;
.super Ljava/lang/Object;
.source "PlaceholderPaddedListDiffHelper.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0005\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u00c0\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J?\u0010\r\u001a\u00020\u000c2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0008\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0001H\u0002\u00a2\u0006\u0004\u0008\r\u0010\u000eJ;\u0010\u0013\u001a\u00020\u000c\"\u0008\u0008\u0000\u0010\u000f*\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00042\u000c\u0010\u0011\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u00102\u000c\u0010\u0012\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0010\u00a2\u0006\u0004\u0008\u0013\u0010\u0014\u00a8\u0006\u0015"
    }
    d2 = {
        "Landroidx/paging/j0;",
        "",
        "<init>",
        "()V",
        "Landroidx/recyclerview/widget/v;",
        "callback",
        "",
        "startBoundary",
        "endBoundary",
        "start",
        "end",
        "payload",
        "",
        "a",
        "(Landroidx/recyclerview/widget/v;IIIILjava/lang/Object;)V",
        "T",
        "Landroidx/paging/a4;",
        "oldList",
        "newList",
        "b",
        "(Landroidx/recyclerview/widget/v;Landroidx/paging/a4;Landroidx/paging/a4;)V",
        "paging-runtime"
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
.field public static final a:Landroidx/paging/j0;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/paging/j0;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/paging/j0;->a:Landroidx/paging/j0;

    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method private final a(Landroidx/recyclerview/widget/v;IIIILjava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    sub-int/2addr p2, p4

    .line 2
    if-lez p2, :cond_0

    .line 4
    invoke-interface {p1, p4, p2, p6}, Landroidx/recyclerview/widget/v;->a(IILjava/lang/Object;)V

    .line 7
    :cond_0
    sub-int/2addr p5, p3

    .line 8
    if-lez p5, :cond_1

    .line 10
    invoke-interface {p1, p3, p5, p6}, Landroidx/recyclerview/widget/v;->a(IILjava/lang/Object;)V

    .line 13
    :cond_1
    return-void
.end method


# virtual methods
.method public final b(Landroidx/recyclerview/widget/v;Landroidx/paging/a4;Landroidx/paging/a4;)V
    .locals 10
    .param p1    # Landroidx/recyclerview/widget/v;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/paging/a4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/paging/a4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/recyclerview/widget/v;",
            "Landroidx/paging/a4<",
            "TT;>;",
            "Landroidx/paging/a4<",
            "TT;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "callback"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "oldList"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const-string v0, "newList"

    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    invoke-interface {p2}, Landroidx/paging/a4;->c()I

    .line 19
    move-result v0

    .line 20
    invoke-interface {p3}, Landroidx/paging/a4;->c()I

    .line 23
    move-result v1

    .line 24
    invoke-static {v0, v1}, Ljava/lang/Math;->max(II)I

    .line 27
    move-result v0

    .line 28
    invoke-interface {p2}, Landroidx/paging/a4;->c()I

    .line 31
    move-result v1

    .line 32
    invoke-interface {p2}, Landroidx/paging/a4;->b()I

    .line 35
    move-result v2

    .line 36
    add-int/2addr v2, v1

    .line 37
    invoke-interface {p3}, Landroidx/paging/a4;->c()I

    .line 40
    move-result v1

    .line 41
    invoke-interface {p3}, Landroidx/paging/a4;->b()I

    .line 44
    move-result v3

    .line 45
    add-int/2addr v3, v1

    .line 46
    invoke-static {v2, v3}, Ljava/lang/Math;->min(II)I

    .line 49
    move-result v1

    .line 50
    sub-int v2, v1, v0

    .line 52
    if-lez v2, :cond_0

    .line 54
    invoke-interface {p1, v0, v2}, Landroidx/recyclerview/widget/v;->g(II)V

    .line 57
    invoke-interface {p1, v0, v2}, Landroidx/recyclerview/widget/v;->d(II)V

    .line 60
    :cond_0
    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    .line 63
    move-result v5

    .line 64
    invoke-static {v0, v1}, Ljava/lang/Math;->max(II)I

    .line 67
    move-result v6

    .line 68
    invoke-interface {p2}, Landroidx/paging/a4;->c()I

    .line 71
    move-result v0

    .line 72
    invoke-interface {p3}, Landroidx/paging/a4;->m()I

    .line 75
    move-result v1

    .line 76
    if-le v0, v1, :cond_1

    .line 78
    move v7, v1

    .line 79
    goto :goto_0

    .line 80
    :cond_1
    move v7, v0

    .line 81
    :goto_0
    invoke-interface {p2}, Landroidx/paging/a4;->c()I

    .line 84
    move-result v0

    .line 85
    invoke-interface {p2}, Landroidx/paging/a4;->b()I

    .line 88
    move-result v1

    .line 89
    add-int/2addr v1, v0

    .line 90
    invoke-interface {p3}, Landroidx/paging/a4;->m()I

    .line 93
    move-result v0

    .line 94
    if-le v1, v0, :cond_2

    .line 96
    move v8, v0

    .line 97
    goto :goto_1

    .line 98
    :cond_2
    move v8, v1

    .line 99
    :goto_1
    sget-object v9, Landroidx/paging/i0;->ITEM_TO_PLACEHOLDER:Landroidx/paging/i0;

    .line 101
    move-object v3, p0

    .line 102
    move-object v4, p1

    .line 103
    invoke-direct/range {v3 .. v9}, Landroidx/paging/j0;->a(Landroidx/recyclerview/widget/v;IIIILjava/lang/Object;)V

    .line 106
    invoke-interface {p3}, Landroidx/paging/a4;->c()I

    .line 109
    move-result p1

    .line 110
    invoke-interface {p2}, Landroidx/paging/a4;->m()I

    .line 113
    move-result v0

    .line 114
    if-le p1, v0, :cond_3

    .line 116
    move v7, v0

    .line 117
    goto :goto_2

    .line 118
    :cond_3
    move v7, p1

    .line 119
    :goto_2
    invoke-interface {p3}, Landroidx/paging/a4;->c()I

    .line 122
    move-result p1

    .line 123
    invoke-interface {p3}, Landroidx/paging/a4;->b()I

    .line 126
    move-result v0

    .line 127
    add-int/2addr v0, p1

    .line 128
    invoke-interface {p2}, Landroidx/paging/a4;->m()I

    .line 131
    move-result p1

    .line 132
    if-le v0, p1, :cond_4

    .line 134
    move v8, p1

    .line 135
    goto :goto_3

    .line 136
    :cond_4
    move v8, v0

    .line 137
    :goto_3
    sget-object v9, Landroidx/paging/i0;->PLACEHOLDER_TO_ITEM:Landroidx/paging/i0;

    .line 139
    move-object v3, p0

    .line 140
    invoke-direct/range {v3 .. v9}, Landroidx/paging/j0;->a(Landroidx/recyclerview/widget/v;IIIILjava/lang/Object;)V

    .line 143
    invoke-interface {p3}, Landroidx/paging/a4;->m()I

    .line 146
    move-result p1

    .line 147
    invoke-interface {p2}, Landroidx/paging/a4;->m()I

    .line 150
    move-result p3

    .line 151
    sub-int/2addr p1, p3

    .line 152
    if-lez p1, :cond_5

    .line 154
    invoke-interface {p2}, Landroidx/paging/a4;->m()I

    .line 157
    move-result p2

    .line 158
    invoke-interface {v4, p2, p1}, Landroidx/recyclerview/widget/v;->d(II)V

    .line 161
    return-void

    .line 162
    :cond_5
    if-gez p1, :cond_6

    .line 164
    invoke-interface {p2}, Landroidx/paging/a4;->m()I

    .line 167
    move-result p2

    .line 168
    add-int/2addr p2, p1

    .line 169
    neg-int p1, p1

    .line 170
    invoke-interface {v4, p2, p1}, Landroidx/recyclerview/widget/v;->g(II)V

    .line 173
    :cond_6
    return-void
.end method
