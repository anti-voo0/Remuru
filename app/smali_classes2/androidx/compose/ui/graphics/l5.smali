.class public final Landroidx/compose/ui/graphics/l5;
.super Landroidx/compose/ui/graphics/x1;
.source "Brush.kt"

# interfaces
.implements Landroidx/compose/ui/graphics/p3;


# annotations
.annotation build Landroidx/compose/runtime/z2;
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\n\u0008\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\'\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0008\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000c\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0096\u0002\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ#\u0010\u001c\u001a\u0004\u0018\u00010\u00102\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u001b\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008\u001c\u0010\u001dR\u0017\u0010\u0004\u001a\u00020\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001e\u0010\u001f\u001a\u0004\u0008 \u0010!\u00a8\u0006\""
    }
    d2 = {
        "Landroidx/compose/ui/graphics/l5;",
        "Landroidx/compose/ui/graphics/x1;",
        "Landroidx/compose/ui/graphics/p3;",
        "Landroidx/compose/ui/graphics/h2;",
        "value",
        "<init>",
        "(JLkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "Lo0/n;",
        "size",
        "Landroidx/compose/ui/graphics/a4;",
        "p",
        "",
        "alpha",
        "",
        "a",
        "(JLandroidx/compose/ui/graphics/a4;F)V",
        "",
        "other",
        "",
        "equals",
        "(Ljava/lang/Object;)Z",
        "",
        "hashCode",
        "()I",
        "",
        "toString",
        "()Ljava/lang/String;",
        "t",
        "b",
        "(Ljava/lang/Object;F)Ljava/lang/Object;",
        "e",
        "J",
        "d",
        "()J",
        "ui-graphics"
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
.field public static final f:I


# instance fields
.field private final e:J


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method private constructor <init>(J)V
    .locals 1

    .prologue
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Landroidx/compose/ui/graphics/x1;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 3
    iput-wide p1, p0, Landroidx/compose/ui/graphics/l5;->e:J

    return-void
.end method

.method public synthetic constructor <init>(JLkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/compose/ui/graphics/l5;-><init>(J)V

    return-void
.end method


# virtual methods
.method public a(JLandroidx/compose/ui/graphics/a4;F)V
    .locals 8
    .param p3    # Landroidx/compose/ui/graphics/a4;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const/high16 p1, 0x3f800000    # 1.0f

    .line 3
    invoke-interface {p3, p1}, Landroidx/compose/ui/graphics/a4;->setAlpha(F)V

    .line 6
    cmpg-float p1, p4, p1

    .line 8
    if-nez p1, :cond_0

    .line 10
    iget-wide p1, p0, Landroidx/compose/ui/graphics/l5;->e:J

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    iget-wide v0, p0, Landroidx/compose/ui/graphics/l5;->e:J

    .line 15
    invoke-static {v0, v1}, Landroidx/compose/ui/graphics/h2;->A(J)F

    .line 18
    move-result p1

    .line 19
    mul-float v2, p1, p4

    .line 21
    const/4 v4, 0x0

    .line 22
    const/4 v5, 0x0

    .line 23
    const/4 v3, 0x0

    .line 24
    const/16 v6, 0xe

    .line 26
    const/4 v7, 0x0

    .line 27
    invoke-static/range {v0 .. v7}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 30
    move-result-wide p1

    .line 31
    :goto_0
    invoke-interface {p3, p1, p2}, Landroidx/compose/ui/graphics/a4;->R(J)V

    .line 34
    invoke-interface {p3}, Landroidx/compose/ui/graphics/a4;->n()Landroid/graphics/Shader;

    .line 37
    move-result-object p1

    .line 38
    if-eqz p1, :cond_1

    .line 40
    const/4 p1, 0x0

    .line 41
    invoke-interface {p3, p1}, Landroidx/compose/ui/graphics/a4;->u(Landroid/graphics/Shader;)V

    .line 44
    :cond_1
    return-void
.end method

.method public b(Ljava/lang/Object;F)Ljava/lang/Object;
    .locals 5
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    new-instance p1, Landroidx/compose/ui/graphics/l5;

    .line 5
    sget-object v0, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->j()J

    .line 13
    move-result-wide v0

    .line 14
    invoke-direct {p1, v0, v1}, Landroidx/compose/ui/graphics/l5;-><init>(J)V

    .line 17
    :cond_0
    instance-of v0, p1, Landroidx/compose/ui/graphics/l5;

    .line 19
    if-eqz v0, :cond_1

    .line 21
    new-instance v0, Landroidx/compose/ui/graphics/l5;

    .line 23
    iget-wide v1, p0, Landroidx/compose/ui/graphics/l5;->e:J

    .line 25
    check-cast p1, Landroidx/compose/ui/graphics/l5;

    .line 27
    iget-wide v3, p1, Landroidx/compose/ui/graphics/l5;->e:J

    .line 29
    invoke-static {v1, v2, v3, v4, p2}, Landroidx/compose/ui/graphics/j2;->q(JJF)J

    .line 32
    move-result-wide p1

    .line 33
    invoke-direct {v0, p1, p2}, Landroidx/compose/ui/graphics/l5;-><init>(J)V

    .line 36
    return-object v0

    .line 37
    :cond_1
    const/4 p1, 0x0

    .line 38
    return-object p1
.end method

.method public final d()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/graphics/l5;->e:J

    .line 3
    return-wide v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 7
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Landroidx/compose/ui/graphics/l5;

    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 10
    return v2

    .line 11
    :cond_1
    iget-wide v3, p0, Landroidx/compose/ui/graphics/l5;->e:J

    .line 13
    check-cast p1, Landroidx/compose/ui/graphics/l5;

    .line 15
    iget-wide v5, p1, Landroidx/compose/ui/graphics/l5;->e:J

    .line 17
    invoke-static {v3, v4, v5, v6}, Landroidx/compose/ui/graphics/h2;->y(JJ)Z

    .line 20
    move-result p1

    .line 21
    if-nez p1, :cond_2

    .line 23
    return v2

    .line 24
    :cond_2
    return v0
.end method

.method public hashCode()I
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/graphics/l5;->e:J

    .line 3
    invoke-static {v0, v1}, Landroidx/compose/ui/graphics/h2;->K(J)I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 3
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, "SolidColor(value="

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    iget-wide v1, p0, Landroidx/compose/ui/graphics/l5;->e:J

    .line 10
    invoke-static {v1, v2}, Landroidx/compose/ui/graphics/h2;->L(J)Ljava/lang/String;

    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 17
    const/16 v1, 0x29

    .line 19
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 22
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 25
    move-result-object v0

    .line 26
    return-object v0
.end method
