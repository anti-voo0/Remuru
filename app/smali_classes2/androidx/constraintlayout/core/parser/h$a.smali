.class Landroidx/constraintlayout/core/parser/h$a;
.super Ljava/lang/Object;
.source "CLObject.java"

# interfaces
.implements Ljava/util/Iterator;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/constraintlayout/core/parser/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/Iterator<",
        "Landroidx/constraintlayout/core/parser/f;",
        ">;"
    }
.end annotation


# instance fields
.field a:Landroidx/constraintlayout/core/parser/h;

.field b:I


# direct methods
.method constructor <init>(Landroidx/constraintlayout/core/parser/h;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Landroidx/constraintlayout/core/parser/h$a;->b:I

    .line 7
    iput-object p1, p0, Landroidx/constraintlayout/core/parser/h$a;->a:Landroidx/constraintlayout/core/parser/h;

    .line 9
    return-void
.end method


# virtual methods
.method public a()Landroidx/constraintlayout/core/parser/f;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/parser/h$a;->a:Landroidx/constraintlayout/core/parser/h;

    .line 3
    iget-object v0, v0, Landroidx/constraintlayout/core/parser/c;->h:Ljava/util/ArrayList;

    .line 5
    iget v1, p0, Landroidx/constraintlayout/core/parser/h$a;->b:I

    .line 7
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Landroidx/constraintlayout/core/parser/f;

    .line 13
    iget v1, p0, Landroidx/constraintlayout/core/parser/h$a;->b:I

    .line 15
    add-int/lit8 v1, v1, 0x1

    .line 17
    iput v1, p0, Landroidx/constraintlayout/core/parser/h$a;->b:I

    .line 19
    return-object v0
.end method

.method public hasNext()Z
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/core/parser/h$a;->b:I

    .line 3
    iget-object v1, p0, Landroidx/constraintlayout/core/parser/h$a;->a:Landroidx/constraintlayout/core/parser/h;

    .line 5
    invoke-virtual {v1}, Landroidx/constraintlayout/core/parser/c;->size()I

    .line 8
    move-result v1

    .line 9
    if-ge v0, v1, :cond_0

    .line 11
    const/4 v0, 0x1

    .line 12
    return v0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    return v0
.end method

.method public bridge synthetic next()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/constraintlayout/core/parser/h$a;->a()Landroidx/constraintlayout/core/parser/f;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
