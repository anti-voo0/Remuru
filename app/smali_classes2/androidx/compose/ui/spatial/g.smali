.class final Landroidx/compose/ui/spatial/g;
.super Landroidx/compose/ui/g0$d;
.source "RectListDebugger.android.kt"

# interfaces
.implements Landroidx/compose/ui/node/t;


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nRectListDebugger.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RectListDebugger.android.kt\nandroidx/compose/ui/spatial/RectListDebuggerModifierNode\n+ 2 RectList.kt\nandroidx/compose/ui/spatial/RectList\n+ 3 RectList.kt\nandroidx/compose/ui/spatial/RectListKt\n*L\n1#1,93:1\n733#2,10:94\n743#2:105\n744#2:107\n745#2:109\n746#2:111\n748#2,3:113\n1072#3:104\n1137#3:106\n1139#3:108\n1137#3:110\n1139#3:112\n*S KotlinDebug\n*F\n+ 1 RectListDebugger.android.kt\nandroidx/compose/ui/spatial/RectListDebuggerModifierNode\n*L\n88#1:94,10\n88#1:105\n88#1:107\n88#1:109\n88#1:111\n88#1:113,3\n88#1:104\n88#1:106\n88#1:108\n88#1:110\n88#1:112\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0000\n\u0002\u0008\u0008\u0008\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016\u00a2\u0006\u0004\u0008\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0004J\u0013\u0010\t\u001a\u00020\u0005*\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\t\u0010\nR\u0016\u0010\u000e\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u000c\u0010\rR$\u0010\u0016\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0010\u0010\u0011\u001a\u0004\u0008\u0012\u0010\u0013\"\u0004\u0008\u0014\u0010\u0015\u00a8\u0006\u0017"
    }
    d2 = {
        "Landroidx/compose/ui/spatial/g;",
        "Landroidx/compose/ui/node/t;",
        "Landroidx/compose/ui/g0$d;",
        "<init>",
        "()V",
        "",
        "Pb",
        "Qb",
        "Landroidx/compose/ui/graphics/drawscope/c;",
        "S",
        "(Landroidx/compose/ui/graphics/drawscope/c;)V",
        "Landroid/graphics/Paint;",
        "p",
        "Landroid/graphics/Paint;",
        "paint",
        "",
        "q",
        "Ljava/lang/Object;",
        "gc",
        "()Ljava/lang/Object;",
        "hc",
        "(Ljava/lang/Object;)V",
        "token",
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

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nRectListDebugger.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RectListDebugger.android.kt\nandroidx/compose/ui/spatial/RectListDebuggerModifierNode\n+ 2 RectList.kt\nandroidx/compose/ui/spatial/RectList\n+ 3 RectList.kt\nandroidx/compose/ui/spatial/RectListKt\n*L\n1#1,93:1\n733#2,10:94\n743#2:105\n744#2:107\n745#2:109\n746#2:111\n748#2,3:113\n1072#3:104\n1137#3:106\n1139#3:108\n1137#3:110\n1139#3:112\n*S KotlinDebug\n*F\n+ 1 RectListDebugger.android.kt\nandroidx/compose/ui/spatial/RectListDebuggerModifierNode\n*L\n88#1:94,10\n88#1:105\n88#1:107\n88#1:109\n88#1:111\n88#1:113,3\n88#1:104\n88#1:106\n88#1:108\n88#1:110\n88#1:112\n*E\n"
    }
.end annotation


# instance fields
.field private p:Landroid/graphics/Paint;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private q:Ljava/lang/Object;
    .annotation build Lqd/m;
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 3

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/g0$d;-><init>()V

    .line 4
    new-instance v0, Landroidx/compose/ui/graphics/t0;

    .line 6
    invoke-direct {v0}, Landroidx/compose/ui/graphics/t0;-><init>()V

    .line 9
    sget-object v1, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 11
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->i()J

    .line 17
    move-result-wide v1

    .line 18
    invoke-virtual {v0, v1, v2}, Landroidx/compose/ui/graphics/t0;->R(J)V

    .line 21
    sget-object v1, Landroidx/compose/ui/graphics/c4;->b:Landroidx/compose/ui/graphics/c4$a;

    .line 23
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    invoke-static {}, Landroidx/compose/ui/graphics/c4;->b()I

    .line 29
    move-result v1

    .line 30
    invoke-virtual {v0, v1}, Landroidx/compose/ui/graphics/t0;->q(I)V

    .line 33
    invoke-static {v0}, Landroidx/compose/ui/graphics/u0;->h(Landroidx/compose/ui/graphics/a4;)Landroid/graphics/Paint;

    .line 36
    move-result-object v0

    .line 37
    iput-object v0, p0, Landroidx/compose/ui/spatial/g;->p:Landroid/graphics/Paint;

    .line 39
    return-void
.end method


# virtual methods
.method public Pb()V
    .locals 2

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/ui/node/k;->A(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/z1;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Landroidx/compose/ui/node/z1;->m0()Landroidx/compose/ui/spatial/j;

    .line 8
    move-result-object v0

    .line 9
    new-instance v1, Landroidx/compose/ui/spatial/g$a;

    .line 11
    invoke-direct {v1, p0}, Landroidx/compose/ui/spatial/g$a;-><init>(Landroidx/compose/ui/spatial/g;)V

    .line 14
    invoke-virtual {v0, v1}, Landroidx/compose/ui/spatial/j;->s(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;

    .line 17
    iput-object v1, p0, Landroidx/compose/ui/spatial/g;->q:Ljava/lang/Object;

    .line 19
    return-void
.end method

.method public Qb()V
    .locals 2

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/ui/node/k;->A(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/z1;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Landroidx/compose/ui/node/z1;->m0()Landroidx/compose/ui/spatial/j;

    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, Landroidx/compose/ui/spatial/g;->q:Ljava/lang/Object;

    .line 11
    invoke-virtual {v0, v1}, Landroidx/compose/ui/spatial/j;->A(Ljava/lang/Object;)V

    .line 14
    return-void
.end method

.method public S(Landroidx/compose/ui/graphics/drawscope/c;)V
    .locals 13
    .param p1    # Landroidx/compose/ui/graphics/drawscope/c;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/ui/node/k;->A(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/z1;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Landroidx/compose/ui/node/z1;->m0()Landroidx/compose/ui/spatial/j;

    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Landroidx/compose/ui/spatial/j;->f()Landroidx/compose/ui/spatial/e;

    .line 12
    move-result-object v0

    .line 13
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 16
    move-result-object p1

    .line 17
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/d;->g()Landroidx/compose/ui/graphics/z1;

    .line 20
    move-result-object p1

    .line 21
    invoke-static {p1}, Landroidx/compose/ui/graphics/h0;->e(Landroidx/compose/ui/graphics/z1;)Landroid/graphics/Canvas;

    .line 24
    move-result-object v1

    .line 25
    iget-object v6, p0, Landroidx/compose/ui/spatial/g;->p:Landroid/graphics/Paint;

    .line 27
    iget-object p1, v0, Landroidx/compose/ui/spatial/e;->a:[J

    .line 29
    iget v0, v0, Landroidx/compose/ui/spatial/e;->c:I

    .line 31
    const/4 v2, 0x0

    .line 32
    move v7, v2

    .line 33
    :goto_0
    array-length v2, p1

    .line 34
    add-int/lit8 v2, v2, -0x2

    .line 36
    if-ge v7, v2, :cond_0

    .line 38
    if-ge v7, v0, :cond_0

    .line 40
    aget-wide v2, p1, v7

    .line 42
    add-int/lit8 v4, v7, 0x1

    .line 44
    aget-wide v4, p1, v4

    .line 46
    add-int/lit8 v8, v7, 0x2

    .line 48
    aget-wide v8, p1, v8

    .line 50
    const/16 v8, 0x20

    .line 52
    shr-long v9, v2, v8

    .line 54
    long-to-int v9, v9

    .line 55
    long-to-int v2, v2

    .line 56
    shr-long v10, v4, v8

    .line 58
    long-to-int v3, v10

    .line 59
    long-to-int v4, v4

    .line 60
    int-to-float v5, v9

    .line 61
    int-to-float v2, v2

    .line 62
    int-to-float v3, v3

    .line 63
    int-to-float v4, v4

    .line 64
    move v12, v3

    .line 65
    move v3, v2

    .line 66
    move v2, v5

    .line 67
    move v5, v4

    .line 68
    move v4, v12

    .line 69
    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 72
    add-int/lit8 v7, v7, 0x3

    .line 74
    goto :goto_0

    .line 75
    :cond_0
    return-void
.end method

.method public final gc()Ljava/lang/Object;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/spatial/g;->q:Ljava/lang/Object;

    .line 3
    return-object v0
.end method

.method public final hc(Ljava/lang/Object;)V
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/spatial/g;->q:Ljava/lang/Object;

    .line 3
    return-void
.end method
