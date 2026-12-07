.class public final Landroidx/core/app/m0$e;
.super Ljava/lang/Object;
.source "RemoteInput.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/core/app/m0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "e"
.end annotation


# instance fields
.field private final a:Ljava/lang/String;

.field private final b:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final c:Landroid/os/Bundle;

.field private d:Ljava/lang/CharSequence;

.field private e:[Ljava/lang/CharSequence;

.field private f:Z

.field private g:I


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Ljava/util/HashSet;

    .line 6
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 9
    iput-object v0, p0, Landroidx/core/app/m0$e;->b:Ljava/util/Set;

    .line 11
    new-instance v0, Landroid/os/Bundle;

    .line 13
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 16
    iput-object v0, p0, Landroidx/core/app/m0$e;->c:Landroid/os/Bundle;

    .line 18
    const/4 v0, 0x1

    .line 19
    iput-boolean v0, p0, Landroidx/core/app/m0$e;->f:Z

    .line 21
    const/4 v0, 0x0

    .line 22
    iput v0, p0, Landroidx/core/app/m0$e;->g:I

    .line 24
    if-eqz p1, :cond_0

    .line 26
    iput-object p1, p0, Landroidx/core/app/m0$e;->a:Ljava/lang/String;

    .line 28
    return-void

    .line 29
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 31
    const-string v0, "Result key can\'t be null"

    .line 33
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 36
    throw p1
.end method


# virtual methods
.method public a(Landroid/os/Bundle;)Landroidx/core/app/m0$e;
    .locals 1

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    iget-object v0, p0, Landroidx/core/app/m0$e;->c:Landroid/os/Bundle;

    .line 5
    invoke-virtual {v0, p1}, Landroid/os/Bundle;->putAll(Landroid/os/Bundle;)V

    .line 8
    :cond_0
    return-object p0
.end method

.method public b()Landroidx/core/app/m0;
    .locals 8

    .prologue
    .line 1
    new-instance v0, Landroidx/core/app/m0;

    .line 3
    iget-object v1, p0, Landroidx/core/app/m0$e;->a:Ljava/lang/String;

    .line 5
    iget-object v2, p0, Landroidx/core/app/m0$e;->d:Ljava/lang/CharSequence;

    .line 7
    iget-object v3, p0, Landroidx/core/app/m0$e;->e:[Ljava/lang/CharSequence;

    .line 9
    iget-boolean v4, p0, Landroidx/core/app/m0$e;->f:Z

    .line 11
    iget v5, p0, Landroidx/core/app/m0$e;->g:I

    .line 13
    iget-object v6, p0, Landroidx/core/app/m0$e;->c:Landroid/os/Bundle;

    .line 15
    iget-object v7, p0, Landroidx/core/app/m0$e;->b:Ljava/util/Set;

    .line 17
    invoke-direct/range {v0 .. v7}, Landroidx/core/app/m0;-><init>(Ljava/lang/String;Ljava/lang/CharSequence;[Ljava/lang/CharSequence;ZILandroid/os/Bundle;Ljava/util/Set;)V

    .line 20
    return-object v0
.end method

.method public c()Landroid/os/Bundle;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/app/m0$e;->c:Landroid/os/Bundle;

    .line 3
    return-object v0
.end method

.method public d(Ljava/lang/String;Z)Landroidx/core/app/m0$e;
    .locals 0

    .prologue
    .line 1
    if-eqz p2, :cond_0

    .line 3
    iget-object p2, p0, Landroidx/core/app/m0$e;->b:Ljava/util/Set;

    .line 5
    invoke-interface {p2, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 8
    return-object p0

    .line 9
    :cond_0
    iget-object p2, p0, Landroidx/core/app/m0$e;->b:Ljava/util/Set;

    .line 11
    invoke-interface {p2, p1}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 14
    return-object p0
.end method

.method public e(Z)Landroidx/core/app/m0$e;
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/core/app/m0$e;->f:Z

    .line 3
    return-object p0
.end method

.method public f([Ljava/lang/CharSequence;)Landroidx/core/app/m0$e;
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/core/app/m0$e;->e:[Ljava/lang/CharSequence;

    .line 3
    return-object p0
.end method

.method public g(I)Landroidx/core/app/m0$e;
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/core/app/m0$e;->g:I

    .line 3
    return-object p0
.end method

.method public h(Ljava/lang/CharSequence;)Landroidx/core/app/m0$e;
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/core/app/m0$e;->d:Ljava/lang/CharSequence;

    .line 3
    return-object p0
.end method
