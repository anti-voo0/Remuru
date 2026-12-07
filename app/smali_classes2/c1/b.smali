.class public final synthetic Lc1/b;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Lc1/c;

.field public final synthetic b:J

.field public final synthetic c:I

.field public final synthetic d:Landroid/graphics/Canvas;

.field public final synthetic e:Landroid/graphics/Paint;

.field public final synthetic f:I

.field public final synthetic g:F


# direct methods
.method public synthetic constructor <init>(Lc1/c;JILandroid/graphics/Canvas;Landroid/graphics/Paint;IF)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lc1/b;->a:Lc1/c;

    .line 6
    iput-wide p2, p0, Lc1/b;->b:J

    .line 8
    iput p4, p0, Lc1/b;->c:I

    .line 10
    iput-object p5, p0, Lc1/b;->d:Landroid/graphics/Canvas;

    .line 12
    iput-object p6, p0, Lc1/b;->e:Landroid/graphics/Paint;

    .line 14
    iput p7, p0, Lc1/b;->f:I

    .line 16
    iput p8, p0, Lc1/b;->g:F

    .line 18
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Lc1/b;->a:Lc1/c;

    .line 3
    iget-wide v1, p0, Lc1/b;->b:J

    .line 5
    iget v3, p0, Lc1/b;->c:I

    .line 7
    iget-object v4, p0, Lc1/b;->d:Landroid/graphics/Canvas;

    .line 9
    iget-object v5, p0, Lc1/b;->e:Landroid/graphics/Paint;

    .line 11
    iget v6, p0, Lc1/b;->f:I

    .line 13
    iget v7, p0, Lc1/b;->g:F

    .line 15
    invoke-static/range {v0 .. v7}, Lc1/c;->a(Lc1/c;JILandroid/graphics/Canvas;Landroid/graphics/Paint;IF)Lkotlin/Unit;

    .line 18
    move-result-object v0

    .line 19
    return-object v0
.end method
