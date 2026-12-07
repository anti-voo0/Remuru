.class public abstract Landroidx/compose/ui/graphics/f5;
.super Landroidx/compose/ui/graphics/x1;
.source "Brush.kt"


# annotations
.annotation build Landroidx/compose/runtime/z2;
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nBrush.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Brush.kt\nandroidx/compose/ui/graphics/ShaderBrush\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,872:1\n1#2:873\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0008\'\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u001b\u0010\u000b\u001a\u00060\tj\u0002`\n2\u0006\u0010\u0008\u001a\u00020\u0007H&\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ%\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0008\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f\u00a2\u0006\u0004\u0008\u0012\u0010\u0013R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0014\u0010\u0015R\u0016\u0010\u0018\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010\u0017R.\u0010\u001f\u001a\u0004\u0018\u00010\u00192\u0008\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u001b\u0010\u001c\u001a\u0004\u0008\u0014\u0010\u001d\"\u0004\u0008\u001b\u0010\u001e\u00a8\u0006 "
    }
    d2 = {
        "Landroidx/compose/ui/graphics/f5;",
        "Landroidx/compose/ui/graphics/x1;",
        "<init>",
        "()V",
        "Landroidx/compose/ui/graphics/u5;",
        "f",
        "()Landroidx/compose/ui/graphics/u5;",
        "Lo0/n;",
        "size",
        "Landroid/graphics/Shader;",
        "Landroidx/compose/ui/graphics/Shader;",
        "d",
        "(J)Landroid/graphics/Shader;",
        "Landroidx/compose/ui/graphics/a4;",
        "p",
        "",
        "alpha",
        "",
        "a",
        "(JLandroidx/compose/ui/graphics/a4;F)V",
        "e",
        "Landroidx/compose/ui/graphics/u5;",
        "internalTransformShader",
        "J",
        "createdSize",
        "Landroidx/compose/ui/graphics/v3;",
        "value",
        "g",
        "[F",
        "()[F",
        "([F)V",
        "transform",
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

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nBrush.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Brush.kt\nandroidx/compose/ui/graphics/ShaderBrush\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,872:1\n1#2:873\n*E\n"
    }
.end annotation


# static fields
.field public static final h:I


# instance fields
.field private e:Landroidx/compose/ui/graphics/u5;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private f:J

.field private g:[F
    .annotation build Lqd/m;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Landroidx/compose/ui/graphics/x1;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    sget-object v0, Lo0/n;->b:Lo0/n$a;

    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    invoke-static {}, Lo0/n;->a()J

    .line 13
    move-result-wide v0

    .line 14
    iput-wide v0, p0, Landroidx/compose/ui/graphics/f5;->f:J

    .line 16
    return-void
.end method

.method private final f()Landroidx/compose/ui/graphics/u5;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/f5;->e:Landroidx/compose/ui/graphics/u5;

    .line 3
    if-nez v0, :cond_0

    .line 5
    new-instance v0, Landroidx/compose/ui/graphics/u5;

    .line 7
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 10
    iput-object v0, p0, Landroidx/compose/ui/graphics/f5;->e:Landroidx/compose/ui/graphics/u5;

    .line 12
    :cond_0
    return-object v0
.end method


# virtual methods
.method public final a(JLandroidx/compose/ui/graphics/a4;F)V
    .locals 4
    .param p3    # Landroidx/compose/ui/graphics/a4;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/f5;->e:Landroidx/compose/ui/graphics/u5;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 6
    iget-wide v2, p0, Landroidx/compose/ui/graphics/f5;->f:J

    .line 8
    invoke-static {v2, v3, p1, p2}, Lo0/n;->k(JJ)Z

    .line 11
    move-result v2

    .line 12
    if-nez v2, :cond_3

    .line 14
    :cond_0
    invoke-static {p1, p2}, Lo0/n;->v(J)Z

    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_1

    .line 20
    iput-object v1, p0, Landroidx/compose/ui/graphics/f5;->e:Landroidx/compose/ui/graphics/u5;

    .line 22
    sget-object p1, Lo0/n;->b:Lo0/n$a;

    .line 24
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 27
    invoke-static {}, Lo0/n;->a()J

    .line 30
    move-result-wide p1

    .line 31
    iput-wide p1, p0, Landroidx/compose/ui/graphics/f5;->f:J

    .line 33
    move-object v0, v1

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    invoke-direct {p0}, Landroidx/compose/ui/graphics/f5;->f()Landroidx/compose/ui/graphics/u5;

    .line 38
    move-result-object v0

    .line 39
    iget-object v2, p0, Landroidx/compose/ui/graphics/f5;->g:[F

    .line 41
    if-eqz v2, :cond_2

    .line 43
    invoke-virtual {v0, v2}, Landroidx/compose/ui/graphics/u5;->d([F)V

    .line 46
    :cond_2
    invoke-virtual {p0, p1, p2}, Landroidx/compose/ui/graphics/f5;->d(J)Landroid/graphics/Shader;

    .line 49
    move-result-object v2

    .line 50
    invoke-virtual {v0, v2}, Landroidx/compose/ui/graphics/u5;->c(Landroid/graphics/Shader;)V

    .line 53
    iput-object v0, p0, Landroidx/compose/ui/graphics/f5;->e:Landroidx/compose/ui/graphics/u5;

    .line 55
    iput-wide p1, p0, Landroidx/compose/ui/graphics/f5;->f:J

    .line 57
    :cond_3
    :goto_0
    invoke-interface {p3}, Landroidx/compose/ui/graphics/a4;->l()J

    .line 60
    move-result-wide p1

    .line 61
    sget-object v2, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 63
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 66
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->a()J

    .line 69
    move-result-wide v2

    .line 70
    invoke-static {p1, p2, v2, v3}, Lkotlin/ULong;->o(JJ)Z

    .line 73
    move-result p1

    .line 74
    if-nez p1, :cond_4

    .line 76
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->a()J

    .line 79
    move-result-wide p1

    .line 80
    invoke-interface {p3, p1, p2}, Landroidx/compose/ui/graphics/a4;->R(J)V

    .line 83
    :cond_4
    invoke-interface {p3}, Landroidx/compose/ui/graphics/a4;->n()Landroid/graphics/Shader;

    .line 86
    move-result-object p1

    .line 87
    if-eqz v0, :cond_5

    .line 89
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/u5;->a()Landroid/graphics/Shader;

    .line 92
    move-result-object p2

    .line 93
    goto :goto_1

    .line 94
    :cond_5
    move-object p2, v1

    .line 95
    :goto_1
    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 98
    move-result p1

    .line 99
    if-nez p1, :cond_7

    .line 101
    if-eqz v0, :cond_6

    .line 103
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/u5;->a()Landroid/graphics/Shader;

    .line 106
    move-result-object v1

    .line 107
    :cond_6
    invoke-interface {p3, v1}, Landroidx/compose/ui/graphics/a4;->u(Landroid/graphics/Shader;)V

    .line 110
    :cond_7
    invoke-interface {p3}, Landroidx/compose/ui/graphics/a4;->getAlpha()F

    .line 113
    move-result p1

    .line 114
    cmpg-float p1, p1, p4

    .line 116
    if-nez p1, :cond_8

    .line 118
    return-void

    .line 119
    :cond_8
    invoke-interface {p3, p4}, Landroidx/compose/ui/graphics/a4;->setAlpha(F)V

    .line 122
    return-void
.end method

.method public abstract d(J)Landroid/graphics/Shader;
    .annotation build Lqd/l;
    .end annotation
.end method

.method public final e()[F
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/f5;->g:[F

    .line 3
    return-object v0
.end method

.method public final g([F)V
    .locals 1
    .param p1    # [F
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/graphics/f5;->g:[F

    .line 3
    iget-object v0, p0, Landroidx/compose/ui/graphics/f5;->e:Landroidx/compose/ui/graphics/u5;

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-virtual {v0, p1}, Landroidx/compose/ui/graphics/u5;->d([F)V

    .line 10
    :cond_0
    return-void
.end method
