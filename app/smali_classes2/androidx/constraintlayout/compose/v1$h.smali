.class final Landroidx/constraintlayout/compose/v1$h;
.super Lkotlin/jvm/internal/Lambda;
.source "MotionCarousel.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/constraintlayout/compose/v1;->b(Landroidx/constraintlayout/compose/i2;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/Lambda;",
        "Lkotlin/jvm/functions/Function2<",
        "Landroidx/compose/runtime/h0;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic b:Landroidx/constraintlayout/compose/i2;

.field final synthetic c:I

.field final synthetic d:I

.field final synthetic e:Ljava/lang/String;

.field final synthetic f:Ljava/lang/String;

.field final synthetic g:Ljava/lang/String;

.field final synthetic h:Z

.field final synthetic i:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Landroidx/constraintlayout/compose/w1;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic j:I

.field final synthetic k:I


# direct methods
.method constructor <init>(Landroidx/constraintlayout/compose/i2;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlin/jvm/functions/Function1;II)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/constraintlayout/compose/i2;",
            "II",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Z",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/constraintlayout/compose/w1;",
            "Lkotlin/Unit;",
            ">;II)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/compose/v1$h;->b:Landroidx/constraintlayout/compose/i2;

    .line 3
    iput p2, p0, Landroidx/constraintlayout/compose/v1$h;->c:I

    .line 5
    iput p3, p0, Landroidx/constraintlayout/compose/v1$h;->d:I

    .line 7
    iput-object p4, p0, Landroidx/constraintlayout/compose/v1$h;->e:Ljava/lang/String;

    .line 9
    iput-object p5, p0, Landroidx/constraintlayout/compose/v1$h;->f:Ljava/lang/String;

    .line 11
    iput-object p6, p0, Landroidx/constraintlayout/compose/v1$h;->g:Ljava/lang/String;

    .line 13
    iput-boolean p7, p0, Landroidx/constraintlayout/compose/v1$h;->h:Z

    .line 15
    iput-object p8, p0, Landroidx/constraintlayout/compose/v1$h;->i:Lkotlin/jvm/functions/Function1;

    .line 17
    iput p9, p0, Landroidx/constraintlayout/compose/v1$h;->j:I

    .line 19
    iput p10, p0, Landroidx/constraintlayout/compose/v1$h;->k:I

    .line 21
    const/4 p1, 0x2

    .line 22
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 25
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/runtime/h0;I)V
    .locals 11

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/v1$h;->b:Landroidx/constraintlayout/compose/i2;

    .line 3
    iget v1, p0, Landroidx/constraintlayout/compose/v1$h;->c:I

    .line 5
    iget v2, p0, Landroidx/constraintlayout/compose/v1$h;->d:I

    .line 7
    iget-object v3, p0, Landroidx/constraintlayout/compose/v1$h;->e:Ljava/lang/String;

    .line 9
    iget-object v4, p0, Landroidx/constraintlayout/compose/v1$h;->f:Ljava/lang/String;

    .line 11
    iget-object v5, p0, Landroidx/constraintlayout/compose/v1$h;->g:Ljava/lang/String;

    .line 13
    iget-boolean v6, p0, Landroidx/constraintlayout/compose/v1$h;->h:Z

    .line 15
    iget-object v7, p0, Landroidx/constraintlayout/compose/v1$h;->i:Lkotlin/jvm/functions/Function1;

    .line 17
    iget p2, p0, Landroidx/constraintlayout/compose/v1$h;->j:I

    .line 19
    or-int/lit8 p2, p2, 0x1

    .line 21
    invoke-static {p2}, Landroidx/compose/runtime/n6;->a(I)I

    .line 24
    move-result v9

    .line 25
    iget v10, p0, Landroidx/constraintlayout/compose/v1$h;->k:I

    .line 27
    move-object v8, p1

    .line 28
    invoke-static/range {v0 .. v10}, Landroidx/constraintlayout/compose/v1;->b(Landroidx/constraintlayout/compose/i2;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V

    .line 31
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/runtime/h0;

    .line 3
    check-cast p2, Ljava/lang/Number;

    .line 5
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 8
    move-result p2

    .line 9
    invoke-virtual {p0, p1, p2}, Landroidx/constraintlayout/compose/v1$h;->d(Landroidx/compose/runtime/h0;I)V

    .line 12
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    return-object p1
.end method
