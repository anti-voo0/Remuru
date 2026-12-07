.class final Landroidx/compose/ui/layout/k1;
.super Ljava/lang/Object;
.source "LayoutModifier.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/ui/layout/k1$a;,
        Landroidx/compose/ui/layout/k1$b;,
        Landroidx/compose/ui/layout/k1$c;,
        Landroidx/compose/ui/layout/k1$d;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0008\u0008\u00c2\u0002\u0018\u00002\u00020\u0001:\u0004\u0011\u0010\u000f\u000cB\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J-\u0010\u000c\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010\u000b\u001a\u00020\n\u00a2\u0006\u0004\u0008\u000c\u0010\rJ-\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010\u000e\u001a\u00020\n\u00a2\u0006\u0004\u0008\u000f\u0010\rJ-\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010\u000b\u001a\u00020\n\u00a2\u0006\u0004\u0008\u0010\u0010\rJ-\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010\u000e\u001a\u00020\n\u00a2\u0006\u0004\u0008\u0011\u0010\r\u00a8\u0006\u0012"
    }
    d2 = {
        "Landroidx/compose/ui/layout/k1;",
        "",
        "<init>",
        "()V",
        "Landroidx/compose/ui/layout/t0;",
        "modifier",
        "Landroidx/compose/ui/layout/b0;",
        "intrinsicMeasureScope",
        "Landroidx/compose/ui/layout/a0;",
        "intrinsicMeasurable",
        "",
        "h",
        "d",
        "(Landroidx/compose/ui/layout/t0;Landroidx/compose/ui/layout/b0;Landroidx/compose/ui/layout/a0;I)I",
        "w",
        "c",
        "b",
        "a",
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


# static fields
.field public static final a:Landroidx/compose/ui/layout/k1;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/layout/k1;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/ui/layout/k1;->a:Landroidx/compose/ui/layout/k1;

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


# virtual methods
.method public final a(Landroidx/compose/ui/layout/t0;Landroidx/compose/ui/layout/b0;Landroidx/compose/ui/layout/a0;I)I
    .locals 9
    .param p1    # Landroidx/compose/ui/layout/t0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/layout/b0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/ui/layout/a0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/layout/k1$a;

    .line 3
    sget-object v1, Landroidx/compose/ui/layout/k1$c;->Max:Landroidx/compose/ui/layout/k1$c;

    .line 5
    sget-object v2, Landroidx/compose/ui/layout/k1$d;->Height:Landroidx/compose/ui/layout/k1$d;

    .line 7
    invoke-direct {v0, p3, v1, v2}, Landroidx/compose/ui/layout/k1$a;-><init>(Landroidx/compose/ui/layout/a0;Landroidx/compose/ui/layout/k1$c;Landroidx/compose/ui/layout/k1$d;)V

    .line 10
    const/4 v5, 0x0

    .line 11
    const/4 v6, 0x0

    .line 12
    const/4 v3, 0x0

    .line 13
    const/16 v7, 0xd

    .line 15
    const/4 v8, 0x0

    .line 16
    move v4, p4

    .line 17
    invoke-static/range {v3 .. v8}, Landroidx/compose/ui/unit/d;->b(IIIIILjava/lang/Object;)J

    .line 20
    move-result-wide p3

    .line 21
    new-instance v1, Landroidx/compose/ui/layout/e0;

    .line 23
    invoke-interface {p2}, Landroidx/compose/ui/layout/b0;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 26
    move-result-object v2

    .line 27
    invoke-direct {v1, p2, v2}, Landroidx/compose/ui/layout/e0;-><init>(Landroidx/compose/ui/layout/b0;Landroidx/compose/ui/unit/x;)V

    .line 30
    invoke-interface {p1, v1, v0, p3, p4}, Landroidx/compose/ui/layout/t0;->i(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;

    .line 33
    move-result-object p1

    .line 34
    invoke-interface {p1}, Landroidx/compose/ui/layout/g1;->getHeight()I

    .line 37
    move-result p1

    .line 38
    return p1
.end method

.method public final b(Landroidx/compose/ui/layout/t0;Landroidx/compose/ui/layout/b0;Landroidx/compose/ui/layout/a0;I)I
    .locals 9
    .param p1    # Landroidx/compose/ui/layout/t0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/layout/b0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/ui/layout/a0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/layout/k1$a;

    .line 3
    sget-object v1, Landroidx/compose/ui/layout/k1$c;->Max:Landroidx/compose/ui/layout/k1$c;

    .line 5
    sget-object v2, Landroidx/compose/ui/layout/k1$d;->Width:Landroidx/compose/ui/layout/k1$d;

    .line 7
    invoke-direct {v0, p3, v1, v2}, Landroidx/compose/ui/layout/k1$a;-><init>(Landroidx/compose/ui/layout/a0;Landroidx/compose/ui/layout/k1$c;Landroidx/compose/ui/layout/k1$d;)V

    .line 10
    const/4 v4, 0x0

    .line 11
    const/4 v5, 0x0

    .line 12
    const/4 v3, 0x0

    .line 13
    const/4 v7, 0x7

    .line 14
    const/4 v8, 0x0

    .line 15
    move v6, p4

    .line 16
    invoke-static/range {v3 .. v8}, Landroidx/compose/ui/unit/d;->b(IIIIILjava/lang/Object;)J

    .line 19
    move-result-wide p3

    .line 20
    new-instance v1, Landroidx/compose/ui/layout/e0;

    .line 22
    invoke-interface {p2}, Landroidx/compose/ui/layout/b0;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 25
    move-result-object v2

    .line 26
    invoke-direct {v1, p2, v2}, Landroidx/compose/ui/layout/e0;-><init>(Landroidx/compose/ui/layout/b0;Landroidx/compose/ui/unit/x;)V

    .line 29
    invoke-interface {p1, v1, v0, p3, p4}, Landroidx/compose/ui/layout/t0;->i(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;

    .line 32
    move-result-object p1

    .line 33
    invoke-interface {p1}, Landroidx/compose/ui/layout/g1;->getWidth()I

    .line 36
    move-result p1

    .line 37
    return p1
.end method

.method public final c(Landroidx/compose/ui/layout/t0;Landroidx/compose/ui/layout/b0;Landroidx/compose/ui/layout/a0;I)I
    .locals 9
    .param p1    # Landroidx/compose/ui/layout/t0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/layout/b0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/ui/layout/a0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/layout/k1$a;

    .line 3
    sget-object v1, Landroidx/compose/ui/layout/k1$c;->Min:Landroidx/compose/ui/layout/k1$c;

    .line 5
    sget-object v2, Landroidx/compose/ui/layout/k1$d;->Height:Landroidx/compose/ui/layout/k1$d;

    .line 7
    invoke-direct {v0, p3, v1, v2}, Landroidx/compose/ui/layout/k1$a;-><init>(Landroidx/compose/ui/layout/a0;Landroidx/compose/ui/layout/k1$c;Landroidx/compose/ui/layout/k1$d;)V

    .line 10
    const/4 v5, 0x0

    .line 11
    const/4 v6, 0x0

    .line 12
    const/4 v3, 0x0

    .line 13
    const/16 v7, 0xd

    .line 15
    const/4 v8, 0x0

    .line 16
    move v4, p4

    .line 17
    invoke-static/range {v3 .. v8}, Landroidx/compose/ui/unit/d;->b(IIIIILjava/lang/Object;)J

    .line 20
    move-result-wide p3

    .line 21
    new-instance v1, Landroidx/compose/ui/layout/e0;

    .line 23
    invoke-interface {p2}, Landroidx/compose/ui/layout/b0;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 26
    move-result-object v2

    .line 27
    invoke-direct {v1, p2, v2}, Landroidx/compose/ui/layout/e0;-><init>(Landroidx/compose/ui/layout/b0;Landroidx/compose/ui/unit/x;)V

    .line 30
    invoke-interface {p1, v1, v0, p3, p4}, Landroidx/compose/ui/layout/t0;->i(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;

    .line 33
    move-result-object p1

    .line 34
    invoke-interface {p1}, Landroidx/compose/ui/layout/g1;->getHeight()I

    .line 37
    move-result p1

    .line 38
    return p1
.end method

.method public final d(Landroidx/compose/ui/layout/t0;Landroidx/compose/ui/layout/b0;Landroidx/compose/ui/layout/a0;I)I
    .locals 9
    .param p1    # Landroidx/compose/ui/layout/t0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/layout/b0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/ui/layout/a0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/layout/k1$a;

    .line 3
    sget-object v1, Landroidx/compose/ui/layout/k1$c;->Min:Landroidx/compose/ui/layout/k1$c;

    .line 5
    sget-object v2, Landroidx/compose/ui/layout/k1$d;->Width:Landroidx/compose/ui/layout/k1$d;

    .line 7
    invoke-direct {v0, p3, v1, v2}, Landroidx/compose/ui/layout/k1$a;-><init>(Landroidx/compose/ui/layout/a0;Landroidx/compose/ui/layout/k1$c;Landroidx/compose/ui/layout/k1$d;)V

    .line 10
    const/4 v4, 0x0

    .line 11
    const/4 v5, 0x0

    .line 12
    const/4 v3, 0x0

    .line 13
    const/4 v7, 0x7

    .line 14
    const/4 v8, 0x0

    .line 15
    move v6, p4

    .line 16
    invoke-static/range {v3 .. v8}, Landroidx/compose/ui/unit/d;->b(IIIIILjava/lang/Object;)J

    .line 19
    move-result-wide p3

    .line 20
    new-instance v1, Landroidx/compose/ui/layout/e0;

    .line 22
    invoke-interface {p2}, Landroidx/compose/ui/layout/b0;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 25
    move-result-object v2

    .line 26
    invoke-direct {v1, p2, v2}, Landroidx/compose/ui/layout/e0;-><init>(Landroidx/compose/ui/layout/b0;Landroidx/compose/ui/unit/x;)V

    .line 29
    invoke-interface {p1, v1, v0, p3, p4}, Landroidx/compose/ui/layout/t0;->i(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;

    .line 32
    move-result-object p1

    .line 33
    invoke-interface {p1}, Landroidx/compose/ui/layout/g1;->getWidth()I

    .line 36
    move-result p1

    .line 37
    return p1
.end method
