.class public final Landroidx/compose/material3/iy;
.super Ljava/lang/Object;
.source "AppBar.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x1
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\"\u0008\u0001\u0018\u00002\u00020\u0001B\u00a4\u0001\u0008\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0011\u0010\u0007\u001a\r\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\u0002\u0008\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0013\u0010\n\u001a\u000f\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u00a2\u0006\u0002\u0008\u0006\u0012\u0006\u0010\u000b\u001a\u00020\u0008\u0012\u0006\u0010\r\u001a\u00020\u000c\u0012\u0011\u0010\u000e\u001a\r\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\u0002\u0008\u0006\u0012\u001c\u0010\u0012\u001a\u0018\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00050\u000f\u00a2\u0006\u0002\u0008\u0006\u00a2\u0006\u0002\u0008\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0008\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u00a2\u0006\u0004\u0008\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001d\u0010\u001e\u001a\u0004\u0008\u001f\u0010 R\"\u0010\u0007\u001a\r\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\u0002\u0008\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008!\u0010\"\u001a\u0004\u0008#\u0010$R\u0017\u0010\t\u001a\u00020\u00088\u0006\u00a2\u0006\u000c\n\u0004\u0008%\u0010&\u001a\u0004\u0008\'\u0010(R$\u0010\n\u001a\u000f\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u00a2\u0006\u0002\u0008\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001f\u0010\"\u001a\u0004\u0008)\u0010$R\u0017\u0010\u000b\u001a\u00020\u00088\u0006\u00a2\u0006\u000c\n\u0004\u0008*\u0010&\u001a\u0004\u0008+\u0010(R\u0017\u0010\r\u001a\u00020\u000c8\u0006\u00a2\u0006\u000c\n\u0004\u0008,\u0010-\u001a\u0004\u0008.\u0010/R\"\u0010\u000e\u001a\r\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\u0002\u0008\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008)\u0010\"\u001a\u0004\u0008*\u0010$R-\u0010\u0012\u001a\u0018\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00050\u000f\u00a2\u0006\u0002\u0008\u0006\u00a2\u0006\u0002\u0008\u00118\u0006\u00a2\u0006\u000c\n\u0004\u0008+\u00100\u001a\u0004\u0008\u001d\u00101R\u0017\u0010\u0014\u001a\u00020\u00138\u0006\u00a2\u0006\u000c\n\u0004\u0008#\u00102\u001a\u0004\u0008%\u00103R\u0017\u0010\u0016\u001a\u00020\u00158\u0006\u00a2\u0006\u000c\n\u0004\u0008.\u00104\u001a\u0004\u00085\u00106R\u0017\u0010\u0018\u001a\u00020\u00178\u0006\u00a2\u0006\u000c\n\u0004\u0008\'\u00107\u001a\u0004\u0008!\u00108R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006\u00a2\u0006\u000c\n\u0004\u00085\u00109\u001a\u0004\u0008,\u0010:\u00a8\u0006;"
    }
    d2 = {
        "Landroidx/compose/material3/iy;",
        "",
        "Landroidx/compose/ui/g0;",
        "modifier",
        "Lkotlin/Function0;",
        "",
        "Landroidx/compose/runtime/q;",
        "title",
        "Landroidx/compose/ui/text/v4;",
        "titleTextStyle",
        "subtitle",
        "subtitleTextStyle",
        "Landroidx/compose/ui/e$b;",
        "titleHorizontalAlignment",
        "navigationIcon",
        "Lkotlin/Function1;",
        "Landroidx/compose/foundation/layout/f9;",
        "Lkotlin/ExtensionFunctionType;",
        "actions",
        "Landroidx/compose/ui/unit/i;",
        "expandedHeight",
        "Landroidx/compose/foundation/layout/qa;",
        "windowInsets",
        "Landroidx/compose/material3/v90;",
        "colors",
        "Landroidx/compose/material3/da0;",
        "scrollBehavior",
        "<init>",
        "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/e$b;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;FLandroidx/compose/foundation/layout/qa;Landroidx/compose/material3/v90;Landroidx/compose/material3/da0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "a",
        "Landroidx/compose/ui/g0;",
        "d",
        "()Landroidx/compose/ui/g0;",
        "b",
        "Lkotlin/jvm/functions/Function2;",
        "i",
        "()Lkotlin/jvm/functions/Function2;",
        "c",
        "Landroidx/compose/ui/text/v4;",
        "k",
        "()Landroidx/compose/ui/text/v4;",
        "g",
        "e",
        "h",
        "f",
        "Landroidx/compose/ui/e$b;",
        "j",
        "()Landroidx/compose/ui/e$b;",
        "Lkotlin/jvm/functions/Function3;",
        "()Lkotlin/jvm/functions/Function3;",
        "F",
        "()F",
        "Landroidx/compose/foundation/layout/qa;",
        "l",
        "()Landroidx/compose/foundation/layout/qa;",
        "Landroidx/compose/material3/v90;",
        "()Landroidx/compose/material3/v90;",
        "Landroidx/compose/material3/da0;",
        "()Landroidx/compose/material3/da0;",
        "material3"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final m:I


# instance fields
.field private final a:Landroidx/compose/ui/g0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Lkotlin/jvm/functions/Function2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function2<",
            "Landroidx/compose/runtime/h0;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Landroidx/compose/ui/text/v4;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:Lkotlin/jvm/functions/Function2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function2<",
            "Landroidx/compose/runtime/h0;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private final e:Landroidx/compose/ui/text/v4;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final f:Landroidx/compose/ui/e$b;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final g:Lkotlin/jvm/functions/Function2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function2<",
            "Landroidx/compose/runtime/h0;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final h:Lkotlin/jvm/functions/Function3;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function3<",
            "Landroidx/compose/foundation/layout/f9;",
            "Landroidx/compose/runtime/h0;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final i:F

.field private final j:Landroidx/compose/foundation/layout/qa;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final k:Landroidx/compose/material3/v90;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final l:Landroidx/compose/material3/da0;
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

.method private constructor <init>(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/e$b;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;FLandroidx/compose/foundation/layout/qa;Landroidx/compose/material3/v90;Landroidx/compose/material3/da0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/g0;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/ui/text/v4;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/ui/text/v4;",
            "Landroidx/compose/ui/e$b;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/compose/foundation/layout/f9;",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;F",
            "Landroidx/compose/foundation/layout/qa;",
            "Landroidx/compose/material3/v90;",
            "Landroidx/compose/material3/da0;",
            ")V"
        }
    .end annotation

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Landroidx/compose/material3/iy;->a:Landroidx/compose/ui/g0;

    .line 4
    iput-object p2, p0, Landroidx/compose/material3/iy;->b:Lkotlin/jvm/functions/Function2;

    .line 5
    iput-object p3, p0, Landroidx/compose/material3/iy;->c:Landroidx/compose/ui/text/v4;

    .line 6
    iput-object p4, p0, Landroidx/compose/material3/iy;->d:Lkotlin/jvm/functions/Function2;

    .line 7
    iput-object p5, p0, Landroidx/compose/material3/iy;->e:Landroidx/compose/ui/text/v4;

    .line 8
    iput-object p6, p0, Landroidx/compose/material3/iy;->f:Landroidx/compose/ui/e$b;

    .line 9
    iput-object p7, p0, Landroidx/compose/material3/iy;->g:Lkotlin/jvm/functions/Function2;

    .line 10
    iput-object p8, p0, Landroidx/compose/material3/iy;->h:Lkotlin/jvm/functions/Function3;

    .line 11
    iput p9, p0, Landroidx/compose/material3/iy;->i:F

    .line 12
    iput-object p10, p0, Landroidx/compose/material3/iy;->j:Landroidx/compose/foundation/layout/qa;

    .line 13
    iput-object p11, p0, Landroidx/compose/material3/iy;->k:Landroidx/compose/material3/v90;

    .line 14
    iput-object p12, p0, Landroidx/compose/material3/iy;->l:Landroidx/compose/material3/da0;

    return-void
.end method

.method public synthetic constructor <init>(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/e$b;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;FLandroidx/compose/foundation/layout/qa;Landroidx/compose/material3/v90;Landroidx/compose/material3/da0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p12}, Landroidx/compose/material3/iy;-><init>(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/e$b;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;FLandroidx/compose/foundation/layout/qa;Landroidx/compose/material3/v90;Landroidx/compose/material3/da0;)V

    return-void
.end method


# virtual methods
.method public final a()Lkotlin/jvm/functions/Function3;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function3<",
            "Landroidx/compose/foundation/layout/f9;",
            "Landroidx/compose/runtime/h0;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/iy;->h:Lkotlin/jvm/functions/Function3;

    .line 3
    return-object v0
.end method

.method public final b()Landroidx/compose/material3/v90;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/iy;->k:Landroidx/compose/material3/v90;

    .line 3
    return-object v0
.end method

.method public final c()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/material3/iy;->i:F

    .line 3
    return v0
.end method

.method public final d()Landroidx/compose/ui/g0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/iy;->a:Landroidx/compose/ui/g0;

    .line 3
    return-object v0
.end method

.method public final e()Lkotlin/jvm/functions/Function2;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function2<",
            "Landroidx/compose/runtime/h0;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/iy;->g:Lkotlin/jvm/functions/Function2;

    .line 3
    return-object v0
.end method

.method public final f()Landroidx/compose/material3/da0;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/iy;->l:Landroidx/compose/material3/da0;

    .line 3
    return-object v0
.end method

.method public final g()Lkotlin/jvm/functions/Function2;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function2<",
            "Landroidx/compose/runtime/h0;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/iy;->d:Lkotlin/jvm/functions/Function2;

    .line 3
    return-object v0
.end method

.method public final h()Landroidx/compose/ui/text/v4;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/iy;->e:Landroidx/compose/ui/text/v4;

    .line 3
    return-object v0
.end method

.method public final i()Lkotlin/jvm/functions/Function2;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function2<",
            "Landroidx/compose/runtime/h0;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/iy;->b:Lkotlin/jvm/functions/Function2;

    .line 3
    return-object v0
.end method

.method public final j()Landroidx/compose/ui/e$b;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/iy;->f:Landroidx/compose/ui/e$b;

    .line 3
    return-object v0
.end method

.method public final k()Landroidx/compose/ui/text/v4;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/iy;->c:Landroidx/compose/ui/text/v4;

    .line 3
    return-object v0
.end method

.method public final l()Landroidx/compose/foundation/layout/qa;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/iy;->j:Landroidx/compose/foundation/layout/qa;

    .line 3
    return-object v0
.end method
