.class public final Landroidx/compose/foundation/i4;
.super Landroidx/compose/ui/node/g1;
.source "Magnifier.android.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x1
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/compose/ui/node/g1<",
        "Landroidx/compose/foundation/n4;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000f\u0008\u0001\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B\u0099\u0001\u0012\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\u0002\u0008\u0006\u0012\u001b\u0008\u0002\u0010\u0008\u001a\u0015\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003\u00a2\u0006\u0002\u0008\u0006\u0012\u0016\u0008\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\u0003\u0012\u0008\u0008\u0002\u0010\r\u001a\u00020\u000c\u0012\u0008\u0008\u0002\u0010\u000f\u001a\u00020\u000e\u0012\u0008\u0008\u0002\u0010\u0010\u001a\u00020\t\u0012\u0008\u0008\u0002\u0010\u0012\u001a\u00020\u0011\u0012\u0008\u0008\u0002\u0010\u0013\u001a\u00020\u0011\u0012\u0008\u0008\u0002\u0010\u0014\u001a\u00020\u000e\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u001a\u0010 \u001a\u00020\u000e2\u0008\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0096\u0002\u00a2\u0006\u0004\u0008 \u0010!J\u000f\u0010#\u001a\u00020\"H\u0016\u00a2\u0006\u0004\u0008#\u0010$J\u0013\u0010&\u001a\u00020\n*\u00020%H\u0016\u00a2\u0006\u0004\u0008&\u0010\'R%\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\u0002\u0008\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008&\u0010(R\'\u0010\u0008\u001a\u0015\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003\u00a2\u0006\u0002\u0008\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008)\u0010(R\"\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\u00038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0019\u0010(R\u0014\u0010\r\u001a\u00020\u000c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001c\u0010*R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008+\u0010,R\u0014\u0010\u0010\u001a\u00020\t8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008-\u0010.R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008/\u0010*R\u0014\u0010\u0013\u001a\u00020\u00118\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00080\u0010*R\u0014\u0010\u0014\u001a\u00020\u000e8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00081\u0010,R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00082\u00103\u00a8\u00064"
    }
    d2 = {
        "Landroidx/compose/foundation/i4;",
        "Landroidx/compose/ui/node/g1;",
        "Landroidx/compose/foundation/n4;",
        "Lkotlin/Function1;",
        "Landroidx/compose/ui/unit/e;",
        "Lo0/g;",
        "Lkotlin/ExtensionFunctionType;",
        "sourceCenter",
        "magnifierCenter",
        "Landroidx/compose/ui/unit/m;",
        "",
        "onSizeChanged",
        "",
        "zoom",
        "",
        "useTextDefault",
        "size",
        "Landroidx/compose/ui/unit/i;",
        "cornerRadius",
        "elevation",
        "clippingEnabled",
        "Landroidx/compose/foundation/m5;",
        "platformMagnifierFactory",
        "<init>",
        "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;FZJFFZLandroidx/compose/foundation/m5;Lkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "e",
        "()Landroidx/compose/foundation/n4;",
        "node",
        "f",
        "(Landroidx/compose/foundation/n4;)V",
        "",
        "other",
        "equals",
        "(Ljava/lang/Object;)Z",
        "",
        "hashCode",
        "()I",
        "Landroidx/compose/ui/platform/n2;",
        "c",
        "(Landroidx/compose/ui/platform/n2;)V",
        "Lkotlin/jvm/functions/Function1;",
        "d",
        "F",
        "g",
        "Z",
        "h",
        "J",
        "i",
        "j",
        "k",
        "l",
        "Landroidx/compose/foundation/m5;",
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


# static fields
.field public static final m:I


# instance fields
.field private final c:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Landroidx/compose/ui/unit/e;",
            "Lo0/g;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Landroidx/compose/ui/unit/e;",
            "Lo0/g;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private final e:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Landroidx/compose/ui/unit/m;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private final f:F

.field private final g:Z

.field private final h:J

.field private final i:F

.field private final j:F

.field private final k:Z

.field private final l:Landroidx/compose/foundation/m5;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method private constructor <init>(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;FZJFFZLandroidx/compose/foundation/m5;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/unit/e;",
            "Lo0/g;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/unit/e;",
            "Lo0/g;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/unit/m;",
            "Lkotlin/Unit;",
            ">;FZJFFZ",
            "Landroidx/compose/foundation/m5;",
            ")V"
        }
    .end annotation

    .prologue
    .line 2
    invoke-direct {p0}, Landroidx/compose/ui/node/g1;-><init>()V

    .line 3
    iput-object p1, p0, Landroidx/compose/foundation/i4;->c:Lkotlin/jvm/functions/Function1;

    .line 4
    iput-object p2, p0, Landroidx/compose/foundation/i4;->d:Lkotlin/jvm/functions/Function1;

    .line 5
    iput-object p3, p0, Landroidx/compose/foundation/i4;->e:Lkotlin/jvm/functions/Function1;

    .line 6
    iput p4, p0, Landroidx/compose/foundation/i4;->f:F

    .line 7
    iput-boolean p5, p0, Landroidx/compose/foundation/i4;->g:Z

    .line 8
    iput-wide p6, p0, Landroidx/compose/foundation/i4;->h:J

    .line 9
    iput p8, p0, Landroidx/compose/foundation/i4;->i:F

    .line 10
    iput p9, p0, Landroidx/compose/foundation/i4;->j:F

    .line 11
    iput-boolean p10, p0, Landroidx/compose/foundation/i4;->k:Z

    .line 12
    iput-object p11, p0, Landroidx/compose/foundation/i4;->l:Landroidx/compose/foundation/m5;

    return-void
.end method

.method public constructor <init>(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;FZJFFZLandroidx/compose/foundation/m5;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 1

    .prologue
    and-int/lit8 p13, p12, 0x2

    const/4 v0, 0x0

    if-eqz p13, :cond_0

    move-object p2, v0

    :cond_0
    and-int/lit8 p13, p12, 0x4

    if-eqz p13, :cond_1

    move-object p3, v0

    :cond_1
    and-int/lit8 p13, p12, 0x8

    if-eqz p13, :cond_2

    const/high16 p4, 0x7fc00000    # Float.NaN

    :cond_2
    and-int/lit8 p13, p12, 0x10

    if-eqz p13, :cond_3

    const/4 p5, 0x0

    :cond_3
    and-int/lit8 p13, p12, 0x20

    if-eqz p13, :cond_4

    .line 13
    sget-object p6, Landroidx/compose/ui/unit/m;->b:Landroidx/compose/ui/unit/m$a;

    invoke-virtual {p6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    invoke-static {}, Landroidx/compose/ui/unit/m;->a()J

    move-result-wide p6

    :cond_4
    and-int/lit8 p13, p12, 0x40

    if-eqz p13, :cond_5

    .line 15
    sget-object p8, Landroidx/compose/ui/unit/i;->b:Landroidx/compose/ui/unit/i$a;

    invoke-virtual {p8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    invoke-static {}, Landroidx/compose/ui/unit/i;->c()F

    move-result p8

    :cond_5
    and-int/lit16 p13, p12, 0x80

    if-eqz p13, :cond_6

    .line 17
    sget-object p9, Landroidx/compose/ui/unit/i;->b:Landroidx/compose/ui/unit/i$a;

    invoke-virtual {p9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    invoke-static {}, Landroidx/compose/ui/unit/i;->c()F

    move-result p9

    :cond_6
    and-int/lit16 p12, p12, 0x100

    if-eqz p12, :cond_7

    const/4 p10, 0x1

    :cond_7
    move-object p12, p11

    move p11, p10

    move p10, p9

    move p9, p8

    move-wide p7, p6

    move p6, p5

    move p5, p4

    move-object p4, p3

    move-object p3, p2

    move-object p2, p1

    move-object p1, p0

    .line 19
    invoke-direct/range {p1 .. p12}, Landroidx/compose/foundation/i4;-><init>(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;FZJFFZLandroidx/compose/foundation/m5;)V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;FZJFFZLandroidx/compose/foundation/m5;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p11}, Landroidx/compose/foundation/i4;-><init>(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;FZJFFZLandroidx/compose/foundation/m5;)V

    return-void
.end method


# virtual methods
.method public bridge synthetic a()Landroidx/compose/ui/g0$d;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/i4;->e()Landroidx/compose/foundation/n4;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public c(Landroidx/compose/ui/platform/n2;)V
    .locals 3
    .param p1    # Landroidx/compose/ui/platform/n2;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "magnifier"

    .line 3
    invoke-virtual {p1, v0}, Landroidx/compose/ui/platform/n2;->d(Ljava/lang/String;)V

    .line 6
    invoke-virtual {p1}, Landroidx/compose/ui/platform/n2;->b()Landroidx/compose/ui/platform/g5;

    .line 9
    move-result-object v0

    .line 10
    const-string v1, "sourceCenter"

    .line 12
    iget-object v2, p0, Landroidx/compose/foundation/i4;->c:Lkotlin/jvm/functions/Function1;

    .line 14
    invoke-virtual {v0, v1, v2}, Landroidx/compose/ui/platform/g5;->c(Ljava/lang/String;Ljava/lang/Object;)V

    .line 17
    invoke-virtual {p1}, Landroidx/compose/ui/platform/n2;->b()Landroidx/compose/ui/platform/g5;

    .line 20
    move-result-object v0

    .line 21
    const-string v1, "magnifierCenter"

    .line 23
    iget-object v2, p0, Landroidx/compose/foundation/i4;->d:Lkotlin/jvm/functions/Function1;

    .line 25
    invoke-virtual {v0, v1, v2}, Landroidx/compose/ui/platform/g5;->c(Ljava/lang/String;Ljava/lang/Object;)V

    .line 28
    invoke-virtual {p1}, Landroidx/compose/ui/platform/n2;->b()Landroidx/compose/ui/platform/g5;

    .line 31
    move-result-object v0

    .line 32
    iget v1, p0, Landroidx/compose/foundation/i4;->f:F

    .line 34
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 37
    move-result-object v1

    .line 38
    const-string v2, "zoom"

    .line 40
    invoke-virtual {v0, v2, v1}, Landroidx/compose/ui/platform/g5;->c(Ljava/lang/String;Ljava/lang/Object;)V

    .line 43
    invoke-virtual {p1}, Landroidx/compose/ui/platform/n2;->b()Landroidx/compose/ui/platform/g5;

    .line 46
    move-result-object v0

    .line 47
    iget-wide v1, p0, Landroidx/compose/foundation/i4;->h:J

    .line 49
    invoke-static {v1, v2}, Landroidx/compose/ui/unit/m;->c(J)Landroidx/compose/ui/unit/m;

    .line 52
    move-result-object v1

    .line 53
    const-string v2, "size"

    .line 55
    invoke-virtual {v0, v2, v1}, Landroidx/compose/ui/platform/g5;->c(Ljava/lang/String;Ljava/lang/Object;)V

    .line 58
    invoke-virtual {p1}, Landroidx/compose/ui/platform/n2;->b()Landroidx/compose/ui/platform/g5;

    .line 61
    move-result-object v0

    .line 62
    iget v1, p0, Landroidx/compose/foundation/i4;->i:F

    .line 64
    const-string v2, "cornerRadius"

    .line 66
    invoke-static {v1, v0, v2, p1}, Landroidx/compose/foundation/g4;->a(FLandroidx/compose/ui/platform/g5;Ljava/lang/String;Landroidx/compose/ui/platform/n2;)Landroidx/compose/ui/platform/g5;

    .line 69
    move-result-object v0

    .line 70
    iget v1, p0, Landroidx/compose/foundation/i4;->j:F

    .line 72
    const-string v2, "elevation"

    .line 74
    invoke-static {v1, v0, v2, p1}, Landroidx/compose/foundation/g4;->a(FLandroidx/compose/ui/platform/g5;Ljava/lang/String;Landroidx/compose/ui/platform/n2;)Landroidx/compose/ui/platform/g5;

    .line 77
    move-result-object p1

    .line 78
    iget-boolean v0, p0, Landroidx/compose/foundation/i4;->k:Z

    .line 80
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 83
    move-result-object v0

    .line 84
    const-string v1, "clippingEnabled"

    .line 86
    invoke-virtual {p1, v1, v0}, Landroidx/compose/ui/platform/g5;->c(Ljava/lang/String;Ljava/lang/Object;)V

    .line 89
    return-void
.end method

.method public bridge synthetic d(Landroidx/compose/ui/g0$d;)V
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/foundation/n4;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/i4;->f(Landroidx/compose/foundation/n4;)V

    .line 6
    return-void
.end method

.method public e()Landroidx/compose/foundation/n4;
    .locals 13
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v1, p0, Landroidx/compose/foundation/i4;->c:Lkotlin/jvm/functions/Function1;

    .line 3
    iget-object v2, p0, Landroidx/compose/foundation/i4;->d:Lkotlin/jvm/functions/Function1;

    .line 5
    iget v4, p0, Landroidx/compose/foundation/i4;->f:F

    .line 7
    iget-boolean v5, p0, Landroidx/compose/foundation/i4;->g:Z

    .line 9
    iget-wide v6, p0, Landroidx/compose/foundation/i4;->h:J

    .line 11
    iget v8, p0, Landroidx/compose/foundation/i4;->i:F

    .line 13
    iget v9, p0, Landroidx/compose/foundation/i4;->j:F

    .line 15
    iget-boolean v10, p0, Landroidx/compose/foundation/i4;->k:Z

    .line 17
    iget-object v3, p0, Landroidx/compose/foundation/i4;->e:Lkotlin/jvm/functions/Function1;

    .line 19
    iget-object v11, p0, Landroidx/compose/foundation/i4;->l:Landroidx/compose/foundation/m5;

    .line 21
    new-instance v0, Landroidx/compose/foundation/n4;

    .line 23
    const/4 v12, 0x0

    .line 24
    invoke-direct/range {v0 .. v12}, Landroidx/compose/foundation/n4;-><init>(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;FZJFFZLandroidx/compose/foundation/m5;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 27
    return-object v0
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
    instance-of v1, p1, Landroidx/compose/foundation/i4;

    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 10
    return v2

    .line 11
    :cond_1
    iget-object v1, p0, Landroidx/compose/foundation/i4;->c:Lkotlin/jvm/functions/Function1;

    .line 13
    check-cast p1, Landroidx/compose/foundation/i4;

    .line 15
    iget-object v3, p1, Landroidx/compose/foundation/i4;->c:Lkotlin/jvm/functions/Function1;

    .line 17
    if-eq v1, v3, :cond_2

    .line 19
    return v2

    .line 20
    :cond_2
    iget-object v1, p0, Landroidx/compose/foundation/i4;->d:Lkotlin/jvm/functions/Function1;

    .line 22
    iget-object v3, p1, Landroidx/compose/foundation/i4;->d:Lkotlin/jvm/functions/Function1;

    .line 24
    if-eq v1, v3, :cond_3

    .line 26
    return v2

    .line 27
    :cond_3
    iget v1, p0, Landroidx/compose/foundation/i4;->f:F

    .line 29
    iget v3, p1, Landroidx/compose/foundation/i4;->f:F

    .line 31
    cmpg-float v1, v1, v3

    .line 33
    if-nez v1, :cond_b

    .line 35
    iget-boolean v1, p0, Landroidx/compose/foundation/i4;->g:Z

    .line 37
    iget-boolean v3, p1, Landroidx/compose/foundation/i4;->g:Z

    .line 39
    if-eq v1, v3, :cond_4

    .line 41
    return v2

    .line 42
    :cond_4
    iget-wide v3, p0, Landroidx/compose/foundation/i4;->h:J

    .line 44
    iget-wide v5, p1, Landroidx/compose/foundation/i4;->h:J

    .line 46
    invoke-static {v3, v4, v5, v6}, Landroidx/compose/ui/unit/m;->l(JJ)Z

    .line 49
    move-result v1

    .line 50
    if-nez v1, :cond_5

    .line 52
    return v2

    .line 53
    :cond_5
    iget v1, p0, Landroidx/compose/foundation/i4;->i:F

    .line 55
    iget v3, p1, Landroidx/compose/foundation/i4;->i:F

    .line 57
    invoke-static {v1, v3}, Landroidx/compose/ui/unit/i;->l(FF)Z

    .line 60
    move-result v1

    .line 61
    if-nez v1, :cond_6

    .line 63
    return v2

    .line 64
    :cond_6
    iget v1, p0, Landroidx/compose/foundation/i4;->j:F

    .line 66
    iget v3, p1, Landroidx/compose/foundation/i4;->j:F

    .line 68
    invoke-static {v1, v3}, Landroidx/compose/ui/unit/i;->l(FF)Z

    .line 71
    move-result v1

    .line 72
    if-nez v1, :cond_7

    .line 74
    return v2

    .line 75
    :cond_7
    iget-boolean v1, p0, Landroidx/compose/foundation/i4;->k:Z

    .line 77
    iget-boolean v3, p1, Landroidx/compose/foundation/i4;->k:Z

    .line 79
    if-eq v1, v3, :cond_8

    .line 81
    return v2

    .line 82
    :cond_8
    iget-object v1, p0, Landroidx/compose/foundation/i4;->e:Lkotlin/jvm/functions/Function1;

    .line 84
    iget-object v3, p1, Landroidx/compose/foundation/i4;->e:Lkotlin/jvm/functions/Function1;

    .line 86
    if-eq v1, v3, :cond_9

    .line 88
    return v2

    .line 89
    :cond_9
    iget-object v1, p0, Landroidx/compose/foundation/i4;->l:Landroidx/compose/foundation/m5;

    .line 91
    iget-object p1, p1, Landroidx/compose/foundation/i4;->l:Landroidx/compose/foundation/m5;

    .line 93
    invoke-static {v1, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 96
    move-result p1

    .line 97
    if-nez p1, :cond_a

    .line 99
    return v2

    .line 100
    :cond_a
    return v0

    .line 101
    :cond_b
    return v2
.end method

.method public f(Landroidx/compose/foundation/n4;)V
    .locals 12
    .param p1    # Landroidx/compose/foundation/n4;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v1, p0, Landroidx/compose/foundation/i4;->c:Lkotlin/jvm/functions/Function1;

    .line 3
    iget-object v2, p0, Landroidx/compose/foundation/i4;->d:Lkotlin/jvm/functions/Function1;

    .line 5
    iget v3, p0, Landroidx/compose/foundation/i4;->f:F

    .line 7
    iget-boolean v4, p0, Landroidx/compose/foundation/i4;->g:Z

    .line 9
    iget-wide v5, p0, Landroidx/compose/foundation/i4;->h:J

    .line 11
    iget v7, p0, Landroidx/compose/foundation/i4;->i:F

    .line 13
    iget v8, p0, Landroidx/compose/foundation/i4;->j:F

    .line 15
    iget-boolean v9, p0, Landroidx/compose/foundation/i4;->k:Z

    .line 17
    iget-object v10, p0, Landroidx/compose/foundation/i4;->e:Lkotlin/jvm/functions/Function1;

    .line 19
    iget-object v11, p0, Landroidx/compose/foundation/i4;->l:Landroidx/compose/foundation/m5;

    .line 21
    move-object v0, p1

    .line 22
    invoke-virtual/range {v0 .. v11}, Landroidx/compose/foundation/n4;->Lc(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;FZJFFZLkotlin/jvm/functions/Function1;Landroidx/compose/foundation/m5;)V

    .line 25
    return-void
.end method

.method public hashCode()I
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/i4;->c:Lkotlin/jvm/functions/Function1;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x1f

    .line 9
    mul-int/2addr v0, v1

    .line 10
    iget-object v2, p0, Landroidx/compose/foundation/i4;->d:Lkotlin/jvm/functions/Function1;

    .line 12
    const/4 v3, 0x0

    .line 13
    if-eqz v2, :cond_0

    .line 15
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 18
    move-result v2

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    move v2, v3

    .line 21
    :goto_0
    add-int/2addr v0, v2

    .line 22
    mul-int/2addr v0, v1

    .line 23
    iget v2, p0, Landroidx/compose/foundation/i4;->f:F

    .line 25
    invoke-static {v2, v0, v1}, Landroidx/compose/animation/v0;->a(FII)I

    .line 28
    move-result v0

    .line 29
    iget-boolean v2, p0, Landroidx/compose/foundation/i4;->g:Z

    .line 31
    invoke-static {v2, v0, v1}, Landroidx/compose/animation/y2;->a(ZII)I

    .line 34
    move-result v0

    .line 35
    iget-wide v4, p0, Landroidx/compose/foundation/i4;->h:J

    .line 37
    invoke-static {v4, v5, v0, v1}, Landroidx/compose/foundation/h4;->a(JII)I

    .line 40
    move-result v0

    .line 41
    iget v2, p0, Landroidx/compose/foundation/i4;->i:F

    .line 43
    invoke-static {v2, v0, v1}, Landroidx/compose/animation/v0;->a(FII)I

    .line 46
    move-result v0

    .line 47
    iget v2, p0, Landroidx/compose/foundation/i4;->j:F

    .line 49
    invoke-static {v2, v0, v1}, Landroidx/compose/animation/v0;->a(FII)I

    .line 52
    move-result v0

    .line 53
    iget-boolean v2, p0, Landroidx/compose/foundation/i4;->k:Z

    .line 55
    invoke-static {v2, v0, v1}, Landroidx/compose/animation/y2;->a(ZII)I

    .line 58
    move-result v0

    .line 59
    iget-object v2, p0, Landroidx/compose/foundation/i4;->e:Lkotlin/jvm/functions/Function1;

    .line 61
    if-eqz v2, :cond_1

    .line 63
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 66
    move-result v3

    .line 67
    :cond_1
    add-int/2addr v0, v3

    .line 68
    mul-int/2addr v0, v1

    .line 69
    iget-object v1, p0, Landroidx/compose/foundation/i4;->l:Landroidx/compose/foundation/m5;

    .line 71
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 74
    move-result v1

    .line 75
    add-int/2addr v1, v0

    .line 76
    return v1
.end method
