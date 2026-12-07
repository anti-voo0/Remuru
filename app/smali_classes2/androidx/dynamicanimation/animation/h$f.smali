.class Landroidx/dynamicanimation/animation/h$f;
.super Landroidx/dynamicanimation/animation/j;
.source "DynamicAnimation.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/dynamicanimation/animation/h;-><init>(Landroidx/dynamicanimation/animation/k;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic b:Landroidx/dynamicanimation/animation/k;

.field final synthetic c:Landroidx/dynamicanimation/animation/h;


# direct methods
.method constructor <init>(Landroidx/dynamicanimation/animation/h;Ljava/lang/String;Landroidx/dynamicanimation/animation/k;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010,
            0x0,
            0x1010
        }
        names = {
            null,
            null,
            null
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/dynamicanimation/animation/h$f;->c:Landroidx/dynamicanimation/animation/h;

    .line 3
    iput-object p3, p0, Landroidx/dynamicanimation/animation/h$f;->b:Landroidx/dynamicanimation/animation/k;

    .line 5
    invoke-direct {p0, p2}, Landroidx/dynamicanimation/animation/j;-><init>(Ljava/lang/String;)V

    .line 8
    return-void
.end method


# virtual methods
.method public b(Ljava/lang/Object;)F
    .locals 0

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/dynamicanimation/animation/h$f;->b:Landroidx/dynamicanimation/animation/k;

    .line 3
    invoke-virtual {p1}, Landroidx/dynamicanimation/animation/k;->a()F

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public c(Ljava/lang/Object;F)V
    .locals 0

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/dynamicanimation/animation/h$f;->b:Landroidx/dynamicanimation/animation/k;

    .line 3
    invoke-virtual {p1, p2}, Landroidx/dynamicanimation/animation/k;->b(F)V

    .line 6
    return-void
.end method
