.class public final Lb9/y;
.super Ljava/lang/Object;
.source "AdUpdateProgressBinding.java"

# interfaces
.implements La4/b;


# instance fields
.field private final a:Landroidx/cardview/widget/CardView;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field public final b:Landroidx/cardview/widget/CardView;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field public final c:Landroid/widget/ProgressBar;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field public final d:Lb9/r;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field public final e:Landroid/widget/TextView;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field public final f:Landroid/widget/TextView;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field public final g:Landroid/widget/TextView;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field public final h:Landroid/widget/TextView;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field


# direct methods
.method private constructor <init>(Landroidx/cardview/widget/CardView;Landroidx/cardview/widget/CardView;Landroid/widget/ProgressBar;Lb9/r;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;)V
    .locals 0
    .param p1    # Landroidx/cardview/widget/CardView;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroidx/cardview/widget/CardView;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p3    # Landroid/widget/ProgressBar;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p4    # Lb9/r;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p5    # Landroid/widget/TextView;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p6    # Landroid/widget/TextView;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p7    # Landroid/widget/TextView;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p8    # Landroid/widget/TextView;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "rootView",
            "cvDialog",
            "pbProgress",
            "topTitleBar",
            "tvCancel",
            "tvMessage1",
            "tvMessage2",
            "tvPercent"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lb9/y;->a:Landroidx/cardview/widget/CardView;

    .line 6
    iput-object p2, p0, Lb9/y;->b:Landroidx/cardview/widget/CardView;

    .line 8
    iput-object p3, p0, Lb9/y;->c:Landroid/widget/ProgressBar;

    .line 10
    iput-object p4, p0, Lb9/y;->d:Lb9/r;

    .line 12
    iput-object p5, p0, Lb9/y;->e:Landroid/widget/TextView;

    .line 14
    iput-object p6, p0, Lb9/y;->f:Landroid/widget/TextView;

    .line 16
    iput-object p7, p0, Lb9/y;->g:Landroid/widget/TextView;

    .line 18
    iput-object p8, p0, Lb9/y;->h:Landroid/widget/TextView;

    .line 20
    return-void
.end method

.method public static a(Landroid/view/View;)Lb9/y;
    .locals 9
    .param p0    # Landroid/view/View;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "rootView"
        }
    .end annotation

    .prologue
    .line 1
    move-object v1, p0

    .line 2
    check-cast v1, Landroidx/cardview/widget/CardView;

    .line 4
    sget v0, Lcom/sand/airdroidkid/common/f$j;->Tb:I

    .line 6
    invoke-static {p0, v0}, La4/c;->a(Landroid/view/View;I)Landroid/view/View;

    .line 9
    move-result-object v2

    .line 10
    move-object v3, v2

    .line 11
    check-cast v3, Landroid/widget/ProgressBar;

    .line 13
    if-eqz v3, :cond_0

    .line 15
    sget v0, Lcom/sand/airdroidkid/common/f$j;->xh:I

    .line 17
    invoke-static {p0, v0}, La4/c;->a(Landroid/view/View;I)Landroid/view/View;

    .line 20
    move-result-object v2

    .line 21
    if-eqz v2, :cond_0

    .line 23
    invoke-static {v2}, Lb9/r;->a(Landroid/view/View;)Lb9/r;

    .line 26
    move-result-object v4

    .line 27
    sget v0, Lcom/sand/airdroidkid/common/f$j;->Th:I

    .line 29
    invoke-static {p0, v0}, La4/c;->a(Landroid/view/View;I)Landroid/view/View;

    .line 32
    move-result-object v2

    .line 33
    move-object v5, v2

    .line 34
    check-cast v5, Landroid/widget/TextView;

    .line 36
    if-eqz v5, :cond_0

    .line 38
    sget v0, Lcom/sand/airdroidkid/common/f$j;->vi:I

    .line 40
    invoke-static {p0, v0}, La4/c;->a(Landroid/view/View;I)Landroid/view/View;

    .line 43
    move-result-object v2

    .line 44
    move-object v6, v2

    .line 45
    check-cast v6, Landroid/widget/TextView;

    .line 47
    if-eqz v6, :cond_0

    .line 49
    sget v0, Lcom/sand/airdroidkid/common/f$j;->wi:I

    .line 51
    invoke-static {p0, v0}, La4/c;->a(Landroid/view/View;I)Landroid/view/View;

    .line 54
    move-result-object v2

    .line 55
    move-object v7, v2

    .line 56
    check-cast v7, Landroid/widget/TextView;

    .line 58
    if-eqz v7, :cond_0

    .line 60
    sget v0, Lcom/sand/airdroidkid/common/f$j;->yi:I

    .line 62
    invoke-static {p0, v0}, La4/c;->a(Landroid/view/View;I)Landroid/view/View;

    .line 65
    move-result-object v2

    .line 66
    move-object v8, v2

    .line 67
    check-cast v8, Landroid/widget/TextView;

    .line 69
    if-eqz v8, :cond_0

    .line 71
    new-instance v0, Lb9/y;

    .line 73
    move-object v2, v1

    .line 74
    invoke-direct/range {v0 .. v8}, Lb9/y;-><init>(Landroidx/cardview/widget/CardView;Landroidx/cardview/widget/CardView;Landroid/widget/ProgressBar;Lb9/r;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;)V

    .line 77
    return-object v0

    .line 78
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 81
    move-result-object p0

    .line 82
    invoke-virtual {p0, v0}, Landroid/content/res/Resources;->getResourceName(I)Ljava/lang/String;

    .line 85
    move-result-object p0

    .line 86
    new-instance v0, Ljava/lang/NullPointerException;

    .line 88
    const-string v1, "Missing required view with ID: "

    .line 90
    invoke-virtual {v1, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 93
    move-result-object p0

    .line 94
    invoke-direct {v0, p0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 97
    throw v0
.end method

.method public static c(Landroid/view/LayoutInflater;)Lb9/y;
    .locals 2
    .param p0    # Landroid/view/LayoutInflater;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "inflater"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-static {p0, v0, v1}, Lb9/y;->d(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lb9/y;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static d(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lb9/y;
    .locals 2
    .param p0    # Landroid/view/LayoutInflater;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p1    # Landroid/view/ViewGroup;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "inflater",
            "parent",
            "attachToParent"
        }
    .end annotation

    .prologue
    .line 1
    sget v0, Lcom/sand/airdroidkid/common/f$m;->c0:I

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p0, v0, p1, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 7
    move-result-object p0

    .line 8
    if-eqz p2, :cond_0

    .line 10
    invoke-virtual {p1, p0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 13
    :cond_0
    invoke-static {p0}, Lb9/y;->a(Landroid/view/View;)Lb9/y;

    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method


# virtual methods
.method public b()Landroidx/cardview/widget/CardView;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lb9/y;->a:Landroidx/cardview/widget/CardView;

    .line 3
    return-object v0
.end method

.method public getRoot()Landroid/view/View;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lb9/y;->a:Landroidx/cardview/widget/CardView;

    .line 3
    return-object v0
.end method
