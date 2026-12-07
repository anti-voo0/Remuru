.class public abstract Landroidx/fragment/app/t0;
.super Landroidx/viewpager/widget/a;
.source "FragmentStatePagerAdapter.java"


# annotations
.annotation runtime Ljava/lang/Deprecated;
.end annotation


# static fields
.field private static final l:Ljava/lang/String;

.field private static final m:Z = false

.field public static final n:I = 0x0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final o:I = 0x1


# instance fields
.field private final e:Landroidx/fragment/app/FragmentManager;

.field private final f:I

.field private g:Landroidx/fragment/app/w0;

.field private h:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/fragment/app/Fragment$SavedState;",
            ">;"
        }
    .end annotation
.end field

.field private i:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/fragment/app/Fragment;",
            ">;"
        }
    .end annotation
.end field

.field private j:Landroidx/fragment/app/Fragment;

.field private k:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "FragmentStatePagerAdapt"

    sput-object v0, Landroidx/fragment/app/t0;->l:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Landroidx/fragment/app/FragmentManager;)V
    .locals 1
    .param p1    # Landroidx/fragment/app/FragmentManager;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Landroidx/fragment/app/t0;-><init>(Landroidx/fragment/app/FragmentManager;I)V

    return-void
.end method

.method public constructor <init>(Landroidx/fragment/app/FragmentManager;I)V
    .locals 2
    .param p1    # Landroidx/fragment/app/FragmentManager;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 2
    invoke-direct {p0}, Landroidx/viewpager/widget/a;-><init>()V

    const/4 v0, 0x0

    .line 3
    iput-object v0, p0, Landroidx/fragment/app/t0;->g:Landroidx/fragment/app/w0;

    .line 4
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    iput-object v1, p0, Landroidx/fragment/app/t0;->h:Ljava/util/ArrayList;

    .line 5
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    iput-object v1, p0, Landroidx/fragment/app/t0;->i:Ljava/util/ArrayList;

    .line 6
    iput-object v0, p0, Landroidx/fragment/app/t0;->j:Landroidx/fragment/app/Fragment;

    .line 7
    iput-object p1, p0, Landroidx/fragment/app/t0;->e:Landroidx/fragment/app/FragmentManager;

    .line 8
    iput p2, p0, Landroidx/fragment/app/t0;->f:I

    return-void
.end method


# virtual methods
.method public b(Landroid/view/ViewGroup;ILjava/lang/Object;)V
    .locals 2
    .param p1    # Landroid/view/ViewGroup;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p3    # Ljava/lang/Object;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    check-cast p3, Landroidx/fragment/app/Fragment;

    .line 3
    iget-object p1, p0, Landroidx/fragment/app/t0;->g:Landroidx/fragment/app/w0;

    .line 5
    if-nez p1, :cond_0

    .line 7
    iget-object p1, p0, Landroidx/fragment/app/t0;->e:Landroidx/fragment/app/FragmentManager;

    .line 9
    invoke-virtual {p1}, Landroidx/fragment/app/FragmentManager;->w()Landroidx/fragment/app/w0;

    .line 12
    move-result-object p1

    .line 13
    iput-object p1, p0, Landroidx/fragment/app/t0;->g:Landroidx/fragment/app/w0;

    .line 15
    :cond_0
    :goto_0
    iget-object p1, p0, Landroidx/fragment/app/t0;->h:Ljava/util/ArrayList;

    .line 17
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 20
    move-result p1

    .line 21
    const/4 v0, 0x0

    .line 22
    if-gt p1, p2, :cond_1

    .line 24
    iget-object p1, p0, Landroidx/fragment/app/t0;->h:Ljava/util/ArrayList;

    .line 26
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 29
    goto :goto_0

    .line 30
    :cond_1
    iget-object p1, p0, Landroidx/fragment/app/t0;->h:Ljava/util/ArrayList;

    .line 32
    invoke-virtual {p3}, Landroidx/fragment/app/Fragment;->isAdded()Z

    .line 35
    move-result v1

    .line 36
    if-eqz v1, :cond_2

    .line 38
    iget-object v1, p0, Landroidx/fragment/app/t0;->e:Landroidx/fragment/app/FragmentManager;

    .line 40
    invoke-virtual {v1, p3}, Landroidx/fragment/app/FragmentManager;->V1(Landroidx/fragment/app/Fragment;)Landroidx/fragment/app/Fragment$SavedState;

    .line 43
    move-result-object v1

    .line 44
    goto :goto_1

    .line 45
    :cond_2
    move-object v1, v0

    .line 46
    :goto_1
    invoke-virtual {p1, p2, v1}, Ljava/util/ArrayList;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 49
    iget-object p1, p0, Landroidx/fragment/app/t0;->i:Ljava/util/ArrayList;

    .line 51
    invoke-virtual {p1, p2, v0}, Ljava/util/ArrayList;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 54
    iget-object p1, p0, Landroidx/fragment/app/t0;->g:Landroidx/fragment/app/w0;

    .line 56
    invoke-virtual {p1, p3}, Landroidx/fragment/app/w0;->B(Landroidx/fragment/app/Fragment;)Landroidx/fragment/app/w0;

    .line 59
    iget-object p1, p0, Landroidx/fragment/app/t0;->j:Landroidx/fragment/app/Fragment;

    .line 61
    invoke-virtual {p3, p1}, Landroidx/fragment/app/Fragment;->equals(Ljava/lang/Object;)Z

    .line 64
    move-result p1

    .line 65
    if-eqz p1, :cond_3

    .line 67
    iput-object v0, p0, Landroidx/fragment/app/t0;->j:Landroidx/fragment/app/Fragment;

    .line 69
    :cond_3
    return-void
.end method

.method public d(Landroid/view/ViewGroup;)V
    .locals 2
    .param p1    # Landroid/view/ViewGroup;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/fragment/app/t0;->g:Landroidx/fragment/app/w0;

    .line 3
    if-eqz p1, :cond_1

    .line 5
    iget-boolean v0, p0, Landroidx/fragment/app/t0;->k:Z

    .line 7
    if-nez v0, :cond_0

    .line 9
    const/4 v0, 0x1

    .line 10
    const/4 v1, 0x0

    .line 11
    :try_start_0
    iput-boolean v0, p0, Landroidx/fragment/app/t0;->k:Z

    .line 13
    invoke-virtual {p1}, Landroidx/fragment/app/w0;->t()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    iput-boolean v1, p0, Landroidx/fragment/app/t0;->k:Z

    .line 18
    goto :goto_0

    .line 19
    :catchall_0
    move-exception p1

    .line 20
    iput-boolean v1, p0, Landroidx/fragment/app/t0;->k:Z

    .line 22
    throw p1

    .line 23
    :cond_0
    :goto_0
    const/4 p1, 0x0

    .line 24
    iput-object p1, p0, Landroidx/fragment/app/t0;->g:Landroidx/fragment/app/w0;

    .line 26
    :cond_1
    return-void
.end method

.method public j(Landroid/view/ViewGroup;I)Ljava/lang/Object;
    .locals 3
    .param p1    # Landroid/view/ViewGroup;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/fragment/app/t0;->i:Ljava/util/ArrayList;

    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 6
    move-result v0

    .line 7
    if-le v0, p2, :cond_0

    .line 9
    iget-object v0, p0, Landroidx/fragment/app/t0;->i:Ljava/util/ArrayList;

    .line 11
    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Landroidx/fragment/app/Fragment;

    .line 17
    if-eqz v0, :cond_0

    .line 19
    return-object v0

    .line 20
    :cond_0
    iget-object v0, p0, Landroidx/fragment/app/t0;->g:Landroidx/fragment/app/w0;

    .line 22
    if-nez v0, :cond_1

    .line 24
    iget-object v0, p0, Landroidx/fragment/app/t0;->e:Landroidx/fragment/app/FragmentManager;

    .line 26
    invoke-virtual {v0}, Landroidx/fragment/app/FragmentManager;->w()Landroidx/fragment/app/w0;

    .line 29
    move-result-object v0

    .line 30
    iput-object v0, p0, Landroidx/fragment/app/t0;->g:Landroidx/fragment/app/w0;

    .line 32
    :cond_1
    invoke-virtual {p0, p2}, Landroidx/fragment/app/t0;->v(I)Landroidx/fragment/app/Fragment;

    .line 35
    move-result-object v0

    .line 36
    iget-object v1, p0, Landroidx/fragment/app/t0;->h:Ljava/util/ArrayList;

    .line 38
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 41
    move-result v1

    .line 42
    if-le v1, p2, :cond_2

    .line 44
    iget-object v1, p0, Landroidx/fragment/app/t0;->h:Ljava/util/ArrayList;

    .line 46
    invoke-virtual {v1, p2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 49
    move-result-object v1

    .line 50
    check-cast v1, Landroidx/fragment/app/Fragment$SavedState;

    .line 52
    if-eqz v1, :cond_2

    .line 54
    invoke-virtual {v0, v1}, Landroidx/fragment/app/Fragment;->setInitialSavedState(Landroidx/fragment/app/Fragment$SavedState;)V

    .line 57
    :cond_2
    :goto_0
    iget-object v1, p0, Landroidx/fragment/app/t0;->i:Ljava/util/ArrayList;

    .line 59
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 62
    move-result v1

    .line 63
    if-gt v1, p2, :cond_3

    .line 65
    iget-object v1, p0, Landroidx/fragment/app/t0;->i:Ljava/util/ArrayList;

    .line 67
    const/4 v2, 0x0

    .line 68
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 71
    goto :goto_0

    .line 72
    :cond_3
    const/4 v1, 0x0

    .line 73
    invoke-virtual {v0, v1}, Landroidx/fragment/app/Fragment;->setMenuVisibility(Z)V

    .line 76
    iget v2, p0, Landroidx/fragment/app/t0;->f:I

    .line 78
    if-nez v2, :cond_4

    .line 80
    invoke-virtual {v0, v1}, Landroidx/fragment/app/Fragment;->setUserVisibleHint(Z)V

    .line 83
    :cond_4
    iget-object v1, p0, Landroidx/fragment/app/t0;->i:Ljava/util/ArrayList;

    .line 85
    invoke-virtual {v1, p2, v0}, Ljava/util/ArrayList;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 88
    iget-object p2, p0, Landroidx/fragment/app/t0;->g:Landroidx/fragment/app/w0;

    .line 90
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 93
    move-result p1

    .line 94
    invoke-virtual {p2, p1, v0}, Landroidx/fragment/app/w0;->f(ILandroidx/fragment/app/Fragment;)Landroidx/fragment/app/w0;

    .line 97
    iget p1, p0, Landroidx/fragment/app/t0;->f:I

    .line 99
    const/4 p2, 0x1

    .line 100
    if-ne p1, p2, :cond_5

    .line 102
    iget-object p1, p0, Landroidx/fragment/app/t0;->g:Landroidx/fragment/app/w0;

    .line 104
    sget-object p2, Landroidx/lifecycle/d0$b;->STARTED:Landroidx/lifecycle/d0$b;

    .line 106
    invoke-virtual {p1, v0, p2}, Landroidx/fragment/app/w0;->P(Landroidx/fragment/app/Fragment;Landroidx/lifecycle/d0$b;)Landroidx/fragment/app/w0;

    .line 109
    :cond_5
    return-object v0
.end method

.method public k(Landroid/view/View;Ljava/lang/Object;)Z
    .locals 0
    .param p1    # Landroid/view/View;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Object;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    check-cast p2, Landroidx/fragment/app/Fragment;

    .line 3
    invoke-virtual {p2}, Landroidx/fragment/app/Fragment;->getView()Landroid/view/View;

    .line 6
    move-result-object p2

    .line 7
    if-ne p2, p1, :cond_0

    .line 9
    const/4 p1, 0x1

    .line 10
    return p1

    .line 11
    :cond_0
    const/4 p1, 0x0

    .line 12
    return p1
.end method

.method public n(Landroid/os/Parcelable;Ljava/lang/ClassLoader;)V
    .locals 5
    .param p1    # Landroid/os/Parcelable;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p2    # Ljava/lang/ClassLoader;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    if-eqz p1, :cond_3

    .line 3
    check-cast p1, Landroid/os/Bundle;

    .line 5
    invoke-virtual {p1, p2}, Landroid/os/Bundle;->setClassLoader(Ljava/lang/ClassLoader;)V

    .line 8
    const-string p2, "states"

    .line 10
    invoke-virtual {p1, p2}, Landroid/os/Bundle;->getParcelableArray(Ljava/lang/String;)[Landroid/os/Parcelable;

    .line 13
    move-result-object p2

    .line 14
    iget-object v0, p0, Landroidx/fragment/app/t0;->h:Ljava/util/ArrayList;

    .line 16
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 19
    iget-object v0, p0, Landroidx/fragment/app/t0;->i:Ljava/util/ArrayList;

    .line 21
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 24
    const/4 v0, 0x0

    .line 25
    if-eqz p2, :cond_0

    .line 27
    move v1, v0

    .line 28
    :goto_0
    array-length v2, p2

    .line 29
    if-ge v1, v2, :cond_0

    .line 31
    iget-object v2, p0, Landroidx/fragment/app/t0;->h:Ljava/util/ArrayList;

    .line 33
    aget-object v3, p2, v1

    .line 35
    check-cast v3, Landroidx/fragment/app/Fragment$SavedState;

    .line 37
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 40
    add-int/lit8 v1, v1, 0x1

    .line 42
    goto :goto_0

    .line 43
    :cond_0
    invoke-virtual {p1}, Landroid/os/BaseBundle;->keySet()Ljava/util/Set;

    .line 46
    move-result-object p2

    .line 47
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 50
    move-result-object p2

    .line 51
    :cond_1
    :goto_1
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 54
    move-result v1

    .line 55
    if-eqz v1, :cond_3

    .line 57
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 60
    move-result-object v1

    .line 61
    check-cast v1, Ljava/lang/String;

    .line 63
    const-string v2, "f"

    .line 65
    invoke-virtual {v1, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 68
    move-result v2

    .line 69
    if-eqz v2, :cond_1

    .line 71
    const/4 v2, 0x1

    .line 72
    invoke-virtual {v1, v2}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 75
    move-result-object v2

    .line 76
    invoke-static {v2}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 79
    move-result v2

    .line 80
    iget-object v3, p0, Landroidx/fragment/app/t0;->e:Landroidx/fragment/app/FragmentManager;

    .line 82
    invoke-virtual {v3, p1, v1}, Landroidx/fragment/app/FragmentManager;->J0(Landroid/os/Bundle;Ljava/lang/String;)Landroidx/fragment/app/Fragment;

    .line 85
    move-result-object v1

    .line 86
    if-eqz v1, :cond_1

    .line 88
    :goto_2
    iget-object v3, p0, Landroidx/fragment/app/t0;->i:Ljava/util/ArrayList;

    .line 90
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 93
    move-result v3

    .line 94
    if-gt v3, v2, :cond_2

    .line 96
    iget-object v3, p0, Landroidx/fragment/app/t0;->i:Ljava/util/ArrayList;

    .line 98
    const/4 v4, 0x0

    .line 99
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 102
    goto :goto_2

    .line 103
    :cond_2
    invoke-virtual {v1, v0}, Landroidx/fragment/app/Fragment;->setMenuVisibility(Z)V

    .line 106
    iget-object v3, p0, Landroidx/fragment/app/t0;->i:Ljava/util/ArrayList;

    .line 108
    invoke-virtual {v3, v2, v1}, Ljava/util/ArrayList;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 111
    goto :goto_1

    .line 112
    :cond_3
    return-void
.end method

.method public o()Landroid/os/Parcelable;
    .locals 5
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/fragment/app/t0;->h:Ljava/util/ArrayList;

    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 6
    move-result v0

    .line 7
    if-lez v0, :cond_0

    .line 9
    new-instance v0, Landroid/os/Bundle;

    .line 11
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 14
    iget-object v1, p0, Landroidx/fragment/app/t0;->h:Ljava/util/ArrayList;

    .line 16
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 19
    move-result v1

    .line 20
    new-array v1, v1, [Landroidx/fragment/app/Fragment$SavedState;

    .line 22
    iget-object v2, p0, Landroidx/fragment/app/t0;->h:Ljava/util/ArrayList;

    .line 24
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 27
    const-string v2, "states"

    .line 29
    invoke-virtual {v0, v2, v1}, Landroid/os/Bundle;->putParcelableArray(Ljava/lang/String;[Landroid/os/Parcelable;)V

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    const/4 v0, 0x0

    .line 34
    :goto_0
    const/4 v1, 0x0

    .line 35
    :goto_1
    iget-object v2, p0, Landroidx/fragment/app/t0;->i:Ljava/util/ArrayList;

    .line 37
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 40
    move-result v2

    .line 41
    if-ge v1, v2, :cond_3

    .line 43
    iget-object v2, p0, Landroidx/fragment/app/t0;->i:Ljava/util/ArrayList;

    .line 45
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 48
    move-result-object v2

    .line 49
    check-cast v2, Landroidx/fragment/app/Fragment;

    .line 51
    if-eqz v2, :cond_2

    .line 53
    invoke-virtual {v2}, Landroidx/fragment/app/Fragment;->isAdded()Z

    .line 56
    move-result v3

    .line 57
    if-eqz v3, :cond_2

    .line 59
    if-nez v0, :cond_1

    .line 61
    new-instance v0, Landroid/os/Bundle;

    .line 63
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 66
    :cond_1
    const-string v3, "f"

    .line 68
    invoke-static {v3, v1}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    .line 71
    move-result-object v3

    .line 72
    iget-object v4, p0, Landroidx/fragment/app/t0;->e:Landroidx/fragment/app/FragmentManager;

    .line 74
    invoke-virtual {v4, v0, v3, v2}, Landroidx/fragment/app/FragmentManager;->C1(Landroid/os/Bundle;Ljava/lang/String;Landroidx/fragment/app/Fragment;)V

    .line 77
    :cond_2
    add-int/lit8 v1, v1, 0x1

    .line 79
    goto :goto_1

    .line 80
    :cond_3
    return-object v0
.end method

.method public q(Landroid/view/ViewGroup;ILjava/lang/Object;)V
    .locals 2
    .param p1    # Landroid/view/ViewGroup;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p3    # Ljava/lang/Object;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    check-cast p3, Landroidx/fragment/app/Fragment;

    .line 3
    iget-object p1, p0, Landroidx/fragment/app/t0;->j:Landroidx/fragment/app/Fragment;

    .line 5
    if-eq p3, p1, :cond_5

    .line 7
    const/4 p2, 0x1

    .line 8
    if-eqz p1, :cond_2

    .line 10
    const/4 v0, 0x0

    .line 11
    invoke-virtual {p1, v0}, Landroidx/fragment/app/Fragment;->setMenuVisibility(Z)V

    .line 14
    iget p1, p0, Landroidx/fragment/app/t0;->f:I

    .line 16
    if-ne p1, p2, :cond_1

    .line 18
    iget-object p1, p0, Landroidx/fragment/app/t0;->g:Landroidx/fragment/app/w0;

    .line 20
    if-nez p1, :cond_0

    .line 22
    iget-object p1, p0, Landroidx/fragment/app/t0;->e:Landroidx/fragment/app/FragmentManager;

    .line 24
    invoke-virtual {p1}, Landroidx/fragment/app/FragmentManager;->w()Landroidx/fragment/app/w0;

    .line 27
    move-result-object p1

    .line 28
    iput-object p1, p0, Landroidx/fragment/app/t0;->g:Landroidx/fragment/app/w0;

    .line 30
    :cond_0
    iget-object p1, p0, Landroidx/fragment/app/t0;->g:Landroidx/fragment/app/w0;

    .line 32
    iget-object v0, p0, Landroidx/fragment/app/t0;->j:Landroidx/fragment/app/Fragment;

    .line 34
    sget-object v1, Landroidx/lifecycle/d0$b;->STARTED:Landroidx/lifecycle/d0$b;

    .line 36
    invoke-virtual {p1, v0, v1}, Landroidx/fragment/app/w0;->P(Landroidx/fragment/app/Fragment;Landroidx/lifecycle/d0$b;)Landroidx/fragment/app/w0;

    .line 39
    goto :goto_0

    .line 40
    :cond_1
    iget-object p1, p0, Landroidx/fragment/app/t0;->j:Landroidx/fragment/app/Fragment;

    .line 42
    invoke-virtual {p1, v0}, Landroidx/fragment/app/Fragment;->setUserVisibleHint(Z)V

    .line 45
    :cond_2
    :goto_0
    invoke-virtual {p3, p2}, Landroidx/fragment/app/Fragment;->setMenuVisibility(Z)V

    .line 48
    iget p1, p0, Landroidx/fragment/app/t0;->f:I

    .line 50
    if-ne p1, p2, :cond_4

    .line 52
    iget-object p1, p0, Landroidx/fragment/app/t0;->g:Landroidx/fragment/app/w0;

    .line 54
    if-nez p1, :cond_3

    .line 56
    iget-object p1, p0, Landroidx/fragment/app/t0;->e:Landroidx/fragment/app/FragmentManager;

    .line 58
    invoke-virtual {p1}, Landroidx/fragment/app/FragmentManager;->w()Landroidx/fragment/app/w0;

    .line 61
    move-result-object p1

    .line 62
    iput-object p1, p0, Landroidx/fragment/app/t0;->g:Landroidx/fragment/app/w0;

    .line 64
    :cond_3
    iget-object p1, p0, Landroidx/fragment/app/t0;->g:Landroidx/fragment/app/w0;

    .line 66
    sget-object p2, Landroidx/lifecycle/d0$b;->RESUMED:Landroidx/lifecycle/d0$b;

    .line 68
    invoke-virtual {p1, p3, p2}, Landroidx/fragment/app/w0;->P(Landroidx/fragment/app/Fragment;Landroidx/lifecycle/d0$b;)Landroidx/fragment/app/w0;

    .line 71
    goto :goto_1

    .line 72
    :cond_4
    invoke-virtual {p3, p2}, Landroidx/fragment/app/Fragment;->setUserVisibleHint(Z)V

    .line 75
    :goto_1
    iput-object p3, p0, Landroidx/fragment/app/t0;->j:Landroidx/fragment/app/Fragment;

    .line 77
    :cond_5
    return-void
.end method

.method public t(Landroid/view/ViewGroup;)V
    .locals 2
    .param p1    # Landroid/view/ViewGroup;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 4
    move-result p1

    .line 5
    const/4 v0, -0x1

    .line 6
    if-eq p1, v0, :cond_0

    .line 8
    return-void

    .line 9
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 11
    new-instance v0, Ljava/lang/StringBuilder;

    .line 13
    const-string v1, "ViewPager with adapter "

    .line 15
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 18
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 21
    const-string v1, " requires a view id"

    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    move-result-object v0

    .line 30
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 33
    throw p1
.end method

.method public abstract v(I)Landroidx/fragment/app/Fragment;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end method
