.class public final synthetic Lcoil3/compose/a;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/ui/g0;

.field public final synthetic b:Lcoil3/compose/g;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Landroidx/compose/ui/e;

.field public final synthetic e:Landroidx/compose/ui/layout/n;

.field public final synthetic f:F

.field public final synthetic g:Landroidx/compose/ui/graphics/i2;

.field public final synthetic h:Z

.field public final synthetic i:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/ui/g0;Lcoil3/compose/g;Ljava/lang/String;Landroidx/compose/ui/e;Landroidx/compose/ui/layout/n;FLandroidx/compose/ui/graphics/i2;ZI)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcoil3/compose/a;->a:Landroidx/compose/ui/g0;

    .line 6
    iput-object p2, p0, Lcoil3/compose/a;->b:Lcoil3/compose/g;

    .line 8
    iput-object p3, p0, Lcoil3/compose/a;->c:Ljava/lang/String;

    .line 10
    iput-object p4, p0, Lcoil3/compose/a;->d:Landroidx/compose/ui/e;

    .line 12
    iput-object p5, p0, Lcoil3/compose/a;->e:Landroidx/compose/ui/layout/n;

    .line 14
    iput p6, p0, Lcoil3/compose/a;->f:F

    .line 16
    iput-object p7, p0, Lcoil3/compose/a;->g:Landroidx/compose/ui/graphics/i2;

    .line 18
    iput-boolean p8, p0, Lcoil3/compose/a;->h:Z

    .line 20
    iput p9, p0, Lcoil3/compose/a;->i:I

    .line 22
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .prologue
    .line 1
    iget-object v0, p0, Lcoil3/compose/a;->a:Landroidx/compose/ui/g0;

    .line 3
    iget-object v1, p0, Lcoil3/compose/a;->b:Lcoil3/compose/g;

    .line 5
    iget-object v2, p0, Lcoil3/compose/a;->c:Ljava/lang/String;

    .line 7
    iget-object v3, p0, Lcoil3/compose/a;->d:Landroidx/compose/ui/e;

    .line 9
    iget-object v4, p0, Lcoil3/compose/a;->e:Landroidx/compose/ui/layout/n;

    .line 11
    iget v5, p0, Lcoil3/compose/a;->f:F

    .line 13
    iget-object v6, p0, Lcoil3/compose/a;->g:Landroidx/compose/ui/graphics/i2;

    .line 15
    iget-boolean v7, p0, Lcoil3/compose/a;->h:Z

    .line 17
    iget v8, p0, Lcoil3/compose/a;->i:I

    .line 19
    move-object v9, p1

    .line 20
    check-cast v9, Landroidx/compose/runtime/h0;

    .line 22
    check-cast p2, Ljava/lang/Integer;

    .line 24
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 27
    move-result v10

    .line 28
    invoke-static/range {v0 .. v10}, Lcoil3/compose/d;->a(Landroidx/compose/ui/g0;Lcoil3/compose/g;Ljava/lang/String;Landroidx/compose/ui/e;Landroidx/compose/ui/layout/n;FLandroidx/compose/ui/graphics/i2;ZILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 31
    move-result-object p1

    .line 32
    return-object p1
.end method
