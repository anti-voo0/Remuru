.class Landroidx/media3/extractor/ts/l0$c;
.super Ljava/lang/Object;
.source "TsExtractor.java"

# interfaces
.implements Landroidx/media3/extractor/ts/d0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/extractor/ts/l0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x2
    name = "c"
.end annotation


# instance fields
.field private final a:Landroidx/media3/common/util/r0;

.field final synthetic b:Landroidx/media3/extractor/ts/l0;


# direct methods
.method public constructor <init>(Landroidx/media3/extractor/ts/l0;)V
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1010
        }
        names = {
            null
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/extractor/ts/l0$c;->b:Landroidx/media3/extractor/ts/l0;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    new-instance p1, Landroidx/media3/common/util/r0;

    .line 8
    const/4 v0, 0x4

    .line 9
    new-array v1, v0, [B

    .line 11
    invoke-direct {p1, v1, v0}, Landroidx/media3/common/util/r0;-><init>([BI)V

    .line 14
    iput-object p1, p0, Landroidx/media3/extractor/ts/l0$c;->a:Landroidx/media3/common/util/r0;

    .line 16
    return-void
.end method


# virtual methods
.method public a(Landroidx/media3/common/util/s0;)V
    .locals 9

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->U()I

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    goto/16 :goto_2

    .line 9
    :cond_0
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->U()I

    .line 12
    move-result v0

    .line 13
    and-int/lit16 v0, v0, 0x80

    .line 15
    if-nez v0, :cond_1

    .line 17
    goto :goto_2

    .line 18
    :cond_1
    const/4 v0, 0x6

    .line 19
    invoke-virtual {p1, v0}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 22
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->a()I

    .line 25
    move-result v0

    .line 26
    const/4 v1, 0x4

    .line 27
    div-int/2addr v0, v1

    .line 28
    const/4 v2, 0x0

    .line 29
    move v3, v2

    .line 30
    :goto_0
    if-ge v3, v0, :cond_4

    .line 32
    iget-object v4, p0, Landroidx/media3/extractor/ts/l0$c;->a:Landroidx/media3/common/util/r0;

    .line 34
    invoke-virtual {p1, v4, v1}, Landroidx/media3/common/util/s0;->u(Landroidx/media3/common/util/r0;I)V

    .line 37
    iget-object v4, p0, Landroidx/media3/extractor/ts/l0$c;->a:Landroidx/media3/common/util/r0;

    .line 39
    const/16 v5, 0x10

    .line 41
    invoke-virtual {v4, v5}, Landroidx/media3/common/util/r0;->h(I)I

    .line 44
    move-result v4

    .line 45
    iget-object v5, p0, Landroidx/media3/extractor/ts/l0$c;->a:Landroidx/media3/common/util/r0;

    .line 47
    const/4 v6, 0x3

    .line 48
    invoke-virtual {v5, v6}, Landroidx/media3/common/util/r0;->s(I)V

    .line 51
    const/16 v5, 0xd

    .line 53
    if-nez v4, :cond_2

    .line 55
    iget-object v4, p0, Landroidx/media3/extractor/ts/l0$c;->a:Landroidx/media3/common/util/r0;

    .line 57
    invoke-virtual {v4, v5}, Landroidx/media3/common/util/r0;->s(I)V

    .line 60
    goto :goto_1

    .line 61
    :cond_2
    iget-object v4, p0, Landroidx/media3/extractor/ts/l0$c;->a:Landroidx/media3/common/util/r0;

    .line 63
    invoke-virtual {v4, v5}, Landroidx/media3/common/util/r0;->h(I)I

    .line 66
    move-result v4

    .line 67
    iget-object v5, p0, Landroidx/media3/extractor/ts/l0$c;->b:Landroidx/media3/extractor/ts/l0;

    .line 69
    invoke-static {v5}, Landroidx/media3/extractor/ts/l0;->i(Landroidx/media3/extractor/ts/l0;)Landroid/util/SparseArray;

    .line 72
    move-result-object v5

    .line 73
    invoke-virtual {v5, v4}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 76
    move-result-object v5

    .line 77
    if-nez v5, :cond_3

    .line 79
    iget-object v5, p0, Landroidx/media3/extractor/ts/l0$c;->b:Landroidx/media3/extractor/ts/l0;

    .line 81
    invoke-static {v5}, Landroidx/media3/extractor/ts/l0;->i(Landroidx/media3/extractor/ts/l0;)Landroid/util/SparseArray;

    .line 84
    move-result-object v5

    .line 85
    new-instance v6, Landroidx/media3/extractor/ts/e0;

    .line 87
    new-instance v7, Landroidx/media3/extractor/ts/l0$d;

    .line 89
    iget-object v8, p0, Landroidx/media3/extractor/ts/l0$c;->b:Landroidx/media3/extractor/ts/l0;

    .line 91
    invoke-direct {v7, v8, v4}, Landroidx/media3/extractor/ts/l0$d;-><init>(Landroidx/media3/extractor/ts/l0;I)V

    .line 94
    invoke-direct {v6, v7}, Landroidx/media3/extractor/ts/e0;-><init>(Landroidx/media3/extractor/ts/d0;)V

    .line 97
    invoke-virtual {v5, v4, v6}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 100
    iget-object v4, p0, Landroidx/media3/extractor/ts/l0$c;->b:Landroidx/media3/extractor/ts/l0;

    .line 102
    invoke-static {v4}, Landroidx/media3/extractor/ts/l0;->n(Landroidx/media3/extractor/ts/l0;)I

    .line 105
    :cond_3
    :goto_1
    add-int/lit8 v3, v3, 0x1

    .line 107
    goto :goto_0

    .line 108
    :cond_4
    iget-object p1, p0, Landroidx/media3/extractor/ts/l0$c;->b:Landroidx/media3/extractor/ts/l0;

    .line 110
    invoke-static {p1}, Landroidx/media3/extractor/ts/l0;->o(Landroidx/media3/extractor/ts/l0;)I

    .line 113
    move-result p1

    .line 114
    const/4 v0, 0x2

    .line 115
    if-eq p1, v0, :cond_5

    .line 117
    iget-object p1, p0, Landroidx/media3/extractor/ts/l0$c;->b:Landroidx/media3/extractor/ts/l0;

    .line 119
    invoke-static {p1}, Landroidx/media3/extractor/ts/l0;->i(Landroidx/media3/extractor/ts/l0;)Landroid/util/SparseArray;

    .line 122
    move-result-object p1

    .line 123
    invoke-virtual {p1, v2}, Landroid/util/SparseArray;->remove(I)V

    .line 126
    :cond_5
    :goto_2
    return-void
.end method

.method public c(Landroidx/media3/common/util/c1;Landroidx/media3/extractor/u;Landroidx/media3/extractor/ts/m0$e;)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method
