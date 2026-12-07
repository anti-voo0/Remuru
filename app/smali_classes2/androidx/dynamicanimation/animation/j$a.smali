.class Landroidx/dynamicanimation/animation/j$a;
.super Landroidx/dynamicanimation/animation/j;
.source "FloatPropertyCompat.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/dynamicanimation/animation/j;->a(Landroid/util/FloatProperty;)Landroidx/dynamicanimation/animation/j;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/dynamicanimation/animation/j<",
        "TT;>;"
    }
.end annotation


# instance fields
.field final synthetic b:Landroid/util/FloatProperty;


# direct methods
.method constructor <init>(Ljava/lang/String;Landroid/util/FloatProperty;)V
    .locals 0

    .prologue
    .line 1
    iput-object p2, p0, Landroidx/dynamicanimation/animation/j$a;->b:Landroid/util/FloatProperty;

    .line 3
    invoke-direct {p0, p1}, Landroidx/dynamicanimation/animation/j;-><init>(Ljava/lang/String;)V

    .line 6
    return-void
.end method


# virtual methods
.method public b(Ljava/lang/Object;)F
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)F"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/dynamicanimation/animation/j$a;->b:Landroid/util/FloatProperty;

    .line 3
    invoke-virtual {v0, p1}, Landroid/util/Property;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Ljava/lang/Float;

    .line 9
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method public c(Ljava/lang/Object;F)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;F)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/dynamicanimation/animation/j$a;->b:Landroid/util/FloatProperty;

    .line 3
    invoke-virtual {v0, p1, p2}, Landroid/util/FloatProperty;->setValue(Ljava/lang/Object;F)V

    .line 6
    return-void
.end method
